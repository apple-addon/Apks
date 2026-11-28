package p028b4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p028b4.d f35057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Z3.M f35058b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f35059c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f35060d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f35061e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f35062f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f35063g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f35064h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f35065i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f35066j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f35067k;
    public long l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long[] f35068m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int[] f35069n;

    public e(int r11, p028b4.d r12, Z3.M r13) {
            r10 = this;
            r10.<init>()
            r10.f35057a = r12
            int r0 = r12.a()
            r1 = 2
            r2 = 1
            if (r0 == r2) goto L11
            if (r0 != r1) goto L10
            goto L11
        L10:
            r2 = 0
        L11:
            F3.m.n(r2)
            if (r0 != r1) goto L19
            r2 = 1667497984(0x63640000, float:4.2058576E21)
            goto L1b
        L19:
            r2 = 1651965952(0x62770000, float:1.13908645E21)
        L1b:
            int r3 = r11 / 10
            int r11 = r11 % 10
            int r11 = r11 + 48
            int r11 = r11 << 8
            int r3 = r3 + 48
            r11 = r11 | r3
            r2 = r2 | r11
            r10.f35059c = r2
            int r2 = r12.f35054d
            long r3 = (long) r2
            int r5 = r12.f35052b
            long r5 = (long) r5
            r7 = 1000000(0xf4240, double:4.940656E-318)
            long r5 = r5 * r7
            int r12 = r12.f35053c
            long r7 = (long) r12
            int r12 = C3.d0.f1720a
            java.math.RoundingMode r9 = java.math.RoundingMode.DOWN
            long r3 = C3.d0.V(r3, r5, r7, r9)
            r10.f35061e = r3
            r10.f35058b = r13
            if (r0 != r1) goto L48
            r12 = 1650720768(0x62640000, float:1.0514644E21)
            r11 = r11 | r12
            goto L49
        L48:
            r11 = -1
        L49:
            r10.f35060d = r11
            r11 = -1
            r10.l = r11
            r11 = 512(0x200, float:7.17E-43)
            long[] r12 = new long[r11]
            r10.f35068m = r12
            int[] r11 = new int[r11]
            r10.f35069n = r11
            r10.f35062f = r2
            return
    }

    public final Z3.G a(int r8) {
            r7 = this;
            Z3.G r0 = new Z3.G
            int[] r1 = r7.f35069n
            r1 = r1[r8]
            long r1 = (long) r1
            long r3 = r7.f35061e
            r5 = 1
            long r5 = (long) r5
            long r3 = r3 * r5
            int r5 = r7.f35062f
            long r5 = (long) r5
            long r3 = r3 / r5
            long r3 = r3 * r1
            long[] r7 = r7.f35068m
            r7 = r7[r8]
            r0.<init>(r3, r7)
            return r0
    }

    public final Z3.F.a b(long r6) {
            r5 = this;
            int r0 = r5.f35067k
            if (r0 != 0) goto L13
            Z3.F$a r6 = new Z3.F$a
            Z3.G r7 = new Z3.G
            r0 = 0
            long r2 = r5.l
            r7.<init>(r0, r2)
            r6.<init>(r7, r7)
            return r6
        L13:
            long r0 = r5.f35061e
            r2 = 1
            long r3 = (long) r2
            long r0 = r0 * r3
            int r3 = r5.f35062f
            long r3 = (long) r3
            long r0 = r0 / r3
            long r6 = r6 / r0
            int r6 = (int) r6
            int[] r7 = r5.f35069n
            int r7 = C3.d0.e(r7, r6, r2, r2)
            int[] r0 = r5.f35069n
            r0 = r0[r7]
            if (r0 != r6) goto L34
            Z3.F$a r6 = new Z3.F$a
            Z3.G r5 = r5.a(r7)
            r6.<init>(r5, r5)
            return r6
        L34:
            Z3.G r6 = r5.a(r7)
            int r7 = r7 + r2
            long[] r0 = r5.f35068m
            int r0 = r0.length
            if (r7 >= r0) goto L48
            Z3.F$a r0 = new Z3.F$a
            Z3.G r5 = r5.a(r7)
            r0.<init>(r6, r5)
            return r0
        L48:
            Z3.F$a r5 = new Z3.F$a
            r5.<init>(r6, r6)
            return r5
    }
}
