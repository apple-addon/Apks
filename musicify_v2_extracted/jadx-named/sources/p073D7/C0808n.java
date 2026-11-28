package p073D7;

import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p170I.C2084W;
import p195J3.C2448C;
import p195J3.C2501h;

/* JADX INFO: renamed from: D7.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C0808n {

    /* JADX INFO: renamed from: a */
    public final String f2713a;

    /* JADX INFO: renamed from: b */
    public final Long f2714b;

    /* JADX INFO: renamed from: c */
    public final String f2715c;

    /* JADX INFO: renamed from: d */
    public final String f2716d;

    /* JADX INFO: renamed from: e */
    public final int f2717e;

    /* JADX INFO: renamed from: f */
    public final Long f2718f;

    /* JADX INFO: renamed from: g */
    public final boolean f2719g;

    /* JADX INFO: renamed from: h */
    public final boolean f2720h;

    /* JADX INFO: renamed from: i */
    public final boolean f2721i;

    /* JADX INFO: renamed from: j */
    public final boolean f2722j;

    public C0808n(String str, Long l, String str2, String str3, int i10, Long l10, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f2713a = str;
        this.f2714b = l;
        this.f2715c = str2;
        this.f2716d = str3;
        this.f2717e = i10;
        this.f2718f = l10;
        this.f2719g = z10;
        this.f2720h = z11;
        this.f2721i = z12;
        this.f2722j = z13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0808n)) {
            return false;
        }
        C0808n c0808n = (C0808n) obj;
        return this.f2713a.equals(c0808n.f2713a) && C19981l.m26521c(this.f2714b, c0808n.f2714b) && this.f2715c.equals(c0808n.f2715c) && C19981l.m26521c(this.f2716d, c0808n.f2716d) && this.f2717e == c0808n.f2717e && C19981l.m26521c(this.f2718f, c0808n.f2718f) && this.f2719g == c0808n.f2719g && this.f2720h == c0808n.f2720h && this.f2721i == c0808n.f2721i && this.f2722j == c0808n.f2722j;
    }

    public final int hashCode() {
        int iHashCode = this.f2713a.hashCode() * 31;
        Long l = this.f2714b;
        int iM3853a = C2448C.m3853a((iHashCode + (l == null ? 0 : l.hashCode())) * 31, 31, this.f2715c);
        String str = this.f2716d;
        int iM3470a = C2084W.m3470a(this.f2717e, (iM3853a + (str == null ? 0 : str.hashCode())) * 31, 31);
        Long l10 = this.f2718f;
        return C1364j.m2296b(C1364j.m2296b(C1364j.m2296b(C1364j.m2296b((iM3470a + (l10 != null ? l10.hashCode() : 0)) * 31, 31, this.f2719g), 31, this.f2720h), 31, this.f2721i), 31, this.f2722j);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TrackIdentity(id=");
        sb2.append(this.f2713a);
        sb2.append(", persistentId=");
        sb2.append(this.f2714b);
        sb2.append(", title=");
        sb2.append(this.f2715c);
        sb2.append(", subtitle=");
        sb2.append(this.f2716d);
        sb2.append(", contentType=");
        sb2.append(this.f2717e);
        sb2.append(", durationMs=");
        sb2.append(this.f2718f);
        sb2.append(", isMusicVideo=");
        sb2.append(this.f2719g);
        sb2.append(", isExplicit=");
        sb2.append(this.f2720h);
        sb2.append(", isPopular=");
        sb2.append(this.f2721i);
        sb2.append(", isClassical=");
        return C2501h.m3991b(sb2, this.f2722j, ", albumTitle=null)");
    }
}
