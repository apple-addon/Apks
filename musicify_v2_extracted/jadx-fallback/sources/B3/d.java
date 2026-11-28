package B3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.lang.String f874a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.lang.String f875b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.lang.String f876c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.lang.String f877d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.lang.String f878e = null;

    static {
            int r0 = C3.d0.f1720a
            r0 = 0
            r1 = 36
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            B3.d.f874a = r0
            r0 = 1
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            B3.d.f875b = r0
            r0 = 2
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            B3.d.f876c = r0
            r0 = 3
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            B3.d.f877d = r0
            r0 = 4
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            B3.d.f878e = r0
            return
    }

    public static android.os.Bundle a(android.text.Spanned r3, java.lang.Object r4, int r5, android.os.Bundle r6) {
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            int r1 = r3.getSpanStart(r4)
            java.lang.String r2 = B3.d.f874a
            r0.putInt(r2, r1)
            java.lang.String r1 = B3.d.f875b
            int r2 = r3.getSpanEnd(r4)
            r0.putInt(r1, r2)
            java.lang.String r1 = B3.d.f876c
            int r3 = r3.getSpanFlags(r4)
            r0.putInt(r1, r3)
            java.lang.String r3 = B3.d.f877d
            r0.putInt(r3, r5)
            if (r6 == 0) goto L2c
            java.lang.String r3 = B3.d.f878e
            r0.putBundle(r3, r6)
        L2c:
            return r0
    }
}
