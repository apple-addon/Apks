package com.apple.android.music;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class U0 implements p512z6.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f38224a;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<com.apple.android.music.U0.a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.U0.a[] $VALUES = null;
        public static final com.apple.android.music.U0.a DEVICE_FPGUID = null;
        public static final com.apple.android.music.U0.a DEVICE_ID = null;
        public static final com.apple.android.music.U0.a DSID = null;
        public static final com.apple.android.music.U0.a HAS_ACCOUNT = null;
        public static final com.apple.android.music.U0.a STOREFRONT_ID = null;
        private final int key;

        static {
                com.apple.android.music.U0$a r0 = new com.apple.android.music.U0$a
                java.lang.String r1 = "DSID"
                r2 = 0
                r3 = 1
                r0.<init>(r1, r2, r3)
                com.apple.android.music.U0.a.DSID = r0
                com.apple.android.music.U0$a r1 = new com.apple.android.music.U0$a
                java.lang.String r2 = "DEVICE_ID"
                r4 = 2
                r1.<init>(r2, r3, r4)
                com.apple.android.music.U0.a.DEVICE_ID = r1
                com.apple.android.music.U0$a r2 = new com.apple.android.music.U0$a
                java.lang.String r3 = "DEVICE_FPGUID"
                r5 = 3
                r2.<init>(r3, r4, r5)
                com.apple.android.music.U0.a.DEVICE_FPGUID = r2
                com.apple.android.music.U0$a r3 = new com.apple.android.music.U0$a
                java.lang.String r4 = "HAS_ACCOUNT"
                r6 = 4
                r3.<init>(r4, r5, r6)
                com.apple.android.music.U0.a.HAS_ACCOUNT = r3
                com.apple.android.music.U0$a r4 = new com.apple.android.music.U0$a
                java.lang.String r5 = "STOREFRONT_ID"
                r7 = 5
                r4.<init>(r5, r6, r7)
                com.apple.android.music.U0.a.STOREFRONT_ID = r4
                com.apple.android.music.U0$a[] r0 = new com.apple.android.music.U0.a[]{r0, r1, r2, r3, r4}
                com.apple.android.music.U0.a.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.U0.a.$ENTRIES = r0
                return
        }

        public a(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.key = r3
                return
        }

        public static com.apple.android.music.U0.a valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.U0$a> r0 = com.apple.android.music.U0.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.U0$a r1 = (com.apple.android.music.U0.a) r1
                return r1
        }

        public static com.apple.android.music.U0.a[] values() {
                com.apple.android.music.U0$a[] r0 = com.apple.android.music.U0.a.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.U0$a[] r0 = (com.apple.android.music.U0.a[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.SSAccountProvider$getAccountValue$1", f = "SSAccountProvider.kt", l = {37}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.String>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f38225a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.U0 f38226b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f38227c;

        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f38228a = null;

            static {
                    com.apple.android.music.U0$a[] r0 = com.apple.android.music.U0.a.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.apple.android.music.U0$a r1 = com.apple.android.music.U0.a.DSID     // Catch: java.lang.NoSuchFieldError -> L10
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r2 = 1
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    com.apple.android.music.U0$a r1 = com.apple.android.music.U0.a.DEVICE_ID     // Catch: java.lang.NoSuchFieldError -> L19
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r2 = 2
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    com.apple.android.music.U0$a r1 = com.apple.android.music.U0.a.DEVICE_FPGUID     // Catch: java.lang.NoSuchFieldError -> L22
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                    r2 = 3
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
                L22:
                    com.apple.android.music.U0$a r1 = com.apple.android.music.U0.a.HAS_ACCOUNT     // Catch: java.lang.NoSuchFieldError -> L2b
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                    r2 = 4
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
                L2b:
                    com.apple.android.music.U0$a r1 = com.apple.android.music.U0.a.STOREFRONT_ID     // Catch: java.lang.NoSuchFieldError -> L34
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                    r2 = 5
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
                L34:
                    com.apple.android.music.U0.b.a.f38228a = r0
                    return
            }
        }

        public b(com.apple.android.music.U0 r1, int r2, kotlin.coroutines.Continuation<? super com.apple.android.music.U0.b> r3) {
                r0 = this;
                r0.f38226b = r1
                r0.f38227c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.U0$b r2 = new com.apple.android.music.U0$b
                com.apple.android.music.U0 r0 = r1.f38226b
                int r1 = r1.f38227c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.String> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.U0$b r0 = (com.apple.android.music.U0.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                r8 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r8.f38225a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r9)
                goto L5d
            Ld:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L15:
                p020ai.r.b(r9)
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r9 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
                w9.a r9 = r9.getMediaApi()
                com.apple.android.music.U0$a[] r1 = com.apple.android.music.U0.a.values()
                int r3 = r1.length
                r4 = 0
            L24:
                if (r4 >= r3) goto L34
                r5 = r1[r4]
                int r6 = r5.ordinal()
                int r7 = r8.f38227c
                if (r6 != r7) goto L31
                goto L35
            L31:
                int r4 = r4 + 1
                goto L24
            L34:
                r5 = 0
            L35:
                r1 = -1
                if (r5 != 0) goto L3a
                r3 = r1
                goto L42
            L3a:
                int[] r3 = com.apple.android.music.U0.b.a.f38228a
                int r4 = r5.ordinal()
                r3 = r3[r4]
            L42:
                java.lang.String r4 = ""
                if (r3 == r1) goto L71
                if (r3 == r2) goto L68
                r1 = 2
                if (r3 == r1) goto L71
                r1 = 3
                if (r3 == r1) goto L71
                r1 = 4
                if (r3 == r1) goto L65
                r1 = 5
                if (r3 != r1) goto L5f
                r8.f38225a = r2
                java.lang.Object r9 = r9.f0(r8)
                if (r9 != r0) goto L5d
                return r0
            L5d:
                r4 = r9
                goto L71
            L5f:
                ai.n r8 = new ai.n
                r8.<init>()
                throw r8
            L65:
                java.lang.String r4 = "1"
                goto L71
            L68:
                long r0 = J3.F.b()
                java.lang.Long r4 = new java.lang.Long
                r4.<init>(r0)
            L71:
                com.apple.android.music.U0 r8 = r8.f38226b
                java.lang.String r8 = r8.f38224a
                java.util.Objects.toString(r4)
                java.lang.String r8 = java.lang.String.valueOf(r4)
                return r8
        }
    }

    public U0() {
            r1 = this;
            r1.<init>()
            java.lang.Class<com.apple.android.music.U0> r0 = com.apple.android.music.U0.class
            java.lang.String r0 = r0.getSimpleName()
            r1.f38224a = r0
            return
    }

    @Override // p512z6.c
    public final java.lang.String a(int r3) {
            r2 = this;
            com.apple.android.music.U0$b r0 = new com.apple.android.music.U0$b
            r1 = 0
            r0.<init>(r2, r3, r1)
            ei.f r2 = p108ei.f.f57341a
            java.lang.Object r2 = Nj.C1699g.d(r2, r0)
            java.lang.String r2 = (java.lang.String) r2
            return r2
    }
}
