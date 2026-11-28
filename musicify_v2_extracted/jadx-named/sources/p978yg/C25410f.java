package p978yg;

import java.util.List;
import p195J3.C2446B;

/* JADX INFO: renamed from: yg.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25410f extends AbstractC25403F.d {

    /* JADX INFO: renamed from: a */
    public final List<AbstractC25403F.d.a> f87379a;

    /* JADX INFO: renamed from: b */
    public final String f87380b;

    public C25410f() {
        throw null;
    }

    public C25410f(List list, String str) {
        this.f87379a = list;
        this.f87380b = str;
    }

    @Override // p978yg.AbstractC25403F.d
    /* JADX INFO: renamed from: a */
    public final List<AbstractC25403F.d.a> mo31465a() {
        return this.f87379a;
    }

    @Override // p978yg.AbstractC25403F.d
    /* JADX INFO: renamed from: b */
    public final String mo31466b() {
        return this.f87380b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC25403F.d)) {
            return false;
        }
        AbstractC25403F.d dVar = (AbstractC25403F.d) obj;
        if (!this.f87379a.equals(dVar.mo31465a())) {
            return false;
        }
        String str = this.f87380b;
        if (str == null) {
            return dVar.mo31466b() == null;
        }
        return str.equals(dVar.mo31466b());
    }

    public final int hashCode() {
        int iHashCode = (this.f87379a.hashCode() ^ 1000003) * 1000003;
        String str = this.f87380b;
        return (str == null ? 0 : str.hashCode()) ^ iHashCode;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FilesPayload{files=");
        sb2.append(this.f87379a);
        sb2.append(", orgId=");
        return C2446B.m3847a(sb2, this.f87380b, "}");
    }
}
