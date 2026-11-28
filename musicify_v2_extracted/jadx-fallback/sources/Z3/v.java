package Z3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f28126c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f28127d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f28128e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f28129f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f28130g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f28131h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f28132i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f28133j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Z3.v.a f28134k;
    public final p509z3.z l;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long[] f28135a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long[] f28136b;

        public a(long[] r1, long[] r2) {
                r0 = this;
                r0.<init>()
                r0.f28135a = r1
                r0.f28136b = r2
                return
        }
    }

    public v(int r1, int r2, int r3, int r4, int r5, int r6, int r7, long r8, Z3.v.a r10, p509z3.z r11) {
            r0 = this;
            r0.<init>()
            r0.f28124a = r1
            r0.f28125b = r2
            r0.f28126c = r3
            r0.f28127d = r4
            r0.f28128e = r5
            int r1 = d(r5)
            r0.f28129f = r1
            r0.f28130g = r6
            r0.f28131h = r7
            int r1 = a(r7)
            r0.f28132i = r1
            r0.f28133j = r8
            r0.f28134k = r10
            r0.l = r11
            return
    }

    public v(byte[] r3, int r4) {
            r2 = this;
            r2.<init>()
            C3.I r0 = new C3.I
            int r1 = r3.length
            r0.<init>(r3, r1)
            int r4 = r4 * 8
            r0.m(r4)
            r3 = 16
            int r4 = r0.g(r3)
            r2.f28124a = r4
            int r3 = r0.g(r3)
            r2.f28125b = r3
            r3 = 24
            int r4 = r0.g(r3)
            r2.f28126c = r4
            int r3 = r0.g(r3)
            r2.f28127d = r3
            r3 = 20
            int r3 = r0.g(r3)
            r2.f28128e = r3
            int r3 = d(r3)
            r2.f28129f = r3
            r3 = 3
            int r3 = r0.g(r3)
            int r3 = r3 + 1
            r2.f28130g = r3
            r3 = 5
            int r3 = r0.g(r3)
            int r3 = r3 + 1
            r2.f28131h = r3
            int r3 = a(r3)
            r2.f28132i = r3
            r3 = 36
            long r3 = r0.i(r3)
            r2.f28133j = r3
            r3 = 0
            r2.f28134k = r3
            r2.l = r3
            return
    }

    public static int a(int r1) {
            r0 = 8
            if (r1 == r0) goto L24
            r0 = 12
            if (r1 == r0) goto L22
            r0 = 16
            if (r1 == r0) goto L20
            r0 = 20
            if (r1 == r0) goto L1e
            r0 = 24
            if (r1 == r0) goto L1c
            r0 = 32
            if (r1 == r0) goto L1a
            r1 = -1
            return r1
        L1a:
            r1 = 7
            return r1
        L1c:
            r1 = 6
            return r1
        L1e:
            r1 = 5
            return r1
        L20:
            r1 = 4
            return r1
        L22:
            r1 = 2
            return r1
        L24:
            r1 = 1
            return r1
    }

    public static int d(int r0) {
            switch(r0) {
                case 8000: goto L1d;
                case 16000: goto L1b;
                case 22050: goto L19;
                case 24000: goto L17;
                case 32000: goto L14;
                case 44100: goto L11;
                case 48000: goto Le;
                case 88200: goto Lc;
                case 96000: goto L9;
                case 176400: goto L7;
                case 192000: goto L5;
                default: goto L3;
            }
        L3:
            r0 = -1
            return r0
        L5:
            r0 = 3
            return r0
        L7:
            r0 = 2
            return r0
        L9:
            r0 = 11
            return r0
        Lc:
            r0 = 1
            return r0
        Le:
            r0 = 10
            return r0
        L11:
            r0 = 9
            return r0
        L14:
            r0 = 8
            return r0
        L17:
            r0 = 7
            return r0
        L19:
            r0 = 6
            return r0
        L1b:
            r0 = 5
            return r0
        L1d:
            r0 = 4
            return r0
    }

    public final long b() {
            r4 = this;
            r0 = 0
            long r2 = r4.f28133j
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 != 0) goto Le
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            return r0
        Le:
            r0 = 1000000(0xf4240, double:4.940656E-318)
            long r2 = r2 * r0
            int r4 = r4.f28128e
            long r0 = (long) r4
            long r2 = r2 / r0
            return r2
    }

    public final p509z3.r c(byte[] r4, p509z3.z r5) {
            r3 = this;
            r0 = 4
            r1 = -128(0xffffffffffffff80, float:NaN)
            r4[r0] = r1
            int r0 = r3.f28127d
            if (r0 <= 0) goto La
            goto Lb
        La:
            r0 = -1
        Lb:
            z3.z r1 = r3.l
            if (r1 != 0) goto L10
            goto L14
        L10:
            z3.z r5 = r1.b(r5)
        L14:
            z3.r$a r1 = new z3.r$a
            r1.<init>()
            java.lang.String r2 = "audio/flac"
            java.lang.String r2 = p509z3.A.n(r2)
            r1.f86959n = r2
            r1.f86960o = r0
            int r0 = r3.f28130g
            r1.f86931F = r0
            int r0 = r3.f28128e
            r1.f86932G = r0
            int r0 = C3.d0.f1720a
            java.nio.ByteOrder r0 = java.nio.ByteOrder.LITTLE_ENDIAN
            int r3 = r3.f28131h
            int r3 = C3.d0.A(r3, r0)
            r1.f86933H = r3
            java.util.List r3 = java.util.Collections.singletonList(r4)
            r1.f86962q = r3
            r1.f86957k = r5
            z3.r r3 = new z3.r
            r3.<init>(r1)
            return r3
    }
}
