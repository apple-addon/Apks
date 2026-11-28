package p163Hd;

import p101Ed.AbstractC1062d;
import p101Ed.C1059a;
import p101Ed.C1061c;
import p101Ed.InterfaceC1065g;

/* JADX INFO: renamed from: Hd.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1948k extends AbstractC1957t {

    /* JADX INFO: renamed from: a */
    public final C1949l f6322a;

    /* JADX INFO: renamed from: b */
    public final String f6323b;

    /* JADX INFO: renamed from: c */
    public final C1059a f6324c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC1065g<?, byte[]> f6325d;

    /* JADX INFO: renamed from: e */
    public final C1061c f6326e;

    public C1948k(C1949l c1949l, String str, C1059a c1059a, InterfaceC1065g interfaceC1065g, C1061c c1061c) {
        this.f6322a = c1949l;
        this.f6323b = str;
        this.f6324c = c1059a;
        this.f6325d = interfaceC1065g;
        this.f6326e = c1061c;
    }

    @Override // p163Hd.AbstractC1957t
    /* JADX INFO: renamed from: a */
    public final C1061c mo3249a() {
        return this.f6326e;
    }

    @Override // p163Hd.AbstractC1957t
    /* JADX INFO: renamed from: b */
    public final AbstractC1062d<?> mo3250b() {
        return this.f6324c;
    }

    @Override // p163Hd.AbstractC1957t
    /* JADX INFO: renamed from: c */
    public final InterfaceC1065g<?, byte[]> mo3251c() {
        return this.f6325d;
    }

    @Override // p163Hd.AbstractC1957t
    /* JADX INFO: renamed from: d */
    public final AbstractC1958u mo3252d() {
        return this.f6322a;
    }

    @Override // p163Hd.AbstractC1957t
    /* JADX INFO: renamed from: e */
    public final String mo3253e() {
        return this.f6323b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC1957t)) {
            return false;
        }
        AbstractC1957t abstractC1957t = (AbstractC1957t) obj;
        return this.f6322a.equals(abstractC1957t.mo3252d()) && this.f6323b.equals(abstractC1957t.mo3253e()) && this.f6324c.equals(abstractC1957t.mo3250b()) && this.f6325d.equals(abstractC1957t.mo3251c()) && this.f6326e.equals(abstractC1957t.mo3249a());
    }

    public final int hashCode() {
        return this.f6326e.hashCode() ^ ((((((((this.f6322a.hashCode() ^ 1000003) * 1000003) ^ this.f6323b.hashCode()) * 1000003) ^ this.f6324c.hashCode()) * 1000003) ^ this.f6325d.hashCode()) * 1000003);
    }

    public final String toString() {
        return "SendRequest{transportContext=" + this.f6322a + ", transportName=" + this.f6323b + ", event=" + this.f6324c + ", transformer=" + this.f6325d + ", encoding=" + this.f6326e + "}";
    }
}
