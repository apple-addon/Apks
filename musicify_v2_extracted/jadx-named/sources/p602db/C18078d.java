package p602db;

import kotlin.jvm.internal.C19981l;
import p195J3.C2446B;
import p195J3.C2448C;

/* JADX INFO: renamed from: db.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C18078d {

    /* JADX INFO: renamed from: a */
    public final String f58212a;

    /* JADX INFO: renamed from: b */
    public final String f58213b;

    /* JADX INFO: renamed from: c */
    public final String f58214c;

    /* JADX INFO: renamed from: d */
    public final String f58215d;

    public C18078d(String id2, String str, String str2, String str3) {
        C19981l.m26525g(id2, "id");
        this.f58212a = id2;
        this.f58213b = str;
        this.f58214c = str2;
        this.f58215d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18078d)) {
            return false;
        }
        C18078d c18078d = (C18078d) obj;
        return C19981l.m26521c(this.f58212a, c18078d.f58212a) && C19981l.m26521c(this.f58213b, c18078d.f58213b) && C19981l.m26521c(this.f58214c, c18078d.f58214c) && C19981l.m26521c(this.f58215d, c18078d.f58215d);
    }

    public final int hashCode() {
        int iM3853a = C2448C.m3853a(this.f58212a.hashCode() * 31, 31, this.f58213b);
        String str = this.f58214c;
        int iHashCode = (iM3853a + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f58215d;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FollowRequestItem(id=");
        sb2.append(this.f58212a);
        sb2.append(", name=");
        sb2.append(this.f58213b);
        sb2.append(", handle=");
        sb2.append(this.f58214c);
        sb2.append(", imageUrl=");
        return C2446B.m3847a(sb2, this.f58215d, ")");
    }
}
