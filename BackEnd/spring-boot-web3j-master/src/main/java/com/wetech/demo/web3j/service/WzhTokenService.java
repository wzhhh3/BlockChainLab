package com.wetech.demo.web3j.service;
import com.wetech.demo.web3j.contracts.wzh.Wzh;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.web3j.crypto.Credentials;
import org.web3j.protocol.Web3j;
import org.web3j.protocol.core.methods.response.TransactionReceipt;
import org.web3j.tx.gas.ContractGasProvider;
import java.math.BigInteger;
import java.util.concurrent.CompletableFuture;
@Slf4j
@Service
@RequiredArgsConstructor
public class WzhTokenService {
    private final Web3j web3j;
    private final Credentials credentials;
    private final ContractGasProvider gasProvider;

    private Wzh contract;

    @Getter
    private String contractAddress;

    /**
     * 部署Wzh代币合约
     */
    public CompletableFuture<String> deployContract() {
        log.info("开始部署Wzh代币合约...");
        return Wzh.deploy(web3j, credentials, gasProvider)
                .sendAsync()
                .thenApply(deployedContract -> {
                    this.contract = deployedContract;
                    this.contractAddress = deployedContract.getContractAddress();
                    log.info("Wzh代币合约部署成功，地址: {}", contractAddress);
                    return contractAddress;
                })
                .exceptionally(throwable -> {
                    log.error("合约部署失败: {}", throwable.getMessage());
                    throw new RuntimeException("合约部署失败", throwable);
                });
    }

    /**
     * 加载已部署的合约
     */
    public void loadContract(String contractAddress) {
        log.info("加载Wzh代币合约，地址: {}", contractAddress);
        this.contract = Wzh.load(contractAddress, web3j, credentials, gasProvider);
        this.contractAddress = contractAddress;
        log.info("Wzh代币合约加载成功");
    }

    /**
     * 铸造代币 - mint函数
     */
    public CompletableFuture<TransactionReceipt> mint(String to, BigInteger amount) {
        if (contract == null) {
            throw new IllegalStateException("合约未部署或加载");
        }
        log.info("铸造 {} 个代币到地址: {}", amount, to);
        return contract.mint(to, amount)
                .sendAsync()
                .thenApply(receipt -> {
                    log.info("铸造成功，交易哈希: {}", receipt.getTransactionHash());
                    return receipt;
                })
                .exceptionally(throwable -> {
                    log.error("铸造失败: {}", throwable.getMessage());
                    throw new RuntimeException("铸造操作失败", throwable);
                });
    }

    /**
     * 转账 - transfer函数
     */
    public CompletableFuture<TransactionReceipt> transfer(String to, BigInteger amount) {
        if (contract == null) {
            throw new IllegalStateException("合约未部署或加载");
        }
        log.info("转账 {} 个代币到地址: {}", amount, to);
        return contract.transfer(to, amount)
                .sendAsync()
                .thenApply(receipt -> {
                    log.info("转账成功，交易哈希: {}", receipt.getTransactionHash());
                    return receipt;
                })
                .exceptionally(throwable -> {
                    log.error("转账失败: {}", throwable.getMessage());
                    throw new RuntimeException("转账操作失败", throwable);
                });
    }

    /**
     * 查询余额 - balanceOf函数
     */
    public CompletableFuture<BigInteger> balanceOf(String address) {
        if (contract == null) {
            throw new IllegalStateException("合约未部署或加载");
        }
        log.info("查询地址 {} 的余额", address);
        return contract.balanceOf(address)
                .sendAsync()
                .thenApply(balance -> {
                    log.info("地址 {} 的余额: {}", address, balance);
                    return balance;
                })
                .exceptionally(throwable -> {
                    log.error("余额查询失败: {}", throwable.getMessage());
                    throw new RuntimeException("余额查询失败", throwable);
                });
    }

    /**
     * 授权 - approve函数
     */
    public CompletableFuture<TransactionReceipt> approve(String spender, BigInteger amount) {
        if (contract == null) {
            throw new IllegalStateException("合约未部署或加载");
        }
        log.info("授权 {} 个代币给地址: {}", amount, spender);
        return contract.approve(spender, amount)
                .sendAsync()
                .thenApply(receipt -> {
                    log.info("授权成功，交易哈希: {}", receipt.getTransactionHash());
                    return receipt;
                })
                .exceptionally(throwable -> {
                    log.error("授权失败: {}", throwable.getMessage());
                    throw new RuntimeException("授权操作失败", throwable);
                });
    }

    /**
     * 从授权账户转账 - transferFrom函数
     */
    public CompletableFuture<TransactionReceipt> transferFrom(String from, String to, BigInteger amount) {
        if (contract == null) {
            throw new IllegalStateException("合约未部署或加载");
        }
        log.info("从地址 {} 转账 {} 个代币到地址 {}", from, amount, to);
        return contract.transferFrom(from, to, amount)
                .sendAsync()
                .thenApply(receipt -> {
                    log.info("转账成功，交易哈希: {}", receipt.getTransactionHash());
                    return receipt;
                })
                .exceptionally(throwable -> {
                    log.error("转账失败: {}", throwable.getMessage());
                    throw new RuntimeException("转账操作失败", throwable);
                });
    }

    /**
     * 获取代币信息
     */
    public CompletableFuture<String> name() {
        if (contract == null) {
            throw new IllegalStateException("合约未部署或加载");
        }
        return contract.name().sendAsync();
    }

    public CompletableFuture<String> symbol() {
        if (contract == null) {
            throw new IllegalStateException("合约未部署或加载");
        }
        return contract.symbol().sendAsync();
    }

    public CompletableFuture<BigInteger> totalSupply() {
        if (contract == null) {
            throw new IllegalStateException("合约未部署或加载");
        }
        return contract.totalSupply().sendAsync();
    }
}