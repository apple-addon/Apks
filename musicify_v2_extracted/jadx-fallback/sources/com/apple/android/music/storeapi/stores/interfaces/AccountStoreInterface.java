package com.apple.android.music.storeapi.stores.interfaces;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\bf\u0018\u00002\u00020\u0001:\u0001\u001bJ\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H&J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H&J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H&J\u000f\u0010\f\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0002\u0010\rJ\n\u0010\u000e\u001a\u0004\u0018\u00010\u0004H&J\u0010\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H&J\b\u0010\u0010\u001a\u00020\tH&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\u0011\u001a\u00020\u0012H&J\b\u0010\u0013\u001a\u00020\u0014H&J\u0012\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u0014H&J\u0012\u0010\u0017\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u0014H&J\b\u0010\u0018\u001a\u00020\u0014H&J\b\u0010\u0019\u001a\u00020\u0014H&J\b\u0010\u001a\u001a\u00020\u0012H\u0016J\u0010\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0014H\u0016¨\u0006\u001c"}, d2 = {"Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;", "", "accounts", "", "Lcom/apple/android/music/storeapi/model/Account;", "account", "dsid", "", "addAccount", "", "removeAccount", "setSignedOutDsid", "signedOutDsid", "()Ljava/lang/Long;", "activeAccount", "markActive", "clearActive", "isLoggedIn", "", "userEmail", "", "userName", "storeFrontId", "userInitials", "userFirstName", "userLastName", "shouldSwapNameOrder", "StoreFrontID", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface AccountStoreInterface {

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static boolean shouldSwapNameOrder(com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r1) {
                lb.b r0 = D1.v.e()
                java.lang.String r0 = r0.k()
                boolean r1 = r1.shouldSwapNameOrder(r0)
                return r1
        }

        public static boolean shouldSwapNameOrder(com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r4, java.lang.String r5) {
                java.lang.String r4 = "storeFrontId"
                kotlin.jvm.internal.l.g(r5, r4)
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID r4 = com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID.STOREFRONTID_CHINA
                java.lang.String r4 = r4.getStoreFrontId()
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID r0 = com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID.STOREFRONTID_JAPAN
                java.lang.String r0 = r0.getStoreFrontId()
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID r1 = com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID.STOREFRONTID_KOREA
                java.lang.String r1 = r1.getStoreFrontId()
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID r2 = com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID.STOREFRONTID_TAIWAN
                java.lang.String r2 = r2.getStoreFrontId()
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID r3 = com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID.STOREFRONTID_HONGKONG
                java.lang.String r3 = r3.getStoreFrontId()
                java.lang.String[] r4 = new java.lang.String[]{r4, r0, r1, r2, r3}
                java.util.ArrayList r4 = p042bi.o.p(r4)
                boolean r0 = r4.isEmpty()
                r1 = 0
                if (r0 == 0) goto L33
                goto L4b
            L33:
                java.util.Iterator r4 = r4.iterator()
            L37:
                boolean r0 = r4.hasNext()
                if (r0 == 0) goto L4b
                java.lang.Object r0 = r4.next()
                java.lang.String r0 = (java.lang.String) r0
                boolean r0 = Gj.w.E(r5, r0, r1)
                if (r0 == 0) goto L37
                r4 = 1
                return r4
            L4b:
                return r1
        }

        public static /* synthetic */ java.lang.String userInitials$default(com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0, java.lang.String r1, int r2, java.lang.Object r3) {
                if (r3 != 0) goto L13
                r2 = r2 & 1
                if (r2 == 0) goto Le
                lb.b r1 = D1.v.e()
                java.lang.String r1 = r1.k()
            Le:
                java.lang.String r0 = r0.userInitials(r1)
                return r0
            L13:
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "Super calls with default arguments not supported in this target, function: userInitials"
                r0.<init>(r1)
                throw r0
        }

        public static /* synthetic */ java.lang.String userName$default(com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0, java.lang.String r1, int r2, java.lang.Object r3) {
                if (r3 != 0) goto L13
                r2 = r2 & 1
                if (r2 == 0) goto Le
                lb.b r1 = D1.v.e()
                java.lang.String r1 = r1.k()
            Le:
                java.lang.String r0 = r0.userName(r1)
                return r0
            L13:
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "Super calls with default arguments not supported in this target, function: userName"
                r0.<init>(r1)
                throw r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface$StoreFrontID;", "", "storeFrontId", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getStoreFrontId", "()Ljava/lang/String;", "STOREFRONTID_TURKEY", "STOREFRONTID_ISRAEL", "STOREFRONTID_SOUTHAFRICA", "STOREFRONTID_KOREA", "STOREFRONTID_CHINA", "STOREFRONTID_TAIWAN", "STOREFRONTID_JAPAN", "STOREFRONTID_US", "STOREFRONTID_GREECE", "STOREFRONTID_HONGKONG", "STOREFRONTID_UK", "STOREFRONTID_AUSTRALIA", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum StoreFrontID extends java.lang.Enum<com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID[] $VALUES = null;
        public static final com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID STOREFRONTID_AUSTRALIA = null;
        public static final com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID STOREFRONTID_CHINA = null;
        public static final com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID STOREFRONTID_GREECE = null;
        public static final com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID STOREFRONTID_HONGKONG = null;
        public static final com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID STOREFRONTID_ISRAEL = null;
        public static final com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID STOREFRONTID_JAPAN = null;
        public static final com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID STOREFRONTID_KOREA = null;
        public static final com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID STOREFRONTID_SOUTHAFRICA = null;
        public static final com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID STOREFRONTID_TAIWAN = null;
        public static final com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID STOREFRONTID_TURKEY = null;
        public static final com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID STOREFRONTID_UK = null;
        public static final com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID STOREFRONTID_US = null;
        private final java.lang.String storeFrontId;

        private static final /* synthetic */ com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID[] $values() {
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID r0 = com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID.STOREFRONTID_TURKEY
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID r1 = com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID.STOREFRONTID_ISRAEL
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID r2 = com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID.STOREFRONTID_SOUTHAFRICA
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID r3 = com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID.STOREFRONTID_KOREA
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID r4 = com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID.STOREFRONTID_CHINA
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID r5 = com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID.STOREFRONTID_TAIWAN
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID r6 = com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID.STOREFRONTID_JAPAN
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID r7 = com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID.STOREFRONTID_US
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID r8 = com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID.STOREFRONTID_GREECE
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID r9 = com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID.STOREFRONTID_HONGKONG
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID r10 = com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID.STOREFRONTID_UK
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID r11 = com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID.STOREFRONTID_AUSTRALIA
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID[] r0 = new com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11}
                return r0
        }

        static {
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID r0 = new com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID
                java.lang.String r1 = "143480"
                java.lang.String r2 = "STOREFRONTID_TURKEY"
                r3 = 0
                r0.<init>(r2, r3, r1)
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID.STOREFRONTID_TURKEY = r0
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID r0 = new com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID
                java.lang.String r1 = "143491"
                java.lang.String r2 = "STOREFRONTID_ISRAEL"
                r3 = 1
                r0.<init>(r2, r3, r1)
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID.STOREFRONTID_ISRAEL = r0
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID r0 = new com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID
                java.lang.String r1 = "143472"
                java.lang.String r2 = "STOREFRONTID_SOUTHAFRICA"
                r3 = 2
                r0.<init>(r2, r3, r1)
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID.STOREFRONTID_SOUTHAFRICA = r0
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID r0 = new com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID
                java.lang.String r1 = "143466"
                java.lang.String r2 = "STOREFRONTID_KOREA"
                r3 = 3
                r0.<init>(r2, r3, r1)
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID.STOREFRONTID_KOREA = r0
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID r0 = new com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID
                java.lang.String r1 = "143465"
                java.lang.String r2 = "STOREFRONTID_CHINA"
                r3 = 4
                r0.<init>(r2, r3, r1)
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID.STOREFRONTID_CHINA = r0
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID r0 = new com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID
                java.lang.String r1 = "143470"
                java.lang.String r2 = "STOREFRONTID_TAIWAN"
                r3 = 5
                r0.<init>(r2, r3, r1)
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID.STOREFRONTID_TAIWAN = r0
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID r0 = new com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID
                java.lang.String r1 = "143462"
                java.lang.String r2 = "STOREFRONTID_JAPAN"
                r3 = 6
                r0.<init>(r2, r3, r1)
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID.STOREFRONTID_JAPAN = r0
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID r0 = new com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID
                java.lang.String r1 = "143441"
                java.lang.String r2 = "STOREFRONTID_US"
                r3 = 7
                r0.<init>(r2, r3, r1)
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID.STOREFRONTID_US = r0
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID r0 = new com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID
                java.lang.String r1 = "143448"
                java.lang.String r2 = "STOREFRONTID_GREECE"
                r3 = 8
                r0.<init>(r2, r3, r1)
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID.STOREFRONTID_GREECE = r0
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID r0 = new com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID
                java.lang.String r1 = "143463"
                java.lang.String r2 = "STOREFRONTID_HONGKONG"
                r3 = 9
                r0.<init>(r2, r3, r1)
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID.STOREFRONTID_HONGKONG = r0
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID r0 = new com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID
                java.lang.String r1 = "143444"
                java.lang.String r2 = "STOREFRONTID_UK"
                r3 = 10
                r0.<init>(r2, r3, r1)
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID.STOREFRONTID_UK = r0
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID r0 = new com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID
                java.lang.String r1 = "143460"
                java.lang.String r2 = "STOREFRONTID_AUSTRALIA"
                r3 = 11
                r0.<init>(r2, r3, r1)
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID.STOREFRONTID_AUSTRALIA = r0
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID[] r0 = $values()
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID.$ENTRIES = r0
                return
        }

        private StoreFrontID(java.lang.String r1, int r2, java.lang.String r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.storeFrontId = r3
                return
        }

        public static p169hi.a<com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID> getEntries() {
                hi.a r0 = com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID.$ENTRIES
                return r0
        }

        public static com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID> r0 = com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID r1 = (com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID) r1
                return r1
        }

        public static com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID[] values() {
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID[] r0 = com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID[] r0 = (com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID[]) r0
                return r0
        }

        public final java.lang.String getStoreFrontId() {
                r0 = this;
                java.lang.String r0 = r0.storeFrontId
                return r0
        }
    }

    com.apple.android.music.storeapi.model.Account account(long r1);

    java.util.List<com.apple.android.music.storeapi.model.Account> accounts();

    com.apple.android.music.storeapi.model.Account activeAccount();

    void addAccount(com.apple.android.music.storeapi.model.Account r1);

    void clearActive();

    long dsid();

    boolean isLoggedIn();

    void markActive(com.apple.android.music.storeapi.model.Account r1);

    void removeAccount(com.apple.android.music.storeapi.model.Account r1);

    void setSignedOutDsid(long r1);

    boolean shouldSwapNameOrder();

    boolean shouldSwapNameOrder(java.lang.String r1);

    java.lang.Long signedOutDsid();

    java.lang.String userEmail();

    java.lang.String userFirstName();

    java.lang.String userInitials(java.lang.String r1);

    java.lang.String userLastName();

    java.lang.String userName(java.lang.String r1);
}
