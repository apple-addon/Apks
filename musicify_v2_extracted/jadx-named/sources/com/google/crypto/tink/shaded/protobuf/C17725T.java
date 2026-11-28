package com.google.crypto.tink.shaded.protobuf;

import com.google.android.exoplayer2.C16311C;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p003A3.C0051f;
import p150H.C1787a;
import p163Hd.C1938a;
import p195J3.C2460I;
import p195J3.C2462J;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17725T<T> implements InterfaceC17743f0<T> {

    /* JADX INFO: renamed from: q */
    public static final int[] f56866q = new int[0];

    /* JADX INFO: renamed from: r */
    public static final Unsafe f56867r = C17763p0.m22946i();

    /* JADX INFO: renamed from: a */
    public final int[] f56868a;

    /* JADX INFO: renamed from: b */
    public final Object[] f56869b;

    /* JADX INFO: renamed from: c */
    public final int f56870c;

    /* JADX INFO: renamed from: d */
    public final int f56871d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC17722P f56872e;

    /* JADX INFO: renamed from: f */
    public final boolean f56873f;

    /* JADX INFO: renamed from: g */
    public final boolean f56874g;

    /* JADX INFO: renamed from: h */
    public final boolean f56875h;

    /* JADX INFO: renamed from: i */
    public final int[] f56876i;

    /* JADX INFO: renamed from: j */
    public final int f56877j;

    /* JADX INFO: renamed from: k */
    public final int f56878k;

    /* JADX INFO: renamed from: l */
    public final InterfaceC17727V f56879l;

    /* JADX INFO: renamed from: m */
    public final AbstractC17712F f56880m;

    /* JADX INFO: renamed from: n */
    public final AbstractC17755l0<?, ?> f56881n;

    /* JADX INFO: renamed from: o */
    public final AbstractC17762p<?> f56882o;

    /* JADX INFO: renamed from: p */
    public final InterfaceC17717K f56883p;

    public C17725T(int[] iArr, Object[] objArr, int i10, int i11, InterfaceC17722P interfaceC17722P, boolean z10, int[] iArr2, int i12, int i13, InterfaceC17727V interfaceC17727V, AbstractC17712F abstractC17712F, AbstractC17755l0 abstractC17755l0, AbstractC17762p abstractC17762p, InterfaceC17717K interfaceC17717K) {
        this.f56868a = iArr;
        this.f56869b = objArr;
        this.f56870c = i10;
        this.f56871d = i11;
        this.f56874g = interfaceC17722P instanceof AbstractC17774w;
        this.f56875h = z10;
        this.f56873f = abstractC17762p != null && abstractC17762p.mo22932e(interfaceC17722P);
        this.f56876i = iArr2;
        this.f56877j = i12;
        this.f56878k = i13;
        this.f56879l = interfaceC17727V;
        this.f56880m = abstractC17712F;
        this.f56881n = abstractC17755l0;
        this.f56882o = abstractC17762p;
        this.f56872e = interfaceC17722P;
        this.f56883p = interfaceC17717K;
    }

    /* JADX WARN: Code duplicated, block: B:169:0x0385  */
    /* JADX WARN: Code duplicated, block: B:184:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:187:0x03e1  */
    /* JADX INFO: renamed from: A */
    public static <T> C17725T<T> m22634A(C17739d0 c17739d0, InterfaceC17727V interfaceC17727V, AbstractC17712F abstractC17712F, AbstractC17755l0<?, ?> abstractC17755l0, AbstractC17762p<?> abstractC17762p, InterfaceC17717K interfaceC17717K) {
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
        Field fieldM22638N;
        int i32;
        char cCharAt9;
        int i33;
        int i34;
        Field fieldM22638N2;
        Field fieldM22638N3;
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
        boolean z10 = c17739d0.mo22626c() == EnumC17733a0.PROTO3;
        String str = c17739d0.f56900b;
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
            iArr = f56866q;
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
        Unsafe unsafe = f56867r;
        Class<?> cls = c17739d0.f56899a.getClass();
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
            Object[] objArr3 = c17739d0.f56901c;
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
                    objArr2[C2462J.m3877b(i78, 3, 2, 1)] = objArr3[i12];
                    i12++;
                } else if (i96 == 12 && (i24 & 1) == 1) {
                    objArr2[C2462J.m3877b(i78, 3, 2, 1)] = objArr3[i12];
                    i12++;
                }
                int i98 = i95 * 2;
                Object obj = objArr3[i98];
                if (obj instanceof Field) {
                    fieldM22638N2 = (Field) obj;
                } else {
                    fieldM22638N2 = m22638N(cls, (String) obj);
                    objArr3[i98] = fieldM22638N2;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldM22638N2);
                int i99 = i98 + 1;
                Object obj2 = objArr3[i99];
                if (obj2 instanceof Field) {
                    fieldM22638N3 = (Field) obj2;
                } else {
                    fieldM22638N3 = m22638N(cls, (String) obj2);
                    objArr3[i99] = fieldM22638N3;
                }
                i27 = iCharAt;
                z10 = z10;
                i28 = i12;
                i29 = i97;
                cls = cls;
                iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldM22638N3);
                i31 = iObjectFieldOffset4;
                i30 = 0;
            } else {
                i13 = i13;
                int i100 = i12 + 1;
                Field fieldM22638N4 = m22638N(cls, (String) objArr3[i12]);
                if (i89 == 9 || i89 == 17) {
                    i27 = iCharAt;
                    objArr2[C2462J.m3877b(i78, 3, 2, 1)] = fieldM22638N4.getType();
                } else {
                    if (i89 == 27 || i89 == 49) {
                        i27 = iCharAt;
                        i33 = i12 + 2;
                        objArr2[C2462J.m3877b(i78, 3, 2, 1)] = objArr3[i100];
                    } else if (i89 == 12 || i89 == 30 || i89 == 44) {
                        i27 = iCharAt;
                        if ((i24 & 1) == 1) {
                            i33 = i12 + 2;
                            objArr2[C2462J.m3877b(i78, 3, 2, 1)] = objArr3[i100];
                        }
                    } else {
                        if (i89 == 50) {
                            int i101 = i76 + 1;
                            iArr[i76] = i78;
                            int i102 = (i78 / 3) * 2;
                            int i103 = i12 + 2;
                            objArr2[i102] = objArr3[i100];
                            if ((iCharAt12 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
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
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM22638N4);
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
                                fieldM22638N = (Field) obj3;
                            } else {
                                fieldM22638N = m22638N(cls, (String) obj3);
                                objArr3[i106] = fieldM22638N;
                            }
                            i30 = iCharAt14 % 32;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM22638N);
                        }
                        if (i89 >= 18 && i89 <= 49) {
                            iArr[i77] = iObjectFieldOffset;
                            i77++;
                        }
                        iObjectFieldOffset3 = iObjectFieldOffset2;
                        i31 = iObjectFieldOffset;
                    }
                    i28 = i33;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM22638N4);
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
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM22638N4);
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
        return new C17725T<>(iArr3, objArr, iCharAt, i13, c17739d0.f56899a, z10, iArr, i15, i75, interfaceC17727V, abstractC17712F, abstractC17755l0, abstractC17762p, interfaceC17717K);
    }

    /* JADX INFO: renamed from: B */
    public static long m22635B(int i10) {
        return i10 & 1048575;
    }

    /* JADX INFO: renamed from: C */
    public static int m22636C(long j10, Object obj) {
        return ((Integer) C17763p0.f56985d.m22966i(j10, obj)).intValue();
    }

    /* JADX INFO: renamed from: D */
    public static long m22637D(long j10, Object obj) {
        return ((Long) C17763p0.f56985d.m22966i(j10, obj)).longValue();
    }

    /* JADX INFO: renamed from: N */
    public static Field m22638N(Class<?> cls, String str) {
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

    /* JADX INFO: renamed from: R */
    public static int m22639R(int i10) {
        return (i10 & 267386880) >>> 20;
    }

    /* JADX INFO: renamed from: V */
    public static void m22640V(int i10, Object obj, InterfaceC17771t0 interfaceC17771t0) throws IOException {
        if (obj instanceof String) {
            ((C17754l) interfaceC17771t0).f56964a.m22875G1(i10, (String) obj);
        } else {
            ((C17754l) interfaceC17771t0).m22887b(i10, (AbstractC17746h) obj);
        }
    }

    /* JADX INFO: renamed from: p */
    public static C17757m0 m22641p(Object obj) {
        AbstractC17774w abstractC17774w = (AbstractC17774w) obj;
        C17757m0 c17757m0 = abstractC17774w.unknownFields;
        if (c17757m0 != C17757m0.f56967f) {
            return c17757m0;
        }
        C17757m0 c17757m1 = new C17757m0();
        abstractC17774w.unknownFields = c17757m1;
        return c17757m1;
    }

    /* JADX INFO: renamed from: u */
    public static List m22642u(AbstractC17732a abstractC17732a, long j10) {
        return (List) C17763p0.f56985d.m22966i(j10, abstractC17732a);
    }

    /* JADX INFO: renamed from: z */
    public static C17725T m22643z(InterfaceC17720N interfaceC17720N, InterfaceC17727V interfaceC17727V, AbstractC17712F abstractC17712F, AbstractC17755l0 abstractC17755l0, AbstractC17762p abstractC17762p, InterfaceC17717K interfaceC17717K) {
        if (interfaceC17720N instanceof C17739d0) {
            return m22634A((C17739d0) interfaceC17720N, interfaceC17727V, abstractC17712F, abstractC17755l0, abstractC17762p, interfaceC17717K);
        }
        throw null;
    }

    /* JADX INFO: renamed from: E */
    public final void m22644E(Object obj, byte[] bArr, int i10, int i11, int i12, long j10, C17740e.a aVar) throws IOException {
        Unsafe unsafe = f56867r;
        Object objM22672n = m22672n(i12);
        Object object = unsafe.getObject(obj, j10);
        InterfaceC17717K interfaceC17717K = this.f56883p;
        if (interfaceC17717K.mo22622g(object)) {
            C17716J c17716jMo22623h = interfaceC17717K.mo22623h();
            interfaceC17717K.mo22616a(c17716jMo22623h, object);
            unsafe.putObject(obj, j10, c17716jMo22623h);
            object = c17716jMo22623h;
        }
        interfaceC17717K.mo22617b(objM22672n);
        interfaceC17717K.mo22618c(object);
        int iM22703k = C17740e.m22703k(bArr, i10, aVar);
        int i13 = aVar.f56903a;
        if (i13 >= 0 && i13 <= i11 - iM22703k) {
            throw null;
        }
        throw C17777z.m23021f();
    }

    /* JADX INFO: renamed from: F */
    public final int m22645F(T t9, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, int i17, C17740e.a aVar) throws IOException {
        Object object;
        Unsafe unsafe = f56867r;
        long j11 = this.f56868a[i17 + 2] & 1048575;
        switch (i16) {
            case 51:
                if (i14 != 1) {
                    return i10;
                }
                unsafe.putObject(t9, j10, Double.valueOf(Double.longBitsToDouble(C17740e.m22695c(i10, bArr))));
                int i18 = i10 + 8;
                unsafe.putInt(t9, j11, i13);
                return i18;
            case 52:
                if (i14 != 5) {
                    return i10;
                }
                unsafe.putObject(t9, j10, Float.valueOf(Float.intBitsToFloat(C17740e.m22694b(i10, bArr))));
                int i19 = i10 + 4;
                unsafe.putInt(t9, j11, i13);
                return i19;
            case 53:
            case 54:
                if (i14 != 0) {
                    return i10;
                }
                int iM22705m = C17740e.m22705m(bArr, i10, aVar);
                unsafe.putObject(t9, j10, Long.valueOf(aVar.f56904b));
                unsafe.putInt(t9, j11, i13);
                return iM22705m;
            case 55:
            case 62:
                if (i14 != 0) {
                    return i10;
                }
                int iM22703k = C17740e.m22703k(bArr, i10, aVar);
                unsafe.putObject(t9, j10, Integer.valueOf(aVar.f56903a));
                unsafe.putInt(t9, j11, i13);
                return iM22703k;
            case 56:
            case 65:
                if (i14 != 1) {
                    return i10;
                }
                unsafe.putObject(t9, j10, Long.valueOf(C17740e.m22695c(i10, bArr)));
                int i20 = i10 + 8;
                unsafe.putInt(t9, j11, i13);
                return i20;
            case 57:
            case 64:
                if (i14 != 5) {
                    return i10;
                }
                unsafe.putObject(t9, j10, Integer.valueOf(C17740e.m22694b(i10, bArr)));
                int i21 = i10 + 4;
                unsafe.putInt(t9, j11, i13);
                return i21;
            case 58:
                if (i14 != 0) {
                    return i10;
                }
                int iM22705m2 = C17740e.m22705m(bArr, i10, aVar);
                unsafe.putObject(t9, j10, Boolean.valueOf(aVar.f56904b != 0));
                unsafe.putInt(t9, j11, i13);
                return iM22705m2;
            case 59:
                if (i14 != 2) {
                    return i10;
                }
                int iM22703k2 = C17740e.m22703k(bArr, i10, aVar);
                int i22 = aVar.f56903a;
                if (i22 == 0) {
                    unsafe.putObject(t9, j10, "");
                } else {
                    if ((i15 & 536870912) != 0) {
                        if (!C17765q0.f56992a.m22981c(bArr, iM22703k2, iM22703k2 + i22)) {
                            throw C17777z.m23016a();
                        }
                    }
                    unsafe.putObject(t9, j10, new String(bArr, iM22703k2, i22, C17776y.f57012a));
                    iM22703k2 += i22;
                }
                unsafe.putInt(t9, j11, i13);
                return iM22703k2;
            case 60:
                if (i14 != 2) {
                    return i10;
                }
                int iM22697e = C17740e.m22697e(m22673o(i17), bArr, i10, i11, aVar);
                object = unsafe.getInt(t9, j11) == i13 ? unsafe.getObject(t9, j10) : null;
                if (object == null) {
                    unsafe.putObject(t9, j10, aVar.f56905c);
                } else {
                    unsafe.putObject(t9, j10, C17776y.m23014c(object, aVar.f56905c));
                }
                unsafe.putInt(t9, j11, i13);
                return iM22697e;
            case 61:
                if (i14 != 2) {
                    return i10;
                }
                int iM22693a = C17740e.m22693a(bArr, i10, aVar);
                unsafe.putObject(t9, j10, aVar.f56905c);
                unsafe.putInt(t9, j11, i13);
                return iM22693a;
            case 63:
                if (i14 != 0) {
                    return i10;
                }
                int iM22703k3 = C17740e.m22703k(bArr, i10, aVar);
                int i23 = aVar.f56903a;
                C17776y.c cVarM22671m = m22671m(i17);
                if (cVarM22671m != null && !cVarM22671m.m23015a()) {
                    m22641p(t9).m22925b(i12, Long.valueOf(i23));
                    return iM22703k3;
                }
                unsafe.putObject(t9, j10, Integer.valueOf(i23));
                unsafe.putInt(t9, j11, i13);
                return iM22703k3;
            case 66:
                if (i14 != 0) {
                    return i10;
                }
                int iM22703k4 = C17740e.m22703k(bArr, i10, aVar);
                unsafe.putObject(t9, j10, Integer.valueOf(AbstractC17748i.m22808b(aVar.f56903a)));
                unsafe.putInt(t9, j11, i13);
                return iM22703k4;
            case 67:
                if (i14 != 0) {
                    return i10;
                }
                int iM22705m3 = C17740e.m22705m(bArr, i10, aVar);
                unsafe.putObject(t9, j10, Long.valueOf(AbstractC17748i.m22809c(aVar.f56904b)));
                unsafe.putInt(t9, j11, i13);
                return iM22705m3;
            case 68:
                if (i14 == 3) {
                    int iM22696d = C17740e.m22696d(m22673o(i17), bArr, i10, i11, (i12 & (-8)) | 4, aVar);
                    object = unsafe.getInt(t9, j11) == i13 ? unsafe.getObject(t9, j10) : null;
                    if (object == null) {
                        unsafe.putObject(t9, j10, aVar.f56905c);
                    } else {
                        unsafe.putObject(t9, j10, C17776y.m23014c(object, aVar.f56905c));
                    }
                    unsafe.putInt(t9, j11, i13);
                    return iM22696d;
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
    /* JADX INFO: renamed from: G */
    public final int m22646G(T r25, byte[] r26, int r27, int r28, int r29, com.google.crypto.tink.shaded.protobuf.C17740e.a r30) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.C17725T.m22646G(java.lang.Object, byte[], int, int, int, com.google.crypto.tink.shaded.protobuf.e$a):int");
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0035  */
    /* JADX WARN: Failed to find 'out' block for switch in B:23:0x0064. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: H */
    public final void m22647H(Object obj, byte[] bArr, int i10, int i11, C17740e.a aVar) throws IOException {
        int iM22655Q;
        Unsafe unsafe;
        int i12;
        int i13;
        int i14;
        int i15;
        Unsafe unsafe2;
        int i16;
        int i17;
        int i18;
        int iM22645F;
        C17725T<T> c17725t = this;
        byte[] bArr2 = bArr;
        int i19 = i11;
        C17740e.a aVar2 = aVar;
        Unsafe unsafe3 = f56867r;
        int i20 = -1;
        int i21 = 0;
        int iM22701i = i10;
        int i22 = 0;
        int i23 = -1;
        while (iM22701i < i19) {
            int iM22702j = iM22701i + 1;
            int i24 = bArr2[iM22701i];
            if (i24 < 0) {
                iM22702j = C17740e.m22702j(i24, bArr2, iM22702j, aVar2);
                i24 = aVar2.f56903a;
            }
            int i25 = iM22702j;
            int i26 = i24;
            int i27 = (i26 == true ? 1 : 0) >>> 3;
            int i28 = (i26 == true ? 1 : 0) & 7;
            int i29 = c17725t.f56871d;
            int i30 = c17725t.f56870c;
            if (i27 > i23) {
                int i31 = i22 / 3;
                if (i27 < i30 || i27 > i29) {
                    iM22655Q = i20;
                } else {
                    iM22655Q = c17725t.m22655Q(i27, i31);
                }
            } else if (i27 < i30 || i27 > i29) {
                iM22655Q = i20;
            } else {
                iM22655Q = c17725t.m22655Q(i27, i21);
            }
            int i32 = iM22655Q;
            if (i32 == i20) {
                unsafe = unsafe3;
                i32 = i21;
                i12 = i32;
                i13 = i25;
                i14 = i27;
            } else {
                int i33 = c17725t.f56868a[i32 + 1];
                i14 = i27;
                int iM22639R = m22639R(i33);
                long j10 = 1048575 & i33;
                if (iM22639R <= 17) {
                    switch (iM22639R) {
                        case 0:
                            i15 = i25;
                            unsafe2 = unsafe3;
                            if (i28 != 1) {
                                unsafe = unsafe2;
                                i16 = i15;
                                i12 = 0;
                                i18 = i26;
                                i13 = i16;
                                i26 = i18;
                            } else {
                                C17763p0.f56985d.mo22960m(obj, j10, Double.longBitsToDouble(C17740e.m22695c(i15, bArr2)));
                                iM22701i = i15 + 8;
                                unsafe3 = unsafe2;
                                i22 = i32;
                                i23 = i14;
                                i21 = 0;
                            }
                            break;
                        case 1:
                            i15 = i25;
                            unsafe2 = unsafe3;
                            if (i28 == 5) {
                                C17763p0.f56985d.mo22961n(obj, j10, Float.intBitsToFloat(C17740e.m22694b(i15, bArr2)));
                                iM22701i = i15 + 4;
                                unsafe3 = unsafe2;
                                i22 = i32;
                                i23 = i14;
                                i21 = 0;
                            }
                            unsafe = unsafe2;
                            i16 = i15;
                            i12 = 0;
                            i18 = i26;
                            i13 = i16;
                            i26 = i18;
                            break;
                        case 2:
                        case 3:
                            i15 = i25;
                            unsafe2 = unsafe3;
                            if (i28 == 0) {
                                int iM22705m = C17740e.m22705m(bArr2, i15, aVar2);
                                unsafe2.putLong(obj, j10, aVar2.f56904b);
                                unsafe3 = unsafe2;
                                iM22701i = iM22705m;
                                i22 = i32;
                                i23 = i14;
                                i21 = 0;
                            }
                            unsafe = unsafe2;
                            i16 = i15;
                            i12 = 0;
                            i18 = i26;
                            i13 = i16;
                            i26 = i18;
                            break;
                        case 4:
                        case 11:
                            i15 = i25;
                            unsafe2 = unsafe3;
                            if (i28 == 0) {
                                iM22701i = C17740e.m22703k(bArr2, i15, aVar2);
                                unsafe2.putInt(obj, j10, aVar2.f56903a);
                                unsafe3 = unsafe2;
                                i22 = i32;
                                i23 = i14;
                                i21 = 0;
                            }
                            unsafe = unsafe2;
                            i16 = i15;
                            i12 = 0;
                            i18 = i26;
                            i13 = i16;
                            i26 = i18;
                            break;
                        case 5:
                        case 14:
                            i15 = i25;
                            unsafe2 = unsafe3;
                            if (i28 == 1) {
                                unsafe2.putLong(obj, j10, C17740e.m22695c(i15, bArr2));
                                iM22701i = i15 + 8;
                                unsafe3 = unsafe2;
                                i22 = i32;
                                i23 = i14;
                                i21 = 0;
                            }
                            unsafe = unsafe2;
                            i16 = i15;
                            i12 = 0;
                            i18 = i26;
                            i13 = i16;
                            i26 = i18;
                            break;
                        case 6:
                        case 13:
                            i15 = i25;
                            unsafe2 = unsafe3;
                            if (i28 == 5) {
                                unsafe2.putInt(obj, j10, C17740e.m22694b(i15, bArr2));
                                iM22701i = i15 + 4;
                                unsafe3 = unsafe2;
                                i22 = i32;
                                i23 = i14;
                                i21 = 0;
                            }
                            unsafe = unsafe2;
                            i16 = i15;
                            i12 = 0;
                            i18 = i26;
                            i13 = i16;
                            i26 = i18;
                            break;
                        case 7:
                            i15 = i25;
                            unsafe2 = unsafe3;
                            if (i28 == 0) {
                                iM22701i = C17740e.m22705m(bArr2, i15, aVar2);
                                C17763p0.f56985d.mo22958k(aVar2.f56904b != 0, j10, obj);
                                unsafe3 = unsafe2;
                                i22 = i32;
                                i23 = i14;
                                i21 = 0;
                            }
                            unsafe = unsafe2;
                            i16 = i15;
                            i12 = 0;
                            i18 = i26;
                            i13 = i16;
                            i26 = i18;
                            break;
                        case 8:
                            i15 = i25;
                            unsafe2 = unsafe3;
                            if (i28 == 2) {
                                iM22701i = (536870912 & i33) == 0 ? C17740e.m22699g(bArr2, i15, aVar2) : C17740e.m22700h(bArr2, i15, aVar2);
                                unsafe2.putObject(obj, j10, aVar2.f56905c);
                                unsafe3 = unsafe2;
                                i22 = i32;
                                i23 = i14;
                                i21 = 0;
                            }
                            unsafe = unsafe2;
                            i16 = i15;
                            i12 = 0;
                            i18 = i26;
                            i13 = i16;
                            i26 = i18;
                            break;
                        case 9:
                            i17 = i25;
                            unsafe2 = unsafe3;
                            if (i28 == 2) {
                                iM22701i = C17740e.m22697e(c17725t.m22673o(i32), bArr2, i17, i19, aVar2);
                                Object object = unsafe2.getObject(obj, j10);
                                if (object == null) {
                                    unsafe2.putObject(obj, j10, aVar2.f56905c);
                                } else {
                                    unsafe2.putObject(obj, j10, C17776y.m23014c(object, aVar2.f56905c));
                                }
                                unsafe3 = unsafe2;
                                i22 = i32;
                                i23 = i14;
                                i21 = 0;
                            }
                            unsafe = unsafe2;
                            i16 = i17;
                            i12 = 0;
                            i18 = i26 == true ? 1 : 0;
                            i13 = i16;
                            i26 = i18;
                            break;
                        case 10:
                            i17 = i25;
                            unsafe2 = unsafe3;
                            if (i28 == 2) {
                                iM22701i = C17740e.m22693a(bArr2, i17, aVar2);
                                unsafe2.putObject(obj, j10, aVar2.f56905c);
                                unsafe3 = unsafe2;
                                i22 = i32;
                                i23 = i14;
                                i21 = 0;
                            }
                            unsafe = unsafe2;
                            i16 = i17;
                            i12 = 0;
                            i18 = i26 == true ? 1 : 0;
                            i13 = i16;
                            i26 = i18;
                            break;
                        case 12:
                            i17 = i25;
                            unsafe2 = unsafe3;
                            if (i28 == 0) {
                                iM22701i = C17740e.m22703k(bArr2, i17, aVar2);
                                unsafe2.putInt(obj, j10, aVar2.f56903a);
                                unsafe3 = unsafe2;
                                i22 = i32;
                                i23 = i14;
                                i21 = 0;
                            }
                            unsafe = unsafe2;
                            i16 = i17;
                            i12 = 0;
                            i18 = i26 == true ? 1 : 0;
                            i13 = i16;
                            i26 = i18;
                            break;
                        case 15:
                            i17 = i25;
                            unsafe2 = unsafe3;
                            if (i28 == 0) {
                                iM22701i = C17740e.m22703k(bArr2, i17, aVar2);
                                unsafe2.putInt(obj, j10, AbstractC17748i.m22808b(aVar2.f56903a));
                                unsafe3 = unsafe2;
                                i22 = i32;
                                i23 = i14;
                                i21 = 0;
                            }
                            unsafe = unsafe2;
                            i16 = i17;
                            i12 = 0;
                            i18 = i26 == true ? 1 : 0;
                            i13 = i16;
                            i26 = i18;
                            break;
                        case 16:
                            if (i28 != 0) {
                                i16 = i25;
                                unsafe = unsafe3;
                                i12 = 0;
                                i18 = i26 == true ? 1 : 0;
                                i13 = i16;
                                i26 = i18;
                            } else {
                                int iM22705m2 = C17740e.m22705m(bArr2, i25, aVar2);
                                unsafe3.putLong(obj, j10, AbstractC17748i.m22809c(aVar2.f56904b));
                                unsafe3 = unsafe3;
                                iM22701i = iM22705m2;
                                i22 = i32;
                                i23 = i14;
                                i21 = 0;
                            }
                            break;
                        default:
                            i16 = i25;
                            unsafe = unsafe3;
                            i18 = i26 == true ? 1 : 0;
                            i12 = 0;
                            i13 = i16;
                            i26 = i18;
                            break;
                    }
                    i20 = -1;
                } else {
                    i16 = i25;
                    i26 = i26 == true ? 1 : 0;
                    unsafe2 = unsafe3;
                    if (iM22639R != 27) {
                        if (iM22639R <= 49) {
                            unsafe = unsafe2;
                            i12 = 0;
                            iM22645F = c17725t.m22648I(obj, bArr, i16, i11, i26 == true ? 1 : 0, i14, i28, i32, i33, iM22639R, j10, aVar);
                            i18 = i26 == true ? 1 : 0;
                            i14 = i14;
                            i32 = i32;
                            if (iM22645F == i16) {
                                i13 = iM22645F;
                                i26 = i18;
                            }
                        } else {
                            unsafe = unsafe2;
                            i12 = 0;
                            i18 = i26 == true ? 1 : 0;
                            if (iM22639R == 50) {
                                if (i28 == 2) {
                                    m22644E(obj, bArr, i16, i11, i32, j10, aVar);
                                    throw null;
                                }
                                i13 = i16;
                                i26 = i18;
                            } else {
                                i26 = i18 == true ? 1 : 0;
                                iM22645F = m22645F(obj, bArr, i16, i11, i26 == true ? 1 : 0, i14, i28, i33, iM22639R, j10, i32, aVar);
                                if (iM22645F == i16) {
                                    i13 = iM22645F;
                                }
                            }
                        }
                        c17725t = this;
                        i19 = i11;
                        aVar2 = aVar;
                        iM22701i = iM22645F;
                        i22 = i32;
                        i23 = i14;
                        unsafe3 = unsafe;
                        i21 = i12;
                        i20 = -1;
                        bArr2 = bArr;
                    } else if (i28 == 2) {
                        C17776y.d dVarMo22604k = (C17776y.d) unsafe2.getObject(obj, j10);
                        if (!dVarMo22604k.mo22690j()) {
                            int size = dVarMo22604k.size();
                            dVarMo22604k = dVarMo22604k.mo22604k(size == 0 ? 10 : size * 2);
                            unsafe2.putObject(obj, j10, dVarMo22604k);
                        }
                        iM22701i = C17740e.m22698f(c17725t.m22673o(i32), i26 == true ? 1 : 0, bArr2, i16, i19, dVarMo22604k, aVar2);
                        bArr2 = bArr;
                        i19 = i11;
                        aVar2 = aVar;
                        unsafe3 = unsafe2;
                        i22 = i32;
                        i23 = i14;
                        i21 = 0;
                        i20 = -1;
                    } else {
                        unsafe = unsafe2;
                        i12 = 0;
                        i18 = i26;
                        i13 = i16;
                        i26 = i18;
                    }
                }
            }
            iM22701i = C17740e.m22701i(i26 == true ? 1 : 0, bArr, i13, i11, m22641p(obj), aVar);
            c17725t = this;
            bArr2 = bArr;
            aVar2 = aVar;
            i19 = i11;
            i22 = i32;
            i23 = i14;
            unsafe3 = unsafe;
            i21 = i12;
            i20 = -1;
        }
        if (iM22701i != i19) {
            throw C17777z.m23020e();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: I */
    public final int m22648I(T t9, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, long j10, int i16, long j11, C17740e.a aVar) throws IOException {
        int iM22704l;
        Unsafe unsafe = f56867r;
        C17776y.d dVarMo22604k = (C17776y.d) unsafe.getObject(t9, j11);
        if (!dVarMo22604k.mo22690j()) {
            int size = dVarMo22604k.size();
            dVarMo22604k = dVarMo22604k.mo22604k(size == 0 ? 10 : size * 2);
            unsafe.putObject(t9, j11, dVarMo22604k);
        }
        C17776y.d dVar = dVarMo22604k;
        switch (i16) {
            case 18:
            case 35:
                if (i14 == 2) {
                    C17756m c17756m = (C17756m) dVar;
                    int iM22703k = C17740e.m22703k(bArr, i10, aVar);
                    int i17 = aVar.f56903a + iM22703k;
                    while (iM22703k < i17) {
                        c17756m.m22922e(Double.longBitsToDouble(C17740e.m22695c(iM22703k, bArr)));
                        iM22703k += 8;
                    }
                    if (iM22703k == i17) {
                        return iM22703k;
                    }
                    throw C17777z.m23021f();
                }
                if (i14 == 1) {
                    C17756m c17756m2 = (C17756m) dVar;
                    c17756m2.m22922e(Double.longBitsToDouble(C17740e.m22695c(i10, bArr)));
                    int i18 = i10 + 8;
                    while (i18 < i11) {
                        int iM22703k2 = C17740e.m22703k(bArr, i18, aVar);
                        if (i12 != aVar.f56903a) {
                            return i18;
                        }
                        c17756m2.m22922e(Double.longBitsToDouble(C17740e.m22695c(iM22703k2, bArr)));
                        i18 = iM22703k2 + 8;
                    }
                    return i18;
                }
                return i10;
            case 19:
            case 36:
                if (i14 == 2) {
                    C17772u c17772u = (C17772u) dVar;
                    int iM22703k3 = C17740e.m22703k(bArr, i10, aVar);
                    int i19 = aVar.f56903a + iM22703k3;
                    while (iM22703k3 < i19) {
                        c17772u.m22995e(Float.intBitsToFloat(C17740e.m22694b(iM22703k3, bArr)));
                        iM22703k3 += 4;
                    }
                    if (iM22703k3 == i19) {
                        return iM22703k3;
                    }
                    throw C17777z.m23021f();
                }
                if (i14 == 5) {
                    C17772u c17772u2 = (C17772u) dVar;
                    c17772u2.m22995e(Float.intBitsToFloat(C17740e.m22694b(i10, bArr)));
                    int i20 = i10 + 4;
                    while (i20 < i11) {
                        int iM22703k4 = C17740e.m22703k(bArr, i20, aVar);
                        if (i12 != aVar.f56903a) {
                            return i20;
                        }
                        c17772u2.m22995e(Float.intBitsToFloat(C17740e.m22694b(iM22703k4, bArr)));
                        i20 = iM22703k4 + 4;
                    }
                    return i20;
                }
                return i10;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i14 == 2) {
                    C17713G c17713g = (C17713G) dVar;
                    int iM22703k5 = C17740e.m22703k(bArr, i10, aVar);
                    int i21 = aVar.f56903a + iM22703k5;
                    while (iM22703k5 < i21) {
                        iM22703k5 = C17740e.m22705m(bArr, iM22703k5, aVar);
                        c17713g.m22610e(aVar.f56904b);
                    }
                    if (iM22703k5 == i21) {
                        return iM22703k5;
                    }
                    throw C17777z.m23021f();
                }
                if (i14 == 0) {
                    C17713G c17713g2 = (C17713G) dVar;
                    int iM22705m = C17740e.m22705m(bArr, i10, aVar);
                    c17713g2.m22610e(aVar.f56904b);
                    while (iM22705m < i11) {
                        int iM22703k6 = C17740e.m22703k(bArr, iM22705m, aVar);
                        if (i12 != aVar.f56903a) {
                            return iM22705m;
                        }
                        iM22705m = C17740e.m22705m(bArr, iM22703k6, aVar);
                        c17713g2.m22610e(aVar.f56904b);
                    }
                    return iM22705m;
                }
                return i10;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i14 != 2) {
                    if (i14 == 0) {
                        return C17740e.m22704l(i12, bArr, i10, i11, dVar, aVar);
                    }
                    return i10;
                }
                C17775x c17775x = (C17775x) dVar;
                int iM22703k7 = C17740e.m22703k(bArr, i10, aVar);
                int i22 = aVar.f56903a + iM22703k7;
                while (iM22703k7 < i22) {
                    iM22703k7 = C17740e.m22703k(bArr, iM22703k7, aVar);
                    c17775x.m23010e(aVar.f56903a);
                }
                if (iM22703k7 == i22) {
                    return iM22703k7;
                }
                throw C17777z.m23021f();
            case 23:
            case 32:
            case 40:
            case 46:
                if (i14 == 2) {
                    C17713G c17713g3 = (C17713G) dVar;
                    int iM22703k8 = C17740e.m22703k(bArr, i10, aVar);
                    int i23 = aVar.f56903a + iM22703k8;
                    while (iM22703k8 < i23) {
                        c17713g3.m22610e(C17740e.m22695c(iM22703k8, bArr));
                        iM22703k8 += 8;
                    }
                    if (iM22703k8 == i23) {
                        return iM22703k8;
                    }
                    throw C17777z.m23021f();
                }
                if (i14 == 1) {
                    C17713G c17713g4 = (C17713G) dVar;
                    c17713g4.m22610e(C17740e.m22695c(i10, bArr));
                    int i24 = i10 + 8;
                    while (i24 < i11) {
                        int iM22703k9 = C17740e.m22703k(bArr, i24, aVar);
                        if (i12 != aVar.f56903a) {
                            return i24;
                        }
                        c17713g4.m22610e(C17740e.m22695c(iM22703k9, bArr));
                        i24 = iM22703k9 + 8;
                    }
                    return i24;
                }
                return i10;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i14 == 2) {
                    C17775x c17775x2 = (C17775x) dVar;
                    int iM22703k10 = C17740e.m22703k(bArr, i10, aVar);
                    int i25 = aVar.f56903a + iM22703k10;
                    while (iM22703k10 < i25) {
                        c17775x2.m23010e(C17740e.m22694b(iM22703k10, bArr));
                        iM22703k10 += 4;
                    }
                    if (iM22703k10 == i25) {
                        return iM22703k10;
                    }
                    throw C17777z.m23021f();
                }
                if (i14 == 5) {
                    C17775x c17775x3 = (C17775x) dVar;
                    c17775x3.m23010e(C17740e.m22694b(i10, bArr));
                    int i26 = i10 + 4;
                    while (i26 < i11) {
                        int iM22703k11 = C17740e.m22703k(bArr, i26, aVar);
                        if (i12 != aVar.f56903a) {
                            return i26;
                        }
                        c17775x3.m23010e(C17740e.m22694b(iM22703k11, bArr));
                        i26 = iM22703k11 + 4;
                    }
                    return i26;
                }
                return i10;
            case 25:
            case 42:
                if (i14 == 2) {
                    C17742f c17742f = (C17742f) dVar;
                    int iM22703k12 = C17740e.m22703k(bArr, i10, aVar);
                    int i27 = aVar.f56903a + iM22703k12;
                    while (iM22703k12 < i27) {
                        iM22703k12 = C17740e.m22705m(bArr, iM22703k12, aVar);
                        c17742f.m22746e(aVar.f56904b != 0);
                    }
                    if (iM22703k12 == i27) {
                        return iM22703k12;
                    }
                    throw C17777z.m23021f();
                }
                if (i14 == 0) {
                    C17742f c17742f2 = (C17742f) dVar;
                    int iM22705m2 = C17740e.m22705m(bArr, i10, aVar);
                    c17742f2.m22746e(aVar.f56904b != 0);
                    while (iM22705m2 < i11) {
                        int iM22703k13 = C17740e.m22703k(bArr, iM22705m2, aVar);
                        if (i12 != aVar.f56903a) {
                            return iM22705m2;
                        }
                        iM22705m2 = C17740e.m22705m(bArr, iM22703k13, aVar);
                        c17742f2.m22746e(aVar.f56904b != 0);
                    }
                    return iM22705m2;
                }
                return i10;
            case 26:
                if (i14 == 2) {
                    if ((j10 & 536870912) == 0) {
                        int iM22703k14 = C17740e.m22703k(bArr, i10, aVar);
                        int i28 = aVar.f56903a;
                        if (i28 < 0) {
                            throw C17777z.m23019d();
                        }
                        if (i28 == 0) {
                            dVar.add("");
                        } else {
                            dVar.add(new String(bArr, iM22703k14, i28, C17776y.f57012a));
                            iM22703k14 += i28;
                        }
                        while (iM22703k14 < i11) {
                            int iM22703k15 = C17740e.m22703k(bArr, iM22703k14, aVar);
                            if (i12 != aVar.f56903a) {
                                return iM22703k14;
                            }
                            iM22703k14 = C17740e.m22703k(bArr, iM22703k15, aVar);
                            int i29 = aVar.f56903a;
                            if (i29 < 0) {
                                throw C17777z.m23019d();
                            }
                            if (i29 == 0) {
                                dVar.add("");
                            } else {
                                dVar.add(new String(bArr, iM22703k14, i29, C17776y.f57012a));
                                iM22703k14 += i29;
                            }
                        }
                        return iM22703k14;
                    }
                    int iM22703k16 = C17740e.m22703k(bArr, i10, aVar);
                    int i30 = aVar.f56903a;
                    if (i30 < 0) {
                        throw C17777z.m23019d();
                    }
                    if (i30 == 0) {
                        dVar.add("");
                    } else {
                        int i31 = iM22703k16 + i30;
                        if (!C17765q0.f56992a.m22981c(bArr, iM22703k16, i31)) {
                            throw C17777z.m23016a();
                        }
                        dVar.add(new String(bArr, iM22703k16, i30, C17776y.f57012a));
                        iM22703k16 = i31;
                    }
                    while (iM22703k16 < i11) {
                        int iM22703k17 = C17740e.m22703k(bArr, iM22703k16, aVar);
                        if (i12 != aVar.f56903a) {
                            return iM22703k16;
                        }
                        iM22703k16 = C17740e.m22703k(bArr, iM22703k17, aVar);
                        int i32 = aVar.f56903a;
                        if (i32 < 0) {
                            throw C17777z.m23019d();
                        }
                        if (i32 == 0) {
                            dVar.add("");
                        } else {
                            int i33 = iM22703k16 + i32;
                            if (!C17765q0.f56992a.m22981c(bArr, iM22703k16, i33)) {
                                throw C17777z.m23016a();
                            }
                            dVar.add(new String(bArr, iM22703k16, i32, C17776y.f57012a));
                            iM22703k16 = i33;
                        }
                    }
                    return iM22703k16;
                }
                return i10;
            case 27:
                if (i14 == 2) {
                    return C17740e.m22698f(m22673o(i15), i12, bArr, i10, i11, dVar, aVar);
                }
                return i10;
            case 28:
                if (i14 == 2) {
                    int iM22703k18 = C17740e.m22703k(bArr, i10, aVar);
                    int i34 = aVar.f56903a;
                    if (i34 < 0) {
                        throw C17777z.m23019d();
                    }
                    if (i34 > bArr.length - iM22703k18) {
                        throw C17777z.m23021f();
                    }
                    if (i34 == 0) {
                        dVar.add(AbstractC17746h.f56916b);
                    } else {
                        dVar.add(AbstractC17746h.m22794f(bArr, iM22703k18, i34));
                        iM22703k18 += i34;
                    }
                    while (iM22703k18 < i11) {
                        int iM22703k19 = C17740e.m22703k(bArr, iM22703k18, aVar);
                        if (i12 != aVar.f56903a) {
                            return iM22703k18;
                        }
                        iM22703k18 = C17740e.m22703k(bArr, iM22703k19, aVar);
                        int i35 = aVar.f56903a;
                        if (i35 < 0) {
                            throw C17777z.m23019d();
                        }
                        if (i35 > bArr.length - iM22703k18) {
                            throw C17777z.m23021f();
                        }
                        if (i35 == 0) {
                            dVar.add(AbstractC17746h.f56916b);
                        } else {
                            dVar.add(AbstractC17746h.m22794f(bArr, iM22703k18, i35));
                            iM22703k18 += i35;
                        }
                    }
                    return iM22703k18;
                }
                return i10;
            case 30:
            case 44:
                if (i14 != 2) {
                    if (i14 == 0) {
                        iM22704l = C17740e.m22704l(i12, bArr, i10, i11, dVar, aVar);
                    }
                    return i10;
                }
                C17775x c17775x4 = (C17775x) dVar;
                iM22704l = C17740e.m22703k(bArr, i10, aVar);
                int i36 = aVar.f56903a + iM22704l;
                while (iM22704l < i36) {
                    iM22704l = C17740e.m22703k(bArr, iM22704l, aVar);
                    c17775x4.m23010e(aVar.f56903a);
                }
                if (iM22704l != i36) {
                    throw C17777z.m23021f();
                }
                AbstractC17774w abstractC17774w = (AbstractC17774w) t9;
                C17757m0 c17757m0 = abstractC17774w.unknownFields;
                if (c17757m0 == C17757m0.f56967f) {
                    c17757m0 = null;
                }
                C17757m0 c17757m1 = (C17757m0) C17745g0.m22789w(i13, dVar, m22671m(i15), c17757m0, this.f56881n);
                if (c17757m1 != null) {
                    abstractC17774w.unknownFields = c17757m1;
                }
                return iM22704l;
            case 33:
            case 47:
                if (i14 == 2) {
                    C17775x c17775x5 = (C17775x) dVar;
                    int iM22703k20 = C17740e.m22703k(bArr, i10, aVar);
                    int i37 = aVar.f56903a + iM22703k20;
                    while (iM22703k20 < i37) {
                        iM22703k20 = C17740e.m22703k(bArr, iM22703k20, aVar);
                        c17775x5.m23010e(AbstractC17748i.m22808b(aVar.f56903a));
                    }
                    if (iM22703k20 == i37) {
                        return iM22703k20;
                    }
                    throw C17777z.m23021f();
                }
                if (i14 == 0) {
                    C17775x c17775x6 = (C17775x) dVar;
                    int iM22703k21 = C17740e.m22703k(bArr, i10, aVar);
                    c17775x6.m23010e(AbstractC17748i.m22808b(aVar.f56903a));
                    while (iM22703k21 < i11) {
                        int iM22703k22 = C17740e.m22703k(bArr, iM22703k21, aVar);
                        if (i12 != aVar.f56903a) {
                            return iM22703k21;
                        }
                        iM22703k21 = C17740e.m22703k(bArr, iM22703k22, aVar);
                        c17775x6.m23010e(AbstractC17748i.m22808b(aVar.f56903a));
                    }
                    return iM22703k21;
                }
                return i10;
            case 34:
            case 48:
                if (i14 == 2) {
                    C17713G c17713g5 = (C17713G) dVar;
                    int iM22703k23 = C17740e.m22703k(bArr, i10, aVar);
                    int i38 = aVar.f56903a + iM22703k23;
                    while (iM22703k23 < i38) {
                        iM22703k23 = C17740e.m22705m(bArr, iM22703k23, aVar);
                        c17713g5.m22610e(AbstractC17748i.m22809c(aVar.f56904b));
                    }
                    if (iM22703k23 == i38) {
                        return iM22703k23;
                    }
                    throw C17777z.m23021f();
                }
                if (i14 == 0) {
                    C17713G c17713g6 = (C17713G) dVar;
                    int iM22705m3 = C17740e.m22705m(bArr, i10, aVar);
                    c17713g6.m22610e(AbstractC17748i.m22809c(aVar.f56904b));
                    while (iM22705m3 < i11) {
                        int iM22703k24 = C17740e.m22703k(bArr, iM22705m3, aVar);
                        if (i12 != aVar.f56903a) {
                            return iM22705m3;
                        }
                        iM22705m3 = C17740e.m22705m(bArr, iM22703k24, aVar);
                        c17713g6.m22610e(AbstractC17748i.m22809c(aVar.f56904b));
                    }
                    return iM22705m3;
                }
                return i10;
            case 49:
                if (i14 == 3) {
                    InterfaceC17743f0 interfaceC17743f0M22673o = m22673o(i15);
                    int i39 = (i12 & (-8)) | 4;
                    int iM22696d = C17740e.m22696d(interfaceC17743f0M22673o, bArr, i10, i11, i39, aVar);
                    int i40 = i39;
                    dVar.add(aVar.f56905c);
                    while (iM22696d < i11) {
                        int iM22703k25 = C17740e.m22703k(bArr, iM22696d, aVar);
                        if (i12 != aVar.f56903a) {
                            return iM22696d;
                        }
                        int i41 = i40;
                        iM22696d = C17740e.m22696d(interfaceC17743f0M22673o, bArr, iM22703k25, i11, i41, aVar);
                        dVar.add(aVar.f56905c);
                        i40 = i41;
                    }
                    return iM22696d;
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
    /* JADX INFO: renamed from: J */
    public final <E> void m22649J(Object obj, long j10, InterfaceC17741e0 interfaceC17741e0, InterfaceC17743f0<E> interfaceC17743f0, C17760o c17760o) throws IOException {
        interfaceC17741e0.mo22719M(this.f56880m.mo22608c(j10, obj), interfaceC17743f0, c17760o);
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
    /* JADX INFO: renamed from: K */
    public final <E> void m22650K(Object obj, int i10, InterfaceC17741e0 interfaceC17741e0, InterfaceC17743f0<E> interfaceC17743f0, C17760o c17760o) throws IOException {
        interfaceC17741e0.mo22717K(this.f56880m.mo22608c(i10 & 1048575, obj), interfaceC17743f0, c17760o);
    }

    /* JADX INFO: renamed from: L */
    public final void m22651L(Object obj, int i10, InterfaceC17741e0 interfaceC17741e0) throws IOException {
        if ((536870912 & i10) != 0) {
            C17763p0.m22952o(i10 & 1048575, obj, interfaceC17741e0.mo22715I());
        } else if (this.f56874g) {
            C17763p0.m22952o(i10 & 1048575, obj, interfaceC17741e0.mo22745z());
        } else {
            C17763p0.m22952o(i10 & 1048575, obj, interfaceC17741e0.mo22734o());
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
    /* JADX INFO: renamed from: M */
    public final void m22652M(Object obj, int i10, InterfaceC17741e0 interfaceC17741e0) throws IOException {
        boolean z10 = (536870912 & i10) != 0;
        AbstractC17712F abstractC17712F = this.f56880m;
        if (z10) {
            interfaceC17741e0.mo22733n(abstractC17712F.mo22608c(i10 & 1048575, obj));
        } else {
            interfaceC17741e0.mo22708B(abstractC17712F.mo22608c(i10 & 1048575, obj));
        }
    }

    /* JADX INFO: renamed from: O */
    public final void m22653O(int i10, Object obj) {
        if (this.f56875h) {
            return;
        }
        int i11 = this.f56868a[i10 + 2];
        long j10 = i11 & 1048575;
        C17763p0.m22950m(C17763p0.f56985d.m22964g(j10, obj) | (1 << (i11 >>> 20)), j10, obj);
    }

    /* JADX INFO: renamed from: P */
    public final void m22654P(int i10, int i11, Object obj) {
        C17763p0.m22950m(i10, this.f56868a[i11 + 2] & 1048575, obj);
    }

    /* JADX INFO: renamed from: Q */
    public final int m22655Q(int i10, int i11) {
        int[] iArr = this.f56868a;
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

    /* JADX INFO: renamed from: S */
    public final int m22656S(int i10) {
        return this.f56868a[i10 + 1];
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    /* JADX INFO: renamed from: T */
    public final void m22657T(T t9, InterfaceC17771t0 interfaceC17771t0) throws IOException {
        Map.Entry entry;
        boolean z10;
        int i10;
        boolean z11 = this.f56873f;
        AbstractC17762p<?> abstractC17762p = this.f56882o;
        if (z11) {
            C17768s<T> c17768sMo22930c = abstractC17762p.mo22930c(t9);
            if (c17768sMo22930c.f56996a.isEmpty()) {
                entry = null;
            } else {
                entry = (Map.Entry) c17768sMo22930c.m22990f().next();
            }
        } else {
            entry = null;
        }
        int[] iArr = this.f56868a;
        int length = iArr.length;
        Unsafe unsafe = f56867r;
        int i11 = -1;
        int i12 = 0;
        int i13 = 0;
        while (i12 < length) {
            int iM22656S = m22656S(i12);
            int i14 = iArr[i12];
            int iM22639R = m22639R(iM22656S);
            if (this.f56875h || iM22639R > 17) {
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
                abstractC17762p.mo22928a(entry);
                if (i14 >= 0) {
                    abstractC17762p.mo22937j(entry);
                    throw null;
                }
            }
            int i17 = i10;
            long j10 = iM22656S & 1048575;
            switch (iM22639R) {
                case 0:
                    if ((i17 & i13) != 0) {
                        ((C17754l) interfaceC17771t0).m22888c(i14, C17763p0.f56985d.mo22956e(j10, t9));
                        continue;
                    }
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 1:
                    if ((i17 & i13) != 0) {
                        ((C17754l) interfaceC17771t0).m22892g(C17763p0.f56985d.mo22957f(j10, t9), i14);
                    } else {
                        continue;
                    }
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 2:
                    if ((i17 & i13) != 0) {
                        ((C17754l) interfaceC17771t0).m22895j(i14, unsafe.getLong(t9, j10));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 3:
                    if ((i17 & i13) != 0) {
                        ((C17754l) interfaceC17771t0).m22903r(i14, unsafe.getLong(t9, j10));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 4:
                    if ((i17 & i13) != 0) {
                        ((C17754l) interfaceC17771t0).m22894i(i14, unsafe.getInt(t9, j10));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 5:
                    if ((i17 & i13) != 0) {
                        ((C17754l) interfaceC17771t0).m22891f(i14, unsafe.getLong(t9, j10));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 6:
                    if ((i17 & i13) != 0) {
                        ((C17754l) interfaceC17771t0).m22890e(i14, unsafe.getInt(t9, j10));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 7:
                    if ((i17 & i13) != 0) {
                        ((C17754l) interfaceC17771t0).m22886a(i14, C17763p0.f56985d.mo22954c(j10, t9));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 8:
                    if ((i17 & i13) != 0) {
                        m22640V(i14, unsafe.getObject(t9, j10), interfaceC17771t0);
                    } else {
                        continue;
                    }
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 9:
                    if ((i17 & i13) != 0) {
                        ((C17754l) interfaceC17771t0).m22896k(i14, unsafe.getObject(t9, j10), m22673o(i12));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 10:
                    if ((i17 & i13) != 0) {
                        ((C17754l) interfaceC17771t0).m22887b(i14, (AbstractC17746h) unsafe.getObject(t9, j10));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 11:
                    if ((i17 & i13) != 0) {
                        ((C17754l) interfaceC17771t0).m22902q(i14, unsafe.getInt(t9, j10));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 12:
                    if ((i17 & i13) != 0) {
                        ((C17754l) interfaceC17771t0).m22889d(i14, unsafe.getInt(t9, j10));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 13:
                    if ((i17 & i13) != 0) {
                        ((C17754l) interfaceC17771t0).m22898m(i14, unsafe.getInt(t9, j10));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 14:
                    if ((i17 & i13) != 0) {
                        ((C17754l) interfaceC17771t0).m22899n(i14, unsafe.getLong(t9, j10));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 15:
                    if ((i17 & i13) != 0) {
                        ((C17754l) interfaceC17771t0).m22900o(i14, unsafe.getInt(t9, j10));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 16:
                    if ((i17 & i13) != 0) {
                        ((C17754l) interfaceC17771t0).m22901p(i14, unsafe.getLong(t9, j10));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 17:
                    if ((i17 & i13) != 0) {
                        ((C17754l) interfaceC17771t0).m22893h(i14, unsafe.getObject(t9, j10), m22673o(i12));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 18:
                    C17745g0.m22751D(iArr[i12], (List) unsafe.getObject(t9, j10), interfaceC17771t0, false);
                    continue;
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 19:
                    C17745g0.m22755H(iArr[i12], (List) unsafe.getObject(t9, j10), interfaceC17771t0, false);
                    continue;
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 20:
                    C17745g0.m22758K(iArr[i12], (List) unsafe.getObject(t9, j10), interfaceC17771t0, false);
                    continue;
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 21:
                    C17745g0.m22766S(iArr[i12], (List) unsafe.getObject(t9, j10), interfaceC17771t0, false);
                    continue;
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 22:
                    C17745g0.m22757J(iArr[i12], (List) unsafe.getObject(t9, j10), interfaceC17771t0, false);
                    continue;
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 23:
                    C17745g0.m22754G(iArr[i12], (List) unsafe.getObject(t9, j10), interfaceC17771t0, false);
                    continue;
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 24:
                    C17745g0.m22753F(iArr[i12], (List) unsafe.getObject(t9, j10), interfaceC17771t0, false);
                    continue;
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 25:
                    C17745g0.m22749B(iArr[i12], (List) unsafe.getObject(t9, j10), interfaceC17771t0, false);
                    continue;
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 26:
                    C17745g0.m22764Q(iArr[i12], (List) unsafe.getObject(t9, j10), interfaceC17771t0);
                    break;
                case 27:
                    C17745g0.m22759L(iArr[i12], (List) unsafe.getObject(t9, j10), interfaceC17771t0, m22673o(i12));
                    break;
                case 28:
                    C17745g0.m22750C(iArr[i12], (List) unsafe.getObject(t9, j10), interfaceC17771t0);
                    break;
                case 29:
                    C17745g0.m22765R(iArr[i12], (List) unsafe.getObject(t9, j10), interfaceC17771t0, false);
                    continue;
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 30:
                    C17745g0.m22752E(iArr[i12], (List) unsafe.getObject(t9, j10), interfaceC17771t0, false);
                    continue;
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 31:
                    C17745g0.m22760M(iArr[i12], (List) unsafe.getObject(t9, j10), interfaceC17771t0, false);
                    continue;
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 32:
                    C17745g0.m22761N(iArr[i12], (List) unsafe.getObject(t9, j10), interfaceC17771t0, false);
                    continue;
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 33:
                    C17745g0.m22762O(iArr[i12], (List) unsafe.getObject(t9, j10), interfaceC17771t0, false);
                    continue;
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 34:
                    C17745g0.m22763P(iArr[i12], (List) unsafe.getObject(t9, j10), interfaceC17771t0, false);
                    continue;
                    i12 += 3;
                    iArr = iArr;
                    break;
                case 35:
                    C17745g0.m22751D(iArr[i12], (List) unsafe.getObject(t9, j10), interfaceC17771t0, z10);
                    break;
                case 36:
                    C17745g0.m22755H(iArr[i12], (List) unsafe.getObject(t9, j10), interfaceC17771t0, z10);
                    break;
                case 37:
                    C17745g0.m22758K(iArr[i12], (List) unsafe.getObject(t9, j10), interfaceC17771t0, z10);
                    break;
                case 38:
                    C17745g0.m22766S(iArr[i12], (List) unsafe.getObject(t9, j10), interfaceC17771t0, z10);
                    break;
                case 39:
                    C17745g0.m22757J(iArr[i12], (List) unsafe.getObject(t9, j10), interfaceC17771t0, z10);
                    break;
                case 40:
                    C17745g0.m22754G(iArr[i12], (List) unsafe.getObject(t9, j10), interfaceC17771t0, z10);
                    break;
                case 41:
                    C17745g0.m22753F(iArr[i12], (List) unsafe.getObject(t9, j10), interfaceC17771t0, z10);
                    break;
                case 42:
                    C17745g0.m22749B(iArr[i12], (List) unsafe.getObject(t9, j10), interfaceC17771t0, z10);
                    break;
                case 43:
                    C17745g0.m22765R(iArr[i12], (List) unsafe.getObject(t9, j10), interfaceC17771t0, z10);
                    break;
                case 44:
                    C17745g0.m22752E(iArr[i12], (List) unsafe.getObject(t9, j10), interfaceC17771t0, z10);
                    break;
                case 45:
                    C17745g0.m22760M(iArr[i12], (List) unsafe.getObject(t9, j10), interfaceC17771t0, z10);
                    break;
                case 46:
                    C17745g0.m22761N(iArr[i12], (List) unsafe.getObject(t9, j10), interfaceC17771t0, z10);
                    break;
                case 47:
                    C17745g0.m22762O(iArr[i12], (List) unsafe.getObject(t9, j10), interfaceC17771t0, z10);
                    break;
                case 48:
                    C17745g0.m22763P(iArr[i12], (List) unsafe.getObject(t9, j10), interfaceC17771t0, z10);
                    break;
                case 49:
                    C17745g0.m22756I(iArr[i12], (List) unsafe.getObject(t9, j10), interfaceC17771t0, m22673o(i12));
                    break;
                case 50:
                    m22658U(interfaceC17771t0, i14, unsafe.getObject(t9, j10), i12);
                    break;
                case 51:
                    if (m22677t(i14, i12, t9)) {
                        ((C17754l) interfaceC17771t0).m22888c(i14, ((Double) C17763p0.f56985d.m22966i(j10, t9)).doubleValue());
                    }
                    break;
                case 52:
                    if (m22677t(i14, i12, t9)) {
                        ((C17754l) interfaceC17771t0).m22892g(((Float) C17763p0.f56985d.m22966i(j10, t9)).floatValue(), i14);
                    }
                    break;
                case 53:
                    if (m22677t(i14, i12, t9)) {
                        ((C17754l) interfaceC17771t0).m22895j(i14, m22637D(j10, t9));
                    }
                    break;
                case 54:
                    if (m22677t(i14, i12, t9)) {
                        ((C17754l) interfaceC17771t0).m22903r(i14, m22637D(j10, t9));
                    }
                    break;
                case 55:
                    if (m22677t(i14, i12, t9)) {
                        ((C17754l) interfaceC17771t0).m22894i(i14, m22636C(j10, t9));
                    }
                    break;
                case 56:
                    if (m22677t(i14, i12, t9)) {
                        ((C17754l) interfaceC17771t0).m22891f(i14, m22637D(j10, t9));
                    }
                    break;
                case 57:
                    if (m22677t(i14, i12, t9)) {
                        ((C17754l) interfaceC17771t0).m22890e(i14, m22636C(j10, t9));
                    }
                    break;
                case 58:
                    if (m22677t(i14, i12, t9)) {
                        ((C17754l) interfaceC17771t0).m22886a(i14, ((Boolean) C17763p0.f56985d.m22966i(j10, t9)).booleanValue());
                    }
                    break;
                case 59:
                    if (m22677t(i14, i12, t9)) {
                        m22640V(i14, unsafe.getObject(t9, j10), interfaceC17771t0);
                    }
                    break;
                case 60:
                    if (m22677t(i14, i12, t9)) {
                        ((C17754l) interfaceC17771t0).m22896k(i14, unsafe.getObject(t9, j10), m22673o(i12));
                    }
                    break;
                case 61:
                    if (m22677t(i14, i12, t9)) {
                        ((C17754l) interfaceC17771t0).m22887b(i14, (AbstractC17746h) unsafe.getObject(t9, j10));
                    }
                    break;
                case 62:
                    if (m22677t(i14, i12, t9)) {
                        ((C17754l) interfaceC17771t0).m22902q(i14, m22636C(j10, t9));
                    }
                    break;
                case 63:
                    if (m22677t(i14, i12, t9)) {
                        ((C17754l) interfaceC17771t0).m22889d(i14, m22636C(j10, t9));
                    }
                    break;
                case 64:
                    if (m22677t(i14, i12, t9)) {
                        ((C17754l) interfaceC17771t0).m22898m(i14, m22636C(j10, t9));
                    }
                    break;
                case 65:
                    if (m22677t(i14, i12, t9)) {
                        ((C17754l) interfaceC17771t0).m22899n(i14, m22637D(j10, t9));
                    }
                    break;
                case 66:
                    if (m22677t(i14, i12, t9)) {
                        ((C17754l) interfaceC17771t0).m22900o(i14, m22636C(j10, t9));
                    }
                    break;
                case 67:
                    if (m22677t(i14, i12, t9)) {
                        ((C17754l) interfaceC17771t0).m22901p(i14, m22637D(j10, t9));
                    }
                    break;
                case 68:
                    if (m22677t(i14, i12, t9)) {
                        ((C17754l) interfaceC17771t0).m22893h(i14, unsafe.getObject(t9, j10), m22673o(i12));
                    }
                    break;
            }
            i12 += 3;
            iArr = iArr;
        }
        if (entry != null) {
            abstractC17762p.mo22937j(entry);
            throw null;
        }
        AbstractC17755l0<?, ?> abstractC17755l0 = this.f56881n;
        abstractC17755l0.mo22921r(abstractC17755l0.mo22910g(t9), interfaceC17771t0);
    }

    /* JADX INFO: renamed from: U */
    public final <K, V> void m22658U(InterfaceC17771t0 interfaceC17771t0, int i10, Object obj, int i11) throws IOException {
        if (obj != null) {
            Object objM22672n = m22672n(i11);
            InterfaceC17717K interfaceC17717K = this.f56883p;
            interfaceC17717K.mo22617b(objM22672n);
            C17716J c17716jMo22619d = interfaceC17717K.mo22619d(obj);
            AbstractC17752k.a aVar = ((C17754l) interfaceC17771t0).f56964a;
            aVar.getClass();
            Iterator<Map.Entry<K, V>> it = c17716jMo22619d.entrySet().iterator();
            if (it.hasNext()) {
                Map.Entry<K, V> next = it.next();
                aVar.m22876H1(i10, 2);
                next.getKey();
                next.getValue();
                throw null;
            }
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17743f0
    /* JADX INFO: renamed from: a */
    public final void mo22659a(T t9, byte[] bArr, int i10, int i11, C17740e.a aVar) throws IOException {
        if (this.f56875h) {
            m22647H(t9, bArr, i10, i11, aVar);
        } else {
            m22646G(t9, bArr, i10, i11, 0, aVar);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17743f0
    /* JADX INFO: renamed from: b */
    public final void mo22660b(T t9) {
        int[] iArr;
        int i10;
        int i11 = this.f56877j;
        while (true) {
            iArr = this.f56876i;
            i10 = this.f56878k;
            if (i11 >= i10) {
                break;
            }
            long jM22656S = m22656S(iArr[i11]) & 1048575;
            Object objM22966i = C17763p0.f56985d.m22966i(jM22656S, t9);
            if (objM22966i != null) {
                C17763p0.m22952o(jM22656S, t9, this.f56883p.mo22620e(objM22966i));
            }
            i11++;
        }
        int length = iArr.length;
        while (i10 < length) {
            this.f56880m.mo22606a(iArr[i10], t9);
            i10++;
        }
        this.f56881n.mo22913j(t9);
        if (this.f56873f) {
            this.f56882o.mo22933f(t9);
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
    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17743f0
    /* JADX INFO: renamed from: c */
    public final boolean mo22661c(T t9) {
        int i10;
        int iM22639R;
        int i11 = -1;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            boolean zM22676s = true;
            if (i12 >= this.f56877j) {
                if (this.f56873f) {
                    this.f56882o.mo22930c(t9).m22989d();
                }
                return true;
            }
            int i14 = this.f56876i[i12];
            int[] iArr = this.f56868a;
            int i15 = iArr[i14];
            int iM22656S = m22656S(i14);
            boolean z10 = this.f56875h;
            if (z10) {
                i10 = 0;
            } else {
                int i16 = iArr[i14 + 2];
                int i17 = i16 & 1048575;
                i10 = 1 << (i16 >>> 20);
                if (i17 != i11) {
                    i13 = f56867r.getInt(t9, i17);
                    i11 = i17;
                }
            }
            if ((268435456 & iM22656S) == 0) {
                iM22639R = m22639R(iM22656S);
                if (iM22639R != 9 || iM22639R == 17) {
                    if (z10) {
                        zM22676s = m22676s(i14, t9);
                    } else if ((i10 & i13) == 0) {
                        zM22676s = false;
                    }
                    if (zM22676s) {
                        continue;
                    } else if (!m22673o(i14).mo22661c(C17763p0.f56985d.m22966i(iM22656S & 1048575, t9))) {
                    }
                    i12++;
                } else {
                    if (iM22639R != 27) {
                        if (iM22639R == 60 || iM22639R == 68) {
                            if (!m22677t(i15, i14, t9)) {
                                continue;
                            } else if (!m22673o(i14).mo22661c(C17763p0.f56985d.m22966i(iM22656S & 1048575, t9))) {
                            }
                        } else if (iM22639R != 49) {
                            if (iM22639R != 50) {
                                continue;
                            } else {
                                Object objM22966i = C17763p0.f56985d.m22966i(iM22656S & 1048575, t9);
                                InterfaceC17717K interfaceC17717K = this.f56883p;
                                if (!interfaceC17717K.mo22619d(objM22966i).isEmpty()) {
                                    interfaceC17717K.mo22617b(m22672n(i14));
                                    throw null;
                                }
                            }
                        }
                        i12++;
                    }
                    List list = (List) C17763p0.f56985d.m22966i(iM22656S & 1048575, t9);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        InterfaceC17743f0 interfaceC17743f0M22673o = m22673o(i14);
                        for (int i18 = 0; i18 < list.size(); i18++) {
                            if (interfaceC17743f0M22673o.mo22661c(list.get(i18))) {
                            }
                        }
                    }
                    i12++;
                }
            } else {
                if (z10 ? m22676s(i14, t9) : (i13 & i10) != 0) {
                    iM22639R = m22639R(iM22656S);
                    if (iM22639R != 9) {
                    }
                    if (z10) {
                        zM22676s = m22676s(i14, t9);
                    } else if ((i10 & i13) == 0) {
                        zM22676s = false;
                    }
                    if (zM22676s) {
                        continue;
                    } else if (!m22673o(i14).mo22661c(C17763p0.f56985d.m22966i(iM22656S & 1048575, t9))) {
                    }
                    i12++;
                }
            }
            return false;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17743f0
    /* JADX INFO: renamed from: d */
    public final T mo22662d() {
        return (T) this.f56879l.mo22683a(this.f56872e);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17743f0
    /* JADX INFO: renamed from: e */
    public final void mo22663e(T t9, InterfaceC17741e0 interfaceC17741e0, C17760o c17760o) throws IOException {
        c17760o.getClass();
        m22678v(this.f56881n, this.f56882o, t9, interfaceC17741e0, c17760o);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003d  */
    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17743f0
    /* JADX INFO: renamed from: f */
    public final boolean mo22664f(AbstractC17774w abstractC17774w, AbstractC17774w abstractC17774w2) {
        int[] iArr = this.f56868a;
        int length = iArr.length;
        int i10 = 0;
        while (true) {
            boolean zM22792z = true;
            if (i10 < length) {
                int iM22656S = m22656S(i10);
                long j10 = iM22656S & 1048575;
                switch (m22639R(iM22656S)) {
                    case 0:
                        if (!m22669k(abstractC17774w, abstractC17774w2, i10)) {
                            zM22792z = false;
                        } else {
                            C17763p0.e eVar = C17763p0.f56985d;
                            if (Double.doubleToLongBits(eVar.mo22956e(j10, abstractC17774w)) != Double.doubleToLongBits(eVar.mo22956e(j10, abstractC17774w2))) {
                                zM22792z = false;
                            }
                        }
                        break;
                    case 1:
                        if (!m22669k(abstractC17774w, abstractC17774w2, i10)) {
                            zM22792z = false;
                        } else {
                            C17763p0.e eVar2 = C17763p0.f56985d;
                            if (Float.floatToIntBits(eVar2.mo22957f(j10, abstractC17774w)) != Float.floatToIntBits(eVar2.mo22957f(j10, abstractC17774w2))) {
                                zM22792z = false;
                            }
                        }
                        break;
                    case 2:
                        if (!m22669k(abstractC17774w, abstractC17774w2, i10)) {
                            zM22792z = false;
                        } else {
                            C17763p0.e eVar3 = C17763p0.f56985d;
                            if (eVar3.m22965h(j10, abstractC17774w) != eVar3.m22965h(j10, abstractC17774w2)) {
                                zM22792z = false;
                            }
                        }
                        break;
                    case 3:
                        if (!m22669k(abstractC17774w, abstractC17774w2, i10)) {
                            zM22792z = false;
                        } else {
                            C17763p0.e eVar4 = C17763p0.f56985d;
                            if (eVar4.m22965h(j10, abstractC17774w) != eVar4.m22965h(j10, abstractC17774w2)) {
                                zM22792z = false;
                            }
                        }
                        break;
                    case 4:
                        if (!m22669k(abstractC17774w, abstractC17774w2, i10)) {
                            zM22792z = false;
                        } else {
                            C17763p0.e eVar5 = C17763p0.f56985d;
                            if (eVar5.m22964g(j10, abstractC17774w) != eVar5.m22964g(j10, abstractC17774w2)) {
                                zM22792z = false;
                            }
                        }
                        break;
                    case 5:
                        if (!m22669k(abstractC17774w, abstractC17774w2, i10)) {
                            zM22792z = false;
                        } else {
                            C17763p0.e eVar6 = C17763p0.f56985d;
                            if (eVar6.m22965h(j10, abstractC17774w) != eVar6.m22965h(j10, abstractC17774w2)) {
                                zM22792z = false;
                            }
                        }
                        break;
                    case 6:
                        if (!m22669k(abstractC17774w, abstractC17774w2, i10)) {
                            zM22792z = false;
                        } else {
                            C17763p0.e eVar7 = C17763p0.f56985d;
                            if (eVar7.m22964g(j10, abstractC17774w) != eVar7.m22964g(j10, abstractC17774w2)) {
                                zM22792z = false;
                            }
                        }
                        break;
                    case 7:
                        if (!m22669k(abstractC17774w, abstractC17774w2, i10)) {
                            zM22792z = false;
                        } else {
                            C17763p0.e eVar8 = C17763p0.f56985d;
                            if (eVar8.mo22954c(j10, abstractC17774w) != eVar8.mo22954c(j10, abstractC17774w2)) {
                                zM22792z = false;
                            }
                        }
                        break;
                    case 8:
                        if (!m22669k(abstractC17774w, abstractC17774w2, i10)) {
                            zM22792z = false;
                        } else {
                            C17763p0.e eVar9 = C17763p0.f56985d;
                            if (!C17745g0.m22792z(eVar9.m22966i(j10, abstractC17774w), eVar9.m22966i(j10, abstractC17774w2))) {
                                zM22792z = false;
                            }
                        }
                        break;
                    case 9:
                        if (!m22669k(abstractC17774w, abstractC17774w2, i10)) {
                            zM22792z = false;
                        } else {
                            C17763p0.e eVar10 = C17763p0.f56985d;
                            if (!C17745g0.m22792z(eVar10.m22966i(j10, abstractC17774w), eVar10.m22966i(j10, abstractC17774w2))) {
                                zM22792z = false;
                            }
                        }
                        break;
                    case 10:
                        if (!m22669k(abstractC17774w, abstractC17774w2, i10)) {
                            zM22792z = false;
                        } else {
                            C17763p0.e eVar11 = C17763p0.f56985d;
                            if (!C17745g0.m22792z(eVar11.m22966i(j10, abstractC17774w), eVar11.m22966i(j10, abstractC17774w2))) {
                                zM22792z = false;
                            }
                        }
                        break;
                    case 11:
                        if (!m22669k(abstractC17774w, abstractC17774w2, i10)) {
                            zM22792z = false;
                        } else {
                            C17763p0.e eVar12 = C17763p0.f56985d;
                            if (eVar12.m22964g(j10, abstractC17774w) != eVar12.m22964g(j10, abstractC17774w2)) {
                                zM22792z = false;
                            }
                        }
                        break;
                    case 12:
                        if (!m22669k(abstractC17774w, abstractC17774w2, i10)) {
                            zM22792z = false;
                        } else {
                            C17763p0.e eVar13 = C17763p0.f56985d;
                            if (eVar13.m22964g(j10, abstractC17774w) != eVar13.m22964g(j10, abstractC17774w2)) {
                                zM22792z = false;
                            }
                        }
                        break;
                    case 13:
                        if (!m22669k(abstractC17774w, abstractC17774w2, i10)) {
                            zM22792z = false;
                        } else {
                            C17763p0.e eVar14 = C17763p0.f56985d;
                            if (eVar14.m22964g(j10, abstractC17774w) != eVar14.m22964g(j10, abstractC17774w2)) {
                                zM22792z = false;
                            }
                        }
                        break;
                    case 14:
                        if (!m22669k(abstractC17774w, abstractC17774w2, i10)) {
                            zM22792z = false;
                        } else {
                            C17763p0.e eVar15 = C17763p0.f56985d;
                            if (eVar15.m22965h(j10, abstractC17774w) != eVar15.m22965h(j10, abstractC17774w2)) {
                                zM22792z = false;
                            }
                        }
                        break;
                    case 15:
                        if (!m22669k(abstractC17774w, abstractC17774w2, i10)) {
                            zM22792z = false;
                        } else {
                            C17763p0.e eVar16 = C17763p0.f56985d;
                            if (eVar16.m22964g(j10, abstractC17774w) != eVar16.m22964g(j10, abstractC17774w2)) {
                                zM22792z = false;
                            }
                        }
                        break;
                    case 16:
                        if (!m22669k(abstractC17774w, abstractC17774w2, i10)) {
                            zM22792z = false;
                        } else {
                            C17763p0.e eVar17 = C17763p0.f56985d;
                            if (eVar17.m22965h(j10, abstractC17774w) != eVar17.m22965h(j10, abstractC17774w2)) {
                                zM22792z = false;
                            }
                        }
                        break;
                    case 17:
                        if (!m22669k(abstractC17774w, abstractC17774w2, i10)) {
                            zM22792z = false;
                        } else {
                            C17763p0.e eVar18 = C17763p0.f56985d;
                            if (!C17745g0.m22792z(eVar18.m22966i(j10, abstractC17774w), eVar18.m22966i(j10, abstractC17774w2))) {
                                zM22792z = false;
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
                        C17763p0.e eVar19 = C17763p0.f56985d;
                        zM22792z = C17745g0.m22792z(eVar19.m22966i(j10, abstractC17774w), eVar19.m22966i(j10, abstractC17774w2));
                        break;
                    case 50:
                        C17763p0.e eVar20 = C17763p0.f56985d;
                        zM22792z = C17745g0.m22792z(eVar20.m22966i(j10, abstractC17774w), eVar20.m22966i(j10, abstractC17774w2));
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
                        C17763p0.e eVar21 = C17763p0.f56985d;
                        if (eVar21.m22964g(j11, abstractC17774w) != eVar21.m22964g(j11, abstractC17774w2) || !C17745g0.m22792z(eVar21.m22966i(j10, abstractC17774w), eVar21.m22966i(j10, abstractC17774w2))) {
                            zM22792z = false;
                        }
                        break;
                }
                if (zM22792z) {
                    i10 += 3;
                }
            } else {
                AbstractC17755l0<?, ?> abstractC17755l0 = this.f56881n;
                if (abstractC17755l0.mo22910g(abstractC17774w).equals(abstractC17755l0.mo22910g(abstractC17774w2))) {
                    if (!this.f56873f) {
                        return true;
                    }
                    AbstractC17762p<?> abstractC17762p = this.f56882o;
                    return abstractC17762p.mo22930c(abstractC17774w).equals(abstractC17762p.mo22930c(abstractC17774w2));
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00e1 A[PHI: r3
      0x00e1: PHI (r3v32 int) = (r3v10 int), (r3v33 int) binds: [B:83:0x0216, B:41:0x00df] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17743f0
    /* JADX INFO: renamed from: g */
    public final int mo22665g(AbstractC17774w abstractC17774w) {
        int i10;
        int iM23013b;
        int i11;
        int[] iArr = this.f56868a;
        int length = iArr.length;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13 += 3) {
            int iM22656S = m22656S(i13);
            int i14 = iArr[i13];
            long j10 = 1048575 & iM22656S;
            int i15 = 1237;
            int iHashCode = 37;
            switch (m22639R(iM22656S)) {
                case 0:
                    i10 = i12 * 53;
                    iM23013b = C17776y.m23013b(Double.doubleToLongBits(C17763p0.f56985d.mo22956e(j10, abstractC17774w)));
                    i12 = iM23013b + i10;
                    break;
                case 1:
                    i10 = i12 * 53;
                    iM23013b = Float.floatToIntBits(C17763p0.f56985d.mo22957f(j10, abstractC17774w));
                    i12 = iM23013b + i10;
                    break;
                case 2:
                    i10 = i12 * 53;
                    iM23013b = C17776y.m23013b(C17763p0.f56985d.m22965h(j10, abstractC17774w));
                    i12 = iM23013b + i10;
                    break;
                case 3:
                    i10 = i12 * 53;
                    iM23013b = C17776y.m23013b(C17763p0.f56985d.m22965h(j10, abstractC17774w));
                    i12 = iM23013b + i10;
                    break;
                case 4:
                    i10 = i12 * 53;
                    iM23013b = C17763p0.f56985d.m22964g(j10, abstractC17774w);
                    i12 = iM23013b + i10;
                    break;
                case 5:
                    i10 = i12 * 53;
                    iM23013b = C17776y.m23013b(C17763p0.f56985d.m22965h(j10, abstractC17774w));
                    i12 = iM23013b + i10;
                    break;
                case 6:
                    i10 = i12 * 53;
                    iM23013b = C17763p0.f56985d.m22964g(j10, abstractC17774w);
                    i12 = iM23013b + i10;
                    break;
                case 7:
                    i11 = i12 * 53;
                    boolean zMo22954c = C17763p0.f56985d.mo22954c(j10, abstractC17774w);
                    Charset charset = C17776y.f57012a;
                    if (zMo22954c) {
                        i15 = 1231;
                    }
                    i12 = i15 + i11;
                    break;
                case 8:
                    i10 = i12 * 53;
                    iM23013b = ((String) C17763p0.f56985d.m22966i(j10, abstractC17774w)).hashCode();
                    i12 = iM23013b + i10;
                    break;
                case 9:
                    Object objM22966i = C17763p0.f56985d.m22966i(j10, abstractC17774w);
                    if (objM22966i != null) {
                        iHashCode = objM22966i.hashCode();
                    }
                    i12 = (i12 * 53) + iHashCode;
                    break;
                case 10:
                    i10 = i12 * 53;
                    iM23013b = C17763p0.f56985d.m22966i(j10, abstractC17774w).hashCode();
                    i12 = iM23013b + i10;
                    break;
                case 11:
                    i10 = i12 * 53;
                    iM23013b = C17763p0.f56985d.m22964g(j10, abstractC17774w);
                    i12 = iM23013b + i10;
                    break;
                case 12:
                    i10 = i12 * 53;
                    iM23013b = C17763p0.f56985d.m22964g(j10, abstractC17774w);
                    i12 = iM23013b + i10;
                    break;
                case 13:
                    i10 = i12 * 53;
                    iM23013b = C17763p0.f56985d.m22964g(j10, abstractC17774w);
                    i12 = iM23013b + i10;
                    break;
                case 14:
                    i10 = i12 * 53;
                    iM23013b = C17776y.m23013b(C17763p0.f56985d.m22965h(j10, abstractC17774w));
                    i12 = iM23013b + i10;
                    break;
                case 15:
                    i10 = i12 * 53;
                    iM23013b = C17763p0.f56985d.m22964g(j10, abstractC17774w);
                    i12 = iM23013b + i10;
                    break;
                case 16:
                    i10 = i12 * 53;
                    iM23013b = C17776y.m23013b(C17763p0.f56985d.m22965h(j10, abstractC17774w));
                    i12 = iM23013b + i10;
                    break;
                case 17:
                    Object objM22966i2 = C17763p0.f56985d.m22966i(j10, abstractC17774w);
                    if (objM22966i2 != null) {
                        iHashCode = objM22966i2.hashCode();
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
                    iM23013b = C17763p0.f56985d.m22966i(j10, abstractC17774w).hashCode();
                    i12 = iM23013b + i10;
                    break;
                case 50:
                    i10 = i12 * 53;
                    iM23013b = C17763p0.f56985d.m22966i(j10, abstractC17774w).hashCode();
                    i12 = iM23013b + i10;
                    break;
                case 51:
                    if (m22677t(i14, i13, abstractC17774w)) {
                        i10 = i12 * 53;
                        iM23013b = C17776y.m23013b(Double.doubleToLongBits(((Double) C17763p0.f56985d.m22966i(j10, abstractC17774w)).doubleValue()));
                        i12 = iM23013b + i10;
                    }
                    break;
                case 52:
                    if (m22677t(i14, i13, abstractC17774w)) {
                        i10 = i12 * 53;
                        iM23013b = Float.floatToIntBits(((Float) C17763p0.f56985d.m22966i(j10, abstractC17774w)).floatValue());
                        i12 = iM23013b + i10;
                    }
                    break;
                case 53:
                    if (m22677t(i14, i13, abstractC17774w)) {
                        i10 = i12 * 53;
                        iM23013b = C17776y.m23013b(m22637D(j10, abstractC17774w));
                        i12 = iM23013b + i10;
                    }
                    break;
                case 54:
                    if (m22677t(i14, i13, abstractC17774w)) {
                        i10 = i12 * 53;
                        iM23013b = C17776y.m23013b(m22637D(j10, abstractC17774w));
                        i12 = iM23013b + i10;
                    }
                    break;
                case 55:
                    if (m22677t(i14, i13, abstractC17774w)) {
                        i10 = i12 * 53;
                        iM23013b = m22636C(j10, abstractC17774w);
                        i12 = iM23013b + i10;
                    }
                    break;
                case 56:
                    if (m22677t(i14, i13, abstractC17774w)) {
                        i10 = i12 * 53;
                        iM23013b = C17776y.m23013b(m22637D(j10, abstractC17774w));
                        i12 = iM23013b + i10;
                    }
                    break;
                case 57:
                    if (m22677t(i14, i13, abstractC17774w)) {
                        i10 = i12 * 53;
                        iM23013b = m22636C(j10, abstractC17774w);
                        i12 = iM23013b + i10;
                    }
                    break;
                case 58:
                    if (m22677t(i14, i13, abstractC17774w)) {
                        i11 = i12 * 53;
                        boolean zBooleanValue = ((Boolean) C17763p0.f56985d.m22966i(j10, abstractC17774w)).booleanValue();
                        Charset charset2 = C17776y.f57012a;
                        if (zBooleanValue) {
                            i15 = 1231;
                        }
                        i12 = i15 + i11;
                    }
                    break;
                case 59:
                    if (m22677t(i14, i13, abstractC17774w)) {
                        i10 = i12 * 53;
                        iM23013b = ((String) C17763p0.f56985d.m22966i(j10, abstractC17774w)).hashCode();
                        i12 = iM23013b + i10;
                    }
                    break;
                case 60:
                    if (m22677t(i14, i13, abstractC17774w)) {
                        i10 = i12 * 53;
                        iM23013b = C17763p0.f56985d.m22966i(j10, abstractC17774w).hashCode();
                        i12 = iM23013b + i10;
                    }
                    break;
                case 61:
                    if (m22677t(i14, i13, abstractC17774w)) {
                        i10 = i12 * 53;
                        iM23013b = C17763p0.f56985d.m22966i(j10, abstractC17774w).hashCode();
                        i12 = iM23013b + i10;
                    }
                    break;
                case 62:
                    if (m22677t(i14, i13, abstractC17774w)) {
                        i10 = i12 * 53;
                        iM23013b = m22636C(j10, abstractC17774w);
                        i12 = iM23013b + i10;
                    }
                    break;
                case 63:
                    if (m22677t(i14, i13, abstractC17774w)) {
                        i10 = i12 * 53;
                        iM23013b = m22636C(j10, abstractC17774w);
                        i12 = iM23013b + i10;
                    }
                    break;
                case 64:
                    if (m22677t(i14, i13, abstractC17774w)) {
                        i10 = i12 * 53;
                        iM23013b = m22636C(j10, abstractC17774w);
                        i12 = iM23013b + i10;
                    }
                    break;
                case 65:
                    if (m22677t(i14, i13, abstractC17774w)) {
                        i10 = i12 * 53;
                        iM23013b = C17776y.m23013b(m22637D(j10, abstractC17774w));
                        i12 = iM23013b + i10;
                    }
                    break;
                case 66:
                    if (m22677t(i14, i13, abstractC17774w)) {
                        i10 = i12 * 53;
                        iM23013b = m22636C(j10, abstractC17774w);
                        i12 = iM23013b + i10;
                    }
                    break;
                case 67:
                    if (m22677t(i14, i13, abstractC17774w)) {
                        i10 = i12 * 53;
                        iM23013b = C17776y.m23013b(m22637D(j10, abstractC17774w));
                        i12 = iM23013b + i10;
                    }
                    break;
                case 68:
                    if (m22677t(i14, i13, abstractC17774w)) {
                        i10 = i12 * 53;
                        iM23013b = C17763p0.f56985d.m22966i(j10, abstractC17774w).hashCode();
                        i12 = iM23013b + i10;
                    }
                    break;
            }
        }
        int iHashCode2 = this.f56881n.mo22910g(abstractC17774w).hashCode() + (i12 * 53);
        if (!this.f56873f) {
            return iHashCode2;
        }
        return this.f56882o.mo22930c(abstractC17774w).f56996a.hashCode() + (iHashCode2 * 53);
    }

    /* JADX WARN: Code duplicated, block: B:184:0x059c  */
    /* JADX WARN: Code duplicated, block: B:19:0x006a  */
    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17743f0
    /* JADX INFO: renamed from: h */
    public final void mo22666h(T t9, InterfaceC17771t0 interfaceC17771t0) throws Throwable {
        Map.Entry entry;
        Throwable th2;
        int i10;
        Map.Entry entry2;
        Iterator it;
        C17754l c17754l = (C17754l) interfaceC17771t0;
        c17754l.getClass();
        InterfaceC17771t0.a aVar = InterfaceC17771t0.a.ASCENDING;
        InterfaceC17771t0.a aVar2 = InterfaceC17771t0.a.DESCENDING;
        int[] iArr = this.f56868a;
        AbstractC17762p<?> abstractC17762p = this.f56882o;
        boolean z10 = this.f56873f;
        AbstractC17755l0<?, ?> abstractC17755l0 = this.f56881n;
        Throwable th3 = null;
        int i11 = 1048575;
        if (aVar == aVar2) {
            abstractC17755l0.mo22921r(abstractC17755l0.mo22910g(t9), interfaceC17771t0);
            if (z10) {
                C17768s<T> c17768sMo22930c = abstractC17762p.mo22930c(t9);
                if (c17768sMo22930c.f56996a.isEmpty()) {
                    entry2 = null;
                } else {
                    boolean z11 = c17768sMo22930c.f56998c;
                    C17747h0 c17747h0 = c17768sMo22930c.f56996a;
                    if (z11) {
                        if (c17747h0.f56939g == null) {
                            c17747h0.f56939g = new C17749i0.b();
                        }
                        it = new C17708B.b(c17747h0.f56939g.iterator());
                    } else {
                        if (c17747h0.f56939g == null) {
                            c17747h0.f56939g = new C17749i0.b();
                        }
                        it = c17747h0.f56939g.iterator();
                    }
                    entry2 = (Map.Entry) it.next();
                }
            } else {
                entry2 = null;
            }
            for (int length = iArr.length - 3; length >= 0; length -= 3) {
                int iM22656S = m22656S(length);
                int i12 = iArr[length];
                if (entry2 != null) {
                    abstractC17762p.mo22928a(entry2);
                    if (i12 < 0) {
                        abstractC17762p.mo22937j(entry2);
                        throw null;
                    }
                }
                switch (m22639R(iM22656S)) {
                    case 0:
                        if (m22676s(length, t9)) {
                            c17754l.m22888c(i12, C17763p0.f56985d.mo22956e(iM22656S & 1048575, t9));
                        }
                        break;
                    case 1:
                        if (m22676s(length, t9)) {
                            c17754l.m22892g(C17763p0.f56985d.mo22957f(iM22656S & 1048575, t9), i12);
                        }
                        break;
                    case 2:
                        if (m22676s(length, t9)) {
                            c17754l.m22895j(i12, C17763p0.f56985d.m22965h(iM22656S & 1048575, t9));
                        }
                        break;
                    case 3:
                        if (m22676s(length, t9)) {
                            c17754l.m22903r(i12, C17763p0.f56985d.m22965h(iM22656S & 1048575, t9));
                        }
                        break;
                    case 4:
                        if (m22676s(length, t9)) {
                            c17754l.m22894i(i12, C17763p0.f56985d.m22964g(iM22656S & 1048575, t9));
                        }
                        break;
                    case 5:
                        if (m22676s(length, t9)) {
                            c17754l.m22891f(i12, C17763p0.f56985d.m22965h(iM22656S & 1048575, t9));
                        }
                        break;
                    case 6:
                        if (m22676s(length, t9)) {
                            c17754l.m22890e(i12, C17763p0.f56985d.m22964g(iM22656S & 1048575, t9));
                        }
                        break;
                    case 7:
                        if (m22676s(length, t9)) {
                            c17754l.m22886a(i12, C17763p0.f56985d.mo22954c(iM22656S & 1048575, t9));
                        }
                        break;
                    case 8:
                        if (m22676s(length, t9)) {
                            m22640V(i12, C17763p0.f56985d.m22966i(iM22656S & 1048575, t9), interfaceC17771t0);
                        }
                        break;
                    case 9:
                        if (m22676s(length, t9)) {
                            c17754l.m22896k(i12, C17763p0.f56985d.m22966i(iM22656S & 1048575, t9), m22673o(length));
                        }
                        break;
                    case 10:
                        if (m22676s(length, t9)) {
                            c17754l.m22887b(i12, (AbstractC17746h) C17763p0.f56985d.m22966i(iM22656S & 1048575, t9));
                        }
                        break;
                    case 11:
                        if (m22676s(length, t9)) {
                            c17754l.m22902q(i12, C17763p0.f56985d.m22964g(iM22656S & 1048575, t9));
                        }
                        break;
                    case 12:
                        if (m22676s(length, t9)) {
                            c17754l.m22889d(i12, C17763p0.f56985d.m22964g(iM22656S & 1048575, t9));
                        }
                        break;
                    case 13:
                        if (m22676s(length, t9)) {
                            c17754l.m22898m(i12, C17763p0.f56985d.m22964g(iM22656S & 1048575, t9));
                        }
                        break;
                    case 14:
                        if (m22676s(length, t9)) {
                            c17754l.m22899n(i12, C17763p0.f56985d.m22965h(iM22656S & 1048575, t9));
                        }
                        break;
                    case 15:
                        if (m22676s(length, t9)) {
                            c17754l.m22900o(i12, C17763p0.f56985d.m22964g(iM22656S & 1048575, t9));
                        }
                        break;
                    case 16:
                        if (m22676s(length, t9)) {
                            c17754l.m22901p(i12, C17763p0.f56985d.m22965h(iM22656S & 1048575, t9));
                        }
                        break;
                    case 17:
                        if (m22676s(length, t9)) {
                            c17754l.m22893h(i12, C17763p0.f56985d.m22966i(iM22656S & 1048575, t9), m22673o(length));
                        }
                        break;
                    case 18:
                        C17745g0.m22751D(iArr[length], (List) C17763p0.f56985d.m22966i(iM22656S & 1048575, t9), interfaceC17771t0, false);
                        break;
                    case 19:
                        C17745g0.m22755H(iArr[length], (List) C17763p0.f56985d.m22966i(iM22656S & 1048575, t9), interfaceC17771t0, false);
                        break;
                    case 20:
                        C17745g0.m22758K(iArr[length], (List) C17763p0.f56985d.m22966i(iM22656S & 1048575, t9), interfaceC17771t0, false);
                        break;
                    case 21:
                        C17745g0.m22766S(iArr[length], (List) C17763p0.f56985d.m22966i(iM22656S & 1048575, t9), interfaceC17771t0, false);
                        break;
                    case 22:
                        C17745g0.m22757J(iArr[length], (List) C17763p0.f56985d.m22966i(iM22656S & 1048575, t9), interfaceC17771t0, false);
                        break;
                    case 23:
                        C17745g0.m22754G(iArr[length], (List) C17763p0.f56985d.m22966i(iM22656S & 1048575, t9), interfaceC17771t0, false);
                        break;
                    case 24:
                        C17745g0.m22753F(iArr[length], (List) C17763p0.f56985d.m22966i(iM22656S & 1048575, t9), interfaceC17771t0, false);
                        break;
                    case 25:
                        C17745g0.m22749B(iArr[length], (List) C17763p0.f56985d.m22966i(iM22656S & 1048575, t9), interfaceC17771t0, false);
                        break;
                    case 26:
                        C17745g0.m22764Q(iArr[length], (List) C17763p0.f56985d.m22966i(iM22656S & 1048575, t9), interfaceC17771t0);
                        break;
                    case 27:
                        C17745g0.m22759L(iArr[length], (List) C17763p0.f56985d.m22966i(iM22656S & 1048575, t9), interfaceC17771t0, m22673o(length));
                        break;
                    case 28:
                        C17745g0.m22750C(iArr[length], (List) C17763p0.f56985d.m22966i(iM22656S & 1048575, t9), interfaceC17771t0);
                        break;
                    case 29:
                        C17745g0.m22765R(iArr[length], (List) C17763p0.f56985d.m22966i(iM22656S & 1048575, t9), interfaceC17771t0, false);
                        break;
                    case 30:
                        C17745g0.m22752E(iArr[length], (List) C17763p0.f56985d.m22966i(iM22656S & 1048575, t9), interfaceC17771t0, false);
                        break;
                    case 31:
                        C17745g0.m22760M(iArr[length], (List) C17763p0.f56985d.m22966i(iM22656S & 1048575, t9), interfaceC17771t0, false);
                        break;
                    case 32:
                        C17745g0.m22761N(iArr[length], (List) C17763p0.f56985d.m22966i(iM22656S & 1048575, t9), interfaceC17771t0, false);
                        break;
                    case 33:
                        C17745g0.m22762O(iArr[length], (List) C17763p0.f56985d.m22966i(iM22656S & 1048575, t9), interfaceC17771t0, false);
                        break;
                    case 34:
                        C17745g0.m22763P(iArr[length], (List) C17763p0.f56985d.m22966i(iM22656S & 1048575, t9), interfaceC17771t0, false);
                        break;
                    case 35:
                        C17745g0.m22751D(iArr[length], (List) C17763p0.f56985d.m22966i(iM22656S & 1048575, t9), interfaceC17771t0, true);
                        break;
                    case 36:
                        C17745g0.m22755H(iArr[length], (List) C17763p0.f56985d.m22966i(iM22656S & 1048575, t9), interfaceC17771t0, true);
                        break;
                    case 37:
                        C17745g0.m22758K(iArr[length], (List) C17763p0.f56985d.m22966i(iM22656S & 1048575, t9), interfaceC17771t0, true);
                        break;
                    case 38:
                        C17745g0.m22766S(iArr[length], (List) C17763p0.f56985d.m22966i(iM22656S & 1048575, t9), interfaceC17771t0, true);
                        break;
                    case 39:
                        C17745g0.m22757J(iArr[length], (List) C17763p0.f56985d.m22966i(iM22656S & 1048575, t9), interfaceC17771t0, true);
                        break;
                    case 40:
                        C17745g0.m22754G(iArr[length], (List) C17763p0.f56985d.m22966i(iM22656S & 1048575, t9), interfaceC17771t0, true);
                        break;
                    case 41:
                        C17745g0.m22753F(iArr[length], (List) C17763p0.f56985d.m22966i(iM22656S & 1048575, t9), interfaceC17771t0, true);
                        break;
                    case 42:
                        C17745g0.m22749B(iArr[length], (List) C17763p0.f56985d.m22966i(iM22656S & 1048575, t9), interfaceC17771t0, true);
                        break;
                    case 43:
                        C17745g0.m22765R(iArr[length], (List) C17763p0.f56985d.m22966i(iM22656S & 1048575, t9), interfaceC17771t0, true);
                        break;
                    case 44:
                        C17745g0.m22752E(iArr[length], (List) C17763p0.f56985d.m22966i(iM22656S & 1048575, t9), interfaceC17771t0, true);
                        break;
                    case 45:
                        C17745g0.m22760M(iArr[length], (List) C17763p0.f56985d.m22966i(iM22656S & 1048575, t9), interfaceC17771t0, true);
                        break;
                    case 46:
                        C17745g0.m22761N(iArr[length], (List) C17763p0.f56985d.m22966i(iM22656S & 1048575, t9), interfaceC17771t0, true);
                        break;
                    case 47:
                        C17745g0.m22762O(iArr[length], (List) C17763p0.f56985d.m22966i(iM22656S & 1048575, t9), interfaceC17771t0, true);
                        break;
                    case 48:
                        C17745g0.m22763P(iArr[length], (List) C17763p0.f56985d.m22966i(iM22656S & 1048575, t9), interfaceC17771t0, true);
                        break;
                    case 49:
                        C17745g0.m22756I(iArr[length], (List) C17763p0.f56985d.m22966i(iM22656S & 1048575, t9), interfaceC17771t0, m22673o(length));
                        break;
                    case 50:
                        m22658U(interfaceC17771t0, i12, C17763p0.f56985d.m22966i(iM22656S & 1048575, t9), length);
                        break;
                    case 51:
                        if (m22677t(i12, length, t9)) {
                            c17754l.m22888c(i12, ((Double) C17763p0.f56985d.m22966i(iM22656S & 1048575, t9)).doubleValue());
                        }
                        break;
                    case 52:
                        if (m22677t(i12, length, t9)) {
                            c17754l.m22892g(((Float) C17763p0.f56985d.m22966i(iM22656S & 1048575, t9)).floatValue(), i12);
                        }
                        break;
                    case 53:
                        if (m22677t(i12, length, t9)) {
                            c17754l.m22895j(i12, m22637D(iM22656S & 1048575, t9));
                        }
                        break;
                    case 54:
                        if (m22677t(i12, length, t9)) {
                            c17754l.m22903r(i12, m22637D(iM22656S & 1048575, t9));
                        }
                        break;
                    case 55:
                        if (m22677t(i12, length, t9)) {
                            c17754l.m22894i(i12, m22636C(iM22656S & 1048575, t9));
                        }
                        break;
                    case 56:
                        if (m22677t(i12, length, t9)) {
                            c17754l.m22891f(i12, m22637D(iM22656S & 1048575, t9));
                        }
                        break;
                    case 57:
                        if (m22677t(i12, length, t9)) {
                            c17754l.m22890e(i12, m22636C(iM22656S & 1048575, t9));
                        }
                        break;
                    case 58:
                        if (m22677t(i12, length, t9)) {
                            c17754l.m22886a(i12, ((Boolean) C17763p0.f56985d.m22966i(iM22656S & 1048575, t9)).booleanValue());
                        }
                        break;
                    case 59:
                        if (m22677t(i12, length, t9)) {
                            m22640V(i12, C17763p0.f56985d.m22966i(iM22656S & 1048575, t9), interfaceC17771t0);
                        }
                        break;
                    case 60:
                        if (m22677t(i12, length, t9)) {
                            c17754l.m22896k(i12, C17763p0.f56985d.m22966i(iM22656S & 1048575, t9), m22673o(length));
                        }
                        break;
                    case 61:
                        if (m22677t(i12, length, t9)) {
                            c17754l.m22887b(i12, (AbstractC17746h) C17763p0.f56985d.m22966i(iM22656S & 1048575, t9));
                        }
                        break;
                    case 62:
                        if (m22677t(i12, length, t9)) {
                            c17754l.m22902q(i12, m22636C(iM22656S & 1048575, t9));
                        }
                        break;
                    case 63:
                        if (m22677t(i12, length, t9)) {
                            c17754l.m22889d(i12, m22636C(iM22656S & 1048575, t9));
                        }
                        break;
                    case 64:
                        if (m22677t(i12, length, t9)) {
                            c17754l.m22898m(i12, m22636C(iM22656S & 1048575, t9));
                        }
                        break;
                    case 65:
                        if (m22677t(i12, length, t9)) {
                            c17754l.m22899n(i12, m22637D(iM22656S & 1048575, t9));
                        }
                        break;
                    case 66:
                        if (m22677t(i12, length, t9)) {
                            c17754l.m22900o(i12, m22636C(iM22656S & 1048575, t9));
                        }
                        break;
                    case 67:
                        if (m22677t(i12, length, t9)) {
                            c17754l.m22901p(i12, m22637D(iM22656S & 1048575, t9));
                        }
                        break;
                    case 68:
                        if (m22677t(i12, length, t9)) {
                            c17754l.m22893h(i12, C17763p0.f56985d.m22966i(iM22656S & 1048575, t9), m22673o(length));
                        }
                        break;
                }
            }
            if (entry2 == null) {
                return;
            }
            abstractC17762p.mo22937j(entry2);
            throw null;
        }
        if (!this.f56875h) {
            m22657T(t9, interfaceC17771t0);
            return;
        }
        if (z10) {
            C17768s<T> c17768sMo22930c2 = abstractC17762p.mo22930c(t9);
            if (c17768sMo22930c2.f56996a.isEmpty()) {
                entry = null;
            } else {
                entry = (Map.Entry) c17768sMo22930c2.m22990f().next();
            }
        } else {
            entry = null;
        }
        int length2 = iArr.length;
        int i13 = 0;
        while (i13 < length2) {
            int iM22656S2 = m22656S(i13);
            int i14 = iArr[i13];
            if (entry != null) {
                abstractC17762p.mo22928a(entry);
                if (i14 >= 0) {
                    abstractC17762p.mo22937j(entry);
                    throw th3;
                }
            }
            switch (m22639R(iM22656S2)) {
                case 0:
                    th2 = th3;
                    i10 = i11;
                    if (m22676s(i13, t9)) {
                        c17754l.m22888c(i14, C17763p0.f56985d.mo22956e(iM22656S2 & i10, t9));
                        continue;
                    }
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 1:
                    th2 = th3;
                    i10 = i11;
                    if (m22676s(i13, t9)) {
                        c17754l.m22892g(C17763p0.f56985d.mo22957f(iM22656S2 & i10, t9), i14);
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
                    if (m22676s(i13, t9)) {
                        c17754l.m22895j(i14, C17763p0.f56985d.m22965h(iM22656S2 & i10, t9));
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
                    if (m22676s(i13, t9)) {
                        c17754l.m22903r(i14, C17763p0.f56985d.m22965h(iM22656S2 & i10, t9));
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
                    if (m22676s(i13, t9)) {
                        c17754l.m22894i(i14, C17763p0.f56985d.m22964g(iM22656S2 & i10, t9));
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
                    if (m22676s(i13, t9)) {
                        c17754l.m22891f(i14, C17763p0.f56985d.m22965h(iM22656S2 & i10, t9));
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
                    if (m22676s(i13, t9)) {
                        c17754l.m22890e(i14, C17763p0.f56985d.m22964g(iM22656S2 & i10, t9));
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
                    if (m22676s(i13, t9)) {
                        c17754l.m22886a(i14, C17763p0.f56985d.mo22954c(iM22656S2 & i10, t9));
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
                    if (m22676s(i13, t9)) {
                        m22640V(i14, C17763p0.f56985d.m22966i(iM22656S2 & i10, t9), interfaceC17771t0);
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
                    if (m22676s(i13, t9)) {
                        c17754l.m22896k(i14, C17763p0.f56985d.m22966i(iM22656S2 & i10, t9), m22673o(i13));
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
                    if (m22676s(i13, t9)) {
                        c17754l.m22887b(i14, (AbstractC17746h) C17763p0.f56985d.m22966i(iM22656S2 & i10, t9));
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
                    if (m22676s(i13, t9)) {
                        c17754l.m22902q(i14, C17763p0.f56985d.m22964g(iM22656S2 & i10, t9));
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
                    if (m22676s(i13, t9)) {
                        c17754l.m22889d(i14, C17763p0.f56985d.m22964g(iM22656S2 & i10, t9));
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
                    if (m22676s(i13, t9)) {
                        c17754l.m22898m(i14, C17763p0.f56985d.m22964g(iM22656S2 & i10, t9));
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
                    if (m22676s(i13, t9)) {
                        c17754l.m22899n(i14, C17763p0.f56985d.m22965h(iM22656S2 & i10, t9));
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
                    if (m22676s(i13, t9)) {
                        c17754l.m22900o(i14, C17763p0.f56985d.m22964g(iM22656S2 & i10, t9));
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
                    if (m22676s(i13, t9)) {
                        c17754l.m22901p(i14, C17763p0.f56985d.m22965h(iM22656S2 & i10, t9));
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
                    if (m22676s(i13, t9)) {
                        c17754l.m22893h(i14, C17763p0.f56985d.m22966i(iM22656S2 & i10, t9), m22673o(i13));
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
                    C17745g0.m22751D(iArr[i13], (List) C17763p0.f56985d.m22966i(iM22656S2 & i10, t9), interfaceC17771t0, false);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 19:
                    th2 = th3;
                    i10 = i11;
                    C17745g0.m22755H(iArr[i13], (List) C17763p0.f56985d.m22966i(iM22656S2 & i10, t9), interfaceC17771t0, false);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 20:
                    th2 = th3;
                    i10 = i11;
                    C17745g0.m22758K(iArr[i13], (List) C17763p0.f56985d.m22966i(iM22656S2 & i10, t9), interfaceC17771t0, false);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 21:
                    th2 = th3;
                    i10 = i11;
                    C17745g0.m22766S(iArr[i13], (List) C17763p0.f56985d.m22966i(iM22656S2 & i10, t9), interfaceC17771t0, false);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 22:
                    th2 = th3;
                    i10 = i11;
                    C17745g0.m22757J(iArr[i13], (List) C17763p0.f56985d.m22966i(iM22656S2 & i10, t9), interfaceC17771t0, false);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 23:
                    th2 = th3;
                    i10 = i11;
                    C17745g0.m22754G(iArr[i13], (List) C17763p0.f56985d.m22966i(iM22656S2 & i10, t9), interfaceC17771t0, false);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 24:
                    th2 = th3;
                    i10 = i11;
                    C17745g0.m22753F(iArr[i13], (List) C17763p0.f56985d.m22966i(iM22656S2 & i10, t9), interfaceC17771t0, false);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 25:
                    th2 = th3;
                    i10 = i11;
                    C17745g0.m22749B(iArr[i13], (List) C17763p0.f56985d.m22966i(iM22656S2 & i10, t9), interfaceC17771t0, false);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 26:
                    th2 = th3;
                    i10 = i11;
                    C17745g0.m22764Q(iArr[i13], (List) C17763p0.f56985d.m22966i(iM22656S2 & i10, t9), interfaceC17771t0);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 27:
                    th2 = th3;
                    i10 = i11;
                    C17745g0.m22759L(iArr[i13], (List) C17763p0.f56985d.m22966i(iM22656S2 & i10, t9), interfaceC17771t0, m22673o(i13));
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 28:
                    th2 = th3;
                    i10 = i11;
                    C17745g0.m22750C(iArr[i13], (List) C17763p0.f56985d.m22966i(iM22656S2 & i10, t9), interfaceC17771t0);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 29:
                    th2 = th3;
                    i10 = i11;
                    C17745g0.m22765R(iArr[i13], (List) C17763p0.f56985d.m22966i(iM22656S2 & i10, t9), interfaceC17771t0, false);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 30:
                    th2 = th3;
                    i10 = i11;
                    C17745g0.m22752E(iArr[i13], (List) C17763p0.f56985d.m22966i(iM22656S2 & i10, t9), interfaceC17771t0, false);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 31:
                    th2 = th3;
                    i10 = i11;
                    C17745g0.m22760M(iArr[i13], (List) C17763p0.f56985d.m22966i(iM22656S2 & i10, t9), interfaceC17771t0, false);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 32:
                    th2 = th3;
                    i10 = i11;
                    C17745g0.m22761N(iArr[i13], (List) C17763p0.f56985d.m22966i(iM22656S2 & i10, t9), interfaceC17771t0, false);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 33:
                    th2 = th3;
                    i10 = i11;
                    C17745g0.m22762O(iArr[i13], (List) C17763p0.f56985d.m22966i(iM22656S2 & i10, t9), interfaceC17771t0, false);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 34:
                    th2 = th3;
                    i10 = i11;
                    C17745g0.m22763P(iArr[i13], (List) C17763p0.f56985d.m22966i(iM22656S2 & i10, t9), interfaceC17771t0, false);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 35:
                    th2 = th3;
                    i10 = i11;
                    C17745g0.m22751D(iArr[i13], (List) C17763p0.f56985d.m22966i(iM22656S2 & i10, t9), interfaceC17771t0, true);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 36:
                    th2 = th3;
                    i10 = i11;
                    C17745g0.m22755H(iArr[i13], (List) C17763p0.f56985d.m22966i(iM22656S2 & i10, t9), interfaceC17771t0, true);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 37:
                    th2 = th3;
                    i10 = i11;
                    C17745g0.m22758K(iArr[i13], (List) C17763p0.f56985d.m22966i(iM22656S2 & i10, t9), interfaceC17771t0, true);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 38:
                    th2 = th3;
                    i10 = i11;
                    C17745g0.m22766S(iArr[i13], (List) C17763p0.f56985d.m22966i(iM22656S2 & i10, t9), interfaceC17771t0, true);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 39:
                    th2 = th3;
                    i10 = i11;
                    C17745g0.m22757J(iArr[i13], (List) C17763p0.f56985d.m22966i(iM22656S2 & i10, t9), interfaceC17771t0, true);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 40:
                    th2 = th3;
                    i10 = i11;
                    C17745g0.m22754G(iArr[i13], (List) C17763p0.f56985d.m22966i(iM22656S2 & i10, t9), interfaceC17771t0, true);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 41:
                    th2 = th3;
                    i10 = i11;
                    C17745g0.m22753F(iArr[i13], (List) C17763p0.f56985d.m22966i(iM22656S2 & i10, t9), interfaceC17771t0, true);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 42:
                    th2 = th3;
                    i10 = i11;
                    C17745g0.m22749B(iArr[i13], (List) C17763p0.f56985d.m22966i(iM22656S2 & i10, t9), interfaceC17771t0, true);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 43:
                    th2 = th3;
                    i10 = i11;
                    C17745g0.m22765R(iArr[i13], (List) C17763p0.f56985d.m22966i(iM22656S2 & i10, t9), interfaceC17771t0, true);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 44:
                    th2 = th3;
                    i10 = i11;
                    C17745g0.m22752E(iArr[i13], (List) C17763p0.f56985d.m22966i(iM22656S2 & i10, t9), interfaceC17771t0, true);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 45:
                    th2 = th3;
                    i10 = i11;
                    C17745g0.m22760M(iArr[i13], (List) C17763p0.f56985d.m22966i(iM22656S2 & i10, t9), interfaceC17771t0, true);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 46:
                    th2 = th3;
                    i10 = i11;
                    C17745g0.m22761N(iArr[i13], (List) C17763p0.f56985d.m22966i(iM22656S2 & i10, t9), interfaceC17771t0, true);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 47:
                    th2 = th3;
                    i10 = i11;
                    C17745g0.m22762O(iArr[i13], (List) C17763p0.f56985d.m22966i(iM22656S2 & i10, t9), interfaceC17771t0, true);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 48:
                    th2 = th3;
                    i10 = i11;
                    C17745g0.m22763P(iArr[i13], (List) C17763p0.f56985d.m22966i(iM22656S2 & i10, t9), interfaceC17771t0, true);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 49:
                    th2 = th3;
                    i10 = i11;
                    C17745g0.m22756I(iArr[i13], (List) C17763p0.f56985d.m22966i(iM22656S2 & i10, t9), interfaceC17771t0, m22673o(i13));
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 50:
                    th2 = th3;
                    i10 = i11;
                    m22658U(interfaceC17771t0, i14, C17763p0.f56985d.m22966i(iM22656S2 & i10, t9), i13);
                    continue;
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 51:
                    th2 = th3;
                    i10 = i11;
                    if (m22677t(i14, i13, t9)) {
                        c17754l.m22888c(i14, ((Double) C17763p0.f56985d.m22966i(iM22656S2 & i10, t9)).doubleValue());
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
                    if (m22677t(i14, i13, t9)) {
                        c17754l.m22892g(((Float) C17763p0.f56985d.m22966i(iM22656S2 & i10, t9)).floatValue(), i14);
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
                    if (m22677t(i14, i13, t9)) {
                        c17754l.m22895j(i14, m22637D(iM22656S2 & i10, t9));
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
                    if (m22677t(i14, i13, t9)) {
                        c17754l.m22903r(i14, m22637D(iM22656S2 & i10, t9));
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
                    if (m22677t(i14, i13, t9)) {
                        c17754l.m22894i(i14, m22636C(iM22656S2 & i10, t9));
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
                    if (m22677t(i14, i13, t9)) {
                        c17754l.m22891f(i14, m22637D(iM22656S2 & i10, t9));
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
                    if (m22677t(i14, i13, t9)) {
                        c17754l.m22890e(i14, m22636C(iM22656S2 & i10, t9));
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
                    if (m22677t(i14, i13, t9)) {
                        c17754l.m22886a(i14, ((Boolean) C17763p0.f56985d.m22966i(iM22656S2 & i10, t9)).booleanValue());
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
                    if (m22677t(i14, i13, t9)) {
                        m22640V(i14, C17763p0.f56985d.m22966i(iM22656S2 & i10, t9), interfaceC17771t0);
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
                    if (m22677t(i14, i13, t9)) {
                        c17754l.m22896k(i14, C17763p0.f56985d.m22966i(iM22656S2 & i10, t9), m22673o(i13));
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
                    if (m22677t(i14, i13, t9)) {
                        c17754l.m22887b(i14, (AbstractC17746h) C17763p0.f56985d.m22966i(iM22656S2 & i10, t9));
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
                    if (m22677t(i14, i13, t9)) {
                        c17754l.m22902q(i14, m22636C(iM22656S2 & i10, t9));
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
                    if (m22677t(i14, i13, t9)) {
                        c17754l.m22889d(i14, m22636C(iM22656S2 & i10, t9));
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
                    if (m22677t(i14, i13, t9)) {
                        c17754l.m22898m(i14, m22636C(iM22656S2 & i10, t9));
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
                    if (m22677t(i14, i13, t9)) {
                        c17754l.m22899n(i14, m22637D(iM22656S2 & i10, t9));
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
                    if (m22677t(i14, i13, t9)) {
                        c17754l.m22900o(i14, m22636C(iM22656S2 & i10, t9));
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
                    if (m22677t(i14, i13, t9)) {
                        c17754l.m22901p(i14, m22637D(iM22656S2 & i10, t9));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    th3 = th2;
                    i11 = i10;
                    break;
                case 68:
                    if (m22677t(i14, i13, t9)) {
                        th2 = th3;
                        i10 = i11;
                        c17754l.m22893h(i14, C17763p0.f56985d.m22966i(iM22656S2 & i11, t9), m22673o(i13));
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
            abstractC17762p.mo22937j(entry);
            throw th4;
        }
        abstractC17755l0.mo22921r(abstractC17755l0.mo22910g(t9), interfaceC17771t0);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17743f0
    /* JADX INFO: renamed from: i */
    public final int mo22667i(AbstractC17732a abstractC17732a) {
        return this.f56875h ? m22675r(abstractC17732a) : m22674q(abstractC17732a);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x001f  */
    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17743f0
    /* JADX INFO: renamed from: j */
    public final void mo22668j(AbstractC17774w abstractC17774w, AbstractC17774w abstractC17774w2) {
        AbstractC17774w abstractC17774w3;
        abstractC17774w2.getClass();
        int i10 = 0;
        while (true) {
            int[] iArr = this.f56868a;
            if (i10 >= iArr.length) {
                AbstractC17774w abstractC17774w4 = abstractC17774w;
                Class<?> cls = C17745g0.f56912a;
                AbstractC17755l0<?, ?> abstractC17755l0 = this.f56881n;
                abstractC17755l0.mo22918o(abstractC17774w4, abstractC17755l0.mo22914k(abstractC17755l0.mo22910g(abstractC17774w4), abstractC17755l0.mo22910g(abstractC17774w2)));
                if (this.f56873f) {
                    C17745g0.m22791y(this.f56882o, abstractC17774w4, abstractC17774w2);
                    return;
                }
                return;
            }
            int iM22656S = m22656S(i10);
            long j10 = 1048575 & iM22656S;
            int i11 = iArr[i10];
            switch (m22639R(iM22656S)) {
                case 0:
                    if (!m22676s(i10, abstractC17774w2)) {
                        abstractC17774w3 = abstractC17774w;
                    } else {
                        C17763p0.e eVar = C17763p0.f56985d;
                        abstractC17774w3 = abstractC17774w;
                        eVar.mo22960m(abstractC17774w3, j10, eVar.mo22956e(j10, abstractC17774w2));
                        m22653O(i10, abstractC17774w3);
                    }
                    break;
                case 1:
                    if (m22676s(i10, abstractC17774w2)) {
                        C17763p0.e eVar2 = C17763p0.f56985d;
                        eVar2.mo22961n(abstractC17774w, j10, eVar2.mo22957f(j10, abstractC17774w2));
                        m22653O(i10, abstractC17774w);
                    }
                    abstractC17774w3 = abstractC17774w;
                    break;
                case 2:
                    if (m22676s(i10, abstractC17774w2)) {
                        C17763p0.m22951n(abstractC17774w, j10, C17763p0.f56985d.m22965h(j10, abstractC17774w2));
                        m22653O(i10, abstractC17774w);
                    }
                    abstractC17774w3 = abstractC17774w;
                    break;
                case 3:
                    if (m22676s(i10, abstractC17774w2)) {
                        C17763p0.m22951n(abstractC17774w, j10, C17763p0.f56985d.m22965h(j10, abstractC17774w2));
                        m22653O(i10, abstractC17774w);
                    }
                    abstractC17774w3 = abstractC17774w;
                    break;
                case 4:
                    if (m22676s(i10, abstractC17774w2)) {
                        C17763p0.m22950m(C17763p0.f56985d.m22964g(j10, abstractC17774w2), j10, abstractC17774w);
                        m22653O(i10, abstractC17774w);
                    }
                    abstractC17774w3 = abstractC17774w;
                    break;
                case 5:
                    if (m22676s(i10, abstractC17774w2)) {
                        C17763p0.m22951n(abstractC17774w, j10, C17763p0.f56985d.m22965h(j10, abstractC17774w2));
                        m22653O(i10, abstractC17774w);
                    }
                    abstractC17774w3 = abstractC17774w;
                    break;
                case 6:
                    if (m22676s(i10, abstractC17774w2)) {
                        C17763p0.m22950m(C17763p0.f56985d.m22964g(j10, abstractC17774w2), j10, abstractC17774w);
                        m22653O(i10, abstractC17774w);
                    }
                    abstractC17774w3 = abstractC17774w;
                    break;
                case 7:
                    if (m22676s(i10, abstractC17774w2)) {
                        C17763p0.e eVar3 = C17763p0.f56985d;
                        eVar3.mo22958k(eVar3.mo22954c(j10, abstractC17774w2), j10, abstractC17774w);
                        m22653O(i10, abstractC17774w);
                    }
                    abstractC17774w3 = abstractC17774w;
                    break;
                case 8:
                    if (m22676s(i10, abstractC17774w2)) {
                        C17763p0.m22952o(j10, abstractC17774w, C17763p0.f56985d.m22966i(j10, abstractC17774w2));
                        m22653O(i10, abstractC17774w);
                    }
                    abstractC17774w3 = abstractC17774w;
                    break;
                case 9:
                    m22680x(abstractC17774w, abstractC17774w2, i10);
                    abstractC17774w3 = abstractC17774w;
                    break;
                case 10:
                    if (m22676s(i10, abstractC17774w2)) {
                        C17763p0.m22952o(j10, abstractC17774w, C17763p0.f56985d.m22966i(j10, abstractC17774w2));
                        m22653O(i10, abstractC17774w);
                    }
                    abstractC17774w3 = abstractC17774w;
                    break;
                case 11:
                    if (m22676s(i10, abstractC17774w2)) {
                        C17763p0.m22950m(C17763p0.f56985d.m22964g(j10, abstractC17774w2), j10, abstractC17774w);
                        m22653O(i10, abstractC17774w);
                    }
                    abstractC17774w3 = abstractC17774w;
                    break;
                case 12:
                    if (m22676s(i10, abstractC17774w2)) {
                        C17763p0.m22950m(C17763p0.f56985d.m22964g(j10, abstractC17774w2), j10, abstractC17774w);
                        m22653O(i10, abstractC17774w);
                    }
                    abstractC17774w3 = abstractC17774w;
                    break;
                case 13:
                    if (m22676s(i10, abstractC17774w2)) {
                        C17763p0.m22950m(C17763p0.f56985d.m22964g(j10, abstractC17774w2), j10, abstractC17774w);
                        m22653O(i10, abstractC17774w);
                    }
                    abstractC17774w3 = abstractC17774w;
                    break;
                case 14:
                    if (m22676s(i10, abstractC17774w2)) {
                        C17763p0.m22951n(abstractC17774w, j10, C17763p0.f56985d.m22965h(j10, abstractC17774w2));
                        m22653O(i10, abstractC17774w);
                    }
                    abstractC17774w3 = abstractC17774w;
                    break;
                case 15:
                    if (m22676s(i10, abstractC17774w2)) {
                        C17763p0.m22950m(C17763p0.f56985d.m22964g(j10, abstractC17774w2), j10, abstractC17774w);
                        m22653O(i10, abstractC17774w);
                    }
                    abstractC17774w3 = abstractC17774w;
                    break;
                case 16:
                    if (m22676s(i10, abstractC17774w2)) {
                        C17763p0.m22951n(abstractC17774w, j10, C17763p0.f56985d.m22965h(j10, abstractC17774w2));
                        m22653O(i10, abstractC17774w);
                    }
                    abstractC17774w3 = abstractC17774w;
                    break;
                case 17:
                    m22680x(abstractC17774w, abstractC17774w2, i10);
                    abstractC17774w3 = abstractC17774w;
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
                    this.f56880m.mo22607b(abstractC17774w, abstractC17774w2, j10);
                    abstractC17774w3 = abstractC17774w;
                    break;
                case 50:
                    Class<?> cls2 = C17745g0.f56912a;
                    C17763p0.e eVar4 = C17763p0.f56985d;
                    C17763p0.m22952o(j10, abstractC17774w, this.f56883p.mo22616a(eVar4.m22966i(j10, abstractC17774w), eVar4.m22966i(j10, abstractC17774w2)));
                    abstractC17774w3 = abstractC17774w;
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
                    if (m22677t(i11, i10, abstractC17774w2)) {
                        C17763p0.m22952o(j10, abstractC17774w, C17763p0.f56985d.m22966i(j10, abstractC17774w2));
                        m22654P(i11, i10, abstractC17774w);
                    }
                    abstractC17774w3 = abstractC17774w;
                    break;
                case 60:
                    m22681y(abstractC17774w, abstractC17774w2, i10);
                    abstractC17774w3 = abstractC17774w;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (m22677t(i11, i10, abstractC17774w2)) {
                        C17763p0.m22952o(j10, abstractC17774w, C17763p0.f56985d.m22966i(j10, abstractC17774w2));
                        m22654P(i11, i10, abstractC17774w);
                    }
                    abstractC17774w3 = abstractC17774w;
                    break;
                case 68:
                    m22681y(abstractC17774w, abstractC17774w2, i10);
                    abstractC17774w3 = abstractC17774w;
                    break;
                default:
                    abstractC17774w3 = abstractC17774w;
                    break;
            }
            i10 += 3;
            abstractC17774w = abstractC17774w3;
        }
    }

    /* JADX INFO: renamed from: k */
    public final boolean m22669k(AbstractC17774w abstractC17774w, AbstractC17774w abstractC17774w2, int i10) {
        return m22676s(i10, abstractC17774w) == m22676s(i10, abstractC17774w2);
    }

    /* JADX INFO: renamed from: l */
    public final void m22670l(Object obj, int i10, Object obj2, AbstractC17755l0 abstractC17755l0) {
        C17776y.c cVarM22671m;
        int i11 = this.f56868a[i10];
        Object objM22966i = C17763p0.f56985d.m22966i(m22656S(i10) & 1048575, obj);
        if (objM22966i == null || (cVarM22671m = m22671m(i10)) == null) {
            return;
        }
        InterfaceC17717K interfaceC17717K = this.f56883p;
        C17716J c17716jMo22618c = interfaceC17717K.mo22618c(objM22966i);
        interfaceC17717K.mo22617b(m22672n(i10));
        for (Map.Entry entry : c17716jMo22618c.entrySet()) {
            ((Integer) entry.getValue()).getClass();
            if (!cVarM22671m.m23015a()) {
                if (obj2 == null) {
                    abstractC17755l0.mo22916m();
                }
                entry.getKey();
                entry.getValue();
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final C17776y.c m22671m(int i10) {
        return (C17776y.c) this.f56869b[C2462J.m3877b(i10, 3, 2, 1)];
    }

    /* JADX INFO: renamed from: n */
    public final Object m22672n(int i10) {
        return this.f56869b[(i10 / 3) * 2];
    }

    /* JADX INFO: renamed from: o */
    public final InterfaceC17743f0 m22673o(int i10) {
        int i11 = (i10 / 3) * 2;
        Object[] objArr = this.f56869b;
        InterfaceC17743f0 interfaceC17743f0 = (InterfaceC17743f0) objArr[i11];
        if (interfaceC17743f0 != null) {
            return interfaceC17743f0;
        }
        InterfaceC17743f0<T> interfaceC17743f0M22687a = C17735b0.f56890c.m22687a((Class) objArr[i11 + 1]);
        objArr[i11] = interfaceC17743f0M22687a;
        return interfaceC17743f0M22687a;
    }

    /* JADX INFO: renamed from: q */
    public final int m22674q(AbstractC17732a abstractC17732a) {
        int i10;
        int iM22865q1;
        int iM22868u1;
        int iM22865q2;
        int iM22862m1;
        int iM22860k1;
        int iM22865q3;
        int iM22864o1;
        int iM22857h1;
        int iM22865q4;
        int iM22861l1;
        Unsafe unsafe = f56867r;
        int i11 = -1;
        int i12 = 0;
        int iM131a = 0;
        int i13 = 0;
        while (true) {
            int[] iArr = this.f56868a;
            if (i12 < iArr.length) {
                int iM22656S = m22656S(i12);
                int i14 = iArr[i12];
                int iM22639R = m22639R(iM22656S);
                if (iM22639R <= 17) {
                    int i15 = iArr[i12 + 2];
                    int i16 = i15 & 1048575;
                    i10 = 1 << (i15 >>> 20);
                    if (i16 != i11) {
                        i13 = unsafe.getInt(abstractC17732a, i16);
                        i11 = i16;
                    }
                } else {
                    i10 = 0;
                }
                long j10 = iM22656S & 1048575;
                switch (iM22639R) {
                    case 0:
                        if ((i10 & i13) != 0) {
                            iM131a = C0051f.m131a(i14, 8, iM131a);
                        }
                        break;
                    case 1:
                        if ((i13 & i10) != 0) {
                            iM131a = C0051f.m131a(i14, 4, iM131a);
                        }
                        break;
                    case 2:
                        if ((i13 & i10) != 0) {
                            long j11 = unsafe.getLong(abstractC17732a, j10);
                            iM22865q1 = AbstractC17752k.m22865q1(i14);
                            iM22868u1 = AbstractC17752k.m22868u1(j11);
                            iM22865q4 = iM22868u1 + iM22865q1;
                            iM131a += iM22865q4;
                        }
                        break;
                    case 3:
                        if ((i13 & i10) != 0) {
                            long j12 = unsafe.getLong(abstractC17732a, j10);
                            iM22865q1 = AbstractC17752k.m22865q1(i14);
                            iM22868u1 = AbstractC17752k.m22868u1(j12);
                            iM22865q4 = iM22868u1 + iM22865q1;
                            iM131a += iM22865q4;
                        }
                        break;
                    case 4:
                        if ((i13 & i10) != 0) {
                            int i17 = unsafe.getInt(abstractC17732a, j10);
                            iM22865q2 = AbstractC17752k.m22865q1(i14);
                            iM22862m1 = AbstractC17752k.m22862m1(i17);
                            iM22860k1 = iM22862m1 + iM22865q2;
                            iM131a += iM22860k1;
                        }
                        break;
                    case 5:
                        if ((i13 & i10) != 0) {
                            iM22860k1 = AbstractC17752k.m22860k1(i14);
                            iM131a += iM22860k1;
                        }
                        break;
                    case 6:
                        if ((i13 & i10) != 0) {
                            iM22860k1 = AbstractC17752k.m22859j1(i14);
                            iM131a += iM22860k1;
                        }
                        break;
                    case 7:
                        if ((i13 & i10) != 0) {
                            iM131a = C0051f.m131a(i14, 1, iM131a);
                        }
                        break;
                    case 8:
                        if ((i13 & i10) != 0) {
                            Object object = unsafe.getObject(abstractC17732a, j10);
                            if (object instanceof AbstractC17746h) {
                                iM22857h1 = AbstractC17752k.m22857h1(i14, (AbstractC17746h) object);
                            } else {
                                iM22865q3 = AbstractC17752k.m22865q1(i14);
                                iM22864o1 = AbstractC17752k.m22864o1((String) object);
                                iM22857h1 = iM22864o1 + iM22865q3;
                            }
                            iM131a = iM22857h1 + iM131a;
                        }
                        break;
                    case 9:
                        if ((i13 & i10) != 0) {
                            iM22860k1 = C17745g0.m22778l(i14, unsafe.getObject(abstractC17732a, j10), m22673o(i12));
                            iM131a += iM22860k1;
                        }
                        break;
                    case 10:
                        if ((i13 & i10) != 0) {
                            iM22860k1 = AbstractC17752k.m22857h1(i14, (AbstractC17746h) unsafe.getObject(abstractC17732a, j10));
                            iM131a += iM22860k1;
                        }
                        break;
                    case 11:
                        if ((i13 & i10) != 0) {
                            iM22860k1 = AbstractC17752k.m22866r1(i14, unsafe.getInt(abstractC17732a, j10));
                            iM131a += iM22860k1;
                        }
                        break;
                    case 12:
                        if ((i13 & i10) != 0) {
                            int i18 = unsafe.getInt(abstractC17732a, j10);
                            iM22865q2 = AbstractC17752k.m22865q1(i14);
                            iM22862m1 = AbstractC17752k.m22862m1(i18);
                            iM22860k1 = iM22862m1 + iM22865q2;
                            iM131a += iM22860k1;
                        }
                        break;
                    case 13:
                        if ((i13 & i10) != 0) {
                            iM131a = C0051f.m131a(i14, 4, iM131a);
                        }
                        break;
                    case 14:
                        if ((i10 & i13) != 0) {
                            iM131a = C0051f.m131a(i14, 8, iM131a);
                        }
                        break;
                    case 15:
                        if ((i13 & i10) != 0) {
                            int i19 = unsafe.getInt(abstractC17732a, j10);
                            iM22865q2 = AbstractC17752k.m22865q1(i14);
                            iM22862m1 = AbstractC17752k.m22867t1((i19 >> 31) ^ (i19 << 1));
                            iM22860k1 = iM22862m1 + iM22865q2;
                            iM131a += iM22860k1;
                        }
                        break;
                    case 16:
                        if ((i13 & i10) != 0) {
                            long j13 = unsafe.getLong(abstractC17732a, j10);
                            iM22865q1 = AbstractC17752k.m22865q1(i14);
                            iM22868u1 = AbstractC17752k.m22868u1((j13 >> 63) ^ (j13 << 1));
                            iM22865q4 = iM22868u1 + iM22865q1;
                            iM131a += iM22865q4;
                        }
                        break;
                    case 17:
                        if ((i13 & i10) != 0) {
                            iM22860k1 = AbstractC17752k.m22861l1(i14, (InterfaceC17722P) unsafe.getObject(abstractC17732a, j10), m22673o(i12));
                            iM131a += iM22860k1;
                        }
                        break;
                    case 18:
                        iM22860k1 = C17745g0.m22772f(i14, (List) unsafe.getObject(abstractC17732a, j10));
                        iM131a += iM22860k1;
                        break;
                    case 19:
                        iM22860k1 = C17745g0.m22770d(i14, (List) unsafe.getObject(abstractC17732a, j10));
                        iM131a += iM22860k1;
                        break;
                    case 20:
                        iM22860k1 = C17745g0.m22776j(i14, (List) unsafe.getObject(abstractC17732a, j10));
                        iM131a += iM22860k1;
                        break;
                    case 21:
                        iM22860k1 = C17745g0.m22787u(i14, (List) unsafe.getObject(abstractC17732a, j10));
                        iM131a += iM22860k1;
                        break;
                    case 22:
                        iM22860k1 = C17745g0.m22774h(i14, (List) unsafe.getObject(abstractC17732a, j10));
                        iM131a += iM22860k1;
                        break;
                    case 23:
                        iM22860k1 = C17745g0.m22772f(i14, (List) unsafe.getObject(abstractC17732a, j10));
                        iM131a += iM22860k1;
                        break;
                    case 24:
                        iM22860k1 = C17745g0.m22770d(i14, (List) unsafe.getObject(abstractC17732a, j10));
                        iM131a += iM22860k1;
                        break;
                    case 25:
                        List list = (List) unsafe.getObject(abstractC17732a, j10);
                        Class<?> cls = C17745g0.f56912a;
                        int size = list.size();
                        iM22865q4 = size == 0 ? 0 : (AbstractC17752k.m22865q1(i14) + 1) * size;
                        iM131a += iM22865q4;
                        break;
                    case 26:
                        iM22860k1 = C17745g0.m22784r(i14, (List) unsafe.getObject(abstractC17732a, j10));
                        iM131a += iM22860k1;
                        break;
                    case 27:
                        iM22860k1 = C17745g0.m22779m(i14, (List) unsafe.getObject(abstractC17732a, j10), m22673o(i12));
                        iM131a += iM22860k1;
                        break;
                    case 28:
                        iM22860k1 = C17745g0.m22767a(i14, (List) unsafe.getObject(abstractC17732a, j10));
                        iM131a += iM22860k1;
                        break;
                    case 29:
                        iM22860k1 = C17745g0.m22785s(i14, (List) unsafe.getObject(abstractC17732a, j10));
                        iM131a += iM22860k1;
                        break;
                    case 30:
                        iM22860k1 = C17745g0.m22768b(i14, (List) unsafe.getObject(abstractC17732a, j10));
                        iM131a += iM22860k1;
                        break;
                    case 31:
                        iM22860k1 = C17745g0.m22770d(i14, (List) unsafe.getObject(abstractC17732a, j10));
                        iM131a += iM22860k1;
                        break;
                    case 32:
                        iM22860k1 = C17745g0.m22772f(i14, (List) unsafe.getObject(abstractC17732a, j10));
                        iM131a += iM22860k1;
                        break;
                    case 33:
                        iM22860k1 = C17745g0.m22780n(i14, (List) unsafe.getObject(abstractC17732a, j10));
                        iM131a += iM22860k1;
                        break;
                    case 34:
                        iM22860k1 = C17745g0.m22782p(i14, (List) unsafe.getObject(abstractC17732a, j10));
                        iM131a += iM22860k1;
                        break;
                    case 35:
                        int iM22773g = C17745g0.m22773g((List) unsafe.getObject(abstractC17732a, j10));
                        if (iM22773g > 0) {
                            iM131a = C1938a.m3231a(iM22773g, AbstractC17752k.m22865q1(i14), iM22773g, iM131a);
                        }
                        break;
                    case 36:
                        int iM22771e = C17745g0.m22771e((List) unsafe.getObject(abstractC17732a, j10));
                        if (iM22771e > 0) {
                            iM131a = C1938a.m3231a(iM22771e, AbstractC17752k.m22865q1(i14), iM22771e, iM131a);
                        }
                        break;
                    case 37:
                        int iM22777k = C17745g0.m22777k((List) unsafe.getObject(abstractC17732a, j10));
                        if (iM22777k > 0) {
                            iM131a = C1938a.m3231a(iM22777k, AbstractC17752k.m22865q1(i14), iM22777k, iM131a);
                        }
                        break;
                    case 38:
                        int iM22788v = C17745g0.m22788v((List) unsafe.getObject(abstractC17732a, j10));
                        if (iM22788v > 0) {
                            iM131a = C1938a.m3231a(iM22788v, AbstractC17752k.m22865q1(i14), iM22788v, iM131a);
                        }
                        break;
                    case 39:
                        int iM22775i = C17745g0.m22775i((List) unsafe.getObject(abstractC17732a, j10));
                        if (iM22775i > 0) {
                            iM131a = C1938a.m3231a(iM22775i, AbstractC17752k.m22865q1(i14), iM22775i, iM131a);
                        }
                        break;
                    case 40:
                        int iM22773g2 = C17745g0.m22773g((List) unsafe.getObject(abstractC17732a, j10));
                        if (iM22773g2 > 0) {
                            iM131a = C1938a.m3231a(iM22773g2, AbstractC17752k.m22865q1(i14), iM22773g2, iM131a);
                        }
                        break;
                    case 41:
                        int iM22771e2 = C17745g0.m22771e((List) unsafe.getObject(abstractC17732a, j10));
                        if (iM22771e2 > 0) {
                            iM131a = C1938a.m3231a(iM22771e2, AbstractC17752k.m22865q1(i14), iM22771e2, iM131a);
                        }
                        break;
                    case 42:
                        List list2 = (List) unsafe.getObject(abstractC17732a, j10);
                        Class<?> cls2 = C17745g0.f56912a;
                        int size2 = list2.size();
                        if (size2 > 0) {
                            iM131a = C1938a.m3231a(size2, AbstractC17752k.m22865q1(i14), size2, iM131a);
                        }
                        break;
                    case 43:
                        int iM22786t = C17745g0.m22786t((List) unsafe.getObject(abstractC17732a, j10));
                        if (iM22786t > 0) {
                            iM131a = C1938a.m3231a(iM22786t, AbstractC17752k.m22865q1(i14), iM22786t, iM131a);
                        }
                        break;
                    case 44:
                        int iM22769c = C17745g0.m22769c((List) unsafe.getObject(abstractC17732a, j10));
                        if (iM22769c > 0) {
                            iM131a = C1938a.m3231a(iM22769c, AbstractC17752k.m22865q1(i14), iM22769c, iM131a);
                        }
                        break;
                    case 45:
                        int iM22771e3 = C17745g0.m22771e((List) unsafe.getObject(abstractC17732a, j10));
                        if (iM22771e3 > 0) {
                            iM131a = C1938a.m3231a(iM22771e3, AbstractC17752k.m22865q1(i14), iM22771e3, iM131a);
                        }
                        break;
                    case 46:
                        int iM22773g3 = C17745g0.m22773g((List) unsafe.getObject(abstractC17732a, j10));
                        if (iM22773g3 > 0) {
                            iM131a = C1938a.m3231a(iM22773g3, AbstractC17752k.m22865q1(i14), iM22773g3, iM131a);
                        }
                        break;
                    case 47:
                        int iM22781o = C17745g0.m22781o((List) unsafe.getObject(abstractC17732a, j10));
                        if (iM22781o > 0) {
                            iM131a = C1938a.m3231a(iM22781o, AbstractC17752k.m22865q1(i14), iM22781o, iM131a);
                        }
                        break;
                    case 48:
                        int iM22783q = C17745g0.m22783q((List) unsafe.getObject(abstractC17732a, j10));
                        if (iM22783q > 0) {
                            iM131a = C1938a.m3231a(iM22783q, AbstractC17752k.m22865q1(i14), iM22783q, iM131a);
                        }
                        break;
                    case 49:
                        List list3 = (List) unsafe.getObject(abstractC17732a, j10);
                        InterfaceC17743f0 interfaceC17743f0M22673o = m22673o(i12);
                        Class<?> cls3 = C17745g0.f56912a;
                        int size3 = list3.size();
                        if (size3 == 0) {
                            iM22861l1 = 0;
                        } else {
                            iM22861l1 = 0;
                            for (int i20 = 0; i20 < size3; i20++) {
                                iM22861l1 += AbstractC17752k.m22861l1(i14, (InterfaceC17722P) list3.get(i20), interfaceC17743f0M22673o);
                            }
                        }
                        iM131a += iM22861l1;
                        break;
                    case 50:
                        iM22860k1 = this.f56883p.mo22621f(unsafe.getObject(abstractC17732a, j10), i14, m22672n(i12));
                        iM131a += iM22860k1;
                        break;
                    case 51:
                        if (m22677t(i14, i12, abstractC17732a)) {
                            iM131a = C0051f.m131a(i14, 8, iM131a);
                        }
                        break;
                    case 52:
                        if (m22677t(i14, i12, abstractC17732a)) {
                            iM131a = C0051f.m131a(i14, 4, iM131a);
                        }
                        break;
                    case 53:
                        if (m22677t(i14, i12, abstractC17732a)) {
                            long jM22637D = m22637D(j10, abstractC17732a);
                            iM22865q1 = AbstractC17752k.m22865q1(i14);
                            iM22868u1 = AbstractC17752k.m22868u1(jM22637D);
                            iM22865q4 = iM22868u1 + iM22865q1;
                            iM131a += iM22865q4;
                        }
                        break;
                    case 54:
                        if (m22677t(i14, i12, abstractC17732a)) {
                            long jM22637D2 = m22637D(j10, abstractC17732a);
                            iM22865q1 = AbstractC17752k.m22865q1(i14);
                            iM22868u1 = AbstractC17752k.m22868u1(jM22637D2);
                            iM22865q4 = iM22868u1 + iM22865q1;
                            iM131a += iM22865q4;
                        }
                        break;
                    case 55:
                        if (m22677t(i14, i12, abstractC17732a)) {
                            int iM22636C = m22636C(j10, abstractC17732a);
                            iM22865q2 = AbstractC17752k.m22865q1(i14);
                            iM22862m1 = AbstractC17752k.m22862m1(iM22636C);
                            iM22860k1 = iM22862m1 + iM22865q2;
                            iM131a += iM22860k1;
                        }
                        break;
                    case 56:
                        if (m22677t(i14, i12, abstractC17732a)) {
                            iM22860k1 = AbstractC17752k.m22860k1(i14);
                            iM131a += iM22860k1;
                        }
                        break;
                    case 57:
                        if (m22677t(i14, i12, abstractC17732a)) {
                            iM22860k1 = AbstractC17752k.m22859j1(i14);
                            iM131a += iM22860k1;
                        }
                        break;
                    case 58:
                        if (m22677t(i14, i12, abstractC17732a)) {
                            iM131a = C0051f.m131a(i14, 1, iM131a);
                        }
                        break;
                    case 59:
                        if (m22677t(i14, i12, abstractC17732a)) {
                            Object object2 = unsafe.getObject(abstractC17732a, j10);
                            if (object2 instanceof AbstractC17746h) {
                                iM22857h1 = AbstractC17752k.m22857h1(i14, (AbstractC17746h) object2);
                            } else {
                                iM22865q3 = AbstractC17752k.m22865q1(i14);
                                iM22864o1 = AbstractC17752k.m22864o1((String) object2);
                                iM22857h1 = iM22864o1 + iM22865q3;
                            }
                            iM131a = iM22857h1 + iM131a;
                        }
                        break;
                    case 60:
                        if (m22677t(i14, i12, abstractC17732a)) {
                            iM22860k1 = C17745g0.m22778l(i14, unsafe.getObject(abstractC17732a, j10), m22673o(i12));
                            iM131a += iM22860k1;
                        }
                        break;
                    case 61:
                        if (m22677t(i14, i12, abstractC17732a)) {
                            iM22860k1 = AbstractC17752k.m22857h1(i14, (AbstractC17746h) unsafe.getObject(abstractC17732a, j10));
                            iM131a += iM22860k1;
                        }
                        break;
                    case 62:
                        if (m22677t(i14, i12, abstractC17732a)) {
                            iM22860k1 = AbstractC17752k.m22866r1(i14, m22636C(j10, abstractC17732a));
                            iM131a += iM22860k1;
                        }
                        break;
                    case 63:
                        if (m22677t(i14, i12, abstractC17732a)) {
                            int iM22636C2 = m22636C(j10, abstractC17732a);
                            iM22865q2 = AbstractC17752k.m22865q1(i14);
                            iM22862m1 = AbstractC17752k.m22862m1(iM22636C2);
                            iM22860k1 = iM22862m1 + iM22865q2;
                            iM131a += iM22860k1;
                        }
                        break;
                    case 64:
                        if (m22677t(i14, i12, abstractC17732a)) {
                            iM131a = C0051f.m131a(i14, 4, iM131a);
                        }
                        break;
                    case 65:
                        if (m22677t(i14, i12, abstractC17732a)) {
                            iM131a = C0051f.m131a(i14, 8, iM131a);
                        }
                        break;
                    case 66:
                        if (m22677t(i14, i12, abstractC17732a)) {
                            int iM22636C3 = m22636C(j10, abstractC17732a);
                            iM22865q2 = AbstractC17752k.m22865q1(i14);
                            iM22862m1 = AbstractC17752k.m22867t1((iM22636C3 >> 31) ^ (iM22636C3 << 1));
                            iM22860k1 = iM22862m1 + iM22865q2;
                            iM131a += iM22860k1;
                        }
                        break;
                    case 67:
                        if (m22677t(i14, i12, abstractC17732a)) {
                            long jM22637D3 = m22637D(j10, abstractC17732a);
                            iM22865q1 = AbstractC17752k.m22865q1(i14);
                            iM22868u1 = AbstractC17752k.m22868u1((jM22637D3 >> 63) ^ (jM22637D3 << 1));
                            iM22865q4 = iM22868u1 + iM22865q1;
                            iM131a += iM22865q4;
                        }
                        break;
                    case 68:
                        if (m22677t(i14, i12, abstractC17732a)) {
                            iM22860k1 = AbstractC17752k.m22861l1(i14, (InterfaceC17722P) unsafe.getObject(abstractC17732a, j10), m22673o(i12));
                            iM131a += iM22860k1;
                        }
                        break;
                }
                i12 += 3;
            } else {
                AbstractC17755l0<?, ?> abstractC17755l0 = this.f56881n;
                int iMo22911h = abstractC17755l0.mo22911h(abstractC17755l0.mo22910g(abstractC17732a)) + iM131a;
                if (!this.f56873f) {
                    return iMo22911h;
                }
                C17768s<T> c17768sMo22930c = this.f56882o.mo22930c(abstractC17732a);
                int i21 = 0;
                int iM22985b = 0;
                while (true) {
                    C17747h0 c17747h0 = c17768sMo22930c.f56996a;
                    if (i21 >= c17747h0.f56934b.size()) {
                        for (Map.Entry<Object, Object> entry : c17747h0.m22844d()) {
                            iM22985b += C17768s.m22985b((C17768s.b) entry.getKey(), entry.getValue());
                        }
                        return iMo22911h + iM22985b;
                    }
                    Map.Entry<Object, Object> entryM22843c = c17747h0.m22843c(i21);
                    iM22985b += C17768s.m22985b((C17768s.b) entryM22843c.getKey(), entryM22843c.getValue());
                    i21++;
                }
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public final int m22675r(AbstractC17732a abstractC17732a) {
        int iM22865q1;
        int iM22868u1;
        int iM22865q2;
        int iM22862m1;
        int iM22860k1;
        int iM22865q3;
        int iM22864o1;
        int iM22857h1;
        int iM22865q4;
        int iM22868u2;
        int iM22861l1;
        Unsafe unsafe = f56867r;
        int i10 = 0;
        int iM131a = 0;
        while (true) {
            int[] iArr = this.f56868a;
            if (i10 >= iArr.length) {
                AbstractC17755l0<?, ?> abstractC17755l0 = this.f56881n;
                return abstractC17755l0.mo22911h(abstractC17755l0.mo22910g(abstractC17732a)) + iM131a;
            }
            int iM22656S = m22656S(i10);
            int iM22639R = m22639R(iM22656S);
            int i11 = iArr[i10];
            long j10 = iM22656S & 1048575;
            if (iM22639R >= EnumC17770t.DOUBLE_LIST_PACKED.m22994a() && iM22639R <= EnumC17770t.SINT64_LIST_PACKED.m22994a()) {
                int i12 = iArr[i10 + 2];
            }
            switch (iM22639R) {
                case 0:
                    if (m22676s(i10, abstractC17732a)) {
                        iM131a = C0051f.m131a(i11, 8, iM131a);
                    }
                    break;
                case 1:
                    if (m22676s(i10, abstractC17732a)) {
                        iM131a = C0051f.m131a(i11, 4, iM131a);
                    }
                    break;
                case 2:
                    if (m22676s(i10, abstractC17732a)) {
                        long jM22965h = C17763p0.f56985d.m22965h(j10, abstractC17732a);
                        iM22865q1 = AbstractC17752k.m22865q1(i11);
                        iM22868u1 = AbstractC17752k.m22868u1(jM22965h);
                        iM22860k1 = iM22868u1 + iM22865q1;
                        iM131a += iM22860k1;
                    }
                    break;
                case 3:
                    if (m22676s(i10, abstractC17732a)) {
                        long jM22965h2 = C17763p0.f56985d.m22965h(j10, abstractC17732a);
                        iM22865q1 = AbstractC17752k.m22865q1(i11);
                        iM22868u1 = AbstractC17752k.m22868u1(jM22965h2);
                        iM22860k1 = iM22868u1 + iM22865q1;
                        iM131a += iM22860k1;
                    }
                    break;
                case 4:
                    if (m22676s(i10, abstractC17732a)) {
                        int iM22964g = C17763p0.f56985d.m22964g(j10, abstractC17732a);
                        iM22865q2 = AbstractC17752k.m22865q1(i11);
                        iM22862m1 = AbstractC17752k.m22862m1(iM22964g);
                        iM22860k1 = iM22862m1 + iM22865q2;
                        iM131a += iM22860k1;
                    }
                    break;
                case 5:
                    if (m22676s(i10, abstractC17732a)) {
                        iM22860k1 = AbstractC17752k.m22860k1(i11);
                        iM131a += iM22860k1;
                    }
                    break;
                case 6:
                    if (m22676s(i10, abstractC17732a)) {
                        iM22860k1 = AbstractC17752k.m22859j1(i11);
                        iM131a += iM22860k1;
                    }
                    break;
                case 7:
                    if (m22676s(i10, abstractC17732a)) {
                        iM131a = C0051f.m131a(i11, 1, iM131a);
                    }
                    break;
                case 8:
                    if (m22676s(i10, abstractC17732a)) {
                        Object objM22966i = C17763p0.f56985d.m22966i(j10, abstractC17732a);
                        if (objM22966i instanceof AbstractC17746h) {
                            iM22857h1 = AbstractC17752k.m22857h1(i11, (AbstractC17746h) objM22966i);
                        } else {
                            iM22865q3 = AbstractC17752k.m22865q1(i11);
                            iM22864o1 = AbstractC17752k.m22864o1((String) objM22966i);
                            iM22857h1 = iM22864o1 + iM22865q3;
                        }
                        iM131a = iM22857h1 + iM131a;
                    }
                    break;
                case 9:
                    if (m22676s(i10, abstractC17732a)) {
                        iM22860k1 = C17745g0.m22778l(i11, C17763p0.f56985d.m22966i(j10, abstractC17732a), m22673o(i10));
                        iM131a += iM22860k1;
                    }
                    break;
                case 10:
                    if (m22676s(i10, abstractC17732a)) {
                        iM22860k1 = AbstractC17752k.m22857h1(i11, (AbstractC17746h) C17763p0.f56985d.m22966i(j10, abstractC17732a));
                        iM131a += iM22860k1;
                    }
                    break;
                case 11:
                    if (m22676s(i10, abstractC17732a)) {
                        iM22860k1 = AbstractC17752k.m22866r1(i11, C17763p0.f56985d.m22964g(j10, abstractC17732a));
                        iM131a += iM22860k1;
                    }
                    break;
                case 12:
                    if (m22676s(i10, abstractC17732a)) {
                        int iM22964g2 = C17763p0.f56985d.m22964g(j10, abstractC17732a);
                        iM22865q2 = AbstractC17752k.m22865q1(i11);
                        iM22862m1 = AbstractC17752k.m22862m1(iM22964g2);
                        iM22860k1 = iM22862m1 + iM22865q2;
                        iM131a += iM22860k1;
                    }
                    break;
                case 13:
                    if (m22676s(i10, abstractC17732a)) {
                        iM131a = C0051f.m131a(i11, 4, iM131a);
                    }
                    break;
                case 14:
                    if (m22676s(i10, abstractC17732a)) {
                        iM131a = C0051f.m131a(i11, 8, iM131a);
                    }
                    break;
                case 15:
                    if (m22676s(i10, abstractC17732a)) {
                        int iM22964g3 = C17763p0.f56985d.m22964g(j10, abstractC17732a);
                        iM22865q2 = AbstractC17752k.m22865q1(i11);
                        iM22862m1 = AbstractC17752k.m22867t1((iM22964g3 >> 31) ^ (iM22964g3 << 1));
                        iM22860k1 = iM22862m1 + iM22865q2;
                        iM131a += iM22860k1;
                    }
                    break;
                case 16:
                    if (m22676s(i10, abstractC17732a)) {
                        long jM22965h3 = C17763p0.f56985d.m22965h(j10, abstractC17732a);
                        iM22865q4 = AbstractC17752k.m22865q1(i11);
                        iM22868u2 = AbstractC17752k.m22868u1((jM22965h3 >> 63) ^ (jM22965h3 << 1));
                        iM22860k1 = iM22868u2 + iM22865q4;
                        iM131a += iM22860k1;
                    }
                    break;
                case 17:
                    if (m22676s(i10, abstractC17732a)) {
                        iM22860k1 = AbstractC17752k.m22861l1(i11, (InterfaceC17722P) C17763p0.f56985d.m22966i(j10, abstractC17732a), m22673o(i10));
                        iM131a += iM22860k1;
                    }
                    break;
                case 18:
                    iM22860k1 = C17745g0.m22772f(i11, m22642u(abstractC17732a, j10));
                    iM131a += iM22860k1;
                    break;
                case 19:
                    iM22860k1 = C17745g0.m22770d(i11, m22642u(abstractC17732a, j10));
                    iM131a += iM22860k1;
                    break;
                case 20:
                    iM22860k1 = C17745g0.m22776j(i11, m22642u(abstractC17732a, j10));
                    iM131a += iM22860k1;
                    break;
                case 21:
                    iM22860k1 = C17745g0.m22787u(i11, m22642u(abstractC17732a, j10));
                    iM131a += iM22860k1;
                    break;
                case 22:
                    iM22860k1 = C17745g0.m22774h(i11, m22642u(abstractC17732a, j10));
                    iM131a += iM22860k1;
                    break;
                case 23:
                    iM22860k1 = C17745g0.m22772f(i11, m22642u(abstractC17732a, j10));
                    iM131a += iM22860k1;
                    break;
                case 24:
                    iM22860k1 = C17745g0.m22770d(i11, m22642u(abstractC17732a, j10));
                    iM131a += iM22860k1;
                    break;
                case 25:
                    List listM22642u = m22642u(abstractC17732a, j10);
                    Class<?> cls = C17745g0.f56912a;
                    int size = listM22642u.size();
                    iM131a += size == 0 ? 0 : (AbstractC17752k.m22865q1(i11) + 1) * size;
                    break;
                case 26:
                    iM22860k1 = C17745g0.m22784r(i11, m22642u(abstractC17732a, j10));
                    iM131a += iM22860k1;
                    break;
                case 27:
                    iM22860k1 = C17745g0.m22779m(i11, m22642u(abstractC17732a, j10), m22673o(i10));
                    iM131a += iM22860k1;
                    break;
                case 28:
                    iM22860k1 = C17745g0.m22767a(i11, m22642u(abstractC17732a, j10));
                    iM131a += iM22860k1;
                    break;
                case 29:
                    iM22860k1 = C17745g0.m22785s(i11, m22642u(abstractC17732a, j10));
                    iM131a += iM22860k1;
                    break;
                case 30:
                    iM22860k1 = C17745g0.m22768b(i11, m22642u(abstractC17732a, j10));
                    iM131a += iM22860k1;
                    break;
                case 31:
                    iM22860k1 = C17745g0.m22770d(i11, m22642u(abstractC17732a, j10));
                    iM131a += iM22860k1;
                    break;
                case 32:
                    iM22860k1 = C17745g0.m22772f(i11, m22642u(abstractC17732a, j10));
                    iM131a += iM22860k1;
                    break;
                case 33:
                    iM22860k1 = C17745g0.m22780n(i11, m22642u(abstractC17732a, j10));
                    iM131a += iM22860k1;
                    break;
                case 34:
                    iM22860k1 = C17745g0.m22782p(i11, m22642u(abstractC17732a, j10));
                    iM131a += iM22860k1;
                    break;
                case 35:
                    int iM22773g = C17745g0.m22773g((List) unsafe.getObject(abstractC17732a, j10));
                    if (iM22773g > 0) {
                        iM131a = C1938a.m3231a(iM22773g, AbstractC17752k.m22865q1(i11), iM22773g, iM131a);
                    }
                    break;
                case 36:
                    int iM22771e = C17745g0.m22771e((List) unsafe.getObject(abstractC17732a, j10));
                    if (iM22771e > 0) {
                        iM131a = C1938a.m3231a(iM22771e, AbstractC17752k.m22865q1(i11), iM22771e, iM131a);
                    }
                    break;
                case 37:
                    int iM22777k = C17745g0.m22777k((List) unsafe.getObject(abstractC17732a, j10));
                    if (iM22777k > 0) {
                        iM131a = C1938a.m3231a(iM22777k, AbstractC17752k.m22865q1(i11), iM22777k, iM131a);
                    }
                    break;
                case 38:
                    int iM22788v = C17745g0.m22788v((List) unsafe.getObject(abstractC17732a, j10));
                    if (iM22788v > 0) {
                        iM131a = C1938a.m3231a(iM22788v, AbstractC17752k.m22865q1(i11), iM22788v, iM131a);
                    }
                    break;
                case 39:
                    int iM22775i = C17745g0.m22775i((List) unsafe.getObject(abstractC17732a, j10));
                    if (iM22775i > 0) {
                        iM131a = C1938a.m3231a(iM22775i, AbstractC17752k.m22865q1(i11), iM22775i, iM131a);
                    }
                    break;
                case 40:
                    int iM22773g2 = C17745g0.m22773g((List) unsafe.getObject(abstractC17732a, j10));
                    if (iM22773g2 > 0) {
                        iM131a = C1938a.m3231a(iM22773g2, AbstractC17752k.m22865q1(i11), iM22773g2, iM131a);
                    }
                    break;
                case 41:
                    int iM22771e2 = C17745g0.m22771e((List) unsafe.getObject(abstractC17732a, j10));
                    if (iM22771e2 > 0) {
                        iM131a = C1938a.m3231a(iM22771e2, AbstractC17752k.m22865q1(i11), iM22771e2, iM131a);
                    }
                    break;
                case 42:
                    List list = (List) unsafe.getObject(abstractC17732a, j10);
                    Class<?> cls2 = C17745g0.f56912a;
                    int size2 = list.size();
                    if (size2 > 0) {
                        iM131a = C1938a.m3231a(size2, AbstractC17752k.m22865q1(i11), size2, iM131a);
                    }
                    break;
                case 43:
                    int iM22786t = C17745g0.m22786t((List) unsafe.getObject(abstractC17732a, j10));
                    if (iM22786t > 0) {
                        iM131a = C1938a.m3231a(iM22786t, AbstractC17752k.m22865q1(i11), iM22786t, iM131a);
                    }
                    break;
                case 44:
                    int iM22769c = C17745g0.m22769c((List) unsafe.getObject(abstractC17732a, j10));
                    if (iM22769c > 0) {
                        iM131a = C1938a.m3231a(iM22769c, AbstractC17752k.m22865q1(i11), iM22769c, iM131a);
                    }
                    break;
                case 45:
                    int iM22771e3 = C17745g0.m22771e((List) unsafe.getObject(abstractC17732a, j10));
                    if (iM22771e3 > 0) {
                        iM131a = C1938a.m3231a(iM22771e3, AbstractC17752k.m22865q1(i11), iM22771e3, iM131a);
                    }
                    break;
                case 46:
                    int iM22773g3 = C17745g0.m22773g((List) unsafe.getObject(abstractC17732a, j10));
                    if (iM22773g3 > 0) {
                        iM131a = C1938a.m3231a(iM22773g3, AbstractC17752k.m22865q1(i11), iM22773g3, iM131a);
                    }
                    break;
                case 47:
                    int iM22781o = C17745g0.m22781o((List) unsafe.getObject(abstractC17732a, j10));
                    if (iM22781o > 0) {
                        iM131a = C1938a.m3231a(iM22781o, AbstractC17752k.m22865q1(i11), iM22781o, iM131a);
                    }
                    break;
                case 48:
                    int iM22783q = C17745g0.m22783q((List) unsafe.getObject(abstractC17732a, j10));
                    if (iM22783q > 0) {
                        iM131a = C1938a.m3231a(iM22783q, AbstractC17752k.m22865q1(i11), iM22783q, iM131a);
                    }
                    break;
                case 49:
                    List listM22642u2 = m22642u(abstractC17732a, j10);
                    InterfaceC17743f0 interfaceC17743f0M22673o = m22673o(i10);
                    Class<?> cls3 = C17745g0.f56912a;
                    int size3 = listM22642u2.size();
                    if (size3 == 0) {
                        iM22861l1 = 0;
                    } else {
                        iM22861l1 = 0;
                        for (int i13 = 0; i13 < size3; i13++) {
                            iM22861l1 += AbstractC17752k.m22861l1(i11, (InterfaceC17722P) listM22642u2.get(i13), interfaceC17743f0M22673o);
                        }
                    }
                    iM131a += iM22861l1;
                    break;
                case 50:
                    iM22860k1 = this.f56883p.mo22621f(C17763p0.f56985d.m22966i(j10, abstractC17732a), i11, m22672n(i10));
                    iM131a += iM22860k1;
                    break;
                case 51:
                    if (m22677t(i11, i10, abstractC17732a)) {
                        iM131a = C0051f.m131a(i11, 8, iM131a);
                    }
                    break;
                case 52:
                    if (m22677t(i11, i10, abstractC17732a)) {
                        iM131a = C0051f.m131a(i11, 4, iM131a);
                    }
                    break;
                case 53:
                    if (m22677t(i11, i10, abstractC17732a)) {
                        long jM22637D = m22637D(j10, abstractC17732a);
                        iM22865q1 = AbstractC17752k.m22865q1(i11);
                        iM22868u1 = AbstractC17752k.m22868u1(jM22637D);
                        iM22860k1 = iM22868u1 + iM22865q1;
                        iM131a += iM22860k1;
                    }
                    break;
                case 54:
                    if (m22677t(i11, i10, abstractC17732a)) {
                        long jM22637D2 = m22637D(j10, abstractC17732a);
                        iM22865q1 = AbstractC17752k.m22865q1(i11);
                        iM22868u1 = AbstractC17752k.m22868u1(jM22637D2);
                        iM22860k1 = iM22868u1 + iM22865q1;
                        iM131a += iM22860k1;
                    }
                    break;
                case 55:
                    if (m22677t(i11, i10, abstractC17732a)) {
                        int iM22636C = m22636C(j10, abstractC17732a);
                        iM22865q2 = AbstractC17752k.m22865q1(i11);
                        iM22862m1 = AbstractC17752k.m22862m1(iM22636C);
                        iM22860k1 = iM22862m1 + iM22865q2;
                        iM131a += iM22860k1;
                    }
                    break;
                case 56:
                    if (m22677t(i11, i10, abstractC17732a)) {
                        iM22860k1 = AbstractC17752k.m22860k1(i11);
                        iM131a += iM22860k1;
                    }
                    break;
                case 57:
                    if (m22677t(i11, i10, abstractC17732a)) {
                        iM22860k1 = AbstractC17752k.m22859j1(i11);
                        iM131a += iM22860k1;
                    }
                    break;
                case 58:
                    if (m22677t(i11, i10, abstractC17732a)) {
                        iM131a = C0051f.m131a(i11, 1, iM131a);
                    }
                    break;
                case 59:
                    if (m22677t(i11, i10, abstractC17732a)) {
                        Object objM22966i2 = C17763p0.f56985d.m22966i(j10, abstractC17732a);
                        if (objM22966i2 instanceof AbstractC17746h) {
                            iM22857h1 = AbstractC17752k.m22857h1(i11, (AbstractC17746h) objM22966i2);
                        } else {
                            iM22865q3 = AbstractC17752k.m22865q1(i11);
                            iM22864o1 = AbstractC17752k.m22864o1((String) objM22966i2);
                            iM22857h1 = iM22864o1 + iM22865q3;
                        }
                        iM131a = iM22857h1 + iM131a;
                    }
                    break;
                case 60:
                    if (m22677t(i11, i10, abstractC17732a)) {
                        iM22860k1 = C17745g0.m22778l(i11, C17763p0.f56985d.m22966i(j10, abstractC17732a), m22673o(i10));
                        iM131a += iM22860k1;
                    }
                    break;
                case 61:
                    if (m22677t(i11, i10, abstractC17732a)) {
                        iM22860k1 = AbstractC17752k.m22857h1(i11, (AbstractC17746h) C17763p0.f56985d.m22966i(j10, abstractC17732a));
                        iM131a += iM22860k1;
                    }
                    break;
                case 62:
                    if (m22677t(i11, i10, abstractC17732a)) {
                        iM22860k1 = AbstractC17752k.m22866r1(i11, m22636C(j10, abstractC17732a));
                        iM131a += iM22860k1;
                    }
                    break;
                case 63:
                    if (m22677t(i11, i10, abstractC17732a)) {
                        int iM22636C2 = m22636C(j10, abstractC17732a);
                        iM22865q2 = AbstractC17752k.m22865q1(i11);
                        iM22862m1 = AbstractC17752k.m22862m1(iM22636C2);
                        iM22860k1 = iM22862m1 + iM22865q2;
                        iM131a += iM22860k1;
                    }
                    break;
                case 64:
                    if (m22677t(i11, i10, abstractC17732a)) {
                        iM131a = C0051f.m131a(i11, 4, iM131a);
                    }
                    break;
                case 65:
                    if (m22677t(i11, i10, abstractC17732a)) {
                        iM131a = C0051f.m131a(i11, 8, iM131a);
                    }
                    break;
                case 66:
                    if (m22677t(i11, i10, abstractC17732a)) {
                        int iM22636C3 = m22636C(j10, abstractC17732a);
                        iM22865q2 = AbstractC17752k.m22865q1(i11);
                        iM22862m1 = AbstractC17752k.m22867t1((iM22636C3 >> 31) ^ (iM22636C3 << 1));
                        iM22860k1 = iM22862m1 + iM22865q2;
                        iM131a += iM22860k1;
                    }
                    break;
                case 67:
                    if (m22677t(i11, i10, abstractC17732a)) {
                        long jM22637D3 = m22637D(j10, abstractC17732a);
                        iM22865q4 = AbstractC17752k.m22865q1(i11);
                        iM22868u2 = AbstractC17752k.m22868u1((jM22637D3 >> 63) ^ (jM22637D3 << 1));
                        iM22860k1 = iM22868u2 + iM22865q4;
                        iM131a += iM22860k1;
                    }
                    break;
                case 68:
                    if (m22677t(i11, i10, abstractC17732a)) {
                        iM22860k1 = AbstractC17752k.m22861l1(i11, (InterfaceC17722P) C17763p0.f56985d.m22966i(j10, abstractC17732a), m22673o(i10));
                        iM131a += iM22860k1;
                    }
                    break;
            }
            i10 += 3;
        }
    }

    /* JADX INFO: renamed from: s */
    public final boolean m22676s(int i10, Object obj) {
        if (this.f56875h) {
            int iM22656S = m22656S(i10);
            long j10 = iM22656S & 1048575;
            switch (m22639R(iM22656S)) {
                case 0:
                    if (C17763p0.f56985d.mo22956e(j10, obj) == 0.0d) {
                        return false;
                    }
                    break;
                case 1:
                    if (C17763p0.f56985d.mo22957f(j10, obj) == 0.0f) {
                        return false;
                    }
                    break;
                case 2:
                    if (C17763p0.f56985d.m22965h(j10, obj) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (C17763p0.f56985d.m22965h(j10, obj) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (C17763p0.f56985d.m22964g(j10, obj) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (C17763p0.f56985d.m22965h(j10, obj) == 0) {
                        return false;
                    }
                    break;
                case 6:
                    if (C17763p0.f56985d.m22964g(j10, obj) == 0) {
                        return false;
                    }
                    break;
                case 7:
                    return C17763p0.f56985d.mo22954c(j10, obj);
                case 8:
                    Object objM22966i = C17763p0.f56985d.m22966i(j10, obj);
                    if (objM22966i instanceof String) {
                        return !((String) objM22966i).isEmpty();
                    }
                    if (objM22966i instanceof AbstractC17746h) {
                        return !AbstractC17746h.f56916b.equals(objM22966i);
                    }
                    throw new IllegalArgumentException();
                case 9:
                    if (C17763p0.f56985d.m22966i(j10, obj) == null) {
                        return false;
                    }
                    break;
                case 10:
                    return !AbstractC17746h.f56916b.equals(C17763p0.f56985d.m22966i(j10, obj));
                case 11:
                    if (C17763p0.f56985d.m22964g(j10, obj) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (C17763p0.f56985d.m22964g(j10, obj) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (C17763p0.f56985d.m22964g(j10, obj) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (C17763p0.f56985d.m22965h(j10, obj) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (C17763p0.f56985d.m22964g(j10, obj) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (C17763p0.f56985d.m22965h(j10, obj) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (C17763p0.f56985d.m22966i(j10, obj) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else {
            int i11 = this.f56868a[i10 + 2];
            if ((C17763p0.f56985d.m22964g(i11 & 1048575, obj) & (1 << (i11 >>> 20))) == 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: t */
    public final boolean m22677t(int i10, int i11, Object obj) {
        return C17763p0.f56985d.m22964g((long) (this.f56868a[i11 + 2] & 1048575), obj) == i10;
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
    /* JADX INFO: renamed from: v */
    public final <UT, UB, ET extends com.google.crypto.tink.shaded.protobuf.C17768s.b<ET>> void m22678v(com.google.crypto.tink.shaded.protobuf.AbstractC17755l0<UT, UB> r19, com.google.crypto.tink.shaded.protobuf.AbstractC17762p<ET> r20, T r21, com.google.crypto.tink.shaded.protobuf.InterfaceC17741e0 r22, com.google.crypto.tink.shaded.protobuf.C17760o r23) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1948
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.C17725T.m22678v(com.google.crypto.tink.shaded.protobuf.l0, com.google.crypto.tink.shaded.protobuf.p, java.lang.Object, com.google.crypto.tink.shaded.protobuf.e0, com.google.crypto.tink.shaded.protobuf.o):void");
    }

    /* JADX INFO: renamed from: w */
    public final <K, V> void m22679w(Object obj, int i10, Object obj2, C17760o c17760o, InterfaceC17741e0 interfaceC17741e0) throws IOException {
        long jM22656S = m22656S(i10) & 1048575;
        Object objM22966i = C17763p0.f56985d.m22966i(jM22656S, obj);
        InterfaceC17717K interfaceC17717K = this.f56883p;
        if (objM22966i == null) {
            objM22966i = interfaceC17717K.mo22623h();
            C17763p0.m22952o(jM22656S, obj, objM22966i);
        } else if (interfaceC17717K.mo22622g(objM22966i)) {
            C17716J c17716jMo22623h = interfaceC17717K.mo22623h();
            interfaceC17717K.mo22616a(c17716jMo22623h, objM22966i);
            C17763p0.m22952o(jM22656S, obj, c17716jMo22623h);
            objM22966i = c17716jMo22623h;
        }
        interfaceC17717K.mo22618c(objM22966i);
        interfaceC17717K.mo22617b(obj2);
        interfaceC17741e0.mo22727h();
        throw null;
    }

    /* JADX INFO: renamed from: x */
    public final void m22680x(AbstractC17774w abstractC17774w, AbstractC17774w abstractC17774w2, int i10) {
        long jM22656S = m22656S(i10) & 1048575;
        if (m22676s(i10, abstractC17774w2)) {
            C17763p0.e eVar = C17763p0.f56985d;
            Object objM22966i = eVar.m22966i(jM22656S, abstractC17774w);
            Object objM22966i2 = eVar.m22966i(jM22656S, abstractC17774w2);
            if (objM22966i != null && objM22966i2 != null) {
                C17763p0.m22952o(jM22656S, abstractC17774w, C17776y.m23014c(objM22966i, objM22966i2));
                m22653O(i10, abstractC17774w);
            } else if (objM22966i2 != null) {
                C17763p0.m22952o(jM22656S, abstractC17774w, objM22966i2);
                m22653O(i10, abstractC17774w);
            }
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m22681y(AbstractC17774w abstractC17774w, AbstractC17774w abstractC17774w2, int i10) {
        int iM22656S = m22656S(i10);
        int i11 = this.f56868a[i10];
        long j10 = iM22656S & 1048575;
        if (m22677t(i11, i10, abstractC17774w2)) {
            C17763p0.e eVar = C17763p0.f56985d;
            Object objM22966i = eVar.m22966i(j10, abstractC17774w);
            Object objM22966i2 = eVar.m22966i(j10, abstractC17774w2);
            if (objM22966i != null && objM22966i2 != null) {
                C17763p0.m22952o(j10, abstractC17774w, C17776y.m23014c(objM22966i, objM22966i2));
                m22654P(i11, i10, abstractC17774w);
            } else if (objM22966i2 != null) {
                C17763p0.m22952o(j10, abstractC17774w, objM22966i2);
                m22654P(i11, i10, abstractC17774w);
            }
        }
    }
}
