package p164hd;

import java.io.Serializable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: renamed from: hd.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.ANNOTATION_TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface InterfaceC5015i {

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

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f59199c = new b(0, 0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f59200a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f59201b;

        public b(int i10, int i11) {
            this.f59200a = i10;
            this.f59201b = i11;
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj == null || obj.getClass() != b.class) {
                return false;
            }
            b bVar = (b) obj;
            return bVar.f59200a == this.f59200a && bVar.f59201b == this.f59201b;
        }

        public final int hashCode() {
            return this.f59201b + this.f59200a;
        }

        public final String toString() {
            return this == f59199c ? "EMPTY" : String.format("(enabled=0x%x,disabled=0x%x)", Integer.valueOf(this.f59200a), Integer.valueOf(this.f59201b));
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

        public final boolean a() {
            return this == NUMBER || this == NUMBER_INT || this == NUMBER_FLOAT;
        }
    }

    /* JADX INFO: renamed from: hd.i$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d implements Serializable {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final d f59202h = new d();
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f59203a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final c f59204b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Locale f59205c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f59206d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Boolean f59207e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final b f59208f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public transient TimeZone f59209g;

        public d() {
            this("", c.ANY, "", "", b.f59199c, null);
        }

        public static boolean a(Serializable serializable, Object obj) {
            if (obj == null) {
                return serializable == null;
            }
            if (serializable == null) {
                return false;
            }
            return obj.equals(serializable);
        }

        public final Boolean b(a aVar) {
            b bVar = this.f59208f;
            bVar.getClass();
            int iOrdinal = 1 << aVar.ordinal();
            if ((bVar.f59201b & iOrdinal) != 0) {
                return Boolean.FALSE;
            }
            if ((bVar.f59200a & iOrdinal) != 0) {
                return Boolean.TRUE;
            }
            return null;
        }

        public final boolean c() {
            if (this.f59209g != null) {
                return true;
            }
            String str = this.f59206d;
            return (str == null || str.isEmpty()) ? false : true;
        }

        /* JADX WARN: Code duplicated, block: B:38:0x0054 A[PHI: r1
          0x0054: PHI (r1v3 hd.i$b) = (r1v2 hd.i$b), (r1v4 hd.i$b), (r1v2 hd.i$b), (r1v2 hd.i$b) binds: [B:25:0x0035, B:39:0x0056, B:37:0x0052, B:29:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
        public final d d(d dVar) {
            d dVar2;
            TimeZone timeZone;
            if (dVar == null || dVar == (dVar2 = f59202h) || dVar == this) {
                return this;
            }
            if (this == dVar2) {
                return dVar;
            }
            String str = dVar.f59203a;
            if (str == null || str.isEmpty()) {
                str = this.f59203a;
            }
            String str2 = str;
            c cVar = c.ANY;
            c cVar2 = dVar.f59204b;
            if (cVar2 == cVar) {
                cVar2 = this.f59204b;
            }
            c cVar3 = cVar2;
            Locale locale = dVar.f59205c;
            if (locale == null) {
                locale = this.f59205c;
            }
            Locale locale2 = locale;
            b bVar = dVar.f59208f;
            b bVar2 = this.f59208f;
            if (bVar2 != null) {
                if (bVar == null) {
                    bVar = bVar2;
                } else {
                    int i10 = bVar.f59201b;
                    int i11 = bVar.f59200a;
                    if (i10 == 0 && i11 == 0) {
                        bVar = bVar2;
                    } else {
                        int i12 = bVar2.f59201b;
                        int i13 = bVar2.f59200a;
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
            Boolean bool = dVar.f59207e;
            if (bool == null) {
                bool = this.f59207e;
            }
            Boolean bool2 = bool;
            String str3 = dVar.f59206d;
            if (str3 == null || str3.isEmpty()) {
                TimeZone timeZone2 = this.f59209g;
                str3 = this.f59206d;
                timeZone = timeZone2;
            } else {
                timeZone = dVar.f59209g;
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
            if (this.f59204b != dVar.f59204b || !this.f59208f.equals(dVar.f59208f)) {
                return false;
            }
            if (!a(dVar.f59207e, this.f59207e)) {
                return false;
            }
            if (!a(dVar.f59206d, this.f59206d)) {
                return false;
            }
            if (!a(dVar.f59203a, this.f59203a)) {
                return false;
            }
            if (a(dVar.f59209g, this.f59209g)) {
                return a(dVar.f59205c, this.f59205c);
            }
            return false;
        }

        public final int hashCode() {
            String str = this.f59206d;
            int iHashCode = str == null ? 1 : str.hashCode();
            String str2 = this.f59203a;
            if (str2 != null) {
                iHashCode ^= str2.hashCode();
            }
            int iHashCode2 = this.f59204b.hashCode() + iHashCode;
            Boolean bool = this.f59207e;
            if (bool != null) {
                iHashCode2 ^= bool.hashCode();
            }
            Locale locale = this.f59205c;
            if (locale != null) {
                iHashCode2 += locale.hashCode();
            }
            return this.f59208f.hashCode() ^ iHashCode2;
        }

        public final String toString() {
            return "JsonFormat.Value(pattern=" + this.f59203a + ",shape=" + this.f59204b + ",lenient=" + this.f59207e + ",locale=" + this.f59205c + ",timezone=" + this.f59206d + ",features=" + this.f59208f + ")";
        }

        public d(String str, c cVar, String str2, String str3, b bVar, Boolean bool) {
            this(str, cVar, (str2 == null || str2.length() == 0 || "##default".equals(str2)) ? null : new Locale(str2), (str3 == null || str3.length() == 0 || "##default".equals(str3)) ? null : str3, null, bVar, bool);
        }

        public d(String str, c cVar, Locale locale, String str2, TimeZone timeZone, b bVar, Boolean bool) {
            this.f59203a = str;
            this.f59204b = cVar == null ? c.ANY : cVar;
            this.f59205c = locale;
            this.f59209g = timeZone;
            this.f59206d = str2;
            this.f59208f = bVar == null ? b.f59199c : bVar;
            this.f59207e = bool;
        }
    }

    J lenient() default J.DEFAULT;

    String locale() default "##default";

    String pattern() default "";

    c shape() default c.ANY;

    String timezone() default "##default";

    a[] with() default {};

    a[] without() default {};
}
