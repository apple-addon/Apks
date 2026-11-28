package W1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.String f24729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f24730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f24731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f24732d;

    public static java.lang.String a(int r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "00000000"
            r0.<init>(r1)
            java.lang.String r2 = java.lang.Integer.toHexString(r2)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "#"
            r0.<init>(r1)
            int r1 = r2.length()
            int r1 = r1 + (-8)
            java.lang.String r2 = r2.substring(r1)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r3.f24729a
            r2 = 58
            java.lang.String r0 = H.C1151a.f(r0, r1, r2)
            int r1 = r3.f24730b
            switch(r1) {
                case 900: goto L3f;
                case 901: goto L31;
                case 902: goto L1f;
                case 903: goto L19;
                default: goto L12;
            }
        L12:
            java.lang.String r3 = "????"
            java.lang.String r3 = A.c.d(r0, r3)
            return r3
        L19:
            r3 = 0
            java.lang.String r3 = A.c.d(r0, r3)
            return r3
        L1f:
            java.lang.StringBuilder r0 = G3.f.c(r0)
            int r3 = r3.f24731c
            java.lang.String r3 = a(r3)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
        L31:
            java.lang.StringBuilder r0 = G3.f.c(r0)
            float r3 = r3.f24732d
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
        L3f:
            java.lang.StringBuilder r0 = G3.f.c(r0)
            int r3 = r3.f24731c
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
