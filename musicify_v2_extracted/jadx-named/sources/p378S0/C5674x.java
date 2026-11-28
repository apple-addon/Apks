package p378S0;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p294O0.InterfaceC4280i;
import p438V0.InterfaceC6991f0;
import p540a1.C8375j;
import p786o1.AbstractC20986Y;

/* JADX INFO: renamed from: S0.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LS0/x;", "Lo1/Y;", "LS0/y;", "ui"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public final /* data */ class C5674x extends AbstractC20986Y<C5675y> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC6991f0 f19204a;

    /* JADX INFO: renamed from: b */
    public final C8375j f19205b;

    public C5674x(InterfaceC6991f0 interfaceC6991f0, C8375j c8375j) {
        this.f19204a = interfaceC6991f0;
        this.f19205b = c8375j;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        C5675y c5675y = new C5675y();
        c5675y.f19206L = this.f19204a;
        c5675y.f19207M = this.f19205b;
        return c5675y;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C5675y c5675y = (C5675y) cVar;
        InterfaceC6991f0 interfaceC6991f0 = c5675y.f19206L;
        InterfaceC6991f0 interfaceC6991f1 = this.f19204a;
        boolean zM26521c = C19981l.m26521c(interfaceC6991f0, interfaceC6991f1);
        C8375j c8375j = this.f19205b;
        if (!zM26521c || !C19981l.m26521c(c5675y.f19207M, c8375j)) {
            c5675y.f19208Q = null;
        }
        c5675y.f19206L = interfaceC6991f1;
        c5675y.f19207M = c8375j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5674x)) {
            return false;
        }
        C5674x c5674x = (C5674x) obj;
        return C19981l.m26521c(this.f19204a, c5674x.f19204a) && C19981l.m26521c(this.f19205b, c5674x.f19205b);
    }

    public final int hashCode() {
        return this.f19205b.hashCode() + (this.f19204a.hashCode() * 31);
    }

    public final String toString() {
        return "SimpleDropShadowElement(shape=" + this.f19204a + ", shadow=" + this.f19205b + ')';
    }
}
