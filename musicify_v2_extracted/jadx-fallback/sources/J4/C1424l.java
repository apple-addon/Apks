package J4;

/* JADX INFO: renamed from: J4.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1424l {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final java.lang.String f8687g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final java.lang.String f8688h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final java.lang.String f8689i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final java.lang.String f8690j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final java.lang.String f8691k = null;
    public static final java.lang.String l = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f8694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f8695d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final android.os.Bundle f8696e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f8697f;

    static {
            int r0 = C3.d0.f1720a
            r0 = 0
            r1 = 36
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            J4.C1424l.f8687g = r0
            r0 = 1
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            J4.C1424l.f8688h = r0
            r0 = 2
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            J4.C1424l.f8689i = r0
            r0 = 3
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            J4.C1424l.f8690j = r0
            r0 = 4
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            J4.C1424l.f8691k = r0
            r0 = 5
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            J4.C1424l.l = r0
            return
    }

    public C1424l(int r1, int r2, java.lang.String r3, int r4, android.os.Bundle r5, int r6) {
            r0 = this;
            r0.<init>()
            r0.f8692a = r1
            r0.f8693b = r2
            r0.f8694c = r3
            r0.f8695d = r4
            r0.f8696e = r5
            r0.f8697f = r6
            return
    }

    public C1424l(java.lang.String r8, int r9, android.os.Bundle r10) {
            r7 = this;
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>(r10)
            r1 = 1010001300(0x3c336594, float:0.010949511)
            r2 = 9
            r6 = 0
            r0 = r7
            r3 = r8
            r4 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public static J4.C1424l a(android.os.Bundle r9) {
            java.lang.String r0 = J4.C1424l.f8687g
            r1 = 0
            int r3 = r9.getInt(r0, r1)
            java.lang.String r0 = J4.C1424l.f8691k
            int r4 = r9.getInt(r0, r1)
            java.lang.String r0 = J4.C1424l.f8688h
            java.lang.String r5 = r9.getString(r0)
            r5.getClass()
            java.lang.String r0 = J4.C1424l.f8689i
            boolean r2 = r9.containsKey(r0)
            F3.m.n(r2)
            int r6 = r9.getInt(r0)
            java.lang.String r0 = J4.C1424l.f8690j
            android.os.Bundle r0 = r9.getBundle(r0)
            java.lang.String r2 = J4.C1424l.l
            int r8 = r9.getInt(r2, r1)
            J4.l r2 = new J4.l
            if (r0 != 0) goto L35
            android.os.Bundle r0 = android.os.Bundle.EMPTY
        L35:
            r7 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8)
            return r2
    }

    public final android.os.Bundle b() {
            r3 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = J4.C1424l.f8687g
            int r2 = r3.f8692a
            r0.putInt(r1, r2)
            java.lang.String r1 = J4.C1424l.f8688h
            java.lang.String r2 = r3.f8694c
            r0.putString(r1, r2)
            java.lang.String r1 = J4.C1424l.f8689i
            int r2 = r3.f8695d
            r0.putInt(r1, r2)
            java.lang.String r1 = J4.C1424l.f8690j
            android.os.Bundle r2 = r3.f8696e
            r0.putBundle(r1, r2)
            java.lang.String r1 = J4.C1424l.f8691k
            int r2 = r3.f8693b
            r0.putInt(r1, r2)
            java.lang.String r1 = J4.C1424l.l
            int r3 = r3.f8697f
            r0.putInt(r1, r3)
            return r0
    }
}
