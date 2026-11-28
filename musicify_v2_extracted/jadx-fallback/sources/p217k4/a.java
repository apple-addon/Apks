package p217k4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements z3.z.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final p509z3.r f61864g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final p509z3.r f61865h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f61866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f61867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f61868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f61869d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f61870e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f61871f;

    static {
            z3.r$a r0 = new z3.r$a
            r0.<init>()
            java.lang.String r1 = "application/id3"
            java.lang.String r1 = p509z3.A.n(r1)
            r0.f86959n = r1
            z3.r r1 = new z3.r
            r1.<init>(r0)
            p217k4.a.f61864g = r1
            z3.r$a r0 = new z3.r$a
            r0.<init>()
            java.lang.String r1 = "application/x-scte35"
            java.lang.String r1 = p509z3.A.n(r1)
            r0.f86959n = r1
            z3.r r1 = new z3.r
            r1.<init>(r0)
            p217k4.a.f61865h = r1
            return
    }

    public a(java.lang.String r1, java.lang.String r2, long r3, long r5, byte[] r7) {
            r0 = this;
            r0.<init>()
            r0.f61866a = r1
            r0.f61867b = r2
            r0.f61868c = r3
            r0.f61869d = r5
            r0.f61870e = r7
            return
    }

    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            r1 = 0
            if (r7 == 0) goto L41
            java.lang.Class r2 = r7.getClass()
            java.lang.Class<k4.a> r3 = p217k4.a.class
            if (r3 == r2) goto L10
            goto L41
        L10:
            k4.a r7 = (p217k4.a) r7
            long r2 = r6.f61868c
            long r4 = r7.f61868c
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L41
            long r2 = r6.f61869d
            long r4 = r7.f61869d
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L41
            java.lang.String r2 = r6.f61866a
            java.lang.String r3 = r7.f61866a
            boolean r2 = java.util.Objects.equals(r2, r3)
            if (r2 == 0) goto L41
            java.lang.String r2 = r6.f61867b
            java.lang.String r3 = r7.f61867b
            boolean r2 = java.util.Objects.equals(r2, r3)
            if (r2 == 0) goto L41
            byte[] r6 = r6.f61870e
            byte[] r7 = r7.f61870e
            boolean r6 = java.util.Arrays.equals(r6, r7)
            if (r6 == 0) goto L41
            return r0
        L41:
            return r1
    }

    @Override // z3.z.a
    public final byte[] getWrappedMetadataBytes() {
            r1 = this;
            z3.r r0 = r1.getWrappedMetadataFormat()
            if (r0 == 0) goto L9
            byte[] r1 = r1.f61870e
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // z3.z.a
    public final p509z3.r getWrappedMetadataFormat() {
            r2 = this;
            java.lang.String r2 = r2.f61866a
            r2.getClass()
            r0 = -1
            int r1 = r2.hashCode()
            switch(r1) {
                case -1468477611: goto L24;
                case -795945609: goto L19;
                case 1303648457: goto Le;
                default: goto Ld;
            }
        Ld:
            goto L2e
        Le:
            java.lang.String r1 = "https://developer.apple.com/streaming/emsg-id3"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L17
            goto L2e
        L17:
            r0 = 2
            goto L2e
        L19:
            java.lang.String r1 = "https://aomedia.org/emsg/ID3"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L22
            goto L2e
        L22:
            r0 = 1
            goto L2e
        L24:
            java.lang.String r1 = "urn:scte:scte35:2014:bin"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L2d
            goto L2e
        L2d:
            r0 = 0
        L2e:
            switch(r0) {
                case 0: goto L36;
                case 1: goto L33;
                case 2: goto L33;
                default: goto L31;
            }
        L31:
            r2 = 0
            return r2
        L33:
            z3.r r2 = p217k4.a.f61864g
            return r2
        L36:
            z3.r r2 = p217k4.a.f61865h
            return r2
    }

    public final int hashCode() {
            r6 = this;
            int r0 = r6.f61871f
            if (r0 != 0) goto L3c
            r0 = 0
            java.lang.String r1 = r6.f61866a
            if (r1 == 0) goto Le
            int r1 = r1.hashCode()
            goto Lf
        Le:
            r1 = r0
        Lf:
            r2 = 527(0x20f, float:7.38E-43)
            int r2 = r2 + r1
            int r2 = r2 * 31
            java.lang.String r1 = r6.f61867b
            if (r1 == 0) goto L1c
            int r0 = r1.hashCode()
        L1c:
            int r2 = r2 + r0
            int r2 = r2 * 31
            long r0 = r6.f61868c
            r3 = 32
            long r4 = r0 >>> r3
            long r0 = r0 ^ r4
            int r0 = (int) r0
            int r2 = r2 + r0
            int r2 = r2 * 31
            long r0 = r6.f61869d
            long r3 = r0 >>> r3
            long r0 = r0 ^ r3
            int r0 = (int) r0
            int r2 = r2 + r0
            int r2 = r2 * 31
            byte[] r0 = r6.f61870e
            int r0 = java.util.Arrays.hashCode(r0)
            int r0 = r0 + r2
            r6.f61871f = r0
        L3c:
            int r6 = r6.f61871f
            return r6
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "EMSG: scheme="
            r0.<init>(r1)
            java.lang.String r1 = r3.f61866a
            r0.append(r1)
            java.lang.String r1 = ", id="
            r0.append(r1)
            long r1 = r3.f61869d
            r0.append(r1)
            java.lang.String r1 = ", durationMs="
            r0.append(r1)
            long r1 = r3.f61868c
            r0.append(r1)
            java.lang.String r1 = ", value="
            r0.append(r1)
            java.lang.String r3 = r3.f61867b
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
