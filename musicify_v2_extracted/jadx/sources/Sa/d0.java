package Sa;

import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f19275c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f19276d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f19277e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f19278f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f19279g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f19280h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f19281i;

    public d0(String str, String str2, String str3, String str4, String str5, String str6, List<O> list, String str7, String str8) {
        this.f19273a = str;
        this.f19274b = str2;
        this.f19275c = str3;
        this.f19276d = str4;
        this.f19277e = str5;
        this.f19278f = str6;
        this.f19279g = list;
        this.f19280h = str7;
        this.f19281i = str8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return kotlin.jvm.internal.l.c(this.f19273a, d0Var.f19273a) && kotlin.jvm.internal.l.c(this.f19274b, d0Var.f19274b) && kotlin.jvm.internal.l.c(this.f19275c, d0Var.f19275c) && kotlin.jvm.internal.l.c(this.f19276d, d0Var.f19276d) && kotlin.jvm.internal.l.c(this.f19277e, d0Var.f19277e) && kotlin.jvm.internal.l.c(this.f19278f, d0Var.f19278f) && this.f19279g.equals(d0Var.f19279g) && kotlin.jvm.internal.l.c(this.f19280h, d0Var.f19280h) && kotlin.jvm.internal.l.c(this.f19281i, d0Var.f19281i);
    }

    public final int hashCode() {
        String str = this.f19273a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f19274b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f19275c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f19276d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f19277e;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f19278f;
        int iHashCode6 = (this.f19279g.hashCode() + ((iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31)) * 31;
        String str7 = this.f19280h;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f19281i;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SubscriptionDetailUIData(primaryText=");
        sb2.append(this.f19273a);
        sb2.append(", secondaryText=");
        sb2.append(this.f19274b);
        sb2.append(", descriptionText=");
        sb2.append(this.f19275c);
        sb2.append(", tertiaryText=");
        sb2.append(this.f19276d);
        sb2.append(", explanationText=");
        sb2.append(this.f19277e);
        sb2.append(", renewalTitle=");
        sb2.append(this.f19278f);
        sb2.append(", renewalOptionUIItems=");
        sb2.append(this.f19279g);
        sb2.append(", cancelButtonTitle=");
        sb2.append(this.f19280h);
        sb2.append(", cancelDescriptionHtml=");
        return J3.B.a(sb2, this.f19281i, ")");
    }
}
