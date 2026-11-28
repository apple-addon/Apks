package com.google.android.gms.internal.play_billing;

import com.google.android.exoplayer2.C16311C;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000A.C0001b;
import p006A6.C0087m;
import p013Ad.C0117c;
import p047C3.C0532k;
import p149Gj.C1727r;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.O1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17357O1<T> implements InterfaceC17376T1<T> {

    /* JADX INFO: renamed from: j */
    public static final int[] f55435j = new int[0];

    /* JADX INFO: renamed from: k */
    public static final Unsafe f55436k = C17455k2.m22093e();

    /* JADX INFO: renamed from: a */
    public final int[] f55437a;

    /* JADX INFO: renamed from: b */
    public final Object[] f55438b;

    /* JADX INFO: renamed from: c */
    public final int f55439c;

    /* JADX INFO: renamed from: d */
    public final int f55440d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC17345L1 f55441e;

    /* JADX INFO: renamed from: f */
    public final boolean f55442f;

    /* JADX INFO: renamed from: g */
    public final int[] f55443g;

    /* JADX INFO: renamed from: h */
    public final int f55444h;

    /* JADX INFO: renamed from: i */
    public final int f55445i;

    public C17357O1(int[] iArr, Object[] objArr, int i10, int i11, InterfaceC17345L1 interfaceC17345L1, int[] iArr2, int i12, int i13, C1727r c1727r, C17424e1 c17424e1) {
        this.f55437a = iArr;
        this.f55438b = objArr;
        this.f55439c = i10;
        this.f55440d = i11;
        boolean z10 = false;
        if (c17424e1 != null && (interfaceC17345L1 instanceof AbstractC17464m1)) {
            z10 = true;
        }
        this.f55442f = z10;
        this.f55443g = iArr2;
        this.f55444h = i12;
        this.f55445i = i13;
        this.f55441e = interfaceC17345L1;
    }

    /* JADX INFO: renamed from: B */
    public static long m21886B(long j10, Object obj) {
        return ((Long) C17455k2.m22092d(j10, obj)).longValue();
    }

    /* JADX INFO: renamed from: G */
    public static Field m21887G(Class cls, String str) {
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
            StringBuilder sbM226b = C0087m.m226b("Field ", str, " for ", name, " not found. Known fields are ");
            sbM226b.append(string);
            throw new RuntimeException(sbM226b.toString(), e10);
        }
    }

    /* JADX INFO: renamed from: r */
    public static boolean m21888r(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC17479p1) {
            return ((AbstractC17479p1) obj).m22134g();
        }
        return true;
    }

    /* JADX INFO: renamed from: t */
    public static final int m21889t(byte[] bArr, int i10, int i11, EnumC17490r2 enumC17490r2, Class cls, C17352N0 c17352n0) throws IOException {
        EnumC17490r2 enumC17490r3 = EnumC17490r2.zza;
        switch (enumC17490r2.ordinal()) {
            case 0:
                int i12 = i10 + 8;
                c17352n0.f55427c = Double.valueOf(Double.longBitsToDouble(C17356O0.m21884n(i10, bArr)));
                return i12;
            case 1:
                int i13 = i10 + 4;
                c17352n0.f55427c = Float.valueOf(Float.intBitsToFloat(C17356O0.m21872b(i10, bArr)));
                return i13;
            case 2:
            case 3:
                int iM21880j = C17356O0.m21880j(bArr, i10, c17352n0);
                c17352n0.f55427c = Long.valueOf(c17352n0.f55426b);
                return iM21880j;
            case 4:
            case 12:
            case 13:
                int iM21877g = C17356O0.m21877g(bArr, i10, c17352n0);
                c17352n0.f55427c = Integer.valueOf(c17352n0.f55425a);
                return iM21877g;
            case 5:
            case 15:
                int i14 = i10 + 8;
                c17352n0.f55427c = Long.valueOf(C17356O0.m21884n(i10, bArr));
                return i14;
            case 6:
            case 14:
                int i15 = i10 + 4;
                c17352n0.f55427c = Integer.valueOf(C17356O0.m21872b(i10, bArr));
                return i15;
            case 7:
                int iM21880j2 = C17356O0.m21880j(bArr, i10, c17352n0);
                c17352n0.f55427c = Boolean.valueOf(c17352n0.f55426b != 0);
                return iM21880j2;
            case 8:
                return C17356O0.m21875e(bArr, i10, c17352n0);
            case 9:
            default:
                throw new RuntimeException("unsupported field type.");
            case 10:
                InterfaceC17376T1 interfaceC17376T1M21921a = C17365Q1.f55463b.m21921a(cls);
                AbstractC17479p1 abstractC17479p1Mo21902d = interfaceC17376T1M21921a.mo21902d();
                int iM21882l = C17356O0.m21882l(abstractC17479p1Mo21902d, interfaceC17376T1M21921a, bArr, i10, i11, c17352n0);
                interfaceC17376T1M21921a.mo21899a(abstractC17479p1Mo21902d);
                c17352n0.f55427c = abstractC17479p1Mo21902d;
                return iM21882l;
            case 11:
                return C17356O0.m21871a(bArr, i10, c17352n0);
            case 16:
                int iM21877g2 = C17356O0.m21877g(bArr, i10, c17352n0);
                c17352n0.f55427c = Integer.valueOf(C17383V0.m21960a(c17352n0.f55425a));
                return iM21877g2;
            case 17:
                int iM21880j3 = C17356O0.m21880j(bArr, i10, c17352n0);
                c17352n0.f55427c = Long.valueOf(C17383V0.m21961b(c17352n0.f55426b));
                return iM21880j3;
        }
    }

    /* JADX INFO: renamed from: v */
    public static C17430f2 m21890v(Object obj) {
        AbstractC17479p1 abstractC17479p1 = (AbstractC17479p1) obj;
        C17430f2 c17430f2 = abstractC17479p1.zzc;
        if (c17430f2 != C17430f2.f55546f) {
            return c17430f2;
        }
        C17430f2 c17430f2M22051b = C17430f2.m22051b();
        abstractC17479p1.zzc = c17430f2M22051b;
        return c17430f2M22051b;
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
    /* JADX INFO: renamed from: w */
    public static C17357O1 m21891w(InterfaceC17341K1 interfaceC17341K1, C1727r c1727r, C17424e1 c17424e1) {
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
        Field fieldM21887G;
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
        Field fieldM21887G2;
        int i39;
        Object obj2;
        Field fieldM21887G3;
        int i40;
        char cCharAt9;
        int i41;
        char cCharAt10;
        int i42;
        char cCharAt11;
        int i43;
        char cCharAt12;
        Unsafe unsafe = f55436k;
        if (unsafe == null) {
            throw new RuntimeException("Lite gencode is primarily intended for Android use and uses sun.misc.Unsafe which is not available in the current environment. To run in this environment, you may need to switch to standard gencode.");
        }
        if (!(interfaceC17341K1 instanceof C17372S1)) {
            throw null;
        }
        C17372S1 c17372s1 = (C17372S1) interfaceC17341K1;
        String str = c17372s1.f55473b;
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
            iArr = f55435j;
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
        Class<?> cls = c17372s1.f55472a.getClass();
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
            int i88 = iCharAt10 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            Object[] objArr2 = c17372s1.f55474c;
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
                    } else if (c17372s1.mo21837c() == 1 || i88 != 0) {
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
                        fieldM21887G2 = (Field) obj;
                    } else {
                        fieldM21887G2 = m21887G(cls, (String) obj);
                        objArr2[i38] = fieldM21887G2;
                        iArr[i75] = i77;
                        i75++;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldM21887G2);
                    i39 = i38 + 1;
                    obj2 = objArr2[i39];
                    if (obj2 instanceof Field) {
                        fieldM21887G3 = (Field) obj2;
                    } else {
                        fieldM21887G3 = m21887G(cls, (String) obj2);
                        objArr2[i39] = fieldM21887G3;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM21887G3);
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
                    fieldM21887G2 = (Field) obj;
                } else {
                    fieldM21887G2 = m21887G(cls, (String) obj);
                    objArr2[i38] = fieldM21887G2;
                    iArr[i75] = i77;
                    i75++;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldM21887G2);
                i39 = i38 + 1;
                obj2 = objArr2[i39];
                if (obj2 instanceof Field) {
                    fieldM21887G3 = (Field) obj2;
                } else {
                    fieldM21887G3 = m21887G(cls, (String) obj2);
                    objArr2[i39] = fieldM21887G3;
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM21887G3);
                i27 = i97;
                iObjectFieldOffset = iObjectFieldOffset4;
                iCharAt9 = iCharAt9;
            } else {
                i26 = i44;
                int i98 = i13 + 1;
                Field fieldM21887G4 = m21887G(cls, (String) objArr2[i13]);
                if (i86 == 9 || i86 == 17) {
                    int i99 = i77 / 3;
                    objArr[i99 + i99 + 1] = fieldM21887G4.getType();
                } else {
                    if (i86 != 27) {
                        if (i86 == 49) {
                            i13 += 2;
                            i31 = 1;
                        } else if (i86 == 12 || i86 == 30 || i86 == 44) {
                            iCharAt9 = iCharAt9;
                            if (c17372s1.mo21837c() == 1 || i88 != 0) {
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
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM21887G4);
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
                                fieldM21887G = (Field) obj3;
                            } else {
                                fieldM21887G = m21887G(cls, (String) obj3);
                                objArr2[i108] = fieldM21887G;
                            }
                            i29 = iCharAt12 % 32;
                            i28 = i104;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM21887G);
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
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM21887G4);
                    iObjectFieldOffset2 = 1048575;
                    if ((iCharAt10 & 4096) != 0) {
                    }
                    i28 = i25;
                }
                i25 = i25;
                i27 = i88;
                i13 = i98;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM21887G4);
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
        return new C17357O1(iArr2, objArr, i12, i15, c17372s1.f55472a, iArr, i14, i72, c1727r, c17424e1);
    }

    /* JADX INFO: renamed from: x */
    public static int m21892x(long j10, Object obj) {
        return ((Integer) C17455k2.m22092d(j10, obj)).intValue();
    }

    /* JADX INFO: renamed from: z */
    public static int m21893z(int i10) {
        return (i10 >>> 20) & 255;
    }

    /* JADX INFO: renamed from: A */
    public final int m21894A(int i10) {
        return this.f55437a[i10 + 1];
    }

    /* JADX INFO: renamed from: C */
    public final InterfaceC17494s1 m21895C(int i10) {
        int i11 = i10 / 3;
        return (InterfaceC17494s1) this.f55438b[i11 + i11 + 1];
    }

    /* JADX INFO: renamed from: D */
    public final InterfaceC17376T1 m21896D(int i10) {
        int i11 = i10 / 3;
        int i12 = i11 + i11;
        Object[] objArr = this.f55438b;
        InterfaceC17376T1 interfaceC17376T1 = (InterfaceC17376T1) objArr[i12];
        if (interfaceC17376T1 != null) {
            return interfaceC17376T1;
        }
        InterfaceC17376T1 interfaceC17376T1M21921a = C17365Q1.f55463b.m21921a((Class) objArr[i12 + 1]);
        objArr[i12] = interfaceC17376T1M21921a;
        return interfaceC17376T1M21921a;
    }

    /* JADX INFO: renamed from: E */
    public final Object m21897E(int i10, Object obj) {
        InterfaceC17376T1 interfaceC17376T1M21896D = m21896D(i10);
        int iM21894A = m21894A(i10) & 1048575;
        if (!m21914p(i10, obj)) {
            return interfaceC17376T1M21896D.mo21902d();
        }
        Object object = f55436k.getObject(obj, iM21894A);
        if (m21888r(object)) {
            return object;
        }
        AbstractC17479p1 abstractC17479p1Mo21902d = interfaceC17376T1M21896D.mo21902d();
        if (object != null) {
            interfaceC17376T1M21896D.mo21900b(abstractC17479p1Mo21902d, object);
        }
        return abstractC17479p1Mo21902d;
    }

    /* JADX INFO: renamed from: F */
    public final Object m21898F(int i10, int i11, Object obj) {
        InterfaceC17376T1 interfaceC17376T1M21896D = m21896D(i11);
        if (!m21916s(i10, i11, obj)) {
            return interfaceC17376T1M21896D.mo21902d();
        }
        Object object = f55436k.getObject(obj, m21894A(i11) & 1048575);
        if (m21888r(object)) {
            return object;
        }
        AbstractC17479p1 abstractC17479p1Mo21902d = interfaceC17376T1M21896D.mo21902d();
        if (object != null) {
            interfaceC17376T1M21896D.mo21900b(abstractC17479p1Mo21902d, object);
        }
        return abstractC17479p1Mo21902d;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0072  */
    /* JADX WARN: Code duplicated, block: B:44:0x007f A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.play_billing.InterfaceC17376T1
    /* JADX INFO: renamed from: a */
    public final void mo21899a(Object obj) {
        if (!m21888r(obj)) {
            return;
        }
        if (obj instanceof AbstractC17479p1) {
            AbstractC17479p1 abstractC17479p1 = (AbstractC17479p1) obj;
            abstractC17479p1.m22133f();
            abstractC17479p1.zza = 0;
            abstractC17479p1.m22132d();
        }
        int i10 = 0;
        while (true) {
            int[] iArr = this.f55437a;
            if (i10 >= iArr.length) {
                C17430f2 c17430f2 = ((AbstractC17479p1) obj).zzc;
                if (c17430f2.f55551e) {
                    c17430f2.f55551e = false;
                }
                if (this.f55442f) {
                    ((AbstractC17464m1) obj).zzb.m22072c();
                    return;
                }
                return;
            }
            int iM21894A = m21894A(i10);
            int i11 = 1048575 & iM21894A;
            int iM21893z = m21893z(iM21894A);
            long j10 = i11;
            if (iM21893z != 9) {
                if (iM21893z != 60 && iM21893z != 68) {
                    switch (iM21893z) {
                        case 17:
                            if (m21914p(i10, obj)) {
                                m21896D(i10).mo21899a(f55436k.getObject(obj, j10));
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
                            ((InterfaceC17502u1) C17455k2.m22092d(j10, obj)).mo21845b();
                            break;
                        case 50:
                            Unsafe unsafe = f55436k;
                            Object object = unsafe.getObject(obj, j10);
                            if (object != null) {
                                ((C17333I1) object).f55409a = false;
                                unsafe.putObject(obj, j10, object);
                            }
                            break;
                    }
                } else if (m21916s(iArr[i10], i10, obj)) {
                    m21896D(i10).mo21899a(f55436k.getObject(obj, j10));
                }
            } else if (m21914p(i10, obj)) {
                m21896D(i10).mo21899a(f55436k.getObject(obj, j10));
            }
            i10 += 3;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // com.google.android.gms.internal.play_billing.InterfaceC17376T1
    /* JADX INFO: renamed from: b */
    public final void mo21900b(Object obj, Object obj2) {
        Object obj3;
        if (!m21888r(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
        obj2.getClass();
        int i10 = 0;
        while (true) {
            int[] iArr = this.f55437a;
            if (i10 >= iArr.length) {
                Object obj4 = obj;
                C17380U1.m21949o(obj4, obj2);
                if (!this.f55442f || ((AbstractC17464m1) obj2).zzb.f55555a.isEmpty()) {
                    return;
                }
                throw null;
            }
            int iM21894A = m21894A(i10);
            int i11 = iM21894A & 1048575;
            int iM21893z = m21893z(iM21894A);
            int i12 = iArr[i10];
            long j10 = i11;
            switch (iM21893z) {
                case 0:
                    if (!m21914p(i10, obj2)) {
                        obj3 = obj;
                    } else {
                        AbstractC17450j2 abstractC17450j2 = C17455k2.f55567c;
                        obj3 = obj;
                        abstractC17450j2.mo22077d(obj3, j10, abstractC17450j2.mo22074a(j10, obj2));
                        m21910l(i10, obj3);
                    }
                    break;
                case 1:
                    if (m21914p(i10, obj2)) {
                        AbstractC17450j2 abstractC17450j3 = C17455k2.f55567c;
                        abstractC17450j3.mo22078e(obj, j10, abstractC17450j3.mo22075b(j10, obj2));
                        m21910l(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (m21914p(i10, obj2)) {
                        C17455k2.m22097i(obj, j10, C17455k2.m22090b(j10, obj2));
                        m21910l(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (m21914p(i10, obj2)) {
                        C17455k2.m22097i(obj, j10, C17455k2.m22090b(j10, obj2));
                        m21910l(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (m21914p(i10, obj2)) {
                        C17455k2.m22096h(C17455k2.m22089a(j10, obj2), j10, obj);
                        m21910l(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (m21914p(i10, obj2)) {
                        C17455k2.m22097i(obj, j10, C17455k2.m22090b(j10, obj2));
                        m21910l(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (m21914p(i10, obj2)) {
                        C17455k2.m22096h(C17455k2.m22089a(j10, obj2), j10, obj);
                        m21910l(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (m21914p(i10, obj2)) {
                        AbstractC17450j2 abstractC17450j4 = C17455k2.f55567c;
                        abstractC17450j4.mo22076c(abstractC17450j4.mo22079f(j10, obj2), j10, obj);
                        m21910l(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (m21914p(i10, obj2)) {
                        C17455k2.m22098j(j10, obj, C17455k2.m22092d(j10, obj2));
                        m21910l(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    m21908j(obj, i10, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (m21914p(i10, obj2)) {
                        C17455k2.m22098j(j10, obj, C17455k2.m22092d(j10, obj2));
                        m21910l(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (m21914p(i10, obj2)) {
                        C17455k2.m22096h(C17455k2.m22089a(j10, obj2), j10, obj);
                        m21910l(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (m21914p(i10, obj2)) {
                        C17455k2.m22096h(C17455k2.m22089a(j10, obj2), j10, obj);
                        m21910l(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (m21914p(i10, obj2)) {
                        C17455k2.m22096h(C17455k2.m22089a(j10, obj2), j10, obj);
                        m21910l(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (m21914p(i10, obj2)) {
                        C17455k2.m22097i(obj, j10, C17455k2.m22090b(j10, obj2));
                        m21910l(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (m21914p(i10, obj2)) {
                        C17455k2.m22096h(C17455k2.m22089a(j10, obj2), j10, obj);
                        m21910l(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (m21914p(i10, obj2)) {
                        C17455k2.m22097i(obj, j10, C17455k2.m22090b(j10, obj2));
                        m21910l(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    m21908j(obj, i10, obj2);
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
                    InterfaceC17502u1 interfaceC17502u1Mo21819p = (InterfaceC17502u1) C17455k2.m22092d(j10, obj);
                    InterfaceC17502u1 interfaceC17502u1 = (InterfaceC17502u1) C17455k2.m22092d(j10, obj2);
                    int size = interfaceC17502u1Mo21819p.size();
                    int size2 = interfaceC17502u1.size();
                    if (size > 0 && size2 > 0) {
                        if (!interfaceC17502u1Mo21819p.mo21846c()) {
                            interfaceC17502u1Mo21819p = interfaceC17502u1Mo21819p.mo21819p(size2 + size);
                        }
                        interfaceC17502u1Mo21819p.addAll(interfaceC17502u1);
                    }
                    if (size > 0) {
                        interfaceC17502u1 = interfaceC17502u1Mo21819p;
                    }
                    C17455k2.m22098j(j10, obj, interfaceC17502u1);
                    obj3 = obj;
                    break;
                case 50:
                    C1727r c1727r = C17380U1.f55486a;
                    C17455k2.m22098j(j10, obj, C17337J1.m21826a(C17455k2.m22092d(j10, obj), C17455k2.m22092d(j10, obj2)));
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
                    if (m21916s(i12, i10, obj2)) {
                        C17455k2.m22098j(j10, obj, C17455k2.m22092d(j10, obj2));
                        C17455k2.m22096h(i12, iArr[i10 + 2] & 1048575, obj);
                    }
                    obj3 = obj;
                    break;
                case 60:
                    m21909k(obj, i10, obj2);
                    obj3 = obj;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (m21916s(i12, i10, obj2)) {
                        C17455k2.m22098j(j10, obj, C17455k2.m22092d(j10, obj2));
                        C17455k2.m22096h(i12, iArr[i10 + 2] & 1048575, obj);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    m21909k(obj, i10, obj2);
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
    @Override // com.google.android.gms.internal.play_billing.InterfaceC17376T1
    /* JADX INFO: renamed from: c */
    public final boolean mo21901c(AbstractC17479p1 abstractC17479p1, AbstractC17479p1 abstractC17479p2) {
        boolean zM21939e;
        int i10 = 0;
        while (true) {
            int[] iArr = this.f55437a;
            if (i10 < iArr.length) {
                int iM21894A = m21894A(i10);
                int iM21893z = m21893z(iM21894A);
                if (iM21893z <= 50 || iM21893z >= 69) {
                    long j10 = iM21894A & 1048575;
                    switch (iM21893z) {
                        case 0:
                            if (m21913o(abstractC17479p1, abstractC17479p2, i10)) {
                                AbstractC17450j2 abstractC17450j2 = C17455k2.f55567c;
                                if (Double.doubleToLongBits(abstractC17450j2.mo22074a(j10, abstractC17479p1)) != Double.doubleToLongBits(abstractC17450j2.mo22074a(j10, abstractC17479p2))) {
                                }
                            }
                            break;
                        case 1:
                            if (m21913o(abstractC17479p1, abstractC17479p2, i10)) {
                                AbstractC17450j2 abstractC17450j3 = C17455k2.f55567c;
                                if (Float.floatToIntBits(abstractC17450j3.mo22075b(j10, abstractC17479p1)) != Float.floatToIntBits(abstractC17450j3.mo22075b(j10, abstractC17479p2))) {
                                }
                            }
                            break;
                        case 2:
                            if (!m21913o(abstractC17479p1, abstractC17479p2, i10) || C17455k2.m22090b(j10, abstractC17479p1) != C17455k2.m22090b(j10, abstractC17479p2)) {
                            }
                            break;
                        case 3:
                            if (!m21913o(abstractC17479p1, abstractC17479p2, i10) || C17455k2.m22090b(j10, abstractC17479p1) != C17455k2.m22090b(j10, abstractC17479p2)) {
                            }
                            break;
                        case 4:
                            if (!m21913o(abstractC17479p1, abstractC17479p2, i10) || C17455k2.m22089a(j10, abstractC17479p1) != C17455k2.m22089a(j10, abstractC17479p2)) {
                            }
                            break;
                        case 5:
                            if (!m21913o(abstractC17479p1, abstractC17479p2, i10) || C17455k2.m22090b(j10, abstractC17479p1) != C17455k2.m22090b(j10, abstractC17479p2)) {
                            }
                            break;
                        case 6:
                            if (!m21913o(abstractC17479p1, abstractC17479p2, i10) || C17455k2.m22089a(j10, abstractC17479p1) != C17455k2.m22089a(j10, abstractC17479p2)) {
                            }
                            break;
                        case 7:
                            if (m21913o(abstractC17479p1, abstractC17479p2, i10)) {
                                AbstractC17450j2 abstractC17450j4 = C17455k2.f55567c;
                                if (abstractC17450j4.mo22079f(j10, abstractC17479p1) != abstractC17450j4.mo22079f(j10, abstractC17479p2)) {
                                }
                            }
                            break;
                        case 8:
                            if (!m21913o(abstractC17479p1, abstractC17479p2, i10) || !C17380U1.m21939e(C17455k2.m22092d(j10, abstractC17479p1), C17455k2.m22092d(j10, abstractC17479p2))) {
                            }
                            break;
                        case 9:
                            if (!m21913o(abstractC17479p1, abstractC17479p2, i10) || !C17380U1.m21939e(C17455k2.m22092d(j10, abstractC17479p1), C17455k2.m22092d(j10, abstractC17479p2))) {
                            }
                            break;
                        case 10:
                            if (!m21913o(abstractC17479p1, abstractC17479p2, i10) || !C17380U1.m21939e(C17455k2.m22092d(j10, abstractC17479p1), C17455k2.m22092d(j10, abstractC17479p2))) {
                            }
                            break;
                        case 11:
                            if (!m21913o(abstractC17479p1, abstractC17479p2, i10) || C17455k2.m22089a(j10, abstractC17479p1) != C17455k2.m22089a(j10, abstractC17479p2)) {
                            }
                            break;
                        case 12:
                            if (!m21913o(abstractC17479p1, abstractC17479p2, i10) || C17455k2.m22089a(j10, abstractC17479p1) != C17455k2.m22089a(j10, abstractC17479p2)) {
                            }
                            break;
                        case 13:
                            if (!m21913o(abstractC17479p1, abstractC17479p2, i10) || C17455k2.m22089a(j10, abstractC17479p1) != C17455k2.m22089a(j10, abstractC17479p2)) {
                            }
                            break;
                        case 14:
                            if (!m21913o(abstractC17479p1, abstractC17479p2, i10) || C17455k2.m22090b(j10, abstractC17479p1) != C17455k2.m22090b(j10, abstractC17479p2)) {
                            }
                            break;
                        case 15:
                            if (!m21913o(abstractC17479p1, abstractC17479p2, i10) || C17455k2.m22089a(j10, abstractC17479p1) != C17455k2.m22089a(j10, abstractC17479p2)) {
                            }
                            break;
                        case 16:
                            if (!m21913o(abstractC17479p1, abstractC17479p2, i10) || C17455k2.m22090b(j10, abstractC17479p1) != C17455k2.m22090b(j10, abstractC17479p2)) {
                            }
                            break;
                        case 17:
                            if (!m21913o(abstractC17479p1, abstractC17479p2, i10) || !C17380U1.m21939e(C17455k2.m22092d(j10, abstractC17479p1), C17455k2.m22092d(j10, abstractC17479p2))) {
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
                            zM21939e = C17380U1.m21939e(C17455k2.m22092d(j10, abstractC17479p1), C17455k2.m22092d(j10, abstractC17479p2));
                            if (zM21939e) {
                            }
                            break;
                        case 50:
                            zM21939e = C17380U1.m21939e(C17455k2.m22092d(j10, abstractC17479p1), C17455k2.m22092d(j10, abstractC17479p2));
                            if (zM21939e) {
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
                            if (C17455k2.m22089a(j11, abstractC17479p1) == C17455k2.m22089a(j11, abstractC17479p2) && C17380U1.m21939e(C17455k2.m22092d(j10, abstractC17479p1), C17455k2.m22092d(j10, abstractC17479p2))) {
                            }
                            break;
                        default:
                            continue;
                    }
                }
                i10 += 3;
            } else {
                int i11 = this.f55445i;
                while (true) {
                    int[] iArr2 = this.f55443g;
                    if (i11 < iArr2.length) {
                        int i12 = iArr2[i11];
                        long j12 = iArr[i12 + 2] & 1048575;
                        if (C17455k2.m22089a(j12, abstractC17479p1) == C17455k2.m22089a(j12, abstractC17479p2)) {
                            if (!m21916s(0, i12, abstractC17479p1)) {
                                long jM21894A = m21894A(i12) & 1048575;
                                if (!C17380U1.m21939e(C17455k2.m22092d(jM21894A, abstractC17479p1), C17455k2.m22092d(jM21894A, abstractC17479p2))) {
                                }
                            }
                            i11++;
                        }
                    } else if (abstractC17479p1.zzc.equals(abstractC17479p2.zzc)) {
                        if (this.f55442f) {
                            return ((AbstractC17464m1) abstractC17479p1).zzb.equals(((AbstractC17464m1) abstractC17479p2).zzb);
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC17376T1
    /* JADX INFO: renamed from: d */
    public final AbstractC17479p1 mo21902d() {
        return ((AbstractC17479p1) this.f55441e).m22137o();
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC17376T1
    /* JADX INFO: renamed from: e */
    public final boolean mo21903e(Object obj) {
        int i10;
        int i11;
        int i12 = 0;
        int i13 = 0;
        int i14 = 1048575;
        while (i12 < this.f55444h) {
            int i15 = this.f55443g[i12];
            int iM21894A = this.m21894A(i15);
            int[] iArr = this.f55437a;
            int i16 = iArr[i15 + 2];
            int i17 = i16 & 1048575;
            int i18 = 1 << (i16 >>> 20);
            if (i17 != i14) {
                if (i17 != 1048575) {
                    i13 = f55436k.getInt(obj, i17);
                }
                i11 = i13;
                i10 = i17;
            } else {
                i10 = i14;
                i11 = i13;
            }
            C17357O1<T> c17357o1 = this;
            Object obj2 = obj;
            if ((268435456 & iM21894A) == 0 || c17357o1.m21915q(obj2, i15, i10, i11, i18)) {
                int iM21893z = m21893z(iM21894A);
                if (iM21893z != 9 && iM21893z != 17) {
                    if (iM21893z != 27) {
                        if (iM21893z == 60 || iM21893z == 68) {
                            if (!c17357o1.m21916s(iArr[i15], i15, obj2) || c17357o1.m21896D(i15).mo21903e(C17455k2.m22092d(iM21894A & 1048575, obj2))) {
                                i12++;
                                this = c17357o1;
                                obj = obj2;
                                i14 = i10;
                                i13 = i11;
                            }
                        } else if (iM21893z != 49) {
                            if (iM21893z != 50) {
                                continue;
                            } else {
                                C17333I1 c17333i1 = (C17333I1) C17455k2.m22092d(iM21894A & 1048575, obj2);
                                if (c17333i1.isEmpty()) {
                                    continue;
                                } else {
                                    int i19 = i15 / 3;
                                    if (((EnumC17490r2) ((C17329H1) c17357o1.f55438b[i19 + i19]).f55405a.f393c).m22151e() == EnumC17495s2.zzi) {
                                        InterfaceC17376T1 interfaceC17376T1M21921a = null;
                                        for (Object obj3 : c17333i1.values()) {
                                            if (interfaceC17376T1M21921a == null) {
                                                interfaceC17376T1M21921a = C17365Q1.f55463b.m21921a(obj3.getClass());
                                            }
                                            if (!interfaceC17376T1M21921a.mo21903e(obj3)) {
                                            }
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            }
                            i12++;
                            this = c17357o1;
                            obj = obj2;
                            i14 = i10;
                            i13 = i11;
                        }
                    }
                    List list = (List) C17455k2.m22092d(iM21894A & 1048575, obj2);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        InterfaceC17376T1 interfaceC17376T1M21896D = c17357o1.m21896D(i15);
                        for (int i20 = 0; i20 < list.size(); i20++) {
                            if (interfaceC17376T1M21896D.mo21903e(list.get(i20))) {
                            }
                        }
                    }
                    i12++;
                    this = c17357o1;
                    obj = obj2;
                    i14 = i10;
                    i13 = i11;
                } else if (!c17357o1.m21915q(obj2, i15, i10, i11, i18) || c17357o1.m21896D(i15).mo21903e(C17455k2.m22092d(iM21894A & 1048575, obj2))) {
                    i12++;
                    this = c17357o1;
                    obj = obj2;
                    i14 = i10;
                    i13 = i11;
                }
            }
            return false;
        }
        Object obj4 = obj;
        if (this.f55442f) {
            ((AbstractC17464m1) obj4).zzb.m22073e();
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.google.android.gms.internal.play_billing.InterfaceC17376T1
    /* JADX INFO: renamed from: f */
    public final void mo21904f(Object obj, C17395Y0 c17395y0) throws IOException {
        Map.Entry entry;
        int i10;
        int i11;
        int i12;
        C17357O1<T> c17357o1 = this;
        if (c17357o1.f55442f) {
            C17439h1 c17439h1 = ((AbstractC17464m1) obj).zzb;
            if (c17439h1.f55555a.isEmpty()) {
                entry = null;
            } else {
                entry = (Map.Entry) c17439h1.m22071b().next();
            }
        } else {
            entry = null;
        }
        Unsafe unsafe = f55436k;
        int i13 = 1048575;
        int i14 = 1048575;
        int i15 = 0;
        int i16 = 0;
        while (true) {
            int[] iArr = c17357o1.f55437a;
            if (i15 >= iArr.length) {
                if (entry == null) {
                    ((AbstractC17479p1) obj).zzc.m22054d(c17395y0);
                    return;
                } else {
                    throw null;
                }
            }
            int iM21894A = c17357o1.m21894A(i15);
            int iM21893z = m21893z(iM21894A);
            int i17 = iArr[i15];
            int i18 = 1;
            if (iM21893z <= 17) {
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
            long j10 = iM21894A & i13;
            C17387W0 c17387w0 = c17395y0.f55504a;
            switch (iM21893z) {
                case 0:
                    if (c17357o1.m21915q(obj, i15, i14, i16, i10)) {
                        c17387w0.m21976j(i17, Double.doubleToRawLongBits(C17455k2.f55567c.mo22074a(j10, obj)));
                    }
                    break;
                case 1:
                    if (c17357o1.m21915q(obj, i15, i14, i16, i10)) {
                        c17387w0.m21974h(i17, Float.floatToRawIntBits(C17455k2.f55567c.mo22075b(j10, obj)));
                    }
                    break;
                case 2:
                    if (c17357o1.m21915q(obj, i15, i14, i16, i10)) {
                        c17387w0.m21986t(i17, unsafe.getLong(obj, j10));
                    }
                    break;
                case 3:
                    if (c17357o1.m21915q(obj, i15, i14, i16, i10)) {
                        c17387w0.m21986t(i17, unsafe.getLong(obj, j10));
                    }
                    break;
                case 4:
                    if (c17357o1.m21915q(obj, i15, i14, i16, i10)) {
                        c17387w0.m21978l(i17, unsafe.getInt(obj, j10));
                    }
                    break;
                case 5:
                    if (c17357o1.m21915q(obj, i15, i14, i16, i10)) {
                        c17387w0.m21976j(i17, unsafe.getLong(obj, j10));
                    }
                    break;
                case 6:
                    if (c17357o1.m21915q(obj, i15, i14, i16, i10)) {
                        c17387w0.m21974h(i17, unsafe.getInt(obj, j10));
                    }
                    break;
                case 7:
                    if (c17357o1.m21915q(obj, i15, i14, i16, i10)) {
                        c17387w0.m21971e(i17, C17455k2.f55567c.mo22079f(j10, obj));
                    }
                    break;
                case 8:
                    if (c17357o1.m21915q(obj, i15, i14, i16, i10)) {
                        Object object = unsafe.getObject(obj, j10);
                        if (object instanceof String) {
                            c17387w0.m21981o(i17, (String) object);
                        } else {
                            c17387w0.m21972f(i17, (AbstractC17379U0) object);
                        }
                    }
                    break;
                case 9:
                    if (c17357o1.m21915q(obj, i15, i14, i16, i10)) {
                        c17395y0.m22009a(i17, unsafe.getObject(obj, j10), c17357o1.m21896D(i15));
                    }
                    break;
                case 10:
                    if (c17357o1.m21915q(obj, i15, i14, i16, i10)) {
                        c17387w0.m21972f(i17, (AbstractC17379U0) unsafe.getObject(obj, j10));
                    }
                    break;
                case 11:
                    if (c17357o1.m21915q(obj, i15, i14, i16, i10)) {
                        c17387w0.m21984r(i17, unsafe.getInt(obj, j10));
                    }
                    break;
                case 12:
                    if (c17357o1.m21915q(obj, i15, i14, i16, i10)) {
                        c17387w0.m21978l(i17, unsafe.getInt(obj, j10));
                    }
                    break;
                case 13:
                    if (c17357o1.m21915q(obj, i15, i14, i16, i10)) {
                        c17387w0.m21974h(i17, unsafe.getInt(obj, j10));
                    }
                    break;
                case 14:
                    if (c17357o1.m21915q(obj, i15, i14, i16, i10)) {
                        c17387w0.m21976j(i17, unsafe.getLong(obj, j10));
                    }
                    break;
                case 15:
                    if (c17357o1.m21915q(obj, i15, i14, i16, i10)) {
                        int i21 = unsafe.getInt(obj, j10);
                        c17387w0.m21984r(i17, (i21 >> 31) ^ (i21 + i21));
                    }
                    break;
                case 16:
                    if (c17357o1.m21915q(obj, i15, i14, i16, i10)) {
                        long j11 = unsafe.getLong(obj, j10);
                        c17387w0.m21986t(i17, (j11 + j11) ^ (j11 >> 63));
                    }
                    break;
                case 17:
                    if (c17357o1.m21915q(obj, i15, i14, i16, i10)) {
                        Object object2 = unsafe.getObject(obj, j10);
                        c17387w0.m21983q(i17, 3);
                        c17357o1.m21896D(i15).mo21904f((AbstractC17340K0) object2, c17395y0);
                        c17387w0.m21983q(i17, 4);
                    }
                    break;
                case 18:
                    C17380U1.m21951q(iArr[i15], (List) unsafe.getObject(obj, j10), c17395y0, false);
                    i14 = i14;
                    break;
                case 19:
                    C17380U1.m21955u(iArr[i15], (List) unsafe.getObject(obj, j10), c17395y0, false);
                    i14 = i14;
                    break;
                case 20:
                    C17380U1.m21957w(iArr[i15], (List) unsafe.getObject(obj, j10), c17395y0, false);
                    i14 = i14;
                    break;
                case 21:
                    C17380U1.m21938d(iArr[i15], (List) unsafe.getObject(obj, j10), c17395y0, false);
                    i14 = i14;
                    break;
                case 22:
                    C17380U1.m21956v(iArr[i15], (List) unsafe.getObject(obj, j10), c17395y0, false);
                    i14 = i14;
                    break;
                case 23:
                    C17380U1.m21954t(iArr[i15], (List) unsafe.getObject(obj, j10), c17395y0, false);
                    i14 = i14;
                    break;
                case 24:
                    C17380U1.m21953s(iArr[i15], (List) unsafe.getObject(obj, j10), c17395y0, false);
                    i14 = i14;
                    break;
                case 25:
                    C17380U1.m21950p(iArr[i15], (List) unsafe.getObject(obj, j10), c17395y0, false);
                    i14 = i14;
                    break;
                case 26:
                    i11 = i14;
                    int i22 = iArr[i15];
                    List list = (List) unsafe.getObject(obj, j10);
                    C1727r c1727r = C17380U1.f55486a;
                    if (list != null && !list.isEmpty()) {
                        if (list instanceof InterfaceC17313D1) {
                            InterfaceC17313D1 interfaceC17313D1 = (InterfaceC17313D1) list;
                            for (int i23 = 0; i23 < list.size(); i23++) {
                                Object objM21806a = interfaceC17313D1.m21806a();
                                if (objM21806a instanceof String) {
                                    c17387w0.m21981o(i22, (String) objM21806a);
                                } else {
                                    c17387w0.m21972f(i22, (AbstractC17379U0) objM21806a);
                                }
                            }
                        } else {
                            for (int i24 = 0; i24 < list.size(); i24++) {
                                c17387w0.m21981o(i22, (String) list.get(i24));
                            }
                        }
                    }
                    i14 = i11;
                    break;
                case 27:
                    i12 = i14;
                    int i25 = iArr[i15];
                    List list2 = (List) unsafe.getObject(obj, j10);
                    InterfaceC17376T1 interfaceC17376T1M21896D = c17357o1.m21896D(i15);
                    C1727r c1727r2 = C17380U1.f55486a;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i26 = 0; i26 < list2.size(); i26++) {
                            c17395y0.m22009a(i25, list2.get(i26), interfaceC17376T1M21896D);
                        }
                    }
                    i14 = i12;
                    break;
                case 28:
                    i12 = i14;
                    int i27 = iArr[i15];
                    List list3 = (List) unsafe.getObject(obj, j10);
                    C1727r c1727r3 = C17380U1.f55486a;
                    if (list3 != null && !list3.isEmpty()) {
                        for (int i28 = 0; i28 < list3.size(); i28++) {
                            c17387w0.m21972f(i27, (AbstractC17379U0) list3.get(i28));
                        }
                    }
                    i14 = i12;
                    break;
                case 29:
                    C17380U1.m21937c(iArr[i15], (List) unsafe.getObject(obj, j10), c17395y0, false);
                    i14 = i14;
                    break;
                case 30:
                    C17380U1.m21952r(iArr[i15], (List) unsafe.getObject(obj, j10), c17395y0, false);
                    i14 = i14;
                    break;
                case 31:
                    C17380U1.m21958x(iArr[i15], (List) unsafe.getObject(obj, j10), c17395y0, false);
                    i14 = i14;
                    break;
                case 32:
                    C17380U1.m21959y(iArr[i15], (List) unsafe.getObject(obj, j10), c17395y0, false);
                    i14 = i14;
                    break;
                case 33:
                    C17380U1.m21935a(iArr[i15], (List) unsafe.getObject(obj, j10), c17395y0, false);
                    i14 = i14;
                    break;
                case 34:
                    C17380U1.m21936b(iArr[i15], (List) unsafe.getObject(obj, j10), c17395y0, false);
                    i14 = i14;
                    break;
                case 35:
                    i11 = i14;
                    C17380U1.m21951q(iArr[i15], (List) unsafe.getObject(obj, j10), c17395y0, true);
                    i14 = i11;
                    break;
                case 36:
                    i11 = i14;
                    C17380U1.m21955u(iArr[i15], (List) unsafe.getObject(obj, j10), c17395y0, true);
                    i14 = i11;
                    break;
                case 37:
                    i11 = i14;
                    C17380U1.m21957w(iArr[i15], (List) unsafe.getObject(obj, j10), c17395y0, true);
                    i14 = i11;
                    break;
                case 38:
                    i11 = i14;
                    C17380U1.m21938d(iArr[i15], (List) unsafe.getObject(obj, j10), c17395y0, true);
                    i14 = i11;
                    break;
                case 39:
                    i11 = i14;
                    C17380U1.m21956v(iArr[i15], (List) unsafe.getObject(obj, j10), c17395y0, true);
                    i14 = i11;
                    break;
                case 40:
                    i11 = i14;
                    C17380U1.m21954t(iArr[i15], (List) unsafe.getObject(obj, j10), c17395y0, true);
                    i14 = i11;
                    break;
                case 41:
                    i11 = i14;
                    C17380U1.m21953s(iArr[i15], (List) unsafe.getObject(obj, j10), c17395y0, true);
                    i14 = i11;
                    break;
                case 42:
                    i11 = i14;
                    C17380U1.m21950p(iArr[i15], (List) unsafe.getObject(obj, j10), c17395y0, true);
                    i14 = i11;
                    break;
                case 43:
                    i11 = i14;
                    C17380U1.m21937c(iArr[i15], (List) unsafe.getObject(obj, j10), c17395y0, true);
                    i14 = i11;
                    break;
                case 44:
                    i11 = i14;
                    C17380U1.m21952r(iArr[i15], (List) unsafe.getObject(obj, j10), c17395y0, true);
                    i14 = i11;
                    break;
                case 45:
                    i11 = i14;
                    C17380U1.m21958x(iArr[i15], (List) unsafe.getObject(obj, j10), c17395y0, true);
                    i14 = i11;
                    break;
                case 46:
                    i11 = i14;
                    C17380U1.m21959y(iArr[i15], (List) unsafe.getObject(obj, j10), c17395y0, true);
                    i14 = i11;
                    break;
                case 47:
                    i11 = i14;
                    C17380U1.m21935a(iArr[i15], (List) unsafe.getObject(obj, j10), c17395y0, true);
                    i14 = i11;
                    break;
                case 48:
                    i11 = i14;
                    C17380U1.m21936b(iArr[i15], (List) unsafe.getObject(obj, j10), c17395y0, true);
                    i14 = i11;
                    break;
                case 49:
                    i12 = i14;
                    int i29 = iArr[i15];
                    List list4 = (List) unsafe.getObject(obj, j10);
                    InterfaceC17376T1 interfaceC17376T1M21896D2 = c17357o1.m21896D(i15);
                    C1727r c1727r4 = C17380U1.f55486a;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i30 = 0; i30 < list4.size(); i30++) {
                            AbstractC17340K0 abstractC17340K0 = (AbstractC17340K0) list4.get(i30);
                            c17387w0.m21983q(i29, 3);
                            interfaceC17376T1M21896D2.mo21904f(abstractC17340K0, c17395y0);
                            c17387w0.m21983q(i29, 4);
                        }
                    }
                    i14 = i12;
                    break;
                case 50:
                    Object object3 = unsafe.getObject(obj, j10);
                    if (object3 != null) {
                        int i31 = i15 / 3;
                        C0117c c0117c = ((C17329H1) c17357o1.f55438b[i31 + i31]).f55405a;
                        for (Map.Entry entry2 : ((C17333I1) object3).entrySet()) {
                            c17387w0.m21983q(i17, 2);
                            Object key = entry2.getKey();
                            Object value = entry2.getValue();
                            EnumC17490r2 enumC17490r2 = (EnumC17490r2) c0117c.f392b;
                            int i32 = i14;
                            int iM22067a = C17439h1.m22067a(enumC17490r2, i18, key);
                            EnumC17490r2 enumC17490r3 = (EnumC17490r2) c0117c.f393c;
                            c17387w0.m21985s(C17439h1.m22067a(enumC17490r3, 2, value) + iM22067a);
                            Object key2 = entry2.getKey();
                            Object value2 = entry2.getValue();
                            C17439h1.m22068d(c17387w0, enumC17490r2, 1, key2);
                            C17439h1.m22068d(c17387w0, enumC17490r3, 2, value2);
                            c0117c = c0117c;
                            i14 = i32;
                            i18 = 1;
                        }
                    }
                    break;
                case 51:
                    if (c17357o1.m21916s(i17, i15, obj)) {
                        c17387w0.m21976j(i17, Double.doubleToRawLongBits(((Double) C17455k2.m22092d(j10, obj)).doubleValue()));
                    }
                    break;
                case 52:
                    if (c17357o1.m21916s(i17, i15, obj)) {
                        c17387w0.m21974h(i17, Float.floatToRawIntBits(((Float) C17455k2.m22092d(j10, obj)).floatValue()));
                    }
                    break;
                case 53:
                    if (c17357o1.m21916s(i17, i15, obj)) {
                        c17387w0.m21986t(i17, m21886B(j10, obj));
                    }
                    break;
                case 54:
                    if (c17357o1.m21916s(i17, i15, obj)) {
                        c17387w0.m21986t(i17, m21886B(j10, obj));
                    }
                    break;
                case 55:
                    if (c17357o1.m21916s(i17, i15, obj)) {
                        c17387w0.m21978l(i17, m21892x(j10, obj));
                    }
                    break;
                case 56:
                    if (c17357o1.m21916s(i17, i15, obj)) {
                        c17387w0.m21976j(i17, m21886B(j10, obj));
                    }
                    break;
                case 57:
                    if (c17357o1.m21916s(i17, i15, obj)) {
                        c17387w0.m21974h(i17, m21892x(j10, obj));
                    }
                    break;
                case 58:
                    if (c17357o1.m21916s(i17, i15, obj)) {
                        c17387w0.m21971e(i17, ((Boolean) C17455k2.m22092d(j10, obj)).booleanValue());
                    }
                    break;
                case 59:
                    if (c17357o1.m21916s(i17, i15, obj)) {
                        Object object4 = unsafe.getObject(obj, j10);
                        if (object4 instanceof String) {
                            c17387w0.m21981o(i17, (String) object4);
                        } else {
                            c17387w0.m21972f(i17, (AbstractC17379U0) object4);
                        }
                    }
                    break;
                case 60:
                    if (c17357o1.m21916s(i17, i15, obj)) {
                        c17395y0.m22009a(i17, unsafe.getObject(obj, j10), c17357o1.m21896D(i15));
                    }
                    break;
                case 61:
                    if (c17357o1.m21916s(i17, i15, obj)) {
                        c17387w0.m21972f(i17, (AbstractC17379U0) unsafe.getObject(obj, j10));
                    }
                    break;
                case 62:
                    if (c17357o1.m21916s(i17, i15, obj)) {
                        c17387w0.m21984r(i17, m21892x(j10, obj));
                    }
                    break;
                case 63:
                    if (c17357o1.m21916s(i17, i15, obj)) {
                        c17387w0.m21978l(i17, m21892x(j10, obj));
                    }
                    break;
                case 64:
                    if (c17357o1.m21916s(i17, i15, obj)) {
                        c17387w0.m21974h(i17, m21892x(j10, obj));
                    }
                    break;
                case 65:
                    if (c17357o1.m21916s(i17, i15, obj)) {
                        c17387w0.m21976j(i17, m21886B(j10, obj));
                    }
                    break;
                case 66:
                    if (c17357o1.m21916s(i17, i15, obj)) {
                        int iM21892x = m21892x(j10, obj);
                        c17387w0.m21984r(i17, (iM21892x >> 31) ^ (iM21892x + iM21892x));
                    }
                    break;
                case 67:
                    if (c17357o1.m21916s(i17, i15, obj)) {
                        long jM21886B = m21886B(j10, obj);
                        c17387w0.m21986t(i17, (jM21886B >> 63) ^ (jM21886B + jM21886B));
                    }
                    break;
                case 68:
                    if (c17357o1.m21916s(i17, i15, obj)) {
                        Object object5 = unsafe.getObject(obj, j10);
                        c17387w0.m21983q(i17, 3);
                        c17357o1.m21896D(i15).mo21904f((AbstractC17340K0) object5, c17395y0);
                        c17387w0.m21983q(i17, 4);
                    }
                    break;
                default:
                    break;
            }
            i15 += 3;
            i13 = 1048575;
            c17357o1 = this;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:141:0x0423 A[PHI: r12 r17
      0x0423: PHI (r12v50 char) = (r12v32 char), (r12v33 char), (r12v39 char), (r12v41 char), (r12v42 char), (r12v43 char), (r12v47 char), (r12v51 char) binds: [B:206:0x05e5, B:202:0x05c6, B:174:0x051d, B:161:0x04b8, B:157:0x049b, B:153:0x047e, B:146:0x0443, B:140:0x0421] A[DONT_GENERATE, DONT_INLINE]
      0x0423: PHI (r17v21 int) = (r17v3 int), (r17v4 int), (r17v10 int), (r17v12 int), (r17v13 int), (r17v14 int), (r17v18 int), (r17v22 int) binds: [B:206:0x05e5, B:202:0x05c6, B:174:0x051d, B:161:0x04b8, B:157:0x049b, B:153:0x047e, B:146:0x0443, B:140:0x0421] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:196:0x058b A[PHI: r12 r17
      0x058b: PHI (r12v37 char) = (r12v31 char), (r12v38 char) binds: [B:210:0x0604, B:195:0x0589] A[DONT_GENERATE, DONT_INLINE]
      0x058b: PHI (r17v8 int) = (r17v2 int), (r17v9 int) binds: [B:210:0x0604, B:195:0x0589] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.gms.internal.play_billing.InterfaceC17376T1
    /* JADX INFO: renamed from: g */
    public final int mo21905g(AbstractC17479p1 abstractC17479p1) {
        int i10;
        char c10;
        int i11;
        int iM21965v;
        int iM21966w;
        int iM21965v2;
        int iM21966w2;
        int iM21942h;
        int iM21965v3;
        int size;
        int iM21948n;
        int iM21965v4;
        int iM21965v5;
        int iM21965v6;
        int iMo21834c;
        int iM21965v7;
        int iM21966w3;
        C17357O1<T> c17357o1 = this;
        AbstractC17479p1 abstractC17479p2 = abstractC17479p1;
        int i12 = 1;
        Unsafe unsafe = f55436k;
        int i13 = 1048575;
        int i14 = 1048575;
        int i15 = 0;
        int i16 = 0;
        int iM1025a = 0;
        while (true) {
            int[] iArr = c17357o1.f55437a;
            if (i15 >= iArr.length) {
                int iM22052a = abstractC17479p2.zzc.m22052a() + iM1025a;
                if (c17357o1.f55442f) {
                    C17384V1 c17384v1 = ((AbstractC17464m1) abstractC17479p2).zzb.f55555a;
                    if (c17384v1.f55511b > 0) {
                        C17388W1 c17388w1M22021d = c17384v1.m22021d(0);
                        InterfaceC17434g1 interfaceC17434g1 = c17388w1M22021d.f55497a;
                        Object obj = c17388w1M22021d.f55498b;
                        interfaceC17434g1.mo22060b();
                        throw null;
                    }
                    Iterator<T> it = c17384v1.m22019b().iterator();
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        InterfaceC17434g1 interfaceC17434g2 = (InterfaceC17434g1) entry.getKey();
                        entry.getValue();
                        interfaceC17434g2.mo22060b();
                        throw null;
                    }
                }
                return iM22052a;
            }
            int iM21894A = c17357o1.m21894A(i15);
            int iM21893z = m21893z(iM21894A);
            int i17 = iArr[i15];
            int i18 = iArr[i15 + 2];
            int i19 = i18 & i13;
            if (iM21893z <= 17) {
                if (i19 != i14) {
                    i16 = i19 == i13 ? 0 : unsafe.getInt(abstractC17479p2, i19);
                    i14 = i19;
                }
                i10 = i12 << (i18 >>> 20);
            } else {
                i10 = 0;
            }
            int i20 = iM21894A & i13;
            if (iM21893z >= EnumC17444i1.zzJ.m22081a()) {
                EnumC17444i1.zzW.getClass();
            }
            long j10 = i20;
            switch (iM21893z) {
                case 0:
                    c10 = 2;
                    i11 = 1;
                    if (c17357o1.m21915q(abstractC17479p2, i15, i14, i16, i10)) {
                        iM1025a = C0532k.m1025a(i17 << 3, 8, iM1025a);
                    }
                    break;
                case 1:
                    c10 = 2;
                    i11 = 1;
                    if (c17357o1.m21915q(abstractC17479p2, i15, i14, i16, i10)) {
                        iM1025a = C0532k.m1025a(i17 << 3, 4, iM1025a);
                    }
                    c17357o1 = this;
                    abstractC17479p2 = abstractC17479p1;
                    break;
                case 2:
                    c10 = 2;
                    i11 = 1;
                    if (c17357o1.m21915q(abstractC17479p2, i15, i14, i16, i10)) {
                        long j11 = unsafe.getLong(abstractC17479p2, j10);
                        iM21965v = C17387W0.m21965v(i17 << 3);
                        iM21966w = C17387W0.m21966w(j11);
                        iM1025a += iM21966w + iM21965v;
                    }
                    c17357o1 = this;
                    break;
                case 3:
                    c10 = 2;
                    i11 = 1;
                    if (c17357o1.m21915q(abstractC17479p2, i15, i14, i16, i10)) {
                        long j12 = unsafe.getLong(abstractC17479p2, j10);
                        iM21965v = C17387W0.m21965v(i17 << 3);
                        iM21966w = C17387W0.m21966w(j12);
                        iM1025a += iM21966w + iM21965v;
                    }
                    c17357o1 = this;
                    break;
                case 4:
                    c10 = 2;
                    i11 = 1;
                    if (c17357o1.m21915q(abstractC17479p2, i15, i14, i16, i10)) {
                        long j13 = unsafe.getInt(abstractC17479p2, j10);
                        iM21965v = C17387W0.m21965v(i17 << 3);
                        iM21966w = C17387W0.m21966w(j13);
                        iM1025a += iM21966w + iM21965v;
                    }
                    c17357o1 = this;
                    break;
                case 5:
                    c10 = 2;
                    i11 = 1;
                    if (c17357o1.m21915q(abstractC17479p2, i15, i14, i16, i10)) {
                        iM1025a = C0532k.m1025a(i17 << 3, 8, iM1025a);
                    }
                    c17357o1 = this;
                    abstractC17479p2 = abstractC17479p1;
                    break;
                case 6:
                    c10 = 2;
                    i11 = 1;
                    if (c17357o1.m21915q(abstractC17479p2, i15, i14, i16, i10)) {
                        iM1025a = C0532k.m1025a(i17 << 3, 4, iM1025a);
                    }
                    c17357o1 = this;
                    abstractC17479p2 = abstractC17479p1;
                    break;
                case 7:
                    c10 = 2;
                    if (c17357o1.m21915q(abstractC17479p2, i15, i14, i16, i10)) {
                        i11 = 1;
                        iM1025a = C0532k.m1025a(i17 << 3, 1, iM1025a);
                    } else {
                        i11 = 1;
                    }
                    c17357o1 = this;
                    abstractC17479p2 = abstractC17479p1;
                    break;
                case 8:
                    c10 = 2;
                    if (c17357o1.m21915q(abstractC17479p2, i15, i14, i16, i10)) {
                        int i21 = i17 << 3;
                        Object object = unsafe.getObject(abstractC17479p2, j10);
                        if (object instanceof AbstractC17379U0) {
                            int iM21965v8 = C17387W0.m21965v(i21);
                            int iMo21926f = ((AbstractC17379U0) object).mo21926f();
                            iM1025a = C0001b.m1a(iMo21926f, iMo21926f, iM21965v8, iM1025a);
                        } else {
                            int iM21965v9 = C17387W0.m21965v(i21);
                            int i22 = C17475o2.f55599a;
                            int iM22114a = C17460l2.m22114a((String) object);
                            iM1025a = C0001b.m1a(iM22114a, iM22114a, iM21965v9, iM1025a);
                        }
                    }
                    i11 = 1;
                    c17357o1 = this;
                    break;
                case 9:
                    c10 = 2;
                    if (c17357o1.m21915q(abstractC17479p2, i15, i14, i16, i10)) {
                        Object object2 = unsafe.getObject(abstractC17479p2, j10);
                        InterfaceC17376T1 interfaceC17376T1M21896D = c17357o1.m21896D(i15);
                        C1727r c1727r = C17380U1.f55486a;
                        int iM21965v10 = C17387W0.m21965v(i17 << 3);
                        int iMo21834c2 = ((AbstractC17340K0) object2).mo21834c(interfaceC17376T1M21896D);
                        iM1025a = C0001b.m1a(iMo21834c2, iMo21834c2, iM21965v10, iM1025a);
                    }
                    i11 = 1;
                    break;
                case 10:
                    c10 = 2;
                    if (c17357o1.m21915q(abstractC17479p2, i15, i14, i16, i10)) {
                        AbstractC17379U0 abstractC17379U0 = (AbstractC17379U0) unsafe.getObject(abstractC17479p2, j10);
                        int iM21965v11 = C17387W0.m21965v(i17 << 3);
                        int iMo21926f2 = abstractC17379U0.mo21926f();
                        iM1025a = C0001b.m1a(iMo21926f2, iMo21926f2, iM21965v11, iM1025a);
                    }
                    i11 = 1;
                    c17357o1 = this;
                    break;
                case 11:
                    c10 = 2;
                    if (c17357o1.m21915q(abstractC17479p2, i15, i14, i16, i10)) {
                        iM1025a = C0532k.m1025a(unsafe.getInt(abstractC17479p2, j10), C17387W0.m21965v(i17 << 3), iM1025a);
                    }
                    i11 = 1;
                    c17357o1 = this;
                    break;
                case 12:
                    c10 = 2;
                    if (c17357o1.m21915q(abstractC17479p2, i15, i14, i16, i10)) {
                        long j14 = unsafe.getInt(abstractC17479p2, j10);
                        iM21965v2 = C17387W0.m21965v(i17 << 3);
                        iM21966w2 = C17387W0.m21966w(j14);
                        iM1025a += iM21966w2 + iM21965v2;
                    }
                    i11 = 1;
                    c17357o1 = this;
                    break;
                case 13:
                    c10 = 2;
                    if (c17357o1.m21915q(abstractC17479p2, i15, i14, i16, i10)) {
                        iM1025a = C0532k.m1025a(i17 << 3, 4, iM1025a);
                    }
                    c17357o1 = this;
                    abstractC17479p2 = abstractC17479p1;
                    i11 = 1;
                    break;
                case 14:
                    c10 = 2;
                    if (c17357o1.m21915q(abstractC17479p2, i15, i14, i16, i10)) {
                        iM1025a = C0532k.m1025a(i17 << 3, 8, iM1025a);
                    }
                    c17357o1 = this;
                    abstractC17479p2 = abstractC17479p1;
                    i11 = 1;
                    break;
                case 15:
                    c10 = 2;
                    if (c17357o1.m21915q(abstractC17479p2, i15, i14, i16, i10)) {
                        int i23 = unsafe.getInt(abstractC17479p2, j10);
                        iM1025a = C0532k.m1025a((i23 >> 31) ^ (i23 + i23), C17387W0.m21965v(i17 << 3), iM1025a);
                    }
                    i11 = 1;
                    c17357o1 = this;
                    break;
                case 16:
                    c10 = 2;
                    if (c17357o1.m21915q(abstractC17479p2, i15, i14, i16, i10)) {
                        long j15 = unsafe.getLong(abstractC17479p2, j10);
                        iM21965v2 = C17387W0.m21965v(i17 << 3);
                        iM21966w2 = C17387W0.m21966w((j15 >> 63) ^ (j15 + j15));
                        iM1025a += iM21966w2 + iM21965v2;
                    }
                    i11 = 1;
                    c17357o1 = this;
                    break;
                case 17:
                    c10 = 2;
                    if (c17357o1.m21915q(abstractC17479p2, i15, i14, i16, i10)) {
                        InterfaceC17345L1 interfaceC17345L1 = (InterfaceC17345L1) unsafe.getObject(abstractC17479p2, j10);
                        InterfaceC17376T1 interfaceC17376T1M21896D2 = c17357o1.m21896D(i15);
                        C1727r c1727r2 = C17380U1.f55486a;
                        int iM21965v12 = C17387W0.m21965v(i17 << 3);
                        iM1025a += ((AbstractC17340K0) interfaceC17345L1).mo21834c(interfaceC17376T1M21896D2) + iM21965v12 + iM21965v12;
                    }
                    i11 = 1;
                    break;
                case 18:
                    c10 = 2;
                    iM21942h = C17380U1.m21942h(i17, (List) unsafe.getObject(abstractC17479p2, j10));
                    iM1025a += iM21942h;
                    i14 = i14;
                    i11 = 1;
                    break;
                case 19:
                    c10 = 2;
                    iM21942h = C17380U1.m21941g(i17, (List) unsafe.getObject(abstractC17479p2, j10));
                    iM1025a += iM21942h;
                    i14 = i14;
                    i11 = 1;
                    break;
                case 20:
                    i14 = i14;
                    c10 = 2;
                    List list = (List) unsafe.getObject(abstractC17479p2, j10);
                    C1727r c1727r3 = C17380U1.f55486a;
                    if (list.size() == 0) {
                        iM21965v3 = 0;
                    } else {
                        iM21965v3 = (C17387W0.m21965v(i17 << 3) * list.size()) + C17380U1.m21944j(list);
                    }
                    iM1025a += iM21965v3;
                    i14 = i14;
                    i11 = 1;
                    break;
                case 21:
                    i14 = i14;
                    c10 = 2;
                    List list2 = (List) unsafe.getObject(abstractC17479p2, j10);
                    C1727r c1727r4 = C17380U1.f55486a;
                    size = list2.size();
                    if (size == 0) {
                        iM21965v5 = 0;
                    } else {
                        iM21948n = C17380U1.m21948n(list2);
                        iM21965v4 = C17387W0.m21965v(i17 << 3);
                        iM21965v5 = (iM21965v4 * size) + iM21948n;
                    }
                    iM1025a += iM21965v5;
                    i14 = i14;
                    i11 = 1;
                    break;
                case 22:
                    i14 = i14;
                    c10 = 2;
                    List list3 = (List) unsafe.getObject(abstractC17479p2, j10);
                    C1727r c1727r5 = C17380U1.f55486a;
                    size = list3.size();
                    if (size == 0) {
                        iM21965v5 = 0;
                    } else {
                        iM21948n = C17380U1.m21943i(list3);
                        iM21965v4 = C17387W0.m21965v(i17 << 3);
                        iM21965v5 = (iM21965v4 * size) + iM21948n;
                    }
                    iM1025a += iM21965v5;
                    i14 = i14;
                    i11 = 1;
                    break;
                case 23:
                    c10 = 2;
                    iM21942h = C17380U1.m21942h(i17, (List) unsafe.getObject(abstractC17479p2, j10));
                    iM1025a += iM21942h;
                    i14 = i14;
                    i11 = 1;
                    break;
                case 24:
                    c10 = 2;
                    iM21942h = C17380U1.m21941g(i17, (List) unsafe.getObject(abstractC17479p2, j10));
                    iM1025a += iM21942h;
                    i14 = i14;
                    i11 = 1;
                    break;
                case 25:
                    i14 = i14;
                    c10 = 2;
                    List list4 = (List) unsafe.getObject(abstractC17479p2, j10);
                    C1727r c1727r6 = C17380U1.f55486a;
                    int size2 = list4.size();
                    if (size2 == 0) {
                        iM21965v3 = 0;
                    } else {
                        iM21965v3 = (C17387W0.m21965v(i17 << 3) + 1) * size2;
                    }
                    iM1025a += iM21965v3;
                    i14 = i14;
                    i11 = 1;
                    break;
                case 26:
                    i14 = i14;
                    c10 = 2;
                    List list5 = (List) unsafe.getObject(abstractC17479p2, j10);
                    C1727r c1727r7 = C17380U1.f55486a;
                    int size3 = list5.size();
                    if (size3 == 0) {
                        iM21965v5 = 0;
                    } else {
                        iM21965v5 = C17387W0.m21965v(i17 << 3) * size3;
                        if (list5 instanceof InterfaceC17313D1) {
                            InterfaceC17313D1 interfaceC17313D1 = (InterfaceC17313D1) list5;
                            for (int i24 = 0; i24 < size3; i24++) {
                                Object objM21806a = interfaceC17313D1.m21806a();
                                if (objM21806a instanceof AbstractC17379U0) {
                                    int iMo21926f3 = ((AbstractC17379U0) objM21806a).mo21926f();
                                    iM21965v5 = C0532k.m1025a(iMo21926f3, iMo21926f3, iM21965v5);
                                } else {
                                    int i25 = C17475o2.f55599a;
                                    int iM22114a2 = C17460l2.m22114a((String) objM21806a);
                                    iM21965v5 = C0532k.m1025a(iM22114a2, iM22114a2, iM21965v5);
                                }
                            }
                        } else {
                            for (int i26 = 0; i26 < size3; i26++) {
                                Object obj2 = list5.get(i26);
                                if (obj2 instanceof AbstractC17379U0) {
                                    int iMo21926f4 = ((AbstractC17379U0) obj2).mo21926f();
                                    iM21965v5 = C0532k.m1025a(iMo21926f4, iMo21926f4, iM21965v5);
                                } else {
                                    int i27 = C17475o2.f55599a;
                                    int iM22114a3 = C17460l2.m22114a((String) obj2);
                                    iM21965v5 = C0532k.m1025a(iM22114a3, iM22114a3, iM21965v5);
                                }
                            }
                        }
                    }
                    iM1025a += iM21965v5;
                    i14 = i14;
                    i11 = 1;
                    break;
                case 27:
                    i14 = i14;
                    c10 = 2;
                    List list6 = (List) unsafe.getObject(abstractC17479p2, j10);
                    InterfaceC17376T1 interfaceC17376T1M21896D3 = c17357o1.m21896D(i15);
                    C1727r c1727r8 = C17380U1.f55486a;
                    int size4 = list6.size();
                    if (size4 == 0) {
                        iM21965v6 = 0;
                    } else {
                        iM21965v6 = C17387W0.m21965v(i17 << 3) * size4;
                        for (int i28 = 0; i28 < size4; i28++) {
                            int iMo21834c3 = ((AbstractC17340K0) list6.get(i28)).mo21834c(interfaceC17376T1M21896D3);
                            iM21965v6 = C0532k.m1025a(iMo21834c3, iMo21834c3, iM21965v6);
                        }
                    }
                    iM1025a += iM21965v6;
                    i14 = i14;
                    i11 = 1;
                    break;
                case 28:
                    i14 = i14;
                    c10 = 2;
                    List list7 = (List) unsafe.getObject(abstractC17479p2, j10);
                    C1727r c1727r9 = C17380U1.f55486a;
                    int size5 = list7.size();
                    if (size5 == 0) {
                        iM21965v5 = 0;
                    } else {
                        iM21965v5 = C17387W0.m21965v(i17 << 3) * size5;
                        for (int i29 = 0; i29 < list7.size(); i29++) {
                            int iMo21926f5 = ((AbstractC17379U0) list7.get(i29)).mo21926f();
                            iM21965v5 = C0532k.m1025a(iMo21926f5, iMo21926f5, iM21965v5);
                        }
                    }
                    iM1025a += iM21965v5;
                    i14 = i14;
                    i11 = 1;
                    break;
                case 29:
                    i14 = i14;
                    c10 = 2;
                    List list8 = (List) unsafe.getObject(abstractC17479p2, j10);
                    C1727r c1727r10 = C17380U1.f55486a;
                    size = list8.size();
                    if (size == 0) {
                        iM21965v5 = 0;
                    } else {
                        iM21948n = C17380U1.m21947m(list8);
                        iM21965v4 = C17387W0.m21965v(i17 << 3);
                        iM21965v5 = (iM21965v4 * size) + iM21948n;
                    }
                    iM1025a += iM21965v5;
                    i14 = i14;
                    i11 = 1;
                    break;
                case 30:
                    i14 = i14;
                    c10 = 2;
                    List list9 = (List) unsafe.getObject(abstractC17479p2, j10);
                    C1727r c1727r11 = C17380U1.f55486a;
                    size = list9.size();
                    if (size == 0) {
                        iM21965v5 = 0;
                    } else {
                        iM21948n = C17380U1.m21940f(list9);
                        iM21965v4 = C17387W0.m21965v(i17 << 3);
                        iM21965v5 = (iM21965v4 * size) + iM21948n;
                    }
                    iM1025a += iM21965v5;
                    i14 = i14;
                    i11 = 1;
                    break;
                case 31:
                    c10 = 2;
                    iM21942h = C17380U1.m21941g(i17, (List) unsafe.getObject(abstractC17479p2, j10));
                    iM1025a += iM21942h;
                    i14 = i14;
                    i11 = 1;
                    break;
                case 32:
                    c10 = 2;
                    iM21942h = C17380U1.m21942h(i17, (List) unsafe.getObject(abstractC17479p2, j10));
                    iM1025a += iM21942h;
                    i14 = i14;
                    i11 = 1;
                    break;
                case 33:
                    i14 = i14;
                    c10 = 2;
                    List list10 = (List) unsafe.getObject(abstractC17479p2, j10);
                    C1727r c1727r12 = C17380U1.f55486a;
                    size = list10.size();
                    if (size == 0) {
                        iM21965v5 = 0;
                    } else {
                        iM21948n = C17380U1.m21945k(list10);
                        iM21965v4 = C17387W0.m21965v(i17 << 3);
                        iM21965v5 = (iM21965v4 * size) + iM21948n;
                    }
                    iM1025a += iM21965v5;
                    i14 = i14;
                    i11 = 1;
                    break;
                case 34:
                    i14 = i14;
                    c10 = 2;
                    List list11 = (List) unsafe.getObject(abstractC17479p2, j10);
                    C1727r c1727r13 = C17380U1.f55486a;
                    size = list11.size();
                    if (size == 0) {
                        iM21965v5 = 0;
                    } else {
                        iM21948n = C17380U1.m21946l(list11);
                        iM21965v4 = C17387W0.m21965v(i17 << 3);
                        iM21965v5 = (iM21965v4 * size) + iM21948n;
                    }
                    iM1025a += iM21965v5;
                    i14 = i14;
                    i11 = 1;
                    break;
                case 35:
                    i14 = i14;
                    c10 = 2;
                    List list12 = (List) unsafe.getObject(abstractC17479p2, j10);
                    C1727r c1727r14 = C17380U1.f55486a;
                    int size6 = list12.size() * 8;
                    if (size6 > 0) {
                        iM1025a = C0001b.m1a(size6, C17387W0.m21965v(i17 << 3), size6, iM1025a);
                    }
                    i14 = i14;
                    i11 = 1;
                    break;
                case 36:
                    i14 = i14;
                    c10 = 2;
                    List list13 = (List) unsafe.getObject(abstractC17479p2, j10);
                    C1727r c1727r15 = C17380U1.f55486a;
                    int size7 = list13.size() * 4;
                    if (size7 > 0) {
                        iM1025a = C0001b.m1a(size7, C17387W0.m21965v(i17 << 3), size7, iM1025a);
                    }
                    i14 = i14;
                    i11 = 1;
                    break;
                case 37:
                    i14 = i14;
                    c10 = 2;
                    int iM21944j = C17380U1.m21944j((List) unsafe.getObject(abstractC17479p2, j10));
                    if (iM21944j > 0) {
                        iM1025a = C0001b.m1a(iM21944j, C17387W0.m21965v(i17 << 3), iM21944j, iM1025a);
                    }
                    i14 = i14;
                    i11 = 1;
                    break;
                case 38:
                    i14 = i14;
                    c10 = 2;
                    int iM21948n2 = C17380U1.m21948n((List) unsafe.getObject(abstractC17479p2, j10));
                    if (iM21948n2 > 0) {
                        iM1025a = C0001b.m1a(iM21948n2, C17387W0.m21965v(i17 << 3), iM21948n2, iM1025a);
                    }
                    i14 = i14;
                    i11 = 1;
                    break;
                case 39:
                    i14 = i14;
                    c10 = 2;
                    int iM21943i = C17380U1.m21943i((List) unsafe.getObject(abstractC17479p2, j10));
                    if (iM21943i > 0) {
                        iM1025a = C0001b.m1a(iM21943i, C17387W0.m21965v(i17 << 3), iM21943i, iM1025a);
                    }
                    i14 = i14;
                    i11 = 1;
                    break;
                case 40:
                    i14 = i14;
                    c10 = 2;
                    List list14 = (List) unsafe.getObject(abstractC17479p2, j10);
                    C1727r c1727r16 = C17380U1.f55486a;
                    int size8 = list14.size() * 8;
                    if (size8 > 0) {
                        iM1025a = C0001b.m1a(size8, C17387W0.m21965v(i17 << 3), size8, iM1025a);
                    }
                    i14 = i14;
                    i11 = 1;
                    break;
                case 41:
                    i14 = i14;
                    c10 = 2;
                    List list15 = (List) unsafe.getObject(abstractC17479p2, j10);
                    C1727r c1727r17 = C17380U1.f55486a;
                    int size9 = list15.size() * 4;
                    if (size9 > 0) {
                        iM1025a = C0001b.m1a(size9, C17387W0.m21965v(i17 << 3), size9, iM1025a);
                    }
                    i14 = i14;
                    i11 = 1;
                    break;
                case 42:
                    i14 = i14;
                    c10 = 2;
                    List list16 = (List) unsafe.getObject(abstractC17479p2, j10);
                    C1727r c1727r18 = C17380U1.f55486a;
                    int size10 = list16.size();
                    if (size10 > 0) {
                        iM1025a = C0001b.m1a(size10, C17387W0.m21965v(i17 << 3), size10, iM1025a);
                    }
                    i14 = i14;
                    i11 = 1;
                    break;
                case 43:
                    i14 = i14;
                    c10 = 2;
                    int iM21947m = C17380U1.m21947m((List) unsafe.getObject(abstractC17479p2, j10));
                    if (iM21947m > 0) {
                        iM1025a = C0001b.m1a(iM21947m, C17387W0.m21965v(i17 << 3), iM21947m, iM1025a);
                    }
                    i14 = i14;
                    i11 = 1;
                    break;
                case 44:
                    i14 = i14;
                    c10 = 2;
                    int iM21940f = C17380U1.m21940f((List) unsafe.getObject(abstractC17479p2, j10));
                    if (iM21940f > 0) {
                        iM1025a = C0001b.m1a(iM21940f, C17387W0.m21965v(i17 << 3), iM21940f, iM1025a);
                    }
                    i14 = i14;
                    i11 = 1;
                    break;
                case 45:
                    i14 = i14;
                    c10 = 2;
                    List list17 = (List) unsafe.getObject(abstractC17479p2, j10);
                    C1727r c1727r19 = C17380U1.f55486a;
                    int size11 = list17.size() * 4;
                    if (size11 > 0) {
                        iM1025a = C0001b.m1a(size11, C17387W0.m21965v(i17 << 3), size11, iM1025a);
                    }
                    i14 = i14;
                    i11 = 1;
                    break;
                case 46:
                    i14 = i14;
                    c10 = 2;
                    List list18 = (List) unsafe.getObject(abstractC17479p2, j10);
                    C1727r c1727r20 = C17380U1.f55486a;
                    int size12 = list18.size() * 8;
                    if (size12 > 0) {
                        iM1025a = C0001b.m1a(size12, C17387W0.m21965v(i17 << 3), size12, iM1025a);
                    }
                    i14 = i14;
                    i11 = 1;
                    break;
                case 47:
                    i14 = i14;
                    c10 = 2;
                    int iM21945k = C17380U1.m21945k((List) unsafe.getObject(abstractC17479p2, j10));
                    if (iM21945k > 0) {
                        iM1025a = C0001b.m1a(iM21945k, C17387W0.m21965v(i17 << 3), iM21945k, iM1025a);
                    }
                    i14 = i14;
                    i11 = 1;
                    break;
                case 48:
                    i14 = i14;
                    c10 = 2;
                    int iM21946l = C17380U1.m21946l((List) unsafe.getObject(abstractC17479p2, j10));
                    if (iM21946l > 0) {
                        iM1025a = C0001b.m1a(iM21946l, C17387W0.m21965v(i17 << 3), iM21946l, iM1025a);
                    }
                    i14 = i14;
                    i11 = 1;
                    break;
                case 49:
                    i14 = i14;
                    c10 = 2;
                    List list19 = (List) unsafe.getObject(abstractC17479p2, j10);
                    InterfaceC17376T1 interfaceC17376T1M21896D4 = c17357o1.m21896D(i15);
                    C1727r c1727r21 = C17380U1.f55486a;
                    int size13 = list19.size();
                    if (size13 == 0) {
                        iMo21834c = 0;
                    } else {
                        iMo21834c = 0;
                        for (int i30 = 0; i30 < size13; i30++) {
                            InterfaceC17345L1 interfaceC17345L2 = (InterfaceC17345L1) list19.get(i30);
                            int iM21965v13 = C17387W0.m21965v(i17 << 3);
                            iMo21834c += ((AbstractC17340K0) interfaceC17345L2).mo21834c(interfaceC17376T1M21896D4) + iM21965v13 + iM21965v13;
                        }
                    }
                    iM1025a += iMo21834c;
                    i14 = i14;
                    i11 = 1;
                    break;
                case 50:
                    Object object3 = unsafe.getObject(abstractC17479p2, j10);
                    int i31 = i15 / 3;
                    C17333I1 c17333i1 = (C17333I1) object3;
                    C17329H1 c17329h1 = (C17329H1) c17357o1.f55438b[i31 + i31];
                    if (c17333i1.isEmpty()) {
                        iM21965v6 = 0;
                    } else {
                        iM21965v6 = 0;
                        for (Map.Entry entry2 : c17333i1.entrySet()) {
                            Object key = entry2.getKey();
                            Object value = entry2.getValue();
                            c17329h1.getClass();
                            int iM21965v14 = C17387W0.m21965v(i17 << 3);
                            C0117c c0117c = c17329h1.f55405a;
                            int i32 = i14;
                            int iM22067a = C17439h1.m22067a((EnumC17490r2) c0117c.f393c, 2, value) + C17439h1.m22067a((EnumC17490r2) c0117c.f392b, 1, key);
                            iM21965v6 = C0001b.m1a(iM22067a, iM22067a, iM21965v14, iM21965v6);
                            i14 = i32;
                        }
                    }
                    i14 = i14;
                    c10 = 2;
                    iM1025a += iM21965v6;
                    i14 = i14;
                    i11 = 1;
                    break;
                case 51:
                    if (c17357o1.m21916s(i17, i15, abstractC17479p2)) {
                        iM1025a = C0532k.m1025a(i17 << 3, 8, iM1025a);
                    }
                    c10 = 2;
                    i11 = 1;
                    break;
                case 52:
                    if (c17357o1.m21916s(i17, i15, abstractC17479p2)) {
                        iM1025a = C0532k.m1025a(i17 << 3, 4, iM1025a);
                    }
                    c10 = 2;
                    i11 = 1;
                    break;
                case 53:
                    if (c17357o1.m21916s(i17, i15, abstractC17479p2)) {
                        long jM21886B = m21886B(j10, abstractC17479p2);
                        iM21965v7 = C17387W0.m21965v(i17 << 3);
                        iM21966w3 = C17387W0.m21966w(jM21886B);
                        iM1025a += iM21966w3 + iM21965v7;
                    }
                    c10 = 2;
                    i11 = 1;
                    break;
                case 54:
                    if (c17357o1.m21916s(i17, i15, abstractC17479p2)) {
                        long jM21886B2 = m21886B(j10, abstractC17479p2);
                        iM21965v7 = C17387W0.m21965v(i17 << 3);
                        iM21966w3 = C17387W0.m21966w(jM21886B2);
                        iM1025a += iM21966w3 + iM21965v7;
                    }
                    c10 = 2;
                    i11 = 1;
                    break;
                case 55:
                    if (c17357o1.m21916s(i17, i15, abstractC17479p2)) {
                        long jM21892x = m21892x(j10, abstractC17479p2);
                        iM21965v7 = C17387W0.m21965v(i17 << 3);
                        iM21966w3 = C17387W0.m21966w(jM21892x);
                        iM1025a += iM21966w3 + iM21965v7;
                    }
                    c10 = 2;
                    i11 = 1;
                    break;
                case 56:
                    if (c17357o1.m21916s(i17, i15, abstractC17479p2)) {
                        iM1025a = C0532k.m1025a(i17 << 3, 8, iM1025a);
                    }
                    c10 = 2;
                    i11 = 1;
                    break;
                case 57:
                    if (c17357o1.m21916s(i17, i15, abstractC17479p2)) {
                        iM1025a = C0532k.m1025a(i17 << 3, 4, iM1025a);
                    }
                    c10 = 2;
                    i11 = 1;
                    break;
                case 58:
                    if (c17357o1.m21916s(i17, i15, abstractC17479p2)) {
                        iM1025a = C0532k.m1025a(i17 << 3, 1, iM1025a);
                    }
                    c10 = 2;
                    i11 = 1;
                    break;
                case 59:
                    if (c17357o1.m21916s(i17, i15, abstractC17479p2)) {
                        int i33 = i17 << 3;
                        Object object4 = unsafe.getObject(abstractC17479p2, j10);
                        if (object4 instanceof AbstractC17379U0) {
                            int iM21965v15 = C17387W0.m21965v(i33);
                            int iMo21926f6 = ((AbstractC17379U0) object4).mo21926f();
                            iM1025a = C0001b.m1a(iMo21926f6, iMo21926f6, iM21965v15, iM1025a);
                        } else {
                            int iM21965v16 = C17387W0.m21965v(i33);
                            int i34 = C17475o2.f55599a;
                            int iM22114a4 = C17460l2.m22114a((String) object4);
                            iM1025a = C0001b.m1a(iM22114a4, iM22114a4, iM21965v16, iM1025a);
                        }
                    }
                    c10 = 2;
                    i11 = 1;
                    break;
                case 60:
                    if (c17357o1.m21916s(i17, i15, abstractC17479p2)) {
                        Object object5 = unsafe.getObject(abstractC17479p2, j10);
                        InterfaceC17376T1 interfaceC17376T1M21896D5 = c17357o1.m21896D(i15);
                        C1727r c1727r22 = C17380U1.f55486a;
                        int iM21965v17 = C17387W0.m21965v(i17 << 3);
                        int iMo21834c4 = ((AbstractC17340K0) object5).mo21834c(interfaceC17376T1M21896D5);
                        iM1025a = C0001b.m1a(iMo21834c4, iMo21834c4, iM21965v17, iM1025a);
                    }
                    c10 = 2;
                    i11 = 1;
                    break;
                case 61:
                    if (c17357o1.m21916s(i17, i15, abstractC17479p2)) {
                        AbstractC17379U0 abstractC17379U1 = (AbstractC17379U0) unsafe.getObject(abstractC17479p2, j10);
                        int iM21965v18 = C17387W0.m21965v(i17 << 3);
                        int iMo21926f7 = abstractC17379U1.mo21926f();
                        iM1025a = C0001b.m1a(iMo21926f7, iMo21926f7, iM21965v18, iM1025a);
                    }
                    c10 = 2;
                    i11 = 1;
                    break;
                case 62:
                    if (c17357o1.m21916s(i17, i15, abstractC17479p2)) {
                        iM1025a = C0532k.m1025a(m21892x(j10, abstractC17479p2), C17387W0.m21965v(i17 << 3), iM1025a);
                    }
                    c10 = 2;
                    i11 = 1;
                    break;
                case 63:
                    if (c17357o1.m21916s(i17, i15, abstractC17479p2)) {
                        long jM21892x2 = m21892x(j10, abstractC17479p2);
                        iM21965v7 = C17387W0.m21965v(i17 << 3);
                        iM21966w3 = C17387W0.m21966w(jM21892x2);
                        iM1025a += iM21966w3 + iM21965v7;
                    }
                    c10 = 2;
                    i11 = 1;
                    break;
                case 64:
                    if (c17357o1.m21916s(i17, i15, abstractC17479p2)) {
                        iM1025a = C0532k.m1025a(i17 << 3, 4, iM1025a);
                    }
                    c10 = 2;
                    i11 = 1;
                    break;
                case 65:
                    if (c17357o1.m21916s(i17, i15, abstractC17479p2)) {
                        iM1025a = C0532k.m1025a(i17 << 3, 8, iM1025a);
                    }
                    c10 = 2;
                    i11 = 1;
                    break;
                case 66:
                    if (c17357o1.m21916s(i17, i15, abstractC17479p2)) {
                        int iM21892x = m21892x(j10, abstractC17479p2);
                        iM1025a = C0532k.m1025a((iM21892x >> 31) ^ (iM21892x + iM21892x), C17387W0.m21965v(i17 << 3), iM1025a);
                    }
                    c10 = 2;
                    i11 = 1;
                    break;
                case 67:
                    if (c17357o1.m21916s(i17, i15, abstractC17479p2)) {
                        long jM21886B3 = m21886B(j10, abstractC17479p2);
                        iM21965v7 = C17387W0.m21965v(i17 << 3);
                        iM21966w3 = C17387W0.m21966w((jM21886B3 >> 63) ^ (jM21886B3 + jM21886B3));
                        iM1025a += iM21966w3 + iM21965v7;
                    }
                    c10 = 2;
                    i11 = 1;
                    break;
                case 68:
                    if (c17357o1.m21916s(i17, i15, abstractC17479p2)) {
                        InterfaceC17345L1 interfaceC17345L3 = (InterfaceC17345L1) unsafe.getObject(abstractC17479p2, j10);
                        InterfaceC17376T1 interfaceC17376T1M21896D6 = c17357o1.m21896D(i15);
                        C1727r c1727r23 = C17380U1.f55486a;
                        int iM21965v19 = C17387W0.m21965v(i17 << 3);
                        iM1025a += ((AbstractC17340K0) interfaceC17345L3).mo21834c(interfaceC17376T1M21896D6) + iM21965v19 + iM21965v19;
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

    @Override // com.google.android.gms.internal.play_billing.InterfaceC17376T1
    /* JADX INFO: renamed from: h */
    public final int mo21906h(AbstractC17479p1 abstractC17479p1) {
        int i10;
        long jDoubleToLongBits;
        int i11;
        int iFloatToIntBits;
        int i12;
        int iHashCode = 0;
        for (int i13 = 0; i13 < this.f55437a.length; i13 += 3) {
            int iM21894A = m21894A(i13);
            int iM21893z = m21893z(iM21894A);
            if (iM21893z <= 50 || iM21893z >= 69) {
                long j10 = iM21894A & 1048575;
                int iHashCode2 = 37;
                switch (iM21893z) {
                    case 0:
                        i10 = iHashCode * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(C17455k2.f55567c.mo22074a(j10, abstractC17479p1));
                        byte[] bArr = C17506v1.f55619a;
                        iHashCode = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                        break;
                    case 1:
                        i11 = iHashCode * 53;
                        iFloatToIntBits = Float.floatToIntBits(C17455k2.f55567c.mo22075b(j10, abstractC17479p1));
                        iHashCode = i11 + iFloatToIntBits;
                        break;
                    case 2:
                        i10 = iHashCode * 53;
                        jDoubleToLongBits = C17455k2.m22090b(j10, abstractC17479p1);
                        byte[] bArr2 = C17506v1.f55619a;
                        iHashCode = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                        break;
                    case 3:
                        i10 = iHashCode * 53;
                        jDoubleToLongBits = C17455k2.m22090b(j10, abstractC17479p1);
                        byte[] bArr3 = C17506v1.f55619a;
                        iHashCode = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                        break;
                    case 4:
                        i11 = iHashCode * 53;
                        iFloatToIntBits = C17455k2.m22089a(j10, abstractC17479p1);
                        iHashCode = i11 + iFloatToIntBits;
                        break;
                    case 5:
                        i10 = iHashCode * 53;
                        jDoubleToLongBits = C17455k2.m22090b(j10, abstractC17479p1);
                        byte[] bArr4 = C17506v1.f55619a;
                        iHashCode = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                        break;
                    case 6:
                        i11 = iHashCode * 53;
                        iFloatToIntBits = C17455k2.m22089a(j10, abstractC17479p1);
                        iHashCode = i11 + iFloatToIntBits;
                        break;
                    case 7:
                        i11 = iHashCode * 53;
                        boolean zMo22079f = C17455k2.f55567c.mo22079f(j10, abstractC17479p1);
                        byte[] bArr5 = C17506v1.f55619a;
                        iFloatToIntBits = zMo22079f ? 1231 : 1237;
                        iHashCode = i11 + iFloatToIntBits;
                        break;
                    case 8:
                        i11 = iHashCode * 53;
                        iFloatToIntBits = ((String) C17455k2.m22092d(j10, abstractC17479p1)).hashCode();
                        iHashCode = i11 + iFloatToIntBits;
                        break;
                    case 9:
                        i12 = iHashCode * 53;
                        Object objM22092d = C17455k2.m22092d(j10, abstractC17479p1);
                        if (objM22092d != null) {
                            iHashCode2 = objM22092d.hashCode();
                        }
                        iHashCode = i12 + iHashCode2;
                        break;
                    case 10:
                        i11 = iHashCode * 53;
                        iFloatToIntBits = C17455k2.m22092d(j10, abstractC17479p1).hashCode();
                        iHashCode = i11 + iFloatToIntBits;
                        break;
                    case 11:
                        i11 = iHashCode * 53;
                        iFloatToIntBits = C17455k2.m22089a(j10, abstractC17479p1);
                        iHashCode = i11 + iFloatToIntBits;
                        break;
                    case 12:
                        i11 = iHashCode * 53;
                        iFloatToIntBits = C17455k2.m22089a(j10, abstractC17479p1);
                        iHashCode = i11 + iFloatToIntBits;
                        break;
                    case 13:
                        i11 = iHashCode * 53;
                        iFloatToIntBits = C17455k2.m22089a(j10, abstractC17479p1);
                        iHashCode = i11 + iFloatToIntBits;
                        break;
                    case 14:
                        i10 = iHashCode * 53;
                        jDoubleToLongBits = C17455k2.m22090b(j10, abstractC17479p1);
                        byte[] bArr6 = C17506v1.f55619a;
                        iHashCode = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                        break;
                    case 15:
                        i11 = iHashCode * 53;
                        iFloatToIntBits = C17455k2.m22089a(j10, abstractC17479p1);
                        iHashCode = i11 + iFloatToIntBits;
                        break;
                    case 16:
                        i10 = iHashCode * 53;
                        jDoubleToLongBits = C17455k2.m22090b(j10, abstractC17479p1);
                        byte[] bArr7 = C17506v1.f55619a;
                        iHashCode = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                        break;
                    case 17:
                        i12 = iHashCode * 53;
                        Object objM22092d2 = C17455k2.m22092d(j10, abstractC17479p1);
                        if (objM22092d2 != null) {
                            iHashCode2 = objM22092d2.hashCode();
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
                        iFloatToIntBits = C17455k2.m22092d(j10, abstractC17479p1).hashCode();
                        iHashCode = i11 + iFloatToIntBits;
                        break;
                    case 50:
                        i11 = iHashCode * 53;
                        iFloatToIntBits = C17455k2.m22092d(j10, abstractC17479p1).hashCode();
                        iHashCode = i11 + iFloatToIntBits;
                        break;
                }
            }
        }
        int i14 = this.f55445i;
        while (true) {
            int[] iArr = this.f55443g;
            if (i14 >= iArr.length) {
                int iHashCode3 = abstractC17479p1.zzc.hashCode() + (iHashCode * 53);
                if (this.f55442f) {
                    return ((AbstractC17464m1) abstractC17479p1).zzb.f55555a.hashCode() + (iHashCode3 * 53);
                }
                return iHashCode3;
            }
            int i15 = iArr[i14];
            if (!m21916s(0, i15, abstractC17479p1)) {
                iHashCode = C17455k2.m22092d(m21894A(i15) & 1048575, abstractC17479p1).hashCode() + (iHashCode * 53);
            }
            i14++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC17376T1
    /* JADX INFO: renamed from: i */
    public final void mo21907i(Object obj, byte[] bArr, int i10, int i11, C17352N0 c17352n0) throws IOException {
        m21917u(obj, bArr, i10, i11, 0, c17352n0);
    }

    /* JADX INFO: renamed from: j */
    public final void m21908j(Object obj, int i10, Object obj2) {
        if (m21914p(i10, obj2)) {
            int iM21894A = m21894A(i10) & 1048575;
            Unsafe unsafe = f55436k;
            long j10 = iM21894A;
            Object object = unsafe.getObject(obj2, j10);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f55437a[i10] + " is present but null: " + obj2.toString());
            }
            InterfaceC17376T1 interfaceC17376T1M21896D = m21896D(i10);
            if (!m21914p(i10, obj)) {
                if (m21888r(object)) {
                    AbstractC17479p1 abstractC17479p1Mo21902d = interfaceC17376T1M21896D.mo21902d();
                    interfaceC17376T1M21896D.mo21900b(abstractC17479p1Mo21902d, object);
                    unsafe.putObject(obj, j10, abstractC17479p1Mo21902d);
                } else {
                    unsafe.putObject(obj, j10, object);
                }
                m21910l(i10, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j10);
            if (!m21888r(object2)) {
                AbstractC17479p1 abstractC17479p1Mo21902d2 = interfaceC17376T1M21896D.mo21902d();
                interfaceC17376T1M21896D.mo21900b(abstractC17479p1Mo21902d2, object2);
                unsafe.putObject(obj, j10, abstractC17479p1Mo21902d2);
                object2 = abstractC17479p1Mo21902d2;
            }
            interfaceC17376T1M21896D.mo21900b(object2, object);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m21909k(Object obj, int i10, Object obj2) {
        int[] iArr = this.f55437a;
        int i11 = iArr[i10];
        if (m21916s(i11, i10, obj2)) {
            int iM21894A = m21894A(i10) & 1048575;
            Unsafe unsafe = f55436k;
            long j10 = iM21894A;
            Object object = unsafe.getObject(obj2, j10);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i10] + " is present but null: " + obj2.toString());
            }
            InterfaceC17376T1 interfaceC17376T1M21896D = m21896D(i10);
            if (!m21916s(i11, i10, obj)) {
                if (m21888r(object)) {
                    AbstractC17479p1 abstractC17479p1Mo21902d = interfaceC17376T1M21896D.mo21902d();
                    interfaceC17376T1M21896D.mo21900b(abstractC17479p1Mo21902d, object);
                    unsafe.putObject(obj, j10, abstractC17479p1Mo21902d);
                } else {
                    unsafe.putObject(obj, j10, object);
                }
                C17455k2.m22096h(i11, iArr[i10 + 2] & 1048575, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j10);
            if (!m21888r(object2)) {
                AbstractC17479p1 abstractC17479p1Mo21902d2 = interfaceC17376T1M21896D.mo21902d();
                interfaceC17376T1M21896D.mo21900b(abstractC17479p1Mo21902d2, object2);
                unsafe.putObject(obj, j10, abstractC17479p1Mo21902d2);
                object2 = abstractC17479p1Mo21902d2;
            }
            interfaceC17376T1M21896D.mo21900b(object2, object);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m21910l(int i10, Object obj) {
        int i11 = this.f55437a[i10 + 2];
        long j10 = 1048575 & i11;
        if (j10 == 1048575) {
            return;
        }
        C17455k2.m22096h((1 << (i11 >>> 20)) | C17455k2.m22089a(j10, obj), j10, obj);
    }

    /* JADX INFO: renamed from: m */
    public final void m21911m(Object obj, int i10, Object obj2) {
        f55436k.putObject(obj, m21894A(i10) & 1048575, obj2);
        m21910l(i10, obj);
    }

    /* JADX INFO: renamed from: n */
    public final void m21912n(int i10, int i11, Object obj, Object obj2) {
        f55436k.putObject(obj, m21894A(i11) & 1048575, obj2);
        C17455k2.m22096h(i10, this.f55437a[i11 + 2] & 1048575, obj);
    }

    /* JADX INFO: renamed from: o */
    public final boolean m21913o(AbstractC17479p1 abstractC17479p1, AbstractC17479p1 abstractC17479p2, int i10) {
        return m21914p(i10, abstractC17479p1) == m21914p(i10, abstractC17479p2);
    }

    /* JADX INFO: renamed from: p */
    public final boolean m21914p(int i10, Object obj) {
        int i11 = this.f55437a[i10 + 2];
        long j10 = i11 & 1048575;
        if (j10 == 1048575) {
            int iM21894A = m21894A(i10);
            long j11 = iM21894A & 1048575;
            switch (m21893z(iM21894A)) {
                case 0:
                    if (Double.doubleToRawLongBits(C17455k2.f55567c.mo22074a(j11, obj)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(C17455k2.f55567c.mo22075b(j11, obj)) == 0) {
                        return false;
                    }
                    break;
                case 2:
                    if (C17455k2.m22090b(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (C17455k2.m22090b(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (C17455k2.m22089a(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (C17455k2.m22090b(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 6:
                    if (C17455k2.m22089a(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 7:
                    return C17455k2.f55567c.mo22079f(j11, obj);
                case 8:
                    Object objM22092d = C17455k2.m22092d(j11, obj);
                    if (objM22092d instanceof String) {
                        if (((String) objM22092d).isEmpty()) {
                            return false;
                        }
                    } else {
                        if (!(objM22092d instanceof AbstractC17379U0)) {
                            throw new IllegalArgumentException();
                        }
                        if (AbstractC17379U0.f55484b.equals(objM22092d)) {
                            return false;
                        }
                    }
                case 9:
                    if (C17455k2.m22092d(j11, obj) == null) {
                        return false;
                    }
                    break;
                case 10:
                    if (AbstractC17379U0.f55484b.equals(C17455k2.m22092d(j11, obj))) {
                        return false;
                    }
                    break;
                case 11:
                    if (C17455k2.m22089a(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (C17455k2.m22089a(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (C17455k2.m22089a(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (C17455k2.m22090b(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (C17455k2.m22089a(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (C17455k2.m22090b(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (C17455k2.m22092d(j11, obj) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i11 >>> 20)) & C17455k2.m22089a(j10, obj)) == 0) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m21915q(Object obj, int i10, int i11, int i12, int i13) {
        if (i11 == 1048575) {
            return m21914p(i10, obj);
        }
        return (i12 & i13) != 0;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m21916s(int i10, int i11, Object obj) {
        return C17455k2.m22089a((long) (this.f55437a[i11 + 2] & 1048575), obj) == i10;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 47721. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: u */
    public final int m21917u(java.lang.Object r38, byte[] r39, int r40, int r41, int r42, com.google.android.gms.internal.play_billing.C17352N0 r43) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 4772
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.C17357O1.m21917u(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.play_billing.N0):int");
    }

    /* JADX INFO: renamed from: y */
    public final int m21918y(int i10, int i11) {
        int[] iArr = this.f55437a;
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
