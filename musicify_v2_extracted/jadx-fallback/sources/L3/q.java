package L3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q implements Z3.InterfaceC2806n {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final java.util.regex.Pattern f11557i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final java.util.regex.Pattern f11558j = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f11559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3.U f11560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3.K f11561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p450w4.e f11562d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f11563e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Z3.InterfaceC2808p f11564f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte[] f11565g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11566h;

    static {
            java.lang.String r0 = "LOCAL:([^,]+)"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            L3.q.f11557i = r0
            java.lang.String r0 = "MPEGTS:(-?\\d+)"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            L3.q.f11558j = r0
            return
    }

    public q(java.lang.String r1, C3.U r2, p450w4.e r3, boolean r4) {
            r0 = this;
            r0.<init>()
            r0.f11559a = r1
            r0.f11560b = r2
            C3.K r1 = new C3.K
            r1.<init>()
            r0.f11561c = r1
            r1 = 1024(0x400, float:1.435E-42)
            byte[] r1 = new byte[r1]
            r0.f11565g = r1
            r0.f11562d = r3
            r0.f11563e = r4
            return
    }

    @Override // Z3.InterfaceC2806n
    public final void a(Z3.InterfaceC2808p r3) {
            r2 = this;
            boolean r0 = r2.f11563e
            if (r0 == 0) goto Lc
            w4.o r0 = new w4.o
            w4.e r1 = r2.f11562d
            r0.<init>(r3, r1)
            r3 = r0
        Lc:
            r2.f11564f = r3
            Z3.F$b r2 = new Z3.F$b
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2.<init>(r0)
            r3.b(r2)
            return
    }

    @Override // Z3.InterfaceC2806n
    public final boolean b(Z3.InterfaceC2807o r6) throws java.io.IOException {
            r5 = this;
            byte[] r0 = r5.f11565g
            Z3.j r6 = (Z3.C2802j) r6
            r1 = 0
            r2 = 6
            r6.peekFully(r0, r1, r2, r1)
            byte[] r0 = r5.f11565g
            C3.K r3 = r5.f11561c
            r3.L(r0, r2)
            boolean r0 = F4.h.a(r3)
            if (r0 == 0) goto L18
            r5 = 1
            return r5
        L18:
            byte[] r0 = r5.f11565g
            r4 = 3
            r6.peekFully(r0, r2, r4, r1)
            byte[] r5 = r5.f11565g
            r6 = 9
            r3.L(r5, r6)
            boolean r5 = F4.h.a(r3)
            return r5
    }

    @Override // Z3.InterfaceC2806n
    public final int c(Z3.InterfaceC2807o r18, Z3.E r19) throws java.io.IOException {
            r17 = this;
            r0 = r17
            Z3.p r1 = r0.f11564f
            r1.getClass()
            r1 = r18
            Z3.j r1 = (Z3.C2802j) r1
            long r1 = r1.f28091c
            int r1 = (int) r1
            int r2 = r0.f11566h
            byte[] r3 = r0.f11565g
            int r4 = r3.length
            r5 = -1
            if (r2 != r4) goto L25
            if (r1 == r5) goto L1a
            r2 = r1
            goto L1b
        L1a:
            int r2 = r3.length
        L1b:
            int r2 = r2 * 3
            int r2 = r2 / 2
            byte[] r2 = java.util.Arrays.copyOf(r3, r2)
            r0.f11565g = r2
        L25:
            byte[] r2 = r0.f11565g
            int r3 = r0.f11566h
            int r4 = r2.length
            int r4 = r4 - r3
            r6 = r18
            Z3.j r6 = (Z3.C2802j) r6
            int r2 = r6.read(r2, r3, r4)
            if (r2 == r5) goto L40
            int r3 = r0.f11566h
            int r3 = r3 + r2
            r0.f11566h = r3
            if (r1 == r5) goto L3e
            if (r3 == r1) goto L40
        L3e:
            r0 = 0
            return r0
        L40:
            C3.K r1 = new C3.K
            byte[] r2 = r0.f11565g
            r1.<init>(r2)
            F4.h.d(r1)
            java.nio.charset.Charset r2 = java.nio.charset.StandardCharsets.UTF_8
            java.lang.String r2 = r1.n(r2)
            r3 = 0
            r6 = r3
            r8 = r6
        L54:
            boolean r10 = android.text.TextUtils.isEmpty(r2)
            r11 = 1
            r12 = 0
            if (r10 != 0) goto Lbe
            java.lang.String r10 = "X-TIMESTAMP-MAP"
            boolean r10 = r2.startsWith(r10)
            if (r10 == 0) goto Lb7
            java.util.regex.Pattern r6 = L3.q.f11557i
            java.util.regex.Matcher r6 = r6.matcher(r2)
            boolean r7 = r6.find()
            if (r7 == 0) goto Lac
            java.util.regex.Pattern r7 = L3.q.f11558j
            java.util.regex.Matcher r7 = r7.matcher(r2)
            boolean r8 = r7.find()
            if (r8 == 0) goto La1
            java.lang.String r2 = r6.group(r11)
            r2.getClass()
            long r8 = F4.h.c(r2)
            java.lang.String r2 = r7.group(r11)
            r2.getClass()
            long r10 = java.lang.Long.parseLong(r2)
            int r2 = C3.d0.f1720a
            java.math.RoundingMode r16 = java.math.RoundingMode.DOWN
            r12 = 1000000(0xf4240, double:4.940656E-318)
            r14 = 90000(0x15f90, double:4.4466E-319)
            long r6 = C3.d0.V(r10, r12, r14, r16)
            goto Lb7
        La1:
            java.lang.String r0 = "X-TIMESTAMP-MAP doesn't contain media timestamp: "
            java.lang.String r0 = r0.concat(r2)
            z3.B r0 = p509z3.B.a(r12, r0)
            throw r0
        Lac:
            java.lang.String r0 = "X-TIMESTAMP-MAP doesn't contain local timestamp: "
            java.lang.String r0 = r0.concat(r2)
            z3.B r0 = p509z3.B.a(r12, r0)
            throw r0
        Lb7:
            java.nio.charset.Charset r2 = java.nio.charset.StandardCharsets.UTF_8
            java.lang.String r2 = r1.n(r2)
            goto L54
        Lbe:
            java.nio.charset.Charset r2 = java.nio.charset.StandardCharsets.UTF_8
            java.lang.String r2 = r1.n(r2)
            if (r2 == 0) goto Lee
            java.util.regex.Pattern r10 = F4.h.f3872a
            java.util.regex.Matcher r10 = r10.matcher(r2)
            boolean r10 = r10.matches()
            if (r10 == 0) goto Le1
        Ld2:
            java.nio.charset.Charset r2 = java.nio.charset.StandardCharsets.UTF_8
            java.lang.String r2 = r1.n(r2)
            if (r2 == 0) goto Lbe
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto Lbe
            goto Ld2
        Le1:
            java.util.regex.Pattern r10 = F4.f.f3846a
            java.util.regex.Matcher r2 = r10.matcher(r2)
            boolean r10 = r2.matches()
            if (r10 == 0) goto Lbe
            r12 = r2
        Lee:
            if (r12 != 0) goto Lf4
            r0.f(r3)
            return r5
        Lf4:
            java.lang.String r1 = r12.group(r11)
            r1.getClass()
            long r1 = F4.h.c(r1)
            long r6 = r6 + r1
            long r10 = r6 - r8
            int r3 = C3.d0.f1720a
            java.math.RoundingMode r16 = java.math.RoundingMode.DOWN
            r12 = 90000(0x15f90, double:4.4466E-319)
            r14 = 1000000(0xf4240, double:4.940656E-318)
            long r3 = C3.d0.V(r10, r12, r14, r16)
            r6 = 8589934592(0x200000000, double:4.243991582E-314)
            long r3 = r3 % r6
            C3.U r6 = r0.f11560b
            long r8 = r6.b(r3)
            long r1 = r8 - r1
            Z3.M r7 = r0.f(r1)
            byte[] r1 = r0.f11565g
            int r2 = r0.f11566h
            C3.K r3 = r0.f11561c
            r3.L(r1, r2)
            int r1 = r0.f11566h
            r7.b(r1, r3)
            int r11 = r0.f11566h
            r10 = 1
            r12 = 0
            r13 = 0
            r7.e(r8, r10, r11, r12, r13)
            return r5
    }

    public final Z3.M f(long r4) {
            r3 = this;
            Z3.p r0 = r3.f11564f
            r1 = 0
            r2 = 3
            Z3.M r0 = r0.track(r1, r2)
            z3.r$a r1 = new z3.r$a
            r1.<init>()
            java.lang.String r2 = "text/vtt"
            java.lang.String r2 = p509z3.A.n(r2)
            r1.f86959n = r2
            java.lang.String r2 = r3.f11559a
            r1.f86950d = r2
            r1.f86964s = r4
            J3.C1365w.a(r1, r0)
            Z3.p r3 = r3.f11564f
            r3.endTracks()
            return r0
    }

    @Override // Z3.InterfaceC2806n
    public final void release() {
            r0 = this;
            return
    }

    @Override // Z3.InterfaceC2806n
    public final void seek(long r1, long r3) {
            r0 = this;
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
    }
}
