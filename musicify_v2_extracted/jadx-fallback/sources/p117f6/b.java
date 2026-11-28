package p117f6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements p117f6.d<android.net.Uri, java.io.File> {
    @Override // p117f6.d
    public final java.io.File a(android.net.Uri r2, p178i6.k r3) {
            r1 = this;
            android.net.Uri r2 = (android.net.Uri) r2
            boolean r1 = p276n6.g.d(r2)
            if (r1 != 0) goto L52
            java.lang.String r1 = r2.getScheme()
            java.lang.String r3 = "file"
            if (r1 == 0) goto L16
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L52
        L16:
            java.lang.String r1 = r2.getPath()
            if (r1 != 0) goto L1e
            java.lang.String r1 = ""
        L1e:
            r0 = 47
            boolean r1 = Gj.A.c0(r1, r0)
            if (r1 == 0) goto L52
            java.util.List r1 = r2.getPathSegments()
            java.lang.Object r1 = p042bi.v.d0(r1)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L52
            java.lang.String r1 = r2.getScheme()
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 == 0) goto L48
            java.lang.String r1 = r2.getPath()
            if (r1 == 0) goto L52
            java.io.File r2 = new java.io.File
            r2.<init>(r1)
            return r2
        L48:
            java.io.File r1 = new java.io.File
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            return r1
        L52:
            r1 = 0
            return r1
    }
}
