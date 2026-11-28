package p096e6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements p096e6.b<android.net.Uri> {
    @Override // p096e6.b
    public final java.lang.String a(android.net.Uri r2, p178i6.k r3) {
            r1 = this;
            android.net.Uri r2 = (android.net.Uri) r2
            java.lang.String r1 = r2.getScheme()
            java.lang.String r0 = "android.resource"
            boolean r1 = kotlin.jvm.internal.l.c(r1, r0)
            if (r1 == 0) goto L33
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r2)
            r2 = 45
            r1.append(r2)
            android.content.Context r2 = r3.f59636a
            android.content.res.Resources r2 = r2.getResources()
            android.content.res.Configuration r2 = r2.getConfiguration()
            android.graphics.Bitmap$Config[] r3 = p276n6.g.f65741a
            int r2 = r2.uiMode
            r2 = r2 & 48
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            return r1
        L33:
            java.lang.String r1 = r2.toString()
            return r1
    }
}
