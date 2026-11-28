package F6;

import com.apple.android.music.library.fragments.LibraryFragment;
import com.apple.android.music.library2.LibraryRecyclerContentFragment;
import com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest;
import java.util.concurrent.atomic.AtomicBoolean;
import p338q8.F4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3923b;

    public /* synthetic */ f(Object obj, int i10) {
        this.f3922a = i10;
        this.f3923b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3922a) {
            case 0:
                ((com.apple.android.medialibrary.results.l) this.f3923b).release();
                return;
            case 1:
                ((AtomicBoolean) this.f3923b).set(true);
                return;
            case 2:
                ((LibraryFragment) this.f3923b).D1();
                return;
            case 3:
                F4 f10 = ((LibraryRecyclerContentFragment) this.f3923b).f44121x;
                if (f10 != null) {
                    f10.f69915a0.setRefreshing(false);
                    return;
                } else {
                    kotlin.jvm.internal.l.m("binding");
                    throw null;
                }
            default:
                FPDILicenseRequest.onDrmSessionManagerError$lambda$7((FPDILicenseRequest) this.f3923b);
                return;
        }
    }
}
