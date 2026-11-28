package p253M0;

import kotlin.Unit;
import p064Ck.C0662J;
import p111F2.C1236a;
import p152H1.C1865a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: M0.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3567B extends AbstractC3574g {

    /* JADX INFO: renamed from: e */
    public final AbstractC3574g f11996e;

    /* JADX INFO: renamed from: f */
    public final boolean f11997f;

    /* JADX INFO: renamed from: g */
    public final boolean f11998g;

    /* JADX INFO: renamed from: h */
    public InterfaceC21233l<Object, Unit> f11999h;

    /* JADX INFO: renamed from: i */
    public final long f12000i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3567B(AbstractC3574g abstractC3574g, InterfaceC21233l<Object, Unit> interfaceC21233l, boolean z10, boolean z11) {
        InterfaceC21233l<Object, Unit> interfaceC21233lMo5485e;
        super(0L, C3579l.f12032e);
        C0662J c0662j = C3581n.f12046a;
        this.f11996e = abstractC3574g;
        this.f11997f = z10;
        this.f11998g = z11;
        this.f11999h = C3581n.m5538k(interfaceC21233l, (abstractC3574g == null || (interfaceC21233lMo5485e = abstractC3574g.mo5485e()) == null) ? C3581n.f12055j.f12005e : interfaceC21233lMo5485e, z10);
        this.f12000i = C1236a.m2153e();
    }

    @Override // p253M0.AbstractC3574g
    /* JADX INFO: renamed from: c */
    public final void mo5483c() {
        AbstractC3574g abstractC3574g;
        this.f12022c = true;
        if (!this.f11998g || (abstractC3574g = this.f11996e) == null) {
            return;
        }
        abstractC3574g.mo5483c();
    }

    @Override // p253M0.AbstractC3574g
    /* JADX INFO: renamed from: d */
    public final C3579l mo5484d() {
        return m5501v().mo5484d();
    }

    @Override // p253M0.AbstractC3574g
    /* JADX INFO: renamed from: e */
    public final InterfaceC21233l mo5485e() {
        return this.f11999h;
    }

    @Override // p253M0.AbstractC3574g
    /* JADX INFO: renamed from: f */
    public final boolean mo5486f() {
        return m5501v().mo5486f();
    }

    @Override // p253M0.AbstractC3574g
    /* JADX INFO: renamed from: g */
    public final long mo5487g() {
        return m5501v().mo5487g();
    }

    @Override // p253M0.AbstractC3574g
    /* JADX INFO: renamed from: i */
    public final InterfaceC21233l<Object, Unit> mo5489i() {
        return null;
    }

    @Override // p253M0.AbstractC3574g
    /* JADX INFO: renamed from: k */
    public final void mo5490k() {
        C1865a.m3100p();
        throw null;
    }

    @Override // p253M0.AbstractC3574g
    /* JADX INFO: renamed from: l */
    public final void mo5491l() {
        C1865a.m3100p();
        throw null;
    }

    @Override // p253M0.AbstractC3574g
    /* JADX INFO: renamed from: m */
    public final void mo5492m() {
        m5501v().mo5492m();
    }

    @Override // p253M0.AbstractC3574g
    /* JADX INFO: renamed from: n */
    public final void mo5493n(InterfaceC3590w interfaceC3590w) {
        m5501v().mo5493n(interfaceC3590w);
    }

    @Override // p253M0.AbstractC3574g
    /* JADX INFO: renamed from: u */
    public final AbstractC3574g mo5497u(InterfaceC21233l<Object, Unit> interfaceC21233l) {
        InterfaceC21233l<Object, Unit> interfaceC21233lM5538k = C3581n.m5538k(interfaceC21233l, this.f11999h, true);
        return !this.f11997f ? C3581n.m5534g(m5501v().mo5497u(null), interfaceC21233lM5538k, true) : m5501v().mo5497u(interfaceC21233lM5538k);
    }

    /* JADX INFO: renamed from: v */
    public final AbstractC3574g m5501v() {
        AbstractC3574g abstractC3574g = this.f11996e;
        return abstractC3574g == null ? C3581n.f12055j : abstractC3574g;
    }
}
