package Sb;

/* JADX INFO: renamed from: Sb.l5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2235l5 implements p398t8.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Sb.C2214i5 f20308a;

    public C2235l5(Sb.C2214i5 r1) {
            r0 = this;
            r0.<init>()
            r0.f20308a = r1
            return
    }

    @Override // p398t8.c
    public final java.lang.String getIdForDownloadProgress() {
            r2 = this;
            Sb.i5 r2 = r2.f20308a
            long r0 = r2.f20223h
            java.lang.String r2 = java.lang.String.valueOf(r0)
            return r2
    }

    @Override // p398t8.c
    public final void onDownloadProgressChanged(float r3) {
            r2 = this;
            Sb.j5 r0 = new Sb.j5
            Sb.i5 r2 = r2.f20308a
            r1 = 0
            r0.<init>(r2, r3, r1)
            Sb.C2214i5.c(r2, r0)
            return
    }

    @Override // p398t8.c
    public final void onDownloadStateChanged(p398t8.b r3, p398t8.d r4) {
            r2 = this;
            java.lang.String r0 = "newState"
            kotlin.jvm.internal.l.g(r4, r0)
            t8.d r0 = p398t8.d.SERVICE_DOWNLOAD_NUMBER_UPDATE
            if (r4 != r0) goto La
            return
        La:
            Sb.k5 r0 = new Sb.k5
            Sb.i5 r2 = r2.f20308a
            r1 = 0
            r0.<init>(r2, r3, r4, r1)
            Sb.C2214i5.c(r2, r0)
            return
    }

    @Override // p398t8.c
    public final boolean shouldReceiveDownloadProgress() {
            r4 = this;
            Sb.i5 r4 = r4.f20308a
            long r0 = r4.f20223h
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto Lc
            r4 = 1
            return r4
        Lc:
            r4 = 0
            return r4
    }
}
