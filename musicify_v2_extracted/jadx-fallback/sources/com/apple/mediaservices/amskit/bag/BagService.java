package com.apple.mediaservices.amskit.bag;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \u00162\u00020\u0001:\u0005\u0017\u0018\u0019\u001a\u0016J4\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H§@¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH&¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u000fH'¢\u0006\u0004\b\u0014\u0010\u0015\u0082\u0001\u0001\u001bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001cÀ\u0006\u0001"}, d2 = {"Lcom/apple/mediaservices/amskit/bag/BagService;", "", "Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage;", "expiredDataUsage", "Lcom/apple/mediaservices/amskit/bag/BagService$AutoUpdatePolicy;", "autoUpdatePolicy", "", "permitPersistedData", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/bag/Bag;", "createBag", "(Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage;Lcom/apple/mediaservices/amskit/bag/BagService$AutoUpdatePolicy;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "", "limitedToKeys", "LQj/g;", "Lcom/apple/mediaservices/amskit/bag/BagService$BagChange;", "addChangeObserver", "(Ljava/util/Set;)LQj/g;", "", "addInvalidatedObserver", "()LQj/g;", "Companion", "ExpiredDataUsage", "AutoUpdatePolicy", "AccountSource", "BagChange", "Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface BagService {
    public static final com.apple.mediaservices.amskit.bag.BagService.Companion Companion = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lcom/apple/mediaservices/amskit/bag/BagService$AccountSource;", "", "ActiveAccount", "Lcom/apple/mediaservices/amskit/bag/BagService$AccountSource$ActiveAccount;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface AccountSource {

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/mediaservices/amskit/bag/BagService$AccountSource$ActiveAccount;", "Lcom/apple/mediaservices/amskit/bag/BagService$AccountSource;", "<init>", "()V", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class ActiveAccount implements com.apple.mediaservices.amskit.bag.BagService.AccountSource {
            public static final com.apple.mediaservices.amskit.bag.BagService.AccountSource.ActiveAccount INSTANCE = null;

            static {
                    com.apple.mediaservices.amskit.bag.BagService$AccountSource$ActiveAccount r0 = new com.apple.mediaservices.amskit.bag.BagService$AccountSource$ActiveAccount
                    r0.<init>()
                    com.apple.mediaservices.amskit.bag.BagService.AccountSource.ActiveAccount.INSTANCE = r0
                    return
            }

            private ActiveAccount() {
                    r0 = this;
                    r0.<init>()
                    return
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/apple/mediaservices/amskit/bag/BagService$AutoUpdatePolicy;", "", "<init>", "(Ljava/lang/String;I)V", "Never", "Opportunistically", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum AutoUpdatePolicy extends java.lang.Enum<com.apple.mediaservices.amskit.bag.BagService.AutoUpdatePolicy> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.mediaservices.amskit.bag.BagService.AutoUpdatePolicy[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.bag.BagService.AutoUpdatePolicy Never = null;
        public static final com.apple.mediaservices.amskit.bag.BagService.AutoUpdatePolicy Opportunistically = null;

        private static final /* synthetic */ com.apple.mediaservices.amskit.bag.BagService.AutoUpdatePolicy[] $values() {
                com.apple.mediaservices.amskit.bag.BagService$AutoUpdatePolicy r0 = com.apple.mediaservices.amskit.bag.BagService.AutoUpdatePolicy.Never
                com.apple.mediaservices.amskit.bag.BagService$AutoUpdatePolicy r1 = com.apple.mediaservices.amskit.bag.BagService.AutoUpdatePolicy.Opportunistically
                com.apple.mediaservices.amskit.bag.BagService$AutoUpdatePolicy[] r0 = new com.apple.mediaservices.amskit.bag.BagService.AutoUpdatePolicy[]{r0, r1}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.bag.BagService$AutoUpdatePolicy r0 = new com.apple.mediaservices.amskit.bag.BagService$AutoUpdatePolicy
                java.lang.String r1 = "Never"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.mediaservices.amskit.bag.BagService.AutoUpdatePolicy.Never = r0
                com.apple.mediaservices.amskit.bag.BagService$AutoUpdatePolicy r0 = new com.apple.mediaservices.amskit.bag.BagService$AutoUpdatePolicy
                java.lang.String r1 = "Opportunistically"
                r2 = 1
                r0.<init>(r1, r2)
                com.apple.mediaservices.amskit.bag.BagService.AutoUpdatePolicy.Opportunistically = r0
                com.apple.mediaservices.amskit.bag.BagService$AutoUpdatePolicy[] r0 = $values()
                com.apple.mediaservices.amskit.bag.BagService.AutoUpdatePolicy.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.bag.BagService.AutoUpdatePolicy.$ENTRIES = r0
                return
        }

        private AutoUpdatePolicy(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static p169hi.a<com.apple.mediaservices.amskit.bag.BagService.AutoUpdatePolicy> getEntries() {
                hi.a r0 = com.apple.mediaservices.amskit.bag.BagService.AutoUpdatePolicy.$ENTRIES
                return r0
        }

        public static com.apple.mediaservices.amskit.bag.BagService.AutoUpdatePolicy valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.bag.BagService$AutoUpdatePolicy> r0 = com.apple.mediaservices.amskit.bag.BagService.AutoUpdatePolicy.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.bag.BagService$AutoUpdatePolicy r1 = (com.apple.mediaservices.amskit.bag.BagService.AutoUpdatePolicy) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.bag.BagService.AutoUpdatePolicy[] values() {
                com.apple.mediaservices.amskit.bag.BagService$AutoUpdatePolicy[] r0 = com.apple.mediaservices.amskit.bag.BagService.AutoUpdatePolicy.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.bag.BagService$AutoUpdatePolicy[] r0 = (com.apple.mediaservices.amskit.bag.BagService.AutoUpdatePolicy[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/apple/mediaservices/amskit/bag/BagService$BagChange;", "", "changedKeys", "", "", "bagService", "Lcom/apple/mediaservices/amskit/bag/BagService;", "<init>", "(Ljava/util/Set;Lcom/apple/mediaservices/amskit/bag/BagService;)V", "getChangedKeys", "()Ljava/util/Set;", "getBagService", "()Lcom/apple/mediaservices/amskit/bag/BagService;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class BagChange {
        private final com.apple.mediaservices.amskit.bag.BagService bagService;
        private final java.util.Set<java.lang.String> changedKeys;

        public BagChange(java.util.Set<java.lang.String> r2, com.apple.mediaservices.amskit.bag.BagService r3) {
                r1 = this;
                java.lang.String r0 = "changedKeys"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "bagService"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.<init>()
                r1.changedKeys = r2
                r1.bagService = r3
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amskit.bag.BagService.BagChange copy$default(com.apple.mediaservices.amskit.bag.BagService.BagChange r0, java.util.Set r1, com.apple.mediaservices.amskit.bag.BagService r2, int r3, java.lang.Object r4) {
                r4 = r3 & 1
                if (r4 == 0) goto L6
                java.util.Set<java.lang.String> r1 = r0.changedKeys
            L6:
                r3 = r3 & 2
                if (r3 == 0) goto Lc
                com.apple.mediaservices.amskit.bag.BagService r2 = r0.bagService
            Lc:
                com.apple.mediaservices.amskit.bag.BagService$BagChange r0 = r0.copy(r1, r2)
                return r0
        }

        public final java.util.Set<java.lang.String> component1() {
                r0 = this;
                java.util.Set<java.lang.String> r0 = r0.changedKeys
                return r0
        }

        public final com.apple.mediaservices.amskit.bag.BagService component2() {
                r0 = this;
                com.apple.mediaservices.amskit.bag.BagService r0 = r0.bagService
                return r0
        }

        public final com.apple.mediaservices.amskit.bag.BagService.BagChange copy(java.util.Set<java.lang.String> r1, com.apple.mediaservices.amskit.bag.BagService r2) {
                r0 = this;
                java.lang.String r0 = "changedKeys"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "bagService"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.bag.BagService$BagChange r0 = new com.apple.mediaservices.amskit.bag.BagService$BagChange
                r0.<init>(r1, r2)
                return r0
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.mediaservices.amskit.bag.BagService.BagChange
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.mediaservices.amskit.bag.BagService$BagChange r5 = (com.apple.mediaservices.amskit.bag.BagService.BagChange) r5
                java.util.Set<java.lang.String> r1 = r4.changedKeys
                java.util.Set<java.lang.String> r3 = r5.changedKeys
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L17
                return r2
            L17:
                com.apple.mediaservices.amskit.bag.BagService r4 = r4.bagService
                com.apple.mediaservices.amskit.bag.BagService r5 = r5.bagService
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L22
                return r2
            L22:
                return r0
        }

        public final com.apple.mediaservices.amskit.bag.BagService getBagService() {
                r0 = this;
                com.apple.mediaservices.amskit.bag.BagService r0 = r0.bagService
                return r0
        }

        public final java.util.Set<java.lang.String> getChangedKeys() {
                r0 = this;
                java.util.Set<java.lang.String> r0 = r0.changedKeys
                return r0
        }

        public int hashCode() {
                r1 = this;
                java.util.Set<java.lang.String> r0 = r1.changedKeys
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                com.apple.mediaservices.amskit.bag.BagService r1 = r1.bagService
                int r1 = r1.hashCode()
                int r1 = r1 + r0
                return r1
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "BagChange(changedKeys="
                r0.<init>(r1)
                java.util.Set<java.lang.String> r1 = r2.changedKeys
                r0.append(r1)
                java.lang.String r1 = ", bagService="
                r0.append(r1)
                com.apple.mediaservices.amskit.bag.BagService r2 = r2.bagService
                r0.append(r2)
                r2 = 41
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0086\u0002J5\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0086\u0002J3\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\u0011\u001a\u00020\u0012H\u0087\u0002J\r\u0010\u0013\u001a\u00020\u0014H\u0000¢\u0006\u0002\b\u0015¨\u0006\u0016"}, d2 = {"Lcom/apple/mediaservices/amskit/bag/BagService$Companion;", "", "<init>", "()V", "invoke", "Lcom/apple/mediaservices/amskit/bag/BagService;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "bundleInfo", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "accountSource", "Lcom/apple/mediaservices/amskit/bag/BagService$AccountSource;", "profile", "", "profileVersion", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "json", "expirationTime", "Ljava/util/Date;", "clearCache", "", "clearCache$AMSKit_fullRelease", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ com.apple.mediaservices.amskit.bag.BagService.Companion $$INSTANCE = null;

        static {
                com.apple.mediaservices.amskit.bag.BagService$Companion r0 = new com.apple.mediaservices.amskit.bag.BagService$Companion
                r0.<init>()
                com.apple.mediaservices.amskit.bag.BagService.Companion.$$INSTANCE = r0
                return
        }

        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amskit.bag.BagService invoke$default(com.apple.mediaservices.amskit.bag.BagService.Companion r0, com.apple.mediaservices.amskit.AMSKit r1, com.apple.mediaservices.amskit.AndroidBundleInfo r2, com.apple.mediaservices.amskit.bag.BagService.AccountSource r3, int r4, java.lang.Object r5) {
                r5 = r4 & 2
                if (r5 == 0) goto L8
                com.apple.mediaservices.amskit.AndroidBundleInfo r2 = r1.getBundleInfo()
            L8:
                r4 = r4 & 4
                if (r4 == 0) goto Le
                com.apple.mediaservices.amskit.bag.BagService$AccountSource$ActiveAccount r3 = com.apple.mediaservices.amskit.bag.BagService.AccountSource.ActiveAccount.INSTANCE
            Le:
                com.apple.mediaservices.amskit.bag.BagService r0 = r0.invoke(r1, r2, r3)
                return r0
        }

        public static /* synthetic */ com.apple.mediaservices.amskit.bag.BagService invoke$default(com.apple.mediaservices.amskit.bag.BagService.Companion r6, com.apple.mediaservices.amskit.AMSKit r7, java.lang.String r8, java.lang.String r9, com.apple.mediaservices.amskit.AndroidBundleInfo r10, com.apple.mediaservices.amskit.bag.BagService.AccountSource r11, int r12, java.lang.Object r13) {
                r13 = r12 & 8
                if (r13 == 0) goto L8
                com.apple.mediaservices.amskit.AndroidBundleInfo r10 = r7.getBundleInfo()
            L8:
                r4 = r10
                r10 = r12 & 16
                if (r10 == 0) goto Lf
                com.apple.mediaservices.amskit.bag.BagService$AccountSource$ActiveAccount r11 = com.apple.mediaservices.amskit.bag.BagService.AccountSource.ActiveAccount.INSTANCE
            Lf:
                r0 = r6
                r1 = r7
                r2 = r8
                r3 = r9
                r5 = r11
                com.apple.mediaservices.amskit.bag.BagService r6 = r0.invoke(r1, r2, r3, r4, r5)
                return r6
        }

        public static /* synthetic */ com.apple.mediaservices.amskit.bindings.Expected invoke$default(com.apple.mediaservices.amskit.bag.BagService.Companion r2, com.apple.mediaservices.amskit.AMSKit r3, java.lang.String r4, com.apple.mediaservices.amskit.AndroidBundleInfo r5, java.util.Date r6, int r7, java.lang.Object r8) {
                r8 = r7 & 4
                if (r8 == 0) goto L8
                com.apple.mediaservices.amskit.AndroidBundleInfo r5 = r3.getBundleInfo()
            L8:
                r7 = r7 & 8
                if (r7 == 0) goto L27
                java.util.Date r6 = new java.util.Date
                r6.<init>()
                long r7 = r6.getTime()
                int r0 = Hj.a.f6551d
                Hj.c r0 = Hj.c.SECONDS
                r1 = 10
                long r0 = Gj.C1149a.u(r1, r0)
                long r0 = Hj.a.n(r0)
                long r0 = r0 + r7
                r6.setTime(r0)
            L27:
                com.apple.mediaservices.amskit.bindings.Expected r2 = r2.invoke(r3, r4, r5, r6)
                return r2
        }

        public final void clearCache$AMSKit_fullRelease() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.BagService.clearCache()
                return
        }

        public final com.apple.mediaservices.amskit.bag.BagService invoke(com.apple.mediaservices.amskit.AMSKit r8, com.apple.mediaservices.amskit.AndroidBundleInfo r9, com.apple.mediaservices.amskit.bag.BagService.AccountSource r10) {
                r7 = this;
                java.lang.String r0 = "amsKit"
                kotlin.jvm.internal.l.g(r8, r0)
                java.lang.String r0 = "bundleInfo"
                kotlin.jvm.internal.l.g(r9, r0)
                java.lang.String r0 = "accountSource"
                kotlin.jvm.internal.l.g(r10, r0)
                com.apple.mediaservices.amskit.AndroidBundleInfo$BagProfile r0 = r9.getBagProfile()
                if (r0 == 0) goto L2c
                java.lang.String r3 = r0.name
                java.lang.String r1 = "name"
                kotlin.jvm.internal.l.f(r3, r1)
                java.lang.String r4 = r0.version
                java.lang.String r0 = "version"
                kotlin.jvm.internal.l.f(r4, r0)
                r1 = r7
                r2 = r8
                r5 = r9
                r6 = r10
                com.apple.mediaservices.amskit.bag.BagService r7 = r1.invoke(r2, r3, r4, r5, r6)
                return r7
            L2c:
                java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
                java.lang.String r8 = "Bag profile was null"
                r7.<init>(r8)
                throw r7
        }

        public final com.apple.mediaservices.amskit.bag.BagService invoke(com.apple.mediaservices.amskit.AMSKit r1, java.lang.String r2, java.lang.String r3, com.apple.mediaservices.amskit.AndroidBundleInfo r4, com.apple.mediaservices.amskit.bag.BagService.AccountSource r5) {
                r0 = this;
                java.lang.String r0 = "amsKit"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "profile"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "profileVersion"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "bundleInfo"
                kotlin.jvm.internal.l.g(r4, r0)
                java.lang.String r0 = "accountSource"
                kotlin.jvm.internal.l.g(r5, r0)
                com.apple.mediaservices.amskit.bag.BagServiceImpl r0 = new com.apple.mediaservices.amskit.bag.BagServiceImpl
                r0.<init>(r1, r2, r3, r4)
                return r0
        }

        public final com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.bag.BagService> invoke(com.apple.mediaservices.amskit.AMSKit r1, java.lang.String r2, com.apple.mediaservices.amskit.AndroidBundleInfo r3, java.util.Date r4) {
                r0 = this;
                java.lang.String r0 = "amsKit"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "json"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "bundleInfo"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "expirationTime"
                kotlin.jvm.internal.l.g(r4, r0)
                com.apple.mediaservices.amskit.bindings.Session r0 = r1.getSessionOrThrow()
                com.apple.mediaservices.amskit.bindings.BundleInfoWrapper$Companion r1 = com.apple.mediaservices.amskit.bindings.BundleInfoWrapper.Companion
                com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r1 = r1.invoke(r3)
                com.apple.mediaservices.amskit.bindings.Chrono$TimePoint r3 = new com.apple.mediaservices.amskit.bindings.Chrono$TimePoint
                r3.<init>(r4)
                com.apple.mediaservices.amskit.bindings.ExpectedBagService r0 = com.apple.mediaservices.amskit.bag.BagImpl.Helpers.bagFromString(r0, r1, r2, r3)
                com.apple.mediaservices.amskit.bindings.Expected r0 = r0.toExpected()
                boolean r1 = r0 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
                if (r1 == 0) goto L46
                com.apple.mediaservices.amskit.bindings.Expected$Success r0 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r0
                java.lang.Object r0 = r0.getValue()
                com.apple.mediaservices.amskit.bindings.BagService r0 = (com.apple.mediaservices.amskit.bindings.BagService) r0
                com.apple.mediaservices.amskit.bindings.Expected$Companion r1 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                com.apple.mediaservices.amskit.bag.BagServiceImpl r2 = new com.apple.mediaservices.amskit.bag.BagServiceImpl
                kotlin.jvm.internal.l.d(r0)
                r2.<init>(r0)
                com.apple.mediaservices.amskit.bindings.Expected r0 = r1.success(r2)
                return r0
            L46:
                boolean r1 = r0 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
                if (r1 == 0) goto L57
                com.apple.mediaservices.amskit.bindings.Expected$Failure r0 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r0
                com.apple.mediaservices.amskit.AMSException r0 = r0.getException()
                com.apple.mediaservices.amskit.bindings.Expected$Companion r1 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                com.apple.mediaservices.amskit.bindings.Expected r0 = r1.failure(r0)
                return r0
            L57:
                ai.n r0 = new ai.n
                r0.<init>()
                throw r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage;", "", "NotPermitted", "Permitted", "permittedWithMaxExpirationDuration", "Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage$NotPermitted;", "Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage$Permitted;", "Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage$permittedWithMaxExpirationDuration;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface ExpiredDataUsage {

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage$NotPermitted;", "Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage;", "<init>", "()V", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class NotPermitted implements com.apple.mediaservices.amskit.bag.BagService.ExpiredDataUsage {
            public static final com.apple.mediaservices.amskit.bag.BagService.ExpiredDataUsage.NotPermitted INSTANCE = null;

            static {
                    com.apple.mediaservices.amskit.bag.BagService$ExpiredDataUsage$NotPermitted r0 = new com.apple.mediaservices.amskit.bag.BagService$ExpiredDataUsage$NotPermitted
                    r0.<init>()
                    com.apple.mediaservices.amskit.bag.BagService.ExpiredDataUsage.NotPermitted.INSTANCE = r0
                    return
            }

            private NotPermitted() {
                    r0 = this;
                    r0.<init>()
                    return
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage$Permitted;", "Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage;", "<init>", "()V", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Permitted implements com.apple.mediaservices.amskit.bag.BagService.ExpiredDataUsage {
            public static final com.apple.mediaservices.amskit.bag.BagService.ExpiredDataUsage.Permitted INSTANCE = null;

            static {
                    com.apple.mediaservices.amskit.bag.BagService$ExpiredDataUsage$Permitted r0 = new com.apple.mediaservices.amskit.bag.BagService$ExpiredDataUsage$Permitted
                    r0.<init>()
                    com.apple.mediaservices.amskit.bag.BagService.ExpiredDataUsage.Permitted.INSTANCE = r0
                    return
            }

            private Permitted() {
                    r0 = this;
                    r0.<init>()
                    return
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0007¨\u0006\u0019"}, d2 = {"Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage$permittedWithMaxExpirationDuration;", "Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage;", "LHj/a;", "maxExpirationDuration", "<init>", "(JLkotlin/jvm/internal/g;)V", "component1-UwyO8pc", "()J", "component1", "copy-LRDsOJo", "(J)Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage$permittedWithMaxExpirationDuration;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getMaxExpirationDuration-UwyO8pc", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class permittedWithMaxExpirationDuration implements com.apple.mediaservices.amskit.bag.BagService.ExpiredDataUsage {
            private final long maxExpirationDuration;

            private permittedWithMaxExpirationDuration(long r1) {
                    r0 = this;
                    r0.<init>()
                    r0.maxExpirationDuration = r1
                    return
            }

            public /* synthetic */ permittedWithMaxExpirationDuration(long r1, kotlin.jvm.internal.C5263g r3) {
                    r0 = this;
                    r0.<init>(r1)
                    return
            }

            /* JADX INFO: renamed from: copy-LRDsOJo$default, reason: not valid java name */
            public static /* synthetic */ com.apple.mediaservices.amskit.bag.BagService.ExpiredDataUsage.permittedWithMaxExpirationDuration m203copyLRDsOJo$default(com.apple.mediaservices.amskit.bag.BagService.ExpiredDataUsage.permittedWithMaxExpirationDuration r0, long r1, int r3, java.lang.Object r4) {
                    r3 = r3 & 1
                    if (r3 == 0) goto L6
                    long r1 = r0.maxExpirationDuration
                L6:
                    com.apple.mediaservices.amskit.bag.BagService$ExpiredDataUsage$permittedWithMaxExpirationDuration r0 = r0.m205copyLRDsOJo(r1)
                    return r0
            }

            /* JADX INFO: renamed from: component1-UwyO8pc, reason: not valid java name */
            public final long m204component1UwyO8pc() {
                    r2 = this;
                    long r0 = r2.maxExpirationDuration
                    return r0
            }

            /* JADX INFO: renamed from: copy-LRDsOJo, reason: not valid java name */
            public final com.apple.mediaservices.amskit.bag.BagService.ExpiredDataUsage.permittedWithMaxExpirationDuration m205copyLRDsOJo(long r2) {
                    r1 = this;
                    com.apple.mediaservices.amskit.bag.BagService$ExpiredDataUsage$permittedWithMaxExpirationDuration r1 = new com.apple.mediaservices.amskit.bag.BagService$ExpiredDataUsage$permittedWithMaxExpirationDuration
                    r0 = 0
                    r1.<init>(r2, r0)
                    return r1
            }

            public boolean equals(java.lang.Object r6) {
                    r5 = this;
                    r0 = 1
                    if (r5 != r6) goto L4
                    return r0
                L4:
                    boolean r1 = r6 instanceof com.apple.mediaservices.amskit.bag.BagService.ExpiredDataUsage.permittedWithMaxExpirationDuration
                    r2 = 0
                    if (r1 != 0) goto La
                    return r2
                La:
                    com.apple.mediaservices.amskit.bag.BagService$ExpiredDataUsage$permittedWithMaxExpirationDuration r6 = (com.apple.mediaservices.amskit.bag.BagService.ExpiredDataUsage.permittedWithMaxExpirationDuration) r6
                    long r3 = r5.maxExpirationDuration
                    long r5 = r6.maxExpirationDuration
                    int r1 = Hj.a.f6551d
                    int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                    if (r5 != 0) goto L17
                    return r0
                L17:
                    return r2
            }

            /* JADX INFO: renamed from: getMaxExpirationDuration-UwyO8pc, reason: not valid java name */
            public final long m206getMaxExpirationDurationUwyO8pc() {
                    r2 = this;
                    long r0 = r2.maxExpirationDuration
                    return r0
            }

            public int hashCode() {
                    r2 = this;
                    long r0 = r2.maxExpirationDuration
                    int r2 = Hj.a.f6551d
                    int r2 = java.lang.Long.hashCode(r0)
                    return r2
            }

            public java.lang.String toString() {
                    r3 = this;
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    java.lang.String r1 = "permittedWithMaxExpirationDuration(maxExpirationDuration="
                    r0.<init>(r1)
                    long r1 = r3.maxExpirationDuration
                    java.lang.String r3 = Hj.a.u(r1)
                    r0.append(r3)
                    r3 = 41
                    r0.append(r3)
                    java.lang.String r3 = r0.toString()
                    return r3
            }
        }
    }

    static {
            com.apple.mediaservices.amskit.bag.BagService$Companion r0 = com.apple.mediaservices.amskit.bag.BagService.Companion.$$INSTANCE
            com.apple.mediaservices.amskit.bag.BagService.Companion = r0
            return
    }

    static /* synthetic */ Qj.InterfaceC1832g addChangeObserver$default(com.apple.mediaservices.amskit.bag.BagService r0, java.util.Set r1, int r2, java.lang.Object r3) {
            if (r3 != 0) goto Lc
            r2 = r2 & 1
            if (r2 == 0) goto L7
            r1 = 0
        L7:
            Qj.g r0 = r0.addChangeObserver(r1)
            return r0
        Lc:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: addChangeObserver"
            r0.<init>(r1)
            throw r0
    }

    static /* synthetic */ java.lang.Object createBag$default(com.apple.mediaservices.amskit.bag.BagService r0, com.apple.mediaservices.amskit.bag.BagService.ExpiredDataUsage r1, com.apple.mediaservices.amskit.bag.BagService.AutoUpdatePolicy r2, boolean r3, kotlin.coroutines.Continuation r4, int r5, java.lang.Object r6) {
            if (r6 != 0) goto L18
            r6 = r5 & 1
            if (r6 == 0) goto L8
            com.apple.mediaservices.amskit.bag.BagService$ExpiredDataUsage$NotPermitted r1 = com.apple.mediaservices.amskit.bag.BagService.ExpiredDataUsage.NotPermitted.INSTANCE
        L8:
            r6 = r5 & 2
            if (r6 == 0) goto Le
            com.apple.mediaservices.amskit.bag.BagService$AutoUpdatePolicy r2 = com.apple.mediaservices.amskit.bag.BagService.AutoUpdatePolicy.Never
        Le:
            r5 = r5 & 4
            if (r5 == 0) goto L13
            r3 = 1
        L13:
            java.lang.Object r0 = r0.createBag(r1, r2, r3, r4)
            return r0
        L18:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: createBag"
            r0.<init>(r1)
            throw r0
    }

    Qj.InterfaceC1832g<com.apple.mediaservices.amskit.bag.BagService.BagChange> addChangeObserver(java.util.Set<java.lang.String> r1);

    Qj.InterfaceC1832g<kotlin.Unit> addInvalidatedObserver();

    java.lang.Object createBag(com.apple.mediaservices.amskit.bag.BagService.ExpiredDataUsage r1, com.apple.mediaservices.amskit.bag.BagService.AutoUpdatePolicy r2, boolean r3, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.bag.Bag>> r4);
}
