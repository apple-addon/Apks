package sc;

import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p138G8.C1592m;

/* JADX INFO: renamed from: sc.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23170k {

    /* JADX INFO: renamed from: a */
    public final String f77350a;

    /* JADX INFO: renamed from: b */
    public final String f77351b;

    /* JADX INFO: renamed from: c */
    public final String f77352c;

    /* JADX INFO: renamed from: d */
    public final String f77353d;

    /* JADX INFO: renamed from: e */
    public final Integer f77354e;

    /* JADX INFO: renamed from: f */
    public final Integer f77355f;

    /* JADX INFO: renamed from: g */
    public final boolean f77356g;

    /* JADX INFO: renamed from: h */
    public final boolean f77357h;

    /* JADX INFO: renamed from: i */
    public final int f77358i;

    public C23170k(String str, String str2, String str3, String str4, Integer num, Integer num2, boolean z10, boolean z11, int i10) {
        this.f77350a = str;
        this.f77351b = str2;
        this.f77352c = str3;
        this.f77353d = str4;
        this.f77354e = num;
        this.f77355f = num2;
        this.f77356g = z10;
        this.f77357h = z11;
        this.f77358i = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C23170k)) {
            return false;
        }
        C23170k c23170k = (C23170k) obj;
        return C19981l.m26521c(this.f77350a, c23170k.f77350a) && C19981l.m26521c(this.f77351b, c23170k.f77351b) && C19981l.m26521c(this.f77352c, c23170k.f77352c) && C19981l.m26521c(this.f77353d, c23170k.f77353d) && C19981l.m26521c(this.f77354e, c23170k.f77354e) && C19981l.m26521c(this.f77355f, c23170k.f77355f) && this.f77356g == c23170k.f77356g && this.f77357h == c23170k.f77357h && this.f77358i == c23170k.f77358i;
    }

    public final int hashCode() {
        String str = this.f77350a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f77351b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f77352c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f77353d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.f77354e;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f77355f;
        return Integer.hashCode(this.f77358i) + C1364j.m2296b(C1364j.m2296b((iHashCode5 + (num2 != null ? num2.hashCode() : 0)) * 31, 31, this.f77356g), 31, this.f77357h);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PreviewItem(title=");
        sb2.append(this.f77350a);
        sb2.append(", subtitle=");
        sb2.append(this.f77351b);
        sb2.append(", caption=");
        sb2.append(this.f77352c);
        sb2.append(", artworkUrl=");
        sb2.append(this.f77353d);
        sb2.append(", position=");
        sb2.append(this.f77354e);
        sb2.append(", actionIconRes=");
        sb2.append(this.f77355f);
        sb2.append(", isExplicit=");
        sb2.append(this.f77356g);
        sb2.append(", circleCropArtwork=");
        sb2.append(this.f77357h);
        sb2.append(", placeholderRes=");
        return C1592m.m2677b(this.f77358i, ")", sb2);
    }
}
