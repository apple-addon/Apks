package p055c9;

import J3.B;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f36637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f36638c;

    public e(String str, String str2, String str3) {
        this.f36636a = str;
        this.f36637b = str2;
        this.f36638c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return l.c(this.f36636a, eVar.f36636a) && l.c(this.f36637b, eVar.f36637b) && l.c(this.f36638c, eVar.f36638c);
    }

    public final int hashCode() {
        String str = this.f36636a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f36637b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f36638c;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SharedPaymentInfo(cardImageUrl=");
        sb2.append(this.f36636a);
        sb2.append(", cardDetails=");
        sb2.append(this.f36637b);
        sb2.append(", cardFooter=");
        return B.a(sb2, this.f36638c, ")");
    }
}
