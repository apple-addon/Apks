package p418U;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p294O0.InterfaceC4280i;
import p786o1.AbstractC20986Y;
import p984z0.C25506A0;
import p984z0.InterfaceC25516D1;

/* JADX INFO: renamed from: U.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LU/P;", "Lo1/Y;", "LU/Q;", "foundation"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final class C6513P extends AbstractC20986Y<C6514Q> {

    /* JADX INFO: renamed from: a */
    public final float f21908a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC25516D1<Integer> f21909b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC25516D1<Integer> f21910c;

    public C6513P() {
        throw null;
    }

    public C6513P(C25506A0 c25506a0, C25506A0 c25506a1, int i10) {
        c25506a0 = (i10 & 2) != 0 ? null : c25506a0;
        c25506a1 = (i10 & 4) != 0 ? null : c25506a1;
        this.f21908a = 1.0f;
        this.f21909b = c25506a0;
        this.f21910c = c25506a1;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        C6514Q c6514q = new C6514Q();
        c6514q.f21911L = this.f21908a;
        c6514q.f21912M = this.f21909b;
        c6514q.f21913Q = this.f21910c;
        return c6514q;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C6514Q c6514q = (C6514Q) cVar;
        c6514q.f21911L = this.f21908a;
        c6514q.f21912M = this.f21909b;
        c6514q.f21913Q = this.f21910c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6513P)) {
            return false;
        }
        C6513P c6513p = (C6513P) obj;
        return this.f21908a == c6513p.f21908a && C19981l.m26521c(this.f21909b, c6513p.f21909b) && C19981l.m26521c(this.f21910c, c6513p.f21910c);
    }

    public final int hashCode() {
        InterfaceC25516D1<Integer> interfaceC25516D1 = this.f21909b;
        int iHashCode = (interfaceC25516D1 != null ? interfaceC25516D1.hashCode() : 0) * 31;
        InterfaceC25516D1<Integer> interfaceC25516D2 = this.f21910c;
        return Float.hashCode(this.f21908a) + ((iHashCode + (interfaceC25516D2 != null ? interfaceC25516D2.hashCode() : 0)) * 31);
    }
}
