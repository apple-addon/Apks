package N0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f12658b;

    public o(int i10, Integer num) {
        this.f12657a = i10;
        this.f12658b = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f12657a == oVar.f12657a && kotlin.jvm.internal.l.c(this.f12658b, oVar.f12658b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f12657a) * 31;
        Integer num = this.f12658b;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "ObjectLocation(group=" + this.f12657a + ", dataOffset=" + this.f12658b + ')';
    }
}
