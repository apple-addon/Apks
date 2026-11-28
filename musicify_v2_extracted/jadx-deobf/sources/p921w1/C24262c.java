package p921w1;

import kotlin.Metadata;
import kotlin.Unit;
import p294O0.InterfaceC4280i;
import p786o1.AbstractC20986Y;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: w1.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003¨\u0006\u0004"}, m26487d2 = {"Lw1/c;", "Lo1/Y;", "Lw1/f;", "Lw1/u;", "ui"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public final class C24262c extends AbstractC20986Y<C24265f> implements InterfaceC24280u {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21233l<InterfaceC24253L, Unit> f81956a;

    /* JADX WARN: Multi-variable type inference failed */
    public C24262c(InterfaceC21233l<? super InterfaceC24253L, Unit> interfaceC21233l) {
        this.f81956a = interfaceC21233l;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        return new C24265f(this.f81956a, false, true);
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        ((C24265f) cVar).f81961Q = this.f81956a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C24262c) {
            return this.f81956a == ((C24262c) obj).f81956a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f81956a.hashCode();
    }

    @Override // p921w1.InterfaceC24280u
    /* JADX INFO: renamed from: u */
    public final C24276q mo30481u() {
        C24276q c24276q = new C24276q();
        c24276q.f82007c = false;
        c24276q.f82008d = true;
        this.f81956a.invoke(c24276q);
        return c24276q;
    }
}
