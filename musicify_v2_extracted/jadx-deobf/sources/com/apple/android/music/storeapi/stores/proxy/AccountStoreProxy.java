package com.apple.android.music.storeapi.stores.proxy;

import com.apple.android.music.storeapi.model.Account;
import com.apple.android.music.storeapi.stores.AccountStore;
import com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface;
import com.apple.mediaservices.amskit.accounts.AccountProperties;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 !2\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016J\u0012\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u0010\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u0010\u0010\u0012\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u000f\u0010\u0013\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0002\u0010\u0014J\n\u0010\u0015\u001a\u0004\u0018\u00010\u000bH\u0016J\u0010\u0010\u0016\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\u0017\u001a\u00020\u0010H\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001bH\u0016J\u0010\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001bH\u0016J\b\u0010\u001f\u001a\u00020\u001bH\u0016J\b\u0010 \u001a\u00020\u001bH\u0016R\u001a\u0010\u0004\u001a\u00020\u0001X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\""}, m26487d2 = {"Lcom/apple/android/music/storeapi/stores/proxy/AccountStoreProxy;", "Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;", "<init>", "()V", "accountStore", "getAccountStore", "()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;", "setAccountStore", "(Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;)V", "accounts", "", "Lcom/apple/android/music/storeapi/model/Account;", "account", AccountProperties.DSID, "", "addAccount", "", "removeAccount", "setSignedOutDsid", "signedOutDsid", "()Ljava/lang/Long;", "activeAccount", "markActive", "clearActive", "isLoggedIn", "", "userEmail", "", "userName", "storeFrontId", "userInitials", "userFirstName", "userLastName", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AccountStoreProxy implements AccountStoreInterface {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final String TAG;
    public AccountStoreInterface accountStore;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001a\u00020\tR\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\n"}, m26487d2 = {"Lcom/apple/android/music/storeapi/stores/proxy/AccountStoreProxy$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "create", "Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final AccountStoreInterface create() {
            String unused = AccountStoreProxy.TAG;
            return new AccountStore();
        }

        private Companion() {
        }
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        TAG = companion.getClass().getSimpleName();
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public Account account(long dsid) {
        return getAccountStore().account(dsid);
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public List<Account> accounts() {
        return getAccountStore().accounts();
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public Account activeAccount() {
        return getAccountStore().activeAccount();
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public void addAccount(Account account) {
        C19981l.m26525g(account, "account");
        getAccountStore().addAccount(account);
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public void clearActive() {
        getAccountStore().clearActive();
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public long dsid() {
        return getAccountStore().dsid();
    }

    public final AccountStoreInterface getAccountStore() {
        AccountStoreInterface accountStoreInterface = this.accountStore;
        if (accountStoreInterface != null) {
            return accountStoreInterface;
        }
        C19981l.m26531m("accountStore");
        throw null;
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public boolean isLoggedIn() {
        return getAccountStore().isLoggedIn();
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public void markActive(Account account) {
        C19981l.m26525g(account, "account");
        getAccountStore().markActive(account);
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public void removeAccount(Account account) {
        C19981l.m26525g(account, "account");
        getAccountStore().removeAccount(account);
    }

    public final void setAccountStore(AccountStoreInterface accountStoreInterface) {
        C19981l.m26525g(accountStoreInterface, "<set-?>");
        this.accountStore = accountStoreInterface;
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public void setSignedOutDsid(long dsid) {
        getAccountStore().setSignedOutDsid(dsid);
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public boolean shouldSwapNameOrder() {
        return AccountStoreInterface.DefaultImpls.shouldSwapNameOrder(this);
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public Long signedOutDsid() {
        return getAccountStore().signedOutDsid();
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public String userEmail() {
        return getAccountStore().userEmail();
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public String userFirstName() {
        return getAccountStore().userFirstName();
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public String userInitials(String storeFrontId) {
        C19981l.m26525g(storeFrontId, "storeFrontId");
        return getAccountStore().userInitials(storeFrontId);
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public String userLastName() {
        return getAccountStore().userLastName();
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public String userName(String storeFrontId) {
        C19981l.m26525g(storeFrontId, "storeFrontId");
        return getAccountStore().userName(storeFrontId);
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public boolean shouldSwapNameOrder(String str) {
        return AccountStoreInterface.DefaultImpls.shouldSwapNameOrder(this, str);
    }
}
