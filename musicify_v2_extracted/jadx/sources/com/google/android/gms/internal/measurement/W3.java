package com.google.android.gms.internal.measurement;

import J3.C1342i;
import com.google.android.exoplayer2.util.Log;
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
public final class W3<T> implements InterfaceC4599f4<T> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f53635k = new int[0];
    public static final Unsafe l = C4676q4.e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f53636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f53637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f53638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f53639d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final T3 f53640e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f53641f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f53642g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f53643h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f53644i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C4633k3 f53645j;

    public W3(int[] iArr, Object[] objArr, int i10, int i11, T3 t9, int[] iArr2, int i12, int i13, C4633k3 c4633k3) {
        this.f53636a = iArr;
        this.f53637b = objArr;
        this.f53638c = i10;
        this.f53639d = i11;
        boolean z10 = t9 instanceof AbstractC4695t3;
        this.f53641f = c4633k3 != null && (t9 instanceof AbstractC4695t3.d);
        this.f53642g = iArr2;
        this.f53643h = i12;
        this.f53644i = i13;
        this.f53645j = c4633k3;
        this.f53640e = t9;
    }

    public static long B(long j10, Object obj) {
        return ((Long) C4676q4.j(j10, obj)).longValue();
    }

    public static boolean F(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC4695t3) {
            return ((AbstractC4695t3) obj).s();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:124:0x026f  */
    /* JADX WARN: Code duplicated, block: B:126:0x0274  */
    /* JADX WARN: Code duplicated, block: B:129:0x028c  */
    /* JADX WARN: Code duplicated, block: B:130:0x028f  */
    /* JADX WARN: Code duplicated, block: B:167:0x034c  */
    /* JADX WARN: Code duplicated, block: B:182:0x039a  */
    /* JADX WARN: Code duplicated, block: B:185:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:189:0x03b7  */
    public static W3 l(S3 s10, C4633k3 c4633k3) {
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
        int i29;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i30;
        int i31;
        int i32;
        Field fieldO;
        int i33;
        char cCharAt9;
        int i34;
        int i35;
        int i36;
        int i37;
        Object obj;
        Field fieldO2;
        int i38;
        Object obj2;
        Field fieldO3;
        int i39;
        char cCharAt10;
        int i40;
        int i41;
        char cCharAt11;
        int i42;
        char cCharAt12;
        int i43;
        char cCharAt13;
        if (!(s10 instanceof C4592e4)) {
            throw new NoSuchMethodError();
        }
        C4592e4 c4592e4 = (C4592e4) s10;
        String str = c4592e4.f53729b;
        int length = str.length();
        char c10 = 55296;
        if (str.charAt(0) >= 55296) {
            int i44 = 1;
            while (true) {
                i10 = i44 + 1;
                if (str.charAt(i44) < 55296) {
                    break;
                }
                i44 = i10;
            }
        } else {
            i10 = 1;
        }
        int i45 = i10 + 1;
        int iCharAt2 = str.charAt(i10);
        if (iCharAt2 >= 55296) {
            int i46 = iCharAt2 & 8191;
            int i47 = 13;
            while (true) {
                i43 = i45 + 1;
                cCharAt13 = str.charAt(i45);
                if (cCharAt13 < 55296) {
                    break;
                }
                i46 |= (cCharAt13 & 8191) << i47;
                i47 += 13;
                i45 = i43;
            }
            iCharAt2 = i46 | (cCharAt13 << i47);
            i45 = i43;
        }
        if (iCharAt2 == 0) {
            i12 = 0;
            i15 = 0;
            iCharAt = 0;
            i11 = 0;
            i14 = 0;
            i16 = 0;
            iArr = f53635k;
            i13 = 0;
        } else {
            int i48 = i45 + 1;
            int iCharAt3 = str.charAt(i45);
            if (iCharAt3 >= 55296) {
                int i49 = iCharAt3 & 8191;
                int i50 = 13;
                while (true) {
                    i24 = i48 + 1;
                    cCharAt8 = str.charAt(i48);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i49 |= (cCharAt8 & 8191) << i50;
                    i50 += 13;
                    i48 = i24;
                }
                iCharAt3 = i49 | (cCharAt8 << i50);
                i48 = i24;
            }
            int i51 = i48 + 1;
            int iCharAt4 = str.charAt(i48);
            if (iCharAt4 >= 55296) {
                int i52 = iCharAt4 & 8191;
                int i53 = 13;
                while (true) {
                    i23 = i51 + 1;
                    cCharAt7 = str.charAt(i51);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i52 |= (cCharAt7 & 8191) << i53;
                    i53 += 13;
                    i51 = i23;
                }
                iCharAt4 = i52 | (cCharAt7 << i53);
                i51 = i23;
            }
            int i54 = i51 + 1;
            int iCharAt5 = str.charAt(i51);
            if (iCharAt5 >= 55296) {
                int i55 = iCharAt5 & 8191;
                int i56 = 13;
                while (true) {
                    i22 = i54 + 1;
                    cCharAt6 = str.charAt(i54);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i55 |= (cCharAt6 & 8191) << i56;
                    i56 += 13;
                    i54 = i22;
                }
                iCharAt5 = i55 | (cCharAt6 << i56);
                i54 = i22;
            }
            int i57 = i54 + 1;
            int iCharAt6 = str.charAt(i54);
            if (iCharAt6 >= 55296) {
                int i58 = iCharAt6 & 8191;
                int i59 = 13;
                while (true) {
                    i21 = i57 + 1;
                    cCharAt5 = str.charAt(i57);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i58 |= (cCharAt5 & 8191) << i59;
                    i59 += 13;
                    i57 = i21;
                }
                iCharAt6 = i58 | (cCharAt5 << i59);
                i57 = i21;
            }
            int i60 = i57 + 1;
            iCharAt = str.charAt(i57);
            if (iCharAt >= 55296) {
                int i61 = iCharAt & 8191;
                int i62 = 13;
                while (true) {
                    i20 = i60 + 1;
                    cCharAt4 = str.charAt(i60);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i61 |= (cCharAt4 & 8191) << i62;
                    i62 += 13;
                    i60 = i20;
                }
                iCharAt = i61 | (cCharAt4 << i62);
                i60 = i20;
            }
            int i63 = i60 + 1;
            int iCharAt7 = str.charAt(i60);
            if (iCharAt7 >= 55296) {
                int i64 = iCharAt7 & 8191;
                int i65 = 13;
                while (true) {
                    i19 = i63 + 1;
                    cCharAt3 = str.charAt(i63);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i64 |= (cCharAt3 & 8191) << i65;
                    i65 += 13;
                    i63 = i19;
                }
                iCharAt7 = i64 | (cCharAt3 << i65);
                i63 = i19;
            }
            int i66 = i63 + 1;
            int iCharAt8 = str.charAt(i63);
            if (iCharAt8 >= 55296) {
                int i67 = iCharAt8 & 8191;
                int i68 = 13;
                while (true) {
                    i18 = i66 + 1;
                    cCharAt2 = str.charAt(i66);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i67 |= (cCharAt2 & 8191) << i68;
                    i68 += 13;
                    i66 = i18;
                }
                iCharAt8 = i67 | (cCharAt2 << i68);
                i66 = i18;
            }
            int i69 = i66 + 1;
            int iCharAt9 = str.charAt(i66);
            if (iCharAt9 >= 55296) {
                int i70 = iCharAt9 & 8191;
                int i71 = 13;
                while (true) {
                    i17 = i69 + 1;
                    cCharAt = str.charAt(i69);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i70 |= (cCharAt & 8191) << i71;
                    i71 += 13;
                    i69 = i17;
                }
                iCharAt9 = i70 | (cCharAt << i71);
                i69 = i17;
            }
            int[] iArr2 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            int i72 = (iCharAt3 << 1) + iCharAt4;
            int i73 = iCharAt7;
            i11 = iCharAt5;
            i12 = i73;
            i13 = iCharAt3;
            i45 = i69;
            iArr = iArr2;
            i14 = iCharAt6;
            i15 = i72;
            i16 = iCharAt9;
        }
        Unsafe unsafe = l;
        Class<?> cls = c4592e4.f53728a.getClass();
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr = new Object[iCharAt << 1];
        int i74 = i16 + i12;
        int i75 = i74;
        int i76 = i16;
        int i77 = 0;
        int i78 = 0;
        while (i45 < length) {
            int i79 = i45 + 1;
            int iCharAt10 = str.charAt(i45);
            if (iCharAt10 >= c10) {
                int i80 = iCharAt10 & 8191;
                int i81 = i79;
                int i82 = 13;
                while (true) {
                    i42 = i81 + 1;
                    cCharAt12 = str.charAt(i81);
                    if (cCharAt12 < c10) {
                        break;
                    }
                    i80 |= (cCharAt12 & 8191) << i82;
                    i82 += 13;
                    i81 = i42;
                }
                iCharAt10 = i80 | (cCharAt12 << i82);
                i25 = i42;
            } else {
                i25 = i79;
            }
            int i83 = i25 + 1;
            int iCharAt11 = str.charAt(i25);
            if (iCharAt11 >= c10) {
                int i84 = iCharAt11 & 8191;
                int i85 = i83;
                int i86 = 13;
                while (true) {
                    i41 = i85 + 1;
                    cCharAt11 = str.charAt(i85);
                    i26 = length;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i84 |= (cCharAt11 & 8191) << i86;
                    i86 += 13;
                    i85 = i41;
                    length = i26;
                }
                iCharAt11 = i84 | (cCharAt11 << i86);
                i27 = i41;
            } else {
                i26 = length;
                i27 = i83;
            }
            int i87 = iCharAt11 & 255;
            int i88 = iCharAt10;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i78] = i77;
                i78++;
            }
            Object[] objArr2 = c4592e4.f53730c;
            if (i87 >= 51) {
                int i89 = i27 + 1;
                int iCharAt12 = str.charAt(i27);
                if (iCharAt12 >= 55296) {
                    int i90 = iCharAt12 & 8191;
                    int i91 = i89;
                    int i92 = 13;
                    while (true) {
                        i39 = i91 + 1;
                        cCharAt10 = str.charAt(i91);
                        i40 = i90;
                        if (cCharAt10 < 55296) {
                            break;
                        }
                        i90 = i40 | ((cCharAt10 & 8191) << i92);
                        i92 += 13;
                        i91 = i39;
                    }
                    iCharAt12 = i40 | (cCharAt10 << i92);
                    i35 = i39;
                } else {
                    i35 = i89;
                }
                int i93 = iCharAt12;
                int i94 = i87 - 51;
                int i95 = i35;
                if (i94 == 9 || i94 == 17) {
                    i36 = i15 + 1;
                    objArr[((i77 / 3) << 1) + 1] = objArr2[i15];
                } else {
                    if (i94 == 12 && (c4592e4.b().equals(EnumC4564a4.zza) || (iCharAt11 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0)) {
                        i36 = i15 + 1;
                        objArr[((i77 / 3) << 1) + 1] = objArr2[i15];
                    }
                    i37 = i93 << 1;
                    obj = objArr2[i37];
                    if (obj instanceof Field) {
                        fieldO2 = (Field) obj;
                    } else {
                        fieldO2 = o(cls, (String) obj);
                        objArr2[i37] = fieldO2;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldO2);
                    i38 = i37 + 1;
                    obj2 = objArr2[i38];
                    if (obj2 instanceof Field) {
                        fieldO3 = (Field) obj2;
                    } else {
                        fieldO3 = o(cls, (String) obj2);
                        objArr2[i38] = fieldO3;
                    }
                    str = str;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldO3);
                    i28 = i13;
                    i32 = iObjectFieldOffset3;
                    i30 = i95;
                    i31 = 0;
                }
                i15 = i36;
                i37 = i93 << 1;
                obj = objArr2[i37];
                if (obj instanceof Field) {
                    fieldO2 = (Field) obj;
                } else {
                    fieldO2 = o(cls, (String) obj);
                    objArr2[i37] = fieldO2;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldO2);
                i38 = i37 + 1;
                obj2 = objArr2[i38];
                if (obj2 instanceof Field) {
                    fieldO3 = (Field) obj2;
                } else {
                    fieldO3 = o(cls, (String) obj2);
                    objArr2[i38] = fieldO3;
                }
                str = str;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldO3);
                i28 = i13;
                i32 = iObjectFieldOffset4;
                i30 = i95;
                i31 = 0;
            } else {
                int i96 = i15 + 1;
                Field fieldO4 = o(cls, (String) objArr2[i15]);
                if (i87 == 9 || i87 == 17) {
                    i28 = i13;
                    objArr[((i77 / 3) << 1) + 1] = fieldO4.getType();
                } else {
                    if (i87 == 27 || i87 == 49) {
                        i28 = i13;
                        i34 = i15 + 2;
                        objArr[((i77 / 3) << 1) + 1] = objArr2[i96];
                    } else if (i87 == 12 || i87 == 30 || i87 == 44) {
                        i28 = i13;
                        if (c4592e4.b() == EnumC4564a4.zza || (iCharAt11 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
                            i34 = i15 + 2;
                            objArr[((i77 / 3) << 1) + 1] = objArr2[i96];
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO4);
                        if ((iCharAt11 & 4096) != 0 || i87 > 17) {
                            iObjectFieldOffset2 = 1048575;
                            i30 = i27;
                            i31 = 0;
                        } else {
                            i30 = i27 + 1;
                            int iCharAt13 = str.charAt(i27);
                            if (iCharAt13 >= 55296) {
                                int i97 = iCharAt13 & 8191;
                                int i98 = 13;
                                while (true) {
                                    i33 = i30 + 1;
                                    cCharAt9 = str.charAt(i30);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i97 |= (cCharAt9 & 8191) << i98;
                                    i98 += 13;
                                    i30 = i33;
                                }
                                iCharAt13 = i97 | (cCharAt9 << i98);
                                i30 = i33;
                            }
                            int i99 = (iCharAt13 / 32) + (i28 << 1);
                            Object obj3 = objArr2[i99];
                            if (obj3 instanceof Field) {
                                fieldO = (Field) obj3;
                            } else {
                                fieldO = o(cls, (String) obj3);
                                objArr2[i99] = fieldO;
                            }
                            int i100 = iCharAt13;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldO);
                            i31 = i100 % 32;
                        }
                        if (i87 >= 18 || i87 > 49) {
                            i32 = iObjectFieldOffset;
                        } else {
                            iArr[i75] = iObjectFieldOffset;
                            i32 = iObjectFieldOffset;
                            i75++;
                        }
                        i15 = i29;
                    } else {
                        if (i87 == 50) {
                            int i101 = i76 + 1;
                            iArr[i76] = i77;
                            int i102 = (i77 / 3) << 1;
                            int i103 = i15 + 2;
                            objArr[i102] = objArr2[i96];
                            if ((iCharAt11 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
                                objArr[i102 + 1] = objArr2[i103];
                                i28 = i13;
                                i76 = i101;
                                i29 = i15 + 3;
                            } else {
                                i28 = i13;
                                i29 = i103;
                                i76 = i101;
                            }
                        } else {
                            i28 = i13;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO4);
                        if ((iCharAt11 & 4096) != 0) {
                            iObjectFieldOffset2 = 1048575;
                            i30 = i27;
                            i31 = 0;
                        } else {
                            iObjectFieldOffset2 = 1048575;
                            i30 = i27;
                            i31 = 0;
                        }
                        if (i87 >= 18) {
                            i32 = iObjectFieldOffset;
                        } else {
                            i32 = iObjectFieldOffset;
                        }
                        i15 = i29;
                    }
                    i29 = i34;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO4);
                    if ((iCharAt11 & 4096) != 0) {
                        iObjectFieldOffset2 = 1048575;
                        i30 = i27;
                        i31 = 0;
                    } else {
                        iObjectFieldOffset2 = 1048575;
                        i30 = i27;
                        i31 = 0;
                    }
                    if (i87 >= 18) {
                        i32 = iObjectFieldOffset;
                    } else {
                        i32 = iObjectFieldOffset;
                    }
                    i15 = i29;
                }
                i29 = i96;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO4);
                if ((iCharAt11 & 4096) != 0) {
                    iObjectFieldOffset2 = 1048575;
                    i30 = i27;
                    i31 = 0;
                } else {
                    iObjectFieldOffset2 = 1048575;
                    i30 = i27;
                    i31 = 0;
                }
                if (i87 >= 18) {
                    i32 = iObjectFieldOffset;
                } else {
                    i32 = iObjectFieldOffset;
                }
                i15 = i29;
            }
            int i104 = i77 + 1;
            iArr3[i77] = i88;
            int i105 = i77 + 2;
            int i106 = i31;
            iArr3[i104] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? Integer.MIN_VALUE : 0) | (i87 << 20) | i32;
            i77 += 3;
            iArr3[i105] = (i106 << 20) | iObjectFieldOffset2;
            i45 = i30;
            length = i26;
            i13 = i28;
            str = str;
            iArr3 = iArr3;
            c10 = 55296;
        }
        return new W3(iArr3, objArr, i11, i14, c4592e4.f53728a, iArr, i16, i74, c4633k3);
    }

    public static Field o(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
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
            throw new RuntimeException(sbB.toString());
        }
    }

    public static int w(long j10, Object obj) {
        return ((Integer) C4676q4.j(j10, obj)).intValue();
    }

    public static C4662o4 x(Object obj) {
        AbstractC4695t3 abstractC4695t3 = (AbstractC4695t3) obj;
        C4662o4 c4662o4 = abstractC4695t3.zzb;
        if (c4662o4 != C4662o4.f53832f) {
            return c4662o4;
        }
        C4662o4 c4662o5 = new C4662o4();
        abstractC4695t3.zzb = c4662o5;
        return c4662o5;
    }

    public final boolean A(AbstractC4695t3 abstractC4695t3, AbstractC4695t3 abstractC4695t4, int i10) {
        return z(i10, abstractC4695t3) == z(i10, abstractC4695t4);
    }

    public final InterfaceC4723x3 C(int i10) {
        return (InterfaceC4723x3) this.f53637b[((i10 / 3) << 1) + 1];
    }

    public final InterfaceC4599f4 D(int i10) {
        int i11 = (i10 / 3) << 1;
        Object[] objArr = this.f53637b;
        InterfaceC4599f4 interfaceC4599f4 = (InterfaceC4599f4) objArr[i11];
        if (interfaceC4599f4 != null) {
            return interfaceC4599f4;
        }
        InterfaceC4599f4<T> interfaceC4599f4A = C4585d4.f53712c.a((Class) objArr[i11 + 1]);
        objArr[i11] = interfaceC4599f4A;
        return interfaceC4599f4A;
    }

    public final Object E(int i10) {
        return this.f53637b[(i10 / 3) << 1];
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4599f4
    public final AbstractC4695t3 a() {
        return (AbstractC4695t3) ((AbstractC4695t3) this.f53640e).l(4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.InterfaceC4599f4
    public final boolean b(T t9) {
        int i10;
        int i11;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        while (i14 < this.f53643h) {
            int i15 = this.f53642g[i14];
            int[] iArr = this.f53636a;
            int i16 = iArr[i15];
            int iV = v(i15);
            int i17 = iArr[i15 + 2];
            int i18 = i17 & 1048575;
            int i19 = 1 << (i17 >>> 20);
            if (i18 != i12) {
                if (i18 != 1048575) {
                    i13 = l.getInt(t9, i18);
                }
                i11 = i13;
                i10 = i18;
            } else {
                int i20 = i13;
                i10 = i12;
                i11 = i20;
            }
            if ((268435456 & iV) == 0 || s(t9, i15, i10, i11, i19)) {
                int i21 = (267386880 & iV) >>> 20;
                if (i21 != 9 && i21 != 17) {
                    if (i21 != 27) {
                        if (i21 == 60 || i21 == 68) {
                            if (!y(i16, i15, t9) || D(i15).b(C4676q4.j(iV & 1048575, t9))) {
                            }
                        } else if (i21 != 49) {
                            if (i21 == 50 && !((Q3) C4676q4.j(iV & 1048575, t9)).isEmpty()) {
                                throw new NoSuchMethodError();
                            }
                        }
                        i14++;
                        i12 = i10;
                        i13 = i11;
                    }
                    List list = (List) C4676q4.j(iV & 1048575, t9);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        InterfaceC4599f4 interfaceC4599f4D = D(i15);
                        for (int i22 = 0; i22 < list.size(); i22++) {
                            if (interfaceC4599f4D.b(list.get(i22))) {
                            }
                        }
                    }
                    i14++;
                    i12 = i10;
                    i13 = i11;
                } else if (!s(t9, i15, i10, i11, i19) || D(i15).b(C4676q4.j(iV & 1048575, t9))) {
                    i14++;
                    i12 = i10;
                    i13 = i11;
                }
            }
            return false;
        }
        if (this.f53641f) {
            this.f53645j.getClass();
            ((AbstractC4695t3.d) t9).zzc.f();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0070  */
    /* JADX WARN: Code duplicated, block: B:27:0x0076  */
    /* JADX WARN: Code duplicated, block: B:43:0x0083 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.InterfaceC4599f4
    public final void c(T t9) {
        if (F(t9)) {
            if (t9 instanceof AbstractC4695t3) {
                AbstractC4695t3 abstractC4695t3 = (AbstractC4695t3) t9;
                abstractC4695t3.h(Log.LOG_LEVEL_OFF);
                abstractC4695t3.zza = 0;
                abstractC4695t3.r();
            }
            int[] iArr = this.f53636a;
            int length = iArr.length;
            for (int i10 = 0; i10 < length; i10 += 3) {
                int iV = v(i10);
                long j10 = 1048575 & iV;
                int i11 = (iV & 267386880) >>> 20;
                if (i11 != 9) {
                    if (i11 != 60 && i11 != 68) {
                        switch (i11) {
                            case 17:
                                if (z(i10, t9)) {
                                    D(i10).c(l.getObject(t9, j10));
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
                                ((C3) C4676q4.j(j10, t9)).b();
                                break;
                            case 50:
                                Unsafe unsafe = l;
                                Object object = unsafe.getObject(t9, j10);
                                if (object != null) {
                                    ((Q3) object).f53585a = false;
                                    unsafe.putObject(t9, j10, object);
                                }
                                break;
                        }
                    } else if (y(iArr[i10], i10, t9)) {
                        D(i10).c(l.getObject(t9, j10));
                    }
                } else if (z(i10, t9)) {
                    D(i10).c(l.getObject(t9, j10));
                }
            }
            C4662o4 c4662o4 = ((AbstractC4695t3) t9).zzb;
            if (c4662o4.f53837e) {
                c4662o4.f53837e = false;
            }
            if (this.f53641f) {
                this.f53645j.getClass();
                ((AbstractC4695t3.d) t9).zzc.e();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00d8 A[PHI: r3
      0x00d8: PHI (r3v32 int) = (r3v10 int), (r3v33 int) binds: [B:83:0x01fd, B:41:0x00d6] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.gms.internal.measurement.InterfaceC4599f4
    public final int d(AbstractC4695t3 abstractC4695t3) {
        int i10;
        int iA;
        int i11;
        int[] iArr = this.f53636a;
        int length = iArr.length;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13 += 3) {
            int iV = v(i13);
            int i14 = iArr[i13];
            long j10 = 1048575 & iV;
            int i15 = 1237;
            int iHashCode = 37;
            switch ((iV & 267386880) >>> 20) {
                case 0:
                    i10 = i12 * 53;
                    iA = C4709v3.a(Double.doubleToLongBits(C4676q4.f53862c.a(j10, abstractC4695t3)));
                    i12 = iA + i10;
                    break;
                case 1:
                    i10 = i12 * 53;
                    iA = Float.floatToIntBits(C4676q4.f53862c.h(j10, abstractC4695t3));
                    i12 = iA + i10;
                    break;
                case 2:
                    i10 = i12 * 53;
                    iA = C4709v3.a(C4676q4.f53862c.k(j10, abstractC4695t3));
                    i12 = iA + i10;
                    break;
                case 3:
                    i10 = i12 * 53;
                    iA = C4709v3.a(C4676q4.f53862c.k(j10, abstractC4695t3));
                    i12 = iA + i10;
                    break;
                case 4:
                    i10 = i12 * 53;
                    iA = C4676q4.f53862c.j(j10, abstractC4695t3);
                    i12 = iA + i10;
                    break;
                case 5:
                    i10 = i12 * 53;
                    iA = C4709v3.a(C4676q4.f53862c.k(j10, abstractC4695t3));
                    i12 = iA + i10;
                    break;
                case 6:
                    i10 = i12 * 53;
                    iA = C4676q4.f53862c.j(j10, abstractC4695t3);
                    i12 = iA + i10;
                    break;
                case 7:
                    i11 = i12 * 53;
                    boolean zI = C4676q4.f53862c.i(j10, abstractC4695t3);
                    Charset charset = C4709v3.f53901a;
                    if (zI) {
                        i15 = 1231;
                    }
                    i12 = i15 + i11;
                    break;
                case 8:
                    i10 = i12 * 53;
                    iA = ((String) C4676q4.j(j10, abstractC4695t3)).hashCode();
                    i12 = iA + i10;
                    break;
                case 9:
                    Object objJ = C4676q4.j(j10, abstractC4695t3);
                    if (objJ != null) {
                        iHashCode = objJ.hashCode();
                    }
                    i12 = (i12 * 53) + iHashCode;
                    break;
                case 10:
                    i10 = i12 * 53;
                    iA = C4676q4.j(j10, abstractC4695t3).hashCode();
                    i12 = iA + i10;
                    break;
                case 11:
                    i10 = i12 * 53;
                    iA = C4676q4.f53862c.j(j10, abstractC4695t3);
                    i12 = iA + i10;
                    break;
                case 12:
                    i10 = i12 * 53;
                    iA = C4676q4.f53862c.j(j10, abstractC4695t3);
                    i12 = iA + i10;
                    break;
                case 13:
                    i10 = i12 * 53;
                    iA = C4676q4.f53862c.j(j10, abstractC4695t3);
                    i12 = iA + i10;
                    break;
                case 14:
                    i10 = i12 * 53;
                    iA = C4709v3.a(C4676q4.f53862c.k(j10, abstractC4695t3));
                    i12 = iA + i10;
                    break;
                case 15:
                    i10 = i12 * 53;
                    iA = C4676q4.f53862c.j(j10, abstractC4695t3);
                    i12 = iA + i10;
                    break;
                case 16:
                    i10 = i12 * 53;
                    iA = C4709v3.a(C4676q4.f53862c.k(j10, abstractC4695t3));
                    i12 = iA + i10;
                    break;
                case 17:
                    Object objJ2 = C4676q4.j(j10, abstractC4695t3);
                    if (objJ2 != null) {
                        iHashCode = objJ2.hashCode();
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
                    iA = C4676q4.j(j10, abstractC4695t3).hashCode();
                    i12 = iA + i10;
                    break;
                case 50:
                    i10 = i12 * 53;
                    iA = C4676q4.j(j10, abstractC4695t3).hashCode();
                    i12 = iA + i10;
                    break;
                case 51:
                    if (y(i14, i13, abstractC4695t3)) {
                        i10 = i12 * 53;
                        iA = C4709v3.a(Double.doubleToLongBits(((Double) C4676q4.j(j10, abstractC4695t3)).doubleValue()));
                        i12 = iA + i10;
                    }
                    break;
                case 52:
                    if (y(i14, i13, abstractC4695t3)) {
                        i10 = i12 * 53;
                        iA = Float.floatToIntBits(((Float) C4676q4.j(j10, abstractC4695t3)).floatValue());
                        i12 = iA + i10;
                    }
                    break;
                case 53:
                    if (y(i14, i13, abstractC4695t3)) {
                        i10 = i12 * 53;
                        iA = C4709v3.a(B(j10, abstractC4695t3));
                        i12 = iA + i10;
                    }
                    break;
                case 54:
                    if (y(i14, i13, abstractC4695t3)) {
                        i10 = i12 * 53;
                        iA = C4709v3.a(B(j10, abstractC4695t3));
                        i12 = iA + i10;
                    }
                    break;
                case 55:
                    if (y(i14, i13, abstractC4695t3)) {
                        i10 = i12 * 53;
                        iA = w(j10, abstractC4695t3);
                        i12 = iA + i10;
                    }
                    break;
                case 56:
                    if (y(i14, i13, abstractC4695t3)) {
                        i10 = i12 * 53;
                        iA = C4709v3.a(B(j10, abstractC4695t3));
                        i12 = iA + i10;
                    }
                    break;
                case 57:
                    if (y(i14, i13, abstractC4695t3)) {
                        i10 = i12 * 53;
                        iA = w(j10, abstractC4695t3);
                        i12 = iA + i10;
                    }
                    break;
                case 58:
                    if (y(i14, i13, abstractC4695t3)) {
                        i11 = i12 * 53;
                        boolean zBooleanValue = ((Boolean) C4676q4.j(j10, abstractC4695t3)).booleanValue();
                        Charset charset2 = C4709v3.f53901a;
                        if (zBooleanValue) {
                            i15 = 1231;
                        }
                        i12 = i15 + i11;
                    }
                    break;
                case 59:
                    if (y(i14, i13, abstractC4695t3)) {
                        i10 = i12 * 53;
                        iA = ((String) C4676q4.j(j10, abstractC4695t3)).hashCode();
                        i12 = iA + i10;
                    }
                    break;
                case 60:
                    if (y(i14, i13, abstractC4695t3)) {
                        i10 = i12 * 53;
                        iA = C4676q4.j(j10, abstractC4695t3).hashCode();
                        i12 = iA + i10;
                    }
                    break;
                case 61:
                    if (y(i14, i13, abstractC4695t3)) {
                        i10 = i12 * 53;
                        iA = C4676q4.j(j10, abstractC4695t3).hashCode();
                        i12 = iA + i10;
                    }
                    break;
                case 62:
                    if (y(i14, i13, abstractC4695t3)) {
                        i10 = i12 * 53;
                        iA = w(j10, abstractC4695t3);
                        i12 = iA + i10;
                    }
                    break;
                case 63:
                    if (y(i14, i13, abstractC4695t3)) {
                        i10 = i12 * 53;
                        iA = w(j10, abstractC4695t3);
                        i12 = iA + i10;
                    }
                    break;
                case 64:
                    if (y(i14, i13, abstractC4695t3)) {
                        i10 = i12 * 53;
                        iA = w(j10, abstractC4695t3);
                        i12 = iA + i10;
                    }
                    break;
                case 65:
                    if (y(i14, i13, abstractC4695t3)) {
                        i10 = i12 * 53;
                        iA = C4709v3.a(B(j10, abstractC4695t3));
                        i12 = iA + i10;
                    }
                    break;
                case 66:
                    if (y(i14, i13, abstractC4695t3)) {
                        i10 = i12 * 53;
                        iA = w(j10, abstractC4695t3);
                        i12 = iA + i10;
                    }
                    break;
                case 67:
                    if (y(i14, i13, abstractC4695t3)) {
                        i10 = i12 * 53;
                        iA = C4709v3.a(B(j10, abstractC4695t3));
                        i12 = iA + i10;
                    }
                    break;
                case 68:
                    if (y(i14, i13, abstractC4695t3)) {
                        i10 = i12 * 53;
                        iA = C4676q4.j(j10, abstractC4695t3).hashCode();
                        i12 = iA + i10;
                    }
                    break;
            }
        }
        int iHashCode2 = abstractC4695t3.zzb.hashCode() + (i12 * 53);
        if (!this.f53641f) {
            return iHashCode2;
        }
        this.f53645j.getClass();
        return ((AbstractC4695t3.d) abstractC4695t3).zzc.f53821a.hashCode() + (iHashCode2 * 53);
    }

    /* JADX WARN: Code duplicated, block: B:145:0x0384  */
    /* JADX WARN: Code duplicated, block: B:155:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:160:0x03ce  */
    @Override // com.google.android.gms.internal.measurement.InterfaceC4599f4
    public final int e(Q2 q2) {
        int i10;
        int iM1;
        int iK1;
        int iM2;
        int iK2;
        int iJ1;
        int iA;
        int size;
        int iM3;
        int size2;
        int iM4;
        int iL1;
        int size3;
        int iS;
        int iL2;
        int iL3;
        int i11;
        int i12;
        int size4;
        int iL4;
        int iM5;
        int iH1;
        int iM6;
        int iK3;
        int iM7;
        int iK4;
        W3<T> w10 = this;
        Unsafe unsafe = l;
        int i13 = 1048575;
        int i14 = 0;
        int i15 = 0;
        int iA2 = 0;
        int i16 = 1048575;
        while (true) {
            int[] iArr = w10.f53636a;
            if (i14 >= iArr.length) {
                int iA3 = ((AbstractC4695t3) q2).zzb.a() + iA2;
                if (w10.f53641f) {
                    w10.f53645j.getClass();
                    C4620i4 c4620i4 = ((AbstractC4695t3.d) q2).zzc.f53821a;
                    if (c4620i4.f53757b > 0) {
                        C4627j4 c4627j4B = c4620i4.b(0);
                        InterfaceC4661o3 interfaceC4661o3 = (InterfaceC4661o3) c4627j4B.f53789a;
                        Object obj = c4627j4B.f53790b;
                        interfaceC4661o3.b();
                        throw null;
                    }
                    Iterator<T> it = c4620i4.f().iterator();
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        InterfaceC4661o3 interfaceC4661o4 = (InterfaceC4661o3) entry.getKey();
                        entry.getValue();
                        interfaceC4661o4.b();
                        throw null;
                    }
                }
                return iA3;
            }
            int iV = w10.v(i14);
            int i17 = (267386880 & iV) >>> 20;
            int i18 = iArr[i14];
            int i19 = iArr[i14 + 2];
            int i20 = i19 & i13;
            if (i17 <= 17) {
                if (i20 != i16) {
                    i15 = i20 == i13 ? 0 : unsafe.getInt(q2, i20);
                    i16 = i20;
                }
                i10 = 1 << (i19 >>> 20);
            } else {
                i10 = 0;
            }
            long j10 = iV & i13;
            if (i17 >= EnumC4654n3.zza.a()) {
                EnumC4654n3.zzb.a();
            }
            switch (i17) {
                case 0:
                    if (w10.s(q2, i14, i16, i15, i10)) {
                        iA2 = C1342i.a(i18 << 3, 8, iA2);
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 1:
                    if (w10.s(q2, i14, i16, i15, i10)) {
                        iA2 = C1342i.a(i18 << 3, 4, iA2);
                    }
                    w10 = this;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 2:
                    if (w10.s(q2, i14, i16, i15, i10)) {
                        long j11 = unsafe.getLong(q2, j10);
                        iM1 = AbstractC4591e3.m1(i18 << 3);
                        iK1 = AbstractC4591e3.k1(j11);
                        iA2 += iK1 + iM1;
                    }
                    w10 = this;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 3:
                    if (w10.s(q2, i14, i16, i15, i10)) {
                        long j12 = unsafe.getLong(q2, j10);
                        iM1 = AbstractC4591e3.m1(i18 << 3);
                        iK1 = AbstractC4591e3.k1(j12);
                        iA2 += iK1 + iM1;
                    }
                    w10 = this;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 4:
                    if (w10.s(q2, i14, i16, i15, i10)) {
                        int i21 = unsafe.getInt(q2, j10);
                        iM2 = AbstractC4591e3.m1(i18 << 3);
                        iK2 = AbstractC4591e3.k1(i21);
                        iJ1 = iK2 + iM2;
                        iA2 += iJ1;
                    }
                    w10 = this;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 5:
                    if (w10.s(q2, i14, i16, i15, i10)) {
                        iA2 = C1342i.a(i18 << 3, 8, iA2);
                    }
                    w10 = this;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 6:
                    if (w10.s(q2, i14, i16, i15, i10)) {
                        iA2 = C1342i.a(i18 << 3, 4, iA2);
                    }
                    w10 = this;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 7:
                    if (w10.s(q2, i14, i16, i15, i10)) {
                        iA2 = C1342i.a(i18 << 3, 1, iA2);
                    }
                    w10 = this;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 8:
                    if (w10.s(q2, i14, i16, i15, i10)) {
                        Object object = unsafe.getObject(q2, j10);
                        if (object instanceof X2) {
                            iJ1 = AbstractC4591e3.j1(i18, (X2) object);
                        } else {
                            iM2 = AbstractC4591e3.m1(i18 << 3);
                            iK2 = AbstractC4591e3.i1((String) object);
                            iJ1 = iK2 + iM2;
                        }
                        iA2 += iJ1;
                    }
                    w10 = this;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 9:
                    if (w10.s(q2, i14, i16, i15, i10)) {
                        Object object2 = unsafe.getObject(q2, j10);
                        InterfaceC4599f4 interfaceC4599f4D = w10.D(i14);
                        if (object2 instanceof J3) {
                            int iM8 = AbstractC4591e3.m1(i18 << 3);
                            int iA4 = ((J3) object2).a();
                            iA = C1342i.a(iA4, iA4, iM8);
                        } else {
                            int iM9 = AbstractC4591e3.m1(i18 << 3);
                            int iD = ((Q2) ((T3) object2)).d(interfaceC4599f4D);
                            iA = C1342i.a(iD, iD, iM9);
                        }
                        iA2 += iA;
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 10:
                    if (w10.s(q2, i14, i16, i15, i10)) {
                        iJ1 = AbstractC4591e3.j1(i18, (X2) unsafe.getObject(q2, j10));
                        iA2 += iJ1;
                    }
                    w10 = this;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 11:
                    if (w10.s(q2, i14, i16, i15, i10)) {
                        iJ1 = AbstractC4591e3.n1(i18, unsafe.getInt(q2, j10));
                        iA2 += iJ1;
                    }
                    w10 = this;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 12:
                    if (w10.s(q2, i14, i16, i15, i10)) {
                        int i22 = unsafe.getInt(q2, j10);
                        iM2 = AbstractC4591e3.m1(i18 << 3);
                        iK2 = AbstractC4591e3.k1(i22);
                        iJ1 = iK2 + iM2;
                        iA2 += iJ1;
                    }
                    w10 = this;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 13:
                    if (w10.s(q2, i14, i16, i15, i10)) {
                        iA2 = C1342i.a(i18 << 3, 4, iA2);
                    }
                    w10 = this;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 14:
                    if (w10.s(q2, i14, i16, i15, i10)) {
                        iA2 = C1342i.a(i18 << 3, 8, iA2);
                    }
                    w10 = this;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 15:
                    if (w10.s(q2, i14, i16, i15, i10)) {
                        int i23 = unsafe.getInt(q2, j10);
                        iA2 = C1342i.a((i23 >> 31) ^ (i23 << 1), AbstractC4591e3.m1(i18 << 3), iA2);
                    }
                    w10 = this;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 16:
                    if (w10.s(q2, i14, i16, i15, i10)) {
                        long j13 = unsafe.getLong(q2, j10);
                        iM1 = AbstractC4591e3.m1(i18 << 3);
                        iK1 = AbstractC4591e3.k1((j13 >> 63) ^ (j13 << 1));
                        iA2 += iK1 + iM1;
                    }
                    w10 = this;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 17:
                    if (w10.s(q2, i14, i16, i15, i10)) {
                        iA = AbstractC4591e3.h1(i18, (T3) unsafe.getObject(q2, j10), w10.D(i14));
                        iA2 += iA;
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 18:
                    size = ((List) unsafe.getObject(q2, j10)).size();
                    if (size == 0) {
                        i12 = 0;
                    } else {
                        iM3 = AbstractC4591e3.m1(i18 << 3) + 8;
                        i12 = iM3 * size;
                    }
                    iA2 += i12;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 19:
                    size2 = ((List) unsafe.getObject(q2, j10)).size();
                    if (size2 == 0) {
                        i11 = 0;
                    } else {
                        iM4 = AbstractC4591e3.m1(i18 << 3) + 4;
                        i11 = iM4 * size2;
                    }
                    iA2 += i11;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(q2, j10);
                    if (list.size() == 0) {
                        iL1 = 0;
                    } else {
                        iL1 = (AbstractC4591e3.l1(i18) * list.size()) + C4613h4.k(list);
                    }
                    iA2 += iL1;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(q2, j10);
                    size3 = list2.size();
                    if (size3 == 0) {
                        iL1 = 0;
                    } else {
                        iS = C4613h4.s(list2);
                        iL2 = AbstractC4591e3.l1(i18);
                        iL1 = (iL2 * size3) + iS;
                    }
                    iA2 += iL1;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(q2, j10);
                    size3 = list3.size();
                    if (size3 == 0) {
                        iL1 = 0;
                    } else {
                        iS = C4613h4.i(list3);
                        iL2 = AbstractC4591e3.l1(i18);
                        iL1 = (iL2 * size3) + iS;
                    }
                    iA2 += iL1;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 23:
                    size = ((List) unsafe.getObject(q2, j10)).size();
                    if (size == 0) {
                        i12 = 0;
                    } else {
                        iM3 = AbstractC4591e3.m1(i18 << 3) + 8;
                        i12 = iM3 * size;
                    }
                    iA2 += i12;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 24:
                    size2 = ((List) unsafe.getObject(q2, j10)).size();
                    if (size2 == 0) {
                        i11 = 0;
                    } else {
                        iM4 = AbstractC4591e3.m1(i18 << 3) + 4;
                        i11 = iM4 * size2;
                    }
                    iA2 += i11;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 25:
                    int size5 = ((List) unsafe.getObject(q2, j10)).size();
                    iA2 += size5 == 0 ? 0 : (AbstractC4591e3.m1(i18 << 3) + 1) * size5;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 26:
                    List list4 = (List) unsafe.getObject(q2, j10);
                    int size6 = list4.size();
                    if (size6 == 0) {
                        iL1 = 0;
                    } else {
                        iL1 = AbstractC4591e3.l1(i18) * size6;
                        if (list4 instanceof I3) {
                            I3 i24 = (I3) list4;
                            for (int i25 = 0; i25 < size6; i25++) {
                                Object objA = i24.a();
                                if (objA instanceof X2) {
                                    int iR = ((X2) objA).r();
                                    iL1 = C1342i.a(iR, iR, iL1);
                                } else {
                                    iL1 = AbstractC4591e3.i1((String) objA) + iL1;
                                }
                            }
                        } else {
                            for (int i26 = 0; i26 < size6; i26++) {
                                Object obj2 = list4.get(i26);
                                if (obj2 instanceof X2) {
                                    int iR2 = ((X2) obj2).r();
                                    iL1 = C1342i.a(iR2, iR2, iL1);
                                } else {
                                    iL1 = AbstractC4591e3.i1((String) obj2) + iL1;
                                }
                            }
                        }
                    }
                    iA2 += iL1;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 27:
                    List list5 = (List) unsafe.getObject(q2, j10);
                    InterfaceC4599f4 interfaceC4599f4D2 = w10.D(i14);
                    int size7 = list5.size();
                    if (size7 == 0) {
                        iL3 = 0;
                    } else {
                        iL3 = AbstractC4591e3.l1(i18) * size7;
                        for (int i27 = 0; i27 < size7; i27++) {
                            Object obj3 = list5.get(i27);
                            if (obj3 instanceof J3) {
                                int iA5 = ((J3) obj3).a();
                                iL3 = AbstractC4591e3.m1(iA5) + iA5 + iL3;
                            } else {
                                int iD2 = ((Q2) ((T3) obj3)).d(interfaceC4599f4D2);
                                iL3 = C1342i.a(iD2, iD2, iL3);
                            }
                        }
                    }
                    iA2 += iL3;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 28:
                    List list6 = (List) unsafe.getObject(q2, j10);
                    int size8 = list6.size();
                    if (size8 == 0) {
                        iL1 = 0;
                    } else {
                        iL1 = AbstractC4591e3.l1(i18) * size8;
                        for (int i28 = 0; i28 < list6.size(); i28++) {
                            int iR3 = ((X2) list6.get(i28)).r();
                            iL1 = C1342i.a(iR3, iR3, iL1);
                        }
                    }
                    iA2 += iL1;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 29:
                    List list7 = (List) unsafe.getObject(q2, j10);
                    size3 = list7.size();
                    if (size3 == 0) {
                        iL1 = 0;
                    } else {
                        iS = C4613h4.q(list7);
                        iL2 = AbstractC4591e3.l1(i18);
                        iL1 = (iL2 * size3) + iS;
                    }
                    iA2 += iL1;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 30:
                    List list8 = (List) unsafe.getObject(q2, j10);
                    size3 = list8.size();
                    if (size3 == 0) {
                        iL1 = 0;
                    } else {
                        iS = C4613h4.e(list8);
                        iL2 = AbstractC4591e3.l1(i18);
                        iL1 = (iL2 * size3) + iS;
                    }
                    iA2 += iL1;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 31:
                    size2 = ((List) unsafe.getObject(q2, j10)).size();
                    if (size2 == 0) {
                        i11 = 0;
                    } else {
                        iM4 = AbstractC4591e3.m1(i18 << 3) + 4;
                        i11 = iM4 * size2;
                    }
                    iA2 += i11;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 32:
                    size = ((List) unsafe.getObject(q2, j10)).size();
                    if (size == 0) {
                        i12 = 0;
                    } else {
                        iM3 = AbstractC4591e3.m1(i18 << 3) + 8;
                        i12 = iM3 * size;
                    }
                    iA2 += i12;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 33:
                    List list9 = (List) unsafe.getObject(q2, j10);
                    size3 = list9.size();
                    if (size3 == 0) {
                        iL1 = 0;
                    } else {
                        iS = C4613h4.m(list9);
                        iL2 = AbstractC4591e3.l1(i18);
                        iL1 = (iL2 * size3) + iS;
                    }
                    iA2 += iL1;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 34:
                    List list10 = (List) unsafe.getObject(q2, j10);
                    size3 = list10.size();
                    if (size3 == 0) {
                        iL1 = 0;
                    } else {
                        iS = C4613h4.o(list10);
                        iL2 = AbstractC4591e3.l1(i18);
                        iL1 = (iL2 * size3) + iS;
                    }
                    iA2 += iL1;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 35:
                    size4 = ((List) unsafe.getObject(q2, j10)).size() << 3;
                    if (size4 > 0) {
                        iL4 = AbstractC4591e3.l1(i18);
                        iM5 = AbstractC4591e3.m1(size4);
                        i11 = iM5 + iL4 + size4;
                        iA2 += i11;
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 36:
                    size4 = ((List) unsafe.getObject(q2, j10)).size() << 2;
                    if (size4 > 0) {
                        iL4 = AbstractC4591e3.l1(i18);
                        iM5 = AbstractC4591e3.m1(size4);
                        i11 = iM5 + iL4 + size4;
                        iA2 += i11;
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 37:
                    size4 = C4613h4.k((List) unsafe.getObject(q2, j10));
                    if (size4 > 0) {
                        iL4 = AbstractC4591e3.l1(i18);
                        iM5 = AbstractC4591e3.m1(size4);
                        i11 = iM5 + iL4 + size4;
                        iA2 += i11;
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 38:
                    size4 = C4613h4.s((List) unsafe.getObject(q2, j10));
                    if (size4 > 0) {
                        iL4 = AbstractC4591e3.l1(i18);
                        iM5 = AbstractC4591e3.m1(size4);
                        i11 = iM5 + iL4 + size4;
                        iA2 += i11;
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 39:
                    size4 = C4613h4.i((List) unsafe.getObject(q2, j10));
                    if (size4 > 0) {
                        iL4 = AbstractC4591e3.l1(i18);
                        iM5 = AbstractC4591e3.m1(size4);
                        i11 = iM5 + iL4 + size4;
                        iA2 += i11;
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 40:
                    size4 = ((List) unsafe.getObject(q2, j10)).size() << 3;
                    if (size4 > 0) {
                        iL4 = AbstractC4591e3.l1(i18);
                        iM5 = AbstractC4591e3.m1(size4);
                        i11 = iM5 + iL4 + size4;
                        iA2 += i11;
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 41:
                    size4 = ((List) unsafe.getObject(q2, j10)).size() << 2;
                    if (size4 > 0) {
                        iL4 = AbstractC4591e3.l1(i18);
                        iM5 = AbstractC4591e3.m1(size4);
                        i11 = iM5 + iL4 + size4;
                        iA2 += i11;
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 42:
                    size4 = ((List) unsafe.getObject(q2, j10)).size();
                    if (size4 > 0) {
                        iL4 = AbstractC4591e3.l1(i18);
                        iM5 = AbstractC4591e3.m1(size4);
                        i11 = iM5 + iL4 + size4;
                        iA2 += i11;
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 43:
                    size4 = C4613h4.q((List) unsafe.getObject(q2, j10));
                    if (size4 > 0) {
                        iL4 = AbstractC4591e3.l1(i18);
                        iM5 = AbstractC4591e3.m1(size4);
                        i11 = iM5 + iL4 + size4;
                        iA2 += i11;
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 44:
                    size4 = C4613h4.e((List) unsafe.getObject(q2, j10));
                    if (size4 > 0) {
                        iL4 = AbstractC4591e3.l1(i18);
                        iM5 = AbstractC4591e3.m1(size4);
                        i11 = iM5 + iL4 + size4;
                        iA2 += i11;
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 45:
                    size4 = ((List) unsafe.getObject(q2, j10)).size() << 2;
                    if (size4 > 0) {
                        iL4 = AbstractC4591e3.l1(i18);
                        iM5 = AbstractC4591e3.m1(size4);
                        i11 = iM5 + iL4 + size4;
                        iA2 += i11;
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 46:
                    size4 = ((List) unsafe.getObject(q2, j10)).size() << 3;
                    if (size4 > 0) {
                        iL4 = AbstractC4591e3.l1(i18);
                        iM5 = AbstractC4591e3.m1(size4);
                        i11 = iM5 + iL4 + size4;
                        iA2 += i11;
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 47:
                    size4 = C4613h4.m((List) unsafe.getObject(q2, j10));
                    if (size4 > 0) {
                        iL4 = AbstractC4591e3.l1(i18);
                        iM5 = AbstractC4591e3.m1(size4);
                        i11 = iM5 + iL4 + size4;
                        iA2 += i11;
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 48:
                    size4 = C4613h4.o((List) unsafe.getObject(q2, j10));
                    if (size4 > 0) {
                        iL4 = AbstractC4591e3.l1(i18);
                        iM5 = AbstractC4591e3.m1(size4);
                        i11 = iM5 + iL4 + size4;
                        iA2 += i11;
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 49:
                    List list11 = (List) unsafe.getObject(q2, j10);
                    InterfaceC4599f4 interfaceC4599f4D3 = w10.D(i14);
                    int size9 = list11.size();
                    if (size9 == 0) {
                        iH1 = 0;
                    } else {
                        iH1 = 0;
                        for (int i29 = 0; i29 < size9; i29++) {
                            iH1 += AbstractC4591e3.h1(i18, (T3) list11.get(i29), interfaceC4599f4D3);
                        }
                    }
                    iA2 += iH1;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 50:
                    Q3 q10 = (Q3) unsafe.getObject(q2, j10);
                    if (q10.isEmpty()) {
                        continue;
                    } else {
                        Iterator it2 = q10.entrySet().iterator();
                        if (it2.hasNext()) {
                            Map.Entry entry2 = (Map.Entry) it2.next();
                            entry2.getKey();
                            entry2.getValue();
                            throw new NoSuchMethodError();
                        }
                    }
                    i14 += 3;
                    i13 = 1048575;
                case 51:
                    if (w10.y(i18, i14, q2)) {
                        iA2 = C1342i.a(i18 << 3, 8, iA2);
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 52:
                    if (w10.y(i18, i14, q2)) {
                        iA2 = C1342i.a(i18 << 3, 4, iA2);
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 53:
                    if (w10.y(i18, i14, q2)) {
                        long jB = B(j10, q2);
                        iM6 = AbstractC4591e3.m1(i18 << 3);
                        iK3 = AbstractC4591e3.k1(jB);
                        i12 = iK3 + iM6;
                        iA2 += i12;
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 54:
                    if (w10.y(i18, i14, q2)) {
                        long jB2 = B(j10, q2);
                        iM6 = AbstractC4591e3.m1(i18 << 3);
                        iK3 = AbstractC4591e3.k1(jB2);
                        i12 = iK3 + iM6;
                        iA2 += i12;
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 55:
                    if (w10.y(i18, i14, q2)) {
                        int iW = w(j10, q2);
                        iM7 = AbstractC4591e3.m1(i18 << 3);
                        iK4 = AbstractC4591e3.k1(iW);
                        iA = iK4 + iM7;
                        iA2 += iA;
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 56:
                    if (w10.y(i18, i14, q2)) {
                        iA2 = C1342i.a(i18 << 3, 8, iA2);
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 57:
                    if (w10.y(i18, i14, q2)) {
                        iA2 = C1342i.a(i18 << 3, 4, iA2);
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 58:
                    if (w10.y(i18, i14, q2)) {
                        iA2 = C1342i.a(i18 << 3, 1, iA2);
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 59:
                    if (w10.y(i18, i14, q2)) {
                        Object object3 = unsafe.getObject(q2, j10);
                        if (object3 instanceof X2) {
                            iA = AbstractC4591e3.j1(i18, (X2) object3);
                        } else {
                            iM7 = AbstractC4591e3.m1(i18 << 3);
                            iK4 = AbstractC4591e3.i1((String) object3);
                            iA = iK4 + iM7;
                        }
                        iA2 += iA;
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 60:
                    if (w10.y(i18, i14, q2)) {
                        Object object4 = unsafe.getObject(q2, j10);
                        InterfaceC4599f4 interfaceC4599f4D4 = w10.D(i14);
                        if (object4 instanceof J3) {
                            int iM10 = AbstractC4591e3.m1(i18 << 3);
                            int iA6 = ((J3) object4).a();
                            iA = C1342i.a(iA6, iA6, iM10);
                        } else {
                            int iM11 = AbstractC4591e3.m1(i18 << 3);
                            int iD3 = ((Q2) ((T3) object4)).d(interfaceC4599f4D4);
                            iA = C1342i.a(iD3, iD3, iM11);
                        }
                        iA2 += iA;
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 61:
                    if (w10.y(i18, i14, q2)) {
                        iA = AbstractC4591e3.j1(i18, (X2) unsafe.getObject(q2, j10));
                        iA2 += iA;
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 62:
                    if (w10.y(i18, i14, q2)) {
                        iA = AbstractC4591e3.n1(i18, w(j10, q2));
                        iA2 += iA;
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 63:
                    if (w10.y(i18, i14, q2)) {
                        int iW2 = w(j10, q2);
                        iM7 = AbstractC4591e3.m1(i18 << 3);
                        iK4 = AbstractC4591e3.k1(iW2);
                        iA = iK4 + iM7;
                        iA2 += iA;
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 64:
                    if (w10.y(i18, i14, q2)) {
                        iA2 = C1342i.a(i18 << 3, 4, iA2);
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 65:
                    if (w10.y(i18, i14, q2)) {
                        iA2 = C1342i.a(i18 << 3, 8, iA2);
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 66:
                    if (w10.y(i18, i14, q2)) {
                        int iW3 = w(j10, q2);
                        iA2 = C1342i.a((iW3 >> 31) ^ (iW3 << 1), AbstractC4591e3.m1(i18 << 3), iA2);
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 67:
                    if (w10.y(i18, i14, q2)) {
                        long jB3 = B(j10, q2);
                        iM6 = AbstractC4591e3.m1(i18 << 3);
                        iK3 = AbstractC4591e3.k1((jB3 >> 63) ^ (jB3 << 1));
                        i12 = iK3 + iM6;
                        iA2 += i12;
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 68:
                    if (w10.y(i18, i14, q2)) {
                        iA = AbstractC4591e3.h1(i18, (T3) unsafe.getObject(q2, j10), w10.D(i14));
                        iA2 += iA;
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                default:
                    i14 += 3;
                    i13 = 1048575;
                    break;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:8:0x002b  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.InterfaceC4599f4
    public final void f(T t9, D4 d10) throws IOException {
        Map.Entry entry;
        char c10;
        int i10;
        int i11;
        int i12;
        boolean z10;
        W3<T> w10 = this;
        d10.getClass();
        boolean z11 = w10.f53641f;
        C4633k3 c4633k3 = w10.f53645j;
        if (z11) {
            c4633k3.getClass();
            C4647m3<AbstractC4695t3.c> c4647m3 = ((AbstractC4695t3.d) t9).zzc;
            if (c4647m3.f53821a.isEmpty()) {
                entry = null;
            } else {
                entry = (Map.Entry) c4647m3.d().next();
            }
        } else {
            entry = null;
        }
        Map.Entry entry2 = entry;
        int[] iArr = w10.f53636a;
        int length = iArr.length;
        Unsafe unsafe = l;
        int i13 = 0;
        int i14 = 1048575;
        int i15 = 0;
        while (i13 < length) {
            int iV = w10.v(i13);
            int i16 = iArr[i13];
            int i17 = (267386880 & iV) >>> 20;
            if (i17 <= 17) {
                int i18 = iArr[i13 + 2];
                c10 = 1;
                int i19 = i18 & 1048575;
                if (i19 != i14) {
                    i15 = i19 == 1048575 ? 0 : unsafe.getInt(t9, i19);
                    i14 = i19;
                }
                i10 = 1 << (i18 >>> 20);
            } else {
                c10 = 1;
                i10 = 0;
            }
            if (entry2 != null) {
                c4633k3.getClass();
                throw new NoSuchMethodError();
            }
            long j10 = iV & 1048575;
            C4633k3 c4633k4 = c4633k3;
            switch (i17) {
                case 0:
                    if (w10.s(t9, i13, i14, i15, i10)) {
                        double dA = C4676q4.f53862c.a(j10, t9);
                        AbstractC4591e3.a aVar = ((C4605g3) d10).f53754a;
                        aVar.getClass();
                        aVar.u1(i16, Double.doubleToRawLongBits(dA));
                    }
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 1:
                    if (w10.s(t9, i13, i14, i15, i10)) {
                        float fH = C4676q4.f53862c.h(j10, t9);
                        AbstractC4591e3.a aVar2 = ((C4605g3) d10).f53754a;
                        aVar2.getClass();
                        aVar2.t1(i16, Float.floatToRawIntBits(fH));
                    }
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 2:
                    if (w10.s(t9, i13, i14, i15, i10)) {
                        ((C4605g3) d10).f53754a.C1(i16, unsafe.getLong(t9, j10));
                    }
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 3:
                    if (w10.s(t9, i13, i14, i15, i10)) {
                        ((C4605g3) d10).f53754a.C1(i16, unsafe.getLong(t9, j10));
                    }
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 4:
                    if (w10.s(t9, i13, i14, i15, i10)) {
                        ((C4605g3) d10).f53754a.B1(i16, unsafe.getInt(t9, j10));
                    }
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 5:
                    if (w10.s(t9, i13, i14, i15, i10)) {
                        ((C4605g3) d10).f53754a.u1(i16, unsafe.getLong(t9, j10));
                    }
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 6:
                    if (w10.s(t9, i13, i14, i15, i10)) {
                        ((C4605g3) d10).f53754a.t1(i16, unsafe.getInt(t9, j10));
                    }
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 7:
                    if (w10.s(t9, i13, i14, i15, i10)) {
                        ((C4605g3) d10).f53754a.x1(i16, C4676q4.f53862c.i(j10, t9));
                    }
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 8:
                    if (w10.s(t9, i13, i14, i15, i10)) {
                        Object object = unsafe.getObject(t9, j10);
                        if (object instanceof String) {
                            ((C4605g3) d10).f53754a.w1(i16, (String) object);
                        } else {
                            ((C4605g3) d10).f53754a.v1(i16, (X2) object);
                        }
                    }
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 9:
                    if (w10.s(t9, i13, i14, i15, i10)) {
                        Object object2 = unsafe.getObject(t9, j10);
                        InterfaceC4599f4 interfaceC4599f4D = w10.D(i13);
                        T3 t10 = (T3) object2;
                        AbstractC4591e3.a aVar3 = ((C4605g3) d10).f53754a;
                        aVar3.F1(i16, 2);
                        aVar3.E1(((Q2) t10).d(interfaceC4599f4D));
                        interfaceC4599f4D.f(t10, aVar3.f53724b);
                    }
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 10:
                    if (w10.s(t9, i13, i14, i15, i10)) {
                        ((C4605g3) d10).f53754a.v1(i16, (X2) unsafe.getObject(t9, j10));
                    }
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 11:
                    if (w10.s(t9, i13, i14, i15, i10)) {
                        ((C4605g3) d10).f53754a.G1(i16, unsafe.getInt(t9, j10));
                    }
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 12:
                    if (w10.s(t9, i13, i14, i15, i10)) {
                        ((C4605g3) d10).f53754a.B1(i16, unsafe.getInt(t9, j10));
                    }
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 13:
                    if (w10.s(t9, i13, i14, i15, i10)) {
                        ((C4605g3) d10).f53754a.t1(i16, unsafe.getInt(t9, j10));
                    }
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 14:
                    if (w10.s(t9, i13, i14, i15, i10)) {
                        ((C4605g3) d10).f53754a.u1(i16, unsafe.getLong(t9, j10));
                    }
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 15:
                    if (w10.s(t9, i13, i14, i15, i10)) {
                        int i20 = unsafe.getInt(t9, j10);
                        ((C4605g3) d10).f53754a.G1(i16, (i20 >> 31) ^ (i20 << 1));
                    }
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 16:
                    if (w10.s(t9, i13, i14, i15, i10)) {
                        long j11 = unsafe.getLong(t9, j10);
                        ((C4605g3) d10).f53754a.C1(i16, (j11 >> 63) ^ (j11 << 1));
                    }
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 17:
                    if (w10.s(t9, i13, i14, i15, i10)) {
                        ((C4605g3) d10).a(i16, unsafe.getObject(t9, j10), w10.D(i13));
                    }
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 18:
                    i11 = i13;
                    C4613h4.f(iArr[i11], (List) unsafe.getObject(t9, j10), d10, false);
                    i13 = i11;
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 19:
                    i11 = i13;
                    C4613h4.l(iArr[i11], (List) unsafe.getObject(t9, j10), d10, false);
                    i13 = i11;
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 20:
                    i11 = i13;
                    C4613h4.p(iArr[i11], (List) unsafe.getObject(t9, j10), d10, false);
                    i13 = i11;
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 21:
                    i11 = i13;
                    C4613h4.x(iArr[i11], (List) unsafe.getObject(t9, j10), d10, false);
                    i13 = i11;
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 22:
                    i11 = i13;
                    C4613h4.n(iArr[i11], (List) unsafe.getObject(t9, j10), d10, false);
                    i13 = i11;
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 23:
                    i11 = i13;
                    C4613h4.j(iArr[i11], (List) unsafe.getObject(t9, j10), d10, false);
                    i13 = i11;
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 24:
                    i11 = i13;
                    C4613h4.h(iArr[i11], (List) unsafe.getObject(t9, j10), d10, false);
                    i13 = i11;
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 25:
                    i11 = i13;
                    C4613h4.a(iArr[i11], (List) unsafe.getObject(t9, j10), d10, false);
                    i13 = i11;
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 26:
                    i12 = i13;
                    int i21 = iArr[i12];
                    List list = (List) unsafe.getObject(t9, j10);
                    if (list != null && !list.isEmpty()) {
                        boolean z12 = list instanceof I3;
                        AbstractC4591e3.a aVar4 = ((C4605g3) d10).f53754a;
                        if (z12) {
                            I3 i22 = (I3) list;
                            for (int i23 = 0; i23 < list.size(); i23++) {
                                Object objA = i22.a();
                                if (objA instanceof String) {
                                    aVar4.w1(i21, (String) objA);
                                } else {
                                    aVar4.v1(i21, (X2) objA);
                                }
                            }
                        } else {
                            for (int i24 = 0; i24 < list.size(); i24++) {
                                aVar4.w1(i21, (String) list.get(i24));
                            }
                        }
                    }
                    i13 = i12;
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 27:
                    int i25 = iArr[i13];
                    List list2 = (List) unsafe.getObject(t9, j10);
                    InterfaceC4599f4 interfaceC4599f4D2 = w10.D(i13);
                    if (list2 != null && !list2.isEmpty()) {
                        C4605g3 c4605g3 = (C4605g3) d10;
                        int i26 = 0;
                        while (i26 < list2.size()) {
                            T3 t11 = (T3) list2.get(i26);
                            AbstractC4591e3.a aVar5 = c4605g3.f53754a;
                            aVar5.F1(i25, 2);
                            aVar5.E1(((Q2) t11).d(interfaceC4599f4D2));
                            interfaceC4599f4D2.f(t11, aVar5.f53724b);
                            i26++;
                            i13 = i13;
                        }
                    }
                    i12 = i13;
                    i13 = i12;
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 28:
                    int i27 = iArr[i13];
                    List list3 = (List) unsafe.getObject(t9, j10);
                    if (list3 != null && !list3.isEmpty()) {
                        C4605g3 c4605g4 = (C4605g3) d10;
                        for (int i28 = 0; i28 < list3.size(); i28++) {
                            c4605g4.f53754a.v1(i27, (X2) list3.get(i28));
                        }
                    }
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 29:
                    z10 = false;
                    C4613h4.w(iArr[i13], (List) unsafe.getObject(t9, j10), d10, false);
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 30:
                    z10 = false;
                    C4613h4.g(iArr[i13], (List) unsafe.getObject(t9, j10), d10, false);
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 31:
                    z10 = false;
                    C4613h4.r(iArr[i13], (List) unsafe.getObject(t9, j10), d10, false);
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 32:
                    z10 = false;
                    C4613h4.t(iArr[i13], (List) unsafe.getObject(t9, j10), d10, false);
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 33:
                    z10 = false;
                    C4613h4.u(iArr[i13], (List) unsafe.getObject(t9, j10), d10, false);
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 34:
                    z10 = false;
                    C4613h4.v(iArr[i13], (List) unsafe.getObject(t9, j10), d10, false);
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 35:
                    C4613h4.f(iArr[i13], (List) unsafe.getObject(t9, j10), d10, c10);
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 36:
                    C4613h4.l(iArr[i13], (List) unsafe.getObject(t9, j10), d10, c10);
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 37:
                    C4613h4.p(iArr[i13], (List) unsafe.getObject(t9, j10), d10, c10);
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 38:
                    C4613h4.x(iArr[i13], (List) unsafe.getObject(t9, j10), d10, c10);
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 39:
                    C4613h4.n(iArr[i13], (List) unsafe.getObject(t9, j10), d10, c10);
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 40:
                    C4613h4.j(iArr[i13], (List) unsafe.getObject(t9, j10), d10, c10);
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 41:
                    C4613h4.h(iArr[i13], (List) unsafe.getObject(t9, j10), d10, c10);
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 42:
                    C4613h4.a(iArr[i13], (List) unsafe.getObject(t9, j10), d10, c10);
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 43:
                    C4613h4.w(iArr[i13], (List) unsafe.getObject(t9, j10), d10, c10);
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 44:
                    C4613h4.g(iArr[i13], (List) unsafe.getObject(t9, j10), d10, c10);
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 45:
                    C4613h4.r(iArr[i13], (List) unsafe.getObject(t9, j10), d10, c10);
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 46:
                    C4613h4.t(iArr[i13], (List) unsafe.getObject(t9, j10), d10, c10);
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 47:
                    C4613h4.u(iArr[i13], (List) unsafe.getObject(t9, j10), d10, c10);
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 48:
                    C4613h4.v(iArr[i13], (List) unsafe.getObject(t9, j10), d10, c10);
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 49:
                    int i29 = iArr[i13];
                    List list4 = (List) unsafe.getObject(t9, j10);
                    InterfaceC4599f4 interfaceC4599f4D3 = w10.D(i13);
                    if (list4 != null && !list4.isEmpty()) {
                        C4605g3 c4605g5 = (C4605g3) d10;
                        for (int i30 = 0; i30 < list4.size(); i30++) {
                            c4605g5.a(i29, list4.get(i30), interfaceC4599f4D3);
                        }
                    }
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 50:
                    if (unsafe.getObject(t9, j10) != null) {
                        throw new NoSuchMethodError();
                    }
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 51:
                    if (w10.y(i16, i13, t9)) {
                        double dDoubleValue = ((Double) C4676q4.j(j10, t9)).doubleValue();
                        AbstractC4591e3.a aVar6 = ((C4605g3) d10).f53754a;
                        aVar6.getClass();
                        aVar6.u1(i16, Double.doubleToRawLongBits(dDoubleValue));
                    }
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 52:
                    if (w10.y(i16, i13, t9)) {
                        float fFloatValue = ((Float) C4676q4.j(j10, t9)).floatValue();
                        AbstractC4591e3.a aVar7 = ((C4605g3) d10).f53754a;
                        aVar7.getClass();
                        aVar7.t1(i16, Float.floatToRawIntBits(fFloatValue));
                    }
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 53:
                    if (w10.y(i16, i13, t9)) {
                        ((C4605g3) d10).f53754a.C1(i16, B(j10, t9));
                    }
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 54:
                    if (w10.y(i16, i13, t9)) {
                        ((C4605g3) d10).f53754a.C1(i16, B(j10, t9));
                    }
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 55:
                    if (w10.y(i16, i13, t9)) {
                        ((C4605g3) d10).f53754a.B1(i16, w(j10, t9));
                    }
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 56:
                    if (w10.y(i16, i13, t9)) {
                        ((C4605g3) d10).f53754a.u1(i16, B(j10, t9));
                    }
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 57:
                    if (w10.y(i16, i13, t9)) {
                        ((C4605g3) d10).f53754a.t1(i16, w(j10, t9));
                    }
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 58:
                    if (w10.y(i16, i13, t9)) {
                        ((C4605g3) d10).f53754a.x1(i16, ((Boolean) C4676q4.j(j10, t9)).booleanValue());
                    }
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 59:
                    if (w10.y(i16, i13, t9)) {
                        Object object3 = unsafe.getObject(t9, j10);
                        if (object3 instanceof String) {
                            ((C4605g3) d10).f53754a.w1(i16, (String) object3);
                        } else {
                            ((C4605g3) d10).f53754a.v1(i16, (X2) object3);
                        }
                    }
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 60:
                    if (w10.y(i16, i13, t9)) {
                        Object object4 = unsafe.getObject(t9, j10);
                        InterfaceC4599f4 interfaceC4599f4D4 = w10.D(i13);
                        T3 t12 = (T3) object4;
                        AbstractC4591e3.a aVar8 = ((C4605g3) d10).f53754a;
                        aVar8.F1(i16, 2);
                        aVar8.E1(((Q2) t12).d(interfaceC4599f4D4));
                        interfaceC4599f4D4.f(t12, aVar8.f53724b);
                    }
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 61:
                    if (w10.y(i16, i13, t9)) {
                        ((C4605g3) d10).f53754a.v1(i16, (X2) unsafe.getObject(t9, j10));
                    }
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 62:
                    if (w10.y(i16, i13, t9)) {
                        ((C4605g3) d10).f53754a.G1(i16, w(j10, t9));
                    }
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 63:
                    if (w10.y(i16, i13, t9)) {
                        ((C4605g3) d10).f53754a.B1(i16, w(j10, t9));
                    }
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 64:
                    if (w10.y(i16, i13, t9)) {
                        ((C4605g3) d10).f53754a.t1(i16, w(j10, t9));
                    }
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 65:
                    if (w10.y(i16, i13, t9)) {
                        ((C4605g3) d10).f53754a.u1(i16, B(j10, t9));
                    }
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 66:
                    if (w10.y(i16, i13, t9)) {
                        int iW = w(j10, t9);
                        ((C4605g3) d10).f53754a.G1(i16, (iW >> 31) ^ (iW << 1));
                    }
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 67:
                    if (w10.y(i16, i13, t9)) {
                        long jB = B(j10, t9);
                        ((C4605g3) d10).f53754a.C1(i16, (jB << c10) ^ (jB >> 63));
                    }
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                case 68:
                    if (w10.y(i16, i13, t9)) {
                        ((C4605g3) d10).a(i16, unsafe.getObject(t9, j10), w10.D(i13));
                    }
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
                default:
                    i13 += 3;
                    w10 = this;
                    c4633k3 = c4633k4;
                    break;
            }
        }
        C4633k3 c4633k5 = c4633k3;
        if (entry2 != null) {
            c4633k5.getClass();
            throw new NoSuchMethodError();
        }
        ((AbstractC4695t3) t9).zzb.d(d10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4599f4
    public final void g(T t9, byte[] bArr, int i10, int i11, W2 w10) throws IOException {
        k(t9, bArr, i10, i11, 0, w10);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003c  */
    @Override // com.google.android.gms.internal.measurement.InterfaceC4599f4
    public final boolean h(AbstractC4695t3 abstractC4695t3, AbstractC4695t3 abstractC4695t4) {
        int[] iArr = this.f53636a;
        int length = iArr.length;
        int i10 = 0;
        while (true) {
            boolean zD = true;
            if (i10 < length) {
                int iV = v(i10);
                long j10 = iV & 1048575;
                switch ((iV & 267386880) >>> 20) {
                    case 0:
                        if (!A(abstractC4695t3, abstractC4695t4, i10)) {
                            zD = false;
                        } else {
                            C4676q4.b bVar = C4676q4.f53862c;
                            if (Double.doubleToLongBits(bVar.a(j10, abstractC4695t3)) != Double.doubleToLongBits(bVar.a(j10, abstractC4695t4))) {
                                zD = false;
                            }
                        }
                        break;
                    case 1:
                        if (!A(abstractC4695t3, abstractC4695t4, i10)) {
                            zD = false;
                        } else {
                            C4676q4.b bVar2 = C4676q4.f53862c;
                            if (Float.floatToIntBits(bVar2.h(j10, abstractC4695t3)) != Float.floatToIntBits(bVar2.h(j10, abstractC4695t4))) {
                                zD = false;
                            }
                        }
                        break;
                    case 2:
                        if (!A(abstractC4695t3, abstractC4695t4, i10)) {
                            zD = false;
                        } else {
                            C4676q4.b bVar3 = C4676q4.f53862c;
                            if (bVar3.k(j10, abstractC4695t3) != bVar3.k(j10, abstractC4695t4)) {
                                zD = false;
                            }
                        }
                        break;
                    case 3:
                        if (!A(abstractC4695t3, abstractC4695t4, i10)) {
                            zD = false;
                        } else {
                            C4676q4.b bVar4 = C4676q4.f53862c;
                            if (bVar4.k(j10, abstractC4695t3) != bVar4.k(j10, abstractC4695t4)) {
                                zD = false;
                            }
                        }
                        break;
                    case 4:
                        if (!A(abstractC4695t3, abstractC4695t4, i10)) {
                            zD = false;
                        } else {
                            C4676q4.b bVar5 = C4676q4.f53862c;
                            if (bVar5.j(j10, abstractC4695t3) != bVar5.j(j10, abstractC4695t4)) {
                                zD = false;
                            }
                        }
                        break;
                    case 5:
                        if (!A(abstractC4695t3, abstractC4695t4, i10)) {
                            zD = false;
                        } else {
                            C4676q4.b bVar6 = C4676q4.f53862c;
                            if (bVar6.k(j10, abstractC4695t3) != bVar6.k(j10, abstractC4695t4)) {
                                zD = false;
                            }
                        }
                        break;
                    case 6:
                        if (!A(abstractC4695t3, abstractC4695t4, i10)) {
                            zD = false;
                        } else {
                            C4676q4.b bVar7 = C4676q4.f53862c;
                            if (bVar7.j(j10, abstractC4695t3) != bVar7.j(j10, abstractC4695t4)) {
                                zD = false;
                            }
                        }
                        break;
                    case 7:
                        if (!A(abstractC4695t3, abstractC4695t4, i10)) {
                            zD = false;
                        } else {
                            C4676q4.b bVar8 = C4676q4.f53862c;
                            if (bVar8.i(j10, abstractC4695t3) != bVar8.i(j10, abstractC4695t4)) {
                                zD = false;
                            }
                        }
                        break;
                    case 8:
                        if (!A(abstractC4695t3, abstractC4695t4, i10) || !C4613h4.d(C4676q4.j(j10, abstractC4695t3), C4676q4.j(j10, abstractC4695t4))) {
                            zD = false;
                        }
                        break;
                    case 9:
                        if (!A(abstractC4695t3, abstractC4695t4, i10) || !C4613h4.d(C4676q4.j(j10, abstractC4695t3), C4676q4.j(j10, abstractC4695t4))) {
                            zD = false;
                        }
                        break;
                    case 10:
                        if (!A(abstractC4695t3, abstractC4695t4, i10) || !C4613h4.d(C4676q4.j(j10, abstractC4695t3), C4676q4.j(j10, abstractC4695t4))) {
                            zD = false;
                        }
                        break;
                    case 11:
                        if (!A(abstractC4695t3, abstractC4695t4, i10)) {
                            zD = false;
                        } else {
                            C4676q4.b bVar9 = C4676q4.f53862c;
                            if (bVar9.j(j10, abstractC4695t3) != bVar9.j(j10, abstractC4695t4)) {
                                zD = false;
                            }
                        }
                        break;
                    case 12:
                        if (!A(abstractC4695t3, abstractC4695t4, i10)) {
                            zD = false;
                        } else {
                            C4676q4.b bVar10 = C4676q4.f53862c;
                            if (bVar10.j(j10, abstractC4695t3) != bVar10.j(j10, abstractC4695t4)) {
                                zD = false;
                            }
                        }
                        break;
                    case 13:
                        if (!A(abstractC4695t3, abstractC4695t4, i10)) {
                            zD = false;
                        } else {
                            C4676q4.b bVar11 = C4676q4.f53862c;
                            if (bVar11.j(j10, abstractC4695t3) != bVar11.j(j10, abstractC4695t4)) {
                                zD = false;
                            }
                        }
                        break;
                    case 14:
                        if (!A(abstractC4695t3, abstractC4695t4, i10)) {
                            zD = false;
                        } else {
                            C4676q4.b bVar12 = C4676q4.f53862c;
                            if (bVar12.k(j10, abstractC4695t3) != bVar12.k(j10, abstractC4695t4)) {
                                zD = false;
                            }
                        }
                        break;
                    case 15:
                        if (!A(abstractC4695t3, abstractC4695t4, i10)) {
                            zD = false;
                        } else {
                            C4676q4.b bVar13 = C4676q4.f53862c;
                            if (bVar13.j(j10, abstractC4695t3) != bVar13.j(j10, abstractC4695t4)) {
                                zD = false;
                            }
                        }
                        break;
                    case 16:
                        if (!A(abstractC4695t3, abstractC4695t4, i10)) {
                            zD = false;
                        } else {
                            C4676q4.b bVar14 = C4676q4.f53862c;
                            if (bVar14.k(j10, abstractC4695t3) != bVar14.k(j10, abstractC4695t4)) {
                                zD = false;
                            }
                        }
                        break;
                    case 17:
                        if (!A(abstractC4695t3, abstractC4695t4, i10) || !C4613h4.d(C4676q4.j(j10, abstractC4695t3), C4676q4.j(j10, abstractC4695t4))) {
                            zD = false;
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
                        zD = C4613h4.d(C4676q4.j(j10, abstractC4695t3), C4676q4.j(j10, abstractC4695t4));
                        break;
                    case 50:
                        zD = C4613h4.d(C4676q4.j(j10, abstractC4695t3), C4676q4.j(j10, abstractC4695t4));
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
                        C4676q4.b bVar15 = C4676q4.f53862c;
                        if (bVar15.j(j11, abstractC4695t3) != bVar15.j(j11, abstractC4695t4) || !C4613h4.d(C4676q4.j(j10, abstractC4695t3), C4676q4.j(j10, abstractC4695t4))) {
                            zD = false;
                        }
                        break;
                }
                if (zD) {
                    i10 += 3;
                }
            } else if (abstractC4695t3.zzb.equals(abstractC4695t4.zzb)) {
                if (!this.f53641f) {
                    return true;
                }
                C4633k3 c4633k3 = this.f53645j;
                c4633k3.getClass();
                C4647m3<AbstractC4695t3.c> c4647m3 = ((AbstractC4695t3.d) abstractC4695t3).zzc;
                c4633k3.getClass();
                return c4647m3.equals(((AbstractC4695t3.d) abstractC4695t4).zzc);
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4599f4
    public final void i(T t9, T t10) {
        T t11;
        if (!F(t9)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(t9)));
        }
        t10.getClass();
        int i10 = 0;
        while (true) {
            int[] iArr = this.f53636a;
            if (i10 >= iArr.length) {
                T t12 = t9;
                C4613h4.c(t12, t10);
                if (this.f53641f) {
                    C4613h4.b(this.f53645j, t12, t10);
                    return;
                }
                return;
            }
            int iV = v(i10);
            long j10 = iV & 1048575;
            int i11 = iArr[i10];
            switch ((iV & 267386880) >>> 20) {
                case 0:
                    t11 = t9;
                    if (z(i10, t10)) {
                        C4676q4.b bVar = C4676q4.f53862c;
                        bVar.d(t11, j10, bVar.a(j10, t10));
                        t(i10, t11);
                        continue;
                    }
                    i10 += 3;
                    t9 = t11;
                    break;
                case 1:
                    t11 = t9;
                    if (z(i10, t10)) {
                        C4676q4.b bVar2 = C4676q4.f53862c;
                        bVar2.e(t11, j10, bVar2.h(j10, t10));
                        t(i10, t11);
                    } else {
                        continue;
                    }
                    i10 += 3;
                    t9 = t11;
                    break;
                case 2:
                    t11 = t9;
                    if (z(i10, t10)) {
                        C4676q4.b bVar3 = C4676q4.f53862c;
                        bVar3.f(t11, j10, bVar3.k(j10, t10));
                        t(i10, t11);
                    } else {
                        continue;
                    }
                    i10 += 3;
                    t9 = t11;
                    break;
                case 3:
                    t11 = t9;
                    if (z(i10, t10)) {
                        C4676q4.b bVar4 = C4676q4.f53862c;
                        bVar4.f(t11, j10, bVar4.k(j10, t10));
                        t(i10, t11);
                    } else {
                        continue;
                    }
                    i10 += 3;
                    t9 = t11;
                    break;
                case 4:
                    t11 = t9;
                    if (z(i10, t10)) {
                        C4676q4.b(C4676q4.f53862c.j(j10, t10), j10, t11);
                        t(i10, t11);
                    } else {
                        continue;
                    }
                    i10 += 3;
                    t9 = t11;
                    break;
                case 5:
                    t11 = t9;
                    if (z(i10, t10)) {
                        C4676q4.b bVar5 = C4676q4.f53862c;
                        bVar5.f(t11, j10, bVar5.k(j10, t10));
                        t(i10, t11);
                    } else {
                        continue;
                    }
                    i10 += 3;
                    t9 = t11;
                    break;
                case 6:
                    t11 = t9;
                    if (z(i10, t10)) {
                        C4676q4.b(C4676q4.f53862c.j(j10, t10), j10, t11);
                        t(i10, t11);
                    } else {
                        continue;
                    }
                    i10 += 3;
                    t9 = t11;
                    break;
                case 7:
                    t11 = t9;
                    if (z(i10, t10)) {
                        C4676q4.b bVar6 = C4676q4.f53862c;
                        bVar6.g(bVar6.i(j10, t10), j10, t11);
                        t(i10, t11);
                    } else {
                        continue;
                    }
                    i10 += 3;
                    t9 = t11;
                    break;
                case 8:
                    t11 = t9;
                    if (z(i10, t10)) {
                        C4676q4.c(j10, t11, C4676q4.j(j10, t10));
                        t(i10, t11);
                    } else {
                        continue;
                    }
                    i10 += 3;
                    t9 = t11;
                    break;
                case 9:
                    t11 = t9;
                    r(t11, t10, i10);
                    continue;
                    i10 += 3;
                    t9 = t11;
                    break;
                case 10:
                    t11 = t9;
                    if (z(i10, t10)) {
                        C4676q4.c(j10, t11, C4676q4.j(j10, t10));
                        t(i10, t11);
                    } else {
                        continue;
                    }
                    i10 += 3;
                    t9 = t11;
                    break;
                case 11:
                    t11 = t9;
                    if (z(i10, t10)) {
                        C4676q4.b(C4676q4.f53862c.j(j10, t10), j10, t11);
                        t(i10, t11);
                    } else {
                        continue;
                    }
                    i10 += 3;
                    t9 = t11;
                    break;
                case 12:
                    t11 = t9;
                    if (z(i10, t10)) {
                        C4676q4.b(C4676q4.f53862c.j(j10, t10), j10, t11);
                        t(i10, t11);
                    } else {
                        continue;
                    }
                    i10 += 3;
                    t9 = t11;
                    break;
                case 13:
                    t11 = t9;
                    if (z(i10, t10)) {
                        C4676q4.b(C4676q4.f53862c.j(j10, t10), j10, t11);
                        t(i10, t11);
                    } else {
                        continue;
                    }
                    i10 += 3;
                    t9 = t11;
                    break;
                case 14:
                    t11 = t9;
                    if (z(i10, t10)) {
                        C4676q4.b bVar7 = C4676q4.f53862c;
                        bVar7.f(t11, j10, bVar7.k(j10, t10));
                        t(i10, t11);
                    } else {
                        continue;
                    }
                    i10 += 3;
                    t9 = t11;
                    break;
                case 15:
                    t11 = t9;
                    if (z(i10, t10)) {
                        C4676q4.b(C4676q4.f53862c.j(j10, t10), j10, t11);
                        t(i10, t11);
                    } else {
                        continue;
                    }
                    i10 += 3;
                    t9 = t11;
                    break;
                case 16:
                    if (z(i10, t10)) {
                        C4676q4.b bVar8 = C4676q4.f53862c;
                        t11 = t9;
                        bVar8.f(t11, j10, bVar8.k(j10, t10));
                        t(i10, t11);
                    }
                    i10 += 3;
                    t9 = t11;
                    break;
                case 17:
                    r(t9, t10, i10);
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
                    C3 c3L = (C3) C4676q4.j(j10, t9);
                    C3 c10 = (C3) C4676q4.j(j10, t10);
                    int size = c3L.size();
                    int size2 = c10.size();
                    if (size > 0 && size2 > 0) {
                        if (!c3L.c()) {
                            c3L = c3L.l(size2 + size);
                        }
                        c3L.addAll(c10);
                    }
                    if (size > 0) {
                        c10 = c3L;
                    }
                    C4676q4.c(j10, t9, c10);
                    break;
                case 50:
                    Q3 q10 = (Q3) C4676q4.j(j10, t9);
                    Q3 q11 = (Q3) C4676q4.j(j10, t10);
                    if (!q11.isEmpty()) {
                        if (!q10.f53585a) {
                            if (q10.isEmpty()) {
                                q10 = new Q3();
                            } else {
                                Q3 q12 = new Q3(q10);
                                q12.f53585a = true;
                                q10 = q12;
                            }
                        }
                        q10.b();
                        if (!q11.isEmpty()) {
                            q10.putAll(q11);
                        }
                    }
                    C4676q4.c(j10, t9, q10);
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
                    if (y(i11, i10, t10)) {
                        C4676q4.c(j10, t9, C4676q4.j(j10, t10));
                        C4676q4.b(i11, iArr[i10 + 2] & 1048575, t9);
                    }
                    break;
                case 60:
                    u(t9, i10, t10);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (y(i11, i10, t10)) {
                        C4676q4.c(j10, t9, C4676q4.j(j10, t10));
                        C4676q4.b(i11, iArr[i10 + 2] & 1048575, t9);
                    }
                    break;
                case 68:
                    u(t9, i10, t10);
                    break;
            }
            t11 = t9;
            i10 += 3;
            t9 = t11;
        }
    }

    public final int j(int i10, int i11) {
        int[] iArr = this.f53636a;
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

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 43621. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final int k(T r32, byte[] r33, int r34, int r35, int r36, com.google.android.gms.internal.measurement.W2 r37) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 4362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.W3.k(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.measurement.W2):int");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object m(int i10, int i11, Object obj) {
        InterfaceC4599f4 interfaceC4599f4D = D(i11);
        if (!y(i10, i11, obj)) {
            return interfaceC4599f4D.a();
        }
        Object object = l.getObject(obj, v(i11) & 1048575);
        if (F(object)) {
            return object;
        }
        AbstractC4695t3 abstractC4695t3A = interfaceC4599f4D.a();
        if (object != null) {
            interfaceC4599f4D.i(abstractC4695t3A, object);
        }
        return abstractC4695t3A;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object n(int i10, Object obj) {
        InterfaceC4599f4 interfaceC4599f4D = D(i10);
        long jV = v(i10) & 1048575;
        if (!z(i10, obj)) {
            return interfaceC4599f4D.a();
        }
        Object object = l.getObject(obj, jV);
        if (F(object)) {
            return object;
        }
        AbstractC4695t3 abstractC4695t3A = interfaceC4599f4D.a();
        if (object != null) {
            interfaceC4599f4D.i(abstractC4695t3A, object);
        }
        return abstractC4695t3A;
    }

    public final void p(int i10, int i11, Object obj, Object obj2) {
        l.putObject(obj, v(i11) & 1048575, obj2);
        C4676q4.b(i10, this.f53636a[i11 + 2] & 1048575, obj);
    }

    public final void q(T t9, int i10, Object obj) {
        l.putObject(t9, v(i10) & 1048575, obj);
        t(i10, t9);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r(T t9, T t10, int i10) {
        if (z(i10, t10)) {
            long jV = v(i10) & 1048575;
            Unsafe unsafe = l;
            Object object = unsafe.getObject(t10, jV);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f53636a[i10] + " is present but null: " + String.valueOf(t10));
            }
            InterfaceC4599f4 interfaceC4599f4D = D(i10);
            if (!z(i10, t9)) {
                if (F(object)) {
                    AbstractC4695t3 abstractC4695t3A = interfaceC4599f4D.a();
                    interfaceC4599f4D.i(abstractC4695t3A, object);
                    unsafe.putObject(t9, jV, abstractC4695t3A);
                } else {
                    unsafe.putObject(t9, jV, object);
                }
                t(i10, t9);
                return;
            }
            Object object2 = unsafe.getObject(t9, jV);
            if (!F(object2)) {
                AbstractC4695t3 abstractC4695t3A2 = interfaceC4599f4D.a();
                interfaceC4599f4D.i(abstractC4695t3A2, object2);
                unsafe.putObject(t9, jV, abstractC4695t3A2);
                object2 = abstractC4695t3A2;
            }
            interfaceC4599f4D.i(object2, object);
        }
    }

    public final boolean s(T t9, int i10, int i11, int i12, int i13) {
        if (i11 == 1048575) {
            return z(i10, t9);
        }
        return (i12 & i13) != 0;
    }

    public final void t(int i10, Object obj) {
        int i11 = this.f53636a[i10 + 2];
        long j10 = 1048575 & i11;
        if (j10 == 1048575) {
            return;
        }
        C4676q4.b((1 << (i11 >>> 20)) | C4676q4.f53862c.j(j10, obj), j10, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void u(Object obj, int i10, Object obj2) {
        int[] iArr = this.f53636a;
        int i11 = iArr[i10];
        if (y(i11, i10, obj2)) {
            long jV = v(i10) & 1048575;
            Unsafe unsafe = l;
            Object object = unsafe.getObject(obj2, jV);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i10] + " is present but null: " + String.valueOf(obj2));
            }
            InterfaceC4599f4 interfaceC4599f4D = D(i10);
            if (!y(i11, i10, obj)) {
                if (F(object)) {
                    AbstractC4695t3 abstractC4695t3A = interfaceC4599f4D.a();
                    interfaceC4599f4D.i(abstractC4695t3A, object);
                    unsafe.putObject(obj, jV, abstractC4695t3A);
                } else {
                    unsafe.putObject(obj, jV, object);
                }
                C4676q4.b(i11, iArr[i10 + 2] & 1048575, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jV);
            if (!F(object2)) {
                AbstractC4695t3 abstractC4695t3A2 = interfaceC4599f4D.a();
                interfaceC4599f4D.i(abstractC4695t3A2, object2);
                unsafe.putObject(obj, jV, abstractC4695t3A2);
                object2 = abstractC4695t3A2;
            }
            interfaceC4599f4D.i(object2, object);
        }
    }

    public final int v(int i10) {
        return this.f53636a[i10 + 1];
    }

    public final boolean y(int i10, int i11, Object obj) {
        return C4676q4.f53862c.j((long) (this.f53636a[i11 + 2] & 1048575), obj) == i10;
    }

    public final boolean z(int i10, Object obj) {
        int i11 = this.f53636a[i10 + 2];
        long j10 = i11 & 1048575;
        if (j10 == 1048575) {
            int iV = v(i10);
            long j11 = iV & 1048575;
            switch ((iV & 267386880) >>> 20) {
                case 0:
                    if (Double.doubleToRawLongBits(C4676q4.f53862c.a(j11, obj)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(C4676q4.f53862c.h(j11, obj)) == 0) {
                        return false;
                    }
                    break;
                case 2:
                    if (C4676q4.f53862c.k(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (C4676q4.f53862c.k(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (C4676q4.f53862c.j(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (C4676q4.f53862c.k(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 6:
                    if (C4676q4.f53862c.j(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 7:
                    return C4676q4.f53862c.i(j11, obj);
                case 8:
                    Object objJ = C4676q4.j(j11, obj);
                    if (objJ instanceof String) {
                        if (((String) objJ).isEmpty()) {
                            return false;
                        }
                    } else {
                        if (!(objJ instanceof X2)) {
                            throw new IllegalArgumentException();
                        }
                        if (X2.f53652b.equals(objJ)) {
                            return false;
                        }
                    }
                case 9:
                    if (C4676q4.j(j11, obj) == null) {
                        return false;
                    }
                    break;
                case 10:
                    if (X2.f53652b.equals(C4676q4.j(j11, obj))) {
                        return false;
                    }
                    break;
                case 11:
                    if (C4676q4.f53862c.j(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (C4676q4.f53862c.j(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (C4676q4.f53862c.j(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (C4676q4.f53862c.k(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (C4676q4.f53862c.j(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (C4676q4.f53862c.k(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (C4676q4.j(j11, obj) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i11 >>> 20)) & C4676q4.f53862c.j(j10, obj)) == 0) {
            return false;
        }
        return true;
    }
}
