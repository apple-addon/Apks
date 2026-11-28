package p212K;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p118F9.C1361g;
import p294O0.InterfaceC4280i;
import p438V0.AbstractC7014v;
import p438V0.C6972S;
import p438V0.C7017y;
import p438V0.InterfaceC6991f0;
import p786o1.AbstractC20986Y;
import p786o1.C21008k;
import p786o1.C21024s;
import p808p1.C21390G0;

/* JADX INFO: renamed from: K.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LK/v;", "Lo1/Y;", "LK/y;", "foundation"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final class C3055v extends AbstractC20986Y<C3064y> {

    /* JADX INFO: renamed from: a */
    public final long f9924a;

    /* JADX INFO: renamed from: b */
    public final AbstractC7014v f9925b;

    /* JADX INFO: renamed from: c */
    public final float f9926c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC6991f0 f9927d;

    public C3055v() {
        throw null;
    }

    public C3055v(long j10, C6972S c6972s, InterfaceC6991f0 interfaceC6991f0, C21390G0.a aVar, int i10) {
        j10 = (i10 & 1) != 0 ? C7017y.f23612i : j10;
        c6972s = (i10 & 2) != 0 ? null : c6972s;
        this.f9924a = j10;
        this.f9925b = c6972s;
        this.f9926c = 1.0f;
        this.f9927d = interfaceC6991f0;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        C3064y c3064y = new C3064y();
        c3064y.f9949L = this.f9924a;
        c3064y.f9950M = this.f9925b;
        c3064y.f9951Q = this.f9926c;
        c3064y.f9952T = this.f9927d;
        c3064y.f9953U = 9205357640488583168L;
        return c3064y;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C3064y c3064y = (C3064y) cVar;
        c3064y.f9949L = this.f9924a;
        c3064y.f9950M = this.f9925b;
        c3064y.f9951Q = this.f9926c;
        InterfaceC6991f0 interfaceC6991f0 = c3064y.f9952T;
        InterfaceC6991f0 interfaceC6991f1 = this.f9927d;
        if (!C19981l.m26521c(interfaceC6991f0, interfaceC6991f1)) {
            c3064y.f9952T = interfaceC6991f1;
            C21008k.m27770g(c3064y).m27572Q();
        }
        C21024s.m27795a(c3064y);
    }

    public final boolean equals(Object obj) {
        C3055v c3055v = obj instanceof C3055v ? (C3055v) obj : null;
        return c3055v != null && C7017y.m9470c(this.f9924a, c3055v.f9924a) && C19981l.m26521c(this.f9925b, c3055v.f9925b) && this.f9926c == c3055v.f9926c && C19981l.m26521c(this.f9927d, c3055v.f9927d);
    }

    public final int hashCode() {
        int i10 = C7017y.f23613j;
        int iHashCode = Long.hashCode(this.f9924a) * 31;
        AbstractC7014v abstractC7014v = this.f9925b;
        return this.f9927d.hashCode() + C1361g.m2290b(this.f9926c, (iHashCode + (abstractC7014v != null ? abstractC7014v.hashCode() : 0)) * 31, 31);
    }
}
