package Ad;

import java.io.Serializable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Comparable<b>, Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Class<?> f424b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f423a = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f425c = 0;

    @Override // java.lang.Comparable
    public final int compareTo(b bVar) {
        return this.f423a.compareTo(bVar.f423a);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj != null && obj.getClass() == b.class && ((b) obj).f424b == this.f424b;
    }

    public final int hashCode() {
        return this.f425c;
    }

    public final String toString() {
        return this.f423a;
    }
}
