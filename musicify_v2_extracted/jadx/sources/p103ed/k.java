package p103ed;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Class<?> f57239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Class<?> f57240b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Class<?> f57241c;

    public k() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k.class != obj.getClass()) {
            return false;
        }
        k kVar = (k) obj;
        return this.f57239a.equals(kVar.f57239a) && this.f57240b.equals(kVar.f57240b) && l.b(this.f57241c, kVar.f57241c);
    }

    public final int hashCode() {
        int iHashCode = (this.f57240b.hashCode() + (this.f57239a.hashCode() * 31)) * 31;
        Class<?> cls = this.f57241c;
        return iHashCode + (cls != null ? cls.hashCode() : 0);
    }

    public final String toString() {
        return "MultiClassKey{first=" + this.f57239a + ", second=" + this.f57240b + '}';
    }

    public k(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        this.f57239a = cls;
        this.f57240b = cls2;
        this.f57241c = cls3;
    }
}
