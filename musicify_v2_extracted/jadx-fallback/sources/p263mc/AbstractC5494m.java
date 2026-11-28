package p263mc;

/* JADX INFO: renamed from: mc.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC5494m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uj.C2505d f65394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Nj.J0 f65395b;

    /* JADX INFO: renamed from: mc.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                return
        }
    }

    public AbstractC5494m() {
            r3 = this;
            r3.<init>()
            Nj.L0 r0 = Gj.p.c()
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            ei.e r0 = ei.e.a.C0675a.c(r0, r1)
            mc.m$a r1 = new mc.m$a
            Nj.D$a r2 = Nj.D.a.f13561a
            r1.<init>(r2)
            ei.e r0 = r0.plus(r1)
            Uj.d r0 = Nj.H.a(r0)
            r3.f65394a = r0
            return
    }

    public static void g(p263mc.AbstractC5494m r3, android.content.Context r4, int[] r5, int r6) {
            r0 = 1
            r1 = r6 & 1
            r2 = 0
            if (r1 == 0) goto L7
            r4 = r2
        L7:
            r1 = r6 & 2
            if (r1 == 0) goto Lc
            r5 = r2
        Lc:
            r6 = r6 & 4
            r1 = 0
            if (r6 == 0) goto L12
            r0 = r1
        L12:
            r3.getClass()
            if (r4 != 0) goto L1d
            com.apple.android.music.AppleMusicApplication r4 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r4 = com.apple.android.music.AppleMusicApplication.a.a()
        L1d:
            if (r5 == 0) goto L22
            int r6 = r5.length
            if (r6 != 0) goto L33
        L22:
            mc.O r5 = p263mc.O.f65263a
            java.lang.Class r6 = r3.b()
            r5.getClass()
            int[] r5 = p263mc.O.d(r4, r6)
            if (r5 != 0) goto L33
            int[] r5 = new int[r1]
        L33:
            int r4 = r5.length
            if (r4 != 0) goto L37
            goto L4d
        L37:
            boolean r4 = r3.c()
            if (r4 == 0) goto L4e
            mc.O r4 = p263mc.O.f65263a
            r4.getClass()
            Qb.a r4 = Qb.a.f15781a
            r4.getClass()
            boolean r4 = Qb.a.h()
            if (r4 != 0) goto L4e
        L4d:
            return
        L4e:
            Nj.J0 r4 = r3.f65395b
            if (r4 == 0) goto L55
            r4.a(r2)
        L55:
            mc.i r4 = new mc.i
            r4.<init>(r3, r0, r5, r2)
            r5 = 3
            Uj.d r6 = r3.f65394a
            Nj.J0 r4 = Nj.C1699g.c(r6, r2, r2, r4, r5)
            r3.f65395b = r4
            return
    }

    public abstract O2.e.a<java.lang.String> a();

    public abstract java.lang.Class<?> b();

    public boolean c() {
            r0 = this;
            r0 = 1
            return r0
    }

    public abstract java.lang.String d();

    public abstract Z2.AbstractC2753f0 e();

    public abstract java.lang.Object f(boolean r1, p263mc.C5490i r2);

    public final java.lang.Object h(int r9, p150gi.c r10, java.util.List r11) {
            r8 = this;
            boolean r0 = r10 instanceof p263mc.C5491j
            if (r0 == 0) goto L13
            r0 = r10
            mc.j r0 = (p263mc.C5491j) r0
            int r1 = r0.f65386g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f65386g = r1
            goto L18
        L13:
            mc.j r0 = new mc.j
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f65384e
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f65386g
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L49
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            mc.m r8 = r0.f65380a
            p020ai.r.b(r10)     // Catch: java.lang.Exception -> L2d
            goto L91
        L2d:
            r9 = move-exception
            goto L8a
        L2f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L37:
            int r9 = r0.f65383d
            Z2.i r8 = r0.f65382c
            android.content.Context r11 = r0.f65381b
            mc.m r2 = r0.f65380a
            p020ai.r.b(r10)     // Catch: java.lang.Exception -> L46
            r7 = r2
            r2 = r8
            r8 = r7
            goto L72
        L46:
            r9 = move-exception
            r8 = r2
            goto L8a
        L49:
            p020ai.r.b(r10)
            com.apple.android.music.AppleMusicApplication r10 = com.apple.android.music.AppleMusicApplication.f37873Q     // Catch: java.lang.Exception -> L2d
            android.content.Context r10 = com.apple.android.music.AppleMusicApplication.a.a()     // Catch: java.lang.Exception -> L2d
            Z2.j0 r2 = new Z2.j0     // Catch: java.lang.Exception -> L2d
            r2.<init>(r10)     // Catch: java.lang.Exception -> L2d
            Z2.i r2 = r2.c(r9)     // Catch: java.lang.Exception -> L2d
            mc.k r6 = new mc.k     // Catch: java.lang.Exception -> L2d
            r6.<init>(r8, r11, r5)     // Catch: java.lang.Exception -> L2d
            r0.f65380a = r8     // Catch: java.lang.Exception -> L2d
            r0.f65381b = r10     // Catch: java.lang.Exception -> L2d
            r0.f65382c = r2     // Catch: java.lang.Exception -> L2d
            r0.f65383d = r9     // Catch: java.lang.Exception -> L2d
            r0.f65386g = r4     // Catch: java.lang.Exception -> L2d
            java.lang.Object r11 = p287ni.a.l(r10, r2, r6, r0)     // Catch: java.lang.Exception -> L2d
            if (r11 != r1) goto L71
            goto L89
        L71:
            r11 = r10
        L72:
            Xj.c r10 = Nj.Y.f13596a     // Catch: java.lang.Exception -> L2d
            mc.l r4 = new mc.l     // Catch: java.lang.Exception -> L2d
            r4.<init>(r8, r11, r2, r5)     // Catch: java.lang.Exception -> L2d
            r0.f65380a = r8     // Catch: java.lang.Exception -> L2d
            r0.f65381b = r5     // Catch: java.lang.Exception -> L2d
            r0.f65382c = r5     // Catch: java.lang.Exception -> L2d
            r0.f65383d = r9     // Catch: java.lang.Exception -> L2d
            r0.f65386g = r3     // Catch: java.lang.Exception -> L2d
            java.lang.Object r8 = Nj.C1699g.f(r10, r4, r0)     // Catch: java.lang.Exception -> L2d
            if (r8 != r1) goto L91
        L89:
            return r1
        L8a:
            boolean r10 = r9 instanceof java.util.concurrent.CancellationException
            if (r10 != 0) goto L94
            r8.getClass()
        L91:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L94:
            throw r9
    }
}
