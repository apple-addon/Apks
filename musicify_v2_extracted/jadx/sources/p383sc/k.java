package p383sc;

import F9.j;
import G8.m;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f75617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f75618c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f75619d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f75620e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f75621f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f75622g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f75623h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f75624i;

    public k(String str, String str2, String str3, String str4, Integer num, Integer num2, boolean z10, boolean z11, int i10) {
        this.f75616a = str;
        this.f75617b = str2;
        this.f75618c = str3;
        this.f75619d = str4;
        this.f75620e = num;
        this.f75621f = num2;
        this.f75622g = z10;
        this.f75623h = z11;
        this.f75624i = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return l.c(this.f75616a, kVar.f75616a) && l.c(this.f75617b, kVar.f75617b) && l.c(this.f75618c, kVar.f75618c) && l.c(this.f75619d, kVar.f75619d) && l.c(this.f75620e, kVar.f75620e) && l.c(this.f75621f, kVar.f75621f) && this.f75622g == kVar.f75622g && this.f75623h == kVar.f75623h && this.f75624i == kVar.f75624i;
    }

    public final int hashCode() {
        String str = this.f75616a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f75617b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f75618c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f75619d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.f75620e;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f75621f;
        return Integer.hashCode(this.f75624i) + j.b(j.b((iHashCode5 + (num2 != null ? num2.hashCode() : 0)) * 31, 31, this.f75622g), 31, this.f75623h);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PreviewItem(title=");
        sb2.append(this.f75616a);
        sb2.append(", subtitle=");
        sb2.append(this.f75617b);
        sb2.append(", caption=");
        sb2.append(this.f75618c);
        sb2.append(", artworkUrl=");
        sb2.append(this.f75619d);
        sb2.append(", position=");
        sb2.append(this.f75620e);
        sb2.append(", actionIconRes=");
        sb2.append(this.f75621f);
        sb2.append(", isExplicit=");
        sb2.append(this.f75622g);
        sb2.append(", circleCropArtwork=");
        sb2.append(this.f75623h);
        sb2.append(", placeholderRes=");
        return m.b(this.f75624i, ")", sb2);
    }
}
