package p377S;

import kotlin.Metadata;
import kotlin.Unit;
import p294O0.InterfaceC4280i;
import p786o1.AbstractC20986Y;
import p803oi.InterfaceC21233l;
import p808p1.C21390G0;

/* JADX INFO: renamed from: S.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LS/C;", "Lo1/Y;", "LS/D;", "foundation-layout"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final class C5518C extends AbstractC20986Y<C5521D> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21233l<InterfaceC5631t1, Unit> f18799a;

    public C5518C(InterfaceC21233l interfaceC21233l, C21390G0.a aVar) {
        this.f18799a = interfaceC21233l;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        C5521D c5521d = new C5521D();
        c5521d.f18802Q = this.f18799a;
        return c5521d;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C5521D c5521d = (C5521D) cVar;
        InterfaceC21233l<? super InterfaceC5631t1, Unit> interfaceC21233l = c5521d.f18802Q;
        InterfaceC21233l<InterfaceC5631t1, Unit> interfaceC21233l2 = this.f18799a;
        if (interfaceC21233l2 != interfaceC21233l) {
            c5521d.f18802Q = interfaceC21233l2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5518C) && ((C5518C) obj).f18799a == this.f18799a;
    }

    public final int hashCode() {
        return this.f18799a.hashCode();
    }
}
