package p164hd;

import java.io.Serializable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.ANNOTATION_TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface x {

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements Serializable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f59221c;
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final F f59222a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final F f59223b;

        static {
            F f10 = F.DEFAULT;
            f59221c = new a(f10, f10);
        }

        public a(F f10, F f11) {
            this.f59222a = f10;
            this.f59223b = f11;
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj != null && obj.getClass() == a.class) {
                a aVar = (a) obj;
                if (aVar.f59222a == this.f59222a && aVar.f59223b == this.f59223b) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return this.f59222a.ordinal() + (this.f59223b.ordinal() << 2);
        }

        public Object readResolve() {
            F f10 = F.DEFAULT;
            return (this.f59222a == f10 && this.f59223b == f10) ? f59221c : this;
        }

        public final String toString() {
            return "JsonSetter.Value(valueNulls=" + this.f59222a + ",contentNulls=" + this.f59223b + ")";
        }
    }

    F contentNulls() default F.DEFAULT;

    F nulls() default F.DEFAULT;

    String value() default "";
}
