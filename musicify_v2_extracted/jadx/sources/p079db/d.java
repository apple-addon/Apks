package p079db;

import J3.B;
import J3.C;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f56706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f56707b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f56708c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f56709d;

    public d(String id2, String str, String str2, String str3) {
        l.g(id2, "id");
        this.f56706a = id2;
        this.f56707b = str;
        this.f56708c = str2;
        this.f56709d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return l.c(this.f56706a, dVar.f56706a) && l.c(this.f56707b, dVar.f56707b) && l.c(this.f56708c, dVar.f56708c) && l.c(this.f56709d, dVar.f56709d);
    }

    public final int hashCode() {
        int iA = C.a(this.f56706a.hashCode() * 31, 31, this.f56707b);
        String str = this.f56708c;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f56709d;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FollowRequestItem(id=");
        sb2.append(this.f56706a);
        sb2.append(", name=");
        sb2.append(this.f56707b);
        sb2.append(", handle=");
        sb2.append(this.f56708c);
        sb2.append(", imageUrl=");
        return B.a(sb2, this.f56709d, ")");
    }
}
