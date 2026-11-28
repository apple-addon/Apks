package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f30623a = null;

    static {
            r0 = 80
            char[] r0 = new char[r0]
            androidx.datastore.preferences.protobuf.T.f30623a = r0
            r1 = 32
            java.util.Arrays.fill(r0, r1)
            return
    }

    public static void a(int r3, java.lang.StringBuilder r4) {
        L0:
            if (r3 <= 0) goto L10
            r0 = 80
            if (r3 <= r0) goto L7
            goto L8
        L7:
            r0 = r3
        L8:
            char[] r1 = androidx.datastore.preferences.protobuf.T.f30623a
            r2 = 0
            r4.append(r1, r2, r0)
            int r3 = r3 - r0
            goto L0
        L10:
            return
    }

    public static void b(int r5, java.lang.Object r6, java.lang.String r7, java.lang.StringBuilder r8) {
            r0 = 1
            boolean r1 = r6 instanceof java.util.List
            if (r1 == 0) goto L19
            java.util.List r6 = (java.util.List) r6
            java.util.Iterator r6 = r6.iterator()
        Lb:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L37
            java.lang.Object r0 = r6.next()
            b(r5, r0, r7, r8)
            goto Lb
        L19:
            boolean r1 = r6 instanceof java.util.Map
            if (r1 == 0) goto L38
            java.util.Map r6 = (java.util.Map) r6
            java.util.Set r6 = r6.entrySet()
            java.util.Iterator r6 = r6.iterator()
        L27:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L37
            java.lang.Object r0 = r6.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            b(r5, r0, r7, r8)
            goto L27
        L37:
            return
        L38:
            r1 = 10
            r8.append(r1)
            a(r5, r8)
            boolean r1 = r7.isEmpty()
            if (r1 == 0) goto L47
            goto L7b
        L47:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r2 = 0
            char r2 = r7.charAt(r2)
            char r2 = java.lang.Character.toLowerCase(r2)
            r1.append(r2)
            r2 = r0
        L59:
            int r3 = r7.length()
            if (r2 >= r3) goto L77
            char r3 = r7.charAt(r2)
            boolean r4 = java.lang.Character.isUpperCase(r3)
            if (r4 == 0) goto L6e
            java.lang.String r4 = "_"
            r1.append(r4)
        L6e:
            char r3 = java.lang.Character.toLowerCase(r3)
            r1.append(r3)
            int r2 = r2 + r0
            goto L59
        L77:
            java.lang.String r7 = r1.toString()
        L7b:
            r8.append(r7)
            boolean r7 = r6 instanceof java.lang.String
            r0 = 34
            java.lang.String r1 = ": \""
            if (r7 == 0) goto La3
            r8.append(r1)
            java.lang.String r6 = (java.lang.String) r6
            androidx.datastore.preferences.protobuf.h$f r5 = androidx.datastore.preferences.protobuf.AbstractC2835h.f30667b
            androidx.datastore.preferences.protobuf.h$f r5 = new androidx.datastore.preferences.protobuf.h$f
            java.nio.charset.Charset r7 = androidx.datastore.preferences.protobuf.C2851y.f30768a
            byte[] r6 = r6.getBytes(r7)
            r5.<init>(r6)
            java.lang.String r5 = com.apple.android.music.library3.X0.c(r5)
            r8.append(r5)
            r8.append(r0)
            return
        La3:
            boolean r7 = r6 instanceof androidx.datastore.preferences.protobuf.AbstractC2835h
            if (r7 == 0) goto Lb7
            r8.append(r1)
            androidx.datastore.preferences.protobuf.h r6 = (androidx.datastore.preferences.protobuf.AbstractC2835h) r6
            java.lang.String r5 = com.apple.android.music.library3.X0.c(r6)
            r8.append(r5)
            r8.append(r0)
            return
        Lb7:
            boolean r7 = r6 instanceof androidx.datastore.preferences.protobuf.AbstractC2849w
            java.lang.String r0 = "}"
            java.lang.String r1 = "\n"
            java.lang.String r2 = " {"
            if (r7 == 0) goto Ld5
            r8.append(r2)
            androidx.datastore.preferences.protobuf.w r6 = (androidx.datastore.preferences.protobuf.AbstractC2849w) r6
            int r7 = r5 + 2
            c(r6, r8, r7)
            r8.append(r1)
            a(r5, r8)
            r8.append(r0)
            return
        Ld5:
            boolean r7 = r6 instanceof java.util.Map.Entry
            if (r7 == 0) goto Lfc
            r8.append(r2)
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            int r7 = r5 + 2
            java.lang.Object r2 = r6.getKey()
            java.lang.String r3 = "key"
            b(r7, r2, r3, r8)
            java.lang.String r2 = "value"
            java.lang.Object r6 = r6.getValue()
            b(r7, r6, r2, r8)
            r8.append(r1)
            a(r5, r8)
            r8.append(r0)
            return
        Lfc:
            java.lang.String r5 = ": "
            r8.append(r5)
            r8.append(r6)
            return
    }

    public static void c(androidx.datastore.preferences.protobuf.AbstractC2849w r21, java.lang.StringBuilder r22, int r23) {
            r0 = r21
            r1 = r22
            r2 = r23
            java.util.HashSet r3 = new java.util.HashSet
            r3.<init>()
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            java.util.TreeMap r5 = new java.util.TreeMap
            r5.<init>()
            java.lang.Class r6 = r0.getClass()
            java.lang.reflect.Method[] r6 = r6.getDeclaredMethods()
            int r7 = r6.length
            r8 = 0
            r9 = r8
        L20:
            java.lang.String r10 = "get"
            java.lang.String r11 = "has"
            java.lang.String r12 = "set"
            r13 = 3
            if (r9 >= r7) goto L8c
            r14 = r6[r9]
            int r15 = r14.getModifiers()
            boolean r15 = java.lang.reflect.Modifier.isStatic(r15)
            if (r15 == 0) goto L36
            goto L89
        L36:
            java.lang.String r15 = r14.getName()
            int r15 = r15.length()
            if (r15 >= r13) goto L41
            goto L89
        L41:
            java.lang.String r13 = r14.getName()
            boolean r12 = r13.startsWith(r12)
            if (r12 == 0) goto L53
            java.lang.String r10 = r14.getName()
            r3.add(r10)
            goto L89
        L53:
            int r12 = r14.getModifiers()
            boolean r12 = java.lang.reflect.Modifier.isPublic(r12)
            if (r12 != 0) goto L5e
            goto L89
        L5e:
            java.lang.Class[] r12 = r14.getParameterTypes()
            int r12 = r12.length
            if (r12 == 0) goto L66
            goto L89
        L66:
            java.lang.String r12 = r14.getName()
            boolean r11 = r12.startsWith(r11)
            if (r11 == 0) goto L78
            java.lang.String r10 = r14.getName()
            r4.put(r10, r14)
            goto L89
        L78:
            java.lang.String r11 = r14.getName()
            boolean r10 = r11.startsWith(r10)
            if (r10 == 0) goto L89
            java.lang.String r10 = r14.getName()
            r5.put(r10, r14)
        L89:
            int r9 = r9 + 1
            goto L20
        L8c:
            java.util.Set r6 = r5.entrySet()
            java.util.Iterator r6 = r6.iterator()
        L94:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L203
            java.lang.Object r7 = r6.next()
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7
            java.lang.Object r9 = r7.getKey()
            java.lang.String r9 = (java.lang.String) r9
            java.lang.String r9 = r9.substring(r13)
            java.lang.String r14 = "List"
            boolean r15 = r9.endsWith(r14)
            if (r15 == 0) goto Le4
            java.lang.String r15 = "OrBuilderList"
            boolean r15 = r9.endsWith(r15)
            if (r15 != 0) goto Le4
            boolean r14 = r9.equals(r14)
            if (r14 != 0) goto Le4
            java.lang.Object r14 = r7.getValue()
            java.lang.reflect.Method r14 = (java.lang.reflect.Method) r14
            if (r14 == 0) goto Le4
            java.lang.Class r15 = r14.getReturnType()
            java.lang.Class<java.util.List> r13 = java.util.List.class
            boolean r13 = r15.equals(r13)
            if (r13 == 0) goto Le4
            r7 = 4
            java.lang.String r7 = J3.F.c(r7, r8, r9)
            java.lang.Object[] r9 = new java.lang.Object[r8]
            java.lang.Object r9 = androidx.datastore.preferences.protobuf.AbstractC2849w.h(r14, r0, r9)
            b(r2, r9, r7, r1)
        Le2:
            r13 = 3
            goto L94
        Le4:
            java.lang.String r13 = "Map"
            boolean r14 = r9.endsWith(r13)
            if (r14 == 0) goto L127
            boolean r13 = r9.equals(r13)
            if (r13 != 0) goto L127
            java.lang.Object r13 = r7.getValue()
            java.lang.reflect.Method r13 = (java.lang.reflect.Method) r13
            if (r13 == 0) goto L127
            java.lang.Class r14 = r13.getReturnType()
            java.lang.Class<java.util.Map> r15 = java.util.Map.class
            boolean r14 = r14.equals(r15)
            if (r14 == 0) goto L127
            java.lang.Class<java.lang.Deprecated> r14 = java.lang.Deprecated.class
            boolean r14 = r13.isAnnotationPresent(r14)
            if (r14 != 0) goto L127
            int r14 = r13.getModifiers()
            boolean r14 = java.lang.reflect.Modifier.isPublic(r14)
            if (r14 == 0) goto L127
            r14 = 3
            java.lang.String r7 = J3.F.c(r14, r8, r9)
            java.lang.Object[] r9 = new java.lang.Object[r8]
            java.lang.Object r9 = androidx.datastore.preferences.protobuf.AbstractC2849w.h(r13, r0, r9)
            b(r2, r9, r7, r1)
            goto Le2
        L127:
            java.lang.String r13 = r12.concat(r9)
            boolean r13 = r3.contains(r13)
            if (r13 != 0) goto L132
        L131:
            goto Le2
        L132:
            java.lang.String r13 = "Bytes"
            boolean r13 = r9.endsWith(r13)
            if (r13 == 0) goto L157
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>(r10)
            int r14 = r9.length()
            int r14 = r14 + (-5)
            java.lang.String r14 = r9.substring(r8, r14)
            r13.append(r14)
            java.lang.String r13 = r13.toString()
            boolean r13 = r5.containsKey(r13)
            if (r13 == 0) goto L157
            goto L131
        L157:
            java.lang.Object r7 = r7.getValue()
            java.lang.reflect.Method r7 = (java.lang.reflect.Method) r7
            java.lang.String r13 = r11.concat(r9)
            java.lang.Object r13 = r4.get(r13)
            java.lang.reflect.Method r13 = (java.lang.reflect.Method) r13
            if (r7 == 0) goto Le2
            java.lang.Object[] r14 = new java.lang.Object[r8]
            java.lang.Object r7 = androidx.datastore.preferences.protobuf.AbstractC2849w.h(r7, r0, r14)
            if (r13 != 0) goto L1f0
            boolean r13 = r7 instanceof java.lang.Boolean
            r14 = 1
            if (r13 == 0) goto L180
            r13 = r7
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            r13 = r13 ^ r14
            goto L1eb
        L180:
            boolean r13 = r7 instanceof java.lang.Integer
            if (r13 == 0) goto L191
            r13 = r7
            java.lang.Integer r13 = (java.lang.Integer) r13
            int r13 = r13.intValue()
            if (r13 != 0) goto L18f
        L18d:
            r13 = r14
            goto L1eb
        L18f:
            r13 = r8
            goto L1eb
        L191:
            boolean r13 = r7 instanceof java.lang.Float
            if (r13 == 0) goto L1a3
            r13 = r7
            java.lang.Float r13 = (java.lang.Float) r13
            float r13 = r13.floatValue()
            int r13 = java.lang.Float.floatToRawIntBits(r13)
            if (r13 != 0) goto L18f
            goto L18d
        L1a3:
            boolean r13 = r7 instanceof java.lang.Double
            if (r13 == 0) goto L1b9
            r13 = r7
            java.lang.Double r13 = (java.lang.Double) r13
            double r17 = r13.doubleValue()
            long r17 = java.lang.Double.doubleToRawLongBits(r17)
            r19 = 0
            int r13 = (r17 > r19 ? 1 : (r17 == r19 ? 0 : -1))
            if (r13 != 0) goto L18f
            goto L18d
        L1b9:
            boolean r13 = r7 instanceof java.lang.String
            if (r13 == 0) goto L1c4
            java.lang.String r13 = ""
            boolean r13 = r7.equals(r13)
            goto L1eb
        L1c4:
            boolean r13 = r7 instanceof androidx.datastore.preferences.protobuf.AbstractC2835h
            if (r13 == 0) goto L1cf
            androidx.datastore.preferences.protobuf.h$f r13 = androidx.datastore.preferences.protobuf.AbstractC2835h.f30667b
            boolean r13 = r7.equals(r13)
            goto L1eb
        L1cf:
            boolean r13 = r7 instanceof androidx.datastore.preferences.protobuf.Q
            if (r13 == 0) goto L1dd
            r13 = r7
            androidx.datastore.preferences.protobuf.Q r13 = (androidx.datastore.preferences.protobuf.Q) r13
            androidx.datastore.preferences.protobuf.w r13 = r13.a()
            if (r7 != r13) goto L18f
            goto L18d
        L1dd:
            boolean r13 = r7 instanceof java.lang.Enum
            if (r13 == 0) goto L18f
            r13 = r7
            java.lang.Enum r13 = (java.lang.Enum) r13
            int r13 = r13.ordinal()
            if (r13 != 0) goto L18f
            goto L18d
        L1eb:
            if (r13 != 0) goto L1ee
            goto L1fc
        L1ee:
            r14 = r8
            goto L1fc
        L1f0:
            java.lang.Object[] r14 = new java.lang.Object[r8]
            java.lang.Object r13 = androidx.datastore.preferences.protobuf.AbstractC2849w.h(r13, r0, r14)
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r14 = r13.booleanValue()
        L1fc:
            if (r14 == 0) goto Le2
            b(r2, r7, r9, r1)
            goto Le2
        L203:
            boolean r3 = r0 instanceof androidx.datastore.preferences.protobuf.AbstractC2849w.c
            if (r3 == 0) goto L22f
            r3 = r0
            androidx.datastore.preferences.protobuf.w$c r3 = (androidx.datastore.preferences.protobuf.AbstractC2849w.c) r3
            androidx.datastore.preferences.protobuf.s<androidx.datastore.preferences.protobuf.w$d> r3 = r3.extensions
            java.util.Iterator r3 = r3.g()
        L210:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L22f
            java.lang.Object r4 = r3.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r5 = r4.getKey()
            androidx.datastore.preferences.protobuf.w$d r5 = (androidx.datastore.preferences.protobuf.AbstractC2849w.d) r5
            r5.getClass()
            java.lang.String r5 = "[0]"
            java.lang.Object r4 = r4.getValue()
            b(r2, r4, r5, r1)
            goto L210
        L22f:
            androidx.datastore.preferences.protobuf.m0 r0 = r0.unknownFields
            if (r0 == 0) goto L24d
        L233:
            int r3 = r0.f30729a
            if (r8 >= r3) goto L24d
            int[] r3 = r0.f30730b
            r3 = r3[r8]
            r16 = 3
            int r3 = r3 >>> 3
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.Object[] r4 = r0.f30731c
            r4 = r4[r8]
            b(r2, r4, r3, r1)
            int r8 = r8 + 1
            goto L233
        L24d:
            return
    }
}
