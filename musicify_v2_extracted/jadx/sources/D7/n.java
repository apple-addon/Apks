package D7;

import I.W;
import J3.C;
import J3.C1340h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Long f2712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f2713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f2714d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2715e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Long f2716f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f2717g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f2718h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f2719i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f2720j;

    public n(String str, Long l, String str2, String str3, int i10, Long l10, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f2711a = str;
        this.f2712b = l;
        this.f2713c = str2;
        this.f2714d = str3;
        this.f2715e = i10;
        this.f2716f = l10;
        this.f2717g = z10;
        this.f2718h = z11;
        this.f2719i = z12;
        this.f2720j = z13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f2711a.equals(nVar.f2711a) && kotlin.jvm.internal.l.c(this.f2712b, nVar.f2712b) && this.f2713c.equals(nVar.f2713c) && kotlin.jvm.internal.l.c(this.f2714d, nVar.f2714d) && this.f2715e == nVar.f2715e && kotlin.jvm.internal.l.c(this.f2716f, nVar.f2716f) && this.f2717g == nVar.f2717g && this.f2718h == nVar.f2718h && this.f2719i == nVar.f2719i && this.f2720j == nVar.f2720j;
    }

    public final int hashCode() {
        int iHashCode = this.f2711a.hashCode() * 31;
        Long l = this.f2712b;
        int iA = C.a((iHashCode + (l == null ? 0 : l.hashCode())) * 31, 31, this.f2713c);
        String str = this.f2714d;
        int iA2 = W.a(this.f2715e, (iA + (str == null ? 0 : str.hashCode())) * 31, 31);
        Long l10 = this.f2716f;
        return F9.j.b(F9.j.b(F9.j.b(F9.j.b((iA2 + (l10 != null ? l10.hashCode() : 0)) * 31, 31, this.f2717g), 31, this.f2718h), 31, this.f2719i), 31, this.f2720j);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TrackIdentity(id=");
        sb2.append(this.f2711a);
        sb2.append(", persistentId=");
        sb2.append(this.f2712b);
        sb2.append(", title=");
        sb2.append(this.f2713c);
        sb2.append(", subtitle=");
        sb2.append(this.f2714d);
        sb2.append(", contentType=");
        sb2.append(this.f2715e);
        sb2.append(", durationMs=");
        sb2.append(this.f2716f);
        sb2.append(", isMusicVideo=");
        sb2.append(this.f2717g);
        sb2.append(", isExplicit=");
        sb2.append(this.f2718h);
        sb2.append(", isPopular=");
        sb2.append(this.f2719i);
        sb2.append(", isClassical=");
        return C1340h.b(sb2, this.f2720j, ", albumTitle=null)");
    }
}
