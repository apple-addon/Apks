package p115F6;

import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.library.fragments.LibraryFragment;
import com.apple.android.music.library2.LibraryRecyclerContentFragment;
import com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.C19981l;
import p829q8.AbstractC21959F4;

/* JADX INFO: renamed from: F6.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1296f implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3935a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f3936b;

    public /* synthetic */ RunnableC1296f(Object obj, int i10) {
        this.f3935a = i10;
        this.f3936b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3935a) {
            case 0:
                ((AbstractC10525l) this.f3936b).release();
                return;
            case 1:
                ((AtomicBoolean) this.f3936b).set(true);
                return;
            case 2:
                ((LibraryFragment) this.f3936b).m16499D1();
                return;
            case 3:
                AbstractC21959F4 abstractC21959F4 = ((LibraryRecyclerContentFragment) this.f3936b).f45349x;
                if (abstractC21959F4 != null) {
                    abstractC21959F4.f71623a0.setRefreshing(false);
                    return;
                } else {
                    C19981l.m26531m("binding");
                    throw null;
                }
            default:
                FPDILicenseRequest.onDrmSessionManagerError$lambda$7((FPDILicenseRequest) this.f3936b);
                return;
        }
    }
}
