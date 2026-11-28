package p334Pj;

import fi.EnumC18475a;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.AbstractC4089a;
import p292Nj.C4126s0;
import p376Rj.C5499n;
import p516Yj.C8021c;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: Pj.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C4683i<E> extends AbstractC4089a<Unit> implements InterfaceC4682h<E> {

    /* JADX INFO: renamed from: d */
    public final C4677c f15737d;

    public C4683i(InterfaceC18310e interfaceC18310e, C4677c c4677c) {
        super(interfaceC18310e, true);
        this.f15737d = c4677c;
    }

    @Override // p334Pj.InterfaceC4696v
    /* JADX INFO: renamed from: A */
    public final C8021c mo6935A() {
        return this.f15737d.mo6935A();
    }

    @Override // p334Pj.InterfaceC4696v
    /* JADX INFO: renamed from: B */
    public final Object mo6936B() {
        return this.f15737d.mo6936B();
    }

    @Override // p334Pj.InterfaceC4697w
    /* JADX INFO: renamed from: D */
    public final void mo6937D(C4692r.b bVar) {
        this.f15737d.mo6937D(bVar);
    }

    @Override // p334Pj.InterfaceC4696v
    /* JADX INFO: renamed from: F */
    public final Object mo6939F(Continuation<? super E> continuation) {
        return this.f15737d.mo6939F(continuation);
    }

    @Override // p334Pj.InterfaceC4697w
    /* JADX INFO: renamed from: H */
    public final boolean mo6941H(Throwable th2) {
        return this.f15737d.m6952h(th2, false);
    }

    @Override // p334Pj.InterfaceC4697w
    /* JADX INFO: renamed from: I */
    public final Object mo6942I(E e10, Continuation<? super Unit> continuation) {
        return this.f15737d.mo6942I(e10, continuation);
    }

    @Override // p334Pj.InterfaceC4697w
    /* JADX INFO: renamed from: J */
    public final boolean mo6943J() {
        return this.f15737d.mo6943J();
    }

    @Override // p292Nj.C4136x0
    /* JADX INFO: renamed from: Q */
    public final void mo6280Q(CancellationException cancellationException) {
        this.f15737d.m6952h(cancellationException, true);
        m6279P(cancellationException);
    }

    @Override // p292Nj.C4136x0, p292Nj.InterfaceC4124r0
    /* JADX INFO: renamed from: a */
    public final void mo6132a(CancellationException cancellationException) {
        if (mo6133e0()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new C4126s0(mo6202T(), null, this);
        }
        mo6280Q(cancellationException);
    }

    @Override // p334Pj.InterfaceC4697w
    /* JADX INFO: renamed from: e */
    public final Object mo6950e(E e10) {
        return this.f15737d.mo6950e(e10);
    }

    @Override // p334Pj.InterfaceC4696v
    public final InterfaceC4684j<E> iterator() {
        C4677c c4677c = this.f15737d;
        c4677c.getClass();
        return new C4677c.a();
    }

    @Override // p334Pj.InterfaceC4696v
    /* JADX INFO: renamed from: s */
    public final Object mo6961s(C5499n.a aVar) throws Throwable {
        C4677c c4677c = this.f15737d;
        c4677c.getClass();
        Object objM6929C = C4677c.m6929C(c4677c, aVar);
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        return objM6929C;
    }

    @Override // p334Pj.InterfaceC4696v
    /* JADX INFO: renamed from: y */
    public final C8021c mo6967y() {
        return this.f15737d.mo6967y();
    }
}
