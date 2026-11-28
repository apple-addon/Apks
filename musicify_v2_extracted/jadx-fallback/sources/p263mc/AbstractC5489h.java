package p263mc;

/* JADX INFO: renamed from: mc.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC5489h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uj.C2505d f65369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.concurrent.ConcurrentHashMap f65370b;

    /* JADX INFO: renamed from: mc.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                return
        }
    }

    public AbstractC5489h() {
            r3 = this;
            r3.<init>()
            Nj.L0 r0 = Gj.p.c()
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            ei.e r0 = ei.e.a.C0675a.c(r0, r1)
            mc.h$a r1 = new mc.h$a
            Nj.D$a r2 = Nj.D.a.f13561a
            r1.<init>(r2)
            ei.e r0 = r0.plus(r1)
            Uj.d r0 = Nj.H.a(r0)
            r3.f65369a = r0
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            r3.f65370b = r0
            return
    }

    public static void g(p263mc.AbstractC5489h r9, int[] r10) {
            r9.getClass()
            int r0 = r10.length
            if (r0 != 0) goto L7
            goto L4b
        L7:
            java.util.concurrent.atomic.AtomicInteger r0 = new java.util.concurrent.atomic.AtomicInteger
            int r1 = r10.length
            r0.<init>(r1)
            int r1 = r10.length
            r2 = 0
        Lf:
            if (r2 >= r1) goto L4b
            r3 = r10[r2]
            Sb.w1 r4 = new Sb.w1
            r5 = 11
            r4.<init>(r0, r5)
            java.util.concurrent.ConcurrentHashMap r5 = r9.f65370b
            java.lang.Integer r6 = java.lang.Integer.valueOf(r3)
            java.lang.Object r6 = r5.get(r6)
            Nj.r0 r6 = (Nj.InterfaceC1721r0) r6
            r7 = 0
            if (r6 == 0) goto L2c
            r6.a(r7)
        L2c:
            mc.d r6 = new mc.d
            r6.<init>(r3, r9, r4, r7)
            r4 = 3
            Uj.d r8 = r9.f65369a
            Nj.J0 r4 = Nj.C1699g.c(r8, r7, r7, r6, r4)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r3)
            r5.put(r6, r4)
            U5.o r5 = new U5.o
            r6 = 1
            r5.<init>(r3, r6, r9)
            r4.G(r5)
            int r2 = r2 + 1
            goto Lf
        L4b:
            return
    }

    public final java.io.Serializable a(int r5, p150gi.c r6) {
            r4 = this;
            boolean r0 = r6 instanceof p263mc.C5483b
            if (r0 == 0) goto L13
            r0 = r6
            mc.b r0 = (p263mc.C5483b) r0
            int r1 = r0.f65344d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f65344d = r1
            goto L18
        L13:
            mc.b r0 = new mc.b
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f65342b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f65344d
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            mc.h r4 = r0.f65341a
            p020ai.r.b(r6)     // Catch: java.lang.Exception -> L29
            goto L50
        L29:
            r5 = move-exception
            goto L61
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            p020ai.r.b(r6)
            com.apple.android.music.AppleMusicApplication r6 = com.apple.android.music.AppleMusicApplication.f37873Q     // Catch: java.lang.Exception -> L29
            android.content.Context r6 = com.apple.android.music.AppleMusicApplication.a.a()     // Catch: java.lang.Exception -> L29
            Z2.j0 r2 = new Z2.j0     // Catch: java.lang.Exception -> L29
            r2.<init>(r6)     // Catch: java.lang.Exception -> L29
            Z2.i r5 = r2.c(r5)     // Catch: java.lang.Exception -> L29
            r0.f65341a = r4     // Catch: java.lang.Exception -> L29
            r0.f65344d = r3     // Catch: java.lang.Exception -> L29
            java.lang.Object r6 = p287ni.a.g(r6, r5, r0)     // Catch: java.lang.Exception -> L29
            if (r6 != r1) goto L50
            return r1
        L50:
            O2.e r6 = (O2.e) r6     // Catch: java.lang.Exception -> L29
            O2.e$a r5 = r4.c()     // Catch: java.lang.Exception -> L29
            java.lang.Object r5 = r6.c(r5)     // Catch: java.lang.Exception -> L29
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Exception -> L29
            com.apple.android.music.mediaapi.models.MediaEntity r4 = p474x9.a2.a(r5)     // Catch: java.lang.Exception -> L29
            return r4
        L61:
            boolean r6 = r5 instanceof java.util.concurrent.CancellationException
            if (r6 != 0) goto L6a
            r4.getClass()
            r4 = 0
            return r4
        L6a:
            throw r5
    }

    public final java.lang.Object b(int r5, p150gi.c r6) {
            r4 = this;
            boolean r0 = r6 instanceof p263mc.C5484c
            if (r0 == 0) goto L13
            r0 = r6
            mc.c r0 = (p263mc.C5484c) r0
            int r1 = r0.f65348d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f65348d = r1
            goto L18
        L13:
            mc.c r0 = new mc.c
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f65346b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f65348d
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            mc.h r4 = r0.f65345a
            p020ai.r.b(r6)     // Catch: java.lang.Exception -> L29
            goto L50
        L29:
            r5 = move-exception
            goto L65
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            p020ai.r.b(r6)
            com.apple.android.music.AppleMusicApplication r6 = com.apple.android.music.AppleMusicApplication.f37873Q     // Catch: java.lang.Exception -> L29
            android.content.Context r6 = com.apple.android.music.AppleMusicApplication.a.a()     // Catch: java.lang.Exception -> L29
            Z2.j0 r2 = new Z2.j0     // Catch: java.lang.Exception -> L29
            r2.<init>(r6)     // Catch: java.lang.Exception -> L29
            Z2.i r5 = r2.c(r5)     // Catch: java.lang.Exception -> L29
            r0.f65345a = r4     // Catch: java.lang.Exception -> L29
            r0.f65348d = r3     // Catch: java.lang.Exception -> L29
            java.lang.Object r6 = p287ni.a.g(r6, r5, r0)     // Catch: java.lang.Exception -> L29
            if (r6 != r1) goto L50
            return r1
        L50:
            O2.e r6 = (O2.e) r6     // Catch: java.lang.Exception -> L29
            O2.e$a r5 = r4.d()     // Catch: java.lang.Exception -> L29
            java.lang.Object r5 = r6.c(r5)     // Catch: java.lang.Exception -> L29
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Exception -> L29
            if (r5 == 0) goto L6c
            boolean r4 = Gj.A.Q(r5)     // Catch: java.lang.Exception -> L29
            if (r4 != 0) goto L6c
            return r5
        L65:
            boolean r6 = r5 instanceof java.util.concurrent.CancellationException
            if (r6 != 0) goto L6e
            r4.getClass()
        L6c:
            r4 = 0
            return r4
        L6e:
            throw r5
    }

    public abstract O2.e.a<java.lang.String> c();

    public abstract O2.e.a<java.lang.String> d();

    public abstract Z2.AbstractC2753f0 e();

    public abstract java.lang.Object f(java.lang.String r1, p263mc.C5485d r2);

    public abstract java.lang.String h(int r1);

    public final java.lang.Object i(int r8, java.lang.String r9, com.apple.android.music.mediaapi.models.MediaEntity r10, p150gi.c r11) {
            r7 = this;
            boolean r0 = r11 instanceof p263mc.C5486e
            if (r0 == 0) goto L13
            r0 = r11
            mc.e r0 = (p263mc.C5486e) r0
            int r1 = r0.f65360g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f65360g = r1
            goto L18
        L13:
            mc.e r0 = new mc.e
            r0.<init>(r7, r11)
        L18:
            java.lang.Object r11 = r0.f65358e
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f65360g
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L48
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            mc.h r7 = r0.f65354a
            p020ai.r.b(r11)     // Catch: java.lang.Exception -> L2d
            goto L90
        L2d:
            r8 = move-exception
            goto L89
        L2f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L37:
            int r8 = r0.f65357d
            Z2.i r7 = r0.f65356c
            android.content.Context r9 = r0.f65355b
            mc.h r10 = r0.f65354a
            p020ai.r.b(r11)     // Catch: java.lang.Exception -> L45
            r2 = r7
            r7 = r10
            goto L71
        L45:
            r8 = move-exception
            r7 = r10
            goto L89
        L48:
            p020ai.r.b(r11)
            com.apple.android.music.AppleMusicApplication r11 = com.apple.android.music.AppleMusicApplication.f37873Q     // Catch: java.lang.Exception -> L2d
            android.content.Context r11 = com.apple.android.music.AppleMusicApplication.a.a()     // Catch: java.lang.Exception -> L2d
            Z2.j0 r2 = new Z2.j0     // Catch: java.lang.Exception -> L2d
            r2.<init>(r11)     // Catch: java.lang.Exception -> L2d
            Z2.i r2 = r2.c(r8)     // Catch: java.lang.Exception -> L2d
            mc.f r6 = new mc.f     // Catch: java.lang.Exception -> L2d
            r6.<init>(r9, r10, r7, r5)     // Catch: java.lang.Exception -> L2d
            r0.f65354a = r7     // Catch: java.lang.Exception -> L2d
            r0.f65355b = r11     // Catch: java.lang.Exception -> L2d
            r0.f65356c = r2     // Catch: java.lang.Exception -> L2d
            r0.f65357d = r8     // Catch: java.lang.Exception -> L2d
            r0.f65360g = r4     // Catch: java.lang.Exception -> L2d
            java.lang.Object r9 = p287ni.a.l(r11, r2, r6, r0)     // Catch: java.lang.Exception -> L2d
            if (r9 != r1) goto L70
            goto L88
        L70:
            r9 = r11
        L71:
            Xj.c r10 = Nj.Y.f13596a     // Catch: java.lang.Exception -> L2d
            mc.g r11 = new mc.g     // Catch: java.lang.Exception -> L2d
            r11.<init>(r7, r9, r2, r5)     // Catch: java.lang.Exception -> L2d
            r0.f65354a = r7     // Catch: java.lang.Exception -> L2d
            r0.f65355b = r5     // Catch: java.lang.Exception -> L2d
            r0.f65356c = r5     // Catch: java.lang.Exception -> L2d
            r0.f65357d = r8     // Catch: java.lang.Exception -> L2d
            r0.f65360g = r3     // Catch: java.lang.Exception -> L2d
            java.lang.Object r7 = Nj.C1699g.f(r10, r11, r0)     // Catch: java.lang.Exception -> L2d
            if (r7 != r1) goto L90
        L88:
            return r1
        L89:
            boolean r9 = r8 instanceof java.util.concurrent.CancellationException
            if (r9 != 0) goto L93
            r7.getClass()
        L90:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L93:
            throw r8
    }
}
