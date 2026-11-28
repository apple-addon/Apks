package p392t2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f75835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f75836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f75837c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.List<java.util.List<byte[]>> f75838d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f75839e;

    public f(java.lang.String r1, java.lang.String r2, java.util.List r3, java.lang.String r4) {
            r0 = this;
            r0.<init>()
            r1.getClass()
            r0.f75835a = r1
            r2.getClass()
            r0.f75836b = r2
            r0.f75837c = r4
            r3.getClass()
            java.util.List r3 = (java.util.List) r3
            r0.f75838d = r3
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r1)
            java.lang.String r1 = "-"
            r3.append(r1)
            r3.append(r2)
            r3.append(r1)
            r3.append(r4)
            java.lang.String r1 = r3.toString()
            r0.f75839e = r1
            return
    }

    public final java.lang.String toString() {
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "FontRequest {mProviderAuthority: "
            r1.<init>(r2)
            java.lang.String r2 = r6.f75835a
            r1.append(r2)
            java.lang.String r2 = ", mProviderPackage: "
            r1.append(r2)
            java.lang.String r2 = r6.f75836b
            r1.append(r2)
            java.lang.String r2 = ", mQuery: "
            r1.append(r2)
            java.lang.String r2 = r6.f75837c
            r1.append(r2)
            java.lang.String r2 = ", mCertificates:"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.append(r1)
            r1 = 0
            r2 = r1
        L33:
            java.util.List<java.util.List<byte[]>> r3 = r6.f75838d
            int r4 = r3.size()
            if (r2 >= r4) goto L6f
            java.lang.String r4 = " ["
            r0.append(r4)
            java.lang.Object r3 = r3.get(r2)
            java.util.List r3 = (java.util.List) r3
            r4 = r1
        L47:
            int r5 = r3.size()
            if (r4 >= r5) goto L67
            java.lang.String r5 = " \""
            r0.append(r5)
            java.lang.Object r5 = r3.get(r4)
            byte[] r5 = (byte[]) r5
            java.lang.String r5 = android.util.Base64.encodeToString(r5, r1)
            r0.append(r5)
            java.lang.String r5 = "\""
            r0.append(r5)
            int r4 = r4 + 1
            goto L47
        L67:
            java.lang.String r3 = " ]"
            r0.append(r3)
            int r2 = r2 + 1
            goto L33
        L6f:
            java.lang.String r6 = "}mCertificatesArray: 0"
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            return r6
    }
}
