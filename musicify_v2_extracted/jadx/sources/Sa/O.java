package Sa;

import J3.C1340h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f19225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f19226d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f19227e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f19228f;

    public O(String str, String str2, String str3, Integer num, String str4, boolean z10) {
        this.f19223a = str;
        this.f19224b = str2;
        this.f19225c = str3;
        this.f19226d = num;
        this.f19227e = str4;
        this.f19228f = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O)) {
            return false;
        }
        O o10 = (O) obj;
        return kotlin.jvm.internal.l.c(this.f19223a, o10.f19223a) && this.f19224b.equals(o10.f19224b) && kotlin.jvm.internal.l.c(this.f19225c, o10.f19225c) && kotlin.jvm.internal.l.c(this.f19226d, o10.f19226d) && kotlin.jvm.internal.l.c(this.f19227e, o10.f19227e) && this.f19228f == o10.f19228f;
    }

    public final int hashCode() {
        String str = this.f19223a;
        int iA = J3.C.a((str == null ? 0 : str.hashCode()) * 31, 31, this.f19224b);
        String str2 = this.f19225c;
        int iHashCode = (iA + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.f19226d;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.f19227e;
        return Boolean.hashCode(this.f19228f) + ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RenewalOptionUIData(id=");
        sb2.append(this.f19223a);
        sb2.append(", title=");
        sb2.append(this.f19224b);
        sb2.append(", description=");
        sb2.append(this.f19225c);
        sb2.append(", descriptionColorRes=");
        sb2.append(this.f19226d);
        sb2.append(", trailingText=");
        sb2.append(this.f19227e);
        sb2.append(", isSelected=");
        return C1340h.b(sb2, this.f19228f, ")");
    }
}
