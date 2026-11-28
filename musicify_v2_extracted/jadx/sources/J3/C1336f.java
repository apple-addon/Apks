package J3;

import C3.C1004w;
import Ve.InterfaceC2603f;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.concerts.ConcertHubViewModel;
import com.apple.android.music.library2.LibraryMainContentEpoxyController;

/* JADX INFO: renamed from: J3.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1336f implements C1004w.a, W0.i, AbstractC3245w.b, InterfaceC2603f {
    public static p020ai.h a(String str) {
        p234l1.a.c(str);
        return new p020ai.h();
    }

    @Override // com.airbnb.epoxy.AbstractC3245w.b
    public int b(int i10, int i11, int i12) {
        return LibraryMainContentEpoxyController.buildBannerModel$lambda$41$lambda$40(i10, i11, i12);
    }

    @Override // W0.i
    public double h(double d10) {
        float[] fArr = W0.e.f24662a;
        return W0.e.c(W0.e.f24665d, d10);
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((InterfaceC1328b) obj).getClass();
    }

    @Override // Ve.InterfaceC2603f
    public void onFailure(Exception exc) {
        ConcertHubViewModel.getCurrentLocation$lambda$6(exc);
    }
}
