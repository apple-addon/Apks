package p377S;

import p067D1.C0752g;
import p294O0.InterfaceC4280i;
import p363R6.C5033b;
import p786o1.InterfaceC20971L0;

/* JADX INFO: renamed from: S.h0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5594h0 extends InterfaceC4280i.c implements InterfaceC20971L0 {

    /* JADX INFO: renamed from: L */
    public InterfaceC5631t1 f19018L;

    /* JADX INFO: renamed from: M */
    public InterfaceC5631t1 f19019M;

    public AbstractC5594h0() {
        C5543L c5543l = C5643x1.f19134a;
        this.f19018L = c5543l;
        this.f19019M = c5543l;
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: j2 */
    public void mo2987j2() {
        C5033b.m7333i(this, "androidx.compose.foundation.layout.ConsumedInsetsProvider", new C5591g0(this, 0));
        mo8219s2();
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: k2 */
    public void mo4791k2() {
        this.f19019M = this.f19018L;
        C5033b.m7335k(this, "androidx.compose.foundation.layout.ConsumedInsetsProvider", new C0752g(this, 2));
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: l2 */
    public final void mo3015l2() {
        this.f19018L = C5643x1.f19134a;
    }

    /* JADX INFO: renamed from: r2 */
    public abstract InterfaceC5631t1 mo8126r2(InterfaceC5631t1 interfaceC5631t1);

    /* JADX INFO: renamed from: s2 */
    public void mo8219s2() {
        this.f19019M = mo8126r2(this.f19018L);
        C5033b.m7335k(this, "androidx.compose.foundation.layout.ConsumedInsetsProvider", new C0752g(this, 2));
    }

    @Override // p786o1.InterfaceC20971L0
    /* JADX INFO: renamed from: x */
    public final Object mo4831x() {
        return "androidx.compose.foundation.layout.ConsumedInsetsProvider";
    }
}
