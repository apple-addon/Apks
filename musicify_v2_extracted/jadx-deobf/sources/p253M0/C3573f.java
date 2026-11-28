package p253M0;

import kotlin.Unit;
import p064Ck.C0662J;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: M0.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3573f extends AbstractC3574g {

    /* JADX INFO: renamed from: e */
    public final InterfaceC21233l<Object, Unit> f12018e;

    /* JADX INFO: renamed from: f */
    public int f12019f;

    public C3573f(long j10, C3579l c3579l, InterfaceC21233l<Object, Unit> interfaceC21233l) {
        super(j10, c3579l);
        this.f12018e = interfaceC21233l;
        this.f12019f = 1;
    }

    @Override // p253M0.AbstractC3574g
    /* JADX INFO: renamed from: c */
    public final void mo5483c() {
        if (this.f12022c) {
            return;
        }
        mo5491l();
        super.mo5483c();
    }

    @Override // p253M0.AbstractC3574g
    /* JADX INFO: renamed from: e */
    public final InterfaceC21233l mo5485e() {
        return this.f12018e;
    }

    @Override // p253M0.AbstractC3574g
    /* JADX INFO: renamed from: f */
    public final boolean mo5486f() {
        return true;
    }

    @Override // p253M0.AbstractC3574g
    /* JADX INFO: renamed from: i */
    public final InterfaceC21233l<Object, Unit> mo5489i() {
        return null;
    }

    @Override // p253M0.AbstractC3574g
    /* JADX INFO: renamed from: k */
    public final void mo5490k() {
        this.f12019f++;
    }

    @Override // p253M0.AbstractC3574g
    /* JADX INFO: renamed from: l */
    public final void mo5491l() {
        int i10 = this.f12019f - 1;
        this.f12019f = i10;
        if (i10 == 0) {
            m5508a();
        }
    }

    @Override // p253M0.AbstractC3574g
    /* JADX INFO: renamed from: n */
    public final void mo5493n(InterfaceC3590w interfaceC3590w) {
        C0662J c0662j = C3581n.f12046a;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    @Override // p253M0.AbstractC3574g
    /* JADX INFO: renamed from: u */
    public final AbstractC3574g mo5497u(InterfaceC21233l<Object, Unit> interfaceC21233l) {
        C3581n.m5530c(this);
        return new C3571d(this.f12021b, this.f12020a, C3581n.m5538k(interfaceC21233l, this.f12018e, true), this);
    }

    @Override // p253M0.AbstractC3574g
    /* JADX INFO: renamed from: m */
    public final void mo5492m() {
    }
}
