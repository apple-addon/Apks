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
import p803oi.InterfaceC21233l;
import p985z1.C25643A;
import p985z1.C25659Q;
import p985z1.C25665X;
import p985z1.C25672c;

/* JADX INFO: renamed from: o0.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"Lo0/n;", "Lo1/Y;", "Lo0/o;", "foundation"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public final class C20944n extends AbstractC20986Y<C20945o> {

    /* JADX INFO: renamed from: a */
    public final C25672c f68056a;

    /* JADX INFO: renamed from: b */
    public final C25665X f68057b;

    /* JADX INFO: renamed from: c */
    public final AbstractC0751f.a f68058c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC21233l<C25659Q, Unit> f68059d;

    /* JADX INFO: renamed from: e */
    public final int f68060e;

    /* JADX INFO: renamed from: f */
    public final boolean f68061f;

    /* JADX INFO: renamed from: g */
    public final int f68062g;

    /* JADX INFO: renamed from: h */
    public final int f68063h;

    /* JADX INFO: renamed from: j */
    public final List<C25672c.d<C25643A>> f68064j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC21233l<List<C6544d>, Unit> f68065k;

    /* JADX INFO: renamed from: l */
    public final InterfaceC6957C f68066l;

    /* JADX INFO: renamed from: x */
    public final InterfaceC21233l<C20945o.a, Unit> f68067x;

    public C20944n() {
        throw null;
    }

    public C20944n(C25672c c25672c, C25665X c25665x, AbstractC0751f.a aVar, InterfaceC21233l interfaceC21233l, int i10, boolean z10, int i11, int i12, List list, InterfaceC21233l interfaceC21233l2, InterfaceC6957C interfaceC6957C, InterfaceC21233l interfaceC21233l3) {
        this.f68056a = c25672c;
        this.f68057b = c25665x;
        this.f68058c = aVar;
        this.f68059d = interfaceC21233l;
        this.f68060e = i10;
        this.f68061f = z10;
        this.f68062g = i11;
        this.f68063h = i12;
        this.f68064j = list;
        this.f68065k = interfaceC21233l2;
        this.f68066l = interfaceC6957C;
        this.f68067x = interfaceC21233l3;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        return new C20945o(this.f68056a, this.f68057b, this.f68058c, this.f68059d, this.f68060e, this.f68061f, this.f68062g, this.f68063h, this.f68064j, this.f68065k, null, this.f68066l, this.f68067x);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0025  */
    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        boolean z10;
        C20945o c20945o = (C20945o) cVar;
        InterfaceC6957C interfaceC6957C = c20945o.f68079b0;
        InterfaceC6957C interfaceC6957C2 = this.f68066l;
        boolean zM26521c = C19981l.m26521c(interfaceC6957C2, interfaceC6957C);
        c20945o.f68079b0 = interfaceC6957C2;
        if (zM26521c) {
            C25665X c25665x = c20945o.f68069M;
            C25665X c25665x2 = this.f68057b;
            if (c25665x2 == c25665x) {
                c25665x2.getClass();
            } else if (!c25665x2.f88249a.m31965b(c25665x.f88249a)) {
                z10 = true;
            }
            z10 = false;
        } else {
            z10 = true;
        }
        c20945o.m27535r2(z10, c20945o.m27540w2(this.f68056a), c20945o.m27539v2(this.f68057b, this.f68064j, this.f68063h, this.f68062g, this.f68061f, this.f68058c, this.f68060e), c20945o.m27538u2(this.f68059d, this.f68065k, null, this.f68067x));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20944n)) {
            return false;
        }
        C20944n c20944n = (C20944n) obj;
        return C19981l.m26521c(this.f68066l, c20944n.f68066l) && C19981l.m26521c(this.f68056a, c20944n.f68056a) && C19981l.m26521c(this.f68057b, c20944n.f68057b) && C19981l.m26521c(this.f68064j, c20944n.f68064j) && C19981l.m26521c(this.f68058c, c20944n.f68058c) && this.f68059d == c20944n.f68059d && this.f68067x == c20944n.f68067x && this.f68060e == c20944n.f68060e && this.f68061f == c20944n.f68061f && this.f68062g == c20944n.f68062g && this.f68063h == c20944n.f68063h && this.f68065k == c20944n.f68065k;
    }

    public final int hashCode() {
        int iHashCode = (this.f68058c.hashCode() + C2448C.m3854c(this.f68056a.hashCode() * 31, 31, this.f68057b)) * 31;
        InterfaceC21233l<C25659Q, Unit> interfaceC21233l = this.f68059d;
        int iM2296b = (((C1364j.m2296b(C2084W.m3470a(this.f68060e, (iHashCode + (interfaceC21233l != null ? interfaceC21233l.hashCode() : 0)) * 31, 31), 31, this.f68061f) + this.f68062g) * 31) + this.f68063h) * 31;
        List<C25672c.d<C25643A>> list = this.f68064j;
        int iHashCode2 = (iM2296b + (list != null ? list.hashCode() : 0)) * 31;
        InterfaceC21233l<List<C6544d>, Unit> interfaceC21233l2 = this.f68065k;
        int iHashCode3 = (iHashCode2 + (interfaceC21233l2 != null ? interfaceC21233l2.hashCode() : 0)) * 961;
        InterfaceC6957C interfaceC6957C = this.f68066l;
        int iHashCode4 = (iHashCode3 + (interfaceC6957C != null ? interfaceC6957C.hashCode() : 0)) * 31;
        InterfaceC21233l<C20945o.a, Unit> interfaceC21233l3 = this.f68067x;
        return iHashCode4 + (interfaceC21233l3 != null ? interfaceC21233l3.hashCode() : 0);
    }
}
