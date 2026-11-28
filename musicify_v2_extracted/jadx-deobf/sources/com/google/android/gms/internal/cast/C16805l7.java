package com.google.android.gms.internal.cast;

import com.google.android.exoplayer2.C16311C;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000A.C0002c;
import p134G4.C1505A;
import p195J3.C2446B;
import p195J3.C2525t;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.l7 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16805l7<T> implements InterfaceC16859r7<T> {

    /* JADX INFO: renamed from: i */
    public static final int[] f54629i = new int[0];

    /* JADX INFO: renamed from: j */
    public static final Unsafe f54630j = C16770i.m20563k();

    /* JADX INFO: renamed from: a */
    public final int[] f54631a;

    /* JADX INFO: renamed from: b */
    public final Object[] f54632b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC16778i7 f54633c;

    /* JADX INFO: renamed from: d */
    public final boolean f54634d;

    /* JADX INFO: renamed from: e */
    public final int[] f54635e;

    /* JADX INFO: renamed from: f */
    public final int f54636f;

    /* JADX INFO: renamed from: g */
    public final C16501B1 f54637g;

    /* JADX INFO: renamed from: h */
    public final C16929z6 f54638h;

    public C16805l7(int[] iArr, Object[] objArr, InterfaceC16778i7 interfaceC16778i7, int[] iArr2, int i10, C16501B1 c16501b1, C16929z6 c16929z6) {
        this.f54631a = iArr;
        this.f54632b = objArr;
        boolean z10 = false;
        if (c16929z6 != null && (interfaceC16778i7 instanceof AbstractC16562I6)) {
            z10 = true;
        }
        this.f54634d = z10;
        this.f54635e = iArr2;
        this.f54636f = i10;
        this.f54637g = c16501b1;
        this.f54638h = c16929z6;
        this.f54633c = interfaceC16778i7;
    }

    /* JADX WARN: Code duplicated, block: B:124:0x023b  */
    /* JADX WARN: Code duplicated, block: B:125:0x023e  */
    /* JADX WARN: Code duplicated, block: B:128:0x0255  */
    /* JADX WARN: Code duplicated, block: B:129:0x0258  */
    /* JADX WARN: Code duplicated, block: B:169:0x0325  */
    /* JADX WARN: Code duplicated, block: B:183:0x0375  */
    /* JADX WARN: Code duplicated, block: B:186:0x0382  */
    /* JADX INFO: renamed from: l */
    public static C16805l7 m20597l(InterfaceC16760g7 interfaceC16760g7, C16501B1 c16501b1, C16929z6 c16929z6) {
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
        Field fieldM20598m;
        int i28;
        char cCharAt7;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        Object obj;
        Field fieldM20598m2;
        int i34;
        Object obj2;
        Field fieldM20598m3;
        int i35;
        char cCharAt8;
        int i36;
        char cCharAt9;
        int i37;
        char cCharAt10;
        int i38;
        char cCharAt11;
        if (!(interfaceC16760g7 instanceof C16850q7)) {
            throw null;
        }
        C16850q7 c16850q7 = (C16850q7) interfaceC16760g7;
        String str = c16850q7.f54694b;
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
            iArr = f54629i;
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
        Unsafe unsafe = f54630j;
        Class<?> cls = c16850q7.f54693a.getClass();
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
            int i79 = iCharAt9 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            Object[] objArr3 = c16850q7.f54695c;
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
                    } else if (c16850q7.mo20493c() == 1 || i79 != 0) {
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
                        fieldM20598m2 = (Field) obj;
                    } else {
                        fieldM20598m2 = m20598m(cls, (String) obj);
                        objArr3[i33] = fieldM20598m2;
                    }
                    int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldM20598m2);
                    i34 = i33 + 1;
                    obj2 = objArr3[i34];
                    if (obj2 instanceof Field) {
                        fieldM20598m3 = (Field) obj2;
                    } else {
                        fieldM20598m3 = m20598m(cls, (String) obj2);
                        objArr3[i34] = fieldM20598m3;
                    }
                    str = str;
                    iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldM20598m3);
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
                    fieldM20598m2 = (Field) obj;
                } else {
                    fieldM20598m2 = m20598m(cls, (String) obj);
                    objArr3[i33] = fieldM20598m2;
                }
                int iObjectFieldOffset5 = (int) unsafe.objectFieldOffset(fieldM20598m2);
                i34 = i33 + 1;
                obj2 = objArr3[i34];
                if (obj2 instanceof Field) {
                    fieldM20598m3 = (Field) obj2;
                } else {
                    fieldM20598m3 = m20598m(cls, (String) obj2);
                    objArr3[i34] = fieldM20598m3;
                }
                str = str;
                iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldM20598m3);
                i27 = i89;
                i25 = i84;
                iObjectFieldOffset = iObjectFieldOffset5;
                iCharAt8 = iCharAt8;
                i26 = 0;
            } else {
                objArr = objArr2;
                int i90 = i11 + 1;
                Field fieldM20598m4 = m20598m(cls, (String) objArr3[i11]);
                if (i77 == 9 || i77 == 17) {
                    int i91 = i68 / 3;
                    objArr[i91 + i91 + 1] = fieldM20598m4.getType();
                } else {
                    if (i77 != 27) {
                        if (i77 == 49) {
                            i11 += 2;
                            i29 = 1;
                        } else if (i77 == 12 || i77 == 30 || i77 == 44) {
                            iCharAt8 = iCharAt8;
                            if (c16850q7.mo20493c() == 1 || i79 != 0) {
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
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM20598m4);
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
                                fieldM20598m = (Field) obj3;
                            } else {
                                fieldM20598m = m20598m(cls, (String) obj3);
                                objArr3[i98] = fieldM20598m;
                            }
                            i26 = iCharAt11 % 32;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM20598m);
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
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM20598m4);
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
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM20598m4);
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
        return new C16805l7(iArr2, objArr2, c16850q7.f54693a, iArr, i13, c16501b1, c16929z6);
    }

    /* JADX INFO: renamed from: m */
    public static Field m20598m(Class cls, String str) {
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
            StringBuilder sb2 = new StringBuilder(C0002c.m9c(11, str) + name.length() + 29 + String.valueOf(string).length());
            C1505A.m2596c(sb2, "Field ", str, " for ", name);
            throw new RuntimeException(C2446B.m3847a(sb2, " not found. Known fields are ", string), e10);
        }
    }

    /* JADX INFO: renamed from: r */
    public static int m20599r(int i10) {
        return (i10 >>> 20) & 255;
    }

    /* JADX INFO: renamed from: s */
    public static boolean m20600s(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC16578K6) {
            return ((AbstractC16578K6) obj).m20423m();
        }
        return true;
    }

    /* JADX INFO: renamed from: t */
    public static int m20601t(long j10, Object obj) {
        return ((Integer) C16770i.m20561i(j10, obj)).intValue();
    }

    /* JADX INFO: renamed from: u */
    public static long m20602u(long j10, Object obj) {
        return ((Long) C16770i.m20561i(j10, obj)).longValue();
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC16859r7
    /* JADX INFO: renamed from: a */
    public final AbstractC16578K6 mo20603a() {
        return (AbstractC16578K6) ((AbstractC16578K6) this.f54633c).mo20368l(4, null);
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC16859r7
    /* JADX INFO: renamed from: b */
    public final boolean mo20604b(AbstractC16578K6 abstractC16578K6, AbstractC16578K6 abstractC16578K7) {
        boolean zM20660a;
        int i10 = 0;
        while (true) {
            int[] iArr = this.f54631a;
            if (i10 < iArr.length) {
                int iM20617q = m20617q(i10);
                long j10 = iM20617q & 1048575;
                switch (m20599r(iM20617q)) {
                    case 0:
                        if (m20618v(abstractC16578K6, abstractC16578K7, i10)) {
                            AbstractC16761h abstractC16761h = C16770i.f54591c;
                            if (Double.doubleToLongBits(abstractC16761h.mo20528f(j10, abstractC16578K6)) == Double.doubleToLongBits(abstractC16761h.mo20528f(j10, abstractC16578K7))) {
                                continue;
                                i10 += 3;
                            }
                        }
                        break;
                    case 1:
                        if (m20618v(abstractC16578K6, abstractC16578K7, i10)) {
                            AbstractC16761h abstractC16761h2 = C16770i.f54591c;
                            if (Float.floatToIntBits(abstractC16761h2.mo20526d(j10, abstractC16578K6)) == Float.floatToIntBits(abstractC16761h2.mo20526d(j10, abstractC16578K7))) {
                                continue;
                                i10 += 3;
                            }
                        }
                        break;
                    case 2:
                        if (m20618v(abstractC16578K6, abstractC16578K7, i10) && C16770i.m20559g(j10, abstractC16578K6) == C16770i.m20559g(j10, abstractC16578K7)) {
                            continue;
                            i10 += 3;
                        }
                        break;
                    case 3:
                        if (m20618v(abstractC16578K6, abstractC16578K7, i10) && C16770i.m20559g(j10, abstractC16578K6) == C16770i.m20559g(j10, abstractC16578K7)) {
                            continue;
                            i10 += 3;
                        }
                        break;
                    case 4:
                        if (m20618v(abstractC16578K6, abstractC16578K7, i10) && C16770i.m20557e(j10, abstractC16578K6) == C16770i.m20557e(j10, abstractC16578K7)) {
                            continue;
                            i10 += 3;
                        }
                        break;
                    case 5:
                        if (m20618v(abstractC16578K6, abstractC16578K7, i10) && C16770i.m20559g(j10, abstractC16578K6) == C16770i.m20559g(j10, abstractC16578K7)) {
                            continue;
                            i10 += 3;
                        }
                        break;
                    case 6:
                        if (m20618v(abstractC16578K6, abstractC16578K7, i10) && C16770i.m20557e(j10, abstractC16578K6) == C16770i.m20557e(j10, abstractC16578K7)) {
                            continue;
                            i10 += 3;
                        }
                        break;
                    case 7:
                        if (m20618v(abstractC16578K6, abstractC16578K7, i10)) {
                            AbstractC16761h abstractC16761h3 = C16770i.f54591c;
                            if (abstractC16761h3.mo20524b(j10, abstractC16578K6) == abstractC16761h3.mo20524b(j10, abstractC16578K7)) {
                                continue;
                                i10 += 3;
                            }
                        }
                        break;
                    case 8:
                        if (m20618v(abstractC16578K6, abstractC16578K7, i10) && C16868s7.m20660a(C16770i.m20561i(j10, abstractC16578K6), C16770i.m20561i(j10, abstractC16578K7))) {
                            continue;
                            i10 += 3;
                        }
                        break;
                    case 9:
                        if (m20618v(abstractC16578K6, abstractC16578K7, i10) && C16868s7.m20660a(C16770i.m20561i(j10, abstractC16578K6), C16770i.m20561i(j10, abstractC16578K7))) {
                            continue;
                            i10 += 3;
                        }
                        break;
                    case 10:
                        if (m20618v(abstractC16578K6, abstractC16578K7, i10) && C16868s7.m20660a(C16770i.m20561i(j10, abstractC16578K6), C16770i.m20561i(j10, abstractC16578K7))) {
                            continue;
                            i10 += 3;
                        }
                        break;
                    case 11:
                        if (m20618v(abstractC16578K6, abstractC16578K7, i10) && C16770i.m20557e(j10, abstractC16578K6) == C16770i.m20557e(j10, abstractC16578K7)) {
                            continue;
                            i10 += 3;
                        }
                        break;
                    case 12:
                        if (m20618v(abstractC16578K6, abstractC16578K7, i10) && C16770i.m20557e(j10, abstractC16578K6) == C16770i.m20557e(j10, abstractC16578K7)) {
                            continue;
                            i10 += 3;
                        }
                        break;
                    case 13:
                        if (m20618v(abstractC16578K6, abstractC16578K7, i10) && C16770i.m20557e(j10, abstractC16578K6) == C16770i.m20557e(j10, abstractC16578K7)) {
                            continue;
                            i10 += 3;
                        }
                        break;
                    case 14:
                        if (m20618v(abstractC16578K6, abstractC16578K7, i10) && C16770i.m20559g(j10, abstractC16578K6) == C16770i.m20559g(j10, abstractC16578K7)) {
                            continue;
                            i10 += 3;
                        }
                        break;
                    case 15:
                        if (m20618v(abstractC16578K6, abstractC16578K7, i10) && C16770i.m20557e(j10, abstractC16578K6) == C16770i.m20557e(j10, abstractC16578K7)) {
                            continue;
                            i10 += 3;
                        }
                        break;
                    case 16:
                        if (m20618v(abstractC16578K6, abstractC16578K7, i10) && C16770i.m20559g(j10, abstractC16578K6) == C16770i.m20559g(j10, abstractC16578K7)) {
                            continue;
                            i10 += 3;
                        }
                        break;
                    case 17:
                        if (m20618v(abstractC16578K6, abstractC16578K7, i10) && C16868s7.m20660a(C16770i.m20561i(j10, abstractC16578K6), C16770i.m20561i(j10, abstractC16578K7))) {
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
                        zM20660a = C16868s7.m20660a(C16770i.m20561i(j10, abstractC16578K6), C16770i.m20561i(j10, abstractC16578K7));
                        break;
                    case 50:
                        zM20660a = C16868s7.m20660a(C16770i.m20561i(j10, abstractC16578K6), C16770i.m20561i(j10, abstractC16578K7));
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
                        if (C16770i.m20557e(j11, abstractC16578K6) == C16770i.m20557e(j11, abstractC16578K7) && C16868s7.m20660a(C16770i.m20561i(j10, abstractC16578K6), C16770i.m20561i(j10, abstractC16578K7))) {
                            continue;
                            i10 += 3;
                        }
                        break;
                    default:
                        continue;
                        i10 += 3;
                        break;
                }
                if (zM20660a) {
                    i10 += 3;
                }
            } else if (abstractC16578K6.zzc.equals(abstractC16578K7.zzc)) {
                if (this.f54634d) {
                    return ((AbstractC16562I6) abstractC16578K6).zzb.equals(((AbstractC16562I6) abstractC16578K7).zzb);
                }
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // com.google.android.gms.internal.cast.InterfaceC16859r7
    /* JADX INFO: renamed from: c */
    public final void mo20605c(Object obj, Object obj2) {
        Object obj3;
        if (!m20600s(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
        obj2.getClass();
        int i10 = 0;
        while (true) {
            int[] iArr = this.f54631a;
            if (i10 >= iArr.length) {
                Object obj4 = obj;
                C16868s7.m20661b(obj4, obj2);
                if (!this.f54634d || ((AbstractC16562I6) obj2).zzb.f54314a.isEmpty()) {
                    return;
                }
                throw null;
            }
            int iM20617q = m20617q(i10);
            int i11 = iM20617q & 1048575;
            int iM20599r = m20599r(iM20617q);
            int i12 = iArr[i10];
            long j10 = i11;
            switch (iM20599r) {
                case 0:
                    if (!m20611i(i10, obj2)) {
                        obj3 = obj;
                    } else {
                        AbstractC16761h abstractC16761h = C16770i.f54591c;
                        obj3 = obj;
                        abstractC16761h.mo20529g(obj3, j10, abstractC16761h.mo20528f(j10, obj2));
                        m20612j(i10, obj3);
                    }
                    break;
                case 1:
                    if (m20611i(i10, obj2)) {
                        AbstractC16761h abstractC16761h2 = C16770i.f54591c;
                        abstractC16761h2.mo20527e(obj, j10, abstractC16761h2.mo20526d(j10, obj2));
                        m20612j(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (m20611i(i10, obj2)) {
                        C16770i.m20560h(obj, j10, C16770i.m20559g(j10, obj2));
                        m20612j(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (m20611i(i10, obj2)) {
                        C16770i.m20560h(obj, j10, C16770i.m20559g(j10, obj2));
                        m20612j(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (m20611i(i10, obj2)) {
                        C16770i.m20558f(C16770i.m20557e(j10, obj2), j10, obj);
                        m20612j(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (m20611i(i10, obj2)) {
                        C16770i.m20560h(obj, j10, C16770i.m20559g(j10, obj2));
                        m20612j(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (m20611i(i10, obj2)) {
                        C16770i.m20558f(C16770i.m20557e(j10, obj2), j10, obj);
                        m20612j(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (m20611i(i10, obj2)) {
                        AbstractC16761h abstractC16761h3 = C16770i.f54591c;
                        abstractC16761h3.mo20525c(abstractC16761h3.mo20524b(j10, obj2), j10, obj);
                        m20612j(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (m20611i(i10, obj2)) {
                        C16770i.m20562j(j10, obj, C16770i.m20561i(j10, obj2));
                        m20612j(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    m20614n(obj, i10, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (m20611i(i10, obj2)) {
                        C16770i.m20562j(j10, obj, C16770i.m20561i(j10, obj2));
                        m20612j(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (m20611i(i10, obj2)) {
                        C16770i.m20558f(C16770i.m20557e(j10, obj2), j10, obj);
                        m20612j(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (m20611i(i10, obj2)) {
                        C16770i.m20558f(C16770i.m20557e(j10, obj2), j10, obj);
                        m20612j(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (m20611i(i10, obj2)) {
                        C16770i.m20558f(C16770i.m20557e(j10, obj2), j10, obj);
                        m20612j(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (m20611i(i10, obj2)) {
                        C16770i.m20560h(obj, j10, C16770i.m20559g(j10, obj2));
                        m20612j(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (m20611i(i10, obj2)) {
                        C16770i.m20558f(C16770i.m20557e(j10, obj2), j10, obj);
                        m20612j(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (m20611i(i10, obj2)) {
                        C16770i.m20560h(obj, j10, C16770i.m20559g(j10, obj2));
                        m20612j(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    m20614n(obj, i10, obj2);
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
                    InterfaceC16618P6 interfaceC16618P6Mo20384m = (InterfaceC16618P6) C16770i.m20561i(j10, obj);
                    InterfaceC16618P6 interfaceC16618P6 = (InterfaceC16618P6) C16770i.m20561i(j10, obj2);
                    int size = interfaceC16618P6Mo20384m.size();
                    int size2 = interfaceC16618P6.size();
                    if (size > 0 && size2 > 0) {
                        if (!interfaceC16618P6Mo20384m.mo20451a()) {
                            interfaceC16618P6Mo20384m = interfaceC16618P6Mo20384m.mo20384m(size2 + size);
                        }
                        interfaceC16618P6Mo20384m.addAll(interfaceC16618P6);
                    }
                    if (size > 0) {
                        interfaceC16618P6 = interfaceC16618P6Mo20384m;
                    }
                    C16770i.m20562j(j10, obj, interfaceC16618P6);
                    obj3 = obj;
                    break;
                case 50:
                    C16501B1 c16501b1 = C16868s7.f54728a;
                    C16733d7 c16733d7 = (C16733d7) C16770i.m20561i(j10, obj);
                    C16733d7 c16733d8 = (C16733d7) C16770i.m20561i(j10, obj2);
                    if (!c16733d8.isEmpty()) {
                        if (!c16733d7.f54555a) {
                            if (c16733d7.isEmpty()) {
                                c16733d7 = new C16733d7();
                            } else {
                                C16733d7 c16733d9 = new C16733d7(c16733d7);
                                c16733d9.f54555a = true;
                                c16733d7 = c16733d9;
                            }
                        }
                        c16733d7.m20521b();
                        if (!c16733d8.isEmpty()) {
                            c16733d7.putAll(c16733d8);
                        }
                    }
                    C16770i.m20562j(j10, obj, c16733d7);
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
                    if (m20613k(i12, i10, obj2)) {
                        C16770i.m20562j(j10, obj, C16770i.m20561i(j10, obj2));
                        C16770i.m20558f(i12, iArr[i10 + 2] & 1048575, obj);
                    }
                    obj3 = obj;
                    break;
                case 60:
                    m20615o(obj, i10, obj2);
                    obj3 = obj;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (m20613k(i12, i10, obj2)) {
                        C16770i.m20562j(j10, obj, C16770i.m20561i(j10, obj2));
                        C16770i.m20558f(i12, iArr[i10 + 2] & 1048575, obj);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    m20615o(obj, i10, obj2);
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
    @Override // com.google.android.gms.internal.cast.InterfaceC16859r7
    /* JADX INFO: renamed from: d */
    public final int mo20606d(AbstractC16578K6 abstractC16578K6) {
        int i10;
        int iM20712b;
        int iM20713c;
        int iM20712b2;
        int iMo20635f;
        int iM20712b3;
        int iM20685z;
        int i11;
        int iMo20419d;
        int iM20712b4;
        int size;
        int iM20677r;
        int iM20712b5;
        int iM20712b6;
        int iM20712b7;
        int size2;
        int iM20712b8;
        int iM20712b9;
        int iMo20419d2;
        int iM20712b10;
        int iM20713c2;
        C16805l7<T> c16805l7 = this;
        AbstractC16578K6 abstractC16578K7 = abstractC16578K6;
        Unsafe unsafe = f54630j;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        int iM4032c = 0;
        int i15 = 1048575;
        while (true) {
            int[] iArr = c16805l7.f54631a;
            if (i13 >= iArr.length) {
                C16725d c16725d = abstractC16578K7.zzc;
                int i16 = c16725d.f54537c;
                if (i16 == -1) {
                    c16725d.f54537c = 0;
                    i16 = 0;
                }
                int i17 = i16 + iM4032c;
                if (c16805l7.f54634d) {
                    C16877t7 c16877t7 = ((AbstractC16562I6) abstractC16578K7).zzb.f54314a;
                    if (c16877t7.f54810b > 0) {
                        C16886u7 c16886u7M20721b = c16877t7.m20721b(0);
                        InterfaceC16506B6 interfaceC16506B6 = (InterfaceC16506B6) c16886u7M20721b.f54769a;
                        Object obj = c16886u7M20721b.f54770b;
                        interfaceC16506B6.mo20370b();
                        throw null;
                    }
                    Iterator<T> it = c16877t7.m20722c().iterator();
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        InterfaceC16506B6 interfaceC16506B7 = (InterfaceC16506B6) entry.getKey();
                        entry.getValue();
                        interfaceC16506B7.mo20370b();
                        throw null;
                    }
                }
                return i17;
            }
            int iM20617q = c16805l7.m20617q(i13);
            int iM20599r = m20599r(iM20617q);
            int i18 = iArr[i13];
            int i19 = iArr[i13 + 2];
            int i20 = i19 & i12;
            if (iM20599r <= 17) {
                if (i20 != i15) {
                    i14 = i20 == i12 ? 0 : unsafe.getInt(abstractC16578K7, i20);
                    i15 = i20;
                }
                i10 = 1 << (i19 >>> 20);
            } else {
                i10 = 0;
            }
            int i21 = iM20617q & i12;
            if (iM20599r >= EnumC16522D6.zzJ.m20379a()) {
                EnumC16522D6.zzW.getClass();
            }
            long j10 = i21;
            switch (iM20599r) {
                case 0:
                    if (c16805l7.m20619w(abstractC16578K7, i13, i15, i14, i10)) {
                        iM4032c = C2525t.m4032c(i18 << 3, 8, iM4032c);
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 1:
                    if (c16805l7.m20619w(abstractC16578K7, i13, i15, i14, i10)) {
                        iM4032c = C2525t.m4032c(i18 << 3, 4, iM4032c);
                    }
                    c16805l7 = this;
                    abstractC16578K7 = abstractC16578K6;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 2:
                    if (c16805l7.m20619w(abstractC16578K7, i13, i15, i14, i10)) {
                        long j11 = unsafe.getLong(abstractC16578K7, j10);
                        iM20712b = AbstractC16894v6.m20712b(i18 << 3);
                        iM20713c = AbstractC16894v6.m20713c(j11);
                        iM4032c += iM20713c + iM20712b;
                    }
                    c16805l7 = this;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 3:
                    if (c16805l7.m20619w(abstractC16578K7, i13, i15, i14, i10)) {
                        long j12 = unsafe.getLong(abstractC16578K7, j10);
                        iM20712b = AbstractC16894v6.m20712b(i18 << 3);
                        iM20713c = AbstractC16894v6.m20713c(j12);
                        iM4032c += iM20713c + iM20712b;
                    }
                    c16805l7 = this;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 4:
                    if (c16805l7.m20619w(abstractC16578K7, i13, i15, i14, i10)) {
                        long j13 = unsafe.getInt(abstractC16578K7, j10);
                        iM20712b = AbstractC16894v6.m20712b(i18 << 3);
                        iM20713c = AbstractC16894v6.m20713c(j13);
                        iM4032c += iM20713c + iM20712b;
                    }
                    c16805l7 = this;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 5:
                    if (c16805l7.m20619w(abstractC16578K7, i13, i15, i14, i10)) {
                        iM4032c = C2525t.m4032c(i18 << 3, 8, iM4032c);
                    }
                    c16805l7 = this;
                    abstractC16578K7 = abstractC16578K6;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 6:
                    if (c16805l7.m20619w(abstractC16578K7, i13, i15, i14, i10)) {
                        iM4032c = C2525t.m4032c(i18 << 3, 4, iM4032c);
                    }
                    c16805l7 = this;
                    abstractC16578K7 = abstractC16578K6;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 7:
                    if (c16805l7.m20619w(abstractC16578K7, i13, i15, i14, i10)) {
                        iM4032c = C2525t.m4032c(i18 << 3, 1, iM4032c);
                    }
                    c16805l7 = this;
                    abstractC16578K7 = abstractC16578K6;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 8:
                    if (c16805l7.m20619w(abstractC16578K7, i13, i15, i14, i10)) {
                        int i22 = i18 << 3;
                        Object object = unsafe.getObject(abstractC16578K7, j10);
                        if (object instanceof AbstractC16867s6) {
                            iM20712b2 = AbstractC16894v6.m20712b(i22);
                            iMo20635f = ((AbstractC16867s6) object).mo20635f();
                            iM20712b3 = AbstractC16894v6.m20712b(iMo20635f);
                            iM4032c += iM20712b3 + iMo20635f + iM20712b2;
                        } else {
                            iM20712b = AbstractC16894v6.m20712b(i22);
                            iM20713c = AbstractC16894v6.m20714d((String) object);
                            iM4032c += iM20713c + iM20712b;
                        }
                    }
                    c16805l7 = this;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 9:
                    if (c16805l7.m20619w(abstractC16578K7, i13, i15, i14, i10)) {
                        iM20685z = C16868s7.m20685z(i18, unsafe.getObject(abstractC16578K7, j10), c16805l7.m20616p(i13));
                        iM4032c += iM20685z;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 10:
                    if (c16805l7.m20619w(abstractC16578K7, i13, i15, i14, i10)) {
                        AbstractC16867s6 abstractC16867s6 = (AbstractC16867s6) unsafe.getObject(abstractC16578K7, j10);
                        iM20712b2 = AbstractC16894v6.m20712b(i18 << 3);
                        iMo20635f = abstractC16867s6.mo20635f();
                        iM20712b3 = AbstractC16894v6.m20712b(iMo20635f);
                        iM4032c += iM20712b3 + iMo20635f + iM20712b2;
                    }
                    c16805l7 = this;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 11:
                    if (c16805l7.m20619w(abstractC16578K7, i13, i15, i14, i10)) {
                        iM4032c = C2525t.m4032c(unsafe.getInt(abstractC16578K7, j10), AbstractC16894v6.m20712b(i18 << 3), iM4032c);
                    }
                    c16805l7 = this;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 12:
                    if (c16805l7.m20619w(abstractC16578K7, i13, i15, i14, i10)) {
                        long j14 = unsafe.getInt(abstractC16578K7, j10);
                        iM20712b = AbstractC16894v6.m20712b(i18 << 3);
                        iM20713c = AbstractC16894v6.m20713c(j14);
                        iM4032c += iM20713c + iM20712b;
                    }
                    c16805l7 = this;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 13:
                    if (c16805l7.m20619w(abstractC16578K7, i13, i15, i14, i10)) {
                        iM4032c = C2525t.m4032c(i18 << 3, 4, iM4032c);
                    }
                    c16805l7 = this;
                    abstractC16578K7 = abstractC16578K6;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 14:
                    if (c16805l7.m20619w(abstractC16578K7, i13, i15, i14, i10)) {
                        iM4032c = C2525t.m4032c(i18 << 3, 8, iM4032c);
                    }
                    c16805l7 = this;
                    abstractC16578K7 = abstractC16578K6;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 15:
                    if (c16805l7.m20619w(abstractC16578K7, i13, i15, i14, i10)) {
                        int i23 = unsafe.getInt(abstractC16578K7, j10);
                        iM4032c = C2525t.m4032c((i23 >> 31) ^ (i23 + i23), AbstractC16894v6.m20712b(i18 << 3), iM4032c);
                    }
                    c16805l7 = this;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 16:
                    if (c16805l7.m20619w(abstractC16578K7, i13, i15, i14, i10)) {
                        long j15 = unsafe.getLong(abstractC16578K7, j10);
                        iM20712b = AbstractC16894v6.m20712b(i18 << 3);
                        iM20713c = AbstractC16894v6.m20713c((j15 >> 63) ^ (j15 + j15));
                        iM4032c += iM20713c + iM20712b;
                    }
                    c16805l7 = this;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 17:
                    if (c16805l7.m20619w(abstractC16578K7, i13, i15, i14, i10)) {
                        InterfaceC16778i7 interfaceC16778i7 = (InterfaceC16778i7) unsafe.getObject(abstractC16578K7, j10);
                        InterfaceC16859r7 interfaceC16859r7M20616p = c16805l7.m20616p(i13);
                        C16501B1 c16501b1 = C16868s7.f54728a;
                        int iM20712b11 = AbstractC16894v6.m20712b(i18 << 3);
                        i11 = iM20712b11 + iM20712b11;
                        iMo20419d = ((AbstractC16786j6) interfaceC16778i7).mo20419d(interfaceC16859r7M20616p);
                        iM20685z = iMo20419d + i11;
                        iM4032c += iM20685z;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 18:
                    iM20685z = C16868s7.m20684y(i18, (List) unsafe.getObject(abstractC16578K7, j10));
                    iM4032c += iM20685z;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 19:
                    iM20685z = C16868s7.m20683x(i18, (List) unsafe.getObject(abstractC16578K7, j10));
                    iM4032c += iM20685z;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(abstractC16578K7, j10);
                    C16501B1 c16501b2 = C16868s7.f54728a;
                    if (list.size() == 0) {
                        iM20712b4 = 0;
                    } else {
                        iM20712b4 = (AbstractC16894v6.m20712b(i18 << 3) * list.size()) + C16868s7.m20676q(list);
                    }
                    iM4032c += iM20712b4;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(abstractC16578K7, j10);
                    C16501B1 c16501b3 = C16868s7.f54728a;
                    size = list2.size();
                    if (size == 0) {
                        iM20712b6 = 0;
                    } else {
                        iM20677r = C16868s7.m20677r(list2);
                        iM20712b5 = AbstractC16894v6.m20712b(i18 << 3);
                        iM20712b6 = (iM20712b5 * size) + iM20677r;
                    }
                    iM4032c += iM20712b6;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(abstractC16578K7, j10);
                    C16501B1 c16501b4 = C16868s7.f54728a;
                    size = list3.size();
                    if (size == 0) {
                        iM20712b6 = 0;
                    } else {
                        iM20677r = C16868s7.m20680u(list3);
                        iM20712b5 = AbstractC16894v6.m20712b(i18 << 3);
                        iM20712b6 = (iM20712b5 * size) + iM20677r;
                    }
                    iM4032c += iM20712b6;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 23:
                    iM20685z = C16868s7.m20684y(i18, (List) unsafe.getObject(abstractC16578K7, j10));
                    iM4032c += iM20685z;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 24:
                    iM20685z = C16868s7.m20683x(i18, (List) unsafe.getObject(abstractC16578K7, j10));
                    iM4032c += iM20685z;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(abstractC16578K7, j10);
                    C16501B1 c16501b5 = C16868s7.f54728a;
                    int size3 = list4.size();
                    if (size3 == 0) {
                        iM20712b4 = 0;
                    } else {
                        iM20712b4 = (AbstractC16894v6.m20712b(i18 << 3) + 1) * size3;
                    }
                    iM4032c += iM20712b4;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(abstractC16578K7, j10);
                    C16501B1 c16501b6 = C16868s7.f54728a;
                    int size4 = list5.size();
                    if (size4 == 0) {
                        iM20712b6 = 0;
                    } else {
                        iM20712b6 = AbstractC16894v6.m20712b(i18 << 3) * size4;
                        if (list5 instanceof InterfaceC16681X6) {
                            InterfaceC16681X6 interfaceC16681X6 = (InterfaceC16681X6) list5;
                            for (int i24 = 0; i24 < size4; i24++) {
                                Object objM20473a = interfaceC16681X6.m20473a();
                                if (objM20473a instanceof AbstractC16867s6) {
                                    int iMo20635f2 = ((AbstractC16867s6) objM20473a).mo20635f();
                                    iM20712b6 = C2525t.m4032c(iMo20635f2, iMo20635f2, iM20712b6);
                                } else {
                                    iM20712b6 = AbstractC16894v6.m20714d((String) objM20473a) + iM20712b6;
                                }
                            }
                        } else {
                            for (int i25 = 0; i25 < size4; i25++) {
                                Object obj2 = list5.get(i25);
                                if (obj2 instanceof AbstractC16867s6) {
                                    int iMo20635f3 = ((AbstractC16867s6) obj2).mo20635f();
                                    iM20712b6 = C2525t.m4032c(iMo20635f3, iMo20635f3, iM20712b6);
                                } else {
                                    iM20712b6 = AbstractC16894v6.m20714d((String) obj2) + iM20712b6;
                                }
                            }
                        }
                    }
                    iM4032c += iM20712b6;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 27:
                    List list6 = (List) unsafe.getObject(abstractC16578K7, j10);
                    InterfaceC16859r7 interfaceC16859r7M20616p2 = c16805l7.m20616p(i13);
                    C16501B1 c16501b7 = C16868s7.f54728a;
                    int size5 = list6.size();
                    if (size5 == 0) {
                        iM20712b7 = 0;
                    } else {
                        iM20712b7 = AbstractC16894v6.m20712b(i18 << 3) * size5;
                        for (int i26 = 0; i26 < size5; i26++) {
                            Object obj3 = list6.get(i26);
                            if (obj3 instanceof C16673W6) {
                                int iM20467a = ((C16673W6) obj3).m20467a();
                                iM20712b7 = C2525t.m4032c(iM20467a, iM20467a, iM20712b7);
                            } else {
                                int iMo20419d3 = ((AbstractC16786j6) obj3).mo20419d(interfaceC16859r7M20616p2);
                                iM20712b7 = C2525t.m4032c(iMo20419d3, iMo20419d3, iM20712b7);
                            }
                        }
                    }
                    iM4032c += iM20712b7;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(abstractC16578K7, j10);
                    C16501B1 c16501b8 = C16868s7.f54728a;
                    int size6 = list7.size();
                    if (size6 == 0) {
                        iM20712b6 = 0;
                    } else {
                        iM20712b6 = AbstractC16894v6.m20712b(i18 << 3) * size6;
                        for (int i27 = 0; i27 < list7.size(); i27++) {
                            int iMo20635f4 = ((AbstractC16867s6) list7.get(i27)).mo20635f();
                            iM20712b6 = C2525t.m4032c(iMo20635f4, iMo20635f4, iM20712b6);
                        }
                    }
                    iM4032c += iM20712b6;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(abstractC16578K7, j10);
                    C16501B1 c16501b9 = C16868s7.f54728a;
                    size = list8.size();
                    if (size == 0) {
                        iM20712b6 = 0;
                    } else {
                        iM20677r = C16868s7.m20681v(list8);
                        iM20712b5 = AbstractC16894v6.m20712b(i18 << 3);
                        iM20712b6 = (iM20712b5 * size) + iM20677r;
                    }
                    iM4032c += iM20712b6;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(abstractC16578K7, j10);
                    C16501B1 c16501b10 = C16868s7.f54728a;
                    size = list9.size();
                    if (size == 0) {
                        iM20712b6 = 0;
                    } else {
                        iM20677r = C16868s7.m20679t(list9);
                        iM20712b5 = AbstractC16894v6.m20712b(i18 << 3);
                        iM20712b6 = (iM20712b5 * size) + iM20677r;
                    }
                    iM4032c += iM20712b6;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 31:
                    iM20685z = C16868s7.m20683x(i18, (List) unsafe.getObject(abstractC16578K7, j10));
                    iM4032c += iM20685z;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 32:
                    iM20685z = C16868s7.m20684y(i18, (List) unsafe.getObject(abstractC16578K7, j10));
                    iM4032c += iM20685z;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(abstractC16578K7, j10);
                    C16501B1 c16501b11 = C16868s7.f54728a;
                    size = list10.size();
                    if (size == 0) {
                        iM20712b6 = 0;
                    } else {
                        iM20677r = C16868s7.m20682w(list10);
                        iM20712b5 = AbstractC16894v6.m20712b(i18 << 3);
                        iM20712b6 = (iM20712b5 * size) + iM20677r;
                    }
                    iM4032c += iM20712b6;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 34:
                    List list11 = (List) unsafe.getObject(abstractC16578K7, j10);
                    C16501B1 c16501b12 = C16868s7.f54728a;
                    size = list11.size();
                    if (size == 0) {
                        iM20712b6 = 0;
                    } else {
                        iM20677r = C16868s7.m20678s(list11);
                        iM20712b5 = AbstractC16894v6.m20712b(i18 << 3);
                        iM20712b6 = (iM20712b5 * size) + iM20677r;
                    }
                    iM4032c += iM20712b6;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 35:
                    List list12 = (List) unsafe.getObject(abstractC16578K7, j10);
                    C16501B1 c16501b13 = C16868s7.f54728a;
                    size2 = list12.size() * 8;
                    if (size2 > 0) {
                        iM20712b8 = AbstractC16894v6.m20712b(i18 << 3);
                        iM20712b9 = AbstractC16894v6.m20712b(size2);
                        iM4032c += iM20712b9 + iM20712b8 + size2;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 36:
                    List list13 = (List) unsafe.getObject(abstractC16578K7, j10);
                    C16501B1 c16501b14 = C16868s7.f54728a;
                    size2 = list13.size() * 4;
                    if (size2 > 0) {
                        iM20712b8 = AbstractC16894v6.m20712b(i18 << 3);
                        iM20712b9 = AbstractC16894v6.m20712b(size2);
                        iM4032c += iM20712b9 + iM20712b8 + size2;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 37:
                    size2 = C16868s7.m20676q((List) unsafe.getObject(abstractC16578K7, j10));
                    if (size2 > 0) {
                        iM20712b8 = AbstractC16894v6.m20712b(i18 << 3);
                        iM20712b9 = AbstractC16894v6.m20712b(size2);
                        iM4032c += iM20712b9 + iM20712b8 + size2;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 38:
                    size2 = C16868s7.m20677r((List) unsafe.getObject(abstractC16578K7, j10));
                    if (size2 > 0) {
                        iM20712b8 = AbstractC16894v6.m20712b(i18 << 3);
                        iM20712b9 = AbstractC16894v6.m20712b(size2);
                        iM4032c += iM20712b9 + iM20712b8 + size2;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 39:
                    size2 = C16868s7.m20680u((List) unsafe.getObject(abstractC16578K7, j10));
                    if (size2 > 0) {
                        iM20712b8 = AbstractC16894v6.m20712b(i18 << 3);
                        iM20712b9 = AbstractC16894v6.m20712b(size2);
                        iM4032c += iM20712b9 + iM20712b8 + size2;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 40:
                    List list14 = (List) unsafe.getObject(abstractC16578K7, j10);
                    C16501B1 c16501b15 = C16868s7.f54728a;
                    size2 = list14.size() * 8;
                    if (size2 > 0) {
                        iM20712b8 = AbstractC16894v6.m20712b(i18 << 3);
                        iM20712b9 = AbstractC16894v6.m20712b(size2);
                        iM4032c += iM20712b9 + iM20712b8 + size2;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 41:
                    List list15 = (List) unsafe.getObject(abstractC16578K7, j10);
                    C16501B1 c16501b16 = C16868s7.f54728a;
                    size2 = list15.size() * 4;
                    if (size2 > 0) {
                        iM20712b8 = AbstractC16894v6.m20712b(i18 << 3);
                        iM20712b9 = AbstractC16894v6.m20712b(size2);
                        iM4032c += iM20712b9 + iM20712b8 + size2;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 42:
                    List list16 = (List) unsafe.getObject(abstractC16578K7, j10);
                    C16501B1 c16501b17 = C16868s7.f54728a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        iM20712b8 = AbstractC16894v6.m20712b(i18 << 3);
                        iM20712b9 = AbstractC16894v6.m20712b(size2);
                        iM4032c += iM20712b9 + iM20712b8 + size2;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 43:
                    size2 = C16868s7.m20681v((List) unsafe.getObject(abstractC16578K7, j10));
                    if (size2 > 0) {
                        iM20712b8 = AbstractC16894v6.m20712b(i18 << 3);
                        iM20712b9 = AbstractC16894v6.m20712b(size2);
                        iM4032c += iM20712b9 + iM20712b8 + size2;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 44:
                    size2 = C16868s7.m20679t((List) unsafe.getObject(abstractC16578K7, j10));
                    if (size2 > 0) {
                        iM20712b8 = AbstractC16894v6.m20712b(i18 << 3);
                        iM20712b9 = AbstractC16894v6.m20712b(size2);
                        iM4032c += iM20712b9 + iM20712b8 + size2;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 45:
                    List list17 = (List) unsafe.getObject(abstractC16578K7, j10);
                    C16501B1 c16501b18 = C16868s7.f54728a;
                    size2 = list17.size() * 4;
                    if (size2 > 0) {
                        iM20712b8 = AbstractC16894v6.m20712b(i18 << 3);
                        iM20712b9 = AbstractC16894v6.m20712b(size2);
                        iM4032c += iM20712b9 + iM20712b8 + size2;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 46:
                    List list18 = (List) unsafe.getObject(abstractC16578K7, j10);
                    C16501B1 c16501b19 = C16868s7.f54728a;
                    size2 = list18.size() * 8;
                    if (size2 > 0) {
                        iM20712b8 = AbstractC16894v6.m20712b(i18 << 3);
                        iM20712b9 = AbstractC16894v6.m20712b(size2);
                        iM4032c += iM20712b9 + iM20712b8 + size2;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 47:
                    size2 = C16868s7.m20682w((List) unsafe.getObject(abstractC16578K7, j10));
                    if (size2 > 0) {
                        iM20712b8 = AbstractC16894v6.m20712b(i18 << 3);
                        iM20712b9 = AbstractC16894v6.m20712b(size2);
                        iM4032c += iM20712b9 + iM20712b8 + size2;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 48:
                    size2 = C16868s7.m20678s((List) unsafe.getObject(abstractC16578K7, j10));
                    if (size2 > 0) {
                        iM20712b8 = AbstractC16894v6.m20712b(i18 << 3);
                        iM20712b9 = AbstractC16894v6.m20712b(size2);
                        iM4032c += iM20712b9 + iM20712b8 + size2;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 49:
                    List list19 = (List) unsafe.getObject(abstractC16578K7, j10);
                    InterfaceC16859r7 interfaceC16859r7M20616p3 = c16805l7.m20616p(i13);
                    C16501B1 c16501b20 = C16868s7.f54728a;
                    int size7 = list19.size();
                    if (size7 == 0) {
                        iMo20419d2 = 0;
                    } else {
                        iMo20419d2 = 0;
                        for (int i28 = 0; i28 < size7; i28++) {
                            InterfaceC16778i7 interfaceC16778i8 = (InterfaceC16778i7) list19.get(i28);
                            int iM20712b12 = AbstractC16894v6.m20712b(i18 << 3);
                            iMo20419d2 += ((AbstractC16786j6) interfaceC16778i8).mo20419d(interfaceC16859r7M20616p3) + iM20712b12 + iM20712b12;
                        }
                    }
                    iM4032c += iMo20419d2;
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 50:
                    int i29 = i13 / 3;
                    C16733d7 c16733d7 = (C16733d7) unsafe.getObject(abstractC16578K7, j10);
                    if (c16733d7.isEmpty()) {
                        continue;
                    } else {
                        Iterator it2 = c16733d7.entrySet().iterator();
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
                    if (c16805l7.m20613k(i18, i13, abstractC16578K7)) {
                        iM4032c = C2525t.m4032c(i18 << 3, 8, iM4032c);
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 52:
                    if (c16805l7.m20613k(i18, i13, abstractC16578K7)) {
                        iM4032c = C2525t.m4032c(i18 << 3, 4, iM4032c);
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 53:
                    if (c16805l7.m20613k(i18, i13, abstractC16578K7)) {
                        long jM20602u = m20602u(j10, abstractC16578K7);
                        iM20712b10 = AbstractC16894v6.m20712b(i18 << 3);
                        iM20713c2 = AbstractC16894v6.m20713c(jM20602u);
                        iM4032c += iM20713c2 + iM20712b10;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 54:
                    if (c16805l7.m20613k(i18, i13, abstractC16578K7)) {
                        long jM20602u2 = m20602u(j10, abstractC16578K7);
                        iM20712b10 = AbstractC16894v6.m20712b(i18 << 3);
                        iM20713c2 = AbstractC16894v6.m20713c(jM20602u2);
                        iM4032c += iM20713c2 + iM20712b10;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 55:
                    if (c16805l7.m20613k(i18, i13, abstractC16578K7)) {
                        long jM20601t = m20601t(j10, abstractC16578K7);
                        iM20712b10 = AbstractC16894v6.m20712b(i18 << 3);
                        iM20713c2 = AbstractC16894v6.m20713c(jM20601t);
                        iM4032c += iM20713c2 + iM20712b10;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 56:
                    if (c16805l7.m20613k(i18, i13, abstractC16578K7)) {
                        iM4032c = C2525t.m4032c(i18 << 3, 8, iM4032c);
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 57:
                    if (c16805l7.m20613k(i18, i13, abstractC16578K7)) {
                        iM4032c = C2525t.m4032c(i18 << 3, 4, iM4032c);
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 58:
                    if (c16805l7.m20613k(i18, i13, abstractC16578K7)) {
                        iM4032c = C2525t.m4032c(i18 << 3, 1, iM4032c);
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 59:
                    if (c16805l7.m20613k(i18, i13, abstractC16578K7)) {
                        int i30 = i18 << 3;
                        Object object2 = unsafe.getObject(abstractC16578K7, j10);
                        if (object2 instanceof AbstractC16867s6) {
                            size2 = AbstractC16894v6.m20712b(i30);
                            iM20712b8 = ((AbstractC16867s6) object2).mo20635f();
                            iM20712b9 = AbstractC16894v6.m20712b(iM20712b8);
                            iM4032c += iM20712b9 + iM20712b8 + size2;
                        } else {
                            iM20712b10 = AbstractC16894v6.m20712b(i30);
                            iM20713c2 = AbstractC16894v6.m20714d((String) object2);
                            iM4032c += iM20713c2 + iM20712b10;
                        }
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 60:
                    if (c16805l7.m20613k(i18, i13, abstractC16578K7)) {
                        iM20685z = C16868s7.m20685z(i18, unsafe.getObject(abstractC16578K7, j10), c16805l7.m20616p(i13));
                        iM4032c += iM20685z;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 61:
                    if (c16805l7.m20613k(i18, i13, abstractC16578K7)) {
                        AbstractC16867s6 abstractC16867s7 = (AbstractC16867s6) unsafe.getObject(abstractC16578K7, j10);
                        size2 = AbstractC16894v6.m20712b(i18 << 3);
                        iM20712b8 = abstractC16867s7.mo20635f();
                        iM20712b9 = AbstractC16894v6.m20712b(iM20712b8);
                        iM4032c += iM20712b9 + iM20712b8 + size2;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 62:
                    if (c16805l7.m20613k(i18, i13, abstractC16578K7)) {
                        iM4032c = C2525t.m4032c(m20601t(j10, abstractC16578K7), AbstractC16894v6.m20712b(i18 << 3), iM4032c);
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 63:
                    if (c16805l7.m20613k(i18, i13, abstractC16578K7)) {
                        long jM20601t2 = m20601t(j10, abstractC16578K7);
                        iM20712b10 = AbstractC16894v6.m20712b(i18 << 3);
                        iM20713c2 = AbstractC16894v6.m20713c(jM20601t2);
                        iM4032c += iM20713c2 + iM20712b10;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 64:
                    if (c16805l7.m20613k(i18, i13, abstractC16578K7)) {
                        iM4032c = C2525t.m4032c(i18 << 3, 4, iM4032c);
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 65:
                    if (c16805l7.m20613k(i18, i13, abstractC16578K7)) {
                        iM4032c = C2525t.m4032c(i18 << 3, 8, iM4032c);
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 66:
                    if (c16805l7.m20613k(i18, i13, abstractC16578K7)) {
                        int iM20601t = m20601t(j10, abstractC16578K7);
                        iM4032c = C2525t.m4032c((iM20601t >> 31) ^ (iM20601t + iM20601t), AbstractC16894v6.m20712b(i18 << 3), iM4032c);
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 67:
                    if (c16805l7.m20613k(i18, i13, abstractC16578K7)) {
                        long jM20602u3 = m20602u(j10, abstractC16578K7);
                        iM20712b10 = AbstractC16894v6.m20712b(i18 << 3);
                        iM20713c2 = AbstractC16894v6.m20713c((jM20602u3 >> 63) ^ (jM20602u3 + jM20602u3));
                        iM4032c += iM20713c2 + iM20712b10;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    break;
                case 68:
                    if (c16805l7.m20613k(i18, i13, abstractC16578K7)) {
                        InterfaceC16778i7 interfaceC16778i9 = (InterfaceC16778i7) unsafe.getObject(abstractC16578K7, j10);
                        InterfaceC16859r7 interfaceC16859r7M20616p4 = c16805l7.m20616p(i13);
                        C16501B1 c16501b21 = C16868s7.f54728a;
                        int iM20712b13 = AbstractC16894v6.m20712b(i18 << 3);
                        i11 = iM20712b13 + iM20712b13;
                        iMo20419d = ((AbstractC16786j6) interfaceC16778i9).mo20419d(interfaceC16859r7M20616p4);
                        iM20685z = iMo20419d + i11;
                        iM4032c += iM20685z;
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
    @Override // com.google.android.gms.internal.cast.InterfaceC16859r7
    /* JADX INFO: renamed from: e */
    public final int mo20607e(AbstractC16578K6 abstractC16578K6) {
        int i10;
        long jDoubleToLongBits;
        int i11;
        int iFloatToIntBits;
        int i12;
        int i13;
        int i14 = 0;
        int i15 = 0;
        while (true) {
            int[] iArr = this.f54631a;
            if (i14 >= iArr.length) {
                abstractC16578K6.zzc.getClass();
                int i16 = (i15 * 53) + 506991;
                if (!this.f54634d) {
                    return i16;
                }
                return ((AbstractC16562I6) abstractC16578K6).zzb.f54314a.hashCode() + (i16 * 53);
            }
            int iM20617q = m20617q(i14);
            int i17 = 1048575 & iM20617q;
            int iM20599r = m20599r(iM20617q);
            int i18 = iArr[i14];
            long j10 = i17;
            int i19 = 1237;
            int iHashCode = 37;
            switch (iM20599r) {
                case 0:
                    i10 = i15 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(C16770i.f54591c.mo20528f(j10, abstractC16578K6));
                    Charset charset = C16626Q6.f54409a;
                    i15 = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 1:
                    i11 = i15 * 53;
                    iFloatToIntBits = Float.floatToIntBits(C16770i.f54591c.mo20526d(j10, abstractC16578K6));
                    i15 = iFloatToIntBits + i11;
                    break;
                case 2:
                    i10 = i15 * 53;
                    jDoubleToLongBits = C16770i.m20559g(j10, abstractC16578K6);
                    Charset charset2 = C16626Q6.f54409a;
                    i15 = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 3:
                    i10 = i15 * 53;
                    jDoubleToLongBits = C16770i.m20559g(j10, abstractC16578K6);
                    Charset charset3 = C16626Q6.f54409a;
                    i15 = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 4:
                    i11 = i15 * 53;
                    iFloatToIntBits = C16770i.m20557e(j10, abstractC16578K6);
                    i15 = iFloatToIntBits + i11;
                    break;
                case 5:
                    i10 = i15 * 53;
                    jDoubleToLongBits = C16770i.m20559g(j10, abstractC16578K6);
                    Charset charset4 = C16626Q6.f54409a;
                    i15 = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 6:
                    i11 = i15 * 53;
                    iFloatToIntBits = C16770i.m20557e(j10, abstractC16578K6);
                    i15 = iFloatToIntBits + i11;
                    break;
                case 7:
                    i12 = i15 * 53;
                    boolean zMo20524b = C16770i.f54591c.mo20524b(j10, abstractC16578K6);
                    Charset charset5 = C16626Q6.f54409a;
                    if (zMo20524b) {
                        i19 = 1231;
                    }
                    i15 = i19 + i12;
                    break;
                case 8:
                    i11 = i15 * 53;
                    iFloatToIntBits = ((String) C16770i.m20561i(j10, abstractC16578K6)).hashCode();
                    i15 = iFloatToIntBits + i11;
                    break;
                case 9:
                    i13 = i15 * 53;
                    Object objM20561i = C16770i.m20561i(j10, abstractC16578K6);
                    if (objM20561i != null) {
                        iHashCode = objM20561i.hashCode();
                    }
                    i15 = i13 + iHashCode;
                    break;
                case 10:
                    i11 = i15 * 53;
                    iFloatToIntBits = C16770i.m20561i(j10, abstractC16578K6).hashCode();
                    i15 = iFloatToIntBits + i11;
                    break;
                case 11:
                    i11 = i15 * 53;
                    iFloatToIntBits = C16770i.m20557e(j10, abstractC16578K6);
                    i15 = iFloatToIntBits + i11;
                    break;
                case 12:
                    i11 = i15 * 53;
                    iFloatToIntBits = C16770i.m20557e(j10, abstractC16578K6);
                    i15 = iFloatToIntBits + i11;
                    break;
                case 13:
                    i11 = i15 * 53;
                    iFloatToIntBits = C16770i.m20557e(j10, abstractC16578K6);
                    i15 = iFloatToIntBits + i11;
                    break;
                case 14:
                    i10 = i15 * 53;
                    jDoubleToLongBits = C16770i.m20559g(j10, abstractC16578K6);
                    Charset charset6 = C16626Q6.f54409a;
                    i15 = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 15:
                    i11 = i15 * 53;
                    iFloatToIntBits = C16770i.m20557e(j10, abstractC16578K6);
                    i15 = iFloatToIntBits + i11;
                    break;
                case 16:
                    i10 = i15 * 53;
                    jDoubleToLongBits = C16770i.m20559g(j10, abstractC16578K6);
                    Charset charset7 = C16626Q6.f54409a;
                    i15 = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 17:
                    i13 = i15 * 53;
                    Object objM20561i2 = C16770i.m20561i(j10, abstractC16578K6);
                    if (objM20561i2 != null) {
                        iHashCode = objM20561i2.hashCode();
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
                    iFloatToIntBits = C16770i.m20561i(j10, abstractC16578K6).hashCode();
                    i15 = iFloatToIntBits + i11;
                    break;
                case 50:
                    i11 = i15 * 53;
                    iFloatToIntBits = C16770i.m20561i(j10, abstractC16578K6).hashCode();
                    i15 = iFloatToIntBits + i11;
                    break;
                case 51:
                    if (m20613k(i18, i14, abstractC16578K6)) {
                        i10 = i15 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(((Double) C16770i.m20561i(j10, abstractC16578K6)).doubleValue());
                        Charset charset8 = C16626Q6.f54409a;
                        i15 = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 52:
                    if (m20613k(i18, i14, abstractC16578K6)) {
                        i11 = i15 * 53;
                        iFloatToIntBits = Float.floatToIntBits(((Float) C16770i.m20561i(j10, abstractC16578K6)).floatValue());
                        i15 = iFloatToIntBits + i11;
                    }
                    break;
                case 53:
                    if (m20613k(i18, i14, abstractC16578K6)) {
                        i10 = i15 * 53;
                        jDoubleToLongBits = m20602u(j10, abstractC16578K6);
                        Charset charset9 = C16626Q6.f54409a;
                        i15 = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 54:
                    if (m20613k(i18, i14, abstractC16578K6)) {
                        i10 = i15 * 53;
                        jDoubleToLongBits = m20602u(j10, abstractC16578K6);
                        Charset charset10 = C16626Q6.f54409a;
                        i15 = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 55:
                    if (m20613k(i18, i14, abstractC16578K6)) {
                        i11 = i15 * 53;
                        iFloatToIntBits = m20601t(j10, abstractC16578K6);
                        i15 = iFloatToIntBits + i11;
                    }
                    break;
                case 56:
                    if (m20613k(i18, i14, abstractC16578K6)) {
                        i10 = i15 * 53;
                        jDoubleToLongBits = m20602u(j10, abstractC16578K6);
                        Charset charset11 = C16626Q6.f54409a;
                        i15 = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 57:
                    if (m20613k(i18, i14, abstractC16578K6)) {
                        i11 = i15 * 53;
                        iFloatToIntBits = m20601t(j10, abstractC16578K6);
                        i15 = iFloatToIntBits + i11;
                    }
                    break;
                case 58:
                    if (m20613k(i18, i14, abstractC16578K6)) {
                        i12 = i15 * 53;
                        boolean zBooleanValue = ((Boolean) C16770i.m20561i(j10, abstractC16578K6)).booleanValue();
                        Charset charset12 = C16626Q6.f54409a;
                        if (zBooleanValue) {
                            i19 = 1231;
                        }
                        i15 = i19 + i12;
                    }
                    break;
                case 59:
                    if (m20613k(i18, i14, abstractC16578K6)) {
                        i11 = i15 * 53;
                        iFloatToIntBits = ((String) C16770i.m20561i(j10, abstractC16578K6)).hashCode();
                        i15 = iFloatToIntBits + i11;
                    }
                    break;
                case 60:
                    if (m20613k(i18, i14, abstractC16578K6)) {
                        i11 = i15 * 53;
                        iFloatToIntBits = C16770i.m20561i(j10, abstractC16578K6).hashCode();
                        i15 = iFloatToIntBits + i11;
                    }
                    break;
                case 61:
                    if (m20613k(i18, i14, abstractC16578K6)) {
                        i11 = i15 * 53;
                        iFloatToIntBits = C16770i.m20561i(j10, abstractC16578K6).hashCode();
                        i15 = iFloatToIntBits + i11;
                    }
                    break;
                case 62:
                    if (m20613k(i18, i14, abstractC16578K6)) {
                        i11 = i15 * 53;
                        iFloatToIntBits = m20601t(j10, abstractC16578K6);
                        i15 = iFloatToIntBits + i11;
                    }
                    break;
                case 63:
                    if (m20613k(i18, i14, abstractC16578K6)) {
                        i11 = i15 * 53;
                        iFloatToIntBits = m20601t(j10, abstractC16578K6);
                        i15 = iFloatToIntBits + i11;
                    }
                    break;
                case 64:
                    if (m20613k(i18, i14, abstractC16578K6)) {
                        i11 = i15 * 53;
                        iFloatToIntBits = m20601t(j10, abstractC16578K6);
                        i15 = iFloatToIntBits + i11;
                    }
                    break;
                case 65:
                    if (m20613k(i18, i14, abstractC16578K6)) {
                        i10 = i15 * 53;
                        jDoubleToLongBits = m20602u(j10, abstractC16578K6);
                        Charset charset13 = C16626Q6.f54409a;
                        i15 = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 66:
                    if (m20613k(i18, i14, abstractC16578K6)) {
                        i11 = i15 * 53;
                        iFloatToIntBits = m20601t(j10, abstractC16578K6);
                        i15 = iFloatToIntBits + i11;
                    }
                    break;
                case 67:
                    if (m20613k(i18, i14, abstractC16578K6)) {
                        i10 = i15 * 53;
                        jDoubleToLongBits = m20602u(j10, abstractC16578K6);
                        Charset charset14 = C16626Q6.f54409a;
                        i15 = i10 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 68:
                    if (m20613k(i18, i14, abstractC16578K6)) {
                        i11 = i15 * 53;
                        iFloatToIntBits = C16770i.m20561i(j10, abstractC16578K6).hashCode();
                        i15 = iFloatToIntBits + i11;
                    }
                    break;
            }
            i14 += 3;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.google.android.gms.internal.cast.InterfaceC16859r7
    /* JADX INFO: renamed from: f */
    public final void mo20608f(Object obj, C16903w6 c16903w6) throws IOException {
        Map.Entry entry;
        boolean z10;
        int i10;
        boolean z11;
        C16805l7<T> c16805l7 = this;
        if (c16805l7.f54634d) {
            C16514C6 c16514c6 = ((AbstractC16562I6) obj).zzb;
            if (c16514c6.f54314a.isEmpty()) {
                entry = null;
            } else {
                entry = (Map.Entry) c16514c6.m20376b().next();
            }
        } else {
            entry = null;
        }
        Unsafe unsafe = f54630j;
        int i11 = 1048575;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        while (true) {
            int[] iArr = c16805l7.f54631a;
            if (i13 >= iArr.length) {
                if (entry == null) {
                    C16725d c16725d = ((AbstractC16578K6) obj).zzc;
                    return;
                } else {
                    throw null;
                }
            }
            int iM20617q = c16805l7.m20617q(i13);
            int iM20599r = m20599r(iM20617q);
            int i15 = iArr[i13];
            if (iM20599r <= 17) {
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
            long j10 = iM20617q & i11;
            C16876t6 c16876t6 = c16903w6.f54798a;
            switch (iM20599r) {
                case 0:
                    if (c16805l7.m20619w(obj, i13, i12, i14, i10)) {
                        c16876t6.m20694j(i15, Double.doubleToRawLongBits(C16770i.f54591c.mo20528f(j10, obj)));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 1:
                    if (c16805l7.m20619w(obj, i13, i12, i14, i10)) {
                        c16876t6.m20692h(i15, Float.floatToRawIntBits(C16770i.f54591c.mo20526d(j10, obj)));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 2:
                    if (c16805l7.m20619w(obj, i13, i12, i14, i10)) {
                        c16876t6.m20693i(i15, unsafe.getLong(obj, j10));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 3:
                    if (c16805l7.m20619w(obj, i13, i12, i14, i10)) {
                        c16876t6.m20693i(i15, unsafe.getLong(obj, j10));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 4:
                    if (c16805l7.m20619w(obj, i13, i12, i14, i10)) {
                        c16876t6.m20690f(i15, unsafe.getInt(obj, j10));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 5:
                    if (c16805l7.m20619w(obj, i13, i12, i14, i10)) {
                        c16876t6.m20694j(i15, unsafe.getLong(obj, j10));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 6:
                    if (c16805l7.m20619w(obj, i13, i12, i14, i10)) {
                        c16876t6.m20692h(i15, unsafe.getInt(obj, j10));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 7:
                    if (c16805l7.m20619w(obj, i13, i12, i14, i10)) {
                        c16876t6.m20695k(i15, C16770i.f54591c.mo20524b(j10, obj));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 8:
                    if (c16805l7.m20619w(obj, i13, i12, i14, i10)) {
                        Object object = unsafe.getObject(obj, j10);
                        if (object instanceof String) {
                            c16876t6.m20696l(i15, (String) object);
                        } else {
                            c16876t6.m20697m(i15, (AbstractC16867s6) object);
                        }
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 9:
                    if (c16805l7.m20619w(obj, i13, i12, i14, i10)) {
                        c16903w6.m20716a(i15, unsafe.getObject(obj, j10), c16805l7.m20616p(i13));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 10:
                    if (c16805l7.m20619w(obj, i13, i12, i14, i10)) {
                        c16876t6.m20697m(i15, (AbstractC16867s6) unsafe.getObject(obj, j10));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 11:
                    if (c16805l7.m20619w(obj, i13, i12, i14, i10)) {
                        c16876t6.m20691g(i15, unsafe.getInt(obj, j10));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 12:
                    if (c16805l7.m20619w(obj, i13, i12, i14, i10)) {
                        c16876t6.m20690f(i15, unsafe.getInt(obj, j10));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 13:
                    if (c16805l7.m20619w(obj, i13, i12, i14, i10)) {
                        c16876t6.m20692h(i15, unsafe.getInt(obj, j10));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 14:
                    if (c16805l7.m20619w(obj, i13, i12, i14, i10)) {
                        c16876t6.m20694j(i15, unsafe.getLong(obj, j10));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 15:
                    if (c16805l7.m20619w(obj, i13, i12, i14, i10)) {
                        int i18 = unsafe.getInt(obj, j10);
                        c16876t6.m20691g(i15, (i18 >> 31) ^ (i18 + i18));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 16:
                    if (c16805l7.m20619w(obj, i13, i12, i14, i10)) {
                        long j11 = unsafe.getLong(obj, j10);
                        c16876t6.m20693i(i15, (j11 + j11) ^ (j11 >> 63));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 17:
                    if (c16805l7.m20619w(obj, i13, i12, i14, i10)) {
                        Object object2 = unsafe.getObject(obj, j10);
                        c16876t6.m20689e(i15, 3);
                        c16805l7.m20616p(i13).mo20608f((AbstractC16786j6) object2, c16903w6);
                        c16876t6.m20689e(i15, 4);
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 18:
                    C16868s7.m20662c(iArr[i13], (List) unsafe.getObject(obj, j10), c16903w6, false);
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 19:
                    C16868s7.m20663d(iArr[i13], (List) unsafe.getObject(obj, j10), c16903w6, false);
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 20:
                    C16868s7.m20664e(iArr[i13], (List) unsafe.getObject(obj, j10), c16903w6, false);
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 21:
                    C16868s7.m20665f(iArr[i13], (List) unsafe.getObject(obj, j10), c16903w6, false);
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 22:
                    C16868s7.m20669j(iArr[i13], (List) unsafe.getObject(obj, j10), c16903w6, false);
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 23:
                    C16868s7.m20667h(iArr[i13], (List) unsafe.getObject(obj, j10), c16903w6, false);
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 24:
                    C16868s7.m20672m(iArr[i13], (List) unsafe.getObject(obj, j10), c16903w6, false);
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 25:
                    C16868s7.m20675p(iArr[i13], (List) unsafe.getObject(obj, j10), c16903w6, false);
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 26:
                    int i19 = iArr[i13];
                    List list = (List) unsafe.getObject(obj, j10);
                    C16501B1 c16501b1 = C16868s7.f54728a;
                    if (list != null && !list.isEmpty()) {
                        if (list instanceof InterfaceC16681X6) {
                            InterfaceC16681X6 interfaceC16681X6 = (InterfaceC16681X6) list;
                            for (int i20 = 0; i20 < list.size(); i20++) {
                                Object objM20473a = interfaceC16681X6.m20473a();
                                if (objM20473a instanceof String) {
                                    c16876t6.m20696l(i19, (String) objM20473a);
                                } else {
                                    c16876t6.m20697m(i19, (AbstractC16867s6) objM20473a);
                                }
                            }
                        } else {
                            for (int i21 = 0; i21 < list.size(); i21++) {
                                c16876t6.m20696l(i19, (String) list.get(i21));
                            }
                        }
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 27:
                    int i22 = iArr[i13];
                    List list2 = (List) unsafe.getObject(obj, j10);
                    InterfaceC16859r7 interfaceC16859r7M20616p = c16805l7.m20616p(i13);
                    C16501B1 c16501b2 = C16868s7.f54728a;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i23 = 0; i23 < list2.size(); i23++) {
                            c16903w6.m20716a(i22, list2.get(i23), interfaceC16859r7M20616p);
                        }
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 28:
                    int i24 = iArr[i13];
                    List list3 = (List) unsafe.getObject(obj, j10);
                    C16501B1 c16501b3 = C16868s7.f54728a;
                    if (list3 != null && !list3.isEmpty()) {
                        for (int i25 = 0; i25 < list3.size(); i25++) {
                            c16876t6.m20697m(i24, (AbstractC16867s6) list3.get(i25));
                        }
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 29:
                    z11 = false;
                    C16868s7.m20670k(iArr[i13], (List) unsafe.getObject(obj, j10), c16903w6, false);
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 30:
                    z11 = false;
                    C16868s7.m20674o(iArr[i13], (List) unsafe.getObject(obj, j10), c16903w6, false);
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 31:
                    z11 = false;
                    C16868s7.m20673n(iArr[i13], (List) unsafe.getObject(obj, j10), c16903w6, false);
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 32:
                    z11 = false;
                    C16868s7.m20668i(iArr[i13], (List) unsafe.getObject(obj, j10), c16903w6, false);
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 33:
                    z11 = false;
                    C16868s7.m20671l(iArr[i13], (List) unsafe.getObject(obj, j10), c16903w6, false);
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 34:
                    z11 = false;
                    C16868s7.m20666g(iArr[i13], (List) unsafe.getObject(obj, j10), c16903w6, false);
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 35:
                    C16868s7.m20662c(iArr[i13], (List) unsafe.getObject(obj, j10), c16903w6, z10);
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 36:
                    C16868s7.m20663d(iArr[i13], (List) unsafe.getObject(obj, j10), c16903w6, z10);
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 37:
                    C16868s7.m20664e(iArr[i13], (List) unsafe.getObject(obj, j10), c16903w6, z10);
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 38:
                    C16868s7.m20665f(iArr[i13], (List) unsafe.getObject(obj, j10), c16903w6, z10);
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 39:
                    C16868s7.m20669j(iArr[i13], (List) unsafe.getObject(obj, j10), c16903w6, z10);
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 40:
                    C16868s7.m20667h(iArr[i13], (List) unsafe.getObject(obj, j10), c16903w6, z10);
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 41:
                    C16868s7.m20672m(iArr[i13], (List) unsafe.getObject(obj, j10), c16903w6, z10);
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 42:
                    C16868s7.m20675p(iArr[i13], (List) unsafe.getObject(obj, j10), c16903w6, z10);
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 43:
                    C16868s7.m20670k(iArr[i13], (List) unsafe.getObject(obj, j10), c16903w6, z10);
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 44:
                    C16868s7.m20674o(iArr[i13], (List) unsafe.getObject(obj, j10), c16903w6, z10);
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 45:
                    C16868s7.m20673n(iArr[i13], (List) unsafe.getObject(obj, j10), c16903w6, z10);
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 46:
                    C16868s7.m20668i(iArr[i13], (List) unsafe.getObject(obj, j10), c16903w6, z10);
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 47:
                    C16868s7.m20671l(iArr[i13], (List) unsafe.getObject(obj, j10), c16903w6, z10);
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 48:
                    C16868s7.m20666g(iArr[i13], (List) unsafe.getObject(obj, j10), c16903w6, z10);
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 49:
                    int i26 = iArr[i13];
                    List list4 = (List) unsafe.getObject(obj, j10);
                    InterfaceC16859r7 interfaceC16859r7M20616p2 = c16805l7.m20616p(i13);
                    C16501B1 c16501b4 = C16868s7.f54728a;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i27 = 0; i27 < list4.size(); i27++) {
                            AbstractC16786j6 abstractC16786j6 = (AbstractC16786j6) list4.get(i27);
                            c16876t6.m20689e(i26, 3);
                            interfaceC16859r7M20616p2.mo20608f(abstractC16786j6, c16903w6);
                            c16876t6.m20689e(i26, 4);
                        }
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 50:
                    if (unsafe.getObject(obj, j10) != null) {
                        int i28 = i13 / 3;
                        throw null;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 51:
                    if (c16805l7.m20613k(i15, i13, obj)) {
                        c16876t6.m20694j(i15, Double.doubleToRawLongBits(((Double) C16770i.m20561i(j10, obj)).doubleValue()));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 52:
                    if (c16805l7.m20613k(i15, i13, obj)) {
                        c16876t6.m20692h(i15, Float.floatToRawIntBits(((Float) C16770i.m20561i(j10, obj)).floatValue()));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 53:
                    if (c16805l7.m20613k(i15, i13, obj)) {
                        c16876t6.m20693i(i15, m20602u(j10, obj));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 54:
                    if (c16805l7.m20613k(i15, i13, obj)) {
                        c16876t6.m20693i(i15, m20602u(j10, obj));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 55:
                    if (c16805l7.m20613k(i15, i13, obj)) {
                        c16876t6.m20690f(i15, m20601t(j10, obj));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 56:
                    if (c16805l7.m20613k(i15, i13, obj)) {
                        c16876t6.m20694j(i15, m20602u(j10, obj));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 57:
                    if (c16805l7.m20613k(i15, i13, obj)) {
                        c16876t6.m20692h(i15, m20601t(j10, obj));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 58:
                    if (c16805l7.m20613k(i15, i13, obj)) {
                        c16876t6.m20695k(i15, ((Boolean) C16770i.m20561i(j10, obj)).booleanValue());
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 59:
                    if (c16805l7.m20613k(i15, i13, obj)) {
                        Object object3 = unsafe.getObject(obj, j10);
                        if (object3 instanceof String) {
                            c16876t6.m20696l(i15, (String) object3);
                        } else {
                            c16876t6.m20697m(i15, (AbstractC16867s6) object3);
                        }
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 60:
                    if (c16805l7.m20613k(i15, i13, obj)) {
                        c16903w6.m20716a(i15, unsafe.getObject(obj, j10), c16805l7.m20616p(i13));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 61:
                    if (c16805l7.m20613k(i15, i13, obj)) {
                        c16876t6.m20697m(i15, (AbstractC16867s6) unsafe.getObject(obj, j10));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 62:
                    if (c16805l7.m20613k(i15, i13, obj)) {
                        c16876t6.m20691g(i15, m20601t(j10, obj));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 63:
                    if (c16805l7.m20613k(i15, i13, obj)) {
                        c16876t6.m20690f(i15, m20601t(j10, obj));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 64:
                    if (c16805l7.m20613k(i15, i13, obj)) {
                        c16876t6.m20692h(i15, m20601t(j10, obj));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 65:
                    if (c16805l7.m20613k(i15, i13, obj)) {
                        c16876t6.m20694j(i15, m20602u(j10, obj));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 66:
                    if (c16805l7.m20613k(i15, i13, obj)) {
                        int iM20601t = m20601t(j10, obj);
                        c16876t6.m20691g(i15, (iM20601t >> 31) ^ (iM20601t + iM20601t));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 67:
                    if (c16805l7.m20613k(i15, i13, obj)) {
                        long jM20602u = m20602u(j10, obj);
                        c16876t6.m20693i(i15, (jM20602u + jM20602u) ^ (jM20602u >> 63));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                case 68:
                    if (c16805l7.m20613k(i15, i13, obj)) {
                        Object object4 = unsafe.getObject(obj, j10);
                        c16876t6.m20689e(i15, 3);
                        c16805l7.m20616p(i13).mo20608f((AbstractC16786j6) object4, c16903w6);
                        c16876t6.m20689e(i15, 4);
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
                default:
                    i13 += 3;
                    i11 = 1048575;
                    c16805l7 = this;
                    break;
            }
        }
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC16859r7
    /* JADX INFO: renamed from: g */
    public final boolean mo20609g(Object obj) {
        int i10;
        int i11;
        int i12 = 0;
        int i13 = 0;
        int i14 = 1048575;
        while (i13 < this.f54636f) {
            int i15 = this.f54635e[i13];
            int[] iArr = this.f54631a;
            int i16 = iArr[i15];
            int iM20617q = m20617q(i15);
            int i17 = iArr[i15 + 2];
            int i18 = i17 & 1048575;
            int i19 = 1 << (i17 >>> 20);
            if (i18 != i14) {
                if (i18 != 1048575) {
                    i12 = f54630j.getInt(obj, i18);
                }
                i11 = i12;
                i10 = i18;
            } else {
                int i20 = i12;
                i10 = i14;
                i11 = i20;
            }
            if ((268435456 & iM20617q) == 0 || m20619w(obj, i15, i10, i11, i19)) {
                int iM20599r = m20599r(iM20617q);
                if (iM20599r != 9 && iM20599r != 17) {
                    if (iM20599r != 27) {
                        if (iM20599r == 60 || iM20599r == 68) {
                            if (!m20613k(i16, i15, obj) || m20616p(i15).mo20609g(C16770i.m20561i(iM20617q & 1048575, obj))) {
                            }
                        } else if (iM20599r != 49) {
                            if (iM20599r == 50 && !((C16733d7) C16770i.m20561i(iM20617q & 1048575, obj)).isEmpty()) {
                                int i21 = i15 / 3;
                                throw null;
                            }
                        }
                        i13++;
                        i14 = i10;
                        i12 = i11;
                    }
                    List list = (List) C16770i.m20561i(iM20617q & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        InterfaceC16859r7 interfaceC16859r7M20616p = m20616p(i15);
                        for (int i22 = 0; i22 < list.size(); i22++) {
                            if (interfaceC16859r7M20616p.mo20609g(list.get(i22))) {
                            }
                        }
                    }
                    i13++;
                    i14 = i10;
                    i12 = i11;
                } else if (!m20619w(obj, i15, i10, i11, i19) || m20616p(i15).mo20609g(C16770i.m20561i(iM20617q & 1048575, obj))) {
                    i13++;
                    i14 = i10;
                    i12 = i11;
                }
            }
            return false;
        }
        if (this.f54634d) {
            ((AbstractC16562I6) obj).zzb.m20377c();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0072  */
    /* JADX WARN: Code duplicated, block: B:44:0x007f A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.cast.InterfaceC16859r7
    /* JADX INFO: renamed from: h */
    public final void mo20610h(Object obj) {
        if (!m20600s(obj)) {
            return;
        }
        if (obj instanceof AbstractC16578K6) {
            AbstractC16578K6 abstractC16578K6 = (AbstractC16578K6) obj;
            abstractC16578K6.m20421g();
            abstractC16578K6.zza = 0;
            abstractC16578K6.m20424n();
        }
        int i10 = 0;
        while (true) {
            int[] iArr = this.f54631a;
            if (i10 >= iArr.length) {
                this.f54637g.getClass();
                C16725d c16725d = ((AbstractC16578K6) obj).zzc;
                if (c16725d.f54538d) {
                    c16725d.f54538d = false;
                }
                if (this.f54634d) {
                    this.f54638h.getClass();
                    ((AbstractC16562I6) obj).zzb.m20375a();
                    return;
                }
                return;
            }
            int iM20617q = m20617q(i10);
            int i11 = 1048575 & iM20617q;
            int iM20599r = m20599r(iM20617q);
            long j10 = i11;
            if (iM20599r != 9) {
                if (iM20599r != 60 && iM20599r != 68) {
                    switch (iM20599r) {
                        case 17:
                            if (m20611i(i10, obj)) {
                                m20616p(i10).mo20610h(f54630j.getObject(obj, j10));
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
                            ((InterfaceC16618P6) C16770i.m20561i(j10, obj)).mo20452b();
                            break;
                        case 50:
                            Unsafe unsafe = f54630j;
                            Object object = unsafe.getObject(obj, j10);
                            if (object != null) {
                                ((C16733d7) object).f54555a = false;
                                unsafe.putObject(obj, j10, object);
                            }
                            break;
                    }
                } else if (m20613k(iArr[i10], i10, obj)) {
                    m20616p(i10).mo20610h(f54630j.getObject(obj, j10));
                }
            } else if (m20611i(i10, obj)) {
                m20616p(i10).mo20610h(f54630j.getObject(obj, j10));
            }
            i10 += 3;
        }
    }

    /* JADX INFO: renamed from: i */
    public final boolean m20611i(int i10, Object obj) {
        int i11 = this.f54631a[i10 + 2];
        long j10 = i11 & 1048575;
        if (j10 == 1048575) {
            int iM20617q = m20617q(i10);
            long j11 = iM20617q & 1048575;
            switch (m20599r(iM20617q)) {
                case 0:
                    if (Double.doubleToRawLongBits(C16770i.f54591c.mo20528f(j11, obj)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(C16770i.f54591c.mo20526d(j11, obj)) == 0) {
                        return false;
                    }
                    break;
                case 2:
                    if (C16770i.m20559g(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (C16770i.m20559g(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (C16770i.m20557e(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (C16770i.m20559g(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 6:
                    if (C16770i.m20557e(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 7:
                    return C16770i.f54591c.mo20524b(j11, obj);
                case 8:
                    Object objM20561i = C16770i.m20561i(j11, obj);
                    if (objM20561i instanceof String) {
                        if (((String) objM20561i).isEmpty()) {
                            return false;
                        }
                    } else {
                        if (!(objM20561i instanceof AbstractC16867s6)) {
                            throw new IllegalArgumentException();
                        }
                        if (AbstractC16867s6.f54726b.equals(objM20561i)) {
                            return false;
                        }
                    }
                case 9:
                    if (C16770i.m20561i(j11, obj) == null) {
                        return false;
                    }
                    break;
                case 10:
                    if (AbstractC16867s6.f54726b.equals(C16770i.m20561i(j11, obj))) {
                        return false;
                    }
                    break;
                case 11:
                    if (C16770i.m20557e(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (C16770i.m20557e(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (C16770i.m20557e(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (C16770i.m20559g(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (C16770i.m20557e(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (C16770i.m20559g(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (C16770i.m20561i(j11, obj) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i11 >>> 20)) & C16770i.m20557e(j10, obj)) == 0) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: j */
    public final void m20612j(int i10, Object obj) {
        int i11 = this.f54631a[i10 + 2];
        long j10 = 1048575 & i11;
        if (j10 == 1048575) {
            return;
        }
        C16770i.m20558f((1 << (i11 >>> 20)) | C16770i.m20557e(j10, obj), j10, obj);
    }

    /* JADX INFO: renamed from: k */
    public final boolean m20613k(int i10, int i11, Object obj) {
        return C16770i.m20557e((long) (this.f54631a[i11 + 2] & 1048575), obj) == i10;
    }

    /* JADX INFO: renamed from: n */
    public final void m20614n(Object obj, int i10, Object obj2) {
        if (m20611i(i10, obj2)) {
            int iM20617q = m20617q(i10) & 1048575;
            Unsafe unsafe = f54630j;
            long j10 = iM20617q;
            Object object = unsafe.getObject(obj2, j10);
            if (object == null) {
                int i11 = this.f54631a[i10];
                String string = obj2.toString();
                StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 38 + string.length());
                sb2.append("Source subfield ");
                sb2.append(i11);
                sb2.append(" is present but null: ");
                sb2.append(string);
                throw new IllegalStateException(sb2.toString());
            }
            InterfaceC16859r7 interfaceC16859r7M20616p = m20616p(i10);
            if (!m20611i(i10, obj)) {
                if (m20600s(object)) {
                    AbstractC16578K6 abstractC16578K6Mo20603a = interfaceC16859r7M20616p.mo20603a();
                    interfaceC16859r7M20616p.mo20605c(abstractC16578K6Mo20603a, object);
                    unsafe.putObject(obj, j10, abstractC16578K6Mo20603a);
                } else {
                    unsafe.putObject(obj, j10, object);
                }
                m20612j(i10, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j10);
            if (!m20600s(object2)) {
                AbstractC16578K6 abstractC16578K6Mo20603a2 = interfaceC16859r7M20616p.mo20603a();
                interfaceC16859r7M20616p.mo20605c(abstractC16578K6Mo20603a2, object2);
                unsafe.putObject(obj, j10, abstractC16578K6Mo20603a2);
                object2 = abstractC16578K6Mo20603a2;
            }
            interfaceC16859r7M20616p.mo20605c(object2, object);
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m20615o(Object obj, int i10, Object obj2) {
        int[] iArr = this.f54631a;
        int i11 = iArr[i10];
        if (m20613k(i11, i10, obj2)) {
            int iM20617q = m20617q(i10) & 1048575;
            Unsafe unsafe = f54630j;
            long j10 = iM20617q;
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
            InterfaceC16859r7 interfaceC16859r7M20616p = m20616p(i10);
            if (!m20613k(i11, i10, obj)) {
                if (m20600s(object)) {
                    AbstractC16578K6 abstractC16578K6Mo20603a = interfaceC16859r7M20616p.mo20603a();
                    interfaceC16859r7M20616p.mo20605c(abstractC16578K6Mo20603a, object);
                    unsafe.putObject(obj, j10, abstractC16578K6Mo20603a);
                } else {
                    unsafe.putObject(obj, j10, object);
                }
                C16770i.m20558f(i11, iArr[i10 + 2] & 1048575, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j10);
            if (!m20600s(object2)) {
                AbstractC16578K6 abstractC16578K6Mo20603a2 = interfaceC16859r7M20616p.mo20603a();
                interfaceC16859r7M20616p.mo20605c(abstractC16578K6Mo20603a2, object2);
                unsafe.putObject(obj, j10, abstractC16578K6Mo20603a2);
                object2 = abstractC16578K6Mo20603a2;
            }
            interfaceC16859r7M20616p.mo20605c(object2, object);
        }
    }

    /* JADX INFO: renamed from: p */
    public final InterfaceC16859r7 m20616p(int i10) {
        int i11 = i10 / 3;
        int i12 = i11 + i11;
        Object[] objArr = this.f54632b;
        InterfaceC16859r7 interfaceC16859r7 = (InterfaceC16859r7) objArr[i12];
        if (interfaceC16859r7 != null) {
            return interfaceC16859r7;
        }
        InterfaceC16859r7 interfaceC16859r7M20632a = C16832o7.f54673c.m20632a((Class) objArr[i12 + 1]);
        objArr[i12] = interfaceC16859r7M20632a;
        return interfaceC16859r7M20632a;
    }

    /* JADX INFO: renamed from: q */
    public final int m20617q(int i10) {
        return this.f54631a[i10 + 1];
    }

    /* JADX INFO: renamed from: v */
    public final boolean m20618v(AbstractC16578K6 abstractC16578K6, AbstractC16578K6 abstractC16578K7, int i10) {
        return m20611i(i10, abstractC16578K6) == m20611i(i10, abstractC16578K7);
    }

    /* JADX INFO: renamed from: w */
    public final boolean m20619w(Object obj, int i10, int i11, int i12, int i13) {
        if (i11 == 1048575) {
            return m20611i(i10, obj);
        }
        return (i12 & i13) != 0;
    }
}
