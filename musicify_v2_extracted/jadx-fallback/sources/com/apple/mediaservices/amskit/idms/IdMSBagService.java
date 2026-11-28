package com.apple.mediaservices.amskit.idms;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\nJ\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0086@¢\u0006\u0002\u0010\u0010J\u0006\u0010\u0011\u001a\u00020\tR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/apple/mediaservices/amskit/idms/IdMSBagService;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;)V", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "environment", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;", "getStaticBag", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/idms/IdMSStaticBag;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getEnvironment", "Environment", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class IdMSBagService {
    private final com.apple.mediaservices.amskit.bindings.IdMSBagService internal;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u000b\u001a\u00020\fH\u0000¢\u0006\u0002\b\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000f"}, d2 = {"Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;", "", "value", "", "<init>", "(Ljava/lang/String;IB)V", "getValue", "()B", "Production", "QA1", "QA2", "toNative", "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Environment;", "toNative$AMSKit_fullRelease", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum Environment extends java.lang.Enum<com.apple.mediaservices.amskit.idms.IdMSBagService.Environment> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.mediaservices.amskit.idms.IdMSBagService.Environment[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.idms.IdMSBagService.Environment.Companion Companion = null;
        public static final com.apple.mediaservices.amskit.idms.IdMSBagService.Environment Production = null;
        public static final com.apple.mediaservices.amskit.idms.IdMSBagService.Environment QA1 = null;
        public static final com.apple.mediaservices.amskit.idms.IdMSBagService.Environment QA2 = null;
        private final byte value;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment$Companion;", "", "<init>", "()V", "fromValue", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;", "value", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

            public final com.apple.mediaservices.amskit.idms.IdMSBagService.Environment fromValue(byte r2) {
                    r1 = this;
                    if (r2 == 0) goto L1a
                    r1 = 1
                    if (r2 == r1) goto L17
                    r1 = 2
                    if (r2 != r1) goto Lb
                    com.apple.mediaservices.amskit.idms.IdMSBagService$Environment r1 = com.apple.mediaservices.amskit.idms.IdMSBagService.Environment.QA2
                    return r1
                Lb:
                    java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                    java.lang.String r0 = "Unknown environment value: "
                    java.lang.String r2 = F9.c.a(r2, r0)
                    r1.<init>(r2)
                    throw r1
                L17:
                    com.apple.mediaservices.amskit.idms.IdMSBagService$Environment r1 = com.apple.mediaservices.amskit.idms.IdMSBagService.Environment.QA1
                    return r1
                L1a:
                    com.apple.mediaservices.amskit.idms.IdMSBagService$Environment r1 = com.apple.mediaservices.amskit.idms.IdMSBagService.Environment.Production
                    return r1
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

            static {
                    com.apple.mediaservices.amskit.idms.IdMSBagService$Environment[] r0 = com.apple.mediaservices.amskit.idms.IdMSBagService.Environment.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.apple.mediaservices.amskit.idms.IdMSBagService$Environment r1 = com.apple.mediaservices.amskit.idms.IdMSBagService.Environment.Production     // Catch: java.lang.NoSuchFieldError -> L10
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r2 = 1
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    com.apple.mediaservices.amskit.idms.IdMSBagService$Environment r1 = com.apple.mediaservices.amskit.idms.IdMSBagService.Environment.QA1     // Catch: java.lang.NoSuchFieldError -> L19
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r2 = 2
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    com.apple.mediaservices.amskit.idms.IdMSBagService$Environment r1 = com.apple.mediaservices.amskit.idms.IdMSBagService.Environment.QA2     // Catch: java.lang.NoSuchFieldError -> L22
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                    r2 = 3
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
                L22:
                    com.apple.mediaservices.amskit.idms.IdMSBagService.Environment.WhenMappings.$EnumSwitchMapping$0 = r0
                    return
            }
        }

        private static final /* synthetic */ com.apple.mediaservices.amskit.idms.IdMSBagService.Environment[] $values() {
                com.apple.mediaservices.amskit.idms.IdMSBagService$Environment r0 = com.apple.mediaservices.amskit.idms.IdMSBagService.Environment.Production
                com.apple.mediaservices.amskit.idms.IdMSBagService$Environment r1 = com.apple.mediaservices.amskit.idms.IdMSBagService.Environment.QA1
                com.apple.mediaservices.amskit.idms.IdMSBagService$Environment r2 = com.apple.mediaservices.amskit.idms.IdMSBagService.Environment.QA2
                com.apple.mediaservices.amskit.idms.IdMSBagService$Environment[] r0 = new com.apple.mediaservices.amskit.idms.IdMSBagService.Environment[]{r0, r1, r2}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.idms.IdMSBagService$Environment r0 = new com.apple.mediaservices.amskit.idms.IdMSBagService$Environment
                java.lang.String r1 = "Production"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.idms.IdMSBagService.Environment.Production = r0
                com.apple.mediaservices.amskit.idms.IdMSBagService$Environment r0 = new com.apple.mediaservices.amskit.idms.IdMSBagService$Environment
                java.lang.String r1 = "QA1"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.idms.IdMSBagService.Environment.QA1 = r0
                com.apple.mediaservices.amskit.idms.IdMSBagService$Environment r0 = new com.apple.mediaservices.amskit.idms.IdMSBagService$Environment
                java.lang.String r1 = "QA2"
                r2 = 2
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.idms.IdMSBagService.Environment.QA2 = r0
                com.apple.mediaservices.amskit.idms.IdMSBagService$Environment[] r0 = $values()
                com.apple.mediaservices.amskit.idms.IdMSBagService.Environment.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.idms.IdMSBagService.Environment.$ENTRIES = r0
                com.apple.mediaservices.amskit.idms.IdMSBagService$Environment$Companion r0 = new com.apple.mediaservices.amskit.idms.IdMSBagService$Environment$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.mediaservices.amskit.idms.IdMSBagService.Environment.Companion = r0
                return
        }

        private Environment(java.lang.String r1, int r2, byte r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static p169hi.a<com.apple.mediaservices.amskit.idms.IdMSBagService.Environment> getEntries() {
                hi.a r0 = com.apple.mediaservices.amskit.idms.IdMSBagService.Environment.$ENTRIES
                return r0
        }

        public static com.apple.mediaservices.amskit.idms.IdMSBagService.Environment valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.idms.IdMSBagService$Environment> r0 = com.apple.mediaservices.amskit.idms.IdMSBagService.Environment.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.idms.IdMSBagService$Environment r1 = (com.apple.mediaservices.amskit.idms.IdMSBagService.Environment) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.idms.IdMSBagService.Environment[] values() {
                com.apple.mediaservices.amskit.idms.IdMSBagService$Environment[] r0 = com.apple.mediaservices.amskit.idms.IdMSBagService.Environment.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.idms.IdMSBagService$Environment[] r0 = (com.apple.mediaservices.amskit.idms.IdMSBagService.Environment[]) r0
                return r0
        }

        public final byte getValue() {
                r0 = this;
                byte r0 = r0.value
                return r0
        }

        public final com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Environment toNative$AMSKit_fullRelease() {
                r1 = this;
                int[] r0 = com.apple.mediaservices.amskit.idms.IdMSBagService.Environment.WhenMappings.$EnumSwitchMapping$0
                int r1 = r1.ordinal()
                r1 = r0[r1]
                r0 = 1
                if (r1 == r0) goto L1d
                r0 = 2
                if (r1 == r0) goto L1a
                r0 = 3
                if (r1 != r0) goto L14
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Environment r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Environment.QA2
                return r1
            L14:
                ai.n r1 = new ai.n
                r1.<init>()
                throw r1
            L1a:
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Environment r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Environment.QA1
                return r1
            L1d:
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Environment r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Environment.Production
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.idms.IdMSBagService$getStaticBag$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.idms.IdMSBagService", f = "IdMSBagService.kt", l = {22}, m = "getStaticBag")
    public static final class AnonymousClass1 extends p150gi.c {
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.idms.IdMSBagService this$0;

        public AnonymousClass1(com.apple.mediaservices.amskit.idms.IdMSBagService r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.idms.IdMSBagService.AnonymousClass1> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.mediaservices.amskit.idms.IdMSBagService r2 = r1.this$0
                java.lang.Object r1 = r2.getStaticBag(r1)
                return r1
        }
    }

    public IdMSBagService(com.apple.mediaservices.amskit.AMSKit r2, com.apple.mediaservices.amskit.idms.IdMSBagService.Environment r3) {
            r1 = this;
            java.lang.String r0 = "amsKit"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "environment"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amskit.bindings.Session r2 = r2.getSessionOrThrow()
            byte r3 = r3.getValue()
            com.apple.mediaservices.amskit.bindings.IdMSBagService r2 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.createIdMSBagService(r2, r3)
            java.lang.String r3 = "createIdMSBagService(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            r1.<init>(r2)
            return
    }

    public IdMSBagService(com.apple.mediaservices.amskit.bindings.IdMSBagService r2) {
            r1 = this;
            java.lang.String r0 = "internal"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.internal = r2
            return
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.idms.IdMSStaticBag a(com.apple.mediaservices.amskit.bindings.IdMSStaticBag r0) {
            com.apple.mediaservices.amskit.idms.IdMSStaticBag r0 = getStaticBag$lambda$0(r0)
            return r0
    }

    private static final com.apple.mediaservices.amskit.idms.IdMSStaticBag getStaticBag$lambda$0(com.apple.mediaservices.amskit.bindings.IdMSStaticBag r1) {
            com.apple.mediaservices.amskit.idms.IdMSStaticBag r0 = new com.apple.mediaservices.amskit.idms.IdMSStaticBag
            kotlin.jvm.internal.l.d(r1)
            r0.<init>(r1)
            return r0
    }

    public final com.apple.mediaservices.amskit.idms.IdMSBagService.Environment getEnvironment() {
            r1 = this;
            com.apple.mediaservices.amskit.idms.IdMSBagService$Environment$Companion r0 = com.apple.mediaservices.amskit.idms.IdMSBagService.Environment.Companion
            com.apple.mediaservices.amskit.bindings.IdMSBagService r1 = r1.internal
            byte r1 = r1.getEnvironment()
            com.apple.mediaservices.amskit.idms.IdMSBagService$Environment r1 = r0.fromValue(r1)
            return r1
    }

    public final com.apple.mediaservices.amskit.bindings.IdMSBagService getInternal$AMSKit_fullRelease() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.IdMSBagService r0 = r0.internal
            return r0
    }

    public final java.lang.Object getStaticBag(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.idms.IdMSStaticBag>> r5) {
            r4 = this;
            boolean r0 = r5 instanceof com.apple.mediaservices.amskit.idms.IdMSBagService.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            com.apple.mediaservices.amskit.idms.IdMSBagService$getStaticBag$1 r0 = (com.apple.mediaservices.amskit.idms.IdMSBagService.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.idms.IdMSBagService$getStaticBag$1 r0 = new com.apple.mediaservices.amskit.idms.IdMSBagService$getStaticBag$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r5)
            goto L43
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r5)
            com.apple.mediaservices.amskit.bindings.IdMSBagService r5 = r4.internal
            com.apple.mediaservices.amskit.bindings.IdMSStaticBagTask r5 = r5.getConfiguration()
            com.apple.mediaservices.amskit.bindings.IdMSBagService r4 = r4.internal
            r0.label = r3
            java.lang.Object r5 = r5.await(r4, r0)
            if (r5 != r1) goto L43
            return r1
        L43:
            com.apple.mediaservices.amskit.bindings.Expected r5 = (com.apple.mediaservices.amskit.bindings.Expected) r5
            I.W0 r4 = new I.W0
            r0 = 5
            r4.<init>(r0)
            com.apple.mediaservices.amskit.bindings.Expected r4 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r5, r4)
            return r4
    }
}
