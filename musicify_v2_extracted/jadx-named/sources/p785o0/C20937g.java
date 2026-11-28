package p785o0;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p067D1.AbstractC0751f;
import p118F9.C1364j;
import p170I.C2084W;
import p195J3.C2448C;
import p294O0.InterfaceC4280i;
import p419U0.C6544d;
import p438V0.InterfaceC6957C;
import p786o1.AbstractC20986Y;
import p786o1.C21008k;
import p803oi.InterfaceC21233l;
import p985z1.C25643A;
import p985z1.C25659Q;
import p985z1.C25665X;
import p985z1.C25672c;

/* JADX INFO: renamed from: o0.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"Lo0/g;", "Lo1/Y;", "Lo0/h;", "foundation"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public final class C20937g extends AbstractC20986Y<C20938h> {

    /* JADX INFO: renamed from: a */
    public final C25672c f68024a;

    /* JADX INFO: renamed from: b */
    public final C25665X f68025b;

    /* JADX INFO: renamed from: c */
    public final AbstractC0751f.a f68026c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC21233l<C25659Q, Unit> f68027d;

    /* JADX INFO: renamed from: e */
    public final int f68028e;

    /* JADX INFO: renamed from: f */
    public final boolean f68029f;

    /* JADX INFO: renamed from: g */
    public final int f68030g;

    /* JADX INFO: renamed from: h */
    public final int f68031h;

    /* JADX INFO: renamed from: j */
    public final List<C25672c.d<C25643A>> f68032j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC21233l<List<C6544d>, Unit> f68033k;

    /* JADX INFO: renamed from: l */
    public final C20939i f68034l;

    /* JADX INFO: renamed from: x */
    public final InterfaceC6957C f68035x;

    public C20937g() {
        throw null;
    }

    public C20937g(C25672c c25672c, C25665X c25665x, AbstractC0751f.a aVar, InterfaceC21233l interfaceC21233l, int i10, boolean z10, int i11, int i12, List list, InterfaceC21233l interfaceC21233l2, C20939i c20939i, InterfaceC6957C interfaceC6957C) {
        this.f68024a = c25672c;
        this.f68025b = c25665x;
        this.f68026c = aVar;
        this.f68027d = interfaceC21233l;
        this.f68028e = i10;
        this.f68029f = z10;
        this.f68030g = i11;
        this.f68031h = i12;
        this.f68032j = list;
        this.f68033k = interfaceC21233l2;
        this.f68034l = c20939i;
        this.f68035x = interfaceC6957C;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        return new C20938h(this.f68024a, this.f68025b, this.f68026c, this.f68027d, this.f68028e, this.f68029f, this.f68030g, this.f68031h, this.f68032j, this.f68033k, this.f68034l, this.f68035x);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0026  */
    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        boolean z10;
        C20938h c20938h = (C20938h) cVar;
        C20945o c20945o = c20938h.f68037T;
        InterfaceC6957C interfaceC6957C = c20945o.f68079b0;
        InterfaceC6957C interfaceC6957C2 = this.f68035x;
        boolean zM26521c = C19981l.m26521c(interfaceC6957C2, interfaceC6957C);
        c20945o.f68079b0 = interfaceC6957C2;
        C25665X c25665x = this.f68025b;
        if (zM26521c) {
            C25665X c25665x2 = c20945o.f68069M;
            if (c25665x == c25665x2) {
                c25665x.getClass();
            } else if (!c25665x.f88249a.m31965b(c25665x2.f88249a)) {
                z10 = true;
            }
            z10 = false;
        } else {
            z10 = true;
        }
        boolean zM27540w2 = c20945o.m27540w2(this.f68024a);
        boolean zM27539v2 = c20938h.f68037T.m27539v2(c25665x, this.f68032j, this.f68031h, this.f68030g, this.f68029f, this.f68026c, this.f68028e);
        InterfaceC21233l<C25659Q, Unit> interfaceC21233l = this.f68027d;
        InterfaceC21233l<List<C6544d>, Unit> interfaceC21233l2 = this.f68033k;
        C20939i c20939i = this.f68034l;
        c20945o.m27535r2(z10, zM27540w2, zM27539v2, c20945o.m27538u2(interfaceC21233l, interfaceC21233l2, c20939i, null));
        c20938h.f68036Q = c20939i;
        C21008k.m27770g(c20938h).m27571P();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20937g)) {
            return false;
        }
        C20937g c20937g = (C20937g) obj;
        if (!C19981l.m26521c(this.f68035x, c20937g.f68035x) || !C19981l.m26521c(this.f68024a, c20937g.f68024a) || !C19981l.m26521c(this.f68025b, c20937g.f68025b) || !C19981l.m26521c(this.f68032j, c20937g.f68032j) || !C19981l.m26521c(this.f68026c, c20937g.f68026c)) {
            return false;
        }
        c20937g.getClass();
        if (this.f68027d != c20937g.f68027d) {
            return false;
        }
        return this.f68028e == c20937g.f68028e && this.f68029f == c20937g.f68029f && this.f68030g == c20937g.f68030g && this.f68031h == c20937g.f68031h && this.f68033k == c20937g.f68033k && C19981l.m26521c(this.f68034l, c20937g.f68034l);
    }

    public final int hashCode() {
        int iHashCode = (this.f68026c.hashCode() + C2448C.m3854c(this.f68024a.hashCode() * 31, 31, this.f68025b)) * 31;
        InterfaceC21233l<C25659Q, Unit> interfaceC21233l = this.f68027d;
        int iM2296b = (((C1364j.m2296b(C2084W.m3470a(this.f68028e, (iHashCode + (interfaceC21233l != null ? interfaceC21233l.hashCode() : 0)) * 31, 31), 31, this.f68029f) + this.f68030g) * 31) + this.f68031h) * 31;
        List<C25672c.d<C25643A>> list = this.f68032j;
        int iHashCode2 = (iM2296b + (list != null ? list.hashCode() : 0)) * 31;
        InterfaceC21233l<List<C6544d>, Unit> interfaceC21233l2 = this.f68033k;
        int iHashCode3 = (iHashCode2 + (interfaceC21233l2 != null ? interfaceC21233l2.hashCode() : 0)) * 31;
        C20939i c20939i = this.f68034l;
        int iHashCode4 = (iHashCode3 + (c20939i != null ? c20939i.hashCode() : 0)) * 961;
        InterfaceC6957C interfaceC6957C = this.f68035x;
        return iHashCode4 + (interfaceC6957C != null ? interfaceC6957C.hashCode() : 0);
    }
}
