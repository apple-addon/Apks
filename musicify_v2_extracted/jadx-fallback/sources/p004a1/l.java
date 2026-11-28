package p004a1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final V0.U f28672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public V0.C2545k f28673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public V0.r f28674c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f28675d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f28676e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f28677f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public O1.n f28678g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f28679h;

    public l(V0.U r3) {
            r2 = this;
            r2.<init>()
            r2.f28672a = r3
            int r3 = V0.C2558y.f23312j
            long r0 = V0.C2558y.f23311i
            r2.f28675d = r0
            r0 = 0
            r2.f28676e = r0
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r2.f28677f = r0
            O1.n r3 = O1.n.Ltr
            r2.f28678g = r3
            r3 = 1065353216(0x3f800000, float:1.0)
            r2.f28679h = r3
            return
    }

    public abstract void a(X0.e r1, long r2, long r4, V0.C2545k r6);

    public final void b(X0.e r11, V0.C2559z r12, long r13, long r15, float r17, int r18) {
            r10 = this;
            r4 = r15
            V0.U r1 = r10.f28672a
            boolean r6 = r1 instanceof V0.U.a
            r7 = 0
            r8 = 0
            if (r6 == 0) goto L13
            V0.U$a r1 = (V0.U.a) r1
            V0.k r1 = r1.f23205a
            r10.f28673b = r1
            r10.f28676e = r8
            goto L39
        L13:
            boolean r6 = r1 instanceof V0.U.c
            if (r6 == 0) goto L31
            V0.U$c r1 = (V0.U.c) r1
            U0.e r6 = r1.f23207a
            boolean r6 = Ei.N.f(r6)
            if (r6 == 0) goto L2a
            r10.f28673b = r7
            U0.e r1 = r1.f23207a
            long r8 = r1.f21753e
            r10.f28676e = r8
            goto L39
        L2a:
            V0.k r1 = r1.f23208b
            r10.f28673b = r1
            r10.f28676e = r8
            goto L39
        L31:
            boolean r1 = r1 instanceof V0.U.b
            if (r1 == 0) goto La6
            r10.f28673b = r7
            r10.f28676e = r8
        L39:
            if (r12 == 0) goto L3d
            r7 = r12
            goto L5a
        L3d:
            r8 = 16
            int r1 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r1 == 0) goto L5a
            V0.r r1 = r10.f28674c
            if (r1 == 0) goto L4f
            long r6 = r10.f28675d
            boolean r6 = V0.C2558y.c(r6, r4)
            if (r6 != 0) goto L59
        L4f:
            V0.r r1 = new V0.r
            r6 = 5
            r1.<init>(r4, r6)
            r10.f28675d = r4
            r10.f28674c = r1
        L59:
            r7 = r1
        L5a:
            long r4 = r10.f28677f
            r8 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r1 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r1 != 0) goto L66
            goto L7f
        L66:
            boolean r1 = U0.f.a(r4, r13)
            if (r1 == 0) goto L7f
            O1.n r1 = r10.f28678g
            O1.n r4 = r11.getLayoutDirection()
            if (r1 != r4) goto L7f
            float r1 = r10.f28679h
            float r4 = r11.getDensity()
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 != 0) goto L7f
            goto L97
        L7f:
            long r4 = r10.f28676e
            V0.k r6 = r10.f28673b
            r0 = r10
            r1 = r11
            r2 = r13
            r0.a(r1, r2, r4, r6)
            r10.f28677f = r13
            O1.n r1 = r11.getLayoutDirection()
            r10.f28678g = r1
            float r1 = r11.getDensity()
            r10.f28679h = r1
        L97:
            long r2 = r10.f28676e
            V0.k r4 = r10.f28673b
            r0 = r10
            r1 = r11
            r5 = r17
            r6 = r7
            r7 = r18
            r0.c(r1, r2, r4, r5, r6, r7)
            return
        La6:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
    }

    public abstract void c(X0.e r1, long r2, V0.C2545k r4, float r5, V0.C2559z r6, int r7);
}
