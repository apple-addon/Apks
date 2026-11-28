package p674hd;

import java.io.Serializable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: renamed from: hd.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.ANNOTATION_TYPE, ElementType.METHOD, ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface InterfaceC18932b {

    /* JADX INFO: renamed from: hd.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements Serializable {

        /* JADX INFO: renamed from: c */
        public static final a f60754c = new a(null, null);
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a */
        public final Object f60755a;

        /* JADX INFO: renamed from: b */
        public final Boolean f60756b;

        public a(Boolean bool, Object obj) {
            this.f60755a = obj;
            this.f60756b = bool;
        }

        public final boolean equals(Object obj) {
            boolean zEquals;
            if (obj == this) {
                return true;
            }
            if (obj != null && obj.getClass() == a.class) {
                a aVar = (a) obj;
                Boolean bool = this.f60756b;
                Boolean bool2 = aVar.f60756b;
                if (bool == null) {
                    zEquals = bool2 == null;
                } else {
                    zEquals = bool.equals(bool2);
                }
                if (zEquals) {
                    Object obj2 = aVar.f60755a;
                    Object obj3 = this.f60755a;
                    if (obj3 == null) {
                        return obj2 == null;
                    }
                    return obj3.equals(obj2);
                }
            }
            return false;
        }

        public final int hashCode() {
            Object obj = this.f60755a;
            int iHashCode = obj != null ? 1 + obj.hashCode() : 1;
            Boolean bool = this.f60756b;
            return bool != null ? bool.hashCode() + iHashCode : iHashCode;
        }

        public final String toString() {
            return String.format("JacksonInject.Value(id=%s,useInput=%s)", this.f60755a, this.f60756b);
        }
    }

    EnumC18928J useInput() default EnumC18928J.DEFAULT;

    String value() default "";
}
