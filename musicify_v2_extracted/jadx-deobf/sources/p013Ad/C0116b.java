package p013Ad;

import java.io.Serializable;

/* JADX INFO: renamed from: Ad.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0116b implements Comparable<C0116b>, Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: b */
    public Class<?> f389b = null;

    /* JADX INFO: renamed from: a */
    public String f388a = null;

    /* JADX INFO: renamed from: c */
    public int f390c = 0;

    @Override // java.lang.Comparable
    public final int compareTo(C0116b c0116b) {
        return this.f388a.compareTo(c0116b.f388a);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj != null && obj.getClass() == C0116b.class && ((C0116b) obj).f389b == this.f389b;
    }

    public final int hashCode() {
        return this.f390c;
    }

    public final String toString() {
        return this.f388a;
    }
}
