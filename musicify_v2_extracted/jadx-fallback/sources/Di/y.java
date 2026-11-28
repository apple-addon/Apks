package Di;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.util.LinkedHashSet f2966a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.util.LinkedHashSet f2967b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.util.LinkedHashSet f2968c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.util.LinkedHashSet f2969d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.util.LinkedHashSet f2970e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final java.util.LinkedHashSet f2971f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final java.util.LinkedHashSet f2972g = null;

    static {
            java.lang.String r0 = "toArray()[Ljava/lang/Object;"
            java.lang.String r1 = "toArray([Ljava/lang/Object;)[Ljava/lang/Object;"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            java.lang.String r1 = "Collection"
            java.util.LinkedHashSet r0 = Wi.B.d(r1, r0)
            java.lang.String r2 = "java/lang/annotation/Annotation.annotationType()Ljava/lang/Class;"
            java.util.LinkedHashSet r0 = p042bi.L.v(r0, r2)
            Di.y.f2966a = r0
            lj.c r0 = p249lj.c.BOOLEAN
            lj.c r2 = p249lj.c.CHAR
            lj.c[] r0 = new p249lj.c[]{r0, r2}
            java.util.List r0 = p042bi.o.t(r0)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.LinkedHashSet r2 = new java.util.LinkedHashSet
            r2.<init>()
            java.util.Iterator r0 = r0.iterator()
        L2d:
            boolean r3 = r0.hasNext()
            java.lang.String r4 = "asString(...)"
            if (r3 == 0) goto L74
            java.lang.Object r3 = r0.next()
            lj.c r3 = (p249lj.c) r3
            dj.c r5 = r3.q()
            dj.d r5 = r5.f56897a
            dj.f r5 = r5.f()
            java.lang.String r5 = r5.e()
            kotlin.jvm.internal.l.f(r5, r4)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r6 = r3.o()
            r4.append(r6)
            java.lang.String r6 = "Value()"
            r4.append(r6)
            java.lang.String r3 = r3.n()
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            java.lang.String[] r3 = new java.lang.String[]{r3}
            java.util.LinkedHashSet r3 = Wi.B.c(r5, r3)
            p042bi.s.D(r3, r2)
            goto L2d
        L74:
            java.lang.String r0 = "sort(Ljava/util/Comparator;)V"
            java.lang.String r3 = "reversed()Ljava/util/List;"
            java.lang.String[] r0 = new java.lang.String[]{r0, r3}
            java.lang.String r3 = "List"
            java.util.LinkedHashSet r0 = Wi.B.d(r3, r0)
            java.util.LinkedHashSet r0 = p042bi.L.u(r2, r0)
            java.lang.String r49 = "trim()Ljava/lang/String;"
            java.lang.String r50 = "isBlank()Z"
            java.lang.String r5 = "codePointAt(I)I"
            java.lang.String r6 = "codePointBefore(I)I"
            java.lang.String r7 = "codePointCount(II)I"
            java.lang.String r8 = "compareToIgnoreCase(Ljava/lang/String;)I"
            java.lang.String r9 = "concat(Ljava/lang/String;)Ljava/lang/String;"
            java.lang.String r10 = "contains(Ljava/lang/CharSequence;)Z"
            java.lang.String r11 = "contentEquals(Ljava/lang/CharSequence;)Z"
            java.lang.String r12 = "contentEquals(Ljava/lang/StringBuffer;)Z"
            java.lang.String r13 = "endsWith(Ljava/lang/String;)Z"
            java.lang.String r14 = "equalsIgnoreCase(Ljava/lang/String;)Z"
            java.lang.String r15 = "getBytes()[B"
            java.lang.String r16 = "getBytes(II[BI)V"
            java.lang.String r17 = "getBytes(Ljava/lang/String;)[B"
            java.lang.String r18 = "getBytes(Ljava/nio/charset/Charset;)[B"
            java.lang.String r19 = "getChars(II[CI)V"
            java.lang.String r20 = "indexOf(I)I"
            java.lang.String r21 = "indexOf(II)I"
            java.lang.String r22 = "indexOf(Ljava/lang/String;)I"
            java.lang.String r23 = "indexOf(Ljava/lang/String;I)I"
            java.lang.String r24 = "intern()Ljava/lang/String;"
            java.lang.String r25 = "isEmpty()Z"
            java.lang.String r26 = "lastIndexOf(I)I"
            java.lang.String r27 = "lastIndexOf(II)I"
            java.lang.String r28 = "lastIndexOf(Ljava/lang/String;)I"
            java.lang.String r29 = "lastIndexOf(Ljava/lang/String;I)I"
            java.lang.String r30 = "matches(Ljava/lang/String;)Z"
            java.lang.String r31 = "offsetByCodePoints(II)I"
            java.lang.String r32 = "regionMatches(ILjava/lang/String;II)Z"
            java.lang.String r33 = "regionMatches(ZILjava/lang/String;II)Z"
            java.lang.String r34 = "replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;"
            java.lang.String r35 = "replace(CC)Ljava/lang/String;"
            java.lang.String r36 = "replaceFirst(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;"
            java.lang.String r37 = "replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;"
            java.lang.String r38 = "split(Ljava/lang/String;I)[Ljava/lang/String;"
            java.lang.String r39 = "split(Ljava/lang/String;)[Ljava/lang/String;"
            java.lang.String r40 = "startsWith(Ljava/lang/String;I)Z"
            java.lang.String r41 = "startsWith(Ljava/lang/String;)Z"
            java.lang.String r42 = "substring(II)Ljava/lang/String;"
            java.lang.String r43 = "substring(I)Ljava/lang/String;"
            java.lang.String r44 = "toCharArray()[C"
            java.lang.String r45 = "toLowerCase()Ljava/lang/String;"
            java.lang.String r46 = "toLowerCase(Ljava/util/Locale;)Ljava/lang/String;"
            java.lang.String r47 = "toUpperCase()Ljava/lang/String;"
            java.lang.String r48 = "toUpperCase(Ljava/util/Locale;)Ljava/lang/String;"
            java.lang.String r51 = "lines()Ljava/util/stream/Stream;"
            java.lang.String r52 = "repeat(I)Ljava/lang/String;"
            java.lang.String[] r2 = new java.lang.String[]{r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52}
            java.lang.String r5 = "String"
            java.util.LinkedHashSet r2 = Wi.B.c(r5, r2)
            java.util.LinkedHashSet r0 = p042bi.L.u(r0, r2)
            java.lang.String r2 = "isInfinite()Z"
            java.lang.String r6 = "isNaN()Z"
            java.lang.String[] r7 = new java.lang.String[]{r2, r6}
            java.lang.String r8 = "Double"
            java.util.LinkedHashSet r7 = Wi.B.c(r8, r7)
            java.util.LinkedHashSet r0 = p042bi.L.u(r0, r7)
            java.lang.String[] r2 = new java.lang.String[]{r2, r6}
            java.lang.String r6 = "Float"
            java.util.LinkedHashSet r2 = Wi.B.c(r6, r2)
            java.util.LinkedHashSet r0 = p042bi.L.u(r0, r2)
            java.lang.String r2 = "getDeclaringClass()Ljava/lang/Class;"
            java.lang.String r7 = "finalize()V"
            java.lang.String[] r2 = new java.lang.String[]{r2, r7}
            java.lang.String r7 = "Enum"
            java.util.LinkedHashSet r2 = Wi.B.c(r7, r2)
            java.util.LinkedHashSet r0 = p042bi.L.u(r0, r2)
            java.lang.String r2 = "isEmpty()Z"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            java.lang.String r7 = "CharSequence"
            java.util.LinkedHashSet r2 = Wi.B.c(r7, r2)
            java.util.LinkedHashSet r0 = p042bi.L.u(r0, r2)
            Di.y.f2967b = r0
            java.lang.String r0 = "getFirst()Ljava/lang/Object;"
            java.lang.String r2 = "getLast()Ljava/lang/Object;"
            java.lang.String[] r0 = new java.lang.String[]{r0, r2}
            java.util.LinkedHashSet r0 = Wi.B.d(r3, r0)
            Di.y.f2968c = r0
            java.lang.String r0 = "codePoints()Ljava/util/stream/IntStream;"
            java.lang.String r2 = "chars()Ljava/util/stream/IntStream;"
            java.lang.String[] r0 = new java.lang.String[]{r0, r2}
            java.util.LinkedHashSet r0 = Wi.B.c(r7, r0)
            java.lang.String r2 = "forEachRemaining(Ljava/util/function/Consumer;)V"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            java.lang.String r7 = "Iterator"
            java.util.LinkedHashSet r2 = Wi.B.d(r7, r2)
            java.util.LinkedHashSet r0 = p042bi.L.u(r0, r2)
            java.lang.String r2 = "forEach(Ljava/util/function/Consumer;)V"
            java.lang.String r7 = "spliterator()Ljava/util/Spliterator;"
            java.lang.String[] r2 = new java.lang.String[]{r2, r7}
            java.lang.String r8 = "Iterable"
            java.util.LinkedHashSet r2 = Wi.B.c(r8, r2)
            java.util.LinkedHashSet r0 = p042bi.L.u(r0, r2)
            java.lang.String r14 = "getStackTrace()[Ljava/lang/StackTraceElement;"
            java.lang.String r15 = "initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;"
            java.lang.String r8 = "setStackTrace([Ljava/lang/StackTraceElement;)V"
            java.lang.String r9 = "fillInStackTrace()Ljava/lang/Throwable;"
            java.lang.String r10 = "getLocalizedMessage()Ljava/lang/String;"
            java.lang.String r11 = "printStackTrace()V"
            java.lang.String r12 = "printStackTrace(Ljava/io/PrintStream;)V"
            java.lang.String r13 = "printStackTrace(Ljava/io/PrintWriter;)V"
            java.lang.String r16 = "getSuppressed()[Ljava/lang/Throwable;"
            java.lang.String r17 = "addSuppressed(Ljava/lang/Throwable;)V"
            java.lang.String[] r2 = new java.lang.String[]{r8, r9, r10, r11, r12, r13, r14, r15, r16, r17}
            java.lang.String r8 = "Throwable"
            java.util.LinkedHashSet r2 = Wi.B.c(r8, r2)
            java.util.LinkedHashSet r0 = p042bi.L.u(r0, r2)
            java.lang.String r2 = "parallelStream()Ljava/util/stream/Stream;"
            java.lang.String r9 = "stream()Ljava/util/stream/Stream;"
            java.lang.String r10 = "removeIf(Ljava/util/function/Predicate;)Z"
            java.lang.String[] r2 = new java.lang.String[]{r7, r2, r9, r10}
            java.util.LinkedHashSet r2 = Wi.B.d(r1, r2)
            java.util.LinkedHashSet r0 = p042bi.L.u(r0, r2)
            java.lang.String r2 = "addFirst(Ljava/lang/Object;)V"
            java.lang.String r7 = "addLast(Ljava/lang/Object;)V"
            java.lang.String r9 = "replaceAll(Ljava/util/function/UnaryOperator;)V"
            java.lang.String r11 = "removeFirst()Ljava/lang/Object;"
            java.lang.String r12 = "removeLast()Ljava/lang/Object;"
            java.lang.String[] r2 = new java.lang.String[]{r9, r2, r7, r11, r12}
            java.util.LinkedHashSet r2 = Wi.B.d(r3, r2)
            java.util.LinkedHashSet r0 = p042bi.L.u(r0, r2)
            java.lang.String r17 = "replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z"
            java.lang.String r18 = "replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"
            java.lang.String r11 = "getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"
            java.lang.String r12 = "forEach(Ljava/util/function/BiConsumer;)V"
            java.lang.String r13 = "replaceAll(Ljava/util/function/BiFunction;)V"
            java.lang.String r14 = "merge(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;"
            java.lang.String r15 = "computeIfPresent(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;"
            java.lang.String r16 = "putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"
            java.lang.String r19 = "computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;"
            java.lang.String r20 = "compute(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;"
            java.lang.String[] r2 = new java.lang.String[]{r11, r12, r13, r14, r15, r16, r17, r18, r19, r20}
            java.lang.String r7 = "Map"
            java.util.LinkedHashSet r2 = Wi.B.d(r7, r2)
            java.util.LinkedHashSet r0 = p042bi.L.u(r0, r2)
            Di.y.f2969d = r0
            java.lang.String[] r0 = new java.lang.String[]{r10}
            java.util.LinkedHashSet r0 = Wi.B.d(r1, r0)
            java.lang.String r11 = "addFirst(Ljava/lang/Object;)V"
            java.lang.String r12 = "addLast(Ljava/lang/Object;)V"
            java.lang.String r9 = "replaceAll(Ljava/util/function/UnaryOperator;)V"
            java.lang.String r10 = "sort(Ljava/util/Comparator;)V"
            java.lang.String r13 = "removeFirst()Ljava/lang/Object;"
            java.lang.String r14 = "removeLast()Ljava/lang/Object;"
            java.lang.String[] r1 = new java.lang.String[]{r9, r10, r11, r12, r13, r14}
            java.util.LinkedHashSet r1 = Wi.B.d(r3, r1)
            java.util.LinkedHashSet r0 = p042bi.L.u(r0, r1)
            java.lang.String r14 = "remove(Ljava/lang/Object;Ljava/lang/Object;)Z"
            java.lang.String r15 = "replaceAll(Ljava/util/function/BiFunction;)V"
            java.lang.String r9 = "computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;"
            java.lang.String r10 = "computeIfPresent(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;"
            java.lang.String r11 = "compute(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;"
            java.lang.String r12 = "merge(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;"
            java.lang.String r13 = "putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"
            java.lang.String r16 = "replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"
            java.lang.String r17 = "replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z"
            java.lang.String[] r1 = new java.lang.String[]{r9, r10, r11, r12, r13, r14, r15, r16, r17}
            java.util.LinkedHashSet r1 = Wi.B.d(r7, r1)
            java.util.LinkedHashSet r0 = p042bi.L.u(r0, r1)
            Di.y.f2970e = r0
            lj.c r9 = p249lj.c.BOOLEAN
            lj.c r10 = p249lj.c.BYTE
            lj.c r11 = p249lj.c.DOUBLE
            lj.c r12 = p249lj.c.FLOAT
            lj.c r14 = p249lj.c.INT
            lj.c r15 = p249lj.c.LONG
            lj.c r16 = p249lj.c.SHORT
            r13 = r10
            lj.c[] r0 = new p249lj.c[]{r9, r10, r11, r12, r13, r14, r15, r16}
            java.util.List r0 = p042bi.o.t(r0)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.LinkedHashSet r1 = new java.util.LinkedHashSet
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        L244:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L27a
            java.lang.Object r2 = r0.next()
            lj.c r2 = (p249lj.c) r2
            dj.c r2 = r2.q()
            dj.d r2 = r2.f56897a
            dj.f r2 = r2.f()
            java.lang.String r2 = r2.e()
            kotlin.jvm.internal.l.f(r2, r4)
            java.lang.String r3 = "Ljava/lang/String;"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            java.lang.String[] r3 = Wi.B.a(r3)
            int r7 = r3.length
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r7)
            java.lang.String[] r3 = (java.lang.String[]) r3
            java.util.LinkedHashSet r2 = Wi.B.c(r2, r3)
            p042bi.s.D(r2, r1)
            goto L244
        L27a:
            java.lang.String r0 = "D"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            java.lang.String[] r0 = Wi.B.a(r0)
            int r2 = r0.length
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r2)
            java.lang.String[] r0 = (java.lang.String[]) r0
            java.util.LinkedHashSet r0 = Wi.B.c(r6, r0)
            java.util.LinkedHashSet r0 = p042bi.L.u(r1, r0)
            java.lang.String r16 = "[BII"
            java.lang.String r17 = "[B"
            java.lang.String r9 = "[C"
            java.lang.String r10 = "[CII"
            java.lang.String r11 = "[III"
            java.lang.String r12 = "[BIILjava/lang/String;"
            java.lang.String r13 = "[BIILjava/nio/charset/Charset;"
            java.lang.String r14 = "[BLjava/lang/String;"
            java.lang.String r15 = "[BLjava/nio/charset/Charset;"
            java.lang.String r18 = "Ljava/lang/StringBuffer;"
            java.lang.String r19 = "Ljava/lang/StringBuilder;"
            java.lang.String[] r1 = new java.lang.String[]{r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19}
            java.lang.String[] r1 = Wi.B.a(r1)
            int r2 = r1.length
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r2)
            java.lang.String[] r1 = (java.lang.String[]) r1
            java.util.LinkedHashSet r1 = Wi.B.c(r5, r1)
            java.util.LinkedHashSet r0 = p042bi.L.u(r0, r1)
            Di.y.f2971f = r0
            java.lang.String r0 = "Ljava/lang/String;Ljava/lang/Throwable;ZZ"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            java.lang.String[] r0 = Wi.B.a(r0)
            int r1 = r0.length
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r1)
            java.lang.String[] r0 = (java.lang.String[]) r0
            java.util.LinkedHashSet r0 = Wi.B.c(r8, r0)
            Di.y.f2972g = r0
            return
    }
}
