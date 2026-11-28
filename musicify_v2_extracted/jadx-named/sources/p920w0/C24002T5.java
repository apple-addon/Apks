package p920w0;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p170I.C2104e;
import p170I.InterfaceC2049E;
import p294O0.InterfaceC4280i;
import p335Q.InterfaceC4709k;
import p786o1.AbstractC20986Y;
import p786o1.C21008k;

/* JADX INFO: renamed from: w0.T5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"Lw0/T5;", "Lo1/Y;", "Lw0/U5;", "material3"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final /* data */ class C24002T5 extends AbstractC20986Y<C24009U5> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4709k f80408a;

    /* JADX INFO: renamed from: b */
    public final boolean f80409b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC2049E<Float> f80410c;

    public C24002T5(InterfaceC4709k interfaceC4709k, boolean z10, InterfaceC2049E interfaceC2049E) {
        this.f80408a = interfaceC4709k;
        this.f80409b = z10;
        this.f80410c = interfaceC2049E;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        C24009U5 c24009u5 = new C24009U5();
        c24009u5.f80428L = this.f80408a;
        c24009u5.f80429M = this.f80409b;
        c24009u5.f80430Q = this.f80410c;
        c24009u5.f80434W = Float.NaN;
        c24009u5.f80435X = Float.NaN;
        return c24009u5;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C24009U5 c24009u5 = (C24009U5) cVar;
        c24009u5.f80428L = this.f80408a;
        boolean z10 = c24009u5.f80429M;
        boolean z11 = this.f80409b;
        if (z10 != z11) {
            C21008k.m27770g(c24009u5).m27571P();
        }
        c24009u5.f80429M = z11;
        c24009u5.f80430Q = this.f80410c;
        if (c24009u5.f80433V == null && !Float.isNaN(c24009u5.f80435X)) {
            c24009u5.f80433V = C2104e.m3484a(c24009u5.f80435X);
        }
        if (c24009u5.f80432U != null || Float.isNaN(c24009u5.f80434W)) {
            return;
        }
        c24009u5.f80432U = C2104e.m3484a(c24009u5.f80434W);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C24002T5)) {
            return false;
        }
        C24002T5 c24002t5 = (C24002T5) obj;
        return C19981l.m26521c(this.f80408a, c24002t5.f80408a) && this.f80409b == c24002t5.f80409b && C19981l.m26521c(this.f80410c, c24002t5.f80410c);
    }

    public final int hashCode() {
        return this.f80410c.hashCode() + C1364j.m2296b(this.f80408a.hashCode() * 31, 31, this.f80409b);
    }

    public final String toString() {
        return "ThumbElement(interactionSource=" + this.f80408a + ", checked=" + this.f80409b + ", animationSpec=" + this.f80410c + ')';
    }
}
