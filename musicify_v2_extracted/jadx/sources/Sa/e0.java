package Sa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f19285c;

    public e0(String str, String str2, String str3) {
        this.f19283a = str;
        this.f19284b = str2;
        this.f19285c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return kotlin.jvm.internal.l.c(this.f19283a, e0Var.f19283a) && kotlin.jvm.internal.l.c(this.f19284b, e0Var.f19284b) && kotlin.jvm.internal.l.c(this.f19285c, e0Var.f19285c);
    }

    public final int hashCode() {
        String str = this.f19283a;
        int iA = J3.C.a((str == null ? 0 : str.hashCode()) * 31, 31, this.f19284b);
        String str2 = this.f19285c;
        return iA + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SubscriptionListItem(subscriptionId=");
        sb2.append(this.f19283a);
        sb2.append(", title=");
        sb2.append(this.f19284b);
        sb2.append(", subtitle=");
        return J3.B.a(sb2, this.f19285c, ")");
    }
}
