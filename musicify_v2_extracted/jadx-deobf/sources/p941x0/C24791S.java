package p941x0;

import kotlin.Metadata;
import p294O0.InterfaceC4280i;
import p388Sa.C5820y;
import p786o1.AbstractC20986Y;
import p786o1.C21008k;

/* JADX INFO: renamed from: x0.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"Lx0/S;", "Lo1/Y;", "Lx0/Q;", "material3"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public final class C24791S extends AbstractC20986Y<C24790Q> {

    /* JADX INFO: renamed from: a */
    public final C5820y f84404a;

    public C24791S(C5820y c5820y) {
        this.f84404a = c5820y;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        C24790Q c24790q = new C24790Q();
        c24790q.f84403L = this.f84404a;
        return c24790q;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C24790Q c24790q = (C24790Q) cVar;
        c24790q.f84403L = this.f84404a;
        C21008k.m27770g(c24790q).m27572Q();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C24791S) {
            return this.f84404a == ((C24791S) obj).f84404a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f84404a.hashCode();
    }
}
