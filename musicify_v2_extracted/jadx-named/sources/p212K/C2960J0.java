package p212K;

import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p118F9.C1361g;
import p118F9.C1362h;
import p118F9.C1364j;
import p293O.C4189X0;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p295O1.InterfaceC4289c;
import p419U0.C6543c;
import p567b9.C9892m;
import p786o1.AbstractC20986Y;
import p786o1.C21008k;
import p786o1.C21010l;
import p803oi.InterfaceC21222a;
import p921w1.C24252K;

/* JADX INFO: renamed from: K.J0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LK/J0;", "Lo1/Y;", "LK/M0;", "foundation"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public final class C2960J0 extends AbstractC20986Y<C2966M0> {

    /* JADX INFO: renamed from: a */
    public final C9892m f9575a;

    /* JADX INFO: renamed from: b */
    public final C4189X0 f9576b;

    /* JADX INFO: renamed from: c */
    public final float f9577c;

    /* JADX INFO: renamed from: d */
    public final boolean f9578d;

    /* JADX INFO: renamed from: e */
    public final long f9579e;

    /* JADX INFO: renamed from: f */
    public final float f9580f;

    /* JADX INFO: renamed from: g */
    public final float f9581g;

    /* JADX INFO: renamed from: h */
    public final boolean f9582h;

    /* JADX INFO: renamed from: j */
    public final InterfaceC3000c1 f9583j;

    public C2960J0() {
        throw null;
    }

    public C2960J0(C9892m c9892m, C4189X0 c4189x0, InterfaceC3000c1 interfaceC3000c1) {
        this.f9575a = c9892m;
        this.f9576b = c4189x0;
        this.f9577c = Float.NaN;
        this.f9578d = true;
        this.f9579e = 9205357640488583168L;
        this.f9580f = Float.NaN;
        this.f9581g = Float.NaN;
        this.f9582h = true;
        this.f9583j = interfaceC3000c1;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        return new C2966M0(this.f9575a, this.f9576b, this.f9577c, this.f9578d, this.f9579e, this.f9580f, this.f9581g, this.f9582h, this.f9583j);
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C2966M0 c2966m0 = (C2966M0) cVar;
        float f10 = c2966m0.f9600Q;
        long j10 = c2966m0.f9602U;
        float f11 = c2966m0.f9603V;
        boolean z10 = c2966m0.f9601T;
        float f12 = c2966m0.f9604W;
        boolean z11 = c2966m0.f9605X;
        InterfaceC3000c1 interfaceC3000c1 = c2966m0.f9606Y;
        View view = c2966m0.f9607Z;
        InterfaceC4289c interfaceC4289c = c2966m0.f9608a0;
        c2966m0.f9598L = this.f9575a;
        float f13 = this.f9577c;
        c2966m0.f9600Q = f13;
        boolean z12 = this.f9578d;
        c2966m0.f9601T = z12;
        long j11 = this.f9579e;
        c2966m0.f9602U = j11;
        float f14 = this.f9580f;
        c2966m0.f9603V = f14;
        float f15 = this.f9581g;
        c2966m0.f9604W = f15;
        boolean z13 = this.f9582h;
        c2966m0.f9605X = z13;
        c2966m0.f9599M = this.f9576b;
        InterfaceC3000c1 interfaceC3000c2 = this.f9583j;
        c2966m0.f9606Y = interfaceC3000c2;
        View viewM27772a = C21010l.m27772a(c2966m0);
        InterfaceC4289c interfaceC4289c2 = C21008k.m27770g(c2966m0).f68150b0;
        if (c2966m0.f9609b0 != null) {
            C24252K<InterfaceC21222a<C6543c>> c24252k = C2968N0.f9621a;
            if (((!Float.isNaN(f13) || !Float.isNaN(f10)) && f13 != f10 && !interfaceC3000c2.mo4837b()) || j11 != j10 || !C4292f.m6472e(f14, f11) || !C4292f.m6472e(f15, f12) || z12 != z10 || z13 != z11 || !C19981l.m26521c(interfaceC3000c2, interfaceC3000c1) || !viewM27772a.equals(view) || !C19981l.m26521c(interfaceC4289c2, interfaceC4289c)) {
                c2966m0.m4794s2();
            }
        }
        c2966m0.m4795t2();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2960J0) {
            C2960J0 c2960j0 = (C2960J0) obj;
            if (this.f9575a == c2960j0.f9575a && this.f9577c == c2960j0.f9577c && this.f9578d == c2960j0.f9578d && this.f9579e == c2960j0.f9579e && C4292f.m6472e(this.f9580f, c2960j0.f9580f) && C4292f.m6472e(this.f9581g, c2960j0.f9581g) && this.f9582h == c2960j0.f9582h && this.f9576b == c2960j0.f9576b && C19981l.m26521c(this.f9583j, c2960j0.f9583j)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iM2296b = C1364j.m2296b(C1361g.m2290b(this.f9581g, C1361g.m2290b(this.f9580f, C1362h.m2292b(C1364j.m2296b(C1361g.m2290b(this.f9577c, this.f9575a.hashCode() * 961, 31), 31, this.f9578d), 31, this.f9579e), 31), 31), 31, this.f9582h);
        C4189X0 c4189x0 = this.f9576b;
        return this.f9583j.hashCode() + ((iM2296b + (c4189x0 != null ? c4189x0.hashCode() : 0)) * 31);
    }
}
