package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class S {
    public static final java.lang.String a(java.lang.String r4) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 0
        L6:
            int r2 = r4.length()
            if (r1 >= r2) goto L25
            char r2 = r4.charAt(r1)
            boolean r3 = java.lang.Character.isUpperCase(r2)
            if (r3 == 0) goto L1b
            java.lang.String r3 = "_"
            r0.append(r3)
        L1b:
            char r2 = java.lang.Character.toLowerCase(r2)
            r0.append(r2)
            int r1 = r1 + 1
            goto L6
        L25:
            java.lang.String r4 = r0.toString()
            return r4
    }

    public static final void b(int r6, java.lang.Object r7, java.lang.String r8, java.lang.StringBuilder r9) {
            boolean r0 = r7 instanceof java.util.List
            if (r0 == 0) goto L18
            java.util.List r7 = (java.util.List) r7
            java.util.Iterator r7 = r7.iterator()
        La:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L36
            java.lang.Object r0 = r7.next()
            b(r6, r0, r8, r9)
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
            b(r6, r0, r8, r9)
            goto L26
        L36:
            return
        L37:
            r0 = 10
            r9.append(r0)
            r0 = 0
            r1 = r0
        L3e:
            r2 = 32
            if (r1 >= r6) goto L48
            r9.append(r2)
            int r1 = r1 + 1
            goto L3e
        L48:
            r9.append(r8)
            boolean r8 = r7 instanceof java.lang.String
            r1 = 34
            java.lang.String r3 = ": \""
            if (r8 == 0) goto L70
            r9.append(r3)
            java.lang.String r7 = (java.lang.String) r7
            com.google.crypto.tink.shaded.protobuf.h$f r6 = com.google.crypto.tink.shaded.protobuf.AbstractC4857h.f55442b
            com.google.crypto.tink.shaded.protobuf.h$f r6 = new com.google.crypto.tink.shaded.protobuf.h$f
            java.nio.charset.Charset r8 = com.google.crypto.tink.shaded.protobuf.C4873y.f55538a
            byte[] r7 = r7.getBytes(r8)
            r6.<init>(r7)
            java.lang.String r6 = D0.n.c(r6)
            r9.append(r6)
            r9.append(r1)
            return
        L70:
            boolean r8 = r7 instanceof com.google.crypto.tink.shaded.protobuf.AbstractC4857h
            if (r8 == 0) goto L84
            r9.append(r3)
            com.google.crypto.tink.shaded.protobuf.h r7 = (com.google.crypto.tink.shaded.protobuf.AbstractC4857h) r7
            java.lang.String r6 = D0.n.c(r7)
            r9.append(r6)
            r9.append(r1)
            return
        L84:
            boolean r8 = r7 instanceof com.google.crypto.tink.shaded.protobuf.AbstractC4871w
            java.lang.String r1 = "}"
            java.lang.String r3 = "\n"
            java.lang.String r4 = " {"
            if (r8 == 0) goto La7
            r9.append(r4)
            com.google.crypto.tink.shaded.protobuf.w r7 = (com.google.crypto.tink.shaded.protobuf.AbstractC4871w) r7
            int r8 = r6 + 2
            c(r7, r9, r8)
            r9.append(r3)
        L9b:
            if (r0 >= r6) goto La3
            r9.append(r2)
            int r0 = r0 + 1
            goto L9b
        La3:
            r9.append(r1)
            return
        La7:
            boolean r8 = r7 instanceof java.util.Map.Entry
            if (r8 == 0) goto Ld3
            r9.append(r4)
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7
            int r8 = r6 + 2
            java.lang.Object r4 = r7.getKey()
            java.lang.String r5 = "key"
            b(r8, r4, r5, r9)
            java.lang.String r4 = "value"
            java.lang.Object r7 = r7.getValue()
            b(r8, r7, r4, r9)
            r9.append(r3)
        Lc7:
            if (r0 >= r6) goto Lcf
            r9.append(r2)
            int r0 = r0 + 1
            goto Lc7
        Lcf:
            r9.append(r1)
            return
        Ld3:
            java.lang.String r6 = ": "
            r9.append(r6)
            java.lang.String r6 = r7.toString()
            r9.append(r6)
            return
    }

    public static void c(com.google.crypto.tink.shaded.protobuf.AbstractC4871w r13, java.lang.StringBuilder r14, int r15) {
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.util.TreeSet r2 = new java.util.TreeSet
            r2.<init>()
            java.lang.Class r3 = r13.getClass()
            java.lang.reflect.Method[] r3 = r3.getDeclaredMethods()
            int r4 = r3.length
            r5 = 0
            r6 = r5
        L1a:
            java.lang.String r7 = "get"
            if (r6 >= r4) goto L49
            r8 = r3[r6]
            java.lang.String r9 = r8.getName()
            r1.put(r9, r8)
            java.lang.Class[] r9 = r8.getParameterTypes()
            int r9 = r9.length
            if (r9 != 0) goto L46
            java.lang.String r9 = r8.getName()
            r0.put(r9, r8)
            java.lang.String r9 = r8.getName()
            boolean r7 = r9.startsWith(r7)
            if (r7 == 0) goto L46
            java.lang.String r7 = r8.getName()
            r2.add(r7)
        L46:
            int r6 = r6 + 1
            goto L1a
        L49:
            java.util.Iterator r2 = r2.iterator()
        L4d:
            boolean r3 = r2.hasNext()
            r4 = 3
            if (r3 == 0) goto L224
            java.lang.Object r3 = r2.next()
            java.lang.String r3 = (java.lang.String) r3
            boolean r6 = r3.startsWith(r7)
            if (r6 == 0) goto L65
            java.lang.String r6 = r3.substring(r4)
            goto L66
        L65:
            r6 = r3
        L66:
            java.lang.String r8 = "List"
            boolean r9 = r6.endsWith(r8)
            r10 = 1
            if (r9 == 0) goto Lc0
            java.lang.String r9 = "OrBuilderList"
            boolean r9 = r6.endsWith(r9)
            if (r9 != 0) goto Lc0
            boolean r8 = r6.equals(r8)
            if (r8 != 0) goto Lc0
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = r6.substring(r5, r10)
            java.lang.String r9 = r9.toLowerCase()
            r8.append(r9)
            int r9 = r6.length()
            int r9 = r9 + (-4)
            java.lang.String r9 = r6.substring(r10, r9)
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            java.lang.Object r9 = r0.get(r3)
            java.lang.reflect.Method r9 = (java.lang.reflect.Method) r9
            if (r9 == 0) goto Lc0
            java.lang.Class r11 = r9.getReturnType()
            java.lang.Class<java.util.List> r12 = java.util.List.class
            boolean r11 = r11.equals(r12)
            if (r11 == 0) goto Lc0
            java.lang.String r3 = a(r8)
            java.lang.Object[] r4 = new java.lang.Object[r5]
            java.lang.Object r4 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.k(r9, r13, r4)
            b(r15, r4, r3, r14)
            goto L4d
        Lc0:
            java.lang.String r8 = "Map"
            boolean r9 = r6.endsWith(r8)
            if (r9 == 0) goto L123
            boolean r8 = r6.equals(r8)
            if (r8 != 0) goto L123
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = r6.substring(r5, r10)
            java.lang.String r9 = r9.toLowerCase()
            r8.append(r9)
            int r9 = r6.length()
            int r9 = r9 - r4
            java.lang.String r4 = r6.substring(r10, r9)
            r8.append(r4)
            java.lang.String r4 = r8.toString()
            java.lang.Object r3 = r0.get(r3)
            java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3
            if (r3 == 0) goto L123
            java.lang.Class r8 = r3.getReturnType()
            java.lang.Class<java.util.Map> r9 = java.util.Map.class
            boolean r8 = r8.equals(r9)
            if (r8 == 0) goto L123
            java.lang.Class<java.lang.Deprecated> r8 = java.lang.Deprecated.class
            boolean r8 = r3.isAnnotationPresent(r8)
            if (r8 != 0) goto L123
            int r8 = r3.getModifiers()
            boolean r8 = java.lang.reflect.Modifier.isPublic(r8)
            if (r8 == 0) goto L123
            java.lang.String r4 = a(r4)
            java.lang.Object[] r6 = new java.lang.Object[r5]
            java.lang.Object r3 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.k(r3, r13, r6)
            b(r15, r3, r4, r14)
            goto L4d
        L123:
            java.lang.String r3 = "set"
            java.lang.String r3 = r3.concat(r6)
            java.lang.Object r3 = r1.get(r3)
            java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3
            if (r3 != 0) goto L133
            goto L4d
        L133:
            java.lang.String r3 = "Bytes"
            boolean r3 = r6.endsWith(r3)
            if (r3 == 0) goto L159
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r7)
            int r4 = r6.length()
            int r4 = r4 + (-5)
            java.lang.String r4 = r6.substring(r5, r4)
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            boolean r3 = r0.containsKey(r3)
            if (r3 == 0) goto L159
            goto L4d
        L159:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = r6.substring(r5, r10)
            java.lang.String r4 = r4.toLowerCase()
            r3.append(r4)
            java.lang.String r4 = r6.substring(r10)
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.String r4 = r7.concat(r6)
            java.lang.Object r4 = r0.get(r4)
            java.lang.reflect.Method r4 = (java.lang.reflect.Method) r4
            java.lang.String r8 = "has"
            java.lang.String r6 = r8.concat(r6)
            java.lang.Object r6 = r0.get(r6)
            java.lang.reflect.Method r6 = (java.lang.reflect.Method) r6
            if (r4 == 0) goto L4d
            java.lang.Object[] r8 = new java.lang.Object[r5]
            java.lang.Object r4 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.k(r4, r13, r8)
            if (r6 != 0) goto L20d
            boolean r6 = r4 instanceof java.lang.Boolean
            if (r6 == 0) goto L1a2
            r6 = r4
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            r6 = r6 ^ r10
            goto L208
        L1a2:
            boolean r6 = r4 instanceof java.lang.Integer
            if (r6 == 0) goto L1b3
            r6 = r4
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            if (r6 != 0) goto L1b1
        L1af:
            r6 = r10
            goto L208
        L1b1:
            r6 = r5
            goto L208
        L1b3:
            boolean r6 = r4 instanceof java.lang.Float
            if (r6 == 0) goto L1c4
            r6 = r4
            java.lang.Float r6 = (java.lang.Float) r6
            float r6 = r6.floatValue()
            r8 = 0
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 != 0) goto L1b1
            goto L1af
        L1c4:
            boolean r6 = r4 instanceof java.lang.Double
            if (r6 == 0) goto L1d6
            r6 = r4
            java.lang.Double r6 = (java.lang.Double) r6
            double r8 = r6.doubleValue()
            r11 = 0
            int r6 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r6 != 0) goto L1b1
            goto L1af
        L1d6:
            boolean r6 = r4 instanceof java.lang.String
            if (r6 == 0) goto L1e1
            java.lang.String r6 = ""
            boolean r6 = r4.equals(r6)
            goto L208
        L1e1:
            boolean r6 = r4 instanceof com.google.crypto.tink.shaded.protobuf.AbstractC4857h
            if (r6 == 0) goto L1ec
            com.google.crypto.tink.shaded.protobuf.h$f r6 = com.google.crypto.tink.shaded.protobuf.AbstractC4857h.f55442b
            boolean r6 = r4.equals(r6)
            goto L208
        L1ec:
            boolean r6 = r4 instanceof com.google.crypto.tink.shaded.protobuf.P
            if (r6 == 0) goto L1fa
            r6 = r4
            com.google.crypto.tink.shaded.protobuf.P r6 = (com.google.crypto.tink.shaded.protobuf.P) r6
            com.google.crypto.tink.shaded.protobuf.w r6 = r6.a()
            if (r4 != r6) goto L1b1
            goto L1af
        L1fa:
            boolean r6 = r4 instanceof java.lang.Enum
            if (r6 == 0) goto L1b1
            r6 = r4
            java.lang.Enum r6 = (java.lang.Enum) r6
            int r6 = r6.ordinal()
            if (r6 != 0) goto L1b1
            goto L1af
        L208:
            if (r6 != 0) goto L20b
            goto L219
        L20b:
            r10 = r5
            goto L219
        L20d:
            java.lang.Object[] r8 = new java.lang.Object[r5]
            java.lang.Object r6 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.k(r6, r13, r8)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r10 = r6.booleanValue()
        L219:
            if (r10 == 0) goto L4d
            java.lang.String r3 = a(r3)
            b(r15, r4, r3, r14)
            goto L4d
        L224:
            boolean r0 = r13 instanceof com.google.crypto.tink.shaded.protobuf.AbstractC4871w.c
            if (r0 == 0) goto L250
            r0 = r13
            com.google.crypto.tink.shaded.protobuf.w$c r0 = (com.google.crypto.tink.shaded.protobuf.AbstractC4871w.c) r0
            com.google.crypto.tink.shaded.protobuf.s<com.google.crypto.tink.shaded.protobuf.w$d> r0 = r0.extensions
            java.util.Iterator r0 = r0.f()
        L231:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L250
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            com.google.crypto.tink.shaded.protobuf.w$d r2 = (com.google.crypto.tink.shaded.protobuf.AbstractC4871w.d) r2
            r2.getClass()
            java.lang.String r2 = "[0]"
            java.lang.Object r1 = r1.getValue()
            b(r15, r1, r2, r14)
            goto L231
        L250:
            com.google.crypto.tink.shaded.protobuf.m0 r13 = r13.unknownFields
            if (r13 == 0) goto L26b
        L254:
            int r0 = r13.f55494a
            if (r5 >= r0) goto L26b
            int[] r0 = r13.f55495b
            r0 = r0[r5]
            int r0 = r0 >>> r4
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.Object[] r1 = r13.f55496c
            r1 = r1[r5]
            b(r15, r1, r0, r14)
            int r5 = r5 + 1
            goto L254
        L26b:
            return
    }
}
