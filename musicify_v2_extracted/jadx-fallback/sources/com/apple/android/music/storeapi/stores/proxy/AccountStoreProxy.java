package com.apple.android.music.storeapi.stores.proxy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 !2\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016J\u0012\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u0010\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u0010\u0010\u0012\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u000f\u0010\u0013\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0002\u0010\u0014J\n\u0010\u0015\u001a\u0004\u0018\u00010\u000bH\u0016J\u0010\u0010\u0016\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\u0017\u001a\u00020\u0010H\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001bH\u0016J\u0010\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001bH\u0016J\b\u0010\u001f\u001a\u00020\u001bH\u0016J\b\u0010 \u001a\u00020\u001bH\u0016R\u001a\u0010\u0004\u001a\u00020\u0001X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\""}, d2 = {"Lcom/apple/android/music/storeapi/stores/proxy/AccountStoreProxy;", "Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;", "<init>", "()V", "accountStore", "getAccountStore", "()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;", "setAccountStore", "(Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;)V", "accounts", "", "Lcom/apple/android/music/storeapi/model/Account;", "account", "dsid", "", "addAccount", "", "removeAccount", "setSignedOutDsid", "signedOutDsid", "()Ljava/lang/Long;", "activeAccount", "markActive", "clearActive", "isLoggedIn", "", "userEmail", "", "userName", "storeFrontId", "userInitials", "userFirstName", "userLastName", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AccountStoreProxy implements com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface {
    public static final com.apple.android.music.storeapi.stores.proxy.AccountStoreProxy.Companion Companion = null;
    private static final java.lang.String TAG = null;
    public com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface accountStore;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001a\u00020\tR\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/apple/android/music/storeapi/stores/proxy/AccountStoreProxy$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "create", "Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface create() {
                r0 = this;
                com.apple.android.music.storeapi.stores.proxy.AccountStoreProxy.access$getTAG$cp()
                com.apple.android.music.storeapi.stores.AccountStore r0 = new com.apple.android.music.storeapi.stores.AccountStore
                r0.<init>()
                return r0
        }
    }

    static {
            com.apple.android.music.storeapi.stores.proxy.AccountStoreProxy$Companion r0 = new com.apple.android.music.storeapi.stores.proxy.AccountStoreProxy$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.storeapi.stores.proxy.AccountStoreProxy.Companion = r0
            java.lang.Class r0 = r0.getClass()
            java.lang.String r0 = r0.getSimpleName()
            com.apple.android.music.storeapi.stores.proxy.AccountStoreProxy.TAG = r0
            return
    }

    public AccountStoreProxy() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.storeapi.stores.proxy.AccountStoreProxy.TAG
            return r0
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public com.apple.android.music.storeapi.model.Account account(long r1) {
            r0 = this;
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0 = r0.getAccountStore()
            com.apple.android.music.storeapi.model.Account r0 = r0.account(r1)
            return r0
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public java.util.List<com.apple.android.music.storeapi.model.Account> accounts() {
            r0 = this;
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0 = r0.getAccountStore()
            java.util.List r0 = r0.accounts()
            return r0
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public com.apple.android.music.storeapi.model.Account activeAccount() {
            r0 = this;
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0 = r0.getAccountStore()
            com.apple.android.music.storeapi.model.Account r0 = r0.activeAccount()
            return r0
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public void addAccount(com.apple.android.music.storeapi.model.Account r2) {
            r1 = this;
            java.lang.String r0 = "account"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r1 = r1.getAccountStore()
            r1.addAccount(r2)
            return
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public void clearActive() {
            r0 = this;
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0 = r0.getAccountStore()
            r0.clearActive()
            return
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public long dsid() {
            r2 = this;
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r2 = r2.getAccountStore()
            long r0 = r2.dsid()
            return r0
    }

    public final com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface getAccountStore() {
            r0 = this;
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0 = r0.accountStore
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r0 = "accountStore"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public boolean isLoggedIn() {
            r0 = this;
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0 = r0.getAccountStore()
            boolean r0 = r0.isLoggedIn()
            return r0
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public void markActive(com.apple.android.music.storeapi.model.Account r2) {
            r1 = this;
            java.lang.String r0 = "account"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r1 = r1.getAccountStore()
            r1.markActive(r2)
            return
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public void removeAccount(com.apple.android.music.storeapi.model.Account r2) {
            r1 = this;
            java.lang.String r0 = "account"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r1 = r1.getAccountStore()
            r1.removeAccount(r2)
            return
    }

    public final void setAccountStore(com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.accountStore = r2
            return
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public void setSignedOutDsid(long r1) {
            r0 = this;
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0 = r0.getAccountStore()
            r0.setSignedOutDsid(r1)
            return
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public boolean shouldSwapNameOrder() {
            r0 = this;
            boolean r0 = com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.DefaultImpls.shouldSwapNameOrder(r0)
            return r0
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public boolean shouldSwapNameOrder(java.lang.String r1) {
            r0 = this;
            boolean r0 = com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.DefaultImpls.shouldSwapNameOrder(r0, r1)
            return r0
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public java.lang.Long signedOutDsid() {
            r0 = this;
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0 = r0.getAccountStore()
            java.lang.Long r0 = r0.signedOutDsid()
            return r0
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public java.lang.String userEmail() {
            r0 = this;
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0 = r0.getAccountStore()
            java.lang.String r0 = r0.userEmail()
            return r0
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public java.lang.String userFirstName() {
            r0 = this;
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0 = r0.getAccountStore()
            java.lang.String r0 = r0.userFirstName()
            return r0
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public java.lang.String userInitials(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "storeFrontId"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r1 = r1.getAccountStore()
            java.lang.String r1 = r1.userInitials(r2)
            return r1
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public java.lang.String userLastName() {
            r0 = this;
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0 = r0.getAccountStore()
            java.lang.String r0 = r0.userLastName()
            return r0
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public java.lang.String userName(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "storeFrontId"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r1 = r1.getAccountStore()
            java.lang.String r1 = r1.userName(r2)
            return r1
    }
}
