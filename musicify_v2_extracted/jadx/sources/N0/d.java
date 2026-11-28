package N0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f12646b;

    public d(int i10, D0.n nVar, Integer num) {
        this.f12645a = i10;
        this.f12646b = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f12645a == dVar.f12645a && kotlin.jvm.internal.l.c(null, null) && kotlin.jvm.internal.l.c(this.f12646b, dVar.f12646b);
    }

    public final int hashCode() {
        int iHashCode = ((Integer.hashCode(this.f12645a) * 31) + 0) * 31;
        Integer num = this.f12646b;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "ComposeStackTraceFrame(groupKey=" + this.f12645a + ", sourceInfo=" + ((Object) null) + ", groupOffset=" + this.f12646b + ')';
    }
}
