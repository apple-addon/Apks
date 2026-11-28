package X3;

import com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest;

/* JADX INFO: renamed from: X3.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2710d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f25579b;

    public /* synthetic */ RunnableC2710d(Object obj, int i10) {
        this.f25578a = i10;
        this.f25579b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f25578a) {
            case 0:
                ((C2711e) this.f25579b).f25587h.b();
                break;
            default:
                FPDILicenseRequest.generateChallenge$lambda$5((FPDILicenseRequest) this.f25579b);
                break;
        }
    }
}
