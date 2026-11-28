package Gd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class h extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f5366a;

    public h(Integer num) {
        this.f5366a = num;
    }

    @Override // Gd.r
    public final Integer a() {
        return this.f5366a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        Integer num = this.f5366a;
        if (num == null) {
            return rVar.a() == null;
        }
        return num.equals(rVar.a());
    }

    public final int hashCode() {
        Integer num = this.f5366a;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public final String toString() {
        return "ExternalPRequestContext{originAssociatedProductId=" + this.f5366a + "}";
    }
}
