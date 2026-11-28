package p501yg;

import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r extends F.e.d.a.b.AbstractC0901d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f85577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f85578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<F.e.d.a.b.AbstractC0901d.AbstractC0902a> f85579c;

    public r() {
        throw null;
    }

    public r(int i10, String str, List list) {
        this.f85577a = str;
        this.f85578b = i10;
        this.f85579c = list;
    }

    @Override // yg.F.e.d.a.b.AbstractC0901d
    public final List<F.e.d.a.b.AbstractC0901d.AbstractC0902a> a() {
        return this.f85579c;
    }

    @Override // yg.F.e.d.a.b.AbstractC0901d
    public final int b() {
        return this.f85578b;
    }

    @Override // yg.F.e.d.a.b.AbstractC0901d
    public final String c() {
        return this.f85577a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof F.e.d.a.b.AbstractC0901d)) {
            return false;
        }
        F.e.d.a.b.AbstractC0901d abstractC0901d = (F.e.d.a.b.AbstractC0901d) obj;
        return this.f85577a.equals(abstractC0901d.c()) && this.f85578b == abstractC0901d.b() && this.f85579c.equals(abstractC0901d.a());
    }

    public final int hashCode() {
        return this.f85579c.hashCode() ^ ((((this.f85577a.hashCode() ^ 1000003) * 1000003) ^ this.f85578b) * 1000003);
    }

    public final String toString() {
        return "Thread{name=" + this.f85577a + ", importance=" + this.f85578b + ", frames=" + this.f85579c + "}";
    }
}
