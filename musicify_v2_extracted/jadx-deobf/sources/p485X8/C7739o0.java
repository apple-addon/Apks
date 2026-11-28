package p485X8;

import kotlin.jvm.internal.C19981l;
import p195J3.C2446B;

/* JADX INFO: renamed from: X8.o0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C7739o0 {

    /* JADX INFO: renamed from: a */
    public final String f26419a;

    /* JADX INFO: renamed from: b */
    public final String f26420b;

    /* JADX INFO: renamed from: c */
    public final String f26421c;

    public C7739o0(String str, String str2, String str3) {
        this.f26419a = str;
        this.f26420b = str2;
        this.f26421c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7739o0)) {
            return false;
        }
        C7739o0 c7739o0 = (C7739o0) obj;
        return C19981l.m26521c(this.f26419a, c7739o0.f26419a) && C19981l.m26521c(this.f26420b, c7739o0.f26420b) && C19981l.m26521c(this.f26421c, c7739o0.f26421c);
    }

    public final int hashCode() {
        String str = this.f26419a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f26420b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f26421c;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("GroupingExtras(groupingRootId=");
        sb2.append(this.f26419a);
        sb2.append(", groupingRootUrl=");
        sb2.append(this.f26420b);
        sb2.append(", headerTitle=");
        return C2446B.m3847a(sb2, this.f26421c, ")");
    }
}
