package p501yg;

import J3.B;
import java.util.List;

/* JADX INFO: renamed from: yg.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6926f extends F.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<F.d.a> f85480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f85481b;

    public C6926f() {
        throw null;
    }

    public C6926f(List list, String str) {
        this.f85480a = list;
        this.f85481b = str;
    }

    @Override // yg.F.d
    public final List<F.d.a> a() {
        return this.f85480a;
    }

    @Override // yg.F.d
    public final String b() {
        return this.f85481b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof F.d)) {
            return false;
        }
        F.d dVar = (F.d) obj;
        if (!this.f85480a.equals(dVar.a())) {
            return false;
        }
        String str = this.f85481b;
        if (str == null) {
            return dVar.b() == null;
        }
        return str.equals(dVar.b());
    }

    public final int hashCode() {
        int iHashCode = (this.f85480a.hashCode() ^ 1000003) * 1000003;
        String str = this.f85481b;
        return (str == null ? 0 : str.hashCode()) ^ iHashCode;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FilesPayload{files=");
        sb2.append(this.f85480a);
        sb2.append(", orgId=");
        return B.a(sb2, this.f85481b, "}");
    }
}
