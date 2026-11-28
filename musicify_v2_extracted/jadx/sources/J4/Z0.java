package J4;

import com.apple.android.music.common.fragment.MusicContentFragment;
import com.apple.android.music.player.mediarouter.cast.CastRemoteClient;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Z0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8363b;

    public /* synthetic */ Z0(Object obj, int i10) {
        this.f8362a = i10;
        this.f8363b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8362a) {
            case 0:
                C1391e1 c1391e1 = (C1391e1) this.f8363b;
                m4 m4Var = c1391e1.f8495H;
                if (m4Var != null) {
                    c1391e1.F0(m4Var, m4.a.f8821c);
                }
                break;
            case 1:
                J6.q qVar = (J6.q) this.f8363b;
                if (!qVar.f9226g.isNull()) {
                    qVar.f9226g.deallocate();
                }
                break;
            case 2:
                ((X3.J.a) this.f8363b).a();
                break;
            case 3:
                MusicContentFragment.i iVar = ((MusicContentFragment) this.f8363b).f41445d;
                if (iVar != null) {
                    iVar.c();
                }
                break;
            default:
                ((CastRemoteClient) this.f8363b).lambda$updatePlaybackState$7();
                break;
        }
    }
}
