package p171i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h extends p171i.a<android.net.Uri, java.lang.Boolean> {
    @Override // p171i.a
    public final android.content.Intent a(android.content.Context r1, android.net.Uri r2) {
            r0 = this;
            android.net.Uri r2 = (android.net.Uri) r2
            java.lang.String r0 = "input"
            kotlin.jvm.internal.l.g(r2, r0)
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r1 = "android.media.action.IMAGE_CAPTURE"
            r0.<init>(r1)
            java.lang.String r1 = "output"
            android.content.Intent r0 = r0.putExtra(r1, r2)
            java.lang.String r1 = "Intent(MediaStore.ACTION…tore.EXTRA_OUTPUT, input)"
            kotlin.jvm.internal.l.f(r0, r1)
            return r0
    }

    @Override // p171i.a
    public final p171i.a.C0701a<java.lang.Boolean> b(android.content.Context r1, android.net.Uri r2) {
            r0 = this;
            android.net.Uri r2 = (android.net.Uri) r2
            java.lang.String r0 = "input"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 0
            return r0
    }

    @Override // p171i.a
    public final java.lang.Boolean c(int r1, android.content.Intent r2) {
            r0 = this;
            r0 = -1
            if (r1 != r0) goto L5
            r0 = 1
            goto L6
        L5:
            r0 = 0
        L6:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
    }
}
