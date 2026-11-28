package A3;

import J4.C1373a3;
import X3.C2711e;
import com.apple.android.music.search2.RecentlySearchedFragment;
import com.google.android.exoplayer2.audio.AudioRendererEventListener;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f164b;

    public /* synthetic */ b(Object obj, int i10) {
        this.f163a = i10;
        this.f164b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f164b;
        switch (this.f163a) {
            case 0:
                c.a aVar = (c.a) obj;
                if (c.this.f168d) {
                    androidx.media3.exoplayer.c.this.J0(false, 3);
                }
                break;
            case 1:
                ((C1373a3) obj).M();
                break;
            case 2:
                ((Qg.f) obj).a();
                break;
            case 3:
                C2711e.this.f25587h.d();
                break;
            case 4:
                int i10 = RecentlySearchedFragment.f49053m0;
                com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
                com.apple.android.music.metrics.c.i((RecentlySearchedFragment) obj, null);
                break;
            case 5:
                ((AudioRendererEventListener.EventDispatcher) obj).lambda$filledFirstDecodedBuffer$7();
                break;
            case 6:
                ((com.google.android.material.timepicker.a) obj).q();
                break;
            default:
                int i11 = p089e.i.f56998V;
                ((p089e.i) obj).invalidateOptionsMenu();
                break;
        }
    }
}
