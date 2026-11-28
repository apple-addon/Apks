package org.bytedeco.javacpp.tools;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class Generator {
    static final java.lang.String JNI_VERSION = "JNI_VERSION_1_6";
    static final java.util.List<java.lang.Class> baseClasses = null;
    boolean accessesEnums;
    java.util.Map<java.lang.reflect.Method, org.bytedeco.javacpp.tools.MethodInformation> annotationCache;
    org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> arrayDeallocators;
    java.util.Map<java.lang.String, java.lang.String> callbacks;
    org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> deallocators;
    final java.lang.String encoding;
    org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> functions;
    org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> jclasses;
    java.io.PrintWriter jniConfigOut;
    final org.bytedeco.javacpp.tools.Logger logger;
    boolean mayThrowExceptions;
    java.util.Map<java.lang.Class, java.util.Set<java.lang.String>> members;
    java.io.PrintWriter out;
    java.io.PrintWriter out2;
    boolean passesStrings;
    final java.util.Properties properties;
    java.io.PrintWriter reflectConfigOut;
    boolean usesAdapters;
    java.util.Map<java.lang.Class, java.util.Set<java.lang.String>> virtualFunctions;
    java.util.Map<java.lang.Class, java.util.Set<java.lang.String>> virtualMembers;


    /* JADX INFO: compiled from: MusicApp */
    public static final enum BooleanEnum extends java.lang.Enum<org.bytedeco.javacpp.tools.Generator.BooleanEnum> {
        private static final /* synthetic */ org.bytedeco.javacpp.tools.Generator.BooleanEnum[] $VALUES = null;
        public static final org.bytedeco.javacpp.tools.Generator.BooleanEnum BOOLEAN = null;
        boolean value;

        static {
                org.bytedeco.javacpp.tools.Generator$BooleanEnum r0 = new org.bytedeco.javacpp.tools.Generator$BooleanEnum
                java.lang.String r1 = "BOOLEAN"
                r2 = 0
                r0.<init>(r1, r2)
                org.bytedeco.javacpp.tools.Generator.BooleanEnum.BOOLEAN = r0
                org.bytedeco.javacpp.tools.Generator$BooleanEnum[] r0 = new org.bytedeco.javacpp.tools.Generator.BooleanEnum[]{r0}
                org.bytedeco.javacpp.tools.Generator.BooleanEnum.$VALUES = r0
                return
        }

        private BooleanEnum(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static org.bytedeco.javacpp.tools.Generator.BooleanEnum valueOf(java.lang.String r1) {
                java.lang.Class<org.bytedeco.javacpp.tools.Generator$BooleanEnum> r0 = org.bytedeco.javacpp.tools.Generator.BooleanEnum.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                org.bytedeco.javacpp.tools.Generator$BooleanEnum r1 = (org.bytedeco.javacpp.tools.Generator.BooleanEnum) r1
                return r1
        }

        public static org.bytedeco.javacpp.tools.Generator.BooleanEnum[] values() {
                org.bytedeco.javacpp.tools.Generator$BooleanEnum[] r0 = org.bytedeco.javacpp.tools.Generator.BooleanEnum.$VALUES
                java.lang.Object r0 = r0.clone()
                org.bytedeco.javacpp.tools.Generator$BooleanEnum[] r0 = (org.bytedeco.javacpp.tools.Generator.BooleanEnum[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum ByteEnum extends java.lang.Enum<org.bytedeco.javacpp.tools.Generator.ByteEnum> {
        private static final /* synthetic */ org.bytedeco.javacpp.tools.Generator.ByteEnum[] $VALUES = null;
        public static final org.bytedeco.javacpp.tools.Generator.ByteEnum BYTE = null;
        byte value;

        static {
                org.bytedeco.javacpp.tools.Generator$ByteEnum r0 = new org.bytedeco.javacpp.tools.Generator$ByteEnum
                java.lang.String r1 = "BYTE"
                r2 = 0
                r0.<init>(r1, r2)
                org.bytedeco.javacpp.tools.Generator.ByteEnum.BYTE = r0
                org.bytedeco.javacpp.tools.Generator$ByteEnum[] r0 = new org.bytedeco.javacpp.tools.Generator.ByteEnum[]{r0}
                org.bytedeco.javacpp.tools.Generator.ByteEnum.$VALUES = r0
                return
        }

        private ByteEnum(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static org.bytedeco.javacpp.tools.Generator.ByteEnum valueOf(java.lang.String r1) {
                java.lang.Class<org.bytedeco.javacpp.tools.Generator$ByteEnum> r0 = org.bytedeco.javacpp.tools.Generator.ByteEnum.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                org.bytedeco.javacpp.tools.Generator$ByteEnum r1 = (org.bytedeco.javacpp.tools.Generator.ByteEnum) r1
                return r1
        }

        public static org.bytedeco.javacpp.tools.Generator.ByteEnum[] values() {
                org.bytedeco.javacpp.tools.Generator$ByteEnum[] r0 = org.bytedeco.javacpp.tools.Generator.ByteEnum.$VALUES
                java.lang.Object r0 = r0.clone()
                org.bytedeco.javacpp.tools.Generator$ByteEnum[] r0 = (org.bytedeco.javacpp.tools.Generator.ByteEnum[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum IntEnum extends java.lang.Enum<org.bytedeco.javacpp.tools.Generator.IntEnum> {
        private static final /* synthetic */ org.bytedeco.javacpp.tools.Generator.IntEnum[] $VALUES = null;
        public static final org.bytedeco.javacpp.tools.Generator.IntEnum INT = null;
        int value;

        static {
                org.bytedeco.javacpp.tools.Generator$IntEnum r0 = new org.bytedeco.javacpp.tools.Generator$IntEnum
                java.lang.String r1 = "INT"
                r2 = 0
                r0.<init>(r1, r2)
                org.bytedeco.javacpp.tools.Generator.IntEnum.INT = r0
                org.bytedeco.javacpp.tools.Generator$IntEnum[] r0 = new org.bytedeco.javacpp.tools.Generator.IntEnum[]{r0}
                org.bytedeco.javacpp.tools.Generator.IntEnum.$VALUES = r0
                return
        }

        private IntEnum(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static org.bytedeco.javacpp.tools.Generator.IntEnum valueOf(java.lang.String r1) {
                java.lang.Class<org.bytedeco.javacpp.tools.Generator$IntEnum> r0 = org.bytedeco.javacpp.tools.Generator.IntEnum.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                org.bytedeco.javacpp.tools.Generator$IntEnum r1 = (org.bytedeco.javacpp.tools.Generator.IntEnum) r1
                return r1
        }

        public static org.bytedeco.javacpp.tools.Generator.IntEnum[] values() {
                org.bytedeco.javacpp.tools.Generator$IntEnum[] r0 = org.bytedeco.javacpp.tools.Generator.IntEnum.$VALUES
                java.lang.Object r0 = r0.clone()
                org.bytedeco.javacpp.tools.Generator$IntEnum[] r0 = (org.bytedeco.javacpp.tools.Generator.IntEnum[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum LongEnum extends java.lang.Enum<org.bytedeco.javacpp.tools.Generator.LongEnum> {
        private static final /* synthetic */ org.bytedeco.javacpp.tools.Generator.LongEnum[] $VALUES = null;
        public static final org.bytedeco.javacpp.tools.Generator.LongEnum LONG = null;
        long value;

        static {
                org.bytedeco.javacpp.tools.Generator$LongEnum r0 = new org.bytedeco.javacpp.tools.Generator$LongEnum
                java.lang.String r1 = "LONG"
                r2 = 0
                r0.<init>(r1, r2)
                org.bytedeco.javacpp.tools.Generator.LongEnum.LONG = r0
                org.bytedeco.javacpp.tools.Generator$LongEnum[] r0 = new org.bytedeco.javacpp.tools.Generator.LongEnum[]{r0}
                org.bytedeco.javacpp.tools.Generator.LongEnum.$VALUES = r0
                return
        }

        private LongEnum(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static org.bytedeco.javacpp.tools.Generator.LongEnum valueOf(java.lang.String r1) {
                java.lang.Class<org.bytedeco.javacpp.tools.Generator$LongEnum> r0 = org.bytedeco.javacpp.tools.Generator.LongEnum.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                org.bytedeco.javacpp.tools.Generator$LongEnum r1 = (org.bytedeco.javacpp.tools.Generator.LongEnum) r1
                return r1
        }

        public static org.bytedeco.javacpp.tools.Generator.LongEnum[] values() {
                org.bytedeco.javacpp.tools.Generator$LongEnum[] r0 = org.bytedeco.javacpp.tools.Generator.LongEnum.$VALUES
                java.lang.Object r0 = r0.clone()
                org.bytedeco.javacpp.tools.Generator$LongEnum[] r0 = (org.bytedeco.javacpp.tools.Generator.LongEnum[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum ShortEnum extends java.lang.Enum<org.bytedeco.javacpp.tools.Generator.ShortEnum> {
        private static final /* synthetic */ org.bytedeco.javacpp.tools.Generator.ShortEnum[] $VALUES = null;
        public static final org.bytedeco.javacpp.tools.Generator.ShortEnum SHORT = null;
        short value;

        static {
                org.bytedeco.javacpp.tools.Generator$ShortEnum r0 = new org.bytedeco.javacpp.tools.Generator$ShortEnum
                java.lang.String r1 = "SHORT"
                r2 = 0
                r0.<init>(r1, r2)
                org.bytedeco.javacpp.tools.Generator.ShortEnum.SHORT = r0
                org.bytedeco.javacpp.tools.Generator$ShortEnum[] r0 = new org.bytedeco.javacpp.tools.Generator.ShortEnum[]{r0}
                org.bytedeco.javacpp.tools.Generator.ShortEnum.$VALUES = r0
                return
        }

        private ShortEnum(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static org.bytedeco.javacpp.tools.Generator.ShortEnum valueOf(java.lang.String r1) {
                java.lang.Class<org.bytedeco.javacpp.tools.Generator$ShortEnum> r0 = org.bytedeco.javacpp.tools.Generator.ShortEnum.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                org.bytedeco.javacpp.tools.Generator$ShortEnum r1 = (org.bytedeco.javacpp.tools.Generator.ShortEnum) r1
                return r1
        }

        public static org.bytedeco.javacpp.tools.Generator.ShortEnum[] values() {
                org.bytedeco.javacpp.tools.Generator$ShortEnum[] r0 = org.bytedeco.javacpp.tools.Generator.ShortEnum.$VALUES
                java.lang.Object r0 = r0.clone()
                org.bytedeco.javacpp.tools.Generator$ShortEnum[] r0 = (org.bytedeco.javacpp.tools.Generator.ShortEnum[]) r0
                return r0
        }
    }

    static {
            java.lang.Class<org.bytedeco.javacpp.CLongPointer> r13 = org.bytedeco.javacpp.CLongPointer.class
            java.lang.Class<org.bytedeco.javacpp.SizeTPointer> r14 = org.bytedeco.javacpp.SizeTPointer.class
            java.lang.Class<org.bytedeco.javacpp.Loader> r0 = org.bytedeco.javacpp.Loader.class
            java.lang.Class<org.bytedeco.javacpp.Loader$Helper> r1 = org.bytedeco.javacpp.Loader.Helper.class
            java.lang.Class<org.bytedeco.javacpp.Pointer> r2 = org.bytedeco.javacpp.Pointer.class
            java.lang.Class<org.bytedeco.javacpp.BytePointer> r3 = org.bytedeco.javacpp.BytePointer.class
            java.lang.Class<org.bytedeco.javacpp.ShortPointer> r4 = org.bytedeco.javacpp.ShortPointer.class
            java.lang.Class<org.bytedeco.javacpp.IntPointer> r5 = org.bytedeco.javacpp.IntPointer.class
            java.lang.Class<org.bytedeco.javacpp.LongPointer> r6 = org.bytedeco.javacpp.LongPointer.class
            java.lang.Class<org.bytedeco.javacpp.FloatPointer> r7 = org.bytedeco.javacpp.FloatPointer.class
            java.lang.Class<org.bytedeco.javacpp.DoublePointer> r8 = org.bytedeco.javacpp.DoublePointer.class
            java.lang.Class<org.bytedeco.javacpp.CharPointer> r9 = org.bytedeco.javacpp.CharPointer.class
            java.lang.Class<org.bytedeco.javacpp.BooleanPointer> r10 = org.bytedeco.javacpp.BooleanPointer.class
            java.lang.Class<org.bytedeco.javacpp.PointerPointer> r11 = org.bytedeco.javacpp.PointerPointer.class
            java.lang.Class<org.bytedeco.javacpp.BoolPointer> r12 = org.bytedeco.javacpp.BoolPointer.class
            java.lang.Class[] r0 = new java.lang.Class[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14}
            java.util.List r0 = java.util.Arrays.asList(r0)
            org.bytedeco.javacpp.tools.Generator.baseClasses = r0
            return
    }

    public Generator(org.bytedeco.javacpp.tools.Logger r2, java.util.Properties r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public Generator(org.bytedeco.javacpp.tools.Logger r1, java.util.Properties r2, java.lang.String r3) {
            r0 = this;
            r0.<init>()
            r0.logger = r1
            r0.properties = r2
            r0.encoding = r3
            return
    }

    public static org.bytedeco.javacpp.annotation.Allocator allocator(java.lang.Class<?> r5, java.lang.reflect.Method r6) {
            java.lang.Class<org.bytedeco.javacpp.annotation.Allocator> r0 = org.bytedeco.javacpp.annotation.Allocator.class
            java.lang.annotation.Annotation r1 = r6.getAnnotation(r0)
            org.bytedeco.javacpp.annotation.Allocator r1 = (org.bytedeco.javacpp.annotation.Allocator) r1
        L8:
            if (r1 != 0) goto L4b
            if (r5 == 0) goto L4b
            java.lang.annotation.Annotation r1 = r5.getAnnotation(r0)
            org.bytedeco.javacpp.annotation.Allocator r1 = (org.bytedeco.javacpp.annotation.Allocator) r1
            if (r1 == 0) goto L15
            return r1
        L15:
            java.lang.Class<org.bytedeco.javacpp.annotation.Properties> r2 = org.bytedeco.javacpp.annotation.Properties.class
            java.lang.annotation.Annotation r2 = r5.getAnnotation(r2)
            org.bytedeco.javacpp.annotation.Properties r2 = (org.bytedeco.javacpp.annotation.Properties) r2
            java.lang.Class<org.bytedeco.javacpp.Pointer> r3 = org.bytedeco.javacpp.Pointer.class
            boolean r3 = r3.isAssignableFrom(r5)
            if (r3 == 0) goto L3b
            if (r2 == 0) goto L3b
            java.lang.Class[] r2 = r2.inherit()
            int r3 = r2.length
            r4 = 0
        L2d:
            if (r4 >= r3) goto L3b
            r1 = r2[r4]
            org.bytedeco.javacpp.annotation.Allocator r1 = allocator(r1, r6)
            if (r1 == 0) goto L38
            goto L3b
        L38:
            int r4 = r4 + 1
            goto L2d
        L3b:
            java.lang.Class r2 = r5.getEnclosingClass()
            if (r2 == 0) goto L46
            java.lang.Class r5 = r5.getEnclosingClass()
            goto L8
        L46:
            java.lang.Class r5 = r5.getSuperclass()
            goto L8
        L4b:
            return r1
    }

    public static int allocatorMax(java.lang.Class<?> r1, java.lang.reflect.Method r2) {
            org.bytedeco.javacpp.annotation.Allocator r1 = allocator(r1, r2)     // Catch: java.lang.NoSuchMethodException -> L21
            if (r1 == 0) goto Lb
            int r1 = r1.max()     // Catch: java.lang.NoSuchMethodException -> L21
            return r1
        Lb:
            java.lang.Class<org.bytedeco.javacpp.annotation.Allocator> r1 = org.bytedeco.javacpp.annotation.Allocator.class
            java.lang.String r2 = "max"
            r0 = 0
            java.lang.Class[] r0 = new java.lang.Class[r0]     // Catch: java.lang.NoSuchMethodException -> L21
            java.lang.reflect.Method r1 = r1.getDeclaredMethod(r2, r0)     // Catch: java.lang.NoSuchMethodException -> L21
            java.lang.Object r1 = r1.getDefaultValue()     // Catch: java.lang.NoSuchMethodException -> L21
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.NoSuchMethodException -> L21
            int r1 = r1.intValue()     // Catch: java.lang.NoSuchMethodException -> L21
            return r1
        L21:
            r1 = move-exception
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            r2.<init>(r1)
            throw r2
    }

    public static boolean asUtf16(org.bytedeco.javacpp.tools.MethodInformation r3, int r4) {
            java.lang.annotation.Annotation[][] r0 = r3.parameterAnnotations
            r0 = r0[r4]
            int r1 = r0.length
            if (r1 != 0) goto L23
            java.lang.reflect.Method r1 = r3.pairedMethod
            if (r1 == 0) goto L23
            java.lang.Class<?>[] r2 = r3.parameterTypes
            int r2 = r2.length
            int r2 = r2 + (-1)
            if (r4 != r2) goto L23
            boolean r4 = r3.valueSetter
            if (r4 != 0) goto L1a
            boolean r3 = r3.memberSetter
            if (r3 == 0) goto L23
        L1a:
            java.lang.annotation.Annotation[] r3 = r1.getAnnotations()
            boolean r3 = asUtf16(r3)
            return r3
        L23:
            boolean r3 = asUtf16(r0)
            return r3
    }

    public static boolean asUtf16(java.lang.annotation.Annotation[] r4) {
            r0 = 0
            if (r4 != 0) goto L4
            return r0
        L4:
            int r1 = r4.length
            r2 = r0
        L6:
            if (r2 >= r1) goto L13
            r3 = r4[r2]
            boolean r3 = r3 instanceof org.bytedeco.javacpp.annotation.AsUtf16
            if (r3 == 0) goto L10
            r4 = 1
            return r4
        L10:
            int r2 = r2 + 1
            goto L6
        L13:
            return r0
    }

    public static boolean constFunction(java.lang.Class<?> r5, java.lang.reflect.Method r6) {
            java.lang.Class<org.bytedeco.javacpp.annotation.Const> r0 = org.bytedeco.javacpp.annotation.Const.class
            boolean r5 = r5.isAnnotationPresent(r0)
            r1 = 1
            if (r5 == 0) goto La
            return r1
        La:
            boolean r5 = r6.isAnnotationPresent(r0)
            r0 = 0
            if (r5 != 0) goto L12
            return r0
        L12:
            java.lang.annotation.Annotation[] r5 = r6.getDeclaredAnnotations()
            int r6 = r5.length
            r2 = r0
        L18:
            if (r2 >= r6) goto L33
            r3 = r5[r2]
            boolean r4 = r3 instanceof org.bytedeco.javacpp.annotation.Const
            if (r4 == 0) goto L30
            org.bytedeco.javacpp.annotation.Const r3 = (org.bytedeco.javacpp.annotation.Const) r3
            boolean[] r5 = r3.value()
            int r6 = r5.length
            r2 = 2
            if (r6 <= r2) goto L2f
            boolean r5 = r5[r2]
            if (r5 == 0) goto L2f
            return r1
        L2f:
            return r0
        L30:
            int r2 = r2 + 1
            goto L18
        L33:
            return r0
    }

    public static java.lang.String constValueTypeName(java.lang.String... r2) {
            r0 = 0
            r2 = r2[r0]
            java.lang.String r1 = "*"
            boolean r1 = r2.endsWith(r1)
            if (r1 != 0) goto L15
            java.lang.String r1 = "&"
            boolean r1 = r2.endsWith(r1)
            if (r1 == 0) goto L14
            goto L15
        L14:
            return r2
        L15:
            r1 = 1
            java.lang.String r2 = J3.F.c(r1, r0, r2)
            return r2
    }

    public static java.lang.String cppScopeName(java.lang.Class<?> r7) {
            java.lang.String r0 = ""
            r1 = r0
        L3:
            if (r7 == 0) goto Lb8
            java.lang.Class<org.bytedeco.javacpp.annotation.Namespace> r2 = org.bytedeco.javacpp.annotation.Namespace.class
            java.lang.annotation.Annotation r2 = r7.getAnnotation(r2)
            org.bytedeco.javacpp.annotation.Namespace r2 = (org.bytedeco.javacpp.annotation.Namespace) r2
            if (r2 != 0) goto L11
            r3 = r0
            goto L15
        L11:
            java.lang.String r3 = r2.value()
        L15:
            java.lang.Class<java.lang.Enum> r4 = java.lang.Enum.class
            boolean r4 = r4.isAssignableFrom(r7)
            java.lang.String r5 = "::"
            if (r4 != 0) goto L27
            java.lang.Class<org.bytedeco.javacpp.Pointer> r4 = org.bytedeco.javacpp.Pointer.class
            boolean r4 = r4.isAssignableFrom(r7)
            if (r4 == 0) goto L73
        L27:
            java.util.List<java.lang.Class> r4 = org.bytedeco.javacpp.tools.Generator.baseClasses
            boolean r4 = r4.contains(r7)
            java.lang.Class<org.bytedeco.javacpp.annotation.Name> r6 = org.bytedeco.javacpp.annotation.Name.class
            if (r4 == 0) goto L37
            boolean r4 = r7.isAnnotationPresent(r6)
            if (r4 == 0) goto L73
        L37:
            java.lang.annotation.Annotation r4 = r7.getAnnotation(r6)
            org.bytedeco.javacpp.annotation.Name r4 = (org.bytedeco.javacpp.annotation.Name) r4
            if (r4 != 0) goto L58
            java.lang.String r4 = r7.getName()
            java.lang.String r6 = "$"
            int r6 = r4.lastIndexOf(r6)
            if (r6 >= 0) goto L51
            java.lang.String r6 = "."
            int r6 = r4.lastIndexOf(r6)
        L51:
            int r6 = r6 + 1
            java.lang.String r4 = r4.substring(r6)
            goto L5f
        L58:
            java.lang.String[] r4 = r4.value()
            r6 = 0
            r4 = r4[r6]
        L5f:
            int r6 = r3.length()
            if (r6 <= 0) goto L6f
            boolean r6 = r3.endsWith(r5)
            if (r6 != 0) goto L6f
            java.lang.String r3 = r3.concat(r5)
        L6f:
            java.lang.String r3 = A.c.d(r3, r4)
        L73:
            int r4 = r1.length()
            if (r4 <= 0) goto L9b
            java.lang.String r4 = "class "
            boolean r4 = r1.startsWith(r4)
            if (r4 != 0) goto L9b
            java.lang.String r4 = "struct "
            boolean r4 = r1.startsWith(r4)
            if (r4 != 0) goto L9b
            java.lang.String r4 = "union "
            boolean r4 = r1.startsWith(r4)
            if (r4 != 0) goto L9b
            boolean r4 = r3.endsWith(r5)
            if (r4 != 0) goto L9b
            java.lang.String r3 = r3.concat(r5)
        L9b:
            java.lang.String r1 = A.c.d(r3, r1)
            if (r2 == 0) goto Lab
            java.lang.String r2 = r2.value()
            int r2 = r2.length()
            if (r2 == 0) goto Lb1
        Lab:
            boolean r2 = r3.startsWith(r5)
            if (r2 == 0) goto Lb2
        Lb1:
            return r1
        Lb2:
            java.lang.Class r7 = r7.getEnclosingClass()
            goto L3
        Lb8:
            return r1
    }

    public static java.lang.String cppScopeName(org.bytedeco.javacpp.tools.MethodInformation r5) {
            java.lang.Class<?> r0 = r5.cls
            java.lang.String r0 = cppScopeName(r0)
            java.lang.reflect.Method r1 = r5.method
            java.lang.Class<org.bytedeco.javacpp.annotation.Virtual> r2 = org.bytedeco.javacpp.annotation.Virtual.class
            boolean r1 = r1.isAnnotationPresent(r2)
            if (r1 == 0) goto L22
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "JavaCPP_"
            r1.<init>(r2)
            java.lang.String r0 = mangle(r0)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
        L22:
            java.lang.reflect.Method r1 = r5.method
            java.lang.Class<org.bytedeco.javacpp.annotation.Namespace> r2 = org.bytedeco.javacpp.annotation.Namespace.class
            java.lang.annotation.Annotation r1 = r1.getAnnotation(r2)
            org.bytedeco.javacpp.annotation.Namespace r1 = (org.bytedeco.javacpp.annotation.Namespace) r1
            if (r1 != 0) goto L38
            java.lang.reflect.Method r3 = r5.pairedMethod
            if (r3 == 0) goto L38
            java.lang.annotation.Annotation r1 = r3.getAnnotation(r2)
            org.bytedeco.javacpp.annotation.Namespace r1 = (org.bytedeco.javacpp.annotation.Namespace) r1
        L38:
            java.lang.String r2 = ""
            if (r1 != 0) goto L3e
            r3 = r2
            goto L42
        L3e:
            java.lang.String r3 = r1.value()
        L42:
            java.lang.String r4 = "::"
            if (r1 == 0) goto L50
            java.lang.String r1 = r1.value()
            int r1 = r1.length()
            if (r1 == 0) goto L56
        L50:
            boolean r1 = r3.startsWith(r4)
            if (r1 == 0) goto L57
        L56:
            r0 = r2
        L57:
            int r1 = r0.length()
            if (r1 <= 0) goto L67
            boolean r1 = r0.endsWith(r4)
            if (r1 != 0) goto L67
            java.lang.String r0 = r0.concat(r4)
        L67:
            java.lang.String r0 = A.c.d(r0, r3)
            int r1 = r3.length()
            if (r1 <= 0) goto L7b
            boolean r1 = r3.endsWith(r4)
            if (r1 != 0) goto L7b
            java.lang.String r0 = A.c.d(r0, r4)
        L7b:
            java.lang.StringBuilder r0 = G3.f.c(r0)
            java.lang.String[] r5 = r5.memberName
            r1 = 0
            r5 = r5[r1]
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            return r5
    }

    public static java.lang.String createString(java.lang.String r1, java.lang.String r2, boolean r3) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            if (r3 == 0) goto La
            java.lang.String r3 = "JavaCPP_createStringFromUTF16(env, "
            goto Lc
        La:
            java.lang.String r3 = "JavaCPP_createStringFromBytes(env, "
        Lc:
            r0.append(r3)
            r0.append(r1)
            if (r2 == 0) goto L1d
            java.lang.String r1 = ", "
            java.lang.String r3 = ".size);"
            java.lang.String r1 = F9.j.c(r1, r2, r3)
            goto L1f
        L1d:
            java.lang.String r1 = ");"
        L1f:
            r0.append(r1)
            java.lang.String r1 = r0.toString()
            return r1
    }

    public static boolean criticalRegion(java.lang.Class<?> r6, java.lang.reflect.Method r7) {
            java.util.List<java.lang.Class> r0 = org.bytedeco.javacpp.tools.Generator.baseClasses
            boolean r0 = r0.contains(r6)
            r1 = 0
            java.lang.Class<org.bytedeco.javacpp.annotation.CriticalRegion> r2 = org.bytedeco.javacpp.annotation.CriticalRegion.class
            if (r0 != 0) goto L14
            boolean r0 = r7.isAnnotationPresent(r2)
            if (r0 == 0) goto L12
            goto L14
        L12:
            r0 = r1
            goto L15
        L14:
            r0 = 1
        L15:
            if (r0 != 0) goto L56
            if (r6 == 0) goto L56
            boolean r0 = r6.isAnnotationPresent(r2)
            if (r0 == 0) goto L20
            return r0
        L20:
            java.lang.Class<org.bytedeco.javacpp.annotation.Properties> r3 = org.bytedeco.javacpp.annotation.Properties.class
            java.lang.annotation.Annotation r3 = r6.getAnnotation(r3)
            org.bytedeco.javacpp.annotation.Properties r3 = (org.bytedeco.javacpp.annotation.Properties) r3
            java.lang.Class<org.bytedeco.javacpp.Pointer> r4 = org.bytedeco.javacpp.Pointer.class
            boolean r4 = r4.isAssignableFrom(r6)
            if (r4 == 0) goto L46
            if (r3 == 0) goto L46
            java.lang.Class[] r3 = r3.inherit()
            int r4 = r3.length
            r5 = r1
        L38:
            if (r5 >= r4) goto L46
            r0 = r3[r5]
            boolean r0 = criticalRegion(r0, r7)
            if (r0 == 0) goto L43
            goto L46
        L43:
            int r5 = r5 + 1
            goto L38
        L46:
            java.lang.Class r3 = r6.getEnclosingClass()
            if (r3 == 0) goto L51
            java.lang.Class r6 = r6.getEnclosingClass()
            goto L15
        L51:
            java.lang.Class r6 = r6.getSuperclass()
            goto L15
        L56:
            return r0
    }

    public static java.lang.String functionClassName(java.lang.Class<?> r2) {
            java.lang.Class<org.bytedeco.javacpp.annotation.Name> r0 = org.bytedeco.javacpp.annotation.Name.class
            java.lang.annotation.Annotation r0 = r2.getAnnotation(r0)
            org.bytedeco.javacpp.annotation.Name r0 = (org.bytedeco.javacpp.annotation.Name) r0
            if (r0 == 0) goto L12
            java.lang.String[] r2 = r0.value()
            r0 = 0
            r2 = r2[r0]
            return r2
        L12:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "JavaCPP_"
            r0.<init>(r1)
            java.lang.String r2 = r2.getName()
            java.lang.String r2 = mangle(r2)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    public static java.lang.reflect.Method[] functionMethods(java.lang.Class<?> r11, java.lang.reflect.Method[] r12, boolean[] r13) {
            java.lang.Class<org.bytedeco.javacpp.FunctionPointer> r0 = org.bytedeco.javacpp.FunctionPointer.class
            boolean r0 = r0.isAssignableFrom(r11)
            r1 = 0
            if (r0 != 0) goto La
            return r1
        La:
            r0 = 3
            java.lang.reflect.Method[] r0 = new java.lang.reflect.Method[r0]
            r2 = 0
            r3 = r2
        Lf:
            int r4 = r12.length
            r5 = 2
            r6 = 1
            if (r3 >= r4) goto La8
            r4 = r12[r3]
            java.lang.String r4 = r4.getName()
            r7 = r12[r3]
            int r7 = r7.getModifiers()
            r8 = r12[r3]
            java.lang.Class[] r8 = r8.getParameterTypes()
            r9 = r12[r3]
            java.lang.Class r9 = r9.getReturnType()
            boolean r10 = java.lang.reflect.Modifier.isStatic(r7)
            if (r10 == 0) goto L34
            goto La4
        L34:
            if (r13 == 0) goto L5b
            java.lang.String r10 = "allocate"
            boolean r10 = r4.startsWith(r10)
            if (r10 == 0) goto L5b
            boolean r10 = java.lang.reflect.Modifier.isNative(r7)
            if (r10 == 0) goto L5b
            java.lang.Class r10 = java.lang.Void.TYPE
            if (r9 != r10) goto L5b
            int r9 = r8.length
            if (r9 == 0) goto L58
            int r9 = r8.length
            if (r9 != r6) goto L5b
            r8 = r8[r2]
            java.lang.Class r9 = java.lang.Integer.TYPE
            if (r8 == r9) goto L58
            java.lang.Class r9 = java.lang.Long.TYPE
            if (r8 != r9) goto L5b
        L58:
            r13[r3] = r6
            goto La4
        L5b:
            java.lang.String r8 = "call"
            boolean r8 = r4.startsWith(r8)
            if (r8 != 0) goto La0
            java.lang.String r8 = "apply"
            boolean r8 = r4.startsWith(r8)
            if (r8 == 0) goto L6c
            goto La0
        L6c:
            java.lang.String r8 = "get"
            boolean r8 = r4.startsWith(r8)
            java.lang.Class<org.bytedeco.javacpp.annotation.Namespace> r9 = org.bytedeco.javacpp.annotation.Namespace.class
            if (r8 == 0) goto L87
            boolean r8 = java.lang.reflect.Modifier.isNative(r7)
            if (r8 == 0) goto L87
            boolean r8 = r11.isAnnotationPresent(r9)
            if (r8 == 0) goto L87
            r4 = r12[r3]
            r0[r6] = r4
            goto La4
        L87:
            java.lang.String r6 = "put"
            boolean r4 = r4.startsWith(r6)
            if (r4 == 0) goto La4
            boolean r4 = java.lang.reflect.Modifier.isNative(r7)
            if (r4 == 0) goto La4
            boolean r4 = r11.isAnnotationPresent(r9)
            if (r4 == 0) goto La4
            r4 = r12[r3]
            r0[r5] = r4
            goto La4
        La0:
            r4 = r12[r3]
            r0[r2] = r4
        La4:
            int r3 = r3 + 1
            goto Lf
        La8:
            r11 = r0[r2]
            if (r11 != 0) goto Lb6
            r11 = r0[r6]
            if (r11 != 0) goto Lb6
            r11 = r0[r5]
            if (r11 == 0) goto Lb5
            goto Lb6
        Lb5:
            return r1
        Lb6:
            return r0
    }

    public static java.lang.String getStringData(java.lang.String r2, boolean r3) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            if (r3 == 0) goto La
            java.lang.String r3 = "JavaCPP_getStringUTF16(env, "
            goto Lc
        La:
            java.lang.String r3 = "JavaCPP_getStringBytes(env, "
        Lc:
            java.lang.String r1 = ");"
            java.lang.String r2 = F9.k.c(r0, r3, r2, r1)
            return r2
    }

    public static java.lang.String jniTypeName(java.lang.Class r1) {
            java.lang.Class r0 = java.lang.Byte.TYPE
            if (r1 != r0) goto L7
            java.lang.String r1 = "jbyte"
            return r1
        L7:
            java.lang.Class r0 = java.lang.Short.TYPE
            if (r1 != r0) goto Le
            java.lang.String r1 = "jshort"
            return r1
        Le:
            java.lang.Class r0 = java.lang.Integer.TYPE
            if (r1 != r0) goto L15
            java.lang.String r1 = "jint"
            return r1
        L15:
            java.lang.Class r0 = java.lang.Long.TYPE
            if (r1 != r0) goto L1c
            java.lang.String r1 = "jlong"
            return r1
        L1c:
            java.lang.Class r0 = java.lang.Float.TYPE
            if (r1 != r0) goto L23
            java.lang.String r1 = "jfloat"
            return r1
        L23:
            java.lang.Class r0 = java.lang.Double.TYPE
            if (r1 != r0) goto L2a
            java.lang.String r1 = "jdouble"
            return r1
        L2a:
            java.lang.Class r0 = java.lang.Character.TYPE
            if (r1 != r0) goto L31
            java.lang.String r1 = "jchar"
            return r1
        L31:
            java.lang.Class r0 = java.lang.Boolean.TYPE
            if (r1 != r0) goto L38
            java.lang.String r1 = "jboolean"
            return r1
        L38:
            java.lang.Class<byte[]> r0 = byte[].class
            if (r1 != r0) goto L3f
            java.lang.String r1 = "jbyteArray"
            return r1
        L3f:
            java.lang.Class<short[]> r0 = short[].class
            if (r1 != r0) goto L46
            java.lang.String r1 = "jshortArray"
            return r1
        L46:
            java.lang.Class<int[]> r0 = int[].class
            if (r1 != r0) goto L4d
            java.lang.String r1 = "jintArray"
            return r1
        L4d:
            java.lang.Class<long[]> r0 = long[].class
            if (r1 != r0) goto L54
            java.lang.String r1 = "jlongArray"
            return r1
        L54:
            java.lang.Class<float[]> r0 = float[].class
            if (r1 != r0) goto L5b
            java.lang.String r1 = "jfloatArray"
            return r1
        L5b:
            java.lang.Class<double[]> r0 = double[].class
            if (r1 != r0) goto L62
            java.lang.String r1 = "jdoubleArray"
            return r1
        L62:
            java.lang.Class<char[]> r0 = char[].class
            if (r1 != r0) goto L69
            java.lang.String r1 = "jcharArray"
            return r1
        L69:
            java.lang.Class<boolean[]> r0 = boolean[].class
            if (r1 != r0) goto L70
            java.lang.String r1 = "jbooleanArray"
            return r1
        L70:
            boolean r0 = r1.isArray()
            if (r0 == 0) goto L79
            java.lang.String r1 = "jobjectArray"
            return r1
        L79:
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            if (r1 != r0) goto L80
            java.lang.String r1 = "jstring"
            return r1
        L80:
            java.lang.Class<java.lang.Class> r0 = java.lang.Class.class
            if (r1 != r0) goto L87
            java.lang.String r1 = "jclass"
            return r1
        L87:
            java.lang.Class r0 = java.lang.Void.TYPE
            if (r1 != r0) goto L8e
            java.lang.String r1 = "void"
            return r1
        L8e:
            java.lang.String r1 = "jobject"
            return r1
    }

    public static java.lang.String mangle(java.lang.String r7) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r1 = r7.length()
            r2 = 2
            int r1 = r1 * r2
            r0.<init>(r1)
            r1 = 0
        Lc:
            int r3 = r7.length()
            if (r1 >= r3) goto L86
            char r3 = r7.charAt(r1)
            r4 = 48
            if (r3 < r4) goto L1e
            r4 = 57
            if (r3 <= r4) goto L2e
        L1e:
            r4 = 65
            if (r3 < r4) goto L26
            r4 = 90
            if (r3 <= r4) goto L2e
        L26:
            r4 = 97
            if (r3 < r4) goto L32
            r4 = 122(0x7a, float:1.71E-43)
            if (r3 > r4) goto L32
        L2e:
            r0.append(r3)
            goto L83
        L32:
            r4 = 95
            if (r3 != r4) goto L3c
            java.lang.String r3 = "_1"
            r0.append(r3)
            goto L83
        L3c:
            r4 = 59
            if (r3 != r4) goto L46
            java.lang.String r3 = "_2"
            r0.append(r3)
            goto L83
        L46:
            r4 = 91
            if (r3 != r4) goto L50
            java.lang.String r3 = "_3"
            r0.append(r3)
            goto L83
        L50:
            r4 = 46
            if (r3 == r4) goto L7e
            r4 = 47
            if (r3 != r4) goto L59
            goto L7e
        L59:
            java.lang.String r3 = java.lang.Integer.toHexString(r3)
            java.lang.String r4 = "_0"
            r0.append(r4)
            int r4 = r3.length()
            r5 = 1
            java.lang.String r6 = "0"
            if (r4 == r5) goto L71
            if (r4 == r2) goto L74
            r5 = 3
            if (r4 == r5) goto L77
            goto L7a
        L71:
            r0.append(r6)
        L74:
            r0.append(r6)
        L77:
            r0.append(r6)
        L7a:
            r0.append(r3)
            goto L83
        L7e:
            java.lang.String r3 = "_"
            r0.append(r3)
        L83:
            int r1 = r1 + 1
            goto Lc
        L86:
            java.lang.String r7 = r0.toString()
            return r7
    }

    public static boolean noException(java.lang.Class<?> r6, java.lang.reflect.Method r7) {
            java.util.List<java.lang.Class> r0 = org.bytedeco.javacpp.tools.Generator.baseClasses
            boolean r0 = r0.contains(r6)
            r1 = 0
            java.lang.Class<org.bytedeco.javacpp.annotation.NoException> r2 = org.bytedeco.javacpp.annotation.NoException.class
            if (r0 != 0) goto L14
            boolean r0 = r7.isAnnotationPresent(r2)
            if (r0 == 0) goto L12
            goto L14
        L12:
            r0 = r1
            goto L15
        L14:
            r0 = 1
        L15:
            if (r0 != 0) goto L56
            if (r6 == 0) goto L56
            boolean r0 = r6.isAnnotationPresent(r2)
            if (r0 == 0) goto L20
            return r0
        L20:
            java.lang.Class<org.bytedeco.javacpp.annotation.Properties> r3 = org.bytedeco.javacpp.annotation.Properties.class
            java.lang.annotation.Annotation r3 = r6.getAnnotation(r3)
            org.bytedeco.javacpp.annotation.Properties r3 = (org.bytedeco.javacpp.annotation.Properties) r3
            java.lang.Class<org.bytedeco.javacpp.Pointer> r4 = org.bytedeco.javacpp.Pointer.class
            boolean r4 = r4.isAssignableFrom(r6)
            if (r4 == 0) goto L46
            if (r3 == 0) goto L46
            java.lang.Class[] r3 = r3.inherit()
            int r4 = r3.length
            r5 = r1
        L38:
            if (r5 >= r4) goto L46
            r0 = r3[r5]
            boolean r0 = noException(r0, r7)
            if (r0 == 0) goto L43
            goto L46
        L43:
            int r5 = r5 + 1
            goto L38
        L46:
            java.lang.Class r3 = r6.getEnclosingClass()
            if (r3 == 0) goto L51
            java.lang.Class r6 = r6.getEnclosingClass()
            goto L15
        L51:
            java.lang.Class r6 = r6.getSuperclass()
            goto L15
        L56:
            return r0
    }

    public static boolean noexceptFunction(java.lang.Class<?> r4, java.lang.reflect.Method r5) {
            java.lang.Class<org.bytedeco.javacpp.annotation.NoException> r0 = org.bytedeco.javacpp.annotation.NoException.class
            boolean r4 = r4.isAnnotationPresent(r0)
            if (r4 == 0) goto La
            r4 = 1
            return r4
        La:
            boolean r4 = r5.isAnnotationPresent(r0)
            r0 = 0
            if (r4 != 0) goto L12
            return r0
        L12:
            java.lang.annotation.Annotation[] r4 = r5.getDeclaredAnnotations()
            int r5 = r4.length
            r1 = r0
        L18:
            if (r1 >= r5) goto L2a
            r2 = r4[r1]
            boolean r3 = r2 instanceof org.bytedeco.javacpp.annotation.NoException
            if (r3 == 0) goto L27
            org.bytedeco.javacpp.annotation.NoException r2 = (org.bytedeco.javacpp.annotation.NoException) r2
            boolean r4 = r2.value()
            return r4
        L27:
            int r1 = r1 + 1
            goto L18
        L2a:
            return r0
    }

    public static java.lang.String releaseStringData(java.lang.String r2, java.lang.String r3, boolean r4) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            if (r4 == 0) goto La
            java.lang.String r2 = "JavaCPP_releaseStringUTF16(env, "
            goto L12
        La:
            java.lang.String r4 = "JavaCPP_releaseStringBytes(env, "
            java.lang.String r1 = ", "
            java.lang.String r2 = F9.j.c(r4, r2, r1)
        L12:
            java.lang.String r4 = ");"
            java.lang.String r2 = F9.k.c(r0, r2, r3, r4)
            return r2
    }

    public static java.lang.String signature(java.lang.Class... r7) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r1 = r7.length
            int r1 = r1 * 2
            r0.<init>(r1)
            int r1 = r7.length
            r2 = 0
        La:
            if (r2 >= r1) goto L99
            r3 = r7[r2]
            java.lang.Class r4 = java.lang.Byte.TYPE
            if (r3 != r4) goto L19
            java.lang.String r3 = "B"
            r0.append(r3)
            goto L95
        L19:
            java.lang.Class r4 = java.lang.Short.TYPE
            if (r3 != r4) goto L24
            java.lang.String r3 = "S"
            r0.append(r3)
            goto L95
        L24:
            java.lang.Class r4 = java.lang.Integer.TYPE
            if (r3 != r4) goto L2e
            java.lang.String r3 = "I"
            r0.append(r3)
            goto L95
        L2e:
            java.lang.Class r4 = java.lang.Long.TYPE
            if (r3 != r4) goto L38
            java.lang.String r3 = "J"
            r0.append(r3)
            goto L95
        L38:
            java.lang.Class r4 = java.lang.Float.TYPE
            if (r3 != r4) goto L42
            java.lang.String r3 = "F"
            r0.append(r3)
            goto L95
        L42:
            java.lang.Class r4 = java.lang.Double.TYPE
            if (r3 != r4) goto L4c
            java.lang.String r3 = "D"
            r0.append(r3)
            goto L95
        L4c:
            java.lang.Class r4 = java.lang.Boolean.TYPE
            if (r3 != r4) goto L56
            java.lang.String r3 = "Z"
            r0.append(r3)
            goto L95
        L56:
            java.lang.Class r4 = java.lang.Character.TYPE
            if (r3 != r4) goto L60
            java.lang.String r3 = "C"
            r0.append(r3)
            goto L95
        L60:
            java.lang.Class r4 = java.lang.Void.TYPE
            if (r3 != r4) goto L6a
            java.lang.String r3 = "V"
            r0.append(r3)
            goto L95
        L6a:
            boolean r4 = r3.isArray()
            r5 = 47
            r6 = 46
            if (r4 == 0) goto L80
            java.lang.String r3 = r3.getName()
            java.lang.String r3 = r3.replace(r6, r5)
            r0.append(r3)
            goto L95
        L80:
            java.lang.String r4 = "L"
            r0.append(r4)
            java.lang.String r3 = r3.getName()
            java.lang.String r3 = r3.replace(r6, r5)
            r0.append(r3)
            java.lang.String r3 = ";"
            r0.append(r3)
        L95:
            int r2 = r2 + 1
            goto La
        L99:
            java.lang.String r7 = r0.toString()
            return r7
    }

    public static java.lang.String valueTypeName(java.lang.String... r4) {
            r0 = 0
            r4 = r4[r0]
            java.lang.String r1 = "const "
            boolean r1 = r4.startsWith(r1)
            r2 = 6
            if (r1 == 0) goto L10
            java.lang.String r4 = r4.substring(r2)
        L10:
            java.lang.String r1 = " const"
            boolean r3 = r4.endsWith(r1)
            if (r3 == 0) goto L1c
            java.lang.String r4 = J3.F.c(r2, r0, r4)
        L1c:
            java.lang.String r3 = "*"
            boolean r3 = r4.endsWith(r3)
            if (r3 != 0) goto L2c
            java.lang.String r3 = "&"
            boolean r3 = r4.endsWith(r3)
            if (r3 == 0) goto L31
        L2c:
            r3 = 1
            java.lang.String r4 = J3.F.c(r3, r0, r4)
        L31:
            boolean r1 = r4.endsWith(r1)
            if (r1 == 0) goto L3b
            java.lang.String r4 = J3.F.c(r2, r0, r4)
        L3b:
            return r4
    }

    public org.bytedeco.javacpp.tools.AdapterInformation adapterInformation(boolean r17, java.lang.String r18, java.lang.annotation.Annotation... r19) {
            r16 = this;
            r1 = r19
            java.lang.String r2 = " >"
            java.lang.String r3 = "< "
            int r0 = r1.length
            r4 = 0
            r5 = r18
            r6 = r4
        Lb:
            if (r6 >= r0) goto L39
            r7 = r1[r6]
            boolean r8 = r7 instanceof org.bytedeco.javacpp.annotation.Cast
            if (r8 == 0) goto L36
            org.bytedeco.javacpp.annotation.Cast r7 = (org.bytedeco.javacpp.annotation.Cast) r7
            java.lang.String[] r8 = r7.value()
            int r8 = r8.length
            if (r8 <= 0) goto L36
            java.lang.String[] r8 = r7.value()
            r8 = r8[r4]
            int r8 = r8.length()
            if (r8 <= 0) goto L36
            java.lang.String[] r5 = r7.value()
            r5 = r5[r4]
            java.lang.String[] r5 = new java.lang.String[]{r5}
            java.lang.String r5 = constValueTypeName(r5)
        L36:
            int r6 = r6 + 1
            goto Lb
        L39:
            int r6 = r1.length
            java.lang.String r0 = ""
            r8 = r0
            r10 = r4
            r11 = r10
            r9 = r5
            r5 = r8
            r0 = 0
        L42:
            if (r10 >= r6) goto L15c
            r12 = r1[r10]
            boolean r13 = r12 instanceof org.bytedeco.javacpp.annotation.Adapter
            if (r13 == 0) goto L4e
            r13 = r12
            org.bytedeco.javacpp.annotation.Adapter r13 = (org.bytedeco.javacpp.annotation.Adapter) r13
            goto L5a
        L4e:
            java.lang.Class r13 = r12.annotationType()
            java.lang.Class<org.bytedeco.javacpp.annotation.Adapter> r14 = org.bytedeco.javacpp.annotation.Adapter.class
            java.lang.annotation.Annotation r13 = r13.getAnnotation(r14)
            org.bytedeco.javacpp.annotation.Adapter r13 = (org.bytedeco.javacpp.annotation.Adapter) r13
        L5a:
            r15 = 1
            if (r13 == 0) goto L12d
            org.bytedeco.javacpp.tools.AdapterInformation r7 = new org.bytedeco.javacpp.tools.AdapterInformation
            r7.<init>()
            java.lang.String r0 = r13.value()
            r7.name = r0
            int r0 = r13.argc()
            r7.argc = r0
            if (r12 == r13) goto L12a
            java.lang.Class r0 = r12.annotationType()     // Catch: java.lang.Exception -> L99
            java.lang.Class<org.bytedeco.javacpp.annotation.Const> r13 = org.bytedeco.javacpp.annotation.Const.class
            boolean r13 = r0.isAnnotationPresent(r13)     // Catch: java.lang.Exception -> L99
            if (r13 == 0) goto L7d
            r11 = r15
        L7d:
            java.lang.String r13 = "value"
            java.lang.Class[] r14 = new java.lang.Class[r4]     // Catch: java.lang.Exception -> L99 java.lang.NoSuchMethodException -> L9d
            java.lang.reflect.Method r13 = r0.getDeclaredMethod(r13, r14)     // Catch: java.lang.Exception -> L99 java.lang.NoSuchMethodException -> L9d
            java.lang.Object[] r14 = new java.lang.Object[r4]     // Catch: java.lang.Exception -> L99 java.lang.NoSuchMethodException -> L9d
            java.lang.Object r13 = r13.invoke(r12, r14)     // Catch: java.lang.Exception -> L99 java.lang.NoSuchMethodException -> L9d
            java.lang.String r13 = r13.toString()     // Catch: java.lang.Exception -> L99 java.lang.NoSuchMethodException -> L9d
            if (r13 == 0) goto L9e
            int r14 = r13.length()     // Catch: java.lang.Exception -> L99 java.lang.NoSuchMethodException -> L9d
            if (r14 <= 0) goto L9e
            r9 = r13
            goto L9e
        L99:
            r0 = move-exception
            r13 = r16
            goto Lf8
        L9d:
            r9 = 0
        L9e:
            java.lang.Class<org.bytedeco.javacpp.annotation.Cast> r13 = org.bytedeco.javacpp.annotation.Cast.class
            java.lang.annotation.Annotation r0 = r0.getAnnotation(r13)     // Catch: java.lang.Exception -> L99
            org.bytedeco.javacpp.annotation.Cast r0 = (org.bytedeco.javacpp.annotation.Cast) r0     // Catch: java.lang.Exception -> L99
            if (r0 == 0) goto Lf5
            int r13 = r5.length()     // Catch: java.lang.Exception -> L99
            if (r13 != 0) goto Lf5
            java.lang.String[] r13 = r0.value()     // Catch: java.lang.Exception -> L99
            r5 = r13[r4]     // Catch: java.lang.Exception -> L99
            if (r9 == 0) goto Lcb
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L99
            r13.<init>()     // Catch: java.lang.Exception -> L99
            r13.append(r5)     // Catch: java.lang.Exception -> L99
            r13.append(r3)     // Catch: java.lang.Exception -> L99
            r13.append(r9)     // Catch: java.lang.Exception -> L99
            r13.append(r2)     // Catch: java.lang.Exception -> L99
            java.lang.String r5 = r13.toString()     // Catch: java.lang.Exception -> L99
        Lcb:
            java.lang.String[] r13 = r0.value()     // Catch: java.lang.Exception -> L99
            int r13 = r13.length     // Catch: java.lang.Exception -> L99
            if (r13 <= r15) goto Le7
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L99
            r13.<init>()     // Catch: java.lang.Exception -> L99
            r13.append(r5)     // Catch: java.lang.Exception -> L99
            java.lang.String[] r14 = r0.value()     // Catch: java.lang.Exception -> L99
            r14 = r14[r15]     // Catch: java.lang.Exception -> L99
            r13.append(r14)     // Catch: java.lang.Exception -> L99
            java.lang.String r5 = r13.toString()     // Catch: java.lang.Exception -> L99
        Le7:
            java.lang.String[] r13 = r0.value()     // Catch: java.lang.Exception -> L99
            int r13 = r13.length     // Catch: java.lang.Exception -> L99
            r14 = 2
            if (r13 <= r14) goto Lf5
            java.lang.String[] r0 = r0.value()     // Catch: java.lang.Exception -> L99
            r8 = r0[r14]     // Catch: java.lang.Exception -> L99
        Lf5:
            r13 = r16
            goto L113
        Lf8:
            org.bytedeco.javacpp.tools.Logger r14 = r13.logger
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            java.lang.String r4 = "Could not invoke the value() method on annotation \""
            r15.<init>(r4)
            r15.append(r12)
            java.lang.String r4 = "\": "
            r15.append(r4)
            r15.append(r0)
            java.lang.String r0 = r15.toString()
            r14.warn(r0)
        L113:
            if (r9 == 0) goto L128
            int r0 = r9.length()
            if (r0 <= 0) goto L128
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r4 = r7.name
            java.lang.String r0 = I3.C1283d.e(r0, r4, r3, r9, r2)
            r7.name = r0
        L128:
            r0 = r7
            goto L157
        L12a:
            r13 = r16
            goto L128
        L12d:
            r13 = r16
            boolean r4 = r12 instanceof org.bytedeco.javacpp.annotation.Const
            if (r4 == 0) goto L135
            r11 = r15
            goto L157
        L135:
            boolean r4 = r12 instanceof org.bytedeco.javacpp.annotation.Cast
            if (r4 == 0) goto L157
            org.bytedeco.javacpp.annotation.Cast r12 = (org.bytedeco.javacpp.annotation.Cast) r12
            java.lang.String[] r4 = r12.value()
            int r4 = r4.length
            if (r4 <= r15) goto L148
            java.lang.String[] r4 = r12.value()
            r5 = r4[r15]
        L148:
            java.lang.String[] r4 = r12.value()
            int r4 = r4.length
            r14 = 2
            if (r4 <= r14) goto L157
            java.lang.String[] r4 = r12.value()
            r4 = r4[r14]
            r8 = r4
        L157:
            int r10 = r10 + 1
            r4 = 0
            goto L42
        L15c:
            if (r0 == 0) goto L164
            r0.cast = r5
            r0.cast2 = r8
            r0.constant = r11
        L164:
            if (r17 == 0) goto L16a
            if (r11 == 0) goto L16a
            r7 = 0
            goto L16b
        L16a:
            r7 = r0
        L16b:
            return r7
    }

    public org.bytedeco.javacpp.tools.AdapterInformation adapterInformation(boolean r6, org.bytedeco.javacpp.tools.MethodInformation r7, int r8) {
            r5 = this;
            if (r6 == 0) goto L14
            java.lang.Class<?>[] r0 = r7.parameterTypes
            r0 = r0[r8]
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            if (r0 == r1) goto L12
            boolean r0 = r7.valueSetter
            if (r0 != 0) goto L12
            boolean r0 = r7.memberSetter
            if (r0 == 0) goto L14
        L12:
            r5 = 0
            return r5
        L14:
            java.lang.String r0 = r5.cast(r7, r8)
            r1 = 1
            if (r0 == 0) goto L2f
            java.lang.String r2 = "("
            boolean r2 = r0.startsWith(r2)
            if (r2 == 0) goto L2f
            java.lang.String r2 = ")"
            boolean r2 = r0.endsWith(r2)
            if (r2 == 0) goto L2f
            java.lang.String r0 = J3.F.c(r1, r1, r0)
        L2f:
            if (r0 == 0) goto L37
            int r2 = r0.length()
            if (r2 != 0) goto L46
        L37:
            java.lang.Class<?>[] r0 = r7.parameterTypes
            r0 = r0[r8]
            java.lang.annotation.Annotation[][] r2 = r7.parameterAnnotations
            r2 = r2[r8]
            java.lang.String[] r0 = r5.cppCastTypeName(r0, r2)
            r2 = 0
            r0 = r0[r2]
        L46:
            java.lang.String[] r0 = new java.lang.String[]{r0}
            java.lang.String r0 = valueTypeName(r0)
            java.lang.annotation.Annotation[][] r2 = r7.parameterAnnotations
            r2 = r2[r8]
            org.bytedeco.javacpp.tools.AdapterInformation r2 = r5.adapterInformation(r6, r0, r2)
            if (r2 != 0) goto L73
            java.lang.reflect.Method r3 = r7.pairedMethod
            if (r3 == 0) goto L73
            java.lang.Class<?>[] r4 = r7.parameterTypes
            int r4 = r4.length
            int r4 = r4 - r1
            if (r8 != r4) goto L73
            boolean r8 = r7.valueSetter
            if (r8 != 0) goto L6a
            boolean r7 = r7.memberSetter
            if (r7 == 0) goto L73
        L6a:
            java.lang.annotation.Annotation[] r7 = r3.getAnnotations()
            org.bytedeco.javacpp.tools.AdapterInformation r5 = r5.adapterInformation(r6, r0, r7)
            return r5
        L73:
            return r2
    }

    public java.lang.annotation.Annotation behavior(java.lang.annotation.Annotation... r8) {
            r7 = this;
            int r0 = r8.length
            r1 = 0
            r2 = 0
        L3:
            if (r2 >= r0) goto L4a
            r3 = r8[r2]
            boolean r4 = r3 instanceof org.bytedeco.javacpp.annotation.Function
            if (r4 != 0) goto L23
            boolean r4 = r3 instanceof org.bytedeco.javacpp.annotation.Allocator
            if (r4 != 0) goto L23
            boolean r4 = r3 instanceof org.bytedeco.javacpp.annotation.ArrayAllocator
            if (r4 != 0) goto L23
            boolean r4 = r3 instanceof org.bytedeco.javacpp.annotation.ValueSetter
            if (r4 != 0) goto L23
            boolean r4 = r3 instanceof org.bytedeco.javacpp.annotation.ValueGetter
            if (r4 != 0) goto L23
            boolean r4 = r3 instanceof org.bytedeco.javacpp.annotation.MemberGetter
            if (r4 != 0) goto L23
            boolean r4 = r3 instanceof org.bytedeco.javacpp.annotation.MemberSetter
            if (r4 == 0) goto L47
        L23:
            if (r1 == 0) goto L46
            org.bytedeco.javacpp.tools.Logger r4 = r7.logger
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Behavior annotation \""
            r5.<init>(r6)
            r5.append(r1)
            java.lang.String r6 = "\" already found. Ignoring superfluous annotation \""
            r5.append(r6)
            r5.append(r3)
            java.lang.String r3 = "\"."
            r5.append(r3)
            java.lang.String r3 = r5.toString()
            r4.warn(r3)
            goto L47
        L46:
            r1 = r3
        L47:
            int r2 = r2 + 1
            goto L3
        L4a:
            return r1
    }

    public java.lang.annotation.Annotation by(org.bytedeco.javacpp.tools.MethodInformation r4, int r5) {
            r3 = this;
            java.lang.annotation.Annotation[][] r0 = r4.parameterAnnotations
            r0 = r0[r5]
            java.lang.annotation.Annotation r0 = r3.by(r0)
            if (r0 != 0) goto L26
            java.lang.reflect.Method r1 = r4.pairedMethod
            if (r1 == 0) goto L26
            boolean r2 = r4.valueSetter
            if (r2 != 0) goto L16
            boolean r2 = r4.memberSetter
            if (r2 == 0) goto L26
        L16:
            java.lang.annotation.Annotation[][] r4 = r4.parameterAnnotations
            int r4 = r4.length
            int r4 = r4 + (-1)
            if (r5 != r4) goto L26
            java.lang.annotation.Annotation[] r4 = r1.getAnnotations()
            java.lang.annotation.Annotation r3 = r3.by(r4)
            return r3
        L26:
            return r0
    }

    public java.lang.annotation.Annotation by(java.lang.annotation.Annotation... r8) {
            r7 = this;
            int r0 = r8.length
            r1 = 0
            r2 = 0
        L3:
            if (r2 >= r0) goto L42
            r3 = r8[r2]
            boolean r4 = r3 instanceof org.bytedeco.javacpp.annotation.ByPtr
            if (r4 != 0) goto L1b
            boolean r4 = r3 instanceof org.bytedeco.javacpp.annotation.ByPtrPtr
            if (r4 != 0) goto L1b
            boolean r4 = r3 instanceof org.bytedeco.javacpp.annotation.ByPtrRef
            if (r4 != 0) goto L1b
            boolean r4 = r3 instanceof org.bytedeco.javacpp.annotation.ByRef
            if (r4 != 0) goto L1b
            boolean r4 = r3 instanceof org.bytedeco.javacpp.annotation.ByVal
            if (r4 == 0) goto L3f
        L1b:
            if (r1 == 0) goto L3e
            org.bytedeco.javacpp.tools.Logger r4 = r7.logger
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "\"By\" annotation \""
            r5.<init>(r6)
            r5.append(r1)
            java.lang.String r6 = "\" already found. Ignoring superfluous annotation \""
            r5.append(r6)
            r5.append(r3)
            java.lang.String r3 = "\"."
            r5.append(r3)
            java.lang.String r3 = r5.toString()
            r4.warn(r3)
            goto L3f
        L3e:
            r1 = r3
        L3f:
            int r2 = r2 + 1
            goto L3
        L42:
            return r1
    }

    public void call(org.bytedeco.javacpp.tools.MethodInformation r29, java.lang.String r30, boolean r31) {
            r28 = this;
            r0 = r28
            r1 = r29
            r2 = r30
            java.lang.String r3 = ""
            if (r31 == 0) goto Lc
            r4 = r3
            goto L15
        Lc:
            java.lang.Class<?> r4 = r1.throwsException
            if (r4 == 0) goto L13
            java.lang.String r4 = "        "
            goto L15
        L13:
            java.lang.String r4 = "    "
        L15:
            java.lang.Class<?>[] r5 = r1.parameterTypes
            int r6 = r5.length
            r8 = 0
            if (r6 <= 0) goto L23
            r5 = r5[r8]
            java.lang.Class<java.lang.Class> r6 = java.lang.Class.class
            if (r5 != r6) goto L23
            r5 = 1
            goto L24
        L23:
            r5 = r8
        L24:
            java.lang.reflect.Method r6 = r1.method
            java.lang.Class<org.bytedeco.javacpp.annotation.Index> r9 = org.bytedeco.javacpp.annotation.Index.class
            java.lang.annotation.Annotation r6 = r6.getAnnotation(r9)
            org.bytedeco.javacpp.annotation.Index r6 = (org.bytedeco.javacpp.annotation.Index) r6
            if (r6 != 0) goto L3a
            java.lang.reflect.Method r10 = r1.pairedMethod
            if (r10 == 0) goto L3a
            java.lang.annotation.Annotation r6 = r10.getAnnotation(r9)
            org.bytedeco.javacpp.annotation.Index r6 = (org.bytedeco.javacpp.annotation.Index) r6
        L3a:
            boolean r9 = r1.deallocator
            if (r9 == 0) goto L76
            java.io.PrintWriter r1 = r0.out
            java.lang.String r2 = "void* allocatedAddress = jlong_to_ptr(arg0);"
            java.lang.String r2 = r4.concat(r2)
            r1.println(r2)
            java.io.PrintWriter r1 = r0.out
            java.lang.String r2 = "void (*deallocatorAddress)(void*) = (void(*)(void*))jlong_to_ptr(arg1);"
            java.lang.String r2 = r4.concat(r2)
            r1.println(r2)
            java.io.PrintWriter r1 = r0.out
            java.lang.String r2 = "if (deallocatorAddress != NULL && allocatedAddress != NULL) {"
            java.lang.String r2 = r4.concat(r2)
            r1.println(r2)
            java.io.PrintWriter r1 = r0.out
            java.lang.String r2 = "    (*deallocatorAddress)(allocatedAddress);"
            java.lang.String r2 = r4.concat(r2)
            r1.println(r2)
            java.io.PrintWriter r0 = r0.out
            java.lang.String r1 = "}"
            java.lang.String r1 = r4.concat(r1)
            r0.println(r1)
            return
        L76:
            java.lang.Class<?> r9 = r1.cls
            java.lang.Class<org.bytedeco.javacpp.FunctionPointer> r10 = org.bytedeco.javacpp.FunctionPointer.class
            boolean r9 = r10.isAssignableFrom(r9)
            java.lang.String r11 = "["
            java.lang.Class<org.bytedeco.javacpp.annotation.Namespace> r12 = org.bytedeco.javacpp.annotation.Namespace.class
            java.lang.String r13 = "ptr->"
            java.lang.Class r14 = java.lang.Long.TYPE
            java.lang.Class<java.lang.String> r15 = java.lang.String.class
            r16 = 1
            java.lang.String r7 = "."
            java.lang.String r8 = "(*ptr)"
            r18 = r3
            java.lang.Class<org.bytedeco.javacpp.Pointer> r3 = org.bytedeco.javacpp.Pointer.class
            java.lang.String r19 = " = "
            r20 = r5
            java.lang.String r5 = "*"
            r21 = r6
            java.lang.String r6 = ", "
            r22 = r9
            java.lang.String r9 = "ptr"
            r23 = r11
            java.lang.String r11 = "("
            r24 = r6
            java.lang.String r6 = ")"
            if (r22 != 0) goto L250
            r22 = r6
            boolean r6 = r1.valueGetter
            if (r6 != 0) goto Lc3
            boolean r6 = r1.valueSetter
            if (r6 != 0) goto Lc3
            boolean r6 = r1.memberGetter
            if (r6 != 0) goto Lc3
            boolean r6 = r1.memberSetter
            if (r6 == 0) goto Lbd
            goto Lc3
        Lbd:
            r25 = r5
            r26 = r11
            goto L254
        Lc3:
            java.lang.Class<?>[] r6 = r1.parameterTypes
            int r6 = r6.length
            int r6 = r6 + (-1)
            r25 = r5
            boolean r5 = r1.valueSetter
            r31 = r5
            java.lang.String r5 = "memcpy("
            r26 = r11
            if (r31 != 0) goto Ldc
            boolean r11 = r1.memberSetter
            if (r11 == 0) goto Ld9
            goto Ldc
        Ld9:
            r11 = r16
            goto L12a
        Ldc:
            java.lang.annotation.Annotation r11 = r0.by(r1, r6)
            boolean r11 = r11 instanceof org.bytedeco.javacpp.annotation.ByRef
            if (r11 != 0) goto Ld9
            r11 = 0
            org.bytedeco.javacpp.tools.AdapterInformation r27 = r0.adapterInformation(r11, r1, r6)
            if (r27 != 0) goto Ld9
            java.lang.Class<?>[] r11 = r1.parameterTypes
            r11 = r11[r6]
            if (r11 != r15) goto Ld9
            boolean r2 = asUtf16(r1, r6)
            if (r2 == 0) goto L114
            java.io.PrintWriter r2 = r0.out
            java.lang.String r4 = r4.concat(r5)
            r2.print(r4)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = ", (std::char_traits<char16_t>::length(ptr"
            r2.<init>(r4)
            r2.append(r6)
            java.lang.String r4 = ") + 1) * sizeof(char16_t))"
            r2.append(r4)
            java.lang.String r2 = r2.toString()
            goto L121
        L114:
            java.io.PrintWriter r2 = r0.out
            java.lang.String r5 = "strcpy((char*)"
            java.lang.String r4 = r4.concat(r5)
            r2.print(r4)
            r2 = r22
        L121:
            r4 = r2
            r6 = r16
            r5 = r20
            r2 = r24
            goto L198
        L12a:
            if (r6 < r11) goto L173
            java.lang.Class<?>[] r6 = r1.parameterTypes
            r17 = 0
            r6 = r6[r17]
            boolean r6 = r6.isArray()
            if (r6 == 0) goto L173
            java.lang.Class<?>[] r6 = r1.parameterTypes
            r6 = r6[r17]
            java.lang.Class r6 = r6.getComponentType()
            boolean r6 = r6.isPrimitive()
            if (r6 == 0) goto L173
            java.lang.Class<?>[] r6 = r1.parameterTypes
            r6 = r6[r11]
            java.lang.Class r11 = java.lang.Integer.TYPE
            if (r6 == r11) goto L150
            if (r6 != r14) goto L173
        L150:
            java.io.PrintWriter r2 = r0.out
            java.lang.String r4 = r4.concat(r5)
            r2.print(r4)
            boolean r2 = r1.memberGetter
            if (r2 != 0) goto L165
            boolean r2 = r1.valueGetter
            if (r2 == 0) goto L162
            goto L165
        L162:
            java.lang.String r2 = ", ptr0 + arg1, "
            goto L16e
        L165:
            java.io.PrintWriter r2 = r0.out
            java.lang.String r4 = "ptr0 + arg1, "
            r2.print(r4)
            r2 = r24
        L16e:
            java.lang.String r4 = " * sizeof(*ptr0))"
            r5 = 2
            r6 = 1
            goto L198
        L173:
            java.io.PrintWriter r5 = r0.out
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r4)
            r6.append(r2)
            java.lang.String r2 = r6.toString()
            r5.print(r2)
            boolean r2 = r1.valueGetter
            if (r2 != 0) goto L18f
            boolean r2 = r1.memberGetter
            if (r2 == 0) goto L191
        L18f:
            r19 = r18
        L191:
            r4 = r18
            r2 = r19
            r5 = r20
            r6 = 0
        L198:
            int r11 = r1.modifiers
            boolean r11 = java.lang.reflect.Modifier.isStatic(r11)
            if (r11 != 0) goto L1a8
            java.lang.Class<?> r11 = r1.cls
            boolean r3 = r3.isAssignableFrom(r11)
            if (r3 != 0) goto L1ae
        L1a8:
            r30 = r4
            r19 = r5
            goto L23c
        L1ae:
            boolean r3 = r1.memberGetter
            if (r3 != 0) goto L1b6
            boolean r3 = r1.memberSetter
            if (r3 == 0) goto L1bb
        L1b6:
            r30 = r4
            r19 = r5
            goto L20d
        L1bb:
            java.lang.Class<?> r3 = r1.returnType
            java.lang.annotation.Annotation[] r11 = r1.annotations
            java.lang.String r3 = r0.cast(r3, r11)
            if (r21 != 0) goto L1f5
            int r11 = r3.length()
            if (r11 <= 0) goto L1f5
            java.io.PrintWriter r11 = r0.out
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r30 = r4
            java.lang.String r4 = "*("
            r13.<init>(r4)
            int r4 = r3.length()
            r31 = r4
            r19 = r5
            r4 = 1
            int r5 = r31 + (-1)
            java.lang.String r3 = r3.substring(r4, r5)
            r13.append(r3)
            java.lang.String r3 = "*)&"
            r13.append(r3)
            java.lang.String r3 = r13.toString()
            r11.print(r3)
            goto L1f9
        L1f5:
            r30 = r4
            r19 = r5
        L1f9:
            java.io.PrintWriter r3 = r0.out
            if (r21 == 0) goto L1fe
            goto L209
        L1fe:
            int r4 = r1.dim
            if (r4 > 0) goto L208
            if (r6 == 0) goto L205
            goto L208
        L205:
            java.lang.String r8 = "*ptr"
            goto L209
        L208:
            r8 = r9
        L209:
            r3.print(r8)
            goto L245
        L20d:
            if (r21 == 0) goto L224
            java.io.PrintWriter r3 = r0.out
            r3.print(r8)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r7)
            java.lang.String[] r4 = r1.memberName
            r17 = 0
            r4 = r4[r17]
            java.lang.String r2 = J3.B.a(r3, r4, r2)
            goto L245
        L224:
            r17 = 0
            java.io.PrintWriter r3 = r0.out
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r13)
            java.lang.String[] r5 = r1.memberName
            r5 = r5[r17]
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            r3.print(r4)
            goto L245
        L23c:
            java.io.PrintWriter r3 = r0.out
            java.lang.String r4 = cppScopeName(r1)
            r3.print(r4)
        L245:
            r3 = r30
            r20 = r19
        L249:
            r5 = r25
            r4 = r26
        L24d:
            r11 = 0
            goto L518
        L250:
            r22 = r6
            goto Lbd
        L254:
            boolean r5 = r1.bufferGetter
            if (r5 == 0) goto L273
            java.io.PrintWriter r3 = r0.out
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r4)
            r5.append(r2)
            r5.append(r9)
            java.lang.String r2 = r5.toString()
            r3.print(r2)
            r2 = r18
            r3 = r2
            goto L249
        L273:
            java.io.PrintWriter r5 = r0.out
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r4)
            r6.append(r2)
            java.lang.String r2 = r6.toString()
            r5.print(r2)
            java.lang.Class<?> r2 = r1.cls
            boolean r2 = r10.isAssignableFrom(r2)
            if (r2 == 0) goto L2e9
            java.lang.Class<?> r2 = r1.cls
            boolean r2 = r2.isAnnotationPresent(r12)
            if (r2 == 0) goto L2c0
            java.io.PrintWriter r2 = r0.out
            java.lang.String r3 = "(ptr0->*(ptr->ptr))"
            r2.print(r3)
            boolean r2 = r1.valueGetter
            if (r2 != 0) goto L2b3
            boolean r3 = r1.valueSetter
            if (r3 == 0) goto L2a7
            goto L2b3
        L2a7:
            r3 = r22
            r5 = r25
            r2 = r26
            r4 = r2
        L2ae:
            r11 = 0
            r20 = 1
            goto L518
        L2b3:
            if (r2 == 0) goto L2b7
            r19 = r18
        L2b7:
            r3 = r18
            r2 = r19
            r5 = r25
            r4 = r26
            goto L2ae
        L2c0:
            boolean r2 = r1.valueGetter
            if (r2 != 0) goto L2d6
            boolean r2 = r1.valueSetter
            if (r2 == 0) goto L2c9
            goto L2d6
        L2c9:
            java.io.PrintWriter r2 = r0.out
            java.lang.String r3 = "(*ptr->ptr)"
            r2.print(r3)
        L2d0:
            r5 = r25
            r4 = r26
            goto L513
        L2d6:
            java.io.PrintWriter r2 = r0.out
            java.lang.String r3 = "ptr->ptr"
            r2.print(r3)
            boolean r2 = r1.valueGetter
            if (r2 == 0) goto L2e3
            r19 = r18
        L2e3:
            r3 = r18
            r2 = r19
            goto L249
        L2e9:
            boolean r2 = r1.allocator
            java.lang.String r4 = "JavaCPP_"
            if (r2 == 0) goto L36c
            java.lang.Class<?> r2 = r1.cls
            java.lang.String[] r2 = r0.cppTypeName(r2)
            java.lang.String r5 = valueTypeName(r2)
            java.util.Map<java.lang.Class, java.util.Set<java.lang.String>> r6 = r0.virtualFunctions
            java.lang.Class<?> r8 = r1.cls
            boolean r6 = r6.containsKey(r8)
            if (r6 == 0) goto L313
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r4)
            java.lang.String r4 = mangle(r5)
            r6.append(r4)
            java.lang.String r5 = r6.toString()
        L313:
            java.lang.Class<?> r4 = r1.cls
            if (r4 != r3) goto L31b
            r2 = r18
            r4 = r2
            goto L369
        L31b:
            java.lang.reflect.Method r3 = r1.method
            java.lang.Class<org.bytedeco.javacpp.annotation.Name> r4 = org.bytedeco.javacpp.annotation.Name.class
            boolean r3 = r3.isAnnotationPresent(r4)
            if (r3 == 0) goto L331
            java.io.PrintWriter r2 = r0.out
            java.lang.String[] r3 = r1.memberName
            r17 = 0
            r3 = r3[r17]
            r2.print(r3)
            goto L365
        L331:
            java.io.PrintWriter r3 = r0.out
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.Class<?> r6 = r1.cls
            java.lang.reflect.Method r8 = r1.method
            boolean r6 = noException(r6, r8)
            if (r6 == 0) goto L345
            java.lang.String r6 = "new (std::nothrow) "
            goto L347
        L345:
            java.lang.String r6 = "new "
        L347:
            r4.append(r6)
            r4.append(r5)
            r16 = 1
            r2 = r2[r16]
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            r3.print(r2)
            boolean r2 = r1.arrayAllocator
            if (r2 == 0) goto L365
            java.lang.String r2 = "]"
            r4 = r2
            r2 = r23
            goto L369
        L365:
            r4 = r22
            r2 = r26
        L369:
            r3 = r4
            goto L249
        L36c:
            int r2 = r1.modifiers
            boolean r2 = java.lang.reflect.Modifier.isStatic(r2)
            if (r2 != 0) goto L37c
            java.lang.Class<?> r2 = r1.cls
            boolean r2 = r3.isAssignableFrom(r2)
            if (r2 != 0) goto L382
        L37c:
            r5 = r25
            r4 = r26
            goto L50a
        L382:
            java.lang.String[] r2 = r1.memberName
            r17 = 0
            r2 = r2[r17]
            java.lang.Class<?> r3 = r1.cls
            java.lang.String[] r3 = r0.cppTypeName(r3)
            java.lang.String r3 = valueTypeName(r3)
            java.util.Map<java.lang.Class, java.util.Set<java.lang.String>> r5 = r0.virtualFunctions
            java.lang.Class<?> r6 = r1.cls
            boolean r5 = r5.containsKey(r6)
            if (r5 == 0) goto L414
            if (r31 != 0) goto L414
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r4)
            java.lang.String r3 = mangle(r3)
            r5.append(r3)
            java.lang.String r3 = r5.toString()
            java.lang.reflect.Method r4 = r1.method
            int r4 = r4.getModifiers()
            boolean r4 = java.lang.reflect.Modifier.isPublic(r4)
            if (r4 == 0) goto L3d4
            java.io.PrintWriter r4 = r0.out
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "(dynamic_cast<"
            r5.<init>(r6)
            r5.append(r3)
            java.lang.String r6 = "*>(ptr) != NULL ? "
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            r4.print(r5)
            r4 = 1
            goto L3d5
        L3d4:
            r4 = 0
        L3d5:
            java.lang.reflect.Method r5 = r1.method
            java.lang.Class<org.bytedeco.javacpp.annotation.Virtual> r6 = org.bytedeco.javacpp.annotation.Virtual.class
            boolean r5 = r5.isAnnotationPresent(r6)
            if (r5 == 0) goto L3ef
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r5 = "super_"
            r2.<init>(r5)
            java.lang.String r5 = r1.name
            r2.append(r5)
            java.lang.String r2 = r2.toString()
        L3ef:
            java.io.PrintWriter r5 = r0.out
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r8 = "(("
            r6.<init>(r8)
            r6.append(r3)
            java.lang.String r3 = "*)ptr)->"
            r6.append(r3)
            r6.append(r2)
            java.lang.String r2 = r6.toString()
            r5.print(r2)
            r11 = r4
            r3 = r22
            r5 = r25
            r2 = r26
            r4 = r2
            goto L518
        L414:
            if (r31 == 0) goto L452
            java.lang.reflect.Method r3 = r1.method
            java.lang.Class r3 = r3.getDeclaringClass()
            java.lang.Class<?> r4 = r1.cls
            if (r3 == r4) goto L452
            java.lang.reflect.Method r3 = r1.method
            java.lang.Class r3 = r3.getDeclaringClass()
            java.lang.String[] r3 = r0.cppTypeName(r3)
            java.io.PrintWriter r4 = r0.out
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "(("
            r5.<init>(r6)
            r17 = 0
            r6 = r3[r17]
            r5.append(r6)
            r16 = 1
            r3 = r3[r16]
            r5.append(r3)
            java.lang.String r3 = ")ptr)->"
            r5.append(r3)
            r5.append(r2)
            java.lang.String r2 = r5.toString()
            r4.print(r2)
            goto L2d0
        L452:
            if (r21 == 0) goto L470
            java.io.PrintWriter r3 = r0.out
            r3.print(r8)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r7)
            r3.append(r2)
            r4 = r26
            r3.append(r4)
            java.lang.String r2 = r3.toString()
            r3 = r22
            r5 = r25
            goto L24d
        L470:
            r4 = r26
            java.lang.String r3 = "operator"
            boolean r3 = r2.startsWith(r3)
            if (r3 == 0) goto L485
            r3 = 8
            java.lang.String r3 = r2.substring(r3)
            java.lang.String r3 = r3.trim()
            goto L487
        L485:
            r3 = r18
        L487:
            java.lang.Class<?>[] r5 = r1.parameterTypes
            int r5 = r5.length
            if (r5 <= 0) goto L4fe
            java.lang.String r5 = "="
            boolean r5 = r3.equals(r5)
            if (r5 != 0) goto L4ed
            java.lang.String r5 = "+"
            boolean r5 = r3.equals(r5)
            if (r5 != 0) goto L4ed
            java.lang.String r5 = "-"
            boolean r5 = r3.equals(r5)
            if (r5 != 0) goto L4ed
            r5 = r25
            boolean r6 = r3.equals(r5)
            if (r6 != 0) goto L4ef
            java.lang.String r6 = "/"
            boolean r6 = r3.equals(r6)
            if (r6 != 0) goto L4ef
            java.lang.String r6 = "%"
            boolean r6 = r3.equals(r6)
            if (r6 != 0) goto L4ef
            java.lang.String r6 = "=="
            boolean r6 = r3.equals(r6)
            if (r6 != 0) goto L4ef
            java.lang.String r6 = "!="
            boolean r6 = r3.equals(r6)
            if (r6 != 0) goto L4ef
            java.lang.String r6 = "<"
            boolean r6 = r3.equals(r6)
            if (r6 != 0) goto L4ef
            java.lang.String r6 = ">"
            boolean r6 = r3.equals(r6)
            if (r6 != 0) goto L4ef
            java.lang.String r6 = "<="
            boolean r6 = r3.equals(r6)
            if (r6 != 0) goto L4ef
            java.lang.String r6 = ">="
            boolean r6 = r3.equals(r6)
            if (r6 == 0) goto L500
            goto L4ef
        L4ed:
            r5 = r25
        L4ef:
            java.io.PrintWriter r2 = r0.out
            java.lang.String r6 = "((*ptr)"
            r2.print(r6)
            java.lang.String r2 = r3.concat(r4)
            java.lang.String r3 = "))"
            goto L24d
        L4fe:
            r5 = r25
        L500:
            java.io.PrintWriter r3 = r0.out
            java.lang.String r2 = r13.concat(r2)
            r3.print(r2)
            goto L513
        L50a:
            java.io.PrintWriter r2 = r0.out
            java.lang.String r3 = cppScopeName(r1)
            r2.print(r3)
        L513:
            r2 = r4
            r3 = r22
            goto L24d
        L518:
            r6 = r20
        L51a:
            java.lang.Class<?>[] r8 = r1.parameterTypes
            int r8 = r8.length
            if (r6 > r8) goto L56a
            int r8 = r1.dim
            int r8 = r20 + r8
            if (r6 != r8) goto L563
            java.lang.String[] r8 = r1.memberName
            int r13 = r8.length
            r19 = r8
            r8 = 1
            if (r13 <= r8) goto L536
            java.io.PrintWriter r13 = r0.out
            r16 = r8
            r8 = r19[r16]
            r13.print(r8)
        L536:
            java.io.PrintWriter r8 = r0.out
            r8.print(r2)
            boolean r8 = r1.withEnv
            if (r8 == 0) goto L563
            java.io.PrintWriter r8 = r0.out
            int r13 = r1.modifiers
            boolean r13 = java.lang.reflect.Modifier.isStatic(r13)
            if (r13 == 0) goto L54c
            java.lang.String r13 = "env, cls"
            goto L54e
        L54c:
            java.lang.String r13 = "env, obj"
        L54e:
            r8.print(r13)
            java.lang.Class<?>[] r8 = r1.parameterTypes
            int r8 = r8.length
            int r8 = r8 - r20
            int r13 = r1.dim
            int r8 = r8 - r13
            if (r8 <= 0) goto L563
            java.io.PrintWriter r8 = r0.out
            r13 = r24
            r8.print(r13)
            goto L565
        L563:
            r13 = r24
        L565:
            java.lang.Class<?>[] r8 = r1.parameterTypes
            int r8 = r8.length
            if (r6 != r8) goto L572
        L56a:
            r31 = r11
            r12 = r22
            r22 = r3
            goto L898
        L572:
            int r8 = r1.dim
            int r8 = r20 + r8
            if (r6 >= r8) goto L5b0
            if (r21 == 0) goto L584
            java.lang.String r8 = r21.function()
            int r8 = r8.length()
            if (r8 != 0) goto L589
        L584:
            r19 = r2
            r24 = r7
            goto L5a8
        L589:
            java.io.PrintWriter r8 = r0.out
            r19 = r2
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r7)
            r24 = r7
            java.lang.String r7 = r21.function()
            r2.append(r7)
            r2.append(r4)
            java.lang.String r2 = r2.toString()
            r8.print(r2)
        L5a5:
            r7 = r23
            goto L5b5
        L5a8:
            java.io.PrintWriter r2 = r0.out
            r7 = r23
            r2.print(r7)
            goto L5b5
        L5b0:
            r19 = r2
            r24 = r7
            goto L5a5
        L5b5:
            java.lang.annotation.Annotation r2 = r0.by(r1, r6)
            java.lang.String r8 = r0.cast(r1, r6)
            r23 = r7
            boolean[] r7 = r1.parameterRaw
            boolean r7 = r7[r6]
            if (r7 == 0) goto L5c9
            r7 = 0
        L5c6:
            r30 = r8
            goto L5d1
        L5c9:
            r7 = 0
            org.bytedeco.javacpp.tools.AdapterInformation r25 = r0.adapterInformation(r7, r1, r6)
            r7 = r25
            goto L5c6
        L5d1:
            java.lang.Class<?> r8 = r1.cls
            boolean r8 = r10.isAssignableFrom(r8)
            if (r8 == 0) goto L608
            java.lang.Class<?> r8 = r1.cls
            boolean r8 = r8.isAnnotationPresent(r12)
            if (r8 != 0) goto L608
            boolean r8 = r1.valueSetter
            if (r8 == 0) goto L608
            java.lang.Class<?> r8 = r1.cls
            java.lang.String[] r8 = r0.cppTypeName(r8)
            r30 = r8
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>(r4)
            r31 = r11
            r17 = 0
            r11 = r30[r17]
            r8.append(r11)
            r16 = 1
            r11 = r30[r16]
            r25 = r12
            r12 = r22
            java.lang.String r8 = J3.B.a(r8, r11, r12)
            goto L612
        L608:
            r31 = r11
            r25 = r12
            r12 = r22
            r17 = 0
            r8 = r30
        L612:
            java.lang.Class<?>[] r11 = r1.parameterTypes
            r11 = r11[r6]
            r22 = r3
            java.lang.Class<java.lang.Enum> r3 = java.lang.Enum.class
            boolean r3 = r3.isAssignableFrom(r11)
            if (r3 == 0) goto L63e
            r11 = 1
            r0.accessesEnums = r11
            java.io.PrintWriter r2 = r0.out
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r8)
            java.lang.String r7 = "val"
            r3.append(r7)
            r3.append(r6)
            java.lang.String r3 = r3.toString()
            r2.print(r3)
            goto L713
        L63e:
            java.lang.String r3 = "(void*)"
            boolean r3 = r3.equals(r8)
            if (r3 != 0) goto L64e
            java.lang.String r3 = "(void *)"
            boolean r3 = r3.equals(r8)
            if (r3 == 0) goto L66c
        L64e:
            java.lang.Class<?>[] r3 = r1.parameterTypes
            r3 = r3[r6]
            if (r3 != r14) goto L66c
            java.io.PrintWriter r2 = r0.out
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r7 = "jlong_to_ptr(arg"
            r3.<init>(r7)
            r3.append(r6)
            r3.append(r12)
            java.lang.String r3 = r3.toString()
            r2.print(r3)
            goto L713
        L66c:
            java.lang.Class<?>[] r3 = r1.parameterTypes
            r3 = r3[r6]
            boolean r3 = r3.isPrimitive()
            if (r3 == 0) goto L6b6
            boolean r3 = r2 instanceof org.bytedeco.javacpp.annotation.ByPtr
            if (r3 != 0) goto L695
            boolean r3 = r2 instanceof org.bytedeco.javacpp.annotation.ByPtrRef
            if (r3 == 0) goto L67f
            goto L695
        L67f:
            boolean r3 = r2 instanceof org.bytedeco.javacpp.annotation.ByVal
            if (r3 != 0) goto L687
            boolean r2 = r2 instanceof org.bytedeco.javacpp.annotation.ByRef
            if (r2 == 0) goto L69c
        L687:
            java.lang.String r2 = "*)"
            boolean r2 = r8.endsWith(r2)
            if (r2 == 0) goto L69c
            java.io.PrintWriter r2 = r0.out
            r2.print(r5)
            goto L69c
        L695:
            java.io.PrintWriter r2 = r0.out
            java.lang.String r3 = "&"
            r2.print(r3)
        L69c:
            java.io.PrintWriter r2 = r0.out
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r8)
            java.lang.String r7 = "arg"
            r3.append(r7)
            r3.append(r6)
            java.lang.String r3 = r3.toString()
            r2.print(r3)
            goto L713
        L6b6:
            if (r7 == 0) goto L719
            java.lang.String r2 = r7.cast
            java.lang.String r2 = r2.trim()
            int r3 = r2.length()
            if (r3 <= 0) goto L6d4
            boolean r3 = r2.startsWith(r4)
            if (r3 != 0) goto L6d4
            boolean r3 = r2.endsWith(r12)
            if (r3 != 0) goto L6d4
            java.lang.String r2 = F9.j.c(r4, r2, r12)
        L6d4:
            java.lang.String r3 = r7.cast2
            java.lang.String r3 = r3.trim()
            int r8 = r3.length()
            if (r8 <= 0) goto L6f0
            boolean r8 = r3.startsWith(r4)
            if (r8 != 0) goto L6f0
            boolean r8 = r3.endsWith(r12)
            if (r8 != 0) goto L6f0
            java.lang.String r3 = F9.j.c(r4, r3, r12)
        L6f0:
            java.io.PrintWriter r8 = r0.out
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r11.append(r2)
            r11.append(r3)
            java.lang.String r2 = "adapter"
            r11.append(r2)
            r11.append(r6)
            java.lang.String r2 = r11.toString()
            r8.print(r2)
            int r2 = r7.argc
            r16 = 1
            int r2 = r2 + (-1)
            int r6 = r6 + r2
        L713:
            r26 = r4
            r27 = r10
            goto L853
        L719:
            java.lang.Class<?>[] r3 = r1.parameterTypes
            r3 = r3[r6]
            boolean r3 = r10.isAssignableFrom(r3)
            if (r3 == 0) goto L791
            boolean r3 = r2 instanceof org.bytedeco.javacpp.annotation.ByVal
            if (r3 != 0) goto L72b
            boolean r7 = r2 instanceof org.bytedeco.javacpp.annotation.ByRef
            if (r7 == 0) goto L731
        L72b:
            int r7 = r8.length()
            if (r7 <= 0) goto L791
        L731:
            boolean r7 = r2 instanceof org.bytedeco.javacpp.annotation.ByPtrRef
            if (r7 == 0) goto L754
            java.io.PrintWriter r2 = r0.out
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r8)
            java.lang.String r7 = "(ptr"
            r3.append(r7)
            r3.append(r6)
            java.lang.String r7 = "->ptr)"
            r3.append(r7)
            java.lang.String r3 = r3.toString()
            r2.print(r3)
            goto L713
        L754:
            if (r3 != 0) goto L75a
            boolean r3 = r2 instanceof org.bytedeco.javacpp.annotation.ByRef
            if (r3 == 0) goto L75f
        L75a:
            java.io.PrintWriter r3 = r0.out
            r3.print(r5)
        L75f:
            java.io.PrintWriter r3 = r0.out
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r8)
            java.lang.String r8 = "(ptr"
            r7.append(r8)
            r7.append(r6)
            java.lang.String r8 = " == NULL ? NULL : "
            r7.append(r8)
            boolean r2 = r2 instanceof org.bytedeco.javacpp.annotation.ByPtrPtr
            if (r2 == 0) goto L77d
            java.lang.String r2 = "&ptr"
            goto L77e
        L77d:
            r2 = r9
        L77e:
            r7.append(r2)
            r7.append(r6)
            java.lang.String r2 = "->ptr)"
            r7.append(r2)
            java.lang.String r2 = r7.toString()
            r3.print(r2)
            goto L713
        L791:
            boolean r3 = r2 instanceof org.bytedeco.javacpp.annotation.ByVal
            if (r3 != 0) goto L7e3
            boolean r7 = r2 instanceof org.bytedeco.javacpp.annotation.ByRef
            if (r7 == 0) goto L7a0
            java.lang.Class<?>[] r7 = r1.parameterTypes
            r7 = r7[r6]
            if (r7 == r15) goto L7a0
            goto L7e3
        L7a0:
            boolean r2 = r2 instanceof org.bytedeco.javacpp.annotation.ByPtrPtr
            if (r2 == 0) goto L7ca
            java.io.PrintWriter r2 = r0.out
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r8)
            java.lang.String r7 = "(arg"
            r3.append(r7)
            r3.append(r6)
            java.lang.String r7 = " == NULL ? NULL : &ptr"
            r3.append(r7)
            r3.append(r6)
            r3.append(r12)
            java.lang.String r3 = r3.toString()
            r2.print(r3)
            goto L713
        L7ca:
            java.io.PrintWriter r2 = r0.out
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r8)
            r3.append(r9)
            r3.append(r6)
            java.lang.String r3 = r3.toString()
            r2.print(r3)
            goto L713
        L7e3:
            boolean r7 = r2 instanceof org.bytedeco.javacpp.annotation.ByRef
            if (r7 == 0) goto L7ef
            r11 = r2
            org.bytedeco.javacpp.annotation.ByRef r11 = (org.bytedeco.javacpp.annotation.ByRef) r11
            boolean r11 = r11.value()
            goto L7f1
        L7ef:
            r11 = r17
        L7f1:
            if (r3 == 0) goto L7fa
            org.bytedeco.javacpp.annotation.ByVal r2 = (org.bytedeco.javacpp.annotation.ByVal) r2
            java.lang.String r2 = r2.nullValue()
            goto L805
        L7fa:
            if (r7 == 0) goto L803
            org.bytedeco.javacpp.annotation.ByRef r2 = (org.bytedeco.javacpp.annotation.ByRef) r2
            java.lang.String r2 = r2.nullValue()
            goto L805
        L803:
            r2 = r18
        L805:
            if (r11 == 0) goto L80e
            java.io.PrintWriter r3 = r0.out
            java.lang.String r7 = "std::move("
            r3.print(r7)
        L80e:
            java.io.PrintWriter r3 = r0.out
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            int r26 = r2.length()
            if (r26 <= 0) goto L839
            r26 = r4
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r9)
            r4.append(r6)
            r27 = r10
            java.lang.String r10 = " == NULL ? "
            r4.append(r10)
            r4.append(r2)
            java.lang.String r2 = " : "
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            goto L83f
        L839:
            r26 = r4
            r27 = r10
            r2 = r18
        L83f:
            G4.A.c(r7, r2, r5, r8, r9)
            r7.append(r6)
            java.lang.String r2 = r7.toString()
            r3.print(r2)
            if (r11 == 0) goto L853
            java.io.PrintWriter r2 = r0.out
            r2.print(r12)
        L853:
            int r2 = r1.dim
            int r2 = r20 + r2
            if (r6 >= r2) goto L874
            if (r21 == 0) goto L86c
            java.lang.String r2 = r21.function()
            int r2 = r2.length()
            if (r2 != 0) goto L866
            goto L86c
        L866:
            java.io.PrintWriter r2 = r0.out
            r2.print(r12)
            goto L882
        L86c:
            java.io.PrintWriter r2 = r0.out
            java.lang.String r3 = "]"
            r2.print(r3)
            goto L882
        L874:
            java.lang.Class<?>[] r2 = r1.parameterTypes
            int r2 = r2.length
            r16 = 1
            int r2 = r2 + (-1)
            if (r6 >= r2) goto L882
            java.io.PrintWriter r2 = r0.out
            r2.print(r13)
        L882:
            int r6 = r6 + 1
            r11 = r31
            r2 = r19
            r3 = r22
            r7 = r24
            r4 = r26
            r10 = r27
            r22 = r12
            r24 = r13
            r12 = r25
            goto L51a
        L898:
            java.io.PrintWriter r2 = r0.out
            r3 = r22
            r2.print(r3)
            java.lang.String[] r2 = r1.memberName
            int r3 = r2.length
            r4 = 2
            if (r3 <= r4) goto L8ac
            java.io.PrintWriter r3 = r0.out
            r2 = r2[r4]
            r3.print(r2)
        L8ac:
            if (r31 == 0) goto L8b9
            java.lang.String r2 = " : "
            r11 = 1
            r0.call(r1, r2, r11)
            java.io.PrintWriter r0 = r0.out
            r0.print(r12)
        L8b9:
            return
    }

    public void callback(java.lang.Class<?> r44, java.lang.reflect.Method r45, java.lang.String r46, int r47, boolean r48, org.bytedeco.javacpp.tools.MethodInformation r49) {
            r43 = this;
            r0 = r43
            r1 = r44
            r5 = r49
            java.lang.Class r6 = r45.getReturnType()
            java.lang.Class[] r7 = r45.getParameterTypes()
            java.lang.annotation.Annotation[] r8 = r45.getAnnotations()
            java.lang.annotation.Annotation[][] r9 = r45.getParameterAnnotations()
            java.lang.String r10 = functionClassName(r1)
            java.lang.reflect.Method[] r11 = new java.lang.reflect.Method[]{r45}
            java.lang.String[] r11 = r0.cppFunctionTypeName(r11)
            r12 = 0
            r13 = r11[r12]
            java.lang.String r14 = "\\("
            java.lang.String[] r13 = r13.split(r14)
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            r15 = r13[r12]
            r14.append(r15)
            int r15 = r13.length
            java.lang.String r16 = ""
            r12 = 2
            if (r15 <= r12) goto L3e
            java.lang.String r15 = "(*"
            goto L40
        L3e:
            r15 = r16
        L40:
            r14.append(r15)
            java.lang.String r14 = r14.toString()
            int r15 = r13.length
            if (r15 <= r12) goto L5d
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r18 = r12
            java.lang.String r12 = ")("
            r15.<init>(r12)
            r12 = r13[r18]
            r15.append(r12)
            java.lang.String r12 = r15.toString()
            goto L61
        L5d:
            r18 = r12
            r12 = r16
        L61:
            java.lang.String[] r12 = new java.lang.String[]{r14, r12}
            int r14 = r13.length
            r15 = r18
            if (r14 <= r15) goto L71
            int r14 = r13.length
            java.lang.Object[] r13 = java.util.Arrays.copyOfRange(r13, r15, r14)
            java.lang.String[] r13 = (java.lang.String[]) r13
        L71:
            r14 = 1
            r15 = r13[r14]
            java.lang.String[] r15 = new java.lang.String[]{r15}
            java.lang.String r15 = constValueTypeName(r15)
            r13[r14] = r15
            r11 = r11[r14]
            java.lang.String r11 = r11.substring(r14)
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            java.lang.String r19 = r45.getName()
            r20 = r14
            java.lang.String r14 = mangle(r19)
            r15.append(r14)
            java.lang.String r14 = "__"
            r15.append(r14)
            java.lang.Class[] r14 = r45.getParameterTypes()
            java.lang.String r14 = signature(r14)
            java.lang.String r14 = mangle(r14)
            r15.append(r14)
            java.lang.String r14 = r15.toString()
            r19 = r9
            r21 = r12
            r9 = r16
            r15 = 0
        Lb5:
            int r12 = r7.length
            java.lang.String r2 = "arg"
            r22 = r8
            java.lang.String r8 = ")"
            java.lang.String r3 = "("
            if (r15 >= r12) goto L11c
            r12 = r7[r15]
            r4 = r19[r15]
            java.lang.String[] r4 = r0.cppTypeName(r12, r4)
            java.lang.String r4 = valueTypeName(r4)
            r12 = r19[r15]
            r23 = r10
            r10 = 0
            org.bytedeco.javacpp.tools.AdapterInformation r4 = r0.adapterInformation(r10, r4, r12)
            if (r4 == 0) goto Lf7
            java.lang.String r4 = r4.cast2
            java.lang.String r4 = r4.trim()
            int r10 = r4.length()
            if (r10 <= 0) goto Lf3
            boolean r10 = r4.startsWith(r3)
            if (r10 != 0) goto Lf3
            boolean r10 = r4.endsWith(r8)
            if (r10 != 0) goto Lf3
            java.lang.String r4 = F9.j.c(r3, r4, r8)
        Lf3:
            java.lang.String r9 = A.c.d(r9, r4)
        Lf7:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r9)
            r3.append(r2)
            r3.append(r15)
            java.lang.String r2 = r3.toString()
            int r3 = r7.length
            int r3 = r3 + (-1)
            if (r15 >= r3) goto L114
            java.lang.String r3 = ", "
            java.lang.String r2 = A.c.d(r2, r3)
        L114:
            r9 = r2
            int r15 = r15 + 1
            r8 = r22
            r10 = r23
            goto Lb5
        L11c:
            r23 = r10
            java.lang.Class r4 = java.lang.Void.TYPE
            java.lang.String r10 = "}"
            java.lang.String r12 = "    return "
            java.lang.String r15 = ");"
            r24 = r12
            java.lang.String r12 = "    "
            r25 = r2
            java.lang.String r2 = ";"
            if (r5 == 0) goto L30a
            r26 = r8
            java.lang.String r8 = " const"
            boolean r8 = r11.endsWith(r8)
            if (r8 == 0) goto L145
            r8 = 6
            r27 = r7
            r7 = 0
            java.lang.String r8 = J3.F.c(r8, r7, r11)
            r17 = r7
            goto L14a
        L145:
            r27 = r7
            r8 = r11
            r17 = 0
        L14a:
            boolean r7 = r5.returnRaw
            if (r7 == 0) goto L157
            r28 = r10
            r7 = r20
            java.lang.String[] r10 = new java.lang.String[r7]
            r10[r17] = r16
            goto L15f
        L157:
            r28 = r10
            java.lang.Class<?> r7 = r5.cls
            java.lang.String[] r10 = r0.cppTypeName(r7)
        L15f:
            java.lang.String r7 = valueTypeName(r10)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r29 = r15
            java.lang.String r15 = "JavaCPP_"
            r10.<init>(r15)
            java.lang.String r15 = mangle(r7)
            r10.append(r15)
            java.lang.String r10 = r10.toString()
            java.util.Map<java.lang.Class, java.util.Set<java.lang.String>> r15 = r0.virtualMembers
            java.lang.Object r15 = r15.get(r1)
            java.util.Set r15 = (java.util.Set) r15
            if (r15 != 0) goto L18f
            java.util.Map<java.lang.Class, java.util.Set<java.lang.String>> r15 = r0.virtualMembers
            r30 = r14
            java.util.LinkedHashSet r14 = new java.util.LinkedHashSet
            r14.<init>()
            r15.put(r1, r14)
            r15 = r14
            goto L191
        L18f:
            r30 = r14
        L191:
            boolean r14 = r5.arrayAllocator
            if (r14 == 0) goto L197
            goto L51b
        L197:
            boolean r14 = r5.allocator
            if (r14 == 0) goto L1b7
            java.lang.String r11 = " : "
            java.lang.StringBuilder r7 = A6.m.b(r12, r10, r8, r11, r7)
            r7.append(r3)
            java.lang.String r7 = r7.toString()
            java.lang.String r8 = "), obj(NULL) { }"
            java.lang.String r7 = J3.C1334e.a(r7, r9, r8)
            r32 = r2
            r14 = r15
            r0 = r16
            r1 = r30
            goto L2f6
        L1b7:
            java.util.Map<java.lang.Class, java.util.Set<java.lang.String>> r14 = r0.virtualFunctions
            java.lang.Object r14 = r14.get(r1)
            java.util.Set r14 = (java.util.Set) r14
            if (r14 != 0) goto L1cc
            java.util.Map<java.lang.Class, java.util.Set<java.lang.String>> r14 = r0.virtualFunctions
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            r14.put(r1, r0)
            r14 = r0
        L1cc:
            java.lang.String r0 = "using "
            java.lang.String r1 = "::"
            java.lang.StringBuilder r0 = H.C1151a.h(r0, r7, r1)
            r31 = r15
            java.lang.String[] r15 = r5.memberName
            r17 = 0
            r15 = r15[r17]
            java.lang.String r0 = J3.B.a(r0, r15, r2)
            java.util.Iterator r15 = r31.iterator()
        L1e4:
            boolean r32 = r15.hasNext()
            if (r32 == 0) goto L21e
            java.lang.Object r32 = r15.next()
            r33 = r15
            r15 = r32
            java.lang.String r15 = (java.lang.String) r15
            r32 = r2
            java.lang.String r2 = "\n"
            r34 = r14
            r14 = 2
            java.lang.String[] r2 = r15.split(r2, r14)
            r2 = r2[r17]
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>(r12)
            r15.append(r0)
            java.lang.String r15 = r15.toString()
            boolean r2 = r2.equals(r15)
            if (r2 == 0) goto L215
            r0 = r12
            goto L228
        L215:
            r2 = r32
            r15 = r33
            r14 = r34
            r17 = 0
            goto L1e4
        L21e:
            r32 = r2
            r34 = r14
            java.lang.String r2 = "\n    "
            java.lang.String r0 = F9.j.c(r12, r0, r2)
        L228:
            java.lang.String r2 = "virtual "
            java.lang.StringBuilder r0 = A.e.e(r0, r2)
            r17 = 0
            r2 = r21[r17]
            r0.append(r2)
            int r2 = r13.length
            r14 = 1
            if (r2 <= r14) goto L23c
            r2 = r13[r14]
            goto L23e
        L23c:
            r2 = r16
        L23e:
            r0.append(r2)
            java.lang.String[] r2 = r5.memberName
            r2 = r2[r17]
            r0.append(r2)
            r0.append(r11)
            r2 = r21[r14]
            r0.append(r2)
            java.lang.String r2 = " JavaCPP_override;\n    "
            r0.append(r2)
            r2 = r21[r17]
            r0.append(r2)
            java.lang.String r2 = "super_"
            r0.append(r2)
            java.lang.String r2 = r5.name
            r0.append(r2)
            r0.append(r8)
            r2 = r21[r14]
            java.lang.String r8 = " { "
            java.lang.String r0 = J3.B.a(r0, r2, r8)
            java.lang.reflect.Method r2 = r5.method
            java.lang.Class<org.bytedeco.javacpp.annotation.Virtual> r8 = org.bytedeco.javacpp.annotation.Virtual.class
            java.lang.annotation.Annotation r2 = r2.getAnnotation(r8)
            org.bytedeco.javacpp.annotation.Virtual r2 = (org.bytedeco.javacpp.annotation.Virtual) r2
            boolean r2 = r2.value()
            if (r2 == 0) goto L2a0
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r0)
            java.lang.String r0 = "throw JavaCPP_exception(\"Cannot call pure virtual function "
            r2.append(r0)
            r2.append(r7)
            r2.append(r1)
            java.lang.String[] r0 = r5.memberName
            r17 = 0
            r0 = r0[r17]
            java.lang.String r7 = "().\"); }"
            java.lang.String r0 = J3.B.a(r2, r0, r7)
        L29e:
            r7 = r0
            goto L2bf
        L2a0:
            r17 = 0
            java.lang.StringBuilder r0 = G3.f.c(r0)
            if (r6 == r4) goto L2ab
            java.lang.String r2 = "return "
            goto L2ad
        L2ab:
            r2 = r16
        L2ad:
            T1.a.a(r0, r2, r7, r1)
            java.lang.String[] r2 = r5.memberName
            r2 = r2[r17]
            java.lang.String r0 = J3.B.a(r0, r2, r3)
            java.lang.String r2 = "); }"
            java.lang.String r0 = J3.C1334e.a(r0, r9, r2)
            goto L29e
        L2bf:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r2 = r21[r17]
            r0.append(r2)
            int r2 = r13.length
            r14 = 1
            if (r2 <= r14) goto L2d0
            r2 = r13[r14]
            goto L2d2
        L2d0:
            r2 = r16
        L2d2:
            T1.a.a(r0, r2, r10, r1)
            java.lang.String[] r1 = r5.memberName
            r1 = r1[r17]
            r0.append(r1)
            r0.append(r11)
            r1 = r21[r14]
            r0.append(r1)
            java.lang.String r1 = " {"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r1 = r30
            r14 = r34
            r14.add(r1)
            r14 = r31
        L2f6:
            r14.add(r7)
            r7 = r46
            r8 = r47
            r30 = r1
            r14 = r23
            r5 = r28
            r10 = r29
            r1 = r0
            r0 = r43
            goto L519
        L30a:
            r32 = r2
            r27 = r7
            r26 = r8
            r28 = r10
            r1 = r14
            r29 = r15
            r0 = r43
            if (r46 == 0) goto L50b
            java.util.Map<java.lang.String, java.lang.String> r2 = r0.callbacks
            java.lang.String r7 = "static "
            java.lang.String r8 = " "
            java.lang.String r10 = "_instances["
            r14 = r23
            java.lang.StringBuilder r7 = A6.m.b(r7, r14, r8, r14, r10)
            r8 = r47
            r7.append(r8)
            java.lang.String r10 = "];"
            r7.append(r10)
            java.lang.String r7 = r7.toString()
            r2.put(r14, r7)
            java.lang.Class<org.bytedeco.javacpp.annotation.Convention> r2 = org.bytedeco.javacpp.annotation.Convention.class
            r7 = r44
            java.lang.annotation.Annotation r2 = r7.getAnnotation(r2)
            org.bytedeco.javacpp.annotation.Convention r2 = (org.bytedeco.javacpp.annotation.Convention) r2
            if (r2 == 0) goto L38d
            java.lang.String r10 = r2.extern()
            java.lang.String r15 = "C"
            boolean r10 = r10.equals(r15)
            if (r10 != 0) goto L38d
            java.io.PrintWriter r10 = r0.out
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r18 = r2
            java.lang.String r2 = "extern \""
            r15.<init>(r2)
            java.lang.String r2 = r18.extern()
            r15.append(r2)
            java.lang.String r2 = "\" {"
            r15.append(r2)
            java.lang.String r2 = r15.toString()
            r10.println(r2)
            java.io.PrintWriter r2 = r0.out2
            if (r2 == 0) goto L38f
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r15 = "extern \""
            r10.<init>(r15)
            java.lang.String r15 = r18.extern()
            r10.append(r15)
            java.lang.String r15 = "\" {"
            r10.append(r15)
            java.lang.String r10 = r10.toString()
            r2.println(r10)
            goto L38f
        L38d:
            r18 = r2
        L38f:
            r2 = 0
        L390:
            if (r2 >= r8) goto L464
            java.io.PrintWriter r10 = r0.out2
            if (r10 == 0) goto L3d6
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            java.lang.String r7 = "JNIIMPORT "
            r15.<init>(r7)
            r17 = 0
            r7 = r21[r17]
            r15.append(r7)
            int r7 = r13.length
            r30 = r1
            r1 = 1
            if (r7 <= r1) goto L3ad
            r7 = r13[r1]
            goto L3af
        L3ad:
            r7 = r16
        L3af:
            r15.append(r7)
            r7 = r46
            r15.append(r7)
            if (r2 <= 0) goto L3c4
            java.lang.Integer r20 = java.lang.Integer.valueOf(r2)
            r42 = r20
            r20 = r1
            r1 = r42
            goto L3c8
        L3c4:
            r20 = r1
            r1 = r16
        L3c8:
            r15.append(r1)
            r15.append(r11)
            r1 = r21[r20]
            r5 = r32
            J3.J.d(r15, r1, r5, r10)
            goto L3de
        L3d6:
            r7 = r46
            r30 = r1
            r5 = r32
            r20 = 1
        L3de:
            java.io.PrintWriter r1 = r0.out
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r15 = "JNIEXPORT "
            r10.<init>(r15)
            r17 = 0
            r15 = r21[r17]
            r10.append(r15)
            int r15 = r13.length
            r32 = r5
            r5 = r20
            if (r15 <= r5) goto L3f8
            r15 = r13[r5]
            goto L3fa
        L3f8:
            r15 = r16
        L3fa:
            r10.append(r15)
            r10.append(r7)
            if (r2 <= 0) goto L407
            java.lang.Integer r15 = java.lang.Integer.valueOf(r2)
            goto L409
        L407:
            r15 = r16
        L409:
            r10.append(r15)
            r10.append(r11)
            r15 = r21[r5]
            java.lang.String r5 = " {"
            J3.J.d(r10, r15, r5, r1)
            java.io.PrintWriter r1 = r0.out
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            if (r6 == r4) goto L422
            r10 = r24
            goto L423
        L422:
            r10 = r12
        L423:
            r5.append(r10)
            r5.append(r14)
            java.lang.String r10 = "_instances["
            r5.append(r10)
            r5.append(r2)
            java.lang.String r10 = "]("
            r5.append(r10)
            java.lang.String r5 = r5.toString()
            r1.print(r5)
            java.io.PrintWriter r1 = r0.out
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r9)
            r10 = r29
            r5.append(r10)
            java.lang.String r5 = r5.toString()
            r1.println(r5)
            java.io.PrintWriter r1 = r0.out
            r5 = r28
            r1.println(r5)
            int r2 = r2 + 1
            r7 = r44
            r1 = r30
            r5 = r49
            goto L390
        L464:
            r7 = r46
            r30 = r1
            r5 = r28
            r10 = r29
            if (r18 == 0) goto L486
            java.lang.String r1 = r18.extern()
            java.lang.String r2 = "C"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L486
            java.io.PrintWriter r1 = r0.out
            r1.println(r5)
            java.io.PrintWriter r1 = r0.out2
            if (r1 == 0) goto L486
            r1.println(r5)
        L486:
            java.io.PrintWriter r1 = r0.out
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r9 = "static "
            r2.<init>(r9)
            r17 = 0
            r9 = r21[r17]
            r2.append(r9)
            r2.append(r3)
            int r9 = r13.length
            r15 = 1
            if (r9 <= r15) goto L4a0
            r9 = r13[r15]
            goto L4a2
        L4a0:
            r9 = r16
        L4a2:
            java.lang.String r13 = "*"
            r20 = r15
            java.lang.String r15 = "s["
            G4.A.c(r2, r9, r13, r7, r15)
            r2.append(r8)
            java.lang.String r9 = "])"
            r2.append(r9)
            r2.append(r11)
            r9 = r21[r20]
            java.lang.String r13 = " = {"
            J3.J.d(r2, r9, r13, r1)
            r1 = 0
        L4be:
            if (r1 >= r8) goto L4eb
            java.io.PrintWriter r2 = r0.out
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r13 = "        "
            r9.<init>(r13)
            r9.append(r7)
            if (r1 <= 0) goto L4d3
            java.lang.Integer r13 = java.lang.Integer.valueOf(r1)
            goto L4d5
        L4d3:
            r13 = r16
        L4d5:
            r9.append(r13)
            java.lang.String r9 = r9.toString()
            r2.print(r9)
            int r1 = r1 + 1
            if (r1 >= r8) goto L4be
            java.io.PrintWriter r2 = r0.out
            java.lang.String r9 = ","
            r2.println(r9)
            goto L4be
        L4eb:
            java.io.PrintWriter r1 = r0.out
            java.lang.String r2 = " };"
            r1.println(r2)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r17 = 0
            r2 = r21[r17]
            java.lang.String r9 = "::operator()"
            G4.A.c(r1, r2, r14, r9, r11)
            r20 = 1
            r2 = r21[r20]
            java.lang.String r9 = " {"
            java.lang.String r1 = J3.B.a(r1, r2, r9)
            goto L519
        L50b:
            r7 = r46
            r8 = r47
            r30 = r1
            r14 = r23
            r5 = r28
            r10 = r29
            r1 = r16
        L519:
            if (r48 != 0) goto L51c
        L51b:
            return
        L51c:
            java.io.PrintWriter r2 = r0.out
            r2.println(r1)
            if (r6 == r4) goto L549
            java.io.PrintWriter r1 = r0.out
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r12)
            java.lang.String r9 = jniTypeName(r6)
            r2.append(r9)
            java.lang.String r9 = " rarg = 0;"
            r2.append(r9)
            java.lang.String r2 = r2.toString()
            r1.println(r2)
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            if (r6 != r1) goto L546
            java.lang.String r1 = "rarg = (jstring)"
        L543:
            r2 = r22
            goto L54c
        L546:
            java.lang.String r1 = "rarg = "
            goto L543
        L549:
            r1 = r16
            goto L543
        L54c:
            java.lang.String r9 = r0.cast(r6, r2)
            java.lang.annotation.Annotation r11 = r0.by(r2)
            java.lang.String[] r13 = r0.cppTypeName(r6, r2)
            java.lang.String r15 = valueTypeName(r13)
            r48 = r13
            r13 = 0
            org.bytedeco.javacpp.tools.AdapterInformation r15 = r0.adapterInformation(r13, r15, r2)
            boolean r13 = noException(r44, r45)
            r22 = r2
            if (r13 != 0) goto L575
            java.io.PrintWriter r2 = r0.out
            r18 = r13
            java.lang.String r13 = "    jthrowable exc = NULL;"
            r2.println(r13)
            goto L577
        L575:
            r18 = r13
        L577:
            java.io.PrintWriter r2 = r0.out
            java.lang.String r13 = "    JNIEnv* env;"
            r2.println(r13)
            java.io.PrintWriter r2 = r0.out
            java.lang.String r13 = "    bool attached = JavaCPP_getEnv(&env);"
            r2.println(r13)
            java.io.PrintWriter r2 = r0.out
            java.lang.String r13 = "    if (env == NULL) {"
            r2.println(r13)
            java.io.PrintWriter r2 = r0.out
            java.lang.String r13 = "        goto end;"
            r2.println(r13)
            java.io.PrintWriter r2 = r0.out
            java.lang.String r13 = "    }"
            r2.println(r13)
            java.io.PrintWriter r2 = r0.out
            r21 = r15
            java.lang.String r15 = "{"
            r2.println(r15)
            r2 = r27
            int r15 = r2.length
            r23 = r15
            java.lang.String r15 = " = "
            r27 = r11
            java.lang.Class<org.bytedeco.javacpp.FunctionPointer> r11 = org.bytedeco.javacpp.FunctionPointer.class
            r28 = r9
            java.lang.Class<org.bytedeco.javacpp.Pointer> r9 = org.bytedeco.javacpp.Pointer.class
            r29 = r4
            java.lang.String r4 = " != NULL) {"
            if (r23 <= 0) goto Ld68
            r23 = r6
            java.io.PrintWriter r6 = r0.out
            r31 = r5
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r33 = r1
            java.lang.String r1 = "    jvalue args["
            r5.<init>(r1)
            int r1 = r2.length
            java.lang.String r7 = "];"
            J3.I.c(r5, r1, r7, r6)
            r1 = 0
        L5ce:
            int r5 = r2.length
            if (r1 >= r5) goto Ld54
            r5 = r19[r1]
            java.lang.annotation.Annotation r5 = r0.by(r5)
            r6 = r2[r1]
            boolean r6 = r6.isPrimitive()
            java.lang.String r7 = "    args["
            if (r6 == 0) goto L643
            java.io.PrintWriter r6 = r0.out
            r34 = r2
            java.lang.String r2 = "]."
            java.lang.StringBuilder r2 = J3.C1334e.c(r1, r7, r2)
            r7 = r34[r1]
            java.lang.Class[] r7 = new java.lang.Class[]{r7}
            java.lang.String r7 = signature(r7)
            java.lang.String r7 = r7.toLowerCase()
            r2.append(r7)
            java.lang.String r7 = " = ("
            r2.append(r7)
            r7 = r34[r1]
            java.lang.String r7 = jniTypeName(r7)
            r2.append(r7)
            r7 = r26
            r2.append(r7)
            boolean r7 = r5 instanceof org.bytedeco.javacpp.annotation.ByPtr
            if (r7 != 0) goto L61b
            boolean r5 = r5 instanceof org.bytedeco.javacpp.annotation.ByPtrRef
            if (r5 == 0) goto L618
            goto L61b
        L618:
            r5 = r25
            goto L61d
        L61b:
            java.lang.String r5 = "*arg"
        L61d:
            r2.append(r5)
            r2.append(r1)
            r5 = r32
            r2.append(r5)
            java.lang.String r2 = r2.toString()
            r6.println(r2)
            r6 = r5
            r37 = r11
            r36 = r12
            r35 = r15
            r32 = r25
            r8 = r26
            r25 = r3
            r12 = r9
            r26 = r14
        L63f:
            r14 = r45
            goto Ld3b
        L643:
            r34 = r2
            r2 = r26
            r6 = r32
            r26 = r14
            java.lang.Class<java.lang.Enum> r14 = java.lang.Enum.class
            r8 = r34[r1]
            boolean r8 = r14.isAssignableFrom(r8)
            java.lang.String r14 = "].l = obj"
            if (r8 == 0) goto L6f0
            r8 = 1
            r0.accessesEnums = r8
            r5 = r34[r1]
            java.lang.String r5 = r0.enumValueType(r5)
            if (r5 == 0) goto L6d7
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r32 = r15
            r15 = 0
            char r35 = r5.charAt(r15)
            char r15 = java.lang.Character.toUpperCase(r35)
            r8.append(r15)
            r35 = r11
            r15 = 1
            java.lang.String r11 = r5.substring(r15)
            r8.append(r11)
            java.lang.String r8 = r8.toString()
            java.io.PrintWriter r11 = r0.out
            java.lang.String r15 = "    jobject obj"
            r36 = r9
            java.lang.String r9 = " = JavaCPP_createPointer(env, "
            java.lang.StringBuilder r9 = J3.C1334e.c(r1, r15, r9)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r15 = r0.jclasses
            r37 = r12
            r12 = r34[r1]
            int r12 = r15.index(r12)
            J3.I.c(r9, r12, r10, r11)
            java.io.PrintWriter r9 = r0.out
            java.lang.String r7 = B3.b.a(r7, r1, r14, r1, r6)
            r9.println(r7)
            java.io.PrintWriter r7 = r0.out
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r11 = "    if (obj"
            r9.<init>(r11)
            r9.append(r1)
            r9.append(r4)
            java.lang.String r9 = r9.toString()
            r7.println(r9)
            java.io.PrintWriter r7 = r0.out
            java.lang.String r9 = "        env->Set"
            java.lang.String r11 = "Field(obj"
            java.lang.String r12 = ", JavaCPP_"
            java.lang.StringBuilder r8 = J3.G.c(r9, r1, r8, r11, r12)
            java.lang.String r9 = "ValueFID, (j"
            java.lang.String r11 = ")arg"
            G4.A.c(r8, r5, r9, r5, r11)
            J3.I.c(r8, r1, r10, r7)
            java.io.PrintWriter r5 = r0.out
            r5.println(r13)
            goto L6df
        L6d7:
            r36 = r9
            r35 = r11
            r37 = r12
            r32 = r15
        L6df:
            r14 = r45
            r8 = r2
            r12 = r36
            r36 = r37
            r37 = r35
            r35 = r32
            r32 = r25
            r25 = r3
            goto Ld3b
        L6f0:
            r36 = r9
            r35 = r11
            r37 = r12
            r32 = r15
            r8 = r34[r1]
            r9 = r19[r1]
            java.lang.String[] r8 = r0.cppTypeName(r8, r9)
            java.lang.String r9 = valueTypeName(r8)
            r11 = r19[r1]
            r15 = 0
            org.bytedeco.javacpp.tools.AdapterInformation r11 = r0.adapterInformation(r15, r9, r11)
            if (r11 == 0) goto L75a
            r15 = 1
            r0.usesAdapters = r15
            java.lang.String r12 = r11.cast2
            java.lang.String r12 = r12.trim()
            int r15 = r12.length()
            if (r15 <= 0) goto L72c
            boolean r15 = r12.startsWith(r3)
            if (r15 != 0) goto L72c
            boolean r15 = r12.endsWith(r2)
            if (r15 != 0) goto L72c
            java.lang.String r12 = F9.j.c(r3, r12, r2)
        L72c:
            java.io.PrintWriter r15 = r0.out
            r38 = r8
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r39 = r9
            r9 = r37
            r8.<init>(r9)
            r37 = r7
            java.lang.String r7 = r11.name
            r40 = r14
            java.lang.String r14 = " adapter"
            J3.B.e(r8, r7, r14, r1, r3)
            r8.append(r12)
            r7 = r25
            r8.append(r7)
            r8.append(r1)
            r8.append(r10)
            java.lang.String r8 = r8.toString()
            r15.println(r8)
            goto L766
        L75a:
            r38 = r8
            r39 = r9
            r40 = r14
            r9 = r37
            r37 = r7
            r7 = r25
        L766:
            r8 = r34[r1]
            r12 = r36
            boolean r8 = r12.isAssignableFrom(r8)
            if (r8 != 0) goto L79f
            java.lang.Class<java.nio.Buffer> r8 = java.nio.Buffer.class
            r14 = r34[r1]
            boolean r8 = r8.isAssignableFrom(r14)
            if (r8 != 0) goto L79f
            r8 = r34[r1]
            boolean r8 = r8.isArray()
            if (r8 == 0) goto L78f
            r8 = r34[r1]
            java.lang.Class r8 = r8.getComponentType()
            boolean r8 = r8.isPrimitive()
            if (r8 == 0) goto L78f
            goto L79f
        L78f:
            r25 = r3
            r36 = r9
            r15 = r35
            r9 = r39
            r35 = r2
            r39 = r11
            r11 = r32
            goto L99e
        L79f:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>(r3)
            r17 = 0
            r14 = r38[r17]
            r8.append(r14)
            r20 = 1
            r14 = r38[r20]
            java.lang.String r8 = J3.B.a(r8, r14, r2)
            r14 = r34[r1]
            r15 = r35
            boolean r14 = r15.isAssignableFrom(r14)
            if (r14 == 0) goto L7ea
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r14 = r0.functions
            r25 = r3
            r3 = r34[r1]
            r14.index(r3)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r14 = r34[r1]
            java.lang.String r14 = functionClassName(r14)
            r3.append(r14)
            java.lang.String r14 = "*"
            r3.append(r14)
            java.lang.String r3 = r3.toString()
            r17 = 0
            r38[r17] = r3
            r20 = 1
            r38[r20] = r16
            java.lang.String r3 = valueTypeName(r38)
            goto L80b
        L7ea:
            r25 = r3
            java.util.Map<java.lang.Class, java.util.Set<java.lang.String>> r3 = r0.virtualFunctions
            r14 = r34[r1]
            boolean r3 = r3.containsKey(r14)
            if (r3 == 0) goto L809
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r14 = "JavaCPP_"
            r3.<init>(r14)
            java.lang.String r14 = mangle(r39)
            r3.append(r14)
            java.lang.String r3 = r3.toString()
            goto L80b
        L809:
            r3 = r39
        L80b:
            java.io.PrintWriter r14 = r0.out
            r35 = r2
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r9)
            r36 = r34[r1]
            r39 = r11
            java.lang.String r11 = jniTypeName(r36)
            r2.append(r11)
            java.lang.String r11 = " obj"
            r2.append(r11)
            r2.append(r1)
            java.lang.String r11 = " = NULL;"
            r2.append(r11)
            java.lang.String r2 = r2.toString()
            r14.println(r2)
            java.io.PrintWriter r2 = r0.out
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>(r9)
            r17 = 0
            r14 = r38[r17]
            r11.append(r14)
            java.lang.String r14 = " ptr"
            r11.append(r14)
            r11.append(r1)
            r20 = 1
            r14 = r38[r20]
            r36 = r9
            java.lang.String r9 = " = NULL;"
            J3.J.d(r11, r14, r9, r2)
            r2 = r34[r1]
            boolean r2 = r15.isAssignableFrom(r2)
            java.lang.String r9 = "    ptr"
            if (r2 == 0) goto L8b7
            java.io.PrintWriter r2 = r0.out
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>(r9)
            r11.append(r1)
            java.lang.String r9 = " = new (std::nothrow) "
            r11.append(r9)
            r11.append(r3)
            r11.append(r6)
            java.lang.String r9 = r11.toString()
            r2.println(r9)
            java.io.PrintWriter r2 = r0.out
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r11 = "    if (ptr"
            r9.<init>(r11)
            r9.append(r1)
            r9.append(r4)
            java.lang.String r9 = r9.toString()
            r2.println(r9)
            java.io.PrintWriter r2 = r0.out
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r11 = "        ptr"
            r9.<init>(r11)
            r9.append(r1)
            java.lang.String r11 = "->ptr = "
            r9.append(r11)
            r9.append(r8)
            java.lang.String r8 = "&arg"
            r9.append(r8)
            J3.I.c(r9, r1, r6, r2)
            java.io.PrintWriter r2 = r0.out
            r2.println(r13)
        L8b1:
            r41 = r3
        L8b3:
            r11 = r32
            goto L99c
        L8b7:
            if (r39 == 0) goto L8c5
            java.io.PrintWriter r2 = r0.out
            java.lang.String r8 = " = adapter"
            java.lang.String r8 = B3.b.a(r9, r1, r8, r1, r6)
            r2.println(r8)
            goto L8b1
        L8c5:
            boolean r2 = r5 instanceof org.bytedeco.javacpp.annotation.ByVal
            if (r2 == 0) goto L8fd
            r11 = r34[r1]
            if (r11 == r12) goto L8fd
            java.io.PrintWriter r2 = r0.out
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>(r9)
            r11.append(r1)
            r9 = r34[r1]
            r14 = r45
            boolean r9 = noException(r9, r14)
            if (r9 == 0) goto L8e4
            java.lang.String r9 = " = new (std::nothrow) "
            goto L8e6
        L8e4:
            java.lang.String r9 = " = new "
        L8e6:
            r11.append(r9)
            r11.append(r3)
            r20 = 1
            r9 = r38[r20]
            r41 = r3
            java.lang.String r3 = "(*"
            java.lang.String r14 = "&arg"
            G4.A.c(r11, r9, r3, r8, r14)
            J3.I.c(r11, r1, r10, r2)
            goto L8b3
        L8fd:
            r41 = r3
            if (r2 != 0) goto L905
            boolean r2 = r5 instanceof org.bytedeco.javacpp.annotation.ByRef
            if (r2 == 0) goto L909
        L905:
            r11 = r32
            goto L984
        L909:
            boolean r2 = r5 instanceof org.bytedeco.javacpp.annotation.ByPtrPtr
            if (r2 == 0) goto L96b
            java.io.PrintWriter r2 = r0.out
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r9 = "    if (arg"
            r3.<init>(r9)
            r3.append(r1)
            java.lang.String r9 = " == NULL) {"
            r3.append(r9)
            java.lang.String r3 = r3.toString()
            r2.println(r3)
            java.io.PrintWriter r2 = r0.out
            java.lang.String r3 = "        JavaCPP_log(\"Pointer address of argument "
            java.lang.String r9 = " is NULL in callback for "
            java.lang.StringBuilder r3 = J3.C1334e.c(r1, r3, r9)
            java.lang.String r9 = r44.getCanonicalName()
            r3.append(r9)
            java.lang.String r9 = ".\");"
            r3.append(r9)
            java.lang.String r3 = r3.toString()
            r2.println(r3)
            java.io.PrintWriter r2 = r0.out
            java.lang.String r3 = "    } else {"
            r2.println(r3)
            java.io.PrintWriter r2 = r0.out
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r9 = "        ptr"
            r3.<init>(r9)
            r3.append(r1)
            r11 = r32
            r3.append(r11)
            r3.append(r8)
            java.lang.String r8 = "*arg"
            r3.append(r8)
            J3.I.c(r3, r1, r6, r2)
            java.io.PrintWriter r2 = r0.out
            r2.println(r13)
            goto L99c
        L96b:
            r11 = r32
            java.io.PrintWriter r2 = r0.out
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r9)
            r3.append(r1)
            r3.append(r11)
            r3.append(r8)
            r3.append(r7)
            J3.I.c(r3, r1, r6, r2)
            goto L99c
        L984:
            java.io.PrintWriter r2 = r0.out
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r9)
            r3.append(r1)
            r3.append(r11)
            r3.append(r8)
            java.lang.String r8 = "&arg"
            r3.append(r8)
            J3.I.c(r3, r1, r6, r2)
        L99c:
            r9 = r41
        L99e:
            if (r39 == 0) goto L9e0
            r2 = r34[r1]
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            if (r2 == r3) goto L9da
            java.io.PrintWriter r2 = r0.out
            java.lang.String r3 = "    jlong size"
            java.lang.String r8 = " = (jlong)adapter"
            java.lang.String r14 = ".size;"
            java.lang.String r3 = B3.b.a(r3, r1, r8, r1, r14)
            r2.println(r3)
            java.io.PrintWriter r2 = r0.out
            java.lang.String r3 = "    void* owner"
            java.lang.String r8 = " = adapter"
            java.lang.String r14 = ".owner;"
            java.lang.String r3 = B3.b.a(r3, r1, r8, r1, r14)
            r2.println(r3)
            java.io.PrintWriter r2 = r0.out
            java.lang.String r3 = "    void (*deallocator"
            java.lang.String r8 = ")(void*) = &"
            java.lang.StringBuilder r3 = J3.C1334e.c(r1, r3, r8)
            r8 = r39
            java.lang.String r14 = r8.name
            r32 = r7
            java.lang.String r7 = "::deallocate;"
            J3.J.d(r3, r14, r7, r2)
            goto L9de
        L9da:
            r32 = r7
            r8 = r39
        L9de:
            r2 = 1
            goto La45
        L9e0:
            r32 = r7
            r8 = r39
            boolean r2 = r5 instanceof org.bytedeco.javacpp.annotation.ByVal
            if (r2 == 0) goto L9ec
            r2 = r34[r1]
            if (r2 != r12) goto L9f4
        L9ec:
            r2 = r34[r1]
            boolean r2 = r15.isAssignableFrom(r2)
            if (r2 == 0) goto La44
        L9f4:
            java.io.PrintWriter r2 = r0.out
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r7 = "    jlong size"
            r3.<init>(r7)
            r3.append(r1)
            java.lang.String r7 = " = 1;"
            r3.append(r7)
            java.lang.String r3 = r3.toString()
            r2.println(r3)
            java.io.PrintWriter r2 = r0.out
            java.lang.String r3 = "    void* owner"
            java.lang.String r7 = " = ptr"
            java.lang.String r3 = B3.b.a(r3, r1, r7, r1, r6)
            r2.println(r3)
            java.io.PrintWriter r2 = r0.out
            java.lang.String r3 = "    void (*deallocator"
            java.lang.String r7 = ")(void*) = &JavaCPP_"
            java.lang.StringBuilder r3 = J3.C1334e.c(r1, r3, r7)
            r7 = r34[r1]
            java.lang.String r7 = r7.getName()
            java.lang.String r7 = mangle(r7)
            r3.append(r7)
            java.lang.String r7 = "_deallocate;"
            r3.append(r7)
            java.lang.String r3 = r3.toString()
            r2.println(r3)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r2 = r0.deallocators
            r3 = r34[r1]
            r2.index(r3)
            goto L9de
        La44:
            r2 = 0
        La45:
            r3 = r34[r1]
            boolean r3 = r12.isAssignableFrom(r3)
            if (r3 == 0) goto Lb09
            java.lang.String r3 = "    obj"
            java.lang.String r7 = " = JavaCPP_createPointer(env, "
            java.lang.StringBuilder r3 = J3.C1334e.c(r1, r3, r7)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r7 = r0.jclasses
            r8 = r34[r1]
            int r7 = r7.index(r8)
            java.lang.String r3 = G8.m.b(r7, r10, r3)
            r7 = r19[r1]
            r14 = 1
            org.bytedeco.javacpp.tools.AdapterInformation r7 = r0.adapterInformation(r14, r9, r7)
            if (r7 != 0) goto La72
            boolean r7 = r5 instanceof org.bytedeco.javacpp.annotation.ByPtrPtr
            if (r7 != 0) goto La72
            boolean r5 = r5 instanceof org.bytedeco.javacpp.annotation.ByPtrRef
            if (r5 == 0) goto La75
        La72:
            r14 = r36
            goto Laa6
        La75:
            java.io.PrintWriter r5 = r0.out
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "    if (ptr"
            r7.<init>(r8)
            r7.append(r1)
            java.lang.String r8 = " != NULL) { "
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            r5.println(r7)
            java.io.PrintWriter r5 = r0.out
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r14 = r36
            r7.<init>(r14)
            r7.append(r3)
            java.lang.String r3 = r7.toString()
            r5.println(r3)
            java.io.PrintWriter r3 = r0.out
            r3.println(r13)
            goto Laab
        Laa6:
            java.io.PrintWriter r5 = r0.out
            r5.println(r3)
        Laab:
            java.io.PrintWriter r3 = r0.out
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r7 = "    if (obj"
            r5.<init>(r7)
            r5.append(r1)
            java.lang.String r7 = " != NULL) { "
            r5.append(r7)
            java.lang.String r5 = r5.toString()
            r3.println(r5)
            if (r2 == 0) goto Ladc
            java.io.PrintWriter r2 = r0.out
            java.lang.String r3 = "        JavaCPP_initPointer(env, obj"
            java.lang.String r5 = ", ptr"
            java.lang.String r7 = ", size"
            java.lang.StringBuilder r3 = A.e.d(r3, r1, r5, r1, r7)
            java.lang.String r5 = ", owner"
            java.lang.String r7 = ", deallocator"
            I3.C1283d.f(r3, r1, r5, r1, r7)
            J3.I.c(r3, r1, r10, r2)
            goto Laeb
        Ladc:
            java.io.PrintWriter r2 = r0.out
            java.lang.String r3 = "        env->SetLongField(obj"
            java.lang.String r5 = ", JavaCPP_addressFID, ptr_to_jlong(ptr"
            java.lang.String r7 = "));"
            java.lang.String r3 = B3.b.a(r3, r1, r5, r1, r7)
            r2.println(r3)
        Laeb:
            java.io.PrintWriter r2 = r0.out
            r2.println(r13)
            java.io.PrintWriter r2 = r0.out
            r3 = r37
            r7 = r40
            java.lang.String r3 = B3.b.a(r3, r1, r7, r1, r6)
            r2.println(r3)
            r36 = r14
            r37 = r15
            r8 = r35
            r14 = r45
            r35 = r11
            goto Ld3b
        Lb09:
            r14 = r36
            r3 = r37
            r7 = r40
            r2 = r34[r1]
            r39 = r8
            java.lang.Class<java.lang.String> r8 = java.lang.String.class
            if (r2 != r8) goto Lbc1
            r8 = 1
            r0.passesStrings = r8
            boolean r2 = r5 instanceof org.bytedeco.javacpp.annotation.ByPtrPtr
            r17 = 0
            if (r2 == 0) goto Lb22
            r38[r17] = r9
        Lb22:
            r2 = r38[r17]
            java.lang.String r5 = "const "
            boolean r2 = r2.startsWith(r5)
            if (r2 != 0) goto Lb3e
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r5 = "const "
            r2.<init>(r5)
            r5 = r38[r17]
            r2.append(r5)
            java.lang.String r2 = r2.toString()
            r38[r17] = r2
        Lb3e:
            java.io.PrintWriter r2 = r0.out
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r14)
            r8 = r38[r17]
            r5.append(r8)
            java.lang.String r8 = " ptr"
            r5.append(r8)
            r5.append(r1)
            r20 = 1
            r8 = r38[r20]
            r5.append(r8)
            java.lang.String r8 = " = ("
            r5.append(r8)
            r8 = r38[r17]
            r5.append(r8)
            r8 = r38[r20]
            r5.append(r8)
            r8 = r35
            r5.append(r8)
            if (r39 == 0) goto Lb72
            java.lang.String r9 = "adapter"
            goto Lb74
        Lb72:
            r9 = r32
        Lb74:
            r5.append(r9)
            r5.append(r1)
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            r2.println(r5)
            java.io.PrintWriter r2 = r0.out
            java.lang.String r5 = "    jstring obj"
            java.lang.StringBuilder r5 = J3.C1334e.c(r1, r5, r11)
            java.lang.String r9 = "ptr"
            java.lang.String r9 = F9.c.a(r1, r9)
            r35 = r11
            if (r39 == 0) goto Lb9d
            java.lang.String r11 = "adapter"
            java.lang.String r11 = F9.c.a(r1, r11)
            goto Lb9e
        Lb9d:
            r11 = 0
        Lb9e:
            r36 = r19[r1]
            r37 = r15
            boolean r15 = asUtf16(r36)
            java.lang.String r9 = createString(r9, r11, r15)
            r5.append(r9)
            java.lang.String r5 = r5.toString()
            r2.println(r5)
            java.io.PrintWriter r2 = r0.out
            java.lang.String r3 = B3.b.a(r3, r1, r7, r1, r6)
            r2.println(r3)
            r36 = r14
            goto L63f
        Lbc1:
            r37 = r15
            r8 = r35
            r35 = r11
            boolean r2 = r2.isArray()
            if (r2 == 0) goto Lcb2
            r2 = r34[r1]
            java.lang.Class r2 = r2.getComponentType()
            boolean r2 = r2.isPrimitive()
            if (r2 == 0) goto Lcb2
            if (r39 != 0) goto Lbea
            java.io.PrintWriter r2 = r0.out
            java.lang.String r5 = "    jlong size"
            java.lang.String r9 = " = ptr"
            java.lang.String r11 = " != NULL ? 1 : 0;"
            java.lang.String r5 = B3.b.a(r5, r1, r9, r1, r11)
            r2.println(r5)
        Lbea:
            r2 = r34[r1]
            java.lang.Class r2 = r2.getComponentType()
            java.lang.String r2 = r2.getName()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r15 = 0
            char r9 = r2.charAt(r15)
            char r9 = java.lang.Character.toUpperCase(r9)
            r5.append(r9)
            r15 = 1
            java.lang.String r9 = r2.substring(r15)
            r5.append(r9)
            java.lang.String r5 = r5.toString()
            java.io.PrintWriter r9 = r0.out
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r15 = "    if (ptr"
            r11.<init>(r15)
            r11.append(r1)
            r11.append(r4)
            java.lang.String r11 = r11.toString()
            r9.println(r11)
            java.io.PrintWriter r9 = r0.out
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r15 = "        obj"
            r11.<init>(r15)
            r11.append(r1)
            java.lang.String r15 = " = env->New"
            r11.append(r15)
            r11.append(r5)
            java.lang.String r15 = "Array(size"
            r11.append(r15)
            r11.append(r1)
            java.lang.String r15 = " < INT_MAX ? size"
            r11.append(r15)
            r11.append(r1)
            java.lang.String r15 = " : INT_MAX);"
            r11.append(r15)
            java.lang.String r11 = r11.toString()
            r9.println(r11)
            java.io.PrintWriter r9 = r0.out
            java.lang.String r11 = "        env->Set"
            java.lang.String r15 = "ArrayRegion(obj"
            r36 = r14
            java.lang.String r14 = ", 0, size"
            java.lang.StringBuilder r5 = J3.G.c(r11, r1, r5, r15, r14)
            java.lang.String r11 = " < INT_MAX ? size"
            java.lang.String r14 = " : INT_MAX, (j"
            I3.C1283d.f(r5, r1, r11, r1, r14)
            r5.append(r2)
            java.lang.String r2 = "*)ptr"
            r5.append(r2)
            r5.append(r1)
            r5.append(r10)
            java.lang.String r2 = r5.toString()
            r9.println(r2)
            java.io.PrintWriter r2 = r0.out
            r2.println(r13)
            if (r39 == 0) goto Lca7
            java.io.PrintWriter r2 = r0.out
            java.lang.String r5 = "    if (deallocator"
            java.lang.String r9 = " != 0 && ptr"
            java.lang.String r5 = B3.b.a(r5, r1, r9, r1, r4)
            r2.println(r5)
            java.io.PrintWriter r2 = r0.out
            java.lang.String r5 = "        (*(void(*)(void*))jlong_to_ptr(deallocator"
            java.lang.String r9 = "))((void*)ptr"
            java.lang.String r5 = B3.b.a(r5, r1, r9, r1, r10)
            r2.println(r5)
            java.io.PrintWriter r2 = r0.out
            r2.println(r13)
        Lca7:
            java.io.PrintWriter r2 = r0.out
            java.lang.String r3 = B3.b.a(r3, r1, r7, r1, r6)
            r2.println(r3)
            goto L63f
        Lcb2:
            r36 = r14
            java.lang.Class<java.nio.Buffer> r2 = java.nio.Buffer.class
            r5 = r34[r1]
            boolean r2 = r2.isAssignableFrom(r5)
            if (r2 == 0) goto Ld13
            if (r39 != 0) goto Lccf
            java.io.PrintWriter r2 = r0.out
            java.lang.String r5 = "    jlong size"
            java.lang.String r9 = " = ptr"
            java.lang.String r11 = " != NULL ? 1 : 0;"
            java.lang.String r5 = B3.b.a(r5, r1, r9, r1, r11)
            r2.println(r5)
        Lccf:
            java.io.PrintWriter r2 = r0.out
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r9 = "    if (ptr"
            r5.<init>(r9)
            r5.append(r1)
            r5.append(r4)
            java.lang.String r5 = r5.toString()
            r2.println(r5)
            java.io.PrintWriter r2 = r0.out
            java.lang.String r5 = "        jlong sizeptr = size"
            java.lang.String r9 = " * sizeof(ptr"
            java.lang.String r11 = "[0]);"
            java.lang.String r5 = B3.b.a(r5, r1, r9, r1, r11)
            r2.println(r5)
            java.io.PrintWriter r2 = r0.out
            java.lang.String r5 = "        obj"
            java.lang.String r9 = " = env->NewDirectByteBuffer((void*)ptr"
            java.lang.String r11 = ", sizeptr < INT_MAX ? sizeptr : INT_MAX);"
            java.lang.String r5 = B3.b.a(r5, r1, r9, r1, r11)
            r2.println(r5)
            java.io.PrintWriter r2 = r0.out
            r2.println(r13)
            java.io.PrintWriter r2 = r0.out
            java.lang.String r3 = B3.b.a(r3, r1, r7, r1, r6)
            r2.println(r3)
            goto L63f
        Ld13:
            org.bytedeco.javacpp.tools.Logger r2 = r0.logger
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r5 = "Callback \""
            r3.<init>(r5)
            r14 = r45
            r3.append(r14)
            java.lang.String r5 = "\" has unsupported parameter type \""
            r3.append(r5)
            r5 = r34[r1]
            java.lang.String r5 = r5.getCanonicalName()
            r3.append(r5)
            java.lang.String r5 = "\". Compilation will most likely fail."
            r3.append(r5)
            java.lang.String r3 = r3.toString()
            r2.warn(r3)
        Ld3b:
            int r1 = r1 + 1
            r9 = r12
            r3 = r25
            r14 = r26
            r25 = r32
            r2 = r34
            r15 = r35
            r12 = r36
            r11 = r37
            r32 = r6
            r26 = r8
            r8 = r47
            goto L5ce
        Ld54:
            r34 = r2
            r25 = r3
            r37 = r11
            r36 = r12
            r35 = r15
            r8 = r26
            r6 = r32
            r12 = r9
            r26 = r14
            r14 = r45
            goto Ld6f
        Ld68:
            r33 = r1
            r31 = r5
            r23 = r6
            goto Ld54
        Ld6f:
            if (r49 == 0) goto Ldf2
            java.lang.Class<org.bytedeco.javacpp.annotation.Virtual> r1 = org.bytedeco.javacpp.annotation.Virtual.class
            java.lang.annotation.Annotation r1 = r14.getAnnotation(r1)
            org.bytedeco.javacpp.annotation.Virtual r1 = (org.bytedeco.javacpp.annotation.Virtual) r1
            if (r1 == 0) goto Ld8c
            java.lang.String r2 = r1.method()
            int r2 = r2.length()
            if (r2 <= 0) goto Ld8c
            java.lang.String r1 = r1.method()
            r5 = r49
            goto Ld94
        Ld8c:
            r5 = r49
            java.lang.reflect.Method r1 = r5.method
            java.lang.String r1 = r1.getName()
        Ld94:
            java.io.PrintWriter r2 = r0.out
            java.lang.String r3 = "    if ("
            java.lang.String r7 = " == NULL) {"
            r9 = r30
            J3.H.a(r3, r9, r7, r2)
            java.io.PrintWriter r2 = r0.out
            java.lang.String r3 = "        "
            java.lang.String r7 = " = JavaCPP_getMethodID(env, "
            java.lang.StringBuilder r3 = H.C1151a.h(r3, r9, r7)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r7 = r0.jclasses
            r11 = r44
            int r7 = r7.index(r11)
            r3.append(r7)
            java.lang.String r7 = ", \""
            r3.append(r7)
            r3.append(r1)
            java.lang.String r1 = "\", \"("
            r3.append(r1)
            java.lang.reflect.Method r1 = r5.method
            java.lang.Class[] r1 = r1.getParameterTypes()
            java.lang.String r1 = signature(r1)
            r3.append(r1)
            r3.append(r8)
            java.lang.reflect.Method r1 = r5.method
            java.lang.Class r1 = r1.getReturnType()
            java.lang.Class[] r1 = new java.lang.Class[]{r1}
            java.lang.String r1 = signature(r1)
            java.lang.String r5 = "\");"
            J3.J.d(r3, r1, r5, r2)
            java.io.PrintWriter r1 = r0.out
            r1.println(r13)
            java.io.PrintWriter r1 = r0.out
            java.lang.String r2 = "    jmethodID mid = "
            J3.H.a(r2, r9, r6, r1)
            goto Lee6
        Ldf2:
            r11 = r44
            if (r46 == 0) goto Lee6
            java.io.PrintWriter r1 = r0.out
            java.lang.String r2 = "    if (obj == NULL) {"
            r1.println(r2)
            java.io.PrintWriter r1 = r0.out
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "        obj = JavaCPP_createPointer(env, "
            r2.<init>(r3)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r3 = r0.jclasses
            int r3 = r3.index(r11)
            J3.I.c(r2, r3, r10, r1)
            java.io.PrintWriter r1 = r0.out
            java.lang.String r2 = "        obj = obj == NULL ? NULL : env->NewGlobalRef(obj);"
            r1.println(r2)
            java.io.PrintWriter r1 = r0.out
            java.lang.String r2 = "        if (obj == NULL) {"
            r1.println(r2)
            java.io.PrintWriter r1 = r0.out
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "            JavaCPP_log(\"Error creating global reference of "
            r2.<init>(r3)
            java.lang.String r3 = r11.getCanonicalName()
            r2.append(r3)
            java.lang.String r3 = " instance for callback.\");"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.println(r2)
            java.io.PrintWriter r1 = r0.out
            java.lang.String r2 = "        } else {"
            r1.println(r2)
            java.io.PrintWriter r1 = r0.out
            java.lang.String r2 = "            env->SetLongField(obj, JavaCPP_addressFID, ptr_to_jlong(this));"
            r1.println(r2)
            java.io.PrintWriter r1 = r0.out
            java.lang.String r2 = "        }"
            r1.println(r2)
            java.io.PrintWriter r1 = r0.out
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "        for (int i = 0; i < "
            r2.<init>(r3)
            r3 = r47
            r2.append(r3)
            java.lang.String r3 = "; i++) {"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.println(r2)
            java.io.PrintWriter r1 = r0.out
            java.lang.String r2 = "            if (this == &"
            java.lang.String r3 = "_instances[i]) {"
            r5 = r26
            J3.H.a(r2, r5, r3, r1)
            java.io.PrintWriter r1 = r0.out
            java.lang.String r2 = "                ptr = "
            java.lang.String r3 = "s[i];"
            r7 = r46
            J3.H.a(r2, r7, r3, r1)
            java.io.PrintWriter r1 = r0.out
            java.lang.String r2 = "                break;"
            r1.println(r2)
            java.io.PrintWriter r1 = r0.out
            java.lang.String r2 = "            }"
            r1.println(r2)
            java.io.PrintWriter r1 = r0.out
            java.lang.String r2 = "        }"
            r1.println(r2)
            java.io.PrintWriter r1 = r0.out
            r1.println(r13)
            java.io.PrintWriter r1 = r0.out
            java.lang.String r2 = "    if (mid == NULL) {"
            r1.println(r2)
            java.io.PrintWriter r1 = r0.out
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "        mid = JavaCPP_getMethodID(env, "
            r2.<init>(r3)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r3 = r0.jclasses
            int r3 = r3.index(r11)
            r2.append(r3)
            java.lang.String r3 = ", \""
            r2.append(r3)
            java.lang.String r3 = r14.getName()
            r2.append(r3)
            java.lang.String r3 = "\", \"("
            r2.append(r3)
            java.lang.Class[] r3 = r14.getParameterTypes()
            java.lang.String r3 = signature(r3)
            r2.append(r3)
            r2.append(r8)
            java.lang.Class r3 = r14.getReturnType()
            java.lang.Class[] r3 = new java.lang.Class[]{r3}
            java.lang.String r3 = signature(r3)
            java.lang.String r5 = "\");"
            J3.J.d(r2, r3, r5, r1)
            java.io.PrintWriter r1 = r0.out
            r1.println(r13)
        Lee6:
            java.io.PrintWriter r1 = r0.out
            java.lang.String r2 = "    if (obj == NULL) {"
            r1.println(r2)
            java.io.PrintWriter r1 = r0.out
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "        JavaCPP_log(\"Function pointer object is NULL in callback for "
            r2.<init>(r3)
            java.lang.String r3 = r11.getCanonicalName()
            r2.append(r3)
            java.lang.String r3 = ".\");"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.println(r2)
            java.io.PrintWriter r1 = r0.out
            java.lang.String r2 = "    } else if (mid == NULL) {"
            r1.println(r2)
            java.io.PrintWriter r1 = r0.out
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "        JavaCPP_log(\"Error getting method ID of function caller \\\""
            r2.<init>(r3)
            r2.append(r14)
            java.lang.String r3 = "\\\" for callback.\");"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.println(r2)
            java.io.PrintWriter r1 = r0.out
            java.lang.String r2 = "    } else {"
            r1.println(r2)
            boolean r1 = r23.isPrimitive()
            if (r1 == 0) goto Lf57
            java.lang.String r1 = r23.getName()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r15 = 0
            char r3 = r1.charAt(r15)
            char r3 = java.lang.Character.toUpperCase(r3)
            r2.append(r3)
            r15 = 1
            java.lang.String r1 = r1.substring(r15)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            goto Lf59
        Lf57:
            java.lang.String r1 = "Object"
        Lf59:
            java.io.PrintWriter r2 = r0.out
            java.lang.String r3 = "        "
            java.lang.String r5 = "env->Call"
            java.lang.String r7 = "MethodA(obj, mid, "
            r8 = r33
            java.lang.StringBuilder r1 = A6.m.b(r3, r8, r5, r1, r7)
            r3 = r34
            int r5 = r3.length
            if (r5 != 0) goto Lf6f
            java.lang.String r5 = "NULL);"
            goto Lf71
        Lf6f:
            java.lang.String r5 = "args);"
        Lf71:
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            r2.println(r1)
            if (r18 != 0) goto Lf92
            java.io.PrintWriter r1 = r0.out
            java.lang.String r2 = "        if ((exc = env->ExceptionOccurred()) != NULL) {"
            r1.println(r2)
            java.io.PrintWriter r1 = r0.out
            java.lang.String r2 = "            env->ExceptionClear();"
            r1.println(r2)
            java.io.PrintWriter r1 = r0.out
            java.lang.String r2 = "        }"
            r1.println(r2)
        Lf92:
            java.io.PrintWriter r1 = r0.out
            r1.println(r13)
            r1 = 0
        Lf98:
            int r2 = r3.length
            if (r1 >= r2) goto L114c
            r2 = r3[r1]
            boolean r2 = r12.isAssignableFrom(r2)
            if (r2 == 0) goto Lfe9
            r2 = r3[r1]
            r5 = r19[r1]
            java.lang.String[] r2 = r0.cppTypeName(r2, r5)
            r5 = r19[r1]
            java.lang.annotation.Annotation r5 = r0.by(r5)
            r7 = r3[r1]
            r8 = r19[r1]
            java.lang.String r7 = r0.cast(r7, r8)
            java.lang.String r8 = valueTypeName(r2)
            r9 = r19[r1]
            r15 = 1
            org.bytedeco.javacpp.tools.AdapterInformation r8 = r0.adapterInformation(r15, r8, r9)
            r17 = 0
            r9 = r2[r17]
            java.lang.String r15 = "void*"
            boolean r9 = r15.equals(r9)
            if (r9 == 0) goto Lfde
            r9 = r3[r1]
            java.lang.Class<org.bytedeco.javacpp.annotation.Opaque> r15 = org.bytedeco.javacpp.annotation.Opaque.class
            boolean r9 = r9.isAnnotationPresent(r15)
            if (r9 != 0) goto Lfde
            java.lang.String r9 = "char*"
            r2[r17] = r9
        Lfde:
            if (r8 != 0) goto Lff3
            boolean r9 = r5 instanceof org.bytedeco.javacpp.annotation.ByPtrPtr
            if (r9 != 0) goto Lff3
            boolean r9 = r5 instanceof org.bytedeco.javacpp.annotation.ByPtrRef
            if (r9 == 0) goto Lfe9
            goto Lff3
        Lfe9:
            r34 = r3
            r11 = r35
            r2 = r36
            r15 = r37
            goto L1120
        Lff3:
            java.io.PrintWriter r9 = r0.out
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r46 = r2
            r2 = r36
            r15.<init>(r2)
            r34 = r3
            r17 = 0
            r3 = r46[r17]
            r15.append(r3)
            java.lang.String r3 = " rptr"
            r15.append(r3)
            r15.append(r1)
            r20 = 1
            r3 = r46[r20]
            r15.append(r3)
            java.lang.String r3 = " = ("
            r15.append(r3)
            r3 = r46[r17]
            r15.append(r3)
            r3 = r46[r20]
            r15.append(r3)
            java.lang.String r3 = ")jlong_to_ptr(env->GetLongField(obj"
            r15.append(r3)
            r15.append(r1)
            java.lang.String r3 = ", JavaCPP_addressFID));"
            r15.append(r3)
            java.lang.String r3 = r15.toString()
            r9.println(r3)
            if (r8 == 0) goto L105a
            java.io.PrintWriter r3 = r0.out
            java.lang.String r9 = "    jlong rsize"
            java.lang.String r15 = " = env->GetLongField(obj"
            r46 = r8
            java.lang.String r8 = ", JavaCPP_limitFID);"
            java.lang.String r8 = B3.b.a(r9, r1, r15, r1, r8)
            r3.println(r8)
            java.io.PrintWriter r3 = r0.out
            java.lang.String r8 = "    void* rowner"
            java.lang.String r9 = " = JavaCPP_getPointerOwner(env, obj"
            java.lang.String r8 = B3.b.a(r8, r1, r9, r1, r10)
            r3.println(r8)
            goto L105c
        L105a:
            r46 = r8
        L105c:
            r3 = r34[r1]
            java.lang.Class<org.bytedeco.javacpp.annotation.Opaque> r8 = org.bytedeco.javacpp.annotation.Opaque.class
            boolean r3 = r3.isAnnotationPresent(r8)
            if (r3 != 0) goto L109c
            r3 = r34[r1]
            r15 = r37
            boolean r3 = r15.isAssignableFrom(r3)
            if (r3 != 0) goto L109e
            java.io.PrintWriter r3 = r0.out
            java.lang.String r8 = "    jlong rposition"
            java.lang.String r9 = " = env->GetLongField(obj"
            java.lang.String r11 = ", JavaCPP_positionFID);"
            java.lang.String r8 = B3.b.a(r8, r1, r9, r1, r11)
            r3.println(r8)
            java.io.PrintWriter r3 = r0.out
            java.lang.String r8 = "    rptr"
            java.lang.String r9 = " += rposition"
            java.lang.String r8 = B3.b.a(r8, r1, r9, r1, r6)
            r3.println(r8)
            if (r46 == 0) goto L109e
            java.io.PrintWriter r3 = r0.out
            java.lang.String r8 = "    rsize"
            java.lang.String r9 = " -= rposition"
            java.lang.String r8 = B3.b.a(r8, r1, r9, r1, r6)
            r3.println(r8)
            goto L109e
        L109c:
            r15 = r37
        L109e:
            if (r46 == 0) goto L10c4
            java.io.PrintWriter r3 = r0.out
            java.lang.String r5 = "    adapter"
            java.lang.String r7 = ".assign(rptr"
            java.lang.String r8 = ", rsize"
            java.lang.StringBuilder r5 = A.e.d(r5, r1, r7, r1, r8)
            r5.append(r1)
            java.lang.String r7 = ", rowner"
            r5.append(r7)
            r5.append(r1)
            r5.append(r10)
            java.lang.String r5 = r5.toString()
            r3.println(r5)
        L10c1:
            r11 = r35
            goto L1120
        L10c4:
            boolean r3 = r5 instanceof org.bytedeco.javacpp.annotation.ByPtrPtr
            if (r3 == 0) goto L1100
            java.io.PrintWriter r3 = r0.out
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r8 = "    if (arg"
            r5.<init>(r8)
            r5.append(r1)
            r5.append(r4)
            java.lang.String r5 = r5.toString()
            r3.println(r5)
            java.io.PrintWriter r3 = r0.out
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r8 = "        *arg"
            r5.<init>(r8)
            r5.append(r1)
            java.lang.String r8 = " = *"
            r5.append(r8)
            r5.append(r7)
            java.lang.String r7 = "&rptr"
            r5.append(r7)
            J3.I.c(r5, r1, r6, r3)
            java.io.PrintWriter r3 = r0.out
            r3.println(r13)
            goto L10c1
        L1100:
            boolean r3 = r5 instanceof org.bytedeco.javacpp.annotation.ByPtrRef
            if (r3 == 0) goto L10c1
            java.io.PrintWriter r3 = r0.out
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r8 = "    arg"
            r5.<init>(r8)
            r5.append(r1)
            r11 = r35
            r5.append(r11)
            r5.append(r7)
            java.lang.String r7 = "rptr"
            r5.append(r7)
            J3.I.c(r5, r1, r6, r3)
        L1120:
            r3 = r34[r1]
            boolean r3 = r3.isPrimitive()
            if (r3 != 0) goto L113e
            java.io.PrintWriter r3 = r0.out
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r7 = "    env->DeleteLocalRef(obj"
            r5.<init>(r7)
            r5.append(r1)
            r5.append(r10)
            java.lang.String r5 = r5.toString()
            r3.println(r5)
        L113e:
            int r1 = r1 + 1
            r36 = r2
            r35 = r11
            r37 = r15
            r3 = r34
            r11 = r44
            goto Lf98
        L114c:
            r11 = r35
            r2 = r36
            r15 = r37
            java.io.PrintWriter r1 = r0.out
            r5 = r31
            r1.println(r5)
            java.io.PrintWriter r1 = r0.out
            java.lang.String r3 = "end:"
            r1.println(r3)
            r1 = r23
            r3 = r29
            if (r1 == r3) goto L1205
            r17 = 0
            r4 = r48[r17]
            java.lang.String r6 = "void*"
            boolean r4 = r6.equals(r4)
            if (r4 == 0) goto L117e
            java.lang.Class<org.bytedeco.javacpp.annotation.Opaque> r4 = org.bytedeco.javacpp.annotation.Opaque.class
            boolean r4 = r1.isAnnotationPresent(r4)
            if (r4 != 0) goto L117e
            java.lang.String r4 = "char*"
            r48[r17] = r4
        L117e:
            java.lang.Class<java.lang.Enum> r4 = java.lang.Enum.class
            boolean r4 = r4.isAssignableFrom(r1)
            if (r4 == 0) goto L1208
            r8 = 1
            r0.accessesEnums = r8
            java.lang.String r4 = r0.enumValueType(r1)
            if (r4 == 0) goto L1361
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r10 = 0
            char r7 = r4.charAt(r10)
            char r7 = java.lang.Character.toUpperCase(r7)
            r6.append(r7)
            java.lang.String r7 = r4.substring(r8)
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            java.io.PrintWriter r7 = r0.out
            java.lang.String r8 = "    if (rarg == NULL) {"
            r7.println(r8)
            java.io.PrintWriter r7 = r0.out
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "        JavaCPP_log(\"Enum for return is NULL in callback for "
            r8.<init>(r9)
            java.lang.String r9 = r44.getCanonicalName()
            r8.append(r9)
            java.lang.String r9 = ".\");"
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            r7.println(r8)
            java.io.PrintWriter r7 = r0.out
            r7.println(r13)
            java.io.PrintWriter r7 = r0.out
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>(r2)
            r17 = 0
            r2 = r48[r17]
            r8.append(r2)
            java.lang.String r2 = " rval"
            r8.append(r2)
            r20 = 1
            r2 = r48[r20]
            r8.append(r2)
            java.lang.String r2 = " = ("
            r8.append(r2)
            r2 = r48[r17]
            r8.append(r2)
            r2 = r48[r20]
            java.lang.String r9 = ")(rarg == NULL ? 0 : env->Get"
            java.lang.String r10 = "Field(rarg, JavaCPP_"
            G4.A.c(r8, r2, r9, r6, r10)
            java.lang.String r2 = "ValueFID));"
            J3.J.d(r8, r4, r2, r7)
        L1205:
            r8 = 1
            goto L1361
        L1208:
            boolean r4 = r12.isAssignableFrom(r1)
            if (r4 == 0) goto L1293
            boolean r4 = r15.isAssignableFrom(r1)
            if (r4 == 0) goto L1237
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r4 = r0.functions
            r4.index(r1)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r6 = functionClassName(r1)
            r4.append(r6)
            java.lang.String r6 = "*"
            r4.append(r6)
            java.lang.String r4 = r4.toString()
            r17 = 0
            r48[r17] = r4
            r20 = 1
            r48[r20] = r16
            goto L123b
        L1237:
            r17 = 0
            r20 = 1
        L123b:
            java.io.PrintWriter r4 = r0.out
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r2)
            r2 = r48[r17]
            r6.append(r2)
            java.lang.String r2 = " rptr"
            r6.append(r2)
            r2 = r48[r20]
            r6.append(r2)
            java.lang.String r2 = " = rarg == NULL ? NULL : ("
            r6.append(r2)
            r2 = r48[r17]
            r6.append(r2)
            r2 = r48[r20]
            java.lang.String r7 = ")jlong_to_ptr(env->GetLongField(rarg, JavaCPP_addressFID));"
            J3.J.d(r6, r2, r7, r4)
            if (r21 == 0) goto L1272
            java.io.PrintWriter r2 = r0.out
            java.lang.String r4 = "    jlong rsize = rarg == NULL ? 0 : env->GetLongField(rarg, JavaCPP_limitFID);"
            r2.println(r4)
            java.io.PrintWriter r2 = r0.out
            java.lang.String r4 = "    void* rowner = JavaCPP_getPointerOwner(env, rarg);"
            r2.println(r4)
        L1272:
            java.lang.Class<org.bytedeco.javacpp.annotation.Opaque> r2 = org.bytedeco.javacpp.annotation.Opaque.class
            boolean r2 = r1.isAnnotationPresent(r2)
            if (r2 != 0) goto L1205
            java.io.PrintWriter r2 = r0.out
            java.lang.String r4 = "    jlong rposition = rarg == NULL ? 0 : env->GetLongField(rarg, JavaCPP_positionFID);"
            r2.println(r4)
            java.io.PrintWriter r2 = r0.out
            java.lang.String r4 = "    rptr += rposition;"
            r2.println(r4)
            if (r21 == 0) goto L1205
            java.io.PrintWriter r2 = r0.out
            java.lang.String r4 = "    rsize -= rposition;"
            r2.println(r4)
            goto L1205
        L1293:
            java.lang.Class<java.lang.String> r4 = java.lang.String.class
            if (r1 != r4) goto L12db
            r8 = 1
            r0.passesStrings = r8
            java.io.PrintWriter r4 = r0.out
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r2)
            r17 = 0
            r2 = r48[r17]
            r6.append(r2)
            java.lang.String r2 = " rptr"
            r6.append(r2)
            r2 = r48[r8]
            r6.append(r2)
            r6.append(r11)
            java.lang.String r2 = "rarg"
            boolean r7 = asUtf16(r22)
            java.lang.String r2 = getStringData(r2, r7)
            r6.append(r2)
            java.lang.String r2 = r6.toString()
            r4.println(r2)
            if (r21 == 0) goto L1205
            java.io.PrintWriter r2 = r0.out
            java.lang.String r4 = "    jlong rsize = 0;"
            r2.println(r4)
            java.io.PrintWriter r2 = r0.out
            java.lang.String r4 = "    void* rowner = (void*)rptr;"
            r2.println(r4)
            goto L1205
        L12db:
            java.lang.Class<java.nio.Buffer> r4 = java.nio.Buffer.class
            boolean r4 = r4.isAssignableFrom(r1)
            if (r4 == 0) goto L1335
            java.io.PrintWriter r4 = r0.out
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r2)
            r17 = 0
            r2 = r48[r17]
            r6.append(r2)
            java.lang.String r2 = " rptr"
            r6.append(r2)
            r20 = 1
            r2 = r48[r20]
            r6.append(r2)
            java.lang.String r2 = " = rarg == NULL ? NULL : ("
            r6.append(r2)
            r2 = r48[r17]
            r6.append(r2)
            r2 = r48[r20]
            java.lang.String r7 = ")env->GetDirectBufferAddress(rarg);"
            J3.J.d(r6, r2, r7, r4)
            if (r21 == 0) goto L1205
            java.io.PrintWriter r2 = r0.out
            java.lang.String r4 = "    jlong rsize = rarg == NULL ? 0 : env->GetIntField(rarg, JavaCPP_bufferLimitFID);"
            r2.println(r4)
            java.io.PrintWriter r2 = r0.out
            java.lang.String r4 = "    void* rowner = (void*)rptr;"
            r2.println(r4)
            java.io.PrintWriter r2 = r0.out
            java.lang.String r4 = "    jlong rposition = rarg == NULL ? 0 : env->GetIntField(rarg, JavaCPP_bufferPositionFID);"
            r2.println(r4)
            java.io.PrintWriter r2 = r0.out
            java.lang.String r4 = "    rptr += rposition;"
            r2.println(r4)
            java.io.PrintWriter r2 = r0.out
            java.lang.String r4 = "    rsize -= rposition;"
            r2.println(r4)
            goto L1205
        L1335:
            boolean r2 = r1.isPrimitive()
            if (r2 != 0) goto L1205
            org.bytedeco.javacpp.tools.Logger r2 = r0.logger
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r6 = "Callback \""
            r4.<init>(r6)
            r4.append(r14)
            java.lang.String r6 = "\" has unsupported return type \""
            r4.append(r6)
            java.lang.String r6 = r1.getCanonicalName()
            r4.append(r6)
            java.lang.String r6 = "\". Compilation will most likely fail."
            r4.append(r6)
            java.lang.String r4 = r4.toString()
            r2.warn(r4)
            goto L1205
        L1361:
            r0.passesStrings = r8
            if (r18 != 0) goto L13b8
            java.io.PrintWriter r2 = r0.out
            java.lang.String r4 = "    if (exc != NULL) {"
            r2.println(r4)
            java.io.PrintWriter r2 = r0.out
            java.lang.String r4 = "        jstring str = (jstring)env->CallObjectMethod(exc, JavaCPP_toStringMID);"
            r2.println(r4)
            java.io.PrintWriter r2 = r0.out
            java.lang.String r4 = "        env->DeleteLocalRef(exc);"
            r2.println(r4)
            java.io.PrintWriter r2 = r0.out
            java.lang.String r4 = "        const char *msg = JavaCPP_getStringBytes(env, str);"
            r2.println(r4)
            java.io.PrintWriter r2 = r0.out
            java.lang.String r4 = "        JavaCPP_exception e(msg);"
            r2.println(r4)
            java.io.PrintWriter r2 = r0.out
            java.lang.String r4 = "        JavaCPP_releaseStringBytes(env, str, msg);"
            r2.println(r4)
            java.io.PrintWriter r2 = r0.out
            java.lang.String r4 = "        env->DeleteLocalRef(str);"
            r2.println(r4)
            java.io.PrintWriter r2 = r0.out
            java.lang.String r4 = "        JavaCPP_detach(attached);"
            r2.println(r4)
            java.io.PrintWriter r2 = r0.out
            java.lang.String r4 = "        throw e;"
            r2.println(r4)
            java.io.PrintWriter r2 = r0.out
            java.lang.String r4 = "    } else {"
            r2.println(r4)
            java.io.PrintWriter r2 = r0.out
            java.lang.String r4 = "        JavaCPP_detach(attached);"
            r2.println(r4)
            java.io.PrintWriter r2 = r0.out
            r2.println(r13)
            goto L13bf
        L13b8:
            java.io.PrintWriter r2 = r0.out
            java.lang.String r4 = "    JavaCPP_detach(attached);"
            r2.println(r4)
        L13bf:
            if (r1 == r3) goto L1485
            boolean r2 = r1.isPrimitive()
            if (r2 == 0) goto L13f1
            java.io.PrintWriter r1 = r0.out
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r3 = r24
            r2.<init>(r3)
            r4 = r28
            r2.append(r4)
            r6 = r27
            boolean r3 = r6 instanceof org.bytedeco.javacpp.annotation.ByPtr
            if (r3 != 0) goto L13e3
            boolean r3 = r6 instanceof org.bytedeco.javacpp.annotation.ByPtrRef
            if (r3 == 0) goto L13e0
            goto L13e3
        L13e0:
            java.lang.String r3 = "rarg;"
            goto L13e5
        L13e3:
            java.lang.String r3 = "&rarg;"
        L13e5:
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.println(r2)
            goto L1485
        L13f1:
            r3 = r24
            r6 = r27
            r4 = r28
            java.lang.Class<java.lang.Enum> r2 = java.lang.Enum.class
            boolean r2 = r2.isAssignableFrom(r1)
            if (r2 == 0) goto L1408
            java.io.PrintWriter r1 = r0.out
            java.lang.String r2 = "rval;"
            J3.H.a(r3, r4, r2, r1)
            goto L1485
        L1408:
            if (r21 == 0) goto L1424
            r8 = 1
            r0.usesAdapters = r8
            java.io.PrintWriter r1 = r0.out
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r3)
            r3 = r21
            java.lang.String r3 = r3.name
            java.lang.String r6 = "rptr, rsize, rowner);"
            r7 = r25
            java.lang.String r2 = I3.C1283d.e(r2, r3, r7, r4, r6)
            r1.println(r2)
            goto L1485
        L1424:
            boolean r2 = r15.isAssignableFrom(r1)
            if (r2 == 0) goto L1437
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r2 = r0.functions
            r2.index(r1)
            java.io.PrintWriter r1 = r0.out
            java.lang.String r2 = "(rptr == NULL ? NULL : rptr->ptr);"
            J3.H.a(r3, r4, r2, r1)
            goto L1485
        L1437:
            boolean r1 = r6 instanceof org.bytedeco.javacpp.annotation.ByVal
            if (r1 != 0) goto L1454
            boolean r1 = r6 instanceof org.bytedeco.javacpp.annotation.ByRef
            if (r1 == 0) goto L1440
            goto L1454
        L1440:
            boolean r1 = r6 instanceof org.bytedeco.javacpp.annotation.ByPtrPtr
            if (r1 == 0) goto L144c
            java.io.PrintWriter r1 = r0.out
            java.lang.String r2 = "&rptr;"
            J3.H.a(r3, r4, r2, r1)
            goto L1485
        L144c:
            java.io.PrintWriter r1 = r0.out
            java.lang.String r2 = "rptr;"
            J3.H.a(r3, r4, r2, r1)
            goto L1485
        L1454:
            java.io.PrintWriter r1 = r0.out
            java.lang.String r2 = "    if (rptr == NULL) {"
            r1.println(r2)
            java.io.PrintWriter r1 = r0.out
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "        JavaCPP_log(\"Return pointer address is NULL in callback for "
            r2.<init>(r3)
            java.lang.String r3 = r44.getCanonicalName()
            r2.append(r3)
            java.lang.String r3 = ".\");"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.println(r2)
            java.io.PrintWriter r1 = r0.out
            r1.println(r13)
            java.io.PrintWriter r1 = r0.out
            java.lang.String r2 = "    return *"
            java.lang.String r3 = "rptr;"
            J3.H.a(r2, r4, r3, r1)
        L1485:
            java.io.PrintWriter r0 = r0.out
            r0.println(r5)
            return
    }

    public void callbackAllocator(java.lang.Class<?> r8, java.lang.String r9, int r10) {
            r7 = this;
            java.lang.String[] r0 = r7.cppTypeName(r8)
            java.lang.String r1 = functionClassName(r8)
            java.io.PrintWriter r2 = r7.out
            java.lang.String r3 = "    obj = env->NewWeakGlobalRef(obj);"
            r2.println(r3)
            java.io.PrintWriter r2 = r7.out
            java.lang.String r3 = "    if (obj == NULL) {"
            r2.println(r3)
            java.io.PrintWriter r2 = r7.out
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "        JavaCPP_log(\"Error creating global reference of "
            r3.<init>(r4)
            java.lang.String r4 = r8.getCanonicalName()
            r3.append(r4)
            java.lang.String r4 = " instance for callback.\");"
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            r2.println(r3)
            java.io.PrintWriter r2 = r7.out
            java.lang.String r3 = "        return;"
            r2.println(r3)
            java.io.PrintWriter r2 = r7.out
            java.lang.String r3 = "    }"
            r2.println(r3)
            java.io.PrintWriter r2 = r7.out
            java.lang.String r4 = "    "
            java.lang.String r5 = "* rptr = new (std::nothrow) "
            java.lang.String r6 = ";"
            java.lang.String r4 = J3.C1344j.e(r4, r1, r5, r1, r6)
            r2.println(r4)
            java.io.PrintWriter r2 = r7.out
            java.lang.String r4 = "    if (rptr != NULL) {"
            r2.println(r4)
            java.io.PrintWriter r2 = r7.out
            java.lang.String r4 = "        rptr->obj = obj;"
            r2.println(r4)
            java.io.PrintWriter r2 = r7.out
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "        JavaCPP_initPointer(env, obj, rptr, 1, rptr, &JavaCPP_"
            r4.<init>(r5)
            java.lang.String r5 = r8.getName()
            java.lang.String r5 = mangle(r5)
            r4.append(r5)
            java.lang.String r5 = "_deallocate);"
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            r2.println(r4)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r2 = r7.deallocators
            r2.index(r8)
            if (r9 == 0) goto Lcd
            java.io.PrintWriter r8 = r7.out
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "        for (int i = 0; i < "
            r0.<init>(r2)
            r0.append(r10)
            java.lang.String r10 = "; i++) {"
            r0.append(r10)
            java.lang.String r10 = r0.toString()
            r8.println(r10)
            java.io.PrintWriter r8 = r7.out
            java.lang.String r10 = "            if ("
            java.lang.String r0 = "_instances[i].obj == NULL) {"
            J3.H.a(r10, r1, r0, r8)
            java.io.PrintWriter r8 = r7.out
            java.lang.String r10 = "                rptr->ptr = "
            java.lang.String r0 = "s[i];"
            J3.H.a(r10, r9, r0, r8)
            java.io.PrintWriter r8 = r7.out
            java.lang.String r9 = "                "
            java.lang.String r10 = "_instances[i] = *rptr;"
            J3.H.a(r9, r1, r10, r8)
            java.io.PrintWriter r8 = r7.out
            java.lang.String r9 = "                break;"
            r8.println(r9)
            java.io.PrintWriter r8 = r7.out
            java.lang.String r9 = "            }"
            r8.println(r9)
            java.io.PrintWriter r8 = r7.out
            java.lang.String r9 = "        }"
            r8.println(r9)
            goto Le4
        Lcd:
            java.io.PrintWriter r8 = r7.out
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "        rptr->ptr = ("
            r9.<init>(r10)
            r10 = 0
            r10 = r0[r10]
            r9.append(r10)
            r10 = 1
            r10 = r0[r10]
            java.lang.String r0 = ")jlong_to_ptr(arg0);"
            J3.J.d(r9, r10, r0, r8)
        Le4:
            java.io.PrintWriter r8 = r7.out
            r8.println(r3)
            java.io.PrintWriter r7 = r7.out
            java.lang.String r8 = "}"
            r7.println(r8)
            return
    }

    public java.lang.String cast(java.lang.Class<?> r6, java.lang.annotation.Annotation... r7) {
            r5 = this;
            int r0 = r7.length
            r1 = 0
            r2 = r1
        L3:
            if (r2 >= r0) goto L26
            r3 = r7[r2]
            boolean r4 = r3 instanceof org.bytedeco.javacpp.annotation.Cast
            if (r4 == 0) goto L1a
            r4 = r3
            org.bytedeco.javacpp.annotation.Cast r4 = (org.bytedeco.javacpp.annotation.Cast) r4
            java.lang.String[] r4 = r4.value()
            r4 = r4[r1]
            int r4 = r4.length()
            if (r4 > 0) goto L1e
        L1a:
            boolean r3 = r3 instanceof org.bytedeco.javacpp.annotation.Const
            if (r3 == 0) goto L23
        L1e:
            java.lang.String[] r5 = r5.cppCastTypeName(r6, r7)
            goto L27
        L23:
            int r2 = r2 + 1
            goto L3
        L26:
            r5 = 0
        L27:
            if (r5 == 0) goto L42
            int r6 = r5.length
            if (r6 <= 0) goto L42
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "("
            r6.<init>(r7)
            r7 = r5[r1]
            r6.append(r7)
            r7 = 1
            r5 = r5[r7]
            java.lang.String r7 = ")"
            java.lang.String r5 = J3.B.a(r6, r5, r7)
            return r5
        L42:
            java.lang.String r5 = ""
            return r5
    }

    public java.lang.String cast(org.bytedeco.javacpp.tools.MethodInformation r3, int r4) {
            r2 = this;
            java.lang.Class<?>[] r0 = r3.parameterTypes
            r0 = r0[r4]
            java.lang.annotation.Annotation[][] r1 = r3.parameterAnnotations
            r1 = r1[r4]
            java.lang.String r0 = r2.cast(r0, r1)
            if (r0 == 0) goto L14
            int r1 = r0.length()
            if (r1 != 0) goto L36
        L14:
            java.lang.Class<?>[] r1 = r3.parameterTypes
            int r1 = r1.length
            int r1 = r1 + (-1)
            if (r4 != r1) goto L36
            boolean r4 = r3.valueSetter
            if (r4 != 0) goto L23
            boolean r4 = r3.memberSetter
            if (r4 == 0) goto L36
        L23:
            java.lang.reflect.Method r4 = r3.pairedMethod
            if (r4 == 0) goto L36
            java.lang.Class r4 = r4.getReturnType()
            java.lang.reflect.Method r3 = r3.pairedMethod
            java.lang.annotation.Annotation[] r3 = r3.getAnnotations()
            java.lang.String r2 = r2.cast(r4, r3)
            return r2
        L36:
            return r0
    }

    public boolean classes(boolean r40, boolean r41, boolean r42, boolean r43, java.lang.String r44, java.lang.String r45, java.lang.String r46, java.lang.Class<?>... r47) {
            r39 = this;
            r1 = r39
            r2 = r47
            java.lang.String r3 = ", "
            java.lang.String r4 = "JavaCPP_"
            java.lang.String r5 = "    size_t size;"
            java.lang.String r6 = "    void assign(T* ptr, size_t size, void* owner) {"
            java.lang.String r7 = "        size = str.size();"
            java.lang.String r8 = "        return ptr;"
            java.lang.String r9 = "    if (ptr == NULL) {"
            java.lang.String r10 = "#ifdef MODIFIED_UTF8_STRING"
            java.lang.String r11 = " };"
            java.lang.String r12 = "#ifdef __cplusplus"
            java.lang.String r13 = "        return NATIVE_ALLOCATOR(size);"
            java.lang.String r14 = "        owner = ptr;"
            java.lang.String r15 = "#ifdef STRING_BYTES_CHARSET"
            java.lang.String r0 = "extern \"C\" {"
            r16 = r3
            java.lang.Class<java.nio.Buffer> r3 = java.nio.Buffer.class
            r18 = r3
            java.lang.String r3 = "    T* ptr;"
            r19 = r4
            java.lang.String r4 = "        this->ptr = ptr;"
            r20 = r5
            java.lang.String r5 = ","
            r21 = r6
            java.lang.String r6 = "\""
            r22 = r3
            java.lang.String r3 = ""
            java.lang.Class<org.bytedeco.javacpp.tools.Generator> r23 = org.bytedeco.javacpp.tools.Generator.class
            java.lang.Package r23 = r23.getPackage()
            java.lang.String r23 = r23.getImplementationVersion()
            if (r23 != 0) goto L46
            java.lang.String r23 = "unknown"
        L46:
            r24 = r7
            r7 = r23
            r23 = r8
            java.lang.String r8 = "// Generated by JavaCPP version "
            r25 = r14
            java.lang.String r14 = ": DO NOT EDIT THIS FILE"
            java.lang.String r7 = F9.j.c(r8, r7, r14)
            java.io.PrintWriter r8 = r1.out
            r8.println(r7)
            java.io.PrintWriter r8 = r1.out
            r8.println()
            java.io.PrintWriter r8 = r1.out2
            if (r8 == 0) goto L6c
            r8.println(r7)
            java.io.PrintWriter r7 = r1.out2
            r7.println()
        L6c:
            java.util.Properties r7 = r1.properties
            r8 = 1
            org.bytedeco.javacpp.ClassProperties r7 = org.bytedeco.javacpp.Loader.loadProperties(r2, r7, r8)
            java.lang.String r8 = "platform.pragma"
            java.util.List r8 = r7.get(r8)
            java.util.Iterator r8 = r8.iterator()
        L7d:
            boolean r14 = r8.hasNext()
            if (r14 == 0) goto La7
            java.lang.Object r14 = r8.next()
            java.lang.String r14 = (java.lang.String) r14
            r26 = r8
            java.io.PrintWriter r8 = r1.out
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r27 = r4
            java.lang.String r4 = "#pragma "
            r2.<init>(r4)
            r2.append(r14)
            java.lang.String r2 = r2.toString()
            r8.println(r2)
            r2 = r47
            r8 = r26
            r4 = r27
            goto L7d
        La7:
            r27 = r4
            java.lang.String r2 = "platform.define"
            java.util.List r2 = r7.get(r2)
            java.util.Iterator r2 = r2.iterator()
        Lb3:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto Ld7
            java.lang.Object r4 = r2.next()
            java.lang.String r4 = (java.lang.String) r4
            java.io.PrintWriter r8 = r1.out
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r26 = r2
            java.lang.String r2 = "#define "
            r14.<init>(r2)
            r14.append(r4)
            java.lang.String r2 = r14.toString()
            r8.println(r2)
            r2 = r26
            goto Lb3
        Ld7:
            java.io.PrintWriter r2 = r1.out
            r2.println()
            java.io.PrintWriter r2 = r1.out
            java.lang.String r4 = "#ifdef _WIN32"
            r2.println(r4)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r4 = "    #define _JAVASOFT_JNI_MD_H_"
            r2.println(r4)
            java.io.PrintWriter r2 = r1.out
            r2.println()
            java.io.PrintWriter r2 = r1.out
            java.lang.String r4 = "    #define JNIEXPORT __declspec(dllexport)"
            r2.println(r4)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r4 = "    #define JNIIMPORT __declspec(dllimport)"
            r2.println(r4)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r4 = "    #define JNICALL __stdcall"
            r2.println(r4)
            java.io.PrintWriter r2 = r1.out
            r2.println()
            java.io.PrintWriter r2 = r1.out
            java.lang.String r4 = "    typedef int jint;"
            r2.println(r4)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r4 = "    typedef long long jlong;"
            r2.println(r4)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r4 = "    typedef signed char jbyte;"
            r2.println(r4)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r4 = "#elif defined(__GNUC__) && !defined(__ANDROID__)"
            r2.println(r4)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r4 = "    #define _JAVASOFT_JNI_MD_H_"
            r2.println(r4)
            java.io.PrintWriter r2 = r1.out
            r2.println()
            java.io.PrintWriter r2 = r1.out
            java.lang.String r4 = "    #define JNIEXPORT __attribute__((visibility(\"default\")))"
            r2.println(r4)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r4 = "    #define JNIIMPORT"
            r2.println(r4)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r4 = "    #define JNICALL"
            r2.println(r4)
            java.io.PrintWriter r2 = r1.out
            r2.println()
            java.io.PrintWriter r2 = r1.out
            java.lang.String r4 = "    typedef int jint;"
            r2.println(r4)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r4 = "    typedef long long jlong;"
            r2.println(r4)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r4 = "    typedef signed char jbyte;"
            r2.println(r4)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r4 = "#endif"
            r2.println(r4)
            java.io.PrintWriter r2 = r1.out
            r2.println()
            java.io.PrintWriter r2 = r1.out
            java.lang.String r8 = "#include <jni.h>"
            r2.println(r8)
            java.io.PrintWriter r2 = r1.out2
            if (r2 == 0) goto L17c
            java.lang.String r8 = "#include <jni.h>"
            r2.println(r8)
        L17c:
            java.io.PrintWriter r2 = r1.out
            r2.println()
            java.io.PrintWriter r2 = r1.out
            java.lang.String r8 = "#ifdef __ANDROID__"
            r2.println(r8)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r8 = "    #include <android/log.h>"
            r2.println(r8)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r8 = "#elif defined(__APPLE__) && defined(__OBJC__)"
            r2.println(r8)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r8 = "    #include <TargetConditionals.h>"
            r2.println(r8)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r8 = "    #include <Foundation/Foundation.h>"
            r2.println(r8)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r8 = "#elif defined(__APPLE__)"
            r2.println(r8)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r14 = "    #include <TargetConditionals.h>"
            r2.println(r14)
            java.io.PrintWriter r2 = r1.out
            r2.println(r4)
            java.io.PrintWriter r2 = r1.out
            r2.println()
            java.io.PrintWriter r2 = r1.out
            java.lang.String r14 = "#ifdef __linux__"
            r2.println(r14)
            java.io.PrintWriter r2 = r1.out
            r26 = r9
            java.lang.String r9 = "    #include <malloc.h>"
            r2.println(r9)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r9 = "    #include <sys/types.h>"
            r2.println(r9)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r9 = "    #include <sys/stat.h>"
            r2.println(r9)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r9 = "    #include <sys/syscall.h>"
            r2.println(r9)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r9 = "    #include <sys/sysinfo.h>"
            r2.println(r9)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r9 = "    #include <fcntl.h>"
            r2.println(r9)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r9 = "    #include <unistd.h>"
            r2.println(r9)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r9 = "    #include <dlfcn.h>"
            r2.println(r9)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r9 = "    #include <link.h>"
            r2.println(r9)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r9 = "    #include <pthread.h>"
            r2.println(r9)
            java.io.PrintWriter r2 = r1.out
            r2.println(r8)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r9 = "    #include <sys/types.h>"
            r2.println(r9)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r9 = "    #include <sys/sysctl.h>"
            r2.println(r9)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r9 = "    #include <mach/mach_init.h>"
            r2.println(r9)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r9 = "    #include <mach/mach_host.h>"
            r2.println(r9)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r9 = "    #include <mach/task.h>"
            r2.println(r9)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r9 = "    #include <unistd.h>"
            r2.println(r9)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r9 = "    #include <dlfcn.h>"
            r2.println(r9)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r9 = "    #include <mach-o/dyld.h>"
            r2.println(r9)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r9 = "    #include <pthread.h>"
            r2.println(r9)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r9 = "#elif defined(_WIN32) && !defined(NO_WINDOWS_H)"
            r2.println(r9)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r9 = "    #define NOMINMAX"
            r2.println(r9)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r9 = "    #include <windows.h>"
            r2.println(r9)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r9 = "    #include <psapi.h>"
            r2.println(r9)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r9 = "#elif defined(_WIN32)"
            r2.println(r9)
            java.io.PrintWriter r2 = r1.out
            r28 = r9
            java.lang.String r9 = "    extern \"C\" unsigned long __stdcall GetCurrentThreadId();"
            r2.println(r9)
            java.io.PrintWriter r2 = r1.out
            r2.println(r4)
            java.io.PrintWriter r2 = r1.out
            r2.println()
            java.io.PrintWriter r2 = r1.out
            java.lang.String r9 = "#if defined(__ANDROID__) || TARGET_OS_IPHONE"
            r2.println(r9)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r9 = "    #define NewWeakGlobalRef(obj) NewGlobalRef(obj)"
            r2.println(r9)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r9 = "    #define DeleteWeakGlobalRef(obj) DeleteGlobalRef(obj)"
            r2.println(r9)
            java.io.PrintWriter r2 = r1.out
            r2.println(r4)
            java.io.PrintWriter r2 = r1.out
            r2.println()
            java.io.PrintWriter r2 = r1.out
            java.lang.String r9 = "#include <limits.h>"
            r2.println(r9)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r9 = "#include <stddef.h>"
            r2.println(r9)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r9 = "#ifndef _WIN32"
            r2.println(r9)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r9 = "    #include <stdint.h>"
            r2.println(r9)
            java.io.PrintWriter r2 = r1.out
            r2.println(r4)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r9 = "#include <stdio.h>"
            r2.println(r9)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r9 = "#include <stdlib.h>"
            r2.println(r9)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r9 = "#include <string.h>"
            r2.println(r9)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r9 = "#include <exception>"
            r2.println(r9)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r9 = "#include <memory>"
            r2.println(r9)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r9 = "#include <new>"
            r2.println(r9)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r9 = "#include <chrono>"
            r2.println(r9)
            java.lang.String r2 = "    }"
            if (r45 == 0) goto L305
            boolean r9 = r45.isEmpty()
            if (r9 == 0) goto L301
            goto L305
        L301:
            r29 = r8
            goto L382
        L305:
            java.io.PrintWriter r9 = r1.out
            r9.println()
            java.io.PrintWriter r9 = r1.out
            r29 = r8
            java.lang.String r8 = "#if defined(NATIVE_ALLOCATOR) && defined(NATIVE_DEALLOCATOR)"
            r9.println(r8)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r9 = "    void* operator new(std::size_t size, const std::nothrow_t&) throw() {"
            r8.println(r9)
            java.io.PrintWriter r8 = r1.out
            r8.println(r13)
            java.io.PrintWriter r8 = r1.out
            r8.println(r2)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r9 = "    void* operator new[](std::size_t size, const std::nothrow_t&) throw() {"
            r8.println(r9)
            java.io.PrintWriter r8 = r1.out
            r8.println(r13)
            java.io.PrintWriter r8 = r1.out
            r8.println(r2)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r9 = "    void* operator new(std::size_t size) throw(std::bad_alloc) {"
            r8.println(r9)
            java.io.PrintWriter r8 = r1.out
            r8.println(r13)
            java.io.PrintWriter r8 = r1.out
            r8.println(r2)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r9 = "    void* operator new[](std::size_t size) throw(std::bad_alloc) {"
            r8.println(r9)
            java.io.PrintWriter r8 = r1.out
            r8.println(r13)
            java.io.PrintWriter r8 = r1.out
            r8.println(r2)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r9 = "    void operator delete(void* ptr) throw() {"
            r8.println(r9)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r9 = "        NATIVE_DEALLOCATOR(ptr);"
            r8.println(r9)
            java.io.PrintWriter r8 = r1.out
            r8.println(r2)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r9 = "    void operator delete[](void* ptr) throw() {"
            r8.println(r9)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r9 = "        NATIVE_DEALLOCATOR(ptr);"
            r8.println(r9)
            java.io.PrintWriter r8 = r1.out
            r8.println(r2)
            java.io.PrintWriter r8 = r1.out
            r8.println(r4)
        L382:
            java.io.PrintWriter r8 = r1.out
            r8.println()
            java.io.PrintWriter r8 = r1.out
            java.lang.String r9 = "#define jlong_to_ptr(a) ((void*)(uintptr_t)(a))"
            r8.println(r9)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r9 = "#define ptr_to_jlong(a) ((jlong)(uintptr_t)(a))"
            r8.println(r9)
            java.io.PrintWriter r8 = r1.out
            r8.println()
            java.io.PrintWriter r8 = r1.out
            java.lang.String r9 = "#if defined(_MSC_VER)"
            r8.println(r9)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r9 = "    #define JavaCPP_noinline __declspec(noinline)"
            r8.println(r9)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r9 = "    #define JavaCPP_hidden /* hidden by default */"
            r8.println(r9)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r9 = "#elif defined(__GNUC__)"
            r8.println(r9)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r9 = "    #define JavaCPP_noinline __attribute__((noinline)) __attribute__ ((unused))"
            r8.println(r9)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r9 = "    #define JavaCPP_hidden   __attribute__((visibility(\"hidden\"))) __attribute__ ((unused))"
            r8.println(r9)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r9 = "#else"
            r8.println(r9)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r13 = "    #define JavaCPP_noinline"
            r8.println(r13)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r13 = "    #define JavaCPP_hidden"
            r8.println(r13)
            java.io.PrintWriter r8 = r1.out
            r8.println(r4)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r13 = "#if __cplusplus >= 201103L || _MSC_VER >= 1900"
            r8.println(r13)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r13 = "    #define JavaCPP_override override"
            r8.println(r13)
            java.io.PrintWriter r8 = r1.out
            r8.println(r9)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r13 = "    #define JavaCPP_override"
            r8.println(r13)
            java.io.PrintWriter r8 = r1.out
            r8.println(r4)
            java.io.PrintWriter r8 = r1.out
            r8.println()
            if (r44 != 0) goto L43e
            java.lang.String r8 = "platform.library.static"
            java.lang.String r13 = "false"
            java.lang.String r8 = r7.getProperty(r8, r13)
            java.lang.String r8 = r8.toLowerCase()
            java.lang.String r13 = "true"
            boolean r13 = r8.equals(r13)
            if (r13 != 0) goto L429
            java.lang.String r13 = "t"
            boolean r13 = r8.equals(r13)
            if (r13 != 0) goto L429
            boolean r8 = r8.equals(r3)
            if (r8 == 0) goto L427
            goto L429
        L427:
            r8 = r3
            goto L440
        L429:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r13 = "_"
            r8.<init>(r13)
            java.lang.String r13 = "platform.library"
            java.lang.String r13 = r7.getProperty(r13)
            r8.append(r13)
            java.lang.String r8 = r8.toString()
            goto L440
        L43e:
            r8 = r44
        L440:
            java.lang.String r13 = "}"
            if (r47 == 0) goto L52a
            r31 = r8
            java.lang.String r8 = "platform.exclude"
            java.util.List r8 = r7.get(r8)
            r32 = r3
            java.lang.String r3 = "platform.cinclude"
            java.util.List r3 = r7.get(r3)
            r33 = r3
            java.lang.String r3 = "platform.include"
            java.util.List r3 = r7.get(r3)
            r7 = 2
            java.util.List[] r7 = new java.util.List[r7]
            r34 = 0
            r7[r34] = r33
            r17 = 1
            r7[r17] = r3
            r33 = r7
            r3 = 0
        L46a:
            r7 = 2
            if (r3 >= r7) goto L52e
            r7 = r33[r3]
            if (r7 == 0) goto L51f
            int r7 = r7.size()
            if (r7 <= 0) goto L51f
            if (r3 != 0) goto L48f
            java.io.PrintWriter r7 = r1.out
            r7.println(r0)
            java.io.PrintWriter r7 = r1.out2
            if (r7 == 0) goto L48f
            r7.println(r12)
            java.io.PrintWriter r7 = r1.out2
            r7.println(r0)
            java.io.PrintWriter r7 = r1.out2
            r7.println(r4)
        L48f:
            r7 = r33[r3]
            java.util.Iterator r7 = r7.iterator()
        L495:
            boolean r34 = r7.hasNext()
            if (r34 == 0) goto L4fb
            java.lang.Object r34 = r7.next()
            r35 = r3
            r3 = r34
            java.lang.String r3 = (java.lang.String) r3
            boolean r34 = r8.contains(r3)
            if (r34 == 0) goto L4ae
            r3 = r35
            goto L495
        L4ae:
            r34 = r7
            java.lang.String r7 = "<"
            boolean r7 = r3.startsWith(r7)
            if (r7 != 0) goto L4c1
            boolean r7 = r3.startsWith(r6)
            if (r7 != 0) goto L4c1
            java.lang.String r7 = "#include \""
            goto L4c3
        L4c1:
            java.lang.String r7 = "#include "
        L4c3:
            java.lang.String r7 = A.c.d(r7, r3)
            r36 = r8
            java.lang.String r8 = ">"
            boolean r8 = r3.endsWith(r8)
            if (r8 != 0) goto L4e8
            boolean r3 = r3.endsWith(r6)
            if (r3 != 0) goto L4e8
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r7)
            r7 = 34
            r3.append(r7)
            java.lang.String r7 = r3.toString()
        L4e8:
            java.io.PrintWriter r3 = r1.out
            r3.println(r7)
            java.io.PrintWriter r3 = r1.out2
            if (r3 == 0) goto L4f4
            r3.println(r7)
        L4f4:
            r7 = r34
            r3 = r35
            r8 = r36
            goto L495
        L4fb:
            r35 = r3
            r36 = r8
            if (r35 != 0) goto L517
            java.io.PrintWriter r3 = r1.out
            r3.println(r13)
            java.io.PrintWriter r3 = r1.out2
            if (r3 == 0) goto L517
            r3.println(r12)
            java.io.PrintWriter r3 = r1.out2
            r3.println(r13)
            java.io.PrintWriter r3 = r1.out2
            r3.println(r4)
        L517:
            java.io.PrintWriter r3 = r1.out
            r3.println()
        L51c:
            r17 = 1
            goto L524
        L51f:
            r35 = r3
            r36 = r8
            goto L51c
        L524:
            int r3 = r35 + 1
            r8 = r36
            goto L46a
        L52a:
            r32 = r3
            r31 = r8
        L52e:
            java.io.PrintWriter r3 = r1.out
            java.lang.String r7 = "static JavaVM* JavaCPP_vm = NULL;"
            r3.println(r7)
            java.io.PrintWriter r3 = r1.out
            java.lang.String r7 = "static bool JavaCPP_haveAllocObject = false;"
            r3.println(r7)
            java.io.PrintWriter r3 = r1.out
            java.lang.String r7 = "static bool JavaCPP_haveNonvirtual = false;"
            r3.println(r7)
            java.io.PrintWriter r3 = r1.out
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "static const char* JavaCPP_classNames["
            r7.<init>(r8)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r8 = r1.jclasses
            int r8 = r8.size()
            r7.append(r8)
            java.lang.String r8 = "] = {"
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            r3.println(r7)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r3 = r1.jclasses
            java.util.Iterator r3 = r3.iterator()
            r7 = 0
        L568:
            boolean r8 = r3.hasNext()
            r33 = r3
            if (r8 == 0) goto L5cb
            java.lang.Object r8 = r33.next()
            java.lang.Class r8 = (java.lang.Class) r8
            java.io.PrintWriter r3 = r1.out
            r35 = r12
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r36 = r0
            java.lang.String r0 = "        \""
            r12.<init>(r0)
            java.lang.String r0 = r8.getName()
            r38 = r2
            r37 = r14
            r2 = 46
            r14 = 47
            java.lang.String r0 = r0.replace(r2, r14)
            r12.append(r0)
            r12.append(r6)
            java.lang.String r0 = r12.toString()
            r3.print(r0)
            boolean r0 = r33.hasNext()
            if (r0 == 0) goto L5ab
            java.io.PrintWriter r0 = r1.out
            r0.println(r5)
        L5ab:
            java.util.Map<java.lang.Class, java.util.Set<java.lang.String>> r0 = r1.members
            java.lang.Object r0 = r0.get(r8)
            java.util.Set r0 = (java.util.Set) r0
            if (r0 == 0) goto L5c0
            int r2 = r0.size()
            if (r2 <= r7) goto L5c0
            int r0 = r0.size()
            r7 = r0
        L5c0:
            r3 = r33
            r12 = r35
            r0 = r36
            r14 = r37
            r2 = r38
            goto L568
        L5cb:
            r36 = r0
            r38 = r2
            r35 = r12
            r37 = r14
            java.io.PrintWriter r0 = r1.out
            r0.println(r11)
            java.io.PrintWriter r0 = r1.out
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "static jclass JavaCPP_classes["
            r2.<init>(r3)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r3 = r1.jclasses
            int r3 = r3.size()
            r2.append(r3)
            java.lang.String r3 = "] = { NULL };"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "static jfieldID JavaCPP_addressFID = NULL;"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "static jfieldID JavaCPP_positionFID = NULL;"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "static jfieldID JavaCPP_limitFID = NULL;"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "static jfieldID JavaCPP_capacityFID = NULL;"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "static jfieldID JavaCPP_deallocatorFID = NULL;"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "static jfieldID JavaCPP_ownerAddressFID = NULL;"
            r0.println(r2)
            if (r43 == 0) goto L645
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "static jfieldID JavaCPP_booleanValueFID = NULL;"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "static jfieldID JavaCPP_byteValueFID = NULL;"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "static jfieldID JavaCPP_shortValueFID = NULL;"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "static jfieldID JavaCPP_intValueFID = NULL;"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "static jfieldID JavaCPP_longValueFID = NULL;"
            r0.println(r2)
        L645:
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "static jmethodID JavaCPP_initMID = NULL;"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "static jmethodID JavaCPP_arrayMID = NULL;"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "static jmethodID JavaCPP_arrayOffsetMID = NULL;"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "static jfieldID JavaCPP_bufferPositionFID = NULL;"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "static jfieldID JavaCPP_bufferLimitFID = NULL;"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "static jfieldID JavaCPP_bufferCapacityFID = NULL;"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "static jmethodID JavaCPP_stringMID = NULL;"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "static jmethodID JavaCPP_getBytesMID = NULL;"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "static jmethodID JavaCPP_toStringMID = NULL;"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            r0.println(r15)
            java.io.PrintWriter r0 = r1.out
            r0.println(r10)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "#pragma message (\"warning: STRING_BYTES_CHARSET and MODIFIED_UTF8_STRING are mutually exclusive.\")"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            r0.println(r4)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "static jobject JavaCPP_stringBytesCharset = NULL;"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "static jmethodID JavaCPP_stringWithCharsetMID = NULL;"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "static jmethodID JavaCPP_getBytesWithCharsetMID = NULL;"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            r0.println(r4)
            java.io.PrintWriter r0 = r1.out
            r0.println()
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "static inline void JavaCPP_log(const char* fmt, ...) {"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "    va_list ap;"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "    va_start(ap, fmt);"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "#ifdef __ANDROID__"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "    __android_log_vprint(ANDROID_LOG_ERROR, \"javacpp\", fmt, ap);"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "#elif defined(__APPLE__) && defined(__OBJC__)"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "    NSLogv([NSString stringWithUTF8String:fmt], ap);"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "    vfprintf(stderr, fmt, ap);"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "    fprintf(stderr, \"\\n\");"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "    fflush(stderr);"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            r0.println(r4)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "    va_end(ap);"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            r0.println(r13)
            java.io.PrintWriter r0 = r1.out
            r0.println()
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "#if !defined(NO_JNI_DETACH_THREAD) && defined(_WIN32)"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "#if __cplusplus >= 201103L || _MSC_VER >= 1900"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "   static thread_local"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "   static __declspec(thread)"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            r0.println(r4)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "   struct JavaCPP_thread_local {"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "       JNIEnv* env = NULL;"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "       ~JavaCPP_thread_local() {"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "           if (env && JavaCPP_vm) {"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "               JavaCPP_vm->DetachCurrentThread();"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "           }"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "       }"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "   } JavaCPP_thread_local; "
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "#elif !defined(NO_JNI_DETACH_THREAD) && (defined(__linux__) || defined(__APPLE__))"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "    static pthread_key_t JavaCPP_current_env;"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "    static JavaCPP_noinline void JavaCPP_detach_env(void *data) {"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "        if (JavaCPP_vm) {"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "            JavaCPP_vm->DetachCurrentThread();"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "        }"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            r3 = r38
            r0.println(r3)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r8 = "    static JavaCPP_noinline void JavaCPP_create_pthread_key(void) {"
            r0.println(r8)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r8 = "        pthread_key_create(&JavaCPP_current_env, JavaCPP_detach_env);"
            r0.println(r8)
            java.io.PrintWriter r0 = r1.out
            r0.println(r3)
            java.io.PrintWriter r0 = r1.out
            r0.println(r4)
            java.io.PrintWriter r0 = r1.out
            r0.println()
            java.lang.String r0 = "            }"
            if (r45 == 0) goto L7dd
            boolean r8 = r45.isEmpty()
            if (r8 == 0) goto L7d1
            goto L7dd
        L7d1:
            r33 = r5
            r37 = r6
            r28 = r11
            r14 = r29
            r29 = r7
            goto L1078
        L7dd:
            java.io.PrintWriter r8 = r1.out
            java.lang.String r12 = "static inline jboolean JavaCPP_trimMemory() {"
            r8.println(r12)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r12 = "#if defined(__linux__) && !defined(__ANDROID__)"
            r8.println(r12)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r12 = "    return (jboolean)malloc_trim(0);"
            r8.println(r12)
            java.io.PrintWriter r8 = r1.out
            r8.println(r9)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r12 = "    return 0;"
            r8.println(r12)
            java.io.PrintWriter r8 = r1.out
            r8.println(r4)
            java.io.PrintWriter r8 = r1.out
            r8.println(r13)
            java.io.PrintWriter r8 = r1.out
            r8.println()
            java.io.PrintWriter r8 = r1.out
            java.lang.String r12 = "static inline jlong JavaCPP_physicalBytes(jlong maxSize = 0) {"
            r8.println(r12)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r12 = "    jlong size = 0;"
            r8.println(r12)
            java.io.PrintWriter r8 = r1.out
            r12 = r37
            r8.println(r12)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r14 = "    static int fd = open(\"/proc/self/statm\", O_RDONLY, 0);"
            r8.println(r14)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r14 = "    if (fd >= 0) {"
            r8.println(r14)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r14 = "        char line[256];"
            r8.println(r14)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r14 = "        char* s;"
            r8.println(r14)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r14 = "        int n;"
            r8.println(r14)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r14 = "        if ((n = pread(fd, line, sizeof(line), 0)) > 0 && (s = (char*)memchr(line, ' ', n)) != NULL) {"
            r8.println(r14)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r14 = "            size = (jlong)atoll(s + 1);"
            r8.println(r14)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r14 = "            if ((s = (char*)memchr(s + 1, ' ', n)) != NULL) {"
            r8.println(r14)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r14 = "                size -= (jlong)atoll(s + 1);"
            r8.println(r14)
            java.io.PrintWriter r8 = r1.out
            r8.println(r0)
            java.io.PrintWriter r8 = r1.out
            r8.println(r2)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r14 = "        size *= (jlong)getpagesize();"
            r8.println(r14)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r14 = "        // no close(fd);"
            r8.println(r14)
            java.io.PrintWriter r8 = r1.out
            r8.println(r3)
            java.io.PrintWriter r8 = r1.out
            r14 = r29
            r8.println(r14)
            java.io.PrintWriter r8 = r1.out
            r29 = r7
            java.lang.String r7 = "    task_vm_info_data_t info;"
            r8.println(r7)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r8 = "    mach_msg_type_number_t count = TASK_VM_INFO_COUNT;"
            r7.println(r8)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r8 = "    if (task_info(current_task(), TASK_VM_INFO, (task_info_t)&info, &count) == KERN_SUCCESS) {"
            r7.println(r8)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r8 = "        size = (jlong)info.internal;"
            r7.println(r8)
            java.io.PrintWriter r7 = r1.out
            r7.println(r3)
            java.io.PrintWriter r7 = r1.out
            r8 = r28
            r7.println(r8)
            java.io.PrintWriter r7 = r1.out
            r28 = r11
            java.lang.String r11 = "    PROCESS_MEMORY_COUNTERS counters;"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    if (GetProcessMemoryInfo(GetCurrentProcess(), &counters, sizeof(counters))) {"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "        jlong size2 = (jlong)counters.WorkingSetSize;"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "        if (size2 <= maxSize) return size2;"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            r7.println(r3)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    DWORD length = sizeof(PSAPI_WORKING_SET_INFORMATION);"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    PSAPI_WORKING_SET_INFORMATION *info = (PSAPI_WORKING_SET_INFORMATION*)malloc(length);"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    BOOL success = QueryWorkingSet(GetCurrentProcess(), info, length);"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    while (!success && GetLastError() == ERROR_BAD_LENGTH) {"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "        length = sizeof(PSAPI_WORKING_SET_INFORMATION) + info->NumberOfEntries * sizeof(PSAPI_WORKING_SET_BLOCK);"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "        info = (PSAPI_WORKING_SET_INFORMATION*)realloc(info, length);"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "        success = QueryWorkingSet(GetCurrentProcess(), info, length);"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            r7.println(r3)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    if (success && info != NULL) {"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "        for (DWORD i = 0; i < info->NumberOfEntries; i++) {"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "            size += !info->WorkingSetInfo[i].Shared;"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            r7.println(r2)
            java.io.PrintWriter r7 = r1.out
            r7.println(r3)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    SYSTEM_INFO sysinfo;"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    GetSystemInfo(&sysinfo);"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    size *= (jlong)sysinfo.dwPageSize;"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    free(info);"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            r7.println(r4)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    return size;"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            r7.println(r13)
            java.io.PrintWriter r7 = r1.out
            r7.println()
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "static inline jlong JavaCPP_totalPhysicalBytes() {"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    jlong size = 0;"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            r7.println(r12)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    struct sysinfo info;"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    if (sysinfo(&info) == 0) {"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "        size = (jlong)info.totalram * info.mem_unit;"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            r7.println(r3)
            java.io.PrintWriter r7 = r1.out
            r7.println(r14)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    size_t length = sizeof(size);"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    sysctlbyname(\"hw.memsize\", &size, &length, NULL, 0);"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            r7.println(r8)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    MEMORYSTATUSEX status;"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    status.dwLength = sizeof(status);"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    if (GlobalMemoryStatusEx(&status)) {"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "        size = status.ullTotalPhys;"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            r7.println(r3)
            java.io.PrintWriter r7 = r1.out
            r7.println(r4)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    return size;"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            r7.println(r13)
            java.io.PrintWriter r7 = r1.out
            r7.println()
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "static inline jlong JavaCPP_availablePhysicalBytes() {"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    jlong size = 0;"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            r7.println(r12)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    int fd = open(\"/proc/meminfo\", O_RDONLY, 0);"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    if (fd >= 0) {"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "        char temp[4096];"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "        char *s;"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "        int n;"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "        if ((n = read(fd, temp, sizeof(temp))) > 0 && (s = (char*)memmem(temp, n, \"MemAvailable:\", 13)) != NULL) {"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "            size = (jlong)(atoll(s + 13) * 1024);"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            r7.println(r2)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "        close(fd);"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            r7.println(r3)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    if (size == 0) {"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "        struct sysinfo info;"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "        if (sysinfo(&info) == 0) {"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "            size = (jlong)info.freeram * info.mem_unit;"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            r7.println(r2)
            java.io.PrintWriter r7 = r1.out
            r7.println(r3)
            java.io.PrintWriter r7 = r1.out
            r7.println(r14)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    vm_statistics_data_t info;"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    mach_msg_type_number_t count = HOST_VM_INFO_COUNT;"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    if (host_statistics(mach_host_self(), HOST_VM_INFO, (host_info_t)&info, &count) == KERN_SUCCESS) {"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "        size = (jlong)info.free_count * getpagesize();"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            r7.println(r3)
            java.io.PrintWriter r7 = r1.out
            r7.println(r8)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    MEMORYSTATUSEX status;"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    status.dwLength = sizeof(status);"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    if (GlobalMemoryStatusEx(&status)) {"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "        size = status.ullAvailPhys;"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            r7.println(r3)
            java.io.PrintWriter r7 = r1.out
            r7.println(r4)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    return size;"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            r7.println(r13)
            java.io.PrintWriter r7 = r1.out
            r7.println()
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "static inline jlong JavaCPP_getDirectBufferAddress(JNIEnv *env, jclass cls, jobject obj) {"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    return (jlong)env->GetDirectBufferAddress(obj);"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            r7.println(r13)
            java.io.PrintWriter r7 = r1.out
            r7.println()
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "static inline jint JavaCPP_totalProcessors() {"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    jint total = 0;"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            r7.println(r12)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    total = sysconf(_SC_NPROCESSORS_CONF);"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            r7.println(r14)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    size_t length = sizeof(total);"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    sysctlbyname(\"hw.logicalcpu_max\", &total, &length, NULL, 0);"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            r7.println(r8)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    SYSTEM_INFO info;"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    GetSystemInfo(&info);"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    total = info.dwNumberOfProcessors;"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            r7.println(r4)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    return total;"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            r7.println(r13)
            java.io.PrintWriter r7 = r1.out
            r7.println()
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "static inline jint JavaCPP_totalCores() {"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    jint total = 0;"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            r7.println(r12)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    const int n = sysconf(_SC_NPROCESSORS_CONF);"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    int pids[n], cids[n];"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    for (int i = 0; i < n; i++) {"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "        int fd = 0, pid = 0, cid = 0;"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "        char temp[256];"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "        sprintf(temp, \"/sys/devices/system/cpu/cpu%d/topology/physical_package_id\", i);"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "        if ((fd = open(temp, O_RDONLY, 0)) >= 0) {"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "            if (read(fd, temp, sizeof(temp)) > 0) {"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "                pid = atoi(temp);"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            r7.println(r0)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "            close(fd);"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            r7.println(r2)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "        sprintf(temp, \"/sys/devices/system/cpu/cpu%d/topology/core_id\", i);"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "        if ((fd = open(temp, O_RDONLY, 0)) >= 0) {"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "            if (read(fd, temp, sizeof(temp)) > 0) {"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "                cid = atoi(temp);"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            r7.println(r0)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "            close(fd);"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            r7.println(r2)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "        bool found = false;"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "        for (int j = 0; j < total; j++) {"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "            if (pids[j] == pid && cids[j] == cid) {"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "                found = true;"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "                break;"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            r7.println(r0)
            java.io.PrintWriter r7 = r1.out
            r7.println(r2)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "        if (!found) {"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "            pids[total] = pid;"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "            cids[total] = cid;"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "            total++;"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            r7.println(r2)
            java.io.PrintWriter r7 = r1.out
            r7.println(r3)
            java.io.PrintWriter r7 = r1.out
            r7.println(r14)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    size_t length = sizeof(total);"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    sysctlbyname(\"hw.physicalcpu_max\", &total, &length, NULL, 0);"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            r7.println(r8)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    SYSTEM_LOGICAL_PROCESSOR_INFORMATION *info = NULL;"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    DWORD length = 0;"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    BOOL success = GetLogicalProcessorInformation(info, &length);"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    while (!success && GetLastError() == ERROR_INSUFFICIENT_BUFFER) {"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "        info = (SYSTEM_LOGICAL_PROCESSOR_INFORMATION*)realloc(info, length);"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "        success = GetLogicalProcessorInformation(info, &length);"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            r7.println(r3)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    if (success && info != NULL) {"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "        length /= sizeof(SYSTEM_LOGICAL_PROCESSOR_INFORMATION);"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "        for (DWORD i = 0; i < length; i++) {"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "            if (info[i].Relationship == RelationProcessorCore) {"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "                total++;"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            r7.println(r0)
            java.io.PrintWriter r7 = r1.out
            r7.println(r2)
            java.io.PrintWriter r7 = r1.out
            r7.println(r3)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    free(info);"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            r7.println(r4)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    return total;"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            r7.println(r13)
            java.io.PrintWriter r7 = r1.out
            r7.println()
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "static inline jint JavaCPP_totalChips() {"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    jint total = 0;"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            r7.println(r12)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    const int n = sysconf(_SC_NPROCESSORS_CONF);"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    int pids[n];"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    for (int i = 0; i < n; i++) {"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "        int fd = 0, pid = 0;"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "        char temp[256];"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "        sprintf(temp, \"/sys/devices/system/cpu/cpu%d/topology/physical_package_id\", i);"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "        if ((fd = open(temp, O_RDONLY, 0)) >= 0) {"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "            if (read(fd, temp, sizeof(temp)) > 0) {"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "                pid = atoi(temp);"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            r7.println(r0)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "            close(fd);"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            r7.println(r2)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "        bool found = false;"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "        for (int j = 0; j < total; j++) {"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "            if (pids[j] == pid) {"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "                found = true;"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "                break;"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            r7.println(r0)
            java.io.PrintWriter r7 = r1.out
            r7.println(r2)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "        if (!found) {"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "            pids[total] = pid;"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "            total++;"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            r7.println(r2)
            java.io.PrintWriter r7 = r1.out
            r7.println(r3)
            java.io.PrintWriter r7 = r1.out
            r7.println(r14)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    size_t length = sizeof(total);"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    sysctlbyname(\"hw.packages\", &total, &length, NULL, 0);"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            r7.println(r8)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    SYSTEM_LOGICAL_PROCESSOR_INFORMATION *info = NULL;"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    DWORD length = 0;"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    BOOL success = GetLogicalProcessorInformation(info, &length);"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    while (!success && GetLastError() == ERROR_INSUFFICIENT_BUFFER) {"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "        info = (SYSTEM_LOGICAL_PROCESSOR_INFORMATION*)realloc(info, length);"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "        success = GetLogicalProcessorInformation(info, &length);"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            r7.println(r3)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    if (success && info != NULL) {"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "        length /= sizeof(SYSTEM_LOGICAL_PROCESSOR_INFORMATION);"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "        for (DWORD i = 0; i < length; i++) {"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "            if (info[i].Relationship == RelationProcessorPackage) {"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "                total++;"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            r7.println(r0)
            java.io.PrintWriter r7 = r1.out
            r7.println(r2)
            java.io.PrintWriter r7 = r1.out
            r7.println(r3)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    free(info);"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            r7.println(r4)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    return total;"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            r7.println(r13)
            java.io.PrintWriter r7 = r1.out
            r7.println()
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "#if defined(__linux__) && !(defined(__ANDROID__) && defined(__arm__))"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "static int JavaCPP_dlcallback(dl_phdr_info *info, size_t size, void *data) {"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    void *handle = dlopen(info->dlpi_name, RTLD_LAZY);"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    if (handle != NULL) {"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "        void *address = dlsym(handle, ((char**)data)[0]);"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "        dlclose(handle);"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "        if (address != NULL) {"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "            ((void**)data)[1] = address;"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "            return 1;"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            r7.println(r2)
            java.io.PrintWriter r7 = r1.out
            r7.println(r3)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    return 0;"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            r7.println(r13)
            java.io.PrintWriter r7 = r1.out
            r7.println(r4)
            java.io.PrintWriter r7 = r1.out
            r7.println()
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "static JavaCPP_noinline jclass JavaCPP_getClass(JNIEnv* env, int i);"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "static inline void JavaCPP_loadGlobal(JNIEnv* env, jclass cls, const char* filename) {"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "#ifdef _WIN32"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    HMODULE handle = LoadLibraryA(filename);"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "    if (handle == NULL) {"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "        char temp[256];"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r11 = "        sprintf(temp, \"LoadLibrary() failed with 0x%lx\", GetLastError());"
            r7.println(r11)
            java.io.PrintWriter r7 = r1.out
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r33 = r5
            java.lang.String r5 = "        env->ThrowNew(JavaCPP_getClass(env, "
            r11.<init>(r5)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r5 = r1.jclasses
            r37 = r6
            java.lang.Class<java.lang.UnsatisfiedLinkError> r6 = java.lang.UnsatisfiedLinkError.class
            int r5 = r5.index(r6)
            java.lang.String r6 = "), temp);"
            J3.I.c(r11, r5, r6, r7)
            java.io.PrintWriter r5 = r1.out
            r5.println(r3)
            java.io.PrintWriter r5 = r1.out
            r5.println(r9)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "    void *handle = dlopen(filename, RTLD_LAZY | RTLD_GLOBAL);"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "    if (handle == NULL) {"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "        env->ThrowNew(JavaCPP_getClass(env, "
            r6.<init>(r7)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r7 = r1.jclasses
            java.lang.Class<java.lang.UnsatisfiedLinkError> r11 = java.lang.UnsatisfiedLinkError.class
            int r7 = r7.index(r11)
            java.lang.String r11 = "), dlerror());"
            J3.I.c(r6, r7, r11, r5)
            java.io.PrintWriter r5 = r1.out
            r5.println(r3)
            java.io.PrintWriter r5 = r1.out
            r5.println(r4)
            java.io.PrintWriter r5 = r1.out
            r5.println(r13)
            java.io.PrintWriter r5 = r1.out
            r5.println()
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "static inline void* JavaCPP_addressof(const char* name) {"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "    void *address = NULL;"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            r5.println(r12)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "    address = dlsym(RTLD_DEFAULT, name);"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "#if !(defined(__ANDROID__) && defined(__arm__))"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "    if (address == NULL) {"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "        void *data[] = { (char*)name, NULL };"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "        dl_iterate_phdr(JavaCPP_dlcallback, data);"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "        address = data[1];"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            r5.println(r3)
            java.io.PrintWriter r5 = r1.out
            r5.println(r4)
            java.io.PrintWriter r5 = r1.out
            r5.println(r14)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "    address = dlsym(RTLD_DEFAULT, name);"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "    if (address == NULL) {"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "        for (uint32_t i = 0; i < _dyld_image_count(); i++) {"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "            const char *libname = _dyld_get_image_name(i);"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "            if (libname != NULL) {"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "                void *handle = dlopen(libname, RTLD_LAZY);"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "                if (handle != NULL) {"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "                    address = dlsym(handle, name);"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "                    dlclose(handle);"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "                    if (address != NULL) {"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "                        break;"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "                    }"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "                }"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            r5.println(r0)
            java.io.PrintWriter r5 = r1.out
            r5.println(r2)
            java.io.PrintWriter r5 = r1.out
            r5.println(r3)
            java.io.PrintWriter r5 = r1.out
            r5.println(r8)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "    HANDLE process = GetCurrentProcess();"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "    HMODULE *modules = NULL;"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "    DWORD length = 0, needed = 0;"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "    BOOL success = EnumProcessModules(process, modules, length, &needed);"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "    while (success && needed > length) {"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "        modules = (HMODULE*)realloc(modules, length = needed);"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "        success = EnumProcessModules(process, modules, length, &needed);"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            r5.println(r3)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "    if (success && modules != NULL) {"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "        length = needed / sizeof(HMODULE);"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "        for (DWORD i = 0; i < length; i++) {"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "            address = (void*)GetProcAddress(modules[i], name);"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "            if (address != NULL) {"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "                break;"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            r5.println(r0)
            java.io.PrintWriter r5 = r1.out
            r5.println(r2)
            java.io.PrintWriter r5 = r1.out
            r5.println(r3)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "    free(modules);"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            r5.println(r4)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "    return address;"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            r5.println(r13)
            java.io.PrintWriter r5 = r1.out
            r5.println()
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "static inline JavaVM* JavaCPP_getJavaVM() {"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "    return JavaCPP_vm;"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            r5.println(r13)
            java.io.PrintWriter r5 = r1.out
            r5.println()
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "static inline jobject JavaCPP_newGlobalRef(JNIEnv *env, jclass cls, jobject obj) {"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "    return env->NewGlobalRef(obj);"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            r5.println(r13)
            java.io.PrintWriter r5 = r1.out
            r5.println()
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "static inline jobject JavaCPP_accessGlobalRef(JNIEnv *env, jclass cls, jobject globalRef) {"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "    return globalRef;"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            r5.println(r13)
            java.io.PrintWriter r5 = r1.out
            r5.println()
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "static inline void JavaCPP_deleteGlobalRef(JNIEnv *env, jclass cls, jobject globalRef) {"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "    env->DeleteGlobalRef(globalRef);"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            r5.println(r13)
            java.io.PrintWriter r5 = r1.out
            r5.println()
        L1078:
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "static JavaCPP_noinline jclass JavaCPP_getClass(JNIEnv* env, int i) {"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "    if (JavaCPP_classes[i] == NULL && env->PushLocalFrame(1) == 0) {"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "        jclass cls = env->FindClass(JavaCPP_classNames[i]);"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "        if (cls == NULL || env->ExceptionCheck()) {"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "            JavaCPP_log(\"Error loading class %s.\", JavaCPP_classNames[i]);"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "            return NULL;"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            r5.println(r2)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "        JavaCPP_classes[i] = (jclass)env->NewWeakGlobalRef(cls);"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "        if (JavaCPP_classes[i] == NULL || env->ExceptionCheck()) {"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "            JavaCPP_log(\"Error creating global reference of class %s.\", JavaCPP_classNames[i]);"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "            return NULL;"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            r5.println(r2)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "        env->PopLocalFrame(NULL);"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            r5.println(r3)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "    return JavaCPP_classes[i];"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            r5.println(r13)
            java.io.PrintWriter r5 = r1.out
            r5.println()
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "static JavaCPP_noinline jfieldID JavaCPP_getFieldID(JNIEnv* env, int i, const char* name, const char* sig) {"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "    jclass cls = JavaCPP_getClass(env, i);"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "    if (cls == NULL) {"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r6 = "        return NULL;"
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            r5.println(r3)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r7 = "    jfieldID fid = env->GetFieldID(cls, name, sig);"
            r5.println(r7)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r7 = "    if (fid == NULL || env->ExceptionCheck()) {"
            r5.println(r7)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r7 = "        JavaCPP_log(\"Error getting field ID of %s/%s\", JavaCPP_classNames[i], name);"
            r5.println(r7)
            java.io.PrintWriter r5 = r1.out
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            r5.println(r3)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r7 = "    return fid;"
            r5.println(r7)
            java.io.PrintWriter r5 = r1.out
            r5.println(r13)
            java.io.PrintWriter r5 = r1.out
            r5.println()
            if (r43 == 0) goto L118e
            java.io.PrintWriter r5 = r1.out
            java.lang.String r7 = "static JavaCPP_noinline jfieldID JavaCPP_getFieldID(JNIEnv* env, const char* clsName, const char* name, const char* sig) {"
            r5.println(r7)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r7 = "    jclass cls = env->FindClass(clsName);"
            r5.println(r7)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r7 = "    if (cls == NULL || env->ExceptionCheck()) {"
            r5.println(r7)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r7 = "        JavaCPP_log(\"Error loading class %s.\", clsName);"
            r5.println(r7)
            java.io.PrintWriter r5 = r1.out
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            r5.println(r3)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r7 = "    jfieldID fid = env->GetFieldID(cls, name, sig);"
            r5.println(r7)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r7 = "    if (fid == NULL || env->ExceptionCheck()) {"
            r5.println(r7)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r7 = "        JavaCPP_log(\"Error getting field ID of %s/%s\", clsName, name);"
            r5.println(r7)
            java.io.PrintWriter r5 = r1.out
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            r5.println(r3)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r7 = "    return fid;"
            r5.println(r7)
            java.io.PrintWriter r5 = r1.out
            r5.println(r13)
            java.io.PrintWriter r5 = r1.out
            r5.println()
        L118e:
            java.io.PrintWriter r5 = r1.out
            java.lang.String r7 = "static JavaCPP_noinline jmethodID JavaCPP_getMethodID(JNIEnv* env, int i, const char* name, const char* sig) {"
            r5.println(r7)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r7 = "    jclass cls = JavaCPP_getClass(env, i);"
            r5.println(r7)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r7 = "    if (cls == NULL) {"
            r5.println(r7)
            java.io.PrintWriter r5 = r1.out
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            r5.println(r3)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r7 = "    jmethodID mid = env->GetMethodID(cls, name, sig);"
            r5.println(r7)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r7 = "    if (mid == NULL || env->ExceptionCheck()) {"
            r5.println(r7)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r7 = "        JavaCPP_log(\"Error getting method ID of %s/%s\", JavaCPP_classNames[i], name);"
            r5.println(r7)
            java.io.PrintWriter r5 = r1.out
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            r5.println(r3)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r7 = "    return mid;"
            r5.println(r7)
            java.io.PrintWriter r5 = r1.out
            r5.println(r13)
            java.io.PrintWriter r5 = r1.out
            r5.println()
            java.io.PrintWriter r5 = r1.out
            java.lang.String r7 = "static JavaCPP_noinline jmethodID JavaCPP_getStaticMethodID(JNIEnv* env, int i, const char* name, const char* sig) {"
            r5.println(r7)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r7 = "    jclass cls = JavaCPP_getClass(env, i);"
            r5.println(r7)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r7 = "    if (cls == NULL) {"
            r5.println(r7)
            java.io.PrintWriter r5 = r1.out
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            r5.println(r3)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r7 = "    jmethodID mid = env->GetStaticMethodID(cls, name, sig);"
            r5.println(r7)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r7 = "    if (mid == NULL || env->ExceptionCheck()) {"
            r5.println(r7)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r7 = "        JavaCPP_log(\"Error getting static method ID of %s/%s\", JavaCPP_classNames[i], name);"
            r5.println(r7)
            java.io.PrintWriter r5 = r1.out
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            r5.println(r3)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r7 = "    return mid;"
            r5.println(r7)
            java.io.PrintWriter r5 = r1.out
            r5.println(r13)
            java.io.PrintWriter r5 = r1.out
            r5.println()
            java.io.PrintWriter r5 = r1.out
            java.lang.String r7 = "static JavaCPP_noinline jobject JavaCPP_createPointer(JNIEnv* env, int i, jclass cls = NULL) {"
            r5.println(r7)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r7 = "    if (cls == NULL && (cls = JavaCPP_getClass(env, i)) == NULL) {"
            r5.println(r7)
            java.io.PrintWriter r5 = r1.out
            r5.println(r6)
            java.io.PrintWriter r5 = r1.out
            r5.println(r3)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r7 = "    if (JavaCPP_haveAllocObject) {"
            r5.println(r7)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r7 = "        return env->AllocObject(cls);"
            r5.println(r7)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r7 = "    } else {"
            r5.println(r7)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r7 = "        jmethodID mid = env->GetMethodID(cls, \"<init>\", \"(Lorg/bytedeco/javacpp/Pointer;)V\");"
            r5.println(r7)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r7 = "        if (mid == NULL || env->ExceptionCheck()) {"
            r5.println(r7)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r7 = "            JavaCPP_log(\"Error getting Pointer constructor of %s, while VM does not support AllocObject()\", JavaCPP_classNames[i]);"
            r5.println(r7)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r7 = "            return NULL;"
            r5.println(r7)
            java.io.PrintWriter r5 = r1.out
            r5.println(r2)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r7 = "        return env->NewObject(cls, mid, NULL);"
            r5.println(r7)
            java.io.PrintWriter r5 = r1.out
            r5.println(r3)
            java.io.PrintWriter r5 = r1.out
            r5.println(r13)
            java.io.PrintWriter r5 = r1.out
            r5.println()
            java.io.PrintWriter r5 = r1.out
            java.lang.String r7 = "static JavaCPP_noinline void JavaCPP_initPointer(JNIEnv* env, jobject obj, const void* ptr, jlong size, void* owner, void (*deallocator)(void*)) {"
            r5.println(r7)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r7 = "    if (owner != NULL && deallocator != NULL) {"
            r5.println(r7)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r7 = "        jvalue args[4];"
            r5.println(r7)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r7 = "        args[0].j = ptr_to_jlong(ptr);"
            r5.println(r7)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r7 = "        args[1].j = size;"
            r5.println(r7)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r7 = "        args[2].j = ptr_to_jlong(owner);"
            r5.println(r7)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r7 = "        args[3].j = ptr_to_jlong(deallocator);"
            r5.println(r7)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r7 = "        if (JavaCPP_haveNonvirtual) {"
            r5.println(r7)
            java.io.PrintWriter r5 = r1.out
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "            env->CallNonvirtualVoidMethodA(obj, JavaCPP_getClass(env, "
            r7.<init>(r8)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r8 = r1.jclasses
            java.lang.Class<org.bytedeco.javacpp.Pointer> r11 = org.bytedeco.javacpp.Pointer.class
            int r8 = r8.index(r11)
            java.lang.String r12 = "), JavaCPP_initMID, args);"
            J3.I.c(r7, r8, r12, r5)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r7 = "        } else {"
            r5.println(r7)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r7 = "            env->CallVoidMethodA(obj, JavaCPP_initMID, args);"
            r5.println(r7)
            java.io.PrintWriter r5 = r1.out
            r5.println(r2)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r7 = "    } else {"
            r5.println(r7)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r7 = "        env->SetLongField(obj, JavaCPP_addressFID, ptr_to_jlong(ptr));"
            r5.println(r7)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r7 = "        env->SetLongField(obj, JavaCPP_limitFID, (jlong)size);"
            r5.println(r7)
            java.io.PrintWriter r5 = r1.out
            java.lang.String r7 = "        env->SetLongField(obj, JavaCPP_capacityFID, (jlong)size);"
            r5.println(r7)
            java.io.PrintWriter r5 = r1.out
            r5.println(r3)
            java.io.PrintWriter r5 = r1.out
            r5.println(r13)
            java.io.PrintWriter r5 = r1.out
            r5.println()
            java.lang.Class<java.lang.String> r5 = java.lang.String.class
            if (r40 != 0) goto L1329
            if (r42 == 0) goto L1323
            goto L1329
        L1323:
            r38 = r0
            r26 = r11
            goto L1438
        L1329:
            java.io.PrintWriter r7 = r1.out
            java.lang.String r8 = "#include <string>"
            r7.println(r8)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r8 = "static JavaCPP_noinline jstring JavaCPP_createStringFromBytes(JNIEnv* env, const char* ptr, size_t length) {"
            r7.println(r8)
            java.io.PrintWriter r7 = r1.out
            r8 = r26
            r7.println(r8)
            java.io.PrintWriter r7 = r1.out
            r7.println(r6)
            java.io.PrintWriter r7 = r1.out
            r7.println(r3)
            java.io.PrintWriter r7 = r1.out
            r7.println(r10)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r12 = "    return env->NewStringUTF(ptr);"
            r7.println(r12)
            java.io.PrintWriter r7 = r1.out
            r7.println(r9)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r12 = "    jbyteArray bytes = env->NewByteArray(length < INT_MAX ? length : INT_MAX);"
            r7.println(r12)
            java.io.PrintWriter r7 = r1.out
            java.lang.String r12 = "    env->SetByteArrayRegion(bytes, 0, length < INT_MAX ? length : INT_MAX, (signed char*)ptr);"
            r7.println(r12)
            java.io.PrintWriter r7 = r1.out
            r7.println(r15)
            java.io.PrintWriter r7 = r1.out
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r26 = r11
            java.lang.String r11 = "    jstring s = (jstring)env->NewObject(JavaCPP_getClass(env, "
            r12.<init>(r11)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r11 = r1.jclasses
            int r11 = r11.index(r5)
            r38 = r0
            java.lang.String r0 = "), JavaCPP_stringWithCharsetMID, bytes, JavaCPP_stringBytesCharset);"
            J3.I.c(r12, r11, r0, r7)
            java.io.PrintWriter r0 = r1.out
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r11 = "    jstring s = (jstring)env->NewObject(JavaCPP_getClass(env, "
            r7.<init>(r11)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r11 = r1.jclasses
            int r11 = r11.index(r5)
            java.lang.String r12 = "), JavaCPP_stringMID, bytes);"
            J3.I.c(r7, r11, r12, r0)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r7 = "#endif // STRING_BYTES_CHARSET"
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r7 = "    env->DeleteLocalRef(bytes);"
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r7 = "    return s;"
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r7 = "#endif // MODIFIED_UTF8_STRING"
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out
            r0.println(r13)
            java.io.PrintWriter r0 = r1.out
            r0.println()
            java.io.PrintWriter r0 = r1.out
            java.lang.String r7 = "static JavaCPP_noinline jstring JavaCPP_createStringFromBytes(JNIEnv* env, const char* ptr) {"
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out
            r0.println(r8)
            java.io.PrintWriter r0 = r1.out
            r0.println(r6)
            java.io.PrintWriter r0 = r1.out
            r0.println(r3)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r7 = "    return JavaCPP_createStringFromBytes(env, ptr, std::char_traits<char>::length(ptr));"
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out
            r0.println(r13)
            java.io.PrintWriter r0 = r1.out
            r0.println()
            java.io.PrintWriter r0 = r1.out
            java.lang.String r7 = "static JavaCPP_noinline jstring JavaCPP_createStringFromUTF16(JNIEnv* env, const char16_t* ptr, size_t length) {"
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out
            r0.println(r8)
            java.io.PrintWriter r0 = r1.out
            r0.println(r6)
            java.io.PrintWriter r0 = r1.out
            r0.println(r3)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r7 = "    return env->NewString(reinterpret_cast<const jchar*>(ptr), length);"
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out
            r0.println(r13)
            java.io.PrintWriter r0 = r1.out
            r0.println()
            java.io.PrintWriter r0 = r1.out
            java.lang.String r7 = "static JavaCPP_noinline jstring JavaCPP_createStringFromUTF16(JNIEnv* env, const char16_t* ptr) {"
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out
            r0.println(r8)
            java.io.PrintWriter r0 = r1.out
            r0.println(r6)
            java.io.PrintWriter r0 = r1.out
            r0.println(r3)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r7 = "    return JavaCPP_createStringFromUTF16(env, ptr, std::char_traits<char16_t>::length(ptr));"
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out
            r0.println(r13)
            java.io.PrintWriter r0 = r1.out
            r0.println()
        L1438:
            if (r42 == 0) goto L157d
            java.io.PrintWriter r0 = r1.out
            java.lang.String r7 = "static JavaCPP_noinline const char* JavaCPP_getStringBytes(JNIEnv* env, jstring str) {"
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r7 = "    if (str == NULL) {"
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out
            r0.println(r6)
            java.io.PrintWriter r0 = r1.out
            r0.println(r3)
            java.io.PrintWriter r0 = r1.out
            r0.println(r10)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r7 = "    return env->GetStringUTFChars(str, NULL);"
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            r0.println(r15)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r7 = "    jbyteArray bytes = (jbyteArray)env->CallObjectMethod(str, JavaCPP_getBytesWithCharsetMID, JavaCPP_stringBytesCharset);"
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r7 = "    jbyteArray bytes = (jbyteArray)env->CallObjectMethod(str, JavaCPP_getBytesMID);"
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r7 = "#endif // STRING_BYTES_CHARSET"
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r7 = "    if (bytes == NULL || env->ExceptionCheck()) {"
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r7 = "        JavaCPP_log(\"Error getting bytes from string.\");"
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out
            r0.println(r6)
            java.io.PrintWriter r0 = r1.out
            r0.println(r3)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r7 = "    jsize length = env->GetArrayLength(bytes);"
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r7 = "    signed char* ptr = new (std::nothrow) signed char[length + 1];"
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r7 = "    if (ptr != NULL) {"
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r7 = "        env->GetByteArrayRegion(bytes, 0, length, ptr);"
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r7 = "        ptr[length] = 0;"
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out
            r0.println(r3)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r7 = "    return (const char*)ptr;"
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r7 = "#endif // MODIFIED_UTF8_STRING"
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out
            r0.println(r13)
            java.io.PrintWriter r0 = r1.out
            r0.println()
            java.io.PrintWriter r0 = r1.out
            java.lang.String r7 = "static JavaCPP_noinline void JavaCPP_releaseStringBytes(JNIEnv* env, jstring str, const char* ptr) {"
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out
            r0.println(r10)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r7 = "    if (str != NULL && ptr != NULL) {"
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r7 = "        env->ReleaseStringUTFChars(str, ptr);"
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out
            r0.println(r3)
            java.io.PrintWriter r0 = r1.out
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r7 = "    delete[] ptr;"
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out
            r0.println(r4)
            java.io.PrintWriter r0 = r1.out
            r0.println(r13)
            java.io.PrintWriter r0 = r1.out
            r0.println()
            java.io.PrintWriter r0 = r1.out
            java.lang.String r7 = "static JavaCPP_noinline const char16_t* JavaCPP_getStringUTF16(JNIEnv* env, jstring str) {"
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r7 = "    if (str == NULL) {"
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out
            r0.println(r6)
            java.io.PrintWriter r0 = r1.out
            r0.println(r3)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r7 = "    const jsize length = env->GetStringLength(str);"
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r7 = "    char16_t* ptr = new (std::nothrow) char16_t[length + 1];"
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r7 = "    if (ptr != NULL) {"
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r7 = "        env->GetStringRegion(str, 0, length, reinterpret_cast<jchar*>(ptr));"
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r7 = "        ptr[length] = 0;"
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out
            r0.println(r3)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r7 = "    return ptr;"
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out
            r0.println(r13)
            java.io.PrintWriter r0 = r1.out
            r0.println()
            java.io.PrintWriter r0 = r1.out
            java.lang.String r7 = "static JavaCPP_noinline void JavaCPP_releaseStringUTF16(JNIEnv*, const char16_t* ptr) {"
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r7 = "    delete[] ptr;"
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out
            r0.println(r13)
            java.io.PrintWriter r0 = r1.out
            r0.println()
        L157d:
            java.io.PrintWriter r0 = r1.out
            java.lang.String r7 = "class JavaCPP_hidden JavaCPP_exception : public std::exception {"
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r7 = "public:"
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r8 = "    JavaCPP_exception(const char* str) throw() {"
            r0.println(r8)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r8 = "        if (str == NULL) {"
            r0.println(r8)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r8 = "            strcpy(msg, \"Unknown exception.\");"
            r0.println(r8)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r8 = "        } else {"
            r0.println(r8)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r8 = "            strncpy(msg, str, sizeof(msg));"
            r0.println(r8)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r8 = "            msg[sizeof(msg) - 1] = 0;"
            r0.println(r8)
            java.io.PrintWriter r0 = r1.out
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            r0.println(r3)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r8 = "    virtual const char* what() const throw() { return msg; }"
            r0.println(r8)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r8 = "    char msg[1024];"
            r0.println(r8)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r8 = "};"
            r0.println(r8)
            java.io.PrintWriter r0 = r1.out
            r0.println()
            if (r40 == 0) goto L1667
            java.io.PrintWriter r0 = r1.out
            java.lang.String r10 = "#ifndef GENERIC_EXCEPTION_CLASS"
            r0.println(r10)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r10 = "#define GENERIC_EXCEPTION_CLASS std::exception"
            r0.println(r10)
            java.io.PrintWriter r0 = r1.out
            r0.println(r4)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r10 = "#ifndef GENERIC_EXCEPTION_TOSTRING"
            r0.println(r10)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r10 = "#define GENERIC_EXCEPTION_TOSTRING what()"
            r0.println(r10)
            java.io.PrintWriter r0 = r1.out
            r0.println(r4)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r10 = "static JavaCPP_noinline jthrowable JavaCPP_handleException(JNIEnv* env, int i) {"
            r0.println(r10)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r10 = "    jstring str = NULL;"
            r0.println(r10)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r10 = "    try {"
            r0.println(r10)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r10 = "        throw;"
            r0.println(r10)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r10 = "    } catch (GENERIC_EXCEPTION_CLASS& e) {"
            r0.println(r10)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r10 = "        str = JavaCPP_createStringFromBytes(env, e.GENERIC_EXCEPTION_TOSTRING);"
            r0.println(r10)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r10 = "    } catch (...) {"
            r0.println(r10)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r10 = "        str = JavaCPP_createStringFromBytes(env, \"Unknown exception.\");"
            r0.println(r10)
            java.io.PrintWriter r0 = r1.out
            r0.println(r3)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r10 = "    jmethodID mid = JavaCPP_getMethodID(env, i, \"<init>\", \"(Ljava/lang/String;)V\");"
            r0.println(r10)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r10 = "    if (mid == NULL) {"
            r0.println(r10)
            java.io.PrintWriter r0 = r1.out
            r0.println(r6)
            java.io.PrintWriter r0 = r1.out
            r0.println(r3)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r6 = "    return (jthrowable)env->NewObject(JavaCPP_getClass(env, i), mid, str);"
            r0.println(r6)
            java.io.PrintWriter r0 = r1.out
            r0.println(r13)
            java.io.PrintWriter r0 = r1.out
            r0.println()
        L1667:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.ClassNotFoundException -> L2fd7
            r0.<init>()     // Catch: java.lang.ClassNotFoundException -> L2fd7
            java.lang.String r6 = r26.getName()     // Catch: java.lang.ClassNotFoundException -> L2fd7
            r0.append(r6)     // Catch: java.lang.ClassNotFoundException -> L2fd7
            java.lang.String r6 = "$Deallocator"
            r0.append(r6)     // Catch: java.lang.ClassNotFoundException -> L2fd7
            java.lang.String r0 = r0.toString()     // Catch: java.lang.ClassNotFoundException -> L2fd7
            java.lang.ClassLoader r6 = r26.getClassLoader()     // Catch: java.lang.ClassNotFoundException -> L2fd7
            r10 = 0
            java.lang.Class r0 = java.lang.Class.forName(r0, r10, r6)     // Catch: java.lang.ClassNotFoundException -> L2fd7
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.ClassNotFoundException -> L2fd7
            r6.<init>()     // Catch: java.lang.ClassNotFoundException -> L2fd7
            java.lang.String r10 = r26.getName()     // Catch: java.lang.ClassNotFoundException -> L2fd7
            r6.append(r10)     // Catch: java.lang.ClassNotFoundException -> L2fd7
            java.lang.String r10 = "$NativeDeallocator"
            r6.append(r10)     // Catch: java.lang.ClassNotFoundException -> L2fd7
            java.lang.String r6 = r6.toString()     // Catch: java.lang.ClassNotFoundException -> L2fd7
            java.lang.ClassLoader r10 = r26.getClassLoader()     // Catch: java.lang.ClassNotFoundException -> L2fd7
            r11 = 0
            java.lang.Class r6 = java.lang.Class.forName(r6, r11, r10)     // Catch: java.lang.ClassNotFoundException -> L2fd7
            if (r41 == 0) goto L1ee8
            java.io.PrintWriter r10 = r1.out
            java.lang.String r11 = "static JavaCPP_noinline void* JavaCPP_getPointerOwner(JNIEnv* env, jobject obj) {"
            r10.println(r11)
            java.io.PrintWriter r10 = r1.out
            java.lang.String r11 = "    if (obj != NULL) {"
            r10.println(r11)
            java.io.PrintWriter r10 = r1.out
            java.lang.String r11 = "        jobject deallocator = env->GetObjectField(obj, JavaCPP_deallocatorFID);"
            r10.println(r11)
            java.io.PrintWriter r10 = r1.out
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "        if (deallocator != NULL && env->IsInstanceOf(deallocator, JavaCPP_getClass(env, "
            r11.<init>(r12)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r12 = r1.jclasses
            int r12 = r12.index(r6)
            r40 = r0
            java.lang.String r0 = "))) {"
            J3.I.c(r11, r12, r0, r10)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r10 = "            return jlong_to_ptr(env->GetLongField(deallocator, JavaCPP_ownerAddressFID));"
            r0.println(r10)
            java.io.PrintWriter r0 = r1.out
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            r0.println(r3)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r10 = "    return NULL;"
            r0.println(r10)
            java.io.PrintWriter r0 = r1.out
            r0.println(r13)
            java.io.PrintWriter r0 = r1.out
            r0.println()
            java.io.PrintWriter r0 = r1.out
            java.lang.String r10 = "#include <vector>"
            r0.println(r10)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r10 = "template<typename P, typename T = P, typename A = std::allocator<T> > class JavaCPP_hidden VectorAdapter {"
            r0.println(r10)
            java.io.PrintWriter r0 = r1.out
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r10 = "    VectorAdapter(const P* ptr, typename std::vector<T,A>::size_type size, void* owner) : ptr((P*)ptr), size(size), owner(owner),"
            r0.println(r10)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r10 = "        vec2(ptr ? std::vector<T,A>((P*)ptr, (P*)ptr + size) : std::vector<T,A>()), vec(vec2) { }"
            r0.println(r10)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r10 = "    VectorAdapter(const std::vector<T,A>& vec) : ptr(0), size(0), owner(0), vec2(vec), vec(vec2) { }"
            r0.println(r10)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r10 = "    VectorAdapter(      std::vector<T,A>& vec) : ptr(0), size(0), owner(0), vec(vec) { }"
            r0.println(r10)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r10 = "    VectorAdapter(const std::vector<T,A>* vec) : ptr(0), size(0), owner(0), vec(*(std::vector<T,A>*)vec) { }"
            r0.println(r10)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r10 = "    void assign(P* ptr, typename std::vector<T,A>::size_type size, void* owner) {"
            r0.println(r10)
            java.io.PrintWriter r0 = r1.out
            r10 = r27
            r0.println(r10)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r11 = "        this->size = size;"
            r0.println(r11)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r12 = "        this->owner = owner;"
            r0.println(r12)
            java.io.PrintWriter r0 = r1.out
            r27 = r15
            java.lang.String r15 = "        vec.assign(ptr, ptr + size);"
            r0.println(r15)
            java.io.PrintWriter r0 = r1.out
            r0.println(r3)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r15 = "    static void deallocate(void* owner) { operator delete(owner); }"
            r0.println(r15)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r15 = "    operator P*() {"
            r0.println(r15)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r15 = "        if (vec.size() > size) {"
            r0.println(r15)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r15 = "            ptr = (P*)(operator new(sizeof(P) * vec.size(), std::nothrow_t()));"
            r0.println(r15)
            java.io.PrintWriter r0 = r1.out
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r15 = "        if (ptr) {"
            r0.println(r15)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r15 = "            std::uninitialized_copy(vec.begin(), vec.end(), ptr);"
            r0.println(r15)
            java.io.PrintWriter r0 = r1.out
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r15 = "        size = vec.size();"
            r0.println(r15)
            java.io.PrintWriter r0 = r1.out
            r15 = r25
            r0.println(r15)
            java.io.PrintWriter r0 = r1.out
            r25 = r5
            r5 = r23
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            r0.println(r3)
            java.io.PrintWriter r0 = r1.out
            r42 = r6
            java.lang.String r6 = "    operator const P*()        { size = vec.size(); return &vec[0]; }"
            r0.println(r6)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r6 = "    operator std::vector<T,A>&() { return vec; }"
            r0.println(r6)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r6 = "    operator std::vector<T,A>*() { return ptr ? &vec : 0; }"
            r0.println(r6)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r6 = "    P* ptr;"
            r0.println(r6)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r6 = "    typename std::vector<T,A>::size_type size;"
            r0.println(r6)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r6 = "    void* owner;"
            r0.println(r6)
            java.io.PrintWriter r0 = r1.out
            r23 = r9
            java.lang.String r9 = "    std::vector<T,A> vec2;"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "    std::vector<T,A>& vec;"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            r0.println(r8)
            java.io.PrintWriter r0 = r1.out
            r0.println()
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "#include <string>"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "template<typename T = char> class JavaCPP_hidden StringAdapter {"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "    StringAdapter(const          char* ptr, typename std::basic_string<T>::size_type size, void* owner) : ptr((T*)ptr), size(size), owner(owner),"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "        str2(ptr ? (T*)ptr : \"\", ptr ? (size > 0 ? size : strlen((char*)ptr)) : 0), str(str2) { }"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "    StringAdapter(const signed   char* ptr, typename std::basic_string<T>::size_type size, void* owner) : ptr((T*)ptr), size(size), owner(owner),"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "        str2(ptr ? (T*)ptr : \"\", ptr ? (size > 0 ? size : strlen((char*)ptr)) : 0), str(str2) { }"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "    StringAdapter(const unsigned char* ptr, typename std::basic_string<T>::size_type size, void* owner) : ptr((T*)ptr), size(size), owner(owner),"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "        str2(ptr ? (T*)ptr : \"\", ptr ? (size > 0 ? size : strlen((char*)ptr)) : 0), str(str2) { }"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "    StringAdapter(const       wchar_t* ptr, typename std::basic_string<T>::size_type size, void* owner) : ptr((T*)ptr), size(size), owner(owner),"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "        str2(ptr ? (T*)ptr : L\"\", ptr ? (size > 0 ? size : wcslen((wchar_t*)ptr)) : 0), str(str2) { }"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "    StringAdapter(const char16_t* ptr, typename std::basic_string<T>::size_type size, void* owner) : ptr((T*)ptr), size(size), owner(owner),"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "        str2(ptr ? (T*)ptr : L\"\", ptr ? (size > 0 ? size : wcslen((wchar_t*)ptr)) : 0), str(str2) { }"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "    StringAdapter(const   signed   int* ptr, typename std::basic_string<T>::size_type size, void* owner) : ptr((T*)ptr), size(size), owner(owner),"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "        str2(ptr ? (T*)ptr : L\"\", ptr ? (size > 0 ? size : wcslen((wchar_t*)ptr)) : 0), str(str2) { }"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "    StringAdapter(const std::basic_string<T>& str) : ptr(0), size(0), owner(0), str2(str), str(str2) { }"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "    StringAdapter(      std::basic_string<T>& str) : ptr(0), size(0), owner(0), str(str) { }"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "    StringAdapter(const std::basic_string<T>* str) : ptr(0), size(0), owner(0), str(*(std::basic_string<T>*)str) { }"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "    void assign(char* ptr, typename std::basic_string<T>::size_type size, void* owner) {"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            r0.println(r10)
            java.io.PrintWriter r0 = r1.out
            r0.println(r11)
            java.io.PrintWriter r0 = r1.out
            r0.println(r12)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "        str.assign(ptr ? ptr : \"\", ptr ? (size > 0 ? size : strlen((char*)ptr)) : 0);"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            r0.println(r3)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "    void assign(const          char* ptr, typename std::basic_string<T>::size_type size, void* owner) { assign((char*)ptr, size, owner); }"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "    void assign(const signed   char* ptr, typename std::basic_string<T>::size_type size, void* owner) { assign((char*)ptr, size, owner); }"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "    void assign(const unsigned char* ptr, typename std::basic_string<T>::size_type size, void* owner) { assign((char*)ptr, size, owner); }"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "    void assign(wchar_t* ptr, typename std::basic_string<T>::size_type size, void* owner) {"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            r0.println(r10)
            java.io.PrintWriter r0 = r1.out
            r0.println(r11)
            java.io.PrintWriter r0 = r1.out
            r0.println(r12)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "        str.assign(ptr ? ptr : L\"\", ptr ? (size > 0 ? size : wcslen((wchar_t*)ptr)) : 0);"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            r0.println(r3)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "    void assign(const        wchar_t* ptr, typename std::basic_string<T>::size_type size, void* owner) { assign((wchar_t*)ptr, size, owner); }"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "    void assign(const char16_t* ptr, typename std::basic_string<T>::size_type size, void* owner) { assign((wchar_t*)ptr, size, owner); }"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "    void assign(const   signed   int* ptr, typename std::basic_string<T>::size_type size, void* owner) { assign((wchar_t*)ptr, size, owner); }"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "    static void deallocate(void* owner) { delete[] (T*)owner; }"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "    operator char*() {"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "        const char* data = str.data();"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "        if (str.size() > size) {"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "            ptr = new (std::nothrow) char[str.size()+1];"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "            if (ptr) memset(ptr, 0, str.size()+1);"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "        if (ptr && memcmp(ptr, data, str.size()) != 0) {"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "            memcpy(ptr, data, str.size());"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "            if (size > str.size()) ptr[str.size()] = 0;"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            r9 = r24
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            r0.println(r15)
            java.io.PrintWriter r0 = r1.out
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            r0.println(r3)
            java.io.PrintWriter r0 = r1.out
            r24 = r14
            java.lang.String r14 = "    operator       signed   char*() { return (signed   char*)(operator char*)(); }"
            r0.println(r14)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r14 = "    operator       unsigned char*() { return (unsigned char*)(operator char*)(); }"
            r0.println(r14)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r14 = "    operator const          char*() { size = str.size(); return                 str.c_str(); }"
            r0.println(r14)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r14 = "    operator const signed   char*() { size = str.size(); return (signed   char*)str.c_str(); }"
            r0.println(r14)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r14 = "    operator const unsigned char*() { size = str.size(); return (unsigned char*)str.c_str(); }"
            r0.println(r14)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r14 = "    operator wchar_t*() {"
            r0.println(r14)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r14 = "        const wchar_t* data = str.data();"
            r0.println(r14)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r14 = "        if (str.size() > size) {"
            r0.println(r14)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r14 = "            ptr = new (std::nothrow) wchar_t[str.size()+1];"
            r0.println(r14)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r14 = "            if (ptr) memset(ptr, 0, sizeof(wchar_t) * (str.size()+1));"
            r0.println(r14)
            java.io.PrintWriter r0 = r1.out
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r14 = "        if (ptr && memcmp(ptr, data, sizeof(wchar_t) * str.size()) != 0) {"
            r0.println(r14)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r14 = "            memcpy(ptr, data, sizeof(wchar_t) * str.size());"
            r0.println(r14)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r14 = "            if (size > str.size()) ptr[str.size()] = 0;"
            r0.println(r14)
            java.io.PrintWriter r0 = r1.out
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            r0.println(r15)
            java.io.PrintWriter r0 = r1.out
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            r0.println(r3)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r14 = "    operator         char16_t*() { return (char16_t*)(operator wchar_t*)(); }"
            r0.println(r14)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r14 = "    operator       signed int*() { return (signed int*)(operator wchar_t*)(); }"
            r0.println(r14)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r14 = "    operator const    wchar_t*() { size = str.size(); return              str.c_str(); }"
            r0.println(r14)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r14 = "    operator const   char16_t*() { size = str.size(); return   (char16_t*)str.c_str(); }"
            r0.println(r14)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r14 = "    operator const signed int*() { size = str.size(); return (signed int*)str.c_str(); }"
            r0.println(r14)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r14 = "    operator std::basic_string<T>&() { return str; }"
            r0.println(r14)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r14 = "    operator std::basic_string<T>*() { return ptr ? &str : 0; }"
            r0.println(r14)
            java.io.PrintWriter r0 = r1.out
            r14 = r22
            r0.println(r14)
            java.io.PrintWriter r0 = r1.out
            r22 = r13
            java.lang.String r13 = "    typename std::basic_string<T>::size_type size;"
            r0.println(r13)
            java.io.PrintWriter r0 = r1.out
            r0.println(r6)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r13 = "    std::basic_string<T> str2;"
            r0.println(r13)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r13 = "    std::basic_string<T>& str;"
            r0.println(r13)
            java.io.PrintWriter r0 = r1.out
            r0.println(r8)
            java.io.PrintWriter r0 = r1.out
            r0.println()
            java.io.PrintWriter r0 = r1.out
            java.lang.String r13 = "template<typename P, typename T = P> class JavaCPP_hidden BasicStringAdapter {"
            r0.println(r13)
            java.io.PrintWriter r0 = r1.out
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r13 = "    BasicStringAdapter(const P* ptr, typename std::basic_string<T>::size_type size, void* owner) : str(str2) { assign(const_cast<P*>(ptr), size, owner); }"
            r0.println(r13)
            java.io.PrintWriter r0 = r1.out
            r0.println()
            java.io.PrintWriter r0 = r1.out
            java.lang.String r13 = "    BasicStringAdapter(const std::basic_string<T>& str) : size(0), owner(NULL), ptr(NULL), str2(str), str(str2) { }"
            r0.println(r13)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r13 = "    BasicStringAdapter(      std::basic_string<T>& str) : size(0), owner(NULL), ptr(NULL), str(str) { }"
            r0.println(r13)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r13 = "    BasicStringAdapter(const std::basic_string<T>* str) : size(0), owner(NULL), ptr(NULL), str(*const_cast<std::basic_string<T>*>(str)) { }"
            r0.println(r13)
            java.io.PrintWriter r0 = r1.out
            r0.println()
            java.io.PrintWriter r0 = r1.out
            java.lang.String r13 = "    static void deallocate(void* owner) { delete[] static_cast<T*>(owner); }"
            r0.println(r13)
            java.io.PrintWriter r0 = r1.out
            r0.println()
            java.io.PrintWriter r0 = r1.out
            java.lang.String r13 = "    operator P*() {"
            r0.println(r13)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r13 = "        const T* data = str.data();"
            r0.println(r13)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r13 = "        if (str.size() > size) {"
            r0.println(r13)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r13 = "            ptr = new (std::nothrow) T[str.size() + 1]();"
            r0.println(r13)
            java.io.PrintWriter r0 = r1.out
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r13 = "        if (ptr && memcmp(ptr, data, sizeof(T) * str.size()) != 0) {"
            r0.println(r13)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r13 = "            memcpy(ptr, data, sizeof(T) * str.size());"
            r0.println(r13)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r13 = "            if (size > str.size()) ptr[str.size()] = 0;"
            r0.println(r13)
            java.io.PrintWriter r0 = r1.out
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            r0.println(r15)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r13 = "        return reinterpret_cast<P*>(ptr);"
            r0.println(r13)
            java.io.PrintWriter r0 = r1.out
            r0.println(r3)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r13 = "    operator const P*() {"
            r0.println(r13)
            java.io.PrintWriter r0 = r1.out
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "        return reinterpret_cast<const P*>(str.c_str());"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            r0.println(r3)
            java.io.PrintWriter r0 = r1.out
            r0.println()
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "    operator std::basic_string<T>&() { return str; }"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "    operator std::basic_string<T>*() { return ptr ? &str : NULL; }"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            r0.println()
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "    void assign(P* ptr, typename std::basic_string<T>::size_type size, void* owner) {"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "        this->ptr = reinterpret_cast<T*>(ptr);"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            r0.println(r11)
            java.io.PrintWriter r0 = r1.out
            r0.println(r12)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "        if (this->ptr) {"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "            str.assign(this->ptr, size > 0 ? size : std::char_traits<T>::length(this->ptr));"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "        } else {"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "            str.clear();"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            r0.println(r3)
            java.io.PrintWriter r0 = r1.out
            r0.println()
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "    typename std::basic_string<T>::size_type size;"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            r0.println(r6)
            java.io.PrintWriter r0 = r1.out
            r0.println()
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "private:"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            r0.println(r14)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "    std::basic_string<T> str2;"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "    std::basic_string<T>& str;"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            r0.println(r8)
            java.io.PrintWriter r0 = r1.out
            r0.println()
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "#if __cplusplus >= 201103L || _MSC_VER >= 1900"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "#include <utility>"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "#ifndef SHARED_PTR_NAMESPACE"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "#define SHARED_PTR_NAMESPACE std"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            r0.println(r4)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "#ifndef UNIQUE_PTR_NAMESPACE"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "#define UNIQUE_PTR_NAMESPACE std"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            r0.println(r4)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "#ifndef MOVE_NAMESPACE"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "#define MOVE_NAMESPACE std"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            r0.println(r4)
            java.io.PrintWriter r0 = r1.out
            r0.println(r4)
            java.io.PrintWriter r0 = r1.out
            r0.println()
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "#if __cplusplus >= 201703L"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "#include <optional>"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "#ifndef OPTIONAL_NAMESPACE"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "#define OPTIONAL_NAMESPACE std"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            r0.println(r4)
            java.io.PrintWriter r0 = r1.out
            r0.println(r4)
            java.io.PrintWriter r0 = r1.out
            r0.println()
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "#ifdef SHARED_PTR_NAMESPACE"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "template<class T> class SharedPtrAdapter {"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "    typedef SHARED_PTR_NAMESPACE::shared_ptr<T> S;"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "    SharedPtrAdapter(const T* ptr, size_t size, void* owner) : ptr((T*)ptr), size(size), owner(owner),"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "            sharedPtr2(owner != NULL && owner != ptr ? *(S*)owner : S((T*)ptr)), sharedPtr(sharedPtr2) { }"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "    SharedPtrAdapter(const S& sharedPtr) : ptr(0), size(0), owner(0), sharedPtr2(sharedPtr), sharedPtr(sharedPtr2) { }"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "    SharedPtrAdapter(      S& sharedPtr) : ptr(0), size(0), owner(0), sharedPtr(sharedPtr) { }"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "    SharedPtrAdapter(const S* sharedPtr) : ptr(0), size(0), owner(0), sharedPtr(*(S*)sharedPtr) { }"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            r9 = r21
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            r0.println(r10)
            java.io.PrintWriter r0 = r1.out
            r0.println(r11)
            java.io.PrintWriter r0 = r1.out
            r0.println(r12)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r13 = "        this->sharedPtr = owner != NULL && owner != ptr ? *(S*)owner : S((T*)ptr);"
            r0.println(r13)
            java.io.PrintWriter r0 = r1.out
            r0.println(r3)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r13 = "    static void deallocate(void* owner) { delete (S*)owner; }"
            r0.println(r13)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r13 = "    operator typename SHARED_PTR_NAMESPACE::remove_const<T>::type*() {"
            r0.println(r13)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r13 = "        ptr = sharedPtr.get();"
            r0.println(r13)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r13 = "        if (owner == NULL || owner == ptr) {"
            r0.println(r13)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r13 = "            owner = new S(sharedPtr);"
            r0.println(r13)
            java.io.PrintWriter r0 = r1.out
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r13 = "        return (typename SHARED_PTR_NAMESPACE::remove_const<T>::type*)ptr;"
            r0.println(r13)
            java.io.PrintWriter r0 = r1.out
            r0.println(r3)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r13 = "    operator S&() { return sharedPtr; }"
            r0.println(r13)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r13 = "    operator S*() { return &sharedPtr; }"
            r0.println(r13)
            java.io.PrintWriter r0 = r1.out
            r0.println(r14)
            java.io.PrintWriter r0 = r1.out
            r13 = r20
            r0.println(r13)
            java.io.PrintWriter r0 = r1.out
            r0.println(r6)
            java.io.PrintWriter r0 = r1.out
            r20 = r5
            java.lang.String r5 = "    S sharedPtr2;"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "    S& sharedPtr;"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            r0.println(r8)
            java.io.PrintWriter r0 = r1.out
            r0.println(r4)
            java.io.PrintWriter r0 = r1.out
            r0.println()
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "#ifdef UNIQUE_PTR_NAMESPACE"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "template<class T, class D = UNIQUE_PTR_NAMESPACE::default_delete<T> > class UniquePtrAdapter {"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "    typedef UNIQUE_PTR_NAMESPACE::unique_ptr<T,D> U;"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "    UniquePtrAdapter(const T* ptr, size_t size, void* owner) : ptr((T*)ptr), size(size), owner(owner),"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "            uniquePtr2(owner != NULL && owner != ptr ? U() : U((T*)ptr)),"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "            uniquePtr(owner != NULL && owner != ptr ? *(U*)owner : uniquePtr2) { }"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "    UniquePtrAdapter(U&& uniquePtr) : ptr(0), size(0), owner(0), uniquePtr2(UNIQUE_PTR_NAMESPACE::move(uniquePtr)), uniquePtr(uniquePtr2) { }"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "    UniquePtrAdapter(const U& uniquePtr) : ptr(0), size(0), owner(0), uniquePtr2(U(NULL, D())), uniquePtr((U&)uniquePtr) { }"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "    UniquePtrAdapter(      U& uniquePtr) : ptr(0), size(0), owner(0), uniquePtr2(U(NULL, D())), uniquePtr(uniquePtr) { }"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "    UniquePtrAdapter(const U* uniquePtr) : ptr(0), size(0), owner(0), uniquePtr2(U(NULL, D())), uniquePtr(*(U*)uniquePtr) { }"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "        if (this->ptr == ptr && this->size == size && this->owner == owner) return;"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            r0.println(r10)
            java.io.PrintWriter r0 = r1.out
            r0.println(r11)
            java.io.PrintWriter r0 = r1.out
            r0.println(r12)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "        this->uniquePtr = owner != NULL && owner != ptr ? (U&&)*(U*)owner : U((T*)NULL);"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            r0.println(r3)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "    static void deallocate(void* owner) { delete (U*)owner; }"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "    operator typename UNIQUE_PTR_NAMESPACE::remove_const<T>::type*() {"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "        ptr = uniquePtr.get();"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "        if (ptr == uniquePtr2.get() && (owner == NULL || owner == ptr)) {"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "            // only move the pointer if we actually own it through uniquePtr2"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "            owner = new U(UNIQUE_PTR_NAMESPACE::move(uniquePtr));"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "        return (typename UNIQUE_PTR_NAMESPACE::remove_const<T>::type*)ptr;"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            r0.println(r3)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "    operator U&() const { return uniquePtr; }"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "    operator U&&() { owner = NULL; return UNIQUE_PTR_NAMESPACE::move(uniquePtr); }"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "    operator U*() { return &uniquePtr; }"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            r0.println(r14)
            java.io.PrintWriter r0 = r1.out
            r0.println(r13)
            java.io.PrintWriter r0 = r1.out
            r0.println(r6)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "    U uniquePtr2;"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "    U& uniquePtr;"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            r0.println(r8)
            java.io.PrintWriter r0 = r1.out
            r0.println(r4)
            java.io.PrintWriter r0 = r1.out
            r5 = r32
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "#ifdef MOVE_NAMESPACE"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "template<class T> class MoveAdapter {"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "    MoveAdapter(const T* ptr, size_t size, void* owner) : ptr(&movedPtr), size(size), owner(owner), movedPtr(MOVE_NAMESPACE::move(*(T*)ptr)) { }"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "    MoveAdapter(const T& ptr) : ptr(&movedPtr), size(0), owner(0), movedPtr(MOVE_NAMESPACE::move((T&)ptr)) { }"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "    MoveAdapter(T&& ptr) : ptr(&movedPtr), size(0), owner(0), movedPtr((T&&)ptr) { }"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "        this->ptr = &this->movedPtr;"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            r0.println(r11)
            java.io.PrintWriter r0 = r1.out
            r0.println(r12)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "        this->movedPtr = MOVE_NAMESPACE::move(*ptr);"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            r0.println(r3)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "    static void deallocate(void* owner) { delete (T*)owner; }"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "    operator T*() {"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "        ptr = new T(MOVE_NAMESPACE::move(movedPtr));"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            r0.println(r15)
            java.io.PrintWriter r0 = r1.out
            r5 = r20
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            r0.println(r3)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "    operator const T*() { return ptr; }"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "    operator T&&() { owner = NULL; return MOVE_NAMESPACE::move(movedPtr); }"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            r0.println(r14)
            java.io.PrintWriter r0 = r1.out
            r0.println(r13)
            java.io.PrintWriter r0 = r1.out
            r0.println(r6)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "    T movedPtr;"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            r0.println(r8)
            java.io.PrintWriter r0 = r1.out
            r0.println(r4)
            java.io.PrintWriter r0 = r1.out
            r0.println()
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "#ifdef OPTIONAL_NAMESPACE"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "template<class T> class OptionalAdapter {"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "    typedef OPTIONAL_NAMESPACE::optional<T> O;"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "    OptionalAdapter(const T* ptr, size_t size, void* owner) : ptr((T*)ptr), size(size), owner(owner),"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "            optional2(owner != NULL && owner != ptr ? *(O*)owner : (ptr ? O(*(T*)ptr) : O())), optional(optional2) { }"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "    OptionalAdapter(const O& optional) : ptr(0), size(0), owner(0), optional2(optional), optional(optional2) { }"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "    OptionalAdapter(      O& optional) : ptr(0), size(0), owner(0), optional(optional) { }"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "    OptionalAdapter(const O* optional) : ptr(0), size(0), owner(0), optional(*(O*)optional) { }"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            r0.println(r10)
            java.io.PrintWriter r0 = r1.out
            r0.println(r11)
            java.io.PrintWriter r0 = r1.out
            r0.println(r12)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "        this->optional = owner != NULL && owner != ptr ? *(O*)owner : (ptr ? O(*(T*)ptr) : O());"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            r0.println(r3)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "    static void deallocate(void* owner) { delete (O*)owner; }"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "    operator typename OPTIONAL_NAMESPACE::remove_const<T>::type*() {"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "        if (owner == NULL || owner == ptr) {"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "            owner = new O(optional);"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "        ptr = (*(O*)owner).has_value() ? (*(O*)owner).operator->() : NULL;"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "        return (typename OPTIONAL_NAMESPACE::remove_const<T>::type*)ptr;"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            r0.println(r3)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "    operator O&() { return optional; }"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "    operator O*() { return &optional; }"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            r0.println(r14)
            java.io.PrintWriter r0 = r1.out
            r0.println(r13)
            java.io.PrintWriter r0 = r1.out
            r0.println(r6)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "    O optional2;"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "    O& optional;"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            r0.println(r8)
            java.io.PrintWriter r0 = r1.out
            r0.println(r4)
            goto L1ef6
        L1ee8:
            r40 = r0
            r25 = r5
            r42 = r6
            r23 = r9
            r22 = r13
            r24 = r14
            r27 = r15
        L1ef6:
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r0 = r1.functions
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L1f0f
            java.util.Map<java.lang.Class, java.util.Set<java.lang.String>> r0 = r1.virtualFunctions
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L1f07
            goto L1f0f
        L1f07:
            r5 = r22
            r11 = r31
            r6 = r36
            goto L2143
        L1f0f:
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "#if !defined(NO_JNI_DETACH_THREAD) && (defined(__linux__) || defined(__APPLE__))"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "  static pthread_once_t JavaCPP_once = PTHREAD_ONCE_INIT;"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            r0.println(r4)
            java.io.PrintWriter r0 = r1.out
            r0.println()
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "static JavaCPP_noinline void JavaCPP_detach(bool detach) {"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "#if !defined(NO_JNI_DETACH_THREAD) && !defined(__linux__) && !defined(__APPLE__) && !defined(_WIN32)"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "    if (detach && JavaCPP_vm->DetachCurrentThread() != JNI_OK) {"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r5 = "        JavaCPP_log(\"Could not detach the JavaVM from the current thread.\");"
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            r0.println(r3)
            java.io.PrintWriter r0 = r1.out
            r0.println(r4)
            java.io.PrintWriter r0 = r1.out
            r5 = r22
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            r0.println()
            boolean r0 = r31.isEmpty()
            if (r0 != 0) goto L1f77
            java.io.PrintWriter r0 = r1.out
            r6 = r36
            r0.println(r6)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "JNIEXPORT jint JNICALL JNI_OnLoad"
            java.lang.String r10 = "(JavaVM* vm, void* reserved);"
            r11 = r31
            J3.H.a(r9, r11, r10, r0)
            java.io.PrintWriter r0 = r1.out
            r0.println(r5)
            goto L1f7b
        L1f77:
            r11 = r31
            r6 = r36
        L1f7b:
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "static JavaCPP_noinline bool JavaCPP_getEnv(JNIEnv** env) {"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "    bool attached = false;"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "    JavaVM *vm = JavaCPP_vm;"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "    if (vm == NULL) {"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out2
            if (r0 == 0) goto L1fb5
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "#if !defined(__ANDROID__) && !TARGET_OS_IPHONE"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "        int size = 1;"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "        if (JNI_GetCreatedJavaVMs(&vm, 1, &size) != JNI_OK || size == 0) {"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            r0.println(r4)
        L1fb5:
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "            JavaCPP_log(\"Could not get any created JavaVM.\");"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "            *env = NULL;"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "            return false;"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out2
            if (r0 == 0) goto L1fdf
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "#if !defined(__ANDROID__) && !TARGET_OS_IPHONE"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            r0.println(r4)
        L1fdf:
            java.io.PrintWriter r0 = r1.out
            r0.println(r3)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "#if !defined(NO_JNI_DETACH_THREAD) && defined(_WIN32)"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "    if ((*env = JavaCPP_thread_local.env) != NULL) {"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "        attached = true;"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "        goto done;"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            r0.println(r3)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "#elif !defined(NO_JNI_DETACH_THREAD) && (defined(__linux__) || defined(__APPLE__))"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "    pthread_once(&JavaCPP_once, JavaCPP_create_pthread_key);"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "    if ((*env = (JNIEnv *)pthread_getspecific(JavaCPP_current_env)) != NULL) {"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "        attached = true;"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "        goto done;"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            r0.println(r3)
            java.io.PrintWriter r0 = r1.out
            r0.println(r4)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "    if (vm->GetEnv((void**)env, JNI_VERSION_1_6) != JNI_OK) {"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "        struct {"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "            JNIEnv **env;"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "            operator JNIEnv**() { return env; } // Android JNI"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "            operator void**() { return (void**)env; } // standard JNI"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "        } env2 = { env };"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "        JavaVMAttachArgs args;"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "        args.version = JNI_VERSION_1_6;"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "        args.group = NULL;"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "        char name[64] = {0};"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "#ifdef _WIN32"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "        sprintf(name, \"JavaCPP Thread ID %lu\", GetCurrentThreadId());"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            r14 = r24
            r0.println(r14)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "        sprintf(name, \"JavaCPP Thread ID %u\", pthread_mach_thread_np(pthread_self()));"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "#elif defined(__linux__)"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "        sprintf(name, \"JavaCPP Thread ID %ld\", syscall(SYS_gettid));"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            r0.println(r4)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "        args.name = name;"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "        if (vm->AttachCurrentThreadAsDaemon(env2, &args) != JNI_OK) {"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "            JavaCPP_log(\"Could not attach the JavaVM to the current thread.\");"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "            *env = NULL;"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "            goto done;"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "#if !defined(NO_JNI_DETACH_THREAD) && defined(_WIN32)"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "        JavaCPP_thread_local.env = *env;"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "#elif !defined(NO_JNI_DETACH_THREAD) && (defined(__linux__) || defined(__APPLE__))"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "        pthread_setspecific(JavaCPP_current_env, *env);"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            r0.println(r4)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "        attached = true;"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            r0.println(r3)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "    if (JavaCPP_vm == NULL) {"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "        if (JNI_OnLoad"
            java.lang.String r10 = "(vm, NULL) < 0) {"
            J3.H.a(r9, r11, r10, r0)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "            JavaCPP_detach(attached);"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "            *env = NULL;"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "            goto done;"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            r0.println(r3)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "done:"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "    return attached;"
            r0.println(r9)
            java.io.PrintWriter r0 = r1.out
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            r0.println()
        L2143:
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r0 = r1.functions
            java.util.Iterator r0 = r0.iterator()
        L2149:
            boolean r9 = r0.hasNext()
            if (r9 == 0) goto L2238
            java.lang.Object r9 = r0.next()
            java.lang.Class r9 = (java.lang.Class) r9
            java.lang.String[] r10 = r1.cppTypeName(r9)
            r30 = 0
            r12 = r10[r30]
            java.lang.String r13 = "\\("
            java.lang.String[] r12 = r12.split(r13)
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            r14 = r12[r30]
            r13.append(r14)
            int r14 = r12.length
            r15 = 2
            if (r14 <= r15) goto L2174
            java.lang.String r14 = "(*"
            goto L2176
        L2174:
            r14 = r32
        L2176:
            r13.append(r14)
            java.lang.String r13 = r13.toString()
            int r14 = r12.length
            if (r14 <= r15) goto L2193
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r44 = r15
            java.lang.String r15 = ")("
            r14.<init>(r15)
            r15 = r12[r44]
            r14.append(r15)
            java.lang.String r14 = r14.toString()
            goto L2197
        L2193:
            r44 = r15
            r14 = r32
        L2197:
            java.lang.String[] r13 = new java.lang.String[]{r13, r14}
            int r14 = r12.length
            r15 = r44
            if (r14 <= r15) goto L21a7
            int r14 = r12.length
            java.lang.Object[] r12 = java.util.Arrays.copyOfRange(r12, r15, r14)
            java.lang.String[] r12 = (java.lang.String[]) r12
        L21a7:
            r14 = 1
            r15 = r12[r14]
            java.lang.String[] r15 = new java.lang.String[]{r15}
            java.lang.String r15 = constValueTypeName(r15)
            r12[r14] = r15
            r10 = r10[r14]
            java.lang.String r10 = r10.substring(r14)
            java.lang.String r9 = functionClassName(r9)
            java.io.PrintWriter r14 = r1.out
            java.lang.String r15 = "struct JavaCPP_hidden "
            r41 = r0
            java.lang.String r0 = " {"
            J3.H.a(r15, r9, r0, r14)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r14 = "    "
            java.lang.String r15 = "() : ptr(NULL), obj(NULL) { }"
            J3.H.a(r14, r9, r15, r0)
            if (r10 == 0) goto L21f8
            int r0 = r10.length()
            if (r0 <= 0) goto L21f8
            java.io.PrintWriter r0 = r1.out
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r15 = "    "
            r14.<init>(r15)
            r30 = 0
            r15 = r13[r30]
            r20 = r12
            java.lang.String r12 = "operator()"
            T1.a.a(r14, r15, r12, r10)
            r17 = 1
            r12 = r13[r17]
            java.lang.String r15 = ";"
            J3.J.d(r14, r12, r15, r0)
            goto L21fa
        L21f8:
            r20 = r12
        L21fa:
            java.io.PrintWriter r0 = r1.out
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r14 = "    "
            r12.<init>(r14)
            r30 = 0
            r14 = r13[r30]
            r12.append(r14)
            java.lang.String r14 = "("
            r12.append(r14)
            r17 = 1
            r14 = r20[r17]
            java.lang.String r15 = "*ptr)"
            T1.a.a(r12, r14, r15, r10)
            r10 = r13[r17]
            java.lang.String r13 = ";"
            J3.J.d(r12, r10, r13, r0)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r10 = "    jobject obj; static jmethodID mid;"
            r0.println(r10)
            java.io.PrintWriter r0 = r1.out
            r0.println(r8)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r10 = "jmethodID "
            java.lang.String r12 = "::mid = NULL;"
            J3.H.a(r10, r9, r12, r0)
            r0 = r41
            goto L2149
        L2238:
            java.io.PrintWriter r0 = r1.out
            r0.println()
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r0 = r1.jclasses
            java.util.Iterator r0 = r0.iterator()
        L2243:
            boolean r9 = r0.hasNext()
            if (r9 == 0) goto L2301
            java.lang.Object r9 = r0.next()
            java.lang.Class r9 = (java.lang.Class) r9
            java.util.Map<java.lang.Class, java.util.Set<java.lang.String>> r10 = r1.virtualFunctions
            java.lang.Object r10 = r10.get(r9)
            java.util.Set r10 = (java.util.Set) r10
            if (r10 != 0) goto L225a
            goto L2243
        L225a:
            java.util.Map<java.lang.Class, java.util.Set<java.lang.String>> r12 = r1.virtualMembers
            java.lang.Object r12 = r12.get(r9)
            java.util.Set r12 = (java.util.Set) r12
            java.lang.String[] r9 = r1.cppTypeName(r9)
            java.lang.String r9 = valueTypeName(r9)
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r14 = r19
            r13.<init>(r14)
            java.lang.String r15 = mangle(r9)
            r13.append(r15)
            java.lang.String r13 = r13.toString()
            java.io.PrintWriter r15 = r1.out
            r41 = r0
            java.lang.String r0 = "class JavaCPP_hidden "
            r19 = r10
            java.lang.String r10 = " : public "
            r20 = r12
            java.lang.String r12 = " {"
            java.lang.String r0 = J3.C1344j.e(r0, r13, r10, r9, r12)
            r15.println(r0)
            java.io.PrintWriter r0 = r1.out
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r9 = "    jobject obj;"
            r0.println(r9)
            java.util.Iterator r0 = r19.iterator()
        L22a1:
            boolean r9 = r0.hasNext()
            if (r9 == 0) goto L22b7
            java.lang.Object r9 = r0.next()
            java.lang.String r9 = (java.lang.String) r9
            java.io.PrintWriter r10 = r1.out
            java.lang.String r12 = "    static jmethodID "
            java.lang.String r15 = ";"
            J3.H.a(r12, r9, r15, r10)
            goto L22a1
        L22b7:
            java.io.PrintWriter r0 = r1.out
            r0.println()
            java.util.Iterator r0 = r20.iterator()
        L22c0:
            boolean r9 = r0.hasNext()
            if (r9 == 0) goto L22d2
            java.lang.Object r9 = r0.next()
            java.lang.String r9 = (java.lang.String) r9
            java.io.PrintWriter r10 = r1.out
            r10.println(r9)
            goto L22c0
        L22d2:
            java.io.PrintWriter r0 = r1.out
            r0.println(r8)
            java.util.Iterator r0 = r19.iterator()
        L22db:
            boolean r9 = r0.hasNext()
            if (r9 == 0) goto L22fb
            java.lang.Object r9 = r0.next()
            java.lang.String r9 = (java.lang.String) r9
            java.io.PrintWriter r10 = r1.out
            java.lang.String r12 = "jmethodID "
            java.lang.String r15 = "::"
            r19 = r0
            java.lang.String r0 = " = NULL;"
            java.lang.String r0 = J3.C1344j.e(r12, r13, r15, r9, r0)
            r10.println(r0)
            r0 = r19
            goto L22db
        L22fb:
            r0 = r41
            r19 = r14
            goto L2243
        L2301:
            r14 = r19
            java.io.PrintWriter r0 = r1.out
            r0.println()
            java.util.Map<java.lang.String, java.lang.String> r0 = r1.callbacks
            java.util.Collection r0 = r0.values()
            java.util.Iterator r0 = r0.iterator()
        L2312:
            boolean r7 = r0.hasNext()
            if (r7 == 0) goto L2324
            java.lang.Object r7 = r0.next()
            java.lang.String r7 = (java.lang.String) r7
            java.io.PrintWriter r8 = r1.out
            r8.println(r7)
            goto L2312
        L2324:
            java.io.PrintWriter r0 = r1.out
            r0.println()
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r0 = r1.deallocators
            java.util.Iterator r0 = r0.iterator()
        L232f:
            boolean r7 = r0.hasNext()
            if (r7 == 0) goto L23fd
            java.lang.Object r7 = r0.next()
            java.lang.Class r7 = (java.lang.Class) r7
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>(r14)
            java.lang.String r9 = r7.getName()
            java.lang.String r9 = mangle(r9)
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            java.io.PrintWriter r9 = r1.out
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r12 = "static void "
            r10.<init>(r12)
            r10.append(r8)
            java.lang.String r8 = "_deallocate(void *p) { "
            r10.append(r8)
            java.lang.String r8 = r10.toString()
            r9.print(r8)
            java.lang.Class<org.bytedeco.javacpp.FunctionPointer> r8 = org.bytedeco.javacpp.FunctionPointer.class
            boolean r8 = r8.isAssignableFrom(r7)
            if (r8 == 0) goto L23ad
            java.lang.String r7 = functionClassName(r7)
            java.util.Map<java.lang.String, java.lang.String> r8 = r1.callbacks
            boolean r8 = r8.containsKey(r7)
            if (r8 == 0) goto L239d
            java.io.PrintWriter r8 = r1.out
            java.lang.String r9 = "\n    int n = sizeof("
            java.lang.String r10 = "_instances) / sizeof("
            java.lang.String r12 = "_instances[0]);\n    for (int i = 0; i < n; i++) { if ("
            java.lang.StringBuilder r9 = A6.m.b(r9, r7, r10, r7, r12)
            java.lang.String r10 = "_instances[i].obj == (("
            java.lang.String r12 = "*)p)->obj) "
            G4.A.c(r9, r7, r10, r7, r12)
            r9.append(r7)
            java.lang.String r10 = "_instances[i].obj = NULL; }"
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            r8.print(r9)
        L239d:
            java.io.PrintWriter r8 = r1.out
            java.lang.String r9 = "\n    JNIEnv *e; bool a = JavaCPP_getEnv(&e); if (e != NULL) e->DeleteWeakGlobalRef((jweak)(("
            java.lang.String r10 = "*)p)->obj); delete ("
            java.lang.String r12 = "*)p; JavaCPP_detach(a); }"
            java.lang.String r7 = J3.C1344j.e(r9, r7, r10, r7, r12)
            r8.println(r7)
            goto L232f
        L23ad:
            java.util.Map<java.lang.Class, java.util.Set<java.lang.String>> r8 = r1.virtualFunctions
            boolean r8 = r8.containsKey(r7)
            if (r8 == 0) goto L23de
            java.lang.String[] r7 = r1.cppTypeName(r7)
            java.lang.String r7 = valueTypeName(r7)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>(r14)
            java.lang.String r7 = mangle(r7)
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            java.io.PrintWriter r8 = r1.out
            java.lang.String r9 = "JNIEnv *e; bool a = JavaCPP_getEnv(&e); if (e != NULL) e->DeleteWeakGlobalRef((jweak)(("
            java.lang.String r10 = "*)p)->obj); delete ("
            java.lang.String r12 = "*)p; JavaCPP_detach(a); }"
            java.lang.String r7 = J3.C1344j.e(r9, r7, r10, r7, r12)
            r8.println(r7)
            goto L232f
        L23de:
            java.lang.String[] r7 = r1.cppTypeName(r7)
            java.io.PrintWriter r8 = r1.out
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "delete ("
            r9.<init>(r10)
            r30 = 0
            r10 = r7[r30]
            r9.append(r10)
            r17 = 1
            r7 = r7[r17]
            java.lang.String r10 = ")p; }"
            J3.J.d(r9, r7, r10, r8)
            goto L232f
        L23fd:
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r0 = r1.arrayDeallocators
            java.util.Iterator r0 = r0.iterator()
        L2403:
            boolean r7 = r0.hasNext()
            if (r7 == 0) goto L2442
            java.lang.Object r7 = r0.next()
            java.lang.Class r7 = (java.lang.Class) r7
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>(r14)
            java.lang.String r9 = r7.getName()
            java.lang.String r9 = mangle(r9)
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            java.lang.String[] r7 = r1.cppTypeName(r7)
            java.io.PrintWriter r9 = r1.out
            java.lang.String r10 = "static void "
            java.lang.String r12 = "_deallocateArray(void* p) { delete[] ("
            java.lang.StringBuilder r8 = H.C1151a.h(r10, r8, r12)
            r30 = 0
            r10 = r7[r30]
            r8.append(r10)
            r17 = 1
            r7 = r7[r17]
            java.lang.String r10 = ")p; }"
            J3.J.d(r8, r7, r10, r9)
            goto L2403
        L2442:
            r30 = 0
            java.io.PrintWriter r0 = r1.out
            r0.println()
            java.io.PrintWriter r0 = r1.out
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "static const char* JavaCPP_members["
            r7.<init>(r8)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r8 = r1.jclasses
            int r8 = r8.size()
            r7.append(r8)
            java.lang.String r8 = "]["
            r7.append(r8)
            r17 = 1
            int r8 = r29 + 1
            r7.append(r8)
            java.lang.String r9 = "] = {"
            r7.append(r9)
            java.lang.String r7 = r7.toString()
            r0.println(r7)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r0 = r1.jclasses
            java.util.Iterator r0 = r0.iterator()
        L2479:
            boolean r7 = r0.hasNext()
            if (r7 == 0) goto L2504
            java.io.PrintWriter r7 = r1.out
            java.lang.String r9 = "        { "
            r7.print(r9)
            java.util.Map<java.lang.Class, java.util.Set<java.lang.String>> r7 = r1.members
            java.lang.Object r9 = r0.next()
            java.lang.Object r7 = r7.get(r9)
            java.util.Set r7 = (java.util.Set) r7
            if (r7 != 0) goto L2496
            r7 = 0
            goto L249a
        L2496:
            java.util.Iterator r7 = r7.iterator()
        L249a:
            if (r7 == 0) goto L24a2
            boolean r9 = r7.hasNext()
            if (r9 != 0) goto L24a7
        L24a2:
            r10 = r16
            r12 = r37
            goto L24de
        L24a7:
            boolean r9 = r7.hasNext()
            if (r9 == 0) goto L24d9
            java.io.PrintWriter r9 = r1.out
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r12 = r37
            r10.<init>(r12)
            java.lang.Object r13 = r7.next()
            java.lang.String r13 = (java.lang.String) r13
            r10.append(r13)
            r10.append(r12)
            java.lang.String r10 = r10.toString()
            r9.print(r10)
            boolean r9 = r7.hasNext()
            if (r9 == 0) goto L24d6
            java.io.PrintWriter r9 = r1.out
            r10 = r16
            r9.print(r10)
        L24d6:
            r37 = r12
            goto L24a7
        L24d9:
            r10 = r16
            r12 = r37
            goto L24e5
        L24de:
            java.io.PrintWriter r7 = r1.out
            java.lang.String r9 = "NULL"
            r7.print(r9)
        L24e5:
            java.io.PrintWriter r7 = r1.out
            java.lang.String r9 = " }"
            r7.print(r9)
            boolean r7 = r0.hasNext()
            if (r7 == 0) goto L24fa
            java.io.PrintWriter r7 = r1.out
            r9 = r33
            r7.println(r9)
            goto L24fc
        L24fa:
            r9 = r33
        L24fc:
            r33 = r9
            r16 = r10
            r37 = r12
            goto L2479
        L2504:
            r10 = r16
            r9 = r33
            r12 = r37
            java.io.PrintWriter r0 = r1.out
            r7 = r28
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r14 = "static int JavaCPP_offsets["
            r13.<init>(r14)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r14 = r1.jclasses
            int r14 = r14.size()
            r13.append(r14)
            java.lang.String r14 = "]["
            r13.append(r14)
            r13.append(r8)
            java.lang.String r8 = "] = {"
            r13.append(r8)
            java.lang.String r8 = r13.toString()
            r0.println(r8)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r0 = r1.jclasses
            java.util.Iterator r0 = r0.iterator()
        L253d:
            boolean r8 = r0.hasNext()
            if (r8 == 0) goto L25f4
            java.io.PrintWriter r8 = r1.out
            java.lang.String r13 = "        { "
            r8.print(r13)
            java.lang.Object r8 = r0.next()
            java.lang.Class r8 = (java.lang.Class) r8
            java.util.Map<java.lang.Class, java.util.Set<java.lang.String>> r13 = r1.members
            java.lang.Object r13 = r13.get(r8)
            java.util.Set r13 = (java.util.Set) r13
            if (r13 != 0) goto L255c
            r13 = 0
            goto L2560
        L255c:
            java.util.Iterator r13 = r13.iterator()
        L2560:
            if (r13 == 0) goto L2568
            boolean r14 = r13.hasNext()
            if (r14 != 0) goto L256c
        L2568:
            r41 = r0
            goto L25d7
        L256c:
            boolean r14 = r13.hasNext()
            if (r14 == 0) goto L25d4
            java.lang.String[] r14 = r1.cppTypeName(r8)
            java.lang.String r14 = valueTypeName(r14)
            java.lang.Object r15 = r13.next()
            java.lang.String r15 = (java.lang.String) r15
            r41 = r0
            java.lang.String r0 = "sizeof"
            boolean r0 = r0.equals(r15)
            if (r0 == 0) goto L25b1
            java.lang.String r0 = "void"
            boolean r0 = r0.equals(r14)
            if (r0 == 0) goto L2594
            java.lang.String r14 = "void*"
        L2594:
            java.io.PrintWriter r0 = r1.out
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r16 = r8
            java.lang.String r8 = "sizeof("
            r15.<init>(r8)
            r15.append(r14)
            java.lang.String r8 = ")"
            r15.append(r8)
            java.lang.String r8 = r15.toString()
            r0.print(r8)
            r19 = r13
            goto L25c2
        L25b1:
            r16 = r8
            java.io.PrintWriter r0 = r1.out
            java.lang.String r8 = "offsetof("
            r19 = r13
            java.lang.String r13 = ")"
            java.lang.String r8 = J3.C1344j.e(r8, r14, r10, r15, r13)
            r0.print(r8)
        L25c2:
            boolean r0 = r19.hasNext()
            if (r0 == 0) goto L25cd
            java.io.PrintWriter r0 = r1.out
            r0.print(r10)
        L25cd:
            r0 = r41
            r8 = r16
            r13 = r19
            goto L256c
        L25d4:
            r41 = r0
            goto L25de
        L25d7:
            java.io.PrintWriter r0 = r1.out
            java.lang.String r8 = "-1"
            r0.print(r8)
        L25de:
            java.io.PrintWriter r0 = r1.out
            java.lang.String r8 = " }"
            r0.print(r8)
            boolean r0 = r41.hasNext()
            if (r0 == 0) goto L25f0
            java.io.PrintWriter r0 = r1.out
            r0.println(r9)
        L25f0:
            r0 = r41
            goto L253d
        L25f4:
            java.io.PrintWriter r0 = r1.out
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r13 = "static int JavaCPP_memberOffsetSizes["
            r8.<init>(r13)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r13 = r1.jclasses
            int r13 = r13.size()
            r8.append(r13)
            java.lang.String r13 = "] = { "
            r8.append(r13)
            java.lang.String r8 = r8.toString()
            r0.print(r8)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r0 = r1.jclasses
            java.util.Iterator r0 = r0.iterator()
        L261d:
            boolean r8 = r0.hasNext()
            if (r8 == 0) goto L2648
            java.util.Map<java.lang.Class, java.util.Set<java.lang.String>> r8 = r1.members
            java.lang.Object r13 = r0.next()
            java.lang.Object r8 = r8.get(r13)
            java.util.Set r8 = (java.util.Set) r8
            java.io.PrintWriter r13 = r1.out
            if (r8 != 0) goto L2635
            r8 = 1
            goto L2639
        L2635:
            int r8 = r8.size()
        L2639:
            r13.print(r8)
            boolean r8 = r0.hasNext()
            if (r8 == 0) goto L261d
            java.io.PrintWriter r8 = r1.out
            r8.print(r10)
            goto L261d
        L2648:
            java.io.PrintWriter r0 = r1.out
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out
            r0.println()
            java.io.PrintWriter r0 = r1.out
            r0.println(r6)
            java.io.PrintWriter r0 = r1.out2
            if (r0 == 0) goto L2721
            r0.println()
            java.io.PrintWriter r0 = r1.out2
            r7 = r35
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out2
            r0.println(r6)
            java.io.PrintWriter r0 = r1.out2
            r0.println(r4)
            java.io.PrintWriter r0 = r1.out2
            java.lang.String r6 = "JNIIMPORT int JavaCPP_init"
            java.lang.String r8 = "(int argc, const char *argv[]);"
            J3.H.a(r6, r11, r8, r0)
            java.io.PrintWriter r0 = r1.out
            r0.println()
            java.io.PrintWriter r0 = r1.out
            java.lang.String r6 = "JNIEXPORT int JavaCPP_init"
            java.lang.String r8 = "(int argc, const char *argv[]) {"
            J3.H.a(r6, r11, r8, r0)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r6 = "#if defined(__ANDROID__) || TARGET_OS_IPHONE"
            r0.println(r6)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r6 = "    return JNI_OK;"
            r0.println(r6)
            java.io.PrintWriter r0 = r1.out
            r6 = r23
            r0.println(r6)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r8 = "    if (JavaCPP_vm != NULL) {"
            r0.println(r8)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r8 = "        return JNI_OK;"
            r0.println(r8)
            java.io.PrintWriter r0 = r1.out
            r0.println(r3)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r8 = "    int err;"
            r0.println(r8)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r8 = "    JavaVM *vm;"
            r0.println(r8)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r8 = "    JNIEnv *env;"
            r0.println(r8)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r8 = "    int nOptions = 1 + (argc > 255 ? 255 : argc);"
            r0.println(r8)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r8 = "    JavaVMOption options[256] = { { NULL } };"
            r0.println(r8)
            java.io.PrintWriter r0 = r1.out
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r10 = "    options[0].optionString = (char*)\"-Djava.class.path="
            r8.<init>(r10)
            r10 = 92
            r13 = r46
            r14 = 47
            java.lang.String r10 = r13.replace(r10, r14)
            r8.append(r10)
            java.lang.String r10 = "\";"
            r8.append(r10)
            java.lang.String r8 = r8.toString()
            r0.println(r8)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r8 = "    for (int i = 1; i < nOptions && argv != NULL; i++) {"
            r0.println(r8)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r8 = "        options[i].optionString = (char*)argv[i - 1];"
            r0.println(r8)
            java.io.PrintWriter r0 = r1.out
            r0.println(r3)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r8 = "    JavaVMInitArgs vm_args = { JNI_VERSION_1_6, nOptions, options };"
            r0.println(r8)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r8 = "    return (err = JNI_CreateJavaVM(&vm, (void**)&env, &vm_args)) == JNI_OK && vm != NULL && (err = JNI_OnLoad"
            java.lang.String r10 = "(vm, NULL)) >= 0 ? JNI_OK : err;"
            J3.H.a(r8, r11, r10, r0)
            java.io.PrintWriter r0 = r1.out
            r0.println(r4)
            java.io.PrintWriter r0 = r1.out
            r0.println(r5)
            goto L2725
        L2721:
            r6 = r23
            r7 = r35
        L2725:
            if (r45 == 0) goto L2747
            boolean r0 = r45.isEmpty()
            if (r0 != 0) goto L2747
            java.io.PrintWriter r0 = r1.out
            r0.println()
            java.io.PrintWriter r0 = r1.out
            java.lang.String r8 = "JNIEXPORT jint JNICALL JNI_OnLoad"
            java.lang.String r10 = "(JavaVM* vm, void* reserved);"
            r13 = r45
            J3.H.a(r8, r13, r10, r0)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r8 = "JNIEXPORT void JNICALL JNI_OnUnload"
            java.lang.String r10 = "(JavaVM* vm, void* reserved);"
            J3.H.a(r8, r13, r10, r0)
            goto L2749
        L2747:
            r13 = r45
        L2749:
            java.io.PrintWriter r0 = r1.out
            r0.println()
            java.io.PrintWriter r0 = r1.out
            java.lang.String r8 = "JNIEXPORT jint JNICALL JNI_OnLoad"
            java.lang.String r10 = "(JavaVM* vm, void* reserved) {"
            J3.H.a(r8, r11, r10, r0)
            java.lang.String r0 = "        return JNI_ERR;"
            if (r13 == 0) goto L2774
            boolean r8 = r13.isEmpty()
            if (r8 != 0) goto L2774
            java.io.PrintWriter r8 = r1.out
            java.lang.String r10 = "    if (JNI_OnLoad"
            java.lang.String r14 = "(vm, reserved) == JNI_ERR) {"
            J3.H.a(r10, r13, r14, r8)
            java.io.PrintWriter r8 = r1.out
            r8.println(r0)
            java.io.PrintWriter r8 = r1.out
            r8.println(r3)
        L2774:
            java.io.PrintWriter r8 = r1.out
            java.lang.String r10 = "    JNIEnv* env;"
            r8.println(r10)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r10 = "    if (vm->GetEnv((void**)&env, JNI_VERSION_1_6) != JNI_OK) {"
            r8.println(r10)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r10 = "        JavaCPP_log(\"Could not get JNIEnv for JNI_VERSION_1_6 inside JNI_OnLoad"
            java.lang.String r14 = "().\");"
            J3.H.a(r10, r11, r14, r8)
            java.io.PrintWriter r8 = r1.out
            r8.println(r0)
            java.io.PrintWriter r8 = r1.out
            r8.println(r3)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r10 = "    if (JavaCPP_vm == vm) {"
            r8.println(r10)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r10 = "        return env->GetVersion();"
            r8.println(r10)
            java.io.PrintWriter r8 = r1.out
            r8.println(r3)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r10 = "    JavaCPP_vm = vm;"
            r8.println(r10)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r10 = "    JavaCPP_haveAllocObject = env->functions->AllocObject != NULL;"
            r8.println(r10)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r10 = "    JavaCPP_haveNonvirtual = env->functions->CallNonvirtualVoidMethodA != NULL;"
            r8.println(r10)
            java.io.PrintWriter r8 = r1.out
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r14 = "    jmethodID putMemberOffsetMID = JavaCPP_getStaticMethodID(env, "
            r10.<init>(r14)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r14 = r1.jclasses
            java.lang.Class<org.bytedeco.javacpp.Loader> r15 = org.bytedeco.javacpp.Loader.class
            int r14 = r14.index(r15)
            java.lang.String r15 = ", \"putMemberOffset\", \"(Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/Class;\");"
            J3.I.c(r10, r14, r15, r8)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r10 = "    if (putMemberOffsetMID == NULL) {"
            r8.println(r10)
            java.io.PrintWriter r8 = r1.out
            r8.println(r0)
            java.io.PrintWriter r8 = r1.out
            r8.println(r3)
            java.io.PrintWriter r8 = r1.out
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r14 = "    for (int i = 0; i < "
            r10.<init>(r14)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r14 = r1.jclasses
            int r14 = r14.size()
            r10.append(r14)
            java.lang.String r14 = " && !env->ExceptionCheck(); i++) {"
            r10.append(r14)
            java.lang.String r10 = r10.toString()
            r8.println(r10)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r10 = "        for (int j = 0; j < JavaCPP_memberOffsetSizes[i] && !env->ExceptionCheck(); j++) {"
            r8.println(r10)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r10 = "            if (env->PushLocalFrame(3) == 0) {"
            r8.println(r10)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r10 = "                jvalue args[3];"
            r8.println(r10)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r10 = "                args[0].l = env->NewStringUTF(JavaCPP_classNames[i]);"
            r8.println(r10)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r10 = "                args[1].l = JavaCPP_members[i][j] == NULL ? NULL : env->NewStringUTF(JavaCPP_members[i][j]);"
            r8.println(r10)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r10 = "                args[2].i = JavaCPP_offsets[i][j];"
            r8.println(r10)
            java.io.PrintWriter r8 = r1.out
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r14 = "                jclass cls = (jclass)env->CallStaticObjectMethodA(JavaCPP_getClass(env, "
            r10.<init>(r14)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r14 = r1.jclasses
            java.lang.Class<org.bytedeco.javacpp.Loader> r15 = org.bytedeco.javacpp.Loader.class
            int r14 = r14.index(r15)
            java.lang.String r15 = "), putMemberOffsetMID, args);"
            J3.I.c(r10, r14, r15, r8)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r10 = "                if (env->ExceptionCheck()) {"
            r8.println(r10)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r10 = "                    JavaCPP_log(\"Error putting member offsets for class %s.\", JavaCPP_classNames[i]);"
            r8.println(r10)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r10 = "                    return JNI_ERR;"
            r8.println(r10)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r10 = "                }"
            r8.println(r10)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r10 = "                JavaCPP_classes[i] = cls == NULL ? NULL : (jclass)env->NewWeakGlobalRef(cls);"
            r8.println(r10)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r10 = "                if (env->ExceptionCheck()) {"
            r8.println(r10)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r10 = "                    JavaCPP_log(\"Error creating global reference of class %s.\", JavaCPP_classNames[i]);"
            r8.println(r10)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r10 = "                    return JNI_ERR;"
            r8.println(r10)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r10 = "                }"
            r8.println(r10)
            java.io.PrintWriter r8 = r1.out
            java.lang.String r10 = "                env->PopLocalFrame(NULL);"
            r8.println(r10)
            java.io.PrintWriter r8 = r1.out
            r10 = r38
            r8.println(r10)
            java.io.PrintWriter r8 = r1.out
            r8.println(r2)
            java.io.PrintWriter r2 = r1.out
            r2.println(r3)
            java.io.PrintWriter r2 = r1.out
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r10 = "    JavaCPP_addressFID = JavaCPP_getFieldID(env, "
            r8.<init>(r10)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r10 = r1.jclasses
            r14 = r26
            int r10 = r10.index(r14)
            java.lang.String r15 = ", \"address\", \"J\");"
            J3.I.c(r8, r10, r15, r2)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r8 = "    if (JavaCPP_addressFID == NULL) {"
            r2.println(r8)
            java.io.PrintWriter r2 = r1.out
            r2.println(r0)
            java.io.PrintWriter r2 = r1.out
            r2.println(r3)
            java.io.PrintWriter r2 = r1.out
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r10 = "    JavaCPP_positionFID = JavaCPP_getFieldID(env, "
            r8.<init>(r10)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r10 = r1.jclasses
            int r10 = r10.index(r14)
            java.lang.String r15 = ", \"position\", \"J\");"
            J3.I.c(r8, r10, r15, r2)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r8 = "    if (JavaCPP_positionFID == NULL) {"
            r2.println(r8)
            java.io.PrintWriter r2 = r1.out
            r2.println(r0)
            java.io.PrintWriter r2 = r1.out
            r2.println(r3)
            java.io.PrintWriter r2 = r1.out
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r10 = "    JavaCPP_limitFID = JavaCPP_getFieldID(env, "
            r8.<init>(r10)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r10 = r1.jclasses
            int r10 = r10.index(r14)
            java.lang.String r15 = ", \"limit\", \"J\");"
            J3.I.c(r8, r10, r15, r2)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r8 = "    if (JavaCPP_limitFID == NULL) {"
            r2.println(r8)
            java.io.PrintWriter r2 = r1.out
            r2.println(r0)
            java.io.PrintWriter r2 = r1.out
            r2.println(r3)
            java.io.PrintWriter r2 = r1.out
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r10 = "    JavaCPP_capacityFID = JavaCPP_getFieldID(env, "
            r8.<init>(r10)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r10 = r1.jclasses
            int r10 = r10.index(r14)
            java.lang.String r15 = ", \"capacity\", \"J\");"
            J3.I.c(r8, r10, r15, r2)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r8 = "    if (JavaCPP_capacityFID == NULL) {"
            r2.println(r8)
            java.io.PrintWriter r2 = r1.out
            r2.println(r0)
            java.io.PrintWriter r2 = r1.out
            r2.println(r3)
            java.io.PrintWriter r2 = r1.out
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r10 = "    JavaCPP_deallocatorFID = JavaCPP_getFieldID(env, "
            r8.<init>(r10)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r10 = r1.jclasses
            int r10 = r10.index(r14)
            r8.append(r10)
            java.lang.String r10 = ", \"deallocator\", \""
            r8.append(r10)
            java.lang.Class[] r10 = new java.lang.Class[]{r40}
            java.lang.String r10 = signature(r10)
            java.lang.String r15 = "\");"
            J3.J.d(r8, r10, r15, r2)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r8 = "    if (JavaCPP_deallocatorFID == NULL) {"
            r2.println(r8)
            java.io.PrintWriter r2 = r1.out
            r2.println(r0)
            java.io.PrintWriter r2 = r1.out
            r2.println(r3)
            java.io.PrintWriter r2 = r1.out
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r10 = "    JavaCPP_ownerAddressFID = JavaCPP_getFieldID(env, "
            r8.<init>(r10)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r10 = r1.jclasses
            r15 = r42
            int r10 = r10.index(r15)
            java.lang.String r15 = ", \"ownerAddress\", \"J\");"
            J3.I.c(r8, r10, r15, r2)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r8 = "    if (JavaCPP_ownerAddressFID == NULL) {"
            r2.println(r8)
            java.io.PrintWriter r2 = r1.out
            r2.println(r0)
            java.io.PrintWriter r2 = r1.out
            r2.println(r3)
            if (r43 == 0) goto L2aa3
            java.io.PrintWriter r2 = r1.out
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r10 = "    JavaCPP_booleanValueFID = JavaCPP_getFieldID(env, \""
            r8.<init>(r10)
            java.lang.Class<org.bytedeco.javacpp.tools.Generator$BooleanEnum> r10 = org.bytedeco.javacpp.tools.Generator.BooleanEnum.class
            java.lang.String r10 = r10.getName()
            r33 = r9
            r9 = 46
            r15 = 47
            java.lang.String r10 = r10.replace(r9, r15)
            r8.append(r10)
            java.lang.String r9 = "\", \"value\", \"Z\");"
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            r2.println(r8)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r8 = "    if (JavaCPP_booleanValueFID == NULL) {"
            r2.println(r8)
            java.io.PrintWriter r2 = r1.out
            r2.println(r0)
            java.io.PrintWriter r2 = r1.out
            r2.println(r3)
            java.io.PrintWriter r2 = r1.out
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "    JavaCPP_byteValueFID = JavaCPP_getFieldID(env, \""
            r8.<init>(r9)
            java.lang.Class<org.bytedeco.javacpp.tools.Generator$ByteEnum> r9 = org.bytedeco.javacpp.tools.Generator.ByteEnum.class
            java.lang.String r9 = r9.getName()
            r10 = 46
            r15 = 47
            java.lang.String r9 = r9.replace(r10, r15)
            r8.append(r9)
            java.lang.String r9 = "\", \"value\", \"B\");"
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            r2.println(r8)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r8 = "    if (JavaCPP_byteValueFID == NULL) {"
            r2.println(r8)
            java.io.PrintWriter r2 = r1.out
            r2.println(r0)
            java.io.PrintWriter r2 = r1.out
            r2.println(r3)
            java.io.PrintWriter r2 = r1.out
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "    JavaCPP_shortValueFID = JavaCPP_getFieldID(env, \""
            r8.<init>(r9)
            java.lang.Class<org.bytedeco.javacpp.tools.Generator$ShortEnum> r9 = org.bytedeco.javacpp.tools.Generator.ShortEnum.class
            java.lang.String r9 = r9.getName()
            r10 = 46
            r15 = 47
            java.lang.String r9 = r9.replace(r10, r15)
            r8.append(r9)
            java.lang.String r9 = "\", \"value\", \"S\");"
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            r2.println(r8)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r8 = "    if (JavaCPP_shortValueFID == NULL) {"
            r2.println(r8)
            java.io.PrintWriter r2 = r1.out
            r2.println(r0)
            java.io.PrintWriter r2 = r1.out
            r2.println(r3)
            java.io.PrintWriter r2 = r1.out
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "    JavaCPP_intValueFID = JavaCPP_getFieldID(env, \""
            r8.<init>(r9)
            java.lang.Class<org.bytedeco.javacpp.tools.Generator$IntEnum> r9 = org.bytedeco.javacpp.tools.Generator.IntEnum.class
            java.lang.String r9 = r9.getName()
            r10 = 46
            r15 = 47
            java.lang.String r9 = r9.replace(r10, r15)
            r8.append(r9)
            java.lang.String r9 = "\", \"value\", \"I\");"
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            r2.println(r8)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r8 = "    if (JavaCPP_intValueFID == NULL) {"
            r2.println(r8)
            java.io.PrintWriter r2 = r1.out
            r2.println(r0)
            java.io.PrintWriter r2 = r1.out
            r2.println(r3)
            java.io.PrintWriter r2 = r1.out
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "    JavaCPP_longValueFID = JavaCPP_getFieldID(env, \""
            r8.<init>(r9)
            java.lang.Class<org.bytedeco.javacpp.tools.Generator$LongEnum> r9 = org.bytedeco.javacpp.tools.Generator.LongEnum.class
            java.lang.String r9 = r9.getName()
            r10 = 46
            r15 = 47
            java.lang.String r9 = r9.replace(r10, r15)
            r8.append(r9)
            java.lang.String r9 = "\", \"value\", \"J\");"
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            r2.println(r8)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r8 = "    if (JavaCPP_longValueFID == NULL) {"
            r2.println(r8)
            java.io.PrintWriter r2 = r1.out
            r2.println(r0)
            java.io.PrintWriter r2 = r1.out
            r2.println(r3)
            goto L2aa5
        L2aa3:
            r33 = r9
        L2aa5:
            java.io.PrintWriter r2 = r1.out
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "    JavaCPP_initMID = JavaCPP_getMethodID(env, "
            r8.<init>(r9)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r9 = r1.jclasses
            int r9 = r9.index(r14)
            java.lang.String r10 = ", \"init\", \"(JJJJ)V\");"
            J3.I.c(r8, r9, r10, r2)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r8 = "    if (JavaCPP_initMID == NULL) {"
            r2.println(r8)
            java.io.PrintWriter r2 = r1.out
            r2.println(r0)
            java.io.PrintWriter r2 = r1.out
            r2.println(r3)
            java.io.PrintWriter r2 = r1.out
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "    JavaCPP_arrayMID = JavaCPP_getMethodID(env, "
            r8.<init>(r9)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r9 = r1.jclasses
            r10 = r18
            int r9 = r9.index(r10)
            java.lang.String r14 = ", \"array\", \"()Ljava/lang/Object;\");"
            J3.I.c(r8, r9, r14, r2)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r8 = "    if (JavaCPP_arrayMID == NULL) {"
            r2.println(r8)
            java.io.PrintWriter r2 = r1.out
            r2.println(r0)
            java.io.PrintWriter r2 = r1.out
            r2.println(r3)
            java.io.PrintWriter r2 = r1.out
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "    JavaCPP_arrayOffsetMID = JavaCPP_getMethodID(env, "
            r8.<init>(r9)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r9 = r1.jclasses
            int r9 = r9.index(r10)
            java.lang.String r14 = ", \"arrayOffset\", \"()I\");"
            J3.I.c(r8, r9, r14, r2)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r8 = "    if (JavaCPP_arrayOffsetMID == NULL) {"
            r2.println(r8)
            java.io.PrintWriter r2 = r1.out
            r2.println(r0)
            java.io.PrintWriter r2 = r1.out
            r2.println(r3)
            java.io.PrintWriter r2 = r1.out
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "    JavaCPP_bufferPositionFID = JavaCPP_getFieldID(env, "
            r8.<init>(r9)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r9 = r1.jclasses
            int r9 = r9.index(r10)
            java.lang.String r14 = ", \"position\", \"I\");"
            J3.I.c(r8, r9, r14, r2)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r8 = "    if (JavaCPP_bufferPositionFID == NULL) {"
            r2.println(r8)
            java.io.PrintWriter r2 = r1.out
            r2.println(r0)
            java.io.PrintWriter r2 = r1.out
            r2.println(r3)
            java.io.PrintWriter r2 = r1.out
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "    JavaCPP_bufferLimitFID = JavaCPP_getFieldID(env, "
            r8.<init>(r9)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r9 = r1.jclasses
            int r9 = r9.index(r10)
            java.lang.String r14 = ", \"limit\", \"I\");"
            J3.I.c(r8, r9, r14, r2)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r8 = "    if (JavaCPP_bufferLimitFID == NULL) {"
            r2.println(r8)
            java.io.PrintWriter r2 = r1.out
            r2.println(r0)
            java.io.PrintWriter r2 = r1.out
            r2.println(r3)
            java.io.PrintWriter r2 = r1.out
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "    JavaCPP_bufferCapacityFID = JavaCPP_getFieldID(env, "
            r8.<init>(r9)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r9 = r1.jclasses
            int r9 = r9.index(r10)
            java.lang.String r14 = ", \"capacity\", \"I\");"
            J3.I.c(r8, r9, r14, r2)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r8 = "    if (JavaCPP_bufferCapacityFID == NULL) {"
            r2.println(r8)
            java.io.PrintWriter r2 = r1.out
            r2.println(r0)
            java.io.PrintWriter r2 = r1.out
            r2.println(r3)
            java.io.PrintWriter r2 = r1.out
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "    JavaCPP_stringMID = JavaCPP_getMethodID(env, "
            r8.<init>(r9)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r9 = r1.jclasses
            r14 = r25
            int r9 = r9.index(r14)
            java.lang.String r15 = ", \"<init>\", \"([B)V\");"
            J3.I.c(r8, r9, r15, r2)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r8 = "    if (JavaCPP_stringMID == NULL) {"
            r2.println(r8)
            java.io.PrintWriter r2 = r1.out
            r2.println(r0)
            java.io.PrintWriter r2 = r1.out
            r2.println(r3)
            java.io.PrintWriter r2 = r1.out
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "    JavaCPP_getBytesMID = JavaCPP_getMethodID(env, "
            r8.<init>(r9)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r9 = r1.jclasses
            int r9 = r9.index(r14)
            java.lang.String r15 = ", \"getBytes\", \"()[B\");"
            J3.I.c(r8, r9, r15, r2)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r8 = "    if (JavaCPP_getBytesMID == NULL) {"
            r2.println(r8)
            java.io.PrintWriter r2 = r1.out
            r2.println(r0)
            java.io.PrintWriter r2 = r1.out
            r2.println(r3)
            java.io.PrintWriter r2 = r1.out
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "    JavaCPP_toStringMID = JavaCPP_getMethodID(env, "
            r8.<init>(r9)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r9 = r1.jclasses
            java.lang.Class<java.lang.Object> r15 = java.lang.Object.class
            int r9 = r9.index(r15)
            java.lang.String r15 = ", \"toString\", \"()Ljava/lang/String;\");"
            J3.I.c(r8, r9, r15, r2)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r8 = "    if (JavaCPP_toStringMID == NULL) {"
            r2.println(r8)
            java.io.PrintWriter r2 = r1.out
            r2.println(r0)
            java.io.PrintWriter r2 = r1.out
            r2.println(r3)
            java.io.PrintWriter r2 = r1.out
            r8 = r27
            r2.println(r8)
            java.io.PrintWriter r2 = r1.out
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r15 = "    jmethodID charsetForNameMID = JavaCPP_getStaticMethodID(env, "
            r9.<init>(r15)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r15 = r1.jclasses
            r37 = r12
            java.lang.Class<java.nio.charset.Charset> r12 = java.nio.charset.Charset.class
            int r12 = r15.index(r12)
            java.lang.String r15 = ", \"forName\", \"(Ljava/lang/String;)Ljava/nio/charset/Charset;\");"
            J3.I.c(r9, r12, r15, r2)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r9 = "    if (charsetForNameMID == NULL) {"
            r2.println(r9)
            java.io.PrintWriter r2 = r1.out
            r2.println(r0)
            java.io.PrintWriter r2 = r1.out
            r2.println(r3)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r9 = "    jstring charsetName = env->NewStringUTF(STRING_BYTES_CHARSET);"
            r2.println(r9)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r9 = "    if (charsetName == NULL || env->ExceptionCheck()) {"
            r2.println(r9)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r9 = "        JavaCPP_log(\"Error creating java.lang.String from '%s'\", STRING_BYTES_CHARSET);"
            r2.println(r9)
            java.io.PrintWriter r2 = r1.out
            r2.println(r0)
            java.io.PrintWriter r2 = r1.out
            r2.println(r3)
            java.io.PrintWriter r2 = r1.out
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r12 = "    JavaCPP_stringBytesCharset = env->CallStaticObjectMethod(JavaCPP_getClass(env, "
            r9.<init>(r12)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r12 = r1.jclasses
            java.lang.Class<java.nio.charset.Charset> r15 = java.nio.charset.Charset.class
            int r12 = r12.index(r15)
            java.lang.String r15 = "), charsetForNameMID, charsetName);"
            J3.I.c(r9, r12, r15, r2)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r9 = "    if (JavaCPP_stringBytesCharset == NULL || env->ExceptionCheck()) {"
            r2.println(r9)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r9 = "        JavaCPP_log(\"Error when calling Charset.forName() for '%s'\", STRING_BYTES_CHARSET);"
            r2.println(r9)
            java.io.PrintWriter r2 = r1.out
            r2.println(r0)
            java.io.PrintWriter r2 = r1.out
            r2.println(r3)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r9 = "    JavaCPP_stringBytesCharset = env->NewGlobalRef(JavaCPP_stringBytesCharset);"
            r2.println(r9)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r9 = "    if (JavaCPP_stringBytesCharset == NULL) {"
            r2.println(r9)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r9 = "        JavaCPP_log(\"Error creating global reference for java.nio.charset.Charset instance\");"
            r2.println(r9)
            java.io.PrintWriter r2 = r1.out
            r2.println(r0)
            java.io.PrintWriter r2 = r1.out
            r2.println(r3)
            java.io.PrintWriter r2 = r1.out
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r12 = "    JavaCPP_stringWithCharsetMID = JavaCPP_getMethodID(env, "
            r9.<init>(r12)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r12 = r1.jclasses
            int r12 = r12.index(r14)
            java.lang.String r15 = ", \"<init>\", \"([BLjava/nio/charset/Charset;)V\");"
            J3.I.c(r9, r12, r15, r2)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r9 = "    if (JavaCPP_stringWithCharsetMID == NULL) {"
            r2.println(r9)
            java.io.PrintWriter r2 = r1.out
            r2.println(r0)
            java.io.PrintWriter r2 = r1.out
            r2.println(r3)
            java.io.PrintWriter r2 = r1.out
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r12 = "    JavaCPP_getBytesWithCharsetMID = JavaCPP_getMethodID(env, "
            r9.<init>(r12)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r12 = r1.jclasses
            int r12 = r12.index(r14)
            java.lang.String r15 = ", \"getBytes\", \"(Ljava/nio/charset/Charset;)[B\");"
            J3.I.c(r9, r12, r15, r2)
            java.io.PrintWriter r2 = r1.out
            java.lang.String r9 = "    if (JavaCPP_getBytesWithCharsetMID == NULL) {"
            r2.println(r9)
            java.io.PrintWriter r2 = r1.out
            r2.println(r0)
            java.io.PrintWriter r0 = r1.out
            r0.println(r3)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "#endif // STRING_BYTES_CHARSET"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "    return env->GetVersion();"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            r0.println()
            java.io.PrintWriter r0 = r1.out2
            if (r0 == 0) goto L2d43
            java.lang.String r2 = "JNIIMPORT int JavaCPP_uninit"
            java.lang.String r9 = "();"
            J3.H.a(r2, r11, r9, r0)
            java.io.PrintWriter r0 = r1.out2
            r0.println()
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "JNIEXPORT int JavaCPP_uninit"
            java.lang.String r9 = "() {"
            J3.H.a(r2, r11, r9, r0)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "#if defined(__ANDROID__) || TARGET_OS_IPHONE"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "    return JNI_OK;"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            r0.println(r6)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "    JavaVM *vm = JavaCPP_vm;"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "    JNI_OnUnload"
            java.lang.String r6 = "(JavaCPP_vm, NULL);"
            J3.H.a(r2, r11, r6, r0)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "    return vm->DestroyJavaVM();"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            r0.println(r4)
            java.io.PrintWriter r0 = r1.out
            r0.println(r5)
        L2d43:
            java.io.PrintWriter r0 = r1.out
            r0.println()
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "JNIEXPORT void JNICALL JNI_OnUnload"
            java.lang.String r6 = "(JavaVM* vm, void* reserved) {"
            J3.H.a(r2, r11, r6, r0)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "    JNIEnv* env;"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "    if (vm->GetEnv((void**)&env, JNI_VERSION_1_6) != JNI_OK) {"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "        JavaCPP_log(\"Could not get JNIEnv for JNI_VERSION_1_6 inside JNI_OnUnLoad"
            java.lang.String r6 = "().\");"
            J3.H.a(r2, r11, r6, r0)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "        return;"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            r0.println(r3)
            java.io.PrintWriter r0 = r1.out
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r6 = "    for (int i = 0; i < "
            r2.<init>(r6)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r6 = r1.jclasses
            int r6 = r6.size()
            r2.append(r6)
            java.lang.String r6 = "; i++) {"
            r2.append(r6)
            java.lang.String r2 = r2.toString()
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "        env->DeleteWeakGlobalRef((jweak)JavaCPP_classes[i]);"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "        JavaCPP_classes[i] = NULL;"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            r0.println(r3)
            java.io.PrintWriter r0 = r1.out
            r0.println(r8)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "    env->DeleteGlobalRef(JavaCPP_stringBytesCharset);"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "    JavaCPP_stringBytesCharset = NULL;"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            r0.println(r4)
            if (r13 == 0) goto L2dce
            boolean r0 = r13.isEmpty()
            if (r0 != 0) goto L2dce
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "    JNI_OnUnload"
            java.lang.String r3 = "(vm, reserved);"
            J3.H.a(r2, r13, r3, r0)
        L2dce:
            java.io.PrintWriter r0 = r1.out
            java.lang.String r2 = "    JavaCPP_vm = NULL;"
            r0.println(r2)
            java.io.PrintWriter r0 = r1.out
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            r0.println()
            java.util.LinkedHashSet r2 = new java.util.LinkedHashSet
            r2.<init>()
            if (r13 == 0) goto L2df0
            boolean r0 = r13.isEmpty()
            if (r0 == 0) goto L2ded
            goto L2df0
        L2ded:
            r8 = r30
            goto L2df6
        L2df0:
            java.util.List<java.lang.Class> r0 = org.bytedeco.javacpp.tools.Generator.baseClasses
            r2.addAll(r0)
            r8 = 1
        L2df6:
            if (r47 == 0) goto L2e14
            java.util.List r0 = java.util.Arrays.asList(r47)
            r2.addAll(r0)
            r0 = r47
            int r3 = r0.length
            r6 = r30
        L2e04:
            if (r6 >= r3) goto L2e14
            r9 = r0[r6]
            java.util.Properties r11 = r1.properties
            boolean r9 = org.bytedeco.javacpp.Loader.checkPlatform(r9, r11)
            r8 = r8 | r9
            r17 = 1
            int r6 = r6 + 1
            goto L2e04
        L2e14:
            java.util.Iterator r3 = r2.iterator()
        L2e18:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L2e4a
            java.lang.Object r0 = r3.next()
            r6 = r0
            java.lang.Class r6 = (java.lang.Class) r6
            r1.methods(r6)     // Catch: java.lang.NoClassDefFoundError -> L2e29
            goto L2e18
        L2e29:
            r0 = move-exception
            org.bytedeco.javacpp.tools.Logger r9 = r1.logger
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "Could not generate code for class "
            r11.<init>(r12)
            java.lang.String r6 = r6.getCanonicalName()
            r11.append(r6)
            java.lang.String r6 = ": "
            r11.append(r6)
            r11.append(r0)
            java.lang.String r0 = r11.toString()
            r9.warn(r0)
            goto L2e18
        L2e4a:
            java.io.PrintWriter r0 = r1.out
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out
            r0.println()
            java.io.PrintWriter r0 = r1.out2
            if (r0 == 0) goto L2e65
            r0.println(r7)
            java.io.PrintWriter r0 = r1.out2
            r0.println(r5)
            java.io.PrintWriter r0 = r1.out2
            r0.println(r4)
        L2e65:
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r0 = r1.jclasses
            java.util.Set r0 = r0.keySet()
            r2.addAll(r0)
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            java.util.List<java.lang.Class> r3 = org.bytedeco.javacpp.tools.Generator.baseClasses
            r0.addAll(r3)
            java.lang.Class<org.bytedeco.javacpp.tools.Generator$BooleanEnum> r3 = org.bytedeco.javacpp.tools.Generator.BooleanEnum.class
            r0.add(r3)
            java.lang.Class<org.bytedeco.javacpp.tools.Generator$ByteEnum> r3 = org.bytedeco.javacpp.tools.Generator.ByteEnum.class
            r0.add(r3)
            java.lang.Class<org.bytedeco.javacpp.tools.Generator$ShortEnum> r3 = org.bytedeco.javacpp.tools.Generator.ShortEnum.class
            r0.add(r3)
            java.lang.Class<org.bytedeco.javacpp.tools.Generator$IntEnum> r3 = org.bytedeco.javacpp.tools.Generator.IntEnum.class
            r0.add(r3)
            java.lang.Class<org.bytedeco.javacpp.tools.Generator$LongEnum> r3 = org.bytedeco.javacpp.tools.Generator.LongEnum.class
            r0.add(r3)
            java.lang.Class<java.nio.charset.Charset> r3 = java.nio.charset.Charset.class
            r0.add(r3)
            java.lang.Class<java.lang.Object> r3 = java.lang.Object.class
            r0.add(r3)
            r0.add(r10)
            r0.add(r14)
            java.util.LinkedHashSet r3 = new java.util.LinkedHashSet
            r3.<init>(r2)
            java.util.Iterator r3 = r3.iterator()
        L2eaa:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L2ec0
            java.lang.Object r4 = r3.next()
            java.lang.Class r4 = (java.lang.Class) r4
        L2eb6:
            java.lang.Class r4 = r4.getEnclosingClass()
            if (r4 == 0) goto L2eaa
            r2.add(r4)
            goto L2eb6
        L2ec0:
            if (r43 == 0) goto L2edb
            java.lang.Class<org.bytedeco.javacpp.tools.Generator$BooleanEnum> r3 = org.bytedeco.javacpp.tools.Generator.BooleanEnum.class
            r2.add(r3)
            java.lang.Class<org.bytedeco.javacpp.tools.Generator$ByteEnum> r3 = org.bytedeco.javacpp.tools.Generator.ByteEnum.class
            r2.add(r3)
            java.lang.Class<org.bytedeco.javacpp.tools.Generator$ShortEnum> r3 = org.bytedeco.javacpp.tools.Generator.ShortEnum.class
            r2.add(r3)
            java.lang.Class<org.bytedeco.javacpp.tools.Generator$IntEnum> r3 = org.bytedeco.javacpp.tools.Generator.IntEnum.class
            r2.add(r3)
            java.lang.Class<org.bytedeco.javacpp.tools.Generator$LongEnum> r3 = org.bytedeco.javacpp.tools.Generator.LongEnum.class
            r2.add(r3)
        L2edb:
            java.io.PrintWriter r3 = r1.jniConfigOut
            java.io.PrintWriter r4 = r1.reflectConfigOut
            java.io.PrintWriter[] r3 = new java.io.PrintWriter[]{r3, r4}
            r13 = r30
            r15 = 2
        L2ee6:
            if (r13 >= r15) goto L2fd6
            r4 = r3[r13]
            if (r4 != 0) goto L2ef4
            r9 = r33
            r12 = r37
        L2ef0:
            r17 = 1
            goto L2fce
        L2ef4:
            java.lang.String r5 = "["
            r4.println(r5)
            java.util.Iterator r5 = r2.iterator()
            r6 = r32
        L2eff:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L2fc0
            java.lang.Object r7 = r5.next()
            java.lang.Class r7 = (java.lang.Class) r7
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r9.append(r6)
            java.lang.String r6 = "  {"
            r9.append(r6)
            java.lang.String r6 = r9.toString()
            r4.println(r6)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r9 = "    \"name\" : \""
            r6.<init>(r9)
            java.lang.String r9 = r7.getName()
            r6.append(r9)
            r12 = r37
            r6.append(r12)
            java.lang.String r6 = r6.toString()
            r4.print(r6)
            boolean r6 = r0.contains(r7)
            if (r6 != 0) goto L2f59
            java.lang.Class r6 = r7.getEnclosingClass()
            boolean r6 = r0.contains(r6)
            if (r6 != 0) goto L2f59
            java.util.Map<java.lang.Class, java.util.Set<java.lang.String>> r6 = r1.virtualFunctions
            java.lang.Object r6 = r6.get(r7)
            if (r6 != 0) goto L2f59
            java.lang.Class<org.bytedeco.javacpp.FunctionPointer> r6 = org.bytedeco.javacpp.FunctionPointer.class
            boolean r6 = r6.isAssignableFrom(r7)
            if (r6 == 0) goto L2f5c
        L2f59:
            r9 = r33
            goto L2f74
        L2f5c:
            java.lang.Class<org.bytedeco.javacpp.LoadEnabled> r6 = org.bytedeco.javacpp.LoadEnabled.class
            boolean r6 = r6.isAssignableFrom(r7)
            r9 = r33
            if (r6 == 0) goto L2f9f
            r4.println(r9)
            java.lang.String r6 = "    \"allDeclaredConstructors\" : true,"
            r4.println(r6)
            java.lang.String r6 = "    \"allPublicConstructors\" : true"
            r4.print(r6)
            goto L2f9f
        L2f74:
            r4.println(r9)
            java.lang.String r6 = "    \"allDeclaredConstructors\" : true,"
            r4.println(r6)
            java.lang.String r6 = "    \"allPublicConstructors\" : true,"
            r4.println(r6)
            java.lang.String r6 = "    \"allDeclaredMethods\" : true,"
            r4.println(r6)
            java.lang.String r6 = "    \"allPublicMethods\" : true,"
            r4.println(r6)
            java.lang.String r6 = "    \"allDeclaredFields\" : true,"
            r4.println(r6)
            java.lang.String r6 = "    \"allPublicFields\" : true,"
            r4.println(r6)
            java.lang.String r6 = "    \"allDeclaredClasses\" : true,"
            r4.println(r6)
            java.lang.String r6 = "    \"allPublicClasses\" : true"
            r4.print(r6)
        L2f9f:
            r4.println()
            java.lang.String r6 = "  }"
            r4.print(r6)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r9)
            java.lang.String r10 = java.lang.System.lineSeparator()
            r6.append(r10)
            java.lang.String r6 = r6.toString()
            r7.getEnclosingClass()
            r33 = r9
            r37 = r12
            goto L2eff
        L2fc0:
            r9 = r33
            r12 = r37
            r4.println()
            java.lang.String r5 = "]"
            r4.println(r5)
            goto L2ef0
        L2fce:
            int r13 = r13 + 1
            r33 = r9
            r37 = r12
            goto L2ee6
        L2fd6:
            return r8
        L2fd7:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
    }

    public java.lang.String[] cppAnnotationTypeName(java.lang.Class<?> r10, java.lang.annotation.Annotation... r11) {
            r9 = this;
            java.lang.String[] r0 = r9.cppCastTypeName(r10, r11)
            r1 = 0
            r2 = r0[r1]
            r3 = 1
            r4 = r0[r3]
            int r5 = r11.length
            r6 = r1
        Lc:
            if (r6 >= r5) goto L2c
            r7 = r11[r6]
            boolean r8 = r7 instanceof org.bytedeco.javacpp.annotation.Cast
            if (r8 == 0) goto L23
            r8 = r7
            org.bytedeco.javacpp.annotation.Cast r8 = (org.bytedeco.javacpp.annotation.Cast) r8
            java.lang.String[] r8 = r8.value()
            r8 = r8[r1]
            int r8 = r8.length()
            if (r8 > 0) goto L27
        L23:
            boolean r7 = r7 instanceof org.bytedeco.javacpp.annotation.Const
            if (r7 == 0) goto L29
        L27:
            r5 = r3
            goto L2d
        L29:
            int r6 = r6 + 1
            goto Lc
        L2c:
            r5 = r1
        L2d:
            java.lang.annotation.Annotation r9 = r9.by(r11)
            boolean r11 = r9 instanceof org.bytedeco.javacpp.annotation.ByVal
            if (r11 == 0) goto L3a
            java.lang.String r2 = constValueTypeName(r0)
            goto L72
        L3a:
            boolean r11 = r9 instanceof org.bytedeco.javacpp.annotation.ByRef
            java.lang.String r6 = "&"
            if (r11 == 0) goto L4e
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = constValueTypeName(r0)
            java.lang.String r2 = J3.B.a(r9, r10, r6)
            goto L72
        L4e:
            boolean r11 = r9 instanceof org.bytedeco.javacpp.annotation.ByPtrPtr
            java.lang.String r7 = "*"
            if (r11 == 0) goto L5b
            if (r5 != 0) goto L5b
            java.lang.String r2 = A.c.d(r2, r7)
            goto L72
        L5b:
            boolean r11 = r9 instanceof org.bytedeco.javacpp.annotation.ByPtrRef
            if (r11 == 0) goto L64
            java.lang.String r2 = A.c.d(r2, r6)
            goto L72
        L64:
            boolean r9 = r9 instanceof org.bytedeco.javacpp.annotation.ByPtr
            if (r9 == 0) goto L72
            boolean r9 = r10.isPrimitive()
            if (r9 == 0) goto L72
            java.lang.String r2 = A.c.d(r2, r7)
        L72:
            r0[r1] = r2
            r0[r3] = r4
            return r0
    }

    public java.lang.String[] cppCastTypeName(java.lang.Class<?> r13, java.lang.annotation.Annotation... r14) {
            r12 = this;
            int r0 = r14.length
            r1 = 0
            r2 = 0
            r6 = r1
            r3 = r2
            r4 = r3
            r5 = r4
        L7:
            if (r3 >= r0) goto L140
            r7 = r14[r3]
            boolean r8 = r7 instanceof org.bytedeco.javacpp.annotation.Cast
            r9 = 1
            if (r8 == 0) goto L6e
            if (r6 == 0) goto L14
            r4 = r9
            goto L15
        L14:
            r4 = r2
        L15:
            org.bytedeco.javacpp.annotation.Cast r7 = (org.bytedeco.javacpp.annotation.Cast) r7
            java.lang.String[] r6 = r7.value()
            r6 = r6[r2]
            r7 = r2
            r8 = r7
        L1f:
            int r10 = r6.length()
            if (r7 >= r10) goto L59
            char r10 = r6.charAt(r7)
            r11 = 60
            if (r10 != r11) goto L30
            int r8 = r8 + 1
            goto L56
        L30:
            r11 = 62
            if (r10 != r11) goto L37
            int r8 = r8 + (-1)
            goto L56
        L37:
            java.lang.String r11 = "decltype("
            boolean r11 = r6.contains(r11)
            if (r11 != 0) goto L56
            if (r8 != 0) goto L56
            r11 = 41
            if (r10 != r11) goto L56
            java.lang.String r8 = r6.substring(r7)
            java.lang.String r8 = r8.trim()
            java.lang.String r6 = r6.substring(r2, r7)
            java.lang.String r6 = r6.trim()
            goto L5b
        L56:
            int r7 = r7 + 1
            goto L1f
        L59:
            java.lang.String r8 = ""
        L5b:
            int r7 = r6.length()
            if (r7 <= 0) goto L6b
            r7 = 2
            java.lang.String[] r7 = new java.lang.String[r7]
            r7[r2] = r6
            r7[r9] = r8
            r6 = r7
            goto L13c
        L6b:
            r6 = r1
            goto L13c
        L6e:
            boolean r8 = r7 instanceof org.bytedeco.javacpp.annotation.Const
            if (r8 == 0) goto L12b
            org.bytedeco.javacpp.annotation.Const r7 = (org.bytedeco.javacpp.annotation.Const) r7
            boolean[] r7 = r7.value()
            int r8 = r7.length
            if (r8 != r9) goto L7f
            boolean r8 = r7[r2]
            if (r8 == 0) goto L13c
        L7f:
            int r8 = r7.length
            if (r8 <= r9) goto L8c
            boolean r8 = r7[r2]
            if (r8 != 0) goto L8c
            boolean r8 = r7[r9]
            if (r8 != 0) goto L8c
            goto L13c
        L8c:
            if (r6 == 0) goto L90
            r4 = r9
            goto L91
        L90:
            r4 = r2
        L91:
            if (r4 == 0) goto L95
            goto L13c
        L95:
            java.lang.String[] r6 = r12.cppTypeName(r13, r14)
            r8 = r6[r2]
            java.lang.String r10 = "(*"
            boolean r8 = r8.contains(r10)
            java.lang.String r10 = " const"
            if (r8 == 0) goto Lc2
            int r8 = r7.length
            if (r8 <= 0) goto Lff
            boolean r7 = r7[r2]
            if (r7 == 0) goto Lff
            r7 = r6[r2]
            boolean r7 = r7.endsWith(r10)
            if (r7 != 0) goto Lff
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r8 = r6[r2]
            java.lang.String r7 = J3.B.a(r7, r8, r10)
            r6[r2] = r7
            goto Lff
        Lc2:
            int r8 = r7.length
            if (r8 <= r9) goto Lde
            boolean r8 = r7[r9]
            if (r8 == 0) goto Lde
            r8 = r6[r2]
            boolean r8 = r8.endsWith(r10)
            if (r8 != 0) goto Lde
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r9 = r6[r2]
            java.lang.String r8 = J3.B.a(r8, r9, r10)
            r6[r2] = r8
        Lde:
            int r8 = r7.length
            if (r8 <= 0) goto Lff
            boolean r7 = r7[r2]
            if (r7 == 0) goto Lff
            r7 = r6[r2]
            java.lang.String r8 = "const "
            boolean r7 = r7.startsWith(r8)
            if (r7 != 0) goto Lff
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>(r8)
            r8 = r6[r2]
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            r6[r2] = r7
        Lff:
            java.lang.annotation.Annotation r7 = r12.by(r14)
            boolean r8 = r7 instanceof org.bytedeco.javacpp.annotation.ByPtrPtr
            if (r8 == 0) goto L117
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r8 = r6[r2]
            java.lang.String r9 = "*"
            java.lang.String r7 = J3.B.a(r7, r8, r9)
            r6[r2] = r7
            goto L13c
        L117:
            boolean r7 = r7 instanceof org.bytedeco.javacpp.annotation.ByPtrRef
            if (r7 == 0) goto L13c
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r8 = r6[r2]
            java.lang.String r9 = "&"
            java.lang.String r7 = J3.B.a(r7, r8, r9)
            r6[r2] = r7
            goto L13c
        L12b:
            boolean r8 = r7 instanceof org.bytedeco.javacpp.annotation.Adapter
            if (r8 != 0) goto L13b
            java.lang.Class r7 = r7.annotationType()
            java.lang.Class<org.bytedeco.javacpp.annotation.Adapter> r8 = org.bytedeco.javacpp.annotation.Adapter.class
            boolean r7 = r7.isAnnotationPresent(r8)
            if (r7 == 0) goto L13c
        L13b:
            r5 = r9
        L13c:
            int r3 = r3 + 1
            goto L7
        L140:
            if (r4 == 0) goto L14b
            if (r5 != 0) goto L14b
            org.bytedeco.javacpp.tools.Logger r0 = r12.logger
            java.lang.String r1 = "Without \"Adapter\", \"Cast\" and \"Const\" annotations are mutually exclusive."
            r0.warn(r1)
        L14b:
            if (r6 != 0) goto L152
            java.lang.String[] r12 = r12.cppTypeName(r13, r14)
            return r12
        L152:
            return r6
    }

    public java.lang.String[] cppFunctionTypeName(java.lang.reflect.Method... r14) {
            r13 = this;
            r0 = 0
            r1 = 0
            if (r14 == 0) goto L10
            int r2 = r14.length
            r3 = r0
        L6:
            if (r3 >= r2) goto L10
            r4 = r14[r3]
            if (r4 == 0) goto Ld
            goto L11
        Ld:
            int r3 = r3 + 1
            goto L6
        L10:
            r4 = r1
        L11:
            if (r4 != 0) goto L14
            return r1
        L14:
            java.lang.Class r2 = r4.getDeclaringClass()
            java.lang.Class<org.bytedeco.javacpp.annotation.Convention> r3 = org.bytedeco.javacpp.annotation.Convention.class
            java.lang.annotation.Annotation r3 = r2.getAnnotation(r3)
            org.bytedeco.javacpp.annotation.Convention r3 = (org.bytedeco.javacpp.annotation.Convention) r3
            java.lang.String r5 = ""
            if (r3 != 0) goto L26
            r3 = r5
            goto L3b
        L26:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r3 = r3.value()
            r6.append(r3)
            java.lang.String r3 = " "
            r6.append(r3)
            java.lang.String r3 = r6.toString()
        L3b:
            java.lang.Class<org.bytedeco.javacpp.FunctionPointer> r6 = org.bytedeco.javacpp.FunctionPointer.class
            boolean r7 = r6.isAssignableFrom(r2)
            if (r7 == 0) goto L4c
            java.lang.Class<org.bytedeco.javacpp.annotation.Namespace> r7 = org.bytedeco.javacpp.annotation.Namespace.class
            java.lang.annotation.Annotation r7 = r2.getAnnotation(r7)
            org.bytedeco.javacpp.annotation.Namespace r7 = (org.bytedeco.javacpp.annotation.Namespace) r7
            goto L4d
        L4c:
            r7 = r1
        L4d:
            if (r7 == 0) goto L5a
            java.lang.String r8 = r7.value()
            int r8 = r8.length()
            if (r8 != 0) goto L5a
            goto L5b
        L5a:
            r1 = r7
        L5b:
            if (r1 != 0) goto L5e
            goto L62
        L5e:
            java.lang.String r5 = r1.value()
        L62:
            int r7 = r5.length()
            if (r7 <= 0) goto L74
            java.lang.String r7 = "::"
            boolean r8 = r5.endsWith(r7)
            if (r8 != 0) goto L74
            java.lang.String r5 = r5.concat(r7)
        L74:
            java.lang.Class r7 = r4.getReturnType()
            java.lang.Class[] r8 = r4.getParameterTypes()
            java.lang.annotation.Annotation[] r9 = r4.getAnnotations()
            java.lang.annotation.Annotation[][] r10 = r4.getParameterAnnotations()
            java.lang.String[] r7 = r13.cppAnnotationTypeName(r7, r9)
            java.lang.String r11 = valueTypeName(r7)
            org.bytedeco.javacpp.tools.AdapterInformation r9 = r13.adapterInformation(r0, r11, r9)
            r11 = 1
            if (r9 == 0) goto L9e
            java.lang.String r12 = r9.cast
            int r12 = r12.length()
            if (r12 <= 0) goto L9e
            java.lang.String r7 = r9.cast
            goto Lb1
        L9e:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r12 = r7[r0]
            r9.append(r12)
            r7 = r7[r11]
            r9.append(r7)
            java.lang.String r7 = r9.toString()
        Lb1:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r9.append(r7)
            java.lang.String r7 = " ("
            r9.append(r7)
            r9.append(r3)
            r9.append(r5)
            java.lang.String r3 = "*"
            r9.append(r3)
            java.lang.String r3 = r9.toString()
            r14 = r14[r0]
            java.lang.String r5 = ")"
            if (r4 != r14) goto L175
            boolean r14 = r6.isAssignableFrom(r2)
            if (r14 == 0) goto L104
            if (r1 == 0) goto L104
            int r14 = r8.length
            if (r14 == 0) goto Le8
            java.lang.Class<org.bytedeco.javacpp.Pointer> r14 = org.bytedeco.javacpp.Pointer.class
            r6 = r8[r0]
            boolean r14 = r14.isAssignableFrom(r6)
            if (r14 != 0) goto L104
        Le8:
            org.bytedeco.javacpp.tools.Logger r14 = r13.logger
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "First parameter of caller method call() or apply() for member function pointer "
            r6.<init>(r7)
            java.lang.String r7 = r2.getCanonicalName()
            r6.append(r7)
            java.lang.String r7 = " is not a Pointer. Compilation will most likely fail."
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            r14.warn(r6)
        L104:
            if (r1 != 0) goto L108
            r14 = r0
            goto L109
        L108:
            r14 = r11
        L109:
            java.lang.String r1 = ")("
        L10b:
            int r6 = r8.length
            if (r14 >= r6) goto L171
            r6 = r8[r14]
            r7 = r10[r14]
            java.lang.String[] r6 = r13.cppAnnotationTypeName(r6, r7)
            java.lang.String r7 = valueTypeName(r6)
            r9 = r10[r14]
            org.bytedeco.javacpp.tools.AdapterInformation r7 = r13.adapterInformation(r0, r7, r9)
            if (r7 == 0) goto L12c
            boolean r9 = r7.constant
            if (r9 == 0) goto L12c
            java.lang.String r9 = "const "
            java.lang.String r1 = A.c.d(r1, r9)
        L12c:
            java.lang.String r9 = " arg"
            if (r7 == 0) goto L14c
            java.lang.String r12 = r7.cast
            int r12 = r12.length()
            if (r12 <= 0) goto L14c
            java.lang.StringBuilder r1 = G3.f.c(r1)
            java.lang.String r6 = r7.cast
            r1.append(r6)
            r1.append(r9)
            r1.append(r14)
            java.lang.String r1 = r1.toString()
            goto L164
        L14c:
            java.lang.StringBuilder r1 = G3.f.c(r1)
            r7 = r6[r0]
            r1.append(r7)
            r1.append(r9)
            r1.append(r14)
            r6 = r6[r11]
            r1.append(r6)
            java.lang.String r1 = r1.toString()
        L164:
            int r6 = r8.length
            int r6 = r6 - r11
            if (r14 >= r6) goto L16e
            java.lang.String r6 = ", "
            java.lang.String r1 = A.c.d(r1, r6)
        L16e:
            int r14 = r14 + 1
            goto L10b
        L171:
            java.lang.String r5 = A.c.d(r1, r5)
        L175:
            boolean r13 = constFunction(r2, r4)
            if (r13 == 0) goto L181
            java.lang.String r13 = " const"
            java.lang.String r5 = A.c.d(r5, r13)
        L181:
            boolean r13 = noexceptFunction(r2, r4)
            if (r13 == 0) goto L18d
            java.lang.String r13 = " noexcept"
            java.lang.String r5 = A.c.d(r5, r13)
        L18d:
            java.lang.String[] r13 = new java.lang.String[]{r3, r5}
            return r13
    }

    public java.lang.String[] cppTypeName(java.lang.Class<?> r2) {
            r1 = this;
            r0 = 0
            java.lang.String[] r1 = r1.cppTypeName(r2, r0)
            return r1
    }

    public java.lang.String[] cppTypeName(java.lang.Class<?> r3, java.lang.annotation.Annotation[] r4) {
            r2 = this;
            java.lang.Class<java.nio.Buffer> r0 = java.nio.Buffer.class
            java.lang.String r1 = ""
            if (r3 == r0) goto L127
            java.lang.Class<org.bytedeco.javacpp.Pointer> r0 = org.bytedeco.javacpp.Pointer.class
            if (r3 != r0) goto Lc
            goto L127
        Lc:
            java.lang.Class<byte[]> r0 = byte[].class
            if (r3 == r0) goto L124
            java.lang.Class<java.nio.ByteBuffer> r0 = java.nio.ByteBuffer.class
            if (r3 == r0) goto L124
            java.lang.Class<org.bytedeco.javacpp.BytePointer> r0 = org.bytedeco.javacpp.BytePointer.class
            if (r3 != r0) goto L1a
            goto L124
        L1a:
            java.lang.Class<short[]> r0 = short[].class
            if (r3 == r0) goto L121
            java.lang.Class<java.nio.ShortBuffer> r0 = java.nio.ShortBuffer.class
            if (r3 == r0) goto L121
            java.lang.Class<org.bytedeco.javacpp.ShortPointer> r0 = org.bytedeco.javacpp.ShortPointer.class
            if (r3 != r0) goto L28
            goto L121
        L28:
            java.lang.Class<int[]> r0 = int[].class
            if (r3 == r0) goto L11e
            java.lang.Class<java.nio.IntBuffer> r0 = java.nio.IntBuffer.class
            if (r3 == r0) goto L11e
            java.lang.Class<org.bytedeco.javacpp.IntPointer> r0 = org.bytedeco.javacpp.IntPointer.class
            if (r3 != r0) goto L36
            goto L11e
        L36:
            java.lang.Class<long[]> r0 = long[].class
            if (r3 == r0) goto L11b
            java.lang.Class<java.nio.LongBuffer> r0 = java.nio.LongBuffer.class
            if (r3 == r0) goto L11b
            java.lang.Class<org.bytedeco.javacpp.LongPointer> r0 = org.bytedeco.javacpp.LongPointer.class
            if (r3 != r0) goto L44
            goto L11b
        L44:
            java.lang.Class<float[]> r0 = float[].class
            if (r3 == r0) goto L118
            java.lang.Class<java.nio.FloatBuffer> r0 = java.nio.FloatBuffer.class
            if (r3 == r0) goto L118
            java.lang.Class<org.bytedeco.javacpp.FloatPointer> r0 = org.bytedeco.javacpp.FloatPointer.class
            if (r3 != r0) goto L52
            goto L118
        L52:
            java.lang.Class<double[]> r0 = double[].class
            if (r3 == r0) goto L115
            java.lang.Class<java.nio.DoubleBuffer> r0 = java.nio.DoubleBuffer.class
            if (r3 == r0) goto L115
            java.lang.Class<org.bytedeco.javacpp.DoublePointer> r0 = org.bytedeco.javacpp.DoublePointer.class
            if (r3 != r0) goto L60
            goto L115
        L60:
            java.lang.Class<char[]> r0 = char[].class
            if (r3 == r0) goto L112
            java.lang.Class<java.nio.CharBuffer> r0 = java.nio.CharBuffer.class
            if (r3 == r0) goto L112
            java.lang.Class<org.bytedeco.javacpp.CharPointer> r0 = org.bytedeco.javacpp.CharPointer.class
            if (r3 != r0) goto L6e
            goto L112
        L6e:
            java.lang.Class<boolean[]> r0 = boolean[].class
            if (r3 == r0) goto L10f
            java.lang.Class<org.bytedeco.javacpp.BooleanPointer> r0 = org.bytedeco.javacpp.BooleanPointer.class
            if (r3 != r0) goto L78
            goto L10f
        L78:
            java.lang.Class<org.bytedeco.javacpp.PointerPointer> r0 = org.bytedeco.javacpp.PointerPointer.class
            if (r3 != r0) goto L80
            java.lang.String r2 = "void**"
            goto L129
        L80:
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            if (r3 != r0) goto L92
            boolean r2 = asUtf16(r4)
            if (r2 == 0) goto L8e
            java.lang.String r2 = "const char16_t*"
            goto L129
        L8e:
            java.lang.String r2 = "const char*"
            goto L129
        L92:
            java.lang.Class r4 = java.lang.Byte.TYPE
            if (r3 != r4) goto L9a
            java.lang.String r2 = "signed char"
            goto L129
        L9a:
            java.lang.Class r4 = java.lang.Long.TYPE
            if (r3 != r4) goto La2
            java.lang.String r2 = "jlong"
            goto L129
        La2:
            java.lang.Class r4 = java.lang.Character.TYPE
            if (r3 != r4) goto Laa
            java.lang.String r2 = "char16_t"
            goto L129
        Laa:
            java.lang.Class r4 = java.lang.Boolean.TYPE
            if (r3 != r4) goto Lb2
            java.lang.String r2 = "unsigned char"
            goto L129
        Lb2:
            boolean r4 = r3.isPrimitive()
            if (r4 == 0) goto Lbe
            java.lang.String r2 = r3.getName()
            goto L129
        Lbe:
            java.lang.Class<org.bytedeco.javacpp.FunctionPointer> r4 = org.bytedeco.javacpp.FunctionPointer.class
            boolean r4 = r4.isAssignableFrom(r3)
            if (r4 == 0) goto Ld6
            java.lang.reflect.Method[] r4 = r3.getDeclaredMethods()
            r0 = 0
            java.lang.reflect.Method[] r3 = functionMethods(r3, r4, r0)
            java.lang.String[] r2 = r2.cppFunctionTypeName(r3)
            if (r2 == 0) goto L10d
            return r2
        Ld6:
            java.lang.String r4 = cppScopeName(r3)
            int r0 = r4.length()
            if (r0 <= 0) goto Lf1
            java.lang.Class<java.lang.Enum> r2 = java.lang.Enum.class
            boolean r2 = r2.isAssignableFrom(r3)
            if (r2 == 0) goto Lea
            r2 = r1
            goto Lec
        Lea:
            java.lang.String r2 = "*"
        Lec:
            java.lang.String r2 = r4.concat(r2)
            goto L129
        Lf1:
            org.bytedeco.javacpp.tools.Logger r2 = r2.logger
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "The class "
            r4.<init>(r0)
            java.lang.String r3 = r3.getCanonicalName()
            r4.append(r3)
            java.lang.String r3 = " does not map to any C++ type. Compilation will most likely fail."
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r2.warn(r3)
        L10d:
            r2 = r1
            goto L129
        L10f:
            java.lang.String r2 = "unsigned char*"
            goto L129
        L112:
            java.lang.String r2 = "char16_t*"
            goto L129
        L115:
            java.lang.String r2 = "double*"
            goto L129
        L118:
            java.lang.String r2 = "float*"
            goto L129
        L11b:
            java.lang.String r2 = "jlong*"
            goto L129
        L11e:
            java.lang.String r2 = "int*"
            goto L129
        L121:
            java.lang.String r2 = "short*"
            goto L129
        L124:
            java.lang.String r2 = "signed char*"
            goto L129
        L127:
            java.lang.String r2 = "void*"
        L129:
            java.lang.String[] r2 = new java.lang.String[]{r2, r1}
            return r2
    }

    public java.lang.String[] cppTypeName(org.bytedeco.javacpp.tools.MethodInformation r4, int r5) {
            r3 = this;
            java.lang.annotation.Annotation[][] r0 = r4.parameterAnnotations
            r0 = r0[r5]
            int r1 = r0.length
            if (r1 != 0) goto L29
            java.lang.reflect.Method r1 = r4.pairedMethod
            if (r1 == 0) goto L29
            java.lang.Class<?>[] r2 = r4.parameterTypes
            int r2 = r2.length
            int r2 = r2 + (-1)
            if (r5 != r2) goto L29
            boolean r2 = r4.valueSetter
            if (r2 != 0) goto L1a
            boolean r2 = r4.memberSetter
            if (r2 == 0) goto L29
        L1a:
            java.lang.Class r5 = r1.getReturnType()
            java.lang.reflect.Method r4 = r4.pairedMethod
            java.lang.annotation.Annotation[] r4 = r4.getAnnotations()
            java.lang.String[] r3 = r3.cppTypeName(r5, r4)
            return r3
        L29:
            java.lang.Class<?>[] r4 = r4.parameterTypes
            r4 = r4[r5]
            java.lang.String[] r3 = r3.cppTypeName(r4, r0)
            return r3
    }

    public java.lang.String enumValueType(java.lang.Class<?> r5) {
            r4 = this;
            java.lang.String r0 = "Field \"value\" of enum type \""
            java.lang.String r1 = "value"
            java.lang.reflect.Field r1 = r5.getField(r1)     // Catch: java.lang.NoSuchFieldException -> L35
            java.lang.Class r2 = r1.getType()     // Catch: java.lang.NoSuchFieldException -> L35
            boolean r2 = r2.isPrimitive()     // Catch: java.lang.NoSuchFieldException -> L35
            if (r2 != 0) goto L2c
            org.bytedeco.javacpp.tools.Logger r2 = r4.logger     // Catch: java.lang.NoSuchFieldException -> L35
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.NoSuchFieldException -> L35
            r3.<init>(r0)     // Catch: java.lang.NoSuchFieldException -> L35
            java.lang.String r0 = r5.getCanonicalName()     // Catch: java.lang.NoSuchFieldException -> L35
            r3.append(r0)     // Catch: java.lang.NoSuchFieldException -> L35
            java.lang.String r0 = "\" is not of a primitive type. Compilation will most likely fail."
            r3.append(r0)     // Catch: java.lang.NoSuchFieldException -> L35
            java.lang.String r0 = r3.toString()     // Catch: java.lang.NoSuchFieldException -> L35
            r2.warn(r0)     // Catch: java.lang.NoSuchFieldException -> L35
        L2c:
            java.lang.Class r0 = r1.getType()     // Catch: java.lang.NoSuchFieldException -> L35
            java.lang.String r4 = r0.getName()     // Catch: java.lang.NoSuchFieldException -> L35
            return r4
        L35:
            org.bytedeco.javacpp.tools.Logger r4 = r4.logger
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Field \"value\" missing from enum type \""
            r0.<init>(r1)
            java.lang.String r5 = r5.getCanonicalName()
            r0.append(r5)
            java.lang.String r5 = ". Compilation will most likely fail."
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            r4.warn(r5)
            r4 = 0
            return r4
    }

    public boolean generate(java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.Class<?>... r21) throws java.io.IOException {
            r13 = this;
            r10 = r16
            r11 = r17
            java.io.PrintWriter r2 = new java.io.PrintWriter     // Catch: java.lang.Throwable -> L66
            org.bytedeco.javacpp.tools.Generator$1 r3 = new org.bytedeco.javacpp.tools.Generator$1     // Catch: java.lang.Throwable -> L66
            r3.<init>(r13)     // Catch: java.lang.Throwable -> L66
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L66
            r13.out = r2     // Catch: java.lang.Throwable -> L66
            r2 = 0
            r13.reflectConfigOut = r2     // Catch: java.lang.Throwable -> L66
            r13.jniConfigOut = r2     // Catch: java.lang.Throwable -> L66
            r13.out2 = r2     // Catch: java.lang.Throwable -> L66
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap     // Catch: java.lang.Throwable -> L66
            r2.<init>()     // Catch: java.lang.Throwable -> L66
            r13.callbacks = r2     // Catch: java.lang.Throwable -> L66
            org.bytedeco.javacpp.tools.IndexedSet r2 = new org.bytedeco.javacpp.tools.IndexedSet     // Catch: java.lang.Throwable -> L66
            r2.<init>()     // Catch: java.lang.Throwable -> L66
            r13.functions = r2     // Catch: java.lang.Throwable -> L66
            org.bytedeco.javacpp.tools.IndexedSet r2 = new org.bytedeco.javacpp.tools.IndexedSet     // Catch: java.lang.Throwable -> L66
            r2.<init>()     // Catch: java.lang.Throwable -> L66
            r13.deallocators = r2     // Catch: java.lang.Throwable -> L66
            org.bytedeco.javacpp.tools.IndexedSet r2 = new org.bytedeco.javacpp.tools.IndexedSet     // Catch: java.lang.Throwable -> L66
            r2.<init>()     // Catch: java.lang.Throwable -> L66
            r13.arrayDeallocators = r2     // Catch: java.lang.Throwable -> L66
            org.bytedeco.javacpp.tools.IndexedSet r2 = new org.bytedeco.javacpp.tools.IndexedSet     // Catch: java.lang.Throwable -> L66
            r2.<init>()     // Catch: java.lang.Throwable -> L66
            r13.jclasses = r2     // Catch: java.lang.Throwable -> L66
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap     // Catch: java.lang.Throwable -> L66
            r2.<init>()     // Catch: java.lang.Throwable -> L66
            r13.members = r2     // Catch: java.lang.Throwable -> L66
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap     // Catch: java.lang.Throwable -> L66
            r2.<init>()     // Catch: java.lang.Throwable -> L66
            r13.virtualFunctions = r2     // Catch: java.lang.Throwable -> L66
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap     // Catch: java.lang.Throwable -> L66
            r2.<init>()     // Catch: java.lang.Throwable -> L66
            r13.virtualMembers = r2     // Catch: java.lang.Throwable -> L66
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap     // Catch: java.lang.Throwable -> L66
            r2.<init>()     // Catch: java.lang.Throwable -> L66
            r13.annotationCache = r2     // Catch: java.lang.Throwable -> L66
            r12 = 0
            r13.mayThrowExceptions = r12     // Catch: java.lang.Throwable -> L66
            r13.usesAdapters = r12     // Catch: java.lang.Throwable -> L66
            r13.passesStrings = r12     // Catch: java.lang.Throwable -> L66
            if (r19 == 0) goto L69
            boolean r2 = r19.isEmpty()     // Catch: java.lang.Throwable -> L66
            if (r2 == 0) goto L81
            goto L69
        L66:
            r0 = move-exception
            goto L1ab
        L69:
            java.util.List<java.lang.Class> r2 = org.bytedeco.javacpp.tools.Generator.baseClasses     // Catch: java.lang.Throwable -> L66
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L66
        L6f:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> L66
            if (r3 == 0) goto L81
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> L66
            java.lang.Class r3 = (java.lang.Class) r3     // Catch: java.lang.Throwable -> L66
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r4 = r13.jclasses     // Catch: java.lang.Throwable -> L66
            r4.index(r3)     // Catch: java.lang.Throwable -> L66
            goto L6f
        L81:
            r4 = 1
            r5 = 1
            r2 = 1
            r3 = 1
            r1 = r13
            r6 = r18
            r7 = r19
            r8 = r20
            r9 = r21
            boolean r2 = r1.classes(r2, r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L66
            if (r2 == 0) goto L18e
            java.io.File r2 = new java.io.File     // Catch: java.lang.Throwable -> L66
            r2.<init>(r14)     // Catch: java.lang.Throwable -> L66
            java.io.File r3 = r2.getParentFile()     // Catch: java.lang.Throwable -> L66
            if (r3 == 0) goto La2
            r3.mkdirs()     // Catch: java.lang.Throwable -> L66
        La2:
            java.lang.String r3 = r13.encoding     // Catch: java.lang.Throwable -> L66
            if (r3 == 0) goto Lae
            java.io.PrintWriter r3 = new java.io.PrintWriter     // Catch: java.lang.Throwable -> L66
            java.lang.String r4 = r13.encoding     // Catch: java.lang.Throwable -> L66
            r3.<init>(r2, r4)     // Catch: java.lang.Throwable -> L66
            goto Lb3
        Lae:
            java.io.PrintWriter r3 = new java.io.PrintWriter     // Catch: java.lang.Throwable -> L66
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L66
        Lb3:
            r13.out = r3     // Catch: java.lang.Throwable -> L66
            java.lang.String r2 = "Generating "
            if (r11 == 0) goto Lee
            org.bytedeco.javacpp.tools.Logger r3 = r13.logger     // Catch: java.lang.Throwable -> L66
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L66
            r4.<init>()     // Catch: java.lang.Throwable -> L66
            r4.append(r2)     // Catch: java.lang.Throwable -> L66
            r4.append(r11)     // Catch: java.lang.Throwable -> L66
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L66
            r3.info(r4)     // Catch: java.lang.Throwable -> L66
            java.io.File r3 = new java.io.File     // Catch: java.lang.Throwable -> L66
            r3.<init>(r11)     // Catch: java.lang.Throwable -> L66
            java.io.File r4 = r3.getParentFile()     // Catch: java.lang.Throwable -> L66
            if (r4 == 0) goto Ldb
            r4.mkdirs()     // Catch: java.lang.Throwable -> L66
        Ldb:
            java.lang.String r4 = r13.encoding     // Catch: java.lang.Throwable -> L66
            if (r4 == 0) goto Le7
            java.io.PrintWriter r4 = new java.io.PrintWriter     // Catch: java.lang.Throwable -> L66
            java.lang.String r5 = r13.encoding     // Catch: java.lang.Throwable -> L66
            r4.<init>(r3, r5)     // Catch: java.lang.Throwable -> L66
            goto Lec
        Le7:
            java.io.PrintWriter r4 = new java.io.PrintWriter     // Catch: java.lang.Throwable -> L66
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L66
        Lec:
            r13.out2 = r4     // Catch: java.lang.Throwable -> L66
        Lee:
            if (r15 == 0) goto L125
            org.bytedeco.javacpp.tools.Logger r3 = r13.logger     // Catch: java.lang.Throwable -> L66
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L66
            r4.<init>()     // Catch: java.lang.Throwable -> L66
            r4.append(r2)     // Catch: java.lang.Throwable -> L66
            r4.append(r15)     // Catch: java.lang.Throwable -> L66
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L66
            r3.info(r4)     // Catch: java.lang.Throwable -> L66
            java.io.File r3 = new java.io.File     // Catch: java.lang.Throwable -> L66
            r3.<init>(r15)     // Catch: java.lang.Throwable -> L66
            java.io.File r0 = r3.getParentFile()     // Catch: java.lang.Throwable -> L66
            if (r0 == 0) goto L112
            r0.mkdirs()     // Catch: java.lang.Throwable -> L66
        L112:
            java.lang.String r0 = r13.encoding     // Catch: java.lang.Throwable -> L66
            if (r0 == 0) goto L11e
            java.io.PrintWriter r0 = new java.io.PrintWriter     // Catch: java.lang.Throwable -> L66
            java.lang.String r4 = r13.encoding     // Catch: java.lang.Throwable -> L66
            r0.<init>(r3, r4)     // Catch: java.lang.Throwable -> L66
            goto L123
        L11e:
            java.io.PrintWriter r0 = new java.io.PrintWriter     // Catch: java.lang.Throwable -> L66
            r0.<init>(r3)     // Catch: java.lang.Throwable -> L66
        L123:
            r13.jniConfigOut = r0     // Catch: java.lang.Throwable -> L66
        L125:
            if (r10 == 0) goto L15c
            org.bytedeco.javacpp.tools.Logger r0 = r13.logger     // Catch: java.lang.Throwable -> L66
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L66
            r3.<init>()     // Catch: java.lang.Throwable -> L66
            r3.append(r2)     // Catch: java.lang.Throwable -> L66
            r3.append(r10)     // Catch: java.lang.Throwable -> L66
            java.lang.String r2 = r3.toString()     // Catch: java.lang.Throwable -> L66
            r0.info(r2)     // Catch: java.lang.Throwable -> L66
            java.io.File r0 = new java.io.File     // Catch: java.lang.Throwable -> L66
            r0.<init>(r10)     // Catch: java.lang.Throwable -> L66
            java.io.File r2 = r0.getParentFile()     // Catch: java.lang.Throwable -> L66
            if (r2 == 0) goto L149
            r2.mkdirs()     // Catch: java.lang.Throwable -> L66
        L149:
            java.lang.String r2 = r13.encoding     // Catch: java.lang.Throwable -> L66
            if (r2 == 0) goto L155
            java.io.PrintWriter r2 = new java.io.PrintWriter     // Catch: java.lang.Throwable -> L66
            java.lang.String r3 = r13.encoding     // Catch: java.lang.Throwable -> L66
            r2.<init>(r0, r3)     // Catch: java.lang.Throwable -> L66
            goto L15a
        L155:
            java.io.PrintWriter r2 = new java.io.PrintWriter     // Catch: java.lang.Throwable -> L66
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L66
        L15a:
            r13.reflectConfigOut = r2     // Catch: java.lang.Throwable -> L66
        L15c:
            boolean r2 = r13.mayThrowExceptions     // Catch: java.lang.Throwable -> L66
            boolean r3 = r13.usesAdapters     // Catch: java.lang.Throwable -> L66
            boolean r4 = r13.passesStrings     // Catch: java.lang.Throwable -> L66
            boolean r5 = r13.accessesEnums     // Catch: java.lang.Throwable -> L66
            r1 = r13
            r6 = r18
            r7 = r19
            r8 = r20
            r9 = r21
            boolean r0 = r1.classes(r2, r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L66
            java.io.PrintWriter r2 = r13.out
            if (r2 == 0) goto L178
            r2.close()
        L178:
            java.io.PrintWriter r2 = r13.out2
            if (r2 == 0) goto L17f
            r2.close()
        L17f:
            java.io.PrintWriter r2 = r13.jniConfigOut
            if (r2 == 0) goto L186
            r2.close()
        L186:
            java.io.PrintWriter r1 = r13.reflectConfigOut
            if (r1 == 0) goto L18d
            r1.close()
        L18d:
            return r0
        L18e:
            java.io.PrintWriter r0 = r13.out
            if (r0 == 0) goto L195
            r0.close()
        L195:
            java.io.PrintWriter r0 = r13.out2
            if (r0 == 0) goto L19c
            r0.close()
        L19c:
            java.io.PrintWriter r0 = r13.jniConfigOut
            if (r0 == 0) goto L1a3
            r0.close()
        L1a3:
            java.io.PrintWriter r0 = r13.reflectConfigOut
            if (r0 == 0) goto L1aa
            r0.close()
        L1aa:
            return r12
        L1ab:
            java.io.PrintWriter r2 = r13.out
            if (r2 == 0) goto L1b2
            r2.close()
        L1b2:
            java.io.PrintWriter r2 = r13.out2
            if (r2 == 0) goto L1b9
            r2.close()
        L1b9:
            java.io.PrintWriter r2 = r13.jniConfigOut
            if (r2 == 0) goto L1c0
            r2.close()
        L1c0:
            java.io.PrintWriter r1 = r13.reflectConfigOut
            if (r1 == 0) goto L1c7
            r1.close()
        L1c7:
            throw r0
    }

    public org.bytedeco.javacpp.tools.MethodInformation methodInformation(java.lang.reflect.Method r41) {
            r40 = this;
            r0 = r40
            r1 = r41
            org.bytedeco.javacpp.tools.MethodInformation r2 = new org.bytedeco.javacpp.tools.MethodInformation
            r2.<init>()
            java.lang.Class r3 = r1.getDeclaringClass()
            r2.cls = r3
            r2.method = r1
            java.lang.annotation.Annotation[] r3 = r1.getAnnotations()
            r2.annotations = r3
            int r3 = r1.getModifiers()
            r2.modifiers = r3
            java.lang.Class r3 = r1.getReturnType()
            r2.returnType = r3
            java.lang.String r3 = r1.getName()
            r2.name = r3
            java.lang.Class<org.bytedeco.javacpp.annotation.Name> r3 = org.bytedeco.javacpp.annotation.Name.class
            java.lang.annotation.Annotation r4 = r1.getAnnotation(r3)
            org.bytedeco.javacpp.annotation.Name r4 = (org.bytedeco.javacpp.annotation.Name) r4
            r5 = 0
            r6 = 1
            if (r4 == 0) goto L3a
            java.lang.String[] r7 = r4.value()
            goto L40
        L3a:
            java.lang.String[] r7 = new java.lang.String[r6]
            java.lang.String r8 = r2.name
            r7[r5] = r8
        L40:
            r2.memberName = r7
            java.lang.Class<org.bytedeco.javacpp.annotation.Index> r7 = org.bytedeco.javacpp.annotation.Index.class
            java.lang.annotation.Annotation r8 = r1.getAnnotation(r7)
            org.bytedeco.javacpp.annotation.Index r8 = (org.bytedeco.javacpp.annotation.Index) r8
            java.lang.Class<?> r9 = r2.cls
            java.lang.reflect.Method r10 = r2.method
            int r9 = allocatorMax(r9, r10)
            r2.allocatorMax = r9
            if (r8 == 0) goto L5b
            int r9 = r8.value()
            goto L5c
        L5b:
            r9 = r5
        L5c:
            r2.dim = r9
            java.lang.Class[] r9 = r1.getParameterTypes()
            r2.parameterTypes = r9
            java.lang.annotation.Annotation[][] r9 = r1.getParameterAnnotations()
            r2.parameterAnnotations = r9
            java.lang.Class<?> r9 = r2.cls
            java.lang.reflect.Method r10 = r2.method
            boolean r9 = criticalRegion(r9, r10)
            r2.criticalRegion = r9
            java.lang.Class<org.bytedeco.javacpp.annotation.Raw> r9 = org.bytedeco.javacpp.annotation.Raw.class
            boolean r10 = r1.isAnnotationPresent(r9)
            r2.returnRaw = r10
            if (r10 == 0) goto L89
            java.lang.annotation.Annotation r9 = r1.getAnnotation(r9)
            org.bytedeco.javacpp.annotation.Raw r9 = (org.bytedeco.javacpp.annotation.Raw) r9
            boolean r9 = r9.withEnv()
            goto L8a
        L89:
            r9 = r5
        L8a:
            r2.withEnv = r9
            java.lang.annotation.Annotation[][] r9 = r2.parameterAnnotations
            int r9 = r9.length
            boolean[] r9 = new boolean[r9]
            r2.parameterRaw = r9
            r9 = r5
        L94:
            java.lang.annotation.Annotation[][] r10 = r2.parameterAnnotations
            int r10 = r10.length
            if (r9 >= r10) goto Lbc
            r10 = r5
        L9a:
            java.lang.annotation.Annotation[][] r11 = r2.parameterAnnotations
            r11 = r11[r9]
            int r12 = r11.length
            if (r10 >= r12) goto Lb9
            r11 = r11[r10]
            boolean r12 = r11 instanceof org.bytedeco.javacpp.annotation.Raw
            if (r12 == 0) goto Lb6
            boolean[] r12 = r2.parameterRaw
            r12[r9] = r6
            boolean r12 = r2.withEnv
            org.bytedeco.javacpp.annotation.Raw r11 = (org.bytedeco.javacpp.annotation.Raw) r11
            boolean r11 = r11.withEnv()
            r11 = r11 | r12
            r2.withEnv = r11
        Lb6:
            int r10 = r10 + 1
            goto L9a
        Lb9:
            int r9 = r9 + 1
            goto L94
        Lbc:
            java.lang.Class<?> r9 = r2.returnType
            java.lang.Class r10 = java.lang.Void.TYPE
            if (r9 != r10) goto Le0
            java.lang.Class<?>[] r9 = r2.parameterTypes
            int r11 = r9.length
            if (r11 <= 0) goto Lde
            r9 = r9[r5]
            boolean r9 = r9.isArray()
            if (r9 == 0) goto Lde
            java.lang.Class<?>[] r9 = r2.parameterTypes
            r9 = r9[r5]
            java.lang.Class r9 = r9.getComponentType()
            boolean r9 = r9.isPrimitive()
            if (r9 == 0) goto Lde
            goto Le0
        Lde:
            r9 = r5
            goto Le1
        Le0:
            r9 = r6
        Le1:
            java.lang.Class<?> r11 = r2.returnType
            if (r11 == r10) goto Le9
            java.lang.Class<?> r12 = r2.cls
            if (r11 != r12) goto Lf0
        Le9:
            java.lang.Class<?>[] r11 = r2.parameterTypes
            int r11 = r11.length
            if (r11 <= 0) goto Lf0
            r11 = r6
            goto Lf1
        Lf0:
            r11 = r5
        Lf1:
            int r12 = r2.modifiers
            boolean r12 = java.lang.reflect.Modifier.isStatic(r12)
            if (r12 != 0) goto Lff
            java.lang.Class<?> r12 = r2.returnType
            if (r12 != r10) goto Lff
            r12 = r6
            goto L100
        Lff:
            r12 = r5
        L100:
            java.lang.Class r13 = java.lang.Integer.TYPE
            java.lang.Class r14 = java.lang.Long.TYPE
            if (r12 == 0) goto L115
            java.lang.Class<?>[] r15 = r2.parameterTypes
            r16 = r5
            int r5 = r15.length
            if (r5 != r6) goto L117
            r5 = r15[r16]
            if (r5 == r13) goto L113
            if (r5 != r14) goto L117
        L113:
            r5 = r6
            goto L119
        L115:
            r16 = r5
        L117:
            r5 = r16
        L119:
            java.lang.Class<?> r15 = r2.cls
            java.lang.reflect.Method[] r15 = r15.getDeclaredMethods()
            int r6 = r15.length
            r18 = r4
            r20 = r5
            r23 = r8
            r26 = r9
            r4 = r16
            r5 = r4
            r21 = r5
            r22 = r21
            r24 = r22
            r25 = r24
            r8 = 0
            r19 = 0
        L136:
            java.lang.String r9 = "get"
            if (r4 >= r6) goto L34b
            r27 = r4
            r4 = r15[r27]
            r28 = r6
            java.util.Map<java.lang.reflect.Method, org.bytedeco.javacpp.tools.MethodInformation> r6 = r0.annotationCache
            java.lang.Object r6 = r6.get(r4)
            org.bytedeco.javacpp.tools.MethodInformation r6 = (org.bytedeco.javacpp.tools.MethodInformation) r6
            if (r6 != 0) goto L17c
            java.util.Map<java.lang.reflect.Method, org.bytedeco.javacpp.tools.MethodInformation> r6 = r0.annotationCache
            r29 = r11
            org.bytedeco.javacpp.tools.MethodInformation r11 = new org.bytedeco.javacpp.tools.MethodInformation
            r11.<init>()
            r6.put(r4, r11)
            int r6 = r4.getModifiers()
            r11.modifiers = r6
            java.lang.Class r6 = r4.getReturnType()
            r11.returnType = r6
            java.lang.String r6 = r4.getName()
            r11.name = r6
            java.lang.Class[] r6 = r4.getParameterTypes()
            r11.parameterTypes = r6
            java.lang.annotation.Annotation[] r6 = r4.getAnnotations()
            r11.annotations = r6
            java.lang.annotation.Annotation[][] r6 = r4.getParameterAnnotations()
            r11.parameterAnnotations = r6
            r6 = r11
            goto L17e
        L17c:
            r29 = r11
        L17e:
            java.lang.Class<?>[] r11 = r2.parameterTypes
            r30 = r12
            int r12 = r11.length
            r31 = r11
            java.lang.Class<java.lang.Class> r11 = java.lang.Class.class
            if (r12 <= 0) goto L190
            r12 = r31[r16]
            if (r12 != r11) goto L190
            r31 = 1
            goto L192
        L190:
            r31 = r16
        L192:
            java.lang.Class<?>[] r12 = r6.parameterTypes
            r32 = r15
            int r15 = r12.length
            if (r15 <= 0) goto L19f
            r12 = r12[r16]
            if (r12 != r11) goto L19f
            r11 = 1
            goto L1a1
        L19f:
            r11 = r16
        L1a1:
            boolean r12 = r1.equals(r4)
            if (r12 != 0) goto L33f
            int r12 = r6.modifiers
            boolean r12 = java.lang.reflect.Modifier.isNative(r12)
            if (r12 != 0) goto L1b1
            goto L33f
        L1b1:
            java.lang.String r12 = "put"
            if (r26 == 0) goto L1ce
            java.lang.String r15 = r2.name
            boolean r15 = r9.equals(r15)
            if (r15 == 0) goto L1ce
            java.lang.String r15 = r6.name
            boolean r15 = r12.equals(r15)
            if (r15 == 0) goto L1ce
            if (r18 != 0) goto L1ce
            r12 = r16
            r15 = r12
            r33 = r15
            r9 = 1
            goto L1fd
        L1ce:
            if (r29 == 0) goto L1e9
            java.lang.String r15 = r2.name
            boolean r12 = r12.equals(r15)
            if (r12 == 0) goto L1e9
            java.lang.String r12 = r6.name
            boolean r9 = r9.equals(r12)
            if (r9 == 0) goto L1e9
            if (r18 != 0) goto L1e9
            r9 = r16
            r15 = r9
            r33 = r15
            r12 = 1
            goto L1fd
        L1e9:
            java.lang.String r9 = r6.name
            java.lang.String r12 = r2.name
            boolean r9 = r9.equals(r12)
            if (r9 == 0) goto L33f
            r9 = 1
            r2.overloaded = r9
            r9 = r16
            r12 = r9
            r15 = r26
            r33 = r29
        L1fd:
            r35 = r4
            r36 = r9
            r4 = r16
            r34 = 1
        L205:
            java.lang.Class<?>[] r9 = r2.parameterTypes
            r37 = r11
            int r11 = r9.length
            int r11 = r11 - r31
            if (r4 >= r11) goto L22a
            java.lang.Class<?>[] r11 = r6.parameterTypes
            r38 = r12
            int r12 = r11.length
            int r12 = r12 - r37
            if (r4 >= r12) goto L22c
            int r12 = r4 + r31
            r9 = r9[r12]
            int r12 = r4 + r37
            r11 = r11[r12]
            if (r9 == r11) goto L223
            r34 = r16
        L223:
            int r4 = r4 + 1
            r11 = r37
            r12 = r38
            goto L205
        L22a:
            r38 = r12
        L22c:
            if (r34 != 0) goto L230
            goto L33f
        L230:
            if (r36 == 0) goto L24d
            int r4 = r9.length
            if (r4 <= 0) goto L24d
            r4 = r9[r16]
            boolean r4 = r4.isArray()
            if (r4 == 0) goto L24d
            java.lang.Class<?>[] r4 = r2.parameterTypes
            r4 = r4[r16]
            java.lang.Class r4 = r4.getComponentType()
            boolean r4 = r4.isPrimitive()
            if (r4 == 0) goto L24d
            r4 = 1
            goto L24f
        L24d:
            r4 = r16
        L24f:
            if (r38 == 0) goto L26e
            java.lang.Class<?>[] r9 = r6.parameterTypes
            int r11 = r9.length
            if (r11 <= 0) goto L26e
            r9 = r9[r16]
            boolean r9 = r9.isArray()
            if (r9 == 0) goto L26e
            java.lang.Class<?>[] r9 = r6.parameterTypes
            r9 = r9[r16]
            java.lang.Class r9 = r9.getComponentType()
            boolean r9 = r9.isPrimitive()
            if (r9 == 0) goto L26e
            r9 = 1
            goto L270
        L26e:
            r9 = r16
        L270:
            if (r26 == 0) goto L2c3
            java.lang.Class<?>[] r11 = r6.parameterTypes
            int r12 = r11.length
            r34 = r4 ^ 1
            int r12 = r12 - r34
            r34 = r4
            java.lang.Class<?>[] r4 = r2.parameterTypes
            r39 = r9
            int r9 = r4.length
            int r9 = r9 - r31
            if (r12 != r9) goto L2c5
            if (r34 == 0) goto L28e
            int r9 = r4.length
            r17 = 1
            int r9 = r9 + (-1)
            r4 = r4[r9]
            goto L292
        L28e:
            r17 = 1
            java.lang.Class<?> r4 = r2.returnType
        L292:
            int r9 = r11.length
            int r9 = r9 + (-1)
            r9 = r11[r9]
            if (r4 != r9) goto L2c5
            java.lang.Class<?> r4 = r6.returnType
            if (r4 == r10) goto L2a1
            java.lang.Class<?> r9 = r2.cls
            if (r4 != r9) goto L2c5
        L2a1:
            java.lang.annotation.Annotation[][] r4 = r6.parameterAnnotations
            int r9 = r4.length
            r17 = 1
            int r9 = r9 + (-1)
            r9 = r4[r9]
            int r9 = r9.length
            if (r9 == 0) goto L2ba
            int r9 = r4.length
            int r9 = r9 + (-1)
            r4 = r4[r9]
            java.lang.annotation.Annotation[] r9 = r2.annotations
            boolean r4 = java.util.Arrays.equals(r4, r9)
            if (r4 == 0) goto L2c5
        L2ba:
            r22 = r15
            r5 = r34
            r8 = r35
            r21 = r36
            goto L310
        L2c3:
            r39 = r9
        L2c5:
            if (r29 == 0) goto L310
            java.lang.Class<?>[] r4 = r2.parameterTypes
            int r9 = r4.length
            r11 = r39 ^ 1
            int r9 = r9 - r11
            java.lang.Class<?>[] r11 = r6.parameterTypes
            int r12 = r11.length
            int r12 = r12 - r37
            if (r9 != r12) goto L310
            if (r39 == 0) goto L2de
            int r9 = r11.length
            r17 = 1
            int r9 = r9 + (-1)
            r9 = r11[r9]
            goto L2e2
        L2de:
            r17 = 1
            java.lang.Class<?> r9 = r6.returnType
        L2e2:
            int r11 = r4.length
            int r11 = r11 + (-1)
            r4 = r4[r11]
            if (r9 != r4) goto L310
            java.lang.Class<?> r4 = r2.returnType
            if (r4 == r10) goto L2f1
            java.lang.Class<?> r9 = r2.cls
            if (r4 != r9) goto L310
        L2f1:
            java.lang.annotation.Annotation[][] r4 = r2.parameterAnnotations
            int r9 = r4.length
            r17 = 1
            int r9 = r9 + (-1)
            r9 = r4[r9]
            int r9 = r9.length
            if (r9 == 0) goto L30a
            int r9 = r4.length
            int r9 = r9 + (-1)
            r4 = r4[r9]
            java.lang.annotation.Annotation[] r6 = r6.annotations
            boolean r4 = java.util.Arrays.equals(r4, r6)
            if (r4 == 0) goto L310
        L30a:
            r25 = r33
            r8 = r35
            r24 = r38
        L310:
            if (r22 != 0) goto L314
            if (r25 == 0) goto L33f
        L314:
            r12 = r31
        L316:
            java.lang.Class<?>[] r4 = r2.parameterTypes
            int r4 = r4.length
            if (r12 >= r4) goto L33f
            boolean r4 = r1.isAnnotationPresent(r7)
            if (r4 != 0) goto L33c
            if (r8 == 0) goto L329
            boolean r4 = r8.isAnnotationPresent(r7)
            if (r4 != 0) goto L33c
        L329:
            java.lang.Class<?>[] r4 = r2.parameterTypes
            r6 = r4[r12]
            if (r6 == r13) goto L33c
            if (r6 == r14) goto L33c
            int r4 = r4.length
            r17 = 1
            int r4 = r4 + (-1)
            r22 = r16
            if (r12 >= r4) goto L33c
            r25 = r22
        L33c:
            int r12 = r12 + 1
            goto L316
        L33f:
            int r4 = r27 + 1
            r6 = r28
            r11 = r29
            r12 = r30
            r15 = r32
            goto L136
        L34b:
            r29 = r11
            r30 = r12
            java.lang.annotation.Annotation[] r4 = r2.annotations
            java.lang.annotation.Annotation r4 = r0.behavior(r4)
            if (r26 == 0) goto L362
            boolean r6 = r4 instanceof org.bytedeco.javacpp.annotation.ValueGetter
            if (r6 == 0) goto L362
            r6 = 1
            r2.valueGetter = r6
            r2.noReturnGetter = r5
            goto L46c
        L362:
            r6 = 1
            if (r29 == 0) goto L36d
            boolean r11 = r4 instanceof org.bytedeco.javacpp.annotation.ValueSetter
            if (r11 == 0) goto L36d
            r2.valueSetter = r6
            goto L46c
        L36d:
            if (r26 == 0) goto L379
            boolean r11 = r4 instanceof org.bytedeco.javacpp.annotation.MemberGetter
            if (r11 == 0) goto L379
            r2.memberGetter = r6
            r2.noReturnGetter = r5
            goto L46c
        L379:
            if (r29 == 0) goto L383
            boolean r11 = r4 instanceof org.bytedeco.javacpp.annotation.MemberSetter
            if (r11 == 0) goto L383
            r2.memberSetter = r6
            goto L46c
        L383:
            if (r30 == 0) goto L38d
            boolean r11 = r4 instanceof org.bytedeco.javacpp.annotation.Allocator
            if (r11 == 0) goto L38d
            r2.allocator = r6
            goto L46c
        L38d:
            if (r20 == 0) goto L399
            boolean r11 = r4 instanceof org.bytedeco.javacpp.annotation.ArrayAllocator
            if (r11 == 0) goto L399
            r2.arrayAllocator = r6
            r2.allocator = r6
            goto L46c
        L399:
            if (r4 != 0) goto L43f
            java.lang.Class<?> r4 = r2.returnType
            if (r4 != r10) goto L3c4
            java.lang.String r4 = "deallocate"
            java.lang.String r6 = r2.name
            boolean r4 = r4.equals(r6)
            if (r4 == 0) goto L3c4
            int r4 = r2.modifiers
            boolean r4 = java.lang.reflect.Modifier.isStatic(r4)
            if (r4 != 0) goto L3c4
            java.lang.Class<?>[] r4 = r2.parameterTypes
            int r6 = r4.length
            r10 = 2
            if (r6 != r10) goto L3c4
            r6 = r4[r16]
            if (r6 != r14) goto L3c4
            r6 = 1
            r4 = r4[r6]
            if (r4 != r14) goto L3c4
            r2.deallocator = r6
            goto L46c
        L3c4:
            if (r30 == 0) goto L3d5
            java.lang.String r4 = "allocate"
            java.lang.String r6 = r2.name
            boolean r4 = r4.equals(r6)
            if (r4 == 0) goto L3d5
            r6 = 1
            r2.allocator = r6
            goto L46c
        L3d5:
            r6 = 1
            if (r20 == 0) goto L3e8
            java.lang.String r4 = "allocateArray"
            java.lang.String r10 = r2.name
            boolean r4 = r4.equals(r10)
            if (r4 == 0) goto L3e8
            r2.arrayAllocator = r6
            r2.allocator = r6
            goto L46c
        L3e8:
            java.lang.Class<?> r4 = r2.returnType
            java.lang.Class<java.nio.ByteBuffer> r6 = java.nio.ByteBuffer.class
            boolean r4 = r4.isAssignableFrom(r6)
            if (r4 == 0) goto L40d
            java.lang.String r4 = "asDirectBuffer"
            java.lang.String r6 = r2.name
            boolean r4 = r4.equals(r6)
            if (r4 == 0) goto L40d
            int r4 = r2.modifiers
            boolean r4 = java.lang.reflect.Modifier.isStatic(r4)
            if (r4 != 0) goto L40d
            java.lang.Class<?>[] r4 = r2.parameterTypes
            int r4 = r4.length
            if (r4 != 0) goto L40d
            r6 = 1
            r2.bufferGetter = r6
            goto L46c
        L40d:
            if (r21 != 0) goto L41d
            if (r22 != 0) goto L41f
            if (r26 == 0) goto L41f
            java.lang.String r4 = r2.name
            boolean r4 = r9.equals(r4)
            if (r4 == 0) goto L41f
            if (r23 == 0) goto L41f
        L41d:
            r6 = 1
            goto L438
        L41f:
            if (r24 == 0) goto L427
            r6 = 1
            r2.valueSetter = r6
            r2.pairedMethod = r8
            goto L46c
        L427:
            r6 = 1
            if (r22 == 0) goto L431
            r2.memberGetter = r6
            r2.noReturnGetter = r5
            r2.pairedMethod = r8
            goto L46c
        L431:
            if (r25 == 0) goto L46c
            r2.memberSetter = r6
            r2.pairedMethod = r8
            goto L46c
        L438:
            r2.valueGetter = r6
            r2.noReturnGetter = r5
            r2.pairedMethod = r8
            goto L46c
        L43f:
            boolean r5 = r4 instanceof org.bytedeco.javacpp.annotation.Function
            if (r5 != 0) goto L46c
            org.bytedeco.javacpp.tools.Logger r0 = r0.logger
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Method \""
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r1 = "\" cannot behave like a \""
            r2.append(r1)
            java.lang.Class r1 = r4.annotationType()
            java.lang.String r1 = r1.getSimpleName()
            r2.append(r1)
            java.lang.String r1 = "\". No code will be generated."
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.warn(r1)
            return r19
        L46c:
            if (r18 != 0) goto L480
            java.lang.reflect.Method r4 = r2.pairedMethod
            if (r4 == 0) goto L480
            java.lang.annotation.Annotation r3 = r4.getAnnotation(r3)
            org.bytedeco.javacpp.annotation.Name r3 = (org.bytedeco.javacpp.annotation.Name) r3
            if (r3 == 0) goto L480
            java.lang.String[] r3 = r3.value()
            r2.memberName = r3
        L480:
            java.lang.Class<?> r3 = r2.cls
            java.lang.Class<org.bytedeco.javacpp.annotation.NoOffset> r4 = org.bytedeco.javacpp.annotation.NoOffset.class
            boolean r3 = r3.isAnnotationPresent(r4)
            if (r3 != 0) goto L49a
            boolean r3 = r1.isAnnotationPresent(r4)
            if (r3 != 0) goto L49a
            boolean r3 = r1.isAnnotationPresent(r7)
            if (r3 == 0) goto L497
            goto L49a
        L497:
            r3 = r16
            goto L49b
        L49a:
            r3 = 1
        L49b:
            r2.noOffset = r3
            if (r3 != 0) goto L4b8
            java.lang.reflect.Method r3 = r2.pairedMethod
            if (r3 == 0) goto L4b8
            boolean r3 = r3.isAnnotationPresent(r4)
            if (r3 != 0) goto L4b5
            java.lang.reflect.Method r3 = r2.pairedMethod
            boolean r3 = r3.isAnnotationPresent(r7)
            if (r3 == 0) goto L4b2
            goto L4b5
        L4b2:
            r3 = r16
            goto L4b6
        L4b5:
            r3 = 1
        L4b6:
            r2.noOffset = r3
        L4b8:
            java.lang.Class<?>[] r3 = r2.parameterTypes
            int r4 = r3.length
            if (r4 == 0) goto L4c5
            r3 = r3[r16]
            boolean r3 = r3.isArray()
            if (r3 != 0) goto L507
        L4c5:
            boolean r3 = r2.valueGetter
            if (r3 != 0) goto L4e0
            boolean r4 = r2.memberGetter
            if (r4 == 0) goto L4ce
            goto L4e0
        L4ce:
            boolean r4 = r2.memberSetter
            if (r4 != 0) goto L4d6
            boolean r4 = r2.valueSetter
            if (r4 == 0) goto L4e5
        L4d6:
            java.lang.Class<?>[] r4 = r2.parameterTypes
            int r4 = r4.length
            r17 = 1
            int r4 = r4 + (-1)
            r2.dim = r4
            goto L4e5
        L4e0:
            java.lang.Class<?>[] r4 = r2.parameterTypes
            int r4 = r4.length
            r2.dim = r4
        L4e5:
            if (r3 != 0) goto L4eb
            boolean r3 = r2.valueSetter
            if (r3 == 0) goto L507
        L4eb:
            java.lang.Class<org.bytedeco.javacpp.FunctionPointer> r3 = org.bytedeco.javacpp.FunctionPointer.class
            java.lang.Class<?> r4 = r2.cls
            boolean r3 = r3.isAssignableFrom(r4)
            if (r3 == 0) goto L507
            java.lang.Class<?> r3 = r2.cls
            java.lang.Class<org.bytedeco.javacpp.annotation.Namespace> r4 = org.bytedeco.javacpp.annotation.Namespace.class
            boolean r3 = r3.isAnnotationPresent(r4)
            if (r3 == 0) goto L507
            int r3 = r2.dim
            r17 = 1
            int r3 = r3 + (-1)
            r2.dim = r3
        L507:
            if (r8 == 0) goto L512
            java.lang.annotation.Annotation r3 = r8.getAnnotation(r7)
            org.bytedeco.javacpp.annotation.Index r3 = (org.bytedeco.javacpp.annotation.Index) r3
            r4 = r19
            goto L515
        L512:
            r3 = r19
            r4 = r3
        L515:
            r2.throwsException = r4
            java.lang.Class<?> r4 = r2.cls
            boolean r4 = noException(r4, r1)
            if (r4 != 0) goto L56f
            java.lang.annotation.Annotation[] r4 = r2.annotations
            java.lang.annotation.Annotation r0 = r0.by(r4)
            boolean r0 = r0 instanceof org.bytedeco.javacpp.annotation.ByVal
            if (r0 == 0) goto L531
            java.lang.Class<?> r0 = r2.returnType
            boolean r0 = noException(r0, r1)
            if (r0 == 0) goto L561
        L531:
            if (r23 == 0) goto L53d
            java.lang.String r0 = r23.function()
            int r0 = r0.length()
            if (r0 > 0) goto L561
        L53d:
            if (r3 == 0) goto L549
            java.lang.String r0 = r3.function()
            int r0 = r0.length()
            if (r0 > 0) goto L561
        L549:
            boolean r0 = r2.deallocator
            if (r0 != 0) goto L56f
            boolean r0 = r2.valueGetter
            if (r0 != 0) goto L56f
            boolean r0 = r2.valueSetter
            if (r0 != 0) goto L56f
            boolean r0 = r2.memberGetter
            if (r0 != 0) goto L56f
            boolean r0 = r2.memberSetter
            if (r0 != 0) goto L56f
            boolean r0 = r2.bufferGetter
            if (r0 != 0) goto L56f
        L561:
            java.lang.Class[] r0 = r1.getExceptionTypes()
            int r1 = r0.length
            if (r1 <= 0) goto L56b
            r0 = r0[r16]
            goto L56d
        L56b:
            java.lang.Class<java.lang.RuntimeException> r0 = java.lang.RuntimeException.class
        L56d:
            r2.throwsException = r0
        L56f:
            return r2
    }

    public boolean methods(java.lang.Class<?> r26) {
            r25 = this;
            r0 = r25
            r1 = r26
            java.util.Properties r2 = r0.properties
            boolean r2 = org.bytedeco.javacpp.Loader.checkPlatform(r1, r2)
            r7 = 0
            if (r2 != 0) goto Le
            return r7
        Le:
            java.util.Map<java.lang.Class, java.util.Set<java.lang.String>> r2 = r0.members
            java.lang.Object r2 = r2.get(r1)
            java.util.Set r2 = (java.util.Set) r2
            java.lang.Class<org.bytedeco.javacpp.annotation.Opaque> r8 = org.bytedeco.javacpp.annotation.Opaque.class
            boolean r3 = r1.isAnnotationPresent(r8)
            java.lang.Class<org.bytedeco.javacpp.FunctionPointer> r9 = org.bytedeco.javacpp.FunctionPointer.class
            java.lang.Class<org.bytedeco.javacpp.Pointer> r10 = org.bytedeco.javacpp.Pointer.class
            if (r3 != 0) goto L50
            java.lang.Class<org.bytedeco.javacpp.Loader> r3 = org.bytedeco.javacpp.Loader.class
            if (r1 == r3) goto L50
            boolean r4 = r9.isAssignableFrom(r1)
            if (r4 != 0) goto L50
            java.lang.Class r4 = r1.getEnclosingClass()
            if (r4 == r3) goto L50
            java.lang.Class r3 = r1.getEnclosingClass()
            if (r3 == r10) goto L50
            if (r2 != 0) goto L45
            java.util.Map<java.lang.Class, java.util.Set<java.lang.String>> r2 = r0.members
            java.util.LinkedHashSet r3 = new java.util.LinkedHashSet
            r3.<init>()
            r2.put(r1, r3)
            r2 = r3
        L45:
            java.lang.String r3 = "sizeof"
            boolean r4 = r2.contains(r3)
            if (r4 != 0) goto L50
            r2.add(r3)
        L50:
            r11 = r2
            java.lang.Class[] r2 = r1.getDeclaredClasses()
            int r3 = r2.length
            r4 = r7
            r5 = r4
        L58:
            if (r4 >= r3) goto L74
            r6 = r2[r4]
            boolean r12 = r10.isAssignableFrom(r6)
            if (r12 != 0) goto L6c
            java.lang.Class r12 = r6.getEnclosingClass()
            boolean r12 = r10.equals(r12)
            if (r12 == 0) goto L71
        L6c:
            boolean r6 = r0.methods(r6)
            r5 = r5 | r6
        L71:
            int r4 = r4 + 1
            goto L58
        L74:
            java.lang.reflect.Method[] r2 = r1.getDeclaredMethods()
            int r3 = r2.length
            org.bytedeco.javacpp.tools.MethodInformation[] r3 = new org.bytedeco.javacpp.tools.MethodInformation[r3]
            r4 = r7
        L7c:
            int r6 = r2.length
            if (r4 >= r6) goto L8a
            r6 = r2[r4]
            org.bytedeco.javacpp.tools.MethodInformation r6 = r0.methodInformation(r6)
            r3[r4] = r6
            int r4 = r4 + 1
            goto L7c
        L8a:
            java.lang.Class r4 = r1.getSuperclass()
            r12 = r2
            r13 = r3
        L90:
            java.lang.Class<org.bytedeco.javacpp.annotation.Virtual> r14 = org.bytedeco.javacpp.annotation.Virtual.class
            if (r4 == 0) goto L13b
            java.lang.Class<java.lang.Object> r2 = java.lang.Object.class
            if (r4 == r2) goto L13b
            int r2 = r1.getModifiers()
            boolean r2 = java.lang.reflect.Modifier.isAbstract(r2)
            if (r2 != 0) goto L13b
            java.lang.reflect.Method[] r2 = r4.getDeclaredMethods()
            int r3 = r2.length
            r6 = r7
        La8:
            if (r6 >= r3) goto L131
            r16 = 1
            r15 = r2[r6]
            boolean r17 = r15.isAnnotationPresent(r14)
            if (r17 == 0) goto L11d
            java.lang.annotation.Annotation r17 = r15.getAnnotation(r14)
            org.bytedeco.javacpp.annotation.Virtual r17 = (org.bytedeco.javacpp.annotation.Virtual) r17
            boolean r17 = r17.subclasses()
            if (r17 == 0) goto L11d
            r17 = r7
            java.lang.String r7 = r15.getName()
            r18 = r2
            java.lang.Class[] r2 = r15.getParameterTypes()
            r19 = r3
            int r3 = r12.length
            r20 = r4
            r4 = r17
        Ld3:
            if (r4 >= r3) goto Lf3
            r21 = r12[r4]
            r22 = r3
            java.lang.String r3 = r21.getName()
            boolean r3 = r7.equals(r3)
            if (r3 == 0) goto Lee
            java.lang.Class[] r3 = r21.getParameterTypes()
            boolean r3 = java.util.Arrays.equals(r2, r3)
            if (r3 == 0) goto Lee
            goto L125
        Lee:
            int r4 = r4 + 1
            r3 = r22
            goto Ld3
        Lf3:
            int r2 = r12.length
            int r2 = r2 + 1
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r12, r2)
            r12 = r2
            java.lang.reflect.Method[] r12 = (java.lang.reflect.Method[]) r12
            int r2 = r12.length
            int r2 = r2 + (-1)
            r12[r2] = r15
            int r2 = r13.length
            int r2 = r2 + 1
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r13, r2)
            r13 = r2
            org.bytedeco.javacpp.tools.MethodInformation[] r13 = (org.bytedeco.javacpp.tools.MethodInformation[]) r13
            int r2 = r12.length
            int r2 = r2 + (-1)
            org.bytedeco.javacpp.tools.MethodInformation r3 = r0.methodInformation(r15)
            r13[r2] = r3
            int r2 = r12.length
            int r2 = r2 + (-1)
            r2 = r13[r2]
            r2.cls = r1
            goto L125
        L11d:
            r18 = r2
            r19 = r3
            r20 = r4
            r17 = r7
        L125:
            int r6 = r6 + 1
            r7 = r17
            r2 = r18
            r3 = r19
            r4 = r20
            goto La8
        L131:
            r20 = r4
            r17 = r7
            java.lang.Class r4 = r20.getSuperclass()
            goto L90
        L13b:
            r17 = r7
            r16 = 1
            int r2 = r12.length
            boolean[] r7 = new boolean[r2]
            java.lang.reflect.Method[] r15 = functionMethods(r1, r12, r7)
            r3 = r16
            r2 = r17
        L14a:
            int r4 = r12.length
            if (r2 >= r4) goto L529
            r4 = r12[r2]
            java.lang.Class<org.bytedeco.javacpp.annotation.Platform> r6 = org.bytedeco.javacpp.annotation.Platform.class
            java.lang.annotation.Annotation r4 = r4.getAnnotation(r6)
            org.bytedeco.javacpp.annotation.Platform r4 = (org.bytedeco.javacpp.annotation.Platform) r4
            java.util.Properties r6 = r0.properties
            boolean r4 = org.bytedeco.javacpp.Loader.checkPlatform(r4, r6)
            if (r4 != 0) goto L164
            r19 = r2
            r18 = r3
            goto L1c7
        L164:
            r4 = r13[r2]
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r18 = r1.getName()
            r19 = r2
            java.lang.String r2 = mangle(r18)
            r6.append(r2)
            java.lang.String r2 = "_"
            r6.append(r2)
            r2 = r12[r19]
            java.lang.String r2 = r2.getName()
            java.lang.String r2 = mangle(r2)
            r6.append(r2)
            java.lang.String r2 = r6.toString()
            boolean r6 = r7[r19]
            if (r6 == 0) goto L19b
            java.lang.Class<?>[] r6 = r4.parameterTypes
            int r6 = r6.length
            if (r6 <= 0) goto L19b
            r6 = 0
            r18 = r3
            goto L1a5
        L19b:
            java.lang.String r6 = "JavaCPP_"
            r18 = r3
            java.lang.String r3 = "_callback"
            java.lang.String r6 = F9.j.c(r6, r2, r3)
        L1a5:
            boolean r3 = r7[r19]
            if (r3 == 0) goto L1d5
            if (r15 != 0) goto L1d5
            org.bytedeco.javacpp.tools.Logger r2 = r0.logger
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "No callback method call() or apply() has been not declared in \""
            r3.<init>(r4)
            java.lang.String r4 = r1.getCanonicalName()
            r3.append(r4)
            java.lang.String r4 = "\". No code will be generated for callback allocator."
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            r2.warn(r3)
        L1c7:
            r21 = r7
            r20 = r10
            r23 = r11
            r22 = r12
            r7 = r17
        L1d1:
            r3 = r18
            goto L51b
        L1d5:
            if (r15 == 0) goto L275
            int r3 = r15.length
            r20 = r5
            r5 = r18
            r18 = r6
            r6 = r17
        L1e0:
            if (r6 >= r3) goto L26a
            r21 = r2
            r2 = r15[r6]
            if (r2 == 0) goto L1ec
            boolean r22 = r7[r19]
            if (r22 != 0) goto L1ef
        L1ec:
            r22 = r3
            goto L1f2
        L1ef:
            r22 = r3
            goto L206
        L1f2:
            r3 = r12[r19]
            boolean r3 = r3.equals(r2)
            if (r3 == 0) goto L24f
            r3 = r12[r19]
            int r3 = r3.getModifiers()
            boolean r3 = java.lang.reflect.Modifier.isNative(r3)
            if (r3 != 0) goto L24f
        L206:
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r3 = r0.functions
            r3.index(r1)
            r3 = r12[r19]
            java.lang.Class<org.bytedeco.javacpp.annotation.Name> r0 = org.bytedeco.javacpp.annotation.Name.class
            java.lang.annotation.Annotation r0 = r3.getAnnotation(r0)
            org.bytedeco.javacpp.annotation.Name r0 = (org.bytedeco.javacpp.annotation.Name) r0
            if (r0 == 0) goto L230
            java.lang.String[] r3 = r0.value()
            int r3 = r3.length
            if (r3 <= 0) goto L230
            java.lang.String[] r3 = r0.value()
            r3 = r3[r17]
            int r3 = r3.length()
            if (r3 <= 0) goto L230
            java.lang.String[] r0 = r0.value()
            r18 = r0[r17]
        L230:
            r0 = r4
            r3 = r18
            int r4 = r0.allocatorMax
            r18 = r6
            r6 = 0
            r24 = r18
            r23 = r22
            r22 = r12
            r12 = r21
            r21 = r7
            r7 = r0
            r0 = r25
            r0.callback(r1, r2, r3, r4, r5, r6)
            r18 = r3
            r20 = r16
            r5 = r17
            goto L25a
        L24f:
            r24 = r6
            r23 = r22
            r22 = r12
            r12 = r21
            r21 = r7
            r7 = r4
        L25a:
            int r6 = r24 + 1
            r0 = r25
            r1 = r26
            r4 = r7
            r2 = r12
            r7 = r21
            r12 = r22
            r3 = r23
            goto L1e0
        L26a:
            r6 = r18
            r18 = r5
        L26e:
            r21 = r7
            r22 = r12
            r12 = r2
            r7 = r4
            goto L278
        L275:
            r20 = r5
            goto L26e
        L278:
            r0 = r22[r19]
            int r0 = r0.getModifiers()
            boolean r0 = java.lang.reflect.Modifier.isNative(r0)
            if (r0 != 0) goto L299
            r0 = r22[r19]
            int r0 = r0.getModifiers()
            boolean r0 = java.lang.reflect.Modifier.isAbstract(r0)
            if (r0 == 0) goto L291
            goto L299
        L291:
            r0 = r7
            r7 = r6
            r6 = r0
            r0 = r25
            r1 = r26
            goto L2d1
        L299:
            boolean r0 = r7.valueGetter
            if (r0 != 0) goto L291
            boolean r0 = r7.valueSetter
            if (r0 != 0) goto L291
            boolean r0 = r7.memberGetter
            if (r0 != 0) goto L291
            boolean r0 = r7.memberSetter
            if (r0 != 0) goto L291
            boolean r0 = r26.isInterface()
            if (r0 != 0) goto L291
            r0 = r22[r19]
            boolean r0 = r0.isAnnotationPresent(r14)
            if (r0 != 0) goto L2bb
            boolean r0 = r7.allocator
            if (r0 == 0) goto L291
        L2bb:
            r2 = r22[r19]
            java.lang.String[] r0 = r7.memberName
            r3 = r0[r17]
            int r4 = r7.allocatorMax
            boolean r0 = r7.allocator
            r5 = r0 ^ 1
            r0 = r7
            r7 = r6
            r6 = r0
            r0 = r25
            r1 = r26
            r0.callback(r1, r2, r3, r4, r5, r6)
        L2d1:
            r2 = r22[r19]
            int r2 = r2.getModifiers()
            boolean r2 = java.lang.reflect.Modifier.isNative(r2)
            if (r2 != 0) goto L2e9
            r23 = r11
            r7 = r17
            r3 = r18
            r5 = r20
            r20 = r10
            goto L51b
        L2e9:
            boolean r2 = r6.memberGetter
            if (r2 != 0) goto L2f1
            boolean r2 = r6.memberSetter
            if (r2 == 0) goto L310
        L2f1:
            boolean r2 = r6.noOffset
            if (r2 != 0) goto L310
            if (r11 == 0) goto L310
            int r2 = r6.modifiers
            boolean r2 = java.lang.reflect.Modifier.isStatic(r2)
            if (r2 != 0) goto L310
            java.lang.String[] r2 = r6.memberName
            r2 = r2[r17]
            boolean r2 = r11.contains(r2)
            if (r2 != 0) goto L310
            java.lang.String[] r2 = r6.memberName
            r2 = r2[r17]
            r11.add(r2)
        L310:
            java.io.PrintWriter r2 = r0.out
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "JNIEXPORT "
            r3.<init>(r4)
            java.lang.Class<?> r4 = r6.returnType
            java.lang.String r4 = jniTypeName(r4)
            r3.append(r4)
            java.lang.String r4 = " JNICALL Java_"
            r3.append(r4)
            r3.append(r12)
            java.lang.String r3 = r3.toString()
            r2.print(r3)
            boolean r2 = r6.overloaded
            if (r2 == 0) goto L352
            java.io.PrintWriter r2 = r0.out
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "__"
            r3.<init>(r4)
            java.lang.Class<?>[] r4 = r6.parameterTypes
            java.lang.String r4 = signature(r4)
            java.lang.String r4 = mangle(r4)
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            r2.print(r3)
        L352:
            int r2 = r6.modifiers
            boolean r2 = java.lang.reflect.Modifier.isStatic(r2)
            if (r2 == 0) goto L362
            java.io.PrintWriter r2 = r0.out
            java.lang.String r3 = "(JNIEnv* env, jclass cls"
            r2.print(r3)
            goto L369
        L362:
            java.io.PrintWriter r2 = r0.out
            java.lang.String r3 = "(JNIEnv* env, jobject obj"
            r2.print(r3)
        L369:
            r2 = r17
        L36b:
            java.lang.Class<?>[] r3 = r6.parameterTypes
            int r3 = r3.length
            if (r2 >= r3) goto L396
            java.io.PrintWriter r3 = r0.out
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = ", "
            r4.<init>(r5)
            java.lang.Class<?>[] r5 = r6.parameterTypes
            r5 = r5[r2]
            java.lang.String r5 = jniTypeName(r5)
            r4.append(r5)
            java.lang.String r5 = " arg"
            r4.append(r5)
            r4.append(r2)
            java.lang.String r4 = r4.toString()
            r3.print(r4)
            int r2 = r2 + 1
            goto L36b
        L396:
            java.io.PrintWriter r2 = r0.out
            java.lang.String r3 = ") {"
            r2.println(r3)
            boolean r2 = r21[r19]
            if (r2 == 0) goto L3ae
            int r2 = r6.allocatorMax
            r0.callbackAllocator(r1, r7, r2)
            r20 = r10
            r23 = r11
            r7 = r17
            goto L517
        L3ae:
            int r2 = r6.modifiers
            boolean r2 = java.lang.reflect.Modifier.isStatic(r2)
            java.lang.Class r3 = java.lang.Void.TYPE
            java.lang.String r4 = "    }"
            if (r2 != 0) goto L4d8
            boolean r2 = r10.isAssignableFrom(r1)
            if (r2 == 0) goto L4d8
            boolean r2 = r6.allocator
            if (r2 != 0) goto L4d8
            boolean r2 = r6.arrayAllocator
            if (r2 != 0) goto L4d8
            boolean r2 = r6.deallocator
            if (r2 != 0) goto L4d8
            java.lang.String[] r2 = r25.cppTypeName(r26)
            r5 = r2[r17]
            java.lang.String r7 = "void*"
            boolean r5 = r7.equals(r5)
            if (r5 == 0) goto L3e5
            boolean r5 = r1.isAnnotationPresent(r8)
            if (r5 != 0) goto L3e5
            java.lang.String r5 = "char*"
            r2[r17] = r5
            goto L40b
        L3e5:
            boolean r5 = r9.isAssignableFrom(r1)
            if (r5 == 0) goto L40b
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r5 = r0.functions
            r5.index(r1)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r7 = functionClassName(r1)
            r5.append(r7)
            java.lang.String r7 = "*"
            r5.append(r7)
            java.lang.String r5 = r5.toString()
            r2[r17] = r5
            java.lang.String r5 = ""
            r2[r16] = r5
        L40b:
            java.io.PrintWriter r5 = r0.out
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r12 = "    "
            r7.<init>(r12)
            r12 = r2[r17]
            r7.append(r12)
            java.lang.String r12 = " ptr"
            r7.append(r12)
            r12 = r2[r16]
            r7.append(r12)
            java.lang.String r12 = " = ("
            r7.append(r12)
            r12 = r2[r17]
            r7.append(r12)
            r2 = r2[r16]
            java.lang.String r12 = ")jlong_to_ptr(env->GetLongField(obj, JavaCPP_addressFID));"
            J3.J.d(r7, r2, r12, r5)
            java.io.PrintWriter r2 = r0.out
            java.lang.String r5 = "    if (ptr == NULL) {"
            r2.println(r5)
            java.io.PrintWriter r2 = r0.out
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r7 = "        env->ThrowNew(JavaCPP_getClass(env, "
            r5.<init>(r7)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r12 = r0.jclasses
            r20 = r10
            java.lang.Class<java.lang.NullPointerException> r10 = java.lang.NullPointerException.class
            int r12 = r12.index(r10)
            r23 = r11
            java.lang.String r11 = "), \"This pointer address is NULL.\");"
            J3.I.c(r5, r12, r11, r2)
            java.io.PrintWriter r2 = r0.out
            java.lang.Class<?> r5 = r6.returnType
            java.lang.String r11 = " 0;"
            java.lang.String r12 = ";"
            if (r5 != r3) goto L463
            r24 = r11
            r5 = r12
            goto L466
        L463:
            r5 = r11
            r24 = r5
        L466:
            java.lang.String r11 = "        return"
            java.lang.String r5 = r11.concat(r5)
            r2.println(r5)
            java.io.PrintWriter r2 = r0.out
            r2.println(r4)
            boolean r2 = r9.isAssignableFrom(r1)
            if (r2 == 0) goto L4b0
            boolean r2 = r6.valueGetter
            if (r2 != 0) goto L4b0
            boolean r2 = r6.valueSetter
            if (r2 != 0) goto L4b0
            java.io.PrintWriter r2 = r0.out
            java.lang.String r5 = "    if (ptr->ptr == NULL) {"
            r2.println(r5)
            java.io.PrintWriter r2 = r0.out
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r7)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r7 = r0.jclasses
            int r7 = r7.index(r10)
            java.lang.String r10 = "), \"This function pointer address is NULL.\");"
            J3.I.c(r5, r7, r10, r2)
            java.io.PrintWriter r2 = r0.out
            java.lang.Class<?> r5 = r6.returnType
            if (r5 != r3) goto L4a2
            goto L4a4
        L4a2:
            r12 = r24
        L4a4:
            java.lang.String r5 = r11.concat(r12)
            r2.println(r5)
            java.io.PrintWriter r2 = r0.out
            r2.println(r4)
        L4b0:
            boolean r2 = r1.isAnnotationPresent(r8)
            if (r2 != 0) goto L4dc
            java.io.PrintWriter r2 = r0.out
            java.lang.String r5 = "    jlong position = env->GetLongField(obj, JavaCPP_positionFID);"
            r2.println(r5)
            boolean r2 = r6.bufferGetter
            if (r2 == 0) goto L4d0
            java.io.PrintWriter r2 = r0.out
            java.lang.String r5 = "    jlong limit = env->GetLongField(obj, JavaCPP_limitFID);"
            r2.println(r5)
            java.io.PrintWriter r2 = r0.out
            java.lang.String r5 = "    jlong capacity = env->GetLongField(obj, JavaCPP_capacityFID);"
            r2.println(r5)
            goto L4dc
        L4d0:
            java.io.PrintWriter r2 = r0.out
            java.lang.String r5 = "    ptr += position;"
            r2.println(r5)
            goto L4dc
        L4d8:
            r20 = r10
            r23 = r11
        L4dc:
            r0.parametersBefore(r6)
            java.lang.String r2 = r0.returnBefore(r6)
            r7 = r17
            r0.call(r6, r2, r7)
            r0.returnAfter(r6)
            r0.parametersAfter(r6)
            java.lang.Class<?> r2 = r6.throwsException
            if (r2 == 0) goto L505
            java.io.PrintWriter r2 = r0.out
            java.lang.String r5 = "    if (exc != NULL) {"
            r2.println(r5)
            java.io.PrintWriter r2 = r0.out
            java.lang.String r5 = "        env->Throw(exc);"
            r2.println(r5)
            java.io.PrintWriter r2 = r0.out
            r2.println(r4)
        L505:
            java.lang.Class<?> r2 = r6.returnType
            if (r2 == r3) goto L510
            java.io.PrintWriter r2 = r0.out
            java.lang.String r3 = "    return rarg;"
            r2.println(r3)
        L510:
            java.io.PrintWriter r2 = r0.out
            java.lang.String r3 = "}"
            r2.println(r3)
        L517:
            r5 = r16
            goto L1d1
        L51b:
            int r2 = r19 + 1
            r17 = r7
            r10 = r20
            r7 = r21
            r12 = r22
            r11 = r23
            goto L14a
        L529:
            java.io.PrintWriter r0 = r0.out
            r0.println()
            return r5
    }

    public void parametersAfter(org.bytedeco.javacpp.tools.MethodInformation r36) {
            r35 = this;
            r0 = r35
            r1 = r36
            java.lang.Class<?> r2 = r1.throwsException
            java.lang.String r3 = "    }"
            java.lang.String r4 = ");"
            r5 = 1
            if (r2 == 0) goto L34
            r0.mayThrowExceptions = r5
            java.io.PrintWriter r2 = r0.out
            java.lang.String r6 = "    } catch (...) {"
            r2.println(r6)
            java.io.PrintWriter r2 = r0.out
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "        exc = JavaCPP_handleException(env, "
            r6.<init>(r7)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r7 = r0.jclasses
            java.lang.Class<?> r8 = r1.throwsException
            int r7 = r7.index(r8)
            J3.I.c(r6, r7, r4, r2)
            java.io.PrintWriter r2 = r0.out
            r2.println(r3)
            java.io.PrintWriter r2 = r0.out
            r2.println()
        L34:
            java.lang.Class<?>[] r2 = r1.parameterTypes
            int r6 = r2.length
            r7 = 0
            if (r6 <= 0) goto L42
            r2 = r2[r7]
            java.lang.Class<java.lang.Class> r6 = java.lang.Class.class
            if (r2 != r6) goto L42
            r2 = r5
            goto L43
        L42:
            r2 = r7
        L43:
            java.lang.Class<?>[] r6 = r1.parameterTypes
            int r8 = r6.length
            if (r2 >= r8) goto L57c
            boolean[] r8 = r1.parameterRaw
            boolean r8 = r8[r2]
            if (r8 != 0) goto L58
            java.lang.Class<java.lang.Enum> r8 = java.lang.Enum.class
            r6 = r6[r2]
            boolean r6 = r8.isAssignableFrom(r6)
            if (r6 == 0) goto L5c
        L58:
            r8 = r5
            r5 = r3
            goto L576
        L5c:
            java.lang.annotation.Annotation r6 = r0.by(r1, r2)
            java.lang.String r8 = r0.cast(r1, r2)
            java.lang.Class<?>[] r9 = r1.parameterTypes
            r9 = r9[r2]
            java.lang.annotation.Annotation[][] r10 = r1.parameterAnnotations
            r10 = r10[r2]
            java.lang.String[] r9 = r0.cppCastTypeName(r9, r10)
            org.bytedeco.javacpp.tools.AdapterInformation r10 = r0.adapterInformation(r5, r1, r2)
            r11 = r9[r7]
            java.lang.String r12 = "void*"
            boolean r11 = r12.equals(r11)
            java.lang.Class<org.bytedeco.javacpp.annotation.Opaque> r12 = org.bytedeco.javacpp.annotation.Opaque.class
            if (r11 == 0) goto L8e
            java.lang.Class<?>[] r11 = r1.parameterTypes
            r11 = r11[r2]
            boolean r11 = r11.isAnnotationPresent(r12)
            if (r11 != 0) goto L8e
            java.lang.String r11 = "char*"
            r9[r7] = r11
        L8e:
            java.lang.String r11 = " const *"
            boolean r11 = r8.contains(r11)
            if (r11 != 0) goto La2
            java.lang.String r11 = "(const "
            boolean r11 = r8.startsWith(r11)
            if (r11 == 0) goto L9f
            goto La2
        L9f:
            java.lang.String r11 = "0"
            goto La4
        La2:
            java.lang.String r11 = "JNI_ABORT"
        La4:
            java.lang.Class<?>[] r13 = r1.parameterTypes
            r13 = r13[r2]
            java.lang.Class<org.bytedeco.javacpp.Pointer> r14 = org.bytedeco.javacpp.Pointer.class
            boolean r13 = r14.isAssignableFrom(r13)
            java.lang.String r14 = "    if (arg"
            java.lang.String r15 = ") {"
            r16 = r5
            java.lang.String r5 = " != "
            r17 = r7
            java.lang.String r7 = "    if (rptr"
            r18 = r9
            java.lang.String r9 = ".owner"
            r19 = r13
            java.lang.String r13 = " = adapter"
            r20 = r11
            java.lang.String r11 = "    void* rowner"
            r21 = r14
            java.lang.String r14 = "adapter"
            r22 = r6
            java.lang.String r6 = " = "
            r23 = r3
            java.lang.String r3 = " rptr"
            r24 = r4
            java.lang.String r4 = "ptr"
            r25 = r12
            java.lang.String r12 = "    "
            java.lang.String r1 = ";"
            if (r19 == 0) goto L243
            if (r10 == 0) goto L1f6
            r22 = r4
            r19 = r15
            r15 = r17
        Le6:
            int r4 = r10.argc
            if (r15 >= r4) goto L1ea
            java.io.PrintWriter r4 = r0.out
            r20 = r15
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>(r12)
            r26 = r12
            r12 = r18[r17]
            r15.append(r12)
            r15.append(r3)
            int r12 = r2 + r20
            r15.append(r12)
            r27 = r3
            r3 = r18[r16]
            G4.A.c(r15, r3, r6, r8, r14)
            J3.I.c(r15, r2, r1, r4)
            java.io.PrintWriter r3 = r0.out
            java.lang.String r4 = "    jlong rsize"
            java.lang.String r15 = " = (jlong)adapter"
            r28 = r6
            java.lang.String r6 = ".size"
            java.lang.StringBuilder r4 = A.e.d(r4, r12, r15, r2, r6)
            if (r20 <= 0) goto L12e
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            int r15 = r20 + 1
            r6.append(r15)
            r6.append(r1)
            java.lang.String r6 = r6.toString()
            goto L12f
        L12e:
            r6 = r1
        L12f:
            r4.append(r6)
            java.lang.String r4 = r4.toString()
            r3.println(r4)
            java.io.PrintWriter r3 = r0.out
            java.lang.StringBuilder r4 = A.e.d(r11, r12, r13, r2, r9)
            if (r20 <= 0) goto L153
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            int r15 = r20 + 1
            r6.append(r15)
            r6.append(r1)
            java.lang.String r6 = r6.toString()
            goto L154
        L153:
            r6 = r1
        L154:
            r4.append(r6)
            java.lang.String r4 = r4.toString()
            r3.println(r4)
            java.io.PrintWriter r3 = r0.out
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r7)
            r4.append(r12)
            r4.append(r5)
            r4.append(r8)
            r6 = r22
            r4.append(r6)
            r15 = r19
            J3.I.c(r4, r12, r15, r3)
            java.io.PrintWriter r3 = r0.out
            java.lang.String r4 = "        JavaCPP_initPointer(env, arg"
            java.lang.String r15 = ", rptr"
            r22 = r5
            java.lang.String r5 = ", rsize"
            java.lang.StringBuilder r4 = A.e.d(r4, r2, r15, r12, r5)
            java.lang.String r5 = ", rowner"
            java.lang.String r15 = ", &"
            I3.C1283d.f(r4, r12, r5, r12, r15)
            java.lang.String r5 = r10.name
            java.lang.String r15 = "::deallocate);"
            J3.J.d(r4, r5, r15, r3)
            java.io.PrintWriter r3 = r0.out
            java.lang.String r4 = "    } else {"
            r3.println(r4)
            java.io.PrintWriter r3 = r0.out
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "        env->SetLongField(arg"
            r4.<init>(r5)
            r4.append(r2)
            java.lang.String r5 = ", JavaCPP_limitFID, rsize"
            r4.append(r5)
            r4.append(r12)
            r5 = r36
            java.lang.Class<?>[] r15 = r5.parameterTypes
            r15 = r15[r2]
            r29 = r7
            r7 = r25
            boolean r15 = r15.isAnnotationPresent(r7)
            if (r15 != 0) goto L1c8
            java.lang.String r15 = " + position"
            java.lang.String r12 = F9.c.a(r12, r15)
        L1c5:
            r15 = r24
            goto L1cb
        L1c8:
            java.lang.String r12 = ""
            goto L1c5
        L1cb:
            J3.J.d(r4, r12, r15, r3)
            java.io.PrintWriter r3 = r0.out
            r4 = r23
            r3.println(r4)
            int r3 = r20 + 1
            r25 = r7
            r24 = r15
            r5 = r22
            r12 = r26
            r7 = r29
            r15 = r3
            r22 = r6
            r3 = r27
            r6 = r28
            goto Le6
        L1ea:
            r1 = r36
            r8 = r16
            r7 = r17
            r5 = r23
            r4 = r24
            goto L576
        L1f6:
            r5 = r36
            r3 = r22
            r4 = r23
            r15 = r24
            r7 = r25
            boolean r6 = r3 instanceof org.bytedeco.javacpp.annotation.ByPtrPtr
            if (r6 != 0) goto L212
            boolean r3 = r3 instanceof org.bytedeco.javacpp.annotation.ByPtrRef
            if (r3 == 0) goto L209
            goto L212
        L209:
            r1 = r5
            r8 = r16
            r7 = r17
            r5 = r4
            r4 = r15
            goto L576
        L212:
            boolean r3 = r5.valueSetter
            if (r3 != 0) goto L209
            boolean r3 = r5.memberSetter
            if (r3 != 0) goto L209
            java.lang.Class<?>[] r3 = r5.parameterTypes
            r3 = r3[r2]
            boolean r3 = r3.isAnnotationPresent(r7)
            if (r3 != 0) goto L231
            java.io.PrintWriter r3 = r0.out
            java.lang.String r6 = "    ptr"
            java.lang.String r7 = " -= position"
            java.lang.String r1 = B3.b.a(r6, r2, r7, r2, r1)
            r3.println(r1)
        L231:
            java.io.PrintWriter r1 = r0.out
            java.lang.String r3 = " != NULL) env->SetLongField(arg"
            java.lang.String r6 = ", JavaCPP_addressFID, ptr_to_jlong(ptr"
            r7 = r21
            java.lang.StringBuilder r3 = A.e.d(r7, r2, r3, r2, r6)
            java.lang.String r6 = "));"
            J3.I.c(r3, r2, r6, r1)
            goto L209
        L243:
            r27 = r3
            r22 = r5
            r28 = r6
            r29 = r7
            r26 = r12
            r19 = r15
            r7 = r21
            r15 = r24
            r5 = r36
            r6 = r4
            r4 = r23
            java.lang.Class<?>[] r3 = r5.parameterTypes
            r3 = r3[r2]
            java.lang.Class<java.lang.String> r12 = java.lang.String.class
            if (r3 != r12) goto L286
            java.io.PrintWriter r1 = r0.out
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r12 = r26
            r3.<init>(r12)
            java.lang.String r7 = "arg"
            java.lang.String r7 = F9.c.a(r2, r7)
            java.lang.String r6 = F9.c.a(r2, r6)
            boolean r8 = asUtf16(r5, r2)
            java.lang.String r6 = releaseStringData(r7, r6, r8)
            r3.append(r6)
            java.lang.String r3 = r3.toString()
            r1.println(r3)
            goto L209
        L286:
            r12 = r26
            boolean r3 = r3.isArray()
            r21 = r3
            java.lang.String r3 = " != NULL) "
            r23 = r3
            java.lang.String r3 = "::deallocate(rowner"
            r24 = r7
            java.lang.String r7 = "        "
            r25 = r4
            java.lang.String r4 = ", "
            if (r21 == 0) goto L408
            r21 = r4
            java.lang.Class<?>[] r4 = r5.parameterTypes
            r4 = r4[r2]
            java.lang.Class r4 = r4.getComponentType()
            boolean r4 = r4.isPrimitive()
            if (r4 == 0) goto L3f0
            r4 = r17
        L2b0:
            if (r10 == 0) goto L364
            int r5 = r10.argc
            if (r4 >= r5) goto L364
            java.io.PrintWriter r5 = r0.out
            r26 = r4
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r12)
            r30 = r12
            r12 = r18[r17]
            r4.append(r12)
            r12 = r27
            r4.append(r12)
            int r12 = r2 + r26
            r4.append(r12)
            r31 = r15
            r15 = r18[r16]
            r32 = r3
            r3 = r28
            G4.A.c(r4, r15, r3, r8, r14)
            J3.I.c(r4, r2, r1, r5)
            java.io.PrintWriter r4 = r0.out
            java.lang.StringBuilder r5 = A.e.d(r11, r12, r13, r2, r9)
            if (r26 <= 0) goto L2fa
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            r28 = r9
            int r9 = r26 + 1
            r15.append(r9)
            r15.append(r1)
            java.lang.String r9 = r15.toString()
            goto L2fd
        L2fa:
            r28 = r9
            r9 = r1
        L2fd:
            r5.append(r9)
            java.lang.String r5 = r5.toString()
            r4.println(r5)
            java.io.PrintWriter r4 = r0.out
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r9 = r29
            r5.<init>(r9)
            r5.append(r12)
            r15 = r22
            r5.append(r15)
            r5.append(r8)
            r5.append(r6)
            r22 = r6
            r6 = r19
            J3.I.c(r5, r12, r6, r4)
            java.io.PrintWriter r4 = r0.out
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r7)
            r19 = r7
            java.lang.String r7 = r10.name
            r5.append(r7)
            r7 = r32
            r5.append(r7)
            r5.append(r12)
            r12 = r31
            r5.append(r12)
            java.lang.String r5 = r5.toString()
            r4.println(r5)
            java.io.PrintWriter r4 = r0.out
            r5 = r25
            r4.println(r5)
            int r4 = r26 + 1
            r9 = r28
            r5 = r36
            r28 = r3
            r3 = r7
            r7 = r19
            r19 = r6
            r6 = r22
            r22 = r15
            r15 = r12
            r12 = r30
            goto L2b0
        L364:
            r12 = r15
            r5 = r25
            java.io.PrintWriter r1 = r0.out
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r7 = r24
            r3.<init>(r7)
            r3.append(r2)
            r4 = r23
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            r1.print(r3)
            r1 = r36
            boolean r3 = r1.criticalRegion
            if (r3 != 0) goto L395
            boolean r3 = r1.valueGetter
            if (r3 != 0) goto L395
            boolean r3 = r1.valueSetter
            if (r3 != 0) goto L395
            boolean r3 = r1.memberGetter
            if (r3 != 0) goto L395
            boolean r3 = r1.memberSetter
            if (r3 == 0) goto L39a
        L395:
            r3 = r20
            r8 = r21
            goto L3e2
        L39a:
            java.lang.Class<?>[] r3 = r1.parameterTypes
            r3 = r3[r2]
            java.lang.Class r3 = r3.getComponentType()
            java.lang.String r3 = r3.getName()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r6 = r17
            char r7 = r3.charAt(r6)
            char r6 = java.lang.Character.toUpperCase(r7)
            r4.append(r6)
            r6 = r16
            java.lang.String r7 = r3.substring(r6)
            r4.append(r7)
            java.lang.String r4 = r4.toString()
            java.io.PrintWriter r6 = r0.out
            java.lang.String r7 = "env->Release"
            java.lang.String r8 = "ArrayElements(arg"
            java.lang.String r9 = ", (j"
            java.lang.StringBuilder r4 = J3.G.c(r7, r2, r4, r8, r9)
            java.lang.String r7 = "*)ptr"
            r8 = r21
            J3.B.e(r4, r3, r7, r2, r8)
            r3 = r20
            J3.J.d(r4, r3, r12, r6)
        L3dd:
            r4 = r12
        L3de:
            r7 = 0
            r8 = 1
            goto L576
        L3e2:
            java.io.PrintWriter r4 = r0.out
            java.lang.String r6 = "env->ReleasePrimitiveArrayCritical(arg"
            java.lang.String r7 = ", ptr"
            java.lang.StringBuilder r6 = A.e.d(r6, r2, r7, r2, r8)
            J3.J.d(r6, r3, r12, r4)
            goto L3dd
        L3f0:
            r34 = r21
        L3f2:
            r4 = r5
            r30 = r12
            r12 = r15
            r33 = r20
            r15 = r22
            r22 = r6
            r6 = r19
            r19 = r7
            r7 = r3
            r3 = r28
            r28 = r9
            r9 = r29
            goto L40b
        L408:
            r34 = r4
            goto L3f2
        L40b:
            java.lang.Class<?>[] r5 = r4.parameterTypes
            r5 = r5[r2]
            r24 = r12
            java.lang.Class<java.nio.Buffer> r12 = java.nio.Buffer.class
            boolean r5 = r12.isAssignableFrom(r5)
            if (r5 == 0) goto L56f
            java.lang.Class<?>[] r5 = r4.parameterTypes
            r5 = r5[r2]
            java.lang.Class<java.nio.Buffer> r12 = java.nio.Buffer.class
            if (r5 == r12) goto L56f
            r5 = 0
        L422:
            if (r10 == 0) goto L4d4
            int r12 = r10.argc
            if (r5 >= r12) goto L4d4
            java.io.PrintWriter r12 = r0.out
            r20 = r5
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r4 = r30
            r5.<init>(r4)
            r26 = r4
            r17 = 0
            r4 = r18[r17]
            r5.append(r4)
            r4 = r27
            r5.append(r4)
            int r4 = r2 + r20
            r5.append(r4)
            r32 = r7
            r16 = 1
            r7 = r18[r16]
            G4.A.c(r5, r7, r3, r8, r14)
            J3.I.c(r5, r2, r1, r12)
            java.io.PrintWriter r5 = r0.out
            r7 = r28
            java.lang.StringBuilder r12 = A.e.d(r11, r4, r13, r2, r7)
            r28 = r3
            if (r20 <= 0) goto L472
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r21 = r7
            int r7 = r20 + 1
            r3.append(r7)
            r3.append(r1)
            java.lang.String r3 = r3.toString()
            goto L475
        L472:
            r21 = r7
            r3 = r1
        L475:
            r12.append(r3)
            java.lang.String r3 = r12.toString()
            r5.println(r3)
            java.io.PrintWriter r3 = r0.out
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r9)
            r5.append(r4)
            r5.append(r15)
            r5.append(r8)
            r7 = r22
            r5.append(r7)
            J3.I.c(r5, r4, r6, r3)
            java.io.PrintWriter r3 = r0.out
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r12 = r19
            r5.<init>(r12)
            r19 = r1
            java.lang.String r1 = r10.name
            r5.append(r1)
            r1 = r32
            r5.append(r1)
            r5.append(r4)
            r4 = r24
            r5.append(r4)
            java.lang.String r5 = r5.toString()
            r3.println(r5)
            java.io.PrintWriter r3 = r0.out
            r5 = r25
            r3.println(r5)
            int r3 = r20 + 1
            r30 = r26
            r4 = r36
            r7 = r1
            r5 = r3
            r1 = r19
            r3 = r28
            r19 = r12
            r28 = r21
            goto L422
        L4d4:
            r4 = r24
            r5 = r25
            java.io.PrintWriter r1 = r0.out
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r6 = "    if (arr"
            r3.<init>(r6)
            r3.append(r2)
            r6 = r23
            r3.append(r6)
            java.lang.String r3 = r3.toString()
            r1.print(r3)
            r1 = r36
            java.lang.Class<?>[] r3 = r1.parameterTypes
            r3 = r3[r2]
            java.lang.String r3 = r3.getSimpleName()
            r6 = 6
            r7 = 0
            java.lang.String r3 = J3.F.c(r6, r7, r3)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            char r8 = r3.charAt(r7)
            char r8 = java.lang.Character.toLowerCase(r8)
            r6.append(r8)
            r8 = 1
            java.lang.String r9 = r3.substring(r8)
            r6.append(r9)
            java.lang.String r6 = r6.toString()
            boolean r9 = r1.criticalRegion
            if (r9 == 0) goto L544
            java.io.PrintWriter r3 = r0.out
            java.lang.String r6 = "env->ReleasePrimitiveArrayCritical(arr"
            java.lang.String r9 = ", ptr"
            java.lang.String r10 = " - position"
            java.lang.StringBuilder r6 = A.e.d(r6, r2, r9, r2, r10)
            r6.append(r2)
            r9 = r34
            r6.append(r9)
            r11 = r33
            r6.append(r11)
            r6.append(r4)
            java.lang.String r6 = r6.toString()
            r3.println(r6)
            goto L576
        L544:
            r11 = r33
            java.io.PrintWriter r9 = r0.out
            java.lang.String r10 = "env->Release"
            java.lang.String r12 = "ArrayElements(arr"
            java.lang.String r13 = ", (j"
            java.lang.StringBuilder r3 = J3.G.c(r10, r2, r3, r12, r13)
            java.lang.String r10 = "*)(ptr"
            java.lang.String r12 = " - position"
            J3.B.e(r3, r6, r10, r2, r12)
            r3.append(r2)
            java.lang.String r6 = "), "
            r3.append(r6)
            r3.append(r11)
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            r9.println(r3)
            goto L576
        L56f:
            r1 = r4
            r4 = r24
            r5 = r25
            goto L3de
        L576:
            int r2 = r2 + 1
            r3 = r5
            r5 = r8
            goto L43
        L57c:
            return
    }

    public void parametersBefore(org.bytedeco.javacpp.tools.MethodInformation r31) {
            r30 = this;
            r0 = r30
            r1 = r31
            java.lang.Class<?>[] r2 = r1.parameterTypes
            int r3 = r2.length
            r4 = 1
            r5 = 0
            if (r3 <= 0) goto L13
            r2 = r2[r5]
            java.lang.Class<java.lang.Class> r3 = java.lang.Class.class
            if (r2 != r3) goto L13
            r2 = r4
            goto L14
        L13:
            r2 = r5
        L14:
            java.lang.String r3 = ""
            r8 = r3
            r7 = 0
        L18:
            java.lang.Class<?>[] r9 = r1.parameterTypes
            int r10 = r9.length
            if (r2 >= r10) goto L6da
            r9 = r9[r2]
            boolean r9 = r9.isPrimitive()
            if (r9 != 0) goto L6c2
            java.lang.annotation.Annotation r9 = r0.by(r1, r2)
            java.lang.String r10 = r0.cast(r1, r2)
            boolean[] r11 = r1.parameterRaw
            boolean r11 = r11[r2]
            if (r11 == 0) goto L38
            java.lang.String[] r11 = new java.lang.String[r4]
            r11[r5] = r3
            goto L3c
        L38:
            java.lang.String[] r11 = r0.cppTypeName(r1, r2)
        L3c:
            boolean[] r12 = r1.parameterRaw
            boolean r12 = r12[r2]
            if (r12 == 0) goto L44
            r12 = 0
            goto L48
        L44:
            org.bytedeco.javacpp.tools.AdapterInformation r12 = r0.adapterInformation(r5, r1, r2)
        L48:
            java.lang.Class<?>[] r13 = r1.parameterTypes
            r13 = r13[r2]
            java.lang.Class<java.lang.Enum> r14 = java.lang.Enum.class
            boolean r13 = r14.isAssignableFrom(r13)
            java.lang.String r14 = "        env->ThrowNew(JavaCPP_getClass(env, "
            java.lang.String r15 = "    if (arg"
            java.lang.String r6 = ")env->Get"
            java.lang.String r5 = "    }"
            java.lang.String r17 = " 0;"
            java.lang.Class r4 = java.lang.Void.TYPE
            r19 = r3
            java.lang.String r3 = " == NULL) {"
            r20 = r7
            java.lang.String r7 = "    "
            r21 = r8
            java.lang.String r8 = ";"
            if (r13 == 0) goto L137
            r13 = 1
            r0.accessesEnums = r13
            java.lang.Class<?>[] r9 = r1.parameterTypes
            r9 = r9[r2]
            java.lang.String r9 = r0.enumValueType(r9)
            if (r9 == 0) goto L131
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r12 = 0
            char r18 = r9.charAt(r12)
            char r12 = java.lang.Character.toUpperCase(r18)
            r10.append(r12)
            java.lang.String r12 = r9.substring(r13)
            r10.append(r12)
            java.lang.String r10 = r10.toString()
            java.io.PrintWriter r12 = r0.out
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>(r15)
            r13.append(r2)
            r13.append(r3)
            java.lang.String r3 = r13.toString()
            r12.println(r3)
            java.io.PrintWriter r3 = r0.out
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>(r14)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r13 = r0.jclasses
            java.lang.Class<java.lang.NullPointerException> r14 = java.lang.NullPointerException.class
            int r13 = r13.index(r14)
            r12.append(r13)
            java.lang.String r13 = "), \"Enum for argument "
            r12.append(r13)
            r12.append(r2)
            java.lang.String r13 = " is NULL.\");"
            r12.append(r13)
            java.lang.String r12 = r12.toString()
            r3.println(r12)
            java.io.PrintWriter r3 = r0.out
            java.lang.Class<?> r12 = r1.returnType
            if (r12 != r4) goto Ld6
            goto Ld8
        Ld6:
            r8 = r17
        Ld8:
            java.lang.String r4 = "        return"
            java.lang.String r4 = r4.concat(r8)
            r3.println(r4)
            java.io.PrintWriter r3 = r0.out
            r3.println(r5)
            java.io.PrintWriter r3 = r0.out
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r7)
            r16 = 0
            r5 = r11[r16]
            r4.append(r5)
            java.lang.String r5 = " val"
            r4.append(r5)
            r4.append(r2)
            r18 = 1
            r5 = r11[r18]
            r4.append(r5)
            java.lang.String r5 = " = ("
            r4.append(r5)
            r5 = r11[r16]
            r4.append(r5)
            r5 = r11[r18]
            java.lang.String r7 = "Field(arg"
            G4.A.c(r4, r5, r6, r10, r7)
            r4.append(r2)
            java.lang.String r5 = ", JavaCPP_"
            r4.append(r5)
            r4.append(r9)
            java.lang.String r5 = "ValueFID);"
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            r3.println(r4)
            r16 = 0
            r18 = 1
            goto L6cc
        L131:
            r18 = r13
            r16 = 0
            goto L6cc
        L137:
            java.lang.Class<?>[] r13 = r1.parameterTypes
            r13 = r13[r2]
            r22 = r11
            java.lang.Class<org.bytedeco.javacpp.FunctionPointer> r11 = org.bytedeco.javacpp.FunctionPointer.class
            boolean r13 = r11.isAssignableFrom(r13)
            if (r13 == 0) goto L197
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r13 = r0.functions
            r23 = r10
            java.lang.Class<?>[] r10 = r1.parameterTypes
            r10 = r10[r2]
            r13.index(r10)
            java.lang.Class<?>[] r10 = r1.parameterTypes
            r10 = r10[r2]
            if (r10 != r11) goto L173
            org.bytedeco.javacpp.tools.Logger r10 = r0.logger
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r24 = r12
            java.lang.String r12 = "Method \""
            r13.<init>(r12)
            java.lang.reflect.Method r12 = r1.method
            r13.append(r12)
            java.lang.String r12 = "\" has an abstract FunctionPointer parameter, but a concrete subclass is required. Compilation will most likely fail."
            r13.append(r12)
            java.lang.String r12 = r13.toString()
            r10.warn(r12)
            goto L175
        L173:
            r24 = r12
        L175:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.Class<?>[] r12 = r1.parameterTypes
            r12 = r12[r2]
            java.lang.String r12 = functionClassName(r12)
            r10.append(r12)
            java.lang.String r12 = "*"
            r10.append(r12)
            java.lang.String r10 = r10.toString()
            r16 = 0
            r22[r16] = r10
            r18 = 1
            r22[r18] = r19
            goto L19d
        L197:
            r23 = r10
            r24 = r12
            r16 = 0
        L19d:
            r10 = r22[r16]
            int r10 = r10.length()
            java.lang.String r12 = " = arg"
            if (r10 == 0) goto L1ad
            boolean[] r10 = r1.parameterRaw
            boolean r10 = r10[r2]
            if (r10 == 0) goto L1b0
        L1ad:
            r4 = r7
            goto L69e
        L1b0:
            java.lang.String r10 = "void*"
            r13 = r22[r16]
            boolean r10 = r10.equals(r13)
            if (r10 == 0) goto L1ca
            java.lang.Class<?>[] r10 = r1.parameterTypes
            r10 = r10[r2]
            java.lang.Class<org.bytedeco.javacpp.annotation.Opaque> r13 = org.bytedeco.javacpp.annotation.Opaque.class
            boolean r10 = r10.isAnnotationPresent(r13)
            if (r10 != 0) goto L1ca
            java.lang.String r10 = "char*"
            r22[r16] = r10
        L1ca:
            java.io.PrintWriter r10 = r0.out
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>(r7)
            r25 = r7
            r7 = r22[r16]
            r13.append(r7)
            java.lang.String r7 = " ptr"
            r13.append(r7)
            r13.append(r2)
            r18 = 1
            r7 = r22[r18]
            r13.append(r7)
            java.lang.String r7 = " = "
            r13.append(r7)
            java.lang.String r7 = r13.toString()
            r10.print(r7)
            java.lang.Class<?>[] r7 = r1.parameterTypes
            r7 = r7[r2]
            java.lang.Class<org.bytedeco.javacpp.Pointer> r10 = org.bytedeco.javacpp.Pointer.class
            boolean r7 = r10.isAssignableFrom(r7)
            java.lang.String r10 = "("
            java.lang.String r13 = ");"
            r26 = r7
            java.lang.String r7 = "    void* owner"
            r27 = r15
            java.lang.String r15 = "    jlong size"
            r28 = r6
            java.lang.String r6 = " == NULL ? NULL : ("
            r29 = r10
            java.lang.String r10 = "arg"
            if (r26 == 0) goto L324
            r26 = r8
            java.io.PrintWriter r8 = r0.out
            java.lang.StringBuilder r6 = J3.C1334e.c(r2, r10, r6)
            r16 = 0
            r10 = r22[r16]
            r6.append(r10)
            r18 = 1
            r10 = r22[r18]
            r6.append(r10)
            java.lang.String r10 = ")jlong_to_ptr(env->GetLongField(arg"
            r6.append(r10)
            r6.append(r2)
            java.lang.String r10 = ", JavaCPP_addressFID));"
            r6.append(r10)
            java.lang.String r6 = r6.toString()
            r8.println(r6)
            if (r2 != 0) goto L251
            java.lang.Class<?> r6 = r1.cls
            boolean r6 = r11.isAssignableFrom(r6)
            if (r6 == 0) goto L251
            java.lang.Class<?> r6 = r1.cls
            java.lang.Class<org.bytedeco.javacpp.annotation.Namespace> r8 = org.bytedeco.javacpp.annotation.Namespace.class
            boolean r6 = r6.isAnnotationPresent(r8)
            if (r6 != 0) goto L272
        L251:
            boolean r6 = r9 instanceof org.bytedeco.javacpp.annotation.ByVal
            if (r6 == 0) goto L262
            r6 = r9
            org.bytedeco.javacpp.annotation.ByVal r6 = (org.bytedeco.javacpp.annotation.ByVal) r6
            java.lang.String r6 = r6.nullValue()
            int r6 = r6.length()
            if (r6 == 0) goto L272
        L262:
            boolean r6 = r9 instanceof org.bytedeco.javacpp.annotation.ByRef
            if (r6 == 0) goto L2c7
            org.bytedeco.javacpp.annotation.ByRef r9 = (org.bytedeco.javacpp.annotation.ByRef) r9
            java.lang.String r6 = r9.nullValue()
            int r6 = r6.length()
            if (r6 != 0) goto L2c7
        L272:
            java.io.PrintWriter r6 = r0.out
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "    if (ptr"
            r8.<init>(r9)
            r8.append(r2)
            r8.append(r3)
            java.lang.String r3 = r8.toString()
            r6.println(r3)
            java.io.PrintWriter r3 = r0.out
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r14)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r8 = r0.jclasses
            java.lang.Class<java.lang.NullPointerException> r9 = java.lang.NullPointerException.class
            int r8 = r8.index(r9)
            r6.append(r8)
            java.lang.String r8 = "), \"Pointer address of argument "
            r6.append(r8)
            r6.append(r2)
            java.lang.String r8 = " is NULL.\");"
            r6.append(r8)
            java.lang.String r6 = r6.toString()
            r3.println(r6)
            java.io.PrintWriter r3 = r0.out
            java.lang.Class<?> r6 = r1.returnType
            if (r6 != r4) goto L2b7
            r4 = r26
            goto L2b9
        L2b7:
            r4 = r17
        L2b9:
            java.lang.String r6 = "        return"
            java.lang.String r4 = r6.concat(r4)
            r3.println(r4)
            java.io.PrintWriter r3 = r0.out
            r3.println(r5)
        L2c7:
            if (r24 != 0) goto L2cb
            if (r20 == 0) goto L2e3
        L2cb:
            java.io.PrintWriter r3 = r0.out
            java.lang.String r4 = " == NULL ? 0 : env->GetLongField(arg"
            java.lang.StringBuilder r4 = A.e.d(r15, r2, r12, r2, r4)
            java.lang.String r5 = ", JavaCPP_limitFID);"
            J3.I.c(r4, r2, r5, r3)
            java.io.PrintWriter r3 = r0.out
            java.lang.String r4 = " = JavaCPP_getPointerOwner(env, arg"
            java.lang.String r4 = B3.b.a(r7, r2, r4, r2, r13)
            r3.println(r4)
        L2e3:
            java.lang.Class<?>[] r3 = r1.parameterTypes
            r3 = r3[r2]
            java.lang.Class<org.bytedeco.javacpp.annotation.Opaque> r4 = org.bytedeco.javacpp.annotation.Opaque.class
            boolean r3 = r3.isAnnotationPresent(r4)
            if (r3 != 0) goto L312
            java.io.PrintWriter r3 = r0.out
            java.lang.String r4 = "    jlong position"
            java.lang.String r5 = " == NULL ? 0 : env->GetLongField(arg"
            java.lang.StringBuilder r4 = A.e.d(r4, r2, r12, r2, r5)
            java.lang.String r5 = ", JavaCPP_positionFID);"
            J3.I.c(r4, r2, r5, r3)
            java.io.PrintWriter r3 = r0.out
            java.lang.String r4 = "    ptr"
            java.lang.String r5 = " += position"
            r8 = r26
            java.lang.String r4 = B3.b.a(r4, r2, r5, r2, r8)
            r3.println(r4)
            if (r24 != 0) goto L316
            if (r20 == 0) goto L312
            goto L316
        L312:
            r26 = r11
            goto L613
        L316:
            java.io.PrintWriter r3 = r0.out
            java.lang.String r4 = "    size"
            java.lang.String r5 = " -= position"
            java.lang.String r4 = B3.b.a(r4, r2, r5, r2, r8)
            r3.println(r4)
            goto L312
        L324:
            java.lang.Class<?>[] r9 = r1.parameterTypes
            r9 = r9[r2]
            java.lang.Class<java.lang.String> r14 = java.lang.String.class
            r26 = r11
            java.lang.String r11 = " = (void*)ptr"
            if (r9 != r14) goto L369
            r14 = 1
            r0.passesStrings = r14
            java.io.PrintWriter r3 = r0.out
            java.lang.String r4 = F9.c.a(r2, r10)
            boolean r5 = asUtf16(r1, r2)
            java.lang.String r4 = getStringData(r4, r5)
            r3.println(r4)
            if (r24 != 0) goto L348
            if (r20 == 0) goto L613
        L348:
            java.io.PrintWriter r3 = r0.out
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r15)
            r4.append(r2)
            java.lang.String r5 = " = 0;"
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            r3.println(r4)
            java.io.PrintWriter r3 = r0.out
            java.lang.String r4 = B3.b.a(r7, r2, r11, r2, r8)
            r3.println(r4)
            goto L613
        L369:
            boolean r9 = r9.isArray()
            if (r9 == 0) goto L435
            java.lang.Class<?>[] r9 = r1.parameterTypes
            r9 = r9[r2]
            java.lang.Class r9 = r9.getComponentType()
            boolean r9 = r9.isPrimitive()
            if (r9 == 0) goto L435
            java.io.PrintWriter r3 = r0.out
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r10)
            r4.append(r2)
            java.lang.String r5 = " == NULL ? NULL : "
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            r3.print(r4)
            java.lang.Class<?>[] r3 = r1.parameterTypes
            r3 = r3[r2]
            java.lang.Class r3 = r3.getComponentType()
            java.lang.String r3 = r3.getName()
            boolean r4 = r1.criticalRegion
            if (r4 != 0) goto L3b3
            boolean r4 = r1.valueGetter
            if (r4 != 0) goto L3b3
            boolean r4 = r1.valueSetter
            if (r4 != 0) goto L3b3
            boolean r4 = r1.memberGetter
            if (r4 != 0) goto L3b3
            boolean r4 = r1.memberSetter
            if (r4 == 0) goto L3b6
        L3b3:
            r9 = r29
            goto L3f0
        L3b6:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r5 = 0
            char r6 = r3.charAt(r5)
            char r6 = java.lang.Character.toUpperCase(r6)
            r4.append(r6)
            r14 = 1
            java.lang.String r3 = r3.substring(r14)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            java.io.PrintWriter r4 = r0.out
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r9 = r29
            r6.<init>(r9)
            r10 = r22[r5]
            r6.append(r10)
            r5 = r22[r14]
            java.lang.String r10 = "ArrayElements(arg"
            r14 = r28
            G4.A.c(r6, r5, r14, r3, r10)
            java.lang.String r3 = ", NULL);"
            J3.I.c(r6, r2, r3, r4)
            goto L419
        L3f0:
            java.io.PrintWriter r3 = r0.out
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r9)
            r16 = 0
            r5 = r22[r16]
            r4.append(r5)
            r18 = 1
            r5 = r22[r18]
            r4.append(r5)
            java.lang.String r5 = ")env->GetPrimitiveArrayCritical(arg"
            r4.append(r5)
            r4.append(r2)
            java.lang.String r5 = ", NULL);"
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            r3.println(r4)
        L419:
            if (r24 != 0) goto L41d
            if (r20 == 0) goto L431
        L41d:
            java.io.PrintWriter r3 = r0.out
            java.lang.String r4 = " == NULL ? 0 : env->GetArrayLength(arg"
            java.lang.StringBuilder r4 = A.e.d(r15, r2, r12, r2, r4)
            J3.I.c(r4, r2, r13, r3)
            java.io.PrintWriter r3 = r0.out
            java.lang.String r4 = B3.b.a(r7, r2, r11, r2, r8)
            r3.println(r4)
        L431:
            r29 = r9
            goto L613
        L435:
            r14 = r28
            java.lang.Class<?>[] r9 = r1.parameterTypes
            r9 = r9[r2]
            r28 = r5
            java.lang.Class<java.nio.Buffer> r5 = java.nio.Buffer.class
            boolean r5 = r5.isAssignableFrom(r9)
            if (r5 == 0) goto L5d5
            java.io.PrintWriter r5 = r0.out
            java.lang.StringBuilder r9 = J3.C1334e.c(r2, r10, r6)
            r16 = 0
            r10 = r22[r16]
            r9.append(r10)
            r18 = 1
            r10 = r22[r18]
            r9.append(r10)
            java.lang.String r10 = ")env->GetDirectBufferAddress(arg"
            r9.append(r10)
            r9.append(r2)
            r9.append(r13)
            java.lang.String r9 = r9.toString()
            r5.println(r9)
            if (r24 != 0) goto L46f
            if (r20 == 0) goto L485
        L46f:
            java.io.PrintWriter r5 = r0.out
            java.lang.String r9 = " == NULL ? 0 : env->GetIntField(arg"
            java.lang.StringBuilder r9 = A.e.d(r15, r2, r12, r2, r9)
            java.lang.String r10 = ", JavaCPP_bufferLimitFID);"
            J3.I.c(r9, r2, r10, r5)
            java.io.PrintWriter r5 = r0.out
            java.lang.String r7 = B3.b.a(r7, r2, r11, r2, r8)
            r5.println(r7)
        L485:
            java.lang.Class<?>[] r5 = r1.parameterTypes
            r5 = r5[r2]
            java.lang.Class<java.nio.Buffer> r7 = java.nio.Buffer.class
            if (r5 == r7) goto L5a7
            java.lang.String r5 = r5.getSimpleName()
            r7 = 6
            r9 = 0
            java.lang.String r5 = J3.F.c(r7, r9, r5)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            char r10 = r5.charAt(r9)
            char r9 = java.lang.Character.toLowerCase(r10)
            r7.append(r9)
            r9 = 1
            java.lang.String r10 = r5.substring(r9)
            r7.append(r10)
            java.lang.String r7 = r7.toString()
            java.io.PrintWriter r9 = r0.out
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "    j"
            r10.<init>(r11)
            r10.append(r7)
            java.lang.String r11 = "Array arr"
            r10.append(r11)
            r10.append(r2)
            java.lang.String r11 = " = NULL;"
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            r9.println(r10)
            java.io.PrintWriter r9 = r0.out
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "    jlong offset"
            r10.<init>(r11)
            r10.append(r2)
            java.lang.String r11 = " = 0;"
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            r9.println(r10)
            java.io.PrintWriter r9 = r0.out
            java.lang.String r10 = " != NULL && ptr"
            r11 = r27
            java.lang.String r3 = B3.b.a(r11, r2, r10, r2, r3)
            r9.println(r3)
            java.io.PrintWriter r3 = r0.out
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "        arr"
            r9.<init>(r10)
            r9.append(r2)
            java.lang.String r10 = " = (j"
            r9.append(r10)
            r9.append(r7)
            java.lang.String r7 = "Array)env->CallObjectMethod(arg"
            r9.append(r7)
            java.lang.String r7 = ", JavaCPP_arrayMID);"
            J3.I.c(r9, r2, r7, r3)
            java.io.PrintWriter r3 = r0.out
            java.lang.String r7 = "        offset"
            java.lang.String r9 = " = env->CallIntMethod(arg"
            java.lang.String r10 = ", JavaCPP_arrayOffsetMID);"
            java.lang.String r7 = B3.b.a(r7, r2, r9, r2, r10)
            r3.println(r7)
            java.io.PrintWriter r3 = r0.out
            java.lang.String r7 = "        if (env->ExceptionOccurred() != NULL) {"
            r3.println(r7)
            java.io.PrintWriter r3 = r0.out
            java.lang.Class<?> r7 = r1.returnType
            if (r7 != r4) goto L534
            r4 = r8
            goto L536
        L534:
            r4 = r17
        L536:
            java.lang.String r7 = "            return"
            java.lang.String r4 = r7.concat(r4)
            r3.println(r4)
            java.io.PrintWriter r3 = r0.out
            java.lang.String r4 = "        } else {"
            r3.println(r4)
            boolean r3 = r1.criticalRegion
            if (r3 == 0) goto L56a
            java.io.PrintWriter r3 = r0.out
            java.lang.String r4 = "            ptr"
            java.lang.String r5 = " = arr"
            java.lang.StringBuilder r4 = A.e.d(r4, r2, r5, r2, r6)
            r16 = 0
            r5 = r22[r16]
            r4.append(r5)
            r18 = 1
            r5 = r22[r18]
            java.lang.String r6 = ")env->GetPrimitiveArrayCritical(arr"
            java.lang.String r7 = ", NULL) + offset"
            J3.B.e(r4, r5, r6, r2, r7)
            J3.I.c(r4, r2, r8, r3)
            goto L599
        L56a:
            java.io.PrintWriter r3 = r0.out
            java.lang.String r4 = "            ptr"
            java.lang.String r7 = " = arr"
            java.lang.StringBuilder r4 = A.e.d(r4, r2, r7, r2, r6)
            r16 = 0
            r6 = r22[r16]
            r4.append(r6)
            r18 = 1
            r6 = r22[r18]
            java.lang.String r7 = "ArrayElements(arr"
            G4.A.c(r4, r6, r14, r5, r7)
            r4.append(r2)
            java.lang.String r5 = ", NULL) + offset"
            r4.append(r5)
            r4.append(r2)
            r4.append(r8)
            java.lang.String r4 = r4.toString()
            r3.println(r4)
        L599:
            java.io.PrintWriter r3 = r0.out
            java.lang.String r4 = "        }"
            r3.println(r4)
            java.io.PrintWriter r3 = r0.out
            r4 = r28
            r3.println(r4)
        L5a7:
            java.io.PrintWriter r3 = r0.out
            java.lang.String r4 = "    jlong position"
            java.lang.String r5 = " == NULL ? 0 : env->GetIntField(arg"
            java.lang.StringBuilder r4 = A.e.d(r4, r2, r12, r2, r5)
            java.lang.String r5 = ", JavaCPP_bufferPositionFID);"
            J3.I.c(r4, r2, r5, r3)
            java.io.PrintWriter r3 = r0.out
            java.lang.String r4 = "    ptr"
            java.lang.String r5 = " += position"
            java.lang.String r4 = B3.b.a(r4, r2, r5, r2, r8)
            r3.println(r4)
            if (r24 != 0) goto L5c7
            if (r20 == 0) goto L613
        L5c7:
            java.io.PrintWriter r3 = r0.out
            java.lang.String r4 = "    size"
            java.lang.String r5 = " -= position"
            java.lang.String r4 = B3.b.a(r4, r2, r5, r2, r8)
            r3.println(r4)
            goto L613
        L5d5:
            java.io.PrintWriter r3 = r0.out
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r10)
            r4.append(r2)
            r4.append(r8)
            java.lang.String r4 = r4.toString()
            r3.println(r4)
            org.bytedeco.javacpp.tools.Logger r3 = r0.logger
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Method \""
            r4.<init>(r5)
            java.lang.reflect.Method r5 = r1.method
            r4.append(r5)
            java.lang.String r5 = "\" has an unsupported parameter of type \""
            r4.append(r5)
            java.lang.Class<?>[] r5 = r1.parameterTypes
            r5 = r5[r2]
            java.lang.String r5 = r5.getCanonicalName()
            r4.append(r5)
            java.lang.String r5 = "\". Compilation will most likely fail."
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            r3.warn(r4)
        L613:
            if (r24 == 0) goto L639
            r14 = 1
            r0.usesAdapters = r14
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r4 = r25
            r3.<init>(r4)
            r6 = r24
            java.lang.String r4 = r6.name
            r3.append(r4)
            java.lang.String r4 = " adapter"
            r3.append(r4)
            r3.append(r2)
            r9 = r29
            r3.append(r9)
            java.lang.String r8 = r3.toString()
            r7 = r6
            goto L63d
        L639:
            r7 = r20
            r8 = r21
        L63d:
            if (r7 == 0) goto L67e
            java.lang.Class<?> r3 = r1.cls
            r4 = r26
            boolean r3 = r4.isAssignableFrom(r3)
            if (r3 != 0) goto L64f
            r3 = r23
            java.lang.String r8 = A.c.d(r8, r3)
        L64f:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r8)
            java.lang.String r4 = "ptr"
            r3.append(r4)
            r3.append(r2)
            java.lang.String r4 = ", size"
            r3.append(r4)
            r3.append(r2)
            java.lang.String r4 = ", owner"
            java.lang.String r3 = C3.c0.a(r2, r4, r3)
            int r4 = r7.argc
            r18 = 1
            int r4 = r4 + (-1)
            r7.argc = r4
            if (r4 <= 0) goto L67d
            java.lang.String r4 = ", "
            java.lang.String r3 = A.c.d(r3, r4)
        L67d:
            r8 = r3
        L67e:
            if (r7 == 0) goto L699
            int r3 = r7.argc
            if (r3 > 0) goto L699
            java.io.PrintWriter r3 = r0.out
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r8)
            r4.append(r13)
            java.lang.String r4 = r4.toString()
            r3.println(r4)
            r7 = 0
        L699:
            r16 = 0
            r18 = 1
            goto L6d0
        L69e:
            boolean[] r3 = r1.parameterRaw
            r18 = 1
            r3[r2] = r18
            java.lang.Class<?>[] r3 = r1.parameterTypes
            r3 = r3[r2]
            java.lang.String r3 = jniTypeName(r3)
            r16 = 0
            r22[r16] = r3
            java.io.PrintWriter r3 = r0.out
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r4)
            r4 = r22[r16]
            java.lang.String r6 = " ptr"
            J3.B.e(r5, r4, r6, r2, r12)
            J3.I.c(r5, r2, r8, r3)
            goto L6cc
        L6c2:
            r19 = r3
            r18 = r4
            r16 = r5
            r20 = r7
            r21 = r8
        L6cc:
            r7 = r20
            r8 = r21
        L6d0:
            int r2 = r2 + 1
            r5 = r16
            r4 = r18
            r3 = r19
            goto L18
        L6da:
            return
    }

    public void returnAfter(org.bytedeco.javacpp.tools.MethodInformation r22) {
            r21 = this;
            r0 = r21
            r1 = r22
            java.lang.Class<?> r2 = r1.throwsException
            if (r2 == 0) goto Lb
            java.lang.String r2 = "        "
            goto Ld
        Lb:
            java.lang.String r2 = "    "
        Ld:
            boolean r3 = r1.allocator
            java.lang.String r4 = ""
            r5 = 1
            r6 = 0
            if (r3 != 0) goto L2c
            boolean r3 = r1.arrayAllocator
            if (r3 == 0) goto L1a
            goto L2c
        L1a:
            boolean r3 = r1.returnRaw
            if (r3 == 0) goto L23
            java.lang.String[] r3 = new java.lang.String[r5]
            r3[r6] = r4
            goto L32
        L23:
            java.lang.Class<?> r3 = r1.returnType
            java.lang.annotation.Annotation[] r7 = r1.annotations
            java.lang.String[] r3 = r0.cppCastTypeName(r3, r7)
            goto L32
        L2c:
            java.lang.Class<?> r3 = r1.cls
            java.lang.String[] r3 = r0.cppTypeName(r3)
        L32:
            java.lang.annotation.Annotation[] r7 = r1.annotations
            java.lang.annotation.Annotation r7 = r0.by(r7)
            java.lang.String r8 = valueTypeName(r3)
            java.lang.annotation.Annotation[] r9 = r1.annotations
            org.bytedeco.javacpp.tools.AdapterInformation r8 = r0.adapterInformation(r6, r8, r9)
            boolean r9 = r1.deallocator
            java.lang.String r10 = ";"
            if (r9 == 0) goto L4a
            r9 = r4
            goto L4b
        L4a:
            r9 = r10
        L4b:
            java.lang.annotation.Annotation[] r11 = r1.annotations
            java.lang.annotation.Annotation r11 = r0.by(r11)
            boolean r11 = r11 instanceof org.bytedeco.javacpp.annotation.ByRef
            java.lang.Class<java.lang.String> r12 = java.lang.String.class
            if (r11 == 0) goto L75
            java.lang.Class<?> r11 = r1.returnType
            if (r11 != r12) goto L75
            if (r8 != 0) goto L75
            java.io.PrintWriter r11 = r0.out
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r14 = ");\n"
            r13.<init>(r14)
            r13.append(r2)
            java.lang.String r14 = "rptr = rstr.c_str()"
            r13.append(r14)
            java.lang.String r13 = r13.toString()
            r11.print(r13)
        L75:
            boolean r11 = r1.allocator
            java.lang.String r13 = ")"
            if (r11 != 0) goto L87
            boolean r11 = r1.arrayAllocator
            if (r11 != 0) goto L87
            java.lang.Class<?> r11 = r1.returnType
            boolean r11 = r11.isPrimitive()
            if (r11 != 0) goto L8d
        L87:
            if (r8 == 0) goto L8d
            java.lang.String r9 = r13.concat(r9)
        L8d:
            java.lang.Class<?> r11 = r1.returnType
            java.lang.Class<org.bytedeco.javacpp.Pointer> r14 = org.bytedeco.javacpp.Pointer.class
            boolean r11 = r14.isAssignableFrom(r11)
            java.lang.Class<org.bytedeco.javacpp.FunctionPointer> r15 = org.bytedeco.javacpp.FunctionPointer.class
            r16 = r6
            java.lang.Class<java.nio.Buffer> r6 = java.nio.Buffer.class
            r17 = r5
            java.lang.String r5 = "}"
            if (r11 != 0) goto Lc6
            java.lang.Class<?> r11 = r1.returnType
            boolean r11 = r11.isArray()
            if (r11 == 0) goto Lb5
            java.lang.Class<?> r11 = r1.returnType
            java.lang.Class r11 = r11.getComponentType()
            boolean r11 = r11.isPrimitive()
            if (r11 != 0) goto Lc6
        Lb5:
            java.lang.Class<?> r11 = r1.returnType
            boolean r11 = r6.isAssignableFrom(r11)
            if (r11 != 0) goto Lc6
            java.lang.Class<?> r11 = r1.returnType
            if (r11 != r12) goto Lc2
            goto Lc6
        Lc2:
            r18 = r3
            goto L173
        Lc6:
            boolean r11 = r7 instanceof org.bytedeco.javacpp.annotation.ByVal
            if (r11 != 0) goto Ld7
            boolean r11 = r7 instanceof org.bytedeco.javacpp.annotation.ByRef
            if (r11 == 0) goto Le0
            r11 = r7
            org.bytedeco.javacpp.annotation.ByRef r11 = (org.bytedeco.javacpp.annotation.ByRef) r11
            boolean r11 = r11.value()
            if (r11 == 0) goto Le0
        Ld7:
            if (r8 != 0) goto Le0
            java.lang.String r4 = A.b.e(r13, r9)
            r18 = r3
            goto L142
        Le0:
            boolean r11 = r7 instanceof org.bytedeco.javacpp.annotation.ByPtrPtr
            if (r11 == 0) goto L13f
            java.io.PrintWriter r11 = r0.out
            r11.println(r9)
            java.io.PrintWriter r9 = r0.out
            java.lang.String r11 = "if (rptrptr == NULL) {"
            java.lang.String r11 = r2.concat(r11)
            r9.println(r11)
            java.io.PrintWriter r9 = r0.out
            java.lang.String r11 = "    env->ThrowNew(JavaCPP_getClass(env, "
            java.lang.StringBuilder r11 = A.e.e(r2, r11)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r13 = r0.jclasses
            r18 = r3
            java.lang.Class<java.lang.NullPointerException> r3 = java.lang.NullPointerException.class
            int r3 = r13.index(r3)
            java.lang.String r13 = "), \"Return pointer address is NULL.\");"
            J3.I.c(r11, r3, r13, r9)
            java.io.PrintWriter r3 = r0.out
            java.lang.String r9 = "} else {"
            java.lang.String r9 = r2.concat(r9)
            r3.println(r9)
            java.lang.Class<?> r3 = r1.returnType
            boolean r3 = r15.isAssignableFrom(r3)
            if (r3 == 0) goto L12a
            java.io.PrintWriter r3 = r0.out
            java.lang.String r9 = "    rptr->ptr = *rptrptr;"
            java.lang.String r9 = r2.concat(r9)
            r3.println(r9)
            goto L135
        L12a:
            java.io.PrintWriter r3 = r0.out
            java.lang.String r9 = "    rptr = *rptrptr;"
            java.lang.String r9 = r2.concat(r9)
            r3.println(r9)
        L135:
            java.io.PrintWriter r3 = r0.out
            java.lang.String r9 = r2.concat(r5)
            r3.println(r9)
            goto L142
        L13f:
            r18 = r3
            r4 = r9
        L142:
            if (r8 == 0) goto L172
            java.lang.Class<?> r3 = r1.returnType
            boolean r3 = r3.isArray()
            if (r3 == 0) goto L172
            java.lang.Class<?> r3 = r1.returnType
            java.lang.Class r3 = r3.getComponentType()
            boolean r3 = r3.isPrimitive()
            if (r3 == 0) goto L172
            r3 = r18[r16]
            java.lang.String r9 = "const "
            boolean r3 = r3.startsWith(r9)
            if (r3 != 0) goto L172
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r9)
            r9 = r18[r16]
            r3.append(r9)
            java.lang.String r3 = r3.toString()
            r18[r16] = r3
        L172:
            r9 = r4
        L173:
            java.io.PrintWriter r3 = r0.out
            r3.println(r9)
            java.lang.Class<?> r3 = r1.returnType
            java.lang.Class r4 = java.lang.Void.TYPE
            java.lang.String r9 = "::deallocate : 0;"
            java.lang.String r11 = "void (*deallocator)(void*) = rowner != NULL ? &"
            java.lang.String r13 = "void (*deallocator)(void*) = 0;"
            r19 = r6
            java.lang.String r6 = "void* rowner = radapter.owner;"
            r20 = r10
            java.lang.String r10 = "jlong rcapacity = (jlong)radapter.size;"
            if (r3 != r4) goto L2d1
            boolean r3 = r1.allocator
            if (r3 != 0) goto L194
            boolean r3 = r1.arrayAllocator
            if (r3 == 0) goto L6dd
        L194:
            java.lang.Class<?> r3 = r1.cls
            if (r3 == r14) goto L1ac
            java.lang.Class<org.bytedeco.javacpp.annotation.NoDeallocator> r4 = org.bytedeco.javacpp.annotation.NoDeallocator.class
            boolean r3 = r3.isAnnotationPresent(r4)
            if (r3 != 0) goto L1ac
            java.lang.reflect.Method r3 = r1.method
            boolean r3 = r3.isAnnotationPresent(r4)
            if (r3 == 0) goto L1a9
            goto L1ac
        L1a9:
            r3 = r16
            goto L1ae
        L1ac:
            r3 = r17
        L1ae:
            if (r8 == 0) goto L1fd
            java.io.PrintWriter r4 = r0.out
            java.lang.StringBuilder r5 = G3.f.c(r2)
            r7 = r18[r16]
            r5.append(r7)
            java.lang.String r7 = " rptr"
            r5.append(r7)
            r7 = r18[r17]
            java.lang.String r12 = " = radapter;"
            J3.J.d(r5, r7, r12, r4)
            java.io.PrintWriter r4 = r0.out
            java.lang.String r5 = r2.concat(r10)
            r4.println(r5)
            java.io.PrintWriter r4 = r0.out
            java.lang.String r5 = r2.concat(r6)
            r4.println(r5)
            if (r3 == 0) goto L1e5
            java.io.PrintWriter r3 = r0.out
            java.lang.String r4 = r2.concat(r13)
            r3.println(r4)
            goto L1f0
        L1e5:
            java.io.PrintWriter r3 = r0.out
            java.lang.StringBuilder r4 = A.e.e(r2, r11)
            java.lang.String r5 = r8.name
            J3.J.d(r4, r5, r9, r3)
        L1f0:
            java.io.PrintWriter r3 = r0.out
            java.lang.String r4 = "JavaCPP_initPointer(env, obj, rptr, rcapacity, rowner, deallocator);"
            java.lang.String r4 = r2.concat(r4)
            r3.println(r4)
            goto L292
        L1fd:
            java.io.PrintWriter r4 = r0.out
            java.lang.String r5 = "jlong rcapacity = "
            java.lang.StringBuilder r5 = A.e.e(r2, r5)
            boolean r6 = r1.arrayAllocator
            if (r6 == 0) goto L20c
            java.lang.String r6 = "arg0;"
            goto L20e
        L20c:
            java.lang.String r6 = "1;"
        L20e:
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            r4.println(r5)
            java.io.PrintWriter r4 = r0.out
            java.lang.String r5 = "JavaCPP_initPointer(env, obj, rptr, rcapacity, rptr, "
            java.lang.String r5 = r2.concat(r5)
            r4.print(r5)
            java.lang.String r4 = "NULL);"
            if (r3 == 0) goto L22d
            java.io.PrintWriter r3 = r0.out
            r3.println(r4)
            goto L292
        L22d:
            boolean r3 = r1.arrayAllocator
            java.lang.String r5 = "&JavaCPP_"
            if (r3 == 0) goto L25b
            java.io.PrintWriter r3 = r0.out
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r5)
            java.lang.Class<?> r5 = r1.cls
            java.lang.String r5 = r5.getName()
            java.lang.String r5 = mangle(r5)
            r4.append(r5)
            java.lang.String r5 = "_deallocateArray);"
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            r3.println(r4)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r3 = r0.arrayDeallocators
            java.lang.Class<?> r4 = r1.cls
            r3.index(r4)
            goto L292
        L25b:
            java.lang.reflect.Method r3 = r1.method
            java.lang.Class<org.bytedeco.javacpp.annotation.Name> r6 = org.bytedeco.javacpp.annotation.Name.class
            boolean r3 = r3.isAnnotationPresent(r6)
            if (r3 != 0) goto L28d
            java.io.PrintWriter r3 = r0.out
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r5)
            java.lang.Class<?> r5 = r1.cls
            java.lang.String r5 = r5.getName()
            java.lang.String r5 = mangle(r5)
            r4.append(r5)
            java.lang.String r5 = "_deallocate);"
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            r3.println(r4)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r3 = r0.deallocators
            java.lang.Class<?> r4 = r1.cls
            r3.index(r4)
            goto L292
        L28d:
            java.io.PrintWriter r3 = r0.out
            r3.println(r4)
        L292:
            java.util.Map<java.lang.Class, java.util.Set<java.lang.String>> r3 = r0.virtualFunctions
            java.lang.Class<?> r1 = r1.cls
            boolean r1 = r3.containsKey(r1)
            if (r1 == 0) goto L6dd
            java.lang.String r1 = valueTypeName(r18)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "JavaCPP_"
            r3.<init>(r4)
            java.lang.String r1 = mangle(r1)
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            java.io.PrintWriter r0 = r0.out
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r2)
            java.lang.String r2 = "(("
            r3.append(r2)
            r3.append(r1)
            java.lang.String r1 = "*)rptr)->obj = env->NewWeakGlobalRef(obj);"
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r0.println(r1)
            return
        L2d1:
            boolean r4 = r1.valueSetter
            if (r4 != 0) goto L6dd
            boolean r4 = r1.memberSetter
            if (r4 != 0) goto L6dd
            boolean r4 = r1.noReturnGetter
            if (r4 == 0) goto L2df
            goto L6dd
        L2df:
            boolean r3 = r3.isPrimitive()
            if (r3 == 0) goto L303
            java.io.PrintWriter r0 = r0.out
            java.lang.String r3 = "rarg = ("
            java.lang.StringBuilder r2 = A.e.e(r2, r3)
            java.lang.Class<?> r1 = r1.returnType
            java.lang.String r1 = jniTypeName(r1)
            r2.append(r1)
            java.lang.String r1 = ")rval;"
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.println(r1)
            return
        L303:
            boolean r3 = r1.returnRaw
            if (r3 == 0) goto L313
            java.io.PrintWriter r0 = r0.out
            java.lang.String r1 = "rarg = rptr;"
            java.lang.String r1 = r2.concat(r1)
            r0.println(r1)
            return
        L313:
            java.lang.Class<java.lang.Enum> r3 = java.lang.Enum.class
            java.lang.Class<?> r4 = r1.returnType
            boolean r3 = r3.isAssignableFrom(r4)
            java.lang.String r4 = "    env->Set"
            if (r3 == 0) goto L389
            r3 = r17
            r0.accessesEnums = r3
            java.lang.Class<?> r1 = r1.returnType
            java.lang.String r1 = r0.enumValueType(r1)
            if (r1 == 0) goto L6dd
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r7 = r16
            char r7 = r1.charAt(r7)
            char r7 = java.lang.Character.toUpperCase(r7)
            r6.append(r7)
            java.lang.String r3 = r1.substring(r3)
            r6.append(r3)
            java.lang.String r3 = r6.toString()
            java.io.PrintWriter r6 = r0.out
            java.lang.String r7 = "if (rarg != NULL) {"
            java.lang.String r7 = r2.concat(r7)
            r6.println(r7)
            java.io.PrintWriter r6 = r0.out
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r2)
            r7.append(r4)
            r7.append(r3)
            java.lang.String r3 = "Field(rarg, JavaCPP_"
            r7.append(r3)
            r7.append(r1)
            java.lang.String r3 = "ValueFID, (j"
            r7.append(r3)
            r7.append(r1)
            java.lang.String r1 = ")rval);"
            r7.append(r1)
            java.lang.String r1 = r7.toString()
            r6.println(r1)
            java.io.PrintWriter r0 = r0.out
            java.lang.String r1 = r2.concat(r5)
            r0.println(r1)
            return
        L389:
            if (r8 == 0) goto L3cb
            java.io.PrintWriter r3 = r0.out
            java.lang.String r15 = "rptr = radapter;"
            java.lang.String r15 = r2.concat(r15)
            r3.println(r15)
            java.lang.Class<?> r3 = r1.returnType
            if (r3 == r12) goto L3c9
            java.io.PrintWriter r3 = r0.out
            java.lang.String r10 = r2.concat(r10)
            r3.println(r10)
            java.lang.Class<?> r3 = r1.returnType
            boolean r3 = r14.isAssignableFrom(r3)
            if (r3 == 0) goto L3c0
            java.io.PrintWriter r3 = r0.out
            java.lang.String r6 = r2.concat(r6)
            r3.println(r6)
            java.io.PrintWriter r3 = r0.out
            java.lang.StringBuilder r6 = A.e.e(r2, r11)
            java.lang.String r10 = r8.name
            J3.J.d(r6, r10, r9, r3)
            goto L3c9
        L3c0:
            java.io.PrintWriter r3 = r0.out
            java.lang.String r6 = r2.concat(r13)
            r3.println(r6)
        L3c9:
            r3 = 1
            goto L419
        L3cb:
            boolean r3 = r7 instanceof org.bytedeco.javacpp.annotation.ByVal
            if (r3 != 0) goto L3da
            java.lang.Class<?> r3 = r1.returnType
            boolean r3 = r15.isAssignableFrom(r3)
            if (r3 == 0) goto L3d8
            goto L3da
        L3d8:
            r3 = 0
            goto L419
        L3da:
            java.io.PrintWriter r3 = r0.out
            java.lang.String r6 = "jlong rcapacity = 1;"
            java.lang.String r6 = r2.concat(r6)
            r3.println(r6)
            java.io.PrintWriter r3 = r0.out
            java.lang.String r6 = "void* rowner = (void*)rptr;"
            java.lang.String r6 = r2.concat(r6)
            r3.println(r6)
            java.io.PrintWriter r3 = r0.out
            java.lang.String r6 = "void (*deallocator)(void*) = &JavaCPP_"
            java.lang.StringBuilder r6 = A.e.e(r2, r6)
            java.lang.Class<?> r9 = r1.returnType
            java.lang.String r9 = r9.getName()
            java.lang.String r9 = mangle(r9)
            r6.append(r9)
            java.lang.String r9 = "_deallocate;"
            r6.append(r9)
            java.lang.String r6 = r6.toString()
            r3.println(r6)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r3 = r0.deallocators
            java.lang.Class<?> r6 = r1.returnType
            r3.index(r6)
            goto L3c9
        L419:
            java.lang.Class<?> r6 = r1.returnType
            boolean r6 = r14.isAssignableFrom(r6)
            java.lang.String r9 = "if (rptr != NULL) {"
            if (r6 == 0) goto L546
            java.io.PrintWriter r4 = r0.out
            r4.print(r2)
            boolean r4 = r7 instanceof org.bytedeco.javacpp.annotation.ByVal
            if (r4 != 0) goto L4d9
            int r4 = r1.modifiers
            boolean r4 = java.lang.reflect.Modifier.isStatic(r4)
            java.lang.String r6 = "} else "
            if (r4 == 0) goto L4b0
            java.lang.Class<?>[] r4 = r1.parameterTypes
            int r4 = r4.length
            if (r4 <= 0) goto L4b0
            r4 = 0
        L43c:
            java.lang.Class<?>[] r8 = r1.parameterTypes
            int r8 = r8.length
            if (r4 >= r8) goto L4d9
            java.lang.String r8 = r0.cast(r1, r4)
            java.lang.annotation.Annotation[][] r10 = r1.parameterAnnotations
            r10 = r10[r4]
            java.lang.annotation.Annotation[] r11 = r1.annotations
            boolean r10 = java.util.Arrays.equals(r10, r11)
            if (r10 == 0) goto L4a9
            java.lang.Class<?>[] r10 = r1.parameterTypes
            r10 = r10[r4]
            java.lang.Class<?> r11 = r1.returnType
            if (r10 != r11) goto L4a9
            boolean r10 = r7 instanceof org.bytedeco.javacpp.annotation.ByPtrPtr
            if (r10 != 0) goto L4a9
            boolean r10 = r7 instanceof org.bytedeco.javacpp.annotation.ByPtrRef
            if (r10 != 0) goto L4a9
            java.io.PrintWriter r10 = r0.out
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "if (rptr == "
            r11.<init>(r12)
            r11.append(r8)
            java.lang.String r8 = "ptr"
            r11.append(r8)
            r11.append(r4)
            java.lang.String r8 = ") {"
            r11.append(r8)
            java.lang.String r8 = r11.toString()
            r10.println(r8)
            java.io.PrintWriter r8 = r0.out
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r2)
            java.lang.String r11 = "    rarg = arg"
            r10.append(r11)
            r10.append(r4)
            r11 = r20
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            r8.println(r10)
            java.io.PrintWriter r8 = r0.out
            java.lang.String r10 = r2.concat(r6)
            r8.print(r10)
            goto L4ab
        L4a9:
            r11 = r20
        L4ab:
            int r4 = r4 + 1
            r20 = r11
            goto L43c
        L4b0:
            int r4 = r1.modifiers
            boolean r4 = java.lang.reflect.Modifier.isStatic(r4)
            if (r4 != 0) goto L4d9
            java.lang.Class<?> r4 = r1.cls
            java.lang.Class<?> r7 = r1.returnType
            if (r4 != r7) goto L4d9
            java.io.PrintWriter r4 = r0.out
            java.lang.String r7 = "if (rptr == ptr) {"
            r4.println(r7)
            java.io.PrintWriter r4 = r0.out
            java.lang.String r7 = "    rarg = obj;"
            java.lang.String r7 = r2.concat(r7)
            r4.println(r7)
            java.io.PrintWriter r4 = r0.out
            java.lang.String r6 = r2.concat(r6)
            r4.print(r6)
        L4d9:
            java.io.PrintWriter r4 = r0.out
            r4.println(r9)
            java.io.PrintWriter r4 = r0.out
            java.lang.String r6 = "    rarg = JavaCPP_createPointer(env, "
            java.lang.StringBuilder r6 = A.e.e(r2, r6)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r7 = r0.jclasses
            java.lang.Class<?> r8 = r1.returnType
            int r7 = r7.index(r8)
            r6.append(r7)
            java.lang.Class<?>[] r1 = r1.parameterTypes
            int r7 = r1.length
            if (r7 <= 0) goto L501
            r16 = 0
            r1 = r1[r16]
            java.lang.Class<java.lang.Class> r7 = java.lang.Class.class
            if (r1 != r7) goto L501
            java.lang.String r1 = ", arg0);"
            goto L503
        L501:
            java.lang.String r1 = ");"
        L503:
            r6.append(r1)
            java.lang.String r1 = r6.toString()
            r4.println(r1)
            java.io.PrintWriter r1 = r0.out
            java.lang.String r4 = "    if (rarg != NULL) {"
            java.lang.String r4 = r2.concat(r4)
            r1.println(r4)
            if (r3 == 0) goto L526
            java.io.PrintWriter r1 = r0.out
            java.lang.String r3 = "        JavaCPP_initPointer(env, rarg, rptr, rcapacity, rowner, deallocator);"
            java.lang.String r3 = r2.concat(r3)
            r1.println(r3)
            goto L531
        L526:
            java.io.PrintWriter r1 = r0.out
            java.lang.String r3 = "        env->SetLongField(rarg, JavaCPP_addressFID, ptr_to_jlong(rptr));"
            java.lang.String r3 = r2.concat(r3)
            r1.println(r3)
        L531:
            java.io.PrintWriter r1 = r0.out
            java.lang.String r3 = "    }"
            java.lang.String r3 = r2.concat(r3)
            r1.println(r3)
            java.io.PrintWriter r0 = r0.out
            java.lang.String r1 = r2.concat(r5)
            r0.println(r1)
            return
        L546:
            java.lang.Class<?> r3 = r1.returnType
            if (r3 != r12) goto L584
            r6 = 1
            r0.passesStrings = r6
            java.io.PrintWriter r3 = r0.out
            java.lang.String r4 = r2.concat(r9)
            r3.println(r4)
            java.io.PrintWriter r3 = r0.out
            java.lang.String r4 = "    rarg = "
            java.lang.StringBuilder r4 = A.e.e(r2, r4)
            if (r8 == 0) goto L563
            java.lang.String r6 = "radapter"
            goto L564
        L563:
            r6 = 0
        L564:
            java.lang.annotation.Annotation[] r1 = r1.annotations
            boolean r1 = asUtf16(r1)
            java.lang.String r7 = "rptr"
            java.lang.String r1 = createString(r7, r6, r1)
            r4.append(r1)
            java.lang.String r1 = r4.toString()
            r3.println(r1)
            java.io.PrintWriter r0 = r0.out
            java.lang.String r1 = r2.concat(r5)
            r0.println(r1)
            return
        L584:
            boolean r3 = r3.isArray()
            if (r3 == 0) goto L644
            java.lang.Class<?> r3 = r1.returnType
            java.lang.Class r3 = r3.getComponentType()
            boolean r3 = r3.isPrimitive()
            if (r3 == 0) goto L644
            if (r8 != 0) goto L5a7
            boolean r3 = r7 instanceof org.bytedeco.javacpp.annotation.ByVal
            if (r3 != 0) goto L5a7
            java.io.PrintWriter r3 = r0.out
            java.lang.String r6 = "jlong rcapacity = rptr != NULL ? 1 : 0;"
            java.lang.String r6 = r2.concat(r6)
            r3.println(r6)
        L5a7:
            java.lang.Class<?> r1 = r1.returnType
            java.lang.Class r1 = r1.getComponentType()
            java.lang.String r1 = r1.getName()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r7 = 0
            char r6 = r1.charAt(r7)
            char r6 = java.lang.Character.toUpperCase(r6)
            r3.append(r6)
            r6 = 1
            java.lang.String r6 = r1.substring(r6)
            r3.append(r6)
            java.lang.String r3 = r3.toString()
            java.io.PrintWriter r6 = r0.out
            java.lang.String r7 = r2.concat(r9)
            r6.println(r7)
            java.io.PrintWriter r6 = r0.out
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r2)
            java.lang.String r9 = "    rarg = env->New"
            r7.append(r9)
            r7.append(r3)
            java.lang.String r9 = "Array(rcapacity < INT_MAX ? rcapacity : INT_MAX);"
            r7.append(r9)
            java.lang.String r7 = r7.toString()
            r6.println(r7)
            java.io.PrintWriter r6 = r0.out
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r2)
            r7.append(r4)
            r7.append(r3)
            java.lang.String r3 = "ArrayRegion(rarg, 0, rcapacity < INT_MAX ? rcapacity : INT_MAX, (j"
            r7.append(r3)
            r7.append(r1)
            java.lang.String r1 = "*)rptr);"
            r7.append(r1)
            java.lang.String r1 = r7.toString()
            r6.println(r1)
            java.io.PrintWriter r1 = r0.out
            java.lang.String r3 = r2.concat(r5)
            r1.println(r3)
            if (r8 == 0) goto L6dd
            java.io.PrintWriter r1 = r0.out
            java.lang.String r3 = "if (deallocator != 0 && rptr != NULL) {"
            java.lang.String r3 = r2.concat(r3)
            r1.println(r3)
            java.io.PrintWriter r1 = r0.out
            java.lang.String r3 = "    (*(void(*)(void*))jlong_to_ptr(deallocator))((void*)rptr);"
            java.lang.String r3 = r2.concat(r3)
            r1.println(r3)
            java.io.PrintWriter r0 = r0.out
            java.lang.String r1 = r2.concat(r5)
            r0.println(r1)
            return
        L644:
            java.lang.Class<?> r3 = r1.returnType
            r4 = r19
            boolean r3 = r4.isAssignableFrom(r3)
            if (r3 == 0) goto L6dd
            boolean r3 = r1.bufferGetter
            if (r3 == 0) goto L674
            java.io.PrintWriter r3 = r0.out
            java.lang.String r4 = "jlong rposition = position;"
            java.lang.String r4 = r2.concat(r4)
            r3.println(r4)
            java.io.PrintWriter r3 = r0.out
            java.lang.String r4 = "jlong rlimit = limit;"
            java.lang.String r4 = r2.concat(r4)
            r3.println(r4)
            java.io.PrintWriter r3 = r0.out
            java.lang.String r4 = "jlong rcapacity = capacity;"
            java.lang.String r4 = r2.concat(r4)
            r3.println(r4)
            goto L685
        L674:
            if (r8 != 0) goto L685
            boolean r3 = r7 instanceof org.bytedeco.javacpp.annotation.ByVal
            if (r3 != 0) goto L685
            java.io.PrintWriter r3 = r0.out
            java.lang.String r4 = "jlong rcapacity = rptr != NULL ? 1 : 0;"
            java.lang.String r4 = r2.concat(r4)
            r3.println(r4)
        L685:
            java.io.PrintWriter r3 = r0.out
            java.lang.String r4 = r2.concat(r9)
            r3.println(r4)
            java.io.PrintWriter r3 = r0.out
            java.lang.String r4 = "    jlong rcapacityptr = rcapacity * sizeof(rptr[0]);"
            java.lang.String r4 = r2.concat(r4)
            r3.println(r4)
            java.io.PrintWriter r3 = r0.out
            java.lang.String r4 = "    rarg = env->NewDirectByteBuffer((void*)rptr, rcapacityptr < INT_MAX ? rcapacityptr : INT_MAX);"
            java.lang.String r4 = r2.concat(r4)
            r3.println(r4)
            boolean r1 = r1.bufferGetter
            if (r1 == 0) goto L6d4
            java.io.PrintWriter r1 = r0.out
            java.lang.String r3 = "    jlong rpositionptr = rposition * sizeof(rptr[0]);"
            java.lang.String r3 = r2.concat(r3)
            r1.println(r3)
            java.io.PrintWriter r1 = r0.out
            java.lang.String r3 = "    jlong rlimitptr = rlimit * sizeof(rptr[0]);"
            java.lang.String r3 = r2.concat(r3)
            r1.println(r3)
            java.io.PrintWriter r1 = r0.out
            java.lang.String r3 = "    env->SetIntField(rarg, JavaCPP_bufferPositionFID, rpositionptr < INT_MAX ? rpositionptr : INT_MAX);"
            java.lang.String r3 = r2.concat(r3)
            r1.println(r3)
            java.io.PrintWriter r1 = r0.out
            java.lang.String r3 = "    env->SetIntField(rarg, JavaCPP_bufferLimitFID, rlimitptr < INT_MAX ? rlimitptr : INT_MAX);"
            java.lang.String r3 = r2.concat(r3)
            r1.println(r3)
        L6d4:
            java.io.PrintWriter r0 = r0.out
            java.lang.String r1 = r2.concat(r5)
            r0.println(r1)
        L6dd:
            return
    }

    public java.lang.String returnBefore(org.bytedeco.javacpp.tools.MethodInformation r28) {
            r27 = this;
            r0 = r27
            r1 = r28
            java.lang.Class<?> r2 = r1.returnType
            java.lang.Class r3 = java.lang.Void.TYPE
            java.lang.String r4 = " radapter("
            java.lang.String r5 = " rptr"
            java.lang.String r6 = ")"
            java.lang.String r7 = " = "
            java.lang.String r8 = "("
            r9 = 1
            r10 = 0
            java.lang.String r11 = ""
            if (r2 != r3) goto L7e
            boolean r2 = r1.allocator
            if (r2 != 0) goto L25
            boolean r2 = r1.arrayAllocator
            if (r2 == 0) goto L21
            goto L25
        L21:
            r19 = r11
            goto L451
        L25:
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r2 = r0.jclasses
            java.lang.Class<?> r3 = r1.cls
            r2.index(r3)
            java.lang.Class<?> r2 = r1.cls
            java.lang.String[] r2 = r0.cppTypeName(r2)
            java.lang.String r3 = valueTypeName(r2)
            java.lang.annotation.Annotation[] r11 = r1.annotations
            org.bytedeco.javacpp.tools.AdapterInformation r3 = r0.adapterInformation(r10, r3, r11)
            if (r3 != 0) goto L54
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r4 = r2[r10]
            r3.append(r4)
            r3.append(r5)
            r2 = r2[r9]
            java.lang.String r2 = J3.B.a(r3, r2, r7)
        L51:
            r11 = r2
            goto L453
        L54:
            r0.usesAdapters = r9
            java.lang.String r2 = r3.cast2
            java.lang.String r2 = r2.trim()
            int r5 = r2.length()
            if (r5 <= 0) goto L72
            boolean r5 = r2.startsWith(r8)
            if (r5 != 0) goto L72
            boolean r5 = r2.endsWith(r6)
            if (r5 != 0) goto L72
            java.lang.String r2 = F9.j.c(r8, r2, r6)
        L72:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r3 = r3.name
            java.lang.String r2 = F9.k.c(r5, r3, r4, r2)
            goto L51
        L7e:
            java.lang.annotation.Annotation[] r3 = r1.annotations
            java.lang.String r2 = r0.cast(r2, r3)
            boolean r3 = r1.returnRaw
            if (r3 == 0) goto L8d
            java.lang.String[] r3 = new java.lang.String[r9]
            r3[r10] = r11
            goto L95
        L8d:
            java.lang.Class<?> r3 = r1.returnType
            java.lang.annotation.Annotation[] r12 = r1.annotations
            java.lang.String[] r3 = r0.cppCastTypeName(r3, r12)
        L95:
            java.lang.annotation.Annotation[] r12 = r1.annotations
            java.lang.annotation.Annotation r12 = r0.by(r12)
            java.lang.Class<?> r13 = r1.cls
            java.lang.Class<org.bytedeco.javacpp.FunctionPointer> r14 = org.bytedeco.javacpp.FunctionPointer.class
            boolean r13 = r14.isAssignableFrom(r13)
            if (r13 == 0) goto Lb9
            java.lang.Class<?> r13 = r1.cls
            java.lang.Class<org.bytedeco.javacpp.annotation.Namespace> r15 = org.bytedeco.javacpp.annotation.Namespace.class
            boolean r13 = r13.isAnnotationPresent(r15)
            if (r13 != 0) goto Lb9
            boolean r13 = r1.valueGetter
            if (r13 == 0) goto Lb9
            java.lang.Class<?> r3 = r1.cls
            java.lang.String[] r3 = r0.cppTypeName(r3)
        Lb9:
            boolean r13 = r1.valueSetter
            if (r13 != 0) goto Lc5
            boolean r13 = r1.memberSetter
            if (r13 != 0) goto Lc5
            boolean r13 = r1.noReturnGetter
            if (r13 == 0) goto Lc9
        Lc5:
            r19 = r11
            goto L44a
        Lc9:
            java.lang.Class<?> r13 = r1.returnType
            boolean r13 = r13.isPrimitive()
            java.lang.String r15 = "*"
            r16 = r10
            java.lang.String r10 = "&"
            r17 = r9
            java.lang.String r9 = "*)"
            r18 = r3
            java.lang.String r3 = " rval"
            r19 = r11
            java.lang.String r11 = "    "
            if (r13 == 0) goto L135
            java.io.PrintWriter r4 = r0.out
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r11)
            java.lang.Class<?> r6 = r1.returnType
            java.lang.String r6 = jniTypeName(r6)
            r5.append(r6)
            java.lang.String r6 = " rarg = 0;"
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            r4.println(r5)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r5 = r18[r16]
            r4.append(r5)
            r4.append(r3)
            r3 = r18[r17]
            java.lang.String r11 = F9.k.c(r4, r3, r7, r2)
            boolean r3 = r12 instanceof org.bytedeco.javacpp.annotation.ByPtr
            if (r3 != 0) goto L12f
            boolean r3 = r12 instanceof org.bytedeco.javacpp.annotation.ByPtrRef
            if (r3 == 0) goto L11b
            goto L12f
        L11b:
            boolean r3 = r12 instanceof org.bytedeco.javacpp.annotation.ByVal
            if (r3 != 0) goto L123
            boolean r3 = r12 instanceof org.bytedeco.javacpp.annotation.ByRef
            if (r3 == 0) goto L453
        L123:
            boolean r2 = r2.endsWith(r9)
            if (r2 == 0) goto L453
            java.lang.String r11 = A.c.d(r11, r10)
            goto L453
        L12f:
            java.lang.String r11 = A.c.d(r11, r15)
            goto L453
        L135:
            java.lang.Class<java.lang.Enum> r13 = java.lang.Enum.class
            r20 = r4
            java.lang.Class<?> r4 = r1.returnType
            boolean r4 = r13.isAssignableFrom(r4)
            if (r4 == 0) goto L17c
            r4 = r17
            r0.accessesEnums = r4
            java.io.PrintWriter r4 = r0.out
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "    jobject rarg = JavaCPP_createPointer(env, "
            r5.<init>(r6)
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r6 = r0.jclasses
            java.lang.Class<?> r8 = r1.returnType
            int r6 = r6.index(r8)
            r5.append(r6)
            java.lang.String r6 = ");"
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            r4.println(r5)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r5 = r18[r16]
            r4.append(r5)
            r4.append(r3)
            r17 = 1
            r3 = r18[r17]
            java.lang.String r11 = F9.k.c(r4, r3, r7, r2)
            goto L453
        L17c:
            java.lang.String r3 = valueTypeName(r18)
            java.lang.annotation.Annotation[] r4 = r1.annotations
            r13 = r16
            org.bytedeco.javacpp.tools.AdapterInformation r4 = r0.adapterInformation(r13, r3, r4)
            java.lang.String r13 = "rptr = "
            java.lang.String r13 = A.b.e(r13, r2)
            r21 = r18[r16]
            int r21 = r21.length()
            r22 = r4
            java.lang.String r4 = " rarg = NULL;"
            r23 = r5
            java.lang.String r5 = " rptr;"
            if (r21 == 0) goto L3f1
            r21 = r4
            boolean r4 = r1.returnRaw
            if (r4 == 0) goto L1a9
            r10 = r21
        L1a6:
            r4 = 1
            goto L3f4
        L1a9:
            java.lang.Class<org.bytedeco.javacpp.Pointer> r4 = org.bytedeco.javacpp.Pointer.class
            r24 = r2
            java.lang.Class<?> r2 = r1.returnType
            boolean r2 = r4.isAssignableFrom(r2)
            java.lang.String r4 = "rptr = NULL; "
            r25 = r2
            java.lang.String r2 = "const "
            if (r25 != 0) goto L274
            r25 = r7
            java.lang.Class<java.nio.Buffer> r7 = java.nio.Buffer.class
            r26 = r10
            java.lang.Class<?> r10 = r1.returnType
            boolean r7 = r7.isAssignableFrom(r10)
            if (r7 != 0) goto L278
            java.lang.Class<?> r7 = r1.returnType
            boolean r7 = r7.isArray()
            if (r7 == 0) goto L1df
            java.lang.Class<?> r7 = r1.returnType
            java.lang.Class r7 = r7.getComponentType()
            boolean r7 = r7.isPrimitive()
            if (r7 == 0) goto L1df
            goto L278
        L1df:
            java.lang.Class<?> r7 = r1.returnType
            java.lang.Class<java.lang.String> r10 = java.lang.String.class
            if (r7 != r10) goto L24a
            boolean r7 = r12 instanceof org.bytedeco.javacpp.annotation.ByPtrPtr
            r16 = 0
            if (r7 == 0) goto L1ed
            r18[r16] = r3
        L1ed:
            r10 = r18[r16]
            boolean r10 = r10.startsWith(r2)
            if (r10 != 0) goto L205
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>(r2)
            r2 = r18[r16]
            r10.append(r2)
            java.lang.String r2 = r10.toString()
            r18[r16] = r2
        L205:
            java.io.PrintWriter r2 = r0.out
            java.lang.String r10 = "    jstring rarg = NULL;"
            r2.println(r10)
            java.io.PrintWriter r2 = r0.out
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>(r11)
            r11 = r18[r16]
            J3.J.d(r10, r11, r5, r2)
            boolean r2 = r12 instanceof org.bytedeco.javacpp.annotation.ByRef
            if (r2 == 0) goto L227
            java.lang.String r2 = "std::basic_string<"
            java.lang.String r4 = "> rstr("
            java.lang.String r2 = F9.j.c(r2, r3, r4)
        L224:
            r11 = r2
            goto L419
        L227:
            if (r7 == 0) goto L23f
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r4)
            r3 = r18[r16]
            r2.append(r3)
            java.lang.String r3 = "* rptrptr = ("
            r2.append(r3)
            r3 = r18[r16]
            java.lang.String r2 = J3.B.a(r2, r3, r9)
            goto L224
        L23f:
            java.lang.StringBuilder r2 = A.e.e(r13, r8)
            r3 = r18[r16]
            java.lang.String r2 = J3.B.a(r2, r3, r6)
            goto L224
        L24a:
            org.bytedeco.javacpp.tools.Logger r2 = r0.logger
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Method \""
            r3.<init>(r4)
            java.lang.reflect.Method r4 = r1.method
            r3.append(r4)
            java.lang.String r4 = "\" has unsupported return type \""
            r3.append(r4)
            java.lang.Class<?> r4 = r1.returnType
            java.lang.String r4 = r4.getCanonicalName()
            r3.append(r4)
            java.lang.String r4 = "\". Compilation will most likely fail."
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            r2.warn(r3)
            goto L3ef
        L274:
            r25 = r7
            r26 = r10
        L278:
            java.lang.Class<?> r5 = r1.returnType
            boolean r5 = r14.isAssignableFrom(r5)
            if (r5 == 0) goto L2cf
            org.bytedeco.javacpp.tools.IndexedSet<java.lang.Class> r3 = r0.functions
            java.lang.Class<?> r5 = r1.returnType
            r3.index(r5)
            java.lang.reflect.Method r3 = r1.method
            java.lang.Class<org.bytedeco.javacpp.annotation.Virtual> r5 = org.bytedeco.javacpp.annotation.Virtual.class
            boolean r3 = r3.isAnnotationPresent(r5)
            if (r3 == 0) goto L2ab
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r5 = "if (rptr != NULL) rptr->ptr = ("
            r3.<init>(r5)
            r16 = 0
            r5 = r18[r16]
            r3.append(r5)
            r17 = 1
            r5 = r18[r17]
            java.lang.String r7 = ")&"
            java.lang.String r3 = J3.B.a(r3, r5, r7)
        L2a9:
            r13 = r3
            goto L2ae
        L2ab:
            java.lang.String r3 = "if (rptr != NULL) rptr->ptr = "
            goto L2a9
        L2ae:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.Class<?> r5 = r1.returnType
            java.lang.String r5 = functionClassName(r5)
            r3.append(r5)
            r3.append(r15)
            java.lang.String r3 = r3.toString()
            r16 = 0
            r18[r16] = r3
            r17 = 1
            r18[r17] = r19
            java.lang.String r3 = valueTypeName(r18)
        L2cf:
            boolean r5 = r12 instanceof org.bytedeco.javacpp.annotation.ByVal
            java.lang.String r7 = "* rptrptr"
            if (r5 != 0) goto L2e2
            boolean r5 = r12 instanceof org.bytedeco.javacpp.annotation.ByRef
            if (r5 == 0) goto L2e5
            r9 = r12
            org.bytedeco.javacpp.annotation.ByRef r9 = (org.bytedeco.javacpp.annotation.ByRef) r9
            boolean r9 = r9.value()
            if (r9 == 0) goto L2e5
        L2e2:
            r9 = r25
            goto L31f
        L2e5:
            if (r5 == 0) goto L2f0
            r5 = r26
            java.lang.String r13 = A.c.d(r13, r5)
        L2ed:
            r9 = r25
            goto L340
        L2f0:
            boolean r5 = r12 instanceof org.bytedeco.javacpp.annotation.ByPtrPtr
            if (r5 == 0) goto L2ed
            int r5 = r24.length()
            if (r5 <= 0) goto L305
            r13 = 0
            r5 = r18[r13]
            r9 = 1
            java.lang.String r5 = J3.F.c(r9, r13, r5)
            r18[r13] = r5
            goto L307
        L305:
            r9 = 1
            r13 = 0
        L307:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r4)
            r4 = r18[r13]
            r5.append(r4)
            r5.append(r7)
            r4 = r18[r9]
            r10 = r24
            r9 = r25
            java.lang.String r13 = F9.k.c(r5, r4, r9, r10)
            goto L340
        L31f:
            java.lang.StringBuilder r4 = G3.f.c(r13)
            java.lang.Class<?> r5 = r1.returnType
            java.lang.reflect.Method r10 = r1.method
            boolean r5 = noException(r5, r10)
            if (r5 == 0) goto L330
            java.lang.String r5 = "new (std::nothrow) "
            goto L332
        L330:
            java.lang.String r5 = "new "
        L332:
            r4.append(r5)
            r4.append(r3)
            r17 = 1
            r5 = r18[r17]
            java.lang.String r13 = J3.B.a(r4, r5, r8)
        L340:
            if (r22 == 0) goto L370
            java.lang.Class<?> r4 = r1.returnType
            boolean r4 = r4.isArray()
            if (r4 == 0) goto L370
            java.lang.Class<?> r4 = r1.returnType
            java.lang.Class r4 = r4.getComponentType()
            boolean r4 = r4.isPrimitive()
            if (r4 == 0) goto L370
            r16 = 0
            r4 = r18[r16]
            boolean r4 = r4.startsWith(r2)
            if (r4 != 0) goto L370
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r2)
            r2 = r18[r16]
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            r18[r16] = r2
        L370:
            boolean r2 = r1.bufferGetter
            java.lang.String r4 = ";"
            if (r2 == 0) goto L385
            java.io.PrintWriter r2 = r0.out
            java.lang.String r5 = "    jobject rarg = NULL;"
            r2.println(r5)
            java.io.PrintWriter r2 = r0.out
            java.lang.String r5 = "    char* rptr;"
            r2.println(r5)
            goto L3bb
        L385:
            java.io.PrintWriter r2 = r0.out
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r11)
            java.lang.Class<?> r10 = r1.returnType
            java.lang.String r10 = jniTypeName(r10)
            r5.append(r10)
            r10 = r21
            r5.append(r10)
            java.lang.String r5 = r5.toString()
            r2.println(r5)
            java.io.PrintWriter r2 = r0.out
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r11)
            r16 = 0
            r10 = r18[r16]
            r5.append(r10)
            r10 = r23
            r5.append(r10)
            r17 = 1
            r10 = r18[r17]
            J3.J.d(r5, r10, r4, r2)
        L3bb:
            java.lang.Class<?> r2 = r1.returnType
            boolean r2 = r14.isAssignableFrom(r2)
            if (r2 == 0) goto L3ee
            java.io.PrintWriter r2 = r0.out
            java.lang.String r5 = "    rptr = new (std::nothrow) "
            J3.H.a(r5, r3, r4, r2)
            boolean r2 = r12 instanceof org.bytedeco.javacpp.annotation.ByPtrPtr
            if (r2 == 0) goto L3ee
            java.lang.Class<?> r2 = r1.returnType
            java.lang.annotation.Annotation[] r3 = r1.annotations
            java.lang.String[] r2 = r0.cppTypeName(r2, r3)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r16 = 0
            r4 = r2[r16]
            r3.append(r4)
            r3.append(r7)
            r4 = 1
            r2 = r2[r4]
            java.lang.String r2 = J3.B.a(r3, r2, r9)
            goto L224
        L3ee:
            r4 = 1
        L3ef:
            r11 = r13
            goto L419
        L3f1:
            r10 = r4
            goto L1a6
        L3f4:
            r1.returnRaw = r4
            java.lang.Class<?> r2 = r1.returnType
            java.lang.String r2 = jniTypeName(r2)
            r16 = 0
            r18[r16] = r2
            java.io.PrintWriter r2 = r0.out
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r11)
            r4 = r18[r16]
            J3.J.d(r3, r4, r10, r2)
            java.io.PrintWriter r2 = r0.out
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r11)
            r4 = r18[r16]
            J3.J.d(r3, r4, r5, r2)
            goto L3ef
        L419:
            if (r22 == 0) goto L453
            r4 = 1
            r0.usesAdapters = r4
            r2 = r22
            java.lang.String r3 = r2.cast2
            java.lang.String r3 = r3.trim()
            int r4 = r3.length()
            if (r4 <= 0) goto L43c
            boolean r4 = r3.startsWith(r8)
            if (r4 != 0) goto L43c
            boolean r4 = r3.endsWith(r6)
            if (r4 != 0) goto L43c
            java.lang.String r3 = F9.j.c(r8, r3, r6)
        L43c:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r2 = r2.name
            r5 = r20
            java.lang.String r11 = F9.k.c(r4, r2, r5, r3)
            goto L453
        L44a:
            java.io.PrintWriter r2 = r0.out
            java.lang.String r3 = "    jobject rarg = obj;"
            r2.println(r3)
        L451:
            r11 = r19
        L453:
            java.lang.Class<?> r1 = r1.throwsException
            if (r1 == 0) goto L465
            java.io.PrintWriter r1 = r0.out
            java.lang.String r2 = "    jthrowable exc = NULL;"
            r1.println(r2)
            java.io.PrintWriter r0 = r0.out
            java.lang.String r1 = "    try {"
            r0.println(r1)
        L465:
            return r11
    }
}
