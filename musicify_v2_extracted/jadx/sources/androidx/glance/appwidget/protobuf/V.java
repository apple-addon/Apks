package androidx.glance.appwidget.protobuf;

import H.C1151a;
import com.google.android.exoplayer2.util.Log;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V<T> implements g0<T> {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int[] f31240p = new int[0];

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Unsafe f31241q = p0.j();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f31242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f31243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f31244c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f31245d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final S f31246e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f31247f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f31248g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f31249h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f31250i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f31251j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final X f31252k;
    public final F l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final m0<?, ?> f31253m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final AbstractC2894q<?> f31254n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final M f31255o;

    public V(int[] iArr, Object[] objArr, int i10, int i11, S s10, int[] iArr2, int i12, int i13, X x10, F f10, m0 m0Var, AbstractC2894q abstractC2894q, M m10) {
        this.f31242a = iArr;
        this.f31243b = objArr;
        this.f31244c = i10;
        this.f31245d = i11;
        this.f31248g = s10 instanceof AbstractC2900x;
        this.f31247f = abstractC2894q != null && abstractC2894q.e(s10);
        this.f31249h = iArr2;
        this.f31250i = i12;
        this.f31251j = i13;
        this.f31252k = x10;
        this.l = f10;
        this.f31253m = m0Var;
        this.f31254n = abstractC2894q;
        this.f31246e = s10;
        this.f31255o = m10;
    }

    /* JADX WARN: Code duplicated, block: B:166:0x0359  */
    /* JADX WARN: Code duplicated, block: B:182:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:185:0x03b2  */
    public static <T> V<T> B(f0 f0Var, X x10, F f10, m0<?, ?> m0Var, AbstractC2894q<?> abstractC2894q, M m10) {
        int i10;
        int iCharAt;
        int i11;
        int i12;
        int i13;
        int[] iArr;
        int i14;
        int i15;
        int i16;
        int i17;
        char cCharAt;
        int i18;
        char cCharAt2;
        int i19;
        char cCharAt3;
        int i20;
        char cCharAt4;
        int i21;
        char cCharAt5;
        int i22;
        char cCharAt6;
        int i23;
        char cCharAt7;
        int i24;
        char cCharAt8;
        int i25;
        int i26;
        int i27;
        int i28;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i29;
        int i30;
        int i31;
        Field fieldN;
        char cCharAt9;
        int i32;
        int i33;
        Field fieldN2;
        Field fieldN3;
        int i34;
        char cCharAt10;
        int i35;
        int i36;
        char cCharAt11;
        int i37;
        char cCharAt12;
        int i38;
        char cCharAt13;
        String str = f0Var.f31279b;
        int length = str.length();
        int i39 = 55296;
        if (str.charAt(0) >= 55296) {
            int i40 = 1;
            while (true) {
                i10 = i40 + 1;
                if (str.charAt(i40) < 55296) {
                    break;
                }
                i40 = i10;
            }
        } else {
            i10 = 1;
        }
        int i41 = i10 + 1;
        int iCharAt2 = str.charAt(i10);
        if (iCharAt2 >= 55296) {
            int i42 = iCharAt2 & 8191;
            int i43 = 13;
            while (true) {
                i38 = i41 + 1;
                cCharAt13 = str.charAt(i41);
                if (cCharAt13 < 55296) {
                    break;
                }
                i42 |= (cCharAt13 & 8191) << i43;
                i43 += 13;
                i41 = i38;
            }
            iCharAt2 = i42 | (cCharAt13 << i43);
            i41 = i38;
        }
        if (iCharAt2 == 0) {
            i12 = 0;
            i15 = 0;
            iCharAt = 0;
            i11 = 0;
            i14 = 0;
            i16 = 0;
            iArr = f31240p;
            i13 = 0;
        } else {
            int i44 = i41 + 1;
            int iCharAt3 = str.charAt(i41);
            if (iCharAt3 >= 55296) {
                int i45 = iCharAt3 & 8191;
                int i46 = 13;
                while (true) {
                    i24 = i44 + 1;
                    cCharAt8 = str.charAt(i44);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i45 |= (cCharAt8 & 8191) << i46;
                    i46 += 13;
                    i44 = i24;
                }
                iCharAt3 = i45 | (cCharAt8 << i46);
                i44 = i24;
            }
            int i47 = i44 + 1;
            int iCharAt4 = str.charAt(i44);
            if (iCharAt4 >= 55296) {
                int i48 = iCharAt4 & 8191;
                int i49 = 13;
                while (true) {
                    i23 = i47 + 1;
                    cCharAt7 = str.charAt(i47);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i48 |= (cCharAt7 & 8191) << i49;
                    i49 += 13;
                    i47 = i23;
                }
                iCharAt4 = i48 | (cCharAt7 << i49);
                i47 = i23;
            }
            int i50 = i47 + 1;
            int iCharAt5 = str.charAt(i47);
            if (iCharAt5 >= 55296) {
                int i51 = iCharAt5 & 8191;
                int i52 = 13;
                while (true) {
                    i22 = i50 + 1;
                    cCharAt6 = str.charAt(i50);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i51 |= (cCharAt6 & 8191) << i52;
                    i52 += 13;
                    i50 = i22;
                }
                iCharAt5 = i51 | (cCharAt6 << i52);
                i50 = i22;
            }
            int i53 = i50 + 1;
            int iCharAt6 = str.charAt(i50);
            if (iCharAt6 >= 55296) {
                int i54 = iCharAt6 & 8191;
                int i55 = 13;
                while (true) {
                    i21 = i53 + 1;
                    cCharAt5 = str.charAt(i53);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i54 |= (cCharAt5 & 8191) << i55;
                    i55 += 13;
                    i53 = i21;
                }
                iCharAt6 = i54 | (cCharAt5 << i55);
                i53 = i21;
            }
            int i56 = i53 + 1;
            iCharAt = str.charAt(i53);
            if (iCharAt >= 55296) {
                int i57 = iCharAt & 8191;
                int i58 = 13;
                while (true) {
                    i20 = i56 + 1;
                    cCharAt4 = str.charAt(i56);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i57 |= (cCharAt4 & 8191) << i58;
                    i58 += 13;
                    i56 = i20;
                }
                iCharAt = i57 | (cCharAt4 << i58);
                i56 = i20;
            }
            int i59 = i56 + 1;
            int iCharAt7 = str.charAt(i56);
            if (iCharAt7 >= 55296) {
                int i60 = iCharAt7 & 8191;
                int i61 = 13;
                while (true) {
                    i19 = i59 + 1;
                    cCharAt3 = str.charAt(i59);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i60 |= (cCharAt3 & 8191) << i61;
                    i61 += 13;
                    i59 = i19;
                }
                iCharAt7 = i60 | (cCharAt3 << i61);
                i59 = i19;
            }
            int i62 = i59 + 1;
            int iCharAt8 = str.charAt(i59);
            if (iCharAt8 >= 55296) {
                int i63 = iCharAt8 & 8191;
                int i64 = 13;
                while (true) {
                    i18 = i62 + 1;
                    cCharAt2 = str.charAt(i62);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i63 |= (cCharAt2 & 8191) << i64;
                    i64 += 13;
                    i62 = i18;
                }
                iCharAt8 = i63 | (cCharAt2 << i64);
                i62 = i18;
            }
            int i65 = i62 + 1;
            int iCharAt9 = str.charAt(i62);
            if (iCharAt9 >= 55296) {
                int i66 = iCharAt9 & 8191;
                int i67 = 13;
                while (true) {
                    i17 = i65 + 1;
                    cCharAt = str.charAt(i65);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i66 |= (cCharAt & 8191) << i67;
                    i67 += 13;
                    i65 = i17;
                }
                iCharAt9 = i66 | (cCharAt << i67);
                i65 = i17;
            }
            int[] iArr2 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            int i68 = (iCharAt3 * 2) + iCharAt4;
            int i69 = iCharAt7;
            i11 = iCharAt5;
            i12 = i69;
            i13 = iCharAt3;
            i41 = i65;
            iArr = iArr2;
            i14 = iCharAt6;
            i15 = i68;
            i16 = iCharAt9;
        }
        Unsafe unsafe = f31241q;
        Class<?> cls = f0Var.f31278a.getClass();
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr = new Object[iCharAt * 2];
        int i70 = i16 + i12;
        int i71 = i70;
        int i72 = i16;
        int i73 = 0;
        int i74 = 0;
        while (i41 < length) {
            int i75 = i41 + 1;
            int iCharAt10 = str.charAt(i41);
            if (iCharAt10 >= i39) {
                int i76 = iCharAt10 & 8191;
                int i77 = i75;
                int i78 = 13;
                while (true) {
                    i37 = i77 + 1;
                    cCharAt12 = str.charAt(i77);
                    i25 = length;
                    if (cCharAt12 < 55296) {
                        break;
                    }
                    i76 |= (cCharAt12 & 8191) << i78;
                    i78 += 13;
                    i77 = i37;
                    length = i25;
                }
                iCharAt10 = i76 | (cCharAt12 << i78);
                i26 = i37;
            } else {
                i25 = length;
                i26 = i75;
            }
            int i79 = i26 + 1;
            int iCharAt11 = str.charAt(i26);
            int i80 = iCharAt10;
            char c10 = 55296;
            if (iCharAt11 >= 55296) {
                int i81 = iCharAt11 & 8191;
                int i82 = 13;
                while (true) {
                    i36 = i79 + 1;
                    cCharAt11 = str.charAt(i79);
                    if (cCharAt11 < c10) {
                        break;
                    }
                    i81 |= (cCharAt11 & 8191) << i82;
                    i82 += 13;
                    i79 = i36;
                    c10 = 55296;
                }
                iCharAt11 = i81 | (cCharAt11 << i82);
                i79 = i36;
            }
            int i83 = iCharAt11 & 255;
            int i84 = i13;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i74] = i73;
                i74++;
            }
            Object[] objArr2 = f0Var.f31280c;
            if (i83 >= 51) {
                int i85 = i79 + 1;
                int iCharAt12 = str.charAt(i79);
                if (iCharAt12 >= 55296) {
                    int i86 = iCharAt12 & 8191;
                    int i87 = i85;
                    int i88 = 13;
                    while (true) {
                        i34 = i87 + 1;
                        cCharAt10 = str.charAt(i87);
                        i35 = i86;
                        if (cCharAt10 < 55296) {
                            break;
                        }
                        i86 = i35 | ((cCharAt10 & 8191) << i88);
                        i88 += 13;
                        i87 = i34;
                    }
                    iCharAt12 = i35 | (cCharAt10 << i88);
                    i33 = i34;
                } else {
                    i33 = i85;
                }
                int i89 = iCharAt12;
                int i90 = i83 - 51;
                int i91 = i33;
                if (i90 == 9 || i90 == 17) {
                    objArr[J3.J.b(i73, 3, 2, 1)] = objArr2[i15];
                    i15++;
                } else if (i90 == 12 && (f0Var.c().equals(c0.PROTO2) || (iCharAt11 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0)) {
                    objArr[J3.J.b(i73, 3, 2, 1)] = objArr2[i15];
                    i15++;
                }
                int i92 = i89 * 2;
                Object obj = objArr2[i92];
                if (obj instanceof Field) {
                    fieldN2 = (Field) obj;
                } else {
                    fieldN2 = N(cls, (String) obj);
                    objArr2[i92] = fieldN2;
                }
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldN2);
                int i93 = i92 + 1;
                Object obj2 = objArr2[i93];
                if (obj2 instanceof Field) {
                    fieldN3 = (Field) obj2;
                } else {
                    fieldN3 = N(cls, (String) obj2);
                    objArr2[i93] = fieldN3;
                }
                i27 = i70;
                i31 = iObjectFieldOffset3;
                i29 = i91;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldN3);
                i30 = 0;
            } else {
                iArr3 = iArr3;
                int i94 = i15 + 1;
                Field fieldN4 = N(cls, (String) objArr2[i15]);
                if (i83 == 9 || i83 == 17) {
                    i27 = i70;
                    objArr[J3.J.b(i73, 3, 2, 1)] = fieldN4.getType();
                } else {
                    if (i83 == 27 || i83 == 49) {
                        i27 = i70;
                        i32 = i15 + 2;
                        objArr[J3.J.b(i73, 3, 2, 1)] = objArr2[i94];
                    } else if (i83 == 12 || i83 == 30 || i83 == 44) {
                        i27 = i70;
                        if (f0Var.c() == c0.PROTO2 || (iCharAt11 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
                            i32 = i15 + 2;
                            objArr[J3.J.b(i73, 3, 2, 1)] = objArr2[i94];
                        }
                    } else {
                        if (i83 == 50) {
                            int i95 = i72 + 1;
                            iArr[i72] = i73;
                            int i96 = (i73 / 3) * 2;
                            int i97 = i15 + 2;
                            objArr[i96] = objArr2[i94];
                            if ((iCharAt11 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
                                i28 = i15 + 3;
                                objArr[i96 + 1] = objArr2[i97];
                                i27 = i70;
                                i72 = i95;
                            } else {
                                i28 = i97;
                                i72 = i95;
                                i27 = i70;
                            }
                        } else {
                            i27 = i70;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldN4);
                        if ((iCharAt11 & 4096) != 0 || i83 > 17) {
                            iObjectFieldOffset2 = 1048575;
                            i29 = i79;
                            i30 = 0;
                        } else {
                            int i98 = i79 + 1;
                            int iCharAt13 = str.charAt(i79);
                            if (iCharAt13 >= 55296) {
                                int i99 = iCharAt13 & 8191;
                                int i100 = 13;
                                while (true) {
                                    i29 = i98 + 1;
                                    cCharAt9 = str.charAt(i98);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i99 |= (cCharAt9 & 8191) << i100;
                                    i100 += 13;
                                    i98 = i29;
                                }
                                iCharAt13 = i99 | (cCharAt9 << i100);
                            } else {
                                i29 = i98;
                            }
                            int i101 = (iCharAt13 / 32) + (i84 * 2);
                            Object obj3 = objArr2[i101];
                            if (obj3 instanceof Field) {
                                fieldN = (Field) obj3;
                            } else {
                                fieldN = N(cls, (String) obj3);
                                objArr2[i101] = fieldN;
                            }
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldN);
                            i30 = iCharAt13 % 32;
                        }
                        if (i83 >= 18 && i83 <= 49) {
                            iArr[i71] = iObjectFieldOffset;
                            i71++;
                        }
                        i15 = i28;
                        i31 = iObjectFieldOffset;
                    }
                    i28 = i32;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldN4);
                    if ((iCharAt11 & 4096) != 0) {
                        iObjectFieldOffset2 = 1048575;
                        i29 = i79;
                        i30 = 0;
                    } else {
                        iObjectFieldOffset2 = 1048575;
                        i29 = i79;
                        i30 = 0;
                    }
                    if (i83 >= 18) {
                        iArr[i71] = iObjectFieldOffset;
                        i71++;
                    }
                    i15 = i28;
                    i31 = iObjectFieldOffset;
                }
                i28 = i94;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldN4);
                if ((iCharAt11 & 4096) != 0) {
                    iObjectFieldOffset2 = 1048575;
                    i29 = i79;
                    i30 = 0;
                } else {
                    iObjectFieldOffset2 = 1048575;
                    i29 = i79;
                    i30 = 0;
                }
                if (i83 >= 18) {
                    iArr[i71] = iObjectFieldOffset;
                    i71++;
                }
                i15 = i28;
                i31 = iObjectFieldOffset;
            }
            int i102 = i73 + 1;
            iArr3[i73] = i80;
            int i103 = i73 + 2;
            String str2 = str;
            iArr3[i102] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? Integer.MIN_VALUE : 0) | (i83 << 20) | i31;
            i73 += 3;
            iArr3[i103] = (i30 << 20) | iObjectFieldOffset2;
            str = str2;
            i13 = i84;
            length = i25;
            i41 = i29;
            i70 = i27;
            iArr3 = iArr3;
            i39 = 55296;
        }
        f0Var.c();
        return new V<>(iArr3, objArr, i11, i14, f0Var.f31278a, iArr, i16, i70, x10, f10, m0Var, abstractC2894q, m10);
    }

    public static long C(int i10) {
        return i10 & 1048575;
    }

    public static int D(long j10, Object obj) {
        return ((Integer) p0.f31362c.i(j10, obj)).intValue();
    }

    public static long E(long j10, Object obj) {
        return ((Long) p0.f31362c.i(j10, obj)).longValue();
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

    public static int T(int i10) {
        return (i10 & 267386880) >>> 20;
    }

    public static void X(int i10, Object obj, t0 t0Var) throws IOException {
        if (obj instanceof String) {
            ((C2890m) t0Var).f31345a.x(i10, (String) obj);
        } else {
            ((C2890m) t0Var).a(i10, (AbstractC2886i) obj);
        }
    }

    public static void l(Object obj) {
        if (!t(obj)) {
            throw new IllegalArgumentException(G4.A.b(obj, "Mutating immutable message: "));
        }
    }

    public static n0 q(Object obj) {
        AbstractC2900x abstractC2900x = (AbstractC2900x) obj;
        n0 n0Var = abstractC2900x.unknownFields;
        if (n0Var != n0.f31348f) {
            return n0Var;
        }
        n0 n0Var2 = new n0();
        abstractC2900x.unknownFields = n0Var2;
        return n0Var2;
    }

    public static boolean t(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC2900x) {
            return ((AbstractC2900x) obj).m();
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object A(int i10, int i11, Object obj) {
        g0 g0VarP = p(i11);
        if (!u(i10, i11, obj)) {
            return g0VarP.d();
        }
        Object object = f31241q.getObject(obj, U(i11) & 1048575);
        if (t(object)) {
            return object;
        }
        Object objD = g0VarP.d();
        if (object != null) {
            g0VarP.a(objD, object);
        }
        return objD;
    }

    public final void F(Object obj, byte[] bArr, int i10, int i11, int i12, long j10, C2882e.a aVar) throws IOException {
        Unsafe unsafe = f31241q;
        Object objO = o(i12);
        Object object = unsafe.getObject(obj, j10);
        M m10 = this.f31255o;
        if (m10.g(object)) {
            L lH = m10.h();
            m10.a(lH, object);
            unsafe.putObject(obj, j10, lH);
            object = lH;
        }
        m10.b(objO);
        m10.c(object);
        int iG = C2882e.g(bArr, i10, aVar);
        int i13 = aVar.f31268a;
        if (i13 >= 0 && i13 <= i11 - iG) {
            throw null;
        }
        throw A.g();
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 14181. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final int G(T r28, byte[] r29, int r30, int r31, int r32, androidx.glance.appwidget.protobuf.C2882e.a r33) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.glance.appwidget.protobuf.V.G(java.lang.Object, byte[], int, int, int, androidx.glance.appwidget.protobuf.e$a):int");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final int H(T t9, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, int i17, C2882e.a aVar) throws IOException {
        Unsafe unsafe = f31241q;
        long j11 = this.f31242a[i17 + 2] & 1048575;
        switch (i16) {
            case 51:
                if (i14 == 1) {
                    unsafe.putObject(t9, j10, Double.valueOf(Double.longBitsToDouble(C2882e.c(i10, bArr))));
                    int i18 = i10 + 8;
                    unsafe.putInt(t9, j11, i13);
                    return i18;
                }
                return i10;
            case 52:
                if (i14 == 5) {
                    unsafe.putObject(t9, j10, Float.valueOf(Float.intBitsToFloat(C2882e.b(i10, bArr))));
                    int i19 = i10 + 4;
                    unsafe.putInt(t9, j11, i13);
                    return i19;
                }
                return i10;
            case 53:
            case 54:
                if (i14 == 0) {
                    int i20 = C2882e.i(bArr, i10, aVar);
                    unsafe.putObject(t9, j10, Long.valueOf(aVar.f31269b));
                    unsafe.putInt(t9, j11, i13);
                    return i20;
                }
                return i10;
            case 55:
            case 62:
                if (i14 == 0) {
                    int iG = C2882e.g(bArr, i10, aVar);
                    unsafe.putObject(t9, j10, Integer.valueOf(aVar.f31268a));
                    unsafe.putInt(t9, j11, i13);
                    return iG;
                }
                return i10;
            case 56:
            case 65:
                if (i14 == 1) {
                    unsafe.putObject(t9, j10, Long.valueOf(C2882e.c(i10, bArr)));
                    int i21 = i10 + 8;
                    unsafe.putInt(t9, j11, i13);
                    return i21;
                }
                return i10;
            case 57:
            case 64:
                if (i14 == 5) {
                    unsafe.putObject(t9, j10, Integer.valueOf(C2882e.b(i10, bArr)));
                    int i22 = i10 + 4;
                    unsafe.putInt(t9, j11, i13);
                    return i22;
                }
                return i10;
            case 58:
                if (i14 == 0) {
                    int i23 = C2882e.i(bArr, i10, aVar);
                    unsafe.putObject(t9, j10, Boolean.valueOf(aVar.f31269b != 0));
                    unsafe.putInt(t9, j11, i13);
                    return i23;
                }
                return i10;
            case 59:
                if (i14 == 2) {
                    int iG2 = C2882e.g(bArr, i10, aVar);
                    int i24 = aVar.f31268a;
                    if (i24 == 0) {
                        unsafe.putObject(t9, j10, "");
                    } else {
                        if ((i15 & 536870912) != 0) {
                            if (q0.f31368a.c(bArr, iG2, iG2 + i24) != 0) {
                                throw A.b();
                            }
                        }
                        unsafe.putObject(t9, j10, new String(bArr, iG2, i24, C2902z.f31389a));
                        iG2 += i24;
                    }
                    unsafe.putInt(t9, j11, i13);
                    return iG2;
                }
                return i10;
            case 60:
                if (i14 == 2) {
                    Object objA = A(i13, i17, t9);
                    int iK = C2882e.k(objA, p(i17), bArr, i10, i11, aVar);
                    S(i13, i17, t9, objA);
                    return iK;
                }
                return i10;
            case 61:
                if (i14 == 2) {
                    int iA = C2882e.a(bArr, i10, aVar);
                    unsafe.putObject(t9, j10, aVar.f31270c);
                    unsafe.putInt(t9, j11, i13);
                    return iA;
                }
                return i10;
            case 63:
                if (i14 == 0) {
                    int iG3 = C2882e.g(bArr, i10, aVar);
                    int i25 = aVar.f31268a;
                    C2902z.c cVarN = n(i17);
                    if (cVarN != null && !cVarN.a()) {
                        q(t9).c(i12, Long.valueOf(i25));
                        return iG3;
                    }
                    unsafe.putObject(t9, j10, Integer.valueOf(i25));
                    unsafe.putInt(t9, j11, i13);
                    return iG3;
                }
                return i10;
            case 66:
                if (i14 == 0) {
                    int iG4 = C2882e.g(bArr, i10, aVar);
                    unsafe.putObject(t9, j10, Integer.valueOf(AbstractC2887j.b(aVar.f31268a)));
                    unsafe.putInt(t9, j11, i13);
                    return iG4;
                }
                return i10;
            case 67:
                if (i14 == 0) {
                    int i26 = C2882e.i(bArr, i10, aVar);
                    unsafe.putObject(t9, j10, Long.valueOf(AbstractC2887j.c(aVar.f31269b)));
                    unsafe.putInt(t9, j11, i13);
                    return i26;
                }
                return i10;
            case 68:
                if (i14 == 3) {
                    Object objA2 = A(i13, i17, t9);
                    int iJ = C2882e.j(objA2, p(i17), bArr, i10, i11, (i12 & (-8)) | 4, aVar);
                    S(i13, i17, t9, objA2);
                    return iJ;
                }
                return i10;
            default:
                return i10;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    public final int I(T t9, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, long j10, int i16, long j11, C2882e.a aVar) throws IOException {
        int iH;
        Unsafe unsafe = f31241q;
        C2902z.e eVarK = (C2902z.e) unsafe.getObject(t9, j11);
        if (!eVarK.j()) {
            int size = eVarK.size();
            eVarK = eVarK.k(size == 0 ? 10 : size * 2);
            unsafe.putObject(t9, j11, eVarK);
        }
        C2902z.e eVar = eVarK;
        switch (i16) {
            case 18:
            case 35:
                if (i14 == 2) {
                    C2891n c2891n = (C2891n) eVar;
                    int iG = C2882e.g(bArr, i10, aVar);
                    int i17 = aVar.f31268a + iG;
                    while (iG < i17) {
                        c2891n.e(Double.longBitsToDouble(C2882e.c(iG, bArr)));
                        iG += 8;
                    }
                    if (iG == i17) {
                        return iG;
                    }
                    throw A.g();
                }
                if (i14 == 1) {
                    C2891n c2891n2 = (C2891n) eVar;
                    c2891n2.e(Double.longBitsToDouble(C2882e.c(i10, bArr)));
                    int i18 = i10 + 8;
                    while (i18 < i11) {
                        int iG2 = C2882e.g(bArr, i18, aVar);
                        if (i12 != aVar.f31268a) {
                            return i18;
                        }
                        c2891n2.e(Double.longBitsToDouble(C2882e.c(iG2, bArr)));
                        i18 = iG2 + 8;
                    }
                    return i18;
                }
                return i10;
            case 19:
            case 36:
                if (i14 == 2) {
                    C2898v c2898v = (C2898v) eVar;
                    int iG3 = C2882e.g(bArr, i10, aVar);
                    int i19 = aVar.f31268a + iG3;
                    while (iG3 < i19) {
                        c2898v.e(Float.intBitsToFloat(C2882e.b(iG3, bArr)));
                        iG3 += 4;
                    }
                    if (iG3 == i19) {
                        return iG3;
                    }
                    throw A.g();
                }
                if (i14 == 5) {
                    C2898v c2898v2 = (C2898v) eVar;
                    c2898v2.e(Float.intBitsToFloat(C2882e.b(i10, bArr)));
                    int i20 = i10 + 4;
                    while (i20 < i11) {
                        int iG4 = C2882e.g(bArr, i20, aVar);
                        if (i12 != aVar.f31268a) {
                            return i20;
                        }
                        c2898v2.e(Float.intBitsToFloat(C2882e.b(iG4, bArr)));
                        i20 = iG4 + 4;
                    }
                    return i20;
                }
                return i10;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i14 == 2) {
                    I i21 = (I) eVar;
                    int iG5 = C2882e.g(bArr, i10, aVar);
                    int i22 = aVar.f31268a + iG5;
                    while (iG5 < i22) {
                        iG5 = C2882e.i(bArr, iG5, aVar);
                        i21.e(aVar.f31269b);
                    }
                    if (iG5 == i22) {
                        return iG5;
                    }
                    throw A.g();
                }
                if (i14 == 0) {
                    I i23 = (I) eVar;
                    int i24 = C2882e.i(bArr, i10, aVar);
                    i23.e(aVar.f31269b);
                    while (i24 < i11) {
                        int iG6 = C2882e.g(bArr, i24, aVar);
                        if (i12 != aVar.f31268a) {
                            return i24;
                        }
                        i24 = C2882e.i(bArr, iG6, aVar);
                        i23.e(aVar.f31269b);
                    }
                    return i24;
                }
                return i10;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i14 != 2) {
                    if (i14 == 0) {
                        return C2882e.h(i12, bArr, i10, i11, eVar, aVar);
                    }
                    return i10;
                }
                C2901y c2901y = (C2901y) eVar;
                int iG7 = C2882e.g(bArr, i10, aVar);
                int i25 = aVar.f31268a + iG7;
                while (iG7 < i25) {
                    iG7 = C2882e.g(bArr, iG7, aVar);
                    c2901y.e(aVar.f31268a);
                }
                if (iG7 == i25) {
                    return iG7;
                }
                throw A.g();
            case 23:
            case 32:
            case 40:
            case 46:
                if (i14 == 2) {
                    I i26 = (I) eVar;
                    int iG8 = C2882e.g(bArr, i10, aVar);
                    int i27 = aVar.f31268a + iG8;
                    while (iG8 < i27) {
                        i26.e(C2882e.c(iG8, bArr));
                        iG8 += 8;
                    }
                    if (iG8 == i27) {
                        return iG8;
                    }
                    throw A.g();
                }
                if (i14 == 1) {
                    I i28 = (I) eVar;
                    i28.e(C2882e.c(i10, bArr));
                    int i29 = i10 + 8;
                    while (i29 < i11) {
                        int iG9 = C2882e.g(bArr, i29, aVar);
                        if (i12 != aVar.f31268a) {
                            return i29;
                        }
                        i28.e(C2882e.c(iG9, bArr));
                        i29 = iG9 + 8;
                    }
                    return i29;
                }
                return i10;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i14 == 2) {
                    C2901y c2901y2 = (C2901y) eVar;
                    int iG10 = C2882e.g(bArr, i10, aVar);
                    int i30 = aVar.f31268a + iG10;
                    while (iG10 < i30) {
                        c2901y2.e(C2882e.b(iG10, bArr));
                        iG10 += 4;
                    }
                    if (iG10 == i30) {
                        return iG10;
                    }
                    throw A.g();
                }
                if (i14 == 5) {
                    C2901y c2901y3 = (C2901y) eVar;
                    c2901y3.e(C2882e.b(i10, bArr));
                    int i31 = i10 + 4;
                    while (i31 < i11) {
                        int iG11 = C2882e.g(bArr, i31, aVar);
                        if (i12 != aVar.f31268a) {
                            return i31;
                        }
                        c2901y3.e(C2882e.b(iG11, bArr));
                        i31 = iG11 + 4;
                    }
                    return i31;
                }
                return i10;
            case 25:
            case 42:
                if (i14 == 2) {
                    C2883f c2883f = (C2883f) eVar;
                    int iG12 = C2882e.g(bArr, i10, aVar);
                    int i32 = aVar.f31268a + iG12;
                    while (iG12 < i32) {
                        iG12 = C2882e.i(bArr, iG12, aVar);
                        c2883f.e(aVar.f31269b != 0);
                    }
                    if (iG12 == i32) {
                        return iG12;
                    }
                    throw A.g();
                }
                if (i14 == 0) {
                    C2883f c2883f2 = (C2883f) eVar;
                    int i33 = C2882e.i(bArr, i10, aVar);
                    c2883f2.e(aVar.f31269b != 0);
                    while (i33 < i11) {
                        int iG13 = C2882e.g(bArr, i33, aVar);
                        if (i12 != aVar.f31268a) {
                            return i33;
                        }
                        i33 = C2882e.i(bArr, iG13, aVar);
                        c2883f2.e(aVar.f31269b != 0);
                    }
                    return i33;
                }
                return i10;
            case 26:
                if (i14 == 2) {
                    if ((j10 & 536870912) == 0) {
                        int iG14 = C2882e.g(bArr, i10, aVar);
                        int i34 = aVar.f31268a;
                        if (i34 < 0) {
                            throw A.e();
                        }
                        if (i34 == 0) {
                            eVar.add("");
                        } else {
                            eVar.add(new String(bArr, iG14, i34, C2902z.f31389a));
                            iG14 += i34;
                        }
                        while (iG14 < i11) {
                            int iG15 = C2882e.g(bArr, iG14, aVar);
                            if (i12 != aVar.f31268a) {
                                return iG14;
                            }
                            iG14 = C2882e.g(bArr, iG15, aVar);
                            int i35 = aVar.f31268a;
                            if (i35 < 0) {
                                throw A.e();
                            }
                            if (i35 == 0) {
                                eVar.add("");
                            } else {
                                eVar.add(new String(bArr, iG14, i35, C2902z.f31389a));
                                iG14 += i35;
                            }
                        }
                        return iG14;
                    }
                    int iG16 = C2882e.g(bArr, i10, aVar);
                    int i36 = aVar.f31268a;
                    if (i36 < 0) {
                        throw A.e();
                    }
                    if (i36 == 0) {
                        eVar.add("");
                    } else {
                        int i37 = iG16 + i36;
                        if (q0.f31368a.c(bArr, iG16, i37) != 0) {
                            throw A.b();
                        }
                        eVar.add(new String(bArr, iG16, i36, C2902z.f31389a));
                        iG16 = i37;
                    }
                    while (iG16 < i11) {
                        int iG17 = C2882e.g(bArr, iG16, aVar);
                        if (i12 != aVar.f31268a) {
                            return iG16;
                        }
                        iG16 = C2882e.g(bArr, iG17, aVar);
                        int i38 = aVar.f31268a;
                        if (i38 < 0) {
                            throw A.e();
                        }
                        if (i38 == 0) {
                            eVar.add("");
                        } else {
                            int i39 = iG16 + i38;
                            if (q0.f31368a.c(bArr, iG16, i39) != 0) {
                                throw A.b();
                            }
                            eVar.add(new String(bArr, iG16, i38, C2902z.f31389a));
                            iG16 = i39;
                        }
                    }
                    return iG16;
                }
                return i10;
            case 27:
                if (i14 == 2) {
                    return C2882e.d(p(i15), i12, bArr, i10, i11, eVar, aVar);
                }
                return i10;
            case 28:
                if (i14 == 2) {
                    int iG18 = C2882e.g(bArr, i10, aVar);
                    int i40 = aVar.f31268a;
                    if (i40 < 0) {
                        throw A.e();
                    }
                    if (i40 > bArr.length - iG18) {
                        throw A.g();
                    }
                    if (i40 == 0) {
                        eVar.add(AbstractC2886i.f31288b);
                    } else {
                        eVar.add(AbstractC2886i.f(bArr, iG18, i40));
                        iG18 += i40;
                    }
                    while (iG18 < i11) {
                        int iG19 = C2882e.g(bArr, iG18, aVar);
                        if (i12 != aVar.f31268a) {
                            return iG18;
                        }
                        iG18 = C2882e.g(bArr, iG19, aVar);
                        int i41 = aVar.f31268a;
                        if (i41 < 0) {
                            throw A.e();
                        }
                        if (i41 > bArr.length - iG18) {
                            throw A.g();
                        }
                        if (i41 == 0) {
                            eVar.add(AbstractC2886i.f31288b);
                        } else {
                            eVar.add(AbstractC2886i.f(bArr, iG18, i41));
                            iG18 += i41;
                        }
                    }
                    return iG18;
                }
                return i10;
            case 30:
            case 44:
                if (i14 != 2) {
                    if (i14 == 0) {
                        iH = C2882e.h(i12, bArr, i10, i11, eVar, aVar);
                    }
                    return i10;
                }
                C2901y c2901y4 = (C2901y) eVar;
                iH = C2882e.g(bArr, i10, aVar);
                int i42 = aVar.f31268a + iH;
                while (iH < i42) {
                    iH = C2882e.g(bArr, iH, aVar);
                    c2901y4.e(aVar.f31268a);
                }
                if (iH != i42) {
                    throw A.g();
                }
                h0.j(t9, i13, eVar, n(i15), null, this.f31253m);
                return iH;
            case 33:
            case 47:
                if (i14 == 2) {
                    C2901y c2901y5 = (C2901y) eVar;
                    int iG20 = C2882e.g(bArr, i10, aVar);
                    int i43 = aVar.f31268a + iG20;
                    while (iG20 < i43) {
                        iG20 = C2882e.g(bArr, iG20, aVar);
                        c2901y5.e(AbstractC2887j.b(aVar.f31268a));
                    }
                    if (iG20 == i43) {
                        return iG20;
                    }
                    throw A.g();
                }
                if (i14 == 0) {
                    C2901y c2901y6 = (C2901y) eVar;
                    int iG21 = C2882e.g(bArr, i10, aVar);
                    c2901y6.e(AbstractC2887j.b(aVar.f31268a));
                    while (iG21 < i11) {
                        int iG22 = C2882e.g(bArr, iG21, aVar);
                        if (i12 != aVar.f31268a) {
                            return iG21;
                        }
                        iG21 = C2882e.g(bArr, iG22, aVar);
                        c2901y6.e(AbstractC2887j.b(aVar.f31268a));
                    }
                    return iG21;
                }
                return i10;
            case 34:
            case 48:
                if (i14 == 2) {
                    I i44 = (I) eVar;
                    int iG23 = C2882e.g(bArr, i10, aVar);
                    int i45 = aVar.f31268a + iG23;
                    while (iG23 < i45) {
                        iG23 = C2882e.i(bArr, iG23, aVar);
                        i44.e(AbstractC2887j.c(aVar.f31269b));
                    }
                    if (iG23 == i45) {
                        return iG23;
                    }
                    throw A.g();
                }
                if (i14 == 0) {
                    I i46 = (I) eVar;
                    int i47 = C2882e.i(bArr, i10, aVar);
                    i46.e(AbstractC2887j.c(aVar.f31269b));
                    while (i47 < i11) {
                        int iG24 = C2882e.g(bArr, i47, aVar);
                        if (i12 != aVar.f31268a) {
                            return i47;
                        }
                        i47 = C2882e.i(bArr, iG24, aVar);
                        i46.e(AbstractC2887j.c(aVar.f31269b));
                    }
                    return i47;
                }
                return i10;
            case 49:
                if (i14 == 3) {
                    g0 g0VarP = p(i15);
                    int i48 = (i12 & (-8)) | 4;
                    Object objD = g0VarP.d();
                    int iJ = C2882e.j(objD, g0VarP, bArr, i10, i11, i48, aVar);
                    int i49 = i48;
                    g0VarP.b(objD);
                    aVar.f31270c = objD;
                    eVar.add(objD);
                    while (iJ < i11) {
                        int iG25 = C2882e.g(bArr, iJ, aVar);
                        if (i12 != aVar.f31268a) {
                            return iJ;
                        }
                        Object objD2 = g0VarP.d();
                        int i50 = i49;
                        iJ = C2882e.j(objD2, g0VarP, bArr, iG25, i11, i50, aVar);
                        g0VarP.b(objD2);
                        aVar.f31270c = objD2;
                        eVar.add(objD2);
                        i49 = i50;
                    }
                    return iJ;
                }
                return i10;
            default:
                return i10;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void J(Object obj, long j10, C2888k c2888k, g0 g0Var, C2893p c2893p) throws IOException {
        int iW;
        C2902z.e eVarA = this.l.a(j10, obj);
        int i10 = c2888k.f31332b;
        if ((i10 & 7) != 3) {
            throw A.c();
        }
        do {
            Object objD = g0Var.d();
            c2888k.b(objD, g0Var, c2893p);
            g0Var.b(objD);
            eVarA.add(objD);
            AbstractC2887j abstractC2887j = c2888k.f31331a;
            if (abstractC2887j.e() || c2888k.f31334d != 0) {
                return;
            } else {
                iW = abstractC2887j.w();
            }
        } while (iW == i10);
        c2888k.f31334d = iW;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void K(Object obj, int i10, C2888k c2888k, g0 g0Var, C2893p c2893p) throws IOException {
        int iW;
        C2902z.e eVarA = this.l.a(i10 & 1048575, obj);
        int i11 = c2888k.f31332b;
        if ((i11 & 7) != 2) {
            throw A.c();
        }
        do {
            Object objD = g0Var.d();
            c2888k.c(objD, g0Var, c2893p);
            g0Var.b(objD);
            eVarA.add(objD);
            AbstractC2887j abstractC2887j = c2888k.f31331a;
            if (abstractC2887j.e() || c2888k.f31334d != 0) {
                return;
            } else {
                iW = abstractC2887j.w();
            }
        } while (iW == i11);
        c2888k.f31334d = iW;
    }

    public final void L(int i10, C2888k c2888k, Object obj) throws IOException {
        if ((536870912 & i10) != 0) {
            c2888k.v(2);
            p0.p(i10 & 1048575, obj, c2888k.f31331a.v());
        } else if (!this.f31248g) {
            p0.p(i10 & 1048575, obj, c2888k.e());
        } else {
            c2888k.v(2);
            p0.p(i10 & 1048575, obj, c2888k.f31331a.u());
        }
    }

    public final void M(int i10, C2888k c2888k, Object obj) throws IOException {
        boolean z10 = (536870912 & i10) != 0;
        F f10 = this.l;
        if (z10) {
            c2888k.r(f10.a(i10 & 1048575, obj), true);
        } else {
            c2888k.r(f10.a(i10 & 1048575, obj), false);
        }
    }

    public final void O(int i10, Object obj) {
        int i11 = this.f31242a[i10 + 2];
        long j10 = 1048575 & i11;
        if (j10 == 1048575) {
            return;
        }
        p0.n((1 << (i11 >>> 20)) | p0.f31362c.g(j10, obj), j10, obj);
    }

    public final void P(int i10, int i11, Object obj) {
        p0.n(i10, this.f31242a[i11 + 2] & 1048575, obj);
    }

    public final int Q(int i10, int i11) {
        int[] iArr = this.f31242a;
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

    public final void R(T t9, int i10, Object obj) {
        f31241q.putObject(t9, U(i10) & 1048575, obj);
        O(i10, t9);
    }

    public final void S(int i10, int i11, Object obj, Object obj2) {
        f31241q.putObject(obj, U(i11) & 1048575, obj2);
        P(i10, i11, obj);
    }

    public final int U(int i10) {
        return this.f31242a[i10 + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void V(T t9, t0 t0Var) throws IOException {
        Map.Entry entry;
        char c10;
        int i10;
        boolean z10;
        V<T> v9 = this;
        boolean z11 = v9.f31247f;
        AbstractC2894q<?> abstractC2894q = v9.f31254n;
        if (z11) {
            C2896t<T> c2896tC = abstractC2894q.c(t9);
            if (c2896tC.f31373a.isEmpty()) {
                entry = null;
            } else {
                entry = (Map.Entry) c2896tC.f().next();
            }
        } else {
            entry = null;
        }
        int[] iArr = v9.f31242a;
        int length = iArr.length;
        Unsafe unsafe = f31241q;
        int i11 = 1048575;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13 += 3) {
            int iU = v9.U(i13);
            int i14 = iArr[i13];
            int iT = T(iU);
            if (iT <= 17) {
                int i15 = iArr[i13 + 2];
                c10 = 1;
                int i16 = i15 & 1048575;
                if (i16 != i11) {
                    i12 = i16 == 1048575 ? 0 : unsafe.getInt(t9, i16);
                    i11 = i16;
                }
                i10 = 1 << (i15 >>> 20);
            } else {
                c10 = 1;
                i10 = 0;
            }
            if (entry != null) {
                abstractC2894q.a(entry);
                if (i14 >= 0) {
                    abstractC2894q.j(entry);
                    throw null;
                }
            }
            long j10 = iU & 1048575;
            switch (iT) {
                case 0:
                    if (v9.s(t9, i13, i11, i12, i10)) {
                        double dE = p0.f31362c.e(j10, t9);
                        AbstractC2889l abstractC2889l = ((C2890m) t0Var).f31345a;
                        abstractC2889l.getClass();
                        abstractC2889l.q(i14, Double.doubleToRawLongBits(dE));
                    }
                    break;
                case 1:
                    if (v9.s(t9, i13, i11, i12, i10)) {
                        float f10 = p0.f31362c.f(j10, t9);
                        AbstractC2889l abstractC2889l2 = ((C2890m) t0Var).f31345a;
                        abstractC2889l2.getClass();
                        abstractC2889l2.o(i14, Float.floatToRawIntBits(f10));
                    }
                    v9 = this;
                    break;
                case 2:
                    if (v9.s(t9, i13, i11, i12, i10)) {
                        ((C2890m) t0Var).f31345a.B(i14, unsafe.getLong(t9, j10));
                    }
                    v9 = this;
                    break;
                case 3:
                    if (v9.s(t9, i13, i11, i12, i10)) {
                        ((C2890m) t0Var).f31345a.B(i14, unsafe.getLong(t9, j10));
                    }
                    v9 = this;
                    break;
                case 4:
                    if (v9.s(t9, i13, i11, i12, i10)) {
                        ((C2890m) t0Var).f31345a.s(i14, unsafe.getInt(t9, j10));
                    }
                    v9 = this;
                    break;
                case 5:
                    if (v9.s(t9, i13, i11, i12, i10)) {
                        ((C2890m) t0Var).f31345a.q(i14, unsafe.getLong(t9, j10));
                    }
                    v9 = this;
                    break;
                case 6:
                    if (v9.s(t9, i13, i11, i12, i10)) {
                        ((C2890m) t0Var).f31345a.o(i14, unsafe.getInt(t9, j10));
                    }
                    v9 = this;
                    break;
                case 7:
                    if (v9.s(t9, i13, i11, i12, i10)) {
                        ((C2890m) t0Var).f31345a.m(i14, p0.f31362c.c(j10, t9));
                    }
                    v9 = this;
                    break;
                case 8:
                    if (v9.s(t9, i13, i11, i12, i10)) {
                        X(i14, unsafe.getObject(t9, j10), t0Var);
                    }
                    v9 = this;
                    break;
                case 9:
                    if (v9.s(t9, i13, i11, i12, i10)) {
                        ((C2890m) t0Var).f31345a.u(i14, (S) unsafe.getObject(t9, j10), v9.p(i13));
                    }
                    break;
                case 10:
                    if (v9.s(t9, i13, i11, i12, i10)) {
                        ((C2890m) t0Var).a(i14, (AbstractC2886i) unsafe.getObject(t9, j10));
                    }
                    v9 = this;
                    break;
                case 11:
                    if (v9.s(t9, i13, i11, i12, i10)) {
                        ((C2890m) t0Var).f31345a.z(i14, unsafe.getInt(t9, j10));
                    }
                    v9 = this;
                    break;
                case 12:
                    if (v9.s(t9, i13, i11, i12, i10)) {
                        ((C2890m) t0Var).f31345a.s(i14, unsafe.getInt(t9, j10));
                    }
                    v9 = this;
                    break;
                case 13:
                    if (v9.s(t9, i13, i11, i12, i10)) {
                        ((C2890m) t0Var).f31345a.o(i14, unsafe.getInt(t9, j10));
                    }
                    v9 = this;
                    break;
                case 14:
                    if (v9.s(t9, i13, i11, i12, i10)) {
                        ((C2890m) t0Var).f31345a.q(i14, unsafe.getLong(t9, j10));
                    }
                    v9 = this;
                    break;
                case 15:
                    if (v9.s(t9, i13, i11, i12, i10)) {
                        int i17 = unsafe.getInt(t9, j10);
                        ((C2890m) t0Var).f31345a.z(i14, (i17 >> 31) ^ (i17 << 1));
                    }
                    v9 = this;
                    break;
                case 16:
                    if (v9.s(t9, i13, i11, i12, i10)) {
                        long j11 = unsafe.getLong(t9, j10);
                        ((C2890m) t0Var).f31345a.B(i14, (j11 << 1) ^ (j11 >> 63));
                    }
                    v9 = this;
                    break;
                case 17:
                    if (v9.s(t9, i13, i11, i12, i10)) {
                        ((C2890m) t0Var).b(i14, unsafe.getObject(t9, j10), v9.p(i13));
                    }
                    break;
                case 18:
                    z10 = false;
                    h0.p(iArr[i13], (List) unsafe.getObject(t9, j10), t0Var, false);
                    break;
                case 19:
                    z10 = false;
                    h0.t(iArr[i13], (List) unsafe.getObject(t9, j10), t0Var, false);
                    break;
                case 20:
                    z10 = false;
                    h0.w(iArr[i13], (List) unsafe.getObject(t9, j10), t0Var, false);
                    break;
                case 21:
                    z10 = false;
                    h0.E(iArr[i13], (List) unsafe.getObject(t9, j10), t0Var, false);
                    break;
                case 22:
                    z10 = false;
                    h0.v(iArr[i13], (List) unsafe.getObject(t9, j10), t0Var, false);
                    break;
                case 23:
                    z10 = false;
                    h0.s(iArr[i13], (List) unsafe.getObject(t9, j10), t0Var, false);
                    break;
                case 24:
                    z10 = false;
                    h0.r(iArr[i13], (List) unsafe.getObject(t9, j10), t0Var, false);
                    break;
                case 25:
                    z10 = false;
                    h0.n(iArr[i13], (List) unsafe.getObject(t9, j10), t0Var, false);
                    break;
                case 26:
                    h0.C(iArr[i13], (List) unsafe.getObject(t9, j10), t0Var);
                    break;
                case 27:
                    h0.x(iArr[i13], (List) unsafe.getObject(t9, j10), t0Var, v9.p(i13));
                    break;
                case 28:
                    h0.o(iArr[i13], (List) unsafe.getObject(t9, j10), t0Var);
                    break;
                case 29:
                    z10 = false;
                    h0.D(iArr[i13], (List) unsafe.getObject(t9, j10), t0Var, false);
                    break;
                case 30:
                    z10 = false;
                    h0.q(iArr[i13], (List) unsafe.getObject(t9, j10), t0Var, false);
                    break;
                case 31:
                    z10 = false;
                    h0.y(iArr[i13], (List) unsafe.getObject(t9, j10), t0Var, false);
                    break;
                case 32:
                    z10 = false;
                    h0.z(iArr[i13], (List) unsafe.getObject(t9, j10), t0Var, false);
                    break;
                case 33:
                    z10 = false;
                    h0.A(iArr[i13], (List) unsafe.getObject(t9, j10), t0Var, false);
                    break;
                case 34:
                    z10 = false;
                    h0.B(iArr[i13], (List) unsafe.getObject(t9, j10), t0Var, false);
                    break;
                case 35:
                    h0.p(iArr[i13], (List) unsafe.getObject(t9, j10), t0Var, c10);
                    break;
                case 36:
                    h0.t(iArr[i13], (List) unsafe.getObject(t9, j10), t0Var, c10);
                    break;
                case 37:
                    h0.w(iArr[i13], (List) unsafe.getObject(t9, j10), t0Var, c10);
                    break;
                case 38:
                    h0.E(iArr[i13], (List) unsafe.getObject(t9, j10), t0Var, c10);
                    break;
                case 39:
                    h0.v(iArr[i13], (List) unsafe.getObject(t9, j10), t0Var, c10);
                    break;
                case 40:
                    h0.s(iArr[i13], (List) unsafe.getObject(t9, j10), t0Var, c10);
                    break;
                case 41:
                    h0.r(iArr[i13], (List) unsafe.getObject(t9, j10), t0Var, c10);
                    break;
                case 42:
                    h0.n(iArr[i13], (List) unsafe.getObject(t9, j10), t0Var, c10);
                    break;
                case 43:
                    h0.D(iArr[i13], (List) unsafe.getObject(t9, j10), t0Var, c10);
                    break;
                case 44:
                    h0.q(iArr[i13], (List) unsafe.getObject(t9, j10), t0Var, c10);
                    break;
                case 45:
                    h0.y(iArr[i13], (List) unsafe.getObject(t9, j10), t0Var, c10);
                    break;
                case 46:
                    h0.z(iArr[i13], (List) unsafe.getObject(t9, j10), t0Var, c10);
                    break;
                case 47:
                    h0.A(iArr[i13], (List) unsafe.getObject(t9, j10), t0Var, c10);
                    break;
                case 48:
                    h0.B(iArr[i13], (List) unsafe.getObject(t9, j10), t0Var, c10);
                    break;
                case 49:
                    h0.u(iArr[i13], (List) unsafe.getObject(t9, j10), t0Var, v9.p(i13));
                    break;
                case 50:
                    v9.W(t0Var, i14, unsafe.getObject(t9, j10), i13);
                    break;
                case 51:
                    if (v9.u(i14, i13, t9)) {
                        double dDoubleValue = ((Double) p0.f31362c.i(j10, t9)).doubleValue();
                        AbstractC2889l abstractC2889l3 = ((C2890m) t0Var).f31345a;
                        abstractC2889l3.getClass();
                        abstractC2889l3.q(i14, Double.doubleToRawLongBits(dDoubleValue));
                    }
                    break;
                case 52:
                    if (v9.u(i14, i13, t9)) {
                        float fFloatValue = ((Float) p0.f31362c.i(j10, t9)).floatValue();
                        AbstractC2889l abstractC2889l4 = ((C2890m) t0Var).f31345a;
                        abstractC2889l4.getClass();
                        abstractC2889l4.o(i14, Float.floatToRawIntBits(fFloatValue));
                    }
                    break;
                case 53:
                    if (v9.u(i14, i13, t9)) {
                        ((C2890m) t0Var).f31345a.B(i14, E(j10, t9));
                    }
                    break;
                case 54:
                    if (v9.u(i14, i13, t9)) {
                        ((C2890m) t0Var).f31345a.B(i14, E(j10, t9));
                    }
                    break;
                case 55:
                    if (v9.u(i14, i13, t9)) {
                        ((C2890m) t0Var).f31345a.s(i14, D(j10, t9));
                    }
                    break;
                case 56:
                    if (v9.u(i14, i13, t9)) {
                        ((C2890m) t0Var).f31345a.q(i14, E(j10, t9));
                    }
                    break;
                case 57:
                    if (v9.u(i14, i13, t9)) {
                        ((C2890m) t0Var).f31345a.o(i14, D(j10, t9));
                    }
                    break;
                case 58:
                    if (v9.u(i14, i13, t9)) {
                        ((C2890m) t0Var).f31345a.m(i14, ((Boolean) p0.f31362c.i(j10, t9)).booleanValue());
                    }
                    break;
                case 59:
                    if (v9.u(i14, i13, t9)) {
                        X(i14, unsafe.getObject(t9, j10), t0Var);
                    }
                    break;
                case 60:
                    if (v9.u(i14, i13, t9)) {
                        ((C2890m) t0Var).f31345a.u(i14, (S) unsafe.getObject(t9, j10), v9.p(i13));
                    }
                    break;
                case 61:
                    if (v9.u(i14, i13, t9)) {
                        ((C2890m) t0Var).a(i14, (AbstractC2886i) unsafe.getObject(t9, j10));
                    }
                    break;
                case 62:
                    if (v9.u(i14, i13, t9)) {
                        ((C2890m) t0Var).f31345a.z(i14, D(j10, t9));
                    }
                    break;
                case 63:
                    if (v9.u(i14, i13, t9)) {
                        ((C2890m) t0Var).f31345a.s(i14, D(j10, t9));
                    }
                    break;
                case 64:
                    if (v9.u(i14, i13, t9)) {
                        ((C2890m) t0Var).f31345a.o(i14, D(j10, t9));
                    }
                    break;
                case 65:
                    if (v9.u(i14, i13, t9)) {
                        ((C2890m) t0Var).f31345a.q(i14, E(j10, t9));
                    }
                    break;
                case 66:
                    if (v9.u(i14, i13, t9)) {
                        int iD = D(j10, t9);
                        ((C2890m) t0Var).f31345a.z(i14, (iD >> 31) ^ (iD << 1));
                    }
                    break;
                case 67:
                    if (v9.u(i14, i13, t9)) {
                        long jE = E(j10, t9);
                        ((C2890m) t0Var).f31345a.B(i14, (jE << c10) ^ (jE >> 63));
                    }
                    break;
                case 68:
                    if (v9.u(i14, i13, t9)) {
                        ((C2890m) t0Var).b(i14, unsafe.getObject(t9, j10), v9.p(i13));
                    }
                    break;
                default:
                    break;
            }
        }
        if (entry != null) {
            abstractC2894q.j(entry);
            throw null;
        }
        m0<?, ?> m0Var = v9.f31253m;
        m0Var.r(m0Var.g(t9), t0Var);
    }

    public final <K, V> void W(t0 t0Var, int i10, Object obj, int i11) throws IOException {
        if (obj != null) {
            Object objO = o(i11);
            M m10 = this.f31255o;
            m10.b(objO);
            L lD = m10.d(obj);
            AbstractC2889l abstractC2889l = ((C2890m) t0Var).f31345a;
            abstractC2889l.getClass();
            Iterator<Map.Entry<K, V>> it = lD.entrySet().iterator();
            if (it.hasNext()) {
                Map.Entry<K, V> next = it.next();
                abstractC2889l.y(i10, 2);
                next.getKey();
                next.getValue();
                throw null;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // androidx.glance.appwidget.protobuf.g0
    public final void a(T t9, T t10) {
        T t11;
        l(t9);
        t10.getClass();
        int i10 = 0;
        while (true) {
            int[] iArr = this.f31242a;
            if (i10 >= iArr.length) {
                T t12 = t9;
                Class<?> cls = h0.f31285a;
                m0<?, ?> m0Var = this.f31253m;
                m0Var.o(t12, m0Var.k(m0Var.g(t12), m0Var.g(t10)));
                if (this.f31247f) {
                    h0.k(this.f31254n, t12, t10);
                    return;
                }
                return;
            }
            int iU = U(i10);
            long j10 = 1048575 & iU;
            int i11 = iArr[i10];
            switch (T(iU)) {
                case 0:
                    if (!r(i10, t10)) {
                        t11 = t9;
                    } else {
                        p0.e eVar = p0.f31362c;
                        t11 = t9;
                        eVar.m(t11, j10, eVar.e(j10, t10));
                        O(i10, t11);
                    }
                    break;
                case 1:
                    if (r(i10, t10)) {
                        p0.e eVar2 = p0.f31362c;
                        eVar2.n(t9, j10, eVar2.f(j10, t10));
                        O(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 2:
                    if (r(i10, t10)) {
                        p0.o(t9, j10, p0.f31362c.h(j10, t10));
                        O(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 3:
                    if (r(i10, t10)) {
                        p0.o(t9, j10, p0.f31362c.h(j10, t10));
                        O(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 4:
                    if (r(i10, t10)) {
                        p0.n(p0.f31362c.g(j10, t10), j10, t9);
                        O(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 5:
                    if (r(i10, t10)) {
                        p0.o(t9, j10, p0.f31362c.h(j10, t10));
                        O(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 6:
                    if (r(i10, t10)) {
                        p0.n(p0.f31362c.g(j10, t10), j10, t9);
                        O(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 7:
                    if (r(i10, t10)) {
                        p0.e eVar3 = p0.f31362c;
                        eVar3.k(eVar3.c(j10, t10), j10, t9);
                        O(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 8:
                    if (r(i10, t10)) {
                        p0.p(j10, t9, p0.f31362c.i(j10, t10));
                        O(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 9:
                    x(t9, i10, t10);
                    t11 = t9;
                    break;
                case 10:
                    if (r(i10, t10)) {
                        p0.p(j10, t9, p0.f31362c.i(j10, t10));
                        O(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 11:
                    if (r(i10, t10)) {
                        p0.n(p0.f31362c.g(j10, t10), j10, t9);
                        O(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 12:
                    if (r(i10, t10)) {
                        p0.n(p0.f31362c.g(j10, t10), j10, t9);
                        O(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 13:
                    if (r(i10, t10)) {
                        p0.n(p0.f31362c.g(j10, t10), j10, t9);
                        O(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 14:
                    if (r(i10, t10)) {
                        p0.o(t9, j10, p0.f31362c.h(j10, t10));
                        O(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 15:
                    if (r(i10, t10)) {
                        p0.n(p0.f31362c.g(j10, t10), j10, t9);
                        O(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 16:
                    if (r(i10, t10)) {
                        p0.o(t9, j10, p0.f31362c.h(j10, t10));
                        O(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 17:
                    x(t9, i10, t10);
                    t11 = t9;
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
                    this.l.b(j10, t9, t10);
                    t11 = t9;
                    break;
                case 50:
                    Class<?> cls2 = h0.f31285a;
                    p0.e eVar4 = p0.f31362c;
                    p0.p(j10, t9, this.f31255o.a(eVar4.i(j10, t9), eVar4.i(j10, t10)));
                    t11 = t9;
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
                    if (u(i11, i10, t10)) {
                        p0.p(j10, t9, p0.f31362c.i(j10, t10));
                        P(i11, i10, t9);
                    }
                    t11 = t9;
                    break;
                case 60:
                    y(t9, i10, t10);
                    t11 = t9;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (u(i11, i10, t10)) {
                        p0.p(j10, t9, p0.f31362c.i(j10, t10));
                        P(i11, i10, t9);
                    }
                    t11 = t9;
                    break;
                case 68:
                    y(t9, i10, t10);
                    t11 = t9;
                    break;
                default:
                    t11 = t9;
                    break;
            }
            i10 += 3;
            t9 = t11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006b  */
    /* JADX WARN: Code duplicated, block: B:27:0x0071  */
    /* JADX WARN: Code duplicated, block: B:40:0x007e A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.glance.appwidget.protobuf.g0
    public final void b(T t9) {
        if (t(t9)) {
            if (t9 instanceof AbstractC2900x) {
                AbstractC2900x abstractC2900x = (AbstractC2900x) t9;
                abstractC2900x.g(Log.LOG_LEVEL_OFF);
                abstractC2900x.memoizedHashCode = 0;
                abstractC2900x.n();
            }
            int[] iArr = this.f31242a;
            int length = iArr.length;
            for (int i10 = 0; i10 < length; i10 += 3) {
                int iU = U(i10);
                long j10 = 1048575 & iU;
                int iT = T(iU);
                if (iT != 9) {
                    if (iT != 60 && iT != 68) {
                        switch (iT) {
                            case 17:
                                if (r(i10, t9)) {
                                    p(i10).b(f31241q.getObject(t9, j10));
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
                                this.l.c(j10, t9);
                                break;
                            case 50:
                                Unsafe unsafe = f31241q;
                                Object object = unsafe.getObject(t9, j10);
                                if (object != null) {
                                    unsafe.putObject(t9, j10, this.f31255o.e(object));
                                }
                                break;
                        }
                    } else if (u(iArr[i10], i10, t9)) {
                        p(i10).b(f31241q.getObject(t9, j10));
                    }
                } else if (r(i10, t9)) {
                    p(i10).b(f31241q.getObject(t9, j10));
                }
            }
            this.f31253m.j(t9);
            if (this.f31247f) {
                this.f31254n.f(t9);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.glance.appwidget.protobuf.g0
    public final boolean c(T t9) {
        int i10;
        int i11;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        while (i14 < this.f31250i) {
            int i15 = this.f31249h[i14];
            int[] iArr = this.f31242a;
            int i16 = iArr[i15];
            int iU = U(i15);
            int i17 = iArr[i15 + 2];
            int i18 = i17 & 1048575;
            int i19 = 1 << (i17 >>> 20);
            if (i18 != i12) {
                if (i18 != 1048575) {
                    i13 = f31241q.getInt(t9, i18);
                }
                i11 = i13;
                i10 = i18;
            } else {
                int i20 = i13;
                i10 = i12;
                i11 = i20;
            }
            if ((268435456 & iU) == 0 || s(t9, i15, i10, i11, i19)) {
                int iT = T(iU);
                if (iT == 9 || iT == 17) {
                    if (s(t9, i15, i10, i11, i19)) {
                        if (!p(i15).c(p0.f31362c.i(iU & 1048575, t9))) {
                        }
                    } else {
                        continue;
                    }
                    i14++;
                    i12 = i10;
                    i13 = i11;
                } else {
                    if (iT != 27) {
                        if (iT == 60 || iT == 68) {
                            if (u(i16, i15, t9)) {
                                if (!p(i15).c(p0.f31362c.i(iU & 1048575, t9))) {
                                }
                            } else {
                                continue;
                            }
                        } else if (iT != 49) {
                            if (iT != 50) {
                                continue;
                            } else {
                                Object objI = p0.f31362c.i(iU & 1048575, t9);
                                M m10 = this.f31255o;
                                if (!m10.d(objI).isEmpty()) {
                                    m10.b(o(i15));
                                    throw null;
                                }
                            }
                        }
                        i14++;
                        i12 = i10;
                        i13 = i11;
                    }
                    List list = (List) p0.f31362c.i(iU & 1048575, t9);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        g0 g0VarP = p(i15);
                        for (int i21 = 0; i21 < list.size(); i21++) {
                            if (g0VarP.c(list.get(i21))) {
                            }
                        }
                    }
                    i14++;
                    i12 = i10;
                    i13 = i11;
                }
            }
            return false;
        }
        if (this.f31247f) {
            this.f31254n.c(t9).d();
        }
        return true;
    }

    @Override // androidx.glance.appwidget.protobuf.g0
    public final T d() {
        return (T) this.f31252k.a(this.f31246e);
    }

    @Override // androidx.glance.appwidget.protobuf.g0
    public final void e(Object obj, C2888k c2888k, C2893p c2893p) throws IOException {
        c2893p.getClass();
        l(obj);
        v(this.f31253m, this.f31254n, obj, c2888k, c2893p);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006e  */
    @Override // androidx.glance.appwidget.protobuf.g0
    public final void f(T t9, t0 t0Var) throws IOException {
        Map.Entry entry;
        Iterator it;
        C2890m c2890m = (C2890m) t0Var;
        c2890m.getClass();
        if (t0.a.ASCENDING != t0.a.DESCENDING) {
            V(t9, t0Var);
            return;
        }
        m0<?, ?> m0Var = this.f31253m;
        m0Var.r(m0Var.g(t9), t0Var);
        boolean z10 = this.f31247f;
        AbstractC2894q<?> abstractC2894q = this.f31254n;
        if (z10) {
            C2896t<T> c2896tC = abstractC2894q.c(t9);
            if (c2896tC.f31373a.isEmpty()) {
                entry = null;
            } else {
                i0 i0Var = c2896tC.f31373a;
                if (i0Var.isEmpty()) {
                    it = Collections.emptyIterator();
                } else if (c2896tC.f31375c) {
                    if (i0Var.f31318f == null) {
                        i0Var.f31318f = new j0.b();
                    }
                    it = new C.b(i0Var.f31318f.iterator());
                } else {
                    if (i0Var.f31318f == null) {
                        i0Var.f31318f = new j0.b();
                    }
                    it = i0Var.f31318f.iterator();
                }
                entry = (Map.Entry) it.next();
            }
        } else {
            entry = null;
        }
        int[] iArr = this.f31242a;
        for (int length = iArr.length - 3; length >= 0; length -= 3) {
            int iU = U(length);
            int i10 = iArr[length];
            if (entry != null) {
                abstractC2894q.a(entry);
                if (i10 < 0) {
                    abstractC2894q.j(entry);
                    throw null;
                }
            }
            switch (T(iU)) {
                case 0:
                    if (r(length, t9)) {
                        double dE = p0.f31362c.e(iU & 1048575, t9);
                        AbstractC2889l abstractC2889l = c2890m.f31345a;
                        abstractC2889l.getClass();
                        abstractC2889l.q(i10, Double.doubleToRawLongBits(dE));
                    }
                    break;
                case 1:
                    if (r(length, t9)) {
                        float f10 = p0.f31362c.f(iU & 1048575, t9);
                        AbstractC2889l abstractC2889l2 = c2890m.f31345a;
                        abstractC2889l2.getClass();
                        abstractC2889l2.o(i10, Float.floatToRawIntBits(f10));
                    }
                    break;
                case 2:
                    if (r(length, t9)) {
                        c2890m.f31345a.B(i10, p0.f31362c.h(iU & 1048575, t9));
                    }
                    break;
                case 3:
                    if (r(length, t9)) {
                        c2890m.f31345a.B(i10, p0.f31362c.h(iU & 1048575, t9));
                    }
                    break;
                case 4:
                    if (r(length, t9)) {
                        c2890m.f31345a.s(i10, p0.f31362c.g(iU & 1048575, t9));
                    }
                    break;
                case 5:
                    if (r(length, t9)) {
                        c2890m.f31345a.q(i10, p0.f31362c.h(iU & 1048575, t9));
                    }
                    break;
                case 6:
                    if (r(length, t9)) {
                        c2890m.f31345a.o(i10, p0.f31362c.g(iU & 1048575, t9));
                    }
                    break;
                case 7:
                    if (r(length, t9)) {
                        c2890m.f31345a.m(i10, p0.f31362c.c(iU & 1048575, t9));
                    }
                    break;
                case 8:
                    if (r(length, t9)) {
                        X(i10, p0.f31362c.i(iU & 1048575, t9), t0Var);
                    }
                    break;
                case 9:
                    if (r(length, t9)) {
                        c2890m.f31345a.u(i10, (S) p0.f31362c.i(iU & 1048575, t9), p(length));
                    }
                    break;
                case 10:
                    if (r(length, t9)) {
                        c2890m.a(i10, (AbstractC2886i) p0.f31362c.i(iU & 1048575, t9));
                    }
                    break;
                case 11:
                    if (r(length, t9)) {
                        c2890m.f31345a.z(i10, p0.f31362c.g(iU & 1048575, t9));
                    }
                    break;
                case 12:
                    if (r(length, t9)) {
                        c2890m.f31345a.s(i10, p0.f31362c.g(iU & 1048575, t9));
                    }
                    break;
                case 13:
                    if (r(length, t9)) {
                        c2890m.f31345a.o(i10, p0.f31362c.g(iU & 1048575, t9));
                    }
                    break;
                case 14:
                    if (r(length, t9)) {
                        c2890m.f31345a.q(i10, p0.f31362c.h(iU & 1048575, t9));
                    }
                    break;
                case 15:
                    if (r(length, t9)) {
                        int iG = p0.f31362c.g(iU & 1048575, t9);
                        c2890m.f31345a.z(i10, (iG >> 31) ^ (iG << 1));
                    }
                    break;
                case 16:
                    if (r(length, t9)) {
                        long jH = p0.f31362c.h(iU & 1048575, t9);
                        c2890m.f31345a.B(i10, (jH << 1) ^ (jH >> 63));
                    }
                    break;
                case 17:
                    if (r(length, t9)) {
                        c2890m.b(i10, p0.f31362c.i(iU & 1048575, t9), p(length));
                    }
                    break;
                case 18:
                    h0.p(iArr[length], (List) p0.f31362c.i(iU & 1048575, t9), t0Var, false);
                    break;
                case 19:
                    h0.t(iArr[length], (List) p0.f31362c.i(iU & 1048575, t9), t0Var, false);
                    break;
                case 20:
                    h0.w(iArr[length], (List) p0.f31362c.i(iU & 1048575, t9), t0Var, false);
                    break;
                case 21:
                    h0.E(iArr[length], (List) p0.f31362c.i(iU & 1048575, t9), t0Var, false);
                    break;
                case 22:
                    h0.v(iArr[length], (List) p0.f31362c.i(iU & 1048575, t9), t0Var, false);
                    break;
                case 23:
                    h0.s(iArr[length], (List) p0.f31362c.i(iU & 1048575, t9), t0Var, false);
                    break;
                case 24:
                    h0.r(iArr[length], (List) p0.f31362c.i(iU & 1048575, t9), t0Var, false);
                    break;
                case 25:
                    h0.n(iArr[length], (List) p0.f31362c.i(iU & 1048575, t9), t0Var, false);
                    break;
                case 26:
                    h0.C(iArr[length], (List) p0.f31362c.i(iU & 1048575, t9), t0Var);
                    break;
                case 27:
                    h0.x(iArr[length], (List) p0.f31362c.i(iU & 1048575, t9), t0Var, p(length));
                    break;
                case 28:
                    h0.o(iArr[length], (List) p0.f31362c.i(iU & 1048575, t9), t0Var);
                    break;
                case 29:
                    h0.D(iArr[length], (List) p0.f31362c.i(iU & 1048575, t9), t0Var, false);
                    break;
                case 30:
                    h0.q(iArr[length], (List) p0.f31362c.i(iU & 1048575, t9), t0Var, false);
                    break;
                case 31:
                    h0.y(iArr[length], (List) p0.f31362c.i(iU & 1048575, t9), t0Var, false);
                    break;
                case 32:
                    h0.z(iArr[length], (List) p0.f31362c.i(iU & 1048575, t9), t0Var, false);
                    break;
                case 33:
                    h0.A(iArr[length], (List) p0.f31362c.i(iU & 1048575, t9), t0Var, false);
                    break;
                case 34:
                    h0.B(iArr[length], (List) p0.f31362c.i(iU & 1048575, t9), t0Var, false);
                    break;
                case 35:
                    h0.p(iArr[length], (List) p0.f31362c.i(iU & 1048575, t9), t0Var, true);
                    break;
                case 36:
                    h0.t(iArr[length], (List) p0.f31362c.i(iU & 1048575, t9), t0Var, true);
                    break;
                case 37:
                    h0.w(iArr[length], (List) p0.f31362c.i(iU & 1048575, t9), t0Var, true);
                    break;
                case 38:
                    h0.E(iArr[length], (List) p0.f31362c.i(iU & 1048575, t9), t0Var, true);
                    break;
                case 39:
                    h0.v(iArr[length], (List) p0.f31362c.i(iU & 1048575, t9), t0Var, true);
                    break;
                case 40:
                    h0.s(iArr[length], (List) p0.f31362c.i(iU & 1048575, t9), t0Var, true);
                    break;
                case 41:
                    h0.r(iArr[length], (List) p0.f31362c.i(iU & 1048575, t9), t0Var, true);
                    break;
                case 42:
                    h0.n(iArr[length], (List) p0.f31362c.i(iU & 1048575, t9), t0Var, true);
                    break;
                case 43:
                    h0.D(iArr[length], (List) p0.f31362c.i(iU & 1048575, t9), t0Var, true);
                    break;
                case 44:
                    h0.q(iArr[length], (List) p0.f31362c.i(iU & 1048575, t9), t0Var, true);
                    break;
                case 45:
                    h0.y(iArr[length], (List) p0.f31362c.i(iU & 1048575, t9), t0Var, true);
                    break;
                case 46:
                    h0.z(iArr[length], (List) p0.f31362c.i(iU & 1048575, t9), t0Var, true);
                    break;
                case 47:
                    h0.A(iArr[length], (List) p0.f31362c.i(iU & 1048575, t9), t0Var, true);
                    break;
                case 48:
                    h0.B(iArr[length], (List) p0.f31362c.i(iU & 1048575, t9), t0Var, true);
                    break;
                case 49:
                    h0.u(iArr[length], (List) p0.f31362c.i(iU & 1048575, t9), t0Var, p(length));
                    break;
                case 50:
                    W(t0Var, i10, p0.f31362c.i(iU & 1048575, t9), length);
                    break;
                case 51:
                    if (u(i10, length, t9)) {
                        double dDoubleValue = ((Double) p0.f31362c.i(iU & 1048575, t9)).doubleValue();
                        AbstractC2889l abstractC2889l3 = c2890m.f31345a;
                        abstractC2889l3.getClass();
                        abstractC2889l3.q(i10, Double.doubleToRawLongBits(dDoubleValue));
                    }
                    break;
                case 52:
                    if (u(i10, length, t9)) {
                        float fFloatValue = ((Float) p0.f31362c.i(iU & 1048575, t9)).floatValue();
                        AbstractC2889l abstractC2889l4 = c2890m.f31345a;
                        abstractC2889l4.getClass();
                        abstractC2889l4.o(i10, Float.floatToRawIntBits(fFloatValue));
                    }
                    break;
                case 53:
                    if (u(i10, length, t9)) {
                        c2890m.f31345a.B(i10, E(iU & 1048575, t9));
                    }
                    break;
                case 54:
                    if (u(i10, length, t9)) {
                        c2890m.f31345a.B(i10, E(iU & 1048575, t9));
                    }
                    break;
                case 55:
                    if (u(i10, length, t9)) {
                        c2890m.f31345a.s(i10, D(iU & 1048575, t9));
                    }
                    break;
                case 56:
                    if (u(i10, length, t9)) {
                        c2890m.f31345a.q(i10, E(iU & 1048575, t9));
                    }
                    break;
                case 57:
                    if (u(i10, length, t9)) {
                        c2890m.f31345a.o(i10, D(iU & 1048575, t9));
                    }
                    break;
                case 58:
                    if (u(i10, length, t9)) {
                        c2890m.f31345a.m(i10, ((Boolean) p0.f31362c.i(iU & 1048575, t9)).booleanValue());
                    }
                    break;
                case 59:
                    if (u(i10, length, t9)) {
                        X(i10, p0.f31362c.i(iU & 1048575, t9), t0Var);
                    }
                    break;
                case 60:
                    if (u(i10, length, t9)) {
                        c2890m.f31345a.u(i10, (S) p0.f31362c.i(iU & 1048575, t9), p(length));
                    }
                    break;
                case 61:
                    if (u(i10, length, t9)) {
                        c2890m.a(i10, (AbstractC2886i) p0.f31362c.i(iU & 1048575, t9));
                    }
                    break;
                case 62:
                    if (u(i10, length, t9)) {
                        c2890m.f31345a.z(i10, D(iU & 1048575, t9));
                    }
                    break;
                case 63:
                    if (u(i10, length, t9)) {
                        c2890m.f31345a.s(i10, D(iU & 1048575, t9));
                    }
                    break;
                case 64:
                    if (u(i10, length, t9)) {
                        c2890m.f31345a.o(i10, D(iU & 1048575, t9));
                    }
                    break;
                case 65:
                    if (u(i10, length, t9)) {
                        c2890m.f31345a.q(i10, E(iU & 1048575, t9));
                    }
                    break;
                case 66:
                    if (u(i10, length, t9)) {
                        int iD = D(iU & 1048575, t9);
                        c2890m.f31345a.z(i10, (iD >> 31) ^ (iD << 1));
                    }
                    break;
                case 67:
                    if (u(i10, length, t9)) {
                        long jE = E(iU & 1048575, t9);
                        c2890m.f31345a.B(i10, (jE << 1) ^ (jE >> 63));
                    }
                    break;
                case 68:
                    if (u(i10, length, t9)) {
                        c2890m.b(i10, p0.f31362c.i(iU & 1048575, t9), p(length));
                    }
                    break;
            }
        }
        if (entry == null) {
            return;
        }
        abstractC2894q.j(entry);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00e1 A[PHI: r3
      0x00e1: PHI (r3v32 int) = (r3v10 int), (r3v33 int) binds: [B:83:0x0216, B:41:0x00df] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.glance.appwidget.protobuf.g0
    public final int g(AbstractC2900x abstractC2900x) {
        int i10;
        int iB;
        int i11;
        int[] iArr = this.f31242a;
        int length = iArr.length;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13 += 3) {
            int iU = U(i13);
            int i14 = iArr[i13];
            long j10 = 1048575 & iU;
            int i15 = 1237;
            int iHashCode = 37;
            switch (T(iU)) {
                case 0:
                    i10 = i12 * 53;
                    iB = C2902z.b(Double.doubleToLongBits(p0.f31362c.e(j10, abstractC2900x)));
                    i12 = iB + i10;
                    break;
                case 1:
                    i10 = i12 * 53;
                    iB = Float.floatToIntBits(p0.f31362c.f(j10, abstractC2900x));
                    i12 = iB + i10;
                    break;
                case 2:
                    i10 = i12 * 53;
                    iB = C2902z.b(p0.f31362c.h(j10, abstractC2900x));
                    i12 = iB + i10;
                    break;
                case 3:
                    i10 = i12 * 53;
                    iB = C2902z.b(p0.f31362c.h(j10, abstractC2900x));
                    i12 = iB + i10;
                    break;
                case 4:
                    i10 = i12 * 53;
                    iB = p0.f31362c.g(j10, abstractC2900x);
                    i12 = iB + i10;
                    break;
                case 5:
                    i10 = i12 * 53;
                    iB = C2902z.b(p0.f31362c.h(j10, abstractC2900x));
                    i12 = iB + i10;
                    break;
                case 6:
                    i10 = i12 * 53;
                    iB = p0.f31362c.g(j10, abstractC2900x);
                    i12 = iB + i10;
                    break;
                case 7:
                    i11 = i12 * 53;
                    boolean zC = p0.f31362c.c(j10, abstractC2900x);
                    Charset charset = C2902z.f31389a;
                    if (zC) {
                        i15 = 1231;
                    }
                    i12 = i15 + i11;
                    break;
                case 8:
                    i10 = i12 * 53;
                    iB = ((String) p0.f31362c.i(j10, abstractC2900x)).hashCode();
                    i12 = iB + i10;
                    break;
                case 9:
                    Object objI = p0.f31362c.i(j10, abstractC2900x);
                    if (objI != null) {
                        iHashCode = objI.hashCode();
                    }
                    i12 = (i12 * 53) + iHashCode;
                    break;
                case 10:
                    i10 = i12 * 53;
                    iB = p0.f31362c.i(j10, abstractC2900x).hashCode();
                    i12 = iB + i10;
                    break;
                case 11:
                    i10 = i12 * 53;
                    iB = p0.f31362c.g(j10, abstractC2900x);
                    i12 = iB + i10;
                    break;
                case 12:
                    i10 = i12 * 53;
                    iB = p0.f31362c.g(j10, abstractC2900x);
                    i12 = iB + i10;
                    break;
                case 13:
                    i10 = i12 * 53;
                    iB = p0.f31362c.g(j10, abstractC2900x);
                    i12 = iB + i10;
                    break;
                case 14:
                    i10 = i12 * 53;
                    iB = C2902z.b(p0.f31362c.h(j10, abstractC2900x));
                    i12 = iB + i10;
                    break;
                case 15:
                    i10 = i12 * 53;
                    iB = p0.f31362c.g(j10, abstractC2900x);
                    i12 = iB + i10;
                    break;
                case 16:
                    i10 = i12 * 53;
                    iB = C2902z.b(p0.f31362c.h(j10, abstractC2900x));
                    i12 = iB + i10;
                    break;
                case 17:
                    Object objI2 = p0.f31362c.i(j10, abstractC2900x);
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
                    iB = p0.f31362c.i(j10, abstractC2900x).hashCode();
                    i12 = iB + i10;
                    break;
                case 50:
                    i10 = i12 * 53;
                    iB = p0.f31362c.i(j10, abstractC2900x).hashCode();
                    i12 = iB + i10;
                    break;
                case 51:
                    if (u(i14, i13, abstractC2900x)) {
                        i10 = i12 * 53;
                        iB = C2902z.b(Double.doubleToLongBits(((Double) p0.f31362c.i(j10, abstractC2900x)).doubleValue()));
                        i12 = iB + i10;
                    }
                    break;
                case 52:
                    if (u(i14, i13, abstractC2900x)) {
                        i10 = i12 * 53;
                        iB = Float.floatToIntBits(((Float) p0.f31362c.i(j10, abstractC2900x)).floatValue());
                        i12 = iB + i10;
                    }
                    break;
                case 53:
                    if (u(i14, i13, abstractC2900x)) {
                        i10 = i12 * 53;
                        iB = C2902z.b(E(j10, abstractC2900x));
                        i12 = iB + i10;
                    }
                    break;
                case 54:
                    if (u(i14, i13, abstractC2900x)) {
                        i10 = i12 * 53;
                        iB = C2902z.b(E(j10, abstractC2900x));
                        i12 = iB + i10;
                    }
                    break;
                case 55:
                    if (u(i14, i13, abstractC2900x)) {
                        i10 = i12 * 53;
                        iB = D(j10, abstractC2900x);
                        i12 = iB + i10;
                    }
                    break;
                case 56:
                    if (u(i14, i13, abstractC2900x)) {
                        i10 = i12 * 53;
                        iB = C2902z.b(E(j10, abstractC2900x));
                        i12 = iB + i10;
                    }
                    break;
                case 57:
                    if (u(i14, i13, abstractC2900x)) {
                        i10 = i12 * 53;
                        iB = D(j10, abstractC2900x);
                        i12 = iB + i10;
                    }
                    break;
                case 58:
                    if (u(i14, i13, abstractC2900x)) {
                        i11 = i12 * 53;
                        boolean zBooleanValue = ((Boolean) p0.f31362c.i(j10, abstractC2900x)).booleanValue();
                        Charset charset2 = C2902z.f31389a;
                        if (zBooleanValue) {
                            i15 = 1231;
                        }
                        i12 = i15 + i11;
                    }
                    break;
                case 59:
                    if (u(i14, i13, abstractC2900x)) {
                        i10 = i12 * 53;
                        iB = ((String) p0.f31362c.i(j10, abstractC2900x)).hashCode();
                        i12 = iB + i10;
                    }
                    break;
                case 60:
                    if (u(i14, i13, abstractC2900x)) {
                        i10 = i12 * 53;
                        iB = p0.f31362c.i(j10, abstractC2900x).hashCode();
                        i12 = iB + i10;
                    }
                    break;
                case 61:
                    if (u(i14, i13, abstractC2900x)) {
                        i10 = i12 * 53;
                        iB = p0.f31362c.i(j10, abstractC2900x).hashCode();
                        i12 = iB + i10;
                    }
                    break;
                case 62:
                    if (u(i14, i13, abstractC2900x)) {
                        i10 = i12 * 53;
                        iB = D(j10, abstractC2900x);
                        i12 = iB + i10;
                    }
                    break;
                case 63:
                    if (u(i14, i13, abstractC2900x)) {
                        i10 = i12 * 53;
                        iB = D(j10, abstractC2900x);
                        i12 = iB + i10;
                    }
                    break;
                case 64:
                    if (u(i14, i13, abstractC2900x)) {
                        i10 = i12 * 53;
                        iB = D(j10, abstractC2900x);
                        i12 = iB + i10;
                    }
                    break;
                case 65:
                    if (u(i14, i13, abstractC2900x)) {
                        i10 = i12 * 53;
                        iB = C2902z.b(E(j10, abstractC2900x));
                        i12 = iB + i10;
                    }
                    break;
                case 66:
                    if (u(i14, i13, abstractC2900x)) {
                        i10 = i12 * 53;
                        iB = D(j10, abstractC2900x);
                        i12 = iB + i10;
                    }
                    break;
                case 67:
                    if (u(i14, i13, abstractC2900x)) {
                        i10 = i12 * 53;
                        iB = C2902z.b(E(j10, abstractC2900x));
                        i12 = iB + i10;
                    }
                    break;
                case 68:
                    if (u(i14, i13, abstractC2900x)) {
                        i10 = i12 * 53;
                        iB = p0.f31362c.i(j10, abstractC2900x).hashCode();
                        i12 = iB + i10;
                    }
                    break;
            }
        }
        int iHashCode2 = this.f31253m.g(abstractC2900x).hashCode() + (i12 * 53);
        if (!this.f31247f) {
            return iHashCode2;
        }
        return this.f31254n.c(abstractC2900x).f31373a.hashCode() + (iHashCode2 * 53);
    }

    @Override // androidx.glance.appwidget.protobuf.g0
    public final void h(T t9, byte[] bArr, int i10, int i11, C2882e.a aVar) throws IOException {
        G(t9, bArr, i10, i11, 0, aVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:140:0x0380 A[PHI: r18
      0x0380: PHI (r18v47 int) = 
      (r18v30 int)
      (r18v31 int)
      (r18v32 int)
      (r18v36 int)
      (r18v38 int)
      (r18v39 int)
      (r18v40 int)
      (r18v44 int)
      (r18v48 int)
     binds: [B:214:0x0540, B:210:0x0524, B:206:0x0508, B:178:0x0477, B:160:0x0407, B:156:0x03ed, B:152:0x03d3, B:145:0x039d, B:139:0x037e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.glance.appwidget.protobuf.g0
    public final int i(AbstractC2878a abstractC2878a) {
        int i10;
        int i11;
        int iH;
        int iH2;
        int iH3;
        int iJ;
        int iH4;
        int iJ2;
        int iH5;
        int iH6;
        int iB;
        int iH7;
        int size;
        int i12;
        int iH8;
        int iH9;
        int size2;
        int iH10;
        int i13;
        int iE;
        int iH11;
        int iH12;
        int iH13;
        int iJ3;
        int iH14;
        int iJ4;
        int iH15;
        V v9 = this;
        AbstractC2878a abstractC2878a2 = abstractC2878a;
        int i14 = 1;
        Unsafe unsafe = f31241q;
        int i15 = 0;
        int i16 = 0;
        int iB2 = 0;
        int i17 = 1048575;
        while (true) {
            int[] iArr = v9.f31242a;
            if (i15 >= iArr.length) {
                m0<?, ?> m0Var = v9.f31253m;
                int iH16 = m0Var.h(m0Var.g(abstractC2878a2)) + iB2;
                if (!v9.f31247f) {
                    return iH16;
                }
                i0 i0Var = v9.f31254n.c(abstractC2878a2).f31373a;
                int size3 = i0Var.f31313a.size();
                int iB3 = 0;
                for (int i18 = 0; i18 < size3; i18++) {
                    Map.Entry<C2896t.b<Object>, Object> entryC = i0Var.c(i18);
                    iB3 += C2896t.b(entryC.getKey(), entryC.getValue());
                }
                for (Map.Entry entry : i0Var.d()) {
                    iB3 += C2896t.b((C2896t.b) entry.getKey(), entry.getValue());
                }
                return iH16 + iB3;
            }
            int iU = v9.U(i15);
            int iT = T(iU);
            int i19 = iArr[i15];
            int i20 = iArr[i15 + 2];
            int i21 = i20 & 1048575;
            if (iT <= 17) {
                if (i21 != i17) {
                    i16 = i21 == 1048575 ? 0 : unsafe.getInt(abstractC2878a2, i21);
                    i17 = i21;
                }
                i10 = i14 << (i20 >>> 20);
            } else {
                i10 = 0;
            }
            long j10 = iU & 1048575;
            if (iT >= EnumC2897u.DOUBLE_LIST_PACKED.a()) {
                EnumC2897u.SINT64_LIST_PACKED.a();
            }
            switch (iT) {
                case 0:
                    i11 = i14;
                    if (v9.s(abstractC2878a2, i15, i17, i16, i10)) {
                        iH = AbstractC2889l.h(i19) + 8;
                        iB2 += iH;
                    }
                    break;
                case 1:
                    i11 = i14;
                    if (v9.s(abstractC2878a2, i15, i17, i16, i10)) {
                        iH2 = AbstractC2889l.h(i19);
                        iH6 = iH2 + 4;
                        iB2 += iH6;
                    }
                    v9 = this;
                    abstractC2878a2 = abstractC2878a;
                    break;
                case 2:
                    i11 = i14;
                    if (v9.s(abstractC2878a2, i15, i17, i16, i10)) {
                        long j11 = unsafe.getLong(abstractC2878a2, j10);
                        iH3 = AbstractC2889l.h(i19);
                        iJ = AbstractC2889l.j(j11);
                        iB2 += iJ + iH3;
                    }
                    v9 = this;
                    break;
                case 3:
                    i11 = i14;
                    if (v9.s(abstractC2878a2, i15, i17, i16, i10)) {
                        long j12 = unsafe.getLong(abstractC2878a2, j10);
                        iH3 = AbstractC2889l.h(i19);
                        iJ = AbstractC2889l.j(j12);
                        iB2 += iJ + iH3;
                    }
                    v9 = this;
                    break;
                case 4:
                    i11 = i14;
                    if (v9.s(abstractC2878a2, i15, i17, i16, i10)) {
                        int i22 = unsafe.getInt(abstractC2878a2, j10);
                        iH4 = AbstractC2889l.h(i19);
                        iJ2 = AbstractC2889l.j(i22);
                        iB = iJ2 + iH4;
                        iB2 += iB;
                    }
                    v9 = this;
                    break;
                case 5:
                    i11 = i14;
                    if (v9.s(abstractC2878a2, i15, i17, i16, i10)) {
                        iH5 = AbstractC2889l.h(i19);
                        iH6 = iH5 + 8;
                        iB2 += iH6;
                    }
                    v9 = this;
                    abstractC2878a2 = abstractC2878a;
                    break;
                case 6:
                    i11 = i14;
                    if (v9.s(abstractC2878a2, i15, i17, i16, i10)) {
                        iH2 = AbstractC2889l.h(i19);
                        iH6 = iH2 + 4;
                        iB2 += iH6;
                    }
                    v9 = this;
                    abstractC2878a2 = abstractC2878a;
                    break;
                case 7:
                    i11 = i14;
                    if (v9.s(abstractC2878a2, i15, i17, i16, i10)) {
                        iH6 = AbstractC2889l.h(i19) + 1;
                        iB2 += iH6;
                    }
                    v9 = this;
                    abstractC2878a2 = abstractC2878a;
                    break;
                case 8:
                    i11 = i14;
                    if (v9.s(abstractC2878a2, i15, i17, i16, i10)) {
                        Object object = unsafe.getObject(abstractC2878a2, j10);
                        iB2 = (object instanceof AbstractC2886i ? AbstractC2889l.b(i19, (AbstractC2886i) object) : AbstractC2889l.g((String) object) + AbstractC2889l.h(i19)) + iB2;
                    }
                    v9 = this;
                    break;
                case 9:
                    i11 = i14;
                    if (v9.s(abstractC2878a2, i15, i17, i16, i10)) {
                        Object object2 = unsafe.getObject(abstractC2878a2, j10);
                        g0 g0VarP = v9.p(i15);
                        Class<?> cls = h0.f31285a;
                        if (object2 instanceof D) {
                            iH = AbstractC2889l.d((D) object2) + AbstractC2889l.h(i19);
                        } else {
                            int iH17 = AbstractC2889l.h(i19);
                            int iE2 = ((AbstractC2878a) ((S) object2)).e(g0VarP);
                            iH = AbstractC2889l.i(iE2) + iE2 + iH17;
                        }
                        iB2 += iH;
                    }
                    break;
                case 10:
                    i11 = i14;
                    if (v9.s(abstractC2878a2, i15, i17, i16, i10)) {
                        iB = AbstractC2889l.b(i19, (AbstractC2886i) unsafe.getObject(abstractC2878a2, j10));
                        iB2 += iB;
                    }
                    v9 = this;
                    break;
                case 11:
                    i11 = i14;
                    if (v9.s(abstractC2878a2, i15, i17, i16, i10)) {
                        int i23 = unsafe.getInt(abstractC2878a2, j10);
                        iH4 = AbstractC2889l.h(i19);
                        iJ2 = AbstractC2889l.i(i23);
                        iB = iJ2 + iH4;
                        iB2 += iB;
                    }
                    v9 = this;
                    break;
                case 12:
                    i11 = i14;
                    if (v9.s(abstractC2878a2, i15, i17, i16, i10)) {
                        int i24 = unsafe.getInt(abstractC2878a2, j10);
                        iH4 = AbstractC2889l.h(i19);
                        iJ2 = AbstractC2889l.j(i24);
                        iB = iJ2 + iH4;
                        iB2 += iB;
                    }
                    v9 = this;
                    break;
                case 13:
                    i11 = i14;
                    if (v9.s(abstractC2878a2, i15, i17, i16, i10)) {
                        iH2 = AbstractC2889l.h(i19);
                        iH6 = iH2 + 4;
                        iB2 += iH6;
                    }
                    v9 = this;
                    abstractC2878a2 = abstractC2878a;
                    break;
                case 14:
                    i11 = i14;
                    if (v9.s(abstractC2878a2, i15, i17, i16, i10)) {
                        iH5 = AbstractC2889l.h(i19);
                        iH6 = iH5 + 8;
                        iB2 += iH6;
                    }
                    v9 = this;
                    abstractC2878a2 = abstractC2878a;
                    break;
                case 15:
                    i11 = i14;
                    if (v9.s(abstractC2878a2, i15, i17, i16, i10)) {
                        int i25 = unsafe.getInt(abstractC2878a2, j10);
                        iH4 = AbstractC2889l.h(i19);
                        iJ2 = AbstractC2889l.e(i25);
                        iB = iJ2 + iH4;
                        iB2 += iB;
                    }
                    v9 = this;
                    break;
                case 16:
                    i11 = i14;
                    if (v9.s(abstractC2878a2, i15, i17, i16, i10)) {
                        long j13 = unsafe.getLong(abstractC2878a2, j10);
                        iH3 = AbstractC2889l.h(i19);
                        iJ = AbstractC2889l.f(j13);
                        iB2 += iJ + iH3;
                    }
                    v9 = this;
                    break;
                case 17:
                    i11 = i14;
                    if (v9.s(abstractC2878a2, i15, i17, i16, i10)) {
                        iH = ((AbstractC2878a) ((S) unsafe.getObject(abstractC2878a2, j10))).e(v9.p(i15)) + (AbstractC2889l.h(i19) * 2);
                        iB2 += iH;
                    }
                    break;
                case 18:
                    i11 = i14;
                    iH = h0.c(i19, (List) unsafe.getObject(abstractC2878a2, j10));
                    iB2 += iH;
                    break;
                case 19:
                    i11 = i14;
                    iH = h0.b(i19, (List) unsafe.getObject(abstractC2878a2, j10));
                    iB2 += iH;
                    break;
                case 20:
                    i11 = i14;
                    List list = (List) unsafe.getObject(abstractC2878a2, j10);
                    Class<?> cls2 = h0.f31285a;
                    if (list.size() == 0) {
                        iH7 = 0;
                    } else {
                        iH7 = (AbstractC2889l.h(i19) * list.size()) + h0.e(list);
                    }
                    iB2 += iH7;
                    break;
                case 21:
                    i11 = i14;
                    List list2 = (List) unsafe.getObject(abstractC2878a2, j10);
                    Class<?> cls3 = h0.f31285a;
                    size = list2.size();
                    if (size == 0) {
                        iH7 = 0;
                    } else {
                        i12 = h0.i(list2);
                        iH8 = AbstractC2889l.h(i19);
                        iH7 = (iH8 * size) + i12;
                    }
                    iB2 += iH7;
                    break;
                case 22:
                    i11 = i14;
                    List list3 = (List) unsafe.getObject(abstractC2878a2, j10);
                    Class<?> cls4 = h0.f31285a;
                    size = list3.size();
                    if (size == 0) {
                        iH7 = 0;
                    } else {
                        i12 = h0.d(list3);
                        iH8 = AbstractC2889l.h(i19);
                        iH7 = (iH8 * size) + i12;
                    }
                    iB2 += iH7;
                    break;
                case 23:
                    i11 = i14;
                    iH = h0.c(i19, (List) unsafe.getObject(abstractC2878a2, j10));
                    iB2 += iH;
                    break;
                case 24:
                    i11 = i14;
                    iH = h0.b(i19, (List) unsafe.getObject(abstractC2878a2, j10));
                    iB2 += iH;
                    break;
                case 25:
                    i11 = i14;
                    List list4 = (List) unsafe.getObject(abstractC2878a2, j10);
                    Class<?> cls5 = h0.f31285a;
                    int size4 = list4.size();
                    iB2 += size4 == 0 ? 0 : (AbstractC2889l.h(i19) + 1) * size4;
                    break;
                case 26:
                    i11 = i14;
                    List list5 = (List) unsafe.getObject(abstractC2878a2, j10);
                    Class<?> cls6 = h0.f31285a;
                    int size5 = list5.size();
                    if (size5 == 0) {
                        iH7 = 0;
                    } else {
                        iH7 = AbstractC2889l.h(i19) * size5;
                        if (list5 instanceof E) {
                            E e10 = (E) list5;
                            for (int i26 = 0; i26 < size5; i26++) {
                                Object objW = e10.w();
                                iH7 = (objW instanceof AbstractC2886i ? AbstractC2889l.c((AbstractC2886i) objW) : AbstractC2889l.g((String) objW)) + iH7;
                            }
                        } else {
                            for (int i27 = 0; i27 < size5; i27++) {
                                Object obj = list5.get(i27);
                                iH7 = (obj instanceof AbstractC2886i ? AbstractC2889l.c((AbstractC2886i) obj) : AbstractC2889l.g((String) obj)) + iH7;
                            }
                        }
                    }
                    iB2 += iH7;
                    break;
                case 27:
                    i11 = i14;
                    List list6 = (List) unsafe.getObject(abstractC2878a2, j10);
                    g0 g0VarP2 = v9.p(i15);
                    Class<?> cls7 = h0.f31285a;
                    int size6 = list6.size();
                    if (size6 == 0) {
                        iH9 = 0;
                    } else {
                        iH9 = AbstractC2889l.h(i19) * size6;
                        for (int i28 = 0; i28 < size6; i28++) {
                            Object obj2 = list6.get(i28);
                            if (obj2 instanceof D) {
                                iH9 = AbstractC2889l.d((D) obj2) + iH9;
                            } else {
                                int iE3 = ((AbstractC2878a) ((S) obj2)).e(g0VarP2);
                                iH9 = AbstractC2889l.i(iE3) + iE3 + iH9;
                            }
                        }
                    }
                    iB2 += iH9;
                    break;
                case 28:
                    i11 = i14;
                    List list7 = (List) unsafe.getObject(abstractC2878a2, j10);
                    Class<?> cls8 = h0.f31285a;
                    int size7 = list7.size();
                    if (size7 == 0) {
                        iH7 = 0;
                    } else {
                        iH7 = AbstractC2889l.h(i19) * size7;
                        for (int i29 = 0; i29 < list7.size(); i29++) {
                            iH7 += AbstractC2889l.c((AbstractC2886i) list7.get(i29));
                        }
                    }
                    iB2 += iH7;
                    break;
                case 29:
                    i11 = i14;
                    List list8 = (List) unsafe.getObject(abstractC2878a2, j10);
                    Class<?> cls9 = h0.f31285a;
                    size = list8.size();
                    if (size == 0) {
                        iH7 = 0;
                    } else {
                        i12 = h0.h(list8);
                        iH8 = AbstractC2889l.h(i19);
                        iH7 = (iH8 * size) + i12;
                    }
                    iB2 += iH7;
                    break;
                case 30:
                    i11 = i14;
                    List list9 = (List) unsafe.getObject(abstractC2878a2, j10);
                    Class<?> cls10 = h0.f31285a;
                    size = list9.size();
                    if (size == 0) {
                        iH7 = 0;
                    } else {
                        i12 = h0.a(list9);
                        iH8 = AbstractC2889l.h(i19);
                        iH7 = (iH8 * size) + i12;
                    }
                    iB2 += iH7;
                    break;
                case 31:
                    i11 = i14;
                    iH = h0.b(i19, (List) unsafe.getObject(abstractC2878a2, j10));
                    iB2 += iH;
                    break;
                case 32:
                    i11 = i14;
                    iH = h0.c(i19, (List) unsafe.getObject(abstractC2878a2, j10));
                    iB2 += iH;
                    break;
                case 33:
                    i11 = i14;
                    List list10 = (List) unsafe.getObject(abstractC2878a2, j10);
                    Class<?> cls11 = h0.f31285a;
                    size = list10.size();
                    if (size == 0) {
                        iH7 = 0;
                    } else {
                        i12 = h0.f(list10);
                        iH8 = AbstractC2889l.h(i19);
                        iH7 = (iH8 * size) + i12;
                    }
                    iB2 += iH7;
                    break;
                case 34:
                    i11 = i14;
                    List list11 = (List) unsafe.getObject(abstractC2878a2, j10);
                    Class<?> cls12 = h0.f31285a;
                    size = list11.size();
                    if (size == 0) {
                        iH7 = 0;
                    } else {
                        i12 = h0.g(list11);
                        iH8 = AbstractC2889l.h(i19);
                        iH7 = (iH8 * size) + i12;
                    }
                    iB2 += iH7;
                    break;
                case 35:
                    i11 = i14;
                    List list12 = (List) unsafe.getObject(abstractC2878a2, j10);
                    Class<?> cls13 = h0.f31285a;
                    size2 = list12.size() * 8;
                    if (size2 > 0) {
                        iH10 = AbstractC2889l.h(i19);
                        i13 = AbstractC2889l.i(size2);
                        iB2 += i13 + iH10 + size2;
                    }
                    break;
                case 36:
                    i11 = i14;
                    List list13 = (List) unsafe.getObject(abstractC2878a2, j10);
                    Class<?> cls14 = h0.f31285a;
                    size2 = list13.size() * 4;
                    if (size2 > 0) {
                        iH10 = AbstractC2889l.h(i19);
                        i13 = AbstractC2889l.i(size2);
                        iB2 += i13 + iH10 + size2;
                    }
                    break;
                case 37:
                    i11 = i14;
                    size2 = h0.e((List) unsafe.getObject(abstractC2878a2, j10));
                    if (size2 > 0) {
                        iH10 = AbstractC2889l.h(i19);
                        i13 = AbstractC2889l.i(size2);
                        iB2 += i13 + iH10 + size2;
                    }
                    break;
                case 38:
                    i11 = i14;
                    size2 = h0.i((List) unsafe.getObject(abstractC2878a2, j10));
                    if (size2 > 0) {
                        iH10 = AbstractC2889l.h(i19);
                        i13 = AbstractC2889l.i(size2);
                        iB2 += i13 + iH10 + size2;
                    }
                    break;
                case 39:
                    i11 = i14;
                    size2 = h0.d((List) unsafe.getObject(abstractC2878a2, j10));
                    if (size2 > 0) {
                        iH10 = AbstractC2889l.h(i19);
                        i13 = AbstractC2889l.i(size2);
                        iB2 += i13 + iH10 + size2;
                    }
                    break;
                case 40:
                    i11 = i14;
                    List list14 = (List) unsafe.getObject(abstractC2878a2, j10);
                    Class<?> cls15 = h0.f31285a;
                    size2 = list14.size() * 8;
                    if (size2 > 0) {
                        iH10 = AbstractC2889l.h(i19);
                        i13 = AbstractC2889l.i(size2);
                        iB2 += i13 + iH10 + size2;
                    }
                    break;
                case 41:
                    i11 = i14;
                    List list15 = (List) unsafe.getObject(abstractC2878a2, j10);
                    Class<?> cls16 = h0.f31285a;
                    size2 = list15.size() * 4;
                    if (size2 > 0) {
                        iH10 = AbstractC2889l.h(i19);
                        i13 = AbstractC2889l.i(size2);
                        iB2 += i13 + iH10 + size2;
                    }
                    break;
                case 42:
                    i11 = i14;
                    List list16 = (List) unsafe.getObject(abstractC2878a2, j10);
                    Class<?> cls17 = h0.f31285a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        iH10 = AbstractC2889l.h(i19);
                        i13 = AbstractC2889l.i(size2);
                        iB2 += i13 + iH10 + size2;
                    }
                    break;
                case 43:
                    i11 = i14;
                    size2 = h0.h((List) unsafe.getObject(abstractC2878a2, j10));
                    if (size2 > 0) {
                        iH10 = AbstractC2889l.h(i19);
                        i13 = AbstractC2889l.i(size2);
                        iB2 += i13 + iH10 + size2;
                    }
                    break;
                case 44:
                    i11 = i14;
                    size2 = h0.a((List) unsafe.getObject(abstractC2878a2, j10));
                    if (size2 > 0) {
                        iH10 = AbstractC2889l.h(i19);
                        i13 = AbstractC2889l.i(size2);
                        iB2 += i13 + iH10 + size2;
                    }
                    break;
                case 45:
                    i11 = i14;
                    List list17 = (List) unsafe.getObject(abstractC2878a2, j10);
                    Class<?> cls18 = h0.f31285a;
                    size2 = list17.size() * 4;
                    if (size2 > 0) {
                        iH10 = AbstractC2889l.h(i19);
                        i13 = AbstractC2889l.i(size2);
                        iB2 += i13 + iH10 + size2;
                    }
                    break;
                case 46:
                    i11 = i14;
                    List list18 = (List) unsafe.getObject(abstractC2878a2, j10);
                    Class<?> cls19 = h0.f31285a;
                    size2 = list18.size() * 8;
                    if (size2 > 0) {
                        iH10 = AbstractC2889l.h(i19);
                        i13 = AbstractC2889l.i(size2);
                        iB2 += i13 + iH10 + size2;
                    }
                    break;
                case 47:
                    i11 = i14;
                    size2 = h0.f((List) unsafe.getObject(abstractC2878a2, j10));
                    if (size2 > 0) {
                        iH10 = AbstractC2889l.h(i19);
                        i13 = AbstractC2889l.i(size2);
                        iB2 += i13 + iH10 + size2;
                    }
                    break;
                case 48:
                    i11 = i14;
                    size2 = h0.g((List) unsafe.getObject(abstractC2878a2, j10));
                    if (size2 > 0) {
                        iH10 = AbstractC2889l.h(i19);
                        i13 = AbstractC2889l.i(size2);
                        iB2 += i13 + iH10 + size2;
                    }
                    break;
                case 49:
                    List list19 = (List) unsafe.getObject(abstractC2878a2, j10);
                    g0 g0VarP3 = v9.p(i15);
                    Class<?> cls20 = h0.f31285a;
                    int size8 = list19.size();
                    if (size8 == 0) {
                        iE = 0;
                    } else {
                        int i30 = 0;
                        iE = 0;
                        while (i30 < size8) {
                            iE += ((AbstractC2878a) ((S) list19.get(i30))).e(g0VarP3) + (AbstractC2889l.h(i19) * 2);
                            i30++;
                            i14 = i14;
                        }
                    }
                    i11 = i14;
                    iB2 += iE;
                    break;
                case 50:
                    v9.f31255o.f(unsafe.getObject(abstractC2878a2, j10), i19, v9.o(i15));
                    i11 = i14;
                    break;
                case 51:
                    if (v9.u(i19, i15, abstractC2878a2)) {
                        iH11 = AbstractC2889l.h(i19);
                        iH15 = iH11 + 8;
                        iB2 += iH15;
                    }
                    i11 = i14;
                    break;
                case 52:
                    if (v9.u(i19, i15, abstractC2878a2)) {
                        iH12 = AbstractC2889l.h(i19);
                        iH15 = iH12 + 4;
                        iB2 += iH15;
                    }
                    i11 = i14;
                    break;
                case 53:
                    if (v9.u(i19, i15, abstractC2878a2)) {
                        long jE = E(j10, abstractC2878a2);
                        iH13 = AbstractC2889l.h(i19);
                        iJ3 = AbstractC2889l.j(jE);
                        iB2 += iJ3 + iH13;
                    }
                    i11 = i14;
                    break;
                case 54:
                    if (v9.u(i19, i15, abstractC2878a2)) {
                        long jE2 = E(j10, abstractC2878a2);
                        iH13 = AbstractC2889l.h(i19);
                        iJ3 = AbstractC2889l.j(jE2);
                        iB2 += iJ3 + iH13;
                    }
                    i11 = i14;
                    break;
                case 55:
                    if (v9.u(i19, i15, abstractC2878a2)) {
                        int iD = D(j10, abstractC2878a2);
                        iH14 = AbstractC2889l.h(i19);
                        iJ4 = AbstractC2889l.j(iD);
                        iH15 = iJ4 + iH14;
                        iB2 += iH15;
                    }
                    i11 = i14;
                    break;
                case 56:
                    if (v9.u(i19, i15, abstractC2878a2)) {
                        iH11 = AbstractC2889l.h(i19);
                        iH15 = iH11 + 8;
                        iB2 += iH15;
                    }
                    i11 = i14;
                    break;
                case 57:
                    if (v9.u(i19, i15, abstractC2878a2)) {
                        iH12 = AbstractC2889l.h(i19);
                        iH15 = iH12 + 4;
                        iB2 += iH15;
                    }
                    i11 = i14;
                    break;
                case 58:
                    if (v9.u(i19, i15, abstractC2878a2)) {
                        iH15 = AbstractC2889l.h(i19) + i14;
                        iB2 += iH15;
                    }
                    i11 = i14;
                    break;
                case 59:
                    if (v9.u(i19, i15, abstractC2878a2)) {
                        Object object3 = unsafe.getObject(abstractC2878a2, j10);
                        iB2 = (object3 instanceof AbstractC2886i ? AbstractC2889l.b(i19, (AbstractC2886i) object3) : AbstractC2889l.g((String) object3) + AbstractC2889l.h(i19)) + iB2;
                    }
                    i11 = i14;
                    break;
                case 60:
                    if (v9.u(i19, i15, abstractC2878a2)) {
                        Object object4 = unsafe.getObject(abstractC2878a2, j10);
                        g0 g0VarP4 = v9.p(i15);
                        Class<?> cls21 = h0.f31285a;
                        if (object4 instanceof D) {
                            iH14 = AbstractC2889l.h(i19);
                            iJ4 = AbstractC2889l.d((D) object4);
                            iH15 = iJ4 + iH14;
                        } else {
                            int iH18 = AbstractC2889l.h(i19);
                            int iE4 = ((AbstractC2878a) ((S) object4)).e(g0VarP4);
                            iH15 = AbstractC2889l.i(iE4) + iE4 + iH18;
                        }
                        iB2 += iH15;
                    }
                    i11 = i14;
                    break;
                case 61:
                    if (v9.u(i19, i15, abstractC2878a2)) {
                        iH15 = AbstractC2889l.b(i19, (AbstractC2886i) unsafe.getObject(abstractC2878a2, j10));
                        iB2 += iH15;
                    }
                    i11 = i14;
                    break;
                case 62:
                    if (v9.u(i19, i15, abstractC2878a2)) {
                        int iD2 = D(j10, abstractC2878a2);
                        iH14 = AbstractC2889l.h(i19);
                        iJ4 = AbstractC2889l.i(iD2);
                        iH15 = iJ4 + iH14;
                        iB2 += iH15;
                    }
                    i11 = i14;
                    break;
                case 63:
                    if (v9.u(i19, i15, abstractC2878a2)) {
                        int iD3 = D(j10, abstractC2878a2);
                        iH14 = AbstractC2889l.h(i19);
                        iJ4 = AbstractC2889l.j(iD3);
                        iH15 = iJ4 + iH14;
                        iB2 += iH15;
                    }
                    i11 = i14;
                    break;
                case 64:
                    if (v9.u(i19, i15, abstractC2878a2)) {
                        iH12 = AbstractC2889l.h(i19);
                        iH15 = iH12 + 4;
                        iB2 += iH15;
                    }
                    i11 = i14;
                    break;
                case 65:
                    if (v9.u(i19, i15, abstractC2878a2)) {
                        iH11 = AbstractC2889l.h(i19);
                        iH15 = iH11 + 8;
                        iB2 += iH15;
                    }
                    i11 = i14;
                    break;
                case 66:
                    if (v9.u(i19, i15, abstractC2878a2)) {
                        int iD4 = D(j10, abstractC2878a2);
                        iH14 = AbstractC2889l.h(i19);
                        iJ4 = AbstractC2889l.e(iD4);
                        iH15 = iJ4 + iH14;
                        iB2 += iH15;
                    }
                    i11 = i14;
                    break;
                case 67:
                    if (v9.u(i19, i15, abstractC2878a2)) {
                        long jE3 = E(j10, abstractC2878a2);
                        iH13 = AbstractC2889l.h(i19);
                        iJ3 = AbstractC2889l.f(jE3);
                        iB2 += iJ3 + iH13;
                    }
                    i11 = i14;
                    break;
                case 68:
                    if (v9.u(i19, i15, abstractC2878a2)) {
                        iH15 = ((AbstractC2878a) ((S) unsafe.getObject(abstractC2878a2, j10))).e(v9.p(i15)) + (AbstractC2889l.h(i19) * 2);
                        iB2 += iH15;
                    }
                    i11 = i14;
                    break;
                default:
                    i11 = i14;
                    break;
            }
            i15 += 3;
            i14 = i11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003d  */
    @Override // androidx.glance.appwidget.protobuf.g0
    public final boolean j(AbstractC2900x abstractC2900x, AbstractC2900x abstractC2900x2) {
        int[] iArr = this.f31242a;
        int length = iArr.length;
        int i10 = 0;
        while (true) {
            boolean zL = true;
            if (i10 < length) {
                int iU = U(i10);
                long j10 = iU & 1048575;
                switch (T(iU)) {
                    case 0:
                        if (!k(abstractC2900x, abstractC2900x2, i10)) {
                            zL = false;
                        } else {
                            p0.e eVar = p0.f31362c;
                            if (Double.doubleToLongBits(eVar.e(j10, abstractC2900x)) != Double.doubleToLongBits(eVar.e(j10, abstractC2900x2))) {
                                zL = false;
                            }
                        }
                        break;
                    case 1:
                        if (!k(abstractC2900x, abstractC2900x2, i10)) {
                            zL = false;
                        } else {
                            p0.e eVar2 = p0.f31362c;
                            if (Float.floatToIntBits(eVar2.f(j10, abstractC2900x)) != Float.floatToIntBits(eVar2.f(j10, abstractC2900x2))) {
                                zL = false;
                            }
                        }
                        break;
                    case 2:
                        if (!k(abstractC2900x, abstractC2900x2, i10)) {
                            zL = false;
                        } else {
                            p0.e eVar3 = p0.f31362c;
                            if (eVar3.h(j10, abstractC2900x) != eVar3.h(j10, abstractC2900x2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 3:
                        if (!k(abstractC2900x, abstractC2900x2, i10)) {
                            zL = false;
                        } else {
                            p0.e eVar4 = p0.f31362c;
                            if (eVar4.h(j10, abstractC2900x) != eVar4.h(j10, abstractC2900x2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 4:
                        if (!k(abstractC2900x, abstractC2900x2, i10)) {
                            zL = false;
                        } else {
                            p0.e eVar5 = p0.f31362c;
                            if (eVar5.g(j10, abstractC2900x) != eVar5.g(j10, abstractC2900x2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 5:
                        if (!k(abstractC2900x, abstractC2900x2, i10)) {
                            zL = false;
                        } else {
                            p0.e eVar6 = p0.f31362c;
                            if (eVar6.h(j10, abstractC2900x) != eVar6.h(j10, abstractC2900x2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 6:
                        if (!k(abstractC2900x, abstractC2900x2, i10)) {
                            zL = false;
                        } else {
                            p0.e eVar7 = p0.f31362c;
                            if (eVar7.g(j10, abstractC2900x) != eVar7.g(j10, abstractC2900x2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 7:
                        if (!k(abstractC2900x, abstractC2900x2, i10)) {
                            zL = false;
                        } else {
                            p0.e eVar8 = p0.f31362c;
                            if (eVar8.c(j10, abstractC2900x) != eVar8.c(j10, abstractC2900x2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 8:
                        if (!k(abstractC2900x, abstractC2900x2, i10)) {
                            zL = false;
                        } else {
                            p0.e eVar9 = p0.f31362c;
                            if (!h0.l(eVar9.i(j10, abstractC2900x), eVar9.i(j10, abstractC2900x2))) {
                                zL = false;
                            }
                        }
                        break;
                    case 9:
                        if (!k(abstractC2900x, abstractC2900x2, i10)) {
                            zL = false;
                        } else {
                            p0.e eVar10 = p0.f31362c;
                            if (!h0.l(eVar10.i(j10, abstractC2900x), eVar10.i(j10, abstractC2900x2))) {
                                zL = false;
                            }
                        }
                        break;
                    case 10:
                        if (!k(abstractC2900x, abstractC2900x2, i10)) {
                            zL = false;
                        } else {
                            p0.e eVar11 = p0.f31362c;
                            if (!h0.l(eVar11.i(j10, abstractC2900x), eVar11.i(j10, abstractC2900x2))) {
                                zL = false;
                            }
                        }
                        break;
                    case 11:
                        if (!k(abstractC2900x, abstractC2900x2, i10)) {
                            zL = false;
                        } else {
                            p0.e eVar12 = p0.f31362c;
                            if (eVar12.g(j10, abstractC2900x) != eVar12.g(j10, abstractC2900x2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 12:
                        if (!k(abstractC2900x, abstractC2900x2, i10)) {
                            zL = false;
                        } else {
                            p0.e eVar13 = p0.f31362c;
                            if (eVar13.g(j10, abstractC2900x) != eVar13.g(j10, abstractC2900x2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 13:
                        if (!k(abstractC2900x, abstractC2900x2, i10)) {
                            zL = false;
                        } else {
                            p0.e eVar14 = p0.f31362c;
                            if (eVar14.g(j10, abstractC2900x) != eVar14.g(j10, abstractC2900x2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 14:
                        if (!k(abstractC2900x, abstractC2900x2, i10)) {
                            zL = false;
                        } else {
                            p0.e eVar15 = p0.f31362c;
                            if (eVar15.h(j10, abstractC2900x) != eVar15.h(j10, abstractC2900x2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 15:
                        if (!k(abstractC2900x, abstractC2900x2, i10)) {
                            zL = false;
                        } else {
                            p0.e eVar16 = p0.f31362c;
                            if (eVar16.g(j10, abstractC2900x) != eVar16.g(j10, abstractC2900x2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 16:
                        if (!k(abstractC2900x, abstractC2900x2, i10)) {
                            zL = false;
                        } else {
                            p0.e eVar17 = p0.f31362c;
                            if (eVar17.h(j10, abstractC2900x) != eVar17.h(j10, abstractC2900x2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 17:
                        if (!k(abstractC2900x, abstractC2900x2, i10)) {
                            zL = false;
                        } else {
                            p0.e eVar18 = p0.f31362c;
                            if (!h0.l(eVar18.i(j10, abstractC2900x), eVar18.i(j10, abstractC2900x2))) {
                                zL = false;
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
                        p0.e eVar19 = p0.f31362c;
                        zL = h0.l(eVar19.i(j10, abstractC2900x), eVar19.i(j10, abstractC2900x2));
                        break;
                    case 50:
                        p0.e eVar20 = p0.f31362c;
                        zL = h0.l(eVar20.i(j10, abstractC2900x), eVar20.i(j10, abstractC2900x2));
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
                        p0.e eVar21 = p0.f31362c;
                        if (eVar21.g(j11, abstractC2900x) != eVar21.g(j11, abstractC2900x2) || !h0.l(eVar21.i(j10, abstractC2900x), eVar21.i(j10, abstractC2900x2))) {
                            zL = false;
                        }
                        break;
                }
                if (zL) {
                    i10 += 3;
                }
            } else {
                m0<?, ?> m0Var = this.f31253m;
                if (m0Var.g(abstractC2900x).equals(m0Var.g(abstractC2900x2))) {
                    if (!this.f31247f) {
                        return true;
                    }
                    AbstractC2894q<?> abstractC2894q = this.f31254n;
                    return abstractC2894q.c(abstractC2900x).equals(abstractC2894q.c(abstractC2900x2));
                }
            }
        }
        return false;
    }

    public final boolean k(AbstractC2900x abstractC2900x, AbstractC2900x abstractC2900x2, int i10) {
        return r(i10, abstractC2900x) == r(i10, abstractC2900x2);
    }

    public final void m(Object obj, int i10, Object obj2, m0 m0Var, Object obj3) {
        C2902z.c cVarN;
        int i11 = this.f31242a[i10];
        Object objI = p0.f31362c.i(U(i10) & 1048575, obj);
        if (objI == null || (cVarN = n(i10)) == null) {
            return;
        }
        M m10 = this.f31255o;
        L lC = m10.c(objI);
        m10.b(o(i10));
        for (Map.Entry entry : lC.entrySet()) {
            ((Integer) entry.getValue()).getClass();
            if (!cVarN.a()) {
                if (obj2 == null) {
                    m0Var.f(obj3);
                }
                entry.getKey();
                entry.getValue();
                throw null;
            }
        }
    }

    public final C2902z.c n(int i10) {
        return (C2902z.c) this.f31243b[J3.J.b(i10, 3, 2, 1)];
    }

    public final Object o(int i10) {
        return this.f31243b[(i10 / 3) * 2];
    }

    public final g0 p(int i10) {
        int i11 = (i10 / 3) * 2;
        Object[] objArr = this.f31243b;
        g0 g0Var = (g0) objArr[i11];
        if (g0Var != null) {
            return g0Var;
        }
        g0<T> g0VarA = d0.f31265c.a((Class) objArr[i11 + 1]);
        objArr[i11] = g0VarA;
        return g0VarA;
    }

    public final boolean r(int i10, Object obj) {
        int i11 = this.f31242a[i10 + 2];
        long j10 = i11 & 1048575;
        if (j10 == 1048575) {
            int iU = U(i10);
            long j11 = iU & 1048575;
            switch (T(iU)) {
                case 0:
                    if (Double.doubleToRawLongBits(p0.f31362c.e(j11, obj)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(p0.f31362c.f(j11, obj)) == 0) {
                        return false;
                    }
                    break;
                case 2:
                    if (p0.f31362c.h(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (p0.f31362c.h(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (p0.f31362c.g(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (p0.f31362c.h(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 6:
                    if (p0.f31362c.g(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 7:
                    return p0.f31362c.c(j11, obj);
                case 8:
                    Object objI = p0.f31362c.i(j11, obj);
                    if (objI instanceof String) {
                        return !((String) objI).isEmpty();
                    }
                    if (objI instanceof AbstractC2886i) {
                        return !AbstractC2886i.f31288b.equals(objI);
                    }
                    throw new IllegalArgumentException();
                case 9:
                    if (p0.f31362c.i(j11, obj) == null) {
                        return false;
                    }
                    break;
                case 10:
                    return !AbstractC2886i.f31288b.equals(p0.f31362c.i(j11, obj));
                case 11:
                    if (p0.f31362c.g(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (p0.f31362c.g(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (p0.f31362c.g(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (p0.f31362c.h(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (p0.f31362c.g(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (p0.f31362c.h(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (p0.f31362c.i(j11, obj) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i11 >>> 20)) & p0.f31362c.g(j10, obj)) == 0) {
            return false;
        }
        return true;
    }

    public final boolean s(T t9, int i10, int i11, int i12, int i13) {
        if (i11 == 1048575) {
            return r(i10, t9);
        }
        return (i12 & i13) != 0;
    }

    public final boolean u(int i10, int i11, Object obj) {
        return p0.f31362c.g((long) (this.f31242a[i11 + 2] & 1048575), obj) == i10;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 23261. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final void v(androidx.glance.appwidget.protobuf.m0 r21, androidx.glance.appwidget.protobuf.AbstractC2894q r22, java.lang.Object r23, androidx.glance.appwidget.protobuf.C2888k r24, androidx.glance.appwidget.protobuf.C2893p r25) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 2326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.glance.appwidget.protobuf.V.v(androidx.glance.appwidget.protobuf.m0, androidx.glance.appwidget.protobuf.q, java.lang.Object, androidx.glance.appwidget.protobuf.k, androidx.glance.appwidget.protobuf.p):void");
    }

    public final void w(Object obj, int i10, Object obj2, C2888k c2888k) throws IOException {
        long jU = U(i10) & 1048575;
        Object objI = p0.f31362c.i(jU, obj);
        M m10 = this.f31255o;
        if (objI == null) {
            objI = m10.h();
            p0.p(jU, obj, objI);
        } else if (m10.g(objI)) {
            L lH = m10.h();
            m10.a(lH, objI);
            p0.p(jU, obj, lH);
            objI = lH;
        }
        m10.c(objI);
        m10.b(obj2);
        c2888k.v(2);
        AbstractC2887j abstractC2887j = c2888k.f31331a;
        abstractC2887j.g(abstractC2887j.x());
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void x(Object obj, int i10, Object obj2) {
        if (r(i10, obj2)) {
            long jU = U(i10) & 1048575;
            Unsafe unsafe = f31241q;
            Object object = unsafe.getObject(obj2, jU);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f31242a[i10] + " is present but null: " + obj2);
            }
            g0 g0VarP = p(i10);
            if (!r(i10, obj)) {
                if (t(object)) {
                    Object objD = g0VarP.d();
                    g0VarP.a(objD, object);
                    unsafe.putObject(obj, jU, objD);
                } else {
                    unsafe.putObject(obj, jU, object);
                }
                O(i10, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jU);
            if (!t(object2)) {
                Object objD2 = g0VarP.d();
                g0VarP.a(objD2, object2);
                unsafe.putObject(obj, jU, objD2);
                object2 = objD2;
            }
            g0VarP.a(object2, object);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void y(Object obj, int i10, Object obj2) {
        int[] iArr = this.f31242a;
        int i11 = iArr[i10];
        if (u(i11, i10, obj2)) {
            long jU = U(i10) & 1048575;
            Unsafe unsafe = f31241q;
            Object object = unsafe.getObject(obj2, jU);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i10] + " is present but null: " + obj2);
            }
            g0 g0VarP = p(i10);
            if (!u(i11, i10, obj)) {
                if (t(object)) {
                    Object objD = g0VarP.d();
                    g0VarP.a(objD, object);
                    unsafe.putObject(obj, jU, objD);
                } else {
                    unsafe.putObject(obj, jU, object);
                }
                P(i11, i10, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jU);
            if (!t(object2)) {
                Object objD2 = g0VarP.d();
                g0VarP.a(objD2, object2);
                unsafe.putObject(obj, jU, objD2);
                object2 = objD2;
            }
            g0VarP.a(object2, object);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object z(int i10, Object obj) {
        g0 g0VarP = p(i10);
        long jU = U(i10) & 1048575;
        if (!r(i10, obj)) {
            return g0VarP.d();
        }
        Object object = f31241q.getObject(obj, jU);
        if (t(object)) {
            return object;
        }
        Object objD = g0VarP.d();
        if (object != null) {
            g0VarP.a(objD, object);
        }
        return objD;
    }
}
