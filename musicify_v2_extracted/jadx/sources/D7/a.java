package D7;

import G4.I;
import J3.C;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f2675c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f2676d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<String> f2677e;

    public a(String groupKey, String str, String str2, String str3, List<String> list) {
        kotlin.jvm.internal.l.g(groupKey, "groupKey");
        this.f2673a = groupKey;
        this.f2674b = str;
        this.f2675c = str2;
        this.f2676d = str3;
        this.f2677e = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.l.c(this.f2673a, aVar.f2673a) && kotlin.jvm.internal.l.c(this.f2674b, aVar.f2674b) && kotlin.jvm.internal.l.c(this.f2675c, aVar.f2675c) && kotlin.jvm.internal.l.c(this.f2676d, aVar.f2676d) && kotlin.jvm.internal.l.c(this.f2677e, aVar.f2677e);
    }

    public final int hashCode() {
        int iA = C.a(this.f2673a.hashCode() * 31, 31, this.f2674b);
        String str = this.f2675c;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f2676d;
        return this.f2677e.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ClassicalWorkInfo(groupKey=");
        sb2.append(this.f2673a);
        sb2.append(", title=");
        sb2.append(this.f2674b);
        sb2.append(", composerName=");
        sb2.append(this.f2675c);
        sb2.append(", collectionArtist=");
        sb2.append(this.f2676d);
        sb2.append(", movementArtists=");
        return I.b(sb2, this.f2677e, ")");
    }
}
