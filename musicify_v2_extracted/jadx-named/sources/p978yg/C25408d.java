package p978yg;

import p195J3.C2446B;

/* JADX INFO: renamed from: yg.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25408d extends AbstractC25403F.a.AbstractC26292a {

    /* JADX INFO: renamed from: a */
    public final String f87374a;

    /* JADX INFO: renamed from: b */
    public final String f87375b;

    /* JADX INFO: renamed from: c */
    public final String f87376c;

    public C25408d(String str, String str2, String str3) {
        this.f87374a = str;
        this.f87375b = str2;
        this.f87376c = str3;
    }

    @Override // p978yg.AbstractC25403F.a.AbstractC26292a
    /* JADX INFO: renamed from: a */
    public final String mo31460a() {
        return this.f87374a;
    }

    @Override // p978yg.AbstractC25403F.a.AbstractC26292a
    /* JADX INFO: renamed from: b */
    public final String mo31461b() {
        return this.f87376c;
    }

    @Override // p978yg.AbstractC25403F.a.AbstractC26292a
    /* JADX INFO: renamed from: c */
    public final String mo31462c() {
        return this.f87375b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC25403F.a.AbstractC26292a)) {
            return false;
        }
        AbstractC25403F.a.AbstractC26292a abstractC26292a = (AbstractC25403F.a.AbstractC26292a) obj;
        return this.f87374a.equals(abstractC26292a.mo31460a()) && this.f87375b.equals(abstractC26292a.mo31462c()) && this.f87376c.equals(abstractC26292a.mo31461b());
    }

    public final int hashCode() {
        return this.f87376c.hashCode() ^ ((((this.f87374a.hashCode() ^ 1000003) * 1000003) ^ this.f87375b.hashCode()) * 1000003);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BuildIdMappingForArch{arch=");
        sb2.append(this.f87374a);
        sb2.append(", libraryName=");
        sb2.append(this.f87375b);
        sb2.append(", buildId=");
        return C2446B.m3847a(sb2, this.f87376c, "}");
    }
}
