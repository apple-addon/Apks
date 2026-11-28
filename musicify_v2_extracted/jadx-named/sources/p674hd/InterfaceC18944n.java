package p674hd;

import java.io.Serializable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: renamed from: hd.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.ANNOTATION_TYPE, ElementType.TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface InterfaceC18944n {

    /* JADX INFO: renamed from: hd.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements Serializable {

        /* JADX INFO: renamed from: f */
        public static final a f60770f = new a(Collections.EMPTY_SET, false, false, false, true);
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a */
        public final Set<String> f60771a;

        /* JADX INFO: renamed from: b */
        public final boolean f60772b;

        /* JADX INFO: renamed from: c */
        public final boolean f60773c;

        /* JADX INFO: renamed from: d */
        public final boolean f60774d;

        /* JADX INFO: renamed from: e */
        public final boolean f60775e;

        public a(Set<String> set, boolean z10, boolean z11, boolean z12, boolean z13) {
            if (set == null) {
                this.f60771a = Collections.EMPTY_SET;
            } else {
                this.f60771a = set;
            }
            this.f60772b = z10;
            this.f60773c = z11;
            this.f60774d = z12;
            this.f60775e = z13;
        }

        /* JADX INFO: renamed from: a */
        public static boolean m25144a(Set<String> set, boolean z10, boolean z11, boolean z12, boolean z13) {
            a aVar = f60770f;
            if (z10 == aVar.f60772b && z11 == aVar.f60773c && z12 == aVar.f60774d && z13 == aVar.f60775e) {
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
                if (this.f60772b == aVar.f60772b && this.f60775e == aVar.f60775e && this.f60773c == aVar.f60773c && this.f60774d == aVar.f60774d && this.f60771a.equals(aVar.f60771a)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return this.f60771a.size() + (this.f60772b ? 1 : -3) + (this.f60773c ? 3 : -7) + (this.f60774d ? 7 : -11) + (this.f60775e ? 11 : -13);
        }

        public Object readResolve() {
            return m25144a(this.f60771a, this.f60772b, this.f60773c, this.f60774d, this.f60775e) ? f60770f : this;
        }

        public final String toString() {
            return String.format("JsonIgnoreProperties.Value(ignored=%s,ignoreUnknown=%s,allowGetters=%s,allowSetters=%s,merge=%s)", this.f60771a, Boolean.valueOf(this.f60772b), Boolean.valueOf(this.f60773c), Boolean.valueOf(this.f60774d), Boolean.valueOf(this.f60775e));
        }
    }

    boolean allowGetters() default false;

    boolean allowSetters() default false;

    boolean ignoreUnknown() default false;

    String[] value() default {};
}
