package com.apple.android.music.settings2.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001:\u0002\u001a\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003J#\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u0003R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0017\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/apple/android/music/settings2/model/PinViewModel;", "Landroidx/lifecycle/b0;", "<init>", "()V", "", "close", "open", "", "pin", "Lkotlin/Function0;", "onUnlocked", "onPinEntered", "(Ljava/lang/String;Loi/a;)V", "dismiss", "LQj/j0;", "Lcom/apple/android/music/settings2/model/PinViewModel$a;", "_uiState", "LQj/j0;", "LQj/x0;", "uiState", "LQj/x0;", "getUiState", "()LQj/x0;", "storedPin", "Ljava/lang/String;", "pendingPin", "b", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PinViewModel extends androidx.lifecycle.b0 {
    public static final int $stable = 8;
    private final Qj.j0<com.apple.android.music.settings2.model.PinViewModel.a> _uiState;
    private java.lang.String pendingPin;
    private java.lang.String storedPin;
    private final Qj.x0<com.apple.android.music.settings2.model.PinViewModel.a> uiState;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f49813a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final com.apple.android.music.settings2.model.PinViewModel.b f49814b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f49815c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f49816d;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.PinViewModel$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C0593a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f49817a = null;

            static {
                    com.apple.android.music.settings2.model.PinViewModel$b[] r0 = com.apple.android.music.settings2.model.PinViewModel.b.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.apple.android.music.settings2.model.PinViewModel$b r1 = com.apple.android.music.settings2.model.PinViewModel.b.CREATE     // Catch: java.lang.NoSuchFieldError -> L10
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r2 = 1
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    com.apple.android.music.settings2.model.PinViewModel$b r1 = com.apple.android.music.settings2.model.PinViewModel.b.CONFIRM     // Catch: java.lang.NoSuchFieldError -> L19
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r2 = 2
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    com.apple.android.music.settings2.model.PinViewModel$b r1 = com.apple.android.music.settings2.model.PinViewModel.b.UNLOCK     // Catch: java.lang.NoSuchFieldError -> L22
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                    r2 = 3
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
                L22:
                    com.apple.android.music.settings2.model.PinViewModel.a.C0593a.f49817a = r0
                    return
            }
        }

        public a() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }

        public /* synthetic */ a(int r2) {
                r1 = this;
                com.apple.android.music.settings2.model.PinViewModel$b r2 = com.apple.android.music.settings2.model.PinViewModel.b.UNLOCK
                r0 = 0
                r1.<init>(r0, r2, r0, r0)
                return
        }

        public a(boolean r2, com.apple.android.music.settings2.model.PinViewModel.b r3, boolean r4, int r5) {
                r1 = this;
                java.lang.String r0 = "stage"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.<init>()
                r1.f49813a = r2
                r1.f49814b = r3
                r1.f49815c = r4
                r1.f49816d = r5
                return
        }

        public static com.apple.android.music.settings2.model.PinViewModel.a a(com.apple.android.music.settings2.model.PinViewModel.a r2, com.apple.android.music.settings2.model.PinViewModel.b r3, boolean r4, int r5, int r6) {
                r0 = r6 & 1
                if (r0 == 0) goto L7
                boolean r0 = r2.f49813a
                goto L8
            L7:
                r0 = 0
            L8:
                r1 = r6 & 2
                if (r1 == 0) goto Le
                com.apple.android.music.settings2.model.PinViewModel$b r3 = r2.f49814b
            Le:
                r6 = r6 & 8
                if (r6 == 0) goto L14
                int r5 = r2.f49816d
            L14:
                r2.getClass()
                java.lang.String r2 = "stage"
                kotlin.jvm.internal.l.g(r3, r2)
                com.apple.android.music.settings2.model.PinViewModel$a r2 = new com.apple.android.music.settings2.model.PinViewModel$a
                r2.<init>(r0, r3, r4, r5)
                return r2
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                if (r2 != r3) goto L3
                goto L27
            L3:
                boolean r0 = r3 instanceof com.apple.android.music.settings2.model.PinViewModel.a
                if (r0 != 0) goto L8
                goto L25
            L8:
                com.apple.android.music.settings2.model.PinViewModel$a r3 = (com.apple.android.music.settings2.model.PinViewModel.a) r3
                boolean r0 = r3.f49813a
                boolean r1 = r2.f49813a
                if (r1 == r0) goto L11
                goto L25
            L11:
                com.apple.android.music.settings2.model.PinViewModel$b r0 = r2.f49814b
                com.apple.android.music.settings2.model.PinViewModel$b r1 = r3.f49814b
                if (r0 == r1) goto L18
                goto L25
            L18:
                boolean r0 = r2.f49815c
                boolean r1 = r3.f49815c
                if (r0 == r1) goto L1f
                goto L25
            L1f:
                int r2 = r2.f49816d
                int r3 = r3.f49816d
                if (r2 == r3) goto L27
            L25:
                r2 = 0
                return r2
            L27:
                r2 = 1
                return r2
        }

        public final int hashCode() {
                r3 = this;
                boolean r0 = r3.f49813a
                int r0 = java.lang.Boolean.hashCode(r0)
                r1 = 31
                int r0 = r0 * r1
                com.apple.android.music.settings2.model.PinViewModel$b r2 = r3.f49814b
                int r2 = r2.hashCode()
                int r2 = r2 + r0
                int r2 = r2 * r1
                boolean r0 = r3.f49815c
                int r0 = F9.j.b(r2, r1, r0)
                int r3 = r3.f49816d
                int r3 = java.lang.Integer.hashCode(r3)
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "PinUiState(isDialogOpen="
                r0.<init>(r1)
                boolean r1 = r2.f49813a
                r0.append(r1)
                java.lang.String r1 = ", stage="
                r0.append(r1)
                com.apple.android.music.settings2.model.PinViewModel$b r1 = r2.f49814b
                r0.append(r1)
                java.lang.String r1 = ", isError="
                r0.append(r1)
                boolean r1 = r2.f49815c
                r0.append(r1)
                java.lang.String r1 = ", entryAttempt="
                r0.append(r1)
                int r2 = r2.f49816d
                java.lang.String r1 = ")"
                java.lang.String r2 = G8.m.b(r2, r1, r0)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum b extends java.lang.Enum<com.apple.android.music.settings2.model.PinViewModel.b> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.settings2.model.PinViewModel.b[] $VALUES = null;
        public static final com.apple.android.music.settings2.model.PinViewModel.b CONFIRM = null;
        public static final com.apple.android.music.settings2.model.PinViewModel.b CREATE = null;
        public static final com.apple.android.music.settings2.model.PinViewModel.b UNLOCK = null;

        static {
                com.apple.android.music.settings2.model.PinViewModel$b r0 = new com.apple.android.music.settings2.model.PinViewModel$b
                java.lang.String r1 = "CREATE"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.settings2.model.PinViewModel.b.CREATE = r0
                com.apple.android.music.settings2.model.PinViewModel$b r1 = new com.apple.android.music.settings2.model.PinViewModel$b
                java.lang.String r2 = "CONFIRM"
                r3 = 1
                r1.<init>(r2, r3)
                com.apple.android.music.settings2.model.PinViewModel.b.CONFIRM = r1
                com.apple.android.music.settings2.model.PinViewModel$b r2 = new com.apple.android.music.settings2.model.PinViewModel$b
                java.lang.String r3 = "UNLOCK"
                r4 = 2
                r2.<init>(r3, r4)
                com.apple.android.music.settings2.model.PinViewModel.b.UNLOCK = r2
                com.apple.android.music.settings2.model.PinViewModel$b[] r0 = new com.apple.android.music.settings2.model.PinViewModel.b[]{r0, r1, r2}
                com.apple.android.music.settings2.model.PinViewModel.b.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.settings2.model.PinViewModel.b.$ENTRIES = r0
                return
        }

        public b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static com.apple.android.music.settings2.model.PinViewModel.b valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.settings2.model.PinViewModel$b> r0 = com.apple.android.music.settings2.model.PinViewModel.b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.settings2.model.PinViewModel$b r1 = (com.apple.android.music.settings2.model.PinViewModel.b) r1
                return r1
        }

        public static com.apple.android.music.settings2.model.PinViewModel.b[] values() {
                com.apple.android.music.settings2.model.PinViewModel$b[] r0 = com.apple.android.music.settings2.model.PinViewModel.b.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.settings2.model.PinViewModel$b[] r0 = (com.apple.android.music.settings2.model.PinViewModel.b[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f49818a = null;

        static {
                com.apple.android.music.settings2.model.PinViewModel$b[] r0 = com.apple.android.music.settings2.model.PinViewModel.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.settings2.model.PinViewModel$b r1 = com.apple.android.music.settings2.model.PinViewModel.b.CREATE     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.settings2.model.PinViewModel$b r1 = com.apple.android.music.settings2.model.PinViewModel.b.CONFIRM     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.settings2.model.PinViewModel$b r1 = com.apple.android.music.settings2.model.PinViewModel.b.UNLOCK     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.android.music.settings2.model.PinViewModel.c.f49818a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.PinViewModel$open$1", f = "PinViewModel.kt", l = {103}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49819a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.model.PinViewModel f49820b;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.settings2.model.PinViewModel$open$1$pin$1", f = "PinViewModel.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.String>, java.lang.Object> {
            public a() {
                    r0 = this;
                    r0 = 0
                    throw r0
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    com.apple.android.music.settings2.model.PinViewModel$d$a r0 = new com.apple.android.music.settings2.model.PinViewModel$d$a
                    r1 = 2
                    r0.<init>(r1, r2)
                    return r0
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.String> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.settings2.model.PinViewModel$d$a r0 = (com.apple.android.music.settings2.model.PinViewModel.d.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                    p020ai.r.b(r2)
                    ja.E0 r1 = p202ja.L0.a()
                    O2.e$a<java.lang.String> r2 = p202ja.L0.f60511e
                    java.lang.String r0 = "-1"
                    java.lang.Object r1 = r1.d(r2, r0)
                    java.lang.String r1 = (java.lang.String) r1
                    return r1
            }
        }

        public d(com.apple.android.music.settings2.model.PinViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.PinViewModel.d> r2) {
                r0 = this;
                r0.f49820b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.settings2.model.PinViewModel$d r1 = new com.apple.android.music.settings2.model.PinViewModel$d
                com.apple.android.music.settings2.model.PinViewModel r0 = r0.f49820b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.settings2.model.PinViewModel$d r0 = (com.apple.android.music.settings2.model.PinViewModel.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f49819a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r7)
                goto L2c
            Ld:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L15:
                p020ai.r.b(r7)
                Xj.c r7 = Nj.Y.f13596a
                Xj.b r7 = Xj.b.f26480b
                com.apple.android.music.settings2.model.PinViewModel$d$a r1 = new com.apple.android.music.settings2.model.PinViewModel$d$a
                r3 = 2
                r4 = 0
                r1.<init>(r3, r4)
                r6.f49819a = r2
                java.lang.Object r7 = Nj.C1699g.f(r7, r1, r6)
                if (r7 != r0) goto L2c
                return r0
            L2c:
                java.lang.String r7 = (java.lang.String) r7
                com.apple.android.music.settings2.model.PinViewModel r6 = r6.f49820b
                com.apple.android.music.settings2.model.PinViewModel.access$setStoredPin$p(r6, r7)
                Qj.j0 r6 = com.apple.android.music.settings2.model.PinViewModel.access$get_uiState$p(r6)
            L37:
                java.lang.Object r0 = r6.getValue()
                r1 = r0
                com.apple.android.music.settings2.model.PinViewModel$a r1 = (com.apple.android.music.settings2.model.PinViewModel.a) r1
                java.lang.String r3 = "-1"
                boolean r3 = kotlin.jvm.internal.l.c(r7, r3)
                if (r3 == 0) goto L49
                com.apple.android.music.settings2.model.PinViewModel$b r3 = com.apple.android.music.settings2.model.PinViewModel.b.CREATE
                goto L4b
            L49:
                com.apple.android.music.settings2.model.PinViewModel$b r3 = com.apple.android.music.settings2.model.PinViewModel.b.UNLOCK
            L4b:
                int r1 = r1.f49816d
                int r1 = r1 + r2
                java.lang.String r4 = "stage"
                kotlin.jvm.internal.l.g(r3, r4)
                com.apple.android.music.settings2.model.PinViewModel$a r4 = new com.apple.android.music.settings2.model.PinViewModel$a
                r5 = 0
                r4.<init>(r2, r3, r5, r1)
                boolean r0 = r6.compareAndSet(r0, r4)
                if (r0 == 0) goto L37
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    public PinViewModel() {
            r2 = this;
            r2.<init>()
            com.apple.android.music.settings2.model.PinViewModel$a r0 = new com.apple.android.music.settings2.model.PinViewModel$a
            r1 = 0
            r0.<init>(r1)
            Qj.y0 r0 = Qj.z0.a(r0)
            r2._uiState = r0
            Qj.l0 r0 = com.apple.android.music.library3.Q0.f(r0)
            r2.uiState = r0
            java.lang.String r0 = "-1"
            r2.storedPin = r0
            return
    }

    public static final /* synthetic */ Qj.j0 access$get_uiState$p(com.apple.android.music.settings2.model.PinViewModel r0) {
            Qj.j0<com.apple.android.music.settings2.model.PinViewModel$a> r0 = r0._uiState
            return r0
    }

    public static final /* synthetic */ void access$setStoredPin$p(com.apple.android.music.settings2.model.PinViewModel r0, java.lang.String r1) {
            r0.storedPin = r1
            return
    }

    private final void close() {
            r5 = this;
            r0 = 0
            r5.pendingPin = r0
            Qj.j0<com.apple.android.music.settings2.model.PinViewModel$a> r5 = r5._uiState
        L5:
            java.lang.Object r1 = r5.getValue()
            r2 = r1
            com.apple.android.music.settings2.model.PinViewModel$a r2 = (com.apple.android.music.settings2.model.PinViewModel.a) r2
            r3 = 10
            r4 = 0
            com.apple.android.music.settings2.model.PinViewModel$a r2 = com.apple.android.music.settings2.model.PinViewModel.a.a(r2, r0, r4, r4, r3)
            boolean r1 = r5.compareAndSet(r1, r2)
            if (r1 == 0) goto L5
            return
    }

    public final void dismiss() {
            r0 = this;
            r0.close()
            return
    }

    public final Qj.x0<com.apple.android.music.settings2.model.PinViewModel.a> getUiState() {
            r0 = this;
            Qj.x0<com.apple.android.music.settings2.model.PinViewModel$a> r0 = r0.uiState
            return r0
    }

    public final void onPinEntered(java.lang.String r5, p308oi.a<kotlin.Unit> r6) {
            r4 = this;
            java.lang.String r0 = "pin"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "onUnlocked"
            kotlin.jvm.internal.l.g(r6, r0)
            Qj.j0<com.apple.android.music.settings2.model.PinViewModel$a> r0 = r4._uiState
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.settings2.model.PinViewModel$a r0 = (com.apple.android.music.settings2.model.PinViewModel.a) r0
            com.apple.android.music.settings2.model.PinViewModel$b r0 = r0.f49814b
            int[] r1 = com.apple.android.music.settings2.model.PinViewModel.c.f49818a
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            if (r0 == r1) goto L85
            r2 = 2
            r3 = 0
            if (r0 == r2) goto L52
            r2 = 3
            if (r0 != r2) goto L4c
            java.lang.String r0 = r4.storedPin
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L35
            r4.close()
            r6.invoke()
            return
        L35:
            Qj.j0<com.apple.android.music.settings2.model.PinViewModel$a> r4 = r4._uiState
        L37:
            java.lang.Object r5 = r4.getValue()
            r6 = r5
            com.apple.android.music.settings2.model.PinViewModel$a r6 = (com.apple.android.music.settings2.model.PinViewModel.a) r6
            int r0 = r6.f49816d
            int r0 = r0 + r1
            com.apple.android.music.settings2.model.PinViewModel$a r6 = com.apple.android.music.settings2.model.PinViewModel.a.a(r6, r3, r1, r0, r2)
            boolean r5 = r4.compareAndSet(r5, r6)
            if (r5 == 0) goto L37
            goto La0
        L4c:
            ai.n r4 = new ai.n
            r4.<init>()
            throw r4
        L52:
            java.lang.String r0 = r4.pendingPin
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L6a
            ja.E0 r0 = p202ja.L0.a()
            O2.e$a<java.lang.String> r1 = p202ja.L0.f60511e
            r0.h(r1, r5)
            r4.close()
            r6.invoke()
            return
        L6a:
            r4.pendingPin = r3
            Qj.j0<com.apple.android.music.settings2.model.PinViewModel$a> r6 = r4._uiState
        L6e:
            java.lang.Object r4 = r6.getValue()
            r5 = r4
            com.apple.android.music.settings2.model.PinViewModel$a r5 = (com.apple.android.music.settings2.model.PinViewModel.a) r5
            com.apple.android.music.settings2.model.PinViewModel$b r0 = com.apple.android.music.settings2.model.PinViewModel.b.CREATE
            int r2 = r5.f49816d
            int r2 = r2 + r1
            com.apple.android.music.settings2.model.PinViewModel$a r5 = com.apple.android.music.settings2.model.PinViewModel.a.a(r5, r0, r1, r2, r1)
            boolean r4 = r6.compareAndSet(r4, r5)
            if (r4 == 0) goto L6e
            goto La0
        L85:
            r4.pendingPin = r5
            Qj.j0<com.apple.android.music.settings2.model.PinViewModel$a> r4 = r4._uiState
        L89:
            java.lang.Object r5 = r4.getValue()
            r6 = r5
            com.apple.android.music.settings2.model.PinViewModel$a r6 = (com.apple.android.music.settings2.model.PinViewModel.a) r6
            com.apple.android.music.settings2.model.PinViewModel$b r0 = com.apple.android.music.settings2.model.PinViewModel.b.CONFIRM
            int r2 = r6.f49816d
            int r2 = r2 + r1
            r3 = 0
            com.apple.android.music.settings2.model.PinViewModel$a r6 = com.apple.android.music.settings2.model.PinViewModel.a.a(r6, r0, r3, r2, r1)
            boolean r5 = r4.compareAndSet(r5, r6)
            if (r5 == 0) goto L89
        La0:
            return
    }

    public final void open() {
            r3 = this;
            r0 = 0
            r3.pendingPin = r0
            u3.a r1 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.settings2.model.PinViewModel$d r2 = new com.apple.android.music.settings2.model.PinViewModel$d
            r2.<init>(r3, r0)
            r3 = 3
            Nj.C1699g.c(r1, r0, r0, r2, r3)
            return
    }
}
