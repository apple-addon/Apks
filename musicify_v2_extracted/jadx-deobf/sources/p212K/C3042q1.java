package p212K;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p293O.EnumC4150D0;
import p293O.InterfaceC4208e1;
import p293O.InterfaceC4210f0;
import p294O0.InterfaceC4280i;
import p335Q.C4710l;
import p477X.C7553p;
import p786o1.AbstractC20986Y;

/* JADX INFO: renamed from: K.q1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LK/q1;", "Lo1/Y;", "LK/s1;", "foundation"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final class C3042q1 extends AbstractC20986Y<C3048s1> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4208e1 f9885a;

    /* JADX INFO: renamed from: b */
    public final EnumC4150D0 f9886b;

    /* JADX INFO: renamed from: c */
    public final boolean f9887c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC4210f0 f9888d;

    /* JADX INFO: renamed from: e */
    public final C4710l f9889e;

    /* JADX INFO: renamed from: f */
    public final C7553p f9890f;

    /* JADX INFO: renamed from: g */
    public final boolean f9891g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC2987X0 f9892h;

    public C3042q1(InterfaceC2987X0 interfaceC2987X0, InterfaceC4210f0 interfaceC4210f0, EnumC4150D0 enumC4150D0, InterfaceC4208e1 interfaceC4208e1, C4710l c4710l, C7553p c7553p, boolean z10, boolean z11) {
        this.f9885a = interfaceC4208e1;
        this.f9886b = enumC4150D0;
        this.f9887c = z10;
        this.f9888d = interfaceC4210f0;
        this.f9889e = c4710l;
        this.f9890f = c7553p;
        this.f9891g = z11;
        this.f9892h = interfaceC2987X0;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        C3048s1 c3048s1 = new C3048s1();
        c3048s1.f9898Q = this.f9885a;
        c3048s1.f9899T = this.f9886b;
        c3048s1.f9900U = this.f9887c;
        c3048s1.f9901V = this.f9888d;
        c3048s1.f9902W = this.f9889e;
        c3048s1.f9903X = this.f9890f;
        c3048s1.f9904Y = this.f9891g;
        c3048s1.f9905Z = this.f9892h;
        return c3048s1;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C4710l c4710l = this.f9889e;
        C7553p c7553p = this.f9890f;
        InterfaceC4208e1 interfaceC4208e1 = this.f9885a;
        EnumC4150D0 enumC4150D0 = this.f9886b;
        boolean z10 = this.f9891g;
        ((C3048s1) cVar).m4876w2(this.f9892h, this.f9888d, enumC4150D0, interfaceC4208e1, c4710l, c7553p, z10, this.f9887c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C3042q1.class != obj.getClass()) {
            return false;
        }
        C3042q1 c3042q1 = (C3042q1) obj;
        return C19981l.m26521c(this.f9885a, c3042q1.f9885a) && this.f9886b == c3042q1.f9886b && this.f9887c == c3042q1.f9887c && C19981l.m26521c(this.f9888d, c3042q1.f9888d) && C19981l.m26521c(this.f9889e, c3042q1.f9889e) && C19981l.m26521c(this.f9890f, c3042q1.f9890f) && this.f9891g == c3042q1.f9891g && C19981l.m26521c(this.f9892h, c3042q1.f9892h);
    }

    public final int hashCode() {
        int iM2296b = C1364j.m2296b(C1364j.m2296b((this.f9886b.hashCode() + (this.f9885a.hashCode() * 31)) * 31, 31, this.f9887c), 31, false);
        InterfaceC4210f0 interfaceC4210f0 = this.f9888d;
        int iHashCode = (iM2296b + (interfaceC4210f0 != null ? interfaceC4210f0.hashCode() : 0)) * 31;
        C4710l c4710l = this.f9889e;
        int iHashCode2 = (iHashCode + (c4710l != null ? c4710l.hashCode() : 0)) * 31;
        C7553p c7553p = this.f9890f;
        int iM2296b2 = C1364j.m2296b((iHashCode2 + (c7553p != null ? c7553p.hashCode() : 0)) * 31, 31, this.f9891g);
        InterfaceC2987X0 interfaceC2987X0 = this.f9892h;
        return iM2296b2 + (interfaceC2987X0 != null ? interfaceC2987X0.hashCode() : 0);
    }
}
