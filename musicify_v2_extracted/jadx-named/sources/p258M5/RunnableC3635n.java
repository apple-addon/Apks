package p258M5;

import com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest;
import p292Nj.InterfaceC4124r0;

/* JADX INFO: renamed from: M5.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC3635n implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12424a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f12425b;

    public /* synthetic */ RunnableC3635n(Object obj, int i10) {
        this.f12424a = i10;
        this.f12425b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12424a) {
            case 0:
                InterfaceC4124r0 interfaceC4124r0 = (InterfaceC4124r0) this.f12425b;
                if (interfaceC4124r0 != null) {
                    interfaceC4124r0.mo6132a(null);
                }
                break;
            default:
                FPDILicenseRequest.release$lambda$6((FPDILicenseRequest) this.f12425b);
                break;
        }
    }
}
