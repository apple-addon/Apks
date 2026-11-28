package androidx.glance.appwidget.protobuf;

import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.Log;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p134G4.C1505A;
import p150H.C1787a;
import p195J3.C2460I;
import p195J3.C2462J;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9073V<T> implements InterfaceC9091g0<T> {

    /* JADX INFO: renamed from: p */
    public static final int[] f31703p = new int[0];

    /* JADX INFO: renamed from: q */
    public static final Unsafe f31704q = C9109p0.m12689j();

    /* JADX INFO: renamed from: a */
    public final int[] f31705a;

    /* JADX INFO: renamed from: b */
    public final Object[] f31706b;

    /* JADX INFO: renamed from: c */
    public final int f31707c;

    /* JADX INFO: renamed from: d */
    public final int f31708d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC9070S f31709e;

    /* JADX INFO: renamed from: f */
    public final boolean f31710f;

    /* JADX INFO: renamed from: g */
    public final boolean f31711g;

    /* JADX INFO: renamed from: h */
    public final int[] f31712h;

    /* JADX INFO: renamed from: i */
    public final int f31713i;

    /* JADX INFO: renamed from: j */
    public final int f31714j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC9075X f31715k;

    /* JADX INFO: renamed from: l */
    public final InterfaceC9058F f31716l;

    /* JADX INFO: renamed from: m */
    public final AbstractC9103m0<?, ?> f31717m;

    /* JADX INFO: renamed from: n */
    public final AbstractC9110q<?> f31718n;

    /* JADX INFO: renamed from: o */
    public final InterfaceC9065M f31719o;

    public C9073V(int[] iArr, Object[] objArr, int i10, int i11, InterfaceC9070S interfaceC9070S, int[] iArr2, int i12, int i13, InterfaceC9075X interfaceC9075X, InterfaceC9058F interfaceC9058F, AbstractC9103m0 abstractC9103m0, AbstractC9110q abstractC9110q, InterfaceC9065M interfaceC9065M) {
        this.f31705a = iArr;
        this.f31706b = objArr;
        this.f31707c = i10;
        this.f31708d = i11;
        this.f31711g = interfaceC9070S instanceof AbstractC9121x;
        this.f31710f = abstractC9110q != null && abstractC9110q.mo12720e(interfaceC9070S);
        this.f31712h = iArr2;
        this.f31713i = i12;
        this.f31714j = i13;
        this.f31715k = interfaceC9075X;
        this.f31716l = interfaceC9058F;
        this.f31717m = abstractC9103m0;
        this.f31718n = abstractC9110q;
        this.f31709e = interfaceC9070S;
        this.f31719o = interfaceC9065M;
    }

    /* JADX WARN: Code duplicated, block: B:166:0x0359  */
    /* JADX WARN: Code duplicated, block: B:182:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:185:0x03b2  */
    /* JADX INFO: renamed from: B */
    public static <T> C9073V<T> m12415B(C9089f0 c9089f0, InterfaceC9075X interfaceC9075X, InterfaceC9058F interfaceC9058F, AbstractC9103m0<?, ?> abstractC9103m0, AbstractC9110q<?> abstractC9110q, InterfaceC9065M interfaceC9065M) {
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
        Field fieldM12419N;
        char cCharAt9;
        int i32;
        int i33;
        Field fieldM12419N2;
        Field fieldM12419N3;
        int i34;
        char cCharAt10;
        int i35;
        int i36;
        char cCharAt11;
        int i37;
        char cCharAt12;
        int i38;
        char cCharAt13;
        String str = c9089f0.f31743b;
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
            iArr = f31703p;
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
        Unsafe unsafe = f31704q;
        Class<?> cls = c9089f0.f31742a.getClass();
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
            Object[] objArr2 = c9089f0.f31744c;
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
                    objArr[C2462J.m3877b(i73, 3, 2, 1)] = objArr2[i15];
                    i15++;
                } else if (i90 == 12 && (c9089f0.mo12409c().equals(EnumC9083c0.PROTO2) || (iCharAt11 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0)) {
                    objArr[C2462J.m3877b(i73, 3, 2, 1)] = objArr2[i15];
                    i15++;
                }
                int i92 = i89 * 2;
                Object obj = objArr2[i92];
                if (obj instanceof Field) {
                    fieldM12419N2 = (Field) obj;
                } else {
                    fieldM12419N2 = m12419N(cls, (String) obj);
                    objArr2[i92] = fieldM12419N2;
                }
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldM12419N2);
                int i93 = i92 + 1;
                Object obj2 = objArr2[i93];
                if (obj2 instanceof Field) {
                    fieldM12419N3 = (Field) obj2;
                } else {
                    fieldM12419N3 = m12419N(cls, (String) obj2);
                    objArr2[i93] = fieldM12419N3;
                }
                i27 = i70;
                i31 = iObjectFieldOffset3;
                i29 = i91;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM12419N3);
                i30 = 0;
            } else {
                iArr3 = iArr3;
                int i94 = i15 + 1;
                Field fieldM12419N4 = m12419N(cls, (String) objArr2[i15]);
                if (i83 == 9 || i83 == 17) {
                    i27 = i70;
                    objArr[C2462J.m3877b(i73, 3, 2, 1)] = fieldM12419N4.getType();
                } else {
                    if (i83 == 27 || i83 == 49) {
                        i27 = i70;
                        i32 = i15 + 2;
                        objArr[C2462J.m3877b(i73, 3, 2, 1)] = objArr2[i94];
                    } else if (i83 == 12 || i83 == 30 || i83 == 44) {
                        i27 = i70;
                        if (c9089f0.mo12409c() == EnumC9083c0.PROTO2 || (iCharAt11 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
                            i32 = i15 + 2;
                            objArr[C2462J.m3877b(i73, 3, 2, 1)] = objArr2[i94];
                        }
                    } else {
                        if (i83 == 50) {
                            int i95 = i72 + 1;
                            iArr[i72] = i73;
                            int i96 = (i73 / 3) * 2;
                            int i97 = i15 + 2;
                            objArr[i96] = objArr2[i94];
                            if ((iCharAt11 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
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
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM12419N4);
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
                                fieldM12419N = (Field) obj3;
                            } else {
                                fieldM12419N = m12419N(cls, (String) obj3);
                                objArr2[i101] = fieldM12419N;
                            }
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM12419N);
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
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM12419N4);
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
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM12419N4);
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
            iArr3[i102] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? Integer.MIN_VALUE : 0) | (i83 << 20) | i31;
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
        c9089f0.mo12409c();
        return new C9073V<>(iArr3, objArr, i11, i14, c9089f0.f31742a, iArr, i16, i70, interfaceC9075X, interfaceC9058F, abstractC9103m0, abstractC9110q, interfaceC9065M);
    }

    /* JADX INFO: renamed from: C */
    public static long m12416C(int i10) {
        return i10 & 1048575;
    }

    /* JADX INFO: renamed from: D */
    public static int m12417D(long j10, Object obj) {
        return ((Integer) C9109p0.f31827c.m12711i(j10, obj)).intValue();
    }

    /* JADX INFO: renamed from: E */
    public static long m12418E(long j10, Object obj) {
        return ((Long) C9109p0.f31827c.m12711i(j10, obj)).longValue();
    }

    /* JADX INFO: renamed from: N */
    public static Field m12419N(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            StringBuilder sbM3022h = C1787a.m3022h("Field ", str, " for ");
            C2460I.m3874b(cls, sbM3022h, " not found. Known fields are ");
            sbM3022h.append(Arrays.toString(declaredFields));
            throw new RuntimeException(sbM3022h.toString());
        }
    }

    /* JADX INFO: renamed from: T */
    public static int m12420T(int i10) {
        return (i10 & 267386880) >>> 20;
    }

    /* JADX INFO: renamed from: X */
    public static void m12421X(int i10, Object obj, InterfaceC9117t0 interfaceC9117t0) throws IOException {
        if (obj instanceof String) {
            ((C9102m) interfaceC9117t0).f31810a.mo12640x(i10, (String) obj);
        } else {
            ((C9102m) interfaceC9117t0).m12652a(i10, (AbstractC9094i) obj);
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m12422l(Object obj) {
        if (!m12424t(obj)) {
            throw new IllegalArgumentException(C1505A.m2595b(obj, "Mutating immutable message: "));
        }
    }

    /* JADX INFO: renamed from: q */
    public static C9105n0 m12423q(Object obj) {
        AbstractC9121x abstractC9121x = (AbstractC9121x) obj;
        C9105n0 c9105n0 = abstractC9121x.unknownFields;
        if (c9105n0 != C9105n0.f31813f) {
            return c9105n0;
        }
        C9105n0 c9105n1 = new C9105n0();
        abstractC9121x.unknownFields = c9105n1;
        return c9105n1;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m12424t(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC9121x) {
            return ((AbstractC9121x) obj).m12754m();
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: A */
    public final Object m12425A(int i10, int i11, Object obj) {
        InterfaceC9091g0 interfaceC9091g0M12456p = m12456p(i11);
        if (!m12459u(i10, i11, obj)) {
            return interfaceC9091g0M12456p.mo12445d();
        }
        Object object = f31704q.getObject(obj, m12439U(i11) & 1048575);
        if (m12424t(object)) {
            return object;
        }
        Object objMo12445d = interfaceC9091g0M12456p.mo12445d();
        if (object != null) {
            interfaceC9091g0M12456p.mo12442a(objMo12445d, object);
        }
        return objMo12445d;
    }

    /* JADX INFO: renamed from: F */
    public final void m12426F(Object obj, byte[] bArr, int i10, int i11, int i12, long j10, C9086e.a aVar) throws IOException {
        Unsafe unsafe = f31704q;
        Object objM12455o = m12455o(i12);
        Object object = unsafe.getObject(obj, j10);
        InterfaceC9065M interfaceC9065M = this.f31719o;
        if (interfaceC9065M.mo12405g(object)) {
            C9064L c9064lMo12406h = interfaceC9065M.mo12406h();
            interfaceC9065M.mo12399a(c9064lMo12406h, object);
            unsafe.putObject(obj, j10, c9064lMo12406h);
            object = c9064lMo12406h;
        }
        interfaceC9065M.mo12400b(objM12455o);
        interfaceC9065M.mo12401c(object);
        int iM12483g = C9086e.m12483g(bArr, i10, aVar);
        int i13 = aVar.f31732a;
        if (i13 >= 0 && i13 <= i11 - iM12483g) {
            throw null;
        }
        throw C9053A.m12381g();
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 14181. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: G */
    public final int m12427G(T r28, byte[] r29, int r30, int r31, int r32, androidx.glance.appwidget.protobuf.C9086e.a r33) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.glance.appwidget.protobuf.C9073V.m12427G(java.lang.Object, byte[], int, int, int, androidx.glance.appwidget.protobuf.e$a):int");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: H */
    public final int m12428H(T t9, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, int i17, C9086e.a aVar) throws IOException {
        Unsafe unsafe = f31704q;
        long j11 = this.f31705a[i17 + 2] & 1048575;
        switch (i16) {
            case 51:
                if (i14 == 1) {
                    unsafe.putObject(t9, j10, Double.valueOf(Double.longBitsToDouble(C9086e.m12479c(i10, bArr))));
                    int i18 = i10 + 8;
                    unsafe.putInt(t9, j11, i13);
                    return i18;
                }
                return i10;
            case 52:
                if (i14 == 5) {
                    unsafe.putObject(t9, j10, Float.valueOf(Float.intBitsToFloat(C9086e.m12478b(i10, bArr))));
                    int i19 = i10 + 4;
                    unsafe.putInt(t9, j11, i13);
                    return i19;
                }
                return i10;
            case 53:
            case 54:
                if (i14 == 0) {
                    int iM12485i = C9086e.m12485i(bArr, i10, aVar);
                    unsafe.putObject(t9, j10, Long.valueOf(aVar.f31733b));
                    unsafe.putInt(t9, j11, i13);
                    return iM12485i;
                }
                return i10;
            case 55:
            case 62:
                if (i14 == 0) {
                    int iM12483g = C9086e.m12483g(bArr, i10, aVar);
                    unsafe.putObject(t9, j10, Integer.valueOf(aVar.f31732a));
                    unsafe.putInt(t9, j11, i13);
                    return iM12483g;
                }
                return i10;
            case 56:
            case 65:
                if (i14 == 1) {
                    unsafe.putObject(t9, j10, Long.valueOf(C9086e.m12479c(i10, bArr)));
                    int i20 = i10 + 8;
                    unsafe.putInt(t9, j11, i13);
                    return i20;
                }
                return i10;
            case 57:
            case 64:
                if (i14 == 5) {
                    unsafe.putObject(t9, j10, Integer.valueOf(C9086e.m12478b(i10, bArr)));
                    int i21 = i10 + 4;
                    unsafe.putInt(t9, j11, i13);
                    return i21;
                }
                return i10;
            case 58:
                if (i14 == 0) {
                    int iM12485i2 = C9086e.m12485i(bArr, i10, aVar);
                    unsafe.putObject(t9, j10, Boolean.valueOf(aVar.f31733b != 0));
                    unsafe.putInt(t9, j11, i13);
                    return iM12485i2;
                }
                return i10;
            case 59:
                if (i14 == 2) {
                    int iM12483g2 = C9086e.m12483g(bArr, i10, aVar);
                    int i22 = aVar.f31732a;
                    if (i22 == 0) {
                        unsafe.putObject(t9, j10, "");
                    } else {
                        if ((i15 & 536870912) != 0) {
                            if (C9111q0.f31833a.mo12733c(bArr, iM12483g2, iM12483g2 + i22) != 0) {
                                throw C9053A.m12376b();
                            }
                        }
                        unsafe.putObject(t9, j10, new String(bArr, iM12483g2, i22, C9123z.f31854a));
                        iM12483g2 += i22;
                    }
                    unsafe.putInt(t9, j11, i13);
                    return iM12483g2;
                }
                return i10;
            case 60:
                if (i14 == 2) {
                    Object objM12425A = m12425A(i13, i17, t9);
                    int iM12487k = C9086e.m12487k(objM12425A, m12456p(i17), bArr, i10, i11, aVar);
                    m12438S(i13, i17, t9, objM12425A);
                    return iM12487k;
                }
                return i10;
            case 61:
                if (i14 == 2) {
                    int iM12477a = C9086e.m12477a(bArr, i10, aVar);
                    unsafe.putObject(t9, j10, aVar.f31734c);
                    unsafe.putInt(t9, j11, i13);
                    return iM12477a;
                }
                return i10;
            case 63:
                if (i14 == 0) {
                    int iM12483g3 = C9086e.m12483g(bArr, i10, aVar);
                    int i23 = aVar.f31732a;
                    C9123z.c cVarM12454n = m12454n(i17);
                    if (cVarM12454n != null && !cVarM12454n.m12766a()) {
                        m12423q(t9).m12677c(i12, Long.valueOf(i23));
                        return iM12483g3;
                    }
                    unsafe.putObject(t9, j10, Integer.valueOf(i23));
                    unsafe.putInt(t9, j11, i13);
                    return iM12483g3;
                }
                return i10;
            case 66:
                if (i14 == 0) {
                    int iM12483g4 = C9086e.m12483g(bArr, i10, aVar);
                    unsafe.putObject(t9, j10, Integer.valueOf(AbstractC9096j.m12535b(aVar.f31732a)));
                    unsafe.putInt(t9, j11, i13);
                    return iM12483g4;
                }
                return i10;
            case 67:
                if (i14 == 0) {
                    int iM12485i3 = C9086e.m12485i(bArr, i10, aVar);
                    unsafe.putObject(t9, j10, Long.valueOf(AbstractC9096j.m12536c(aVar.f31733b)));
                    unsafe.putInt(t9, j11, i13);
                    return iM12485i3;
                }
                return i10;
            case 68:
                if (i14 == 3) {
                    Object objM12425A2 = m12425A(i13, i17, t9);
                    int iM12486j = C9086e.m12486j(objM12425A2, m12456p(i17), bArr, i10, i11, (i12 & (-8)) | 4, aVar);
                    m12438S(i13, i17, t9, objM12425A2);
                    return iM12486j;
                }
                return i10;
            default:
                return i10;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: I */
    public final int m12429I(T t9, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, long j10, int i16, long j11, C9086e.a aVar) throws IOException {
        int iM12484h;
        Unsafe unsafe = f31704q;
        C9123z.e eVarMo12394k = (C9123z.e) unsafe.getObject(t9, j11);
        if (!eVarMo12394k.mo12474j()) {
            int size = eVarMo12394k.size();
            eVarMo12394k = eVarMo12394k.mo12394k(size == 0 ? 10 : size * 2);
            unsafe.putObject(t9, j11, eVarMo12394k);
        }
        C9123z.e eVar = eVarMo12394k;
        switch (i16) {
            case 18:
            case 35:
                if (i14 == 2) {
                    C9104n c9104n = (C9104n) eVar;
                    int iM12483g = C9086e.m12483g(bArr, i10, aVar);
                    int i17 = aVar.f31732a + iM12483g;
                    while (iM12483g < i17) {
                        c9104n.m12673e(Double.longBitsToDouble(C9086e.m12479c(iM12483g, bArr)));
                        iM12483g += 8;
                    }
                    if (iM12483g == i17) {
                        return iM12483g;
                    }
                    throw C9053A.m12381g();
                }
                if (i14 == 1) {
                    C9104n c9104n2 = (C9104n) eVar;
                    c9104n2.m12673e(Double.longBitsToDouble(C9086e.m12479c(i10, bArr)));
                    int i18 = i10 + 8;
                    while (i18 < i11) {
                        int iM12483g2 = C9086e.m12483g(bArr, i18, aVar);
                        if (i12 != aVar.f31732a) {
                            return i18;
                        }
                        c9104n2.m12673e(Double.longBitsToDouble(C9086e.m12479c(iM12483g2, bArr)));
                        i18 = iM12483g2 + 8;
                    }
                    return i18;
                }
                return i10;
            case 19:
            case 36:
                if (i14 == 2) {
                    C9119v c9119v = (C9119v) eVar;
                    int iM12483g3 = C9086e.m12483g(bArr, i10, aVar);
                    int i19 = aVar.f31732a + iM12483g3;
                    while (iM12483g3 < i19) {
                        c9119v.m12746e(Float.intBitsToFloat(C9086e.m12478b(iM12483g3, bArr)));
                        iM12483g3 += 4;
                    }
                    if (iM12483g3 == i19) {
                        return iM12483g3;
                    }
                    throw C9053A.m12381g();
                }
                if (i14 == 5) {
                    C9119v c9119v2 = (C9119v) eVar;
                    c9119v2.m12746e(Float.intBitsToFloat(C9086e.m12478b(i10, bArr)));
                    int i20 = i10 + 4;
                    while (i20 < i11) {
                        int iM12483g4 = C9086e.m12483g(bArr, i20, aVar);
                        if (i12 != aVar.f31732a) {
                            return i20;
                        }
                        c9119v2.m12746e(Float.intBitsToFloat(C9086e.m12478b(iM12483g4, bArr)));
                        i20 = iM12483g4 + 4;
                    }
                    return i20;
                }
                return i10;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i14 == 2) {
                    C9061I c9061i = (C9061I) eVar;
                    int iM12483g5 = C9086e.m12483g(bArr, i10, aVar);
                    int i21 = aVar.f31732a + iM12483g5;
                    while (iM12483g5 < i21) {
                        iM12483g5 = C9086e.m12485i(bArr, iM12483g5, aVar);
                        c9061i.m12391e(aVar.f31733b);
                    }
                    if (iM12483g5 == i21) {
                        return iM12483g5;
                    }
                    throw C9053A.m12381g();
                }
                if (i14 == 0) {
                    C9061I c9061i2 = (C9061I) eVar;
                    int iM12485i = C9086e.m12485i(bArr, i10, aVar);
                    c9061i2.m12391e(aVar.f31733b);
                    while (iM12485i < i11) {
                        int iM12483g6 = C9086e.m12483g(bArr, iM12485i, aVar);
                        if (i12 != aVar.f31732a) {
                            return iM12485i;
                        }
                        iM12485i = C9086e.m12485i(bArr, iM12483g6, aVar);
                        c9061i2.m12391e(aVar.f31733b);
                    }
                    return iM12485i;
                }
                return i10;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i14 != 2) {
                    if (i14 == 0) {
                        return C9086e.m12484h(i12, bArr, i10, i11, eVar, aVar);
                    }
                    return i10;
                }
                C9122y c9122y = (C9122y) eVar;
                int iM12483g7 = C9086e.m12483g(bArr, i10, aVar);
                int i22 = aVar.f31732a + iM12483g7;
                while (iM12483g7 < i22) {
                    iM12483g7 = C9086e.m12483g(bArr, iM12483g7, aVar);
                    c9122y.m12761e(aVar.f31732a);
                }
                if (iM12483g7 == i22) {
                    return iM12483g7;
                }
                throw C9053A.m12381g();
            case 23:
            case 32:
            case 40:
            case 46:
                if (i14 == 2) {
                    C9061I c9061i3 = (C9061I) eVar;
                    int iM12483g8 = C9086e.m12483g(bArr, i10, aVar);
                    int i23 = aVar.f31732a + iM12483g8;
                    while (iM12483g8 < i23) {
                        c9061i3.m12391e(C9086e.m12479c(iM12483g8, bArr));
                        iM12483g8 += 8;
                    }
                    if (iM12483g8 == i23) {
                        return iM12483g8;
                    }
                    throw C9053A.m12381g();
                }
                if (i14 == 1) {
                    C9061I c9061i4 = (C9061I) eVar;
                    c9061i4.m12391e(C9086e.m12479c(i10, bArr));
                    int i24 = i10 + 8;
                    while (i24 < i11) {
                        int iM12483g9 = C9086e.m12483g(bArr, i24, aVar);
                        if (i12 != aVar.f31732a) {
                            return i24;
                        }
                        c9061i4.m12391e(C9086e.m12479c(iM12483g9, bArr));
                        i24 = iM12483g9 + 8;
                    }
                    return i24;
                }
                return i10;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i14 == 2) {
                    C9122y c9122y2 = (C9122y) eVar;
                    int iM12483g10 = C9086e.m12483g(bArr, i10, aVar);
                    int i25 = aVar.f31732a + iM12483g10;
                    while (iM12483g10 < i25) {
                        c9122y2.m12761e(C9086e.m12478b(iM12483g10, bArr));
                        iM12483g10 += 4;
                    }
                    if (iM12483g10 == i25) {
                        return iM12483g10;
                    }
                    throw C9053A.m12381g();
                }
                if (i14 == 5) {
                    C9122y c9122y3 = (C9122y) eVar;
                    c9122y3.m12761e(C9086e.m12478b(i10, bArr));
                    int i26 = i10 + 4;
                    while (i26 < i11) {
                        int iM12483g11 = C9086e.m12483g(bArr, i26, aVar);
                        if (i12 != aVar.f31732a) {
                            return i26;
                        }
                        c9122y3.m12761e(C9086e.m12478b(iM12483g11, bArr));
                        i26 = iM12483g11 + 4;
                    }
                    return i26;
                }
                return i10;
            case 25:
            case 42:
                if (i14 == 2) {
                    C9088f c9088f = (C9088f) eVar;
                    int iM12483g12 = C9086e.m12483g(bArr, i10, aVar);
                    int i27 = aVar.f31732a + iM12483g12;
                    while (iM12483g12 < i27) {
                        iM12483g12 = C9086e.m12485i(bArr, iM12483g12, aVar);
                        c9088f.m12490e(aVar.f31733b != 0);
                    }
                    if (iM12483g12 == i27) {
                        return iM12483g12;
                    }
                    throw C9053A.m12381g();
                }
                if (i14 == 0) {
                    C9088f c9088f2 = (C9088f) eVar;
                    int iM12485i2 = C9086e.m12485i(bArr, i10, aVar);
                    c9088f2.m12490e(aVar.f31733b != 0);
                    while (iM12485i2 < i11) {
                        int iM12483g13 = C9086e.m12483g(bArr, iM12485i2, aVar);
                        if (i12 != aVar.f31732a) {
                            return iM12485i2;
                        }
                        iM12485i2 = C9086e.m12485i(bArr, iM12483g13, aVar);
                        c9088f2.m12490e(aVar.f31733b != 0);
                    }
                    return iM12485i2;
                }
                return i10;
            case 26:
                if (i14 == 2) {
                    if ((j10 & 536870912) == 0) {
                        int iM12483g14 = C9086e.m12483g(bArr, i10, aVar);
                        int i28 = aVar.f31732a;
                        if (i28 < 0) {
                            throw C9053A.m12379e();
                        }
                        if (i28 == 0) {
                            eVar.add("");
                        } else {
                            eVar.add(new String(bArr, iM12483g14, i28, C9123z.f31854a));
                            iM12483g14 += i28;
                        }
                        while (iM12483g14 < i11) {
                            int iM12483g15 = C9086e.m12483g(bArr, iM12483g14, aVar);
                            if (i12 != aVar.f31732a) {
                                return iM12483g14;
                            }
                            iM12483g14 = C9086e.m12483g(bArr, iM12483g15, aVar);
                            int i29 = aVar.f31732a;
                            if (i29 < 0) {
                                throw C9053A.m12379e();
                            }
                            if (i29 == 0) {
                                eVar.add("");
                            } else {
                                eVar.add(new String(bArr, iM12483g14, i29, C9123z.f31854a));
                                iM12483g14 += i29;
                            }
                        }
                        return iM12483g14;
                    }
                    int iM12483g16 = C9086e.m12483g(bArr, i10, aVar);
                    int i30 = aVar.f31732a;
                    if (i30 < 0) {
                        throw C9053A.m12379e();
                    }
                    if (i30 == 0) {
                        eVar.add("");
                    } else {
                        int i31 = iM12483g16 + i30;
                        if (C9111q0.f31833a.mo12733c(bArr, iM12483g16, i31) != 0) {
                            throw C9053A.m12376b();
                        }
                        eVar.add(new String(bArr, iM12483g16, i30, C9123z.f31854a));
                        iM12483g16 = i31;
                    }
                    while (iM12483g16 < i11) {
                        int iM12483g17 = C9086e.m12483g(bArr, iM12483g16, aVar);
                        if (i12 != aVar.f31732a) {
                            return iM12483g16;
                        }
                        iM12483g16 = C9086e.m12483g(bArr, iM12483g17, aVar);
                        int i32 = aVar.f31732a;
                        if (i32 < 0) {
                            throw C9053A.m12379e();
                        }
                        if (i32 == 0) {
                            eVar.add("");
                        } else {
                            int i33 = iM12483g16 + i32;
                            if (C9111q0.f31833a.mo12733c(bArr, iM12483g16, i33) != 0) {
                                throw C9053A.m12376b();
                            }
                            eVar.add(new String(bArr, iM12483g16, i32, C9123z.f31854a));
                            iM12483g16 = i33;
                        }
                    }
                    return iM12483g16;
                }
                return i10;
            case 27:
                if (i14 == 2) {
                    return C9086e.m12480d(m12456p(i15), i12, bArr, i10, i11, eVar, aVar);
                }
                return i10;
            case 28:
                if (i14 == 2) {
                    int iM12483g18 = C9086e.m12483g(bArr, i10, aVar);
                    int i34 = aVar.f31732a;
                    if (i34 < 0) {
                        throw C9053A.m12379e();
                    }
                    if (i34 > bArr.length - iM12483g18) {
                        throw C9053A.m12381g();
                    }
                    if (i34 == 0) {
                        eVar.add(AbstractC9094i.f31752b);
                    } else {
                        eVar.add(AbstractC9094i.m12525f(bArr, iM12483g18, i34));
                        iM12483g18 += i34;
                    }
                    while (iM12483g18 < i11) {
                        int iM12483g19 = C9086e.m12483g(bArr, iM12483g18, aVar);
                        if (i12 != aVar.f31732a) {
                            return iM12483g18;
                        }
                        iM12483g18 = C9086e.m12483g(bArr, iM12483g19, aVar);
                        int i35 = aVar.f31732a;
                        if (i35 < 0) {
                            throw C9053A.m12379e();
                        }
                        if (i35 > bArr.length - iM12483g18) {
                            throw C9053A.m12381g();
                        }
                        if (i35 == 0) {
                            eVar.add(AbstractC9094i.f31752b);
                        } else {
                            eVar.add(AbstractC9094i.m12525f(bArr, iM12483g18, i35));
                            iM12483g18 += i35;
                        }
                    }
                    return iM12483g18;
                }
                return i10;
            case 30:
            case 44:
                if (i14 != 2) {
                    if (i14 == 0) {
                        iM12484h = C9086e.m12484h(i12, bArr, i10, i11, eVar, aVar);
                    }
                    return i10;
                }
                C9122y c9122y4 = (C9122y) eVar;
                iM12484h = C9086e.m12483g(bArr, i10, aVar);
                int i36 = aVar.f31732a + iM12484h;
                while (iM12484h < i36) {
                    iM12484h = C9086e.m12483g(bArr, iM12484h, aVar);
                    c9122y4.m12761e(aVar.f31732a);
                }
                if (iM12484h != i36) {
                    throw C9053A.m12381g();
                }
                C9093h0.m12507j(t9, i13, eVar, m12454n(i15), null, this.f31717m);
                return iM12484h;
            case 33:
            case 47:
                if (i14 == 2) {
                    C9122y c9122y5 = (C9122y) eVar;
                    int iM12483g20 = C9086e.m12483g(bArr, i10, aVar);
                    int i37 = aVar.f31732a + iM12483g20;
                    while (iM12483g20 < i37) {
                        iM12483g20 = C9086e.m12483g(bArr, iM12483g20, aVar);
                        c9122y5.m12761e(AbstractC9096j.m12535b(aVar.f31732a));
                    }
                    if (iM12483g20 == i37) {
                        return iM12483g20;
                    }
                    throw C9053A.m12381g();
                }
                if (i14 == 0) {
                    C9122y c9122y6 = (C9122y) eVar;
                    int iM12483g21 = C9086e.m12483g(bArr, i10, aVar);
                    c9122y6.m12761e(AbstractC9096j.m12535b(aVar.f31732a));
                    while (iM12483g21 < i11) {
                        int iM12483g22 = C9086e.m12483g(bArr, iM12483g21, aVar);
                        if (i12 != aVar.f31732a) {
                            return iM12483g21;
                        }
                        iM12483g21 = C9086e.m12483g(bArr, iM12483g22, aVar);
                        c9122y6.m12761e(AbstractC9096j.m12535b(aVar.f31732a));
                    }
                    return iM12483g21;
                }
                return i10;
            case 34:
            case 48:
                if (i14 == 2) {
                    C9061I c9061i5 = (C9061I) eVar;
                    int iM12483g23 = C9086e.m12483g(bArr, i10, aVar);
                    int i38 = aVar.f31732a + iM12483g23;
                    while (iM12483g23 < i38) {
                        iM12483g23 = C9086e.m12485i(bArr, iM12483g23, aVar);
                        c9061i5.m12391e(AbstractC9096j.m12536c(aVar.f31733b));
                    }
                    if (iM12483g23 == i38) {
                        return iM12483g23;
                    }
                    throw C9053A.m12381g();
                }
                if (i14 == 0) {
                    C9061I c9061i6 = (C9061I) eVar;
                    int iM12485i3 = C9086e.m12485i(bArr, i10, aVar);
                    c9061i6.m12391e(AbstractC9096j.m12536c(aVar.f31733b));
                    while (iM12485i3 < i11) {
                        int iM12483g24 = C9086e.m12483g(bArr, iM12485i3, aVar);
                        if (i12 != aVar.f31732a) {
                            return iM12485i3;
                        }
                        iM12485i3 = C9086e.m12485i(bArr, iM12483g24, aVar);
                        c9061i6.m12391e(AbstractC9096j.m12536c(aVar.f31733b));
                    }
                    return iM12485i3;
                }
                return i10;
            case 49:
                if (i14 == 3) {
                    InterfaceC9091g0 interfaceC9091g0M12456p = m12456p(i15);
                    int i39 = (i12 & (-8)) | 4;
                    Object objMo12445d = interfaceC9091g0M12456p.mo12445d();
                    int iM12486j = C9086e.m12486j(objMo12445d, interfaceC9091g0M12456p, bArr, i10, i11, i39, aVar);
                    int i40 = i39;
                    interfaceC9091g0M12456p.mo12443b(objMo12445d);
                    aVar.f31734c = objMo12445d;
                    eVar.add(objMo12445d);
                    while (iM12486j < i11) {
                        int iM12483g25 = C9086e.m12483g(bArr, iM12486j, aVar);
                        if (i12 != aVar.f31732a) {
                            return iM12486j;
                        }
                        Object objMo12445d2 = interfaceC9091g0M12456p.mo12445d();
                        int i41 = i40;
                        iM12486j = C9086e.m12486j(objMo12445d2, interfaceC9091g0M12456p, bArr, iM12483g25, i11, i41, aVar);
                        interfaceC9091g0M12456p.mo12443b(objMo12445d2);
                        aVar.f31734c = objMo12445d2;
                        eVar.add(objMo12445d2);
                        i40 = i41;
                    }
                    return iM12486j;
                }
                return i10;
            default:
                return i10;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: J */
    public final void m12430J(Object obj, long j10, C9098k c9098k, InterfaceC9091g0 interfaceC9091g0, C9108p c9108p) throws IOException {
        int iMo12558w;
        C9123z.e eVarMo12388a = this.f31716l.mo12388a(j10, obj);
        int i10 = c9098k.f31797b;
        if ((i10 & 7) != 3) {
            throw C9053A.m12377c();
        }
        do {
            Object objMo12445d = interfaceC9091g0.mo12445d();
            c9098k.m12593b(objMo12445d, interfaceC9091g0, c9108p);
            interfaceC9091g0.mo12443b(objMo12445d);
            eVarMo12388a.add(objMo12445d);
            AbstractC9096j abstractC9096j = c9098k.f31796a;
            if (abstractC9096j.mo12540e() || c9098k.f31799d != 0) {
                return;
            } else {
                iMo12558w = abstractC9096j.mo12558w();
            }
        } while (iMo12558w == i10);
        c9098k.f31799d = iMo12558w;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: K */
    public final void m12431K(Object obj, int i10, C9098k c9098k, InterfaceC9091g0 interfaceC9091g0, C9108p c9108p) throws IOException {
        int iMo12558w;
        C9123z.e eVarMo12388a = this.f31716l.mo12388a(i10 & 1048575, obj);
        int i11 = c9098k.f31797b;
        if ((i11 & 7) != 2) {
            throw C9053A.m12377c();
        }
        do {
            Object objMo12445d = interfaceC9091g0.mo12445d();
            c9098k.m12594c(objMo12445d, interfaceC9091g0, c9108p);
            interfaceC9091g0.mo12443b(objMo12445d);
            eVarMo12388a.add(objMo12445d);
            AbstractC9096j abstractC9096j = c9098k.f31796a;
            if (abstractC9096j.mo12540e() || c9098k.f31799d != 0) {
                return;
            } else {
                iMo12558w = abstractC9096j.mo12558w();
            }
        } while (iMo12558w == i11);
        c9098k.f31799d = iMo12558w;
    }

    /* JADX INFO: renamed from: L */
    public final void m12432L(int i10, C9098k c9098k, Object obj) throws IOException {
        if ((536870912 & i10) != 0) {
            c9098k.m12613v(2);
            C9109p0.m12695p(i10 & 1048575, obj, c9098k.f31796a.mo12557v());
        } else if (!this.f31711g) {
            C9109p0.m12695p(i10 & 1048575, obj, c9098k.m12596e());
        } else {
            c9098k.m12613v(2);
            C9109p0.m12695p(i10 & 1048575, obj, c9098k.f31796a.mo12556u());
        }
    }

    /* JADX INFO: renamed from: M */
    public final void m12433M(int i10, C9098k c9098k, Object obj) throws IOException {
        boolean z10 = (536870912 & i10) != 0;
        InterfaceC9058F interfaceC9058F = this.f31716l;
        if (z10) {
            c9098k.m12609r(interfaceC9058F.mo12388a(i10 & 1048575, obj), true);
        } else {
            c9098k.m12609r(interfaceC9058F.mo12388a(i10 & 1048575, obj), false);
        }
    }

    /* JADX INFO: renamed from: O */
    public final void m12434O(int i10, Object obj) {
        int i11 = this.f31705a[i10 + 2];
        long j10 = 1048575 & i11;
        if (j10 == 1048575) {
            return;
        }
        C9109p0.m12693n((1 << (i11 >>> 20)) | C9109p0.f31827c.m12709g(j10, obj), j10, obj);
    }

    /* JADX INFO: renamed from: P */
    public final void m12435P(int i10, int i11, Object obj) {
        C9109p0.m12693n(i10, this.f31705a[i11 + 2] & 1048575, obj);
    }

    /* JADX INFO: renamed from: Q */
    public final int m12436Q(int i10, int i11) {
        int[] iArr = this.f31705a;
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

    /* JADX INFO: renamed from: R */
    public final void m12437R(T t9, int i10, Object obj) {
        f31704q.putObject(t9, m12439U(i10) & 1048575, obj);
        m12434O(i10, t9);
    }

    /* JADX INFO: renamed from: S */
    public final void m12438S(int i10, int i11, Object obj, Object obj2) {
        f31704q.putObject(obj, m12439U(i11) & 1048575, obj2);
        m12435P(i10, i11, obj);
    }

    /* JADX INFO: renamed from: U */
    public final int m12439U(int i10) {
        return this.f31705a[i10 + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: V */
    public final void m12440V(T t9, InterfaceC9117t0 interfaceC9117t0) throws IOException {
        Map.Entry entry;
        char c10;
        int i10;
        boolean z10;
        C9073V<T> c9073v = this;
        boolean z11 = c9073v.f31710f;
        AbstractC9110q<?> abstractC9110q = c9073v.f31718n;
        if (z11) {
            C9116t<T> c9116tMo12718c = abstractC9110q.mo12718c(t9);
            if (c9116tMo12718c.f31838a.isEmpty()) {
                entry = null;
            } else {
                entry = (Map.Entry) c9116tMo12718c.m12740f().next();
            }
        } else {
            entry = null;
        }
        int[] iArr = c9073v.f31705a;
        int length = iArr.length;
        Unsafe unsafe = f31704q;
        int i11 = 1048575;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13 += 3) {
            int iM12439U = c9073v.m12439U(i13);
            int i14 = iArr[i13];
            int iM12420T = m12420T(iM12439U);
            if (iM12420T <= 17) {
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
                abstractC9110q.mo12716a(entry);
                if (i14 >= 0) {
                    abstractC9110q.mo12725j(entry);
                    throw null;
                }
            }
            long j10 = iM12439U & 1048575;
            switch (iM12420T) {
                case 0:
                    if (c9073v.m12458s(t9, i13, i11, i12, i10)) {
                        double dMo12699e = C9109p0.f31827c.mo12699e(j10, t9);
                        AbstractC9100l abstractC9100l = ((C9102m) interfaceC9117t0).f31810a;
                        abstractC9100l.getClass();
                        abstractC9100l.mo12633q(i14, Double.doubleToRawLongBits(dMo12699e));
                    }
                    break;
                case 1:
                    if (c9073v.m12458s(t9, i13, i11, i12, i10)) {
                        float fMo12700f = C9109p0.f31827c.mo12700f(j10, t9);
                        AbstractC9100l abstractC9100l2 = ((C9102m) interfaceC9117t0).f31810a;
                        abstractC9100l2.getClass();
                        abstractC9100l2.mo12631o(i14, Float.floatToRawIntBits(fMo12700f));
                    }
                    c9073v = this;
                    break;
                case 2:
                    if (c9073v.m12458s(t9, i13, i11, i12, i10)) {
                        ((C9102m) interfaceC9117t0).f31810a.mo12625B(i14, unsafe.getLong(t9, j10));
                    }
                    c9073v = this;
                    break;
                case 3:
                    if (c9073v.m12458s(t9, i13, i11, i12, i10)) {
                        ((C9102m) interfaceC9117t0).f31810a.mo12625B(i14, unsafe.getLong(t9, j10));
                    }
                    c9073v = this;
                    break;
                case 4:
                    if (c9073v.m12458s(t9, i13, i11, i12, i10)) {
                        ((C9102m) interfaceC9117t0).f31810a.mo12635s(i14, unsafe.getInt(t9, j10));
                    }
                    c9073v = this;
                    break;
                case 5:
                    if (c9073v.m12458s(t9, i13, i11, i12, i10)) {
                        ((C9102m) interfaceC9117t0).f31810a.mo12633q(i14, unsafe.getLong(t9, j10));
                    }
                    c9073v = this;
                    break;
                case 6:
                    if (c9073v.m12458s(t9, i13, i11, i12, i10)) {
                        ((C9102m) interfaceC9117t0).f31810a.mo12631o(i14, unsafe.getInt(t9, j10));
                    }
                    c9073v = this;
                    break;
                case 7:
                    if (c9073v.m12458s(t9, i13, i11, i12, i10)) {
                        ((C9102m) interfaceC9117t0).f31810a.mo12629m(i14, C9109p0.f31827c.mo12697c(j10, t9));
                    }
                    c9073v = this;
                    break;
                case 8:
                    if (c9073v.m12458s(t9, i13, i11, i12, i10)) {
                        m12421X(i14, unsafe.getObject(t9, j10), interfaceC9117t0);
                    }
                    c9073v = this;
                    break;
                case 9:
                    if (c9073v.m12458s(t9, i13, i11, i12, i10)) {
                        ((C9102m) interfaceC9117t0).f31810a.mo12637u(i14, (InterfaceC9070S) unsafe.getObject(t9, j10), c9073v.m12456p(i13));
                    }
                    break;
                case 10:
                    if (c9073v.m12458s(t9, i13, i11, i12, i10)) {
                        ((C9102m) interfaceC9117t0).m12652a(i14, (AbstractC9094i) unsafe.getObject(t9, j10));
                    }
                    c9073v = this;
                    break;
                case 11:
                    if (c9073v.m12458s(t9, i13, i11, i12, i10)) {
                        ((C9102m) interfaceC9117t0).f31810a.mo12642z(i14, unsafe.getInt(t9, j10));
                    }
                    c9073v = this;
                    break;
                case 12:
                    if (c9073v.m12458s(t9, i13, i11, i12, i10)) {
                        ((C9102m) interfaceC9117t0).f31810a.mo12635s(i14, unsafe.getInt(t9, j10));
                    }
                    c9073v = this;
                    break;
                case 13:
                    if (c9073v.m12458s(t9, i13, i11, i12, i10)) {
                        ((C9102m) interfaceC9117t0).f31810a.mo12631o(i14, unsafe.getInt(t9, j10));
                    }
                    c9073v = this;
                    break;
                case 14:
                    if (c9073v.m12458s(t9, i13, i11, i12, i10)) {
                        ((C9102m) interfaceC9117t0).f31810a.mo12633q(i14, unsafe.getLong(t9, j10));
                    }
                    c9073v = this;
                    break;
                case 15:
                    if (c9073v.m12458s(t9, i13, i11, i12, i10)) {
                        int i17 = unsafe.getInt(t9, j10);
                        ((C9102m) interfaceC9117t0).f31810a.mo12642z(i14, (i17 >> 31) ^ (i17 << 1));
                    }
                    c9073v = this;
                    break;
                case 16:
                    if (c9073v.m12458s(t9, i13, i11, i12, i10)) {
                        long j11 = unsafe.getLong(t9, j10);
                        ((C9102m) interfaceC9117t0).f31810a.mo12625B(i14, (j11 << 1) ^ (j11 >> 63));
                    }
                    c9073v = this;
                    break;
                case 17:
                    if (c9073v.m12458s(t9, i13, i11, i12, i10)) {
                        ((C9102m) interfaceC9117t0).m12653b(i14, unsafe.getObject(t9, j10), c9073v.m12456p(i13));
                    }
                    break;
                case 18:
                    z10 = false;
                    C9093h0.m12513p(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC9117t0, false);
                    break;
                case 19:
                    z10 = false;
                    C9093h0.m12517t(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC9117t0, false);
                    break;
                case 20:
                    z10 = false;
                    C9093h0.m12520w(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC9117t0, false);
                    break;
                case 21:
                    z10 = false;
                    C9093h0.m12497E(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC9117t0, false);
                    break;
                case 22:
                    z10 = false;
                    C9093h0.m12519v(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC9117t0, false);
                    break;
                case 23:
                    z10 = false;
                    C9093h0.m12516s(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC9117t0, false);
                    break;
                case 24:
                    z10 = false;
                    C9093h0.m12515r(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC9117t0, false);
                    break;
                case 25:
                    z10 = false;
                    C9093h0.m12511n(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC9117t0, false);
                    break;
                case 26:
                    C9093h0.m12495C(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC9117t0);
                    break;
                case 27:
                    C9093h0.m12521x(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC9117t0, c9073v.m12456p(i13));
                    break;
                case 28:
                    C9093h0.m12512o(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC9117t0);
                    break;
                case 29:
                    z10 = false;
                    C9093h0.m12496D(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC9117t0, false);
                    break;
                case 30:
                    z10 = false;
                    C9093h0.m12514q(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC9117t0, false);
                    break;
                case 31:
                    z10 = false;
                    C9093h0.m12522y(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC9117t0, false);
                    break;
                case 32:
                    z10 = false;
                    C9093h0.m12523z(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC9117t0, false);
                    break;
                case 33:
                    z10 = false;
                    C9093h0.m12493A(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC9117t0, false);
                    break;
                case 34:
                    z10 = false;
                    C9093h0.m12494B(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC9117t0, false);
                    break;
                case 35:
                    C9093h0.m12513p(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC9117t0, c10);
                    break;
                case 36:
                    C9093h0.m12517t(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC9117t0, c10);
                    break;
                case 37:
                    C9093h0.m12520w(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC9117t0, c10);
                    break;
                case 38:
                    C9093h0.m12497E(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC9117t0, c10);
                    break;
                case 39:
                    C9093h0.m12519v(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC9117t0, c10);
                    break;
                case 40:
                    C9093h0.m12516s(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC9117t0, c10);
                    break;
                case 41:
                    C9093h0.m12515r(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC9117t0, c10);
                    break;
                case 42:
                    C9093h0.m12511n(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC9117t0, c10);
                    break;
                case 43:
                    C9093h0.m12496D(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC9117t0, c10);
                    break;
                case 44:
                    C9093h0.m12514q(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC9117t0, c10);
                    break;
                case 45:
                    C9093h0.m12522y(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC9117t0, c10);
                    break;
                case 46:
                    C9093h0.m12523z(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC9117t0, c10);
                    break;
                case 47:
                    C9093h0.m12493A(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC9117t0, c10);
                    break;
                case 48:
                    C9093h0.m12494B(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC9117t0, c10);
                    break;
                case 49:
                    C9093h0.m12518u(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC9117t0, c9073v.m12456p(i13));
                    break;
                case 50:
                    c9073v.m12441W(interfaceC9117t0, i14, unsafe.getObject(t9, j10), i13);
                    break;
                case 51:
                    if (c9073v.m12459u(i14, i13, t9)) {
                        double dDoubleValue = ((Double) C9109p0.f31827c.m12711i(j10, t9)).doubleValue();
                        AbstractC9100l abstractC9100l3 = ((C9102m) interfaceC9117t0).f31810a;
                        abstractC9100l3.getClass();
                        abstractC9100l3.mo12633q(i14, Double.doubleToRawLongBits(dDoubleValue));
                    }
                    break;
                case 52:
                    if (c9073v.m12459u(i14, i13, t9)) {
                        float fFloatValue = ((Float) C9109p0.f31827c.m12711i(j10, t9)).floatValue();
                        AbstractC9100l abstractC9100l4 = ((C9102m) interfaceC9117t0).f31810a;
                        abstractC9100l4.getClass();
                        abstractC9100l4.mo12631o(i14, Float.floatToRawIntBits(fFloatValue));
                    }
                    break;
                case 53:
                    if (c9073v.m12459u(i14, i13, t9)) {
                        ((C9102m) interfaceC9117t0).f31810a.mo12625B(i14, m12418E(j10, t9));
                    }
                    break;
                case 54:
                    if (c9073v.m12459u(i14, i13, t9)) {
                        ((C9102m) interfaceC9117t0).f31810a.mo12625B(i14, m12418E(j10, t9));
                    }
                    break;
                case 55:
                    if (c9073v.m12459u(i14, i13, t9)) {
                        ((C9102m) interfaceC9117t0).f31810a.mo12635s(i14, m12417D(j10, t9));
                    }
                    break;
                case 56:
                    if (c9073v.m12459u(i14, i13, t9)) {
                        ((C9102m) interfaceC9117t0).f31810a.mo12633q(i14, m12418E(j10, t9));
                    }
                    break;
                case 57:
                    if (c9073v.m12459u(i14, i13, t9)) {
                        ((C9102m) interfaceC9117t0).f31810a.mo12631o(i14, m12417D(j10, t9));
                    }
                    break;
                case 58:
                    if (c9073v.m12459u(i14, i13, t9)) {
                        ((C9102m) interfaceC9117t0).f31810a.mo12629m(i14, ((Boolean) C9109p0.f31827c.m12711i(j10, t9)).booleanValue());
                    }
                    break;
                case 59:
                    if (c9073v.m12459u(i14, i13, t9)) {
                        m12421X(i14, unsafe.getObject(t9, j10), interfaceC9117t0);
                    }
                    break;
                case 60:
                    if (c9073v.m12459u(i14, i13, t9)) {
                        ((C9102m) interfaceC9117t0).f31810a.mo12637u(i14, (InterfaceC9070S) unsafe.getObject(t9, j10), c9073v.m12456p(i13));
                    }
                    break;
                case 61:
                    if (c9073v.m12459u(i14, i13, t9)) {
                        ((C9102m) interfaceC9117t0).m12652a(i14, (AbstractC9094i) unsafe.getObject(t9, j10));
                    }
                    break;
                case 62:
                    if (c9073v.m12459u(i14, i13, t9)) {
                        ((C9102m) interfaceC9117t0).f31810a.mo12642z(i14, m12417D(j10, t9));
                    }
                    break;
                case 63:
                    if (c9073v.m12459u(i14, i13, t9)) {
                        ((C9102m) interfaceC9117t0).f31810a.mo12635s(i14, m12417D(j10, t9));
                    }
                    break;
                case 64:
                    if (c9073v.m12459u(i14, i13, t9)) {
                        ((C9102m) interfaceC9117t0).f31810a.mo12631o(i14, m12417D(j10, t9));
                    }
                    break;
                case 65:
                    if (c9073v.m12459u(i14, i13, t9)) {
                        ((C9102m) interfaceC9117t0).f31810a.mo12633q(i14, m12418E(j10, t9));
                    }
                    break;
                case 66:
                    if (c9073v.m12459u(i14, i13, t9)) {
                        int iM12417D = m12417D(j10, t9);
                        ((C9102m) interfaceC9117t0).f31810a.mo12642z(i14, (iM12417D >> 31) ^ (iM12417D << 1));
                    }
                    break;
                case 67:
                    if (c9073v.m12459u(i14, i13, t9)) {
                        long jM12418E = m12418E(j10, t9);
                        ((C9102m) interfaceC9117t0).f31810a.mo12625B(i14, (jM12418E << c10) ^ (jM12418E >> 63));
                    }
                    break;
                case 68:
                    if (c9073v.m12459u(i14, i13, t9)) {
                        ((C9102m) interfaceC9117t0).m12653b(i14, unsafe.getObject(t9, j10), c9073v.m12456p(i13));
                    }
                    break;
                default:
                    break;
            }
        }
        if (entry != null) {
            abstractC9110q.mo12725j(entry);
            throw null;
        }
        AbstractC9103m0<?, ?> abstractC9103m0 = c9073v.f31717m;
        abstractC9103m0.mo12672r(abstractC9103m0.mo12661g(t9), interfaceC9117t0);
    }

    /* JADX INFO: renamed from: W */
    public final <K, V> void m12441W(InterfaceC9117t0 interfaceC9117t0, int i10, Object obj, int i11) throws IOException {
        if (obj != null) {
            Object objM12455o = m12455o(i11);
            InterfaceC9065M interfaceC9065M = this.f31719o;
            interfaceC9065M.mo12400b(objM12455o);
            C9064L c9064lMo12402d = interfaceC9065M.mo12402d(obj);
            AbstractC9100l abstractC9100l = ((C9102m) interfaceC9117t0).f31810a;
            abstractC9100l.getClass();
            Iterator<Map.Entry<K, V>> it = c9064lMo12402d.entrySet().iterator();
            if (it.hasNext()) {
                Map.Entry<K, V> next = it.next();
                abstractC9100l.mo12641y(i10, 2);
                next.getKey();
                next.getValue();
                throw null;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // androidx.glance.appwidget.protobuf.InterfaceC9091g0
    /* JADX INFO: renamed from: a */
    public final void mo12442a(T t9, T t10) {
        T t11;
        m12422l(t9);
        t10.getClass();
        int i10 = 0;
        while (true) {
            int[] iArr = this.f31705a;
            if (i10 >= iArr.length) {
                T t12 = t9;
                Class<?> cls = C9093h0.f31749a;
                AbstractC9103m0<?, ?> abstractC9103m0 = this.f31717m;
                abstractC9103m0.mo12669o(t12, abstractC9103m0.mo12665k(abstractC9103m0.mo12661g(t12), abstractC9103m0.mo12661g(t10)));
                if (this.f31710f) {
                    C9093h0.m12508k(this.f31718n, t12, t10);
                    return;
                }
                return;
            }
            int iM12439U = m12439U(i10);
            long j10 = 1048575 & iM12439U;
            int i11 = iArr[i10];
            switch (m12420T(iM12439U)) {
                case 0:
                    if (!m12457r(i10, t10)) {
                        t11 = t9;
                    } else {
                        C9109p0.e eVar = C9109p0.f31827c;
                        t11 = t9;
                        eVar.mo12703m(t11, j10, eVar.mo12699e(j10, t10));
                        m12434O(i10, t11);
                    }
                    break;
                case 1:
                    if (m12457r(i10, t10)) {
                        C9109p0.e eVar2 = C9109p0.f31827c;
                        eVar2.mo12704n(t9, j10, eVar2.mo12700f(j10, t10));
                        m12434O(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 2:
                    if (m12457r(i10, t10)) {
                        C9109p0.m12694o(t9, j10, C9109p0.f31827c.m12710h(j10, t10));
                        m12434O(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 3:
                    if (m12457r(i10, t10)) {
                        C9109p0.m12694o(t9, j10, C9109p0.f31827c.m12710h(j10, t10));
                        m12434O(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 4:
                    if (m12457r(i10, t10)) {
                        C9109p0.m12693n(C9109p0.f31827c.m12709g(j10, t10), j10, t9);
                        m12434O(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 5:
                    if (m12457r(i10, t10)) {
                        C9109p0.m12694o(t9, j10, C9109p0.f31827c.m12710h(j10, t10));
                        m12434O(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 6:
                    if (m12457r(i10, t10)) {
                        C9109p0.m12693n(C9109p0.f31827c.m12709g(j10, t10), j10, t9);
                        m12434O(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 7:
                    if (m12457r(i10, t10)) {
                        C9109p0.e eVar3 = C9109p0.f31827c;
                        eVar3.mo12701k(eVar3.mo12697c(j10, t10), j10, t9);
                        m12434O(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 8:
                    if (m12457r(i10, t10)) {
                        C9109p0.m12695p(j10, t9, C9109p0.f31827c.m12711i(j10, t10));
                        m12434O(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 9:
                    m12462x(t9, i10, t10);
                    t11 = t9;
                    break;
                case 10:
                    if (m12457r(i10, t10)) {
                        C9109p0.m12695p(j10, t9, C9109p0.f31827c.m12711i(j10, t10));
                        m12434O(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 11:
                    if (m12457r(i10, t10)) {
                        C9109p0.m12693n(C9109p0.f31827c.m12709g(j10, t10), j10, t9);
                        m12434O(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 12:
                    if (m12457r(i10, t10)) {
                        C9109p0.m12693n(C9109p0.f31827c.m12709g(j10, t10), j10, t9);
                        m12434O(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 13:
                    if (m12457r(i10, t10)) {
                        C9109p0.m12693n(C9109p0.f31827c.m12709g(j10, t10), j10, t9);
                        m12434O(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 14:
                    if (m12457r(i10, t10)) {
                        C9109p0.m12694o(t9, j10, C9109p0.f31827c.m12710h(j10, t10));
                        m12434O(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 15:
                    if (m12457r(i10, t10)) {
                        C9109p0.m12693n(C9109p0.f31827c.m12709g(j10, t10), j10, t9);
                        m12434O(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 16:
                    if (m12457r(i10, t10)) {
                        C9109p0.m12694o(t9, j10, C9109p0.f31827c.m12710h(j10, t10));
                        m12434O(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 17:
                    m12462x(t9, i10, t10);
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
                    this.f31716l.mo12389b(j10, t9, t10);
                    t11 = t9;
                    break;
                case 50:
                    Class<?> cls2 = C9093h0.f31749a;
                    C9109p0.e eVar4 = C9109p0.f31827c;
                    C9109p0.m12695p(j10, t9, this.f31719o.mo12399a(eVar4.m12711i(j10, t9), eVar4.m12711i(j10, t10)));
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
                    if (m12459u(i11, i10, t10)) {
                        C9109p0.m12695p(j10, t9, C9109p0.f31827c.m12711i(j10, t10));
                        m12435P(i11, i10, t9);
                    }
                    t11 = t9;
                    break;
                case 60:
                    m12463y(t9, i10, t10);
                    t11 = t9;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (m12459u(i11, i10, t10)) {
                        C9109p0.m12695p(j10, t9, C9109p0.f31827c.m12711i(j10, t10));
                        m12435P(i11, i10, t9);
                    }
                    t11 = t9;
                    break;
                case 68:
                    m12463y(t9, i10, t10);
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
    @Override // androidx.glance.appwidget.protobuf.InterfaceC9091g0
    /* JADX INFO: renamed from: b */
    public final void mo12443b(T t9) {
        if (m12424t(t9)) {
            if (t9 instanceof AbstractC9121x) {
                AbstractC9121x abstractC9121x = (AbstractC9121x) t9;
                abstractC9121x.mo12471g(Log.LOG_LEVEL_OFF);
                abstractC9121x.memoizedHashCode = 0;
                abstractC9121x.m12755n();
            }
            int[] iArr = this.f31705a;
            int length = iArr.length;
            for (int i10 = 0; i10 < length; i10 += 3) {
                int iM12439U = m12439U(i10);
                long j10 = 1048575 & iM12439U;
                int iM12420T = m12420T(iM12439U);
                if (iM12420T != 9) {
                    if (iM12420T != 60 && iM12420T != 68) {
                        switch (iM12420T) {
                            case 17:
                                if (m12457r(i10, t9)) {
                                    m12456p(i10).mo12443b(f31704q.getObject(t9, j10));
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
                                this.f31716l.mo12390c(j10, t9);
                                break;
                            case 50:
                                Unsafe unsafe = f31704q;
                                Object object = unsafe.getObject(t9, j10);
                                if (object != null) {
                                    unsafe.putObject(t9, j10, this.f31719o.mo12403e(object));
                                }
                                break;
                        }
                    } else if (m12459u(iArr[i10], i10, t9)) {
                        m12456p(i10).mo12443b(f31704q.getObject(t9, j10));
                    }
                } else if (m12457r(i10, t9)) {
                    m12456p(i10).mo12443b(f31704q.getObject(t9, j10));
                }
            }
            this.f31717m.mo12664j(t9);
            if (this.f31710f) {
                this.f31718n.mo12721f(t9);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.glance.appwidget.protobuf.InterfaceC9091g0
    /* JADX INFO: renamed from: c */
    public final boolean mo12444c(T t9) {
        int i10;
        int i11;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        while (i14 < this.f31713i) {
            int i15 = this.f31712h[i14];
            int[] iArr = this.f31705a;
            int i16 = iArr[i15];
            int iM12439U = m12439U(i15);
            int i17 = iArr[i15 + 2];
            int i18 = i17 & 1048575;
            int i19 = 1 << (i17 >>> 20);
            if (i18 != i12) {
                if (i18 != 1048575) {
                    i13 = f31704q.getInt(t9, i18);
                }
                i11 = i13;
                i10 = i18;
            } else {
                int i20 = i13;
                i10 = i12;
                i11 = i20;
            }
            if ((268435456 & iM12439U) == 0 || m12458s(t9, i15, i10, i11, i19)) {
                int iM12420T = m12420T(iM12439U);
                if (iM12420T == 9 || iM12420T == 17) {
                    if (m12458s(t9, i15, i10, i11, i19)) {
                        if (!m12456p(i15).mo12444c(C9109p0.f31827c.m12711i(iM12439U & 1048575, t9))) {
                        }
                    } else {
                        continue;
                    }
                    i14++;
                    i12 = i10;
                    i13 = i11;
                } else {
                    if (iM12420T != 27) {
                        if (iM12420T == 60 || iM12420T == 68) {
                            if (m12459u(i16, i15, t9)) {
                                if (!m12456p(i15).mo12444c(C9109p0.f31827c.m12711i(iM12439U & 1048575, t9))) {
                                }
                            } else {
                                continue;
                            }
                        } else if (iM12420T != 49) {
                            if (iM12420T != 50) {
                                continue;
                            } else {
                                Object objM12711i = C9109p0.f31827c.m12711i(iM12439U & 1048575, t9);
                                InterfaceC9065M interfaceC9065M = this.f31719o;
                                if (!interfaceC9065M.mo12402d(objM12711i).isEmpty()) {
                                    interfaceC9065M.mo12400b(m12455o(i15));
                                    throw null;
                                }
                            }
                        }
                        i14++;
                        i12 = i10;
                        i13 = i11;
                    }
                    List list = (List) C9109p0.f31827c.m12711i(iM12439U & 1048575, t9);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        InterfaceC9091g0 interfaceC9091g0M12456p = m12456p(i15);
                        for (int i21 = 0; i21 < list.size(); i21++) {
                            if (interfaceC9091g0M12456p.mo12444c(list.get(i21))) {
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
        if (this.f31710f) {
            this.f31718n.mo12718c(t9).m12739d();
        }
        return true;
    }

    @Override // androidx.glance.appwidget.protobuf.InterfaceC9091g0
    /* JADX INFO: renamed from: d */
    public final T mo12445d() {
        return (T) this.f31715k.mo12466a(this.f31709e);
    }

    @Override // androidx.glance.appwidget.protobuf.InterfaceC9091g0
    /* JADX INFO: renamed from: e */
    public final void mo12446e(Object obj, C9098k c9098k, C9108p c9108p) throws IOException {
        c9108p.getClass();
        m12422l(obj);
        m12460v(this.f31717m, this.f31718n, obj, c9098k, c9108p);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006e  */
    @Override // androidx.glance.appwidget.protobuf.InterfaceC9091g0
    /* JADX INFO: renamed from: f */
    public final void mo12447f(T t9, InterfaceC9117t0 interfaceC9117t0) throws IOException {
        Map.Entry entry;
        Iterator it;
        C9102m c9102m = (C9102m) interfaceC9117t0;
        c9102m.getClass();
        if (InterfaceC9117t0.a.ASCENDING != InterfaceC9117t0.a.DESCENDING) {
            m12440V(t9, interfaceC9117t0);
            return;
        }
        AbstractC9103m0<?, ?> abstractC9103m0 = this.f31717m;
        abstractC9103m0.mo12672r(abstractC9103m0.mo12661g(t9), interfaceC9117t0);
        boolean z10 = this.f31710f;
        AbstractC9110q<?> abstractC9110q = this.f31718n;
        if (z10) {
            C9116t<T> c9116tMo12718c = abstractC9110q.mo12718c(t9);
            if (c9116tMo12718c.f31838a.isEmpty()) {
                entry = null;
            } else {
                C9095i0 c9095i0 = c9116tMo12718c.f31838a;
                if (c9095i0.isEmpty()) {
                    it = Collections.emptyIterator();
                } else if (c9116tMo12718c.f31840c) {
                    if (c9095i0.f31783f == null) {
                        c9095i0.f31783f = new C9097j0.b();
                    }
                    it = new C9055C.b(c9095i0.f31783f.iterator());
                } else {
                    if (c9095i0.f31783f == null) {
                        c9095i0.f31783f = new C9097j0.b();
                    }
                    it = c9095i0.f31783f.iterator();
                }
                entry = (Map.Entry) it.next();
            }
        } else {
            entry = null;
        }
        int[] iArr = this.f31705a;
        for (int length = iArr.length - 3; length >= 0; length -= 3) {
            int iM12439U = m12439U(length);
            int i10 = iArr[length];
            if (entry != null) {
                abstractC9110q.mo12716a(entry);
                if (i10 < 0) {
                    abstractC9110q.mo12725j(entry);
                    throw null;
                }
            }
            switch (m12420T(iM12439U)) {
                case 0:
                    if (m12457r(length, t9)) {
                        double dMo12699e = C9109p0.f31827c.mo12699e(iM12439U & 1048575, t9);
                        AbstractC9100l abstractC9100l = c9102m.f31810a;
                        abstractC9100l.getClass();
                        abstractC9100l.mo12633q(i10, Double.doubleToRawLongBits(dMo12699e));
                    }
                    break;
                case 1:
                    if (m12457r(length, t9)) {
                        float fMo12700f = C9109p0.f31827c.mo12700f(iM12439U & 1048575, t9);
                        AbstractC9100l abstractC9100l2 = c9102m.f31810a;
                        abstractC9100l2.getClass();
                        abstractC9100l2.mo12631o(i10, Float.floatToRawIntBits(fMo12700f));
                    }
                    break;
                case 2:
                    if (m12457r(length, t9)) {
                        c9102m.f31810a.mo12625B(i10, C9109p0.f31827c.m12710h(iM12439U & 1048575, t9));
                    }
                    break;
                case 3:
                    if (m12457r(length, t9)) {
                        c9102m.f31810a.mo12625B(i10, C9109p0.f31827c.m12710h(iM12439U & 1048575, t9));
                    }
                    break;
                case 4:
                    if (m12457r(length, t9)) {
                        c9102m.f31810a.mo12635s(i10, C9109p0.f31827c.m12709g(iM12439U & 1048575, t9));
                    }
                    break;
                case 5:
                    if (m12457r(length, t9)) {
                        c9102m.f31810a.mo12633q(i10, C9109p0.f31827c.m12710h(iM12439U & 1048575, t9));
                    }
                    break;
                case 6:
                    if (m12457r(length, t9)) {
                        c9102m.f31810a.mo12631o(i10, C9109p0.f31827c.m12709g(iM12439U & 1048575, t9));
                    }
                    break;
                case 7:
                    if (m12457r(length, t9)) {
                        c9102m.f31810a.mo12629m(i10, C9109p0.f31827c.mo12697c(iM12439U & 1048575, t9));
                    }
                    break;
                case 8:
                    if (m12457r(length, t9)) {
                        m12421X(i10, C9109p0.f31827c.m12711i(iM12439U & 1048575, t9), interfaceC9117t0);
                    }
                    break;
                case 9:
                    if (m12457r(length, t9)) {
                        c9102m.f31810a.mo12637u(i10, (InterfaceC9070S) C9109p0.f31827c.m12711i(iM12439U & 1048575, t9), m12456p(length));
                    }
                    break;
                case 10:
                    if (m12457r(length, t9)) {
                        c9102m.m12652a(i10, (AbstractC9094i) C9109p0.f31827c.m12711i(iM12439U & 1048575, t9));
                    }
                    break;
                case 11:
                    if (m12457r(length, t9)) {
                        c9102m.f31810a.mo12642z(i10, C9109p0.f31827c.m12709g(iM12439U & 1048575, t9));
                    }
                    break;
                case 12:
                    if (m12457r(length, t9)) {
                        c9102m.f31810a.mo12635s(i10, C9109p0.f31827c.m12709g(iM12439U & 1048575, t9));
                    }
                    break;
                case 13:
                    if (m12457r(length, t9)) {
                        c9102m.f31810a.mo12631o(i10, C9109p0.f31827c.m12709g(iM12439U & 1048575, t9));
                    }
                    break;
                case 14:
                    if (m12457r(length, t9)) {
                        c9102m.f31810a.mo12633q(i10, C9109p0.f31827c.m12710h(iM12439U & 1048575, t9));
                    }
                    break;
                case 15:
                    if (m12457r(length, t9)) {
                        int iM12709g = C9109p0.f31827c.m12709g(iM12439U & 1048575, t9);
                        c9102m.f31810a.mo12642z(i10, (iM12709g >> 31) ^ (iM12709g << 1));
                    }
                    break;
                case 16:
                    if (m12457r(length, t9)) {
                        long jM12710h = C9109p0.f31827c.m12710h(iM12439U & 1048575, t9);
                        c9102m.f31810a.mo12625B(i10, (jM12710h << 1) ^ (jM12710h >> 63));
                    }
                    break;
                case 17:
                    if (m12457r(length, t9)) {
                        c9102m.m12653b(i10, C9109p0.f31827c.m12711i(iM12439U & 1048575, t9), m12456p(length));
                    }
                    break;
                case 18:
                    C9093h0.m12513p(iArr[length], (List) C9109p0.f31827c.m12711i(iM12439U & 1048575, t9), interfaceC9117t0, false);
                    break;
                case 19:
                    C9093h0.m12517t(iArr[length], (List) C9109p0.f31827c.m12711i(iM12439U & 1048575, t9), interfaceC9117t0, false);
                    break;
                case 20:
                    C9093h0.m12520w(iArr[length], (List) C9109p0.f31827c.m12711i(iM12439U & 1048575, t9), interfaceC9117t0, false);
                    break;
                case 21:
                    C9093h0.m12497E(iArr[length], (List) C9109p0.f31827c.m12711i(iM12439U & 1048575, t9), interfaceC9117t0, false);
                    break;
                case 22:
                    C9093h0.m12519v(iArr[length], (List) C9109p0.f31827c.m12711i(iM12439U & 1048575, t9), interfaceC9117t0, false);
                    break;
                case 23:
                    C9093h0.m12516s(iArr[length], (List) C9109p0.f31827c.m12711i(iM12439U & 1048575, t9), interfaceC9117t0, false);
                    break;
                case 24:
                    C9093h0.m12515r(iArr[length], (List) C9109p0.f31827c.m12711i(iM12439U & 1048575, t9), interfaceC9117t0, false);
                    break;
                case 25:
                    C9093h0.m12511n(iArr[length], (List) C9109p0.f31827c.m12711i(iM12439U & 1048575, t9), interfaceC9117t0, false);
                    break;
                case 26:
                    C9093h0.m12495C(iArr[length], (List) C9109p0.f31827c.m12711i(iM12439U & 1048575, t9), interfaceC9117t0);
                    break;
                case 27:
                    C9093h0.m12521x(iArr[length], (List) C9109p0.f31827c.m12711i(iM12439U & 1048575, t9), interfaceC9117t0, m12456p(length));
                    break;
                case 28:
                    C9093h0.m12512o(iArr[length], (List) C9109p0.f31827c.m12711i(iM12439U & 1048575, t9), interfaceC9117t0);
                    break;
                case 29:
                    C9093h0.m12496D(iArr[length], (List) C9109p0.f31827c.m12711i(iM12439U & 1048575, t9), interfaceC9117t0, false);
                    break;
                case 30:
                    C9093h0.m12514q(iArr[length], (List) C9109p0.f31827c.m12711i(iM12439U & 1048575, t9), interfaceC9117t0, false);
                    break;
                case 31:
                    C9093h0.m12522y(iArr[length], (List) C9109p0.f31827c.m12711i(iM12439U & 1048575, t9), interfaceC9117t0, false);
                    break;
                case 32:
                    C9093h0.m12523z(iArr[length], (List) C9109p0.f31827c.m12711i(iM12439U & 1048575, t9), interfaceC9117t0, false);
                    break;
                case 33:
                    C9093h0.m12493A(iArr[length], (List) C9109p0.f31827c.m12711i(iM12439U & 1048575, t9), interfaceC9117t0, false);
                    break;
                case 34:
                    C9093h0.m12494B(iArr[length], (List) C9109p0.f31827c.m12711i(iM12439U & 1048575, t9), interfaceC9117t0, false);
                    break;
                case 35:
                    C9093h0.m12513p(iArr[length], (List) C9109p0.f31827c.m12711i(iM12439U & 1048575, t9), interfaceC9117t0, true);
                    break;
                case 36:
                    C9093h0.m12517t(iArr[length], (List) C9109p0.f31827c.m12711i(iM12439U & 1048575, t9), interfaceC9117t0, true);
                    break;
                case 37:
                    C9093h0.m12520w(iArr[length], (List) C9109p0.f31827c.m12711i(iM12439U & 1048575, t9), interfaceC9117t0, true);
                    break;
                case 38:
                    C9093h0.m12497E(iArr[length], (List) C9109p0.f31827c.m12711i(iM12439U & 1048575, t9), interfaceC9117t0, true);
                    break;
                case 39:
                    C9093h0.m12519v(iArr[length], (List) C9109p0.f31827c.m12711i(iM12439U & 1048575, t9), interfaceC9117t0, true);
                    break;
                case 40:
                    C9093h0.m12516s(iArr[length], (List) C9109p0.f31827c.m12711i(iM12439U & 1048575, t9), interfaceC9117t0, true);
                    break;
                case 41:
                    C9093h0.m12515r(iArr[length], (List) C9109p0.f31827c.m12711i(iM12439U & 1048575, t9), interfaceC9117t0, true);
                    break;
                case 42:
                    C9093h0.m12511n(iArr[length], (List) C9109p0.f31827c.m12711i(iM12439U & 1048575, t9), interfaceC9117t0, true);
                    break;
                case 43:
                    C9093h0.m12496D(iArr[length], (List) C9109p0.f31827c.m12711i(iM12439U & 1048575, t9), interfaceC9117t0, true);
                    break;
                case 44:
                    C9093h0.m12514q(iArr[length], (List) C9109p0.f31827c.m12711i(iM12439U & 1048575, t9), interfaceC9117t0, true);
                    break;
                case 45:
                    C9093h0.m12522y(iArr[length], (List) C9109p0.f31827c.m12711i(iM12439U & 1048575, t9), interfaceC9117t0, true);
                    break;
                case 46:
                    C9093h0.m12523z(iArr[length], (List) C9109p0.f31827c.m12711i(iM12439U & 1048575, t9), interfaceC9117t0, true);
                    break;
                case 47:
                    C9093h0.m12493A(iArr[length], (List) C9109p0.f31827c.m12711i(iM12439U & 1048575, t9), interfaceC9117t0, true);
                    break;
                case 48:
                    C9093h0.m12494B(iArr[length], (List) C9109p0.f31827c.m12711i(iM12439U & 1048575, t9), interfaceC9117t0, true);
                    break;
                case 49:
                    C9093h0.m12518u(iArr[length], (List) C9109p0.f31827c.m12711i(iM12439U & 1048575, t9), interfaceC9117t0, m12456p(length));
                    break;
                case 50:
                    m12441W(interfaceC9117t0, i10, C9109p0.f31827c.m12711i(iM12439U & 1048575, t9), length);
                    break;
                case 51:
                    if (m12459u(i10, length, t9)) {
                        double dDoubleValue = ((Double) C9109p0.f31827c.m12711i(iM12439U & 1048575, t9)).doubleValue();
                        AbstractC9100l abstractC9100l3 = c9102m.f31810a;
                        abstractC9100l3.getClass();
                        abstractC9100l3.mo12633q(i10, Double.doubleToRawLongBits(dDoubleValue));
                    }
                    break;
                case 52:
                    if (m12459u(i10, length, t9)) {
                        float fFloatValue = ((Float) C9109p0.f31827c.m12711i(iM12439U & 1048575, t9)).floatValue();
                        AbstractC9100l abstractC9100l4 = c9102m.f31810a;
                        abstractC9100l4.getClass();
                        abstractC9100l4.mo12631o(i10, Float.floatToRawIntBits(fFloatValue));
                    }
                    break;
                case 53:
                    if (m12459u(i10, length, t9)) {
                        c9102m.f31810a.mo12625B(i10, m12418E(iM12439U & 1048575, t9));
                    }
                    break;
                case 54:
                    if (m12459u(i10, length, t9)) {
                        c9102m.f31810a.mo12625B(i10, m12418E(iM12439U & 1048575, t9));
                    }
                    break;
                case 55:
                    if (m12459u(i10, length, t9)) {
                        c9102m.f31810a.mo12635s(i10, m12417D(iM12439U & 1048575, t9));
                    }
                    break;
                case 56:
                    if (m12459u(i10, length, t9)) {
                        c9102m.f31810a.mo12633q(i10, m12418E(iM12439U & 1048575, t9));
                    }
                    break;
                case 57:
                    if (m12459u(i10, length, t9)) {
                        c9102m.f31810a.mo12631o(i10, m12417D(iM12439U & 1048575, t9));
                    }
                    break;
                case 58:
                    if (m12459u(i10, length, t9)) {
                        c9102m.f31810a.mo12629m(i10, ((Boolean) C9109p0.f31827c.m12711i(iM12439U & 1048575, t9)).booleanValue());
                    }
                    break;
                case 59:
                    if (m12459u(i10, length, t9)) {
                        m12421X(i10, C9109p0.f31827c.m12711i(iM12439U & 1048575, t9), interfaceC9117t0);
                    }
                    break;
                case 60:
                    if (m12459u(i10, length, t9)) {
                        c9102m.f31810a.mo12637u(i10, (InterfaceC9070S) C9109p0.f31827c.m12711i(iM12439U & 1048575, t9), m12456p(length));
                    }
                    break;
                case 61:
                    if (m12459u(i10, length, t9)) {
                        c9102m.m12652a(i10, (AbstractC9094i) C9109p0.f31827c.m12711i(iM12439U & 1048575, t9));
                    }
                    break;
                case 62:
                    if (m12459u(i10, length, t9)) {
                        c9102m.f31810a.mo12642z(i10, m12417D(iM12439U & 1048575, t9));
                    }
                    break;
                case 63:
                    if (m12459u(i10, length, t9)) {
                        c9102m.f31810a.mo12635s(i10, m12417D(iM12439U & 1048575, t9));
                    }
                    break;
                case 64:
                    if (m12459u(i10, length, t9)) {
                        c9102m.f31810a.mo12631o(i10, m12417D(iM12439U & 1048575, t9));
                    }
                    break;
                case 65:
                    if (m12459u(i10, length, t9)) {
                        c9102m.f31810a.mo12633q(i10, m12418E(iM12439U & 1048575, t9));
                    }
                    break;
                case 66:
                    if (m12459u(i10, length, t9)) {
                        int iM12417D = m12417D(iM12439U & 1048575, t9);
                        c9102m.f31810a.mo12642z(i10, (iM12417D >> 31) ^ (iM12417D << 1));
                    }
                    break;
                case 67:
                    if (m12459u(i10, length, t9)) {
                        long jM12418E = m12418E(iM12439U & 1048575, t9);
                        c9102m.f31810a.mo12625B(i10, (jM12418E << 1) ^ (jM12418E >> 63));
                    }
                    break;
                case 68:
                    if (m12459u(i10, length, t9)) {
                        c9102m.m12653b(i10, C9109p0.f31827c.m12711i(iM12439U & 1048575, t9), m12456p(length));
                    }
                    break;
            }
        }
        if (entry == null) {
            return;
        }
        abstractC9110q.mo12725j(entry);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00e1 A[PHI: r3
      0x00e1: PHI (r3v32 int) = (r3v10 int), (r3v33 int) binds: [B:83:0x0216, B:41:0x00df] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.glance.appwidget.protobuf.InterfaceC9091g0
    /* JADX INFO: renamed from: g */
    public final int mo12448g(AbstractC9121x abstractC9121x) {
        int i10;
        int iM12765b;
        int i11;
        int[] iArr = this.f31705a;
        int length = iArr.length;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13 += 3) {
            int iM12439U = m12439U(i13);
            int i14 = iArr[i13];
            long j10 = 1048575 & iM12439U;
            int i15 = 1237;
            int iHashCode = 37;
            switch (m12420T(iM12439U)) {
                case 0:
                    i10 = i12 * 53;
                    iM12765b = C9123z.m12765b(Double.doubleToLongBits(C9109p0.f31827c.mo12699e(j10, abstractC9121x)));
                    i12 = iM12765b + i10;
                    break;
                case 1:
                    i10 = i12 * 53;
                    iM12765b = Float.floatToIntBits(C9109p0.f31827c.mo12700f(j10, abstractC9121x));
                    i12 = iM12765b + i10;
                    break;
                case 2:
                    i10 = i12 * 53;
                    iM12765b = C9123z.m12765b(C9109p0.f31827c.m12710h(j10, abstractC9121x));
                    i12 = iM12765b + i10;
                    break;
                case 3:
                    i10 = i12 * 53;
                    iM12765b = C9123z.m12765b(C9109p0.f31827c.m12710h(j10, abstractC9121x));
                    i12 = iM12765b + i10;
                    break;
                case 4:
                    i10 = i12 * 53;
                    iM12765b = C9109p0.f31827c.m12709g(j10, abstractC9121x);
                    i12 = iM12765b + i10;
                    break;
                case 5:
                    i10 = i12 * 53;
                    iM12765b = C9123z.m12765b(C9109p0.f31827c.m12710h(j10, abstractC9121x));
                    i12 = iM12765b + i10;
                    break;
                case 6:
                    i10 = i12 * 53;
                    iM12765b = C9109p0.f31827c.m12709g(j10, abstractC9121x);
                    i12 = iM12765b + i10;
                    break;
                case 7:
                    i11 = i12 * 53;
                    boolean zMo12697c = C9109p0.f31827c.mo12697c(j10, abstractC9121x);
                    Charset charset = C9123z.f31854a;
                    if (zMo12697c) {
                        i15 = 1231;
                    }
                    i12 = i15 + i11;
                    break;
                case 8:
                    i10 = i12 * 53;
                    iM12765b = ((String) C9109p0.f31827c.m12711i(j10, abstractC9121x)).hashCode();
                    i12 = iM12765b + i10;
                    break;
                case 9:
                    Object objM12711i = C9109p0.f31827c.m12711i(j10, abstractC9121x);
                    if (objM12711i != null) {
                        iHashCode = objM12711i.hashCode();
                    }
                    i12 = (i12 * 53) + iHashCode;
                    break;
                case 10:
                    i10 = i12 * 53;
                    iM12765b = C9109p0.f31827c.m12711i(j10, abstractC9121x).hashCode();
                    i12 = iM12765b + i10;
                    break;
                case 11:
                    i10 = i12 * 53;
                    iM12765b = C9109p0.f31827c.m12709g(j10, abstractC9121x);
                    i12 = iM12765b + i10;
                    break;
                case 12:
                    i10 = i12 * 53;
                    iM12765b = C9109p0.f31827c.m12709g(j10, abstractC9121x);
                    i12 = iM12765b + i10;
                    break;
                case 13:
                    i10 = i12 * 53;
                    iM12765b = C9109p0.f31827c.m12709g(j10, abstractC9121x);
                    i12 = iM12765b + i10;
                    break;
                case 14:
                    i10 = i12 * 53;
                    iM12765b = C9123z.m12765b(C9109p0.f31827c.m12710h(j10, abstractC9121x));
                    i12 = iM12765b + i10;
                    break;
                case 15:
                    i10 = i12 * 53;
                    iM12765b = C9109p0.f31827c.m12709g(j10, abstractC9121x);
                    i12 = iM12765b + i10;
                    break;
                case 16:
                    i10 = i12 * 53;
                    iM12765b = C9123z.m12765b(C9109p0.f31827c.m12710h(j10, abstractC9121x));
                    i12 = iM12765b + i10;
                    break;
                case 17:
                    Object objM12711i2 = C9109p0.f31827c.m12711i(j10, abstractC9121x);
                    if (objM12711i2 != null) {
                        iHashCode = objM12711i2.hashCode();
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
                    iM12765b = C9109p0.f31827c.m12711i(j10, abstractC9121x).hashCode();
                    i12 = iM12765b + i10;
                    break;
                case 50:
                    i10 = i12 * 53;
                    iM12765b = C9109p0.f31827c.m12711i(j10, abstractC9121x).hashCode();
                    i12 = iM12765b + i10;
                    break;
                case 51:
                    if (m12459u(i14, i13, abstractC9121x)) {
                        i10 = i12 * 53;
                        iM12765b = C9123z.m12765b(Double.doubleToLongBits(((Double) C9109p0.f31827c.m12711i(j10, abstractC9121x)).doubleValue()));
                        i12 = iM12765b + i10;
                    }
                    break;
                case 52:
                    if (m12459u(i14, i13, abstractC9121x)) {
                        i10 = i12 * 53;
                        iM12765b = Float.floatToIntBits(((Float) C9109p0.f31827c.m12711i(j10, abstractC9121x)).floatValue());
                        i12 = iM12765b + i10;
                    }
                    break;
                case 53:
                    if (m12459u(i14, i13, abstractC9121x)) {
                        i10 = i12 * 53;
                        iM12765b = C9123z.m12765b(m12418E(j10, abstractC9121x));
                        i12 = iM12765b + i10;
                    }
                    break;
                case 54:
                    if (m12459u(i14, i13, abstractC9121x)) {
                        i10 = i12 * 53;
                        iM12765b = C9123z.m12765b(m12418E(j10, abstractC9121x));
                        i12 = iM12765b + i10;
                    }
                    break;
                case 55:
                    if (m12459u(i14, i13, abstractC9121x)) {
                        i10 = i12 * 53;
                        iM12765b = m12417D(j10, abstractC9121x);
                        i12 = iM12765b + i10;
                    }
                    break;
                case 56:
                    if (m12459u(i14, i13, abstractC9121x)) {
                        i10 = i12 * 53;
                        iM12765b = C9123z.m12765b(m12418E(j10, abstractC9121x));
                        i12 = iM12765b + i10;
                    }
                    break;
                case 57:
                    if (m12459u(i14, i13, abstractC9121x)) {
                        i10 = i12 * 53;
                        iM12765b = m12417D(j10, abstractC9121x);
                        i12 = iM12765b + i10;
                    }
                    break;
                case 58:
                    if (m12459u(i14, i13, abstractC9121x)) {
                        i11 = i12 * 53;
                        boolean zBooleanValue = ((Boolean) C9109p0.f31827c.m12711i(j10, abstractC9121x)).booleanValue();
                        Charset charset2 = C9123z.f31854a;
                        if (zBooleanValue) {
                            i15 = 1231;
                        }
                        i12 = i15 + i11;
                    }
                    break;
                case 59:
                    if (m12459u(i14, i13, abstractC9121x)) {
                        i10 = i12 * 53;
                        iM12765b = ((String) C9109p0.f31827c.m12711i(j10, abstractC9121x)).hashCode();
                        i12 = iM12765b + i10;
                    }
                    break;
                case 60:
                    if (m12459u(i14, i13, abstractC9121x)) {
                        i10 = i12 * 53;
                        iM12765b = C9109p0.f31827c.m12711i(j10, abstractC9121x).hashCode();
                        i12 = iM12765b + i10;
                    }
                    break;
                case 61:
                    if (m12459u(i14, i13, abstractC9121x)) {
                        i10 = i12 * 53;
                        iM12765b = C9109p0.f31827c.m12711i(j10, abstractC9121x).hashCode();
                        i12 = iM12765b + i10;
                    }
                    break;
                case 62:
                    if (m12459u(i14, i13, abstractC9121x)) {
                        i10 = i12 * 53;
                        iM12765b = m12417D(j10, abstractC9121x);
                        i12 = iM12765b + i10;
                    }
                    break;
                case 63:
                    if (m12459u(i14, i13, abstractC9121x)) {
                        i10 = i12 * 53;
                        iM12765b = m12417D(j10, abstractC9121x);
                        i12 = iM12765b + i10;
                    }
                    break;
                case 64:
                    if (m12459u(i14, i13, abstractC9121x)) {
                        i10 = i12 * 53;
                        iM12765b = m12417D(j10, abstractC9121x);
                        i12 = iM12765b + i10;
                    }
                    break;
                case 65:
                    if (m12459u(i14, i13, abstractC9121x)) {
                        i10 = i12 * 53;
                        iM12765b = C9123z.m12765b(m12418E(j10, abstractC9121x));
                        i12 = iM12765b + i10;
                    }
                    break;
                case 66:
                    if (m12459u(i14, i13, abstractC9121x)) {
                        i10 = i12 * 53;
                        iM12765b = m12417D(j10, abstractC9121x);
                        i12 = iM12765b + i10;
                    }
                    break;
                case 67:
                    if (m12459u(i14, i13, abstractC9121x)) {
                        i10 = i12 * 53;
                        iM12765b = C9123z.m12765b(m12418E(j10, abstractC9121x));
                        i12 = iM12765b + i10;
                    }
                    break;
                case 68:
                    if (m12459u(i14, i13, abstractC9121x)) {
                        i10 = i12 * 53;
                        iM12765b = C9109p0.f31827c.m12711i(j10, abstractC9121x).hashCode();
                        i12 = iM12765b + i10;
                    }
                    break;
            }
        }
        int iHashCode2 = this.f31717m.mo12661g(abstractC9121x).hashCode() + (i12 * 53);
        if (!this.f31710f) {
            return iHashCode2;
        }
        return this.f31718n.mo12718c(abstractC9121x).f31838a.hashCode() + (iHashCode2 * 53);
    }

    @Override // androidx.glance.appwidget.protobuf.InterfaceC9091g0
    /* JADX INFO: renamed from: h */
    public final void mo12449h(T t9, byte[] bArr, int i10, int i11, C9086e.a aVar) throws IOException {
        m12427G(t9, bArr, i10, i11, 0, aVar);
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
    @Override // androidx.glance.appwidget.protobuf.InterfaceC9091g0
    /* JADX INFO: renamed from: i */
    public final int mo12450i(AbstractC9078a abstractC9078a) {
        int i10;
        int i11;
        int iM12621h;
        int iM12621h2;
        int iM12621h3;
        int iM12623j;
        int iM12621h4;
        int iM12623j2;
        int iM12621h5;
        int iM12621h6;
        int iM12615b;
        int iM12621h7;
        int size;
        int iM12506i;
        int iM12621h8;
        int iM12621h9;
        int size2;
        int iM12621h10;
        int iM12622i;
        int iMo12469e;
        int iM12621h11;
        int iM12621h12;
        int iM12621h13;
        int iM12623j3;
        int iM12621h14;
        int iM12623j4;
        int iM12621h15;
        C9073V c9073v = this;
        AbstractC9078a abstractC9078a2 = abstractC9078a;
        int i12 = 1;
        Unsafe unsafe = f31704q;
        int i13 = 0;
        int i14 = 0;
        int iM12615b2 = 0;
        int i15 = 1048575;
        while (true) {
            int[] iArr = c9073v.f31705a;
            if (i13 >= iArr.length) {
                AbstractC9103m0<?, ?> abstractC9103m0 = c9073v.f31717m;
                int iMo12662h = abstractC9103m0.mo12662h(abstractC9103m0.mo12661g(abstractC9078a2)) + iM12615b2;
                if (!c9073v.f31710f) {
                    return iMo12662h;
                }
                C9095i0 c9095i0 = c9073v.f31718n.mo12718c(abstractC9078a2).f31838a;
                int size3 = c9095i0.f31778a.size();
                int iM12735b = 0;
                for (int i16 = 0; i16 < size3; i16++) {
                    Map.Entry<C9116t.b<Object>, Object> entryM12583c = c9095i0.m12583c(i16);
                    iM12735b += C9116t.m12735b(entryM12583c.getKey(), entryM12583c.getValue());
                }
                for (Map.Entry entry : c9095i0.m12584d()) {
                    iM12735b += C9116t.m12735b((C9116t.b) entry.getKey(), entry.getValue());
                }
                return iMo12662h + iM12735b;
            }
            int iM12439U = c9073v.m12439U(i13);
            int iM12420T = m12420T(iM12439U);
            int i17 = iArr[i13];
            int i18 = iArr[i13 + 2];
            int i19 = i18 & 1048575;
            if (iM12420T <= 17) {
                if (i19 != i15) {
                    i14 = i19 == 1048575 ? 0 : unsafe.getInt(abstractC9078a2, i19);
                    i15 = i19;
                }
                i10 = i12 << (i18 >>> 20);
            } else {
                i10 = 0;
            }
            long j10 = iM12439U & 1048575;
            if (iM12420T >= EnumC9118u.DOUBLE_LIST_PACKED.m12745a()) {
                EnumC9118u.SINT64_LIST_PACKED.m12745a();
            }
            switch (iM12420T) {
                case 0:
                    i11 = i12;
                    if (c9073v.m12458s(abstractC9078a2, i13, i15, i14, i10)) {
                        iM12621h = AbstractC9100l.m12621h(i17) + 8;
                        iM12615b2 += iM12621h;
                    }
                    break;
                case 1:
                    i11 = i12;
                    if (c9073v.m12458s(abstractC9078a2, i13, i15, i14, i10)) {
                        iM12621h2 = AbstractC9100l.m12621h(i17);
                        iM12621h6 = iM12621h2 + 4;
                        iM12615b2 += iM12621h6;
                    }
                    c9073v = this;
                    abstractC9078a2 = abstractC9078a;
                    break;
                case 2:
                    i11 = i12;
                    if (c9073v.m12458s(abstractC9078a2, i13, i15, i14, i10)) {
                        long j11 = unsafe.getLong(abstractC9078a2, j10);
                        iM12621h3 = AbstractC9100l.m12621h(i17);
                        iM12623j = AbstractC9100l.m12623j(j11);
                        iM12615b2 += iM12623j + iM12621h3;
                    }
                    c9073v = this;
                    break;
                case 3:
                    i11 = i12;
                    if (c9073v.m12458s(abstractC9078a2, i13, i15, i14, i10)) {
                        long j12 = unsafe.getLong(abstractC9078a2, j10);
                        iM12621h3 = AbstractC9100l.m12621h(i17);
                        iM12623j = AbstractC9100l.m12623j(j12);
                        iM12615b2 += iM12623j + iM12621h3;
                    }
                    c9073v = this;
                    break;
                case 4:
                    i11 = i12;
                    if (c9073v.m12458s(abstractC9078a2, i13, i15, i14, i10)) {
                        int i20 = unsafe.getInt(abstractC9078a2, j10);
                        iM12621h4 = AbstractC9100l.m12621h(i17);
                        iM12623j2 = AbstractC9100l.m12623j(i20);
                        iM12615b = iM12623j2 + iM12621h4;
                        iM12615b2 += iM12615b;
                    }
                    c9073v = this;
                    break;
                case 5:
                    i11 = i12;
                    if (c9073v.m12458s(abstractC9078a2, i13, i15, i14, i10)) {
                        iM12621h5 = AbstractC9100l.m12621h(i17);
                        iM12621h6 = iM12621h5 + 8;
                        iM12615b2 += iM12621h6;
                    }
                    c9073v = this;
                    abstractC9078a2 = abstractC9078a;
                    break;
                case 6:
                    i11 = i12;
                    if (c9073v.m12458s(abstractC9078a2, i13, i15, i14, i10)) {
                        iM12621h2 = AbstractC9100l.m12621h(i17);
                        iM12621h6 = iM12621h2 + 4;
                        iM12615b2 += iM12621h6;
                    }
                    c9073v = this;
                    abstractC9078a2 = abstractC9078a;
                    break;
                case 7:
                    i11 = i12;
                    if (c9073v.m12458s(abstractC9078a2, i13, i15, i14, i10)) {
                        iM12621h6 = AbstractC9100l.m12621h(i17) + 1;
                        iM12615b2 += iM12621h6;
                    }
                    c9073v = this;
                    abstractC9078a2 = abstractC9078a;
                    break;
                case 8:
                    i11 = i12;
                    if (c9073v.m12458s(abstractC9078a2, i13, i15, i14, i10)) {
                        Object object = unsafe.getObject(abstractC9078a2, j10);
                        iM12615b2 = (object instanceof AbstractC9094i ? AbstractC9100l.m12615b(i17, (AbstractC9094i) object) : AbstractC9100l.m12620g((String) object) + AbstractC9100l.m12621h(i17)) + iM12615b2;
                    }
                    c9073v = this;
                    break;
                case 9:
                    i11 = i12;
                    if (c9073v.m12458s(abstractC9078a2, i13, i15, i14, i10)) {
                        Object object2 = unsafe.getObject(abstractC9078a2, j10);
                        InterfaceC9091g0 interfaceC9091g0M12456p = c9073v.m12456p(i13);
                        Class<?> cls = C9093h0.f31749a;
                        if (object2 instanceof C9056D) {
                            iM12621h = AbstractC9100l.m12617d((C9056D) object2) + AbstractC9100l.m12621h(i17);
                        } else {
                            int iM12621h16 = AbstractC9100l.m12621h(i17);
                            int iMo12469e2 = ((AbstractC9078a) ((InterfaceC9070S) object2)).mo12469e(interfaceC9091g0M12456p);
                            iM12621h = AbstractC9100l.m12622i(iMo12469e2) + iMo12469e2 + iM12621h16;
                        }
                        iM12615b2 += iM12621h;
                    }
                    break;
                case 10:
                    i11 = i12;
                    if (c9073v.m12458s(abstractC9078a2, i13, i15, i14, i10)) {
                        iM12615b = AbstractC9100l.m12615b(i17, (AbstractC9094i) unsafe.getObject(abstractC9078a2, j10));
                        iM12615b2 += iM12615b;
                    }
                    c9073v = this;
                    break;
                case 11:
                    i11 = i12;
                    if (c9073v.m12458s(abstractC9078a2, i13, i15, i14, i10)) {
                        int i21 = unsafe.getInt(abstractC9078a2, j10);
                        iM12621h4 = AbstractC9100l.m12621h(i17);
                        iM12623j2 = AbstractC9100l.m12622i(i21);
                        iM12615b = iM12623j2 + iM12621h4;
                        iM12615b2 += iM12615b;
                    }
                    c9073v = this;
                    break;
                case 12:
                    i11 = i12;
                    if (c9073v.m12458s(abstractC9078a2, i13, i15, i14, i10)) {
                        int i22 = unsafe.getInt(abstractC9078a2, j10);
                        iM12621h4 = AbstractC9100l.m12621h(i17);
                        iM12623j2 = AbstractC9100l.m12623j(i22);
                        iM12615b = iM12623j2 + iM12621h4;
                        iM12615b2 += iM12615b;
                    }
                    c9073v = this;
                    break;
                case 13:
                    i11 = i12;
                    if (c9073v.m12458s(abstractC9078a2, i13, i15, i14, i10)) {
                        iM12621h2 = AbstractC9100l.m12621h(i17);
                        iM12621h6 = iM12621h2 + 4;
                        iM12615b2 += iM12621h6;
                    }
                    c9073v = this;
                    abstractC9078a2 = abstractC9078a;
                    break;
                case 14:
                    i11 = i12;
                    if (c9073v.m12458s(abstractC9078a2, i13, i15, i14, i10)) {
                        iM12621h5 = AbstractC9100l.m12621h(i17);
                        iM12621h6 = iM12621h5 + 8;
                        iM12615b2 += iM12621h6;
                    }
                    c9073v = this;
                    abstractC9078a2 = abstractC9078a;
                    break;
                case 15:
                    i11 = i12;
                    if (c9073v.m12458s(abstractC9078a2, i13, i15, i14, i10)) {
                        int i23 = unsafe.getInt(abstractC9078a2, j10);
                        iM12621h4 = AbstractC9100l.m12621h(i17);
                        iM12623j2 = AbstractC9100l.m12618e(i23);
                        iM12615b = iM12623j2 + iM12621h4;
                        iM12615b2 += iM12615b;
                    }
                    c9073v = this;
                    break;
                case 16:
                    i11 = i12;
                    if (c9073v.m12458s(abstractC9078a2, i13, i15, i14, i10)) {
                        long j13 = unsafe.getLong(abstractC9078a2, j10);
                        iM12621h3 = AbstractC9100l.m12621h(i17);
                        iM12623j = AbstractC9100l.m12619f(j13);
                        iM12615b2 += iM12623j + iM12621h3;
                    }
                    c9073v = this;
                    break;
                case 17:
                    i11 = i12;
                    if (c9073v.m12458s(abstractC9078a2, i13, i15, i14, i10)) {
                        iM12621h = ((AbstractC9078a) ((InterfaceC9070S) unsafe.getObject(abstractC9078a2, j10))).mo12469e(c9073v.m12456p(i13)) + (AbstractC9100l.m12621h(i17) * 2);
                        iM12615b2 += iM12621h;
                    }
                    break;
                case 18:
                    i11 = i12;
                    iM12621h = C9093h0.m12500c(i17, (List) unsafe.getObject(abstractC9078a2, j10));
                    iM12615b2 += iM12621h;
                    break;
                case 19:
                    i11 = i12;
                    iM12621h = C9093h0.m12499b(i17, (List) unsafe.getObject(abstractC9078a2, j10));
                    iM12615b2 += iM12621h;
                    break;
                case 20:
                    i11 = i12;
                    List list = (List) unsafe.getObject(abstractC9078a2, j10);
                    Class<?> cls2 = C9093h0.f31749a;
                    if (list.size() == 0) {
                        iM12621h7 = 0;
                    } else {
                        iM12621h7 = (AbstractC9100l.m12621h(i17) * list.size()) + C9093h0.m12502e(list);
                    }
                    iM12615b2 += iM12621h7;
                    break;
                case 21:
                    i11 = i12;
                    List list2 = (List) unsafe.getObject(abstractC9078a2, j10);
                    Class<?> cls3 = C9093h0.f31749a;
                    size = list2.size();
                    if (size == 0) {
                        iM12621h7 = 0;
                    } else {
                        iM12506i = C9093h0.m12506i(list2);
                        iM12621h8 = AbstractC9100l.m12621h(i17);
                        iM12621h7 = (iM12621h8 * size) + iM12506i;
                    }
                    iM12615b2 += iM12621h7;
                    break;
                case 22:
                    i11 = i12;
                    List list3 = (List) unsafe.getObject(abstractC9078a2, j10);
                    Class<?> cls4 = C9093h0.f31749a;
                    size = list3.size();
                    if (size == 0) {
                        iM12621h7 = 0;
                    } else {
                        iM12506i = C9093h0.m12501d(list3);
                        iM12621h8 = AbstractC9100l.m12621h(i17);
                        iM12621h7 = (iM12621h8 * size) + iM12506i;
                    }
                    iM12615b2 += iM12621h7;
                    break;
                case 23:
                    i11 = i12;
                    iM12621h = C9093h0.m12500c(i17, (List) unsafe.getObject(abstractC9078a2, j10));
                    iM12615b2 += iM12621h;
                    break;
                case 24:
                    i11 = i12;
                    iM12621h = C9093h0.m12499b(i17, (List) unsafe.getObject(abstractC9078a2, j10));
                    iM12615b2 += iM12621h;
                    break;
                case 25:
                    i11 = i12;
                    List list4 = (List) unsafe.getObject(abstractC9078a2, j10);
                    Class<?> cls5 = C9093h0.f31749a;
                    int size4 = list4.size();
                    iM12615b2 += size4 == 0 ? 0 : (AbstractC9100l.m12621h(i17) + 1) * size4;
                    break;
                case 26:
                    i11 = i12;
                    List list5 = (List) unsafe.getObject(abstractC9078a2, j10);
                    Class<?> cls6 = C9093h0.f31749a;
                    int size5 = list5.size();
                    if (size5 == 0) {
                        iM12621h7 = 0;
                    } else {
                        iM12621h7 = AbstractC9100l.m12621h(i17) * size5;
                        if (list5 instanceof InterfaceC9057E) {
                            InterfaceC9057E interfaceC9057E = (InterfaceC9057E) list5;
                            for (int i24 = 0; i24 < size5; i24++) {
                                Object objM12386w = interfaceC9057E.m12386w();
                                iM12621h7 = (objM12386w instanceof AbstractC9094i ? AbstractC9100l.m12616c((AbstractC9094i) objM12386w) : AbstractC9100l.m12620g((String) objM12386w)) + iM12621h7;
                            }
                        } else {
                            for (int i25 = 0; i25 < size5; i25++) {
                                Object obj = list5.get(i25);
                                iM12621h7 = (obj instanceof AbstractC9094i ? AbstractC9100l.m12616c((AbstractC9094i) obj) : AbstractC9100l.m12620g((String) obj)) + iM12621h7;
                            }
                        }
                    }
                    iM12615b2 += iM12621h7;
                    break;
                case 27:
                    i11 = i12;
                    List list6 = (List) unsafe.getObject(abstractC9078a2, j10);
                    InterfaceC9091g0 interfaceC9091g0M12456p2 = c9073v.m12456p(i13);
                    Class<?> cls7 = C9093h0.f31749a;
                    int size6 = list6.size();
                    if (size6 == 0) {
                        iM12621h9 = 0;
                    } else {
                        iM12621h9 = AbstractC9100l.m12621h(i17) * size6;
                        for (int i26 = 0; i26 < size6; i26++) {
                            Object obj2 = list6.get(i26);
                            if (obj2 instanceof C9056D) {
                                iM12621h9 = AbstractC9100l.m12617d((C9056D) obj2) + iM12621h9;
                            } else {
                                int iMo12469e3 = ((AbstractC9078a) ((InterfaceC9070S) obj2)).mo12469e(interfaceC9091g0M12456p2);
                                iM12621h9 = AbstractC9100l.m12622i(iMo12469e3) + iMo12469e3 + iM12621h9;
                            }
                        }
                    }
                    iM12615b2 += iM12621h9;
                    break;
                case 28:
                    i11 = i12;
                    List list7 = (List) unsafe.getObject(abstractC9078a2, j10);
                    Class<?> cls8 = C9093h0.f31749a;
                    int size7 = list7.size();
                    if (size7 == 0) {
                        iM12621h7 = 0;
                    } else {
                        iM12621h7 = AbstractC9100l.m12621h(i17) * size7;
                        for (int i27 = 0; i27 < list7.size(); i27++) {
                            iM12621h7 += AbstractC9100l.m12616c((AbstractC9094i) list7.get(i27));
                        }
                    }
                    iM12615b2 += iM12621h7;
                    break;
                case 29:
                    i11 = i12;
                    List list8 = (List) unsafe.getObject(abstractC9078a2, j10);
                    Class<?> cls9 = C9093h0.f31749a;
                    size = list8.size();
                    if (size == 0) {
                        iM12621h7 = 0;
                    } else {
                        iM12506i = C9093h0.m12505h(list8);
                        iM12621h8 = AbstractC9100l.m12621h(i17);
                        iM12621h7 = (iM12621h8 * size) + iM12506i;
                    }
                    iM12615b2 += iM12621h7;
                    break;
                case 30:
                    i11 = i12;
                    List list9 = (List) unsafe.getObject(abstractC9078a2, j10);
                    Class<?> cls10 = C9093h0.f31749a;
                    size = list9.size();
                    if (size == 0) {
                        iM12621h7 = 0;
                    } else {
                        iM12506i = C9093h0.m12498a(list9);
                        iM12621h8 = AbstractC9100l.m12621h(i17);
                        iM12621h7 = (iM12621h8 * size) + iM12506i;
                    }
                    iM12615b2 += iM12621h7;
                    break;
                case 31:
                    i11 = i12;
                    iM12621h = C9093h0.m12499b(i17, (List) unsafe.getObject(abstractC9078a2, j10));
                    iM12615b2 += iM12621h;
                    break;
                case 32:
                    i11 = i12;
                    iM12621h = C9093h0.m12500c(i17, (List) unsafe.getObject(abstractC9078a2, j10));
                    iM12615b2 += iM12621h;
                    break;
                case 33:
                    i11 = i12;
                    List list10 = (List) unsafe.getObject(abstractC9078a2, j10);
                    Class<?> cls11 = C9093h0.f31749a;
                    size = list10.size();
                    if (size == 0) {
                        iM12621h7 = 0;
                    } else {
                        iM12506i = C9093h0.m12503f(list10);
                        iM12621h8 = AbstractC9100l.m12621h(i17);
                        iM12621h7 = (iM12621h8 * size) + iM12506i;
                    }
                    iM12615b2 += iM12621h7;
                    break;
                case 34:
                    i11 = i12;
                    List list11 = (List) unsafe.getObject(abstractC9078a2, j10);
                    Class<?> cls12 = C9093h0.f31749a;
                    size = list11.size();
                    if (size == 0) {
                        iM12621h7 = 0;
                    } else {
                        iM12506i = C9093h0.m12504g(list11);
                        iM12621h8 = AbstractC9100l.m12621h(i17);
                        iM12621h7 = (iM12621h8 * size) + iM12506i;
                    }
                    iM12615b2 += iM12621h7;
                    break;
                case 35:
                    i11 = i12;
                    List list12 = (List) unsafe.getObject(abstractC9078a2, j10);
                    Class<?> cls13 = C9093h0.f31749a;
                    size2 = list12.size() * 8;
                    if (size2 > 0) {
                        iM12621h10 = AbstractC9100l.m12621h(i17);
                        iM12622i = AbstractC9100l.m12622i(size2);
                        iM12615b2 += iM12622i + iM12621h10 + size2;
                    }
                    break;
                case 36:
                    i11 = i12;
                    List list13 = (List) unsafe.getObject(abstractC9078a2, j10);
                    Class<?> cls14 = C9093h0.f31749a;
                    size2 = list13.size() * 4;
                    if (size2 > 0) {
                        iM12621h10 = AbstractC9100l.m12621h(i17);
                        iM12622i = AbstractC9100l.m12622i(size2);
                        iM12615b2 += iM12622i + iM12621h10 + size2;
                    }
                    break;
                case 37:
                    i11 = i12;
                    size2 = C9093h0.m12502e((List) unsafe.getObject(abstractC9078a2, j10));
                    if (size2 > 0) {
                        iM12621h10 = AbstractC9100l.m12621h(i17);
                        iM12622i = AbstractC9100l.m12622i(size2);
                        iM12615b2 += iM12622i + iM12621h10 + size2;
                    }
                    break;
                case 38:
                    i11 = i12;
                    size2 = C9093h0.m12506i((List) unsafe.getObject(abstractC9078a2, j10));
                    if (size2 > 0) {
                        iM12621h10 = AbstractC9100l.m12621h(i17);
                        iM12622i = AbstractC9100l.m12622i(size2);
                        iM12615b2 += iM12622i + iM12621h10 + size2;
                    }
                    break;
                case 39:
                    i11 = i12;
                    size2 = C9093h0.m12501d((List) unsafe.getObject(abstractC9078a2, j10));
                    if (size2 > 0) {
                        iM12621h10 = AbstractC9100l.m12621h(i17);
                        iM12622i = AbstractC9100l.m12622i(size2);
                        iM12615b2 += iM12622i + iM12621h10 + size2;
                    }
                    break;
                case 40:
                    i11 = i12;
                    List list14 = (List) unsafe.getObject(abstractC9078a2, j10);
                    Class<?> cls15 = C9093h0.f31749a;
                    size2 = list14.size() * 8;
                    if (size2 > 0) {
                        iM12621h10 = AbstractC9100l.m12621h(i17);
                        iM12622i = AbstractC9100l.m12622i(size2);
                        iM12615b2 += iM12622i + iM12621h10 + size2;
                    }
                    break;
                case 41:
                    i11 = i12;
                    List list15 = (List) unsafe.getObject(abstractC9078a2, j10);
                    Class<?> cls16 = C9093h0.f31749a;
                    size2 = list15.size() * 4;
                    if (size2 > 0) {
                        iM12621h10 = AbstractC9100l.m12621h(i17);
                        iM12622i = AbstractC9100l.m12622i(size2);
                        iM12615b2 += iM12622i + iM12621h10 + size2;
                    }
                    break;
                case 42:
                    i11 = i12;
                    List list16 = (List) unsafe.getObject(abstractC9078a2, j10);
                    Class<?> cls17 = C9093h0.f31749a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        iM12621h10 = AbstractC9100l.m12621h(i17);
                        iM12622i = AbstractC9100l.m12622i(size2);
                        iM12615b2 += iM12622i + iM12621h10 + size2;
                    }
                    break;
                case 43:
                    i11 = i12;
                    size2 = C9093h0.m12505h((List) unsafe.getObject(abstractC9078a2, j10));
                    if (size2 > 0) {
                        iM12621h10 = AbstractC9100l.m12621h(i17);
                        iM12622i = AbstractC9100l.m12622i(size2);
                        iM12615b2 += iM12622i + iM12621h10 + size2;
                    }
                    break;
                case 44:
                    i11 = i12;
                    size2 = C9093h0.m12498a((List) unsafe.getObject(abstractC9078a2, j10));
                    if (size2 > 0) {
                        iM12621h10 = AbstractC9100l.m12621h(i17);
                        iM12622i = AbstractC9100l.m12622i(size2);
                        iM12615b2 += iM12622i + iM12621h10 + size2;
                    }
                    break;
                case 45:
                    i11 = i12;
                    List list17 = (List) unsafe.getObject(abstractC9078a2, j10);
                    Class<?> cls18 = C9093h0.f31749a;
                    size2 = list17.size() * 4;
                    if (size2 > 0) {
                        iM12621h10 = AbstractC9100l.m12621h(i17);
                        iM12622i = AbstractC9100l.m12622i(size2);
                        iM12615b2 += iM12622i + iM12621h10 + size2;
                    }
                    break;
                case 46:
                    i11 = i12;
                    List list18 = (List) unsafe.getObject(abstractC9078a2, j10);
                    Class<?> cls19 = C9093h0.f31749a;
                    size2 = list18.size() * 8;
                    if (size2 > 0) {
                        iM12621h10 = AbstractC9100l.m12621h(i17);
                        iM12622i = AbstractC9100l.m12622i(size2);
                        iM12615b2 += iM12622i + iM12621h10 + size2;
                    }
                    break;
                case 47:
                    i11 = i12;
                    size2 = C9093h0.m12503f((List) unsafe.getObject(abstractC9078a2, j10));
                    if (size2 > 0) {
                        iM12621h10 = AbstractC9100l.m12621h(i17);
                        iM12622i = AbstractC9100l.m12622i(size2);
                        iM12615b2 += iM12622i + iM12621h10 + size2;
                    }
                    break;
                case 48:
                    i11 = i12;
                    size2 = C9093h0.m12504g((List) unsafe.getObject(abstractC9078a2, j10));
                    if (size2 > 0) {
                        iM12621h10 = AbstractC9100l.m12621h(i17);
                        iM12622i = AbstractC9100l.m12622i(size2);
                        iM12615b2 += iM12622i + iM12621h10 + size2;
                    }
                    break;
                case 49:
                    List list19 = (List) unsafe.getObject(abstractC9078a2, j10);
                    InterfaceC9091g0 interfaceC9091g0M12456p3 = c9073v.m12456p(i13);
                    Class<?> cls20 = C9093h0.f31749a;
                    int size8 = list19.size();
                    if (size8 == 0) {
                        iMo12469e = 0;
                    } else {
                        int i28 = 0;
                        iMo12469e = 0;
                        while (i28 < size8) {
                            iMo12469e += ((AbstractC9078a) ((InterfaceC9070S) list19.get(i28))).mo12469e(interfaceC9091g0M12456p3) + (AbstractC9100l.m12621h(i17) * 2);
                            i28++;
                            i12 = i12;
                        }
                    }
                    i11 = i12;
                    iM12615b2 += iMo12469e;
                    break;
                case 50:
                    c9073v.f31719o.mo12404f(unsafe.getObject(abstractC9078a2, j10), i17, c9073v.m12455o(i13));
                    i11 = i12;
                    break;
                case 51:
                    if (c9073v.m12459u(i17, i13, abstractC9078a2)) {
                        iM12621h11 = AbstractC9100l.m12621h(i17);
                        iM12621h15 = iM12621h11 + 8;
                        iM12615b2 += iM12621h15;
                    }
                    i11 = i12;
                    break;
                case 52:
                    if (c9073v.m12459u(i17, i13, abstractC9078a2)) {
                        iM12621h12 = AbstractC9100l.m12621h(i17);
                        iM12621h15 = iM12621h12 + 4;
                        iM12615b2 += iM12621h15;
                    }
                    i11 = i12;
                    break;
                case 53:
                    if (c9073v.m12459u(i17, i13, abstractC9078a2)) {
                        long jM12418E = m12418E(j10, abstractC9078a2);
                        iM12621h13 = AbstractC9100l.m12621h(i17);
                        iM12623j3 = AbstractC9100l.m12623j(jM12418E);
                        iM12615b2 += iM12623j3 + iM12621h13;
                    }
                    i11 = i12;
                    break;
                case 54:
                    if (c9073v.m12459u(i17, i13, abstractC9078a2)) {
                        long jM12418E2 = m12418E(j10, abstractC9078a2);
                        iM12621h13 = AbstractC9100l.m12621h(i17);
                        iM12623j3 = AbstractC9100l.m12623j(jM12418E2);
                        iM12615b2 += iM12623j3 + iM12621h13;
                    }
                    i11 = i12;
                    break;
                case 55:
                    if (c9073v.m12459u(i17, i13, abstractC9078a2)) {
                        int iM12417D = m12417D(j10, abstractC9078a2);
                        iM12621h14 = AbstractC9100l.m12621h(i17);
                        iM12623j4 = AbstractC9100l.m12623j(iM12417D);
                        iM12621h15 = iM12623j4 + iM12621h14;
                        iM12615b2 += iM12621h15;
                    }
                    i11 = i12;
                    break;
                case 56:
                    if (c9073v.m12459u(i17, i13, abstractC9078a2)) {
                        iM12621h11 = AbstractC9100l.m12621h(i17);
                        iM12621h15 = iM12621h11 + 8;
                        iM12615b2 += iM12621h15;
                    }
                    i11 = i12;
                    break;
                case 57:
                    if (c9073v.m12459u(i17, i13, abstractC9078a2)) {
                        iM12621h12 = AbstractC9100l.m12621h(i17);
                        iM12621h15 = iM12621h12 + 4;
                        iM12615b2 += iM12621h15;
                    }
                    i11 = i12;
                    break;
                case 58:
                    if (c9073v.m12459u(i17, i13, abstractC9078a2)) {
                        iM12621h15 = AbstractC9100l.m12621h(i17) + i12;
                        iM12615b2 += iM12621h15;
                    }
                    i11 = i12;
                    break;
                case 59:
                    if (c9073v.m12459u(i17, i13, abstractC9078a2)) {
                        Object object3 = unsafe.getObject(abstractC9078a2, j10);
                        iM12615b2 = (object3 instanceof AbstractC9094i ? AbstractC9100l.m12615b(i17, (AbstractC9094i) object3) : AbstractC9100l.m12620g((String) object3) + AbstractC9100l.m12621h(i17)) + iM12615b2;
                    }
                    i11 = i12;
                    break;
                case 60:
                    if (c9073v.m12459u(i17, i13, abstractC9078a2)) {
                        Object object4 = unsafe.getObject(abstractC9078a2, j10);
                        InterfaceC9091g0 interfaceC9091g0M12456p4 = c9073v.m12456p(i13);
                        Class<?> cls21 = C9093h0.f31749a;
                        if (object4 instanceof C9056D) {
                            iM12621h14 = AbstractC9100l.m12621h(i17);
                            iM12623j4 = AbstractC9100l.m12617d((C9056D) object4);
                            iM12621h15 = iM12623j4 + iM12621h14;
                        } else {
                            int iM12621h17 = AbstractC9100l.m12621h(i17);
                            int iMo12469e4 = ((AbstractC9078a) ((InterfaceC9070S) object4)).mo12469e(interfaceC9091g0M12456p4);
                            iM12621h15 = AbstractC9100l.m12622i(iMo12469e4) + iMo12469e4 + iM12621h17;
                        }
                        iM12615b2 += iM12621h15;
                    }
                    i11 = i12;
                    break;
                case 61:
                    if (c9073v.m12459u(i17, i13, abstractC9078a2)) {
                        iM12621h15 = AbstractC9100l.m12615b(i17, (AbstractC9094i) unsafe.getObject(abstractC9078a2, j10));
                        iM12615b2 += iM12621h15;
                    }
                    i11 = i12;
                    break;
                case 62:
                    if (c9073v.m12459u(i17, i13, abstractC9078a2)) {
                        int iM12417D2 = m12417D(j10, abstractC9078a2);
                        iM12621h14 = AbstractC9100l.m12621h(i17);
                        iM12623j4 = AbstractC9100l.m12622i(iM12417D2);
                        iM12621h15 = iM12623j4 + iM12621h14;
                        iM12615b2 += iM12621h15;
                    }
                    i11 = i12;
                    break;
                case 63:
                    if (c9073v.m12459u(i17, i13, abstractC9078a2)) {
                        int iM12417D3 = m12417D(j10, abstractC9078a2);
                        iM12621h14 = AbstractC9100l.m12621h(i17);
                        iM12623j4 = AbstractC9100l.m12623j(iM12417D3);
                        iM12621h15 = iM12623j4 + iM12621h14;
                        iM12615b2 += iM12621h15;
                    }
                    i11 = i12;
                    break;
                case 64:
                    if (c9073v.m12459u(i17, i13, abstractC9078a2)) {
                        iM12621h12 = AbstractC9100l.m12621h(i17);
                        iM12621h15 = iM12621h12 + 4;
                        iM12615b2 += iM12621h15;
                    }
                    i11 = i12;
                    break;
                case 65:
                    if (c9073v.m12459u(i17, i13, abstractC9078a2)) {
                        iM12621h11 = AbstractC9100l.m12621h(i17);
                        iM12621h15 = iM12621h11 + 8;
                        iM12615b2 += iM12621h15;
                    }
                    i11 = i12;
                    break;
                case 66:
                    if (c9073v.m12459u(i17, i13, abstractC9078a2)) {
                        int iM12417D4 = m12417D(j10, abstractC9078a2);
                        iM12621h14 = AbstractC9100l.m12621h(i17);
                        iM12623j4 = AbstractC9100l.m12618e(iM12417D4);
                        iM12621h15 = iM12623j4 + iM12621h14;
                        iM12615b2 += iM12621h15;
                    }
                    i11 = i12;
                    break;
                case 67:
                    if (c9073v.m12459u(i17, i13, abstractC9078a2)) {
                        long jM12418E3 = m12418E(j10, abstractC9078a2);
                        iM12621h13 = AbstractC9100l.m12621h(i17);
                        iM12623j3 = AbstractC9100l.m12619f(jM12418E3);
                        iM12615b2 += iM12623j3 + iM12621h13;
                    }
                    i11 = i12;
                    break;
                case 68:
                    if (c9073v.m12459u(i17, i13, abstractC9078a2)) {
                        iM12621h15 = ((AbstractC9078a) ((InterfaceC9070S) unsafe.getObject(abstractC9078a2, j10))).mo12469e(c9073v.m12456p(i13)) + (AbstractC9100l.m12621h(i17) * 2);
                        iM12615b2 += iM12621h15;
                    }
                    i11 = i12;
                    break;
                default:
                    i11 = i12;
                    break;
            }
            i13 += 3;
            i12 = i11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003d  */
    @Override // androidx.glance.appwidget.protobuf.InterfaceC9091g0
    /* JADX INFO: renamed from: j */
    public final boolean mo12451j(AbstractC9121x abstractC9121x, AbstractC9121x abstractC9121x2) {
        int[] iArr = this.f31705a;
        int length = iArr.length;
        int i10 = 0;
        while (true) {
            boolean zM12509l = true;
            if (i10 < length) {
                int iM12439U = m12439U(i10);
                long j10 = iM12439U & 1048575;
                switch (m12420T(iM12439U)) {
                    case 0:
                        if (!m12452k(abstractC9121x, abstractC9121x2, i10)) {
                            zM12509l = false;
                        } else {
                            C9109p0.e eVar = C9109p0.f31827c;
                            if (Double.doubleToLongBits(eVar.mo12699e(j10, abstractC9121x)) != Double.doubleToLongBits(eVar.mo12699e(j10, abstractC9121x2))) {
                                zM12509l = false;
                            }
                        }
                        break;
                    case 1:
                        if (!m12452k(abstractC9121x, abstractC9121x2, i10)) {
                            zM12509l = false;
                        } else {
                            C9109p0.e eVar2 = C9109p0.f31827c;
                            if (Float.floatToIntBits(eVar2.mo12700f(j10, abstractC9121x)) != Float.floatToIntBits(eVar2.mo12700f(j10, abstractC9121x2))) {
                                zM12509l = false;
                            }
                        }
                        break;
                    case 2:
                        if (!m12452k(abstractC9121x, abstractC9121x2, i10)) {
                            zM12509l = false;
                        } else {
                            C9109p0.e eVar3 = C9109p0.f31827c;
                            if (eVar3.m12710h(j10, abstractC9121x) != eVar3.m12710h(j10, abstractC9121x2)) {
                                zM12509l = false;
                            }
                        }
                        break;
                    case 3:
                        if (!m12452k(abstractC9121x, abstractC9121x2, i10)) {
                            zM12509l = false;
                        } else {
                            C9109p0.e eVar4 = C9109p0.f31827c;
                            if (eVar4.m12710h(j10, abstractC9121x) != eVar4.m12710h(j10, abstractC9121x2)) {
                                zM12509l = false;
                            }
                        }
                        break;
                    case 4:
                        if (!m12452k(abstractC9121x, abstractC9121x2, i10)) {
                            zM12509l = false;
                        } else {
                            C9109p0.e eVar5 = C9109p0.f31827c;
                            if (eVar5.m12709g(j10, abstractC9121x) != eVar5.m12709g(j10, abstractC9121x2)) {
                                zM12509l = false;
                            }
                        }
                        break;
                    case 5:
                        if (!m12452k(abstractC9121x, abstractC9121x2, i10)) {
                            zM12509l = false;
                        } else {
                            C9109p0.e eVar6 = C9109p0.f31827c;
                            if (eVar6.m12710h(j10, abstractC9121x) != eVar6.m12710h(j10, abstractC9121x2)) {
                                zM12509l = false;
                            }
                        }
                        break;
                    case 6:
                        if (!m12452k(abstractC9121x, abstractC9121x2, i10)) {
                            zM12509l = false;
                        } else {
                            C9109p0.e eVar7 = C9109p0.f31827c;
                            if (eVar7.m12709g(j10, abstractC9121x) != eVar7.m12709g(j10, abstractC9121x2)) {
                                zM12509l = false;
                            }
                        }
                        break;
                    case 7:
                        if (!m12452k(abstractC9121x, abstractC9121x2, i10)) {
                            zM12509l = false;
                        } else {
                            C9109p0.e eVar8 = C9109p0.f31827c;
                            if (eVar8.mo12697c(j10, abstractC9121x) != eVar8.mo12697c(j10, abstractC9121x2)) {
                                zM12509l = false;
                            }
                        }
                        break;
                    case 8:
                        if (!m12452k(abstractC9121x, abstractC9121x2, i10)) {
                            zM12509l = false;
                        } else {
                            C9109p0.e eVar9 = C9109p0.f31827c;
                            if (!C9093h0.m12509l(eVar9.m12711i(j10, abstractC9121x), eVar9.m12711i(j10, abstractC9121x2))) {
                                zM12509l = false;
                            }
                        }
                        break;
                    case 9:
                        if (!m12452k(abstractC9121x, abstractC9121x2, i10)) {
                            zM12509l = false;
                        } else {
                            C9109p0.e eVar10 = C9109p0.f31827c;
                            if (!C9093h0.m12509l(eVar10.m12711i(j10, abstractC9121x), eVar10.m12711i(j10, abstractC9121x2))) {
                                zM12509l = false;
                            }
                        }
                        break;
                    case 10:
                        if (!m12452k(abstractC9121x, abstractC9121x2, i10)) {
                            zM12509l = false;
                        } else {
                            C9109p0.e eVar11 = C9109p0.f31827c;
                            if (!C9093h0.m12509l(eVar11.m12711i(j10, abstractC9121x), eVar11.m12711i(j10, abstractC9121x2))) {
                                zM12509l = false;
                            }
                        }
                        break;
                    case 11:
                        if (!m12452k(abstractC9121x, abstractC9121x2, i10)) {
                            zM12509l = false;
                        } else {
                            C9109p0.e eVar12 = C9109p0.f31827c;
                            if (eVar12.m12709g(j10, abstractC9121x) != eVar12.m12709g(j10, abstractC9121x2)) {
                                zM12509l = false;
                            }
                        }
                        break;
                    case 12:
                        if (!m12452k(abstractC9121x, abstractC9121x2, i10)) {
                            zM12509l = false;
                        } else {
                            C9109p0.e eVar13 = C9109p0.f31827c;
                            if (eVar13.m12709g(j10, abstractC9121x) != eVar13.m12709g(j10, abstractC9121x2)) {
                                zM12509l = false;
                            }
                        }
                        break;
                    case 13:
                        if (!m12452k(abstractC9121x, abstractC9121x2, i10)) {
                            zM12509l = false;
                        } else {
                            C9109p0.e eVar14 = C9109p0.f31827c;
                            if (eVar14.m12709g(j10, abstractC9121x) != eVar14.m12709g(j10, abstractC9121x2)) {
                                zM12509l = false;
                            }
                        }
                        break;
                    case 14:
                        if (!m12452k(abstractC9121x, abstractC9121x2, i10)) {
                            zM12509l = false;
                        } else {
                            C9109p0.e eVar15 = C9109p0.f31827c;
                            if (eVar15.m12710h(j10, abstractC9121x) != eVar15.m12710h(j10, abstractC9121x2)) {
                                zM12509l = false;
                            }
                        }
                        break;
                    case 15:
                        if (!m12452k(abstractC9121x, abstractC9121x2, i10)) {
                            zM12509l = false;
                        } else {
                            C9109p0.e eVar16 = C9109p0.f31827c;
                            if (eVar16.m12709g(j10, abstractC9121x) != eVar16.m12709g(j10, abstractC9121x2)) {
                                zM12509l = false;
                            }
                        }
                        break;
                    case 16:
                        if (!m12452k(abstractC9121x, abstractC9121x2, i10)) {
                            zM12509l = false;
                        } else {
                            C9109p0.e eVar17 = C9109p0.f31827c;
                            if (eVar17.m12710h(j10, abstractC9121x) != eVar17.m12710h(j10, abstractC9121x2)) {
                                zM12509l = false;
                            }
                        }
                        break;
                    case 17:
                        if (!m12452k(abstractC9121x, abstractC9121x2, i10)) {
                            zM12509l = false;
                        } else {
                            C9109p0.e eVar18 = C9109p0.f31827c;
                            if (!C9093h0.m12509l(eVar18.m12711i(j10, abstractC9121x), eVar18.m12711i(j10, abstractC9121x2))) {
                                zM12509l = false;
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
                        C9109p0.e eVar19 = C9109p0.f31827c;
                        zM12509l = C9093h0.m12509l(eVar19.m12711i(j10, abstractC9121x), eVar19.m12711i(j10, abstractC9121x2));
                        break;
                    case 50:
                        C9109p0.e eVar20 = C9109p0.f31827c;
                        zM12509l = C9093h0.m12509l(eVar20.m12711i(j10, abstractC9121x), eVar20.m12711i(j10, abstractC9121x2));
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
                        C9109p0.e eVar21 = C9109p0.f31827c;
                        if (eVar21.m12709g(j11, abstractC9121x) != eVar21.m12709g(j11, abstractC9121x2) || !C9093h0.m12509l(eVar21.m12711i(j10, abstractC9121x), eVar21.m12711i(j10, abstractC9121x2))) {
                            zM12509l = false;
                        }
                        break;
                }
                if (zM12509l) {
                    i10 += 3;
                }
            } else {
                AbstractC9103m0<?, ?> abstractC9103m0 = this.f31717m;
                if (abstractC9103m0.mo12661g(abstractC9121x).equals(abstractC9103m0.mo12661g(abstractC9121x2))) {
                    if (!this.f31710f) {
                        return true;
                    }
                    AbstractC9110q<?> abstractC9110q = this.f31718n;
                    return abstractC9110q.mo12718c(abstractC9121x).equals(abstractC9110q.mo12718c(abstractC9121x2));
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m12452k(AbstractC9121x abstractC9121x, AbstractC9121x abstractC9121x2, int i10) {
        return m12457r(i10, abstractC9121x) == m12457r(i10, abstractC9121x2);
    }

    /* JADX INFO: renamed from: m */
    public final void m12453m(Object obj, int i10, Object obj2, AbstractC9103m0 abstractC9103m0, Object obj3) {
        C9123z.c cVarM12454n;
        int i11 = this.f31705a[i10];
        Object objM12711i = C9109p0.f31827c.m12711i(m12439U(i10) & 1048575, obj);
        if (objM12711i == null || (cVarM12454n = m12454n(i10)) == null) {
            return;
        }
        InterfaceC9065M interfaceC9065M = this.f31719o;
        C9064L c9064lMo12401c = interfaceC9065M.mo12401c(objM12711i);
        interfaceC9065M.mo12400b(m12455o(i10));
        for (Map.Entry entry : c9064lMo12401c.entrySet()) {
            ((Integer) entry.getValue()).getClass();
            if (!cVarM12454n.m12766a()) {
                if (obj2 == null) {
                    abstractC9103m0.mo12660f(obj3);
                }
                entry.getKey();
                entry.getValue();
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final C9123z.c m12454n(int i10) {
        return (C9123z.c) this.f31706b[C2462J.m3877b(i10, 3, 2, 1)];
    }

    /* JADX INFO: renamed from: o */
    public final Object m12455o(int i10) {
        return this.f31706b[(i10 / 3) * 2];
    }

    /* JADX INFO: renamed from: p */
    public final InterfaceC9091g0 m12456p(int i10) {
        int i11 = (i10 / 3) * 2;
        Object[] objArr = this.f31706b;
        InterfaceC9091g0 interfaceC9091g0 = (InterfaceC9091g0) objArr[i11];
        if (interfaceC9091g0 != null) {
            return interfaceC9091g0;
        }
        InterfaceC9091g0<T> interfaceC9091g0M12476a = C9085d0.f31729c.m12476a((Class) objArr[i11 + 1]);
        objArr[i11] = interfaceC9091g0M12476a;
        return interfaceC9091g0M12476a;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m12457r(int i10, Object obj) {
        int i11 = this.f31705a[i10 + 2];
        long j10 = i11 & 1048575;
        if (j10 == 1048575) {
            int iM12439U = m12439U(i10);
            long j11 = iM12439U & 1048575;
            switch (m12420T(iM12439U)) {
                case 0:
                    if (Double.doubleToRawLongBits(C9109p0.f31827c.mo12699e(j11, obj)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(C9109p0.f31827c.mo12700f(j11, obj)) == 0) {
                        return false;
                    }
                    break;
                case 2:
                    if (C9109p0.f31827c.m12710h(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (C9109p0.f31827c.m12710h(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (C9109p0.f31827c.m12709g(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (C9109p0.f31827c.m12710h(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 6:
                    if (C9109p0.f31827c.m12709g(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 7:
                    return C9109p0.f31827c.mo12697c(j11, obj);
                case 8:
                    Object objM12711i = C9109p0.f31827c.m12711i(j11, obj);
                    if (objM12711i instanceof String) {
                        return !((String) objM12711i).isEmpty();
                    }
                    if (objM12711i instanceof AbstractC9094i) {
                        return !AbstractC9094i.f31752b.equals(objM12711i);
                    }
                    throw new IllegalArgumentException();
                case 9:
                    if (C9109p0.f31827c.m12711i(j11, obj) == null) {
                        return false;
                    }
                    break;
                case 10:
                    return !AbstractC9094i.f31752b.equals(C9109p0.f31827c.m12711i(j11, obj));
                case 11:
                    if (C9109p0.f31827c.m12709g(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (C9109p0.f31827c.m12709g(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (C9109p0.f31827c.m12709g(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (C9109p0.f31827c.m12710h(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (C9109p0.f31827c.m12709g(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (C9109p0.f31827c.m12710h(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (C9109p0.f31827c.m12711i(j11, obj) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i11 >>> 20)) & C9109p0.f31827c.m12709g(j10, obj)) == 0) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m12458s(T t9, int i10, int i11, int i12, int i13) {
        if (i11 == 1048575) {
            return m12457r(i10, t9);
        }
        return (i12 & i13) != 0;
    }

    /* JADX INFO: renamed from: u */
    public final boolean m12459u(int i10, int i11, Object obj) {
        return C9109p0.f31827c.m12709g((long) (this.f31705a[i11 + 2] & 1048575), obj) == i10;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 23261. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: v */
    public final void m12460v(androidx.glance.appwidget.protobuf.AbstractC9103m0 r21, androidx.glance.appwidget.protobuf.AbstractC9110q r22, java.lang.Object r23, androidx.glance.appwidget.protobuf.C9098k r24, androidx.glance.appwidget.protobuf.C9108p r25) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 2326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.glance.appwidget.protobuf.C9073V.m12460v(androidx.glance.appwidget.protobuf.m0, androidx.glance.appwidget.protobuf.q, java.lang.Object, androidx.glance.appwidget.protobuf.k, androidx.glance.appwidget.protobuf.p):void");
    }

    /* JADX INFO: renamed from: w */
    public final void m12461w(Object obj, int i10, Object obj2, C9098k c9098k) throws IOException {
        long jM12439U = m12439U(i10) & 1048575;
        Object objM12711i = C9109p0.f31827c.m12711i(jM12439U, obj);
        InterfaceC9065M interfaceC9065M = this.f31719o;
        if (objM12711i == null) {
            objM12711i = interfaceC9065M.mo12406h();
            C9109p0.m12695p(jM12439U, obj, objM12711i);
        } else if (interfaceC9065M.mo12405g(objM12711i)) {
            C9064L c9064lMo12406h = interfaceC9065M.mo12406h();
            interfaceC9065M.mo12399a(c9064lMo12406h, objM12711i);
            C9109p0.m12695p(jM12439U, obj, c9064lMo12406h);
            objM12711i = c9064lMo12406h;
        }
        interfaceC9065M.mo12401c(objM12711i);
        interfaceC9065M.mo12400b(obj2);
        c9098k.m12613v(2);
        AbstractC9096j abstractC9096j = c9098k.f31796a;
        abstractC9096j.mo12542g(abstractC9096j.mo12559x());
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: x */
    public final void m12462x(Object obj, int i10, Object obj2) {
        if (m12457r(i10, obj2)) {
            long jM12439U = m12439U(i10) & 1048575;
            Unsafe unsafe = f31704q;
            Object object = unsafe.getObject(obj2, jM12439U);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f31705a[i10] + " is present but null: " + obj2);
            }
            InterfaceC9091g0 interfaceC9091g0M12456p = m12456p(i10);
            if (!m12457r(i10, obj)) {
                if (m12424t(object)) {
                    Object objMo12445d = interfaceC9091g0M12456p.mo12445d();
                    interfaceC9091g0M12456p.mo12442a(objMo12445d, object);
                    unsafe.putObject(obj, jM12439U, objMo12445d);
                } else {
                    unsafe.putObject(obj, jM12439U, object);
                }
                m12434O(i10, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jM12439U);
            if (!m12424t(object2)) {
                Object objMo12445d2 = interfaceC9091g0M12456p.mo12445d();
                interfaceC9091g0M12456p.mo12442a(objMo12445d2, object2);
                unsafe.putObject(obj, jM12439U, objMo12445d2);
                object2 = objMo12445d2;
            }
            interfaceC9091g0M12456p.mo12442a(object2, object);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: y */
    public final void m12463y(Object obj, int i10, Object obj2) {
        int[] iArr = this.f31705a;
        int i11 = iArr[i10];
        if (m12459u(i11, i10, obj2)) {
            long jM12439U = m12439U(i10) & 1048575;
            Unsafe unsafe = f31704q;
            Object object = unsafe.getObject(obj2, jM12439U);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i10] + " is present but null: " + obj2);
            }
            InterfaceC9091g0 interfaceC9091g0M12456p = m12456p(i10);
            if (!m12459u(i11, i10, obj)) {
                if (m12424t(object)) {
                    Object objMo12445d = interfaceC9091g0M12456p.mo12445d();
                    interfaceC9091g0M12456p.mo12442a(objMo12445d, object);
                    unsafe.putObject(obj, jM12439U, objMo12445d);
                } else {
                    unsafe.putObject(obj, jM12439U, object);
                }
                m12435P(i11, i10, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jM12439U);
            if (!m12424t(object2)) {
                Object objMo12445d2 = interfaceC9091g0M12456p.mo12445d();
                interfaceC9091g0M12456p.mo12442a(objMo12445d2, object2);
                unsafe.putObject(obj, jM12439U, objMo12445d2);
                object2 = objMo12445d2;
            }
            interfaceC9091g0M12456p.mo12442a(object2, object);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: z */
    public final Object m12464z(int i10, Object obj) {
        InterfaceC9091g0 interfaceC9091g0M12456p = m12456p(i10);
        long jM12439U = m12439U(i10) & 1048575;
        if (!m12457r(i10, obj)) {
            return interfaceC9091g0M12456p.mo12445d();
        }
        Object object = f31704q.getObject(obj, jM12439U);
        if (m12424t(object)) {
            return object;
        }
        Object objMo12445d = interfaceC9091g0M12456p.mo12445d();
        if (object != null) {
            interfaceC9091g0M12456p.mo12442a(objMo12445d, object);
        }
        return objMo12445d;
    }
}
