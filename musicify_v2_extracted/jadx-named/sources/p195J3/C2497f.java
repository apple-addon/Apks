package p195J3;

import ai.C8531h;
import com.airbnb.epoxy.AbstractC10469w;
import com.apple.android.music.concerts.ConcertHubViewModel;
import com.apple.android.music.library2.LibraryMainContentEpoxyController;
import p047C3.C0549w;
import p452Ve.InterfaceC7196f;
import p458W0.C7370e;
import p458W0.InterfaceC7374i;
import p741l1.C20115a;

/* JADX INFO: renamed from: J3.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2497f implements C0549w.a, InterfaceC7374i, AbstractC10469w.b, InterfaceC7196f {
    /* JADX INFO: renamed from: a */
    public static C8531h m3983a(String str) {
        C20115a.m26658c(str);
        return new C8531h();
    }

    @Override // com.airbnb.epoxy.AbstractC10469w.b
    /* JADX INFO: renamed from: b */
    public int mo13b(int i10, int i11, int i12) {
        return LibraryMainContentEpoxyController.buildBannerModel$lambda$41$lambda$40(i10, i11, i12);
    }

    @Override // p458W0.InterfaceC7374i
    /* JADX INFO: renamed from: h */
    public double mo8h(double d10) {
        float[] fArr = C7370e.f24984a;
        return C7370e.m9827c(C7370e.f24987d, d10);
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC2489b) obj).getClass();
    }

    @Override // p452Ve.InterfaceC7196f
    public void onFailure(Exception exc) {
        ConcertHubViewModel.getCurrentLocation$lambda$6(exc);
    }
}
