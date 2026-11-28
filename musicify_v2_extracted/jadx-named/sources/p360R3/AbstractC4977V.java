package p360R3;

import p047C3.C0519d0;
import p112F3.InterfaceC1241C;
import p987z3.AbstractC25712M;
import p987z3.C25744w;

/* JADX INFO: renamed from: R3.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4977V extends AbstractC4984g<Void> {

    /* JADX INFO: renamed from: k */
    public final InterfaceC4999v f16910k;

    public AbstractC4977V(InterfaceC4999v interfaceC4999v) {
        this.f16910k = interfaceC4999v;
    }

    /* JADX INFO: renamed from: A */
    public abstract void mo7257A(AbstractC25712M abstractC25712M);

    /* JADX INFO: renamed from: B */
    public final void m7258B() {
        m7280y(null, this.f16910k);
    }

    /* JADX INFO: renamed from: C */
    public void mo7259C() {
        m7258B();
    }

    @Override // p360R3.InterfaceC4999v
    /* JADX INFO: renamed from: b */
    public final C25744w mo7198b() {
        return this.f16910k.mo7198b();
    }

    @Override // p360R3.InterfaceC4999v
    /* JADX INFO: renamed from: i */
    public void mo7201i(C25744w c25744w) {
        this.f16910k.mo7201i(c25744w);
    }

    @Override // p360R3.InterfaceC4999v
    /* JADX INFO: renamed from: k */
    public final boolean mo7260k() {
        return this.f16910k.mo7260k();
    }

    @Override // p360R3.InterfaceC4999v
    /* JADX INFO: renamed from: l */
    public final AbstractC25712M mo7261l() {
        return this.f16910k.mo7261l();
    }

    @Override // p360R3.AbstractC4978a
    /* JADX INFO: renamed from: r */
    public final void mo7203r(InterfaceC1241C interfaceC1241C) {
        this.f16960j = interfaceC1241C;
        this.f16959i = C0519d0.m1002p(null);
        mo7259C();
    }

    @Override // p360R3.AbstractC4984g
    /* JADX INFO: renamed from: u */
    public final InterfaceC4999v.b mo7205u(Void r10, InterfaceC4999v.b bVar) {
        return mo7264z(bVar);
    }

    @Override // p360R3.AbstractC4984g
    /* JADX INFO: renamed from: v */
    public final long mo7262v(Object obj, long j10) {
        return j10;
    }

    @Override // p360R3.AbstractC4984g
    /* JADX INFO: renamed from: w */
    public final int mo7263w(Void r10, int i10) {
        return i10;
    }

    @Override // p360R3.AbstractC4984g
    /* JADX INFO: renamed from: x */
    public final void mo7206x(Object obj, AbstractC4978a abstractC4978a, AbstractC25712M abstractC25712M) {
        mo7257A(abstractC25712M);
    }

    /* JADX INFO: renamed from: z */
    public InterfaceC4999v.b mo7264z(InterfaceC4999v.b bVar) {
        return bVar;
    }
}
