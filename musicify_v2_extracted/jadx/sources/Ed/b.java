package Ed;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f3364a;

    public b(Integer num) {
        this.f3364a = num;
    }

    @Override // Ed.f
    public final Integer a() {
        return this.f3364a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        Integer num = this.f3364a;
        if (num == null) {
            return fVar.a() == null;
        }
        return num.equals(fVar.a());
    }

    public final int hashCode() {
        Integer num = this.f3364a;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public final String toString() {
        return "ProductData{productId=" + this.f3364a + "}";
    }
}
