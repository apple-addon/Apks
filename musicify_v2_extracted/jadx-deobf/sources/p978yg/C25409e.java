package p978yg;

import p195J3.C2446B;

/* JADX INFO: renamed from: yg.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25409e extends AbstractC25403F.c {

    /* JADX INFO: renamed from: a */
    public final String f87377a;

    /* JADX INFO: renamed from: b */
    public final String f87378b;

    public C25409e(String str, String str2) {
        this.f87377a = str;
        this.f87378b = str2;
    }

    @Override // p978yg.AbstractC25403F.c
    /* JADX INFO: renamed from: a */
    public final String mo31463a() {
        return this.f87377a;
    }

    @Override // p978yg.AbstractC25403F.c
    /* JADX INFO: renamed from: b */
    public final String mo31464b() {
        return this.f87378b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC25403F.c)) {
            return false;
        }
        AbstractC25403F.c cVar = (AbstractC25403F.c) obj;
        return this.f87377a.equals(cVar.mo31463a()) && this.f87378b.equals(cVar.mo31464b());
    }

    public final int hashCode() {
        return this.f87378b.hashCode() ^ ((this.f87377a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CustomAttribute{key=");
        sb2.append(this.f87377a);
        sb2.append(", value=");
        return C2446B.m3847a(sb2, this.f87378b, "}");
    }
}
