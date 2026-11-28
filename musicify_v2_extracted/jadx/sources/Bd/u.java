package Bd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class<?> f1285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p303od.g f1286c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f1287d;

    public u() {
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj.getClass() != u.class) {
            return false;
        }
        u uVar = (u) obj;
        if (uVar.f1287d != this.f1287d) {
            return false;
        }
        Class<?> cls = this.f1285b;
        if (cls != null) {
            return uVar.f1285b == cls;
        }
        return this.f1286c.equals(uVar.f1286c);
    }

    public final int hashCode() {
        return this.f1284a;
    }

    public final String toString() {
        boolean z10 = this.f1287d;
        Class<?> cls = this.f1285b;
        if (cls != null) {
            return "{class: " + cls.getName() + ", typed? " + z10 + "}";
        }
        return "{type: " + this.f1286c + ", typed? " + z10 + "}";
    }

    public u(Class<?> cls, boolean z10) {
        this.f1285b = cls;
        this.f1286c = null;
        this.f1287d = z10;
        this.f1284a = z10 ? cls.getName().hashCode() + 1 : cls.getName().hashCode();
    }

    public u(p303od.g gVar) {
        this.f1286c = gVar;
        this.f1285b = null;
        this.f1287d = false;
        this.f1284a = gVar.f67371c - 1;
    }
}
