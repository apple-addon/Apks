package p785o0;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p067D1.AbstractC0751f;
import p118F9.C1364j;
import p170I.C2084W;
import p195J3.C2448C;
import p294O0.InterfaceC4280i;
import p438V0.InterfaceC6957C;
import p786o1.AbstractC20986Y;
import p786o1.C21008k;
import p786o1.C21024s;
import p985z1.C25665X;

/* JADX INFO: renamed from: o0.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"Lo0/p;", "Lo1/Y;", "Lo0/q;", "foundation"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public final class C20946p extends AbstractC20986Y<C20947q> {

    /* JADX INFO: renamed from: a */
    public final String f68089a;

    /* JADX INFO: renamed from: b */
    public final C25665X f68090b;

    /* JADX INFO: renamed from: c */
    public final AbstractC0751f.a f68091c;

    /* JADX INFO: renamed from: d */
    public final int f68092d;

    /* JADX INFO: renamed from: e */
    public final boolean f68093e;

    /* JADX INFO: renamed from: f */
    public final int f68094f;

    /* JADX INFO: renamed from: g */
    public final int f68095g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC6957C f68096h;

    public C20946p(String str, C25665X c25665x, AbstractC0751f.a aVar, int i10, boolean z10, int i11, int i12, InterfaceC6957C interfaceC6957C) {
        this.f68089a = str;
        this.f68090b = c25665x;
        this.f68091c = aVar;
        this.f68092d = i10;
        this.f68093e = z10;
        this.f68094f = i11;
        this.f68095g = i12;
        this.f68096h = interfaceC6957C;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        C20947q c20947q = new C20947q();
        c20947q.f68097L = this.f68089a;
        c20947q.f68098M = this.f68090b;
        c20947q.f68099Q = this.f68091c;
        c20947q.f68100T = this.f68092d;
        c20947q.f68101U = this.f68093e;
        c20947q.f68102V = this.f68094f;
        c20947q.f68103W = this.f68095g;
        c20947q.f68104X = this.f68096h;
        return c20947q;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0026  */
    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        boolean z10;
        C20947q c20947q = (C20947q) cVar;
        InterfaceC6957C interfaceC6957C = c20947q.f68104X;
        InterfaceC6957C interfaceC6957C2 = this.f68096h;
        boolean zM26521c = C19981l.m26521c(interfaceC6957C2, interfaceC6957C);
        c20947q.f68104X = interfaceC6957C2;
        boolean z11 = false;
        boolean z12 = true;
        C25665X c25665x = this.f68090b;
        if (zM26521c) {
            C25665X c25665x2 = c20947q.f68098M;
            if (c25665x == c25665x2) {
                c25665x.getClass();
            } else if (!c25665x.f88249a.m31965b(c25665x2.f88249a)) {
                z10 = true;
            }
            z10 = false;
        } else {
            z10 = true;
        }
        String str = c20947q.f68097L;
        String str2 = this.f68089a;
        if (!C19981l.m26521c(str, str2)) {
            c20947q.f68097L = str2;
            c20947q.f68108b0 = null;
            z11 = true;
        }
        boolean z13 = !c20947q.f68098M.m31997c(c25665x);
        c20947q.f68098M = c25665x;
        int i10 = c20947q.f68103W;
        int i11 = this.f68095g;
        if (i10 != i11) {
            c20947q.f68103W = i11;
            z13 = true;
        }
        int i12 = c20947q.f68102V;
        int i13 = this.f68094f;
        if (i12 != i13) {
            c20947q.f68102V = i13;
            z13 = true;
        }
        boolean z14 = c20947q.f68101U;
        boolean z15 = this.f68093e;
        if (z14 != z15) {
            c20947q.f68101U = z15;
            z13 = true;
        }
        AbstractC0751f.a aVar = c20947q.f68099Q;
        AbstractC0751f.a aVar2 = this.f68091c;
        if (!C19981l.m26521c(aVar, aVar2)) {
            c20947q.f68099Q = aVar2;
            z13 = true;
        }
        int i14 = c20947q.f68100T;
        int i15 = this.f68092d;
        if (i14 == i15) {
            z12 = z13;
        } else {
            c20947q.f68100T = i15;
        }
        if (z11 || z12) {
            C20936f c20936fM27541r2 = c20947q.m27541r2();
            String str3 = c20947q.f68097L;
            C25665X c25665x3 = c20947q.f68098M;
            AbstractC0751f.a aVar3 = c20947q.f68099Q;
            int i16 = c20947q.f68100T;
            boolean z16 = c20947q.f68101U;
            int i17 = c20947q.f68102V;
            int i18 = c20947q.f68103W;
            c20936fM27541r2.f68005a = str3;
            c20936fM27541r2.f68006b = c25665x3;
            c20936fM27541r2.f68007c = aVar3;
            c20936fM27541r2.f68008d = i16;
            c20936fM27541r2.f68009e = z16;
            c20936fM27541r2.f68010f = i17;
            c20936fM27541r2.f68011g = i18;
            c20936fM27541r2.f68023s = (c20936fM27541r2.f68023s << 2) | 2;
            c20936fM27541r2.m27531c();
        }
        if (c20947q.f14548H) {
            if (z11 || (z10 && c20947q.f68107a0 != null)) {
                C21008k.m27770g(c20947q).m27572Q();
            }
            if (z11 || z12) {
                C21008k.m27770g(c20947q).m27571P();
                C21024s.m27795a(c20947q);
            }
            if (z10) {
                C21024s.m27795a(c20947q);
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20946p)) {
            return false;
        }
        C20946p c20946p = (C20946p) obj;
        if (C19981l.m26521c(this.f68096h, c20946p.f68096h) && C19981l.m26521c(this.f68089a, c20946p.f68089a) && C19981l.m26521c(this.f68090b, c20946p.f68090b) && C19981l.m26521c(this.f68091c, c20946p.f68091c)) {
            return this.f68092d == c20946p.f68092d && this.f68093e == c20946p.f68093e && this.f68094f == c20946p.f68094f && this.f68095g == c20946p.f68095g;
        }
        return false;
    }

    public final int hashCode() {
        int iM2296b = (((C1364j.m2296b(C2084W.m3470a(this.f68092d, (this.f68091c.hashCode() + C2448C.m3854c(this.f68089a.hashCode() * 31, 31, this.f68090b)) * 31, 31), 31, this.f68093e) + this.f68094f) * 31) + this.f68095g) * 31;
        InterfaceC6957C interfaceC6957C = this.f68096h;
        return iM2296b + (interfaceC6957C != null ? interfaceC6957C.hashCode() : 0);
    }
}
