package p674hd;

import java.io.Serializable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: renamed from: hd.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.ANNOTATION_TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface InterfaceC18939i {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: hd.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ a[] $VALUES;
        public static final a ACCEPT_CASE_INSENSITIVE_PROPERTIES;
        public static final a ACCEPT_SINGLE_VALUE_AS_ARRAY;
        public static final a ADJUST_DATES_TO_CONTEXT_TIME_ZONE;
        public static final a WRITE_DATES_WITH_ZONE_ID;
        public static final a WRITE_DATE_TIMESTAMPS_AS_NANOSECONDS;
        public static final a WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED;
        public static final a WRITE_SORTED_MAP_ENTRIES;

        static {
            a aVar = new a("ACCEPT_SINGLE_VALUE_AS_ARRAY", 0);
            ACCEPT_SINGLE_VALUE_AS_ARRAY = aVar;
            a aVar2 = new a("ACCEPT_CASE_INSENSITIVE_PROPERTIES", 1);
            ACCEPT_CASE_INSENSITIVE_PROPERTIES = aVar2;
            a aVar3 = new a("WRITE_DATE_TIMESTAMPS_AS_NANOSECONDS", 2);
            WRITE_DATE_TIMESTAMPS_AS_NANOSECONDS = aVar3;
            a aVar4 = new a("WRITE_DATES_WITH_ZONE_ID", 3);
            WRITE_DATES_WITH_ZONE_ID = aVar4;
            a aVar5 = new a("WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED", 4);
            WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED = aVar5;
            a aVar6 = new a("WRITE_SORTED_MAP_ENTRIES", 5);
            WRITE_SORTED_MAP_ENTRIES = aVar6;
            a aVar7 = new a("ADJUST_DATES_TO_CONTEXT_TIME_ZONE", 6);
            ADJUST_DATES_TO_CONTEXT_TIME_ZONE = aVar7;
            $VALUES = new a[]{aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7};
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: hd.i$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: c */
        public static final b f60759c = new b(0, 0);

        /* JADX INFO: renamed from: a */
        public final int f60760a;

        /* JADX INFO: renamed from: b */
        public final int f60761b;

        public b(int i10, int i11) {
            this.f60760a = i10;
            this.f60761b = i11;
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj == null || obj.getClass() != b.class) {
                return false;
            }
            b bVar = (b) obj;
            return bVar.f60760a == this.f60760a && bVar.f60761b == this.f60761b;
        }

        public final int hashCode() {
            return this.f60761b + this.f60760a;
        }

        public final String toString() {
            return this == f60759c ? "EMPTY" : String.format("(enabled=0x%x,disabled=0x%x)", Integer.valueOf(this.f60760a), Integer.valueOf(this.f60761b));
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: hd.i$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
        private static final /* synthetic */ c[] $VALUES;
        public static final c ANY;
        public static final c ARRAY;
        public static final c BOOLEAN;
        public static final c NATURAL;
        public static final c NUMBER;
        public static final c NUMBER_FLOAT;
        public static final c NUMBER_INT;
        public static final c OBJECT;
        public static final c SCALAR;
        public static final c STRING;

        static {
            c cVar = new c("ANY", 0);
            ANY = cVar;
            c cVar2 = new c("NATURAL", 1);
            NATURAL = cVar2;
            c cVar3 = new c("SCALAR", 2);
            SCALAR = cVar3;
            c cVar4 = new c("ARRAY", 3);
            ARRAY = cVar4;
            c cVar5 = new c("OBJECT", 4);
            OBJECT = cVar5;
            c cVar6 = new c("NUMBER", 5);
            NUMBER = cVar6;
            c cVar7 = new c("NUMBER_FLOAT", 6);
            NUMBER_FLOAT = cVar7;
            c cVar8 = new c("NUMBER_INT", 7);
            NUMBER_INT = cVar8;
            c cVar9 = new c("STRING", 8);
            STRING = cVar9;
            c cVar10 = new c("BOOLEAN", 9);
            BOOLEAN = cVar10;
            $VALUES = new c[]{cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, cVar8, cVar9, cVar10};
        }

        public c() {
            throw null;
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) $VALUES.clone();
        }

        /* JADX INFO: renamed from: a */
        public final boolean m25139a() {
            return this == NUMBER || this == NUMBER_INT || this == NUMBER_FLOAT;
        }
    }

    /* JADX INFO: renamed from: hd.i$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d implements Serializable {

        /* JADX INFO: renamed from: h */
        public static final d f60762h = new d();
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a */
        public final String f60763a;

        /* JADX INFO: renamed from: b */
        public final c f60764b;

        /* JADX INFO: renamed from: c */
        public final Locale f60765c;

        /* JADX INFO: renamed from: d */
        public final String f60766d;

        /* JADX INFO: renamed from: e */
        public final Boolean f60767e;

        /* JADX INFO: renamed from: f */
        public final b f60768f;

        /* JADX INFO: renamed from: g */
        public transient TimeZone f60769g;

        public d() {
            this("", c.ANY, "", "", b.f60759c, null);
        }

        /* JADX INFO: renamed from: a */
        public static boolean m25140a(Serializable serializable, Object obj) {
            if (obj == null) {
                return serializable == null;
            }
            if (serializable == null) {
                return false;
            }
            return obj.equals(serializable);
        }

        /* JADX INFO: renamed from: b */
        public final Boolean m25141b(a aVar) {
            b bVar = this.f60768f;
            bVar.getClass();
            int iOrdinal = 1 << aVar.ordinal();
            if ((bVar.f60761b & iOrdinal) != 0) {
                return Boolean.FALSE;
            }
            if ((bVar.f60760a & iOrdinal) != 0) {
                return Boolean.TRUE;
            }
            return null;
        }

        /* JADX INFO: renamed from: c */
        public final boolean m25142c() {
            if (this.f60769g != null) {
                return true;
            }
            String str = this.f60766d;
            return (str == null || str.isEmpty()) ? false : true;
        }

        /* JADX WARN: Code duplicated, block: B:38:0x0054 A[PHI: r1
          0x0054: PHI (r1v3 hd.i$b) = (r1v2 hd.i$b), (r1v4 hd.i$b), (r1v2 hd.i$b), (r1v2 hd.i$b) binds: [B:25:0x0035, B:39:0x0056, B:37:0x0052, B:29:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX INFO: renamed from: d */
        public final d m25143d(d dVar) {
            d dVar2;
            TimeZone timeZone;
            if (dVar == null || dVar == (dVar2 = f60762h) || dVar == this) {
                return this;
            }
            if (this == dVar2) {
                return dVar;
            }
            String str = dVar.f60763a;
            if (str == null || str.isEmpty()) {
                str = this.f60763a;
            }
            String str2 = str;
            c cVar = c.ANY;
            c cVar2 = dVar.f60764b;
            if (cVar2 == cVar) {
                cVar2 = this.f60764b;
            }
            c cVar3 = cVar2;
            Locale locale = dVar.f60765c;
            if (locale == null) {
                locale = this.f60765c;
            }
            Locale locale2 = locale;
            b bVar = dVar.f60768f;
            b bVar2 = this.f60768f;
            if (bVar2 != null) {
                if (bVar == null) {
                    bVar = bVar2;
                } else {
                    int i10 = bVar.f60761b;
                    int i11 = bVar.f60760a;
                    if (i10 == 0 && i11 == 0) {
                        bVar = bVar2;
                    } else {
                        int i12 = bVar2.f60761b;
                        int i13 = bVar2.f60760a;
                        if (i13 != 0 || i12 != 0) {
                            int i14 = ((~i10) & i13) | i11;
                            int i15 = i10 | ((~i11) & i12);
                            if (i14 != i13 || i15 != i12) {
                                bVar2 = new b(i14, i15);
                            }
                            bVar = bVar2;
                        }
                    }
                }
            }
            b bVar3 = bVar;
            Boolean bool = dVar.f60767e;
            if (bool == null) {
                bool = this.f60767e;
            }
            Boolean bool2 = bool;
            String str3 = dVar.f60766d;
            if (str3 == null || str3.isEmpty()) {
                TimeZone timeZone2 = this.f60769g;
                str3 = this.f60766d;
                timeZone = timeZone2;
            } else {
                timeZone = dVar.f60769g;
            }
            return new d(str2, cVar3, locale2, str3, timeZone, bVar3, bool2);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj == null || obj.getClass() != d.class) {
                return false;
            }
            d dVar = (d) obj;
            if (this.f60764b != dVar.f60764b || !this.f60768f.equals(dVar.f60768f)) {
                return false;
            }
            if (!m25140a(dVar.f60767e, this.f60767e)) {
                return false;
            }
            if (!m25140a(dVar.f60766d, this.f60766d)) {
                return false;
            }
            if (!m25140a(dVar.f60763a, this.f60763a)) {
                return false;
            }
            if (m25140a(dVar.f60769g, this.f60769g)) {
                return m25140a(dVar.f60765c, this.f60765c);
            }
            return false;
        }

        public final int hashCode() {
            String str = this.f60766d;
            int iHashCode = str == null ? 1 : str.hashCode();
            String str2 = this.f60763a;
            if (str2 != null) {
                iHashCode ^= str2.hashCode();
            }
            int iHashCode2 = this.f60764b.hashCode() + iHashCode;
            Boolean bool = this.f60767e;
            if (bool != null) {
                iHashCode2 ^= bool.hashCode();
            }
            Locale locale = this.f60765c;
            if (locale != null) {
                iHashCode2 += locale.hashCode();
            }
            return this.f60768f.hashCode() ^ iHashCode2;
        }

        public final String toString() {
            return "JsonFormat.Value(pattern=" + this.f60763a + ",shape=" + this.f60764b + ",lenient=" + this.f60767e + ",locale=" + this.f60765c + ",timezone=" + this.f60766d + ",features=" + this.f60768f + ")";
        }

        public d(String str, c cVar, String str2, String str3, b bVar, Boolean bool) {
            this(str, cVar, (str2 == null || str2.length() == 0 || "##default".equals(str2)) ? null : new Locale(str2), (str3 == null || str3.length() == 0 || "##default".equals(str3)) ? null : str3, null, bVar, bool);
        }

        public d(String str, c cVar, Locale locale, String str2, TimeZone timeZone, b bVar, Boolean bool) {
            this.f60763a = str;
            this.f60764b = cVar == null ? c.ANY : cVar;
            this.f60765c = locale;
            this.f60769g = timeZone;
            this.f60766d = str2;
            this.f60768f = bVar == null ? b.f60759c : bVar;
            this.f60767e = bool;
        }
    }

    EnumC18928J lenient() default EnumC18928J.DEFAULT;

    String locale() default "##default";

    String pattern() default "";

    c shape() default c.ANY;

    String timezone() default "##default";

    a[] with() default {};

    a[] without() default {};
}
