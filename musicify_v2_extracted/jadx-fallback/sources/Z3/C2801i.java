package Z3;

/* JADX INFO: renamed from: Z3.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C2801i implements Z3.F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f28081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f28082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f28083c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f28084d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f28085e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f28086f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f28087g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f28088h;

    public C2801i(long r2, long r4, int r6, int r7, boolean r8, boolean r9) {
            r1 = this;
            r1.<init>()
            r1.f28081a = r2
            r1.f28082b = r4
            r0 = -1
            if (r7 != r0) goto Lb
            r7 = 1
        Lb:
            r1.f28083c = r7
            r1.f28085e = r6
            r1.f28087g = r8
            r1.f28088h = r9
            r7 = -1
            int r9 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r9 != 0) goto L23
            r1.f28084d = r7
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r1.f28086f = r2
            return
        L23:
            long r2 = r2 - r4
            r1.f28084d = r2
            r4 = 0
            long r2 = java.lang.Math.max(r4, r2)
            r4 = 8000000(0x7a1200, double:3.952525E-317)
            long r2 = r2 * r4
            long r4 = (long) r6
            long r2 = r2 / r4
            r1.f28086f = r2
            return
    }

    @Override // Z3.F
    public final boolean a() {
            r0 = this;
            boolean r0 = r0.f28088h
            return r0
    }

    @Override // Z3.F
    public final long getDurationUs() {
            r2 = this;
            long r0 = r2.f28086f
            return r0
    }

    @Override // Z3.F
    public final Z3.F.a getSeekPoints(long r18) {
            r17 = this;
            r0 = r17
            r1 = -1
            long r3 = r0.f28084d
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            long r5 = r0.f28082b
            r7 = 0
            if (r1 != 0) goto L1d
            boolean r2 = r0.f28087g
            if (r2 != 0) goto L1d
            Z3.F$a r0 = new Z3.F$a
            Z3.G r1 = new Z3.G
            r1.<init>(r7, r5)
            r0.<init>(r1, r1)
            return r0
        L1d:
            int r2 = r0.f28085e
            long r9 = (long) r2
            long r9 = r9 * r18
            r11 = 8000000(0x7a1200, double:3.952525E-317)
            long r9 = r9 / r11
            int r13 = r0.f28083c
            long r13 = (long) r13
            long r9 = r9 / r13
            long r9 = r9 * r13
            if (r1 == 0) goto L32
            long r3 = r3 - r13
            long r9 = java.lang.Math.min(r9, r3)
        L32:
            long r3 = java.lang.Math.max(r9, r7)
            long r3 = r3 + r5
            long r9 = r3 - r5
            long r9 = java.lang.Math.max(r7, r9)
            long r9 = r9 * r11
            r15 = r11
            long r11 = (long) r2
            long r9 = r9 / r11
            Z3.G r11 = new Z3.G
            r11.<init>(r9, r3)
            if (r1 == 0) goto L68
            int r1 = (r9 > r18 ? 1 : (r9 == r18 ? 0 : -1))
            if (r1 >= 0) goto L68
            long r3 = r3 + r13
            long r0 = r0.f28081a
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 < 0) goto L54
            goto L68
        L54:
            long r0 = r3 - r5
            long r0 = java.lang.Math.max(r7, r0)
            long r0 = r0 * r15
            long r5 = (long) r2
            long r0 = r0 / r5
            Z3.G r2 = new Z3.G
            r2.<init>(r0, r3)
            Z3.F$a r0 = new Z3.F$a
            r0.<init>(r11, r2)
            return r0
        L68:
            Z3.F$a r0 = new Z3.F$a
            r0.<init>(r11, r11)
            return r0
    }

    @Override // Z3.F
    public final boolean isSeekable() {
            r4 = this;
            long r0 = r4.f28084d
            r2 = -1
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto Lf
            boolean r4 = r4.f28087g
            if (r4 == 0) goto Ld
            goto Lf
        Ld:
            r4 = 0
            return r4
        Lf:
            r4 = 1
            return r4
    }
}
