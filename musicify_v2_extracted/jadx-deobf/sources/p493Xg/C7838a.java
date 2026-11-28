package p493Xg;

import p195J3.C2446B;

/* JADX INFO: renamed from: Xg.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7838a extends AbstractC7841d {

    /* JADX INFO: renamed from: a */
    public final String f26737a;

    /* JADX INFO: renamed from: b */
    public final String f26738b;

    public C7838a(String str, String str2) {
        this.f26737a = str;
        if (str2 == null) {
            throw new NullPointerException("Null version");
        }
        this.f26738b = str2;
    }

    @Override // p493Xg.AbstractC7841d
    /* JADX INFO: renamed from: a */
    public final String mo10281a() {
        return this.f26737a;
    }

    @Override // p493Xg.AbstractC7841d
    /* JADX INFO: renamed from: b */
    public final String mo10282b() {
        return this.f26738b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC7841d)) {
            return false;
        }
        AbstractC7841d abstractC7841d = (AbstractC7841d) obj;
        return this.f26737a.equals(abstractC7841d.mo10281a()) && this.f26738b.equals(abstractC7841d.mo10282b());
    }

    public final int hashCode() {
        return this.f26738b.hashCode() ^ ((this.f26737a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LibraryVersion{libraryName=");
        sb2.append(this.f26737a);
        sb2.append(", version=");
        return C2446B.m3847a(sb2, this.f26738b, "}");
    }
}
