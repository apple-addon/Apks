package V8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.String f23519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.String f23520b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p199j7.a f23521c;

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            boolean r0 = r5 instanceof V8.e
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            V8.e r5 = (V8.e) r5
            j7.a r0 = r5.f23521c
            r2 = 1
            if (r0 == 0) goto L16
            j7.a r3 = r4.f23521c
            if (r3 == 0) goto L16
            boolean r0 = r0.equals(r3)
            goto L17
        L16:
            r0 = r2
        L17:
            java.lang.String r5 = r5.f23520b
            java.lang.String r4 = r4.f23520b
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L24
            if (r0 == 0) goto L24
            return r2
        L24:
            return r1
    }

    public final int hashCode() {
            r0 = this;
            java.lang.String r0 = r0.f23520b
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ThumbnailModel{requestedURL="
            r0.<init>(r1)
            java.lang.String r2 = r2.f23519a
            java.lang.String r1 = "}"
            java.lang.String r2 = J3.B.a(r0, r2, r1)
            return r2
    }
}
