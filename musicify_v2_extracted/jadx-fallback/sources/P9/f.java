package P9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final P9.f f15333a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.lang.String f15334b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Qj.o0 f15335c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Uj.C2505d f15336d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Qj.o0 f15337e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Qj.o0 f15338f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Qj.o0 f15339g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Qj.o0 f15340h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Qj.k0 f15341i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Qj.k0 f15342j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Qj.k0 f15343k = null;
    public static final Qj.k0 l = null;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.notifications.NotificationCenter$notify$1", f = "NotificationCenter.kt", l = {44, 49, 54, 59, 64}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f15344a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.viewmodel.f f15345b;

        public a(com.apple.android.music.viewmodel.f r1, kotlin.coroutines.Continuation<? super P9.f.a> r2) {
                r0 = this;
                r0.f15345b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                P9.f$a r1 = new P9.f$a
                com.apple.android.music.viewmodel.f r0 = r0.f15345b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                P9.f$a r0 = (P9.f.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f15344a
                r2 = 5
                r3 = 4
                r4 = 3
                r5 = 2
                r6 = 1
                if (r1 == 0) goto L23
                if (r1 == r6) goto L1e
                if (r1 == r5) goto L1e
                if (r1 == r4) goto L1e
                if (r1 == r3) goto L1e
                if (r1 != r2) goto L16
                goto L1e
            L16:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1e:
                p020ai.r.b(r8)
                goto Lad
            L23:
                p020ai.r.b(r8)
                com.apple.android.music.viewmodel.f r8 = r7.f15345b
                boolean r1 = r8 instanceof P9.e
                if (r1 == 0) goto L41
                P9.f r1 = P9.f.f15333a
                r1 = r8
                P9.e r1 = (P9.e) r1
                com.apple.android.music.viewmodel.g r1 = r1.f15332a
                java.util.Objects.toString(r1)
                Qj.o0 r1 = P9.f.f15335c
                r7.f15344a = r6
                java.lang.Object r7 = r1.emit(r8, r7)
                if (r7 != r0) goto Lad
                goto L95
            L41:
                boolean r1 = r8 instanceof P9.a
                if (r1 == 0) goto L5a
                P9.f r1 = P9.f.f15333a
                r1 = r8
                P9.a r1 = (P9.a) r1
                com.apple.android.music.viewmodel.e r1 = r1.f15327a
                java.util.Objects.toString(r1)
                Qj.o0 r1 = P9.f.f15338f
                r7.f15344a = r5
                java.lang.Object r7 = r1.emit(r8, r7)
                if (r7 != r0) goto Lad
                goto L95
            L5a:
                boolean r1 = r8 instanceof P9.d
                if (r1 == 0) goto L6e
                P9.f r1 = P9.f.f15333a
                r1 = r8
                P9.d r1 = (P9.d) r1
                Qj.o0 r1 = P9.f.f15337e
                r7.f15344a = r4
                java.lang.Object r7 = r1.emit(r8, r7)
                if (r7 != r0) goto Lad
                goto L95
            L6e:
                boolean r1 = r8 instanceof P9.b
                if (r1 == 0) goto L82
                P9.f r1 = P9.f.f15333a
                r1 = r8
                P9.b r1 = (P9.b) r1
                Qj.o0 r1 = P9.f.f15339g
                r7.f15344a = r3
                java.lang.Object r7 = r1.emit(r8, r7)
                if (r7 != r0) goto Lad
                goto L95
            L82:
                boolean r1 = r8 instanceof P9.c
                if (r1 == 0) goto L96
                P9.f r1 = P9.f.f15333a
                r1 = r8
                P9.c r1 = (P9.c) r1
                Qj.o0 r1 = P9.f.f15340h
                r7.f15344a = r2
                java.lang.Object r7 = r1.emit(r8, r7)
                if (r7 != r0) goto Lad
            L95:
                return r0
            L96:
                java.lang.String r7 = P9.f.f15334b
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Ignoring unknown event "
                r0.<init>(r1)
                r0.append(r8)
                java.lang.String r8 = r0.toString()
                int r7 = android.util.Log.w(r7, r8)
                Nj.K.c(r7)
            Lad:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    static {
            P9.f r0 = new P9.f
            r0.<init>()
            P9.f.f15333a = r0
            java.lang.Class<P9.f> r0 = P9.f.class
            java.lang.String r0 = r0.getSimpleName()
            P9.f.f15334b = r0
            r0 = 0
            r1 = 0
            r2 = 6
            Qj.o0 r3 = Qj.q0.b(r0, r0, r1, r2)
            P9.f.f15335c = r3
            Nj.L0 r4 = Gj.p.c()
            Xj.c r5 = Nj.Y.f13596a
            ei.e r4 = ei.e.a.C0675a.c(r4, r5)
            Uj.d r4 = Nj.H.a(r4)
            P9.f.f15336d = r4
            Qj.o0 r4 = Qj.q0.b(r0, r0, r1, r2)
            P9.f.f15337e = r4
            Qj.o0 r5 = Qj.q0.b(r0, r0, r1, r2)
            P9.f.f15338f = r5
            Qj.o0 r6 = Qj.q0.b(r0, r0, r1, r2)
            P9.f.f15339g = r6
            Qj.o0 r0 = Qj.q0.b(r0, r0, r1, r2)
            P9.f.f15340h = r0
            Qj.k0 r1 = com.apple.android.music.library3.Q0.e(r3)
            P9.f.f15341i = r1
            Qj.k0 r1 = com.apple.android.music.library3.Q0.e(r5)
            P9.f.f15342j = r1
            Qj.k0 r1 = com.apple.android.music.library3.Q0.e(r4)
            P9.f.f15343k = r1
            Qj.k0 r0 = com.apple.android.music.library3.Q0.e(r0)
            P9.f.l = r0
            return
    }

    public f() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final void a(com.apple.android.music.viewmodel.f r3) {
            P9.f$a r0 = new P9.f$a
            r1 = 0
            r0.<init>(r3, r1)
            r3 = 3
            Uj.d r2 = P9.f.f15336d
            Nj.C1699g.c(r2, r1, r1, r0, r3)
            return
    }

    public static final Nj.J0 b(Nj.G r2, p308oi.l r3) {
            P9.g r0 = new P9.g
            r1 = 0
            r0.<init>(r3, r1)
            r3 = 3
            Nj.J0 r2 = Nj.C1699g.c(r2, r1, r1, r0, r3)
            return r2
    }
}
