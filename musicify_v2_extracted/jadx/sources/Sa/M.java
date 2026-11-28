package Sa;

import J3.C1340h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f19219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f19220c;

    public M(String str, float f10, boolean z10) {
        this.f19218a = str;
        this.f19219b = f10;
        this.f19220c = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof M)) {
            return false;
        }
        M m10 = (M) obj;
        return kotlin.jvm.internal.l.c(this.f19218a, m10.f19218a) && Float.compare(this.f19219b, m10.f19219b) == 0 && this.f19220c == m10.f19220c;
    }

    public final int hashCode() {
        String str = this.f19218a;
        return Boolean.hashCode(this.f19220c) + F9.g.b(this.f19219b, (str == null ? 0 : str.hashCode()) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PreferenceArtwork(url=");
        sb2.append(this.f19218a);
        sb2.append(", aspectRatio=");
        sb2.append(this.f19219b);
        sb2.append(", isCircular=");
        return C1340h.b(sb2, this.f19220c, ")");
    }
}
