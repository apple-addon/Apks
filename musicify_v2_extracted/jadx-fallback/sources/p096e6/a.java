package p096e6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements p096e6.b<java.io.File> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f57122a;

    public a(boolean r1) {
            r0 = this;
            r0.<init>()
            r0.f57122a = r1
            return
    }

    @Override // p096e6.b
    public final java.lang.String a(java.io.File r1, p178i6.k r2) {
            r0 = this;
            java.io.File r1 = (java.io.File) r1
            boolean r0 = r0.f57122a
            if (r0 == 0) goto L23
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = r1.getPath()
            r0.append(r2)
            r2 = 58
            r0.append(r2)
            long r1 = r1.lastModified()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        L23:
            java.lang.String r0 = r1.getPath()
            return r0
    }
}
