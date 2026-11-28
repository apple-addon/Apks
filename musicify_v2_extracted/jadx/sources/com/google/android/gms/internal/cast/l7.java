package com.google.android.gms.internal.cast;

import J3.C1362t;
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
public final class l7<T> implements r7<T> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f53190i = new int[0];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Unsafe f53191j = C4416i.k();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f53192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f53193b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i7 f53194c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f53195d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f53196e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f53197f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final B1 f53198g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C4558z6 f53199h;

    public l7(int[] iArr, Object[] objArr, i7 i7Var, int[] iArr2, int i10, B1 b10, C4558z6 c4558z6) {
        this.f53192a = iArr;
        this.f53193b = objArr;
        boolean z10 = false;
        if (c4558z6 != null && (i7Var instanceof I6)) {
            z10 = true;
        }
        this.f53195d = z10;
        this.f53196e = iArr2;
        this.f53197f = i10;
        this.f53198g = b10;
        this.f53199h = c4558z6;
        this.f53194c = i7Var;
    }

    /* JADX WARN: Code duplicated, block: B:124:0x023b  */
    /* JADX WARN: Code duplicated, block: B:125:0x023e  */
    /* JADX WARN: Code duplicated, block: B:128:0x0255  */
    /* JADX WARN: Code duplicated, block: B:129:0x0258  */
    /* JADX WARN: Code duplicated, block: B:169:0x0325  */
    /* JADX WARN: Code duplicated, block: B:183:0x0375  */
    /* JADX WARN: Code duplicated, block: B:186:0x0382  */
    public static l7 l(g7 g7Var, B1 b10, C4558z6 c4558z6) {
        int i10;
        int iCharAt;
        int iCharAt2;
        int i11;
        int i12;
        int[] iArr;
        int i13;
        int i14;
        char cCharAt;
        int i15;
        char cCharAt2;
        int i16;
        char cCharAt3;
        int i17;
        char cCharAt4;
        int i18;
        int i19;
        int i20;
        char cCharAt5;
        int i21;
        char cCharAt6;
        int i22;
        int i23;
        Object[] objArr;
        int i24;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i25;
        int i26;
        int iObjectFieldOffset3;
        int i27;
        Field fieldM;
        int i28;
        char cCharAt7;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        Object obj;
        Field fieldM2;
        int i34;
        Object obj2;
        Field fieldM3;
        int i35;
        char cCharAt8;
        int i36;
        char cCharAt9;
        int i37;
        char cCharAt10;
        int i38;
        char cCharAt11;
        if (!(g7Var instanceof q7)) {
            throw null;
        }
        q7 q7Var = (q7) g7Var;
        String str = q7Var.f53255b;
        int length = str.length();
        char c10 = 55296;
        if (str.charAt(0) >= 55296) {
            int i39 = 1;
            while (true) {
                i10 = i39 + 1;
                if (str.charAt(i39) < 55296) {
                    break;
                }
                i39 = i10;
            }
        } else {
            i10 = 1;
        }
        int i40 = i10 + 1;
        int iCharAt3 = str.charAt(i10);
        if (iCharAt3 >= 55296) {
            int i41 = iCharAt3 & 8191;
            int i42 = 13;
            while (true) {
                i38 = i40 + 1;
                cCharAt11 = str.charAt(i40);
                if (cCharAt11 < 55296) {
                    break;
                }
                i41 |= (cCharAt11 & 8191) << i42;
                i42 += 13;
                i40 = i38;
            }
            iCharAt3 = i41 | (cCharAt11 << i42);
            i40 = i38;
        }
        if (iCharAt3 == 0) {
            iCharAt = 0;
            iCharAt2 = 0;
            i11 = 0;
            i13 = 0;
            iArr = f53190i;
            i12 = 0;
        } else {
            int i43 = i40 + 1;
            int iCharAt4 = str.charAt(i40);
            if (iCharAt4 >= 55296) {
                int i44 = iCharAt4 & 8191;
                int i45 = 13;
                while (true) {
                    i21 = i43 + 1;
                    cCharAt6 = str.charAt(i43);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i44 |= (cCharAt6 & 8191) << i45;
                    i45 += 13;
                    i43 = i21;
                }
                iCharAt4 = i44 | (cCharAt6 << i45);
                i43 = i21;
            }
            int i46 = i43 + 1;
            int iCharAt5 = str.charAt(i43);
            if (iCharAt5 >= 55296) {
                int i47 = iCharAt5 & 8191;
                int i48 = 13;
                while (true) {
                    i20 = i46 + 1;
                    cCharAt5 = str.charAt(i46);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt5 & 8191) << i48;
                    i48 += 13;
                    i46 = i20;
                }
                iCharAt5 = i47 | (cCharAt5 << i48);
                i46 = i20;
            }
            int i49 = i46 + 1;
            if (str.charAt(i46) >= 55296) {
                while (true) {
                    i19 = i49 + 1;
                    if (str.charAt(i49) < 55296) {
                        break;
                    }
                    i49 = i19;
                }
                i49 = i19;
            }
            int i50 = i49 + 1;
            if (str.charAt(i49) >= 55296) {
                while (true) {
                    i18 = i50 + 1;
                    if (str.charAt(i50) < 55296) {
                        break;
                    }
                    i50 = i18;
                }
                i50 = i18;
            }
            int i51 = i50 + 1;
            iCharAt = str.charAt(i50);
            if (iCharAt >= 55296) {
                int i52 = iCharAt & 8191;
                int i53 = 13;
                while (true) {
                    i17 = i51 + 1;
                    cCharAt4 = str.charAt(i51);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i52 |= (cCharAt4 & 8191) << i53;
                    i53 += 13;
                    i51 = i17;
                }
                iCharAt = i52 | (cCharAt4 << i53);
                i51 = i17;
            }
            int i54 = i51 + 1;
            iCharAt2 = str.charAt(i51);
            if (iCharAt2 >= 55296) {
                int i55 = iCharAt2 & 8191;
                int i56 = 13;
                while (true) {
                    i16 = i54 + 1;
                    cCharAt3 = str.charAt(i54);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i55 |= (cCharAt3 & 8191) << i56;
                    i56 += 13;
                    i54 = i16;
                }
                iCharAt2 = i55 | (cCharAt3 << i56);
                i54 = i16;
            }
            int i57 = i54 + 1;
            int iCharAt6 = str.charAt(i54);
            if (iCharAt6 >= 55296) {
                int i58 = iCharAt6 & 8191;
                int i59 = 13;
                while (true) {
                    i15 = i57 + 1;
                    cCharAt2 = str.charAt(i57);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i58 |= (cCharAt2 & 8191) << i59;
                    i59 += 13;
                    i57 = i15;
                }
                iCharAt6 = i58 | (cCharAt2 << i59);
                i57 = i15;
            }
            int i60 = i57 + 1;
            int iCharAt7 = str.charAt(i57);
            if (iCharAt7 >= 55296) {
                int i61 = iCharAt7 & 8191;
                int i62 = 13;
                while (true) {
                    i14 = i60 + 1;
                    cCharAt = str.charAt(i60);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i61 |= (cCharAt & 8191) << i62;
                    i62 += 13;
                    i60 = i14;
                }
                iCharAt7 = i61 | (cCharAt << i62);
                i60 = i14;
            }
            int i63 = iCharAt7 + iCharAt2 + iCharAt6;
            i11 = iCharAt4 + iCharAt4 + iCharAt5;
            i12 = iCharAt4;
            i40 = i60;
            iArr = new int[i63];
            i13 = iCharAt7;
        }
        Unsafe unsafe = f53191j;
        Class<?> cls = q7Var.f53254a.getClass();
        int i64 = iCharAt2 + i13;
        int i65 = iCharAt + iCharAt;
        int[] iArr2 = new int[iCharAt * 3];
        Object[] objArr2 = new Object[i65];
        int i66 = i13;
        int i67 = 0;
        int i68 = 0;
        while (i40 < length) {
            int i69 = i40 + 1;
            int iCharAt8 = str.charAt(i40);
            if (iCharAt8 >= c10) {
                int i70 = iCharAt8 & 8191;
                int i71 = i69;
                int i72 = 13;
                while (true) {
                    i37 = i71 + 1;
                    cCharAt10 = str.charAt(i71);
                    if (cCharAt10 < c10) {
                        break;
                    }
                    i70 |= (cCharAt10 & 8191) << i72;
                    i72 += 13;
                    i71 = i37;
                }
                iCharAt8 = i70 | (cCharAt10 << i72);
                i22 = i37;
            } else {
                i22 = i69;
            }
            int i73 = i22 + 1;
            int iCharAt9 = str.charAt(i22);
            if (iCharAt9 >= c10) {
                int i74 = iCharAt9 & 8191;
                int i75 = i73;
                int i76 = 13;
                while (true) {
                    i36 = i75 + 1;
                    cCharAt9 = str.charAt(i75);
                    if (cCharAt9 < c10) {
                        break;
                    }
                    i74 |= (cCharAt9 & 8191) << i76;
                    i76 += 13;
                    i75 = i36;
                }
                iCharAt9 = i74 | (cCharAt9 << i76);
                i23 = i36;
            } else {
                i23 = i73;
            }
            if ((iCharAt9 & 1024) != 0) {
                iArr[i67] = i68;
                i67++;
            }
            int i77 = iCharAt9 & 255;
            int i78 = length;
            int i79 = iCharAt9 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            Object[] objArr3 = q7Var.f53256c;
            if (i77 >= 51) {
                int i80 = i23 + 1;
                int iCharAt10 = str.charAt(i23);
                char c11 = 55296;
                if (iCharAt10 >= 55296) {
                    int i81 = iCharAt10 & 8191;
                    int i82 = i80;
                    int i83 = 13;
                    while (true) {
                        i35 = i82 + 1;
                        cCharAt8 = str.charAt(i82);
                        if (cCharAt8 < c11) {
                            break;
                        }
                        i81 |= (cCharAt8 & 8191) << i83;
                        i83 += 13;
                        i82 = i35;
                        c11 = 55296;
                    }
                    iCharAt10 = i81 | (cCharAt8 << i83);
                    i30 = i35;
                } else {
                    i30 = i80;
                }
                int i84 = i30;
                int i85 = i77 - 51;
                objArr = objArr2;
                if (i85 == 9 || i85 == 17) {
                    i31 = i11 + 1;
                    int i86 = i68 / 3;
                    objArr[i86 + i86 + 1] = objArr3[i11];
                } else {
                    if (i85 != 12) {
                        i32 = i79;
                    } else if (q7Var.c() == 1 || i79 != 0) {
                        i31 = i11 + 1;
                        int i87 = i68 / 3;
                        objArr[i87 + i87 + 1] = objArr3[i11];
                    } else {
                        i32 = 0;
                    }
                    i33 = iCharAt10 + iCharAt10;
                    obj = objArr3[i33];
                    int i88 = i32;
                    if (obj instanceof Field) {
                        fieldM2 = (Field) obj;
                    } else {
                        fieldM2 = m(cls, (String) obj);
                        objArr3[i33] = fieldM2;
                    }
                    int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldM2);
                    i34 = i33 + 1;
                    obj2 = objArr3[i34];
                    if (obj2 instanceof Field) {
                        fieldM3 = (Field) obj2;
                    } else {
                        fieldM3 = m(cls, (String) obj2);
                        objArr3[i34] = fieldM3;
                    }
                    str = str;
                    iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldM3);
                    i27 = i88;
                    i25 = i84;
                    iObjectFieldOffset = iObjectFieldOffset4;
                    iCharAt8 = iCharAt8;
                    i26 = 0;
                }
                i11 = i31;
                i32 = i79;
                i33 = iCharAt10 + iCharAt10;
                obj = objArr3[i33];
                int i89 = i32;
                if (obj instanceof Field) {
                    fieldM2 = (Field) obj;
                } else {
                    fieldM2 = m(cls, (String) obj);
                    objArr3[i33] = fieldM2;
                }
                int iObjectFieldOffset5 = (int) unsafe.objectFieldOffset(fieldM2);
                i34 = i33 + 1;
                obj2 = objArr3[i34];
                if (obj2 instanceof Field) {
                    fieldM3 = (Field) obj2;
                } else {
                    fieldM3 = m(cls, (String) obj2);
                    objArr3[i34] = fieldM3;
                }
                str = str;
                iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldM3);
                i27 = i89;
                i25 = i84;
                iObjectFieldOffset = iObjectFieldOffset5;
                iCharAt8 = iCharAt8;
                i26 = 0;
            } else {
                objArr = objArr2;
                int i90 = i11 + 1;
                Field fieldM4 = m(cls, (String) objArr3[i11]);
                if (i77 == 9 || i77 == 17) {
                    int i91 = i68 / 3;
                    objArr[i91 + i91 + 1] = fieldM4.getType();
                } else {
                    if (i77 != 27) {
                        if (i77 == 49) {
                            i11 += 2;
                            i29 = 1;
                        } else if (i77 == 12 || i77 == 30 || i77 == 44) {
                            iCharAt8 = iCharAt8;
                            if (q7Var.c() == 1 || i79 != 0) {
                                i11 += 2;
                                int i92 = i68 / 3;
                                objArr[i92 + i92 + 1] = objArr3[i90];
                                i23 = i23;
                                i24 = i79;
                            } else {
                                i23 = i23;
                                i11 = i90;
                                i24 = 0;
                            }
                        } else if (i77 == 50) {
                            int i93 = i11 + 2;
                            i66++;
                            iArr[i66] = i68;
                            int i94 = i68 / 3;
                            int i95 = i94 + i94;
                            objArr[i95] = objArr3[i90];
                            if (i79 != 0) {
                                i11 += 3;
                                objArr[i95 + 1] = objArr3[i93];
                                i24 = i79;
                            } else {
                                i11 = i93;
                                i24 = 0;
                            }
                            iCharAt8 = iCharAt8;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM4);
                        if ((iCharAt9 & 4096) != 0 || i77 > 17) {
                            iObjectFieldOffset2 = 1048575;
                            i25 = i23;
                            i26 = 0;
                        } else {
                            i25 = i23 + 1;
                            int iCharAt11 = str.charAt(i23);
                            if (iCharAt11 >= 55296) {
                                int i96 = iCharAt11 & 8191;
                                int i97 = 13;
                                while (true) {
                                    i28 = i25 + 1;
                                    cCharAt7 = str.charAt(i25);
                                    if (cCharAt7 < 55296) {
                                        break;
                                    }
                                    i96 |= (cCharAt7 & 8191) << i97;
                                    i97 += 13;
                                    i25 = i28;
                                }
                                iCharAt11 = i96 | (cCharAt7 << i97);
                                i25 = i28;
                            }
                            int i98 = (iCharAt11 / 32) + i12 + i12;
                            Object obj3 = objArr3[i98];
                            if (obj3 instanceof Field) {
                                fieldM = (Field) obj3;
                            } else {
                                fieldM = m(cls, (String) obj3);
                                objArr3[i98] = fieldM;
                            }
                            i26 = iCharAt11 % 32;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM);
                        }
                        if (i77 >= 18 && i77 <= 49) {
                            iArr[i64] = iObjectFieldOffset;
                            i64++;
                        }
                        iObjectFieldOffset3 = iObjectFieldOffset2;
                        i27 = i24;
                    } else {
                        i29 = 1;
                        i11 += 2;
                    }
                    int i99 = i68 / 3;
                    objArr[i99 + i99 + i29] = objArr3[i90];
                    i23 = i23;
                    i24 = i79;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM4);
                    if ((iCharAt9 & 4096) != 0) {
                        iObjectFieldOffset2 = 1048575;
                        i25 = i23;
                        i26 = 0;
                    } else {
                        iObjectFieldOffset2 = 1048575;
                        i25 = i23;
                        i26 = 0;
                    }
                    if (i77 >= 18) {
                        iArr[i64] = iObjectFieldOffset;
                        i64++;
                    }
                    iObjectFieldOffset3 = iObjectFieldOffset2;
                    i27 = i24;
                }
                i23 = i23;
                i24 = i79;
                i11 = i90;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM4);
                if ((iCharAt9 & 4096) != 0) {
                    iObjectFieldOffset2 = 1048575;
                    i25 = i23;
                    i26 = 0;
                } else {
                    iObjectFieldOffset2 = 1048575;
                    i25 = i23;
                    i26 = 0;
                }
                if (i77 >= 18) {
                    iArr[i64] = iObjectFieldOffset;
                    i64++;
                }
                iObjectFieldOffset3 = iObjectFieldOffset2;
                i27 = i24;
            }
            int i100 = i68 + 1;
            iArr2[i68] = iCharAt8;
            int i101 = i68 + 2;
            int i102 = iObjectFieldOffset3;
            iArr2[i100] = ((iCharAt9 & 512) != 0 ? 536870912 : 0) | ((iCharAt9 & 256) != 0 ? 268435456 : 0) | (i27 != 0 ? Integer.MIN_VALUE : 0) | (i77 << 20) | iObjectFieldOffset;
            i68 += 3;
            iArr2[i101] = (i26 << 20) | i102;
            i40 = i25;
            length = i78;
            str = str;
            objArr2 = objArr;
            c10 = 55296;
        }
        return new l7(iArr2, objArr2, q7Var.f53254a, iArr, i13, b10, c4558z6);
    }

    public static Field m(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e10) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sb2 = new StringBuilder(A.c.c(11, str) + name.length() + 29 + String.valueOf(string).length());
            G4.A.c(sb2, "Field ", str, " for ", name);
            throw new RuntimeException(J3.B.a(sb2, " not found. Known fields are ", string), e10);
        }
    }

    public static int r(int i10) {
        return (i10 >>> 20) & 255;
    }

    public static boolean s(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof K6) {
            return ((K6) obj).m();
        }
        return true;
    }

    public static int t(long j10, Object obj) {
        return ((Integer) C4416i.i(j10, obj)).intValue();
    }

    public static long u(long j10, Object obj) {
        return ((Long) C4416i.i(j10, obj)).longValue();
    }

    @Override // com.google.android.gms.internal.cast.r7
    public final K6 a() {
        return (K6) ((K6) this.f53194c).l(4, null);
    }

    @Override // com.google.android.gms.internal.cast.r7
    public final boolean b(K6 k10, K6 k11) {
        boolean zA;
        int i10 = 0;
        while (true) {
            int[] iArr = this.f53192a;
            if (i10 < iArr.length) {
                int iQ = q(i10);
                long j10 = iQ & 1048575;
                switch (r(iQ)) {
                    case 0:
                        if (v(k10, k11, i10)) {
                            AbstractC4408h abstractC4408h = C4416i.f53152c;
                            if (Double.doubleToLongBits(abstractC4408h.f(j10, k10)) == Double.doubleToLongBits(abstractC4408h.f(j10, k11))) {
                                continue;
                                i10 += 3;
                            }
                        }
                        break;
                    case 1:
                        if (v(k10, k11, i10)) {
                            AbstractC4408h abstractC4408h2 = C4416i.f53152c;
                            if (Float.floatToIntBits(abstractC4408h2.d(j10, k10)) == Float.floatToIntBits(abstractC4408h2.d(j10, k11))) {
                                continue;
                                i10 += 3;
                            }
                        }
                        break;
                    case 2:
                        if (v(k10, k11, i10) && C4416i.g(j10, k10) == C4416i.g(j10, k11)) {
                            continue;
                            i10 += 3;
                        }
                        break;
                    case 3:
                        if (v(k10, k11, i10) && C4416i.g(j10, k10) == C4416i.g(j10, k11)) {
                            continue;
                            i10 += 3;
                        }
                        break;
                    case 4:
                        if (v(k10, k11, i10) && C4416i.e(j10, k10) == C4416i.e(j10, k11)) {
                            continue;
                            i10 += 3;
                        }
                        break;
                    case 5:
                        if (v(k10, k11, i10) && C4416i.g(j10, k10) == C4416i.g(j10, k11)) {
                            continue;
                            i10 += 3;
                        }
                        break;
                    case 6:
                        if (v(k10, k11, i10) && C4416i.e(j10, k10) == C4416i.e(j10, k11)) {
                            continue;
                            i10 += 3;
                        }
                        break;
                    case 7:
                        if (v(k10, k11, i10)) {
                            AbstractC4408h abstractC4408h3 = C4416i.f53152c;
                            if (abstractC4408h3.b(j10, k10) == abstractC4408h3.b(j10, k11)) {
                                continue;
                                i10 += 3;
                            }
                        }
                        break;
                    case 8:
                        if (v(k10, k11, i10) && s7.a(C4416i.i(j10, k10), C4416i.i(j10, k11))) {
                            continue;
                            i10 += 3;
                        }
                        break;
                    case 9:
                        if (v(k10, k11, i10) && s7.a(C4416i.i(j10, k10), C4416i.i(j10, k11))) {
                            continue;
                            i10 += 3;
                        }
                        break;
                    case 10:
                        if (v(k10, k11, i10) && s7.a(C4416i.i(j10, k10), C4416i.i(j10, k11))) {
                            continue;
                            i10 += 3;
                        }
                        break;
                    case 11:
                        if (v(k10, k11, i10) && C4416i.e(j10, k10) == C4416i.e(j10, k11)) {
                            continue;
                            i10 += 3;
                        }
                        break;
                    case 12:
                        if (v(k10, k11, i10) && C4416i.e(j10, k10) == C4416i.e(j10, k11)) {
                            continue;
                            i10 += 3;
                        }
                        break;
                    case 13:
                        if (v(k10, k11, i10) && C4416i.e(j10, k10) == C4416i.e(j10, k11)) {
                            continue;
                            i10 += 3;
                        }
                        break;
                    case 14:
                        if (v(k10, k11, i10) && C4416i.g(j10, k10) == C4416i.g(j10, k11)) {
                            continue;
                            i10 += 3;
                        }
                        break;
                    case 15:
                        if (v(k10, k11, i10) && C4416i.e(j10, k10) == C4416i.e(j10, k11)) {
                            continue;
                            i10 += 3;
                        }
                        break;
                    case 16:
                        if (v(k10, k11, i10) && C4416i.g(j10, k10) == C4416i.g(j10, k11)) {
                            continue;
                            i10 += 3;
                        }
                        break;
                    case 17:
                        if (v(k10, k11, i10) && s7.a(C4416i.i(j10, k10), C4416i.i(j10, k11))) {
                            continue;
                            i10 += 3;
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
                        zA = s7.a(C4416i.i(j10, k10), C4416i.i(j10, k11));
                        break;
                    case 50:
                        zA = s7.a(C4416i.i(j10, k10), C4416i.i(j10, k11));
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
                        if (C4416i.e(j11, k10) == C4416i.e(j11, k11) && s7.a(C4416i.i(j10, k10), C4416i.i(j10, k11))) {
                            continue;
                            i10 += 3;
                        }
                        break;
                    default:
                        continue;
                        i10 += 3;
                        break;
                }
                if (zA) {
                    i10 += 3;
                }
            } else if (k10.zzc.equals(k11.zzc)) {
                if (this.f53195d) {
                    return ((I6) k10).zzb.equals(((I6) k11).zzb);
                }
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // com.google.android.gms.internal.cast.r7
    public final void c(Object obj, Object obj2) {
        Object obj3;
        if (!s(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
        obj2.getClass();
        int i10 = 0;
        while (true) {
            int[] iArr = this.f53192a;
            if (i10 >= iArr.length) {
                Object obj4 = obj;
                s7.b(obj4, obj2);
                if (!this.f53195d || ((I6) obj2).zzb.f52878a.isEmpty()) {
                    return;
                }
                throw null;
            }
            int iQ = q(i10);
            int i11 = iQ & 1048575;
            int iR = r(iQ);
            int i12 = iArr[i10];
            long j10 = i11;
            switch (iR) {
                case 0:
                    if (!i(i10, obj2)) {
                        obj3 = obj;
                    } else {
                        AbstractC4408h abstractC4408h = C4416i.f53152c;
                        obj3 = obj;
                        abstractC4408h.g(obj3, j10, abstractC4408h.f(j10, obj2));
                        j(i10, obj3);
                    }
                    break;
                case 1:
                    if (i(i10, obj2)) {
                        AbstractC4408h abstractC4408h2 = C4416i.f53152c;
                        abstractC4408h2.e(obj, j10, abstractC4408h2.d(j10, obj2));
                        j(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (i(i10, obj2)) {
                        C4416i.h(obj, j10, C4416i.g(j10, obj2));
                        j(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (i(i10, obj2)) {
                        C4416i.h(obj, j10, C4416i.g(j10, obj2));
                        j(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (i(i10, obj2)) {
                        C4416i.f(C4416i.e(j10, obj2), j10, obj);
                        j(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (i(i10, obj2)) {
                        C4416i.h(obj, j10, C4416i.g(j10, obj2));
                        j(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (i(i10, obj2)) {
                        C4416i.f(C4416i.e(j10, obj2), j10, obj);
                        j(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (i(i10, obj2)) {
                        AbstractC4408h abstractC4408h3 = C4416i.f53152c;
                        abstractC4408h3.c(abstractC4408h3.b(j10, obj2), j10, obj);
                        j(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (i(i10, obj2)) {
                        C4416i.j(j10, obj, C4416i.i(j10, obj2));
                        j(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    n(obj, i10, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (i(i10, obj2)) {
                        C4416i.j(j10, obj, C4416i.i(j10, obj2));
                        j(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (i(i10, obj2)) {
                        C4416i.f(C4416i.e(j10, obj2), j10, obj);
                        j(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (i(i10, obj2)) {
                        C4416i.f(C4416i.e(j10, obj2), j10, obj);
                        j(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (i(i10, obj2)) {
                        C4416i.f(C4416i.e(j10, obj2), j10, obj);
                        j(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (i(i10, obj2)) {
                        C4416i.h(obj, j10, C4416i.g(j10, obj2));
                        j(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (i(i10, obj2)) {
                        C4416i.f(C4416i.e(j10, obj2), j10, obj);
                        j(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (i(i10, obj2)) {
                        C4416i.h(obj, j10, C4416i.g(j10, obj2));
                        j(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    n(obj, i10, obj2);
                    obj3 = obj;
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
                    P6 p6M = (P6) C4416i.i(j10, obj);
                    P6 p8 = (P6) C4416i.i(j10, obj2);
                    int size = p6M.size();
                    int size2 = p8.size();
                    if (size > 0 && size2 > 0) {
                        if (!p6M.a()) {
                            p6M = p6M.m(size2 + size);
                        }
                        p6M.addAll(p8);
                    }
                    if (size > 0) {
                        p8 = p6M;
                    }
                    C4416i.j(j10, obj, p8);
                    obj3 = obj;
                    break;
                case 50:
                    B1 b10 = s7.f53288a;
                    d7 d7Var = (d7) C4416i.i(j10, obj);
                    d7 d7Var2 = (d7) C4416i.i(j10, obj2);
                    if (!d7Var2.isEmpty()) {
                        if (!d7Var.f53116a) {
                            if (d7Var.isEmpty()) {
                                d7Var = new d7();
                            } else {
                                d7 d7Var3 = new d7(d7Var);
                                d7Var3.f53116a = true;
                                d7Var = d7Var3;
                            }
                        }
                        d7Var.b();
                        if (!d7Var2.isEmpty()) {
                            d7Var.putAll(d7Var2);
                        }
                    }
                    C4416i.j(j10, obj, d7Var);
                    obj3 = obj;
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
                    if (k(i12, i10, obj2)) {
                        C4416i.j(j10, obj, C4416i.i(j10, obj2));
                        C4416i.f(i12, iArr[i10 + 2] & 1048575, obj);
                    }
                    obj3 = obj;
                    break;
                case 60:
                    o(obj, i10, obj2);
                    obj3 = obj;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (k(i12, i10, obj2)) {
                        C4416i.j(j10, obj, C4416i.i(j10, obj2));
                        C4416i.f(i12, iArr[i10 + 2] & 1048575, obj);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    o(obj, i10, obj2);
                    obj3 = obj;
                    break;
                default:
                    obj3 = obj;
                    break;
            }
            i10 += 3;
            obj = obj3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:139:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:196:0x0508  */
    @Override // com.google.android.gms.internal.cast.r7
    public final int d(K6 k10) {
        int i10;
        int iB;
        int iC;
        int iB2;
        int iF;
        int iB3;
        int iZ;
        int i11;
        int iD;
        int iB4;
        int size;
        int iR;
        int iB5;
        int iB6;
        int iB7;
        int size2;
        int iB8;
        int iB9;
        int iD2;
        int iB10;
        int iC2;
        l7<T> l7Var = this;
        K6 k11 = k10;
        Unsafe unsafe = f53191j;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        int iC3 = 0;
        int i15 = 1048575;
        while (true) {
            int[] iArr = l7Var.f53192a;
            if (i13 >= iArr.length) {
                C4376d c4376d = k11.zzc;
                int i16 = c4376d.f53098c;
                if (i16 == -1) {
                    c4376d.f53098c = 0;
                    i16 = 0;
                }
                int i17 = i16 + iC3;
                if (l7Var.f53195d) {
                    t7 t7Var = ((I6) k11).zzb.f52878a;
                    if (t7Var.f53369b > 0) {
                        u7 u7VarB = t7Var.b(0);
                        B6 b10 = (B6) u7VarB.f53328a;
                        Object obj = u7VarB.f53329b;
                        b10.b();
                        throw null;
                    }
                    Iterator<T> it = t7Var.c().iterator();
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        B6 b11 = (B6) entry.getKey();
                        entry.getValue();
                        b11.b();
                        throw null;
                    }
                }
                return i17;
            }
            int iQ = l7Var.q(i13);
            int iR2 = r(iQ);
            int i18 = iArr[i13];
            int i19 = iArr[i13 + 2];
            int i20 = i19 & i12;
            if (iR2 <= 17) {
                if (i20 != i15) {
                    i14 = i20 == i12 ? 0 : unsafe.getInt(k11, i20);
                    i15 = i20;
                }
                i10 = 1 << (i19 >>> 20);
            } else {
                i10 = 0;
            }
            int i21 = iQ & i12;
            if (iR2 >= D6.zzJ.a()) {
                D6.zzW.getClass();
            }
            long j10 = i21;
            switch (iR2) {
                case 0:
                    if (l7Var.w(k11, i13, i15, i14, i10)) {
                        iC3 = C1362t.c(i18 << 3, 8, iC3);
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 1:
                    if (l7Var.w(k11, i13, i15, i14, i10)) {
                        iC3 = C1362t.c(i18 << 3, 4, iC3);
                    }
                    l7Var = this;
                    k11 = k10;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 2:
                    if (l7Var.w(k11, i13, i15, i14, i10)) {
                        long j11 = unsafe.getLong(k11, j10);
                        iB = AbstractC4526v6.b(i18 << 3);
                        iC = AbstractC4526v6.c(j11);
                        iC3 += iC + iB;
                    }
                    l7Var = this;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 3:
                    if (l7Var.w(k11, i13, i15, i14, i10)) {
                        long j12 = unsafe.getLong(k11, j10);
                        iB = AbstractC4526v6.b(i18 << 3);
                        iC = AbstractC4526v6.c(j12);
                        iC3 += iC + iB;
                    }
                    l7Var = this;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 4:
                    if (l7Var.w(k11, i13, i15, i14, i10)) {
                        long j13 = unsafe.getInt(k11, j10);
                        iB = AbstractC4526v6.b(i18 << 3);
                        iC = AbstractC4526v6.c(j13);
                        iC3 += iC + iB;
                    }
                    l7Var = this;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 5:
                    if (l7Var.w(k11, i13, i15, i14, i10)) {
                        iC3 = C1362t.c(i18 << 3, 8, iC3);
                    }
                    l7Var = this;
                    k11 = k10;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 6:
                    if (l7Var.w(k11, i13, i15, i14, i10)) {
                        iC3 = C1362t.c(i18 << 3, 4, iC3);
                    }
                    l7Var = this;
                    k11 = k10;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 7:
                    if (l7Var.w(k11, i13, i15, i14, i10)) {
                        iC3 = C1362t.c(i18 << 3, 1, iC3);
                    }
                    l7Var = this;
                    k11 = k10;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 8:
                    if (l7Var.w(k11, i13, i15, i14, i10)) {
                        int i22 = i18 << 3;
                        Object object = unsafe.getObject(k11, j10);
                        if (object instanceof AbstractC4502s6) {
                            iB2 = AbstractC4526v6.b(i22);
                            iF = ((AbstractC4502s6) object).f();
                            iB3 = AbstractC4526v6.b(iF);
                            iC3 += iB3 + iF + iB2;
                        } else {
                            iB = AbstractC4526v6.b(i22);
                            iC = AbstractC4526v6.d((String) object);
                            iC3 += iC + iB;
                        }
                    }
                    l7Var = this;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 9:
                    if (l7Var.w(k11, i13, i15, i14, i10)) {
                        iZ = s7.z(i18, unsafe.getObject(k11, j10), l7Var.p(i13));
                        iC3 += iZ;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 10:
                    if (l7Var.w(k11, i13, i15, i14, i10)) {
                        AbstractC4502s6 abstractC4502s6 = (AbstractC4502s6) unsafe.getObject(k11, j10);
                        iB2 = AbstractC4526v6.b(i18 << 3);
                        iF = abstractC4502s6.f();
                        iB3 = AbstractC4526v6.b(iF);
                        iC3 += iB3 + iF + iB2;
                    }
                    l7Var = this;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 11:
                    if (l7Var.w(k11, i13, i15, i14, i10)) {
                        iC3 = C1362t.c(unsafe.getInt(k11, j10), AbstractC4526v6.b(i18 << 3), iC3);
                    }
                    l7Var = this;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 12:
                    if (l7Var.w(k11, i13, i15, i14, i10)) {
                        long j14 = unsafe.getInt(k11, j10);
                        iB = AbstractC4526v6.b(i18 << 3);
                        iC = AbstractC4526v6.c(j14);
                        iC3 += iC + iB;
                    }
                    l7Var = this;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 13:
                    if (l7Var.w(k11, i13, i15, i14, i10)) {
                        iC3 = C1362t.c(i18 << 3, 4, iC3);
                    }
                    l7Var = this;
                    k11 = k10;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 14:
                    if (l7Var.w(k11, i13, i15, i14, i10)) {
                        iC3 = C1362t.c(i18 << 3, 8, iC3);
                    }
                    l7Var = this;
                    k11 = k10;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 15:
                    if (l7Var.w(k11, i13, i15, i14, i10)) {
                        int i23 = unsafe.getInt(k11, j10);
                        iC3 = C1362t.c((i23 >> 31) ^ (i23 + i23), AbstractC4526v6.b(i18 << 3), iC3);
                    }
                    l7Var = this;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 16:
                    if (l7Var.w(k11, i13, i15, i14, i10)) {
                        long j15 = unsafe.getLong(k11, j10);
                        iB = AbstractC4526v6.b(i18 << 3);
                        iC = AbstractC4526v6.c((j15 >> 63) ^ (j15 + j15));
                        iC3 += iC + iB;
                    }
                    l7Var = this;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 17:
                    if (l7Var.w(k11, i13, i15, i14, i10)) {
                        i7 i7Var = (i7) unsafe.getObject(k11, j10);
                        r7 r7VarP = l7Var.p(i13);
                        B1 b12 = s7.f53288a;
                        int iB11 = AbstractC4526v6.b(i18 << 3);
                        i11 = iB11 + iB11;
                        iD = ((AbstractC4431j6) i7Var).d(r7VarP);
                        iZ = iD + i11;
                        iC3 += iZ;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 18:
                    iZ = s7.y(i18, (List) unsafe.getObject(k11, j10));
                    iC3 += iZ;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 19:
                    iZ = s7.x(i18, (List) unsafe.getObject(k11, j10));
                    iC3 += iZ;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(k11, j10);
                    B1 b13 = s7.f53288a;
                    if (list.size() == 0) {
                        iB4 = 0;
                    } else {
                        iB4 = (AbstractC4526v6.b(i18 << 3) * list.size()) + s7.q(list);
                    }
                    iC3 += iB4;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(k11, j10);
                    B1 b14 = s7.f53288a;
                    size = list2.size();
                    if (size == 0) {
                        iB6 = 0;
                    } else {
                        iR = s7.r(list2);
                        iB5 = AbstractC4526v6.b(i18 << 3);
                        iB6 = (iB5 * size) + iR;
                    }
                    iC3 += iB6;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(k11, j10);
                    B1 b15 = s7.f53288a;
                    size = list3.size();
                    if (size == 0) {
                        iB6 = 0;
                    } else {
                        iR = s7.u(list3);
                        iB5 = AbstractC4526v6.b(i18 << 3);
                        iB6 = (iB5 * size) + iR;
                    }
                    iC3 += iB6;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 23:
                    iZ = s7.y(i18, (List) unsafe.getObject(k11, j10));
                    iC3 += iZ;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 24:
                    iZ = s7.x(i18, (List) unsafe.getObject(k11, j10));
                    iC3 += iZ;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(k11, j10);
                    B1 b16 = s7.f53288a;
                    int size3 = list4.size();
                    if (size3 == 0) {
                        iB4 = 0;
                    } else {
                        iB4 = (AbstractC4526v6.b(i18 << 3) + 1) * size3;
                    }
                    iC3 += iB4;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(k11, j10);
                    B1 b17 = s7.f53288a;
                    int size4 = list5.size();
                    if (size4 == 0) {
                        iB6 = 0;
                    } else {
                        iB6 = AbstractC4526v6.b(i18 << 3) * size4;
                        if (list5 instanceof X6) {
                            X6 x10 = (X6) list5;
                            for (int i24 = 0; i24 < size4; i24++) {
                                Object objA = x10.a();
                                if (objA instanceof AbstractC4502s6) {
                                    int iF2 = ((AbstractC4502s6) objA).f();
                                    iB6 = C1362t.c(iF2, iF2, iB6);
                                } else {
                                    iB6 = AbstractC4526v6.d((String) objA) + iB6;
                                }
                            }
                        } else {
                            for (int i25 = 0; i25 < size4; i25++) {
                                Object obj2 = list5.get(i25);
                                if (obj2 instanceof AbstractC4502s6) {
                                    int iF3 = ((AbstractC4502s6) obj2).f();
                                    iB6 = C1362t.c(iF3, iF3, iB6);
                                } else {
                                    iB6 = AbstractC4526v6.d((String) obj2) + iB6;
                                }
                            }
                        }
                    }
                    iC3 += iB6;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 27:
                    List list6 = (List) unsafe.getObject(k11, j10);
                    r7 r7VarP2 = l7Var.p(i13);
                    B1 b18 = s7.f53288a;
                    int size5 = list6.size();
                    if (size5 == 0) {
                        iB7 = 0;
                    } else {
                        iB7 = AbstractC4526v6.b(i18 << 3) * size5;
                        for (int i26 = 0; i26 < size5; i26++) {
                            Object obj3 = list6.get(i26);
                            if (obj3 instanceof W6) {
                                int iA = ((W6) obj3).a();
                                iB7 = C1362t.c(iA, iA, iB7);
                            } else {
                                int iD3 = ((AbstractC4431j6) obj3).d(r7VarP2);
                                iB7 = C1362t.c(iD3, iD3, iB7);
                            }
                        }
                    }
                    iC3 += iB7;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(k11, j10);
                    B1 b19 = s7.f53288a;
                    int size6 = list7.size();
                    if (size6 == 0) {
                        iB6 = 0;
                    } else {
                        iB6 = AbstractC4526v6.b(i18 << 3) * size6;
                        for (int i27 = 0; i27 < list7.size(); i27++) {
                            int iF4 = ((AbstractC4502s6) list7.get(i27)).f();
                            iB6 = C1362t.c(iF4, iF4, iB6);
                        }
                    }
                    iC3 += iB6;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(k11, j10);
                    B1 b20 = s7.f53288a;
                    size = list8.size();
                    if (size == 0) {
                        iB6 = 0;
                    } else {
                        iR = s7.v(list8);
                        iB5 = AbstractC4526v6.b(i18 << 3);
                        iB6 = (iB5 * size) + iR;
                    }
                    iC3 += iB6;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(k11, j10);
                    B1 b21 = s7.f53288a;
                    size = list9.size();
                    if (size == 0) {
                        iB6 = 0;
                    } else {
                        iR = s7.t(list9);
                        iB5 = AbstractC4526v6.b(i18 << 3);
                        iB6 = (iB5 * size) + iR;
                    }
                    iC3 += iB6;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 31:
                    iZ = s7.x(i18, (List) unsafe.getObject(k11, j10));
                    iC3 += iZ;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 32:
                    iZ = s7.y(i18, (List) unsafe.getObject(k11, j10));
                    iC3 += iZ;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(k11, j10);
                    B1 b22 = s7.f53288a;
                    size = list10.size();
                    if (size == 0) {
                        iB6 = 0;
                    } else {
                        iR = s7.w(list10);
                        iB5 = AbstractC4526v6.b(i18 << 3);
                        iB6 = (iB5 * size) + iR;
                    }
                    iC3 += iB6;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 34:
                    List list11 = (List) unsafe.getObject(k11, j10);
                    B1 b23 = s7.f53288a;
                    size = list11.size();
                    if (size == 0) {
                        iB6 = 0;
                    } else {
                        iR = s7.s(list11);
                        iB5 = AbstractC4526v6.b(i18 << 3);
                        iB6 = (iB5 * size) + iR;
                    }
                    iC3 += iB6;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 35:
                    List list12 = (List) unsafe.getObject(k11, j10);
                    B1 b24 = s7.f53288a;
                    size2 = list12.size() * 8;
                    if (size2 > 0) {
                        iB8 = AbstractC4526v6.b(i18 << 3);
                        iB9 = AbstractC4526v6.b(size2);
                        iC3 += iB9 + iB8 + size2;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 36:
                    List list13 = (List) unsafe.getObject(k11, j10);
                    B1 b25 = s7.f53288a;
                    size2 = list13.size() * 4;
                    if (size2 > 0) {
                        iB8 = AbstractC4526v6.b(i18 << 3);
                        iB9 = AbstractC4526v6.b(size2);
                        iC3 += iB9 + iB8 + size2;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 37:
                    size2 = s7.q((List) unsafe.getObject(k11, j10));
                    if (size2 > 0) {
                        iB8 = AbstractC4526v6.b(i18 << 3);
                        iB9 = AbstractC4526v6.b(size2);
                        iC3 += iB9 + iB8 + size2;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 38:
                    size2 = s7.r((List) unsafe.getObject(k11, j10));
                    if (size2 > 0) {
                        iB8 = AbstractC4526v6.b(i18 << 3);
                        iB9 = AbstractC4526v6.b(size2);
                        iC3 += iB9 + iB8 + size2;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 39:
                    size2 = s7.u((List) unsafe.getObject(k11, j10));
                    if (size2 > 0) {
                        iB8 = AbstractC4526v6.b(i18 << 3);
                        iB9 = AbstractC4526v6.b(size2);
                        iC3 += iB9 + iB8 + size2;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 40:
                    List list14 = (List) unsafe.getObject(k11, j10);
                    B1 b26 = s7.f53288a;
                    size2 = list14.size() * 8;
                    if (size2 > 0) {
                        iB8 = AbstractC4526v6.b(i18 << 3);
                        iB9 = AbstractC4526v6.b(size2);
                        iC3 += iB9 + iB8 + size2;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 41:
                    List list15 = (List) unsafe.getObject(k11, j10);
                    B1 b27 = s7.f53288a;
                    size2 = list15.size() * 4;
                    if (size2 > 0) {
                        iB8 = AbstractC4526v6.b(i18 << 3);
                        iB9 = AbstractC4526v6.b(size2);
                        iC3 += iB9 + iB8 + size2;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 42:
                    List list16 = (List) unsafe.getObject(k11, j10);
                    B1 b28 = s7.f53288a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        iB8 = AbstractC4526v6.b(i18 << 3);
                        iB9 = AbstractC4526v6.b(size2);
                        iC3 += iB9 + iB8 + size2;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 43:
                    size2 = s7.v((List) unsafe.getObject(k11, j10));
                    if (size2 > 0) {
                        iB8 = AbstractC4526v6.b(i18 << 3);
                        iB9 = AbstractC4526v6.b(size2);
                        iC3 += iB9 + iB8 + size2;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 44:
                    size2 = s7.t((List) unsafe.getObject(k11, j10));
                    if (size2 > 0) {
                        iB8 = AbstractC4526v6.b(i18 << 3);
                        iB9 = AbstractC4526v6.b(size2);
                        iC3 += iB9 + iB8 + size2;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 45:
                    List list17 = (List) unsafe.getObject(k11, j10);
                    B1 b29 = s7.f53288a;
                    size2 = list17.size() * 4;
                    if (size2 > 0) {
                        iB8 = AbstractC4526v6.b(i18 << 3);
                        iB9 = AbstractC4526v6.b(size2);
                        iC3 += iB9 + iB8 + size2;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 46:
                    List list18 = (List) unsafe.getObject(k11, j10);
                    B1 b30 = s7.f53288a;
                    size2 = list18.size() * 8;
                    if (size2 > 0) {
                        iB8 = AbstractC4526v6.b(i18 << 3);
                        iB9 = AbstractC4526v6.b(size2);
                        iC3 += iB9 + iB8 + size2;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 47:
                    size2 = s7.w((List) unsafe.getObject(k11, j10));
                    if (size2 > 0) {
                        iB8 = AbstractC4526v6.b(i18 << 3);
                        iB9 = AbstractC4526v6.b(size2);
                        iC3 += iB9 + iB8 + size2;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 48:
                    size2 = s7.s((List) unsafe.getObject(k11, j10));
                    if (size2 > 0) {
                        iB8 = AbstractC4526v6.b(i18 << 3);
                        iB9 = AbstractC4526v6.b(size2);
                        iC3 += iB9 + iB8 + size2;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 49:
                    List list19 = (List) unsafe.getObject(k11, j10);
                    r7 r7VarP3 = l7Var.p(i13);
                    B1 b31 = s7.f53288a;
                    int size7 = list19.size();
                    if (size7 == 0) {
                        iD2 = 0;
                    } else {
                        iD2 = 0;
                        for (int i28 = 0; i28 < size7; i28++) {
                            i7 i7Var2 = (i7) list19.get(i28);
                            int iB12 = AbstractC4526v6.b(i18 << 3);
                            iD2 += ((AbstractC4431j6) i7Var2).d(r7VarP3) + iB12 + iB12;
                        }
                    }
                    iC3 += iD2;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 50:
                    int i29 = i13 / 3;
                    d7 d7Var = (d7) unsafe.getObject(k11, j10);
                    if (d7Var.isEmpty()) {
                        continue;
                    } else {
                        Iterator it2 = d7Var.entrySet().iterator();
                        if (it2.hasNext()) {
                            Map.Entry entry2 = (Map.Entry) it2.next();
                            entry2.getKey();
                            entry2.getValue();
                            throw null;
                        }
                    }
                    i13 += 3;
                    i12 = 1048575;
                case 51:
                    if (l7Var.k(i18, i13, k11)) {
                        iC3 = C1362t.c(i18 << 3, 8, iC3);
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 52:
                    if (l7Var.k(i18, i13, k11)) {
                        iC3 = C1362t.c(i18 << 3, 4, iC3);
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 53:
                    if (l7Var.k(i18, i13, k11)) {
                        long jU = u(j10, k11);
                        iB10 = AbstractC4526v6.b(i18 << 3);
                        iC2 = AbstractC4526v6.c(jU);
                        iC3 += iC2 + iB10;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 54:
                    if (l7Var.k(i18, i13, k11)) {
                        long jU2 = u(j10, k11);
                        iB10 = AbstractC4526v6.b(i18 << 3);
                        iC2 = AbstractC4526v6.c(jU2);
                        iC3 += iC2 + iB10;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 55:
                    if (l7Var.k(i18, i13, k11)) {
                        long jT = t(j10, k11);
                        iB10 = AbstractC4526v6.b(i18 << 3);
                        iC2 = AbstractC4526v6.c(jT);
                        iC3 += iC2 + iB10;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 56:
                    if (l7Var.k(i18, i13, k11)) {
                        iC3 = C1362t.c(i18 << 3, 8, iC3);
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 57:
                    if (l7Var.k(i18, i13, k11)) {
                        iC3 = C1362t.c(i18 << 3, 4, iC3);
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 58:
                    if (l7Var.k(i18, i13, k11)) {
                        iC3 = C1362t.c(i18 << 3, 1, iC3);
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 59:
                    if (l7Var.k(i18, i13, k11)) {
                        int i30 = i18 << 3;
                        Object object2 = unsafe.getObject(k11, j10);
                        if (object2 instanceof AbstractC4502s6) {
                            size2 = AbstractC4526v6.b(i30);
                            iB8 = ((AbstractC4502s6) object2).f();
                            iB9 = AbstractC4526v6.b(iB8);
                            iC3 += iB9 + iB8 + size2;
                        } else {
                            iB10 = AbstractC4526v6.b(i30);
                            iC2 = AbstractC4526v6.d((String) object2);
                            iC3 += iC2 + iB10;
                        }
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 60:
                    if (l7Var.k(i18, i13, k11)) {
                        iZ = s7.z(i18, unsafe.getObject(k11, j10), l7Var.p(i13));
                        iC3 += iZ;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 61:
                    if (l7Var.k(i18, i13, k11)) {
                        AbstractC4502s6 abstractC4502s7 = (AbstractC4502s6) unsafe.getObject(k11, j10);
                        size2 = AbstractC4526v6.b(i18 << 3);
                        iB8 = abstractC4502s7.f();
                        iB9 = AbstractC4526v6.b(iB8);
                        iC3 += iB9 + iB8 + size2;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 62:
                    if (l7Var.k(i18, i13, k11)) {
                        iC3 = C1362t.c(t(j10, k11), AbstractC4526v6.b(i18 << 3), iC3);
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 63:
                    if (l7Var.k(i18, i13, k11)) {
                        long jT2 = t(j10, k11);
                        iB10 = AbstractC4526v6.b(i18 << 3);
                        iC2 = AbstractC4526v6.c(jT2);
                        iC3 += iC2 + iB10;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 64:
                    if (l7Var.k(i18, i13, k11)) {
                        iC3 = C1362t.c(i18 << 3, 4, iC3);
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 65:
                    if (l7Var.k(i18, i13, k11)) {
                        iC3 = C1362t.c(i18 << 3, 8, iC3);
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 66:
                    if (l7Var.k(i18, i13, k11)) {
                        int iT = t(j10, k11);
                        iC3 = C1362t.c((iT >> 31) ^ (iT + iT), AbstractC4526v6.b(i18 << 3), iC3);
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 67:
                    if (l7Var.k(i18, i13, k11)) {
                        long jU3 = u(j10, k11);
                        iB10 = AbstractC4526v6.b(i18 << 3);
                        iC2 = AbstractC4526v6.c((jU3 >> 63) ^ (jU3 + jU3));
                        iC3 += iC2 + iB10;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 68:
                    if (l7Var.k(i18, i13, k11)) {
                        i7 i7Var3 = (i7) unsafe.getObject(k11, j10);
                        r7 r7VarP4 = l7Var.p(i13);
                        B1 b32 = s7.f53288a;
                        int iB13 = AbstractC4526v6.b(i18 << 3);
                        i11 = iB13 + iB13;
                        iD = ((AbstractC4431j6) i7Var3).d(r7VarP4);
                        iZ = iD + i11;
                        iC3 += iZ;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                default:
                    i13 += 3;
                    i12 = 1048575;
                    break;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00db A[PHI: r1
      0x00db: PHI (r1v36 int) = (r1v12 int), (r1v37 int) binds: [B:85:0x01ea, B:43:0x00d9] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.gms.internal.cast.r7
    public final int e(K6 k10) {
        int i10;
        long jDoubleToLongBits;
        int i11;
        int iFloatToIntBits;
        int i12;
        int i13;
        int i14 = 0;
        int i15 = 0;
        while (true) {
            int[] iArr = this.f53192a;
            if (i14 >= iArr.length) {
                k10.zzc.getClass();
                int i16 = (i15 * 53) + 506991;
                if (!this.f53195d) {
                    return i16;
                }
                return ((I6) k10).zzb.f52878a.hashCode() + (i16 * 53);
            }
            int iQ = q(i14);
            int i17 = 1048575 & iQ;
            int iR = r(iQ);
            int i18 = iArr[i14];
            long j10 = i17;
            int i19 = 1237;
            int iHashCode = 37;
            switch (iR) {
                case 0:
                    i10 = i15 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(C4416i.f53152c.f(j10, k10));
                    Charset charset = Q6.f52973a;
                    i15 = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 1:
                    i11 = i15 * 53;
                    iFloatToIntBits = Float.floatToIntBits(C4416i.f53152c.d(j10, k10));
                    i15 = iFloatToIntBits + i11;
                    break;
                case 2:
                    i10 = i15 * 53;
                    jDoubleToLongBits = C4416i.g(j10, k10);
                    Charset charset2 = Q6.f52973a;
                    i15 = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 3:
                    i10 = i15 * 53;
                    jDoubleToLongBits = C4416i.g(j10, k10);
                    Charset charset3 = Q6.f52973a;
                    i15 = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 4:
                    i11 = i15 * 53;
                    iFloatToIntBits = C4416i.e(j10, k10);
                    i15 = iFloatToIntBits + i11;
                    break;
                case 5:
                    i10 = i15 * 53;
                    jDoubleToLongBits = C4416i.g(j10, k10);
                    Charset charset4 = Q6.f52973a;
                    i15 = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 6:
                    i11 = i15 * 53;
                    iFloatToIntBits = C4416i.e(j10, k10);
                    i15 = iFloatToIntBits + i11;
                    break;
                case 7:
                    i12 = i15 * 53;
                    boolean zB = C4416i.f53152c.b(j10, k10);
                    Charset charset5 = Q6.f52973a;
                    if (zB) {
                        i19 = 1231;
                    }
                    i15 = i19 + i12;
                    break;
                case 8:
                    i11 = i15 * 53;
                    iFloatToIntBits = ((String) C4416i.i(j10, k10)).hashCode();
                    i15 = iFloatToIntBits + i11;
                    break;
                case 9:
                    i13 = i15 * 53;
                    Object objI = C4416i.i(j10, k10);
                    if (objI != null) {
                        iHashCode = objI.hashCode();
                    }
                    i15 = i13 + iHashCode;
                    break;
                case 10:
                    i11 = i15 * 53;
                    iFloatToIntBits = C4416i.i(j10, k10).hashCode();
                    i15 = iFloatToIntBits + i11;
                    break;
                case 11:
                    i11 = i15 * 53;
                    iFloatToIntBits = C4416i.e(j10, k10);
                    i15 = iFloatToIntBits + i11;
                    break;
                case 12:
                    i11 = i15 * 53;
                    iFloatToIntBits = C4416i.e(j10, k10);
                    i15 = iFloatToIntBits + i11;
                    break;
                case 13:
                    i11 = i15 * 53;
                    iFloatToIntBits = C4416i.e(j10, k10);
                    i15 = iFloatToIntBits + i11;
                    break;
                case 14:
                    i10 = i15 * 53;
                    jDoubleToLongBits = C4416i.g(j10, k10);
                    Charset charset6 = Q6.f52973a;
                    i15 = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 15:
                    i11 = i15 * 53;
                    iFloatToIntBits = C4416i.e(j10, k10);
                    i15 = iFloatToIntBits + i11;
                    break;
                case 16:
                    i10 = i15 * 53;
                    jDoubleToLongBits = C4416i.g(j10, k10);
                    Charset charset7 = Q6.f52973a;
                    i15 = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 17:
                    i13 = i15 * 53;
                    Object objI2 = C4416i.i(j10, k10);
                    if (objI2 != null) {
                        iHashCode = objI2.hashCode();
                    }
                    i15 = i13 + iHashCode;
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
                    i11 = i15 * 53;
                    iFloatToIntBits = C4416i.i(j10, k10).hashCode();
                    i15 = iFloatToIntBits + i11;
                    break;
                case 50:
                    i11 = i15 * 53;
                    iFloatToIntBits = C4416i.i(j10, k10).hashCode();
                    i15 = iFloatToIntBits + i11;
                    break;
                case 51:
                    if (k(i18, i14, k10)) {
                        i10 = i15 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(((Double) C4416i.i(j10, k10)).doubleValue());
                        Charset charset8 = Q6.f52973a;
                        i15 = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 52:
                    if (k(i18, i14, k10)) {
                        i11 = i15 * 53;
                        iFloatToIntBits = Float.floatToIntBits(((Float) C4416i.i(j10, k10)).floatValue());
                        i15 = iFloatToIntBits + i11;
                    }
                    break;
                case 53:
                    if (k(i18, i14, k10)) {
                        i10 = i15 * 53;
                        jDoubleToLongBits = u(j10, k10);
                        Charset charset9 = Q6.f52973a;
                        i15 = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 54:
                    if (k(i18, i14, k10)) {
                        i10 = i15 * 53;
                        jDoubleToLongBits = u(j10, k10);
                        Charset charset10 = Q6.f52973a;
                        i15 = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 55:
                    if (k(i18, i14, k10)) {
                        i11 = i15 * 53;
                        iFloatToIntBits = t(j10, k10);
                        i15 = iFloatToIntBits + i11;
                    }
                    break;
                case 56:
                    if (k(i18, i14, k10)) {
                        i10 = i15 * 53;
                        jDoubleToLongBits = u(j10, k10);
                        Charset charset11 = Q6.f52973a;
                        i15 = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 57:
                    if (k(i18, i14, k10)) {
                        i11 = i15 * 53;
                        iFloatToIntBits = t(j10, k10);
                        i15 = iFloatToIntBits + i11;
                    }
                    break;
                case 58:
                    if (k(i18, i14, k10)) {
                        i12 = i15 * 53;
                        boolean zBooleanValue = ((Boolean) C4416i.i(j10, k10)).booleanValue();
                        Charset charset12 = Q6.f52973a;
                        if (zBooleanValue) {
                            i19 = 1231;
                        }
                        i15 = i19 + i12;
                    }
                    break;
                case 59:
                    if (k(i18, i14, k10)) {
                        i11 = i15 * 53;
                        iFloatToIntBits = ((String) C4416i.i(j10, k10)).hashCode();
                        i15 = iFloatToIntBits + i11;
                    }
                    break;
                case 60:
                    if (k(i18, i14, k10)) {
                        i11 = i15 * 53;
                        iFloatToIntBits = C4416i.i(j10, k10).hashCode();
                        i15 = iFloatToIntBits + i11;
                    }
                    break;
                case 61:
                    if (k(i18, i14, k10)) {
                        i11 = i15 * 53;
                        iFloatToIntBits = C4416i.i(j10, k10).hashCode();
                        i15 = iFloatToIntBits + i11;
                    }
                    break;
                case 62:
                    if (k(i18, i14, k10)) {
                        i11 = i15 * 53;
                        iFloatToIntBits = t(j10, k10);
                        i15 = iFloatToIntBits + i11;
                    }
                    break;
                case 63:
                    if (k(i18, i14, k10)) {
                        i11 = i15 * 53;
                        iFloatToIntBits = t(j10, k10);
                        i15 = iFloatToIntBits + i11;
                    }
                    break;
                case 64:
                    if (k(i18, i14, k10)) {
                        i11 = i15 * 53;
                        iFloatToIntBits = t(j10, k10);
                        i15 = iFloatToIntBits + i11;
                    }
                    break;
                case 65:
                    if (k(i18, i14, k10)) {
                        i10 = i15 * 53;
                        jDoubleToLongBits = u(j10, k10);
                        Charset charset13 = Q6.f52973a;
                        i15 = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 66:
                    if (k(i18, i14, k10)) {
                        i11 = i15 * 53;
                        iFloatToIntBits = t(j10, k10);
                        i15 = iFloatToIntBits + i11;
                    }
                    break;
                case 67:
                    if (k(i18, i14, k10)) {
                        i10 = i15 * 53;
                        jDoubleToLongBits = u(j10, k10);
                        Charset charset14 = Q6.f52973a;
                        i15 = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 68:
                    if (k(i18, i14, k10)) {
                        i11 = i15 * 53;
                        iFloatToIntBits = C4416i.i(j10, k10).hashCode();
                        i15 = iFloatToIntBits + i11;
                    }
                    break;
            }
            i14 += 3;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.google.android.gms.internal.cast.r7
    public final void f(Object obj, C4534w6 c4534w6) throws IOException {
        Map.Entry entry;
        boolean z10;
        int i10;
        boolean z11;
        l7<T> l7Var = this;
        if (l7Var.f53195d) {
            C6 c10 = ((I6) obj).zzb;
            if (c10.f52878a.isEmpty()) {
                entry = null;
            } else {
                entry = (Map.Entry) c10.b().next();
            }
        } else {
            entry = null;
        }
        Unsafe unsafe = f53191j;
        int i11 = 1048575;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        while (true) {
            int[] iArr = l7Var.f53192a;
            if (i13 >= iArr.length) {
                if (entry == null) {
                    C4376d c4376d = ((K6) obj).zzc;
                    return;
                } else {
                    throw null;
                }
            }
            int iQ = l7Var.q(i13);
            int iR = r(iQ);
            int i15 = iArr[i13];
            if (iR <= 17) {
                int i16 = iArr[i13 + 2];
                z10 = true;
                int i17 = i16 & i11;
                if (i17 != i12) {
                    i14 = i17 == i11 ? 0 : unsafe.getInt(obj, i17);
                    i12 = i17;
                }
                i10 = 1 << (i16 >>> 20);
            } else {
                z10 = true;
                i10 = 0;
            }
            if (entry != null) {
                throw null;
            }
            long j10 = iQ & i11;
            C4510t6 c4510t6 = c4534w6.f53357a;
            switch (iR) {
                case 0:
                    if (l7Var.w(obj, i13, i12, i14, i10)) {
                        c4510t6.j(i15, Double.doubleToRawLongBits(C4416i.f53152c.f(j10, obj)));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 1:
                    if (l7Var.w(obj, i13, i12, i14, i10)) {
                        c4510t6.h(i15, Float.floatToRawIntBits(C4416i.f53152c.d(j10, obj)));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 2:
                    if (l7Var.w(obj, i13, i12, i14, i10)) {
                        c4510t6.i(i15, unsafe.getLong(obj, j10));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 3:
                    if (l7Var.w(obj, i13, i12, i14, i10)) {
                        c4510t6.i(i15, unsafe.getLong(obj, j10));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 4:
                    if (l7Var.w(obj, i13, i12, i14, i10)) {
                        c4510t6.f(i15, unsafe.getInt(obj, j10));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 5:
                    if (l7Var.w(obj, i13, i12, i14, i10)) {
                        c4510t6.j(i15, unsafe.getLong(obj, j10));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 6:
                    if (l7Var.w(obj, i13, i12, i14, i10)) {
                        c4510t6.h(i15, unsafe.getInt(obj, j10));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 7:
                    if (l7Var.w(obj, i13, i12, i14, i10)) {
                        c4510t6.k(i15, C4416i.f53152c.b(j10, obj));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 8:
                    if (l7Var.w(obj, i13, i12, i14, i10)) {
                        Object object = unsafe.getObject(obj, j10);
                        if (object instanceof String) {
                            c4510t6.l(i15, (String) object);
                        } else {
                            c4510t6.m(i15, (AbstractC4502s6) object);
                        }
                    }
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 9:
                    if (l7Var.w(obj, i13, i12, i14, i10)) {
                        c4534w6.a(i15, unsafe.getObject(obj, j10), l7Var.p(i13));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 10:
                    if (l7Var.w(obj, i13, i12, i14, i10)) {
                        c4510t6.m(i15, (AbstractC4502s6) unsafe.getObject(obj, j10));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 11:
                    if (l7Var.w(obj, i13, i12, i14, i10)) {
                        c4510t6.g(i15, unsafe.getInt(obj, j10));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 12:
                    if (l7Var.w(obj, i13, i12, i14, i10)) {
                        c4510t6.f(i15, unsafe.getInt(obj, j10));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 13:
                    if (l7Var.w(obj, i13, i12, i14, i10)) {
                        c4510t6.h(i15, unsafe.getInt(obj, j10));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 14:
                    if (l7Var.w(obj, i13, i12, i14, i10)) {
                        c4510t6.j(i15, unsafe.getLong(obj, j10));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 15:
                    if (l7Var.w(obj, i13, i12, i14, i10)) {
                        int i18 = unsafe.getInt(obj, j10);
                        c4510t6.g(i15, (i18 >> 31) ^ (i18 + i18));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 16:
                    if (l7Var.w(obj, i13, i12, i14, i10)) {
                        long j11 = unsafe.getLong(obj, j10);
                        c4510t6.i(i15, (j11 + j11) ^ (j11 >> 63));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 17:
                    if (l7Var.w(obj, i13, i12, i14, i10)) {
                        Object object2 = unsafe.getObject(obj, j10);
                        c4510t6.e(i15, 3);
                        l7Var.p(i13).f((AbstractC4431j6) object2, c4534w6);
                        c4510t6.e(i15, 4);
                    }
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 18:
                    s7.c(iArr[i13], (List) unsafe.getObject(obj, j10), c4534w6, false);
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 19:
                    s7.d(iArr[i13], (List) unsafe.getObject(obj, j10), c4534w6, false);
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 20:
                    s7.e(iArr[i13], (List) unsafe.getObject(obj, j10), c4534w6, false);
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 21:
                    s7.f(iArr[i13], (List) unsafe.getObject(obj, j10), c4534w6, false);
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 22:
                    s7.j(iArr[i13], (List) unsafe.getObject(obj, j10), c4534w6, false);
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 23:
                    s7.h(iArr[i13], (List) unsafe.getObject(obj, j10), c4534w6, false);
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 24:
                    s7.m(iArr[i13], (List) unsafe.getObject(obj, j10), c4534w6, false);
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 25:
                    s7.p(iArr[i13], (List) unsafe.getObject(obj, j10), c4534w6, false);
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 26:
                    int i19 = iArr[i13];
                    List list = (List) unsafe.getObject(obj, j10);
                    B1 b10 = s7.f53288a;
                    if (list != null && !list.isEmpty()) {
                        if (list instanceof X6) {
                            X6 x10 = (X6) list;
                            for (int i20 = 0; i20 < list.size(); i20++) {
                                Object objA = x10.a();
                                if (objA instanceof String) {
                                    c4510t6.l(i19, (String) objA);
                                } else {
                                    c4510t6.m(i19, (AbstractC4502s6) objA);
                                }
                            }
                        } else {
                            for (int i21 = 0; i21 < list.size(); i21++) {
                                c4510t6.l(i19, (String) list.get(i21));
                            }
                        }
                    }
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 27:
                    int i22 = iArr[i13];
                    List list2 = (List) unsafe.getObject(obj, j10);
                    r7 r7VarP = l7Var.p(i13);
                    B1 b11 = s7.f53288a;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i23 = 0; i23 < list2.size(); i23++) {
                            c4534w6.a(i22, list2.get(i23), r7VarP);
                        }
                    }
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 28:
                    int i24 = iArr[i13];
                    List list3 = (List) unsafe.getObject(obj, j10);
                    B1 b12 = s7.f53288a;
                    if (list3 != null && !list3.isEmpty()) {
                        for (int i25 = 0; i25 < list3.size(); i25++) {
                            c4510t6.m(i24, (AbstractC4502s6) list3.get(i25));
                        }
                    }
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 29:
                    z11 = false;
                    s7.k(iArr[i13], (List) unsafe.getObject(obj, j10), c4534w6, false);
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 30:
                    z11 = false;
                    s7.o(iArr[i13], (List) unsafe.getObject(obj, j10), c4534w6, false);
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 31:
                    z11 = false;
                    s7.n(iArr[i13], (List) unsafe.getObject(obj, j10), c4534w6, false);
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 32:
                    z11 = false;
                    s7.i(iArr[i13], (List) unsafe.getObject(obj, j10), c4534w6, false);
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 33:
                    z11 = false;
                    s7.l(iArr[i13], (List) unsafe.getObject(obj, j10), c4534w6, false);
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 34:
                    z11 = false;
                    s7.g(iArr[i13], (List) unsafe.getObject(obj, j10), c4534w6, false);
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 35:
                    s7.c(iArr[i13], (List) unsafe.getObject(obj, j10), c4534w6, z10);
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 36:
                    s7.d(iArr[i13], (List) unsafe.getObject(obj, j10), c4534w6, z10);
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 37:
                    s7.e(iArr[i13], (List) unsafe.getObject(obj, j10), c4534w6, z10);
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 38:
                    s7.f(iArr[i13], (List) unsafe.getObject(obj, j10), c4534w6, z10);
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 39:
                    s7.j(iArr[i13], (List) unsafe.getObject(obj, j10), c4534w6, z10);
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 40:
                    s7.h(iArr[i13], (List) unsafe.getObject(obj, j10), c4534w6, z10);
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 41:
                    s7.m(iArr[i13], (List) unsafe.getObject(obj, j10), c4534w6, z10);
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 42:
                    s7.p(iArr[i13], (List) unsafe.getObject(obj, j10), c4534w6, z10);
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 43:
                    s7.k(iArr[i13], (List) unsafe.getObject(obj, j10), c4534w6, z10);
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 44:
                    s7.o(iArr[i13], (List) unsafe.getObject(obj, j10), c4534w6, z10);
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 45:
                    s7.n(iArr[i13], (List) unsafe.getObject(obj, j10), c4534w6, z10);
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 46:
                    s7.i(iArr[i13], (List) unsafe.getObject(obj, j10), c4534w6, z10);
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 47:
                    s7.l(iArr[i13], (List) unsafe.getObject(obj, j10), c4534w6, z10);
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 48:
                    s7.g(iArr[i13], (List) unsafe.getObject(obj, j10), c4534w6, z10);
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 49:
                    int i26 = iArr[i13];
                    List list4 = (List) unsafe.getObject(obj, j10);
                    r7 r7VarP2 = l7Var.p(i13);
                    B1 b13 = s7.f53288a;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i27 = 0; i27 < list4.size(); i27++) {
                            AbstractC4431j6 abstractC4431j6 = (AbstractC4431j6) list4.get(i27);
                            c4510t6.e(i26, 3);
                            r7VarP2.f(abstractC4431j6, c4534w6);
                            c4510t6.e(i26, 4);
                        }
                    }
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 50:
                    if (unsafe.getObject(obj, j10) != null) {
                        int i28 = i13 / 3;
                        throw null;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 51:
                    if (l7Var.k(i15, i13, obj)) {
                        c4510t6.j(i15, Double.doubleToRawLongBits(((Double) C4416i.i(j10, obj)).doubleValue()));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 52:
                    if (l7Var.k(i15, i13, obj)) {
                        c4510t6.h(i15, Float.floatToRawIntBits(((Float) C4416i.i(j10, obj)).floatValue()));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 53:
                    if (l7Var.k(i15, i13, obj)) {
                        c4510t6.i(i15, u(j10, obj));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 54:
                    if (l7Var.k(i15, i13, obj)) {
                        c4510t6.i(i15, u(j10, obj));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 55:
                    if (l7Var.k(i15, i13, obj)) {
                        c4510t6.f(i15, t(j10, obj));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 56:
                    if (l7Var.k(i15, i13, obj)) {
                        c4510t6.j(i15, u(j10, obj));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 57:
                    if (l7Var.k(i15, i13, obj)) {
                        c4510t6.h(i15, t(j10, obj));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 58:
                    if (l7Var.k(i15, i13, obj)) {
                        c4510t6.k(i15, ((Boolean) C4416i.i(j10, obj)).booleanValue());
                    }
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 59:
                    if (l7Var.k(i15, i13, obj)) {
                        Object object3 = unsafe.getObject(obj, j10);
                        if (object3 instanceof String) {
                            c4510t6.l(i15, (String) object3);
                        } else {
                            c4510t6.m(i15, (AbstractC4502s6) object3);
                        }
                    }
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 60:
                    if (l7Var.k(i15, i13, obj)) {
                        c4534w6.a(i15, unsafe.getObject(obj, j10), l7Var.p(i13));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 61:
                    if (l7Var.k(i15, i13, obj)) {
                        c4510t6.m(i15, (AbstractC4502s6) unsafe.getObject(obj, j10));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 62:
                    if (l7Var.k(i15, i13, obj)) {
                        c4510t6.g(i15, t(j10, obj));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 63:
                    if (l7Var.k(i15, i13, obj)) {
                        c4510t6.f(i15, t(j10, obj));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 64:
                    if (l7Var.k(i15, i13, obj)) {
                        c4510t6.h(i15, t(j10, obj));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 65:
                    if (l7Var.k(i15, i13, obj)) {
                        c4510t6.j(i15, u(j10, obj));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 66:
                    if (l7Var.k(i15, i13, obj)) {
                        int iT = t(j10, obj);
                        c4510t6.g(i15, (iT >> 31) ^ (iT + iT));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 67:
                    if (l7Var.k(i15, i13, obj)) {
                        long jU = u(j10, obj);
                        c4510t6.i(i15, (jU + jU) ^ (jU >> 63));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                case 68:
                    if (l7Var.k(i15, i13, obj)) {
                        Object object4 = unsafe.getObject(obj, j10);
                        c4510t6.e(i15, 3);
                        l7Var.p(i13).f((AbstractC4431j6) object4, c4534w6);
                        c4510t6.e(i15, 4);
                    }
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
                default:
                    i13 += 3;
                    i11 = 1048575;
                    l7Var = this;
                    break;
            }
        }
    }

    @Override // com.google.android.gms.internal.cast.r7
    public final boolean g(Object obj) {
        int i10;
        int i11;
        int i12 = 0;
        int i13 = 0;
        int i14 = 1048575;
        while (i13 < this.f53197f) {
            int i15 = this.f53196e[i13];
            int[] iArr = this.f53192a;
            int i16 = iArr[i15];
            int iQ = q(i15);
            int i17 = iArr[i15 + 2];
            int i18 = i17 & 1048575;
            int i19 = 1 << (i17 >>> 20);
            if (i18 != i14) {
                if (i18 != 1048575) {
                    i12 = f53191j.getInt(obj, i18);
                }
                i11 = i12;
                i10 = i18;
            } else {
                int i20 = i12;
                i10 = i14;
                i11 = i20;
            }
            if ((268435456 & iQ) == 0 || w(obj, i15, i10, i11, i19)) {
                int iR = r(iQ);
                if (iR != 9 && iR != 17) {
                    if (iR != 27) {
                        if (iR == 60 || iR == 68) {
                            if (!k(i16, i15, obj) || p(i15).g(C4416i.i(iQ & 1048575, obj))) {
                            }
                        } else if (iR != 49) {
                            if (iR == 50 && !((d7) C4416i.i(iQ & 1048575, obj)).isEmpty()) {
                                int i21 = i15 / 3;
                                throw null;
                            }
                        }
                        i13++;
                        i14 = i10;
                        i12 = i11;
                    }
                    List list = (List) C4416i.i(iQ & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        r7 r7VarP = p(i15);
                        for (int i22 = 0; i22 < list.size(); i22++) {
                            if (r7VarP.g(list.get(i22))) {
                            }
                        }
                    }
                    i13++;
                    i14 = i10;
                    i12 = i11;
                } else if (!w(obj, i15, i10, i11, i19) || p(i15).g(C4416i.i(iQ & 1048575, obj))) {
                    i13++;
                    i14 = i10;
                    i12 = i11;
                }
            }
            return false;
        }
        if (this.f53195d) {
            ((I6) obj).zzb.c();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0072  */
    /* JADX WARN: Code duplicated, block: B:44:0x007f A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.cast.r7
    public final void h(Object obj) {
        if (!s(obj)) {
            return;
        }
        if (obj instanceof K6) {
            K6 k10 = (K6) obj;
            k10.g();
            k10.zza = 0;
            k10.n();
        }
        int i10 = 0;
        while (true) {
            int[] iArr = this.f53192a;
            if (i10 >= iArr.length) {
                this.f53198g.getClass();
                C4376d c4376d = ((K6) obj).zzc;
                if (c4376d.f53099d) {
                    c4376d.f53099d = false;
                }
                if (this.f53195d) {
                    this.f53199h.getClass();
                    ((I6) obj).zzb.a();
                    return;
                }
                return;
            }
            int iQ = q(i10);
            int i11 = 1048575 & iQ;
            int iR = r(iQ);
            long j10 = i11;
            if (iR != 9) {
                if (iR != 60 && iR != 68) {
                    switch (iR) {
                        case 17:
                            if (i(i10, obj)) {
                                p(i10).h(f53191j.getObject(obj, j10));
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
                            ((P6) C4416i.i(j10, obj)).b();
                            break;
                        case 50:
                            Unsafe unsafe = f53191j;
                            Object object = unsafe.getObject(obj, j10);
                            if (object != null) {
                                ((d7) object).f53116a = false;
                                unsafe.putObject(obj, j10, object);
                            }
                            break;
                    }
                } else if (k(iArr[i10], i10, obj)) {
                    p(i10).h(f53191j.getObject(obj, j10));
                }
            } else if (i(i10, obj)) {
                p(i10).h(f53191j.getObject(obj, j10));
            }
            i10 += 3;
        }
    }

    public final boolean i(int i10, Object obj) {
        int i11 = this.f53192a[i10 + 2];
        long j10 = i11 & 1048575;
        if (j10 == 1048575) {
            int iQ = q(i10);
            long j11 = iQ & 1048575;
            switch (r(iQ)) {
                case 0:
                    if (Double.doubleToRawLongBits(C4416i.f53152c.f(j11, obj)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(C4416i.f53152c.d(j11, obj)) == 0) {
                        return false;
                    }
                    break;
                case 2:
                    if (C4416i.g(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (C4416i.g(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (C4416i.e(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (C4416i.g(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 6:
                    if (C4416i.e(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 7:
                    return C4416i.f53152c.b(j11, obj);
                case 8:
                    Object objI = C4416i.i(j11, obj);
                    if (objI instanceof String) {
                        if (((String) objI).isEmpty()) {
                            return false;
                        }
                    } else {
                        if (!(objI instanceof AbstractC4502s6)) {
                            throw new IllegalArgumentException();
                        }
                        if (AbstractC4502s6.f53286b.equals(objI)) {
                            return false;
                        }
                    }
                case 9:
                    if (C4416i.i(j11, obj) == null) {
                        return false;
                    }
                    break;
                case 10:
                    if (AbstractC4502s6.f53286b.equals(C4416i.i(j11, obj))) {
                        return false;
                    }
                    break;
                case 11:
                    if (C4416i.e(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (C4416i.e(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (C4416i.e(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (C4416i.g(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (C4416i.e(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (C4416i.g(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (C4416i.i(j11, obj) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i11 >>> 20)) & C4416i.e(j10, obj)) == 0) {
            return false;
        }
        return true;
    }

    public final void j(int i10, Object obj) {
        int i11 = this.f53192a[i10 + 2];
        long j10 = 1048575 & i11;
        if (j10 == 1048575) {
            return;
        }
        C4416i.f((1 << (i11 >>> 20)) | C4416i.e(j10, obj), j10, obj);
    }

    public final boolean k(int i10, int i11, Object obj) {
        return C4416i.e((long) (this.f53192a[i11 + 2] & 1048575), obj) == i10;
    }

    public final void n(Object obj, int i10, Object obj2) {
        if (i(i10, obj2)) {
            int iQ = q(i10) & 1048575;
            Unsafe unsafe = f53191j;
            long j10 = iQ;
            Object object = unsafe.getObject(obj2, j10);
            if (object == null) {
                int i11 = this.f53192a[i10];
                String string = obj2.toString();
                StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 38 + string.length());
                sb2.append("Source subfield ");
                sb2.append(i11);
                sb2.append(" is present but null: ");
                sb2.append(string);
                throw new IllegalStateException(sb2.toString());
            }
            r7 r7VarP = p(i10);
            if (!i(i10, obj)) {
                if (s(object)) {
                    K6 k6A = r7VarP.a();
                    r7VarP.c(k6A, object);
                    unsafe.putObject(obj, j10, k6A);
                } else {
                    unsafe.putObject(obj, j10, object);
                }
                j(i10, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j10);
            if (!s(object2)) {
                K6 k6A2 = r7VarP.a();
                r7VarP.c(k6A2, object2);
                unsafe.putObject(obj, j10, k6A2);
                object2 = k6A2;
            }
            r7VarP.c(object2, object);
        }
    }

    public final void o(Object obj, int i10, Object obj2) {
        int[] iArr = this.f53192a;
        int i11 = iArr[i10];
        if (k(i11, i10, obj2)) {
            int iQ = q(i10) & 1048575;
            Unsafe unsafe = f53191j;
            long j10 = iQ;
            Object object = unsafe.getObject(obj2, j10);
            if (object == null) {
                int i12 = iArr[i10];
                String string = obj2.toString();
                StringBuilder sb2 = new StringBuilder(String.valueOf(i12).length() + 38 + string.length());
                sb2.append("Source subfield ");
                sb2.append(i12);
                sb2.append(" is present but null: ");
                sb2.append(string);
                throw new IllegalStateException(sb2.toString());
            }
            r7 r7VarP = p(i10);
            if (!k(i11, i10, obj)) {
                if (s(object)) {
                    K6 k6A = r7VarP.a();
                    r7VarP.c(k6A, object);
                    unsafe.putObject(obj, j10, k6A);
                } else {
                    unsafe.putObject(obj, j10, object);
                }
                C4416i.f(i11, iArr[i10 + 2] & 1048575, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j10);
            if (!s(object2)) {
                K6 k6A2 = r7VarP.a();
                r7VarP.c(k6A2, object2);
                unsafe.putObject(obj, j10, k6A2);
                object2 = k6A2;
            }
            r7VarP.c(object2, object);
        }
    }

    public final r7 p(int i10) {
        int i11 = i10 / 3;
        int i12 = i11 + i11;
        Object[] objArr = this.f53193b;
        r7 r7Var = (r7) objArr[i12];
        if (r7Var != null) {
            return r7Var;
        }
        r7 r7VarA = o7.f53234c.a((Class) objArr[i12 + 1]);
        objArr[i12] = r7VarA;
        return r7VarA;
    }

    public final int q(int i10) {
        return this.f53192a[i10 + 1];
    }

    public final boolean v(K6 k10, K6 k11, int i10) {
        return i(i10, k10) == i(i10, k11);
    }

    public final boolean w(Object obj, int i10, int i11, int i12, int i13) {
        if (i11 == 1048575) {
            return i(i10, obj);
        }
        return (i12 & i13) != 0;
    }
}
