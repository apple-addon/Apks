package p388Sa;

import java.util.List;
import kotlin.jvm.internal.C19981l;
import p195J3.C2446B;

/* JADX INFO: renamed from: Sa.d0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5796d0 {

    /* JADX INFO: renamed from: a */
    public final String f19520a;

    /* JADX INFO: renamed from: b */
    public final String f19521b;

    /* JADX INFO: renamed from: c */
    public final String f19522c;

    /* JADX INFO: renamed from: d */
    public final String f19523d;

    /* JADX INFO: renamed from: e */
    public final String f19524e;

    /* JADX INFO: renamed from: f */
    public final String f19525f;

    /* JADX INFO: renamed from: g */
    public final Object f19526g;

    /* JADX INFO: renamed from: h */
    public final String f19527h;

    /* JADX INFO: renamed from: i */
    public final String f19528i;

    public C5796d0(String str, String str2, String str3, String str4, String str5, String str6, List<C5778O> list, String str7, String str8) {
        this.f19520a = str;
        this.f19521b = str2;
        this.f19522c = str3;
        this.f19523d = str4;
        this.f19524e = str5;
        this.f19525f = str6;
        this.f19526g = list;
        this.f19527h = str7;
        this.f19528i = str8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5796d0)) {
            return false;
        }
        C5796d0 c5796d0 = (C5796d0) obj;
        return C19981l.m26521c(this.f19520a, c5796d0.f19520a) && C19981l.m26521c(this.f19521b, c5796d0.f19521b) && C19981l.m26521c(this.f19522c, c5796d0.f19522c) && C19981l.m26521c(this.f19523d, c5796d0.f19523d) && C19981l.m26521c(this.f19524e, c5796d0.f19524e) && C19981l.m26521c(this.f19525f, c5796d0.f19525f) && this.f19526g.equals(c5796d0.f19526g) && C19981l.m26521c(this.f19527h, c5796d0.f19527h) && C19981l.m26521c(this.f19528i, c5796d0.f19528i);
    }

    public final int hashCode() {
        String str = this.f19520a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f19521b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f19522c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f19523d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f19524e;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f19525f;
        int iHashCode6 = (this.f19526g.hashCode() + ((iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31)) * 31;
        String str7 = this.f19527h;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f19528i;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SubscriptionDetailUIData(primaryText=");
        sb2.append(this.f19520a);
        sb2.append(", secondaryText=");
        sb2.append(this.f19521b);
        sb2.append(", descriptionText=");
        sb2.append(this.f19522c);
        sb2.append(", tertiaryText=");
        sb2.append(this.f19523d);
        sb2.append(", explanationText=");
        sb2.append(this.f19524e);
        sb2.append(", renewalTitle=");
        sb2.append(this.f19525f);
        sb2.append(", renewalOptionUIItems=");
        sb2.append(this.f19526g);
        sb2.append(", cancelButtonTitle=");
        sb2.append(this.f19527h);
        sb2.append(", cancelDescriptionHtml=");
        return C2446B.m3847a(sb2, this.f19528i, ")");
    }
}
