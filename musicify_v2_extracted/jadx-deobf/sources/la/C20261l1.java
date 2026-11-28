package la;

import com.apple.android.music.viewmodel.FloatingElementsViewModel;
import p112F3.C1255m;
import p438V0.C7017y;
import p984z0.InterfaceC25546Q;

/* JADX INFO: renamed from: la.l1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20261l1 implements InterfaceC25546Q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ FloatingElementsViewModel f65698a;

    public C20261l1(FloatingElementsViewModel floatingElementsViewModel) {
        this.f65698a = floatingElementsViewModel;
    }

    @Override // p984z0.InterfaceC25546Q
    public final void dispose() {
        long j10 = C7017y.f23611h;
        int iM2187L = C1255m.m2187L(j10);
        FloatingElementsViewModel floatingElementsViewModel = this.f65698a;
        floatingElementsViewModel.setContainerTopGradientOverlayColor(iM2187L);
        floatingElementsViewModel.setContainerBottomGradientOverlayColor(C1255m.m2187L(j10));
    }
}
