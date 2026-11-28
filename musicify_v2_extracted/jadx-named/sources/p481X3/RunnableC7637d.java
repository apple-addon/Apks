package p481X3;

import com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest;

/* JADX INFO: renamed from: X3.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC7637d implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25923a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f25924b;

    public /* synthetic */ RunnableC7637d(Object obj, int i10) {
        this.f25923a = i10;
        this.f25924b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f25923a) {
            case 0:
                ((C7638e) this.f25924b).f25932h.mo10133b();
                break;
            default:
                FPDILicenseRequest.generateChallenge$lambda$5((FPDILicenseRequest) this.f25924b);
                break;
        }
    }
}
