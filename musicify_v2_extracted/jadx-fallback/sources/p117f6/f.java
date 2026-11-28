package p117f6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f implements p117f6.d<android.net.Uri, android.net.Uri> {
    @Override // p117f6.d
    public final android.net.Uri a(android.net.Uri r4, p178i6.k r5) {
            r3 = this;
            android.net.Uri r4 = (android.net.Uri) r4
            java.lang.String r3 = r4.getScheme()
            java.lang.String r0 = "android.resource"
            boolean r3 = kotlin.jvm.internal.l.c(r3, r0)
            if (r3 == 0) goto L7d
            java.lang.String r3 = r4.getAuthority()
            if (r3 == 0) goto L7d
            boolean r3 = Gj.A.Q(r3)
            if (r3 == 0) goto L1b
            goto L7d
        L1b:
            java.util.List r3 = r4.getPathSegments()
            java.util.Collection r3 = (java.util.Collection) r3
            int r3 = r3.size()
            r0 = 2
            if (r3 != r0) goto L7d
            java.lang.String r3 = r4.getAuthority()
            if (r3 != 0) goto L30
            java.lang.String r3 = ""
        L30:
            android.content.Context r5 = r5.f59636a
            android.content.pm.PackageManager r5 = r5.getPackageManager()
            android.content.res.Resources r5 = r5.getResourcesForApplication(r3)
            java.util.List r0 = r4.getPathSegments()
            r1 = 0
            java.lang.Object r1 = r0.get(r1)
            java.lang.String r1 = (java.lang.String) r1
            r2 = 1
            java.lang.Object r0 = r0.get(r2)
            java.lang.String r0 = (java.lang.String) r0
            int r5 = r5.getIdentifier(r0, r1, r3)
            if (r5 == 0) goto L6d
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "android.resource://"
            r4.<init>(r0)
            r4.append(r3)
            r3 = 47
            r4.append(r3)
            r4.append(r5)
            java.lang.String r3 = r4.toString()
            android.net.Uri r3 = android.net.Uri.parse(r3)
            return r3
        L6d:
            java.lang.String r3 = "Invalid android.resource URI: "
            java.lang.String r3 = J3.C.e(r4, r3)
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
        L7d:
            r3 = 0
            return r3
    }
}
