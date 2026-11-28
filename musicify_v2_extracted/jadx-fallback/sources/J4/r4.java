package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r4 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Uf.l0 f8984d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Uf.l0 f8985e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final java.lang.String f8986f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final java.lang.String f8987g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final java.lang.String f8988h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f8990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.os.Bundle f8991c;

    static {
            r0 = 40010(0x9c4a, float:5.6066E-41)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            Uf.l0 r0 = Uf.E.E(r0)
            J4.r4.f8984d = r0
            r0 = 50000(0xc350, float:7.0065E-41)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            r0 = 50001(0xc351, float:7.0066E-41)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            r0 = 50002(0xc352, float:7.0068E-41)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            r0 = 50003(0xc353, float:7.0069E-41)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            r0 = 50004(0xc354, float:7.007E-41)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            r0 = 50005(0xc355, float:7.0072E-41)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
            r0 = 50006(0xc356, float:7.0073E-41)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r1, r2, r3, r4, r5, r6, r7}
            r1 = 7
            com.apple.android.music.library3.librarypin.q.g(r1, r0)
            Uf.l0 r0 = Uf.E.s(r1, r0)
            J4.r4.f8985e = r0
            int r0 = C3.d0.f1720a
            r0 = 0
            r1 = 36
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            J4.r4.f8986f = r0
            r0 = 1
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            J4.r4.f8987g = r0
            r0 = 2
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            J4.r4.f8988h = r0
            return
    }

    public r4(int r3) {
            r2 = this;
            r2.<init>()
            if (r3 == 0) goto L7
            r0 = 1
            goto L8
        L7:
            r0 = 0
        L8:
            java.lang.String r1 = "commandCode shouldn't be COMMAND_CODE_CUSTOM"
            F3.m.m(r1, r0)
            r2.f8989a = r3
            java.lang.String r3 = ""
            r2.f8990b = r3
            android.os.Bundle r3 = android.os.Bundle.EMPTY
            r2.f8991c = r3
            return
    }

    public r4(java.lang.String r2, android.os.Bundle r3) {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f8989a = r0
            r2.getClass()
            r1.f8990b = r2
            android.os.Bundle r2 = new android.os.Bundle
            r3.getClass()
            r2.<init>(r3)
            r1.f8991c = r2
            return
    }

    public static J4.r4 a(android.os.Bundle r2) {
            java.lang.String r0 = J4.r4.f8986f
            r1 = 0
            int r0 = r2.getInt(r0, r1)
            if (r0 == 0) goto Lf
            J4.r4 r2 = new J4.r4
            r2.<init>(r0)
            return r2
        Lf:
            java.lang.String r0 = J4.r4.f8987g
            java.lang.String r0 = r2.getString(r0)
            r0.getClass()
            java.lang.String r1 = J4.r4.f8988h
            android.os.Bundle r2 = r2.getBundle(r1)
            android.os.Bundle r2 = C3.d0.n(r2)
            J4.r4 r1 = new J4.r4
            if (r2 != 0) goto L28
            android.os.Bundle r2 = android.os.Bundle.EMPTY
        L28:
            r1.<init>(r0, r2)
            return r1
    }

    public final android.os.Bundle b() {
            r3 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = J4.r4.f8986f
            int r2 = r3.f8989a
            r0.putInt(r1, r2)
            java.lang.String r1 = J4.r4.f8987g
            java.lang.String r2 = r3.f8990b
            r0.putString(r1, r2)
            java.lang.String r1 = J4.r4.f8988h
            android.os.Bundle r3 = r3.f8991c
            r0.putBundle(r1, r3)
            return r0
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof J4.r4
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            J4.r4 r4 = (J4.r4) r4
            int r0 = r4.f8989a
            int r2 = r3.f8989a
            if (r2 != r0) goto L1a
            java.lang.String r3 = r3.f8990b
            java.lang.String r4 = r4.f8990b
            boolean r3 = android.text.TextUtils.equals(r3, r4)
            if (r3 == 0) goto L1a
            r3 = 1
            return r3
        L1a:
            return r1
    }

    public final int hashCode() {
            r1 = this;
            int r0 = r1.f8989a
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = r1.f8990b
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r0}
            int r1 = java.util.Objects.hash(r1)
            return r1
    }
}
