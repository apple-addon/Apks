package p084Di;

import bi.C10060L;
import bi.C10076o;
import bi.C10080s;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p476Wi.C7484B;
import p754lj.EnumC20409c;

/* JADX INFO: renamed from: Di.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0902y {

    /* JADX INFO: renamed from: a */
    public static final LinkedHashSet f2969a = C10060L.m14339v(C7484B.m9908d("Collection", "toArray()[Ljava/lang/Object;", "toArray([Ljava/lang/Object;)[Ljava/lang/Object;"), "java/lang/annotation/Annotation.annotationType()Ljava/lang/Class;");

    /* JADX INFO: renamed from: b */
    public static final LinkedHashSet f2970b;

    /* JADX INFO: renamed from: c */
    public static final LinkedHashSet f2971c;

    /* JADX INFO: renamed from: d */
    public static final LinkedHashSet f2972d;

    /* JADX INFO: renamed from: e */
    public static final LinkedHashSet f2973e;

    /* JADX INFO: renamed from: f */
    public static final LinkedHashSet f2974f;

    /* JADX INFO: renamed from: g */
    public static final LinkedHashSet f2975g;

    static {
        List<EnumC20409c> listM14390t = C10076o.m14390t(EnumC20409c.BOOLEAN, EnumC20409c.CHAR);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (EnumC20409c enumC20409c : listM14390t) {
            String strM24185e = enumC20409c.m26907q().f58406a.m24177f().m24185e();
            C19981l.m26524f(strM24185e, "asString(...)");
            C10080s.m14400D(C7484B.m9907c(strM24185e, enumC20409c.m26905o() + "Value()" + enumC20409c.m26904n()), linkedHashSet);
        }
        f2970b = C10060L.m14338u(C10060L.m14338u(C10060L.m14338u(C10060L.m14338u(C10060L.m14338u(C10060L.m14338u(linkedHashSet, C7484B.m9908d("List", "sort(Ljava/util/Comparator;)V", "reversed()Ljava/util/List;")), C7484B.m9907c("String", "codePointAt(I)I", "codePointBefore(I)I", "codePointCount(II)I", "compareToIgnoreCase(Ljava/lang/String;)I", "concat(Ljava/lang/String;)Ljava/lang/String;", "contains(Ljava/lang/CharSequence;)Z", "contentEquals(Ljava/lang/CharSequence;)Z", "contentEquals(Ljava/lang/StringBuffer;)Z", "endsWith(Ljava/lang/String;)Z", "equalsIgnoreCase(Ljava/lang/String;)Z", "getBytes()[B", "getBytes(II[BI)V", "getBytes(Ljava/lang/String;)[B", "getBytes(Ljava/nio/charset/Charset;)[B", "getChars(II[CI)V", "indexOf(I)I", "indexOf(II)I", "indexOf(Ljava/lang/String;)I", "indexOf(Ljava/lang/String;I)I", "intern()Ljava/lang/String;", "isEmpty()Z", "lastIndexOf(I)I", "lastIndexOf(II)I", "lastIndexOf(Ljava/lang/String;)I", "lastIndexOf(Ljava/lang/String;I)I", "matches(Ljava/lang/String;)Z", "offsetByCodePoints(II)I", "regionMatches(ILjava/lang/String;II)Z", "regionMatches(ZILjava/lang/String;II)Z", "replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "replace(CC)Ljava/lang/String;", "replaceFirst(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;", "split(Ljava/lang/String;I)[Ljava/lang/String;", "split(Ljava/lang/String;)[Ljava/lang/String;", "startsWith(Ljava/lang/String;I)Z", "startsWith(Ljava/lang/String;)Z", "substring(II)Ljava/lang/String;", "substring(I)Ljava/lang/String;", "toCharArray()[C", "toLowerCase()Ljava/lang/String;", "toLowerCase(Ljava/util/Locale;)Ljava/lang/String;", "toUpperCase()Ljava/lang/String;", "toUpperCase(Ljava/util/Locale;)Ljava/lang/String;", "trim()Ljava/lang/String;", "isBlank()Z", "lines()Ljava/util/stream/Stream;", "repeat(I)Ljava/lang/String;")), C7484B.m9907c("Double", "isInfinite()Z", "isNaN()Z")), C7484B.m9907c("Float", "isInfinite()Z", "isNaN()Z")), C7484B.m9907c("Enum", "getDeclaringClass()Ljava/lang/Class;", "finalize()V")), C7484B.m9907c("CharSequence", "isEmpty()Z"));
        f2971c = C7484B.m9908d("List", "getFirst()Ljava/lang/Object;", "getLast()Ljava/lang/Object;");
        f2972d = C10060L.m14338u(C10060L.m14338u(C10060L.m14338u(C10060L.m14338u(C10060L.m14338u(C10060L.m14338u(C7484B.m9907c("CharSequence", "codePoints()Ljava/util/stream/IntStream;", "chars()Ljava/util/stream/IntStream;"), C7484B.m9908d("Iterator", "forEachRemaining(Ljava/util/function/Consumer;)V")), C7484B.m9907c("Iterable", "forEach(Ljava/util/function/Consumer;)V", "spliterator()Ljava/util/Spliterator;")), C7484B.m9907c("Throwable", "setStackTrace([Ljava/lang/StackTraceElement;)V", "fillInStackTrace()Ljava/lang/Throwable;", "getLocalizedMessage()Ljava/lang/String;", "printStackTrace()V", "printStackTrace(Ljava/io/PrintStream;)V", "printStackTrace(Ljava/io/PrintWriter;)V", "getStackTrace()[Ljava/lang/StackTraceElement;", "initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;", "getSuppressed()[Ljava/lang/Throwable;", "addSuppressed(Ljava/lang/Throwable;)V")), C7484B.m9908d("Collection", "spliterator()Ljava/util/Spliterator;", "parallelStream()Ljava/util/stream/Stream;", "stream()Ljava/util/stream/Stream;", "removeIf(Ljava/util/function/Predicate;)Z")), C7484B.m9908d("List", "replaceAll(Ljava/util/function/UnaryOperator;)V", "addFirst(Ljava/lang/Object;)V", "addLast(Ljava/lang/Object;)V", "removeFirst()Ljava/lang/Object;", "removeLast()Ljava/lang/Object;")), C7484B.m9908d("Map", "getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "forEach(Ljava/util/function/BiConsumer;)V", "replaceAll(Ljava/util/function/BiFunction;)V", "merge(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "computeIfPresent(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z", "replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;", "compute(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;"));
        f2973e = C10060L.m14338u(C10060L.m14338u(C7484B.m9908d("Collection", "removeIf(Ljava/util/function/Predicate;)Z"), C7484B.m9908d("List", "replaceAll(Ljava/util/function/UnaryOperator;)V", "sort(Ljava/util/Comparator;)V", "addFirst(Ljava/lang/Object;)V", "addLast(Ljava/lang/Object;)V", "removeFirst()Ljava/lang/Object;", "removeLast()Ljava/lang/Object;")), C7484B.m9908d("Map", "computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;", "computeIfPresent(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "compute(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "merge(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "remove(Ljava/lang/Object;Ljava/lang/Object;)Z", "replaceAll(Ljava/util/function/BiFunction;)V", "replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z"));
        EnumC20409c enumC20409c2 = EnumC20409c.BOOLEAN;
        EnumC20409c enumC20409c3 = EnumC20409c.BYTE;
        List listM14390t2 = C10076o.m14390t(enumC20409c2, enumC20409c3, EnumC20409c.DOUBLE, EnumC20409c.FLOAT, enumC20409c3, EnumC20409c.INT, EnumC20409c.LONG, EnumC20409c.SHORT);
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Iterator it = listM14390t2.iterator();
        while (it.hasNext()) {
            String strM24185e2 = ((EnumC20409c) it.next()).m26907q().f58406a.m24177f().m24185e();
            C19981l.m26524f(strM24185e2, "asString(...)");
            String[] strArrM9905a = C7484B.m9905a("Ljava/lang/String;");
            C10080s.m14400D(C7484B.m9907c(strM24185e2, (String[]) Arrays.copyOf(strArrM9905a, strArrM9905a.length)), linkedHashSet2);
        }
        String[] strArrM9905a2 = C7484B.m9905a("D");
        LinkedHashSet linkedHashSetM14338u = C10060L.m14338u(linkedHashSet2, C7484B.m9907c("Float", (String[]) Arrays.copyOf(strArrM9905a2, strArrM9905a2.length)));
        String[] strArrM9905a3 = C7484B.m9905a("[C", "[CII", "[III", "[BIILjava/lang/String;", "[BIILjava/nio/charset/Charset;", "[BLjava/lang/String;", "[BLjava/nio/charset/Charset;", "[BII", "[B", "Ljava/lang/StringBuffer;", "Ljava/lang/StringBuilder;");
        f2974f = C10060L.m14338u(linkedHashSetM14338u, C7484B.m9907c("String", (String[]) Arrays.copyOf(strArrM9905a3, strArrM9905a3.length)));
        String[] strArrM9905a4 = C7484B.m9905a("Ljava/lang/String;Ljava/lang/Throwable;ZZ");
        f2975g = C7484B.m9907c("Throwable", (String[]) Arrays.copyOf(strArrM9905a4, strArrM9905a4.length));
    }
}
