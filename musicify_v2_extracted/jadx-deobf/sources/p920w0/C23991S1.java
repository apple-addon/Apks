package p920w0;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p118F9.C1361g;
import p118F9.C1364j;
import p195J3.C2519q;
import p292Nj.C4059J0;
import p292Nj.C4101g;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p335Q.InterfaceC4709k;
import p438V0.InterfaceC6991f0;
import p786o1.AbstractC20986Y;

/* JADX INFO: renamed from: w0.S1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"Lw0/S1;", "Lo1/Y;", "Lw0/T1;", "material3"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public final /* data */ class C23991S1 extends AbstractC20986Y<C23998T1> {

    /* JADX INFO: renamed from: a */
    public final boolean f80347a;

    /* JADX INFO: renamed from: b */
    public final boolean f80348b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC4709k f80349c;

    /* JADX INFO: renamed from: d */
    public final C24206u5 f80350d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC6991f0 f80351e;

    /* JADX INFO: renamed from: f */
    public final float f80352f;

    /* JADX INFO: renamed from: g */
    public final float f80353g;

    public C23991S1(boolean z10, boolean z11, InterfaceC4709k interfaceC4709k, C24206u5 c24206u5, InterfaceC6991f0 interfaceC6991f0, float f10, float f11) {
        this.f80347a = z10;
        this.f80348b = z11;
        this.f80349c = interfaceC4709k;
        this.f80350d = c24206u5;
        this.f80351e = interfaceC6991f0;
        this.f80352f = f10;
        this.f80353g = f11;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        return new C23998T1(this.f80347a, this.f80348b, this.f80349c, this.f80350d, this.f80351e, this.f80352f, this.f80353g);
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        boolean z10;
        C23998T1 c23998t1 = (C23998T1) cVar;
        boolean z11 = c23998t1.f80369Q;
        boolean z12 = this.f80347a;
        boolean z13 = true;
        if (z11 != z12) {
            c23998t1.f80369Q = z12;
            z10 = true;
        } else {
            z10 = false;
        }
        boolean z14 = c23998t1.f80370T;
        boolean z15 = this.f80348b;
        if (z14 != z15) {
            c23998t1.f80370T = z15;
            z10 = true;
        }
        InterfaceC4709k interfaceC4709k = c23998t1.f80371U;
        InterfaceC4709k interfaceC4709k2 = this.f80349c;
        if (interfaceC4709k != interfaceC4709k2) {
            c23998t1.f80371U = interfaceC4709k2;
            C4059J0 c4059j0 = c23998t1.f80375Y;
            if (c4059j0 != null) {
                c4059j0.mo6132a(null);
            }
            c23998t1.f80375Y = C4101g.m6221c(c23998t1.m6437f2(), null, null, new C24012V1(c23998t1, null), 3);
        }
        C24206u5 c24206u5 = c23998t1.f80376Z;
        C24206u5 c24206u6 = this.f80350d;
        if (!C19981l.m26521c(c24206u5, c24206u6)) {
            c23998t1.f80376Z = c24206u6;
            z10 = true;
        }
        InterfaceC6991f0 interfaceC6991f0 = c23998t1.f80378b0;
        InterfaceC6991f0 interfaceC6991f1 = this.f80351e;
        if (!C19981l.m26521c(interfaceC6991f0, interfaceC6991f1)) {
            if (!C19981l.m26521c(c23998t1.f80378b0, interfaceC6991f1)) {
                c23998t1.f80378b0 = interfaceC6991f1;
                c23998t1.f80380d0.mo8251W0();
            }
            z10 = true;
        }
        float f10 = c23998t1.f80372V;
        float f11 = this.f80352f;
        if (!C4292f.m6472e(f10, f11)) {
            c23998t1.f80372V = f11;
            z10 = true;
        }
        float f12 = c23998t1.f80373W;
        float f13 = this.f80353g;
        if (C4292f.m6472e(f12, f13)) {
            z13 = z10;
        } else {
            c23998t1.f80373W = f13;
        }
        if (z13) {
            c23998t1.m30329v2();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C23991S1)) {
            return false;
        }
        C23991S1 c23991s1 = (C23991S1) obj;
        return this.f80347a == c23991s1.f80347a && this.f80348b == c23991s1.f80348b && C19981l.m26521c(this.f80349c, c23991s1.f80349c) && C19981l.m26521c(this.f80350d, c23991s1.f80350d) && C19981l.m26521c(this.f80351e, c23991s1.f80351e) && C4292f.m6472e(this.f80352f, c23991s1.f80352f) && C4292f.m6472e(this.f80353g, c23991s1.f80353g);
    }

    public final int hashCode() {
        int iHashCode = (this.f80349c.hashCode() + C1364j.m2296b(Boolean.hashCode(this.f80347a) * 31, 31, this.f80348b)) * 31;
        C24206u5 c24206u5 = this.f80350d;
        int iHashCode2 = (iHashCode + (c24206u5 == null ? 0 : c24206u5.hashCode())) * 31;
        InterfaceC6991f0 interfaceC6991f0 = this.f80351e;
        return Float.hashCode(this.f80353g) + C1361g.m2290b(this.f80352f, (iHashCode2 + (interfaceC6991f0 != null ? interfaceC6991f0.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("IndicatorLineElement(enabled=");
        sb2.append(this.f80347a);
        sb2.append(", isError=");
        sb2.append(this.f80348b);
        sb2.append(", interactionSource=");
        sb2.append(this.f80349c);
        sb2.append(", colors=");
        sb2.append(this.f80350d);
        sb2.append(", textFieldShape=");
        sb2.append(this.f80351e);
        sb2.append(", focusedIndicatorLineThickness=");
        C2519q.m4022e(this.f80352f, ", unfocusedIndicatorLineThickness=", sb2);
        sb2.append((Object) C4292f.m6473g(this.f80353g));
        sb2.append(')');
        return sb2.toString();
    }
}
