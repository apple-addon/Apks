package D7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2679b;

    public b(String str, int i10) {
        this.f2678a = str;
        this.f2679b = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return kotlin.jvm.internal.l.c(this.f2678a, bVar.f2678a) && this.f2679b == bVar.f2679b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f2679b) + (this.f2678a.hashCode() * 31);
    }

    public final String toString() {
        return "WorkRun(name=" + this.f2678a + ", ordinal=" + this.f2679b + ")";
    }
}
