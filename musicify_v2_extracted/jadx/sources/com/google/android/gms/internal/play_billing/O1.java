package com.google.android.gms.internal.play_billing;

import C3.C0993k;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class O1<T> implements T1<T> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int[] f53990j = new int[0];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Unsafe f53991k = C4783k2.e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f53992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f53993b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f53994c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f53995d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final L1 f53996e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f53997f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f53998g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f53999h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f54000i;

    public O1(int[] iArr, Object[] objArr, int i10, int i11, L1 l10, int[] iArr2, int i12, int i13, Gj.r rVar, C4758e1 c4758e1) {
        this.f53992a = iArr;
        this.f53993b = objArr;
        this.f53994c = i10;
        this.f53995d = i11;
        boolean z10 = false;
        if (c4758e1 != null && (l10 instanceof AbstractC4790m1)) {
            z10 = true;
        }
        this.f53997f = z10;
        this.f53998g = iArr2;
        this.f53999h = i12;
        this.f54000i = i13;
        this.f53996e = l10;
    }

    public static long B(long j10, Object obj) {
        return ((Long) C4783k2.d(j10, obj)).longValue();
    }

    public static Field G(Class cls, String str) {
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
            StringBuilder sbB = A6.m.b("Field ", str, " for ", name, " not found. Known fields are ");
            sbB.append(string);
            throw new RuntimeException(sbB.toString(), e10);
        }
    }

    public static boolean r(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC4802p1) {
            return ((AbstractC4802p1) obj).g();
        }
        return true;
    }

    public static final int t(byte[] bArr, int i10, int i11, EnumC4810r2 enumC4810r2, Class cls, N0 n10) throws IOException {
        EnumC4810r2 enumC4810r3 = EnumC4810r2.zza;
        switch (enumC4810r2.ordinal()) {
            case 0:
                int i12 = i10 + 8;
                n10.f53982c = Double.valueOf(Double.longBitsToDouble(O0.n(i10, bArr)));
                return i12;
            case 1:
                int i13 = i10 + 4;
                n10.f53982c = Float.valueOf(Float.intBitsToFloat(O0.b(i10, bArr)));
                return i13;
            case 2:
            case 3:
                int iJ = O0.j(bArr, i10, n10);
                n10.f53982c = Long.valueOf(n10.f53981b);
                return iJ;
            case 4:
            case 12:
            case 13:
                int iG = O0.g(bArr, i10, n10);
                n10.f53982c = Integer.valueOf(n10.f53980a);
                return iG;
            case 5:
            case 15:
                int i14 = i10 + 8;
                n10.f53982c = Long.valueOf(O0.n(i10, bArr));
                return i14;
            case 6:
            case 14:
                int i15 = i10 + 4;
                n10.f53982c = Integer.valueOf(O0.b(i10, bArr));
                return i15;
            case 7:
                int iJ2 = O0.j(bArr, i10, n10);
                n10.f53982c = Boolean.valueOf(n10.f53981b != 0);
                return iJ2;
            case 8:
                return O0.e(bArr, i10, n10);
            case 9:
            default:
                throw new RuntimeException("unsupported field type.");
            case 10:
                T1 t1A = Q1.f54018b.a(cls);
                AbstractC4802p1 abstractC4802p1D = t1A.d();
                int iL = O0.l(abstractC4802p1D, t1A, bArr, i10, i11, n10);
                t1A.a(abstractC4802p1D);
                n10.f53982c = abstractC4802p1D;
                return iL;
            case 11:
                return O0.a(bArr, i10, n10);
            case 16:
                int iG2 = O0.g(bArr, i10, n10);
                n10.f53982c = Integer.valueOf(V0.a(n10.f53980a));
                return iG2;
            case 17:
                int iJ3 = O0.j(bArr, i10, n10);
                n10.f53982c = Long.valueOf(V0.b(n10.f53981b));
                return iJ3;
        }
    }

    public static C4763f2 v(Object obj) {
        AbstractC4802p1 abstractC4802p1 = (AbstractC4802p1) obj;
        C4763f2 c4763f2 = abstractC4802p1.zzc;
        if (c4763f2 != C4763f2.f54101f) {
            return c4763f2;
        }
        C4763f2 c4763f2B = C4763f2.b();
        abstractC4802p1.zzc = c4763f2B;
        return c4763f2B;
    }

    /* JADX WARN: Code duplicated, block: B:127:0x025d  */
    /* JADX WARN: Code duplicated, block: B:128:0x0260  */
    /* JADX WARN: Code duplicated, block: B:131:0x027d  */
    /* JADX WARN: Code duplicated, block: B:132:0x0280  */
    /* JADX WARN: Code duplicated, block: B:173:0x034b  */
    /* JADX WARN: Code duplicated, block: B:190:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:191:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:194:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:195:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:197:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:198:0x03c6  */
    public static O1 w(K1 k10, Gj.r rVar, C4758e1 c4758e1) {
        int i10;
        int iCharAt;
        int[] iArr;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        char cCharAt;
        int i17;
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
        int i25;
        int i26;
        int i27;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i28;
        Field fieldG;
        int i29;
        int i30;
        char cCharAt8;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        Object obj;
        Field fieldG2;
        int i39;
        Object obj2;
        Field fieldG3;
        int i40;
        char cCharAt9;
        int i41;
        char cCharAt10;
        int i42;
        char cCharAt11;
        int i43;
        char cCharAt12;
        Unsafe unsafe = f53991k;
        if (unsafe == null) {
            throw new RuntimeException("Lite gencode is primarily intended for Android use and uses sun.misc.Unsafe which is not available in the current environment. To run in this environment, you may need to switch to standard gencode.");
        }
        if (!(k10 instanceof S1)) {
            throw null;
        }
        S1 s10 = (S1) k10;
        String str = s10.f54028b;
        int length = str.length();
        int i44 = 0;
        char c10 = 55296;
        if (str.charAt(0) >= 55296) {
            int i45 = 1;
            while (true) {
                i10 = i45 + 1;
                if (str.charAt(i45) < 55296) {
                    break;
                }
                i45 = i10;
            }
        } else {
            i10 = 1;
        }
        int i46 = i10 + 1;
        int iCharAt2 = str.charAt(i10);
        if (iCharAt2 >= 55296) {
            int i47 = iCharAt2 & 8191;
            int i48 = 13;
            while (true) {
                i43 = i46 + 1;
                cCharAt12 = str.charAt(i46);
                if (cCharAt12 < 55296) {
                    break;
                }
                i47 |= (cCharAt12 & 8191) << i48;
                i48 += 13;
                i46 = i43;
            }
            iCharAt2 = i47 | (cCharAt12 << i48);
            i46 = i43;
        }
        if (iCharAt2 == 0) {
            i13 = 0;
            iCharAt = 0;
            i12 = 0;
            i15 = 0;
            i14 = 0;
            iArr = f53990j;
            i11 = 0;
        } else {
            int i49 = i46 + 1;
            int iCharAt3 = str.charAt(i46);
            if (iCharAt3 >= 55296) {
                int i50 = iCharAt3 & 8191;
                int i51 = 13;
                while (true) {
                    i23 = i49 + 1;
                    cCharAt7 = str.charAt(i49);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt7 & 8191) << i51;
                    i51 += 13;
                    i49 = i23;
                }
                iCharAt3 = i50 | (cCharAt7 << i51);
                i49 = i23;
            }
            int i52 = i49 + 1;
            int iCharAt4 = str.charAt(i49);
            if (iCharAt4 >= 55296) {
                int i53 = iCharAt4 & 8191;
                int i54 = 13;
                while (true) {
                    i22 = i52 + 1;
                    cCharAt6 = str.charAt(i52);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i53 |= (cCharAt6 & 8191) << i54;
                    i54 += 13;
                    i52 = i22;
                }
                iCharAt4 = i53 | (cCharAt6 << i54);
                i52 = i22;
            }
            int i55 = i52 + 1;
            int iCharAt5 = str.charAt(i52);
            if (iCharAt5 >= 55296) {
                int i56 = iCharAt5 & 8191;
                int i57 = 13;
                while (true) {
                    i21 = i55 + 1;
                    cCharAt5 = str.charAt(i55);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i56 |= (cCharAt5 & 8191) << i57;
                    i57 += 13;
                    i55 = i21;
                }
                iCharAt5 = i56 | (cCharAt5 << i57);
                i55 = i21;
            }
            int i58 = i55 + 1;
            int iCharAt6 = str.charAt(i55);
            if (iCharAt6 >= 55296) {
                int i59 = iCharAt6 & 8191;
                int i60 = 13;
                while (true) {
                    i20 = i58 + 1;
                    cCharAt4 = str.charAt(i58);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i59 |= (cCharAt4 & 8191) << i60;
                    i60 += 13;
                    i58 = i20;
                }
                iCharAt6 = i59 | (cCharAt4 << i60);
                i58 = i20;
            }
            int i61 = i58 + 1;
            iCharAt = str.charAt(i58);
            if (iCharAt >= 55296) {
                int i62 = iCharAt & 8191;
                int i63 = 13;
                while (true) {
                    i19 = i61 + 1;
                    cCharAt3 = str.charAt(i61);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i62 |= (cCharAt3 & 8191) << i63;
                    i63 += 13;
                    i61 = i19;
                }
                iCharAt = i62 | (cCharAt3 << i63);
                i61 = i19;
            }
            int i64 = i61 + 1;
            int iCharAt7 = str.charAt(i61);
            if (iCharAt7 >= 55296) {
                int i65 = iCharAt7 & 8191;
                int i66 = 13;
                while (true) {
                    i18 = i64 + 1;
                    cCharAt2 = str.charAt(i64);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i65 |= (cCharAt2 & 8191) << i66;
                    i66 += 13;
                    i64 = i18;
                }
                iCharAt7 = i65 | (cCharAt2 << i66);
                i64 = i18;
            }
            int i67 = i64 + 1;
            if (str.charAt(i64) >= 55296) {
                while (true) {
                    i17 = i67 + 1;
                    if (str.charAt(i67) < 55296) {
                        break;
                    }
                    i67 = i17;
                }
                i67 = i17;
            }
            int i68 = i67 + 1;
            int iCharAt8 = str.charAt(i67);
            if (iCharAt8 >= 55296) {
                int i69 = iCharAt8 & 8191;
                int i70 = 13;
                while (true) {
                    i16 = i68 + 1;
                    cCharAt = str.charAt(i68);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i69 |= (cCharAt & 8191) << i70;
                    i70 += 13;
                    i68 = i16;
                }
                iCharAt8 = i69 | (cCharAt << i70);
                i68 = i16;
            }
            int i71 = iCharAt3 + iCharAt3 + iCharAt4;
            iArr = new int[iCharAt8 + iCharAt7 + iCharAt3];
            i11 = iCharAt7;
            i12 = iCharAt5;
            i13 = i71;
            i44 = iCharAt3;
            i46 = i68;
            i14 = iCharAt8;
            i15 = iCharAt6;
        }
        Class<?> cls = s10.f54027a.getClass();
        int i72 = i14 + i11;
        int i73 = iCharAt + iCharAt;
        int[] iArr2 = new int[iCharAt * 3];
        Object[] objArr = new Object[i73];
        int i74 = i14;
        int i75 = i72;
        int i76 = 0;
        int i77 = 0;
        while (i46 < length) {
            int i78 = i46 + 1;
            int iCharAt9 = str.charAt(i46);
            if (iCharAt9 >= c10) {
                int i79 = iCharAt9 & 8191;
                int i80 = i78;
                int i81 = 13;
                while (true) {
                    i42 = i80 + 1;
                    cCharAt11 = str.charAt(i80);
                    if (cCharAt11 < c10) {
                        break;
                    }
                    i79 |= (cCharAt11 & 8191) << i81;
                    i81 += 13;
                    i80 = i42;
                }
                iCharAt9 = i79 | (cCharAt11 << i81);
                i24 = i42;
            } else {
                i24 = i78;
            }
            int i82 = i24 + 1;
            int iCharAt10 = str.charAt(i24);
            if (iCharAt10 >= c10) {
                int i83 = iCharAt10 & 8191;
                int i84 = i82;
                int i85 = 13;
                while (true) {
                    i41 = i84 + 1;
                    cCharAt10 = str.charAt(i84);
                    if (cCharAt10 < c10) {
                        break;
                    }
                    i83 |= (cCharAt10 & 8191) << i85;
                    i85 += 13;
                    i84 = i41;
                }
                iCharAt10 = i83 | (cCharAt10 << i85);
                i25 = i41;
            } else {
                i25 = i82;
            }
            if ((iCharAt10 & 1024) != 0) {
                iArr[i76] = i77;
                i76++;
            }
            int i86 = iCharAt10 & 255;
            int i87 = length;
            int i88 = iCharAt10 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            Object[] objArr2 = s10.f54029c;
            if (i86 >= 51) {
                int i89 = i25 + 1;
                int iCharAt11 = str.charAt(i25);
                char c11 = 55296;
                if (iCharAt11 >= 55296) {
                    int i90 = iCharAt11 & 8191;
                    int i91 = i89;
                    int i92 = 13;
                    while (true) {
                        i40 = i91 + 1;
                        cCharAt9 = str.charAt(i91);
                        if (cCharAt9 < c11) {
                            break;
                        }
                        i90 |= (cCharAt9 & 8191) << i92;
                        i92 += 13;
                        i91 = i40;
                        c11 = 55296;
                    }
                    iCharAt11 = i90 | (cCharAt9 << i92);
                    i35 = i40;
                } else {
                    i35 = i89;
                }
                i28 = i35;
                int i93 = i86 - 51;
                i26 = i44;
                if (i93 == 9 || i93 == 17) {
                    i36 = i13 + 1;
                    int i94 = i77 / 3;
                    objArr[i94 + i94 + 1] = objArr2[i13];
                } else {
                    if (i93 != 12) {
                        i37 = i88;
                    } else if (s10.c() == 1 || i88 != 0) {
                        i36 = i13 + 1;
                        int i95 = i77 / 3;
                        objArr[i95 + i95 + 1] = objArr2[i13];
                    } else {
                        i37 = 0;
                    }
                    i38 = iCharAt11 + iCharAt11;
                    obj = objArr2[i38];
                    int i96 = i37;
                    if (obj instanceof Field) {
                        fieldG2 = (Field) obj;
                    } else {
                        fieldG2 = G(cls, (String) obj);
                        objArr2[i38] = fieldG2;
                        iArr[i75] = i77;
                        i75++;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldG2);
                    i39 = i38 + 1;
                    obj2 = objArr2[i39];
                    if (obj2 instanceof Field) {
                        fieldG3 = (Field) obj2;
                    } else {
                        fieldG3 = G(cls, (String) obj2);
                        objArr2[i39] = fieldG3;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldG3);
                    i27 = i96;
                    iObjectFieldOffset = iObjectFieldOffset3;
                    iCharAt9 = iCharAt9;
                }
                i13 = i36;
                i37 = i88;
                i38 = iCharAt11 + iCharAt11;
                obj = objArr2[i38];
                int i97 = i37;
                if (obj instanceof Field) {
                    fieldG2 = (Field) obj;
                } else {
                    fieldG2 = G(cls, (String) obj);
                    objArr2[i38] = fieldG2;
                    iArr[i75] = i77;
                    i75++;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldG2);
                i39 = i38 + 1;
                obj2 = objArr2[i39];
                if (obj2 instanceof Field) {
                    fieldG3 = (Field) obj2;
                } else {
                    fieldG3 = G(cls, (String) obj2);
                    objArr2[i39] = fieldG3;
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldG3);
                i27 = i97;
                iObjectFieldOffset = iObjectFieldOffset4;
                iCharAt9 = iCharAt9;
            } else {
                i26 = i44;
                int i98 = i13 + 1;
                Field fieldG4 = G(cls, (String) objArr2[i13]);
                if (i86 == 9 || i86 == 17) {
                    int i99 = i77 / 3;
                    objArr[i99 + i99 + 1] = fieldG4.getType();
                } else {
                    if (i86 != 27) {
                        if (i86 == 49) {
                            i13 += 2;
                            i31 = 1;
                        } else if (i86 == 12 || i86 == 30 || i86 == 44) {
                            iCharAt9 = iCharAt9;
                            if (s10.c() == 1 || i88 != 0) {
                                i13 += 2;
                                int i100 = i77 / 3;
                                objArr[i100 + i100 + 1] = objArr2[i98];
                                i25 = i25;
                                i27 = i88;
                            } else {
                                i25 = i25;
                                i13 = i98;
                                i27 = 0;
                            }
                        } else if (i86 == 50) {
                            int i101 = i13 + 2;
                            i74++;
                            iArr[i74] = i77;
                            int i102 = i77 / 3;
                            int i103 = i102 + i102;
                            objArr[i103] = objArr2[i98];
                            if (i88 != 0) {
                                i13 += 3;
                                objArr[i103 + 1] = objArr2[i101];
                                i27 = i88;
                            } else {
                                i13 = i101;
                                i27 = 0;
                            }
                            iCharAt9 = iCharAt9;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldG4);
                        iObjectFieldOffset2 = 1048575;
                        if ((iCharAt10 & 4096) != 0 || i86 > 17) {
                            i28 = i25;
                        } else {
                            int i104 = i25 + 1;
                            int iCharAt12 = str.charAt(i25);
                            int i105 = i27;
                            if (iCharAt12 >= 55296) {
                                int i106 = iCharAt12 & 8191;
                                int i107 = 13;
                                while (true) {
                                    i30 = i104 + 1;
                                    cCharAt8 = str.charAt(i104);
                                    if (cCharAt8 < 55296) {
                                        break;
                                    }
                                    i106 |= (cCharAt8 & 8191) << i107;
                                    i107 += 13;
                                    i104 = i30;
                                }
                                iCharAt12 = i106 | (cCharAt8 << i107);
                                i104 = i30;
                            }
                            int i108 = (iCharAt12 / 32) + i26 + i26;
                            Object obj3 = objArr2[i108];
                            str = str;
                            if (obj3 instanceof Field) {
                                fieldG = (Field) obj3;
                            } else {
                                fieldG = G(cls, (String) obj3);
                                objArr2[i108] = fieldG;
                            }
                            i29 = iCharAt12 % 32;
                            i28 = i104;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldG);
                            i27 = i105;
                        }
                        int i109 = i77 + 1;
                        iArr2[i77] = iCharAt9;
                        int i110 = i77 + 2;
                        Unsafe unsafe2 = unsafe;
                        if ((iCharAt10 & 512) != 0) {
                            i32 = 536870912;
                        } else {
                            i32 = 0;
                        }
                        if ((iCharAt10 & 256) != 0) {
                            i33 = 268435456;
                        } else {
                            i33 = 0;
                        }
                        if (i27 != 0) {
                            i34 = Integer.MIN_VALUE;
                        } else {
                            i34 = 0;
                        }
                        iArr2[i109] = i32 | i33 | i34 | (i86 << 20) | iObjectFieldOffset;
                        i77 += 3;
                        iArr2[i110] = (i29 << 20) | iObjectFieldOffset2;
                        length = i87;
                        i46 = i28;
                        unsafe = unsafe2;
                        str = str;
                        i44 = i26;
                        c10 = 55296;
                    } else {
                        i31 = 1;
                        i13 += 2;
                    }
                    int i111 = i77 / 3;
                    objArr[i111 + i111 + i31] = objArr2[i98];
                    i25 = i25;
                    i27 = i88;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldG4);
                    iObjectFieldOffset2 = 1048575;
                    if ((iCharAt10 & 4096) != 0) {
                    }
                    i28 = i25;
                }
                i25 = i25;
                i27 = i88;
                i13 = i98;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldG4);
                iObjectFieldOffset2 = 1048575;
                if ((iCharAt10 & 4096) != 0) {
                }
                i28 = i25;
            }
            i29 = 0;
            int i1010 = i77 + 1;
            iArr2[i77] = iCharAt9;
            int i112 = i77 + 2;
            Unsafe unsafe3 = unsafe;
            if ((iCharAt10 & 512) != 0) {
                i32 = 536870912;
            } else {
                i32 = 0;
            }
            if ((iCharAt10 & 256) != 0) {
                i33 = 268435456;
            } else {
                i33 = 0;
            }
            if (i27 != 0) {
                i34 = Integer.MIN_VALUE;
            } else {
                i34 = 0;
            }
            iArr2[i1010] = i32 | i33 | i34 | (i86 << 20) | iObjectFieldOffset;
            i77 += 3;
            iArr2[i112] = (i29 << 20) | iObjectFieldOffset2;
            length = i87;
            i46 = i28;
            unsafe = unsafe3;
            str = str;
            i44 = i26;
            c10 = 55296;
        }
        return new O1(iArr2, objArr, i12, i15, s10.f54027a, iArr, i14, i72, rVar, c4758e1);
    }

    public static int x(long j10, Object obj) {
        return ((Integer) C4783k2.d(j10, obj)).intValue();
    }

    public static int z(int i10) {
        return (i10 >>> 20) & 255;
    }

    public final int A(int i10) {
        return this.f53992a[i10 + 1];
    }

    public final InterfaceC4813s1 C(int i10) {
        int i11 = i10 / 3;
        return (InterfaceC4813s1) this.f53993b[i11 + i11 + 1];
    }

    public final T1 D(int i10) {
        int i11 = i10 / 3;
        int i12 = i11 + i11;
        Object[] objArr = this.f53993b;
        T1 t9 = (T1) objArr[i12];
        if (t9 != null) {
            return t9;
        }
        T1 t1A = Q1.f54018b.a((Class) objArr[i12 + 1]);
        objArr[i12] = t1A;
        return t1A;
    }

    public final Object E(int i10, Object obj) {
        T1 t1D = D(i10);
        int iA = A(i10) & 1048575;
        if (!p(i10, obj)) {
            return t1D.d();
        }
        Object object = f53991k.getObject(obj, iA);
        if (r(object)) {
            return object;
        }
        AbstractC4802p1 abstractC4802p1D = t1D.d();
        if (object != null) {
            t1D.b(abstractC4802p1D, object);
        }
        return abstractC4802p1D;
    }

    public final Object F(int i10, int i11, Object obj) {
        T1 t1D = D(i11);
        if (!s(i10, i11, obj)) {
            return t1D.d();
        }
        Object object = f53991k.getObject(obj, A(i11) & 1048575);
        if (r(object)) {
            return object;
        }
        AbstractC4802p1 abstractC4802p1D = t1D.d();
        if (object != null) {
            t1D.b(abstractC4802p1D, object);
        }
        return abstractC4802p1D;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0072  */
    /* JADX WARN: Code duplicated, block: B:44:0x007f A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.play_billing.T1
    public final void a(Object obj) {
        if (!r(obj)) {
            return;
        }
        if (obj instanceof AbstractC4802p1) {
            AbstractC4802p1 abstractC4802p1 = (AbstractC4802p1) obj;
            abstractC4802p1.f();
            abstractC4802p1.zza = 0;
            abstractC4802p1.d();
        }
        int i10 = 0;
        while (true) {
            int[] iArr = this.f53992a;
            if (i10 >= iArr.length) {
                C4763f2 c4763f2 = ((AbstractC4802p1) obj).zzc;
                if (c4763f2.f54106e) {
                    c4763f2.f54106e = false;
                }
                if (this.f53997f) {
                    ((AbstractC4790m1) obj).zzb.c();
                    return;
                }
                return;
            }
            int iA = A(i10);
            int i11 = 1048575 & iA;
            int iZ = z(iA);
            long j10 = i11;
            if (iZ != 9) {
                if (iZ != 60 && iZ != 68) {
                    switch (iZ) {
                        case 17:
                            if (p(i10, obj)) {
                                D(i10).a(f53991k.getObject(obj, j10));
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
                            ((InterfaceC4821u1) C4783k2.d(j10, obj)).b();
                            break;
                        case 50:
                            Unsafe unsafe = f53991k;
                            Object object = unsafe.getObject(obj, j10);
                            if (object != null) {
                                ((I1) object).f53964a = false;
                                unsafe.putObject(obj, j10, object);
                            }
                            break;
                    }
                } else if (s(iArr[i10], i10, obj)) {
                    D(i10).a(f53991k.getObject(obj, j10));
                }
            } else if (p(i10, obj)) {
                D(i10).a(f53991k.getObject(obj, j10));
            }
            i10 += 3;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // com.google.android.gms.internal.play_billing.T1
    public final void b(Object obj, Object obj2) {
        Object obj3;
        if (!r(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
        obj2.getClass();
        int i10 = 0;
        while (true) {
            int[] iArr = this.f53992a;
            if (i10 >= iArr.length) {
                Object obj4 = obj;
                U1.o(obj4, obj2);
                if (!this.f53997f || ((AbstractC4790m1) obj2).zzb.f54110a.isEmpty()) {
                    return;
                }
                throw null;
            }
            int iA = A(i10);
            int i11 = iA & 1048575;
            int iZ = z(iA);
            int i12 = iArr[i10];
            long j10 = i11;
            switch (iZ) {
                case 0:
                    if (!p(i10, obj2)) {
                        obj3 = obj;
                    } else {
                        AbstractC4779j2 abstractC4779j2 = C4783k2.f54122c;
                        obj3 = obj;
                        abstractC4779j2.d(obj3, j10, abstractC4779j2.a(j10, obj2));
                        l(i10, obj3);
                    }
                    break;
                case 1:
                    if (p(i10, obj2)) {
                        AbstractC4779j2 abstractC4779j3 = C4783k2.f54122c;
                        abstractC4779j3.e(obj, j10, abstractC4779j3.b(j10, obj2));
                        l(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (p(i10, obj2)) {
                        C4783k2.i(obj, j10, C4783k2.b(j10, obj2));
                        l(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (p(i10, obj2)) {
                        C4783k2.i(obj, j10, C4783k2.b(j10, obj2));
                        l(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (p(i10, obj2)) {
                        C4783k2.h(C4783k2.a(j10, obj2), j10, obj);
                        l(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (p(i10, obj2)) {
                        C4783k2.i(obj, j10, C4783k2.b(j10, obj2));
                        l(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (p(i10, obj2)) {
                        C4783k2.h(C4783k2.a(j10, obj2), j10, obj);
                        l(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (p(i10, obj2)) {
                        AbstractC4779j2 abstractC4779j4 = C4783k2.f54122c;
                        abstractC4779j4.c(abstractC4779j4.f(j10, obj2), j10, obj);
                        l(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (p(i10, obj2)) {
                        C4783k2.j(j10, obj, C4783k2.d(j10, obj2));
                        l(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    j(obj, i10, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (p(i10, obj2)) {
                        C4783k2.j(j10, obj, C4783k2.d(j10, obj2));
                        l(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (p(i10, obj2)) {
                        C4783k2.h(C4783k2.a(j10, obj2), j10, obj);
                        l(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (p(i10, obj2)) {
                        C4783k2.h(C4783k2.a(j10, obj2), j10, obj);
                        l(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (p(i10, obj2)) {
                        C4783k2.h(C4783k2.a(j10, obj2), j10, obj);
                        l(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (p(i10, obj2)) {
                        C4783k2.i(obj, j10, C4783k2.b(j10, obj2));
                        l(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (p(i10, obj2)) {
                        C4783k2.h(C4783k2.a(j10, obj2), j10, obj);
                        l(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (p(i10, obj2)) {
                        C4783k2.i(obj, j10, C4783k2.b(j10, obj2));
                        l(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    j(obj, i10, obj2);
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
                    InterfaceC4821u1 interfaceC4821u1P = (InterfaceC4821u1) C4783k2.d(j10, obj);
                    InterfaceC4821u1 interfaceC4821u1 = (InterfaceC4821u1) C4783k2.d(j10, obj2);
                    int size = interfaceC4821u1P.size();
                    int size2 = interfaceC4821u1.size();
                    if (size > 0 && size2 > 0) {
                        if (!interfaceC4821u1P.c()) {
                            interfaceC4821u1P = interfaceC4821u1P.p(size2 + size);
                        }
                        interfaceC4821u1P.addAll(interfaceC4821u1);
                    }
                    if (size > 0) {
                        interfaceC4821u1 = interfaceC4821u1P;
                    }
                    C4783k2.j(j10, obj, interfaceC4821u1);
                    obj3 = obj;
                    break;
                case 50:
                    Gj.r rVar = U1.f54041a;
                    C4783k2.j(j10, obj, J1.a(C4783k2.d(j10, obj), C4783k2.d(j10, obj2)));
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
                    if (s(i12, i10, obj2)) {
                        C4783k2.j(j10, obj, C4783k2.d(j10, obj2));
                        C4783k2.h(i12, iArr[i10 + 2] & 1048575, obj);
                    }
                    obj3 = obj;
                    break;
                case 60:
                    k(obj, i10, obj2);
                    obj3 = obj;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (s(i12, i10, obj2)) {
                        C4783k2.j(j10, obj, C4783k2.d(j10, obj2));
                        C4783k2.h(i12, iArr[i10 + 2] & 1048575, obj);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    k(obj, i10, obj2);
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

    /* JADX WARN: Code duplicated, block: B:140:0x021d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:177:0x01d1 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.play_billing.T1
    public final boolean c(AbstractC4802p1 abstractC4802p1, AbstractC4802p1 abstractC4802p2) {
        boolean zE;
        int i10 = 0;
        while (true) {
            int[] iArr = this.f53992a;
            if (i10 < iArr.length) {
                int iA = A(i10);
                int iZ = z(iA);
                if (iZ <= 50 || iZ >= 69) {
                    long j10 = iA & 1048575;
                    switch (iZ) {
                        case 0:
                            if (o(abstractC4802p1, abstractC4802p2, i10)) {
                                AbstractC4779j2 abstractC4779j2 = C4783k2.f54122c;
                                if (Double.doubleToLongBits(abstractC4779j2.a(j10, abstractC4802p1)) != Double.doubleToLongBits(abstractC4779j2.a(j10, abstractC4802p2))) {
                                }
                            }
                            break;
                        case 1:
                            if (o(abstractC4802p1, abstractC4802p2, i10)) {
                                AbstractC4779j2 abstractC4779j3 = C4783k2.f54122c;
                                if (Float.floatToIntBits(abstractC4779j3.b(j10, abstractC4802p1)) != Float.floatToIntBits(abstractC4779j3.b(j10, abstractC4802p2))) {
                                }
                            }
                            break;
                        case 2:
                            if (!o(abstractC4802p1, abstractC4802p2, i10) || C4783k2.b(j10, abstractC4802p1) != C4783k2.b(j10, abstractC4802p2)) {
                            }
                            break;
                        case 3:
                            if (!o(abstractC4802p1, abstractC4802p2, i10) || C4783k2.b(j10, abstractC4802p1) != C4783k2.b(j10, abstractC4802p2)) {
                            }
                            break;
                        case 4:
                            if (!o(abstractC4802p1, abstractC4802p2, i10) || C4783k2.a(j10, abstractC4802p1) != C4783k2.a(j10, abstractC4802p2)) {
                            }
                            break;
                        case 5:
                            if (!o(abstractC4802p1, abstractC4802p2, i10) || C4783k2.b(j10, abstractC4802p1) != C4783k2.b(j10, abstractC4802p2)) {
                            }
                            break;
                        case 6:
                            if (!o(abstractC4802p1, abstractC4802p2, i10) || C4783k2.a(j10, abstractC4802p1) != C4783k2.a(j10, abstractC4802p2)) {
                            }
                            break;
                        case 7:
                            if (o(abstractC4802p1, abstractC4802p2, i10)) {
                                AbstractC4779j2 abstractC4779j4 = C4783k2.f54122c;
                                if (abstractC4779j4.f(j10, abstractC4802p1) != abstractC4779j4.f(j10, abstractC4802p2)) {
                                }
                            }
                            break;
                        case 8:
                            if (!o(abstractC4802p1, abstractC4802p2, i10) || !U1.e(C4783k2.d(j10, abstractC4802p1), C4783k2.d(j10, abstractC4802p2))) {
                            }
                            break;
                        case 9:
                            if (!o(abstractC4802p1, abstractC4802p2, i10) || !U1.e(C4783k2.d(j10, abstractC4802p1), C4783k2.d(j10, abstractC4802p2))) {
                            }
                            break;
                        case 10:
                            if (!o(abstractC4802p1, abstractC4802p2, i10) || !U1.e(C4783k2.d(j10, abstractC4802p1), C4783k2.d(j10, abstractC4802p2))) {
                            }
                            break;
                        case 11:
                            if (!o(abstractC4802p1, abstractC4802p2, i10) || C4783k2.a(j10, abstractC4802p1) != C4783k2.a(j10, abstractC4802p2)) {
                            }
                            break;
                        case 12:
                            if (!o(abstractC4802p1, abstractC4802p2, i10) || C4783k2.a(j10, abstractC4802p1) != C4783k2.a(j10, abstractC4802p2)) {
                            }
                            break;
                        case 13:
                            if (!o(abstractC4802p1, abstractC4802p2, i10) || C4783k2.a(j10, abstractC4802p1) != C4783k2.a(j10, abstractC4802p2)) {
                            }
                            break;
                        case 14:
                            if (!o(abstractC4802p1, abstractC4802p2, i10) || C4783k2.b(j10, abstractC4802p1) != C4783k2.b(j10, abstractC4802p2)) {
                            }
                            break;
                        case 15:
                            if (!o(abstractC4802p1, abstractC4802p2, i10) || C4783k2.a(j10, abstractC4802p1) != C4783k2.a(j10, abstractC4802p2)) {
                            }
                            break;
                        case 16:
                            if (!o(abstractC4802p1, abstractC4802p2, i10) || C4783k2.b(j10, abstractC4802p1) != C4783k2.b(j10, abstractC4802p2)) {
                            }
                            break;
                        case 17:
                            if (!o(abstractC4802p1, abstractC4802p2, i10) || !U1.e(C4783k2.d(j10, abstractC4802p1), C4783k2.d(j10, abstractC4802p2))) {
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
                            zE = U1.e(C4783k2.d(j10, abstractC4802p1), C4783k2.d(j10, abstractC4802p2));
                            if (zE) {
                            }
                            break;
                        case 50:
                            zE = U1.e(C4783k2.d(j10, abstractC4802p1), C4783k2.d(j10, abstractC4802p2));
                            if (zE) {
                            }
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
                            if (C4783k2.a(j11, abstractC4802p1) == C4783k2.a(j11, abstractC4802p2) && U1.e(C4783k2.d(j10, abstractC4802p1), C4783k2.d(j10, abstractC4802p2))) {
                            }
                            break;
                        default:
                            continue;
                    }
                }
                i10 += 3;
            } else {
                int i11 = this.f54000i;
                while (true) {
                    int[] iArr2 = this.f53998g;
                    if (i11 < iArr2.length) {
                        int i12 = iArr2[i11];
                        long j12 = iArr[i12 + 2] & 1048575;
                        if (C4783k2.a(j12, abstractC4802p1) == C4783k2.a(j12, abstractC4802p2)) {
                            if (!s(0, i12, abstractC4802p1)) {
                                long jA = A(i12) & 1048575;
                                if (!U1.e(C4783k2.d(jA, abstractC4802p1), C4783k2.d(jA, abstractC4802p2))) {
                                }
                            }
                            i11++;
                        }
                    } else if (abstractC4802p1.zzc.equals(abstractC4802p2.zzc)) {
                        if (this.f53997f) {
                            return ((AbstractC4790m1) abstractC4802p1).zzb.equals(((AbstractC4790m1) abstractC4802p2).zzb);
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.play_billing.T1
    public final AbstractC4802p1 d() {
        return ((AbstractC4802p1) this.f53996e).o();
    }

    @Override // com.google.android.gms.internal.play_billing.T1
    public final boolean e(Object obj) {
        int i10;
        int i11;
        int i12 = 0;
        int i13 = 0;
        int i14 = 1048575;
        while (i12 < this.f53999h) {
            int i15 = this.f53998g[i12];
            int iA = this.A(i15);
            int[] iArr = this.f53992a;
            int i16 = iArr[i15 + 2];
            int i17 = i16 & 1048575;
            int i18 = 1 << (i16 >>> 20);
            if (i17 != i14) {
                if (i17 != 1048575) {
                    i13 = f53991k.getInt(obj, i17);
                }
                i11 = i13;
                i10 = i17;
            } else {
                i10 = i14;
                i11 = i13;
            }
            O1<T> o10 = this;
            Object obj2 = obj;
            if ((268435456 & iA) == 0 || o10.q(obj2, i15, i10, i11, i18)) {
                int iZ = z(iA);
                if (iZ != 9 && iZ != 17) {
                    if (iZ != 27) {
                        if (iZ == 60 || iZ == 68) {
                            if (!o10.s(iArr[i15], i15, obj2) || o10.D(i15).e(C4783k2.d(iA & 1048575, obj2))) {
                                i12++;
                                this = o10;
                                obj = obj2;
                                i14 = i10;
                                i13 = i11;
                            }
                        } else if (iZ != 49) {
                            if (iZ != 50) {
                                continue;
                            } else {
                                I1 i19 = (I1) C4783k2.d(iA & 1048575, obj2);
                                if (i19.isEmpty()) {
                                    continue;
                                } else {
                                    int i20 = i15 / 3;
                                    if (((EnumC4810r2) ((H1) o10.f53993b[i20 + i20]).f53960a.f428c).e() == EnumC4814s2.zzi) {
                                        T1 t1A = null;
                                        for (Object obj3 : i19.values()) {
                                            if (t1A == null) {
                                                t1A = Q1.f54018b.a(obj3.getClass());
                                            }
                                            if (!t1A.e(obj3)) {
                                            }
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            }
                            i12++;
                            this = o10;
                            obj = obj2;
                            i14 = i10;
                            i13 = i11;
                        }
                    }
                    List list = (List) C4783k2.d(iA & 1048575, obj2);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        T1 t1D = o10.D(i15);
                        for (int i21 = 0; i21 < list.size(); i21++) {
                            if (t1D.e(list.get(i21))) {
                            }
                        }
                    }
                    i12++;
                    this = o10;
                    obj = obj2;
                    i14 = i10;
                    i13 = i11;
                } else if (!o10.q(obj2, i15, i10, i11, i18) || o10.D(i15).e(C4783k2.d(iA & 1048575, obj2))) {
                    i12++;
                    this = o10;
                    obj = obj2;
                    i14 = i10;
                    i13 = i11;
                }
            }
            return false;
        }
        Object obj4 = obj;
        if (this.f53997f) {
            ((AbstractC4790m1) obj4).zzb.e();
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.google.android.gms.internal.play_billing.T1
    public final void f(Object obj, Y0 y10) throws IOException {
        Map.Entry entry;
        int i10;
        int i11;
        int i12;
        O1<T> o10 = this;
        if (o10.f53997f) {
            C4770h1 c4770h1 = ((AbstractC4790m1) obj).zzb;
            if (c4770h1.f54110a.isEmpty()) {
                entry = null;
            } else {
                entry = (Map.Entry) c4770h1.b().next();
            }
        } else {
            entry = null;
        }
        Unsafe unsafe = f53991k;
        int i13 = 1048575;
        int i14 = 1048575;
        int i15 = 0;
        int i16 = 0;
        while (true) {
            int[] iArr = o10.f53992a;
            if (i15 >= iArr.length) {
                if (entry == null) {
                    ((AbstractC4802p1) obj).zzc.d(y10);
                    return;
                } else {
                    throw null;
                }
            }
            int iA = o10.A(i15);
            int iZ = z(iA);
            int i17 = iArr[i15];
            int i18 = 1;
            if (iZ <= 17) {
                int i19 = iArr[i15 + 2];
                int i20 = i19 & i13;
                if (i20 != i14) {
                    i16 = i20 == i13 ? 0 : unsafe.getInt(obj, i20);
                    i14 = i20;
                }
                i10 = 1 << (i19 >>> 20);
            } else {
                i10 = 0;
            }
            if (entry != null) {
                throw null;
            }
            long j10 = iA & i13;
            W0 w10 = y10.f54059a;
            switch (iZ) {
                case 0:
                    if (o10.q(obj, i15, i14, i16, i10)) {
                        w10.j(i17, Double.doubleToRawLongBits(C4783k2.f54122c.a(j10, obj)));
                    }
                    break;
                case 1:
                    if (o10.q(obj, i15, i14, i16, i10)) {
                        w10.h(i17, Float.floatToRawIntBits(C4783k2.f54122c.b(j10, obj)));
                    }
                    break;
                case 2:
                    if (o10.q(obj, i15, i14, i16, i10)) {
                        w10.t(i17, unsafe.getLong(obj, j10));
                    }
                    break;
                case 3:
                    if (o10.q(obj, i15, i14, i16, i10)) {
                        w10.t(i17, unsafe.getLong(obj, j10));
                    }
                    break;
                case 4:
                    if (o10.q(obj, i15, i14, i16, i10)) {
                        w10.l(i17, unsafe.getInt(obj, j10));
                    }
                    break;
                case 5:
                    if (o10.q(obj, i15, i14, i16, i10)) {
                        w10.j(i17, unsafe.getLong(obj, j10));
                    }
                    break;
                case 6:
                    if (o10.q(obj, i15, i14, i16, i10)) {
                        w10.h(i17, unsafe.getInt(obj, j10));
                    }
                    break;
                case 7:
                    if (o10.q(obj, i15, i14, i16, i10)) {
                        w10.e(i17, C4783k2.f54122c.f(j10, obj));
                    }
                    break;
                case 8:
                    if (o10.q(obj, i15, i14, i16, i10)) {
                        Object object = unsafe.getObject(obj, j10);
                        if (object instanceof String) {
                            w10.o(i17, (String) object);
                        } else {
                            w10.f(i17, (U0) object);
                        }
                    }
                    break;
                case 9:
                    if (o10.q(obj, i15, i14, i16, i10)) {
                        y10.a(i17, unsafe.getObject(obj, j10), o10.D(i15));
                    }
                    break;
                case 10:
                    if (o10.q(obj, i15, i14, i16, i10)) {
                        w10.f(i17, (U0) unsafe.getObject(obj, j10));
                    }
                    break;
                case 11:
                    if (o10.q(obj, i15, i14, i16, i10)) {
                        w10.r(i17, unsafe.getInt(obj, j10));
                    }
                    break;
                case 12:
                    if (o10.q(obj, i15, i14, i16, i10)) {
                        w10.l(i17, unsafe.getInt(obj, j10));
                    }
                    break;
                case 13:
                    if (o10.q(obj, i15, i14, i16, i10)) {
                        w10.h(i17, unsafe.getInt(obj, j10));
                    }
                    break;
                case 14:
                    if (o10.q(obj, i15, i14, i16, i10)) {
                        w10.j(i17, unsafe.getLong(obj, j10));
                    }
                    break;
                case 15:
                    if (o10.q(obj, i15, i14, i16, i10)) {
                        int i21 = unsafe.getInt(obj, j10);
                        w10.r(i17, (i21 >> 31) ^ (i21 + i21));
                    }
                    break;
                case 16:
                    if (o10.q(obj, i15, i14, i16, i10)) {
                        long j11 = unsafe.getLong(obj, j10);
                        w10.t(i17, (j11 + j11) ^ (j11 >> 63));
                    }
                    break;
                case 17:
                    if (o10.q(obj, i15, i14, i16, i10)) {
                        Object object2 = unsafe.getObject(obj, j10);
                        w10.q(i17, 3);
                        o10.D(i15).f((K0) object2, y10);
                        w10.q(i17, 4);
                    }
                    break;
                case 18:
                    U1.q(iArr[i15], (List) unsafe.getObject(obj, j10), y10, false);
                    i14 = i14;
                    break;
                case 19:
                    U1.u(iArr[i15], (List) unsafe.getObject(obj, j10), y10, false);
                    i14 = i14;
                    break;
                case 20:
                    U1.w(iArr[i15], (List) unsafe.getObject(obj, j10), y10, false);
                    i14 = i14;
                    break;
                case 21:
                    U1.d(iArr[i15], (List) unsafe.getObject(obj, j10), y10, false);
                    i14 = i14;
                    break;
                case 22:
                    U1.v(iArr[i15], (List) unsafe.getObject(obj, j10), y10, false);
                    i14 = i14;
                    break;
                case 23:
                    U1.t(iArr[i15], (List) unsafe.getObject(obj, j10), y10, false);
                    i14 = i14;
                    break;
                case 24:
                    U1.s(iArr[i15], (List) unsafe.getObject(obj, j10), y10, false);
                    i14 = i14;
                    break;
                case 25:
                    U1.p(iArr[i15], (List) unsafe.getObject(obj, j10), y10, false);
                    i14 = i14;
                    break;
                case 26:
                    i11 = i14;
                    int i22 = iArr[i15];
                    List list = (List) unsafe.getObject(obj, j10);
                    Gj.r rVar = U1.f54041a;
                    if (list != null && !list.isEmpty()) {
                        if (list instanceof D1) {
                            D1 d10 = (D1) list;
                            for (int i23 = 0; i23 < list.size(); i23++) {
                                Object objA = d10.a();
                                if (objA instanceof String) {
                                    w10.o(i22, (String) objA);
                                } else {
                                    w10.f(i22, (U0) objA);
                                }
                            }
                        } else {
                            for (int i24 = 0; i24 < list.size(); i24++) {
                                w10.o(i22, (String) list.get(i24));
                            }
                        }
                    }
                    i14 = i11;
                    break;
                case 27:
                    i12 = i14;
                    int i25 = iArr[i15];
                    List list2 = (List) unsafe.getObject(obj, j10);
                    T1 t1D = o10.D(i15);
                    Gj.r rVar2 = U1.f54041a;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i26 = 0; i26 < list2.size(); i26++) {
                            y10.a(i25, list2.get(i26), t1D);
                        }
                    }
                    i14 = i12;
                    break;
                case 28:
                    i12 = i14;
                    int i27 = iArr[i15];
                    List list3 = (List) unsafe.getObject(obj, j10);
                    Gj.r rVar3 = U1.f54041a;
                    if (list3 != null && !list3.isEmpty()) {
                        for (int i28 = 0; i28 < list3.size(); i28++) {
                            w10.f(i27, (U0) list3.get(i28));
                        }
                    }
                    i14 = i12;
                    break;
                case 29:
                    U1.c(iArr[i15], (List) unsafe.getObject(obj, j10), y10, false);
                    i14 = i14;
                    break;
                case 30:
                    U1.r(iArr[i15], (List) unsafe.getObject(obj, j10), y10, false);
                    i14 = i14;
                    break;
                case 31:
                    U1.x(iArr[i15], (List) unsafe.getObject(obj, j10), y10, false);
                    i14 = i14;
                    break;
                case 32:
                    U1.y(iArr[i15], (List) unsafe.getObject(obj, j10), y10, false);
                    i14 = i14;
                    break;
                case 33:
                    U1.a(iArr[i15], (List) unsafe.getObject(obj, j10), y10, false);
                    i14 = i14;
                    break;
                case 34:
                    U1.b(iArr[i15], (List) unsafe.getObject(obj, j10), y10, false);
                    i14 = i14;
                    break;
                case 35:
                    i11 = i14;
                    U1.q(iArr[i15], (List) unsafe.getObject(obj, j10), y10, true);
                    i14 = i11;
                    break;
                case 36:
                    i11 = i14;
                    U1.u(iArr[i15], (List) unsafe.getObject(obj, j10), y10, true);
                    i14 = i11;
                    break;
                case 37:
                    i11 = i14;
                    U1.w(iArr[i15], (List) unsafe.getObject(obj, j10), y10, true);
                    i14 = i11;
                    break;
                case 38:
                    i11 = i14;
                    U1.d(iArr[i15], (List) unsafe.getObject(obj, j10), y10, true);
                    i14 = i11;
                    break;
                case 39:
                    i11 = i14;
                    U1.v(iArr[i15], (List) unsafe.getObject(obj, j10), y10, true);
                    i14 = i11;
                    break;
                case 40:
                    i11 = i14;
                    U1.t(iArr[i15], (List) unsafe.getObject(obj, j10), y10, true);
                    i14 = i11;
                    break;
                case 41:
                    i11 = i14;
                    U1.s(iArr[i15], (List) unsafe.getObject(obj, j10), y10, true);
                    i14 = i11;
                    break;
                case 42:
                    i11 = i14;
                    U1.p(iArr[i15], (List) unsafe.getObject(obj, j10), y10, true);
                    i14 = i11;
                    break;
                case 43:
                    i11 = i14;
                    U1.c(iArr[i15], (List) unsafe.getObject(obj, j10), y10, true);
                    i14 = i11;
                    break;
                case 44:
                    i11 = i14;
                    U1.r(iArr[i15], (List) unsafe.getObject(obj, j10), y10, true);
                    i14 = i11;
                    break;
                case 45:
                    i11 = i14;
                    U1.x(iArr[i15], (List) unsafe.getObject(obj, j10), y10, true);
                    i14 = i11;
                    break;
                case 46:
                    i11 = i14;
                    U1.y(iArr[i15], (List) unsafe.getObject(obj, j10), y10, true);
                    i14 = i11;
                    break;
                case 47:
                    i11 = i14;
                    U1.a(iArr[i15], (List) unsafe.getObject(obj, j10), y10, true);
                    i14 = i11;
                    break;
                case 48:
                    i11 = i14;
                    U1.b(iArr[i15], (List) unsafe.getObject(obj, j10), y10, true);
                    i14 = i11;
                    break;
                case 49:
                    i12 = i14;
                    int i29 = iArr[i15];
                    List list4 = (List) unsafe.getObject(obj, j10);
                    T1 t1D2 = o10.D(i15);
                    Gj.r rVar4 = U1.f54041a;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i30 = 0; i30 < list4.size(); i30++) {
                            K0 k10 = (K0) list4.get(i30);
                            w10.q(i29, 3);
                            t1D2.f(k10, y10);
                            w10.q(i29, 4);
                        }
                    }
                    i14 = i12;
                    break;
                case 50:
                    Object object3 = unsafe.getObject(obj, j10);
                    if (object3 != null) {
                        int i31 = i15 / 3;
                        Ad.c cVar = ((H1) o10.f53993b[i31 + i31]).f53960a;
                        for (Map.Entry entry2 : ((I1) object3).entrySet()) {
                            w10.q(i17, 2);
                            Object key = entry2.getKey();
                            Object value = entry2.getValue();
                            EnumC4810r2 enumC4810r2 = (EnumC4810r2) cVar.f427b;
                            int i32 = i14;
                            int iA2 = C4770h1.a(enumC4810r2, i18, key);
                            EnumC4810r2 enumC4810r3 = (EnumC4810r2) cVar.f428c;
                            w10.s(C4770h1.a(enumC4810r3, 2, value) + iA2);
                            Object key2 = entry2.getKey();
                            Object value2 = entry2.getValue();
                            C4770h1.d(w10, enumC4810r2, 1, key2);
                            C4770h1.d(w10, enumC4810r3, 2, value2);
                            cVar = cVar;
                            i14 = i32;
                            i18 = 1;
                        }
                    }
                    break;
                case 51:
                    if (o10.s(i17, i15, obj)) {
                        w10.j(i17, Double.doubleToRawLongBits(((Double) C4783k2.d(j10, obj)).doubleValue()));
                    }
                    break;
                case 52:
                    if (o10.s(i17, i15, obj)) {
                        w10.h(i17, Float.floatToRawIntBits(((Float) C4783k2.d(j10, obj)).floatValue()));
                    }
                    break;
                case 53:
                    if (o10.s(i17, i15, obj)) {
                        w10.t(i17, B(j10, obj));
                    }
                    break;
                case 54:
                    if (o10.s(i17, i15, obj)) {
                        w10.t(i17, B(j10, obj));
                    }
                    break;
                case 55:
                    if (o10.s(i17, i15, obj)) {
                        w10.l(i17, x(j10, obj));
                    }
                    break;
                case 56:
                    if (o10.s(i17, i15, obj)) {
                        w10.j(i17, B(j10, obj));
                    }
                    break;
                case 57:
                    if (o10.s(i17, i15, obj)) {
                        w10.h(i17, x(j10, obj));
                    }
                    break;
                case 58:
                    if (o10.s(i17, i15, obj)) {
                        w10.e(i17, ((Boolean) C4783k2.d(j10, obj)).booleanValue());
                    }
                    break;
                case 59:
                    if (o10.s(i17, i15, obj)) {
                        Object object4 = unsafe.getObject(obj, j10);
                        if (object4 instanceof String) {
                            w10.o(i17, (String) object4);
                        } else {
                            w10.f(i17, (U0) object4);
                        }
                    }
                    break;
                case 60:
                    if (o10.s(i17, i15, obj)) {
                        y10.a(i17, unsafe.getObject(obj, j10), o10.D(i15));
                    }
                    break;
                case 61:
                    if (o10.s(i17, i15, obj)) {
                        w10.f(i17, (U0) unsafe.getObject(obj, j10));
                    }
                    break;
                case 62:
                    if (o10.s(i17, i15, obj)) {
                        w10.r(i17, x(j10, obj));
                    }
                    break;
                case 63:
                    if (o10.s(i17, i15, obj)) {
                        w10.l(i17, x(j10, obj));
                    }
                    break;
                case 64:
                    if (o10.s(i17, i15, obj)) {
                        w10.h(i17, x(j10, obj));
                    }
                    break;
                case 65:
                    if (o10.s(i17, i15, obj)) {
                        w10.j(i17, B(j10, obj));
                    }
                    break;
                case 66:
                    if (o10.s(i17, i15, obj)) {
                        int iX = x(j10, obj);
                        w10.r(i17, (iX >> 31) ^ (iX + iX));
                    }
                    break;
                case 67:
                    if (o10.s(i17, i15, obj)) {
                        long jB = B(j10, obj);
                        w10.t(i17, (jB >> 63) ^ (jB + jB));
                    }
                    break;
                case 68:
                    if (o10.s(i17, i15, obj)) {
                        Object object5 = unsafe.getObject(obj, j10);
                        w10.q(i17, 3);
                        o10.D(i15).f((K0) object5, y10);
                        w10.q(i17, 4);
                    }
                    break;
                default:
                    break;
            }
            i15 += 3;
            i13 = 1048575;
            o10 = this;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:141:0x0423 A[PHI: r12 r17
      0x0423: PHI (r12v50 char) = (r12v32 char), (r12v33 char), (r12v39 char), (r12v41 char), (r12v42 char), (r12v43 char), (r12v47 char), (r12v51 char) binds: [B:206:0x05e5, B:202:0x05c6, B:174:0x051d, B:161:0x04b8, B:157:0x049b, B:153:0x047e, B:146:0x0443, B:140:0x0421] A[DONT_GENERATE, DONT_INLINE]
      0x0423: PHI (r17v21 int) = (r17v3 int), (r17v4 int), (r17v10 int), (r17v12 int), (r17v13 int), (r17v14 int), (r17v18 int), (r17v22 int) binds: [B:206:0x05e5, B:202:0x05c6, B:174:0x051d, B:161:0x04b8, B:157:0x049b, B:153:0x047e, B:146:0x0443, B:140:0x0421] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:196:0x058b A[PHI: r12 r17
      0x058b: PHI (r12v37 char) = (r12v31 char), (r12v38 char) binds: [B:210:0x0604, B:195:0x0589] A[DONT_GENERATE, DONT_INLINE]
      0x058b: PHI (r17v8 int) = (r17v2 int), (r17v9 int) binds: [B:210:0x0604, B:195:0x0589] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.gms.internal.play_billing.T1
    public final int g(AbstractC4802p1 abstractC4802p1) {
        int i10;
        char c10;
        int i11;
        int iV;
        int iW;
        int iV2;
        int iW2;
        int iH;
        int iV3;
        int size;
        int iN;
        int iV4;
        int iV5;
        int iV6;
        int iC;
        int iV7;
        int iW3;
        O1<T> o10 = this;
        AbstractC4802p1 abstractC4802p2 = abstractC4802p1;
        int i12 = 1;
        Unsafe unsafe = f53991k;
        int i13 = 1048575;
        int i14 = 1048575;
        int i15 = 0;
        int i16 = 0;
        int iA = 0;
        while (true) {
            int[] iArr = o10.f53992a;
            if (i15 >= iArr.length) {
                int iA2 = abstractC4802p2.zzc.a() + iA;
                if (o10.f53997f) {
                    V1 v9 = ((AbstractC4790m1) abstractC4802p2).zzb.f54110a;
                    if (v9.f54066b > 0) {
                        W1 w1D = v9.d(0);
                        InterfaceC4766g1 interfaceC4766g1 = w1D.f54052a;
                        Object obj = w1D.f54053b;
                        interfaceC4766g1.b();
                        throw null;
                    }
                    Iterator<T> it = v9.b().iterator();
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        InterfaceC4766g1 interfaceC4766g2 = (InterfaceC4766g1) entry.getKey();
                        entry.getValue();
                        interfaceC4766g2.b();
                        throw null;
                    }
                }
                return iA2;
            }
            int iA3 = o10.A(i15);
            int iZ = z(iA3);
            int i17 = iArr[i15];
            int i18 = iArr[i15 + 2];
            int i19 = i18 & i13;
            if (iZ <= 17) {
                if (i19 != i14) {
                    i16 = i19 == i13 ? 0 : unsafe.getInt(abstractC4802p2, i19);
                    i14 = i19;
                }
                i10 = i12 << (i18 >>> 20);
            } else {
                i10 = 0;
            }
            int i20 = iA3 & i13;
            if (iZ >= EnumC4774i1.zzJ.a()) {
                EnumC4774i1.zzW.getClass();
            }
            long j10 = i20;
            switch (iZ) {
                case 0:
                    c10 = 2;
                    i11 = 1;
                    if (o10.q(abstractC4802p2, i15, i14, i16, i10)) {
                        iA = C0993k.a(i17 << 3, 8, iA);
                    }
                    break;
                case 1:
                    c10 = 2;
                    i11 = 1;
                    if (o10.q(abstractC4802p2, i15, i14, i16, i10)) {
                        iA = C0993k.a(i17 << 3, 4, iA);
                    }
                    o10 = this;
                    abstractC4802p2 = abstractC4802p1;
                    break;
                case 2:
                    c10 = 2;
                    i11 = 1;
                    if (o10.q(abstractC4802p2, i15, i14, i16, i10)) {
                        long j11 = unsafe.getLong(abstractC4802p2, j10);
                        iV = W0.v(i17 << 3);
                        iW = W0.w(j11);
                        iA += iW + iV;
                    }
                    o10 = this;
                    break;
                case 3:
                    c10 = 2;
                    i11 = 1;
                    if (o10.q(abstractC4802p2, i15, i14, i16, i10)) {
                        long j12 = unsafe.getLong(abstractC4802p2, j10);
                        iV = W0.v(i17 << 3);
                        iW = W0.w(j12);
                        iA += iW + iV;
                    }
                    o10 = this;
                    break;
                case 4:
                    c10 = 2;
                    i11 = 1;
                    if (o10.q(abstractC4802p2, i15, i14, i16, i10)) {
                        long j13 = unsafe.getInt(abstractC4802p2, j10);
                        iV = W0.v(i17 << 3);
                        iW = W0.w(j13);
                        iA += iW + iV;
                    }
                    o10 = this;
                    break;
                case 5:
                    c10 = 2;
                    i11 = 1;
                    if (o10.q(abstractC4802p2, i15, i14, i16, i10)) {
                        iA = C0993k.a(i17 << 3, 8, iA);
                    }
                    o10 = this;
                    abstractC4802p2 = abstractC4802p1;
                    break;
                case 6:
                    c10 = 2;
                    i11 = 1;
                    if (o10.q(abstractC4802p2, i15, i14, i16, i10)) {
                        iA = C0993k.a(i17 << 3, 4, iA);
                    }
                    o10 = this;
                    abstractC4802p2 = abstractC4802p1;
                    break;
                case 7:
                    c10 = 2;
                    if (o10.q(abstractC4802p2, i15, i14, i16, i10)) {
                        i11 = 1;
                        iA = C0993k.a(i17 << 3, 1, iA);
                    } else {
                        i11 = 1;
                    }
                    o10 = this;
                    abstractC4802p2 = abstractC4802p1;
                    break;
                case 8:
                    c10 = 2;
                    if (o10.q(abstractC4802p2, i15, i14, i16, i10)) {
                        int i21 = i17 << 3;
                        Object object = unsafe.getObject(abstractC4802p2, j10);
                        if (object instanceof U0) {
                            int iV8 = W0.v(i21);
                            int iF = ((U0) object).f();
                            iA = A.b.a(iF, iF, iV8, iA);
                        } else {
                            int iV9 = W0.v(i21);
                            int i22 = C4799o2.f54154a;
                            int iA4 = C4787l2.a((String) object);
                            iA = A.b.a(iA4, iA4, iV9, iA);
                        }
                    }
                    i11 = 1;
                    o10 = this;
                    break;
                case 9:
                    c10 = 2;
                    if (o10.q(abstractC4802p2, i15, i14, i16, i10)) {
                        Object object2 = unsafe.getObject(abstractC4802p2, j10);
                        T1 t1D = o10.D(i15);
                        Gj.r rVar = U1.f54041a;
                        int iV10 = W0.v(i17 << 3);
                        int iC2 = ((K0) object2).c(t1D);
                        iA = A.b.a(iC2, iC2, iV10, iA);
                    }
                    i11 = 1;
                    break;
                case 10:
                    c10 = 2;
                    if (o10.q(abstractC4802p2, i15, i14, i16, i10)) {
                        U0 u9 = (U0) unsafe.getObject(abstractC4802p2, j10);
                        int iV11 = W0.v(i17 << 3);
                        int iF2 = u9.f();
                        iA = A.b.a(iF2, iF2, iV11, iA);
                    }
                    i11 = 1;
                    o10 = this;
                    break;
                case 11:
                    c10 = 2;
                    if (o10.q(abstractC4802p2, i15, i14, i16, i10)) {
                        iA = C0993k.a(unsafe.getInt(abstractC4802p2, j10), W0.v(i17 << 3), iA);
                    }
                    i11 = 1;
                    o10 = this;
                    break;
                case 12:
                    c10 = 2;
                    if (o10.q(abstractC4802p2, i15, i14, i16, i10)) {
                        long j14 = unsafe.getInt(abstractC4802p2, j10);
                        iV2 = W0.v(i17 << 3);
                        iW2 = W0.w(j14);
                        iA += iW2 + iV2;
                    }
                    i11 = 1;
                    o10 = this;
                    break;
                case 13:
                    c10 = 2;
                    if (o10.q(abstractC4802p2, i15, i14, i16, i10)) {
                        iA = C0993k.a(i17 << 3, 4, iA);
                    }
                    o10 = this;
                    abstractC4802p2 = abstractC4802p1;
                    i11 = 1;
                    break;
                case 14:
                    c10 = 2;
                    if (o10.q(abstractC4802p2, i15, i14, i16, i10)) {
                        iA = C0993k.a(i17 << 3, 8, iA);
                    }
                    o10 = this;
                    abstractC4802p2 = abstractC4802p1;
                    i11 = 1;
                    break;
                case 15:
                    c10 = 2;
                    if (o10.q(abstractC4802p2, i15, i14, i16, i10)) {
                        int i23 = unsafe.getInt(abstractC4802p2, j10);
                        iA = C0993k.a((i23 >> 31) ^ (i23 + i23), W0.v(i17 << 3), iA);
                    }
                    i11 = 1;
                    o10 = this;
                    break;
                case 16:
                    c10 = 2;
                    if (o10.q(abstractC4802p2, i15, i14, i16, i10)) {
                        long j15 = unsafe.getLong(abstractC4802p2, j10);
                        iV2 = W0.v(i17 << 3);
                        iW2 = W0.w((j15 >> 63) ^ (j15 + j15));
                        iA += iW2 + iV2;
                    }
                    i11 = 1;
                    o10 = this;
                    break;
                case 17:
                    c10 = 2;
                    if (o10.q(abstractC4802p2, i15, i14, i16, i10)) {
                        L1 l10 = (L1) unsafe.getObject(abstractC4802p2, j10);
                        T1 t1D2 = o10.D(i15);
                        Gj.r rVar2 = U1.f54041a;
                        int iV12 = W0.v(i17 << 3);
                        iA += ((K0) l10).c(t1D2) + iV12 + iV12;
                    }
                    i11 = 1;
                    break;
                case 18:
                    c10 = 2;
                    iH = U1.h(i17, (List) unsafe.getObject(abstractC4802p2, j10));
                    iA += iH;
                    i14 = i14;
                    i11 = 1;
                    break;
                case 19:
                    c10 = 2;
                    iH = U1.g(i17, (List) unsafe.getObject(abstractC4802p2, j10));
                    iA += iH;
                    i14 = i14;
                    i11 = 1;
                    break;
                case 20:
                    i14 = i14;
                    c10 = 2;
                    List list = (List) unsafe.getObject(abstractC4802p2, j10);
                    Gj.r rVar3 = U1.f54041a;
                    if (list.size() == 0) {
                        iV3 = 0;
                    } else {
                        iV3 = (W0.v(i17 << 3) * list.size()) + U1.j(list);
                    }
                    iA += iV3;
                    i14 = i14;
                    i11 = 1;
                    break;
                case 21:
                    i14 = i14;
                    c10 = 2;
                    List list2 = (List) unsafe.getObject(abstractC4802p2, j10);
                    Gj.r rVar4 = U1.f54041a;
                    size = list2.size();
                    if (size == 0) {
                        iV5 = 0;
                    } else {
                        iN = U1.n(list2);
                        iV4 = W0.v(i17 << 3);
                        iV5 = (iV4 * size) + iN;
                    }
                    iA += iV5;
                    i14 = i14;
                    i11 = 1;
                    break;
                case 22:
                    i14 = i14;
                    c10 = 2;
                    List list3 = (List) unsafe.getObject(abstractC4802p2, j10);
                    Gj.r rVar5 = U1.f54041a;
                    size = list3.size();
                    if (size == 0) {
                        iV5 = 0;
                    } else {
                        iN = U1.i(list3);
                        iV4 = W0.v(i17 << 3);
                        iV5 = (iV4 * size) + iN;
                    }
                    iA += iV5;
                    i14 = i14;
                    i11 = 1;
                    break;
                case 23:
                    c10 = 2;
                    iH = U1.h(i17, (List) unsafe.getObject(abstractC4802p2, j10));
                    iA += iH;
                    i14 = i14;
                    i11 = 1;
                    break;
                case 24:
                    c10 = 2;
                    iH = U1.g(i17, (List) unsafe.getObject(abstractC4802p2, j10));
                    iA += iH;
                    i14 = i14;
                    i11 = 1;
                    break;
                case 25:
                    i14 = i14;
                    c10 = 2;
                    List list4 = (List) unsafe.getObject(abstractC4802p2, j10);
                    Gj.r rVar6 = U1.f54041a;
                    int size2 = list4.size();
                    if (size2 == 0) {
                        iV3 = 0;
                    } else {
                        iV3 = (W0.v(i17 << 3) + 1) * size2;
                    }
                    iA += iV3;
                    i14 = i14;
                    i11 = 1;
                    break;
                case 26:
                    i14 = i14;
                    c10 = 2;
                    List list5 = (List) unsafe.getObject(abstractC4802p2, j10);
                    Gj.r rVar7 = U1.f54041a;
                    int size3 = list5.size();
                    if (size3 == 0) {
                        iV5 = 0;
                    } else {
                        iV5 = W0.v(i17 << 3) * size3;
                        if (list5 instanceof D1) {
                            D1 d10 = (D1) list5;
                            for (int i24 = 0; i24 < size3; i24++) {
                                Object objA = d10.a();
                                if (objA instanceof U0) {
                                    int iF3 = ((U0) objA).f();
                                    iV5 = C0993k.a(iF3, iF3, iV5);
                                } else {
                                    int i25 = C4799o2.f54154a;
                                    int iA5 = C4787l2.a((String) objA);
                                    iV5 = C0993k.a(iA5, iA5, iV5);
                                }
                            }
                        } else {
                            for (int i26 = 0; i26 < size3; i26++) {
                                Object obj2 = list5.get(i26);
                                if (obj2 instanceof U0) {
                                    int iF4 = ((U0) obj2).f();
                                    iV5 = C0993k.a(iF4, iF4, iV5);
                                } else {
                                    int i27 = C4799o2.f54154a;
                                    int iA6 = C4787l2.a((String) obj2);
                                    iV5 = C0993k.a(iA6, iA6, iV5);
                                }
                            }
                        }
                    }
                    iA += iV5;
                    i14 = i14;
                    i11 = 1;
                    break;
                case 27:
                    i14 = i14;
                    c10 = 2;
                    List list6 = (List) unsafe.getObject(abstractC4802p2, j10);
                    T1 t1D3 = o10.D(i15);
                    Gj.r rVar8 = U1.f54041a;
                    int size4 = list6.size();
                    if (size4 == 0) {
                        iV6 = 0;
                    } else {
                        iV6 = W0.v(i17 << 3) * size4;
                        for (int i28 = 0; i28 < size4; i28++) {
                            int iC3 = ((K0) list6.get(i28)).c(t1D3);
                            iV6 = C0993k.a(iC3, iC3, iV6);
                        }
                    }
                    iA += iV6;
                    i14 = i14;
                    i11 = 1;
                    break;
                case 28:
                    i14 = i14;
                    c10 = 2;
                    List list7 = (List) unsafe.getObject(abstractC4802p2, j10);
                    Gj.r rVar9 = U1.f54041a;
                    int size5 = list7.size();
                    if (size5 == 0) {
                        iV5 = 0;
                    } else {
                        iV5 = W0.v(i17 << 3) * size5;
                        for (int i29 = 0; i29 < list7.size(); i29++) {
                            int iF5 = ((U0) list7.get(i29)).f();
                            iV5 = C0993k.a(iF5, iF5, iV5);
                        }
                    }
                    iA += iV5;
                    i14 = i14;
                    i11 = 1;
                    break;
                case 29:
                    i14 = i14;
                    c10 = 2;
                    List list8 = (List) unsafe.getObject(abstractC4802p2, j10);
                    Gj.r rVar10 = U1.f54041a;
                    size = list8.size();
                    if (size == 0) {
                        iV5 = 0;
                    } else {
                        iN = U1.m(list8);
                        iV4 = W0.v(i17 << 3);
                        iV5 = (iV4 * size) + iN;
                    }
                    iA += iV5;
                    i14 = i14;
                    i11 = 1;
                    break;
                case 30:
                    i14 = i14;
                    c10 = 2;
                    List list9 = (List) unsafe.getObject(abstractC4802p2, j10);
                    Gj.r rVar11 = U1.f54041a;
                    size = list9.size();
                    if (size == 0) {
                        iV5 = 0;
                    } else {
                        iN = U1.f(list9);
                        iV4 = W0.v(i17 << 3);
                        iV5 = (iV4 * size) + iN;
                    }
                    iA += iV5;
                    i14 = i14;
                    i11 = 1;
                    break;
                case 31:
                    c10 = 2;
                    iH = U1.g(i17, (List) unsafe.getObject(abstractC4802p2, j10));
                    iA += iH;
                    i14 = i14;
                    i11 = 1;
                    break;
                case 32:
                    c10 = 2;
                    iH = U1.h(i17, (List) unsafe.getObject(abstractC4802p2, j10));
                    iA += iH;
                    i14 = i14;
                    i11 = 1;
                    break;
                case 33:
                    i14 = i14;
                    c10 = 2;
                    List list10 = (List) unsafe.getObject(abstractC4802p2, j10);
                    Gj.r rVar12 = U1.f54041a;
                    size = list10.size();
                    if (size == 0) {
                        iV5 = 0;
                    } else {
                        iN = U1.k(list10);
                        iV4 = W0.v(i17 << 3);
                        iV5 = (iV4 * size) + iN;
                    }
                    iA += iV5;
                    i14 = i14;
                    i11 = 1;
                    break;
                case 34:
                    i14 = i14;
                    c10 = 2;
                    List list11 = (List) unsafe.getObject(abstractC4802p2, j10);
                    Gj.r rVar13 = U1.f54041a;
                    size = list11.size();
                    if (size == 0) {
                        iV5 = 0;
                    } else {
                        iN = U1.l(list11);
                        iV4 = W0.v(i17 << 3);
                        iV5 = (iV4 * size) + iN;
                    }
                    iA += iV5;
                    i14 = i14;
                    i11 = 1;
                    break;
                case 35:
                    i14 = i14;
                    c10 = 2;
                    List list12 = (List) unsafe.getObject(abstractC4802p2, j10);
                    Gj.r rVar14 = U1.f54041a;
                    int size6 = list12.size() * 8;
                    if (size6 > 0) {
                        iA = A.b.a(size6, W0.v(i17 << 3), size6, iA);
                    }
                    i14 = i14;
                    i11 = 1;
                    break;
                case 36:
                    i14 = i14;
                    c10 = 2;
                    List list13 = (List) unsafe.getObject(abstractC4802p2, j10);
                    Gj.r rVar15 = U1.f54041a;
                    int size7 = list13.size() * 4;
                    if (size7 > 0) {
                        iA = A.b.a(size7, W0.v(i17 << 3), size7, iA);
                    }
                    i14 = i14;
                    i11 = 1;
                    break;
                case 37:
                    i14 = i14;
                    c10 = 2;
                    int iJ = U1.j((List) unsafe.getObject(abstractC4802p2, j10));
                    if (iJ > 0) {
                        iA = A.b.a(iJ, W0.v(i17 << 3), iJ, iA);
                    }
                    i14 = i14;
                    i11 = 1;
                    break;
                case 38:
                    i14 = i14;
                    c10 = 2;
                    int iN2 = U1.n((List) unsafe.getObject(abstractC4802p2, j10));
                    if (iN2 > 0) {
                        iA = A.b.a(iN2, W0.v(i17 << 3), iN2, iA);
                    }
                    i14 = i14;
                    i11 = 1;
                    break;
                case 39:
                    i14 = i14;
                    c10 = 2;
                    int i30 = U1.i((List) unsafe.getObject(abstractC4802p2, j10));
                    if (i30 > 0) {
                        iA = A.b.a(i30, W0.v(i17 << 3), i30, iA);
                    }
                    i14 = i14;
                    i11 = 1;
                    break;
                case 40:
                    i14 = i14;
                    c10 = 2;
                    List list14 = (List) unsafe.getObject(abstractC4802p2, j10);
                    Gj.r rVar16 = U1.f54041a;
                    int size8 = list14.size() * 8;
                    if (size8 > 0) {
                        iA = A.b.a(size8, W0.v(i17 << 3), size8, iA);
                    }
                    i14 = i14;
                    i11 = 1;
                    break;
                case 41:
                    i14 = i14;
                    c10 = 2;
                    List list15 = (List) unsafe.getObject(abstractC4802p2, j10);
                    Gj.r rVar17 = U1.f54041a;
                    int size9 = list15.size() * 4;
                    if (size9 > 0) {
                        iA = A.b.a(size9, W0.v(i17 << 3), size9, iA);
                    }
                    i14 = i14;
                    i11 = 1;
                    break;
                case 42:
                    i14 = i14;
                    c10 = 2;
                    List list16 = (List) unsafe.getObject(abstractC4802p2, j10);
                    Gj.r rVar18 = U1.f54041a;
                    int size10 = list16.size();
                    if (size10 > 0) {
                        iA = A.b.a(size10, W0.v(i17 << 3), size10, iA);
                    }
                    i14 = i14;
                    i11 = 1;
                    break;
                case 43:
                    i14 = i14;
                    c10 = 2;
                    int iM = U1.m((List) unsafe.getObject(abstractC4802p2, j10));
                    if (iM > 0) {
                        iA = A.b.a(iM, W0.v(i17 << 3), iM, iA);
                    }
                    i14 = i14;
                    i11 = 1;
                    break;
                case 44:
                    i14 = i14;
                    c10 = 2;
                    int iF6 = U1.f((List) unsafe.getObject(abstractC4802p2, j10));
                    if (iF6 > 0) {
                        iA = A.b.a(iF6, W0.v(i17 << 3), iF6, iA);
                    }
                    i14 = i14;
                    i11 = 1;
                    break;
                case 45:
                    i14 = i14;
                    c10 = 2;
                    List list17 = (List) unsafe.getObject(abstractC4802p2, j10);
                    Gj.r rVar19 = U1.f54041a;
                    int size11 = list17.size() * 4;
                    if (size11 > 0) {
                        iA = A.b.a(size11, W0.v(i17 << 3), size11, iA);
                    }
                    i14 = i14;
                    i11 = 1;
                    break;
                case 46:
                    i14 = i14;
                    c10 = 2;
                    List list18 = (List) unsafe.getObject(abstractC4802p2, j10);
                    Gj.r rVar20 = U1.f54041a;
                    int size12 = list18.size() * 8;
                    if (size12 > 0) {
                        iA = A.b.a(size12, W0.v(i17 << 3), size12, iA);
                    }
                    i14 = i14;
                    i11 = 1;
                    break;
                case 47:
                    i14 = i14;
                    c10 = 2;
                    int iK = U1.k((List) unsafe.getObject(abstractC4802p2, j10));
                    if (iK > 0) {
                        iA = A.b.a(iK, W0.v(i17 << 3), iK, iA);
                    }
                    i14 = i14;
                    i11 = 1;
                    break;
                case 48:
                    i14 = i14;
                    c10 = 2;
                    int iL = U1.l((List) unsafe.getObject(abstractC4802p2, j10));
                    if (iL > 0) {
                        iA = A.b.a(iL, W0.v(i17 << 3), iL, iA);
                    }
                    i14 = i14;
                    i11 = 1;
                    break;
                case 49:
                    i14 = i14;
                    c10 = 2;
                    List list19 = (List) unsafe.getObject(abstractC4802p2, j10);
                    T1 t1D4 = o10.D(i15);
                    Gj.r rVar21 = U1.f54041a;
                    int size13 = list19.size();
                    if (size13 == 0) {
                        iC = 0;
                    } else {
                        iC = 0;
                        for (int i31 = 0; i31 < size13; i31++) {
                            L1 l11 = (L1) list19.get(i31);
                            int iV13 = W0.v(i17 << 3);
                            iC += ((K0) l11).c(t1D4) + iV13 + iV13;
                        }
                    }
                    iA += iC;
                    i14 = i14;
                    i11 = 1;
                    break;
                case 50:
                    Object object3 = unsafe.getObject(abstractC4802p2, j10);
                    int i32 = i15 / 3;
                    I1 i33 = (I1) object3;
                    H1 h3 = (H1) o10.f53993b[i32 + i32];
                    if (i33.isEmpty()) {
                        iV6 = 0;
                    } else {
                        iV6 = 0;
                        for (Map.Entry entry2 : i33.entrySet()) {
                            Object key = entry2.getKey();
                            Object value = entry2.getValue();
                            h3.getClass();
                            int iV14 = W0.v(i17 << 3);
                            Ad.c cVar = h3.f53960a;
                            int i34 = i14;
                            int iA7 = C4770h1.a((EnumC4810r2) cVar.f428c, 2, value) + C4770h1.a((EnumC4810r2) cVar.f427b, 1, key);
                            iV6 = A.b.a(iA7, iA7, iV14, iV6);
                            i14 = i34;
                        }
                    }
                    i14 = i14;
                    c10 = 2;
                    iA += iV6;
                    i14 = i14;
                    i11 = 1;
                    break;
                case 51:
                    if (o10.s(i17, i15, abstractC4802p2)) {
                        iA = C0993k.a(i17 << 3, 8, iA);
                    }
                    c10 = 2;
                    i11 = 1;
                    break;
                case 52:
                    if (o10.s(i17, i15, abstractC4802p2)) {
                        iA = C0993k.a(i17 << 3, 4, iA);
                    }
                    c10 = 2;
                    i11 = 1;
                    break;
                case 53:
                    if (o10.s(i17, i15, abstractC4802p2)) {
                        long jB = B(j10, abstractC4802p2);
                        iV7 = W0.v(i17 << 3);
                        iW3 = W0.w(jB);
                        iA += iW3 + iV7;
                    }
                    c10 = 2;
                    i11 = 1;
                    break;
                case 54:
                    if (o10.s(i17, i15, abstractC4802p2)) {
                        long jB2 = B(j10, abstractC4802p2);
                        iV7 = W0.v(i17 << 3);
                        iW3 = W0.w(jB2);
                        iA += iW3 + iV7;
                    }
                    c10 = 2;
                    i11 = 1;
                    break;
                case 55:
                    if (o10.s(i17, i15, abstractC4802p2)) {
                        long jX = x(j10, abstractC4802p2);
                        iV7 = W0.v(i17 << 3);
                        iW3 = W0.w(jX);
                        iA += iW3 + iV7;
                    }
                    c10 = 2;
                    i11 = 1;
                    break;
                case 56:
                    if (o10.s(i17, i15, abstractC4802p2)) {
                        iA = C0993k.a(i17 << 3, 8, iA);
                    }
                    c10 = 2;
                    i11 = 1;
                    break;
                case 57:
                    if (o10.s(i17, i15, abstractC4802p2)) {
                        iA = C0993k.a(i17 << 3, 4, iA);
                    }
                    c10 = 2;
                    i11 = 1;
                    break;
                case 58:
                    if (o10.s(i17, i15, abstractC4802p2)) {
                        iA = C0993k.a(i17 << 3, 1, iA);
                    }
                    c10 = 2;
                    i11 = 1;
                    break;
                case 59:
                    if (o10.s(i17, i15, abstractC4802p2)) {
                        int i35 = i17 << 3;
                        Object object4 = unsafe.getObject(abstractC4802p2, j10);
                        if (object4 instanceof U0) {
                            int iV15 = W0.v(i35);
                            int iF7 = ((U0) object4).f();
                            iA = A.b.a(iF7, iF7, iV15, iA);
                        } else {
                            int iV16 = W0.v(i35);
                            int i36 = C4799o2.f54154a;
                            int iA8 = C4787l2.a((String) object4);
                            iA = A.b.a(iA8, iA8, iV16, iA);
                        }
                    }
                    c10 = 2;
                    i11 = 1;
                    break;
                case 60:
                    if (o10.s(i17, i15, abstractC4802p2)) {
                        Object object5 = unsafe.getObject(abstractC4802p2, j10);
                        T1 t1D5 = o10.D(i15);
                        Gj.r rVar22 = U1.f54041a;
                        int iV17 = W0.v(i17 << 3);
                        int iC4 = ((K0) object5).c(t1D5);
                        iA = A.b.a(iC4, iC4, iV17, iA);
                    }
                    c10 = 2;
                    i11 = 1;
                    break;
                case 61:
                    if (o10.s(i17, i15, abstractC4802p2)) {
                        U0 u10 = (U0) unsafe.getObject(abstractC4802p2, j10);
                        int iV18 = W0.v(i17 << 3);
                        int iF8 = u10.f();
                        iA = A.b.a(iF8, iF8, iV18, iA);
                    }
                    c10 = 2;
                    i11 = 1;
                    break;
                case 62:
                    if (o10.s(i17, i15, abstractC4802p2)) {
                        iA = C0993k.a(x(j10, abstractC4802p2), W0.v(i17 << 3), iA);
                    }
                    c10 = 2;
                    i11 = 1;
                    break;
                case 63:
                    if (o10.s(i17, i15, abstractC4802p2)) {
                        long jX2 = x(j10, abstractC4802p2);
                        iV7 = W0.v(i17 << 3);
                        iW3 = W0.w(jX2);
                        iA += iW3 + iV7;
                    }
                    c10 = 2;
                    i11 = 1;
                    break;
                case 64:
                    if (o10.s(i17, i15, abstractC4802p2)) {
                        iA = C0993k.a(i17 << 3, 4, iA);
                    }
                    c10 = 2;
                    i11 = 1;
                    break;
                case 65:
                    if (o10.s(i17, i15, abstractC4802p2)) {
                        iA = C0993k.a(i17 << 3, 8, iA);
                    }
                    c10 = 2;
                    i11 = 1;
                    break;
                case 66:
                    if (o10.s(i17, i15, abstractC4802p2)) {
                        int iX = x(j10, abstractC4802p2);
                        iA = C0993k.a((iX >> 31) ^ (iX + iX), W0.v(i17 << 3), iA);
                    }
                    c10 = 2;
                    i11 = 1;
                    break;
                case 67:
                    if (o10.s(i17, i15, abstractC4802p2)) {
                        long jB3 = B(j10, abstractC4802p2);
                        iV7 = W0.v(i17 << 3);
                        iW3 = W0.w((jB3 >> 63) ^ (jB3 + jB3));
                        iA += iW3 + iV7;
                    }
                    c10 = 2;
                    i11 = 1;
                    break;
                case 68:
                    if (o10.s(i17, i15, abstractC4802p2)) {
                        L1 l12 = (L1) unsafe.getObject(abstractC4802p2, j10);
                        T1 t1D6 = o10.D(i15);
                        Gj.r rVar23 = U1.f54041a;
                        int iV19 = W0.v(i17 << 3);
                        iA += ((K0) l12).c(t1D6) + iV19 + iV19;
                    }
                    c10 = 2;
                    i11 = 1;
                    break;
                default:
                    c10 = 2;
                    i11 = 1;
                    break;
            }
            i15 += 3;
            i12 = i11;
            i13 = 1048575;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.T1
    public final int h(AbstractC4802p1 abstractC4802p1) {
        int i10;
        long jDoubleToLongBits;
        int i11;
        int iFloatToIntBits;
        int i12;
        int iHashCode = 0;
        for (int i13 = 0; i13 < this.f53992a.length; i13 += 3) {
            int iA = A(i13);
            int iZ = z(iA);
            if (iZ <= 50 || iZ >= 69) {
                long j10 = iA & 1048575;
                int iHashCode2 = 37;
                switch (iZ) {
                    case 0:
                        i10 = iHashCode * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(C4783k2.f54122c.a(j10, abstractC4802p1));
                        byte[] bArr = C4825v1.f54174a;
                        iHashCode = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                        break;
                    case 1:
                        i11 = iHashCode * 53;
                        iFloatToIntBits = Float.floatToIntBits(C4783k2.f54122c.b(j10, abstractC4802p1));
                        iHashCode = i11 + iFloatToIntBits;
                        break;
                    case 2:
                        i10 = iHashCode * 53;
                        jDoubleToLongBits = C4783k2.b(j10, abstractC4802p1);
                        byte[] bArr2 = C4825v1.f54174a;
                        iHashCode = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                        break;
                    case 3:
                        i10 = iHashCode * 53;
                        jDoubleToLongBits = C4783k2.b(j10, abstractC4802p1);
                        byte[] bArr3 = C4825v1.f54174a;
                        iHashCode = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                        break;
                    case 4:
                        i11 = iHashCode * 53;
                        iFloatToIntBits = C4783k2.a(j10, abstractC4802p1);
                        iHashCode = i11 + iFloatToIntBits;
                        break;
                    case 5:
                        i10 = iHashCode * 53;
                        jDoubleToLongBits = C4783k2.b(j10, abstractC4802p1);
                        byte[] bArr4 = C4825v1.f54174a;
                        iHashCode = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                        break;
                    case 6:
                        i11 = iHashCode * 53;
                        iFloatToIntBits = C4783k2.a(j10, abstractC4802p1);
                        iHashCode = i11 + iFloatToIntBits;
                        break;
                    case 7:
                        i11 = iHashCode * 53;
                        boolean zF = C4783k2.f54122c.f(j10, abstractC4802p1);
                        byte[] bArr5 = C4825v1.f54174a;
                        iFloatToIntBits = zF ? 1231 : 1237;
                        iHashCode = i11 + iFloatToIntBits;
                        break;
                    case 8:
                        i11 = iHashCode * 53;
                        iFloatToIntBits = ((String) C4783k2.d(j10, abstractC4802p1)).hashCode();
                        iHashCode = i11 + iFloatToIntBits;
                        break;
                    case 9:
                        i12 = iHashCode * 53;
                        Object objD = C4783k2.d(j10, abstractC4802p1);
                        if (objD != null) {
                            iHashCode2 = objD.hashCode();
                        }
                        iHashCode = i12 + iHashCode2;
                        break;
                    case 10:
                        i11 = iHashCode * 53;
                        iFloatToIntBits = C4783k2.d(j10, abstractC4802p1).hashCode();
                        iHashCode = i11 + iFloatToIntBits;
                        break;
                    case 11:
                        i11 = iHashCode * 53;
                        iFloatToIntBits = C4783k2.a(j10, abstractC4802p1);
                        iHashCode = i11 + iFloatToIntBits;
                        break;
                    case 12:
                        i11 = iHashCode * 53;
                        iFloatToIntBits = C4783k2.a(j10, abstractC4802p1);
                        iHashCode = i11 + iFloatToIntBits;
                        break;
                    case 13:
                        i11 = iHashCode * 53;
                        iFloatToIntBits = C4783k2.a(j10, abstractC4802p1);
                        iHashCode = i11 + iFloatToIntBits;
                        break;
                    case 14:
                        i10 = iHashCode * 53;
                        jDoubleToLongBits = C4783k2.b(j10, abstractC4802p1);
                        byte[] bArr6 = C4825v1.f54174a;
                        iHashCode = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                        break;
                    case 15:
                        i11 = iHashCode * 53;
                        iFloatToIntBits = C4783k2.a(j10, abstractC4802p1);
                        iHashCode = i11 + iFloatToIntBits;
                        break;
                    case 16:
                        i10 = iHashCode * 53;
                        jDoubleToLongBits = C4783k2.b(j10, abstractC4802p1);
                        byte[] bArr7 = C4825v1.f54174a;
                        iHashCode = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                        break;
                    case 17:
                        i12 = iHashCode * 53;
                        Object objD2 = C4783k2.d(j10, abstractC4802p1);
                        if (objD2 != null) {
                            iHashCode2 = objD2.hashCode();
                        }
                        iHashCode = i12 + iHashCode2;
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
                        i11 = iHashCode * 53;
                        iFloatToIntBits = C4783k2.d(j10, abstractC4802p1).hashCode();
                        iHashCode = i11 + iFloatToIntBits;
                        break;
                    case 50:
                        i11 = iHashCode * 53;
                        iFloatToIntBits = C4783k2.d(j10, abstractC4802p1).hashCode();
                        iHashCode = i11 + iFloatToIntBits;
                        break;
                }
            }
        }
        int i14 = this.f54000i;
        while (true) {
            int[] iArr = this.f53998g;
            if (i14 >= iArr.length) {
                int iHashCode3 = abstractC4802p1.zzc.hashCode() + (iHashCode * 53);
                if (this.f53997f) {
                    return ((AbstractC4790m1) abstractC4802p1).zzb.f54110a.hashCode() + (iHashCode3 * 53);
                }
                return iHashCode3;
            }
            int i15 = iArr[i14];
            if (!s(0, i15, abstractC4802p1)) {
                iHashCode = C4783k2.d(A(i15) & 1048575, abstractC4802p1).hashCode() + (iHashCode * 53);
            }
            i14++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.T1
    public final void i(Object obj, byte[] bArr, int i10, int i11, N0 n10) throws IOException {
        u(obj, bArr, i10, i11, 0, n10);
    }

    public final void j(Object obj, int i10, Object obj2) {
        if (p(i10, obj2)) {
            int iA = A(i10) & 1048575;
            Unsafe unsafe = f53991k;
            long j10 = iA;
            Object object = unsafe.getObject(obj2, j10);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f53992a[i10] + " is present but null: " + obj2.toString());
            }
            T1 t1D = D(i10);
            if (!p(i10, obj)) {
                if (r(object)) {
                    AbstractC4802p1 abstractC4802p1D = t1D.d();
                    t1D.b(abstractC4802p1D, object);
                    unsafe.putObject(obj, j10, abstractC4802p1D);
                } else {
                    unsafe.putObject(obj, j10, object);
                }
                l(i10, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j10);
            if (!r(object2)) {
                AbstractC4802p1 abstractC4802p1D2 = t1D.d();
                t1D.b(abstractC4802p1D2, object2);
                unsafe.putObject(obj, j10, abstractC4802p1D2);
                object2 = abstractC4802p1D2;
            }
            t1D.b(object2, object);
        }
    }

    public final void k(Object obj, int i10, Object obj2) {
        int[] iArr = this.f53992a;
        int i11 = iArr[i10];
        if (s(i11, i10, obj2)) {
            int iA = A(i10) & 1048575;
            Unsafe unsafe = f53991k;
            long j10 = iA;
            Object object = unsafe.getObject(obj2, j10);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i10] + " is present but null: " + obj2.toString());
            }
            T1 t1D = D(i10);
            if (!s(i11, i10, obj)) {
                if (r(object)) {
                    AbstractC4802p1 abstractC4802p1D = t1D.d();
                    t1D.b(abstractC4802p1D, object);
                    unsafe.putObject(obj, j10, abstractC4802p1D);
                } else {
                    unsafe.putObject(obj, j10, object);
                }
                C4783k2.h(i11, iArr[i10 + 2] & 1048575, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j10);
            if (!r(object2)) {
                AbstractC4802p1 abstractC4802p1D2 = t1D.d();
                t1D.b(abstractC4802p1D2, object2);
                unsafe.putObject(obj, j10, abstractC4802p1D2);
                object2 = abstractC4802p1D2;
            }
            t1D.b(object2, object);
        }
    }

    public final void l(int i10, Object obj) {
        int i11 = this.f53992a[i10 + 2];
        long j10 = 1048575 & i11;
        if (j10 == 1048575) {
            return;
        }
        C4783k2.h((1 << (i11 >>> 20)) | C4783k2.a(j10, obj), j10, obj);
    }

    public final void m(Object obj, int i10, Object obj2) {
        f53991k.putObject(obj, A(i10) & 1048575, obj2);
        l(i10, obj);
    }

    public final void n(int i10, int i11, Object obj, Object obj2) {
        f53991k.putObject(obj, A(i11) & 1048575, obj2);
        C4783k2.h(i10, this.f53992a[i11 + 2] & 1048575, obj);
    }

    public final boolean o(AbstractC4802p1 abstractC4802p1, AbstractC4802p1 abstractC4802p2, int i10) {
        return p(i10, abstractC4802p1) == p(i10, abstractC4802p2);
    }

    public final boolean p(int i10, Object obj) {
        int i11 = this.f53992a[i10 + 2];
        long j10 = i11 & 1048575;
        if (j10 == 1048575) {
            int iA = A(i10);
            long j11 = iA & 1048575;
            switch (z(iA)) {
                case 0:
                    if (Double.doubleToRawLongBits(C4783k2.f54122c.a(j11, obj)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(C4783k2.f54122c.b(j11, obj)) == 0) {
                        return false;
                    }
                    break;
                case 2:
                    if (C4783k2.b(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (C4783k2.b(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (C4783k2.a(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (C4783k2.b(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 6:
                    if (C4783k2.a(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 7:
                    return C4783k2.f54122c.f(j11, obj);
                case 8:
                    Object objD = C4783k2.d(j11, obj);
                    if (objD instanceof String) {
                        if (((String) objD).isEmpty()) {
                            return false;
                        }
                    } else {
                        if (!(objD instanceof U0)) {
                            throw new IllegalArgumentException();
                        }
                        if (U0.f54039b.equals(objD)) {
                            return false;
                        }
                    }
                case 9:
                    if (C4783k2.d(j11, obj) == null) {
                        return false;
                    }
                    break;
                case 10:
                    if (U0.f54039b.equals(C4783k2.d(j11, obj))) {
                        return false;
                    }
                    break;
                case 11:
                    if (C4783k2.a(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (C4783k2.a(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (C4783k2.a(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (C4783k2.b(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (C4783k2.a(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (C4783k2.b(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (C4783k2.d(j11, obj) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i11 >>> 20)) & C4783k2.a(j10, obj)) == 0) {
            return false;
        }
        return true;
    }

    public final boolean q(Object obj, int i10, int i11, int i12, int i13) {
        if (i11 == 1048575) {
            return p(i10, obj);
        }
        return (i12 & i13) != 0;
    }

    public final boolean s(int i10, int i11, Object obj) {
        return C4783k2.a((long) (this.f53992a[i11 + 2] & 1048575), obj) == i10;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 47721. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final int u(java.lang.Object r38, byte[] r39, int r40, int r41, int r42, com.google.android.gms.internal.play_billing.N0 r43) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 4772
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.O1.u(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.play_billing.N0):int");
    }

    public final int y(int i10, int i11) {
        int[] iArr = this.f53992a;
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
}
