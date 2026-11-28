package p740l0;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p195J3.C2448C;
import p294O0.InterfaceC4280i;
import p558b0.C9638T0;
import p786o1.AbstractC20986Y;
import p985z1.C25665X;

/* JADX INFO: renamed from: l0.j1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"Ll0/j1;", "Lo1/Y;", "Ll0/k1;", "foundation"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public final class C20076j1 extends AbstractC20986Y<C20079k1> {

    /* JADX INFO: renamed from: a */
    public final C20082l1 f64925a;

    /* JADX INFO: renamed from: b */
    public final C20085m1 f64926b;

    /* JADX INFO: renamed from: c */
    public final C25665X f64927c;

    /* JADX INFO: renamed from: d */
    public final boolean f64928d;

    /* JADX INFO: renamed from: e */
    public final C9638T0 f64929e;

    public C20076j1(C20082l1 c20082l1, C20085m1 c20085m1, C25665X c25665x, boolean z10, C9638T0 c9638t0) {
        this.f64925a = c20082l1;
        this.f64926b = c20085m1;
        this.f64927c = c25665x;
        this.f64928d = z10;
        this.f64929e = c9638t0;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        return new C20079k1(this.f64925a, this.f64926b, this.f64927c, this.f64928d, this.f64929e);
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C20079k1 c20079k1 = (C20079k1) cVar;
        C20082l1 c20082l1 = c20079k1.f64933Q;
        C20082l1 c20082l2 = this.f64925a;
        c20079k1.f64933Q = c20082l2;
        c20082l2.getClass();
        boolean z10 = this.f64928d;
        c20079k1.f64934T = z10;
        boolean z11 = !z10;
        C20073i1 c20073i1 = c20082l2.f64939a;
        c20073i1.getClass();
        c20073i1.f64895a.setValue(new C20073i1.c(this.f64926b, this.f64927c, z10, z11, this.f64929e.f34899c == 4));
        if (C19981l.m26521c(c20082l1, c20082l2)) {
            return;
        }
        c20079k1.f64935U.m10317r2(c20082l2.f64945g);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20076j1)) {
            return false;
        }
        C20076j1 c20076j1 = (C20076j1) obj;
        return this.f64928d == c20076j1.f64928d && C19981l.m26521c(this.f64925a, c20076j1.f64925a) && C19981l.m26521c(this.f64926b, c20076j1.f64926b) && C19981l.m26521c(this.f64927c, c20076j1.f64927c) && C19981l.m26521c(this.f64929e, c20076j1.f64929e);
    }

    public final int hashCode() {
        return this.f64929e.hashCode() + C2448C.m3854c((this.f64926b.hashCode() + ((this.f64925a.hashCode() + (Boolean.hashCode(this.f64928d) * 31)) * 31)) * 31, 961, this.f64927c);
    }
}
