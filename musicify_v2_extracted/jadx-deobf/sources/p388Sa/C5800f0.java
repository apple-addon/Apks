package p388Sa;

import kotlin.jvm.internal.C19981l;
import p195J3.C2446B;

/* JADX INFO: renamed from: Sa.f0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5800f0 {

    /* JADX INFO: renamed from: a */
    public final boolean f19534a;

    /* JADX INFO: renamed from: b */
    public final String f19535b;

    /* JADX INFO: renamed from: c */
    public final String f19536c;

    /* JADX WARN: Illegal instructions before constructor call */
    public C5800f0() {
        int i10 = 7;
        this(i10, (String) null, false);
    }

    /* JADX INFO: renamed from: a */
    public static C5800f0 m8309a(C5800f0 c5800f0, String str, String str2, int i10) {
        boolean z10 = c5800f0.f19534a;
        if ((i10 & 2) != 0) {
            str = c5800f0.f19535b;
        }
        if ((i10 & 4) != 0) {
            str2 = c5800f0.f19536c;
        }
        c5800f0.getClass();
        return new C5800f0(str, str2, z10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5800f0)) {
            return false;
        }
        C5800f0 c5800f0 = (C5800f0) obj;
        return this.f19534a == c5800f0.f19534a && C19981l.m26521c(this.f19535b, c5800f0.f19535b) && C19981l.m26521c(this.f19536c, c5800f0.f19536c);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f19534a) * 31;
        String str = this.f19535b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f19536c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SubscriptionOfferState(hideOrganicOffers=");
        sb2.append(this.f19534a);
        sb2.append(", purchaseTitle=");
        sb2.append(this.f19535b);
        sb2.append(", upgradeSummary=");
        return C2446B.m3847a(sb2, this.f19536c, ")");
    }

    public /* synthetic */ C5800f0(int i10, String str, boolean z10) {
        this((i10 & 2) != 0 ? null : str, (String) null, (i10 & 1) != 0 ? true : z10);
    }

    public C5800f0(String str, String str2, boolean z10) {
        this.f19534a = z10;
        this.f19535b = str;
        this.f19536c = str2;
    }
}
