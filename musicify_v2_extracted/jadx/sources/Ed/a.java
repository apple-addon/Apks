package Ed;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a<T> extends d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f3360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f3361b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f3362c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f3363d;

    /* JADX WARN: Multi-variable type inference failed */
    public a(Integer num, Object obj, e eVar, b bVar) {
        this.f3360a = num;
        if (obj == 0) {
            throw new NullPointerException("Null payload");
        }
        this.f3361b = obj;
        if (eVar == null) {
            throw new NullPointerException("Null priority");
        }
        this.f3362c = eVar;
        this.f3363d = bVar;
    }

    @Override // Ed.d
    public final Integer a() {
        return this.f3360a;
    }

    @Override // Ed.d
    public final T b() {
        return this.f3361b;
    }

    @Override // Ed.d
    public final e c() {
        return this.f3362c;
    }

    @Override // Ed.d
    public final f d() {
        return this.f3363d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        Integer num = this.f3360a;
        if (num == null) {
            if (dVar.a() != null) {
                return false;
            }
        } else if (!num.equals(dVar.a())) {
            return false;
        }
        if (!this.f3361b.equals(dVar.b()) || !this.f3362c.equals(dVar.c())) {
            return false;
        }
        b bVar = this.f3363d;
        if (bVar == null) {
            return dVar.d() == null;
        }
        return bVar.equals(dVar.d());
    }

    public final int hashCode() {
        Integer num = this.f3360a;
        int iHashCode = ((((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.f3361b.hashCode()) * 1000003) ^ this.f3362c.hashCode()) * 1000003;
        b bVar = this.f3363d;
        return (iHashCode ^ (bVar != null ? bVar.hashCode() : 0)) * 1000003;
    }

    public final String toString() {
        return "Event{code=" + this.f3360a + ", payload=" + this.f3361b + ", priority=" + this.f3362c + ", productData=" + this.f3363d + ", eventContext=null}";
    }
}
