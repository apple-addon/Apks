package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f53985a = null;

    static {
            r0 = 80
            char[] r0 = new char[r0]
            com.google.android.gms.internal.play_billing.N1.f53985a = r0
            r1 = 32
            java.util.Arrays.fill(r0, r1)
            return
    }

    public static void a(int r6, java.lang.Object r7, java.lang.String r8, java.lang.StringBuilder r9) {
            boolean r0 = r7 instanceof java.util.List
            if (r0 == 0) goto L18
            java.util.List r7 = (java.util.List) r7
            java.util.Iterator r7 = r7.iterator()
        La:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L36
            java.lang.Object r0 = r7.next()
            a(r6, r0, r8, r9)
            goto La
        L18:
            boolean r0 = r7 instanceof java.util.Map
            if (r0 == 0) goto L37
            java.util.Map r7 = (java.util.Map) r7
            java.util.Set r7 = r7.entrySet()
            java.util.Iterator r7 = r7.iterator()
        L26:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L36
            java.lang.Object r0 = r7.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            a(r6, r0, r8, r9)
            goto L26
        L36:
            return
        L37:
            r0 = 10
            r9.append(r0)
            b(r6, r9)
            boolean r0 = r8.isEmpty()
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L7b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            char r3 = r8.charAt(r2)
            char r3 = java.lang.Character.toLowerCase(r3)
            r0.append(r3)
            r3 = r1
        L58:
            int r4 = r8.length()
            if (r3 >= r4) goto L77
            char r4 = r8.charAt(r3)
            boolean r5 = java.lang.Character.isUpperCase(r4)
            if (r5 == 0) goto L6d
            java.lang.String r5 = "_"
            r0.append(r5)
        L6d:
            char r4 = java.lang.Character.toLowerCase(r4)
            r0.append(r4)
            int r3 = r3 + 1
            goto L58
        L77:
            java.lang.String r8 = r0.toString()
        L7b:
            r9.append(r8)
            boolean r8 = r7 instanceof java.lang.String
            java.lang.String r0 = ": \""
            r3 = 34
            if (r8 == 0) goto Le6
            r9.append(r0)
            java.lang.String r7 = (java.lang.String) r7
            r6 = r2
            r8 = r6
            r0 = r8
        L8e:
            int r4 = r7.length()
            if (r2 >= r4) goto Lbf
            char r4 = r7.charAt(r2)
            r5 = 32
            if (r4 < r5) goto Lb4
            r5 = 126(0x7e, float:1.77E-43)
            if (r4 <= r5) goto La1
            goto Lb4
        La1:
            if (r4 == r3) goto Lb0
            r5 = 39
            if (r4 == r5) goto Lae
            r5 = 92
            if (r4 == r5) goto Lac
            goto Lb1
        Lac:
            r6 = r1
            goto Lb1
        Lae:
            r8 = r1
            goto Lb1
        Lb0:
            r0 = r1
        Lb1:
            int r2 = r2 + 1
            goto L8e
        Lb4:
            java.nio.charset.Charset r6 = java.nio.charset.StandardCharsets.UTF_8
            byte[] r6 = r7.getBytes(r6)
            java.lang.String r6 = Gj.p.j(r6)
            goto Ldf
        Lbf:
            if (r6 == 0) goto Lc9
            java.lang.String r6 = "\\"
            java.lang.String r1 = "\\\\"
            java.lang.String r7 = r7.replace(r6, r1)
        Lc9:
            if (r8 == 0) goto Ld4
            java.lang.String r6 = "'"
            java.lang.String r8 = "\\'"
            java.lang.String r6 = r7.replace(r6, r8)
            goto Ld5
        Ld4:
            r6 = r7
        Ld5:
            if (r0 == 0) goto Ldf
            java.lang.String r7 = "\""
            java.lang.String r8 = "\\\""
            java.lang.String r6 = r6.replace(r7, r8)
        Ldf:
            r9.append(r6)
            r9.append(r3)
            return
        Le6:
            boolean r8 = r7 instanceof com.google.android.gms.internal.play_billing.U0
            if (r8 == 0) goto L109
            r9.append(r0)
            com.google.android.gms.internal.play_billing.U0 r7 = (com.google.android.gms.internal.play_billing.U0) r7
            int r6 = r7.f()
            if (r6 != 0) goto Lf8
            byte[] r6 = com.google.android.gms.internal.play_billing.C4825v1.f54174a
            goto Lfe
        Lf8:
            byte[] r8 = new byte[r6]
            r7.n(r6, r8)
            r6 = r8
        Lfe:
            java.lang.String r6 = Gj.p.j(r6)
            r9.append(r6)
            r9.append(r3)
            return
        L109:
            boolean r8 = r7 instanceof com.google.android.gms.internal.play_billing.AbstractC4802p1
            java.lang.String r0 = "}"
            java.lang.String r1 = "\n"
            java.lang.String r2 = " {"
            if (r8 == 0) goto L127
            int r8 = r6 + 2
            r9.append(r2)
            com.google.android.gms.internal.play_billing.p1 r7 = (com.google.android.gms.internal.play_billing.AbstractC4802p1) r7
            c(r7, r9, r8)
            r9.append(r1)
            b(r6, r9)
            r9.append(r0)
            return
        L127:
            boolean r8 = r7 instanceof java.util.Map.Entry
            if (r8 == 0) goto L14e
            int r8 = r6 + 2
            r9.append(r2)
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7
            java.lang.Object r2 = r7.getKey()
            java.lang.String r3 = "key"
            a(r8, r2, r3, r9)
            java.lang.Object r7 = r7.getValue()
            java.lang.String r2 = "value"
            a(r8, r7, r2, r9)
            r9.append(r1)
            b(r6, r9)
            r9.append(r0)
            return
        L14e:
            java.lang.String r6 = ": "
            r9.append(r6)
            r9.append(r7)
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
            char[] r1 = com.google.android.gms.internal.play_billing.N1.f53985a
            r2 = 0
            r4.append(r1, r2, r0)
            int r3 = r3 - r0
            goto L0
        L10:
            return
    }

    public static void c(com.google.android.gms.internal.play_billing.AbstractC4802p1 r19, java.lang.StringBuilder r20, int r21) {
            r0 = r19
            r1 = r20
            r2 = r21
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
            if (r7 == 0) goto L206
            java.lang.Object r7 = r6.next()
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7
            java.lang.Object r9 = r7.getKey()
            java.lang.String r9 = (java.lang.String) r9
            java.lang.String r9 = r9.substring(r13)
            java.lang.String r14 = "List"
            boolean r15 = r9.endsWith(r14)
            if (r15 == 0) goto Le9
            java.lang.String r15 = "OrBuilderList"
            boolean r15 = r9.endsWith(r15)
            if (r15 != 0) goto Le9
            boolean r14 = r9.equals(r14)
            if (r14 != 0) goto Le9
            java.lang.Object r14 = r7.getValue()
            java.lang.reflect.Method r14 = (java.lang.reflect.Method) r14
            if (r14 == 0) goto Le9
            java.lang.Class r15 = r14.getReturnType()
            r16 = r13
            java.lang.Class<java.util.List> r13 = java.util.List.class
            boolean r13 = r15.equals(r13)
            if (r13 == 0) goto Leb
            int r7 = r9.length()
            int r7 = r7 + (-4)
            java.lang.String r7 = r9.substring(r8, r7)
            java.lang.Object[] r9 = new java.lang.Object[r8]
            java.lang.Object r9 = com.google.android.gms.internal.play_billing.AbstractC4802p1.r(r14, r0, r9)
            a(r2, r9, r7, r1)
        Le6:
            r13 = r16
            goto L91
        Le9:
            r16 = r13
        Leb:
            java.lang.String r13 = "Map"
            boolean r14 = r9.endsWith(r13)
            if (r14 == 0) goto L133
            boolean r13 = r9.equals(r13)
            if (r13 != 0) goto L133
            java.lang.Object r13 = r7.getValue()
            java.lang.reflect.Method r13 = (java.lang.reflect.Method) r13
            if (r13 == 0) goto L133
            java.lang.Class r14 = r13.getReturnType()
            java.lang.Class<java.util.Map> r15 = java.util.Map.class
            boolean r14 = r14.equals(r15)
            if (r14 == 0) goto L133
            java.lang.Class<java.lang.Deprecated> r14 = java.lang.Deprecated.class
            boolean r14 = r13.isAnnotationPresent(r14)
            if (r14 != 0) goto L133
            int r14 = r13.getModifiers()
            boolean r14 = java.lang.reflect.Modifier.isPublic(r14)
            if (r14 == 0) goto L133
            int r7 = r9.length()
            int r7 = r7 + (-3)
            java.lang.String r7 = r9.substring(r8, r7)
            java.lang.Object[] r9 = new java.lang.Object[r8]
            java.lang.Object r9 = com.google.android.gms.internal.play_billing.AbstractC4802p1.r(r13, r0, r9)
            a(r2, r9, r7, r1)
            goto Le6
        L133:
            java.lang.String r13 = r12.concat(r9)
            boolean r13 = r3.contains(r13)
            if (r13 == 0) goto Le6
            java.lang.String r13 = "Bytes"
            boolean r13 = r9.endsWith(r13)
            if (r13 == 0) goto L15d
            int r13 = r9.length()
            int r13 = r13 + (-5)
            java.lang.String r13 = r9.substring(r8, r13)
            java.lang.String r13 = java.lang.String.valueOf(r13)
            java.lang.String r13 = r10.concat(r13)
            boolean r13 = r5.containsKey(r13)
            if (r13 != 0) goto Le6
        L15d:
            java.lang.Object r7 = r7.getValue()
            java.lang.reflect.Method r7 = (java.lang.reflect.Method) r7
            java.lang.String r13 = r11.concat(r9)
            java.lang.Object r13 = r4.get(r13)
            java.lang.reflect.Method r13 = (java.lang.reflect.Method) r13
            if (r7 == 0) goto Le6
            java.lang.Object[] r14 = new java.lang.Object[r8]
            java.lang.Object r7 = com.google.android.gms.internal.play_billing.AbstractC4802p1.r(r7, r0, r14)
            if (r13 != 0) goto L1f3
            boolean r13 = r7 instanceof java.lang.Boolean
            if (r13 == 0) goto L187
            r13 = r7
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 != 0) goto L1f1
        L184:
            r13 = r8
            goto L1ff
        L187:
            boolean r13 = r7 instanceof java.lang.Integer
            if (r13 == 0) goto L195
            r13 = r7
            java.lang.Integer r13 = (java.lang.Integer) r13
            int r13 = r13.intValue()
            if (r13 != 0) goto L1f1
            goto L184
        L195:
            boolean r13 = r7 instanceof java.lang.Float
            if (r13 == 0) goto L1a7
            r13 = r7
            java.lang.Float r13 = (java.lang.Float) r13
            float r13 = r13.floatValue()
            int r13 = java.lang.Float.floatToRawIntBits(r13)
            if (r13 != 0) goto L1f1
            goto L184
        L1a7:
            boolean r13 = r7 instanceof java.lang.Double
            if (r13 == 0) goto L1bd
            r13 = r7
            java.lang.Double r13 = (java.lang.Double) r13
            double r13 = r13.doubleValue()
            long r13 = java.lang.Double.doubleToRawLongBits(r13)
            r17 = 0
            int r13 = (r13 > r17 ? 1 : (r13 == r17 ? 0 : -1))
            if (r13 != 0) goto L1f1
            goto L184
        L1bd:
            boolean r13 = r7 instanceof java.lang.String
            if (r13 == 0) goto L1c8
            java.lang.String r13 = ""
            boolean r13 = r7.equals(r13)
            goto L1d2
        L1c8:
            boolean r13 = r7 instanceof com.google.android.gms.internal.play_billing.U0
            if (r13 == 0) goto L1d5
            com.google.android.gms.internal.play_billing.T0 r13 = com.google.android.gms.internal.play_billing.U0.f54039b
            boolean r13 = r7.equals(r13)
        L1d2:
            if (r13 == 0) goto L1f1
            goto L184
        L1d5:
            boolean r13 = r7 instanceof com.google.android.gms.internal.play_billing.L1
            if (r13 == 0) goto L1e3
            r13 = r7
            com.google.android.gms.internal.play_billing.L1 r13 = (com.google.android.gms.internal.play_billing.L1) r13
            com.google.android.gms.internal.play_billing.p1 r13 = r13.k()
            if (r7 != r13) goto L1f1
            goto L184
        L1e3:
            boolean r13 = r7 instanceof java.lang.Enum
            if (r13 == 0) goto L1f1
            r13 = r7
            java.lang.Enum r13 = (java.lang.Enum) r13
            int r13 = r13.ordinal()
            if (r13 != 0) goto L1f1
            goto L184
        L1f1:
            r13 = 1
            goto L1ff
        L1f3:
            java.lang.Object[] r14 = new java.lang.Object[r8]
            java.lang.Object r13 = com.google.android.gms.internal.play_billing.AbstractC4802p1.r(r13, r0, r14)
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
        L1ff:
            if (r13 == 0) goto Le6
            a(r2, r7, r9, r1)
            goto Le6
        L206:
            r16 = r13
            boolean r3 = r0 instanceof com.google.android.gms.internal.play_billing.AbstractC4790m1
            if (r3 == 0) goto L22a
            r3 = r0
            com.google.android.gms.internal.play_billing.m1 r3 = (com.google.android.gms.internal.play_billing.AbstractC4790m1) r3
            com.google.android.gms.internal.play_billing.h1 r3 = r3.zzb
            java.util.Iterator r3 = r3.b()
            boolean r4 = r3.hasNext()
            if (r4 != 0) goto L21c
            goto L22a
        L21c:
            java.lang.Object r0 = r3.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r0 = r0.getKey()
            com.google.android.gms.internal.play_billing.n1 r0 = (com.google.android.gms.internal.play_billing.C4794n1) r0
            r0 = 0
            throw r0
        L22a:
            com.google.android.gms.internal.play_billing.f2 r0 = r0.zzc
            if (r0 == 0) goto L246
        L22e:
            int r3 = r0.f54102a
            if (r8 >= r3) goto L246
            int[] r3 = r0.f54103b
            r3 = r3[r8]
            int r3 = r3 >>> 3
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.Object[] r4 = r0.f54104c
            r4 = r4[r8]
            a(r2, r4, r3, r1)
            int r8 = r8 + 1
            goto L22e
        L246:
            return
    }
}
