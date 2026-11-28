package p580c9;

import kotlin.jvm.internal.C19981l;
import p195J3.C2446B;

/* JADX INFO: renamed from: c9.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10164e {

    /* JADX INFO: renamed from: a */
    public final String f37207a;

    /* JADX INFO: renamed from: b */
    public final String f37208b;

    /* JADX INFO: renamed from: c */
    public final String f37209c;

    public C10164e(String str, String str2, String str3) {
        this.f37207a = str;
        this.f37208b = str2;
        this.f37209c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10164e)) {
            return false;
        }
        C10164e c10164e = (C10164e) obj;
        return C19981l.m26521c(this.f37207a, c10164e.f37207a) && C19981l.m26521c(this.f37208b, c10164e.f37208b) && C19981l.m26521c(this.f37209c, c10164e.f37209c);
    }

    public final int hashCode() {
        String str = this.f37207a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f37208b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f37209c;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SharedPaymentInfo(cardImageUrl=");
        sb2.append(this.f37207a);
        sb2.append(", cardDetails=");
        sb2.append(this.f37208b);
        sb2.append(", cardFooter=");
        return C2446B.m3847a(sb2, this.f37209c, ")");
    }
}
