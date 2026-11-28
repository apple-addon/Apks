package p117f6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements p117f6.d<java.lang.Integer, android.net.Uri> {
    @Override // p117f6.d
    public final android.net.Uri a(java.lang.Integer r2, p178i6.k r3) {
            r1 = this;
            android.content.Context r1 = r3.f59636a
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            android.content.res.Resources r3 = r1.getResources()     // Catch: android.content.res.Resources.NotFoundException -> L31
            java.lang.String r3 = r3.getResourceEntryName(r2)     // Catch: android.content.res.Resources.NotFoundException -> L31
            if (r3 == 0) goto L31
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r0 = "android.resource://"
            r3.<init>(r0)
            java.lang.String r1 = r1.getPackageName()
            r3.append(r1)
            r1 = 47
            r3.append(r1)
            r3.append(r2)
            java.lang.String r1 = r3.toString()
            android.net.Uri r1 = android.net.Uri.parse(r1)
            return r1
        L31:
            r1 = 0
            return r1
    }
}
