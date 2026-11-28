package p457W;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p293O.EnumC4150D0;
import p294O0.InterfaceC4280i;
import p786o1.AbstractC20986Y;

/* JADX INFO: renamed from: W.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LW/l;", "Lo1/Y;", "LW/o;", "foundation"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final class C7336l extends AbstractC20986Y<C7342o> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC7344p f24853a;

    /* JADX INFO: renamed from: b */
    public final C7334k f24854b;

    /* JADX INFO: renamed from: c */
    public final EnumC4150D0 f24855c;

    public C7336l(InterfaceC7344p interfaceC7344p, C7334k c7334k, EnumC4150D0 enumC4150D0) {
        this.f24853a = interfaceC7344p;
        this.f24854b = c7334k;
        this.f24855c = enumC4150D0;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        C7342o c7342o = new C7342o();
        c7342o.f24877L = this.f24853a;
        c7342o.f24878M = this.f24854b;
        c7342o.f24879Q = this.f24855c;
        return c7342o;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C7342o c7342o = (C7342o) cVar;
        c7342o.f24877L = this.f24853a;
        c7342o.f24878M = this.f24854b;
        c7342o.f24879Q = this.f24855c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7336l)) {
            return false;
        }
        C7336l c7336l = (C7336l) obj;
        return C19981l.m26521c(this.f24853a, c7336l.f24853a) && C19981l.m26521c(this.f24854b, c7336l.f24854b) && this.f24855c == c7336l.f24855c;
    }

    public final int hashCode() {
        return this.f24855c.hashCode() + C1364j.m2296b((this.f24854b.hashCode() + (this.f24853a.hashCode() * 31)) * 31, 31, false);
    }
}
