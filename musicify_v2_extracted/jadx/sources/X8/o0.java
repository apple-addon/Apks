package X8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f26071b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f26072c;

    public o0(String str, String str2, String str3) {
        this.f26070a = str;
        this.f26071b = str2;
        this.f26072c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o0)) {
            return false;
        }
        o0 o0Var = (o0) obj;
        return kotlin.jvm.internal.l.c(this.f26070a, o0Var.f26070a) && kotlin.jvm.internal.l.c(this.f26071b, o0Var.f26071b) && kotlin.jvm.internal.l.c(this.f26072c, o0Var.f26072c);
    }

    public final int hashCode() {
        String str = this.f26070a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f26071b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f26072c;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("GroupingExtras(groupingRootId=");
        sb2.append(this.f26070a);
        sb2.append(", groupingRootUrl=");
        sb2.append(this.f26071b);
        sb2.append(", headerTitle=");
        return J3.B.a(sb2, this.f26072c, ")");
    }
}
