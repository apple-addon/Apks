package p242la;

import F3.m;
import V0.C2558y;
import com.apple.android.music.viewmodel.FloatingElementsViewModel;
import p506z0.Q;

/* JADX INFO: renamed from: la.l1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5354l1 implements Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FloatingElementsViewModel f64060a;

    public C5354l1(FloatingElementsViewModel floatingElementsViewModel) {
        this.f64060a = floatingElementsViewModel;
    }

    @Override // p506z0.Q
    public final void dispose() {
        long j10 = C2558y.f23310h;
        int iL = m.L(j10);
        FloatingElementsViewModel floatingElementsViewModel = this.f64060a;
        floatingElementsViewModel.setContainerTopGradientOverlayColor(iL);
        floatingElementsViewModel.setContainerBottomGradientOverlayColor(m.L(j10));
    }
}
