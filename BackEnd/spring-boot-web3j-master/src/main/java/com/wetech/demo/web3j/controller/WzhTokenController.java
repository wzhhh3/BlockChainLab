package com.wetech.demo.web3j.controller;

import com.wetech.demo.web3j.service.WzhTokenService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

@Slf4j
@RestController
@RequestMapping("/api/wzh")
@RequiredArgsConstructor
public class WzhTokenController {

    private final WzhTokenService wzhTokenService;

    /**
     * 部署合约接口
     * POST /api/wzh/deploy
     */
    @PostMapping("/deploy")
    public CompletableFuture<ResponseEntity<Map<String, String>>> deployContract() {
        log.info("接收到Wzh代币合约部署请求");
        return wzhTokenService.deployContract()
                .thenApply(address -> {
                    Map<String, String> response = new HashMap<>();
                    response.put("contractAddress", address);
                    response.put("message", "Wzh代币合约部署成功");
                    response.put("status", "success");
                    response.put("timestamp", String.valueOf(System.currentTimeMillis()));
                    log.info("合约部署响应: {}", response);
                    return ResponseEntity.ok(response);
                });
    }

    /**
     * 加载合约接口
     * POST /api/wzh/load?address=0x...
     */
    @PostMapping("/load")
    public ResponseEntity<Map<String, String>> loadContract(@RequestParam String address) {
        log.info("接收到合约加载请求，地址: {}", address);
        wzhTokenService.loadContract(address);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Wzh代币合约加载成功");
        response.put("contractAddress", address);
        response.put("status", "success");
        response.put("timestamp", String.valueOf(System.currentTimeMillis()));
        log.info("合约加载响应: {}", response);
        return ResponseEntity.ok(response);
    }

    /**
     * 铸造代币接口 - mint
     * POST /api/wzh/mint?to=0x...&amount=1000
     */
    @PostMapping("/mint")
    public CompletableFuture<ResponseEntity<Map<String, String>>> mint(
            @RequestParam String to,
            @RequestParam String amount) {
        log.info("接收到铸造请求 - 接收地址: {}, 数量: {}", to, amount);
        BigInteger tokenAmount = new BigInteger(amount);
        return wzhTokenService.mint(to, tokenAmount)
                .thenApply(receipt -> {
                    Map<String, String> response = new HashMap<>();
                    response.put("transactionHash", receipt.getTransactionHash());
                    response.put("blockNumber", receipt.getBlockNumber().toString());
                    response.put("gasUsed", receipt.getGasUsed().toString());
                    response.put("status", receipt.getStatus());
                    response.put("to", to);
                    response.put("amount", amount);
                    response.put("message", "代币铸造成功");
                    response.put("timestamp", String.valueOf(System.currentTimeMillis()));
                    log.info("铸造响应: {}", response);
                    return ResponseEntity.ok(response);
                });
    }

    /**
     * 转账接口 - transfer
     * POST /api/wzh/transfer?to=0x...&amount=100
     */
    @PostMapping("/transfer")
    public CompletableFuture<ResponseEntity<Map<String, String>>> transfer(
            @RequestParam String to,
            @RequestParam String amount) {
        log.info("接收到转账请求 - 接收地址: {}, 数量: {}", to, amount);
        BigInteger tokenAmount = new BigInteger(amount);
        return wzhTokenService.transfer(to, tokenAmount)
                .thenApply(receipt -> {
                    Map<String, String> response = new HashMap<>();
                    response.put("transactionHash", receipt.getTransactionHash());
                    response.put("blockNumber", receipt.getBlockNumber().toString());
                    response.put("gasUsed", receipt.getGasUsed().toString());
                    response.put("status", receipt.getStatus());
                    response.put("to", to);
                    response.put("amount", amount);
                    response.put("message", "转账成功");
                    response.put("timestamp", String.valueOf(System.currentTimeMillis()));
                    log.info("转账响应: {}", response);
                    return ResponseEntity.ok(response);
                });
    }

    /**
     * 查询余额接口 - balanceOf
     * GET /api/wzh/balance?address=0x...
     */
    @GetMapping("/balance")
    public CompletableFuture<ResponseEntity<Map<String, String>>> balanceOf(@RequestParam String address) {
        log.info("接收到余额查询请求 - 地址: {}", address);
        return wzhTokenService.balanceOf(address)
                .thenApply(balance -> {
                    Map<String, String> response = new HashMap<>();
                    response.put("address", address);
                    response.put("balance", balance.toString());
                    response.put("contractAddress", wzhTokenService.getContractAddress());
                    response.put("message", "余额查询成功");
                    response.put("timestamp", String.valueOf(System.currentTimeMillis()));
                    log.info("余额查询响应: {}", response);
                    return ResponseEntity.ok(response);
                });
    }

    /**
     * 授权接口 - approve
     * POST /api/wzh/approve?spender=0x...&amount=500
     */
    @PostMapping("/approve")
    public CompletableFuture<ResponseEntity<Map<String, String>>> approve(
            @RequestParam String spender,
            @RequestParam String amount) {
        log.info("接收到授权请求 - 被授权地址: {}, 数量: {}", spender, amount);
        BigInteger tokenAmount = new BigInteger(amount);
        return wzhTokenService.approve(spender, tokenAmount)
                .thenApply(receipt -> {
                    Map<String, String> response = new HashMap<>();
                    response.put("transactionHash", receipt.getTransactionHash());
                    response.put("blockNumber", receipt.getBlockNumber().toString());
                    response.put("gasUsed", receipt.getGasUsed().toString());
                    response.put("status", receipt.getStatus());
                    response.put("spender", spender);
                    response.put("amount", amount);
                    response.put("message", "授权成功");
                    response.put("timestamp", String.valueOf(System.currentTimeMillis()));
                    log.info("授权响应: {}", response);
                    return ResponseEntity.ok(response);
                });
    }

    /**
     * 从授权账户转账接口 - transferFrom
     * POST /api/wzh/transferFrom?from=0x...&to=0x...&amount=50
     */
    @PostMapping("/transferFrom")
    public CompletableFuture<ResponseEntity<Map<String, String>>> transferFrom(
            @RequestParam String from,
            @RequestParam String to,
            @RequestParam String amount) {
        log.info("接收到授权转账请求 - 从: {} 到: {}, 数量: {}", from, to, amount);
        BigInteger tokenAmount = new BigInteger(amount);
        return wzhTokenService.transferFrom(from, to, tokenAmount)
                .thenApply(receipt -> {
                    Map<String, String> response = new HashMap<>();
                    response.put("transactionHash", receipt.getTransactionHash());
                    response.put("blockNumber", receipt.getBlockNumber().toString());
                    response.put("gasUsed", receipt.getGasUsed().toString());
                    response.put("status", receipt.getStatus());
                    response.put("from", from);
                    response.put("to", to);
                    response.put("amount", amount);
                    response.put("message", "授权转账成功");
                    response.put("timestamp", String.valueOf(System.currentTimeMillis()));
                    log.info("授权转账响应: {}", response);
                    return ResponseEntity.ok(response);
                });
    }

    /**
     * 获取合约信息接口
     * GET /api/wzh/info
     */
    @GetMapping("/info")
    public CompletableFuture<ResponseEntity<Map<String, String>>> getContractInfo() {
        log.info("接收到合约信息查询请求");
        CompletableFuture<String> nameFuture = wzhTokenService.name();
        CompletableFuture<String> symbolFuture = wzhTokenService.symbol();
        CompletableFuture<BigInteger> totalSupplyFuture = wzhTokenService.totalSupply();

        return nameFuture.thenCombine(symbolFuture, (name, symbol) -> {
            return totalSupplyFuture.thenApply(totalSupply -> {
                Map<String, String> response = new HashMap<>();
                response.put("contractAddress", wzhTokenService.getContractAddress());
                response.put("name", name);
                response.put("symbol", symbol);
                response.put("totalSupply", totalSupply.toString());
                response.put("message", "合约信息查询成功");
                response.put("timestamp", String.valueOf(System.currentTimeMillis()));
                log.info("合约信息响应: {}", response);
                return ResponseEntity.ok(response);
            });
        }).thenCompose(future -> future);
    }
}