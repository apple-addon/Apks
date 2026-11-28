package p477X;

import bi.C10083v;
import p194J2.C2443a;
import p293O.InterfaceC4172O0;
import p457W.InterfaceC7333j0;
import p837qi.C22829a;
import p902ui.C23539j;

/* JADX INFO: renamed from: X.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7526N implements InterfaceC7333j0, InterfaceC4172O0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4172O0 f25544a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC7532U f25545b;

    public C7526N(InterfaceC4172O0 interfaceC4172O0, AbstractC7532U abstractC7532U) {
        this.f25545b = abstractC7532U;
        this.f25544a = interfaceC4172O0;
    }

    @Override // p457W.InterfaceC7333j0
    /* JADX INFO: renamed from: a */
    public final int mo8749a() {
        return ((InterfaceC7550m) C10083v.m14456l0(this.f25545b.m9985n().mo9971i())).getIndex();
    }

    @Override // p457W.InterfaceC7333j0
    /* JADX INFO: renamed from: b */
    public final int mo8750b(int i10) {
        AbstractC7532U abstractC7532U = this.f25545b;
        return (int) (C23539j.m29862j(C2443a.m3840c(abstractC7532U) + ((long) C22829a.m29134b(((abstractC7532U.m9988q() * (i10 - abstractC7532U.m9983l())) - (abstractC7532U.m9984m() * abstractC7532U.m9988q())) + 0)), abstractC7532U.f25577h, abstractC7532U.f25576g) - C2443a.m3840c(abstractC7532U));
    }

    @Override // p293O.InterfaceC4172O0
    /* JADX INFO: renamed from: c */
    public final float mo6310c(float f10) {
        return this.f25544a.mo6310c(f10);
    }

    @Override // p457W.InterfaceC7333j0
    /* JADX INFO: renamed from: d */
    public final void mo8751d(int i10) {
        AbstractC7532U abstractC7532U = this.f25545b;
        abstractC7532U.m9992v(0 / abstractC7532U.m9988q(), i10, true);
    }

    @Override // p457W.InterfaceC7333j0
    public final int getItemCount() {
        return this.f25545b.mo9986o();
    }

    @Override // p457W.InterfaceC7333j0
    /* JADX INFO: renamed from: t */
    public final int mo8752t() {
        return this.f25545b.f25575f;
    }

    @Override // p457W.InterfaceC7333j0
    /* JADX INFO: renamed from: u */
    public final int mo8753u() {
        return this.f25545b.f25574e;
    }
}
