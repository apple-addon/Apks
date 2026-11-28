package p440vd;

import J3.B;
import J3.I;
import java.io.Serializable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<?> f77660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f77661b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f77662c;

    public a(Class<?> cls, String str) {
        this.f77660a = cls;
        this.f77661b = cls.getName().hashCode();
        this.f77662c = (str == null || str.length() == 0) ? null : str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass() == a.class) {
            return this.f77660a == ((a) obj).f77660a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f77661b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("[NamedType, class ");
        I.b(this.f77660a, sb2, ", name: ");
        return B.a(sb2, this.f77662c == null ? "null" : B.a(new StringBuilder("'"), this.f77662c, "'"), "]");
    }
}
