package p196J4;

import com.apple.android.music.common.fragment.MusicContentFragment;
import com.apple.android.music.player.mediarouter.cast.CastRemoteClient;
import p198J6.C2847q;
import p481X3.InterfaceC7633J;

/* JADX INFO: renamed from: J4.Z0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2664Z0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8455a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8456b;

    public /* synthetic */ RunnableC2664Z0(Object obj, int i10) {
        this.f8455a = i10;
        this.f8456b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8455a) {
            case 0:
                C2694e1 c2694e1 = (C2694e1) this.f8456b;
                C2745m4 c2745m4 = c2694e1.f8590H;
                if (c2745m4 != null) {
                    c2694e1.m4333F0(c2745m4, C2745m4.a.f8925c);
                }
                break;
            case 1:
                C2847q c2847q = (C2847q) this.f8456b;
                if (!c2847q.f9337g.isNull()) {
                    c2847q.f9337g.deallocate();
                }
                break;
            case 2:
                ((InterfaceC7633J.a) this.f8456b).mo10132a();
                break;
            case 3:
                MusicContentFragment.C11859i c11859i = ((MusicContentFragment) this.f8456b).f42637d;
                if (c11859i != null) {
                    c11859i.mo5665c();
                }
                break;
            default:
                ((CastRemoteClient) this.f8456b).lambda$updatePlaybackState$7();
                break;
        }
    }
}
