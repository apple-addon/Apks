package org.bytedeco.javacpp.tools;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class InfoMap extends java.util.HashMap<java.lang.String, java.util.List<org.bytedeco.javacpp.tools.Info>> {
    static final org.bytedeco.javacpp.tools.InfoMap defaults = null;
    org.bytedeco.javacpp.tools.InfoMap parent;

    static {
            org.bytedeco.javacpp.tools.InfoMap r0 = new org.bytedeco.javacpp.tools.InfoMap
            r1 = 0
            r0.<init>(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "basic/containers"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r21 = "std::function"
            java.lang.String r22 = "std::basic_string"
            java.lang.String r3 = "std::array"
            java.lang.String r4 = "std::bitset"
            java.lang.String r5 = "std::deque"
            java.lang.String r6 = "std::list"
            java.lang.String r7 = "std::map"
            java.lang.String r8 = "std::queue"
            java.lang.String r9 = "std::set"
            java.lang.String r10 = "std::stack"
            java.lang.String r11 = "std::vector"
            java.lang.String r12 = "std::valarray"
            java.lang.String r13 = "std::pair"
            java.lang.String r14 = "std::tuple"
            java.lang.String r15 = "std::forward_list"
            java.lang.String r16 = "std::priority_queue"
            java.lang.String r17 = "std::unordered_map"
            java.lang.String r18 = "std::unordered_set"
            java.lang.String r19 = "std::optional"
            java.lang.String r20 = "std::variant"
            java.lang.String[] r2 = new java.lang.String[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22}
            org.bytedeco.javacpp.tools.Info r1 = r1.cppTypes(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "basic/types"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r19 = "complex"
            java.lang.String r20 = "imaginary"
            java.lang.String r3 = "signed"
            java.lang.String r4 = "unsigned"
            java.lang.String r5 = "char"
            java.lang.String r6 = "short"
            java.lang.String r7 = "int"
            java.lang.String r8 = "long"
            java.lang.String r9 = "bool"
            java.lang.String r10 = "float"
            java.lang.String r11 = "double"
            java.lang.String r12 = "__int8"
            java.lang.String r13 = "__int16"
            java.lang.String r14 = "__int32"
            java.lang.String r15 = "__int64"
            java.lang.String r16 = "_Bool"
            java.lang.String r17 = "_Complex"
            java.lang.String r18 = "_Imaginary"
            java.lang.String[] r2 = new java.lang.String[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20}
            org.bytedeco.javacpp.tools.Info r1 = r1.cppTypes(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "noexcept"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "@NoException(true)"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.annotations(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "__COUNTER__"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "#define __COUNTER__ 0"
            org.bytedeco.javacpp.tools.Info r1 = r1.cppText(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "__declspec"
            java.lang.String r3 = "static_assert"
            java.lang.String r4 = " __attribute__"
            java.lang.String[] r2 = new java.lang.String[]{r4, r2, r3}
            r1.<init>(r2)
            r2 = 0
            java.lang.String[] r2 = new java.lang.String[r2]
            org.bytedeco.javacpp.tools.Info r1 = r1.annotations(r2)
            org.bytedeco.javacpp.tools.Info r1 = r1.skip()
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "void"
            java.lang.String[] r3 = new java.lang.String[]{r2}
            r1.<init>(r3)
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.valueTypes(r2)
            java.lang.String r2 = "Pointer"
            java.lang.String[] r3 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.pointerTypes(r3)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r3 = "std::nullptr_t"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            r1.<init>(r3)
            java.lang.String[] r3 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.valueTypes(r3)
            java.lang.String r3 = "PointerPointer"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            org.bytedeco.javacpp.tools.Info r1 = r1.pointerTypes(r3)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r14 = "std::ostringstream"
            java.lang.String r15 = "std::stringstream"
            java.lang.String r3 = "FILE"
            java.lang.String r4 = "time_t"
            java.lang.String r5 = "va_list"
            java.lang.String r6 = "std::exception"
            java.lang.String r7 = "std::istream"
            java.lang.String r8 = "std::ostream"
            java.lang.String r9 = "std::iostream"
            java.lang.String r10 = "std::ifstream"
            java.lang.String r11 = "std::ofstream"
            java.lang.String r12 = "std::fstream"
            java.lang.String r13 = "std::istringstream"
            java.lang.String[] r3 = new java.lang.String[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15}
            r1.<init>(r3)
            org.bytedeco.javacpp.tools.Info r1 = r1.cast()
            java.lang.String[] r3 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.pointerTypes(r3)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r3 = "jbyte"
            java.lang.String r4 = "signed char"
            java.lang.String r5 = "std::int8_t"
            java.lang.String r6 = "int8_t"
            java.lang.String r7 = "__int8"
            java.lang.String[] r3 = new java.lang.String[]{r5, r6, r7, r3, r4}
            r1.<init>(r3)
            java.lang.String r3 = "byte"
            java.lang.String[] r4 = new java.lang.String[]{r3}
            org.bytedeco.javacpp.tools.Info r1 = r1.valueTypes(r4)
            java.lang.String r4 = "BytePointer"
            java.lang.String r5 = "ByteBuffer"
            java.lang.String r6 = "byte[]"
            java.lang.String[] r7 = new java.lang.String[]{r4, r5, r6}
            org.bytedeco.javacpp.tools.Info r1 = r1.pointerTypes(r7)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r7 = "unsigned char"
            java.lang.String r8 = "std::uint8_t"
            java.lang.String r9 = "uint8_t"
            java.lang.String r10 = "unsigned __int8"
            java.lang.String r11 = "char"
            java.lang.String[] r7 = new java.lang.String[]{r8, r9, r10, r11, r7}
            r1.<init>(r7)
            org.bytedeco.javacpp.tools.Info r1 = r1.cast()
            java.lang.String[] r7 = new java.lang.String[]{r3}
            org.bytedeco.javacpp.tools.Info r1 = r1.valueTypes(r7)
            java.lang.String[] r5 = new java.lang.String[]{r4, r5, r6}
            org.bytedeco.javacpp.tools.Info r1 = r1.pointerTypes(r5)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r18 = "short int"
            java.lang.String r19 = "signed short int"
            java.lang.String r12 = "std::int16_t"
            java.lang.String r13 = "int16_t"
            java.lang.String r14 = "__int16"
            java.lang.String r15 = "jshort"
            java.lang.String r16 = "short"
            java.lang.String r17 = "signed short"
            java.lang.String[] r5 = new java.lang.String[]{r12, r13, r14, r15, r16, r17, r18, r19}
            r1.<init>(r5)
            java.lang.String r5 = "short"
            java.lang.String[] r6 = new java.lang.String[]{r5}
            org.bytedeco.javacpp.tools.Info r1 = r1.valueTypes(r6)
            java.lang.String r6 = "ShortPointer"
            java.lang.String r7 = "ShortBuffer"
            java.lang.String r8 = "short[]"
            java.lang.String[] r9 = new java.lang.String[]{r6, r7, r8}
            org.bytedeco.javacpp.tools.Info r1 = r1.pointerTypes(r9)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r9 = "unsigned short"
            java.lang.String r10 = "unsigned short int"
            java.lang.String r12 = "std::uint16_t"
            java.lang.String r13 = "uint16_t"
            java.lang.String r14 = "unsigned __int16"
            java.lang.String[] r9 = new java.lang.String[]{r12, r13, r14, r9, r10}
            r1.<init>(r9)
            org.bytedeco.javacpp.tools.Info r1 = r1.cast()
            java.lang.String[] r5 = new java.lang.String[]{r5}
            org.bytedeco.javacpp.tools.Info r1 = r1.valueTypes(r5)
            java.lang.String[] r5 = new java.lang.String[]{r6, r7, r8}
            org.bytedeco.javacpp.tools.Info r1 = r1.pointerTypes(r5)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r17 = "signed int"
            java.lang.String r18 = "signed"
            java.lang.String r12 = "std::int32_t"
            java.lang.String r13 = "int32_t"
            java.lang.String r14 = "__int32"
            java.lang.String r15 = "jint"
            java.lang.String r16 = "int"
            java.lang.String[] r5 = new java.lang.String[]{r12, r13, r14, r15, r16, r17, r18}
            r1.<init>(r5)
            java.lang.String r5 = "int"
            java.lang.String[] r6 = new java.lang.String[]{r5}
            org.bytedeco.javacpp.tools.Info r1 = r1.valueTypes(r6)
            java.lang.String r6 = "IntPointer"
            java.lang.String r7 = "IntBuffer"
            java.lang.String r8 = "int[]"
            java.lang.String[] r9 = new java.lang.String[]{r6, r7, r8}
            org.bytedeco.javacpp.tools.Info r1 = r1.pointerTypes(r9)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r9 = "unsigned int"
            java.lang.String r10 = "unsigned"
            java.lang.String r12 = "std::uint32_t"
            java.lang.String r13 = "uint32_t"
            java.lang.String r14 = "unsigned __int32"
            java.lang.String[] r9 = new java.lang.String[]{r12, r13, r14, r9, r10}
            r1.<init>(r9)
            org.bytedeco.javacpp.tools.Info r1 = r1.cast()
            java.lang.String[] r9 = new java.lang.String[]{r5}
            org.bytedeco.javacpp.tools.Info r1 = r1.valueTypes(r9)
            java.lang.String[] r7 = new java.lang.String[]{r6, r7, r8}
            org.bytedeco.javacpp.tools.Info r1 = r1.pointerTypes(r7)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r7 = "long long int"
            java.lang.String r9 = "signed long long int"
            java.lang.String r10 = "jlong"
            java.lang.String r12 = "long long"
            java.lang.String r13 = "signed long long"
            java.lang.String[] r7 = new java.lang.String[]{r10, r12, r13, r7, r9}
            r1.<init>(r7)
            java.lang.String r7 = "long"
            java.lang.String[] r9 = new java.lang.String[]{r7}
            org.bytedeco.javacpp.tools.Info r1 = r1.valueTypes(r9)
            java.lang.String r9 = "LongPointer"
            java.lang.String r10 = "LongBuffer"
            java.lang.String r12 = "long[]"
            java.lang.String[] r13 = new java.lang.String[]{r9, r10, r12}
            org.bytedeco.javacpp.tools.Info r1 = r1.pointerTypes(r13)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r19 = "unsigned long long"
            java.lang.String r20 = "unsigned long long int"
            java.lang.String r13 = "std::int64_t"
            java.lang.String r14 = "int64_t"
            java.lang.String r15 = "__int64"
            java.lang.String r16 = "std::uint64_t"
            java.lang.String r17 = "uint64_t"
            java.lang.String r18 = "unsigned __int64"
            java.lang.String[] r13 = new java.lang.String[]{r13, r14, r15, r16, r17, r18, r19, r20}
            r1.<init>(r13)
            org.bytedeco.javacpp.tools.Info r1 = r1.cast()
            java.lang.String[] r13 = new java.lang.String[]{r7}
            org.bytedeco.javacpp.tools.Info r1 = r1.valueTypes(r13)
            java.lang.String[] r9 = new java.lang.String[]{r9, r10, r12}
            org.bytedeco.javacpp.tools.Info r1 = r1.pointerTypes(r9)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r9 = "long int"
            java.lang.String r10 = "signed long int"
            java.lang.String r12 = "signed long"
            java.lang.String[] r9 = new java.lang.String[]{r7, r12, r9, r10}
            r1.<init>(r9)
            java.lang.String[] r9 = new java.lang.String[]{r7}
            org.bytedeco.javacpp.tools.Info r1 = r1.valueTypes(r9)
            java.lang.String r9 = "CLongPointer"
            java.lang.String[] r9 = new java.lang.String[]{r9}
            org.bytedeco.javacpp.tools.Info r1 = r1.pointerTypes(r9)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r9 = "unsigned long"
            java.lang.String r10 = "unsigned long int"
            java.lang.String[] r9 = new java.lang.String[]{r9, r10}
            r1.<init>(r9)
            org.bytedeco.javacpp.tools.Info r1 = r1.cast()
            java.lang.String[] r9 = new java.lang.String[]{r7}
            org.bytedeco.javacpp.tools.Info r1 = r1.valueTypes(r9)
            java.lang.String r9 = "CLongPointer"
            java.lang.String[] r9 = new java.lang.String[]{r9}
            org.bytedeco.javacpp.tools.Info r1 = r1.pointerTypes(r9)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r22 = "uintptr_t"
            java.lang.String r23 = "off_t"
            java.lang.String r12 = "std::size_t"
            java.lang.String r13 = "std::ssize_t"
            java.lang.String r14 = "std::ptrdiff_t"
            java.lang.String r15 = "std::intptr_t"
            java.lang.String r16 = "std::uintptr_t"
            java.lang.String r17 = "std::off_t"
            java.lang.String r18 = "size_t"
            java.lang.String r19 = "ssize_t"
            java.lang.String r20 = "ptrdiff_t"
            java.lang.String r21 = "intptr_t"
            java.lang.String[] r9 = new java.lang.String[]{r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23}
            r1.<init>(r9)
            org.bytedeco.javacpp.tools.Info r1 = r1.cast()
            java.lang.String[] r7 = new java.lang.String[]{r7}
            org.bytedeco.javacpp.tools.Info r1 = r1.valueTypes(r7)
            java.lang.String r7 = "SizeTPointer"
            java.lang.String[] r7 = new java.lang.String[]{r7}
            org.bytedeco.javacpp.tools.Info r1 = r1.pointerTypes(r7)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r7 = "float"
            java.lang.String r9 = "jfloat"
            java.lang.String[] r7 = new java.lang.String[]{r7, r9}
            r1.<init>(r7)
            java.lang.String r7 = "float"
            java.lang.String[] r7 = new java.lang.String[]{r7}
            org.bytedeco.javacpp.tools.Info r1 = r1.valueTypes(r7)
            java.lang.String r7 = "FloatBuffer"
            java.lang.String r9 = "float[]"
            java.lang.String r10 = "FloatPointer"
            java.lang.String[] r7 = new java.lang.String[]{r10, r7, r9}
            org.bytedeco.javacpp.tools.Info r1 = r1.pointerTypes(r7)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r7 = "jdouble"
            java.lang.String r9 = "double"
            java.lang.String[] r7 = new java.lang.String[]{r9, r7}
            r1.<init>(r7)
            java.lang.String[] r7 = new java.lang.String[]{r9}
            org.bytedeco.javacpp.tools.Info r1 = r1.valueTypes(r7)
            java.lang.String r7 = "DoubleBuffer"
            java.lang.String r10 = "double[]"
            java.lang.String r12 = "DoublePointer"
            java.lang.String[] r7 = new java.lang.String[]{r12, r7, r10}
            org.bytedeco.javacpp.tools.Info r1 = r1.pointerTypes(r7)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r7 = "long double"
            java.lang.String[] r7 = new java.lang.String[]{r7}
            r1.<init>(r7)
            org.bytedeco.javacpp.tools.Info r1 = r1.cast()
            java.lang.String[] r7 = new java.lang.String[]{r9}
            org.bytedeco.javacpp.tools.Info r1 = r1.valueTypes(r7)
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.pointerTypes(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "float complex"
            java.lang.String r7 = "float imaginary"
            java.lang.String r9 = "std::complex<float>"
            java.lang.String r10 = "float _Complex"
            java.lang.String r12 = "float _Imaginary"
            java.lang.String[] r2 = new java.lang.String[]{r9, r10, r12, r2, r7}
            r1.<init>(r2)
            org.bytedeco.javacpp.tools.Info r1 = r1.cast()
            java.lang.String r2 = "FloatBuffer"
            java.lang.String r7 = "float[]"
            java.lang.String r9 = "FloatPointer"
            java.lang.String[] r2 = new java.lang.String[]{r9, r2, r7}
            org.bytedeco.javacpp.tools.Info r1 = r1.pointerTypes(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "double complex"
            java.lang.String r7 = "double imaginary"
            java.lang.String r9 = "std::complex<double>"
            java.lang.String r10 = "double _Complex"
            java.lang.String r12 = "double _Imaginary"
            java.lang.String[] r2 = new java.lang.String[]{r9, r10, r12, r2, r7}
            r1.<init>(r2)
            org.bytedeco.javacpp.tools.Info r1 = r1.cast()
            java.lang.String r2 = "DoubleBuffer"
            java.lang.String r7 = "double[]"
            java.lang.String r9 = "DoublePointer"
            java.lang.String[] r2 = new java.lang.String[]{r9, r2, r7}
            org.bytedeco.javacpp.tools.Info r1 = r1.pointerTypes(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "jboolean"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "boolean"
            java.lang.String[] r7 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.valueTypes(r7)
            java.lang.String r7 = "BooleanPointer"
            java.lang.String r9 = "boolean[]"
            java.lang.String[] r7 = new java.lang.String[]{r7, r9}
            org.bytedeco.javacpp.tools.Info r1 = r1.pointerTypes(r7)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r7 = "_Bool"
            java.lang.String r9 = "bool"
            java.lang.String[] r7 = new java.lang.String[]{r7, r9}
            r1.<init>(r7)
            org.bytedeco.javacpp.tools.Info r1 = r1.cast()
            java.lang.String[] r7 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.valueTypes(r7)
            java.lang.String r7 = "BoolPointer"
            java.lang.String r9 = "boolean[]"
            java.lang.String[] r7 = new java.lang.String[]{r7, r9}
            org.bytedeco.javacpp.tools.Info r1 = r1.pointerTypes(r7)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r7 = "jchar"
            java.lang.String[] r7 = new java.lang.String[]{r7}
            r1.<init>(r7)
            java.lang.String[] r7 = new java.lang.String[]{r11}
            org.bytedeco.javacpp.tools.Info r1 = r1.valueTypes(r7)
            java.lang.String r7 = "char[]"
            java.lang.String r9 = "CharPointer"
            java.lang.String[] r7 = new java.lang.String[]{r9, r7}
            org.bytedeco.javacpp.tools.Info r1 = r1.pointerTypes(r7)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r7 = "std::char16_t"
            java.lang.String r10 = "char16_t"
            java.lang.String[] r7 = new java.lang.String[]{r7, r10}
            r1.<init>(r7)
            org.bytedeco.javacpp.tools.Info r1 = r1.cast()
            java.lang.String[] r7 = new java.lang.String[]{r11}
            org.bytedeco.javacpp.tools.Info r1 = r1.valueTypes(r7)
            java.lang.String r7 = "char[]"
            java.lang.String[] r7 = new java.lang.String[]{r9, r7}
            org.bytedeco.javacpp.tools.Info r1 = r1.pointerTypes(r7)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r7 = "std::char32_t"
            java.lang.String r10 = "char32_t"
            java.lang.String[] r7 = new java.lang.String[]{r7, r10}
            r1.<init>(r7)
            org.bytedeco.javacpp.tools.Info r1 = r1.cast()
            java.lang.String[] r7 = new java.lang.String[]{r5}
            org.bytedeco.javacpp.tools.Info r1 = r1.valueTypes(r7)
            java.lang.String[] r7 = new java.lang.String[]{r6, r8}
            org.bytedeco.javacpp.tools.Info r1 = r1.pointerTypes(r7)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r7 = "wchar_t"
            java.lang.String r8 = "WCHAR"
            java.lang.String r10 = "std::wchar_t"
            java.lang.String[] r7 = new java.lang.String[]{r10, r7, r8}
            r1.<init>(r7)
            org.bytedeco.javacpp.tools.Info r1 = r1.cast()
            java.lang.String[] r5 = new java.lang.String[]{r11, r5}
            org.bytedeco.javacpp.tools.Info r1 = r1.valueTypes(r5)
            java.lang.String[] r5 = new java.lang.String[]{r9, r6}
            org.bytedeco.javacpp.tools.Info r1 = r1.pointerTypes(r5)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r5 = "const char"
            java.lang.String[] r5 = new java.lang.String[]{r5}
            r1.<init>(r5)
            java.lang.String r5 = "@Cast(\"const char\") byte"
            java.lang.String[] r5 = new java.lang.String[]{r5}
            org.bytedeco.javacpp.tools.Info r1 = r1.valueTypes(r5)
            java.lang.String r5 = "@Cast(\"const char*\") BytePointer"
            java.lang.String r7 = "String"
            java.lang.String[] r5 = new java.lang.String[]{r5, r7}
            org.bytedeco.javacpp.tools.Info r1 = r1.pointerTypes(r5)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r5 = "boost::optional"
            java.lang.String r7 = "std::optional"
            java.lang.String[] r5 = new java.lang.String[]{r5, r7}
            r1.<init>(r5)
            java.lang.String r5 = "@Optional"
            java.lang.String[] r5 = new java.lang.String[]{r5}
            org.bytedeco.javacpp.tools.Info r1 = r1.annotations(r5)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r5 = "boost::shared_ptr"
            java.lang.String r7 = "std::shared_ptr"
            java.lang.String[] r5 = new java.lang.String[]{r5, r7}
            r1.<init>(r5)
            java.lang.String r5 = "@SharedPtr"
            java.lang.String[] r5 = new java.lang.String[]{r5}
            org.bytedeco.javacpp.tools.Info r1 = r1.annotations(r5)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r5 = "boost::movelib::unique_ptr"
            java.lang.String r7 = "std::unique_ptr"
            java.lang.String[] r5 = new java.lang.String[]{r5, r7}
            r1.<init>(r5)
            java.lang.String r5 = "@UniquePtr"
            java.lang.String[] r5 = new java.lang.String[]{r5}
            org.bytedeco.javacpp.tools.Info r1 = r1.annotations(r5)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r5 = "std::string"
            java.lang.String[] r5 = new java.lang.String[]{r5}
            r1.<init>(r5)
            java.lang.String r5 = "@StdString"
            java.lang.String[] r5 = new java.lang.String[]{r5}
            org.bytedeco.javacpp.tools.Info r1 = r1.annotations(r5)
            java.lang.String r5 = "String"
            java.lang.String[] r5 = new java.lang.String[]{r4, r5}
            org.bytedeco.javacpp.tools.Info r1 = r1.valueTypes(r5)
            java.lang.String[] r4 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r1 = r1.pointerTypes(r4)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r4 = "std::u16string"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            r1.<init>(r4)
            java.lang.String r4 = "@StdString(\"char16_t\")"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r1 = r1.annotations(r4)
            java.lang.String[] r4 = new java.lang.String[]{r9}
            org.bytedeco.javacpp.tools.Info r1 = r1.valueTypes(r4)
            java.lang.String[] r4 = new java.lang.String[]{r9}
            org.bytedeco.javacpp.tools.Info r1 = r1.pointerTypes(r4)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r4 = "std::u32string"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            r1.<init>(r4)
            java.lang.String r4 = "@StdString(\"char32_t\")"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r1 = r1.annotations(r4)
            java.lang.String[] r4 = new java.lang.String[]{r6}
            org.bytedeco.javacpp.tools.Info r1 = r1.valueTypes(r4)
            java.lang.String[] r4 = new java.lang.String[]{r6}
            org.bytedeco.javacpp.tools.Info r1 = r1.pointerTypes(r4)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r4 = "std::wstring"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            r1.<init>(r4)
            java.lang.String r4 = "@StdWString"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r1 = r1.annotations(r4)
            java.lang.String[] r4 = new java.lang.String[]{r9, r6}
            org.bytedeco.javacpp.tools.Info r1 = r1.valueTypes(r4)
            java.lang.String[] r4 = new java.lang.String[]{r9, r6}
            org.bytedeco.javacpp.tools.Info r1 = r1.pointerTypes(r4)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r4 = "std::vector"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            r1.<init>(r4)
            java.lang.String r4 = "@StdVector"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r1 = r1.annotations(r4)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r4 = "abstract"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            r1.<init>(r4)
            java.lang.String r4 = "_abstract"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r4)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r4 = "assert"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            r1.<init>(r4)
            java.lang.String r4 = "_assert"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r4)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "_boolean"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String[] r2 = new java.lang.String[]{r3}
            r1.<init>(r2)
            java.lang.String r2 = "_byte"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "extends"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "_extends"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "final"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "_final"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "finally"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "_finally"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "implements"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "_implements"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "import"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "_import"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "instanceof"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "_instanceof"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "interface"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "_interface"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "native"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "_native"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "null"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "_null"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "package"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "_package"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "strictfp"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "_strictfp"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "super"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "_super"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "synchronized"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "_synchronized"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "throws"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "_throws"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "transient"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "_transient"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "operator ->"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "access"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "operator ()"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "apply"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "operator []"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "get"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "operator ="
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "put"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "operator +"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "add"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "operator -"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "subtract"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "operator *"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "multiply"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "operator /"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "divide"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "operator %"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "mod"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "operator ++"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "increment"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "operator --"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "decrement"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "operator =="
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "equals"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "operator !="
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "notEquals"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "operator <"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "lessThan"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "operator >"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "greaterThan"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "operator <="
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "lessThanEquals"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "operator >="
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "greaterThanEquals"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "operator !"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "not"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "operator &&"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "and"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "operator ||"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "or"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "operator &"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "and"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "operator |"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "or"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "operator ^"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "xor"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "operator ~"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "not"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "operator <<"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "shiftLeft"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "operator >>"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "shiftRight"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "operator +="
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "addPut"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "operator -="
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "subtractPut"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "operator *="
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "multiplyPut"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "operator /="
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "dividePut"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "operator %="
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "modPut"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "operator &="
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "andPut"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "operator |="
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "orPut"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "operator ^="
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "xorPut"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "operator <<="
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "shiftLeftPut"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "operator >>="
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "shiftRightPut"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "operator new"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "_new"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "operator delete"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "_delete"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "getClass"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "_getClass"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "notify"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "_notify"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "notifyAll"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "_notifyAll"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "wait"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "_wait"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "allocate"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "_allocate"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "close"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "_close"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "deallocate"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "_deallocate"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "free"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "_free"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "hashCode"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "_hashCode"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "address"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "_address"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "position"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "_position"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "limit"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "_limit"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "capacity"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "_capacity"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "fill"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "_fill"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.Info r1 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r2 = "zero"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r2)
            java.lang.String r2 = "_zero"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.javaNames(r2)
            org.bytedeco.javacpp.tools.InfoMap r0 = r0.put(r1)
            org.bytedeco.javacpp.tools.InfoMap.defaults = r0
            return
    }

    public InfoMap() {
            r1 = this;
            r1.<init>()
            org.bytedeco.javacpp.tools.InfoMap r0 = org.bytedeco.javacpp.tools.InfoMap.defaults
            r1.parent = r0
            return
    }

    public InfoMap(org.bytedeco.javacpp.tools.InfoMap r1) {
            r0 = this;
            r0.<init>()
            r0.parent = r1
            return
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public boolean containsKey(java.lang.Object r2) {
            r1 = this;
            boolean r0 = super.containsKey(r2)
            if (r0 != 0) goto L13
            org.bytedeco.javacpp.tools.InfoMap r1 = r1.parent
            if (r1 == 0) goto L11
            boolean r1 = r1.containsKey(r2)
            if (r1 == 0) goto L11
            goto L13
        L11:
            r1 = 0
            return r1
        L13:
            r1 = 1
            return r1
    }

    public java.util.List<org.bytedeco.javacpp.tools.Info> get(java.lang.String r2) {
            r1 = this;
            r0 = 1
            java.util.List r1 = r1.get(r2, r0)
            return r1
    }

    public java.util.List<org.bytedeco.javacpp.tools.Info> get(java.lang.String r4, boolean r5) {
            r3 = this;
            r0 = 0
            java.lang.String r1 = r3.normalize(r4, r0, r0)
            java.lang.Object r1 = super.get(r1)
            java.util.List r1 = (java.util.List) r1
            r2 = 1
            if (r1 != 0) goto L18
            java.lang.String r1 = r3.normalize(r4, r2, r0)
            java.lang.Object r1 = super.get(r1)
            java.util.List r1 = (java.util.List) r1
        L18:
            if (r1 != 0) goto L27
            if (r5 == 0) goto L27
            java.lang.String r1 = r3.normalize(r4, r2, r2)
            java.lang.Object r1 = super.get(r1)
            java.util.List r1 = (java.util.List) r1
            goto L28
        L27:
            r2 = r0
        L28:
            if (r1 != 0) goto L2f
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
        L2f:
            org.bytedeco.javacpp.tools.InfoMap r3 = r3.parent
            if (r3 == 0) goto L4e
            java.util.List r3 = r3.get(r4, r5)
            if (r3 == 0) goto L4e
            int r4 = r3.size()
            if (r4 <= 0) goto L4e
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>(r1)
            if (r2 == 0) goto L4a
            r4.addAll(r0, r3)
            return r4
        L4a:
            r4.addAll(r3)
            return r4
        L4e:
            return r1
    }

    public org.bytedeco.javacpp.tools.Info get(int r2, java.lang.String r3) {
            r1 = this;
            r0 = 1
            org.bytedeco.javacpp.tools.Info r1 = r1.get(r2, r3, r0)
            return r1
    }

    public org.bytedeco.javacpp.tools.Info get(int r1, java.lang.String r2, boolean r3) {
            r0 = this;
            java.util.List r0 = r0.get(r2, r3)
            int r2 = r0.size()
            if (r2 <= 0) goto L11
            java.lang.Object r0 = r0.get(r1)
            org.bytedeco.javacpp.tools.Info r0 = (org.bytedeco.javacpp.tools.Info) r0
            return r0
        L11:
            r0 = 0
            return r0
    }

    public org.bytedeco.javacpp.tools.Info getFirst(java.lang.String r2) {
            r1 = this;
            r0 = 1
            org.bytedeco.javacpp.tools.Info r1 = r1.getFirst(r2, r0)
            return r1
    }

    public org.bytedeco.javacpp.tools.Info getFirst(java.lang.String r1, boolean r2) {
            r0 = this;
            java.util.List r0 = r0.get(r1, r2)
            int r1 = r0.size()
            if (r1 <= 0) goto L12
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            org.bytedeco.javacpp.tools.Info r0 = (org.bytedeco.javacpp.tools.Info) r0
            return r0
        L12:
            r0 = 0
            return r0
    }

    public java.lang.String normalize(java.lang.String r11, boolean r12, boolean r13) {
            r10 = this;
            if (r11 == 0) goto L135
            int r0 = r11.length()
            if (r0 == 0) goto L135
            java.lang.String r0 = "basic/"
            boolean r0 = r11.startsWith(r0)
            if (r0 == 0) goto L12
            goto L135
        L12:
            r0 = 0
            r1 = 1
            if (r13 == 0) goto L66
            java.util.List r11 = org.bytedeco.javacpp.tools.Templates.splitNamespace(r11, r1)
            int r13 = r11.size()
            int r2 = r13 + (-1)
            int r13 = r13 + (-2)
            java.lang.Object r3 = r11.get(r13)
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r3 = org.bytedeco.javacpp.tools.Templates.strip(r3)
            r11.set(r13, r3)
            java.lang.Object r13 = r11.get(r0)
            java.lang.String r13 = (java.lang.String) r13
            r3 = r1
        L36:
            if (r3 >= r2) goto L4e
            java.lang.String r4 = "::"
            java.lang.StringBuilder r13 = A.e.e(r13, r4)
            java.lang.Object r4 = r11.get(r3)
            java.lang.String r4 = (java.lang.String) r4
            r13.append(r4)
            java.lang.String r13 = r13.toString()
            int r3 = r3 + 1
            goto L36
        L4e:
            java.lang.StringBuilder r13 = G3.f.c(r13)
            java.lang.Object r11 = r11.get(r2)
            java.lang.String r11 = (java.lang.String) r11
            r13.append(r11)
            java.lang.String r11 = r13.toString()
            boolean r13 = r11.isEmpty()
            if (r13 == 0) goto L66
            return r11
        L66:
            org.bytedeco.javacpp.tools.Tokenizer r13 = new org.bytedeco.javacpp.tools.Tokenizer
            r2 = 0
            r13.<init>(r11, r2, r0)
            org.bytedeco.javacpp.tools.Token[] r13 = r13.tokenize()
            int r3 = r13.length
            java.lang.String r4 = "basic/types"
            org.bytedeco.javacpp.tools.Info r10 = r10.getFirst(r4)
            if (r10 == 0) goto L7c
            java.lang.String[] r10 = r10.cppTypes
            goto L7e
        L7c:
            java.lang.String[] r10 = new java.lang.String[r0]
        L7e:
            java.util.Arrays.sort(r10)
            r4 = r0
            r5 = r4
        L83:
            if (r4 >= r3) goto Ldd
            r6 = r13[r4]
            org.bytedeco.javacpp.tools.Token r7 = org.bytedeco.javacpp.tools.Token.CONST
            org.bytedeco.javacpp.tools.Token r8 = org.bytedeco.javacpp.tools.Token.CONSTEXPR
            java.lang.Object[] r7 = new java.lang.Object[]{r7, r8}
            boolean r6 = r6.match(r7)
            if (r6 == 0) goto La8
            int r5 = r4 + 1
        L97:
            if (r5 >= r3) goto La2
            int r6 = r5 + (-1)
            r7 = r13[r5]
            r13[r6] = r7
            int r5 = r5 + 1
            goto L97
        La2:
            int r4 = r4 + (-1)
            int r3 = r3 + (-1)
            r5 = r1
            goto Ldb
        La8:
            r6 = r13[r4]
            org.bytedeco.javacpp.tools.Token r7 = org.bytedeco.javacpp.tools.Token.CLASS
            org.bytedeco.javacpp.tools.Token r8 = org.bytedeco.javacpp.tools.Token.STRUCT
            org.bytedeco.javacpp.tools.Token r9 = org.bytedeco.javacpp.tools.Token.UNION
            java.lang.Object[] r7 = new java.lang.Object[]{r7, r8, r9}
            boolean r6 = r6.match(r7)
            if (r6 == 0) goto Ld0
            r2 = r13[r4]
            java.lang.String r2 = r2.value
            int r6 = r4 + 1
        Lc0:
            if (r6 >= r3) goto Lcb
            int r7 = r6 + (-1)
            r8 = r13[r6]
            r13[r7] = r8
            int r6 = r6 + 1
            goto Lc0
        Lcb:
            int r4 = r4 + (-1)
            int r3 = r3 + (-1)
            goto Ldb
        Ld0:
            r6 = r13[r4]
            java.lang.String r6 = r6.value
            int r6 = java.util.Arrays.binarySearch(r10, r6)
            if (r6 >= 0) goto Ldb
            goto L111
        Ldb:
            int r4 = r4 + r1
            goto L83
        Ldd:
            java.util.Arrays.sort(r13, r0, r3)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            if (r5 == 0) goto Lea
            java.lang.String r11 = "const "
            goto Lec
        Lea:
            java.lang.String r11 = ""
        Lec:
            r10.append(r11)
            r11 = r13[r0]
            java.lang.String r11 = r11.value
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            r11 = r10
        Lfb:
            if (r1 >= r3) goto L111
            java.lang.String r10 = " "
            java.lang.StringBuilder r10 = A.e.e(r11, r10)
            r11 = r13[r1]
            java.lang.String r11 = r11.value
            r10.append(r11)
            java.lang.String r11 = r10.toString()
            int r1 = r1 + 1
            goto Lfb
        L111:
            if (r12 == 0) goto L121
            if (r5 == 0) goto L121
            java.lang.String r10 = "const"
            int r10 = r11.indexOf(r10)
            int r10 = r10 + 5
            java.lang.String r11 = r11.substring(r10)
        L121:
            if (r2 == 0) goto L130
            int r10 = r11.indexOf(r2)
            int r12 = r2.length()
            int r12 = r12 + r10
            java.lang.String r11 = r11.substring(r12)
        L130:
            java.lang.String r10 = r11.trim()
            return r10
        L135:
            return r11
    }

    public org.bytedeco.javacpp.tools.InfoMap put(int r10, org.bytedeco.javacpp.tools.Info r11) {
            r9 = this;
            java.lang.String[] r0 = r11.cppNames
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L7
            goto Lc
        L7:
            java.lang.String[] r0 = new java.lang.String[r1]
            r3 = 0
            r0[r2] = r3
        Lc:
            int r3 = r0.length
            r4 = r2
        Le:
            if (r4 >= r3) goto L4a
            r5 = r0[r4]
            java.lang.String r6 = r9.normalize(r5, r2, r2)
            java.lang.String r5 = r9.normalize(r5, r2, r1)
            java.lang.String[] r5 = new java.lang.String[]{r6, r5}
            r6 = r2
        L1f:
            r7 = 2
            if (r6 >= r7) goto L47
            r7 = r5[r6]
            java.lang.Object r8 = super.get(r7)
            java.util.List r8 = (java.util.List) r8
            if (r8 != 0) goto L34
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            super.put(r7, r8)
        L34:
            boolean r7 = r8.contains(r11)
            if (r7 != 0) goto L44
            r7 = -1
            if (r10 == r7) goto L41
            r8.add(r10, r11)
            goto L44
        L41:
            r8.add(r11)
        L44:
            int r6 = r6 + 1
            goto L1f
        L47:
            int r4 = r4 + 1
            goto Le
        L4a:
            return r9
    }

    public org.bytedeco.javacpp.tools.InfoMap put(org.bytedeco.javacpp.tools.Info r2) {
            r1 = this;
            r0 = -1
            org.bytedeco.javacpp.tools.InfoMap r1 = r1.put(r0, r2)
            return r1
    }

    public org.bytedeco.javacpp.tools.InfoMap putFirst(org.bytedeco.javacpp.tools.Info r2) {
            r1 = this;
            r0 = 0
            org.bytedeco.javacpp.tools.InfoMap r1 = r1.put(r0, r2)
            return r1
    }
}
