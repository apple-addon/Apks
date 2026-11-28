package p457W;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p293O.EnumC4150D0;
import p294O0.InterfaceC4280i;
import p786o1.AbstractC20986Y;
import p786o1.C21008k;
import vi.InterfaceC23824m;

/* JADX INFO: renamed from: W.q0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LW/q0;", "Lo1/Y;", "LW/r0;", "foundation"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final class C7347q0 extends AbstractC20986Y<C7349r0> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC23824m f24884a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC7343o0 f24885b;

    /* JADX INFO: renamed from: c */
    public final EnumC4150D0 f24886c;

    /* JADX INFO: renamed from: d */
    public final boolean f24887d;

    public C7347q0(InterfaceC23824m interfaceC23824m, InterfaceC7343o0 interfaceC7343o0, EnumC4150D0 enumC4150D0, boolean z10) {
        this.f24884a = interfaceC23824m;
        this.f24885b = interfaceC7343o0;
        this.f24886c = enumC4150D0;
        this.f24887d = z10;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        return new C7349r0(this.f24884a, this.f24885b, this.f24886c, this.f24887d);
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C7349r0 c7349r0 = (C7349r0) cVar;
        c7349r0.f24889L = this.f24884a;
        c7349r0.f24890M = this.f24885b;
        EnumC4150D0 enumC4150D0 = c7349r0.f24891Q;
        EnumC4150D0 enumC4150D1 = this.f24886c;
        if (enumC4150D0 != enumC4150D1) {
            c7349r0.f24891Q = enumC4150D1;
            C21008k.m27770g(c7349r0).m27572Q();
        }
        boolean z10 = c7349r0.f24892T;
        boolean z11 = this.f24887d;
        if (z10 == z11) {
            return;
        }
        c7349r0.f24892T = z11;
        c7349r0.m9797r2();
        C21008k.m27770g(c7349r0).m27572Q();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7347q0)) {
            return false;
        }
        C7347q0 c7347q0 = (C7347q0) obj;
        return this.f24884a == c7347q0.f24884a && C19981l.m26521c(this.f24885b, c7347q0.f24885b) && this.f24886c == c7347q0.f24886c && this.f24887d == c7347q0.f24887d;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + C1364j.m2296b((this.f24886c.hashCode() + ((this.f24885b.hashCode() + (this.f24884a.hashCode() * 31)) * 31)) * 31, 31, this.f24887d);
    }
}
