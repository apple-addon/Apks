package p883tb;

import kotlin.jvm.internal.C19981l;
import p118F9.C1357c;
import p195J3.C2446B;

/* JADX INFO: renamed from: tb.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23314g extends RuntimeException {

    /* JADX INFO: renamed from: a */
    public final int f77957a;

    /* JADX INFO: renamed from: b */
    public final Integer f77958b;

    /* JADX INFO: renamed from: c */
    public final String f77959c;

    /* JADX INFO: renamed from: d */
    public final String f77960d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23314g(int i10, Integer num, String str, String str2, int i11) {
        super(C1357c.m2282a(i10, "HTTP "));
        num = (i11 & 2) != 0 ? null : num;
        str = (i11 & 4) != 0 ? null : str;
        str2 = (i11 & 8) != 0 ? null : str2;
        this.f77957a = i10;
        this.f77958b = num;
        this.f77959c = str;
        this.f77960d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C23314g)) {
            return false;
        }
        C23314g c23314g = (C23314g) obj;
        return this.f77957a == c23314g.f77957a && C19981l.m26521c(this.f77958b, c23314g.f77958b) && C19981l.m26521c(this.f77959c, c23314g.f77959c) && C19981l.m26521c(this.f77960d, c23314g.f77960d);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f77957a) * 31;
        Integer num = this.f77958b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.f77959c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f77960d;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("StatusCodeException(statusCode=");
        sb2.append(this.f77957a);
        sb2.append(", errorNumber=");
        sb2.append(this.f77958b);
        sb2.append(", responseBody=");
        sb2.append(this.f77959c);
        sb2.append(", contentType=");
        return C2446B.m3847a(sb2, this.f77960d, ")");
    }
}
