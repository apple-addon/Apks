package p501yg;

import J3.B;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class x extends F.e.d.AbstractC0906e.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f85623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f85624b;

    public x(String str, String str2) {
        this.f85623a = str;
        this.f85624b = str2;
    }

    @Override // yg.F.e.d.AbstractC0906e.b
    public final String a() {
        return this.f85623a;
    }

    @Override // yg.F.e.d.AbstractC0906e.b
    public final String b() {
        return this.f85624b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof F.e.d.AbstractC0906e.b)) {
            return false;
        }
        F.e.d.AbstractC0906e.b bVar = (F.e.d.AbstractC0906e.b) obj;
        return this.f85623a.equals(bVar.a()) && this.f85624b.equals(bVar.b());
    }

    public final int hashCode() {
        return this.f85624b.hashCode() ^ ((this.f85623a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RolloutVariant{rolloutId=");
        sb2.append(this.f85623a);
        sb2.append(", variantId=");
        return B.a(sb2, this.f85624b, "}");
    }
}
