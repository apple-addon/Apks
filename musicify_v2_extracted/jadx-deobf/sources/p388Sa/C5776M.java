package p388Sa;

import kotlin.jvm.internal.C19981l;
import p118F9.C1361g;
import p195J3.C2501h;

/* JADX INFO: renamed from: Sa.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5776M {

    /* JADX INFO: renamed from: a */
    public final String f19465a;

    /* JADX INFO: renamed from: b */
    public final float f19466b;

    /* JADX INFO: renamed from: c */
    public final boolean f19467c;

    public C5776M(String str, float f10, boolean z10) {
        this.f19465a = str;
        this.f19466b = f10;
        this.f19467c = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5776M)) {
            return false;
        }
        C5776M c5776m = (C5776M) obj;
        return C19981l.m26521c(this.f19465a, c5776m.f19465a) && Float.compare(this.f19466b, c5776m.f19466b) == 0 && this.f19467c == c5776m.f19467c;
    }

    public final int hashCode() {
        String str = this.f19465a;
        return Boolean.hashCode(this.f19467c) + C1361g.m2290b(this.f19466b, (str == null ? 0 : str.hashCode()) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PreferenceArtwork(url=");
        sb2.append(this.f19465a);
        sb2.append(", aspectRatio=");
        sb2.append(this.f19466b);
        sb2.append(", isCircular=");
        return C2501h.m3991b(sb2, this.f19467c, ")");
    }
}
