package p073D7;

import java.util.List;
import kotlin.jvm.internal.C19981l;
import p134G4.C1513I;
import p195J3.C2448C;

/* JADX INFO: renamed from: D7.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C0795a {

    /* JADX INFO: renamed from: a */
    public final String f2675a;

    /* JADX INFO: renamed from: b */
    public final String f2676b;

    /* JADX INFO: renamed from: c */
    public final String f2677c;

    /* JADX INFO: renamed from: d */
    public final String f2678d;

    /* JADX INFO: renamed from: e */
    public final List<String> f2679e;

    public C0795a(String groupKey, String str, String str2, String str3, List<String> list) {
        C19981l.m26525g(groupKey, "groupKey");
        this.f2675a = groupKey;
        this.f2676b = str;
        this.f2677c = str2;
        this.f2678d = str3;
        this.f2679e = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0795a)) {
            return false;
        }
        C0795a c0795a = (C0795a) obj;
        return C19981l.m26521c(this.f2675a, c0795a.f2675a) && C19981l.m26521c(this.f2676b, c0795a.f2676b) && C19981l.m26521c(this.f2677c, c0795a.f2677c) && C19981l.m26521c(this.f2678d, c0795a.f2678d) && C19981l.m26521c(this.f2679e, c0795a.f2679e);
    }

    public final int hashCode() {
        int iM3853a = C2448C.m3853a(this.f2675a.hashCode() * 31, 31, this.f2676b);
        String str = this.f2677c;
        int iHashCode = (iM3853a + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f2678d;
        return this.f2679e.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ClassicalWorkInfo(groupKey=");
        sb2.append(this.f2675a);
        sb2.append(", title=");
        sb2.append(this.f2676b);
        sb2.append(", composerName=");
        sb2.append(this.f2677c);
        sb2.append(", collectionArtist=");
        sb2.append(this.f2678d);
        sb2.append(", movementArtists=");
        return C1513I.m2608b(sb2, this.f2679e, ")");
    }
}
