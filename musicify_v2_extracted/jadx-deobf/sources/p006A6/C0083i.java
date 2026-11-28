package p006A6;

import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.apple.android.music.library.LibraryShowsDetailViewModel;
import com.apple.android.music.library.fragments.C12734X;
import p047C3.C0549w;
import p083Dh.InterfaceC0873e;
import p136G6.InterfaceC1562a;
import p174I3.C2243s0;
import p196J4.C2745m4;
import p196J4.C2754o1;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: A6.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0083i implements InterfaceC1562a, C0549w.a, InterfaceC0873e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f304a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f305b;

    public /* synthetic */ C0083i(Object obj, int i10) {
        this.f304a = i10;
        this.f305b = obj;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) throws Throwable {
        switch (this.f304a) {
            case 3:
                ((LibraryShowsDetailViewModel) this.f305b).lambda$loadData$1((Boolean) obj);
                break;
            default:
                SwipeRefreshLayout swipeRefreshLayout = ((C12734X) this.f305b).f45190a.f45193L;
                if (swipeRefreshLayout != null) {
                    swipeRefreshLayout.setRefreshing(false);
                }
                break;
        }
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        InterfaceC25705F.c cVar = (InterfaceC25705F.c) obj;
        switch (this.f304a) {
            case 1:
                cVar.onPlaybackParametersChanged(((C2243s0) this.f305b).f7226o);
                break;
            default:
                C2745m4 c2745m4 = ((C2754o1.c) this.f305b).f8969a;
                cVar.onDeviceVolumeChanged(c2745m4.f8918t, c2745m4.f8919u);
                break;
        }
    }
}
