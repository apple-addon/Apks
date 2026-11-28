package pg;

import java.lang.annotation.Annotation;

/* JADX INFO: renamed from: pg.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C21659u<T> {

    /* JADX INFO: renamed from: a */
    public final Class<? extends Annotation> f70294a;

    /* JADX INFO: renamed from: b */
    public final Class<T> f70295b;

    /* JADX INFO: renamed from: pg.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public @interface a {
    }

    public C21659u(Class<? extends Annotation> cls, Class<T> cls2) {
        this.f70294a = cls;
        this.f70295b = cls2;
    }

    /* JADX INFO: renamed from: a */
    public static <T> C21659u<T> m28317a(Class<T> cls) {
        return new C21659u<>(a.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C21659u.class != obj.getClass()) {
            return false;
        }
        C21659u c21659u = (C21659u) obj;
        if (this.f70295b.equals(c21659u.f70295b)) {
            return this.f70294a.equals(c21659u.f70294a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f70294a.hashCode() + (this.f70295b.hashCode() * 31);
    }

    public final String toString() {
        Class<T> cls = this.f70295b;
        Class<? extends Annotation> cls2 = this.f70294a;
        if (cls2 == a.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}
