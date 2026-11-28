package p164hd;

import java.io.Serializable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.ANNOTATION_TYPE, ElementType.TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface n {

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements Serializable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final a f59210f = new a(Collections.EMPTY_SET, false, false, false, true);
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Set<String> f59211a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f59212b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f59213c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f59214d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f59215e;

        public a(Set<String> set, boolean z10, boolean z11, boolean z12, boolean z13) {
            if (set == null) {
                this.f59211a = Collections.EMPTY_SET;
            } else {
                this.f59211a = set;
            }
            this.f59212b = z10;
            this.f59213c = z11;
            this.f59214d = z12;
            this.f59215e = z13;
        }

        public static boolean a(Set<String> set, boolean z10, boolean z11, boolean z12, boolean z13) {
            a aVar = f59210f;
            if (z10 == aVar.f59212b && z11 == aVar.f59213c && z12 == aVar.f59214d && z13 == aVar.f59215e) {
                return set == null || set.size() == 0;
            }
            return false;
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj != null && obj.getClass() == a.class) {
                a aVar = (a) obj;
                if (this.f59212b == aVar.f59212b && this.f59215e == aVar.f59215e && this.f59213c == aVar.f59213c && this.f59214d == aVar.f59214d && this.f59211a.equals(aVar.f59211a)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return this.f59211a.size() + (this.f59212b ? 1 : -3) + (this.f59213c ? 3 : -7) + (this.f59214d ? 7 : -11) + (this.f59215e ? 11 : -13);
        }

        public Object readResolve() {
            return a(this.f59211a, this.f59212b, this.f59213c, this.f59214d, this.f59215e) ? f59210f : this;
        }

        public final String toString() {
            return String.format("JsonIgnoreProperties.Value(ignored=%s,ignoreUnknown=%s,allowGetters=%s,allowSetters=%s,merge=%s)", this.f59211a, Boolean.valueOf(this.f59212b), Boolean.valueOf(this.f59213c), Boolean.valueOf(this.f59214d), Boolean.valueOf(this.f59215e));
        }
    }

    boolean allowGetters() default false;

    boolean allowSetters() default false;

    boolean ignoreUnknown() default false;

    String[] value() default {};
}
