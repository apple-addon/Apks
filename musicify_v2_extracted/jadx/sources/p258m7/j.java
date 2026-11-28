package p258m7;

import I.W;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f65159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f65160b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f65161c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f65162d;

    public j(float f10, boolean z10, int i10, Integer num) {
        this.f65159a = f10;
        this.f65160b = z10;
        this.f65161c = i10;
        this.f65162d = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Float.compare(this.f65159a, jVar.f65159a) == 0 && this.f65160b == jVar.f65160b && this.f65161c == jVar.f65161c && l.c(this.f65162d, jVar.f65162d);
    }

    public final int hashCode() {
        int iA = W.a(this.f65161c, F9.j.b(Float.hashCode(this.f65159a) * 31, 31, this.f65160b), 31);
        Integer num = this.f65162d;
        return iA + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "SectionStyle(topPadding=" + this.f65159a + ", shouldAddSpacer=" + this.f65160b + ", backgroundColor=" + this.f65161c + ", artworkBGColorForText=" + this.f65162d + ")";
    }
}
