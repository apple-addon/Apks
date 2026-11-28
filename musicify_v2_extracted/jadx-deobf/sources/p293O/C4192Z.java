package p293O;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p212K.C2993a0;
import p292Nj.InterfaceC4052G;
import p294O0.InterfaceC4280i;
import p335Q.InterfaceC4709k;
import p786o1.AbstractC20986Y;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: O.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LO/Z;", "Lo1/Y;", "LO/d0;", "foundation"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public final class C4192Z extends AbstractC20986Y<C4204d0> {

    /* JADX INFO: renamed from: j */
    public static final C2993a0 f14096j = new C2993a0(2);

    /* JADX INFO: renamed from: a */
    public final InterfaceC4207e0 f14097a;

    /* JADX INFO: renamed from: b */
    public final EnumC4150D0 f14098b;

    /* JADX INFO: renamed from: c */
    public final boolean f14099c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC4709k f14100d;

    /* JADX INFO: renamed from: e */
    public final boolean f14101e;

    /* JADX INFO: renamed from: f */
    public final C4195a0.a f14102f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC21238q<InterfaceC4052G, Float, Continuation<? super Unit>, Object> f14103g;

    /* JADX INFO: renamed from: h */
    public final boolean f14104h;

    public C4192Z(InterfaceC4207e0 interfaceC4207e0, EnumC4150D0 enumC4150D0, boolean z10, InterfaceC4709k interfaceC4709k, boolean z11, C4195a0.a aVar, InterfaceC21238q interfaceC21238q, boolean z12) {
        this.f14097a = interfaceC4207e0;
        this.f14098b = enumC4150D0;
        this.f14099c = z10;
        this.f14100d = interfaceC4709k;
        this.f14101e = z11;
        this.f14102f = aVar;
        this.f14103g = interfaceC21238q;
        this.f14104h = z12;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        C2993a0 c2993a0 = f14096j;
        boolean z10 = this.f14099c;
        InterfaceC4709k interfaceC4709k = this.f14100d;
        EnumC4150D0 enumC4150D0 = this.f14098b;
        C4204d0 c4204d0 = new C4204d0(c2993a0, z10, interfaceC4709k, enumC4150D0);
        c4204d0.f14144k0 = this.f14097a;
        c4204d0.f14145l0 = enumC4150D0;
        c4204d0.f14146m0 = this.f14101e;
        c4204d0.f14147n0 = this.f14102f;
        c4204d0.f14148o0 = this.f14103g;
        c4204d0.f14149p0 = this.f14104h;
        return c4204d0;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        boolean z10;
        boolean z11;
        C4204d0 c4204d0 = (C4204d0) cVar;
        C2993a0 c2993a0 = f14096j;
        InterfaceC4207e0 interfaceC4207e0 = c4204d0.f14144k0;
        InterfaceC4207e0 interfaceC4207e1 = this.f14097a;
        if (C19981l.m26521c(interfaceC4207e0, interfaceC4207e1)) {
            z10 = false;
        } else {
            c4204d0.f14144k0 = interfaceC4207e1;
            z10 = true;
        }
        EnumC4150D0 enumC4150D0 = c4204d0.f14145l0;
        EnumC4150D0 enumC4150D1 = this.f14098b;
        if (enumC4150D0 != enumC4150D1) {
            c4204d0.f14145l0 = enumC4150D1;
            z10 = true;
        }
        boolean z12 = c4204d0.f14149p0;
        boolean z13 = this.f14104h;
        if (z12 != z13) {
            c4204d0.f14149p0 = z13;
            z11 = true;
        } else {
            z11 = z10;
        }
        c4204d0.f14147n0 = this.f14102f;
        c4204d0.f14148o0 = this.f14103g;
        c4204d0.f14146m0 = this.f14101e;
        c4204d0.m6352L2(c2993a0, this.f14099c, this.f14100d, enumC4150D1, z11);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4192Z.class != obj.getClass()) {
            return false;
        }
        C4192Z c4192z = (C4192Z) obj;
        return C19981l.m26521c(this.f14097a, c4192z.f14097a) && this.f14098b == c4192z.f14098b && this.f14099c == c4192z.f14099c && C19981l.m26521c(this.f14100d, c4192z.f14100d) && this.f14101e == c4192z.f14101e && C19981l.m26521c(this.f14102f, c4192z.f14102f) && C19981l.m26521c(this.f14103g, c4192z.f14103g) && this.f14104h == c4192z.f14104h;
    }

    public final int hashCode() {
        int iM2296b = C1364j.m2296b((this.f14098b.hashCode() + (this.f14097a.hashCode() * 31)) * 31, 31, this.f14099c);
        InterfaceC4709k interfaceC4709k = this.f14100d;
        return Boolean.hashCode(this.f14104h) + ((this.f14103g.hashCode() + ((this.f14102f.hashCode() + C1364j.m2296b((iM2296b + (interfaceC4709k != null ? interfaceC4709k.hashCode() : 0)) * 31, 31, this.f14101e)) * 31)) * 31);
    }
}
