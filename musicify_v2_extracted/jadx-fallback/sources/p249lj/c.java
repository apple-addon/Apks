package p249lj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum c extends java.lang.Enum<p249lj.c> {
    private static final /* synthetic */ p249lj.c[] $VALUES = null;
    public static final p249lj.c BOOLEAN = null;
    public static final p249lj.c BYTE = null;
    public static final p249lj.c CHAR = null;
    public static final p249lj.c DOUBLE = null;
    public static final p249lj.c FLOAT = null;
    public static final p249lj.c INT = null;
    public static final p249lj.c LONG = null;
    private static final java.util.Map<java.lang.String, java.lang.String> OWNER_TO_BOXING_METHOD_DESCRIPTOR = null;
    public static final p249lj.c SHORT = null;
    private static final java.util.Map<java.lang.String, p249lj.c> TYPE_BY_DESC = null;
    private static final java.util.Map<java.lang.String, p249lj.c> TYPE_BY_NAME = null;
    private static final java.util.Map<Bi.p, p249lj.c> TYPE_BY_PRIMITIVE_TYPE = null;
    private static final java.util.Set<java.lang.String> WRAPPER_CLASS_INTERNAL_NAMES = null;
    private final java.lang.String desc;
    private final java.lang.String name;
    private final Bi.p primitiveType;
    private final p087dj.c wrapperFqName;

    static {
            lj.c r0 = new lj.c
            Bi.p r3 = Bi.p.BOOLEAN
            java.lang.String r5 = "Z"
            java.lang.String r6 = "java.lang.Boolean"
            java.lang.String r1 = "BOOLEAN"
            r2 = 0
            java.lang.String r4 = "boolean"
            r0.<init>(r1, r2, r3, r4, r5, r6)
            p249lj.c.BOOLEAN = r0
            lj.c r1 = new lj.c
            Bi.p r4 = Bi.p.CHAR
            java.lang.String r6 = "C"
            java.lang.String r7 = "java.lang.Character"
            java.lang.String r2 = "CHAR"
            r3 = 1
            java.lang.String r5 = "char"
            r1.<init>(r2, r3, r4, r5, r6, r7)
            p249lj.c.CHAR = r1
            lj.c r2 = new lj.c
            Bi.p r5 = Bi.p.BYTE
            java.lang.String r7 = "B"
            java.lang.String r8 = "java.lang.Byte"
            java.lang.String r3 = "BYTE"
            r4 = 2
            java.lang.String r6 = "byte"
            r2.<init>(r3, r4, r5, r6, r7, r8)
            p249lj.c.BYTE = r2
            lj.c r3 = new lj.c
            Bi.p r6 = Bi.p.SHORT
            java.lang.String r8 = "S"
            java.lang.String r9 = "java.lang.Short"
            java.lang.String r4 = "SHORT"
            r5 = 3
            java.lang.String r7 = "short"
            r3.<init>(r4, r5, r6, r7, r8, r9)
            p249lj.c.SHORT = r3
            lj.c r4 = new lj.c
            Bi.p r7 = Bi.p.INT
            java.lang.String r9 = "I"
            java.lang.String r10 = "java.lang.Integer"
            java.lang.String r5 = "INT"
            r6 = 4
            java.lang.String r8 = "int"
            r4.<init>(r5, r6, r7, r8, r9, r10)
            p249lj.c.INT = r4
            lj.c r5 = new lj.c
            Bi.p r8 = Bi.p.FLOAT
            java.lang.String r10 = "F"
            java.lang.String r11 = "java.lang.Float"
            java.lang.String r6 = "FLOAT"
            r7 = 5
            java.lang.String r9 = "float"
            r5.<init>(r6, r7, r8, r9, r10, r11)
            p249lj.c.FLOAT = r5
            lj.c r6 = new lj.c
            Bi.p r9 = Bi.p.LONG
            java.lang.String r11 = "J"
            java.lang.String r12 = "java.lang.Long"
            java.lang.String r7 = "LONG"
            r8 = 6
            java.lang.String r10 = "long"
            r6.<init>(r7, r8, r9, r10, r11, r12)
            p249lj.c.LONG = r6
            lj.c r7 = new lj.c
            Bi.p r10 = Bi.p.DOUBLE
            java.lang.String r12 = "D"
            java.lang.String r13 = "java.lang.Double"
            java.lang.String r8 = "DOUBLE"
            r9 = 7
            java.lang.String r11 = "double"
            r7.<init>(r8, r9, r10, r11, r12, r13)
            p249lj.c.DOUBLE = r7
            lj.c[] r0 = new p249lj.c[]{r0, r1, r2, r3, r4, r5, r6, r7}
            p249lj.c.$VALUES = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            p249lj.c.TYPE_BY_NAME = r0
            java.util.EnumMap r0 = new java.util.EnumMap
            java.lang.Class<Bi.p> r1 = Bi.p.class
            r0.<init>(r1)
            p249lj.c.TYPE_BY_PRIMITIVE_TYPE = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            p249lj.c.TYPE_BY_DESC = r0
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            p249lj.c.WRAPPER_CLASS_INTERNAL_NAMES = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            p249lj.c.OWNER_TO_BOXING_METHOD_DESCRIPTOR = r0
            lj.c[] r0 = values()
            int r1 = r0.length
            r2 = 0
        Lc1:
            if (r2 >= r1) goto L10c
            r3 = r0[r2]
            java.util.Map<java.lang.String, lj.c> r4 = p249lj.c.TYPE_BY_NAME
            java.lang.String r5 = r3.o()
            r4.put(r5, r3)
            java.util.Map<Bi.p, lj.c> r4 = p249lj.c.TYPE_BY_PRIMITIVE_TYPE
            Bi.p r5 = r3.p()
            r4.put(r5, r3)
            java.util.Map<java.lang.String, lj.c> r4 = p249lj.c.TYPE_BY_DESC
            java.lang.String r5 = r3.n()
            r4.put(r5, r3)
            dj.c r4 = r3.wrapperFqName
            dj.d r4 = r4.f56897a
            java.lang.String r4 = r4.f56900a
            r5 = 46
            r6 = 47
            java.lang.String r4 = r4.replace(r5, r6)
            java.util.Set<java.lang.String> r5 = p249lj.c.WRAPPER_CLASS_INTERNAL_NAMES
            r5.add(r4)
            java.util.Map<java.lang.String, java.lang.String> r5 = p249lj.c.OWNER_TO_BOXING_METHOD_DESCRIPTOR
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "("
            r6.<init>(r7)
            java.lang.String r3 = r3.desc
            java.lang.String r7 = ")L"
            java.lang.String r8 = ";"
            java.lang.String r3 = I3.C1283d.e(r6, r3, r7, r4, r8)
            r5.put(r4, r3)
            int r2 = r2 + 1
            goto Lc1
        L10c:
            return
    }

    public c(java.lang.String r1, int r2, Bi.p r3, java.lang.String r4, java.lang.String r5, java.lang.String r6) {
            r0 = this;
            if (r3 == 0) goto L13
            r0.<init>(r1, r2)
            r0.primitiveType = r3
            r0.name = r4
            r0.desc = r5
            dj.c r1 = new dj.c
            r1.<init>(r6)
            r0.wrapperFqName = r1
            return
        L13:
            r0 = 8
            a(r0)
            r0 = 0
            throw r0
    }

    public static /* synthetic */ void a(int r8) {
            r0 = 6
            r1 = 4
            if (r8 == r1) goto Lc
            if (r8 == r0) goto Lc
            switch(r8) {
                case 12: goto Lc;
                case 13: goto Lc;
                case 14: goto Lc;
                case 15: goto Lc;
                default: goto L9;
            }
        L9:
            java.lang.String r2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            goto Le
        Lc:
            java.lang.String r2 = "@NotNull method %s.%s must not return null"
        Le:
            r3 = 2
            if (r8 == r1) goto L18
            if (r8 == r0) goto L18
            switch(r8) {
                case 12: goto L18;
                case 13: goto L18;
                case 14: goto L18;
                case 15: goto L18;
                default: goto L16;
            }
        L16:
            r4 = 3
            goto L19
        L18:
            r4 = r3
        L19:
            java.lang.Object[] r4 = new java.lang.Object[r4]
            java.lang.String r5 = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType"
            r6 = 0
            switch(r8) {
                case 1: goto L47;
                case 2: goto L42;
                case 3: goto L3d;
                case 4: goto L3a;
                case 5: goto L35;
                case 6: goto L3a;
                case 7: goto L30;
                case 8: goto L2b;
                case 9: goto L3d;
                case 10: goto L30;
                case 11: goto L26;
                case 12: goto L3a;
                case 13: goto L3a;
                case 14: goto L3a;
                case 15: goto L3a;
                default: goto L21;
            }
        L21:
            java.lang.String r7 = "internalName"
            r4[r6] = r7
            goto L4b
        L26:
            java.lang.String r7 = "wrapperClassName"
            r4[r6] = r7
            goto L4b
        L2b:
            java.lang.String r7 = "primitiveType"
            r4[r6] = r7
            goto L4b
        L30:
            java.lang.String r7 = "desc"
            r4[r6] = r7
            goto L4b
        L35:
            java.lang.String r7 = "type"
            r4[r6] = r7
            goto L4b
        L3a:
            r4[r6] = r5
            goto L4b
        L3d:
            java.lang.String r7 = "name"
            r4[r6] = r7
            goto L4b
        L42:
            java.lang.String r7 = "methodDescriptor"
            r4[r6] = r7
            goto L4b
        L47:
            java.lang.String r7 = "owner"
            r4[r6] = r7
        L4b:
            java.lang.String r6 = "get"
            r7 = 1
            if (r8 == r1) goto L6c
            if (r8 == r0) goto L6c
            switch(r8) {
                case 12: goto L67;
                case 13: goto L62;
                case 14: goto L5d;
                case 15: goto L58;
                default: goto L55;
            }
        L55:
            r4[r7] = r5
            goto L6e
        L58:
            java.lang.String r5 = "getWrapperFqName"
            r4[r7] = r5
            goto L6e
        L5d:
            java.lang.String r5 = "getDesc"
            r4[r7] = r5
            goto L6e
        L62:
            java.lang.String r5 = "getJavaKeywordName"
            r4[r7] = r5
            goto L6e
        L67:
            java.lang.String r5 = "getPrimitiveType"
            r4[r7] = r5
            goto L6e
        L6c:
            r4[r7] = r6
        L6e:
            switch(r8) {
                case 1: goto L83;
                case 2: goto L83;
                case 3: goto L80;
                case 4: goto L87;
                case 5: goto L80;
                case 6: goto L87;
                case 7: goto L7b;
                case 8: goto L76;
                case 9: goto L76;
                case 10: goto L76;
                case 11: goto L76;
                case 12: goto L87;
                case 13: goto L87;
                case 14: goto L87;
                case 15: goto L87;
                default: goto L71;
            }
        L71:
            java.lang.String r5 = "isWrapperClassInternalName"
            r4[r3] = r5
            goto L87
        L76:
            java.lang.String r5 = "<init>"
            r4[r3] = r5
            goto L87
        L7b:
            java.lang.String r5 = "getByDesc"
            r4[r3] = r5
            goto L87
        L80:
            r4[r3] = r6
            goto L87
        L83:
            java.lang.String r5 = "isBoxingMethodDescriptor"
            r4[r3] = r5
        L87:
            java.lang.String r2 = java.lang.String.format(r2, r4)
            if (r8 == r1) goto L98
            if (r8 == r0) goto L98
            switch(r8) {
                case 12: goto L98;
                case 13: goto L98;
                case 14: goto L98;
                case 15: goto L98;
                default: goto L92;
            }
        L92:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            r8.<init>(r2)
            goto L9d
        L98:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            r8.<init>(r2)
        L9d:
            throw r8
    }

    public static p249lj.c e(Bi.p r1) {
            java.util.Map<Bi.p, lj.c> r0 = p249lj.c.TYPE_BY_PRIMITIVE_TYPE
            java.lang.Object r1 = r0.get(r1)
            lj.c r1 = (p249lj.c) r1
            if (r1 == 0) goto Lb
            return r1
        Lb:
            r1 = 6
            a(r1)
            r1 = 0
            throw r1
    }

    public static p249lj.c g(java.lang.String r2) {
            java.util.Map<java.lang.String, lj.c> r0 = p249lj.c.TYPE_BY_NAME
            java.lang.Object r0 = r0.get(r2)
            lj.c r0 = (p249lj.c) r0
            if (r0 == 0) goto Lb
            return r0
        Lb:
            java.lang.AssertionError r0 = new java.lang.AssertionError
            java.lang.String r1 = "Non-primitive type name passed: "
            java.lang.String r2 = r1.concat(r2)
            r0.<init>(r2)
            throw r0
    }

    public static p249lj.c valueOf(java.lang.String r1) {
            java.lang.Class<lj.c> r0 = p249lj.c.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            lj.c r1 = (p249lj.c) r1
            return r1
    }

    public static p249lj.c[] values() {
            lj.c[] r0 = p249lj.c.$VALUES
            java.lang.Object r0 = r0.clone()
            lj.c[] r0 = (p249lj.c[]) r0
            return r0
    }

    public final java.lang.String n() {
            r0 = this;
            java.lang.String r0 = r0.desc
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 14
            a(r0)
            r0 = 0
            throw r0
    }

    public final java.lang.String o() {
            r0 = this;
            java.lang.String r0 = r0.name
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 13
            a(r0)
            r0 = 0
            throw r0
    }

    public final Bi.p p() {
            r0 = this;
            Bi.p r0 = r0.primitiveType
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 12
            a(r0)
            r0 = 0
            throw r0
    }

    public final p087dj.c q() {
            r0 = this;
            dj.c r0 = r0.wrapperFqName
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 15
            a(r0)
            r0 = 0
            throw r0
    }
}
