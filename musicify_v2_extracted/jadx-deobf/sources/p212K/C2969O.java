package p212K;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p294O0.InterfaceC4280i;
import p335Q.InterfaceC4709k;
import p786o1.AbstractC20986Y;
import p803oi.InterfaceC21222a;
import p921w1.C24271l;

/* JADX INFO: renamed from: K.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LK/O;", "Lo1/Y;", "LK/V;", "foundation"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final class C2969O extends AbstractC20986Y<C2982V> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4709k f9622a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC2958I0 f9623b;

    /* JADX INFO: renamed from: c */
    public final boolean f9624c;

    /* JADX INFO: renamed from: d */
    public final boolean f9625d;

    /* JADX INFO: renamed from: e */
    public final String f9626e;

    /* JADX INFO: renamed from: f */
    public final C24271l f9627f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC21222a<Unit> f9628g;

    public C2969O() {
        throw null;
    }

    public C2969O(InterfaceC4709k interfaceC4709k, InterfaceC2958I0 interfaceC2958I0, boolean z10, boolean z11, String str, C24271l c24271l, InterfaceC21222a interfaceC21222a) {
        this.f9622a = interfaceC4709k;
        this.f9623b = interfaceC2958I0;
        this.f9624c = z10;
        this.f9625d = z11;
        this.f9626e = str;
        this.f9627f = c24271l;
        this.f9628g = interfaceC21222a;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        return new C2982V(this.f9622a, this.f9623b, this.f9624c, this.f9625d, this.f9626e, this.f9627f, this.f9628g);
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        ((C2982V) cVar).m4825F2(this.f9622a, this.f9623b, this.f9624c, this.f9625d, this.f9626e, this.f9627f, this.f9628g);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2969O.class != obj.getClass()) {
            return false;
        }
        C2969O c2969o = (C2969O) obj;
        return C19981l.m26521c(this.f9622a, c2969o.f9622a) && C19981l.m26521c(this.f9623b, c2969o.f9623b) && this.f9624c == c2969o.f9624c && this.f9625d == c2969o.f9625d && C19981l.m26521c(this.f9626e, c2969o.f9626e) && C19981l.m26521c(this.f9627f, c2969o.f9627f) && this.f9628g == c2969o.f9628g;
    }

    public final int hashCode() {
        InterfaceC4709k interfaceC4709k = this.f9622a;
        int iHashCode = (interfaceC4709k != null ? interfaceC4709k.hashCode() : 0) * 31;
        InterfaceC2958I0 interfaceC2958I0 = this.f9623b;
        int iM2296b = C1364j.m2296b(C1364j.m2296b((iHashCode + (interfaceC2958I0 != null ? interfaceC2958I0.hashCode() : 0)) * 31, 31, this.f9624c), 31, this.f9625d);
        String str = this.f9626e;
        int iHashCode2 = (iM2296b + (str != null ? str.hashCode() : 0)) * 31;
        C24271l c24271l = this.f9627f;
        return this.f9628g.hashCode() + ((iHashCode2 + (c24271l != null ? Integer.hashCode(c24271l.f81970a) : 0)) * 31);
    }
}
