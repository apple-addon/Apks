package p024b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J1 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final L0.u f34271g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p506z0.C7012z0 f34272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p506z0.C7012z0 f34273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p506z0.A0 f34274c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public U0.d f34275d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f34276e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p506z0.C0 f34277f;

    static {
            a9.p r0 = new a9.p
            r1 = 1
            r2 = 0
            r0.<init>(r1, r2)
            Cc.a r1 = new Cc.a
            r2 = 6
            r1.<init>(r2)
            L0.u r0 = L0.a.q(r1, r0)
            p024b0.J1.f34271g = r0
            return
    }

    public J1() {
            r1 = this;
            O.D0 r0 = O.D0.Vertical
            r1.<init>(r0)
            return
    }

    public /* synthetic */ J1(O.D0 r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public J1(O.D0 r3, float r4) {
            r2 = this;
            r2.<init>()
            z0.z0 r0 = new z0.z0
            r0.<init>(r4)
            r2.f34272a = r0
            z0.z0 r4 = new z0.z0
            r0 = 0
            r4.<init>(r0)
            r2.f34273b = r4
            z0.A0 r4 = new z0.A0
            r0 = 0
            r4.<init>(r0)
            r2.f34274c = r4
            U0.d r4 = U0.d.f21744e
            r2.f34275d = r4
            long r0 = p507z1.W.f86327b
            r2.f34276e = r0
            z0.G1 r4 = p506z0.G1.f85886a
            z0.C0 r0 = new z0.C0
            r0.<init>(r3, r4)
            r2.f34277f = r0
            return
    }

    public final void a(O.D0 r9, U0.d r10, int r11, int r12) {
            r8 = this;
            int r12 = r12 - r11
            float r12 = (float) r12
            z0.z0 r0 = r8.f34273b
            r0.o(r12)
            U0.d r0 = r8.f34275d
            float r1 = r0.f21745a
            float r2 = r10.f21745a
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            z0.z0 r3 = r8.f34272a
            r4 = 0
            float r5 = r10.f21746b
            if (r1 != 0) goto L1d
            float r0 = r0.f21746b
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 != 0) goto L1d
            goto L5b
        L1d:
            O.D0 r0 = O.D0.Vertical
            if (r9 != r0) goto L23
            r9 = 1
            goto L24
        L23:
            r9 = 0
        L24:
            if (r9 == 0) goto L27
            r2 = r5
        L27:
            if (r9 == 0) goto L2c
            float r9 = r10.f21748d
            goto L2e
        L2c:
            float r9 = r10.f21747c
        L2e:
            float r0 = r3.a()
            float r1 = (float) r11
            float r5 = r0 + r1
            int r6 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r6 <= 0) goto L3b
        L39:
            float r9 = r9 - r5
            goto L51
        L3b:
            int r6 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r6 >= 0) goto L46
            float r7 = r9 - r2
            int r7 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r7 <= 0) goto L46
            goto L39
        L46:
            if (r6 >= 0) goto L50
            float r9 = r9 - r2
            int r9 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r9 > 0) goto L50
            float r9 = r2 - r0
            goto L51
        L50:
            r9 = r4
        L51:
            float r0 = r3.a()
            float r0 = r0 + r9
            r3.o(r0)
            r8.f34275d = r10
        L5b:
            float r9 = r3.a()
            float r9 = p425ui.j.g(r9, r4, r12)
            r3.o(r9)
            z0.A0 r8 = r8.f34274c
            r8.f(r11)
            return
    }
}
