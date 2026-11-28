package A6;

import C3.C1004w;
import I3.s0;
import J4.C1441o1;
import J4.m4;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.apple.android.music.library.LibraryShowsDetailViewModel;
import com.apple.android.music.library.fragments.X;
import p509z3.F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements G6.a, C1004w.a, Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f342b;

    public /* synthetic */ i(Object obj, int i10) {
        this.f341a = i10;
        this.f342b = obj;
    }

    @Override // Dh.e
    public void accept(Object obj) throws Throwable {
        switch (this.f341a) {
            case 3:
                ((LibraryShowsDetailViewModel) this.f342b).lambda$loadData$1((Boolean) obj);
                break;
            default:
                SwipeRefreshLayout swipeRefreshLayout = ((X) this.f342b).f43964a.f43967L;
                if (swipeRefreshLayout != null) {
                    swipeRefreshLayout.setRefreshing(false);
                }
                break;
        }
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        F.c cVar = (F.c) obj;
        switch (this.f341a) {
            case 1:
                cVar.onPlaybackParametersChanged(((s0) this.f342b).f7153o);
                break;
            default:
                m4 m4Var = ((C1441o1.c) this.f342b).f8863a;
                cVar.onDeviceVolumeChanged(m4Var.f8815t, m4Var.f8816u);
                break;
        }
    }
}
