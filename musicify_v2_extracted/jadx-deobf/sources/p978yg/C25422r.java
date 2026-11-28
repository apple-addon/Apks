package p978yg;

import java.util.List;

/* JADX INFO: renamed from: yg.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25422r extends AbstractC25403F.e.d.a.b.AbstractC26297d {

    /* JADX INFO: renamed from: a */
    public final String f87478a;

    /* JADX INFO: renamed from: b */
    public final int f87479b;

    /* JADX INFO: renamed from: c */
    public final List<AbstractC25403F.e.d.a.b.AbstractC26297d.AbstractC26298a> f87480c;

    public C25422r() {
        throw null;
    }

    public C25422r(int i10, String str, List list) {
        this.f87478a = str;
        this.f87479b = i10;
        this.f87480c = list;
    }

    @Override // p978yg.AbstractC25403F.e.d.a.b.AbstractC26297d
    /* JADX INFO: renamed from: a */
    public final List<AbstractC25403F.e.d.a.b.AbstractC26297d.AbstractC26298a> mo31529a() {
        return this.f87480c;
    }

    @Override // p978yg.AbstractC25403F.e.d.a.b.AbstractC26297d
    /* JADX INFO: renamed from: b */
    public final int mo31530b() {
        return this.f87479b;
    }

    @Override // p978yg.AbstractC25403F.e.d.a.b.AbstractC26297d
    /* JADX INFO: renamed from: c */
    public final String mo31531c() {
        return this.f87478a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC25403F.e.d.a.b.AbstractC26297d)) {
            return false;
        }
        AbstractC25403F.e.d.a.b.AbstractC26297d abstractC26297d = (AbstractC25403F.e.d.a.b.AbstractC26297d) obj;
        return this.f87478a.equals(abstractC26297d.mo31531c()) && this.f87479b == abstractC26297d.mo31530b() && this.f87480c.equals(abstractC26297d.mo31529a());
    }

    public final int hashCode() {
        return this.f87480c.hashCode() ^ ((((this.f87478a.hashCode() ^ 1000003) * 1000003) ^ this.f87479b) * 1000003);
    }

    public final String toString() {
        return "Thread{name=" + this.f87478a + ", importance=" + this.f87479b + ", frames=" + this.f87480c + "}";
    }
}
