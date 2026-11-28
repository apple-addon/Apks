package p674hd;

import java.io.Serializable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: renamed from: hd.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.ANNOTATION_TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface InterfaceC18954x {

    /* JADX INFO: renamed from: hd.x$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements Serializable {

        /* JADX INFO: renamed from: c */
        public static final a f60781c;
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a */
        public final EnumC18924F f60782a;

        /* JADX INFO: renamed from: b */
        public final EnumC18924F f60783b;

        static {
            EnumC18924F enumC18924F = EnumC18924F.DEFAULT;
            f60781c = new a(enumC18924F, enumC18924F);
        }

        public a(EnumC18924F enumC18924F, EnumC18924F enumC18924F2) {
            this.f60782a = enumC18924F;
            this.f60783b = enumC18924F2;
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj != null && obj.getClass() == a.class) {
                a aVar = (a) obj;
                if (aVar.f60782a == this.f60782a && aVar.f60783b == this.f60783b) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return this.f60782a.ordinal() + (this.f60783b.ordinal() << 2);
        }

        public Object readResolve() {
            EnumC18924F enumC18924F = EnumC18924F.DEFAULT;
            return (this.f60782a == enumC18924F && this.f60783b == enumC18924F) ? f60781c : this;
        }

        public final String toString() {
            return "JsonSetter.Value(valueNulls=" + this.f60782a + ",contentNulls=" + this.f60783b + ")";
        }
    }

    EnumC18924F contentNulls() default EnumC18924F.DEFAULT;

    EnumC18924F nulls() default EnumC18924F.DEFAULT;

    String value() default "";
}
