package p242la;

/* JADX INFO: renamed from: la.l1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5354l1 implements p506z0.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.viewmodel.FloatingElementsViewModel f64060a;

    public C5354l1(com.apple.android.music.viewmodel.FloatingElementsViewModel r1) {
            r0 = this;
            r0.<init>()
            r0.f64060a = r1
            return
    }

    @Override // p506z0.Q
    public final void dispose() {
            r3 = this;
            long r0 = V0.C2558y.f23310h
            int r2 = F3.m.L(r0)
            com.apple.android.music.viewmodel.FloatingElementsViewModel r3 = r3.f64060a
            r3.setContainerTopGradientOverlayColor(r2)
            int r0 = F3.m.L(r0)
            r3.setContainerBottomGradientOverlayColor(r0)
            return
    }
}
