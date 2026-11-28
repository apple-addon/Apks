package com.apple.mediaservices.amskit.metrics;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey;", "", "binding", "Lcom/apple/mediaservices/amskit/bindings/MetricsIdentifierKeyBinding;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/MetricsIdentifierKeyBinding;)V", "getBinding$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/MetricsIdentifierKeyBinding;", "key", "", "getKey", "()Ljava/lang/String;", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MetricsIdentifierKey {
    public static final com.apple.mediaservices.amskit.metrics.MetricsIdentifierKey.Companion Companion = null;
    private static final java.lang.String TAG = "MetricsIdentifierKey";
    private final com.apple.mediaservices.amskit.bindings.MetricsIdentifierKeyBinding binding;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0005J2\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0005H\u0086@¢\u0006\u0002\u0010\u0010J2\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\r\u001a\u0004\u0018\u00010\u0005H\u0086@¢\u0006\u0002\u0010\u0013J*\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey$Companion;", "", "<init>", "()V", "TAG", "", "make", "Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey;", "bag", "Lcom/apple/mediaservices/amskit/bag/Bag;", "bagNamespace", "accountIdentity", "Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;", "clientDomain", "bagService", "Lcom/apple/mediaservices/amskit/bag/BagService;", "(Lcom/apple/mediaservices/amskit/bag/BagService;Ljava/lang/String;Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "account", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "(Lcom/apple/mediaservices/amskit/bag/BagService;Ljava/lang/String;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bagDomain", "resetIntervalSeconds", "", "dsid", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public static /* synthetic */ com.apple.mediaservices.amskit.metrics.MetricsIdentifierKey make$default(com.apple.mediaservices.amskit.metrics.MetricsIdentifierKey.Companion r7, java.lang.String r8, long r9, long r11, java.lang.String r13, int r14, java.lang.Object r15) {
                r14 = r14 & 8
                if (r14 == 0) goto L5
                r13 = 0
            L5:
                r0 = r7
                r1 = r8
                r2 = r9
                r4 = r11
                r6 = r13
                com.apple.mediaservices.amskit.metrics.MetricsIdentifierKey r7 = r0.make(r1, r2, r4, r6)
                return r7
        }

        public final com.apple.mediaservices.amskit.metrics.MetricsIdentifierKey make(com.apple.mediaservices.amskit.bag.Bag r4, java.lang.String r5, com.apple.mediaservices.amskit.accounts.AccountIdentity r6, java.lang.String r7) {
                r3 = this;
                java.lang.String r3 = "bagNamespace"
                kotlin.jvm.internal.l.g(r5, r3)
                com.apple.mediaservices.amskit.metrics.MetricsIdentifierKey r3 = new com.apple.mediaservices.amskit.metrics.MetricsIdentifierKey
                com.apple.mediaservices.amskit.bindings.MetricsIdentifierKeyBinding$Companion r0 = com.apple.mediaservices.amskit.bindings.MetricsIdentifierKeyBinding.Companion
                boolean r1 = r4 instanceof com.apple.mediaservices.amskit.bag.BagImpl
                r2 = 0
                if (r1 == 0) goto L11
                com.apple.mediaservices.amskit.bag.BagImpl r4 = (com.apple.mediaservices.amskit.bag.BagImpl) r4
                goto L12
            L11:
                r4 = r2
            L12:
                if (r4 == 0) goto L18
                com.apple.mediaservices.amskit.bindings.IBag r2 = r4.getBag()
            L18:
                if (r6 != 0) goto L20
                com.apple.mediaservices.amskit.accounts.AccountIdentity$Companion r4 = com.apple.mediaservices.amskit.accounts.AccountIdentity.Companion
                com.apple.mediaservices.amskit.accounts.AccountIdentity r6 = r4.local()
            L20:
                com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r4 = r6.getNative$AMSKit_fullRelease()
                com.apple.mediaservices.amskit.bindings.MetricsIdentifierKeyBinding r4 = r0.make(r2, r5, r4, r7)
                r3.<init>(r4)
                return r3
        }

        public final com.apple.mediaservices.amskit.metrics.MetricsIdentifierKey make(java.lang.String r3, long r4, long r6, java.lang.String r8) {
                r2 = this;
                java.lang.String r2 = "bagDomain"
                kotlin.jvm.internal.l.g(r3, r2)
                com.apple.mediaservices.amskit.metrics.MetricsIdentifierKey r2 = new com.apple.mediaservices.amskit.metrics.MetricsIdentifierKey
                r0 = r4
                r4 = r3
                com.apple.mediaservices.amskit.bindings.MetricsIdentifierKeyBinding$Companion r3 = com.apple.mediaservices.amskit.bindings.MetricsIdentifierKeyBinding.Companion
                com.apple.mediaservices.amskit.bindings.Chrono$Seconds r5 = new com.apple.mediaservices.amskit.bindings.Chrono$Seconds
                r5.<init>(r0)
                com.apple.mediaservices.amskit.bindings.MetricsIdentifierKeyBinding r3 = r3.make(r4, r5, r6, r8)
                r2.<init>(r3)
                return r2
        }

        public final java.lang.Object make(com.apple.mediaservices.amskit.bag.BagService r9, java.lang.String r10, com.apple.mediaservices.amskit.accounts.AccountIdentity r11, java.lang.String r12, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.metrics.MetricsIdentifierKey> r13) {
                r8 = this;
                boolean r0 = r13 instanceof com.apple.mediaservices.amskit.metrics.MetricsIdentifierKey$Companion$make$1
                if (r0 == 0) goto L14
                r0 = r13
                com.apple.mediaservices.amskit.metrics.MetricsIdentifierKey$Companion$make$1 r0 = (com.apple.mediaservices.amskit.metrics.MetricsIdentifierKey$Companion$make$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L14
                int r1 = r1 - r2
                r0.label = r1
            L12:
                r5 = r0
                goto L1a
            L14:
                com.apple.mediaservices.amskit.metrics.MetricsIdentifierKey$Companion$make$1 r0 = new com.apple.mediaservices.amskit.metrics.MetricsIdentifierKey$Companion$make$1
                r0.<init>(r8, r13)
                goto L12
            L1a:
                java.lang.Object r8 = r5.result
                fi.a r13 = p129fi.a.COROUTINE_SUSPENDED
                int r0 = r5.label
                r1 = 1
                if (r0 == 0) goto L40
                if (r0 != r1) goto L38
                java.lang.Object r9 = r5.L$2
                r12 = r9
                java.lang.String r12 = (java.lang.String) r12
                java.lang.Object r9 = r5.L$1
                r11 = r9
                com.apple.mediaservices.amskit.accounts.AccountIdentity r11 = (com.apple.mediaservices.amskit.accounts.AccountIdentity) r11
                java.lang.Object r9 = r5.L$0
                r10 = r9
                java.lang.String r10 = (java.lang.String) r10
                p020ai.r.b(r8)
                goto L58
            L38:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L40:
                p020ai.r.b(r8)
                r5.L$0 = r10
                r5.L$1 = r11
                r5.L$2 = r12
                r5.label = r1
                r6 = 7
                r7 = 0
                r2 = 0
                r3 = 0
                r4 = 0
                r1 = r9
                java.lang.Object r8 = com.apple.mediaservices.amskit.bag.BagService.createBag$default(r1, r2, r3, r4, r5, r6, r7)
                if (r8 != r13) goto L58
                return r13
            L58:
                com.apple.mediaservices.amskit.bindings.Expected r8 = (com.apple.mediaservices.amskit.bindings.Expected) r8
                boolean r9 = r8 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
                r13 = 0
                if (r9 == 0) goto L66
                com.apple.mediaservices.amskit.bindings.Expected$Success r8 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r8
                java.lang.Object r8 = r8.getValue()
                goto L70
            L66:
                boolean r9 = r8 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
                if (r9 == 0) goto L96
                com.apple.mediaservices.amskit.bindings.Expected$Failure r8 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r8
                r8.getException()
                r8 = r13
            L70:
                boolean r9 = r8 instanceof com.apple.mediaservices.amskit.bag.BagImpl
                if (r9 == 0) goto L77
                com.apple.mediaservices.amskit.bag.BagImpl r8 = (com.apple.mediaservices.amskit.bag.BagImpl) r8
                goto L78
            L77:
                r8 = r13
            L78:
                com.apple.mediaservices.amskit.metrics.MetricsIdentifierKey r9 = new com.apple.mediaservices.amskit.metrics.MetricsIdentifierKey
                com.apple.mediaservices.amskit.bindings.MetricsIdentifierKeyBinding$Companion r0 = com.apple.mediaservices.amskit.bindings.MetricsIdentifierKeyBinding.Companion
                if (r8 == 0) goto L82
                com.apple.mediaservices.amskit.bindings.IBag r13 = r8.getBag()
            L82:
                if (r11 != 0) goto L8a
                com.apple.mediaservices.amskit.accounts.AccountIdentity$Companion r8 = com.apple.mediaservices.amskit.accounts.AccountIdentity.Companion
                com.apple.mediaservices.amskit.accounts.AccountIdentity r11 = r8.local()
            L8a:
                com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r8 = r11.getNative$AMSKit_fullRelease()
                com.apple.mediaservices.amskit.bindings.MetricsIdentifierKeyBinding r8 = r0.make(r13, r10, r8, r12)
                r9.<init>(r8)
                return r9
            L96:
                ai.n r8 = new ai.n
                r8.<init>()
                throw r8
        }

        public final java.lang.Object make(com.apple.mediaservices.amskit.bag.BagService r7, java.lang.String r8, com.apple.mediaservices.amskit.accounts.MediaAccount r9, java.lang.String r10, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.metrics.MetricsIdentifierKey> r11) {
                r6 = this;
                if (r9 == 0) goto Ld
                com.apple.mediaservices.amskit.accounts.AccountIdentity r9 = r9.getIdentity()
            L6:
                r0 = r6
                r1 = r7
                r2 = r8
                r3 = r9
                r4 = r10
                r5 = r11
                goto Lf
            Ld:
                r9 = 0
                goto L6
            Lf:
                java.lang.Object r6 = r0.make(r1, r2, r3, r4, r5)
                return r6
        }
    }

    static {
            com.apple.mediaservices.amskit.metrics.MetricsIdentifierKey$Companion r0 = new com.apple.mediaservices.amskit.metrics.MetricsIdentifierKey$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.metrics.MetricsIdentifierKey.Companion = r0
            return
    }

    public MetricsIdentifierKey(com.apple.mediaservices.amskit.bindings.MetricsIdentifierKeyBinding r2) {
            r1 = this;
            java.lang.String r0 = "binding"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.binding = r2
            return
    }

    public final com.apple.mediaservices.amskit.bindings.MetricsIdentifierKeyBinding getBinding$AMSKit_fullRelease() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MetricsIdentifierKeyBinding r0 = r0.binding
            return r0
    }

    public final java.lang.String getKey() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MetricsIdentifierKeyBinding r0 = r0.binding
            java.lang.String r0 = r0.buildKey()
            return r0
    }
}
