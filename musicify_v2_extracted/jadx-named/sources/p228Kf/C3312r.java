package p228Kf;

/* JADX INFO: renamed from: Kf.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3312r extends AbstractC3296b {

    /* JADX INFO: renamed from: a */
    public final Integer f11128a;

    @Override // p228Kf.AbstractC3296b
    /* JADX INFO: renamed from: a */
    public final Integer mo5175a() {
        return this.f11128a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC3296b)) {
            return false;
        }
        AbstractC3296b abstractC3296b = (AbstractC3296b) obj;
        Integer num = this.f11128a;
        if (num == null) {
            return abstractC3296b.mo5175a() == null;
        }
        return num.equals(abstractC3296b.mo5175a());
    }

    public final int hashCode() {
        Integer num = this.f11128a;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public final String toString() {
        return "AgeSignalsAccessResult{ageSignalsStatus=" + this.f11128a + "}";
    }
}
