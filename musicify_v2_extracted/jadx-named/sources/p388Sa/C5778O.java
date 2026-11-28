package p388Sa;

import kotlin.jvm.internal.C19981l;
import p195J3.C2448C;
import p195J3.C2501h;

/* JADX INFO: renamed from: Sa.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5778O {

    /* JADX INFO: renamed from: a */
    public final String f19470a;

    /* JADX INFO: renamed from: b */
    public final String f19471b;

    /* JADX INFO: renamed from: c */
    public final String f19472c;

    /* JADX INFO: renamed from: d */
    public final Integer f19473d;

    /* JADX INFO: renamed from: e */
    public final String f19474e;

    /* JADX INFO: renamed from: f */
    public final boolean f19475f;

    public C5778O(String str, String str2, String str3, Integer num, String str4, boolean z10) {
        this.f19470a = str;
        this.f19471b = str2;
        this.f19472c = str3;
        this.f19473d = num;
        this.f19474e = str4;
        this.f19475f = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5778O)) {
            return false;
        }
        C5778O c5778o = (C5778O) obj;
        return C19981l.m26521c(this.f19470a, c5778o.f19470a) && this.f19471b.equals(c5778o.f19471b) && C19981l.m26521c(this.f19472c, c5778o.f19472c) && C19981l.m26521c(this.f19473d, c5778o.f19473d) && C19981l.m26521c(this.f19474e, c5778o.f19474e) && this.f19475f == c5778o.f19475f;
    }

    public final int hashCode() {
        String str = this.f19470a;
        int iM3853a = C2448C.m3853a((str == null ? 0 : str.hashCode()) * 31, 31, this.f19471b);
        String str2 = this.f19472c;
        int iHashCode = (iM3853a + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.f19473d;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.f19474e;
        return Boolean.hashCode(this.f19475f) + ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RenewalOptionUIData(id=");
        sb2.append(this.f19470a);
        sb2.append(", title=");
        sb2.append(this.f19471b);
        sb2.append(", description=");
        sb2.append(this.f19472c);
        sb2.append(", descriptionColorRes=");
        sb2.append(this.f19473d);
        sb2.append(", trailingText=");
        sb2.append(this.f19474e);
        sb2.append(", isSelected=");
        return C2501h.m3991b(sb2, this.f19475f, ")");
    }
}
