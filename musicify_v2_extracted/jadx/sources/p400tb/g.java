package p400tb;

import F9.c;
import J3.B;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class g extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f76212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f76213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f76214c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f76215d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(int i10, Integer num, String str, String str2, int i11) {
        super(c.a(i10, "HTTP "));
        num = (i11 & 2) != 0 ? null : num;
        str = (i11 & 4) != 0 ? null : str;
        str2 = (i11 & 8) != 0 ? null : str2;
        this.f76212a = i10;
        this.f76213b = num;
        this.f76214c = str;
        this.f76215d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f76212a == gVar.f76212a && l.c(this.f76213b, gVar.f76213b) && l.c(this.f76214c, gVar.f76214c) && l.c(this.f76215d, gVar.f76215d);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f76212a) * 31;
        Integer num = this.f76213b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.f76214c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f76215d;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("StatusCodeException(statusCode=");
        sb2.append(this.f76212a);
        sb2.append(", errorNumber=");
        sb2.append(this.f76213b);
        sb2.append(", responseBody=");
        sb2.append(this.f76214c);
        sb2.append(", contentType=");
        return B.a(sb2, this.f76215d, ")");
    }
}
