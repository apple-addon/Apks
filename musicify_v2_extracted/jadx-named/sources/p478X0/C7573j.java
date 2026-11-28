package p478X0;

import p118F9.C1361g;
import p170I.C2084W;

/* JADX INFO: renamed from: X0.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7573j extends AbstractC7569f {

    /* JADX INFO: renamed from: a */
    public final float f25726a;

    /* JADX INFO: renamed from: b */
    public final float f25727b;

    /* JADX INFO: renamed from: c */
    public final int f25728c;

    /* JADX INFO: renamed from: d */
    public final int f25729d;

    public C7573j(int i10, int i11, float f10, float f11, int i12) {
        f11 = (i12 & 2) != 0 ? 4.0f : f11;
        i10 = (i12 & 4) != 0 ? 0 : i10;
        i11 = (i12 & 8) != 0 ? 0 : i11;
        this.f25726a = f10;
        this.f25727b = f11;
        this.f25728c = i10;
        this.f25729d = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7573j)) {
            return false;
        }
        C7573j c7573j = (C7573j) obj;
        return this.f25726a == c7573j.f25726a && this.f25727b == c7573j.f25727b && this.f25728c == c7573j.f25728c && this.f25729d == c7573j.f25729d;
    }

    public final int hashCode() {
        return C2084W.m3470a(this.f25729d, C2084W.m3470a(this.f25728c, C1361g.m2290b(this.f25727b, Float.hashCode(this.f25726a) * 31, 31), 31), 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("Stroke(width=");
        sb2.append(this.f25726a);
        sb2.append(", miter=");
        sb2.append(this.f25727b);
        sb2.append(", cap=");
        String str2 = "Unknown";
        int i10 = this.f25728c;
        if (i10 == 0) {
            str = "Butt";
        } else if (i10 == 1) {
            str = "Round";
        } else {
            str = i10 == 2 ? "Square" : "Unknown";
        }
        sb2.append((Object) str);
        sb2.append(", join=");
        int i11 = this.f25729d;
        if (i11 == 0) {
            str2 = "Miter";
        } else if (i11 == 1) {
            str2 = "Round";
        } else if (i11 == 2) {
            str2 = "Bevel";
        }
        sb2.append((Object) str2);
        sb2.append(", pathEffect=null)");
        return sb2.toString();
    }
}
