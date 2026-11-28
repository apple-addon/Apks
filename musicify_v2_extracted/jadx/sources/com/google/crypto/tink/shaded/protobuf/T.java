package com.google.crypto.tink.shaded.protobuf;

import H.C1151a;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class T<T> implements f0<T> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int[] f55393q = new int[0];

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Unsafe f55394r = p0.i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f55395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f55396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f55397c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f55398d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final P f55399e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f55400f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f55401g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f55402h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int[] f55403i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f55404j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f55405k;
    public final V l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final F f55406m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final l0<?, ?> f55407n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final AbstractC4865p<?> f55408o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final K f55409p;

    public T(int[] iArr, Object[] objArr, int i10, int i11, P p8, boolean z10, int[] iArr2, int i12, int i13, V v9, F f10, l0 l0Var, AbstractC4865p abstractC4865p, K k10) {
        this.f55395a = iArr;
        this.f55396b = objArr;
        this.f55397c = i10;
        this.f55398d = i11;
        this.f55401g = p8 instanceof AbstractC4871w;
        this.f55402h = z10;
        this.f55400f = abstractC4865p != null && abstractC4865p.e(p8);
        this.f55403i = iArr2;
        this.f55404j = i12;
        this.f55405k = i13;
        this.l = v9;
        this.f55406m = f10;
        this.f55407n = l0Var;
        this.f55408o = abstractC4865p;
        this.f55399e = p8;
        this.f55409p = k10;
    }

    /* JADX WARN: Code duplicated, block: B:169:0x0385  */
    /* JADX WARN: Code duplicated, block: B:184:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:187:0x03e1  */
    public static <T> T<T> A(d0 d0Var, V v9, F f10, l0<?, ?> l0Var, AbstractC4865p<?> abstractC4865p, K k10) {
        int i10;
        int iCharAt;
        int iCharAt2;
        int i11;
        int i12;
        int i13;
        int[] iArr;
        int i14;
        int i15;
        int i16;
        char cCharAt;
        int i17;
        char cCharAt2;
        int i18;
        char cCharAt3;
        int i19;
        char cCharAt4;
        int i20;
        char cCharAt5;
        int i21;
        char cCharAt6;
        int i22;
        char cCharAt7;
        int i23;
        char cCharAt8;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int iObjectFieldOffset;
        int i29;
        int i30;
        int iObjectFieldOffset2;
        int iObjectFieldOffset3;
        int i31;
        Field fieldN;
        int i32;
        char cCharAt9;
        int i33;
        int i34;
        Field fieldN2;
        Field fieldN3;
        int i35;
        char cCharAt10;
        int i36;
        int i37;
        char cCharAt11;
        int i38;
        int i39;
        char cCharAt12;
        int i40;
        char cCharAt13;
        char cCharAt14;
        int i41 = 0;
        boolean z10 = d0Var.c() == a0.PROTO3;
        String str = d0Var.f55426b;
        int length = str.length();
        int iCharAt3 = str.charAt(0);
        if (iCharAt3 >= 55296) {
            int i42 = iCharAt3 & 8191;
            int i43 = 1;
            int i44 = 13;
            while (true) {
                i10 = i43 + 1;
                cCharAt14 = str.charAt(i43);
                if (cCharAt14 < 55296) {
                    break;
                }
                i42 |= (cCharAt14 & 8191) << i44;
                i44 += 13;
                i43 = i10;
            }
            iCharAt3 = i42 | (cCharAt14 << i44);
        } else {
            i10 = 1;
        }
        int i45 = i10 + 1;
        int iCharAt4 = str.charAt(i10);
        if (iCharAt4 >= 55296) {
            int i46 = iCharAt4 & 8191;
            int i47 = 13;
            while (true) {
                i40 = i45 + 1;
                cCharAt13 = str.charAt(i45);
                if (cCharAt13 < 55296) {
                    break;
                }
                i46 |= (cCharAt13 & 8191) << i47;
                i47 += 13;
                i45 = i40;
            }
            iCharAt4 = i46 | (cCharAt13 << i47);
            i45 = i40;
        }
        if (iCharAt4 == 0) {
            i14 = 0;
            iCharAt = 0;
            i15 = 0;
            iCharAt2 = 0;
            i12 = 0;
            iArr = f55393q;
            i13 = 0;
        } else {
            int i48 = i45 + 1;
            int iCharAt5 = str.charAt(i45);
            if (iCharAt5 >= 55296) {
                int i49 = iCharAt5 & 8191;
                int i50 = 13;
                while (true) {
                    i23 = i48 + 1;
                    cCharAt8 = str.charAt(i48);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i49 |= (cCharAt8 & 8191) << i50;
                    i50 += 13;
                    i48 = i23;
                }
                iCharAt5 = i49 | (cCharAt8 << i50);
                i48 = i23;
            }
            int i51 = i48 + 1;
            int iCharAt6 = str.charAt(i48);
            if (iCharAt6 >= 55296) {
                int i52 = iCharAt6 & 8191;
                int i53 = 13;
                while (true) {
                    i22 = i51 + 1;
                    cCharAt7 = str.charAt(i51);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i52 |= (cCharAt7 & 8191) << i53;
                    i53 += 13;
                    i51 = i22;
                }
                iCharAt6 = i52 | (cCharAt7 << i53);
                i51 = i22;
            }
            int i54 = i51 + 1;
            iCharAt = str.charAt(i51);
            if (iCharAt >= 55296) {
                int i55 = iCharAt & 8191;
                int i56 = 13;
                while (true) {
                    i21 = i54 + 1;
                    cCharAt6 = str.charAt(i54);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i55 |= (cCharAt6 & 8191) << i56;
                    i56 += 13;
                    i54 = i21;
                }
                iCharAt = i55 | (cCharAt6 << i56);
                i54 = i21;
            }
            int i57 = i54 + 1;
            int iCharAt7 = str.charAt(i54);
            if (iCharAt7 >= 55296) {
                int i58 = iCharAt7 & 8191;
                int i59 = 13;
                while (true) {
                    i20 = i57 + 1;
                    cCharAt5 = str.charAt(i57);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i58 |= (cCharAt5 & 8191) << i59;
                    i59 += 13;
                    i57 = i20;
                }
                iCharAt7 = i58 | (cCharAt5 << i59);
                i57 = i20;
            }
            int i60 = i57 + 1;
            int iCharAt8 = str.charAt(i57);
            if (iCharAt8 >= 55296) {
                int i61 = iCharAt8 & 8191;
                int i62 = 13;
                while (true) {
                    i19 = i60 + 1;
                    cCharAt4 = str.charAt(i60);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i61 |= (cCharAt4 & 8191) << i62;
                    i62 += 13;
                    i60 = i19;
                }
                iCharAt8 = i61 | (cCharAt4 << i62);
                i60 = i19;
            }
            int i63 = i60 + 1;
            iCharAt2 = str.charAt(i60);
            if (iCharAt2 >= 55296) {
                int i64 = iCharAt2 & 8191;
                int i65 = 13;
                while (true) {
                    i18 = i63 + 1;
                    cCharAt3 = str.charAt(i63);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i64 |= (cCharAt3 & 8191) << i65;
                    i65 += 13;
                    i63 = i18;
                }
                iCharAt2 = i64 | (cCharAt3 << i65);
                i63 = i18;
            }
            int i66 = i63 + 1;
            int iCharAt9 = str.charAt(i63);
            if (iCharAt9 >= 55296) {
                int i67 = iCharAt9 & 8191;
                int i68 = i66;
                int i69 = 13;
                while (true) {
                    i17 = i68 + 1;
                    cCharAt2 = str.charAt(i68);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i67 |= (cCharAt2 & 8191) << i69;
                    i69 += 13;
                    i68 = i17;
                }
                iCharAt9 = i67 | (cCharAt2 << i69);
                i11 = i17;
            } else {
                i11 = i66;
            }
            int i70 = i11 + 1;
            int iCharAt10 = str.charAt(i11);
            if (iCharAt10 >= 55296) {
                int i71 = iCharAt10 & 8191;
                int i72 = i70;
                int i73 = 13;
                while (true) {
                    i16 = i72 + 1;
                    cCharAt = str.charAt(i72);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i71 |= (cCharAt & 8191) << i73;
                    i73 += 13;
                    i72 = i16;
                }
                iCharAt10 = i71 | (cCharAt << i73);
                i70 = i16;
            }
            int[] iArr2 = new int[iCharAt10 + iCharAt2 + iCharAt9];
            i12 = (iCharAt5 * 2) + iCharAt6;
            i13 = iCharAt7;
            iArr = iArr2;
            i14 = iCharAt8;
            i15 = iCharAt10;
            i41 = iCharAt5;
            i45 = i70;
        }
        Unsafe unsafe = f55394r;
        Class<?> cls = d0Var.f55425a.getClass();
        int i74 = i41;
        int[] iArr3 = new int[i14 * 3];
        Object[] objArr = new Object[i14 * 2];
        int i75 = iCharAt2 + i15;
        int i76 = i15;
        int i77 = i75;
        int i78 = 0;
        int i79 = 0;
        while (i45 < length) {
            int i80 = i45 + 1;
            int iCharAt11 = str.charAt(i45);
            int i81 = length;
            if (iCharAt11 >= 55296) {
                int i82 = iCharAt11 & 8191;
                int i83 = i80;
                int i84 = 13;
                while (true) {
                    i39 = i83 + 1;
                    cCharAt12 = str.charAt(i83);
                    i24 = iCharAt3;
                    if (cCharAt12 < 55296) {
                        break;
                    }
                    i82 |= (cCharAt12 & 8191) << i84;
                    i84 += 13;
                    i83 = i39;
                    iCharAt3 = i24;
                }
                iCharAt11 = i82 | (cCharAt12 << i84);
                i25 = i39;
            } else {
                i24 = iCharAt3;
                i25 = i80;
            }
            int i85 = i25 + 1;
            int iCharAt12 = str.charAt(i25);
            if (iCharAt12 >= 55296) {
                int i86 = iCharAt12 & 8191;
                int i87 = i85;
                int i88 = 13;
                while (true) {
                    i37 = i87 + 1;
                    cCharAt11 = str.charAt(i87);
                    i38 = i86;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i86 = i38 | ((cCharAt11 & 8191) << i88);
                    i88 += 13;
                    i87 = i37;
                }
                iCharAt12 = i38 | (cCharAt11 << i88);
                i26 = i37;
            } else {
                i26 = i85;
            }
            Object[] objArr2 = objArr;
            int i89 = iCharAt12 & 255;
            int i90 = iCharAt11;
            if ((iCharAt12 & 1024) != 0) {
                iArr[i79] = i78;
                i79++;
            }
            Object[] objArr3 = d0Var.f55427c;
            if (i89 >= 51) {
                int i91 = i26 + 1;
                int iCharAt13 = str.charAt(i26);
                if (iCharAt13 >= 55296) {
                    int i92 = iCharAt13 & 8191;
                    int i93 = i91;
                    int i94 = 13;
                    while (true) {
                        i35 = i93 + 1;
                        cCharAt10 = str.charAt(i93);
                        i36 = i92;
                        if (cCharAt10 < 55296) {
                            break;
                        }
                        i92 = i36 | ((cCharAt10 & 8191) << i94);
                        i94 += 13;
                        i93 = i35;
                    }
                    iCharAt13 = i36 | (cCharAt10 << i94);
                    i34 = i35;
                } else {
                    i34 = i91;
                }
                int i95 = iCharAt13;
                int i96 = i89 - 51;
                int i97 = i34;
                if (i96 == 9 || i96 == 17) {
                    objArr2[J3.J.b(i78, 3, 2, 1)] = objArr3[i12];
                    i12++;
                } else if (i96 == 12 && (i24 & 1) == 1) {
                    objArr2[J3.J.b(i78, 3, 2, 1)] = objArr3[i12];
                    i12++;
                }
                int i98 = i95 * 2;
                Object obj = objArr3[i98];
                if (obj instanceof Field) {
                    fieldN2 = (Field) obj;
                } else {
                    fieldN2 = N(cls, (String) obj);
                    objArr3[i98] = fieldN2;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldN2);
                int i99 = i98 + 1;
                Object obj2 = objArr3[i99];
                if (obj2 instanceof Field) {
                    fieldN3 = (Field) obj2;
                } else {
                    fieldN3 = N(cls, (String) obj2);
                    objArr3[i99] = fieldN3;
                }
                i27 = iCharAt;
                z10 = z10;
                i28 = i12;
                i29 = i97;
                cls = cls;
                iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldN3);
                i31 = iObjectFieldOffset4;
                i30 = 0;
            } else {
                i13 = i13;
                int i100 = i12 + 1;
                Field fieldN4 = N(cls, (String) objArr3[i12]);
                if (i89 == 9 || i89 == 17) {
                    i27 = iCharAt;
                    objArr2[J3.J.b(i78, 3, 2, 1)] = fieldN4.getType();
                } else {
                    if (i89 == 27 || i89 == 49) {
                        i27 = iCharAt;
                        i33 = i12 + 2;
                        objArr2[J3.J.b(i78, 3, 2, 1)] = objArr3[i100];
                    } else if (i89 == 12 || i89 == 30 || i89 == 44) {
                        i27 = iCharAt;
                        if ((i24 & 1) == 1) {
                            i33 = i12 + 2;
                            objArr2[J3.J.b(i78, 3, 2, 1)] = objArr3[i100];
                        }
                    } else {
                        if (i89 == 50) {
                            int i101 = i76 + 1;
                            iArr[i76] = i78;
                            int i102 = (i78 / 3) * 2;
                            int i103 = i12 + 2;
                            objArr2[i102] = objArr3[i100];
                            if ((iCharAt12 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
                                i28 = i12 + 3;
                                objArr2[i102 + 1] = objArr3[i103];
                                i27 = iCharAt;
                                z10 = z10;
                                i76 = i101;
                            } else {
                                z10 = z10;
                                i28 = i103;
                                i76 = i101;
                                i27 = iCharAt;
                            }
                        } else {
                            i27 = iCharAt;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldN4);
                        if ((i24 & 1) == 1 || i89 > 17) {
                            i29 = i26;
                            i30 = 0;
                            iObjectFieldOffset2 = 0;
                        } else {
                            i29 = i26 + 1;
                            int iCharAt14 = str.charAt(i26);
                            if (iCharAt14 >= 55296) {
                                int i104 = iCharAt14 & 8191;
                                int i105 = 13;
                                while (true) {
                                    i32 = i29 + 1;
                                    cCharAt9 = str.charAt(i29);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i104 |= (cCharAt9 & 8191) << i105;
                                    i105 += 13;
                                    i29 = i32;
                                }
                                iCharAt14 = i104 | (cCharAt9 << i105);
                                i29 = i32;
                            }
                            int i106 = (iCharAt14 / 32) + (i74 * 2);
                            Object obj3 = objArr3[i106];
                            if (obj3 instanceof Field) {
                                fieldN = (Field) obj3;
                            } else {
                                fieldN = N(cls, (String) obj3);
                                objArr3[i106] = fieldN;
                            }
                            i30 = iCharAt14 % 32;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldN);
                        }
                        if (i89 >= 18 && i89 <= 49) {
                            iArr[i77] = iObjectFieldOffset;
                            i77++;
                        }
                        iObjectFieldOffset3 = iObjectFieldOffset2;
                        i31 = iObjectFieldOffset;
                    }
                    i28 = i33;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldN4);
                    if ((i24 & 1) == 1) {
                        i29 = i26;
                        i30 = 0;
                        iObjectFieldOffset2 = 0;
                    } else {
                        i29 = i26;
                        i30 = 0;
                        iObjectFieldOffset2 = 0;
                    }
                    if (i89 >= 18) {
                        iArr[i77] = iObjectFieldOffset;
                        i77++;
                    }
                    iObjectFieldOffset3 = iObjectFieldOffset2;
                    i31 = iObjectFieldOffset;
                }
                i28 = i100;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldN4);
                if ((i24 & 1) == 1) {
                    i29 = i26;
                    i30 = 0;
                    iObjectFieldOffset2 = 0;
                } else {
                    i29 = i26;
                    i30 = 0;
                    iObjectFieldOffset2 = 0;
                }
                if (i89 >= 18) {
                    iArr[i77] = iObjectFieldOffset;
                    i77++;
                }
                iObjectFieldOffset3 = iObjectFieldOffset2;
                i31 = iObjectFieldOffset;
            }
            int i107 = i78 + 1;
            iArr3[i78] = i90;
            int i108 = i78 + 2;
            String str2 = str;
            iArr3[i107] = ((iCharAt12 & 512) != 0 ? 536870912 : 0) | ((iCharAt12 & 256) != 0 ? 268435456 : 0) | (i89 << 20) | i31;
            i78 += 3;
            iArr3[i108] = (i30 << 20) | iObjectFieldOffset3;
            i45 = i29;
            cls = cls;
            z10 = z10;
            objArr = objArr2;
            length = i81;
            str = str2;
            iCharAt3 = i24;
            i12 = i28;
            iCharAt = i27;
            i13 = i13;
        }
        return new T<>(iArr3, objArr, iCharAt, i13, d0Var.f55425a, z10, iArr, i15, i75, v9, f10, l0Var, abstractC4865p, k10);
    }

    public static long B(int i10) {
        return i10 & 1048575;
    }

    public static int C(long j10, Object obj) {
        return ((Integer) p0.f55511d.i(j10, obj)).intValue();
    }

    public static long D(long j10, Object obj) {
        return ((Long) p0.f55511d.i(j10, obj)).longValue();
    }

    public static Field N(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            StringBuilder sbH = C1151a.h("Field ", str, " for ");
            J3.I.b(cls, sbH, " not found. Known fields are ");
            sbH.append(Arrays.toString(declaredFields));
            throw new RuntimeException(sbH.toString());
        }
    }

    public static int R(int i10) {
        return (i10 & 267386880) >>> 20;
    }

    public static void V(int i10, Object obj, t0 t0Var) throws IOException {
        if (obj instanceof String) {
            ((C4861l) t0Var).f55490a.G1(i10, (String) obj);
        } else {
            ((C4861l) t0Var).b(i10, (AbstractC4857h) obj);
        }
    }

    public static m0 p(Object obj) {
        AbstractC4871w abstractC4871w = (AbstractC4871w) obj;
        m0 m0Var = abstractC4871w.unknownFields;
        if (m0Var != m0.f55493f) {
            return m0Var;
        }
        m0 m0Var2 = new m0();
        abstractC4871w.unknownFields = m0Var2;
        return m0Var2;
    }

    public static List u(AbstractC4850a abstractC4850a, long j10) {
        return (List) p0.f55511d.i(j10, abstractC4850a);
    }

    public static T z(N n10, V v9, F f10, l0 l0Var, AbstractC4865p abstractC4865p, K k10) {
        if (n10 instanceof d0) {
            return A((d0) n10, v9, f10, l0Var, abstractC4865p, k10);
        }
        throw null;
    }

    public final void E(Object obj, byte[] bArr, int i10, int i11, int i12, long j10, C4854e.a aVar) throws IOException {
        Unsafe unsafe = f55394r;
        Object objN = n(i12);
        Object object = unsafe.getObject(obj, j10);
        K k10 = this.f55409p;
        if (k10.g(object)) {
            J jH = k10.h();
            k10.a(jH, object);
            unsafe.putObject(obj, j10, jH);
            object = jH;
        }
        k10.b(objN);
        k10.c(object);
        int iK = C4854e.k(bArr, i10, aVar);
        int i13 = aVar.f55429a;
        if (i13 >= 0 && i13 <= i11 - iK) {
            throw null;
        }
        throw C4874z.f();
    }

    public final int F(T t9, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, int i17, C4854e.a aVar) throws IOException {
        Object object;
        Unsafe unsafe = f55394r;
        long j11 = this.f55395a[i17 + 2] & 1048575;
        switch (i16) {
            case 51:
                if (i14 != 1) {
                    return i10;
                }
                unsafe.putObject(t9, j10, Double.valueOf(Double.longBitsToDouble(C4854e.c(i10, bArr))));
                int i18 = i10 + 8;
                unsafe.putInt(t9, j11, i13);
                return i18;
            case 52:
                if (i14 != 5) {
                    return i10;
                }
                unsafe.putObject(t9, j10, Float.valueOf(Float.intBitsToFloat(C4854e.b(i10, bArr))));
                int i19 = i10 + 4;
                unsafe.putInt(t9, j11, i13);
                return i19;
            case 53:
            case 54:
                if (i14 != 0) {
                    return i10;
                }
                int iM = C4854e.m(bArr, i10, aVar);
                unsafe.putObject(t9, j10, Long.valueOf(aVar.f55430b));
                unsafe.putInt(t9, j11, i13);
                return iM;
            case 55:
            case 62:
                if (i14 != 0) {
                    return i10;
                }
                int iK = C4854e.k(bArr, i10, aVar);
                unsafe.putObject(t9, j10, Integer.valueOf(aVar.f55429a));
                unsafe.putInt(t9, j11, i13);
                return iK;
            case 56:
            case 65:
                if (i14 != 1) {
                    return i10;
                }
                unsafe.putObject(t9, j10, Long.valueOf(C4854e.c(i10, bArr)));
                int i20 = i10 + 8;
                unsafe.putInt(t9, j11, i13);
                return i20;
            case 57:
            case 64:
                if (i14 != 5) {
                    return i10;
                }
                unsafe.putObject(t9, j10, Integer.valueOf(C4854e.b(i10, bArr)));
                int i21 = i10 + 4;
                unsafe.putInt(t9, j11, i13);
                return i21;
            case 58:
                if (i14 != 0) {
                    return i10;
                }
                int iM2 = C4854e.m(bArr, i10, aVar);
                unsafe.putObject(t9, j10, Boolean.valueOf(aVar.f55430b != 0));
                unsafe.putInt(t9, j11, i13);
                return iM2;
            case 59:
                if (i14 != 2) {
                    return i10;
                }
                int iK2 = C4854e.k(bArr, i10, aVar);
                int i22 = aVar.f55429a;
                if (i22 == 0) {
                    unsafe.putObject(t9, j10, "");
                } else {
                    if ((i15 & 536870912) != 0) {
                        if (!q0.f55518a.c(bArr, iK2, iK2 + i22)) {
                            throw C4874z.a();
                        }
                    }
                    unsafe.putObject(t9, j10, new String(bArr, iK2, i22, C4873y.f55538a));
                    iK2 += i22;
                }
                unsafe.putInt(t9, j11, i13);
                return iK2;
            case 60:
                if (i14 != 2) {
                    return i10;
                }
                int iE = C4854e.e(o(i17), bArr, i10, i11, aVar);
                object = unsafe.getInt(t9, j11) == i13 ? unsafe.getObject(t9, j10) : null;
                if (object == null) {
                    unsafe.putObject(t9, j10, aVar.f55431c);
                } else {
                    unsafe.putObject(t9, j10, C4873y.c(object, aVar.f55431c));
                }
                unsafe.putInt(t9, j11, i13);
                return iE;
            case 61:
                if (i14 != 2) {
                    return i10;
                }
                int iA = C4854e.a(bArr, i10, aVar);
                unsafe.putObject(t9, j10, aVar.f55431c);
                unsafe.putInt(t9, j11, i13);
                return iA;
            case 63:
                if (i14 != 0) {
                    return i10;
                }
                int iK3 = C4854e.k(bArr, i10, aVar);
                int i23 = aVar.f55429a;
                C4873y.c cVarM = m(i17);
                if (cVarM != null && !cVarM.a()) {
                    p(t9).b(i12, Long.valueOf(i23));
                    return iK3;
                }
                unsafe.putObject(t9, j10, Integer.valueOf(i23));
                unsafe.putInt(t9, j11, i13);
                return iK3;
            case 66:
                if (i14 != 0) {
                    return i10;
                }
                int iK4 = C4854e.k(bArr, i10, aVar);
                unsafe.putObject(t9, j10, Integer.valueOf(AbstractC4858i.b(aVar.f55429a)));
                unsafe.putInt(t9, j11, i13);
                return iK4;
            case 67:
                if (i14 != 0) {
                    return i10;
                }
                int iM3 = C4854e.m(bArr, i10, aVar);
                unsafe.putObject(t9, j10, Long.valueOf(AbstractC4858i.c(aVar.f55430b)));
                unsafe.putInt(t9, j11, i13);
                return iM3;
            case 68:
                if (i14 == 3) {
                    int iD = C4854e.d(o(i17), bArr, i10, i11, (i12 & (-8)) | 4, aVar);
                    object = unsafe.getInt(t9, j11) == i13 ? unsafe.getObject(t9, j10) : null;
                    if (object == null) {
                        unsafe.putObject(t9, j10, aVar.f55431c);
                    } else {
                        unsafe.putObject(t9, j10, C4873y.c(object, aVar.f55431c));
                    }
                    unsafe.putInt(t9, j11, i13);
                    return iD;
                }
                break;
        }
        return i10;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 12281. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final int G(T r25, byte[] r26, int r27, int r28, int r29, com.google.crypto.tink.shaded.protobuf.C4854e.a r30) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.T.G(java.lang.Object, byte[], int, int, int, com.google.crypto.tink.shaded.protobuf.e$a):int");
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0035  */
    /* JADX WARN: Failed to find 'out' block for switch in B:23:0x0064. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    public final void H(Object obj, byte[] bArr, int i10, int i11, C4854e.a aVar) throws IOException {
        int iQ;
        Unsafe unsafe;
        int i12;
        int i13;
        int i14;
        int i15;
        Unsafe unsafe2;
        int i16;
        int i17;
        int i18;
        int iF;
        T<T> t9 = this;
        byte[] bArr2 = bArr;
        int i19 = i11;
        C4854e.a aVar2 = aVar;
        Unsafe unsafe3 = f55394r;
        int i20 = -1;
        int i21 = 0;
        int i22 = i10;
        int i23 = 0;
        int i24 = -1;
        while (i22 < i19) {
            int iJ = i22 + 1;
            int i25 = bArr2[i22];
            if (i25 < 0) {
                iJ = C4854e.j(i25, bArr2, iJ, aVar2);
                i25 = aVar2.f55429a;
            }
            int i26 = iJ;
            int i27 = i25;
            int i28 = (i27 == true ? 1 : 0) >>> 3;
            int i29 = (i27 == true ? 1 : 0) & 7;
            int i30 = t9.f55398d;
            int i31 = t9.f55397c;
            if (i28 > i24) {
                int i32 = i23 / 3;
                if (i28 < i31 || i28 > i30) {
                    iQ = i20;
                } else {
                    iQ = t9.Q(i28, i32);
                }
            } else if (i28 < i31 || i28 > i30) {
                iQ = i20;
            } else {
                iQ = t9.Q(i28, i21);
            }
            int i33 = iQ;
            if (i33 == i20) {
                unsafe = unsafe3;
                i33 = i21;
                i12 = i33;
                i13 = i26;
                i14 = i28;
            } else {
                int i34 = t9.f55395a[i33 + 1];
                i14 = i28;
                int iR = R(i34);
                long j10 = 1048575 & i34;
                if (iR <= 17) {
                    switch (iR) {
                        case 0:
                            i15 = i26;
                            unsafe2 = unsafe3;
                            if (i29 != 1) {
                                unsafe = unsafe2;
                                i16 = i15;
                                i12 = 0;
                                i18 = i27;
                                i13 = i16;
                                i27 = i18;
                            } else {
                                p0.f55511d.m(obj, j10, Double.longBitsToDouble(C4854e.c(i15, bArr2)));
                                i22 = i15 + 8;
                                unsafe3 = unsafe2;
                                i23 = i33;
                                i24 = i14;
                                i21 = 0;
                            }
                            break;
                        case 1:
                            i15 = i26;
                            unsafe2 = unsafe3;
                            if (i29 == 5) {
                                p0.f55511d.n(obj, j10, Float.intBitsToFloat(C4854e.b(i15, bArr2)));
                                i22 = i15 + 4;
                                unsafe3 = unsafe2;
                                i23 = i33;
                                i24 = i14;
                                i21 = 0;
                            }
                            unsafe = unsafe2;
                            i16 = i15;
                            i12 = 0;
                            i18 = i27;
                            i13 = i16;
                            i27 = i18;
                            break;
                        case 2:
                        case 3:
                            i15 = i26;
                            unsafe2 = unsafe3;
                            if (i29 == 0) {
                                int iM = C4854e.m(bArr2, i15, aVar2);
                                unsafe2.putLong(obj, j10, aVar2.f55430b);
                                unsafe3 = unsafe2;
                                i22 = iM;
                                i23 = i33;
                                i24 = i14;
                                i21 = 0;
                            }
                            unsafe = unsafe2;
                            i16 = i15;
                            i12 = 0;
                            i18 = i27;
                            i13 = i16;
                            i27 = i18;
                            break;
                        case 4:
                        case 11:
                            i15 = i26;
                            unsafe2 = unsafe3;
                            if (i29 == 0) {
                                i22 = C4854e.k(bArr2, i15, aVar2);
                                unsafe2.putInt(obj, j10, aVar2.f55429a);
                                unsafe3 = unsafe2;
                                i23 = i33;
                                i24 = i14;
                                i21 = 0;
                            }
                            unsafe = unsafe2;
                            i16 = i15;
                            i12 = 0;
                            i18 = i27;
                            i13 = i16;
                            i27 = i18;
                            break;
                        case 5:
                        case 14:
                            i15 = i26;
                            unsafe2 = unsafe3;
                            if (i29 == 1) {
                                unsafe2.putLong(obj, j10, C4854e.c(i15, bArr2));
                                i22 = i15 + 8;
                                unsafe3 = unsafe2;
                                i23 = i33;
                                i24 = i14;
                                i21 = 0;
                            }
                            unsafe = unsafe2;
                            i16 = i15;
                            i12 = 0;
                            i18 = i27;
                            i13 = i16;
                            i27 = i18;
                            break;
                        case 6:
                        case 13:
                            i15 = i26;
                            unsafe2 = unsafe3;
                            if (i29 == 5) {
                                unsafe2.putInt(obj, j10, C4854e.b(i15, bArr2));
                                i22 = i15 + 4;
                                unsafe3 = unsafe2;
                                i23 = i33;
                                i24 = i14;
                                i21 = 0;
                            }
                            unsafe = unsafe2;
                            i16 = i15;
                            i12 = 0;
                            i18 = i27;
                            i13 = i16;
                            i27 = i18;
                            break;
                        case 7:
                            i15 = i26;
                            unsafe2 = unsafe3;
                            if (i29 == 0) {
                                i22 = C4854e.m(bArr2, i15, aVar2);
                                p0.f55511d.k(aVar2.f55430b != 0, j10, obj);
                                unsafe3 = unsafe2;
                                i23 = i33;
                                i24 = i14;
                                i21 = 0;
                            }
                            unsafe = unsafe2;
                            i16 = i15;
                            i12 = 0;
                            i18 = i27;
                            i13 = i16;
                            i27 = i18;
                            break;
                        case 8:
                            i15 = i26;
                            unsafe2 = unsafe3;
                            if (i29 == 2) {
                                i22 = (536870912 & i34) == 0 ? C4854e.g(bArr2, i15, aVar2) : C4854e.h(bArr2, i15, aVar2);
                                unsafe2.putObject(obj, j10, aVar2.f55431c);
                                unsafe3 = unsafe2;
                                i23 = i33;
                                i24 = i14;
                                i21 = 0;
                            }
                            unsafe = unsafe2;
                            i16 = i15;
                            i12 = 0;
                            i18 = i27;
                            i13 = i16;
                            i27 = i18;
                            break;
                        case 9:
                            i17 = i26;
                            unsafe2 = unsafe3;
                            if (i29 == 2) {
                                i22 = C4854e.e(t9.o(i33), bArr2, i17, i19, aVar2);
                                Object object = unsafe2.getObject(obj, j10);
                                if (object == null) {
                                    unsafe2.putObject(obj, j10, aVar2.f55431c);
                                } else {
                                    unsafe2.putObject(obj, j10, C4873y.c(object, aVar2.f55431c));
                                }
                                unsafe3 = unsafe2;
                                i23 = i33;
                                i24 = i14;
                                i21 = 0;
                            }
                            unsafe = unsafe2;
                            i16 = i17;
                            i12 = 0;
                            i18 = i27 == true ? 1 : 0;
                            i13 = i16;
                            i27 = i18;
                            break;
                        case 10:
                            i17 = i26;
                            unsafe2 = unsafe3;
                            if (i29 == 2) {
                                i22 = C4854e.a(bArr2, i17, aVar2);
                                unsafe2.putObject(obj, j10, aVar2.f55431c);
                                unsafe3 = unsafe2;
                                i23 = i33;
                                i24 = i14;
                                i21 = 0;
                            }
                            unsafe = unsafe2;
                            i16 = i17;
                            i12 = 0;
                            i18 = i27 == true ? 1 : 0;
                            i13 = i16;
                            i27 = i18;
                            break;
                        case 12:
                            i17 = i26;
                            unsafe2 = unsafe3;
                            if (i29 == 0) {
                                i22 = C4854e.k(bArr2, i17, aVar2);
                                unsafe2.putInt(obj, j10, aVar2.f55429a);
                                unsafe3 = unsafe2;
                                i23 = i33;
                                i24 = i14;
                                i21 = 0;
                            }
                            unsafe = unsafe2;
                            i16 = i17;
                            i12 = 0;
                            i18 = i27 == true ? 1 : 0;
                            i13 = i16;
                            i27 = i18;
                            break;
                        case 15:
                            i17 = i26;
                            unsafe2 = unsafe3;
                            if (i29 == 0) {
                                i22 = C4854e.k(bArr2, i17, aVar2);
                                unsafe2.putInt(obj, j10, AbstractC4858i.b(aVar2.f55429a));
                                unsafe3 = unsafe2;
                                i23 = i33;
                                i24 = i14;
                                i21 = 0;
                            }
                            unsafe = unsafe2;
                            i16 = i17;
                            i12 = 0;
                            i18 = i27 == true ? 1 : 0;
                            i13 = i16;
                            i27 = i18;
                            break;
                        case 16:
                            if (i29 != 0) {
                                i16 = i26;
                                unsafe = unsafe3;
                                i12 = 0;
                                i18 = i27 == true ? 1 : 0;
                                i13 = i16;
                                i27 = i18;
                            } else {
                                int iM2 = C4854e.m(bArr2, i26, aVar2);
                                unsafe3.putLong(obj, j10, AbstractC4858i.c(aVar2.f55430b));
                                unsafe3 = unsafe3;
                                i22 = iM2;
                                i23 = i33;
                                i24 = i14;
                                i21 = 0;
                            }
                            break;
                        default:
                            i16 = i26;
                            unsafe = unsafe3;
                            i18 = i27 == true ? 1 : 0;
                            i12 = 0;
                            i13 = i16;
                            i27 = i18;
                            break;
                    }
                    i20 = -1;
                } else {
                    i16 = i26;
                    i27 = i27 == true ? 1 : 0;
                    unsafe2 = unsafe3;
                    if (iR != 27) {
                        if (iR <= 49) {
                            unsafe = unsafe2;
                            i12 = 0;
                            iF = t9.I(obj, bArr, i16, i11, i27 == true ? 1 : 0, i14, i29, i33, i34, iR, j10, aVar);
                            i18 = i27 == true ? 1 : 0;
                            i14 = i14;
                            i33 = i33;
                            if (iF == i16) {
                                i13 = iF;
                                i27 = i18;
                            }
                        } else {
                            unsafe = unsafe2;
                            i12 = 0;
                            i18 = i27 == true ? 1 : 0;
                            if (iR == 50) {
                                if (i29 == 2) {
                                    E(obj, bArr, i16, i11, i33, j10, aVar);
                                    throw null;
                                }
                                i13 = i16;
                                i27 = i18;
                            } else {
                                i27 = i18 == true ? 1 : 0;
                                iF = F(obj, bArr, i16, i11, i27 == true ? 1 : 0, i14, i29, i34, iR, j10, i33, aVar);
                                if (iF == i16) {
                                    i13 = iF;
                                }
                            }
                        }
                        t9 = this;
                        i19 = i11;
                        aVar2 = aVar;
                        i22 = iF;
                        i23 = i33;
                        i24 = i14;
                        unsafe3 = unsafe;
                        i21 = i12;
                        i20 = -1;
                        bArr2 = bArr;
                    } else if (i29 == 2) {
                        C4873y.d dVarK = (C4873y.d) unsafe2.getObject(obj, j10);
                        if (!dVarK.j()) {
                            int size = dVarK.size();
                            dVarK = dVarK.k(size == 0 ? 10 : size * 2);
                            unsafe2.putObject(obj, j10, dVarK);
                        }
                        i22 = C4854e.f(t9.o(i33), i27 == true ? 1 : 0, bArr2, i16, i19, dVarK, aVar2);
                        bArr2 = bArr;
                        i19 = i11;
                        aVar2 = aVar;
                        unsafe3 = unsafe2;
                        i23 = i33;
                        i24 = i14;
                        i21 = 0;
                        i20 = -1;
                    } else {
                        unsafe = unsafe2;
                        i12 = 0;
                        i18 = i27;
                        i13 = i16;
                        i27 = i18;
                    }
                }
            }
            i22 = C4854e.i(i27 == true ? 1 : 0, bArr, i13, i11, p(obj), aVar);
            t9 = this;
            bArr2 = bArr;
            aVar2 = aVar;
            i19 = i11;
            i23 = i33;
            i24 = i14;
            unsafe3 = unsafe;
            i21 = i12;
            i20 = -1;
        }
        if (i22 != i19) {
            throw C4874z.e();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    public final int I(T t9, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, long j10, int i16, long j11, C4854e.a aVar) throws IOException {
        int iL;
        Unsafe unsafe = f55394r;
        C4873y.d dVarK = (C4873y.d) unsafe.getObject(t9, j11);
        if (!dVarK.j()) {
            int size = dVarK.size();
            dVarK = dVarK.k(size == 0 ? 10 : size * 2);
            unsafe.putObject(t9, j11, dVarK);
        }
        C4873y.d dVar = dVarK;
        switch (i16) {
            case 18:
            case 35:
                if (i14 == 2) {
                    C4862m c4862m = (C4862m) dVar;
                    int iK = C4854e.k(bArr, i10, aVar);
                    int i17 = aVar.f55429a + iK;
                    while (iK < i17) {
                        c4862m.e(Double.longBitsToDouble(C4854e.c(iK, bArr)));
                        iK += 8;
                    }
                    if (iK == i17) {
                        return iK;
                    }
                    throw C4874z.f();
                }
                if (i14 == 1) {
                    C4862m c4862m2 = (C4862m) dVar;
                    c4862m2.e(Double.longBitsToDouble(C4854e.c(i10, bArr)));
                    int i18 = i10 + 8;
                    while (i18 < i11) {
                        int iK2 = C4854e.k(bArr, i18, aVar);
                        if (i12 != aVar.f55429a) {
                            return i18;
                        }
                        c4862m2.e(Double.longBitsToDouble(C4854e.c(iK2, bArr)));
                        i18 = iK2 + 8;
                    }
                    return i18;
                }
                return i10;
            case 19:
            case 36:
                if (i14 == 2) {
                    C4869u c4869u = (C4869u) dVar;
                    int iK3 = C4854e.k(bArr, i10, aVar);
                    int i19 = aVar.f55429a + iK3;
                    while (iK3 < i19) {
                        c4869u.e(Float.intBitsToFloat(C4854e.b(iK3, bArr)));
                        iK3 += 4;
                    }
                    if (iK3 == i19) {
                        return iK3;
                    }
                    throw C4874z.f();
                }
                if (i14 == 5) {
                    C4869u c4869u2 = (C4869u) dVar;
                    c4869u2.e(Float.intBitsToFloat(C4854e.b(i10, bArr)));
                    int i20 = i10 + 4;
                    while (i20 < i11) {
                        int iK4 = C4854e.k(bArr, i20, aVar);
                        if (i12 != aVar.f55429a) {
                            return i20;
                        }
                        c4869u2.e(Float.intBitsToFloat(C4854e.b(iK4, bArr)));
                        i20 = iK4 + 4;
                    }
                    return i20;
                }
                return i10;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i14 == 2) {
                    G g10 = (G) dVar;
                    int iK5 = C4854e.k(bArr, i10, aVar);
                    int i21 = aVar.f55429a + iK5;
                    while (iK5 < i21) {
                        iK5 = C4854e.m(bArr, iK5, aVar);
                        g10.e(aVar.f55430b);
                    }
                    if (iK5 == i21) {
                        return iK5;
                    }
                    throw C4874z.f();
                }
                if (i14 == 0) {
                    G g11 = (G) dVar;
                    int iM = C4854e.m(bArr, i10, aVar);
                    g11.e(aVar.f55430b);
                    while (iM < i11) {
                        int iK6 = C4854e.k(bArr, iM, aVar);
                        if (i12 != aVar.f55429a) {
                            return iM;
                        }
                        iM = C4854e.m(bArr, iK6, aVar);
                        g11.e(aVar.f55430b);
                    }
                    return iM;
                }
                return i10;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i14 != 2) {
                    if (i14 == 0) {
                        return C4854e.l(i12, bArr, i10, i11, dVar, aVar);
                    }
                    return i10;
                }
                C4872x c4872x = (C4872x) dVar;
                int iK7 = C4854e.k(bArr, i10, aVar);
                int i22 = aVar.f55429a + iK7;
                while (iK7 < i22) {
                    iK7 = C4854e.k(bArr, iK7, aVar);
                    c4872x.e(aVar.f55429a);
                }
                if (iK7 == i22) {
                    return iK7;
                }
                throw C4874z.f();
            case 23:
            case 32:
            case 40:
            case 46:
                if (i14 == 2) {
                    G g12 = (G) dVar;
                    int iK8 = C4854e.k(bArr, i10, aVar);
                    int i23 = aVar.f55429a + iK8;
                    while (iK8 < i23) {
                        g12.e(C4854e.c(iK8, bArr));
                        iK8 += 8;
                    }
                    if (iK8 == i23) {
                        return iK8;
                    }
                    throw C4874z.f();
                }
                if (i14 == 1) {
                    G g13 = (G) dVar;
                    g13.e(C4854e.c(i10, bArr));
                    int i24 = i10 + 8;
                    while (i24 < i11) {
                        int iK9 = C4854e.k(bArr, i24, aVar);
                        if (i12 != aVar.f55429a) {
                            return i24;
                        }
                        g13.e(C4854e.c(iK9, bArr));
                        i24 = iK9 + 8;
                    }
                    return i24;
                }
                return i10;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i14 == 2) {
                    C4872x c4872x2 = (C4872x) dVar;
                    int iK10 = C4854e.k(bArr, i10, aVar);
                    int i25 = aVar.f55429a + iK10;
                    while (iK10 < i25) {
                        c4872x2.e(C4854e.b(iK10, bArr));
                        iK10 += 4;
                    }
                    if (iK10 == i25) {
                        return iK10;
                    }
                    throw C4874z.f();
                }
                if (i14 == 5) {
                    C4872x c4872x3 = (C4872x) dVar;
                    c4872x3.e(C4854e.b(i10, bArr));
                    int i26 = i10 + 4;
                    while (i26 < i11) {
                        int iK11 = C4854e.k(bArr, i26, aVar);
                        if (i12 != aVar.f55429a) {
                            return i26;
                        }
                        c4872x3.e(C4854e.b(iK11, bArr));
                        i26 = iK11 + 4;
                    }
                    return i26;
                }
                return i10;
            case 25:
            case 42:
                if (i14 == 2) {
                    C4855f c4855f = (C4855f) dVar;
                    int iK12 = C4854e.k(bArr, i10, aVar);
                    int i27 = aVar.f55429a + iK12;
                    while (iK12 < i27) {
                        iK12 = C4854e.m(bArr, iK12, aVar);
                        c4855f.e(aVar.f55430b != 0);
                    }
                    if (iK12 == i27) {
                        return iK12;
                    }
                    throw C4874z.f();
                }
                if (i14 == 0) {
                    C4855f c4855f2 = (C4855f) dVar;
                    int iM2 = C4854e.m(bArr, i10, aVar);
                    c4855f2.e(aVar.f55430b != 0);
                    while (iM2 < i11) {
                        int iK13 = C4854e.k(bArr, iM2, aVar);
                        if (i12 != aVar.f55429a) {
                            return iM2;
                        }
                        iM2 = C4854e.m(bArr, iK13, aVar);
                        c4855f2.e(aVar.f55430b != 0);
                    }
                    return iM2;
                }
                return i10;
            case 26:
                if (i14 == 2) {
                    if ((j10 & 536870912) == 0) {
                        int iK14 = C4854e.k(bArr, i10, aVar);
                        int i28 = aVar.f55429a;
                        if (i28 < 0) {
                            throw C4874z.d();
                        }
                        if (i28 == 0) {
                            dVar.add("");
                        } else {
                            dVar.add(new String(bArr, iK14, i28, C4873y.f55538a));
                            iK14 += i28;
                        }
                        while (iK14 < i11) {
                            int iK15 = C4854e.k(bArr, iK14, aVar);
                            if (i12 != aVar.f55429a) {
                                return iK14;
                            }
                            iK14 = C4854e.k(bArr, iK15, aVar);
                            int i29 = aVar.f55429a;
                            if (i29 < 0) {
                                throw C4874z.d();
                            }
                            if (i29 == 0) {
                                dVar.add("");
                            } else {
                                dVar.add(new String(bArr, iK14, i29, C4873y.f55538a));
                                iK14 += i29;
                            }
                        }
                        return iK14;
                    }
                    int iK16 = C4854e.k(bArr, i10, aVar);
                    int i30 = aVar.f55429a;
                    if (i30 < 0) {
                        throw C4874z.d();
                    }
                    if (i30 == 0) {
                        dVar.add("");
                    } else {
                        int i31 = iK16 + i30;
                        if (!q0.f55518a.c(bArr, iK16, i31)) {
                            throw C4874z.a();
                        }
                        dVar.add(new String(bArr, iK16, i30, C4873y.f55538a));
                        iK16 = i31;
                    }
                    while (iK16 < i11) {
                        int iK17 = C4854e.k(bArr, iK16, aVar);
                        if (i12 != aVar.f55429a) {
                            return iK16;
                        }
                        iK16 = C4854e.k(bArr, iK17, aVar);
                        int i32 = aVar.f55429a;
                        if (i32 < 0) {
                            throw C4874z.d();
                        }
                        if (i32 == 0) {
                            dVar.add("");
                        } else {
                            int i33 = iK16 + i32;
                            if (!q0.f55518a.c(bArr, iK16, i33)) {
                                throw C4874z.a();
                            }
                            dVar.add(new String(bArr, iK16, i32, C4873y.f55538a));
                            iK16 = i33;
                        }
                    }
                    return iK16;
                }
                return i10;
            case 27:
                if (i14 == 2) {
                    return C4854e.f(o(i15), i12, bArr, i10, i11, dVar, aVar);
                }
                return i10;
            case 28:
                if (i14 == 2) {
                    int iK18 = C4854e.k(bArr, i10, aVar);
                    int i34 = aVar.f55429a;
                    if (i34 < 0) {
                        throw C4874z.d();
                    }
                    if (i34 > bArr.length - iK18) {
                        throw C4874z.f();
                    }
                    if (i34 == 0) {
                        dVar.add(AbstractC4857h.f55442b);
                    } else {
                        dVar.add(AbstractC4857h.f(bArr, iK18, i34));
                        iK18 += i34;
                    }
                    while (iK18 < i11) {
                        int iK19 = C4854e.k(bArr, iK18, aVar);
                        if (i12 != aVar.f55429a) {
                            return iK18;
                        }
                        iK18 = C4854e.k(bArr, iK19, aVar);
                        int i35 = aVar.f55429a;
                        if (i35 < 0) {
                            throw C4874z.d();
                        }
                        if (i35 > bArr.length - iK18) {
                            throw C4874z.f();
                        }
                        if (i35 == 0) {
                            dVar.add(AbstractC4857h.f55442b);
                        } else {
                            dVar.add(AbstractC4857h.f(bArr, iK18, i35));
                            iK18 += i35;
                        }
                    }
                    return iK18;
                }
                return i10;
            case 30:
            case 44:
                if (i14 != 2) {
                    if (i14 == 0) {
                        iL = C4854e.l(i12, bArr, i10, i11, dVar, aVar);
                    }
                    return i10;
                }
                C4872x c4872x4 = (C4872x) dVar;
                iL = C4854e.k(bArr, i10, aVar);
                int i36 = aVar.f55429a + iL;
                while (iL < i36) {
                    iL = C4854e.k(bArr, iL, aVar);
                    c4872x4.e(aVar.f55429a);
                }
                if (iL != i36) {
                    throw C4874z.f();
                }
                AbstractC4871w abstractC4871w = (AbstractC4871w) t9;
                m0 m0Var = abstractC4871w.unknownFields;
                if (m0Var == m0.f55493f) {
                    m0Var = null;
                }
                m0 m0Var2 = (m0) g0.w(i13, dVar, m(i15), m0Var, this.f55407n);
                if (m0Var2 != null) {
                    abstractC4871w.unknownFields = m0Var2;
                }
                return iL;
            case 33:
            case 47:
                if (i14 == 2) {
                    C4872x c4872x5 = (C4872x) dVar;
                    int iK20 = C4854e.k(bArr, i10, aVar);
                    int i37 = aVar.f55429a + iK20;
                    while (iK20 < i37) {
                        iK20 = C4854e.k(bArr, iK20, aVar);
                        c4872x5.e(AbstractC4858i.b(aVar.f55429a));
                    }
                    if (iK20 == i37) {
                        return iK20;
                    }
                    throw C4874z.f();
                }
                if (i14 == 0) {
                    C4872x c4872x6 = (C4872x) dVar;
                    int iK21 = C4854e.k(bArr, i10, aVar);
                    c4872x6.e(AbstractC4858i.b(aVar.f55429a));
                    while (iK21 < i11) {
                        int iK22 = C4854e.k(bArr, iK21, aVar);
                        if (i12 != aVar.f55429a) {
                            return iK21;
                        }
                        iK21 = C4854e.k(bArr, iK22, aVar);
                        c4872x6.e(AbstractC4858i.b(aVar.f55429a));
                    }
                    return iK21;
                }
                return i10;
            case 34:
            case 48:
                if (i14 == 2) {
                    G g14 = (G) dVar;
                    int iK23 = C4854e.k(bArr, i10, aVar);
                    int i38 = aVar.f55429a + iK23;
                    while (iK23 < i38) {
                        iK23 = C4854e.m(bArr, iK23, aVar);
                        g14.e(AbstractC4858i.c(aVar.f55430b));
                    }
                    if (iK23 == i38) {
                        return iK23;
                    }
                    throw C4874z.f();
                }
                if (i14 == 0) {
                    G g15 = (G) dVar;
                    int iM3 = C4854e.m(bArr, i10, aVar);
                    g15.e(AbstractC4858i.c(aVar.f55430b));
                    while (iM3 < i11) {
                        int iK24 = C4854e.k(bArr, iM3, aVar);
                        if (i12 != aVar.f55429a) {
                            return iM3;
                        }
                        iM3 = C4854e.m(bArr, iK24, aVar);
                        g15.e(AbstractC4858i.c(aVar.f55430b));
                    }
                    return iM3;
                }
                return i10;
            case 49:
                if (i14 == 3) {
                    f0 f0VarO = o(i15);
                    int i39 = (i12 & (-8)) | 4;
                    int iD = C4854e.d(f0VarO, bArr, i10, i11, i39, aVar);
                    int i40 = i39;
                    dVar.add(aVar.f55431c);
                    while (iD < i11) {
                        int iK25 = C4854e.k(bArr, iD, aVar);
                        if (i12 != aVar.f55429a) {
                            return iD;
                        }
                        int i41 = i40;
                        iD = C4854e.d(f0VarO, bArr, iK25, i11, i41, aVar);
                        dVar.add(aVar.f55431c);
                        i40 = i41;
                    }
                    return iD;
                }
                return i10;
            default:
                return i10;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final <E> void J(Object obj, long j10, e0 e0Var, f0<E> f0Var, C4864o c4864o) throws IOException {
        e0Var.M(this.f55406m.c(j10, obj), f0Var, c4864o);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final <E> void K(Object obj, int i10, e0 e0Var, f0<E> f0Var, C4864o c4864o) throws IOException {
        e0Var.K(this.f55406m.c(i10 & 1048575, obj), f0Var, c4864o);
    }

    public final void L(Object obj, int i10, e0 e0Var) throws IOException {
        if ((536870912 & i10) != 0) {
            p0.o(i10 & 1048575, obj, e0Var.I());
        } else if (this.f55401g) {
            p0.o(i10 & 1048575, obj, e0Var.z());
        } else {
            p0.o(i10 & 1048575, obj, e0Var.o());
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void M(Object obj, int i10, e0 e0Var) throws IOException {
        boolean z10 = (536870912 & i10) != 0;
        F f10 = this.f55406m;
        if (z10) {
            e0Var.n(f10.c(i10 & 1048575, obj));
        } else {
            e0Var.B(f10.c(i10 & 1048575, obj));
        }
    }

    public final void O(int i10, Object obj) {
        if (this.f55402h) {
            return;
        }
        int i11 = this.f55395a[i10 + 2];
        long j10 = i11 & 1048575;
        p0.m(p0.f55511d.g(j10, obj) | (1 << (i11 >>> 20)), j10, obj);
    }

    public final void P(int i10, int i11, Object obj) {
        p0.m(i10, this.f55395a[i11 + 2] & 1048575, obj);
    }

    public final int Q(int i10, int i11) {
        int[] iArr = this.f55395a;
        int length = (iArr.length / 3) - 1;
        while (i11 <= length) {
            int i12 = (length + i11) >>> 1;
            int i13 = i12 * 3;
            int i14 = iArr[i13];
            if (i10 == i14) {
                return i13;
            }
            if (i10 < i14) {
                length = i12 - 1;
            } else {
                i11 = i12 + 1;
            }
        }
        return -1;
    }

    public final int S(int i10) {
        return this.f55395a[i10 + 1];
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    public final void T(T t9, t0 t0Var) throws IOException {
        Map.Entry entry;
        boolean z10;
        int i10;
        boolean z11 = this.f55400f;
        AbstractC4865p<?> abstractC4865p = this.f55408o;
        if (z11) {
            C4867s<T> c4867sC = abstractC4865p.c(t9);
            if (c4867sC.f55522a.isEmpty()) {
                entry = null;
            } else {
                entry = (Map.Entry) c4867sC.f().next();
            }
        } else {
            entry = null;
        }
        int[] iArr = this.f55395a;
        int length = iArr.length;
        Unsafe unsafe = f55394r;
        int i11 = -1;
        int i12 = 0;
        int i13 = 0;
        while (i12 < length) {
            int iS = S(i12);
            int i14 = iArr[i12];
            int iR = R(iS);
            if (this.f55402h || iR > 17) {
                z10 = true;
                i10 = 0;
            } else {
                int i15 = iArr[i12 + 2];
                z10 = true;
                int i16 = i15 & 1048575;
                if (i16 != i11) {
                    i13 = unsafe.getInt(t9, i16);
                    i11 = i16;
                }
                i10 = 1 << (i15 >>> 20);
            }
            if (entry != null) {
                abstractC4865p.a(entry);
                if (i14 >= 0) {
                    abstractC4865p.j(entry);
                    throw null;
                }
            }
            int i17 = i10;
            long j10 = iS & 1048575;
            switch (iR) {
                case 0:
                    if ((i17 & i13) != 0) {
                        ((C4861l) t0Var).c(i14, p0.f55511d.e(j10, t9));
                        continue;
                    }
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 1:
                    if ((i17 & i13) != 0) {
                        ((C4861l) t0Var).g(p0.f55511d.f(j10, t9), i14);
                    } else {
                        continue;
                    }
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 2:
                    if ((i17 & i13) != 0) {
                        ((C4861l) t0Var).j(i14, unsafe.getLong(t9, j10));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 3:
                    if ((i17 & i13) != 0) {
                        ((C4861l) t0Var).r(i14, unsafe.getLong(t9, j10));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 4:
                    if ((i17 & i13) != 0) {
                        ((C4861l) t0Var).i(i14, unsafe.getInt(t9, j10));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 5:
                    if ((i17 & i13) != 0) {
                        ((C4861l) t0Var).f(i14, unsafe.getLong(t9, j10));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 6:
                    if ((i17 & i13) != 0) {
                        ((C4861l) t0Var).e(i14, unsafe.getInt(t9, j10));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 7:
                    if ((i17 & i13) != 0) {
                        ((C4861l) t0Var).a(i14, p0.f55511d.c(j10, t9));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 8:
                    if ((i17 & i13) != 0) {
                        V(i14, unsafe.getObject(t9, j10), t0Var);
                    } else {
                        continue;
                    }
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 9:
                    if ((i17 & i13) != 0) {
                        ((C4861l) t0Var).k(i14, unsafe.getObject(t9, j10), o(i12));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 10:
                    if ((i17 & i13) != 0) {
                        ((C4861l) t0Var).b(i14, (AbstractC4857h) unsafe.getObject(t9, j10));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 11:
                    if ((i17 & i13) != 0) {
                        ((C4861l) t0Var).q(i14, unsafe.getInt(t9, j10));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 12:
                    if ((i17 & i13) != 0) {
                        ((C4861l) t0Var).d(i14, unsafe.getInt(t9, j10));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 13:
                    if ((i17 & i13) != 0) {
                        ((C4861l) t0Var).m(i14, unsafe.getInt(t9, j10));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 14:
                    if ((i17 & i13) != 0) {
                        ((C4861l) t0Var).n(i14, unsafe.getLong(t9, j10));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 15:
                    if ((i17 & i13) != 0) {
                        ((C4861l) t0Var).o(i14, unsafe.getInt(t9, j10));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 16:
                    if ((i17 & i13) != 0) {
                        ((C4861l) t0Var).p(i14, unsafe.getLong(t9, j10));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 17:
                    if ((i17 & i13) != 0) {
                        ((C4861l) t0Var).h(i14, unsafe.getObject(t9, j10), o(i12));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 18:
                    g0.D(iArr[i12], (List) unsafe.getObject(t9, j10), t0Var, false);
                    continue;
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 19:
                    g0.H(iArr[i12], (List) unsafe.getObject(t9, j10), t0Var, false);
                    continue;
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 20:
                    g0.K(iArr[i12], (List) unsafe.getObject(t9, j10), t0Var, false);
                    continue;
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 21:
                    g0.S(iArr[i12], (List) unsafe.getObject(t9, j10), t0Var, false);
                    continue;
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 22:
                    g0.J(iArr[i12], (List) unsafe.getObject(t9, j10), t0Var, false);
                    continue;
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 23:
                    g0.G(iArr[i12], (List) unsafe.getObject(t9, j10), t0Var, false);
                    continue;
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 24:
                    g0.F(iArr[i12], (List) unsafe.getObject(t9, j10), t0Var, false);
                    continue;
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 25:
                    g0.B(iArr[i12], (List) unsafe.getObject(t9, j10), t0Var, false);
                    continue;
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 26:
                    g0.Q(iArr[i12], (List) unsafe.getObject(t9, j10), t0Var);
                    break;
                case 27:
                    g0.L(iArr[i12], (List) unsafe.getObject(t9, j10), t0Var, o(i12));
                    break;
                case 28:
                    g0.C(iArr[i12], (List) unsafe.getObject(t9, j10), t0Var);
                    break;
                case 29:
                    g0.R(iArr[i12], (List) unsafe.getObject(t9, j10), t0Var, false);
                    continue;
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 30:
                    g0.E(iArr[i12], (List) unsafe.getObject(t9, j10), t0Var, false);
                    continue;
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 31:
                    g0.M(iArr[i12], (List) unsafe.getObject(t9, j10), t0Var, false);
                    continue;
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 32:
                    g0.N(iArr[i12], (List) unsafe.getObject(t9, j10), t0Var, false);
                    continue;
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 33:
                    g0.O(iArr[i12], (List) unsafe.getObject(t9, j10), t0Var, false);
                    continue;
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 34:
                    g0.P(iArr[i12], (List) unsafe.getObject(t9, j10), t0Var, false);
                    continue;
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 35:
                    g0.D(iArr[i12], (List) unsafe.getObject(t9, j10), t0Var, z10);
                    break;
                case 36:
                    g0.H(iArr[i12], (List) unsafe.getObject(t9, j10), t0Var, z10);
                    break;
                case 37:
                    g0.K(iArr[i12], (List) unsafe.getObject(t9, j10), t0Var, z10);
                    break;
                case 38:
                    g0.S(iArr[i12], (List) unsafe.getObject(t9, j10), t0Var, z10);
                    break;
                case 39:
                    g0.J(iArr[i12], (List) unsafe.getObject(t9, j10), t0Var, z10);
                    break;
                case 40:
                    g0.G(iArr[i12], (List) unsafe.getObject(t9, j10), t0Var, z10);
                    break;
                case 41:
                    g0.F(iArr[i12], (List) unsafe.getObject(t9, j10), t0Var, z10);
                    break;
                case 42:
                    g0.B(iArr[i12], (List) unsafe.getObject(t9, j10), t0Var, z10);
                    break;
                case 43:
                    g0.R(iArr[i12], (List) unsafe.getObject(t9, j10), t0Var, z10);
                    break;
                case 44:
                    g0.E(iArr[i12], (List) unsafe.getObject(t9, j10), t0Var, z10);
                    break;
                case 45:
                    g0.M(iArr[i12], (List) unsafe.getObject(t9, j10), t0Var, z10);
                    break;
                case 46:
                    g0.N(iArr[i12], (List) unsafe.getObject(t9, j10), t0Var, z10);
                    break;
                case 47:
                    g0.O(iArr[i12], (List) unsafe.getObject(t9, j10), t0Var, z10);
                    break;
                case 48:
                    g0.P(iArr[i12], (List) unsafe.getObject(t9, j10), t0Var, z10);
                    break;
                case 49:
                    g0.I(iArr[i12], (List) unsafe.getObject(t9, j10), t0Var, o(i12));
                    break;
                case 50:
                    U(t0Var, i14, unsafe.getObject(t9, j10), i12);
                    break;
                case 51:
                    if (t(i14, i12, t9)) {
                        ((C4861l) t0Var).c(i14, ((Double) p0.f55511d.i(j10, t9)).doubleValue());
                    }
                    break;
                case 52:
                    if (t(i14, i12, t9)) {
                        ((C4861l) t0Var).g(((Float) p0.f55511d.i(j10, t9)).floatValue(), i14);
                    }
                    break;
                case 53:
                    if (t(i14, i12, t9)) {
                        ((C4861l) t0Var).j(i14, D(j10, t9));
                    }
                    break;
                case 54:
                    if (t(i14, i12, t9)) {
                        ((C4861l) t0Var).r(i14, D(j10, t9));
                    }
                    break;
                case 55:
                    if (t(i14, i12, t9)) {
                        ((C4861l) t0Var).i(i14, C(j10, t9));
                    }
                    break;
                case 56:
                    if (t(i14, i12, t9)) {
                        ((C4861l) t0Var).f(i14, D(j10, t9));
                    }
                    break;
                case 57:
                    if (t(i14, i12, t9)) {
                        ((C4861l) t0Var).e(i14, C(j10, t9));
                    }
                    break;
                case 58:
                    if (t(i14, i12, t9)) {
                        ((C4861l) t0Var).a(i14, ((Boolean) p0.f55511d.i(j10, t9)).booleanValue());
                    }
                    break;
                case 59:
                    if (t(i14, i12, t9)) {
                        V(i14, unsafe.getObject(t9, j10), t0Var);
                    }
                    break;
                case 60:
                    if (t(i14, i12, t9)) {
                        ((C4861l) t0Var).k(i14, unsafe.getObject(t9, j10), o(i12));
                    }
                    break;
                case 61:
                    if (t(i14, i12, t9)) {
                        ((C4861l) t0Var).b(i14, (AbstractC4857h) unsafe.getObject(t9, j10));
                    }
                    break;
                case 62:
                    if (t(i14, i12, t9)) {
                        ((C4861l) t0Var).q(i14, C(j10, t9));
                    }
                    break;
                case 63:
                    if (t(i14, i12, t9)) {
                        ((C4861l) t0Var).d(i14, C(j10, t9));
                    }
                    break;
                case 64:
                    if (t(i14, i12, t9)) {
                        ((C4861l) t0Var).m(i14, C(j10, t9));
                    }
                    break;
                case 65:
                    if (t(i14, i12, t9)) {
                        ((C4861l) t0Var).n(i14, D(j10, t9));
                    }
                    break;
                case 66:
                    if (t(i14, i12, t9)) {
                        ((C4861l) t0Var).o(i14, C(j10, t9));
                    }
                    break;
                case 67:
                    if (t(i14, i12, t9)) {
                        ((C4861l) t0Var).p(i14, D(j10, t9));
                    }
                    break;
                case 68:
                    if (t(i14, i12, t9)) {
                        ((C4861l) t0Var).h(i14, unsafe.getObject(t9, j10), o(i12));
                    }
                    break;
            }
            i12 += 3;
            iArr = iArr;
        }
        if (entry != null) {
            abstractC4865p.j(entry);
            throw null;
        }
        l0<?, ?> l0Var = this.f55407n;
        l0Var.r(l0Var.g(t9), t0Var);
    }

    public final <K, V> void U(t0 t0Var, int i10, Object obj, int i11) throws IOException {
        if (obj != null) {
            Object objN = n(i11);
            K k10 = this.f55409p;
            k10.b(objN);
            J jD = k10.d(obj);
            AbstractC4860k.a aVar = ((C4861l) t0Var).f55490a;
            aVar.getClass();
            Iterator<Map.Entry<K, V>> it = jD.entrySet().iterator();
            if (it.hasNext()) {
                Map.Entry<K, V> next = it.next();
                aVar.H1(i10, 2);
                next.getKey();
                next.getValue();
                throw null;
            }
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final void a(T t9, byte[] bArr, int i10, int i11, C4854e.a aVar) throws IOException {
        if (this.f55402h) {
            H(t9, bArr, i10, i11, aVar);
        } else {
            G(t9, bArr, i10, i11, 0, aVar);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final void b(T t9) {
        int[] iArr;
        int i10;
        int i11 = this.f55404j;
        while (true) {
            iArr = this.f55403i;
            i10 = this.f55405k;
            if (i11 >= i10) {
                break;
            }
            long jS = S(iArr[i11]) & 1048575;
            Object objI = p0.f55511d.i(jS, t9);
            if (objI != null) {
                p0.o(jS, t9, this.f55409p.e(objI));
            }
            i11++;
        }
        int length = iArr.length;
        while (i10 < length) {
            this.f55406m.a(iArr[i10], t9);
            i10++;
        }
        this.f55407n.j(t9);
        if (this.f55400f) {
            this.f55408o.f(t9);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0049  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:61:0x00db  */
    /* JADX WARN: Code duplicated, block: B:63:0x00de  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x00f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x00f2 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final boolean c(T t9) {
        int i10;
        int iR;
        int i11 = -1;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            boolean zS = true;
            if (i12 >= this.f55404j) {
                if (this.f55400f) {
                    this.f55408o.c(t9).d();
                }
                return true;
            }
            int i14 = this.f55403i[i12];
            int[] iArr = this.f55395a;
            int i15 = iArr[i14];
            int iS = S(i14);
            boolean z10 = this.f55402h;
            if (z10) {
                i10 = 0;
            } else {
                int i16 = iArr[i14 + 2];
                int i17 = i16 & 1048575;
                i10 = 1 << (i16 >>> 20);
                if (i17 != i11) {
                    i13 = f55394r.getInt(t9, i17);
                    i11 = i17;
                }
            }
            if ((268435456 & iS) == 0) {
                iR = R(iS);
                if (iR != 9 || iR == 17) {
                    if (z10) {
                        zS = s(i14, t9);
                    } else if ((i10 & i13) == 0) {
                        zS = false;
                    }
                    if (zS) {
                        continue;
                    } else if (!o(i14).c(p0.f55511d.i(iS & 1048575, t9))) {
                    }
                    i12++;
                } else {
                    if (iR != 27) {
                        if (iR == 60 || iR == 68) {
                            if (!t(i15, i14, t9)) {
                                continue;
                            } else if (!o(i14).c(p0.f55511d.i(iS & 1048575, t9))) {
                            }
                        } else if (iR != 49) {
                            if (iR != 50) {
                                continue;
                            } else {
                                Object objI = p0.f55511d.i(iS & 1048575, t9);
                                K k10 = this.f55409p;
                                if (!k10.d(objI).isEmpty()) {
                                    k10.b(n(i14));
                                    throw null;
                                }
                            }
                        }
                        i12++;
                    }
                    List list = (List) p0.f55511d.i(iS & 1048575, t9);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        f0 f0VarO = o(i14);
                        for (int i18 = 0; i18 < list.size(); i18++) {
                            if (f0VarO.c(list.get(i18))) {
                            }
                        }
                    }
                    i12++;
                }
            } else {
                if (z10 ? s(i14, t9) : (i13 & i10) != 0) {
                    iR = R(iS);
                    if (iR != 9) {
                    }
                    if (z10) {
                        zS = s(i14, t9);
                    } else if ((i10 & i13) == 0) {
                        zS = false;
                    }
                    if (zS) {
                        continue;
                    } else if (!o(i14).c(p0.f55511d.i(iS & 1048575, t9))) {
                    }
                    i12++;
                }
            }
            return false;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final T d() {
        return (T) this.l.a(this.f55399e);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final void e(T t9, e0 e0Var, C4864o c4864o) throws IOException {
        c4864o.getClass();
        v(this.f55407n, this.f55408o, t9, e0Var, c4864o);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003d  */
    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final boolean f(AbstractC4871w abstractC4871w, AbstractC4871w abstractC4871w2) {
        int[] iArr = this.f55395a;
        int length = iArr.length;
        int i10 = 0;
        while (true) {
            boolean z10 = true;
            if (i10 < length) {
                int iS = S(i10);
                long j10 = iS & 1048575;
                switch (R(iS)) {
                    case 0:
                        if (!k(abstractC4871w, abstractC4871w2, i10)) {
                            z10 = false;
                        } else {
                            p0.e eVar = p0.f55511d;
                            if (Double.doubleToLongBits(eVar.e(j10, abstractC4871w)) != Double.doubleToLongBits(eVar.e(j10, abstractC4871w2))) {
                                z10 = false;
                            }
                        }
                        break;
                    case 1:
                        if (!k(abstractC4871w, abstractC4871w2, i10)) {
                            z10 = false;
                        } else {
                            p0.e eVar2 = p0.f55511d;
                            if (Float.floatToIntBits(eVar2.f(j10, abstractC4871w)) != Float.floatToIntBits(eVar2.f(j10, abstractC4871w2))) {
                                z10 = false;
                            }
                        }
                        break;
                    case 2:
                        if (!k(abstractC4871w, abstractC4871w2, i10)) {
                            z10 = false;
                        } else {
                            p0.e eVar3 = p0.f55511d;
                            if (eVar3.h(j10, abstractC4871w) != eVar3.h(j10, abstractC4871w2)) {
                                z10 = false;
                            }
                        }
                        break;
                    case 3:
                        if (!k(abstractC4871w, abstractC4871w2, i10)) {
                            z10 = false;
                        } else {
                            p0.e eVar4 = p0.f55511d;
                            if (eVar4.h(j10, abstractC4871w) != eVar4.h(j10, abstractC4871w2)) {
                                z10 = false;
                            }
                        }
                        break;
                    case 4:
                        if (!k(abstractC4871w, abstractC4871w2, i10)) {
                            z10 = false;
                        } else {
                            p0.e eVar5 = p0.f55511d;
                            if (eVar5.g(j10, abstractC4871w) != eVar5.g(j10, abstractC4871w2)) {
                                z10 = false;
                            }
                        }
                        break;
                    case 5:
                        if (!k(abstractC4871w, abstractC4871w2, i10)) {
                            z10 = false;
                        } else {
                            p0.e eVar6 = p0.f55511d;
                            if (eVar6.h(j10, abstractC4871w) != eVar6.h(j10, abstractC4871w2)) {
                                z10 = false;
                            }
                        }
                        break;
                    case 6:
                        if (!k(abstractC4871w, abstractC4871w2, i10)) {
                            z10 = false;
                        } else {
                            p0.e eVar7 = p0.f55511d;
                            if (eVar7.g(j10, abstractC4871w) != eVar7.g(j10, abstractC4871w2)) {
                                z10 = false;
                            }
                        }
                        break;
                    case 7:
                        if (!k(abstractC4871w, abstractC4871w2, i10)) {
                            z10 = false;
                        } else {
                            p0.e eVar8 = p0.f55511d;
                            if (eVar8.c(j10, abstractC4871w) != eVar8.c(j10, abstractC4871w2)) {
                                z10 = false;
                            }
                        }
                        break;
                    case 8:
                        if (!k(abstractC4871w, abstractC4871w2, i10)) {
                            z10 = false;
                        } else {
                            p0.e eVar9 = p0.f55511d;
                            if (!g0.z(eVar9.i(j10, abstractC4871w), eVar9.i(j10, abstractC4871w2))) {
                                z10 = false;
                            }
                        }
                        break;
                    case 9:
                        if (!k(abstractC4871w, abstractC4871w2, i10)) {
                            z10 = false;
                        } else {
                            p0.e eVar10 = p0.f55511d;
                            if (!g0.z(eVar10.i(j10, abstractC4871w), eVar10.i(j10, abstractC4871w2))) {
                                z10 = false;
                            }
                        }
                        break;
                    case 10:
                        if (!k(abstractC4871w, abstractC4871w2, i10)) {
                            z10 = false;
                        } else {
                            p0.e eVar11 = p0.f55511d;
                            if (!g0.z(eVar11.i(j10, abstractC4871w), eVar11.i(j10, abstractC4871w2))) {
                                z10 = false;
                            }
                        }
                        break;
                    case 11:
                        if (!k(abstractC4871w, abstractC4871w2, i10)) {
                            z10 = false;
                        } else {
                            p0.e eVar12 = p0.f55511d;
                            if (eVar12.g(j10, abstractC4871w) != eVar12.g(j10, abstractC4871w2)) {
                                z10 = false;
                            }
                        }
                        break;
                    case 12:
                        if (!k(abstractC4871w, abstractC4871w2, i10)) {
                            z10 = false;
                        } else {
                            p0.e eVar13 = p0.f55511d;
                            if (eVar13.g(j10, abstractC4871w) != eVar13.g(j10, abstractC4871w2)) {
                                z10 = false;
                            }
                        }
                        break;
                    case 13:
                        if (!k(abstractC4871w, abstractC4871w2, i10)) {
                            z10 = false;
                        } else {
                            p0.e eVar14 = p0.f55511d;
                            if (eVar14.g(j10, abstractC4871w) != eVar14.g(j10, abstractC4871w2)) {
                                z10 = false;
                            }
                        }
                        break;
                    case 14:
                        if (!k(abstractC4871w, abstractC4871w2, i10)) {
                            z10 = false;
                        } else {
                            p0.e eVar15 = p0.f55511d;
                            if (eVar15.h(j10, abstractC4871w) != eVar15.h(j10, abstractC4871w2)) {
                                z10 = false;
                            }
                        }
                        break;
                    case 15:
                        if (!k(abstractC4871w, abstractC4871w2, i10)) {
                            z10 = false;
                        } else {
                            p0.e eVar16 = p0.f55511d;
                            if (eVar16.g(j10, abstractC4871w) != eVar16.g(j10, abstractC4871w2)) {
                                z10 = false;
                            }
                        }
                        break;
                    case 16:
                        if (!k(abstractC4871w, abstractC4871w2, i10)) {
                            z10 = false;
                        } else {
                            p0.e eVar17 = p0.f55511d;
                            if (eVar17.h(j10, abstractC4871w) != eVar17.h(j10, abstractC4871w2)) {
                                z10 = false;
                            }
                        }
                        break;
                    case 17:
                        if (!k(abstractC4871w, abstractC4871w2, i10)) {
                            z10 = false;
                        } else {
                            p0.e eVar18 = p0.f55511d;
                            if (!g0.z(eVar18.i(j10, abstractC4871w), eVar18.i(j10, abstractC4871w2))) {
                                z10 = false;
                            }
                        }
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        p0.e eVar19 = p0.f55511d;
                        z10 = g0.z(eVar19.i(j10, abstractC4871w), eVar19.i(j10, abstractC4871w2));
                        break;
                    case 50:
                        p0.e eVar20 = p0.f55511d;
                        z10 = g0.z(eVar20.i(j10, abstractC4871w), eVar20.i(j10, abstractC4871w2));
                        break;
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                    case 60:
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                    case 68:
                        long j11 = iArr[i10 + 2] & 1048575;
                        p0.e eVar21 = p0.f55511d;
                        if (eVar21.g(j11, abstractC4871w) != eVar21.g(j11, abstractC4871w2) || !g0.z(eVar21.i(j10, abstractC4871w), eVar21.i(j10, abstractC4871w2))) {
                            z10 = false;
                        }
                        break;
                }
                if (z10) {
                    i10 += 3;
                }
            } else {
                l0<?, ?> l0Var = this.f55407n;
                if (l0Var.g(abstractC4871w).equals(l0Var.g(abstractC4871w2))) {
                    if (!this.f55400f) {
                        return true;
                    }
                    AbstractC4865p<?> abstractC4865p = this.f55408o;
                    return abstractC4865p.c(abstractC4871w).equals(abstractC4865p.c(abstractC4871w2));
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00e1 A[PHI: r3
      0x00e1: PHI (r3v32 int) = (r3v10 int), (r3v33 int) binds: [B:83:0x0216, B:41:0x00df] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final int g(AbstractC4871w abstractC4871w) {
        int i10;
        int iB;
        int i11;
        int[] iArr = this.f55395a;
        int length = iArr.length;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13 += 3) {
            int iS = S(i13);
            int i14 = iArr[i13];
            long j10 = 1048575 & iS;
            int i15 = 1237;
            int iHashCode = 37;
            switch (R(iS)) {
                case 0:
                    i10 = i12 * 53;
                    iB = C4873y.b(Double.doubleToLongBits(p0.f55511d.e(j10, abstractC4871w)));
                    i12 = iB + i10;
                    break;
                case 1:
                    i10 = i12 * 53;
                    iB = Float.floatToIntBits(p0.f55511d.f(j10, abstractC4871w));
                    i12 = iB + i10;
                    break;
                case 2:
                    i10 = i12 * 53;
                    iB = C4873y.b(p0.f55511d.h(j10, abstractC4871w));
                    i12 = iB + i10;
                    break;
                case 3:
                    i10 = i12 * 53;
                    iB = C4873y.b(p0.f55511d.h(j10, abstractC4871w));
                    i12 = iB + i10;
                    break;
                case 4:
                    i10 = i12 * 53;
                    iB = p0.f55511d.g(j10, abstractC4871w);
                    i12 = iB + i10;
                    break;
                case 5:
                    i10 = i12 * 53;
                    iB = C4873y.b(p0.f55511d.h(j10, abstractC4871w));
                    i12 = iB + i10;
                    break;
                case 6:
                    i10 = i12 * 53;
                    iB = p0.f55511d.g(j10, abstractC4871w);
                    i12 = iB + i10;
                    break;
                case 7:
                    i11 = i12 * 53;
                    boolean zC = p0.f55511d.c(j10, abstractC4871w);
                    Charset charset = C4873y.f55538a;
                    if (zC) {
                        i15 = 1231;
                    }
                    i12 = i15 + i11;
                    break;
                case 8:
                    i10 = i12 * 53;
                    iB = ((String) p0.f55511d.i(j10, abstractC4871w)).hashCode();
                    i12 = iB + i10;
                    break;
                case 9:
                    Object objI = p0.f55511d.i(j10, abstractC4871w);
                    if (objI != null) {
                        iHashCode = objI.hashCode();
                    }
                    i12 = (i12 * 53) + iHashCode;
                    break;
                case 10:
                    i10 = i12 * 53;
                    iB = p0.f55511d.i(j10, abstractC4871w).hashCode();
                    i12 = iB + i10;
                    break;
                case 11:
                    i10 = i12 * 53;
                    iB = p0.f55511d.g(j10, abstractC4871w);
                    i12 = iB + i10;
                    break;
                case 12:
                    i10 = i12 * 53;
                    iB = p0.f55511d.g(j10, abstractC4871w);
                    i12 = iB + i10;
                    break;
                case 13:
                    i10 = i12 * 53;
                    iB = p0.f55511d.g(j10, abstractC4871w);
                    i12 = iB + i10;
                    break;
                case 14:
                    i10 = i12 * 53;
                    iB = C4873y.b(p0.f55511d.h(j10, abstractC4871w));
                    i12 = iB + i10;
                    break;
                case 15:
                    i10 = i12 * 53;
                    iB = p0.f55511d.g(j10, abstractC4871w);
                    i12 = iB + i10;
                    break;
                case 16:
                    i10 = i12 * 53;
                    iB = C4873y.b(p0.f55511d.h(j10, abstractC4871w));
                    i12 = iB + i10;
                    break;
                case 17:
                    Object objI2 = p0.f55511d.i(j10, abstractC4871w);
                    if (objI2 != null) {
                        iHashCode = objI2.hashCode();
                    }
                    i12 = (i12 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i10 = i12 * 53;
                    iB = p0.f55511d.i(j10, abstractC4871w).hashCode();
                    i12 = iB + i10;
                    break;
                case 50:
                    i10 = i12 * 53;
                    iB = p0.f55511d.i(j10, abstractC4871w).hashCode();
                    i12 = iB + i10;
                    break;
                case 51:
                    if (t(i14, i13, abstractC4871w)) {
                        i10 = i12 * 53;
                        iB = C4873y.b(Double.doubleToLongBits(((Double) p0.f55511d.i(j10, abstractC4871w)).doubleValue()));
                        i12 = iB + i10;
                    }
                    break;
                case 52:
                    if (t(i14, i13, abstractC4871w)) {
                        i10 = i12 * 53;
                        iB = Float.floatToIntBits(((Float) p0.f55511d.i(j10, abstractC4871w)).floatValue());
                        i12 = iB + i10;
                    }
                    break;
                case 53:
                    if (t(i14, i13, abstractC4871w)) {
                        i10 = i12 * 53;
                        iB = C4873y.b(D(j10, abstractC4871w));
                        i12 = iB + i10;
                    }
                    break;
                case 54:
                    if (t(i14, i13, abstractC4871w)) {
                        i10 = i12 * 53;
                        iB = C4873y.b(D(j10, abstractC4871w));
                        i12 = iB + i10;
                    }
                    break;
                case 55:
                    if (t(i14, i13, abstractC4871w)) {
                        i10 = i12 * 53;
                        iB = C(j10, abstractC4871w);
                        i12 = iB + i10;
                    }
                    break;
                case 56:
                    if (t(i14, i13, abstractC4871w)) {
                        i10 = i12 * 53;
                        iB = C4873y.b(D(j10, abstractC4871w));
                        i12 = iB + i10;
                    }
                    break;
                case 57:
                    if (t(i14, i13, abstractC4871w)) {
                        i10 = i12 * 53;
                        iB = C(j10, abstractC4871w);
                        i12 = iB + i10;
                    }
                    break;
                case 58:
                    if (t(i14, i13, abstractC4871w)) {
                        i11 = i12 * 53;
                        boolean zBooleanValue = ((Boolean) p0.f55511d.i(j10, abstractC4871w)).booleanValue();
                        Charset charset2 = C4873y.f55538a;
                        if (zBooleanValue) {
                            i15 = 1231;
                        }
                        i12 = i15 + i11;
                    }
                    break;
                case 59:
                    if (t(i14, i13, abstractC4871w)) {
                        i10 = i12 * 53;
                        iB = ((String) p0.f55511d.i(j10, abstractC4871w)).hashCode();
                        i12 = iB + i10;
                    }
                    break;
                case 60:
                    if (t(i14, i13, abstractC4871w)) {
                        i10 = i12 * 53;
                        iB = p0.f55511d.i(j10, abstractC4871w).hashCode();
                        i12 = iB + i10;
                    }
                    break;
                case 61:
                    if (t(i14, i13, abstractC4871w)) {
                        i10 = i12 * 53;
                        iB = p0.f55511d.i(j10, abstractC4871w).hashCode();
                        i12 = iB + i10;
                    }
                    break;
                case 62:
                    if (t(i14, i13, abstractC4871w)) {
                        i10 = i12 * 53;
                        iB = C(j10, abstractC4871w);
                        i12 = iB + i10;
                    }
                    break;
                case 63:
                    if (t(i14, i13, abstractC4871w)) {
                        i10 = i12 * 53;
                        iB = C(j10, abstractC4871w);
                        i12 = iB + i10;
                    }
                    break;
                case 64:
                    if (t(i14, i13, abstractC4871w)) {
                        i10 = i12 * 53;
                        iB = C(j10, abstractC4871w);
                        i12 = iB + i10;
                    }
                    break;
                case 65:
                    if (t(i14, i13, abstractC4871w)) {
                        i10 = i12 * 53;
                        iB = C4873y.b(D(j10, abstractC4871w));
                        i12 = iB + i10;
                    }
                    break;
                case 66:
                    if (t(i14, i13, abstractC4871w)) {
                        i10 = i12 * 53;
                        iB = C(j10, abstractC4871w);
                        i12 = iB + i10;
                    }
                    break;
                case 67:
                    if (t(i14, i13, abstractC4871w)) {
                        i10 = i12 * 53;
                        iB = C4873y.b(D(j10, abstractC4871w));
                        i12 = iB + i10;
                    }
                    break;
                case 68:
                    if (t(i14, i13, abstractC4871w)) {
                        i10 = i12 * 53;
                        iB = p0.f55511d.i(j10, abstractC4871w).hashCode();
                        i12 = iB + i10;
                    }
                    break;
            }
        }
        int iHashCode2 = this.f55407n.g(abstractC4871w).hashCode() + (i12 * 53);
        if (!this.f55400f) {
            return iHashCode2;
        }
        return this.f55408o.c(abstractC4871w).f55522a.hashCode() + (iHashCode2 * 53);
    }

    /* JADX WARN: Code duplicated, block: B:184:0x059c  */
    /* JADX WARN: Code duplicated, block: B:19:0x006a  */
    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final void h(T t9, t0 t0Var) throws Throwable {
        Map.Entry entry;
        Throwable th2;
        int i10;
        Map.Entry entry2;
        Iterator it;
        C4861l c4861l = (C4861l) t0Var;
        c4861l.getClass();
        t0.a aVar = t0.a.ASCENDING;
        t0.a aVar2 = t0.a.DESCENDING;
        int[] iArr = this.f55395a;
        AbstractC4865p<?> abstractC4865p = this.f55408o;
        boolean z10 = this.f55400f;
        l0<?, ?> l0Var = this.f55407n;
        Throwable th3 = null;
        int i11 = 1048575;
        if (aVar == aVar2) {
            l0Var.r(l0Var.g(t9), t0Var);
            if (z10) {
                C4867s<T> c4867sC = abstractC4865p.c(t9);
                if (c4867sC.f55522a.isEmpty()) {
                    entry2 = null;
                } else {
                    boolean z11 = c4867sC.f55524c;
                    h0 h0Var = c4867sC.f55522a;
                    if (z11) {
                        if (h0Var.f55465g == null) {
                            h0Var.f55465g = new i0.b();
                        }
                        it = new B.b(h0Var.f55465g.iterator());
                    } else {
                        if (h0Var.f55465g == null) {
                            h0Var.f55465g = new i0.b();
                        }
                        it = h0Var.f55465g.iterator();
                    }
                    entry2 = (Map.Entry) it.next();
                }
            } else {
                entry2 = null;
            }
            for (int length = iArr.length - 3; length >= 0; length -= 3) {
                int iS = S(length);
                int i12 = iArr[length];
                if (entry2 != null) {
                    abstractC4865p.a(entry2);
                    if (i12 < 0) {
                        abstractC4865p.j(entry2);
                        throw null;
                    }
                }
                switch (R(iS)) {
                    case 0:
                        if (s(length, t9)) {
                            c4861l.c(i12, p0.f55511d.e(iS & 1048575, t9));
                        }
                        break;
                    case 1:
                        if (s(length, t9)) {
                            c4861l.g(p0.f55511d.f(iS & 1048575, t9), i12);
                        }
                        break;
                    case 2:
                        if (s(length, t9)) {
                            c4861l.j(i12, p0.f55511d.h(iS & 1048575, t9));
                        }
                        break;
                    case 3:
                        if (s(length, t9)) {
                            c4861l.r(i12, p0.f55511d.h(iS & 1048575, t9));
                        }
                        break;
                    case 4:
                        if (s(length, t9)) {
                            c4861l.i(i12, p0.f55511d.g(iS & 1048575, t9));
                        }
                        break;
                    case 5:
                        if (s(length, t9)) {
                            c4861l.f(i12, p0.f55511d.h(iS & 1048575, t9));
                        }
                        break;
                    case 6:
                        if (s(length, t9)) {
                            c4861l.e(i12, p0.f55511d.g(iS & 1048575, t9));
                        }
                        break;
                    case 7:
                        if (s(length, t9)) {
                            c4861l.a(i12, p0.f55511d.c(iS & 1048575, t9));
                        }
                        break;
                    case 8:
                        if (s(length, t9)) {
                            V(i12, p0.f55511d.i(iS & 1048575, t9), t0Var);
                        }
                        break;
                    case 9:
                        if (s(length, t9)) {
                            c4861l.k(i12, p0.f55511d.i(iS & 1048575, t9), o(length));
                        }
                        break;
                    case 10:
                        if (s(length, t9)) {
                            c4861l.b(i12, (AbstractC4857h) p0.f55511d.i(iS & 1048575, t9));
                        }
                        break;
                    case 11:
                        if (s(length, t9)) {
                            c4861l.q(i12, p0.f55511d.g(iS & 1048575, t9));
                        }
                        break;
                    case 12:
                        if (s(length, t9)) {
                            c4861l.d(i12, p0.f55511d.g(iS & 1048575, t9));
                        }
                        break;
                    case 13:
                        if (s(length, t9)) {
                            c4861l.m(i12, p0.f55511d.g(iS & 1048575, t9));
                        }
                        break;
                    case 14:
                        if (s(length, t9)) {
                            c4861l.n(i12, p0.f55511d.h(iS & 1048575, t9));
                        }
                        break;
                    case 15:
                        if (s(length, t9)) {
                            c4861l.o(i12, p0.f55511d.g(iS & 1048575, t9));
                        }
                        break;
                    case 16:
                        if (s(length, t9)) {
                            c4861l.p(i12, p0.f55511d.h(iS & 1048575, t9));
                        }
                        break;
                    case 17:
                        if (s(length, t9)) {
                            c4861l.h(i12, p0.f55511d.i(iS & 1048575, t9), o(length));
                        }
                        break;
                    case 18:
                        g0.D(iArr[length], (List) p0.f55511d.i(iS & 1048575, t9), t0Var, false);
                        break;
                    case 19:
                        g0.H(iArr[length], (List) p0.f55511d.i(iS & 1048575, t9), t0Var, false);
                        break;
                    case 20:
                        g0.K(iArr[length], (List) p0.f55511d.i(iS & 1048575, t9), t0Var, false);
                        break;
                    case 21:
                        g0.S(iArr[length], (List) p0.f55511d.i(iS & 1048575, t9), t0Var, false);
                        break;
                    case 22:
                        g0.J(iArr[length], (List) p0.f55511d.i(iS & 1048575, t9), t0Var, false);
                        break;
                    case 23:
                        g0.G(iArr[length], (List) p0.f55511d.i(iS & 1048575, t9), t0Var, false);
                        break;
                    case 24:
                        g0.F(iArr[length], (List) p0.f55511d.i(iS & 1048575, t9), t0Var, false);
                        break;
                    case 25:
                        g0.B(iArr[length], (List) p0.f55511d.i(iS & 1048575, t9), t0Var, false);
                        break;
                    case 26:
                        g0.Q(iArr[length], (List) p0.f55511d.i(iS & 1048575, t9), t0Var);
                        break;
                    case 27:
                        g0.L(iArr[length], (List) p0.f55511d.i(iS & 1048575, t9), t0Var, o(length));
                        break;
                    case 28:
                        g0.C(iArr[length], (List) p0.f55511d.i(iS & 1048575, t9), t0Var);
                        break;
                    case 29:
                        g0.R(iArr[length], (List) p0.f55511d.i(iS & 1048575, t9), t0Var, false);
                        break;
                    case 30:
                        g0.E(iArr[length], (List) p0.f55511d.i(iS & 1048575, t9), t0Var, false);
                        break;
                    case 31:
                        g0.M(iArr[length], (List) p0.f55511d.i(iS & 1048575, t9), t0Var, false);
                        break;
                    case 32:
                        g0.N(iArr[length], (List) p0.f55511d.i(iS & 1048575, t9), t0Var, false);
                        break;
                    case 33:
                        g0.O(iArr[length], (List) p0.f55511d.i(iS & 1048575, t9), t0Var, false);
                        break;
                    case 34:
                        g0.P(iArr[length], (List) p0.f55511d.i(iS & 1048575, t9), t0Var, false);
                        break;
                    case 35:
                        g0.D(iArr[length], (List) p0.f55511d.i(iS & 1048575, t9), t0Var, true);
                        break;
                    case 36:
                        g0.H(iArr[length], (List) p0.f55511d.i(iS & 1048575, t9), t0Var, true);
                        break;
                    case 37:
                        g0.K(iArr[length], (List) p0.f55511d.i(iS & 1048575, t9), t0Var, true);
                        break;
                    case 38:
                        g0.S(iArr[length], (List) p0.f55511d.i(iS & 1048575, t9), t0Var, true);
                        break;
                    case 39:
                        g0.J(iArr[length], (List) p0.f55511d.i(iS & 1048575, t9), t0Var, true);
                        break;
                    case 40:
                        g0.G(iArr[length], (List) p0.f55511d.i(iS & 1048575, t9), t0Var, true);
                        break;
                    case 41:
                        g0.F(iArr[length], (List) p0.f55511d.i(iS & 1048575, t9), t0Var, true);
                        break;
                    case 42:
                        g0.B(iArr[length], (List) p0.f55511d.i(iS & 1048575, t9), t0Var, true);
                        break;
                    case 43:
                        g0.R(iArr[length], (List) p0.f55511d.i(iS & 1048575, t9), t0Var, true);
                        break;
                    case 44:
                        g0.E(iArr[length], (List) p0.f55511d.i(iS & 1048575, t9), t0Var, true);
                        break;
                    case 45:
                        g0.M(iArr[length], (List) p0.f55511d.i(iS & 1048575, t9), t0Var, true);
                        break;
                    case 46:
                        g0.N(iArr[length], (List) p0.f55511d.i(iS & 1048575, t9), t0Var, true);
                        break;
                    case 47:
                        g0.O(iArr[length], (List) p0.f55511d.i(iS & 1048575, t9), t0Var, true);
                        break;
                    case 48:
                        g0.P(iArr[length], (List) p0.f55511d.i(iS & 1048575, t9), t0Var, true);
                        break;
                    case 49:
                        g0.I(iArr[length], (List) p0.f55511d.i(iS & 1048575, t9), t0Var, o(length));
                        break;
                    case 50:
                        U(t0Var, i12, p0.f55511d.i(iS & 1048575, t9), length);
                        break;
                    case 51:
                        if (t(i12, length, t9)) {
                            c4861l.c(i12, ((Double) p0.f55511d.i(iS & 1048575, t9)).doubleValue());
                        }
                        break;
                    case 52:
                        if (t(i12, length, t9)) {
                            c4861l.g(((Float) p0.f55511d.i(iS & 1048575, t9)).floatValue(), i12);
                        }
                        break;
                    case 53:
                        if (t(i12, length, t9)) {
                            c4861l.j(i12, D(iS & 1048575, t9));
                        }
                        break;
                    case 54:
                        if (t(i12, length, t9)) {
                            c4861l.r(i12, D(iS & 1048575, t9));
                        }
                        break;
                    case 55:
                        if (t(i12, length, t9)) {
                            c4861l.i(i12, C(iS & 1048575, t9));
                        }
                        break;
                    case 56:
                        if (t(i12, length, t9)) {
                            c4861l.f(i12, D(iS & 1048575, t9));
                        }
                        break;
                    case 57:
                        if (t(i12, length, t9)) {
                            c4861l.e(i12, C(iS & 1048575, t9));
                        }
                        break;
                    case 58:
                        if (t(i12, length, t9)) {
                            c4861l.a(i12, ((Boolean) p0.f55511d.i(iS & 1048575, t9)).booleanValue());
                        }
                        break;
                    case 59:
                        if (t(i12, length, t9)) {
                            V(i12, p0.f55511d.i(iS & 1048575, t9), t0Var);
                        }
                        break;
                    case 60:
                        if (t(i12, length, t9)) {
                            c4861l.k(i12, p0.f55511d.i(iS & 1048575, t9), o(length));
                        }
                        break;
                    case 61:
                        if (t(i12, length, t9)) {
                            c4861l.b(i12, (AbstractC4857h) p0.f55511d.i(iS & 1048575, t9));
                        }
                        break;
                    case 62:
                        if (t(i12, length, t9)) {
                            c4861l.q(i12, C(iS & 1048575, t9));
                        }
                        break;
                    case 63:
                        if (t(i12, length, t9)) {
                            c4861l.d(i12, C(iS & 1048575, t9));
                        }
                        break;
                    case 64:
                        if (t(i12, length, t9)) {
                            c4861l.m(i12, C(iS & 1048575, t9));
                        }
                        break;
                    case 65:
                        if (t(i12, length, t9)) {
                            c4861l.n(i12, D(iS & 1048575, t9));
                        }
                        break;
                    case 66:
                        if (t(i12, length, t9)) {
                            c4861l.o(i12, C(iS & 1048575, t9));
                        }
                        break;
                    case 67:
                        if (t(i12, length, t9)) {
                            c4861l.p(i12, D(iS & 1048575, t9));
                        }
                        break;
                    case 68:
                        if (t(i12, length, t9)) {
                            c4861l.h(i12, p0.f55511d.i(iS & 1048575, t9), o(length));
                        }
                        break;
                }
            }
            if (entry2 == null) {
                return;
            }
            abstractC4865p.j(entry2);
            throw null;
        }
        if (!this.f55402h) {
            T(t9, t0Var);
            return;
        }
        if (z10) {
            C4867s<T> c4867sC2 = abstractC4865p.c(t9);
            if (c4867sC2.f55522a.isEmpty()) {
                entry = null;
            } else {
                entry = (Map.Entry) c4867sC2.f().next();
            }
        } else {
            entry = null;
        }
        int length2 = iArr.length;
        int i13 = 0;
        while (i13 < length2) {
            int iS2 = S(i13);
            int i14 = iArr[i13];
            if (entry != null) {
                abstractC4865p.a(entry);
                if (i14 >= 0) {
                    abstractC4865p.j(entry);
                    throw th3;
                }
            }
            switch (R(iS2)) {
                case 0:
                    th2 = th3;
                    i10 = i11;
                    if (s(i13, t9)) {
                        c4861l.c(i14, p0.f55511d.e(iS2 & i10, t9));
                        continue;
                    }
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 1:
                    th2 = th3;
                    i10 = i11;
                    if (s(i13, t9)) {
                        c4861l.g(p0.f55511d.f(iS2 & i10, t9), i14);
                    } else {
                        continue;
                    }
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 2:
                    th2 = th3;
                    i10 = i11;
                    if (s(i13, t9)) {
                        c4861l.j(i14, p0.f55511d.h(iS2 & i10, t9));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 3:
                    th2 = th3;
                    i10 = i11;
                    if (s(i13, t9)) {
                        c4861l.r(i14, p0.f55511d.h(iS2 & i10, t9));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 4:
                    th2 = th3;
                    i10 = i11;
                    if (s(i13, t9)) {
                        c4861l.i(i14, p0.f55511d.g(iS2 & i10, t9));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 5:
                    th2 = th3;
                    i10 = i11;
                    if (s(i13, t9)) {
                        c4861l.f(i14, p0.f55511d.h(iS2 & i10, t9));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 6:
                    th2 = th3;
                    i10 = i11;
                    if (s(i13, t9)) {
                        c4861l.e(i14, p0.f55511d.g(iS2 & i10, t9));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 7:
                    th2 = th3;
                    i10 = i11;
                    if (s(i13, t9)) {
                        c4861l.a(i14, p0.f55511d.c(iS2 & i10, t9));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 8:
                    th2 = th3;
                    i10 = i11;
                    if (s(i13, t9)) {
                        V(i14, p0.f55511d.i(iS2 & i10, t9), t0Var);
                    } else {
                        continue;
                    }
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 9:
                    th2 = th3;
                    i10 = i11;
                    if (s(i13, t9)) {
                        c4861l.k(i14, p0.f55511d.i(iS2 & i10, t9), o(i13));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 10:
                    th2 = th3;
                    i10 = i11;
                    if (s(i13, t9)) {
                        c4861l.b(i14, (AbstractC4857h) p0.f55511d.i(iS2 & i10, t9));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 11:
                    th2 = th3;
                    i10 = i11;
                    if (s(i13, t9)) {
                        c4861l.q(i14, p0.f55511d.g(iS2 & i10, t9));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 12:
                    th2 = th3;
                    i10 = i11;
                    if (s(i13, t9)) {
                        c4861l.d(i14, p0.f55511d.g(iS2 & i10, t9));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 13:
                    th2 = th3;
                    i10 = i11;
                    if (s(i13, t9)) {
                        c4861l.m(i14, p0.f55511d.g(iS2 & i10, t9));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 14:
                    th2 = th3;
                    i10 = i11;
                    if (s(i13, t9)) {
                        c4861l.n(i14, p0.f55511d.h(iS2 & i10, t9));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 15:
                    th2 = th3;
                    i10 = i11;
                    if (s(i13, t9)) {
                        c4861l.o(i14, p0.f55511d.g(iS2 & i10, t9));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 16:
                    th2 = th3;
                    i10 = i11;
                    if (s(i13, t9)) {
                        c4861l.p(i14, p0.f55511d.h(iS2 & i10, t9));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 17:
                    th2 = th3;
                    i10 = i11;
                    if (s(i13, t9)) {
                        c4861l.h(i14, p0.f55511d.i(iS2 & i10, t9), o(i13));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 18:
                    th2 = th3;
                    i10 = i11;
                    g0.D(iArr[i13], (List) p0.f55511d.i(iS2 & i10, t9), t0Var, false);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 19:
                    th2 = th3;
                    i10 = i11;
                    g0.H(iArr[i13], (List) p0.f55511d.i(iS2 & i10, t9), t0Var, false);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 20:
                    th2 = th3;
                    i10 = i11;
                    g0.K(iArr[i13], (List) p0.f55511d.i(iS2 & i10, t9), t0Var, false);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 21:
                    th2 = th3;
                    i10 = i11;
                    g0.S(iArr[i13], (List) p0.f55511d.i(iS2 & i10, t9), t0Var, false);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 22:
                    th2 = th3;
                    i10 = i11;
                    g0.J(iArr[i13], (List) p0.f55511d.i(iS2 & i10, t9), t0Var, false);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 23:
                    th2 = th3;
                    i10 = i11;
                    g0.G(iArr[i13], (List) p0.f55511d.i(iS2 & i10, t9), t0Var, false);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 24:
                    th2 = th3;
                    i10 = i11;
                    g0.F(iArr[i13], (List) p0.f55511d.i(iS2 & i10, t9), t0Var, false);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 25:
                    th2 = th3;
                    i10 = i11;
                    g0.B(iArr[i13], (List) p0.f55511d.i(iS2 & i10, t9), t0Var, false);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 26:
                    th2 = th3;
                    i10 = i11;
                    g0.Q(iArr[i13], (List) p0.f55511d.i(iS2 & i10, t9), t0Var);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 27:
                    th2 = th3;
                    i10 = i11;
                    g0.L(iArr[i13], (List) p0.f55511d.i(iS2 & i10, t9), t0Var, o(i13));
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 28:
                    th2 = th3;
                    i10 = i11;
                    g0.C(iArr[i13], (List) p0.f55511d.i(iS2 & i10, t9), t0Var);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 29:
                    th2 = th3;
                    i10 = i11;
                    g0.R(iArr[i13], (List) p0.f55511d.i(iS2 & i10, t9), t0Var, false);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 30:
                    th2 = th3;
                    i10 = i11;
                    g0.E(iArr[i13], (List) p0.f55511d.i(iS2 & i10, t9), t0Var, false);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 31:
                    th2 = th3;
                    i10 = i11;
                    g0.M(iArr[i13], (List) p0.f55511d.i(iS2 & i10, t9), t0Var, false);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 32:
                    th2 = th3;
                    i10 = i11;
                    g0.N(iArr[i13], (List) p0.f55511d.i(iS2 & i10, t9), t0Var, false);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 33:
                    th2 = th3;
                    i10 = i11;
                    g0.O(iArr[i13], (List) p0.f55511d.i(iS2 & i10, t9), t0Var, false);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 34:
                    th2 = th3;
                    i10 = i11;
                    g0.P(iArr[i13], (List) p0.f55511d.i(iS2 & i10, t9), t0Var, false);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 35:
                    th2 = th3;
                    i10 = i11;
                    g0.D(iArr[i13], (List) p0.f55511d.i(iS2 & i10, t9), t0Var, true);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 36:
                    th2 = th3;
                    i10 = i11;
                    g0.H(iArr[i13], (List) p0.f55511d.i(iS2 & i10, t9), t0Var, true);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 37:
                    th2 = th3;
                    i10 = i11;
                    g0.K(iArr[i13], (List) p0.f55511d.i(iS2 & i10, t9), t0Var, true);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 38:
                    th2 = th3;
                    i10 = i11;
                    g0.S(iArr[i13], (List) p0.f55511d.i(iS2 & i10, t9), t0Var, true);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 39:
                    th2 = th3;
                    i10 = i11;
                    g0.J(iArr[i13], (List) p0.f55511d.i(iS2 & i10, t9), t0Var, true);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 40:
                    th2 = th3;
                    i10 = i11;
                    g0.G(iArr[i13], (List) p0.f55511d.i(iS2 & i10, t9), t0Var, true);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 41:
                    th2 = th3;
                    i10 = i11;
                    g0.F(iArr[i13], (List) p0.f55511d.i(iS2 & i10, t9), t0Var, true);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 42:
                    th2 = th3;
                    i10 = i11;
                    g0.B(iArr[i13], (List) p0.f55511d.i(iS2 & i10, t9), t0Var, true);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 43:
                    th2 = th3;
                    i10 = i11;
                    g0.R(iArr[i13], (List) p0.f55511d.i(iS2 & i10, t9), t0Var, true);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 44:
                    th2 = th3;
                    i10 = i11;
                    g0.E(iArr[i13], (List) p0.f55511d.i(iS2 & i10, t9), t0Var, true);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 45:
                    th2 = th3;
                    i10 = i11;
                    g0.M(iArr[i13], (List) p0.f55511d.i(iS2 & i10, t9), t0Var, true);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 46:
                    th2 = th3;
                    i10 = i11;
                    g0.N(iArr[i13], (List) p0.f55511d.i(iS2 & i10, t9), t0Var, true);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 47:
                    th2 = th3;
                    i10 = i11;
                    g0.O(iArr[i13], (List) p0.f55511d.i(iS2 & i10, t9), t0Var, true);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 48:
                    th2 = th3;
                    i10 = i11;
                    g0.P(iArr[i13], (List) p0.f55511d.i(iS2 & i10, t9), t0Var, true);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 49:
                    th2 = th3;
                    i10 = i11;
                    g0.I(iArr[i13], (List) p0.f55511d.i(iS2 & i10, t9), t0Var, o(i13));
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 50:
                    th2 = th3;
                    i10 = i11;
                    U(t0Var, i14, p0.f55511d.i(iS2 & i10, t9), i13);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 51:
                    th2 = th3;
                    i10 = i11;
                    if (t(i14, i13, t9)) {
                        c4861l.c(i14, ((Double) p0.f55511d.i(iS2 & i10, t9)).doubleValue());
                    } else {
                        continue;
                    }
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 52:
                    th2 = th3;
                    i10 = i11;
                    if (t(i14, i13, t9)) {
                        c4861l.g(((Float) p0.f55511d.i(iS2 & i10, t9)).floatValue(), i14);
                    } else {
                        continue;
                    }
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 53:
                    th2 = th3;
                    i10 = i11;
                    if (t(i14, i13, t9)) {
                        c4861l.j(i14, D(iS2 & i10, t9));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 54:
                    th2 = th3;
                    i10 = i11;
                    if (t(i14, i13, t9)) {
                        c4861l.r(i14, D(iS2 & i10, t9));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 55:
                    th2 = th3;
                    i10 = i11;
                    if (t(i14, i13, t9)) {
                        c4861l.i(i14, C(iS2 & i10, t9));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 56:
                    th2 = th3;
                    i10 = i11;
                    if (t(i14, i13, t9)) {
                        c4861l.f(i14, D(iS2 & i10, t9));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 57:
                    th2 = th3;
                    i10 = i11;
                    if (t(i14, i13, t9)) {
                        c4861l.e(i14, C(iS2 & i10, t9));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 58:
                    th2 = th3;
                    i10 = i11;
                    if (t(i14, i13, t9)) {
                        c4861l.a(i14, ((Boolean) p0.f55511d.i(iS2 & i10, t9)).booleanValue());
                    } else {
                        continue;
                    }
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 59:
                    th2 = th3;
                    i10 = i11;
                    if (t(i14, i13, t9)) {
                        V(i14, p0.f55511d.i(iS2 & i10, t9), t0Var);
                    } else {
                        continue;
                    }
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 60:
                    th2 = th3;
                    i10 = i11;
                    if (t(i14, i13, t9)) {
                        c4861l.k(i14, p0.f55511d.i(iS2 & i10, t9), o(i13));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 61:
                    th2 = th3;
                    i10 = i11;
                    if (t(i14, i13, t9)) {
                        c4861l.b(i14, (AbstractC4857h) p0.f55511d.i(iS2 & i10, t9));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 62:
                    th2 = th3;
                    i10 = i11;
                    if (t(i14, i13, t9)) {
                        c4861l.q(i14, C(iS2 & i10, t9));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 63:
                    th2 = th3;
                    i10 = i11;
                    if (t(i14, i13, t9)) {
                        c4861l.d(i14, C(iS2 & i10, t9));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 64:
                    th2 = th3;
                    i10 = i11;
                    if (t(i14, i13, t9)) {
                        c4861l.m(i14, C(iS2 & i10, t9));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 65:
                    th2 = th3;
                    i10 = i11;
                    if (t(i14, i13, t9)) {
                        c4861l.n(i14, D(iS2 & i10, t9));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 66:
                    th2 = th3;
                    i10 = i11;
                    if (t(i14, i13, t9)) {
                        c4861l.o(i14, C(iS2 & i10, t9));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 67:
                    th2 = th3;
                    i10 = i11;
                    if (t(i14, i13, t9)) {
                        c4861l.p(i14, D(iS2 & i10, t9));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 68:
                    if (t(i14, i13, t9)) {
                        th2 = th3;
                        i10 = i11;
                        c4861l.h(i14, p0.f55511d.i(iS2 & i11, t9), o(i13));
                    }
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
            }
            th2 = th3;
            i10 = i11;
            i13 += 3;
            th3 = th2;
            i11 = i10;
        }
        Throwable th4 = th3;
        if (entry != null) {
            abstractC4865p.j(entry);
            throw th4;
        }
        l0Var.r(l0Var.g(t9), t0Var);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final int i(AbstractC4850a abstractC4850a) {
        return this.f55402h ? r(abstractC4850a) : q(abstractC4850a);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x001f  */
    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final void j(AbstractC4871w abstractC4871w, AbstractC4871w abstractC4871w2) {
        AbstractC4871w abstractC4871w3;
        abstractC4871w2.getClass();
        int i10 = 0;
        while (true) {
            int[] iArr = this.f55395a;
            if (i10 >= iArr.length) {
                AbstractC4871w abstractC4871w4 = abstractC4871w;
                Class<?> cls = g0.f55438a;
                l0<?, ?> l0Var = this.f55407n;
                l0Var.o(abstractC4871w4, l0Var.k(l0Var.g(abstractC4871w4), l0Var.g(abstractC4871w2)));
                if (this.f55400f) {
                    g0.y(this.f55408o, abstractC4871w4, abstractC4871w2);
                    return;
                }
                return;
            }
            int iS = S(i10);
            long j10 = 1048575 & iS;
            int i11 = iArr[i10];
            switch (R(iS)) {
                case 0:
                    if (!s(i10, abstractC4871w2)) {
                        abstractC4871w3 = abstractC4871w;
                    } else {
                        p0.e eVar = p0.f55511d;
                        abstractC4871w3 = abstractC4871w;
                        eVar.m(abstractC4871w3, j10, eVar.e(j10, abstractC4871w2));
                        O(i10, abstractC4871w3);
                    }
                    break;
                case 1:
                    if (s(i10, abstractC4871w2)) {
                        p0.e eVar2 = p0.f55511d;
                        eVar2.n(abstractC4871w, j10, eVar2.f(j10, abstractC4871w2));
                        O(i10, abstractC4871w);
                    }
                    abstractC4871w3 = abstractC4871w;
                    break;
                case 2:
                    if (s(i10, abstractC4871w2)) {
                        p0.n(abstractC4871w, j10, p0.f55511d.h(j10, abstractC4871w2));
                        O(i10, abstractC4871w);
                    }
                    abstractC4871w3 = abstractC4871w;
                    break;
                case 3:
                    if (s(i10, abstractC4871w2)) {
                        p0.n(abstractC4871w, j10, p0.f55511d.h(j10, abstractC4871w2));
                        O(i10, abstractC4871w);
                    }
                    abstractC4871w3 = abstractC4871w;
                    break;
                case 4:
                    if (s(i10, abstractC4871w2)) {
                        p0.m(p0.f55511d.g(j10, abstractC4871w2), j10, abstractC4871w);
                        O(i10, abstractC4871w);
                    }
                    abstractC4871w3 = abstractC4871w;
                    break;
                case 5:
                    if (s(i10, abstractC4871w2)) {
                        p0.n(abstractC4871w, j10, p0.f55511d.h(j10, abstractC4871w2));
                        O(i10, abstractC4871w);
                    }
                    abstractC4871w3 = abstractC4871w;
                    break;
                case 6:
                    if (s(i10, abstractC4871w2)) {
                        p0.m(p0.f55511d.g(j10, abstractC4871w2), j10, abstractC4871w);
                        O(i10, abstractC4871w);
                    }
                    abstractC4871w3 = abstractC4871w;
                    break;
                case 7:
                    if (s(i10, abstractC4871w2)) {
                        p0.e eVar3 = p0.f55511d;
                        eVar3.k(eVar3.c(j10, abstractC4871w2), j10, abstractC4871w);
                        O(i10, abstractC4871w);
                    }
                    abstractC4871w3 = abstractC4871w;
                    break;
                case 8:
                    if (s(i10, abstractC4871w2)) {
                        p0.o(j10, abstractC4871w, p0.f55511d.i(j10, abstractC4871w2));
                        O(i10, abstractC4871w);
                    }
                    abstractC4871w3 = abstractC4871w;
                    break;
                case 9:
                    x(abstractC4871w, abstractC4871w2, i10);
                    abstractC4871w3 = abstractC4871w;
                    break;
                case 10:
                    if (s(i10, abstractC4871w2)) {
                        p0.o(j10, abstractC4871w, p0.f55511d.i(j10, abstractC4871w2));
                        O(i10, abstractC4871w);
                    }
                    abstractC4871w3 = abstractC4871w;
                    break;
                case 11:
                    if (s(i10, abstractC4871w2)) {
                        p0.m(p0.f55511d.g(j10, abstractC4871w2), j10, abstractC4871w);
                        O(i10, abstractC4871w);
                    }
                    abstractC4871w3 = abstractC4871w;
                    break;
                case 12:
                    if (s(i10, abstractC4871w2)) {
                        p0.m(p0.f55511d.g(j10, abstractC4871w2), j10, abstractC4871w);
                        O(i10, abstractC4871w);
                    }
                    abstractC4871w3 = abstractC4871w;
                    break;
                case 13:
                    if (s(i10, abstractC4871w2)) {
                        p0.m(p0.f55511d.g(j10, abstractC4871w2), j10, abstractC4871w);
                        O(i10, abstractC4871w);
                    }
                    abstractC4871w3 = abstractC4871w;
                    break;
                case 14:
                    if (s(i10, abstractC4871w2)) {
                        p0.n(abstractC4871w, j10, p0.f55511d.h(j10, abstractC4871w2));
                        O(i10, abstractC4871w);
                    }
                    abstractC4871w3 = abstractC4871w;
                    break;
                case 15:
                    if (s(i10, abstractC4871w2)) {
                        p0.m(p0.f55511d.g(j10, abstractC4871w2), j10, abstractC4871w);
                        O(i10, abstractC4871w);
                    }
                    abstractC4871w3 = abstractC4871w;
                    break;
                case 16:
                    if (s(i10, abstractC4871w2)) {
                        p0.n(abstractC4871w, j10, p0.f55511d.h(j10, abstractC4871w2));
                        O(i10, abstractC4871w);
                    }
                    abstractC4871w3 = abstractC4871w;
                    break;
                case 17:
                    x(abstractC4871w, abstractC4871w2, i10);
                    abstractC4871w3 = abstractC4871w;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.f55406m.b(abstractC4871w, abstractC4871w2, j10);
                    abstractC4871w3 = abstractC4871w;
                    break;
                case 50:
                    Class<?> cls2 = g0.f55438a;
                    p0.e eVar4 = p0.f55511d;
                    p0.o(j10, abstractC4871w, this.f55409p.a(eVar4.i(j10, abstractC4871w), eVar4.i(j10, abstractC4871w2)));
                    abstractC4871w3 = abstractC4871w;
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (t(i11, i10, abstractC4871w2)) {
                        p0.o(j10, abstractC4871w, p0.f55511d.i(j10, abstractC4871w2));
                        P(i11, i10, abstractC4871w);
                    }
                    abstractC4871w3 = abstractC4871w;
                    break;
                case 60:
                    y(abstractC4871w, abstractC4871w2, i10);
                    abstractC4871w3 = abstractC4871w;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (t(i11, i10, abstractC4871w2)) {
                        p0.o(j10, abstractC4871w, p0.f55511d.i(j10, abstractC4871w2));
                        P(i11, i10, abstractC4871w);
                    }
                    abstractC4871w3 = abstractC4871w;
                    break;
                case 68:
                    y(abstractC4871w, abstractC4871w2, i10);
                    abstractC4871w3 = abstractC4871w;
                    break;
                default:
                    abstractC4871w3 = abstractC4871w;
                    break;
            }
            i10 += 3;
            abstractC4871w = abstractC4871w3;
        }
    }

    public final boolean k(AbstractC4871w abstractC4871w, AbstractC4871w abstractC4871w2, int i10) {
        return s(i10, abstractC4871w) == s(i10, abstractC4871w2);
    }

    public final void l(Object obj, int i10, Object obj2, l0 l0Var) {
        C4873y.c cVarM;
        int i11 = this.f55395a[i10];
        Object objI = p0.f55511d.i(S(i10) & 1048575, obj);
        if (objI == null || (cVarM = m(i10)) == null) {
            return;
        }
        K k10 = this.f55409p;
        J jC = k10.c(objI);
        k10.b(n(i10));
        for (Map.Entry entry : jC.entrySet()) {
            ((Integer) entry.getValue()).getClass();
            if (!cVarM.a()) {
                if (obj2 == null) {
                    l0Var.m();
                }
                entry.getKey();
                entry.getValue();
                throw null;
            }
        }
    }

    public final C4873y.c m(int i10) {
        return (C4873y.c) this.f55396b[J3.J.b(i10, 3, 2, 1)];
    }

    public final Object n(int i10) {
        return this.f55396b[(i10 / 3) * 2];
    }

    public final f0 o(int i10) {
        int i11 = (i10 / 3) * 2;
        Object[] objArr = this.f55396b;
        f0 f0Var = (f0) objArr[i11];
        if (f0Var != null) {
            return f0Var;
        }
        f0<T> f0VarA = b0.f55416c.a((Class) objArr[i11 + 1]);
        objArr[i11] = f0VarA;
        return f0VarA;
    }

    public final int q(AbstractC4850a abstractC4850a) {
        int i10;
        int iQ1;
        int iU1;
        int iQ2;
        int iM1;
        int iK1;
        int iQ3;
        int iO1;
        int iH1;
        int iQ4;
        int iL1;
        Unsafe unsafe = f55394r;
        int i11 = -1;
        int i12 = 0;
        int iA = 0;
        int i13 = 0;
        while (true) {
            int[] iArr = this.f55395a;
            if (i12 < iArr.length) {
                int iS = S(i12);
                int i14 = iArr[i12];
                int iR = R(iS);
                if (iR <= 17) {
                    int i15 = iArr[i12 + 2];
                    int i16 = i15 & 1048575;
                    i10 = 1 << (i15 >>> 20);
                    if (i16 != i11) {
                        i13 = unsafe.getInt(abstractC4850a, i16);
                        i11 = i16;
                    }
                } else {
                    i10 = 0;
                }
                long j10 = iS & 1048575;
                switch (iR) {
                    case 0:
                        if ((i10 & i13) != 0) {
                            iA = A3.f.a(i14, 8, iA);
                        }
                        break;
                    case 1:
                        if ((i13 & i10) != 0) {
                            iA = A3.f.a(i14, 4, iA);
                        }
                        break;
                    case 2:
                        if ((i13 & i10) != 0) {
                            long j11 = unsafe.getLong(abstractC4850a, j10);
                            iQ1 = AbstractC4860k.q1(i14);
                            iU1 = AbstractC4860k.u1(j11);
                            iQ4 = iU1 + iQ1;
                            iA += iQ4;
                        }
                        break;
                    case 3:
                        if ((i13 & i10) != 0) {
                            long j12 = unsafe.getLong(abstractC4850a, j10);
                            iQ1 = AbstractC4860k.q1(i14);
                            iU1 = AbstractC4860k.u1(j12);
                            iQ4 = iU1 + iQ1;
                            iA += iQ4;
                        }
                        break;
                    case 4:
                        if ((i13 & i10) != 0) {
                            int i17 = unsafe.getInt(abstractC4850a, j10);
                            iQ2 = AbstractC4860k.q1(i14);
                            iM1 = AbstractC4860k.m1(i17);
                            iK1 = iM1 + iQ2;
                            iA += iK1;
                        }
                        break;
                    case 5:
                        if ((i13 & i10) != 0) {
                            iK1 = AbstractC4860k.k1(i14);
                            iA += iK1;
                        }
                        break;
                    case 6:
                        if ((i13 & i10) != 0) {
                            iK1 = AbstractC4860k.j1(i14);
                            iA += iK1;
                        }
                        break;
                    case 7:
                        if ((i13 & i10) != 0) {
                            iA = A3.f.a(i14, 1, iA);
                        }
                        break;
                    case 8:
                        if ((i13 & i10) != 0) {
                            Object object = unsafe.getObject(abstractC4850a, j10);
                            if (object instanceof AbstractC4857h) {
                                iH1 = AbstractC4860k.h1(i14, (AbstractC4857h) object);
                            } else {
                                iQ3 = AbstractC4860k.q1(i14);
                                iO1 = AbstractC4860k.o1((String) object);
                                iH1 = iO1 + iQ3;
                            }
                            iA = iH1 + iA;
                        }
                        break;
                    case 9:
                        if ((i13 & i10) != 0) {
                            iK1 = g0.l(i14, unsafe.getObject(abstractC4850a, j10), o(i12));
                            iA += iK1;
                        }
                        break;
                    case 10:
                        if ((i13 & i10) != 0) {
                            iK1 = AbstractC4860k.h1(i14, (AbstractC4857h) unsafe.getObject(abstractC4850a, j10));
                            iA += iK1;
                        }
                        break;
                    case 11:
                        if ((i13 & i10) != 0) {
                            iK1 = AbstractC4860k.r1(i14, unsafe.getInt(abstractC4850a, j10));
                            iA += iK1;
                        }
                        break;
                    case 12:
                        if ((i13 & i10) != 0) {
                            int i18 = unsafe.getInt(abstractC4850a, j10);
                            iQ2 = AbstractC4860k.q1(i14);
                            iM1 = AbstractC4860k.m1(i18);
                            iK1 = iM1 + iQ2;
                            iA += iK1;
                        }
                        break;
                    case 13:
                        if ((i13 & i10) != 0) {
                            iA = A3.f.a(i14, 4, iA);
                        }
                        break;
                    case 14:
                        if ((i10 & i13) != 0) {
                            iA = A3.f.a(i14, 8, iA);
                        }
                        break;
                    case 15:
                        if ((i13 & i10) != 0) {
                            int i19 = unsafe.getInt(abstractC4850a, j10);
                            iQ2 = AbstractC4860k.q1(i14);
                            iM1 = AbstractC4860k.t1((i19 >> 31) ^ (i19 << 1));
                            iK1 = iM1 + iQ2;
                            iA += iK1;
                        }
                        break;
                    case 16:
                        if ((i13 & i10) != 0) {
                            long j13 = unsafe.getLong(abstractC4850a, j10);
                            iQ1 = AbstractC4860k.q1(i14);
                            iU1 = AbstractC4860k.u1((j13 >> 63) ^ (j13 << 1));
                            iQ4 = iU1 + iQ1;
                            iA += iQ4;
                        }
                        break;
                    case 17:
                        if ((i13 & i10) != 0) {
                            iK1 = AbstractC4860k.l1(i14, (P) unsafe.getObject(abstractC4850a, j10), o(i12));
                            iA += iK1;
                        }
                        break;
                    case 18:
                        iK1 = g0.f(i14, (List) unsafe.getObject(abstractC4850a, j10));
                        iA += iK1;
                        break;
                    case 19:
                        iK1 = g0.d(i14, (List) unsafe.getObject(abstractC4850a, j10));
                        iA += iK1;
                        break;
                    case 20:
                        iK1 = g0.j(i14, (List) unsafe.getObject(abstractC4850a, j10));
                        iA += iK1;
                        break;
                    case 21:
                        iK1 = g0.u(i14, (List) unsafe.getObject(abstractC4850a, j10));
                        iA += iK1;
                        break;
                    case 22:
                        iK1 = g0.h(i14, (List) unsafe.getObject(abstractC4850a, j10));
                        iA += iK1;
                        break;
                    case 23:
                        iK1 = g0.f(i14, (List) unsafe.getObject(abstractC4850a, j10));
                        iA += iK1;
                        break;
                    case 24:
                        iK1 = g0.d(i14, (List) unsafe.getObject(abstractC4850a, j10));
                        iA += iK1;
                        break;
                    case 25:
                        List list = (List) unsafe.getObject(abstractC4850a, j10);
                        Class<?> cls = g0.f55438a;
                        int size = list.size();
                        iQ4 = size == 0 ? 0 : (AbstractC4860k.q1(i14) + 1) * size;
                        iA += iQ4;
                        break;
                    case 26:
                        iK1 = g0.r(i14, (List) unsafe.getObject(abstractC4850a, j10));
                        iA += iK1;
                        break;
                    case 27:
                        iK1 = g0.m(i14, (List) unsafe.getObject(abstractC4850a, j10), o(i12));
                        iA += iK1;
                        break;
                    case 28:
                        iK1 = g0.a(i14, (List) unsafe.getObject(abstractC4850a, j10));
                        iA += iK1;
                        break;
                    case 29:
                        iK1 = g0.s(i14, (List) unsafe.getObject(abstractC4850a, j10));
                        iA += iK1;
                        break;
                    case 30:
                        iK1 = g0.b(i14, (List) unsafe.getObject(abstractC4850a, j10));
                        iA += iK1;
                        break;
                    case 31:
                        iK1 = g0.d(i14, (List) unsafe.getObject(abstractC4850a, j10));
                        iA += iK1;
                        break;
                    case 32:
                        iK1 = g0.f(i14, (List) unsafe.getObject(abstractC4850a, j10));
                        iA += iK1;
                        break;
                    case 33:
                        iK1 = g0.n(i14, (List) unsafe.getObject(abstractC4850a, j10));
                        iA += iK1;
                        break;
                    case 34:
                        iK1 = g0.p(i14, (List) unsafe.getObject(abstractC4850a, j10));
                        iA += iK1;
                        break;
                    case 35:
                        int iG = g0.g((List) unsafe.getObject(abstractC4850a, j10));
                        if (iG > 0) {
                            iA = Hd.a.a(iG, AbstractC4860k.q1(i14), iG, iA);
                        }
                        break;
                    case 36:
                        int iE = g0.e((List) unsafe.getObject(abstractC4850a, j10));
                        if (iE > 0) {
                            iA = Hd.a.a(iE, AbstractC4860k.q1(i14), iE, iA);
                        }
                        break;
                    case 37:
                        int iK = g0.k((List) unsafe.getObject(abstractC4850a, j10));
                        if (iK > 0) {
                            iA = Hd.a.a(iK, AbstractC4860k.q1(i14), iK, iA);
                        }
                        break;
                    case 38:
                        int iV = g0.v((List) unsafe.getObject(abstractC4850a, j10));
                        if (iV > 0) {
                            iA = Hd.a.a(iV, AbstractC4860k.q1(i14), iV, iA);
                        }
                        break;
                    case 39:
                        int i20 = g0.i((List) unsafe.getObject(abstractC4850a, j10));
                        if (i20 > 0) {
                            iA = Hd.a.a(i20, AbstractC4860k.q1(i14), i20, iA);
                        }
                        break;
                    case 40:
                        int iG2 = g0.g((List) unsafe.getObject(abstractC4850a, j10));
                        if (iG2 > 0) {
                            iA = Hd.a.a(iG2, AbstractC4860k.q1(i14), iG2, iA);
                        }
                        break;
                    case 41:
                        int iE2 = g0.e((List) unsafe.getObject(abstractC4850a, j10));
                        if (iE2 > 0) {
                            iA = Hd.a.a(iE2, AbstractC4860k.q1(i14), iE2, iA);
                        }
                        break;
                    case 42:
                        List list2 = (List) unsafe.getObject(abstractC4850a, j10);
                        Class<?> cls2 = g0.f55438a;
                        int size2 = list2.size();
                        if (size2 > 0) {
                            iA = Hd.a.a(size2, AbstractC4860k.q1(i14), size2, iA);
                        }
                        break;
                    case 43:
                        int iT = g0.t((List) unsafe.getObject(abstractC4850a, j10));
                        if (iT > 0) {
                            iA = Hd.a.a(iT, AbstractC4860k.q1(i14), iT, iA);
                        }
                        break;
                    case 44:
                        int iC = g0.c((List) unsafe.getObject(abstractC4850a, j10));
                        if (iC > 0) {
                            iA = Hd.a.a(iC, AbstractC4860k.q1(i14), iC, iA);
                        }
                        break;
                    case 45:
                        int iE3 = g0.e((List) unsafe.getObject(abstractC4850a, j10));
                        if (iE3 > 0) {
                            iA = Hd.a.a(iE3, AbstractC4860k.q1(i14), iE3, iA);
                        }
                        break;
                    case 46:
                        int iG3 = g0.g((List) unsafe.getObject(abstractC4850a, j10));
                        if (iG3 > 0) {
                            iA = Hd.a.a(iG3, AbstractC4860k.q1(i14), iG3, iA);
                        }
                        break;
                    case 47:
                        int iO = g0.o((List) unsafe.getObject(abstractC4850a, j10));
                        if (iO > 0) {
                            iA = Hd.a.a(iO, AbstractC4860k.q1(i14), iO, iA);
                        }
                        break;
                    case 48:
                        int iQ = g0.q((List) unsafe.getObject(abstractC4850a, j10));
                        if (iQ > 0) {
                            iA = Hd.a.a(iQ, AbstractC4860k.q1(i14), iQ, iA);
                        }
                        break;
                    case 49:
                        List list3 = (List) unsafe.getObject(abstractC4850a, j10);
                        f0 f0VarO = o(i12);
                        Class<?> cls3 = g0.f55438a;
                        int size3 = list3.size();
                        if (size3 == 0) {
                            iL1 = 0;
                        } else {
                            iL1 = 0;
                            for (int i21 = 0; i21 < size3; i21++) {
                                iL1 += AbstractC4860k.l1(i14, (P) list3.get(i21), f0VarO);
                            }
                        }
                        iA += iL1;
                        break;
                    case 50:
                        iK1 = this.f55409p.f(unsafe.getObject(abstractC4850a, j10), i14, n(i12));
                        iA += iK1;
                        break;
                    case 51:
                        if (t(i14, i12, abstractC4850a)) {
                            iA = A3.f.a(i14, 8, iA);
                        }
                        break;
                    case 52:
                        if (t(i14, i12, abstractC4850a)) {
                            iA = A3.f.a(i14, 4, iA);
                        }
                        break;
                    case 53:
                        if (t(i14, i12, abstractC4850a)) {
                            long jD = D(j10, abstractC4850a);
                            iQ1 = AbstractC4860k.q1(i14);
                            iU1 = AbstractC4860k.u1(jD);
                            iQ4 = iU1 + iQ1;
                            iA += iQ4;
                        }
                        break;
                    case 54:
                        if (t(i14, i12, abstractC4850a)) {
                            long jD2 = D(j10, abstractC4850a);
                            iQ1 = AbstractC4860k.q1(i14);
                            iU1 = AbstractC4860k.u1(jD2);
                            iQ4 = iU1 + iQ1;
                            iA += iQ4;
                        }
                        break;
                    case 55:
                        if (t(i14, i12, abstractC4850a)) {
                            int iC2 = C(j10, abstractC4850a);
                            iQ2 = AbstractC4860k.q1(i14);
                            iM1 = AbstractC4860k.m1(iC2);
                            iK1 = iM1 + iQ2;
                            iA += iK1;
                        }
                        break;
                    case 56:
                        if (t(i14, i12, abstractC4850a)) {
                            iK1 = AbstractC4860k.k1(i14);
                            iA += iK1;
                        }
                        break;
                    case 57:
                        if (t(i14, i12, abstractC4850a)) {
                            iK1 = AbstractC4860k.j1(i14);
                            iA += iK1;
                        }
                        break;
                    case 58:
                        if (t(i14, i12, abstractC4850a)) {
                            iA = A3.f.a(i14, 1, iA);
                        }
                        break;
                    case 59:
                        if (t(i14, i12, abstractC4850a)) {
                            Object object2 = unsafe.getObject(abstractC4850a, j10);
                            if (object2 instanceof AbstractC4857h) {
                                iH1 = AbstractC4860k.h1(i14, (AbstractC4857h) object2);
                            } else {
                                iQ3 = AbstractC4860k.q1(i14);
                                iO1 = AbstractC4860k.o1((String) object2);
                                iH1 = iO1 + iQ3;
                            }
                            iA = iH1 + iA;
                        }
                        break;
                    case 60:
                        if (t(i14, i12, abstractC4850a)) {
                            iK1 = g0.l(i14, unsafe.getObject(abstractC4850a, j10), o(i12));
                            iA += iK1;
                        }
                        break;
                    case 61:
                        if (t(i14, i12, abstractC4850a)) {
                            iK1 = AbstractC4860k.h1(i14, (AbstractC4857h) unsafe.getObject(abstractC4850a, j10));
                            iA += iK1;
                        }
                        break;
                    case 62:
                        if (t(i14, i12, abstractC4850a)) {
                            iK1 = AbstractC4860k.r1(i14, C(j10, abstractC4850a));
                            iA += iK1;
                        }
                        break;
                    case 63:
                        if (t(i14, i12, abstractC4850a)) {
                            int iC3 = C(j10, abstractC4850a);
                            iQ2 = AbstractC4860k.q1(i14);
                            iM1 = AbstractC4860k.m1(iC3);
                            iK1 = iM1 + iQ2;
                            iA += iK1;
                        }
                        break;
                    case 64:
                        if (t(i14, i12, abstractC4850a)) {
                            iA = A3.f.a(i14, 4, iA);
                        }
                        break;
                    case 65:
                        if (t(i14, i12, abstractC4850a)) {
                            iA = A3.f.a(i14, 8, iA);
                        }
                        break;
                    case 66:
                        if (t(i14, i12, abstractC4850a)) {
                            int iC4 = C(j10, abstractC4850a);
                            iQ2 = AbstractC4860k.q1(i14);
                            iM1 = AbstractC4860k.t1((iC4 >> 31) ^ (iC4 << 1));
                            iK1 = iM1 + iQ2;
                            iA += iK1;
                        }
                        break;
                    case 67:
                        if (t(i14, i12, abstractC4850a)) {
                            long jD3 = D(j10, abstractC4850a);
                            iQ1 = AbstractC4860k.q1(i14);
                            iU1 = AbstractC4860k.u1((jD3 >> 63) ^ (jD3 << 1));
                            iQ4 = iU1 + iQ1;
                            iA += iQ4;
                        }
                        break;
                    case 68:
                        if (t(i14, i12, abstractC4850a)) {
                            iK1 = AbstractC4860k.l1(i14, (P) unsafe.getObject(abstractC4850a, j10), o(i12));
                            iA += iK1;
                        }
                        break;
                }
                i12 += 3;
            } else {
                l0<?, ?> l0Var = this.f55407n;
                int iH = l0Var.h(l0Var.g(abstractC4850a)) + iA;
                if (!this.f55400f) {
                    return iH;
                }
                C4867s<T> c4867sC = this.f55408o.c(abstractC4850a);
                int i22 = 0;
                int iB = 0;
                while (true) {
                    h0 h0Var = c4867sC.f55522a;
                    if (i22 >= h0Var.f55460b.size()) {
                        for (Map.Entry<Object, Object> entry : h0Var.d()) {
                            iB += C4867s.b((C4867s.b) entry.getKey(), entry.getValue());
                        }
                        return iH + iB;
                    }
                    Map.Entry<Object, Object> entryC = h0Var.c(i22);
                    iB += C4867s.b((C4867s.b) entryC.getKey(), entryC.getValue());
                    i22++;
                }
            }
        }
    }

    public final int r(AbstractC4850a abstractC4850a) {
        int iQ1;
        int iU1;
        int iQ2;
        int iM1;
        int iK1;
        int iQ3;
        int iO1;
        int iH1;
        int iQ4;
        int iU2;
        int iL1;
        Unsafe unsafe = f55394r;
        int i10 = 0;
        int iA = 0;
        while (true) {
            int[] iArr = this.f55395a;
            if (i10 >= iArr.length) {
                l0<?, ?> l0Var = this.f55407n;
                return l0Var.h(l0Var.g(abstractC4850a)) + iA;
            }
            int iS = S(i10);
            int iR = R(iS);
            int i11 = iArr[i10];
            long j10 = iS & 1048575;
            if (iR >= EnumC4868t.DOUBLE_LIST_PACKED.a() && iR <= EnumC4868t.SINT64_LIST_PACKED.a()) {
                int i12 = iArr[i10 + 2];
            }
            switch (iR) {
                case 0:
                    if (s(i10, abstractC4850a)) {
                        iA = A3.f.a(i11, 8, iA);
                    }
                    break;
                case 1:
                    if (s(i10, abstractC4850a)) {
                        iA = A3.f.a(i11, 4, iA);
                    }
                    break;
                case 2:
                    if (s(i10, abstractC4850a)) {
                        long jH = p0.f55511d.h(j10, abstractC4850a);
                        iQ1 = AbstractC4860k.q1(i11);
                        iU1 = AbstractC4860k.u1(jH);
                        iK1 = iU1 + iQ1;
                        iA += iK1;
                    }
                    break;
                case 3:
                    if (s(i10, abstractC4850a)) {
                        long jH2 = p0.f55511d.h(j10, abstractC4850a);
                        iQ1 = AbstractC4860k.q1(i11);
                        iU1 = AbstractC4860k.u1(jH2);
                        iK1 = iU1 + iQ1;
                        iA += iK1;
                    }
                    break;
                case 4:
                    if (s(i10, abstractC4850a)) {
                        int iG = p0.f55511d.g(j10, abstractC4850a);
                        iQ2 = AbstractC4860k.q1(i11);
                        iM1 = AbstractC4860k.m1(iG);
                        iK1 = iM1 + iQ2;
                        iA += iK1;
                    }
                    break;
                case 5:
                    if (s(i10, abstractC4850a)) {
                        iK1 = AbstractC4860k.k1(i11);
                        iA += iK1;
                    }
                    break;
                case 6:
                    if (s(i10, abstractC4850a)) {
                        iK1 = AbstractC4860k.j1(i11);
                        iA += iK1;
                    }
                    break;
                case 7:
                    if (s(i10, abstractC4850a)) {
                        iA = A3.f.a(i11, 1, iA);
                    }
                    break;
                case 8:
                    if (s(i10, abstractC4850a)) {
                        Object objI = p0.f55511d.i(j10, abstractC4850a);
                        if (objI instanceof AbstractC4857h) {
                            iH1 = AbstractC4860k.h1(i11, (AbstractC4857h) objI);
                        } else {
                            iQ3 = AbstractC4860k.q1(i11);
                            iO1 = AbstractC4860k.o1((String) objI);
                            iH1 = iO1 + iQ3;
                        }
                        iA = iH1 + iA;
                    }
                    break;
                case 9:
                    if (s(i10, abstractC4850a)) {
                        iK1 = g0.l(i11, p0.f55511d.i(j10, abstractC4850a), o(i10));
                        iA += iK1;
                    }
                    break;
                case 10:
                    if (s(i10, abstractC4850a)) {
                        iK1 = AbstractC4860k.h1(i11, (AbstractC4857h) p0.f55511d.i(j10, abstractC4850a));
                        iA += iK1;
                    }
                    break;
                case 11:
                    if (s(i10, abstractC4850a)) {
                        iK1 = AbstractC4860k.r1(i11, p0.f55511d.g(j10, abstractC4850a));
                        iA += iK1;
                    }
                    break;
                case 12:
                    if (s(i10, abstractC4850a)) {
                        int iG2 = p0.f55511d.g(j10, abstractC4850a);
                        iQ2 = AbstractC4860k.q1(i11);
                        iM1 = AbstractC4860k.m1(iG2);
                        iK1 = iM1 + iQ2;
                        iA += iK1;
                    }
                    break;
                case 13:
                    if (s(i10, abstractC4850a)) {
                        iA = A3.f.a(i11, 4, iA);
                    }
                    break;
                case 14:
                    if (s(i10, abstractC4850a)) {
                        iA = A3.f.a(i11, 8, iA);
                    }
                    break;
                case 15:
                    if (s(i10, abstractC4850a)) {
                        int iG3 = p0.f55511d.g(j10, abstractC4850a);
                        iQ2 = AbstractC4860k.q1(i11);
                        iM1 = AbstractC4860k.t1((iG3 >> 31) ^ (iG3 << 1));
                        iK1 = iM1 + iQ2;
                        iA += iK1;
                    }
                    break;
                case 16:
                    if (s(i10, abstractC4850a)) {
                        long jH3 = p0.f55511d.h(j10, abstractC4850a);
                        iQ4 = AbstractC4860k.q1(i11);
                        iU2 = AbstractC4860k.u1((jH3 >> 63) ^ (jH3 << 1));
                        iK1 = iU2 + iQ4;
                        iA += iK1;
                    }
                    break;
                case 17:
                    if (s(i10, abstractC4850a)) {
                        iK1 = AbstractC4860k.l1(i11, (P) p0.f55511d.i(j10, abstractC4850a), o(i10));
                        iA += iK1;
                    }
                    break;
                case 18:
                    iK1 = g0.f(i11, u(abstractC4850a, j10));
                    iA += iK1;
                    break;
                case 19:
                    iK1 = g0.d(i11, u(abstractC4850a, j10));
                    iA += iK1;
                    break;
                case 20:
                    iK1 = g0.j(i11, u(abstractC4850a, j10));
                    iA += iK1;
                    break;
                case 21:
                    iK1 = g0.u(i11, u(abstractC4850a, j10));
                    iA += iK1;
                    break;
                case 22:
                    iK1 = g0.h(i11, u(abstractC4850a, j10));
                    iA += iK1;
                    break;
                case 23:
                    iK1 = g0.f(i11, u(abstractC4850a, j10));
                    iA += iK1;
                    break;
                case 24:
                    iK1 = g0.d(i11, u(abstractC4850a, j10));
                    iA += iK1;
                    break;
                case 25:
                    List listU = u(abstractC4850a, j10);
                    Class<?> cls = g0.f55438a;
                    int size = listU.size();
                    iA += size == 0 ? 0 : (AbstractC4860k.q1(i11) + 1) * size;
                    break;
                case 26:
                    iK1 = g0.r(i11, u(abstractC4850a, j10));
                    iA += iK1;
                    break;
                case 27:
                    iK1 = g0.m(i11, u(abstractC4850a, j10), o(i10));
                    iA += iK1;
                    break;
                case 28:
                    iK1 = g0.a(i11, u(abstractC4850a, j10));
                    iA += iK1;
                    break;
                case 29:
                    iK1 = g0.s(i11, u(abstractC4850a, j10));
                    iA += iK1;
                    break;
                case 30:
                    iK1 = g0.b(i11, u(abstractC4850a, j10));
                    iA += iK1;
                    break;
                case 31:
                    iK1 = g0.d(i11, u(abstractC4850a, j10));
                    iA += iK1;
                    break;
                case 32:
                    iK1 = g0.f(i11, u(abstractC4850a, j10));
                    iA += iK1;
                    break;
                case 33:
                    iK1 = g0.n(i11, u(abstractC4850a, j10));
                    iA += iK1;
                    break;
                case 34:
                    iK1 = g0.p(i11, u(abstractC4850a, j10));
                    iA += iK1;
                    break;
                case 35:
                    int iG4 = g0.g((List) unsafe.getObject(abstractC4850a, j10));
                    if (iG4 > 0) {
                        iA = Hd.a.a(iG4, AbstractC4860k.q1(i11), iG4, iA);
                    }
                    break;
                case 36:
                    int iE = g0.e((List) unsafe.getObject(abstractC4850a, j10));
                    if (iE > 0) {
                        iA = Hd.a.a(iE, AbstractC4860k.q1(i11), iE, iA);
                    }
                    break;
                case 37:
                    int iK = g0.k((List) unsafe.getObject(abstractC4850a, j10));
                    if (iK > 0) {
                        iA = Hd.a.a(iK, AbstractC4860k.q1(i11), iK, iA);
                    }
                    break;
                case 38:
                    int iV = g0.v((List) unsafe.getObject(abstractC4850a, j10));
                    if (iV > 0) {
                        iA = Hd.a.a(iV, AbstractC4860k.q1(i11), iV, iA);
                    }
                    break;
                case 39:
                    int i13 = g0.i((List) unsafe.getObject(abstractC4850a, j10));
                    if (i13 > 0) {
                        iA = Hd.a.a(i13, AbstractC4860k.q1(i11), i13, iA);
                    }
                    break;
                case 40:
                    int iG5 = g0.g((List) unsafe.getObject(abstractC4850a, j10));
                    if (iG5 > 0) {
                        iA = Hd.a.a(iG5, AbstractC4860k.q1(i11), iG5, iA);
                    }
                    break;
                case 41:
                    int iE2 = g0.e((List) unsafe.getObject(abstractC4850a, j10));
                    if (iE2 > 0) {
                        iA = Hd.a.a(iE2, AbstractC4860k.q1(i11), iE2, iA);
                    }
                    break;
                case 42:
                    List list = (List) unsafe.getObject(abstractC4850a, j10);
                    Class<?> cls2 = g0.f55438a;
                    int size2 = list.size();
                    if (size2 > 0) {
                        iA = Hd.a.a(size2, AbstractC4860k.q1(i11), size2, iA);
                    }
                    break;
                case 43:
                    int iT = g0.t((List) unsafe.getObject(abstractC4850a, j10));
                    if (iT > 0) {
                        iA = Hd.a.a(iT, AbstractC4860k.q1(i11), iT, iA);
                    }
                    break;
                case 44:
                    int iC = g0.c((List) unsafe.getObject(abstractC4850a, j10));
                    if (iC > 0) {
                        iA = Hd.a.a(iC, AbstractC4860k.q1(i11), iC, iA);
                    }
                    break;
                case 45:
                    int iE3 = g0.e((List) unsafe.getObject(abstractC4850a, j10));
                    if (iE3 > 0) {
                        iA = Hd.a.a(iE3, AbstractC4860k.q1(i11), iE3, iA);
                    }
                    break;
                case 46:
                    int iG6 = g0.g((List) unsafe.getObject(abstractC4850a, j10));
                    if (iG6 > 0) {
                        iA = Hd.a.a(iG6, AbstractC4860k.q1(i11), iG6, iA);
                    }
                    break;
                case 47:
                    int iO = g0.o((List) unsafe.getObject(abstractC4850a, j10));
                    if (iO > 0) {
                        iA = Hd.a.a(iO, AbstractC4860k.q1(i11), iO, iA);
                    }
                    break;
                case 48:
                    int iQ = g0.q((List) unsafe.getObject(abstractC4850a, j10));
                    if (iQ > 0) {
                        iA = Hd.a.a(iQ, AbstractC4860k.q1(i11), iQ, iA);
                    }
                    break;
                case 49:
                    List listU2 = u(abstractC4850a, j10);
                    f0 f0VarO = o(i10);
                    Class<?> cls3 = g0.f55438a;
                    int size3 = listU2.size();
                    if (size3 == 0) {
                        iL1 = 0;
                    } else {
                        iL1 = 0;
                        for (int i14 = 0; i14 < size3; i14++) {
                            iL1 += AbstractC4860k.l1(i11, (P) listU2.get(i14), f0VarO);
                        }
                    }
                    iA += iL1;
                    break;
                case 50:
                    iK1 = this.f55409p.f(p0.f55511d.i(j10, abstractC4850a), i11, n(i10));
                    iA += iK1;
                    break;
                case 51:
                    if (t(i11, i10, abstractC4850a)) {
                        iA = A3.f.a(i11, 8, iA);
                    }
                    break;
                case 52:
                    if (t(i11, i10, abstractC4850a)) {
                        iA = A3.f.a(i11, 4, iA);
                    }
                    break;
                case 53:
                    if (t(i11, i10, abstractC4850a)) {
                        long jD = D(j10, abstractC4850a);
                        iQ1 = AbstractC4860k.q1(i11);
                        iU1 = AbstractC4860k.u1(jD);
                        iK1 = iU1 + iQ1;
                        iA += iK1;
                    }
                    break;
                case 54:
                    if (t(i11, i10, abstractC4850a)) {
                        long jD2 = D(j10, abstractC4850a);
                        iQ1 = AbstractC4860k.q1(i11);
                        iU1 = AbstractC4860k.u1(jD2);
                        iK1 = iU1 + iQ1;
                        iA += iK1;
                    }
                    break;
                case 55:
                    if (t(i11, i10, abstractC4850a)) {
                        int iC2 = C(j10, abstractC4850a);
                        iQ2 = AbstractC4860k.q1(i11);
                        iM1 = AbstractC4860k.m1(iC2);
                        iK1 = iM1 + iQ2;
                        iA += iK1;
                    }
                    break;
                case 56:
                    if (t(i11, i10, abstractC4850a)) {
                        iK1 = AbstractC4860k.k1(i11);
                        iA += iK1;
                    }
                    break;
                case 57:
                    if (t(i11, i10, abstractC4850a)) {
                        iK1 = AbstractC4860k.j1(i11);
                        iA += iK1;
                    }
                    break;
                case 58:
                    if (t(i11, i10, abstractC4850a)) {
                        iA = A3.f.a(i11, 1, iA);
                    }
                    break;
                case 59:
                    if (t(i11, i10, abstractC4850a)) {
                        Object objI2 = p0.f55511d.i(j10, abstractC4850a);
                        if (objI2 instanceof AbstractC4857h) {
                            iH1 = AbstractC4860k.h1(i11, (AbstractC4857h) objI2);
                        } else {
                            iQ3 = AbstractC4860k.q1(i11);
                            iO1 = AbstractC4860k.o1((String) objI2);
                            iH1 = iO1 + iQ3;
                        }
                        iA = iH1 + iA;
                    }
                    break;
                case 60:
                    if (t(i11, i10, abstractC4850a)) {
                        iK1 = g0.l(i11, p0.f55511d.i(j10, abstractC4850a), o(i10));
                        iA += iK1;
                    }
                    break;
                case 61:
                    if (t(i11, i10, abstractC4850a)) {
                        iK1 = AbstractC4860k.h1(i11, (AbstractC4857h) p0.f55511d.i(j10, abstractC4850a));
                        iA += iK1;
                    }
                    break;
                case 62:
                    if (t(i11, i10, abstractC4850a)) {
                        iK1 = AbstractC4860k.r1(i11, C(j10, abstractC4850a));
                        iA += iK1;
                    }
                    break;
                case 63:
                    if (t(i11, i10, abstractC4850a)) {
                        int iC3 = C(j10, abstractC4850a);
                        iQ2 = AbstractC4860k.q1(i11);
                        iM1 = AbstractC4860k.m1(iC3);
                        iK1 = iM1 + iQ2;
                        iA += iK1;
                    }
                    break;
                case 64:
                    if (t(i11, i10, abstractC4850a)) {
                        iA = A3.f.a(i11, 4, iA);
                    }
                    break;
                case 65:
                    if (t(i11, i10, abstractC4850a)) {
                        iA = A3.f.a(i11, 8, iA);
                    }
                    break;
                case 66:
                    if (t(i11, i10, abstractC4850a)) {
                        int iC4 = C(j10, abstractC4850a);
                        iQ2 = AbstractC4860k.q1(i11);
                        iM1 = AbstractC4860k.t1((iC4 >> 31) ^ (iC4 << 1));
                        iK1 = iM1 + iQ2;
                        iA += iK1;
                    }
                    break;
                case 67:
                    if (t(i11, i10, abstractC4850a)) {
                        long jD3 = D(j10, abstractC4850a);
                        iQ4 = AbstractC4860k.q1(i11);
                        iU2 = AbstractC4860k.u1((jD3 >> 63) ^ (jD3 << 1));
                        iK1 = iU2 + iQ4;
                        iA += iK1;
                    }
                    break;
                case 68:
                    if (t(i11, i10, abstractC4850a)) {
                        iK1 = AbstractC4860k.l1(i11, (P) p0.f55511d.i(j10, abstractC4850a), o(i10));
                        iA += iK1;
                    }
                    break;
            }
            i10 += 3;
        }
    }

    public final boolean s(int i10, Object obj) {
        if (this.f55402h) {
            int iS = S(i10);
            long j10 = iS & 1048575;
            switch (R(iS)) {
                case 0:
                    if (p0.f55511d.e(j10, obj) == 0.0d) {
                        return false;
                    }
                    break;
                case 1:
                    if (p0.f55511d.f(j10, obj) == 0.0f) {
                        return false;
                    }
                    break;
                case 2:
                    if (p0.f55511d.h(j10, obj) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (p0.f55511d.h(j10, obj) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (p0.f55511d.g(j10, obj) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (p0.f55511d.h(j10, obj) == 0) {
                        return false;
                    }
                    break;
                case 6:
                    if (p0.f55511d.g(j10, obj) == 0) {
                        return false;
                    }
                    break;
                case 7:
                    return p0.f55511d.c(j10, obj);
                case 8:
                    Object objI = p0.f55511d.i(j10, obj);
                    if (objI instanceof String) {
                        return !((String) objI).isEmpty();
                    }
                    if (objI instanceof AbstractC4857h) {
                        return !AbstractC4857h.f55442b.equals(objI);
                    }
                    throw new IllegalArgumentException();
                case 9:
                    if (p0.f55511d.i(j10, obj) == null) {
                        return false;
                    }
                    break;
                case 10:
                    return !AbstractC4857h.f55442b.equals(p0.f55511d.i(j10, obj));
                case 11:
                    if (p0.f55511d.g(j10, obj) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (p0.f55511d.g(j10, obj) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (p0.f55511d.g(j10, obj) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (p0.f55511d.h(j10, obj) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (p0.f55511d.g(j10, obj) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (p0.f55511d.h(j10, obj) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (p0.f55511d.i(j10, obj) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else {
            int i11 = this.f55395a[i10 + 2];
            if ((p0.f55511d.g(i11 & 1048575, obj) & (1 << (i11 >>> 20))) == 0) {
                return false;
            }
        }
        return true;
    }

    public final boolean t(int i10, int i11, Object obj) {
        return p0.f55511d.g((long) (this.f55395a[i11 + 2] & 1048575), obj) == i10;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 19481. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:99)
        */
    public final <UT, UB, ET extends com.google.crypto.tink.shaded.protobuf.C4867s.b<ET>> void v(com.google.crypto.tink.shaded.protobuf.l0<UT, UB> r19, com.google.crypto.tink.shaded.protobuf.AbstractC4865p<ET> r20, T r21, com.google.crypto.tink.shaded.protobuf.e0 r22, com.google.crypto.tink.shaded.protobuf.C4864o r23) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1948
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.T.v(com.google.crypto.tink.shaded.protobuf.l0, com.google.crypto.tink.shaded.protobuf.p, java.lang.Object, com.google.crypto.tink.shaded.protobuf.e0, com.google.crypto.tink.shaded.protobuf.o):void");
    }

    public final <K, V> void w(Object obj, int i10, Object obj2, C4864o c4864o, e0 e0Var) throws IOException {
        long jS = S(i10) & 1048575;
        Object objI = p0.f55511d.i(jS, obj);
        K k10 = this.f55409p;
        if (objI == null) {
            objI = k10.h();
            p0.o(jS, obj, objI);
        } else if (k10.g(objI)) {
            J jH = k10.h();
            k10.a(jH, objI);
            p0.o(jS, obj, jH);
            objI = jH;
        }
        k10.c(objI);
        k10.b(obj2);
        e0Var.h();
        throw null;
    }

    public final void x(AbstractC4871w abstractC4871w, AbstractC4871w abstractC4871w2, int i10) {
        long jS = S(i10) & 1048575;
        if (s(i10, abstractC4871w2)) {
            p0.e eVar = p0.f55511d;
            Object objI = eVar.i(jS, abstractC4871w);
            Object objI2 = eVar.i(jS, abstractC4871w2);
            if (objI != null && objI2 != null) {
                p0.o(jS, abstractC4871w, C4873y.c(objI, objI2));
                O(i10, abstractC4871w);
            } else if (objI2 != null) {
                p0.o(jS, abstractC4871w, objI2);
                O(i10, abstractC4871w);
            }
        }
    }

    public final void y(AbstractC4871w abstractC4871w, AbstractC4871w abstractC4871w2, int i10) {
        int iS = S(i10);
        int i11 = this.f55395a[i10];
        long j10 = iS & 1048575;
        if (t(i11, i10, abstractC4871w2)) {
            p0.e eVar = p0.f55511d;
            Object objI = eVar.i(j10, abstractC4871w);
            Object objI2 = eVar.i(j10, abstractC4871w2);
            if (objI != null && objI2 != null) {
                p0.o(j10, abstractC4871w, C4873y.c(objI, objI2));
                P(i11, i10, abstractC4871w);
            } else if (objI2 != null) {
                p0.o(j10, abstractC4871w, objI2);
                P(i11, i10, abstractC4871w);
            }
        }
    }
}
