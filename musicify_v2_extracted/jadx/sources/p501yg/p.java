package p501yg;

import G8.m;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p extends F.e.d.a.b.AbstractC0900b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f85569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f85570b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<F.e.d.a.b.AbstractC0901d.AbstractC0902a> f85571c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final F.e.d.a.b.AbstractC0900b f85572d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f85573e;

    public p() {
        throw null;
    }

    public p(String str, String str2, List list, F.e.d.a.b.AbstractC0900b abstractC0900b, int i10) {
        this.f85569a = str;
        this.f85570b = str2;
        this.f85571c = list;
        this.f85572d = abstractC0900b;
        this.f85573e = i10;
    }

    @Override // yg.F.e.d.a.b.AbstractC0900b
    public final F.e.d.a.b.AbstractC0900b a() {
        return this.f85572d;
    }

    @Override // yg.F.e.d.a.b.AbstractC0900b
    public final List<F.e.d.a.b.AbstractC0901d.AbstractC0902a> b() {
        return this.f85571c;
    }

    @Override // yg.F.e.d.a.b.AbstractC0900b
    public final int c() {
        return this.f85573e;
    }

    @Override // yg.F.e.d.a.b.AbstractC0900b
    public final String d() {
        return this.f85570b;
    }

    @Override // yg.F.e.d.a.b.AbstractC0900b
    public final String e() {
        return this.f85569a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof F.e.d.a.b.AbstractC0900b)) {
            return false;
        }
        F.e.d.a.b.AbstractC0900b abstractC0900b = (F.e.d.a.b.AbstractC0900b) obj;
        if (!this.f85569a.equals(abstractC0900b.e())) {
            return false;
        }
        String str = this.f85570b;
        if (str == null) {
            if (abstractC0900b.d() != null) {
                return false;
            }
        } else if (!str.equals(abstractC0900b.d())) {
            return false;
        }
        if (!this.f85571c.equals(abstractC0900b.b())) {
            return false;
        }
        F.e.d.a.b.AbstractC0900b abstractC0900b2 = this.f85572d;
        if (abstractC0900b2 == null) {
            if (abstractC0900b.a() != null) {
                return false;
            }
        } else if (!abstractC0900b2.equals(abstractC0900b.a())) {
            return false;
        }
        return this.f85573e == abstractC0900b.c();
    }

    public final int hashCode() {
        int iHashCode = (this.f85569a.hashCode() ^ 1000003) * 1000003;
        String str = this.f85570b;
        int iHashCode2 = (((iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.f85571c.hashCode()) * 1000003;
        F.e.d.a.b.AbstractC0900b abstractC0900b = this.f85572d;
        return this.f85573e ^ ((iHashCode2 ^ (abstractC0900b != null ? abstractC0900b.hashCode() : 0)) * 1000003);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Exception{type=");
        sb2.append(this.f85569a);
        sb2.append(", reason=");
        sb2.append(this.f85570b);
        sb2.append(", frames=");
        sb2.append(this.f85571c);
        sb2.append(", causedBy=");
        sb2.append(this.f85572d);
        sb2.append(", overflowCount=");
        return m.b(this.f85573e, "}", sb2);
    }
}
