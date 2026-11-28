package p503Y5;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p118F9.C1361g;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p419U0.C6546f;
import p438V0.C7018z;
import p757m1.InterfaceC20527k;
import p786o1.AbstractC20986Y;
import p786o1.C21008k;
import p786o1.C21024s;

/* JADX INFO: renamed from: Y5.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LY5/j;", "Lo1/Y;", "LY5/k;", "coil-compose-base_release"}, m26488k = 1, m26489mv = {1, 9, 0}, m26491xi = 48)
public final /* data */ class C7927j extends AbstractC20986Y<C7928k> {

    /* JADX INFO: renamed from: a */
    public final C7919b f27121a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC4274c f27122b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC20527k f27123c;

    /* JADX INFO: renamed from: d */
    public final float f27124d;

    /* JADX INFO: renamed from: e */
    public final C7018z f27125e;

    public C7927j(C7919b c7919b, InterfaceC4274c interfaceC4274c, InterfaceC20527k interfaceC20527k, float f10, C7018z c7018z) {
        this.f27121a = c7919b;
        this.f27122b = interfaceC4274c;
        this.f27123c = interfaceC20527k;
        this.f27124d = f10;
        this.f27125e = c7018z;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        C7928k c7928k = new C7928k();
        c7928k.f27126L = this.f27121a;
        c7928k.f27127M = this.f27122b;
        c7928k.f27128Q = this.f27123c;
        c7928k.f27129T = this.f27124d;
        c7928k.f27130U = this.f27125e;
        return c7928k;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C7928k c7928k = (C7928k) cVar;
        long jMo1185h = c7928k.f27126L.mo1185h();
        C7919b c7919b = this.f27121a;
        boolean zM8832a = C6546f.m8832a(jMo1185h, c7919b.mo1185h());
        c7928k.f27126L = c7919b;
        c7928k.f27127M = this.f27122b;
        c7928k.f27128Q = this.f27123c;
        c7928k.f27129T = this.f27124d;
        c7928k.f27130U = this.f27125e;
        if (!zM8832a) {
            C21008k.m27770g(c7928k).m27571P();
        }
        C21024s.m27795a(c7928k);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7927j)) {
            return false;
        }
        C7927j c7927j = (C7927j) obj;
        return C19981l.m26521c(this.f27121a, c7927j.f27121a) && C19981l.m26521c(this.f27122b, c7927j.f27122b) && C19981l.m26521c(this.f27123c, c7927j.f27123c) && Float.compare(this.f27124d, c7927j.f27124d) == 0 && C19981l.m26521c(this.f27125e, c7927j.f27125e);
    }

    public final int hashCode() {
        int iM2290b = C1361g.m2290b(this.f27124d, (this.f27123c.hashCode() + ((this.f27122b.hashCode() + (this.f27121a.hashCode() * 31)) * 31)) * 31, 31);
        C7018z c7018z = this.f27125e;
        return iM2290b + (c7018z == null ? 0 : c7018z.hashCode());
    }

    public final String toString() {
        return "ContentPainterElement(painter=" + this.f27121a + ", alignment=" + this.f27122b + ", contentScale=" + this.f27123c + ", alpha=" + this.f27124d + ", colorFilter=" + this.f27125e + ')';
    }
}
