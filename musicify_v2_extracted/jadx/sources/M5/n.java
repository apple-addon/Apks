package M5;

import Nj.InterfaceC1721r0;
import com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f12273b;

    public /* synthetic */ n(Object obj, int i10) {
        this.f12272a = i10;
        this.f12273b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12272a) {
            case 0:
                InterfaceC1721r0 interfaceC1721r0 = (InterfaceC1721r0) this.f12273b;
                if (interfaceC1721r0 != null) {
                    interfaceC1721r0.a(null);
                }
                break;
            default:
                FPDILicenseRequest.release$lambda$6((FPDILicenseRequest) this.f12273b);
                break;
        }
    }
}
