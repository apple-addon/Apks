package Sa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f19287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f19289c;

    /* JADX WARN: Illegal instructions before constructor call */
    public f0() {
        int i10 = 7;
        this(i10, (String) null, false);
    }

    public static f0 a(f0 f0Var, String str, String str2, int i10) {
        boolean z10 = f0Var.f19287a;
        if ((i10 & 2) != 0) {
            str = f0Var.f19288b;
        }
        if ((i10 & 4) != 0) {
            str2 = f0Var.f19289c;
        }
        f0Var.getClass();
        return new f0(str, str2, z10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return this.f19287a == f0Var.f19287a && kotlin.jvm.internal.l.c(this.f19288b, f0Var.f19288b) && kotlin.jvm.internal.l.c(this.f19289c, f0Var.f19289c);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f19287a) * 31;
        String str = this.f19288b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f19289c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SubscriptionOfferState(hideOrganicOffers=");
        sb2.append(this.f19287a);
        sb2.append(", purchaseTitle=");
        sb2.append(this.f19288b);
        sb2.append(", upgradeSummary=");
        return J3.B.a(sb2, this.f19289c, ")");
    }

    public /* synthetic */ f0(int i10, String str, boolean z10) {
        this((i10 & 2) != 0 ? null : str, (String) null, (i10 & 1) != 0 ? true : z10);
    }

    public f0(String str, String str2, boolean z10) {
        this.f19287a = z10;
        this.f19288b = str;
        this.f19289c = str2;
    }
}
