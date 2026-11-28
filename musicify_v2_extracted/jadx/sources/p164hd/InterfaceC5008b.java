package p164hd;

import java.io.Serializable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: renamed from: hd.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.ANNOTATION_TYPE, ElementType.METHOD, ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface InterfaceC5008b {

    /* JADX INFO: renamed from: hd.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements Serializable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f59194c = new a(null, null);
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f59195a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Boolean f59196b;

        public a(Boolean bool, Object obj) {
            this.f59195a = obj;
            this.f59196b = bool;
        }

        public final boolean equals(Object obj) {
            boolean zEquals;
            if (obj == this) {
                return true;
            }
            if (obj != null && obj.getClass() == a.class) {
                a aVar = (a) obj;
                Boolean bool = this.f59196b;
                Boolean bool2 = aVar.f59196b;
                if (bool == null) {
                    zEquals = bool2 == null;
                } else {
                    zEquals = bool.equals(bool2);
                }
                if (zEquals) {
                    Object obj2 = aVar.f59195a;
                    Object obj3 = this.f59195a;
                    if (obj3 == null) {
                        return obj2 == null;
                    }
                    return obj3.equals(obj2);
                }
            }
            return false;
        }

        public final int hashCode() {
            Object obj = this.f59195a;
            int iHashCode = obj != null ? 1 + obj.hashCode() : 1;
            Boolean bool = this.f59196b;
            return bool != null ? bool.hashCode() + iHashCode : iHashCode;
        }

        public final String toString() {
            return String.format("JacksonInject.Value(id=%s,useInput=%s)", this.f59195a, this.f59196b);
        }
    }

    J useInput() default J.DEFAULT;

    String value() default "";
}
