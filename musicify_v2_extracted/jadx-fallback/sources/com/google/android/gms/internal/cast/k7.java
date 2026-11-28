package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f53184a = null;

    static {
            r0 = 80
            char[] r0 = new char[r0]
            com.google.android.gms.internal.cast.k7.f53184a = r0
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
            c(r5, r8)
            boolean r1 = r7.isEmpty()
            if (r1 != 0) goto L7a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r2 = 0
            char r2 = r7.charAt(r2)
            char r2 = java.lang.Character.toLowerCase(r2)
            r1.append(r2)
            r2 = r0
        L58:
            int r3 = r7.length()
            if (r2 >= r3) goto L76
            char r3 = r7.charAt(r2)
            boolean r4 = java.lang.Character.isUpperCase(r3)
            if (r4 == 0) goto L6d
            java.lang.String r4 = "_"
            r1.append(r4)
        L6d:
            char r3 = java.lang.Character.toLowerCase(r3)
            r1.append(r3)
            int r2 = r2 + r0
            goto L58
        L76:
            java.lang.String r7 = r1.toString()
        L7a:
            r8.append(r7)
            boolean r7 = r6 instanceof java.lang.String
            r0 = 34
            java.lang.String r1 = ": \""
            if (r7 == 0) goto La2
            r8.append(r1)
            java.lang.String r6 = (java.lang.String) r6
            com.google.android.gms.internal.cast.r6 r5 = com.google.android.gms.internal.cast.AbstractC4502s6.f53286b
            com.google.android.gms.internal.cast.r6 r5 = new com.google.android.gms.internal.cast.r6
            java.nio.charset.Charset r7 = com.google.android.gms.internal.cast.Q6.f52973a
            byte[] r6 = r6.getBytes(r7)
            r5.<init>(r6)
            java.lang.String r5 = com.google.android.gms.internal.cast.C4553z1.a(r5)
            r8.append(r5)
            r8.append(r0)
            return
        La2:
            boolean r7 = r6 instanceof com.google.android.gms.internal.cast.AbstractC4502s6
            if (r7 == 0) goto Lb6
            r8.append(r1)
            com.google.android.gms.internal.cast.s6 r6 = (com.google.android.gms.internal.cast.AbstractC4502s6) r6
            java.lang.String r5 = com.google.android.gms.internal.cast.C4553z1.a(r6)
            r8.append(r5)
            r8.append(r0)
            return
        Lb6:
            boolean r7 = r6 instanceof com.google.android.gms.internal.cast.K6
            java.lang.String r0 = "}"
            java.lang.String r1 = "\n"
            java.lang.String r2 = " {"
            if (r7 == 0) goto Ld4
            int r7 = r5 + 2
            r8.append(r2)
            com.google.android.gms.internal.cast.K6 r6 = (com.google.android.gms.internal.cast.K6) r6
            b(r6, r8, r7)
            r8.append(r1)
            c(r5, r8)
            r8.append(r0)
            return
        Ld4:
            boolean r7 = r6 instanceof java.util.Map.Entry
            if (r7 == 0) goto Lfb
            int r7 = r5 + 2
            r8.append(r2)
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            java.lang.Object r2 = r6.getKey()
            java.lang.String r3 = "key"
            a(r7, r2, r3, r8)
            java.lang.Object r6 = r6.getValue()
            java.lang.String r2 = "value"
            a(r7, r6, r2, r8)
            r8.append(r1)
            c(r5, r8)
            r8.append(r0)
            return
        Lfb:
            java.lang.String r5 = ": "
            r8.append(r5)
            r8.append(r6)
            return
    }

    public static void b(com.google.android.gms.internal.cast.K6 r18, java.lang.StringBuilder r19, int r20) {
            r0 = r18
            r1 = r19
            r2 = r20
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
            if (r9 >= r7) goto L89
            r14 = r6[r9]
            int r15 = r14.getModifiers()
            boolean r15 = java.lang.reflect.Modifier.isStatic(r15)
            if (r15 == 0) goto L36
            goto L86
        L36:
            java.lang.String r15 = r14.getName()
            int r15 = r15.length()
            if (r15 < r13) goto L86
            java.lang.String r13 = r14.getName()
            boolean r12 = r13.startsWith(r12)
            if (r12 == 0) goto L52
            java.lang.String r10 = r14.getName()
            r3.add(r10)
            goto L86
        L52:
            int r12 = r14.getModifiers()
            boolean r12 = java.lang.reflect.Modifier.isPublic(r12)
            if (r12 == 0) goto L86
            java.lang.Class[] r12 = r14.getParameterTypes()
            int r12 = r12.length
            if (r12 != 0) goto L86
            java.lang.String r12 = r14.getName()
            boolean r11 = r12.startsWith(r11)
            if (r11 == 0) goto L75
            java.lang.String r10 = r14.getName()
            r4.put(r10, r14)
            goto L86
        L75:
            java.lang.String r11 = r14.getName()
            boolean r10 = r11.startsWith(r10)
            if (r10 == 0) goto L86
            java.lang.String r10 = r14.getName()
            r5.put(r10, r14)
        L86:
            int r9 = r9 + 1
            goto L20
        L89:
            java.util.Set r6 = r5.entrySet()
            java.util.Iterator r6 = r6.iterator()
        L91:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L1ff
            java.lang.Object r7 = r6.next()
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7
            java.lang.Object r9 = r7.getKey()
            java.lang.String r9 = (java.lang.String) r9
            java.lang.String r9 = r9.substring(r13)
            java.lang.String r14 = "List"
            boolean r15 = r9.endsWith(r14)
            if (r15 == 0) goto Le6
            java.lang.String r15 = "OrBuilderList"
            boolean r15 = r9.endsWith(r15)
            if (r15 != 0) goto Le6
            boolean r14 = r9.equals(r14)
            if (r14 != 0) goto Le6
            java.lang.Object r14 = r7.getValue()
            java.lang.reflect.Method r14 = (java.lang.reflect.Method) r14
            if (r14 == 0) goto Le6
            java.lang.Class r15 = r14.getReturnType()
            java.lang.Class<java.util.List> r13 = java.util.List.class
            boolean r13 = r15.equals(r13)
            if (r13 == 0) goto Le6
            int r7 = r9.length()
            int r7 = r7 + (-4)
            java.lang.String r7 = r9.substring(r8, r7)
            java.lang.Object[] r9 = new java.lang.Object[r8]
            java.lang.Object r9 = com.google.android.gms.internal.cast.K6.k(r14, r0, r9)
            a(r2, r9, r7, r1)
        Le4:
            r13 = 3
            goto L91
        Le6:
            java.lang.String r13 = "Map"
            boolean r14 = r9.endsWith(r13)
            if (r14 == 0) goto L12e
            boolean r13 = r9.equals(r13)
            if (r13 != 0) goto L12e
            java.lang.Object r13 = r7.getValue()
            java.lang.reflect.Method r13 = (java.lang.reflect.Method) r13
            if (r13 == 0) goto L12e
            java.lang.Class r14 = r13.getReturnType()
            java.lang.Class<java.util.Map> r15 = java.util.Map.class
            boolean r14 = r14.equals(r15)
            if (r14 == 0) goto L12e
            java.lang.Class<java.lang.Deprecated> r14 = java.lang.Deprecated.class
            boolean r14 = r13.isAnnotationPresent(r14)
            if (r14 != 0) goto L12e
            int r14 = r13.getModifiers()
            boolean r14 = java.lang.reflect.Modifier.isPublic(r14)
            if (r14 == 0) goto L12e
            int r7 = r9.length()
            int r7 = r7 + (-3)
            java.lang.String r7 = r9.substring(r8, r7)
            java.lang.Object[] r9 = new java.lang.Object[r8]
            java.lang.Object r9 = com.google.android.gms.internal.cast.K6.k(r13, r0, r9)
            a(r2, r9, r7, r1)
            goto Le4
        L12e:
            java.lang.String r13 = r12.concat(r9)
            boolean r13 = r3.contains(r13)
            if (r13 == 0) goto Le4
            java.lang.String r13 = "Bytes"
            boolean r13 = r9.endsWith(r13)
            if (r13 == 0) goto L158
            int r13 = r9.length()
            int r13 = r13 + (-5)
            java.lang.String r13 = r9.substring(r8, r13)
            java.lang.String r13 = java.lang.String.valueOf(r13)
            java.lang.String r13 = r10.concat(r13)
            boolean r13 = r5.containsKey(r13)
            if (r13 != 0) goto Le4
        L158:
            java.lang.Object r7 = r7.getValue()
            java.lang.reflect.Method r7 = (java.lang.reflect.Method) r7
            java.lang.String r13 = r11.concat(r9)
            java.lang.Object r13 = r4.get(r13)
            java.lang.reflect.Method r13 = (java.lang.reflect.Method) r13
            if (r7 == 0) goto Le4
            java.lang.Object[] r14 = new java.lang.Object[r8]
            java.lang.Object r7 = com.google.android.gms.internal.cast.K6.k(r7, r0, r14)
            if (r13 != 0) goto L1ec
            boolean r13 = r7 instanceof java.lang.Boolean
            if (r13 == 0) goto L181
            r13 = r7
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 == 0) goto Le4
            goto L1fa
        L181:
            boolean r13 = r7 instanceof java.lang.Integer
            if (r13 == 0) goto L190
            r13 = r7
            java.lang.Integer r13 = (java.lang.Integer) r13
            int r13 = r13.intValue()
            if (r13 == 0) goto Le4
            goto L1fa
        L190:
            boolean r13 = r7 instanceof java.lang.Float
            if (r13 == 0) goto L1a2
            r13 = r7
            java.lang.Float r13 = (java.lang.Float) r13
            float r13 = r13.floatValue()
            int r13 = java.lang.Float.floatToRawIntBits(r13)
            if (r13 == 0) goto Le4
            goto L1fa
        L1a2:
            boolean r13 = r7 instanceof java.lang.Double
            if (r13 == 0) goto L1b8
            r13 = r7
            java.lang.Double r13 = (java.lang.Double) r13
            double r13 = r13.doubleValue()
            long r13 = java.lang.Double.doubleToRawLongBits(r13)
            r16 = 0
            int r13 = (r13 > r16 ? 1 : (r13 == r16 ? 0 : -1))
            if (r13 == 0) goto Le4
            goto L1fa
        L1b8:
            boolean r13 = r7 instanceof java.lang.String
            if (r13 == 0) goto L1c3
            java.lang.String r13 = ""
            boolean r13 = r7.equals(r13)
            goto L1cd
        L1c3:
            boolean r13 = r7 instanceof com.google.android.gms.internal.cast.AbstractC4502s6
            if (r13 == 0) goto L1d0
            com.google.android.gms.internal.cast.r6 r13 = com.google.android.gms.internal.cast.AbstractC4502s6.f53286b
            boolean r13 = r7.equals(r13)
        L1cd:
            if (r13 != 0) goto Le4
            goto L1fa
        L1d0:
            boolean r13 = r7 instanceof com.google.android.gms.internal.cast.i7
            if (r13 == 0) goto L1de
            r13 = r7
            com.google.android.gms.internal.cast.i7 r13 = (com.google.android.gms.internal.cast.i7) r13
            com.google.android.gms.internal.cast.K6 r13 = r13.o()
            if (r7 == r13) goto Le4
            goto L1fa
        L1de:
            boolean r13 = r7 instanceof java.lang.Enum
            if (r13 == 0) goto L1fa
            r13 = r7
            java.lang.Enum r13 = (java.lang.Enum) r13
            int r13 = r13.ordinal()
            if (r13 == 0) goto Le4
            goto L1fa
        L1ec:
            java.lang.Object[] r14 = new java.lang.Object[r8]
            java.lang.Object r13 = com.google.android.gms.internal.cast.K6.k(r13, r0, r14)
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 == 0) goto Le4
        L1fa:
            a(r2, r7, r9, r1)
            goto Le4
        L1ff:
            boolean r1 = r0 instanceof com.google.android.gms.internal.cast.I6
            if (r1 == 0) goto L220
            com.google.android.gms.internal.cast.I6 r0 = (com.google.android.gms.internal.cast.I6) r0
            com.google.android.gms.internal.cast.C6 r0 = r0.zzb
            java.util.Iterator r0 = r0.b()
            boolean r1 = r0.hasNext()
            if (r1 != 0) goto L212
            goto L220
        L212:
            java.lang.Object r0 = r0.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r0 = r0.getKey()
            com.google.android.gms.internal.cast.J6 r0 = (com.google.android.gms.internal.cast.J6) r0
            r0 = 0
            throw r0
        L220:
            return
    }

    public static void c(int r3, java.lang.StringBuilder r4) {
        L0:
            if (r3 <= 0) goto L10
            r0 = 80
            if (r3 <= r0) goto L7
            goto L8
        L7:
            r0 = r3
        L8:
            char[] r1 = com.google.android.gms.internal.cast.k7.f53184a
            r2 = 0
            r4.append(r1, r2, r0)
            int r3 = r3 - r0
            goto L0
        L10:
            return
    }
}
