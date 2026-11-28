package J4;

import C3.C1004w;
import android.view.View;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.C4035q0;
import com.apple.android.music.library2.LibraryMainContentEpoxyController;

/* JADX INFO: renamed from: J4.m1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1431m1 implements C1004w.a, Pd.b.a, com.airbnb.epoxy.e0, Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8746b;

    public /* synthetic */ C1431m1(Object obj, int i10) {
        this.f8745a = i10;
        this.f8746b = obj;
    }

    @Override // Dh.e
    public void accept(Object obj) throws Throwable {
        Object obj2 = this.f8746b;
        switch (this.f8745a) {
            case 3:
                Throwable updateLibraryResult = (Throwable) obj;
                com.apple.android.music.library2.J.a aVar = com.apple.android.music.library2.J.f44065t;
                kotlin.jvm.internal.l.g(updateLibraryResult, "updateLibraryResult");
                p080dc.c.d("BaseVM", "updateLibrary: " + updateLibraryResult.getMessage(), true);
                com.apple.android.music.library2.J j10 = (com.apple.android.music.library2.J) obj2;
                j10.getClass();
                j10.showLoader(false);
                j10.getLibraryViewModel().updatePullToRefreshState(false);
                if (j10.getViewLifecycleOwnerLiveData().getValue() != null) {
                    j10.a1(SVMediaError.a.Unknown);
                }
                break;
            default:
                ((Dh.e) obj2).accept((com.apple.android.medialibrary.results.l) obj);
                break;
        }
    }

    @Override // Pd.b.a
    public Object d() {
        return ((Od.c) this.f8746b).c();
    }

    @Override // com.airbnb.epoxy.e0
    public void i(AbstractC3245w abstractC3245w, Object obj, View view, int i10) {
        LibraryMainContentEpoxyController.buildModels$lambda$4$lambda$1((LibraryMainContentEpoxyController) this.f8746b, (C4035q0) abstractC3245w, (AbstractC3235l.a) obj, view, i10);
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((z3.F.c) obj).onRepeatModeChanged(((C1441o1.c) this.f8746b).f8863a.f8804h);
    }
}
