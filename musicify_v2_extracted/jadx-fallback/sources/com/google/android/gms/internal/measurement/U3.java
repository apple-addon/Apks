package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class U3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f53615a = null;

    static {
            r0 = 80
            char[] r0 = new char[r0]
            com.google.android.gms.internal.measurement.U3.f53615a = r0
            r1 = 32
            java.util.Arrays.fill(r0, r1)
            return
    }

    public static void a(int r5, java.lang.Object r6, java.lang.String r7, java.lang.StringBuilder r8) {
            r0 = 1
            boolean r1 = r6 instanceof java.util.List
            if (r1 == 0) goto L19
            java.util.List r6 = (java.util.List) r6
            java.util.Iterator r6 = r6.iterator()
        Lb:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L37
            java.lang.Object r0 = r6.next()
            a(r5, r0, r7, r8)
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
            a(r5, r0, r7, r8)
            goto L27
        L37:
            return
        L38:
            r1 = 10
            r8.append(r1)
            b(r5, r8)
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
            com.google.android.gms.internal.measurement.c3 r5 = com.google.android.gms.internal.measurement.X2.f53652b
            com.google.android.gms.internal.measurement.c3 r5 = new com.google.android.gms.internal.measurement.c3
            java.nio.charset.Charset r7 = com.google.android.gms.internal.measurement.C4709v3.f53901a
            byte[] r6 = r6.getBytes(r7)
            r5.<init>(r6)
            java.lang.String r5 = p242la.C5335f0.J(r5)
            r8.append(r5)
            r8.append(r0)
            return
        La3:
            boolean r7 = r6 instanceof com.google.android.gms.internal.measurement.X2
            if (r7 == 0) goto Lb7
            r8.append(r1)
            com.google.android.gms.internal.measurement.X2 r6 = (com.google.android.gms.internal.measurement.X2) r6
            java.lang.String r5 = p242la.C5335f0.J(r6)
            r8.append(r5)
            r8.append(r0)
            return
        Lb7:
            boolean r7 = r6 instanceof com.google.android.gms.internal.measurement.AbstractC4695t3
            java.lang.String r0 = "}"
            java.lang.String r1 = "\n"
            java.lang.String r2 = " {"
            if (r7 == 0) goto Ld5
            r8.append(r2)
            com.google.android.gms.internal.measurement.t3 r6 = (com.google.android.gms.internal.measurement.AbstractC4695t3) r6
            int r7 = r5 + 2
            c(r6, r8, r7)
            r8.append(r1)
            b(r5, r8)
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
            a(r7, r2, r3, r8)
            java.lang.String r2 = "value"
            java.lang.Object r6 = r6.getValue()
            a(r7, r6, r2, r8)
            r8.append(r1)
            b(r5, r8)
            r8.append(r0)
            return
        Lfc:
            java.lang.String r5 = ": "
            r8.append(r5)
            r8.append(r6)
            return
    }

    public static void b(int r3, java.lang.StringBuilder r4) {
        L0:
            if (r3 <= 0) goto L10
            r0 = 80
            if (r3 <= r0) goto L7
            goto L8
        L7:
            r0 = r3
        L8:
            char[] r1 = com.google.android.gms.internal.measurement.U3.f53615a
            r2 = 0
            r4.append(r1, r2, r0)
            int r3 = r3 - r0
            goto L0
        L10:
            return
    }

    public static void c(com.google.android.gms.internal.measurement.AbstractC4695t3 r21, java.lang.StringBuilder r22, int r23) {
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
            if (r9 >= r7) goto L88
            r14 = r6[r9]
            int r15 = r14.getModifiers()
            boolean r15 = java.lang.reflect.Modifier.isStatic(r15)
            if (r15 != 0) goto L85
            java.lang.String r15 = r14.getName()
            int r15 = r15.length()
            if (r15 < r13) goto L85
            java.lang.String r13 = r14.getName()
            boolean r12 = r13.startsWith(r12)
            if (r12 == 0) goto L51
            java.lang.String r10 = r14.getName()
            r3.add(r10)
            goto L85
        L51:
            int r12 = r14.getModifiers()
            boolean r12 = java.lang.reflect.Modifier.isPublic(r12)
            if (r12 == 0) goto L85
            java.lang.Class[] r12 = r14.getParameterTypes()
            int r12 = r12.length
            if (r12 != 0) goto L85
            java.lang.String r12 = r14.getName()
            boolean r11 = r12.startsWith(r11)
            if (r11 == 0) goto L74
            java.lang.String r10 = r14.getName()
            r4.put(r10, r14)
            goto L85
        L74:
            java.lang.String r11 = r14.getName()
            boolean r10 = r11.startsWith(r10)
            if (r10 == 0) goto L85
            java.lang.String r10 = r14.getName()
            r5.put(r10, r14)
        L85:
            int r9 = r9 + 1
            goto L20
        L88:
            java.util.Set r6 = r5.entrySet()
            java.util.Iterator r6 = r6.iterator()
        L90:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L1fa
            java.lang.Object r7 = r6.next()
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7
            java.lang.Object r9 = r7.getKey()
            java.lang.String r9 = (java.lang.String) r9
            java.lang.String r9 = r9.substring(r13)
            java.lang.String r14 = "List"
            boolean r15 = r9.endsWith(r14)
            if (r15 == 0) goto Le0
            java.lang.String r15 = "OrBuilderList"
            boolean r15 = r9.endsWith(r15)
            if (r15 != 0) goto Le0
            boolean r14 = r9.equals(r14)
            if (r14 != 0) goto Le0
            java.lang.Object r14 = r7.getValue()
            java.lang.reflect.Method r14 = (java.lang.reflect.Method) r14
            if (r14 == 0) goto Le0
            java.lang.Class r15 = r14.getReturnType()
            java.lang.Class<java.util.List> r13 = java.util.List.class
            boolean r13 = r15.equals(r13)
            if (r13 == 0) goto Le0
            r7 = 4
            java.lang.String r7 = J3.F.c(r7, r8, r9)
            java.lang.Object[] r9 = new java.lang.Object[r8]
            java.lang.Object r9 = com.google.android.gms.internal.measurement.AbstractC4695t3.m(r14, r0, r9)
            a(r2, r9, r7, r1)
        Lde:
            r13 = 3
            goto L90
        Le0:
            java.lang.String r13 = "Map"
            boolean r14 = r9.endsWith(r13)
            if (r14 == 0) goto L123
            boolean r13 = r9.equals(r13)
            if (r13 != 0) goto L123
            java.lang.Object r13 = r7.getValue()
            java.lang.reflect.Method r13 = (java.lang.reflect.Method) r13
            if (r13 == 0) goto L123
            java.lang.Class r14 = r13.getReturnType()
            java.lang.Class<java.util.Map> r15 = java.util.Map.class
            boolean r14 = r14.equals(r15)
            if (r14 == 0) goto L123
            java.lang.Class<java.lang.Deprecated> r14 = java.lang.Deprecated.class
            boolean r14 = r13.isAnnotationPresent(r14)
            if (r14 != 0) goto L123
            int r14 = r13.getModifiers()
            boolean r14 = java.lang.reflect.Modifier.isPublic(r14)
            if (r14 == 0) goto L123
            r14 = 3
            java.lang.String r7 = J3.F.c(r14, r8, r9)
            java.lang.Object[] r9 = new java.lang.Object[r8]
            java.lang.Object r9 = com.google.android.gms.internal.measurement.AbstractC4695t3.m(r13, r0, r9)
            a(r2, r9, r7, r1)
            goto Lde
        L123:
            java.lang.String r13 = r12.concat(r9)
            boolean r13 = r3.contains(r13)
            if (r13 == 0) goto Lde
            java.lang.String r13 = "Bytes"
            boolean r13 = r9.endsWith(r13)
            if (r13 == 0) goto L14c
            r13 = 5
            java.lang.String r13 = J3.F.c(r13, r8, r9)
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>(r10)
            r14.append(r13)
            java.lang.String r13 = r14.toString()
            boolean r13 = r5.containsKey(r13)
            if (r13 != 0) goto Lde
        L14c:
            java.lang.Object r7 = r7.getValue()
            java.lang.reflect.Method r7 = (java.lang.reflect.Method) r7
            java.lang.String r13 = r11.concat(r9)
            java.lang.Object r13 = r4.get(r13)
            java.lang.reflect.Method r13 = (java.lang.reflect.Method) r13
            if (r7 == 0) goto Lde
            java.lang.Object[] r14 = new java.lang.Object[r8]
            java.lang.Object r7 = com.google.android.gms.internal.measurement.AbstractC4695t3.m(r7, r0, r14)
            if (r13 != 0) goto L1e7
            boolean r13 = r7 instanceof java.lang.Boolean
            r14 = 1
            if (r13 == 0) goto L17a
            r13 = r7
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 != 0) goto L177
        L174:
            r13 = r14
            goto L1e2
        L177:
            r13 = r8
            goto L1e2
        L17a:
            boolean r13 = r7 instanceof java.lang.Integer
            if (r13 == 0) goto L188
            r13 = r7
            java.lang.Integer r13 = (java.lang.Integer) r13
            int r13 = r13.intValue()
            if (r13 != 0) goto L177
            goto L174
        L188:
            boolean r13 = r7 instanceof java.lang.Float
            if (r13 == 0) goto L19a
            r13 = r7
            java.lang.Float r13 = (java.lang.Float) r13
            float r13 = r13.floatValue()
            int r13 = java.lang.Float.floatToRawIntBits(r13)
            if (r13 != 0) goto L177
            goto L174
        L19a:
            boolean r13 = r7 instanceof java.lang.Double
            if (r13 == 0) goto L1b0
            r13 = r7
            java.lang.Double r13 = (java.lang.Double) r13
            double r17 = r13.doubleValue()
            long r17 = java.lang.Double.doubleToRawLongBits(r17)
            r19 = 0
            int r13 = (r17 > r19 ? 1 : (r17 == r19 ? 0 : -1))
            if (r13 != 0) goto L177
            goto L174
        L1b0:
            boolean r13 = r7 instanceof java.lang.String
            if (r13 == 0) goto L1bb
            java.lang.String r13 = ""
            boolean r13 = r7.equals(r13)
            goto L1e2
        L1bb:
            boolean r13 = r7 instanceof com.google.android.gms.internal.measurement.X2
            if (r13 == 0) goto L1c6
            com.google.android.gms.internal.measurement.c3 r13 = com.google.android.gms.internal.measurement.X2.f53652b
            boolean r13 = r7.equals(r13)
            goto L1e2
        L1c6:
            boolean r13 = r7 instanceof com.google.android.gms.internal.measurement.T3
            if (r13 == 0) goto L1d4
            r13 = r7
            com.google.android.gms.internal.measurement.T3 r13 = (com.google.android.gms.internal.measurement.T3) r13
            com.google.android.gms.internal.measurement.t3 r13 = r13.a()
            if (r7 != r13) goto L177
            goto L174
        L1d4:
            boolean r13 = r7 instanceof java.lang.Enum
            if (r13 == 0) goto L177
            r13 = r7
            java.lang.Enum r13 = (java.lang.Enum) r13
            int r13 = r13.ordinal()
            if (r13 != 0) goto L177
            goto L174
        L1e2:
            if (r13 != 0) goto L1e5
            goto L1f3
        L1e5:
            r14 = r8
            goto L1f3
        L1e7:
            java.lang.Object[] r14 = new java.lang.Object[r8]
            java.lang.Object r13 = com.google.android.gms.internal.measurement.AbstractC4695t3.m(r13, r0, r14)
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r14 = r13.booleanValue()
        L1f3:
            if (r14 == 0) goto Lde
            a(r2, r7, r9, r1)
            goto Lde
        L1fa:
            boolean r3 = r0 instanceof com.google.android.gms.internal.measurement.AbstractC4695t3.d
            if (r3 == 0) goto L220
            r3 = r0
            com.google.android.gms.internal.measurement.t3$d r3 = (com.google.android.gms.internal.measurement.AbstractC4695t3.d) r3
            com.google.android.gms.internal.measurement.m3<com.google.android.gms.internal.measurement.t3$c> r3 = r3.zzc
            java.util.Iterator r3 = r3.d()
            boolean r4 = r3.hasNext()
            if (r4 != 0) goto L20e
            goto L220
        L20e:
            java.lang.Object r0 = r3.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r0 = r0.getKey()
            com.google.android.gms.internal.measurement.t3$c r0 = (com.google.android.gms.internal.measurement.AbstractC4695t3.c) r0
            java.lang.NoSuchMethodError r0 = new java.lang.NoSuchMethodError
            r0.<init>()
            throw r0
        L220:
            com.google.android.gms.internal.measurement.o4 r0 = r0.zzb
            if (r0 == 0) goto L23e
        L224:
            int r3 = r0.f53833a
            if (r8 >= r3) goto L23e
            int[] r3 = r0.f53834b
            r3 = r3[r8]
            r16 = 3
            int r3 = r3 >>> 3
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.Object[] r4 = r0.f53835c
            r4 = r4[r8]
            a(r2, r4, r3, r1)
            int r8 = r8 + 1
            goto L224
        L23e:
            return
    }
}
