package p921w1;

import kotlin.Metadata;
import kotlin.Unit;
import p294O0.InterfaceC4280i;
import p786o1.AbstractC20986Y;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: w1.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003¨\u0006\u0004"}, m26487d2 = {"Lw1/b;", "Lo1/Y;", "Lw1/f;", "Lw1/u;", "ui"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public final class C24261b extends AbstractC20986Y<C24265f> implements InterfaceC24280u {

    /* JADX INFO: renamed from: a */
    public final boolean f81954a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC21233l<InterfaceC24253L, Unit> f81955b;

    public C24261b(InterfaceC21233l interfaceC21233l, boolean z10) {
        this.f81954a = z10;
        this.f81955b = interfaceC21233l;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        return new C24265f(this.f81955b, this.f81954a, false);
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C24265f c24265f = (C24265f) cVar;
        c24265f.f81959L = this.f81954a;
        c24265f.f81961Q = this.f81955b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C24261b)) {
            return false;
        }
        C24261b c24261b = (C24261b) obj;
        return this.f81954a == c24261b.f81954a && this.f81955b == c24261b.f81955b;
    }

    public final int hashCode() {
        return this.f81955b.hashCode() + (Boolean.hashCode(this.f81954a) * 31);
    }

    @Override // p921w1.InterfaceC24280u
    /* JADX INFO: renamed from: u */
    public final C24276q mo30481u() {
        C24276q c24276q = new C24276q();
        c24276q.f82007c = this.f81954a;
        this.f81955b.invoke(c24276q);
        return c24276q;
    }
}
