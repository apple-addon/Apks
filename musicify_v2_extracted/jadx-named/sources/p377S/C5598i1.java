package p377S;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p294O0.InterfaceC4280i;
import p786o1.AbstractC20986Y;
import p803oi.InterfaceC21233l;
import p808p1.C21390G0;

/* JADX INFO: renamed from: S.i1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LS/i1;", "Lo1/Y;", "LS/j1;", "foundation-layout"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final class C5598i1 extends AbstractC20986Y<C5601j1> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21233l<C5640w1, InterfaceC5631t1> f19027a;

    public C5598i1(InterfaceC21233l interfaceC21233l, C21390G0.a aVar) {
        this.f19027a = interfaceC21233l;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        C5601j1 c5601j1 = new C5601j1(C5643x1.f19134a);
        c5601j1.f19031T = this.f19027a;
        return c5601j1;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C5601j1 c5601j1 = (C5601j1) cVar;
        InterfaceC21233l<? super C5640w1, ? extends InterfaceC5631t1> interfaceC21233l = c5601j1.f19031T;
        InterfaceC21233l<C5640w1, InterfaceC5631t1> interfaceC21233l2 = this.f19027a;
        if (interfaceC21233l != interfaceC21233l2) {
            c5601j1.f19031T = interfaceC21233l2;
            C5640w1 c5640w1 = c5601j1.f19032U;
            if (c5640w1 != null) {
                InterfaceC5631t1 interfaceC5631t1Invoke = interfaceC21233l2.invoke(c5640w1);
                if (C19981l.m26521c(interfaceC5631t1Invoke, c5601j1.f19044Q)) {
                    return;
                }
                c5601j1.f19044Q = interfaceC5631t1Invoke;
                c5601j1.mo8219s2();
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C5598i1) {
            return this.f19027a == ((C5598i1) obj).f19027a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f19027a.hashCode();
    }
}
