package p978yg;

import p195J3.C2446B;

/* JADX INFO: renamed from: yg.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25428x extends AbstractC25403F.e.d.AbstractC26302e.b {

    /* JADX INFO: renamed from: a */
    public final String f87524a;

    /* JADX INFO: renamed from: b */
    public final String f87525b;

    public C25428x(String str, String str2) {
        this.f87524a = str;
        this.f87525b = str2;
    }

    @Override // p978yg.AbstractC25403F.e.d.AbstractC26302e.b
    /* JADX INFO: renamed from: a */
    public final String mo31552a() {
        return this.f87524a;
    }

    @Override // p978yg.AbstractC25403F.e.d.AbstractC26302e.b
    /* JADX INFO: renamed from: b */
    public final String mo31553b() {
        return this.f87525b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC25403F.e.d.AbstractC26302e.b)) {
            return false;
        }
        AbstractC25403F.e.d.AbstractC26302e.b bVar = (AbstractC25403F.e.d.AbstractC26302e.b) obj;
        return this.f87524a.equals(bVar.mo31552a()) && this.f87525b.equals(bVar.mo31553b());
    }

    public final int hashCode() {
        return this.f87525b.hashCode() ^ ((this.f87524a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RolloutVariant{rolloutId=");
        sb2.append(this.f87524a);
        sb2.append(", variantId=");
        return C2446B.m3847a(sb2, this.f87525b, "}");
    }
}
