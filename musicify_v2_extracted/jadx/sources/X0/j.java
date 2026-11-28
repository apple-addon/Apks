package X0;

import I.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f25383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f25384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f25385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f25386d;

    public j(int i10, int i11, float f10, float f11, int i12) {
        f11 = (i12 & 2) != 0 ? 4.0f : f11;
        i10 = (i12 & 4) != 0 ? 0 : i10;
        i11 = (i12 & 8) != 0 ? 0 : i11;
        this.f25383a = f10;
        this.f25384b = f11;
        this.f25385c = i10;
        this.f25386d = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f25383a == jVar.f25383a && this.f25384b == jVar.f25384b && this.f25385c == jVar.f25385c && this.f25386d == jVar.f25386d;
    }

    public final int hashCode() {
        return W.a(this.f25386d, W.a(this.f25385c, F9.g.b(this.f25384b, Float.hashCode(this.f25383a) * 31, 31), 31), 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("Stroke(width=");
        sb2.append(this.f25383a);
        sb2.append(", miter=");
        sb2.append(this.f25384b);
        sb2.append(", cap=");
        String str2 = "Unknown";
        int i10 = this.f25385c;
        if (i10 == 0) {
            str = "Butt";
        } else if (i10 == 1) {
            str = "Round";
        } else {
            str = i10 == 2 ? "Square" : "Unknown";
        }
        sb2.append((Object) str);
        sb2.append(", join=");
        int i11 = this.f25386d;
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
