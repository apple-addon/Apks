package Sb;

/* JADX INFO: renamed from: Sb.l5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2235l5 implements p398t8.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C2214i5 f20308a;

    public C2235l5(C2214i5 c2214i5) {
        this.f20308a = c2214i5;
    }

    @Override // p398t8.c
    public final String getIdForDownloadProgress() {
        return String.valueOf(this.f20308a.f20223h);
    }

    @Override // p398t8.c
    public final void onDownloadProgressChanged(float f10) {
        C2214i5 c2214i5 = this.f20308a;
        C2214i5.c(c2214i5, new C2221j5(c2214i5, f10, 0));
    }

    @Override // p398t8.c
    public final void onDownloadStateChanged(p398t8.b bVar, p398t8.d newState) {
        kotlin.jvm.internal.l.g(newState, "newState");
        if (newState == p398t8.d.SERVICE_DOWNLOAD_NUMBER_UPDATE) {
            return;
        }
        C2214i5 c2214i5 = this.f20308a;
        C2214i5.c(c2214i5, new C2228k5(c2214i5, bVar, newState, 0));
    }

    @Override // p398t8.c
    public final boolean shouldReceiveDownloadProgress() {
        return this.f20308a.f20223h > 0;
    }
}
