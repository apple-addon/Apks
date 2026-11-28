package Kf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f11003a;

    @Override // Kf.b
    public final Integer a() {
        return this.f11003a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        Integer num = this.f11003a;
        if (num == null) {
            return bVar.a() == null;
        }
        return num.equals(bVar.a());
    }

    public final int hashCode() {
        Integer num = this.f11003a;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public final String toString() {
        return "AgeSignalsAccessResult{ageSignalsStatus=" + this.f11003a + "}";
    }
}
