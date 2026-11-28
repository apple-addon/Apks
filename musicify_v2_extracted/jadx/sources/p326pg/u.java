package p326pg;

import java.lang.annotation.Annotation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<? extends Annotation> f68603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class<T> f68604b;

    /* JADX INFO: compiled from: MusicApp */
    public @interface a {
    }

    public u(Class<? extends Annotation> cls, Class<T> cls2) {
        this.f68603a = cls;
        this.f68604b = cls2;
    }

    public static <T> u<T> a(Class<T> cls) {
        return new u<>(a.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || u.class != obj.getClass()) {
            return false;
        }
        u uVar = (u) obj;
        if (this.f68604b.equals(uVar.f68604b)) {
            return this.f68603a.equals(uVar.f68603a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f68603a.hashCode() + (this.f68604b.hashCode() * 31);
    }

    public final String toString() {
        Class<T> cls = this.f68604b;
        Class<? extends Annotation> cls2 = this.f68603a;
        if (cls2 == a.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}
