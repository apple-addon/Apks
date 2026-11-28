package com.google.android.gms.internal.measurement;

import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.Log;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p006A6.C0087m;
import p195J3.C2503i;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.W3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17087W3<T> implements InterfaceC17156f4<T> {

    /* JADX INFO: renamed from: k */
    public static final int[] f55078k = new int[0];

    /* JADX INFO: renamed from: l */
    public static final Unsafe f55079l = C17234q4.m21650e();

    /* JADX INFO: renamed from: a */
    public final int[] f55080a;

    /* JADX INFO: renamed from: b */
    public final Object[] f55081b;

    /* JADX INFO: renamed from: c */
    public final int f55082c;

    /* JADX INFO: renamed from: d */
    public final int f55083d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC17066T3 f55084e;

    /* JADX INFO: renamed from: f */
    public final boolean f55085f;

    /* JADX INFO: renamed from: g */
    public final int[] f55086g;

    /* JADX INFO: renamed from: h */
    public final int f55087h;

    /* JADX INFO: renamed from: i */
    public final int f55088i;

    /* JADX INFO: renamed from: j */
    public final C17191k3 f55089j;

    public C17087W3(int[] iArr, Object[] objArr, int i10, int i11, InterfaceC17066T3 interfaceC17066T3, int[] iArr2, int i12, int i13, C17191k3 c17191k3) {
        this.f55080a = iArr;
        this.f55081b = objArr;
        this.f55082c = i10;
        this.f55083d = i11;
        boolean z10 = interfaceC17066T3 instanceof AbstractC17254t3;
        this.f55085f = c17191k3 != null && (interfaceC17066T3 instanceof AbstractC17254t3.d);
        this.f55086g = iArr2;
        this.f55087h = i12;
        this.f55088i = i13;
        this.f55089j = c17191k3;
        this.f55084e = interfaceC17066T3;
    }

    /* JADX INFO: renamed from: B */
    public static long m21341B(long j10, Object obj) {
        return ((Long) C17234q4.m21655j(j10, obj)).longValue();
    }

    /* JADX INFO: renamed from: F */
    public static boolean m21342F(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC17254t3) {
            return ((AbstractC17254t3) obj).m21723s();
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
    /* JADX INFO: renamed from: l */
    public static C17087W3 m21343l(InterfaceC17059S3 interfaceC17059S3, C17191k3 c17191k3) {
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
        Field fieldM21344o;
        int i33;
        char cCharAt9;
        int i34;
        int i35;
        int i36;
        int i37;
        Object obj;
        Field fieldM21344o2;
        int i38;
        Object obj2;
        Field fieldM21344o3;
        int i39;
        char cCharAt10;
        int i40;
        int i41;
        char cCharAt11;
        int i42;
        char cCharAt12;
        int i43;
        char cCharAt13;
        if (!(interfaceC17059S3 instanceof C17148e4)) {
            throw new NoSuchMethodError();
        }
        C17148e4 c17148e4 = (C17148e4) interfaceC17059S3;
        String str = c17148e4.f55173b;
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
            iArr = f55078k;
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
        Unsafe unsafe = f55079l;
        Class<?> cls = c17148e4.f55172a.getClass();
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
            Object[] objArr2 = c17148e4.f55174c;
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
                    if (i94 == 12 && (c17148e4.mo21287b().equals(EnumC17116a4.zza) || (iCharAt11 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0)) {
                        i36 = i15 + 1;
                        objArr[((i77 / 3) << 1) + 1] = objArr2[i15];
                    }
                    i37 = i93 << 1;
                    obj = objArr2[i37];
                    if (obj instanceof Field) {
                        fieldM21344o2 = (Field) obj;
                    } else {
                        fieldM21344o2 = m21344o(cls, (String) obj);
                        objArr2[i37] = fieldM21344o2;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldM21344o2);
                    i38 = i37 + 1;
                    obj2 = objArr2[i38];
                    if (obj2 instanceof Field) {
                        fieldM21344o3 = (Field) obj2;
                    } else {
                        fieldM21344o3 = m21344o(cls, (String) obj2);
                        objArr2[i38] = fieldM21344o3;
                    }
                    str = str;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM21344o3);
                    i28 = i13;
                    i32 = iObjectFieldOffset3;
                    i30 = i95;
                    i31 = 0;
                }
                i15 = i36;
                i37 = i93 << 1;
                obj = objArr2[i37];
                if (obj instanceof Field) {
                    fieldM21344o2 = (Field) obj;
                } else {
                    fieldM21344o2 = m21344o(cls, (String) obj);
                    objArr2[i37] = fieldM21344o2;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldM21344o2);
                i38 = i37 + 1;
                obj2 = objArr2[i38];
                if (obj2 instanceof Field) {
                    fieldM21344o3 = (Field) obj2;
                } else {
                    fieldM21344o3 = m21344o(cls, (String) obj2);
                    objArr2[i38] = fieldM21344o3;
                }
                str = str;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM21344o3);
                i28 = i13;
                i32 = iObjectFieldOffset4;
                i30 = i95;
                i31 = 0;
            } else {
                int i96 = i15 + 1;
                Field fieldM21344o4 = m21344o(cls, (String) objArr2[i15]);
                if (i87 == 9 || i87 == 17) {
                    i28 = i13;
                    objArr[((i77 / 3) << 1) + 1] = fieldM21344o4.getType();
                } else {
                    if (i87 == 27 || i87 == 49) {
                        i28 = i13;
                        i34 = i15 + 2;
                        objArr[((i77 / 3) << 1) + 1] = objArr2[i96];
                    } else if (i87 == 12 || i87 == 30 || i87 == 44) {
                        i28 = i13;
                        if (c17148e4.mo21287b() == EnumC17116a4.zza || (iCharAt11 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
                            i34 = i15 + 2;
                            objArr[((i77 / 3) << 1) + 1] = objArr2[i96];
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM21344o4);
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
                                fieldM21344o = (Field) obj3;
                            } else {
                                fieldM21344o = m21344o(cls, (String) obj3);
                                objArr2[i99] = fieldM21344o;
                            }
                            int i100 = iCharAt13;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM21344o);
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
                            if ((iCharAt11 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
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
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM21344o4);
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
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM21344o4);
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
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM21344o4);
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
            iArr3[i104] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? Integer.MIN_VALUE : 0) | (i87 << 20) | i32;
            i77 += 3;
            iArr3[i105] = (i106 << 20) | iObjectFieldOffset2;
            i45 = i30;
            length = i26;
            i13 = i28;
            str = str;
            iArr3 = iArr3;
            c10 = 55296;
        }
        return new C17087W3(iArr3, objArr, i11, i14, c17148e4.f55172a, iArr, i16, i74, c17191k3);
    }

    /* JADX INFO: renamed from: o */
    public static Field m21344o(Class<?> cls, String str) {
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
            StringBuilder sbM226b = C0087m.m226b("Field ", str, " for ", name, " not found. Known fields are ");
            sbM226b.append(string);
            throw new RuntimeException(sbM226b.toString());
        }
    }

    /* JADX INFO: renamed from: w */
    public static int m21345w(long j10, Object obj) {
        return ((Integer) C17234q4.m21655j(j10, obj)).intValue();
    }

    /* JADX INFO: renamed from: x */
    public static C17220o4 m21346x(Object obj) {
        AbstractC17254t3 abstractC17254t3 = (AbstractC17254t3) obj;
        C17220o4 c17220o4 = abstractC17254t3.zzb;
        if (c17220o4 != C17220o4.f55276f) {
            return c17220o4;
        }
        C17220o4 c17220o5 = new C17220o4();
        abstractC17254t3.zzb = c17220o5;
        return c17220o5;
    }

    /* JADX INFO: renamed from: A */
    public final boolean m21347A(AbstractC17254t3 abstractC17254t3, AbstractC17254t3 abstractC17254t4, int i10) {
        return m21372z(i10, abstractC17254t3) == m21372z(i10, abstractC17254t4);
    }

    /* JADX INFO: renamed from: C */
    public final InterfaceC17282x3 m21348C(int i10) {
        return (InterfaceC17282x3) this.f55081b[((i10 / 3) << 1) + 1];
    }

    /* JADX INFO: renamed from: D */
    public final InterfaceC17156f4 m21349D(int i10) {
        int i11 = (i10 / 3) << 1;
        Object[] objArr = this.f55081b;
        InterfaceC17156f4 interfaceC17156f4 = (InterfaceC17156f4) objArr[i11];
        if (interfaceC17156f4 != null) {
            return interfaceC17156f4;
        }
        InterfaceC17156f4<T> interfaceC17156f4M21408a = C17140d4.f55156c.m21408a((Class) objArr[i11 + 1]);
        objArr[i11] = interfaceC17156f4M21408a;
        return interfaceC17156f4M21408a;
    }

    /* JADX INFO: renamed from: E */
    public final Object m21350E(int i10) {
        return this.f55081b[(i10 / 3) << 1];
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17156f4
    /* JADX INFO: renamed from: a */
    public final AbstractC17254t3 mo21351a() {
        return (AbstractC17254t3) ((AbstractC17254t3) this.f55084e).mo20794l(4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.InterfaceC17156f4
    /* JADX INFO: renamed from: b */
    public final boolean mo21352b(T t9) {
        int i10;
        int i11;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        while (i14 < this.f55087h) {
            int i15 = this.f55086g[i14];
            int[] iArr = this.f55080a;
            int i16 = iArr[i15];
            int iM21370v = m21370v(i15);
            int i17 = iArr[i15 + 2];
            int i18 = i17 & 1048575;
            int i19 = 1 << (i17 >>> 20);
            if (i18 != i12) {
                if (i18 != 1048575) {
                    i13 = f55079l.getInt(t9, i18);
                }
                i11 = i13;
                i10 = i18;
            } else {
                int i20 = i13;
                i10 = i12;
                i11 = i20;
            }
            if ((268435456 & iM21370v) == 0 || m21367s(t9, i15, i10, i11, i19)) {
                int i21 = (267386880 & iM21370v) >>> 20;
                if (i21 != 9 && i21 != 17) {
                    if (i21 != 27) {
                        if (i21 == 60 || i21 == 68) {
                            if (!m21371y(i16, i15, t9) || m21349D(i15).mo21352b(C17234q4.m21655j(iM21370v & 1048575, t9))) {
                            }
                        } else if (i21 != 49) {
                            if (i21 == 50 && !((C17046Q3) C17234q4.m21655j(iM21370v & 1048575, t9)).isEmpty()) {
                                throw new NoSuchMethodError();
                            }
                        }
                        i14++;
                        i12 = i10;
                        i13 = i11;
                    }
                    List list = (List) C17234q4.m21655j(iM21370v & 1048575, t9);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        InterfaceC17156f4 interfaceC17156f4M21349D = m21349D(i15);
                        for (int i22 = 0; i22 < list.size(); i22++) {
                            if (interfaceC17156f4M21349D.mo21352b(list.get(i22))) {
                            }
                        }
                    }
                    i14++;
                    i12 = i10;
                    i13 = i11;
                } else if (!m21367s(t9, i15, i10, i11, i19) || m21349D(i15).mo21352b(C17234q4.m21655j(iM21370v & 1048575, t9))) {
                    i14++;
                    i12 = i10;
                    i13 = i11;
                }
            }
            return false;
        }
        if (this.f55085f) {
            this.f55089j.getClass();
            ((AbstractC17254t3.d) t9).zzc.m21611f();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0070  */
    /* JADX WARN: Code duplicated, block: B:27:0x0076  */
    /* JADX WARN: Code duplicated, block: B:43:0x0083 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.InterfaceC17156f4
    /* JADX INFO: renamed from: c */
    public final void mo21353c(T t9) {
        if (m21342F(t9)) {
            if (t9 instanceof AbstractC17254t3) {
                AbstractC17254t3 abstractC17254t3 = (AbstractC17254t3) t9;
                abstractC17254t3.mo21246h(Log.LOG_LEVEL_OFF);
                abstractC17254t3.zza = 0;
                abstractC17254t3.m21722r();
            }
            int[] iArr = this.f55080a;
            int length = iArr.length;
            for (int i10 = 0; i10 < length; i10 += 3) {
                int iM21370v = m21370v(i10);
                long j10 = 1048575 & iM21370v;
                int i11 = (iM21370v & 267386880) >>> 20;
                if (i11 != 9) {
                    if (i11 != 60 && i11 != 68) {
                        switch (i11) {
                            case 17:
                                if (m21372z(i10, t9)) {
                                    m21349D(i10).mo21353c(f55079l.getObject(t9, j10));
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
                                ((InterfaceC16948C3) C17234q4.m21655j(j10, t9)).mo20757b();
                                break;
                            case 50:
                                Unsafe unsafe = f55079l;
                                Object object = unsafe.getObject(t9, j10);
                                if (object != null) {
                                    ((C17046Q3) object).f55028a = false;
                                    unsafe.putObject(t9, j10, object);
                                }
                                break;
                        }
                    } else if (m21371y(iArr[i10], i10, t9)) {
                        m21349D(i10).mo21353c(f55079l.getObject(t9, j10));
                    }
                } else if (m21372z(i10, t9)) {
                    m21349D(i10).mo21353c(f55079l.getObject(t9, j10));
                }
            }
            C17220o4 c17220o4 = ((AbstractC17254t3) t9).zzb;
            if (c17220o4.f55281e) {
                c17220o4.f55281e = false;
            }
            if (this.f55085f) {
                this.f55089j.getClass();
                ((AbstractC17254t3.d) t9).zzc.m21610e();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00d8 A[PHI: r3
      0x00d8: PHI (r3v32 int) = (r3v10 int), (r3v33 int) binds: [B:83:0x01fd, B:41:0x00d6] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.gms.internal.measurement.InterfaceC17156f4
    /* JADX INFO: renamed from: d */
    public final int mo21354d(AbstractC17254t3 abstractC17254t3) {
        int i10;
        int iM21732a;
        int i11;
        int[] iArr = this.f55080a;
        int length = iArr.length;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13 += 3) {
            int iM21370v = m21370v(i13);
            int i14 = iArr[i13];
            long j10 = 1048575 & iM21370v;
            int i15 = 1237;
            int iHashCode = 37;
            switch ((iM21370v & 267386880) >>> 20) {
                case 0:
                    i10 = i12 * 53;
                    iM21732a = C17268v3.m21732a(Double.doubleToLongBits(C17234q4.f55307c.mo21656a(j10, abstractC17254t3)));
                    i12 = iM21732a + i10;
                    break;
                case 1:
                    i10 = i12 * 53;
                    iM21732a = Float.floatToIntBits(C17234q4.f55307c.mo21661h(j10, abstractC17254t3));
                    i12 = iM21732a + i10;
                    break;
                case 2:
                    i10 = i12 * 53;
                    iM21732a = C17268v3.m21732a(C17234q4.f55307c.m21666k(j10, abstractC17254t3));
                    i12 = iM21732a + i10;
                    break;
                case 3:
                    i10 = i12 * 53;
                    iM21732a = C17268v3.m21732a(C17234q4.f55307c.m21666k(j10, abstractC17254t3));
                    i12 = iM21732a + i10;
                    break;
                case 4:
                    i10 = i12 * 53;
                    iM21732a = C17234q4.f55307c.m21665j(j10, abstractC17254t3);
                    i12 = iM21732a + i10;
                    break;
                case 5:
                    i10 = i12 * 53;
                    iM21732a = C17268v3.m21732a(C17234q4.f55307c.m21666k(j10, abstractC17254t3));
                    i12 = iM21732a + i10;
                    break;
                case 6:
                    i10 = i12 * 53;
                    iM21732a = C17234q4.f55307c.m21665j(j10, abstractC17254t3);
                    i12 = iM21732a + i10;
                    break;
                case 7:
                    i11 = i12 * 53;
                    boolean zMo21662i = C17234q4.f55307c.mo21662i(j10, abstractC17254t3);
                    Charset charset = C17268v3.f55346a;
                    if (zMo21662i) {
                        i15 = 1231;
                    }
                    i12 = i15 + i11;
                    break;
                case 8:
                    i10 = i12 * 53;
                    iM21732a = ((String) C17234q4.m21655j(j10, abstractC17254t3)).hashCode();
                    i12 = iM21732a + i10;
                    break;
                case 9:
                    Object objM21655j = C17234q4.m21655j(j10, abstractC17254t3);
                    if (objM21655j != null) {
                        iHashCode = objM21655j.hashCode();
                    }
                    i12 = (i12 * 53) + iHashCode;
                    break;
                case 10:
                    i10 = i12 * 53;
                    iM21732a = C17234q4.m21655j(j10, abstractC17254t3).hashCode();
                    i12 = iM21732a + i10;
                    break;
                case 11:
                    i10 = i12 * 53;
                    iM21732a = C17234q4.f55307c.m21665j(j10, abstractC17254t3);
                    i12 = iM21732a + i10;
                    break;
                case 12:
                    i10 = i12 * 53;
                    iM21732a = C17234q4.f55307c.m21665j(j10, abstractC17254t3);
                    i12 = iM21732a + i10;
                    break;
                case 13:
                    i10 = i12 * 53;
                    iM21732a = C17234q4.f55307c.m21665j(j10, abstractC17254t3);
                    i12 = iM21732a + i10;
                    break;
                case 14:
                    i10 = i12 * 53;
                    iM21732a = C17268v3.m21732a(C17234q4.f55307c.m21666k(j10, abstractC17254t3));
                    i12 = iM21732a + i10;
                    break;
                case 15:
                    i10 = i12 * 53;
                    iM21732a = C17234q4.f55307c.m21665j(j10, abstractC17254t3);
                    i12 = iM21732a + i10;
                    break;
                case 16:
                    i10 = i12 * 53;
                    iM21732a = C17268v3.m21732a(C17234q4.f55307c.m21666k(j10, abstractC17254t3));
                    i12 = iM21732a + i10;
                    break;
                case 17:
                    Object objM21655j2 = C17234q4.m21655j(j10, abstractC17254t3);
                    if (objM21655j2 != null) {
                        iHashCode = objM21655j2.hashCode();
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
                    iM21732a = C17234q4.m21655j(j10, abstractC17254t3).hashCode();
                    i12 = iM21732a + i10;
                    break;
                case 50:
                    i10 = i12 * 53;
                    iM21732a = C17234q4.m21655j(j10, abstractC17254t3).hashCode();
                    i12 = iM21732a + i10;
                    break;
                case 51:
                    if (m21371y(i14, i13, abstractC17254t3)) {
                        i10 = i12 * 53;
                        iM21732a = C17268v3.m21732a(Double.doubleToLongBits(((Double) C17234q4.m21655j(j10, abstractC17254t3)).doubleValue()));
                        i12 = iM21732a + i10;
                    }
                    break;
                case 52:
                    if (m21371y(i14, i13, abstractC17254t3)) {
                        i10 = i12 * 53;
                        iM21732a = Float.floatToIntBits(((Float) C17234q4.m21655j(j10, abstractC17254t3)).floatValue());
                        i12 = iM21732a + i10;
                    }
                    break;
                case 53:
                    if (m21371y(i14, i13, abstractC17254t3)) {
                        i10 = i12 * 53;
                        iM21732a = C17268v3.m21732a(m21341B(j10, abstractC17254t3));
                        i12 = iM21732a + i10;
                    }
                    break;
                case 54:
                    if (m21371y(i14, i13, abstractC17254t3)) {
                        i10 = i12 * 53;
                        iM21732a = C17268v3.m21732a(m21341B(j10, abstractC17254t3));
                        i12 = iM21732a + i10;
                    }
                    break;
                case 55:
                    if (m21371y(i14, i13, abstractC17254t3)) {
                        i10 = i12 * 53;
                        iM21732a = m21345w(j10, abstractC17254t3);
                        i12 = iM21732a + i10;
                    }
                    break;
                case 56:
                    if (m21371y(i14, i13, abstractC17254t3)) {
                        i10 = i12 * 53;
                        iM21732a = C17268v3.m21732a(m21341B(j10, abstractC17254t3));
                        i12 = iM21732a + i10;
                    }
                    break;
                case 57:
                    if (m21371y(i14, i13, abstractC17254t3)) {
                        i10 = i12 * 53;
                        iM21732a = m21345w(j10, abstractC17254t3);
                        i12 = iM21732a + i10;
                    }
                    break;
                case 58:
                    if (m21371y(i14, i13, abstractC17254t3)) {
                        i11 = i12 * 53;
                        boolean zBooleanValue = ((Boolean) C17234q4.m21655j(j10, abstractC17254t3)).booleanValue();
                        Charset charset2 = C17268v3.f55346a;
                        if (zBooleanValue) {
                            i15 = 1231;
                        }
                        i12 = i15 + i11;
                    }
                    break;
                case 59:
                    if (m21371y(i14, i13, abstractC17254t3)) {
                        i10 = i12 * 53;
                        iM21732a = ((String) C17234q4.m21655j(j10, abstractC17254t3)).hashCode();
                        i12 = iM21732a + i10;
                    }
                    break;
                case 60:
                    if (m21371y(i14, i13, abstractC17254t3)) {
                        i10 = i12 * 53;
                        iM21732a = C17234q4.m21655j(j10, abstractC17254t3).hashCode();
                        i12 = iM21732a + i10;
                    }
                    break;
                case 61:
                    if (m21371y(i14, i13, abstractC17254t3)) {
                        i10 = i12 * 53;
                        iM21732a = C17234q4.m21655j(j10, abstractC17254t3).hashCode();
                        i12 = iM21732a + i10;
                    }
                    break;
                case 62:
                    if (m21371y(i14, i13, abstractC17254t3)) {
                        i10 = i12 * 53;
                        iM21732a = m21345w(j10, abstractC17254t3);
                        i12 = iM21732a + i10;
                    }
                    break;
                case 63:
                    if (m21371y(i14, i13, abstractC17254t3)) {
                        i10 = i12 * 53;
                        iM21732a = m21345w(j10, abstractC17254t3);
                        i12 = iM21732a + i10;
                    }
                    break;
                case 64:
                    if (m21371y(i14, i13, abstractC17254t3)) {
                        i10 = i12 * 53;
                        iM21732a = m21345w(j10, abstractC17254t3);
                        i12 = iM21732a + i10;
                    }
                    break;
                case 65:
                    if (m21371y(i14, i13, abstractC17254t3)) {
                        i10 = i12 * 53;
                        iM21732a = C17268v3.m21732a(m21341B(j10, abstractC17254t3));
                        i12 = iM21732a + i10;
                    }
                    break;
                case 66:
                    if (m21371y(i14, i13, abstractC17254t3)) {
                        i10 = i12 * 53;
                        iM21732a = m21345w(j10, abstractC17254t3);
                        i12 = iM21732a + i10;
                    }
                    break;
                case 67:
                    if (m21371y(i14, i13, abstractC17254t3)) {
                        i10 = i12 * 53;
                        iM21732a = C17268v3.m21732a(m21341B(j10, abstractC17254t3));
                        i12 = iM21732a + i10;
                    }
                    break;
                case 68:
                    if (m21371y(i14, i13, abstractC17254t3)) {
                        i10 = i12 * 53;
                        iM21732a = C17234q4.m21655j(j10, abstractC17254t3).hashCode();
                        i12 = iM21732a + i10;
                    }
                    break;
            }
        }
        int iHashCode2 = abstractC17254t3.zzb.hashCode() + (i12 * 53);
        if (!this.f55085f) {
            return iHashCode2;
        }
        this.f55089j.getClass();
        return ((AbstractC17254t3.d) abstractC17254t3).zzc.f55265a.hashCode() + (iHashCode2 * 53);
    }

    /* JADX WARN: Code duplicated, block: B:145:0x0384  */
    /* JADX WARN: Code duplicated, block: B:155:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:160:0x03ce  */
    @Override // com.google.android.gms.internal.measurement.InterfaceC17156f4
    /* JADX INFO: renamed from: e */
    public final int mo21355e(AbstractC17045Q2 abstractC17045Q2) {
        int i10;
        int iM21425m1;
        int iM21423k1;
        int iM21425m2;
        int iM21423k2;
        int iM21422j1;
        int iM3994a;
        int size;
        int iM21425m3;
        int size2;
        int iM21425m4;
        int iM21424l1;
        int size3;
        int iM21517s;
        int iM21424l2;
        int iM21424l3;
        int i11;
        int i12;
        int size4;
        int iM21424l4;
        int iM21425m5;
        int iM21420h1;
        int iM21425m6;
        int iM21423k3;
        int iM21425m7;
        int iM21423k4;
        C17087W3<T> c17087w3 = this;
        Unsafe unsafe = f55079l;
        int i13 = 1048575;
        int i14 = 0;
        int i15 = 0;
        int iM3994a2 = 0;
        int i16 = 1048575;
        while (true) {
            int[] iArr = c17087w3.f55080a;
            if (i14 >= iArr.length) {
                int iM21625a = ((AbstractC17254t3) abstractC17045Q2).zzb.m21625a() + iM3994a2;
                if (c17087w3.f55085f) {
                    c17087w3.f55089j.getClass();
                    C17178i4 c17178i4 = ((AbstractC17254t3.d) abstractC17045Q2).zzc.f55265a;
                    if (c17178i4.f55201b > 0) {
                        C17185j4 c17185j4M21467b = c17178i4.m21467b(0);
                        InterfaceC17219o3 interfaceC17219o3 = (InterfaceC17219o3) c17185j4M21467b.f55233a;
                        Object obj = c17185j4M21467b.f55234b;
                        interfaceC17219o3.mo21622b();
                        throw null;
                    }
                    Iterator<T> it = c17178i4.m21470f().iterator();
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        InterfaceC17219o3 interfaceC17219o4 = (InterfaceC17219o3) entry.getKey();
                        entry.getValue();
                        interfaceC17219o4.mo21622b();
                        throw null;
                    }
                }
                return iM21625a;
            }
            int iM21370v = c17087w3.m21370v(i14);
            int i17 = (267386880 & iM21370v) >>> 20;
            int i18 = iArr[i14];
            int i19 = iArr[i14 + 2];
            int i20 = i19 & i13;
            if (i17 <= 17) {
                if (i20 != i16) {
                    i15 = i20 == i13 ? 0 : unsafe.getInt(abstractC17045Q2, i20);
                    i16 = i20;
                }
                i10 = 1 << (i19 >>> 20);
            } else {
                i10 = 0;
            }
            long j10 = iM21370v & i13;
            if (i17 >= EnumC17212n3.zza.m21621a()) {
                EnumC17212n3.zzb.m21621a();
            }
            switch (i17) {
                case 0:
                    if (c17087w3.m21367s(abstractC17045Q2, i14, i16, i15, i10)) {
                        iM3994a2 = C2503i.m3994a(i18 << 3, 8, iM3994a2);
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 1:
                    if (c17087w3.m21367s(abstractC17045Q2, i14, i16, i15, i10)) {
                        iM3994a2 = C2503i.m3994a(i18 << 3, 4, iM3994a2);
                    }
                    c17087w3 = this;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 2:
                    if (c17087w3.m21367s(abstractC17045Q2, i14, i16, i15, i10)) {
                        long j11 = unsafe.getLong(abstractC17045Q2, j10);
                        iM21425m1 = AbstractC17147e3.m21425m1(i18 << 3);
                        iM21423k1 = AbstractC17147e3.m21423k1(j11);
                        iM3994a2 += iM21423k1 + iM21425m1;
                    }
                    c17087w3 = this;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 3:
                    if (c17087w3.m21367s(abstractC17045Q2, i14, i16, i15, i10)) {
                        long j12 = unsafe.getLong(abstractC17045Q2, j10);
                        iM21425m1 = AbstractC17147e3.m21425m1(i18 << 3);
                        iM21423k1 = AbstractC17147e3.m21423k1(j12);
                        iM3994a2 += iM21423k1 + iM21425m1;
                    }
                    c17087w3 = this;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 4:
                    if (c17087w3.m21367s(abstractC17045Q2, i14, i16, i15, i10)) {
                        int i21 = unsafe.getInt(abstractC17045Q2, j10);
                        iM21425m2 = AbstractC17147e3.m21425m1(i18 << 3);
                        iM21423k2 = AbstractC17147e3.m21423k1(i21);
                        iM21422j1 = iM21423k2 + iM21425m2;
                        iM3994a2 += iM21422j1;
                    }
                    c17087w3 = this;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 5:
                    if (c17087w3.m21367s(abstractC17045Q2, i14, i16, i15, i10)) {
                        iM3994a2 = C2503i.m3994a(i18 << 3, 8, iM3994a2);
                    }
                    c17087w3 = this;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 6:
                    if (c17087w3.m21367s(abstractC17045Q2, i14, i16, i15, i10)) {
                        iM3994a2 = C2503i.m3994a(i18 << 3, 4, iM3994a2);
                    }
                    c17087w3 = this;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 7:
                    if (c17087w3.m21367s(abstractC17045Q2, i14, i16, i15, i10)) {
                        iM3994a2 = C2503i.m3994a(i18 << 3, 1, iM3994a2);
                    }
                    c17087w3 = this;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 8:
                    if (c17087w3.m21367s(abstractC17045Q2, i14, i16, i15, i10)) {
                        Object object = unsafe.getObject(abstractC17045Q2, j10);
                        if (object instanceof AbstractC17093X2) {
                            iM21422j1 = AbstractC17147e3.m21422j1(i18, (AbstractC17093X2) object);
                        } else {
                            iM21425m2 = AbstractC17147e3.m21425m1(i18 << 3);
                            iM21423k2 = AbstractC17147e3.m21421i1((String) object);
                            iM21422j1 = iM21423k2 + iM21425m2;
                        }
                        iM3994a2 += iM21422j1;
                    }
                    c17087w3 = this;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 9:
                    if (c17087w3.m21367s(abstractC17045Q2, i14, i16, i15, i10)) {
                        Object object2 = unsafe.getObject(abstractC17045Q2, j10);
                        InterfaceC17156f4 interfaceC17156f4M21349D = c17087w3.m21349D(i14);
                        if (object2 instanceof C16997J3) {
                            int iM21425m8 = AbstractC17147e3.m21425m1(i18 << 3);
                            int iM20879a = ((C16997J3) object2).m20879a();
                            iM3994a = C2503i.m3994a(iM20879a, iM20879a, iM21425m8);
                        } else {
                            int iM21425m9 = AbstractC17147e3.m21425m1(i18 << 3);
                            int iMo21244d = ((AbstractC17045Q2) ((InterfaceC17066T3) object2)).mo21244d(interfaceC17156f4M21349D);
                            iM3994a = C2503i.m3994a(iMo21244d, iMo21244d, iM21425m9);
                        }
                        iM3994a2 += iM3994a;
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 10:
                    if (c17087w3.m21367s(abstractC17045Q2, i14, i16, i15, i10)) {
                        iM21422j1 = AbstractC17147e3.m21422j1(i18, (AbstractC17093X2) unsafe.getObject(abstractC17045Q2, j10));
                        iM3994a2 += iM21422j1;
                    }
                    c17087w3 = this;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 11:
                    if (c17087w3.m21367s(abstractC17045Q2, i14, i16, i15, i10)) {
                        iM21422j1 = AbstractC17147e3.m21426n1(i18, unsafe.getInt(abstractC17045Q2, j10));
                        iM3994a2 += iM21422j1;
                    }
                    c17087w3 = this;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 12:
                    if (c17087w3.m21367s(abstractC17045Q2, i14, i16, i15, i10)) {
                        int i22 = unsafe.getInt(abstractC17045Q2, j10);
                        iM21425m2 = AbstractC17147e3.m21425m1(i18 << 3);
                        iM21423k2 = AbstractC17147e3.m21423k1(i22);
                        iM21422j1 = iM21423k2 + iM21425m2;
                        iM3994a2 += iM21422j1;
                    }
                    c17087w3 = this;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 13:
                    if (c17087w3.m21367s(abstractC17045Q2, i14, i16, i15, i10)) {
                        iM3994a2 = C2503i.m3994a(i18 << 3, 4, iM3994a2);
                    }
                    c17087w3 = this;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 14:
                    if (c17087w3.m21367s(abstractC17045Q2, i14, i16, i15, i10)) {
                        iM3994a2 = C2503i.m3994a(i18 << 3, 8, iM3994a2);
                    }
                    c17087w3 = this;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 15:
                    if (c17087w3.m21367s(abstractC17045Q2, i14, i16, i15, i10)) {
                        int i23 = unsafe.getInt(abstractC17045Q2, j10);
                        iM3994a2 = C2503i.m3994a((i23 >> 31) ^ (i23 << 1), AbstractC17147e3.m21425m1(i18 << 3), iM3994a2);
                    }
                    c17087w3 = this;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 16:
                    if (c17087w3.m21367s(abstractC17045Q2, i14, i16, i15, i10)) {
                        long j13 = unsafe.getLong(abstractC17045Q2, j10);
                        iM21425m1 = AbstractC17147e3.m21425m1(i18 << 3);
                        iM21423k1 = AbstractC17147e3.m21423k1((j13 >> 63) ^ (j13 << 1));
                        iM3994a2 += iM21423k1 + iM21425m1;
                    }
                    c17087w3 = this;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 17:
                    if (c17087w3.m21367s(abstractC17045Q2, i14, i16, i15, i10)) {
                        iM3994a = AbstractC17147e3.m21420h1(i18, (InterfaceC17066T3) unsafe.getObject(abstractC17045Q2, j10), c17087w3.m21349D(i14));
                        iM3994a2 += iM3994a;
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 18:
                    size = ((List) unsafe.getObject(abstractC17045Q2, j10)).size();
                    if (size == 0) {
                        i12 = 0;
                    } else {
                        iM21425m3 = AbstractC17147e3.m21425m1(i18 << 3) + 8;
                        i12 = iM21425m3 * size;
                    }
                    iM3994a2 += i12;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 19:
                    size2 = ((List) unsafe.getObject(abstractC17045Q2, j10)).size();
                    if (size2 == 0) {
                        i11 = 0;
                    } else {
                        iM21425m4 = AbstractC17147e3.m21425m1(i18 << 3) + 4;
                        i11 = iM21425m4 * size2;
                    }
                    iM3994a2 += i11;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(abstractC17045Q2, j10);
                    if (list.size() == 0) {
                        iM21424l1 = 0;
                    } else {
                        iM21424l1 = (AbstractC17147e3.m21424l1(i18) * list.size()) + C17171h4.m21509k(list);
                    }
                    iM3994a2 += iM21424l1;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(abstractC17045Q2, j10);
                    size3 = list2.size();
                    if (size3 == 0) {
                        iM21424l1 = 0;
                    } else {
                        iM21517s = C17171h4.m21517s(list2);
                        iM21424l2 = AbstractC17147e3.m21424l1(i18);
                        iM21424l1 = (iM21424l2 * size3) + iM21517s;
                    }
                    iM3994a2 += iM21424l1;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(abstractC17045Q2, j10);
                    size3 = list3.size();
                    if (size3 == 0) {
                        iM21424l1 = 0;
                    } else {
                        iM21517s = C17171h4.m21507i(list3);
                        iM21424l2 = AbstractC17147e3.m21424l1(i18);
                        iM21424l1 = (iM21424l2 * size3) + iM21517s;
                    }
                    iM3994a2 += iM21424l1;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 23:
                    size = ((List) unsafe.getObject(abstractC17045Q2, j10)).size();
                    if (size == 0) {
                        i12 = 0;
                    } else {
                        iM21425m3 = AbstractC17147e3.m21425m1(i18 << 3) + 8;
                        i12 = iM21425m3 * size;
                    }
                    iM3994a2 += i12;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 24:
                    size2 = ((List) unsafe.getObject(abstractC17045Q2, j10)).size();
                    if (size2 == 0) {
                        i11 = 0;
                    } else {
                        iM21425m4 = AbstractC17147e3.m21425m1(i18 << 3) + 4;
                        i11 = iM21425m4 * size2;
                    }
                    iM3994a2 += i11;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 25:
                    int size5 = ((List) unsafe.getObject(abstractC17045Q2, j10)).size();
                    iM3994a2 += size5 == 0 ? 0 : (AbstractC17147e3.m21425m1(i18 << 3) + 1) * size5;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 26:
                    List list4 = (List) unsafe.getObject(abstractC17045Q2, j10);
                    int size6 = list4.size();
                    if (size6 == 0) {
                        iM21424l1 = 0;
                    } else {
                        iM21424l1 = AbstractC17147e3.m21424l1(i18) * size6;
                        if (list4 instanceof InterfaceC16990I3) {
                            InterfaceC16990I3 interfaceC16990I3 = (InterfaceC16990I3) list4;
                            for (int i24 = 0; i24 < size6; i24++) {
                                Object objM20848a = interfaceC16990I3.m20848a();
                                if (objM20848a instanceof AbstractC17093X2) {
                                    int iMo21383r = ((AbstractC17093X2) objM20848a).mo21383r();
                                    iM21424l1 = C2503i.m3994a(iMo21383r, iMo21383r, iM21424l1);
                                } else {
                                    iM21424l1 = AbstractC17147e3.m21421i1((String) objM20848a) + iM21424l1;
                                }
                            }
                        } else {
                            for (int i25 = 0; i25 < size6; i25++) {
                                Object obj2 = list4.get(i25);
                                if (obj2 instanceof AbstractC17093X2) {
                                    int iMo21383r2 = ((AbstractC17093X2) obj2).mo21383r();
                                    iM21424l1 = C2503i.m3994a(iMo21383r2, iMo21383r2, iM21424l1);
                                } else {
                                    iM21424l1 = AbstractC17147e3.m21421i1((String) obj2) + iM21424l1;
                                }
                            }
                        }
                    }
                    iM3994a2 += iM21424l1;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 27:
                    List list5 = (List) unsafe.getObject(abstractC17045Q2, j10);
                    InterfaceC17156f4 interfaceC17156f4M21349D2 = c17087w3.m21349D(i14);
                    int size7 = list5.size();
                    if (size7 == 0) {
                        iM21424l3 = 0;
                    } else {
                        iM21424l3 = AbstractC17147e3.m21424l1(i18) * size7;
                        for (int i26 = 0; i26 < size7; i26++) {
                            Object obj3 = list5.get(i26);
                            if (obj3 instanceof C16997J3) {
                                int iM20879a2 = ((C16997J3) obj3).m20879a();
                                iM21424l3 = AbstractC17147e3.m21425m1(iM20879a2) + iM20879a2 + iM21424l3;
                            } else {
                                int iMo21244d2 = ((AbstractC17045Q2) ((InterfaceC17066T3) obj3)).mo21244d(interfaceC17156f4M21349D2);
                                iM21424l3 = C2503i.m3994a(iMo21244d2, iMo21244d2, iM21424l3);
                            }
                        }
                    }
                    iM3994a2 += iM21424l3;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 28:
                    List list6 = (List) unsafe.getObject(abstractC17045Q2, j10);
                    int size8 = list6.size();
                    if (size8 == 0) {
                        iM21424l1 = 0;
                    } else {
                        iM21424l1 = AbstractC17147e3.m21424l1(i18) * size8;
                        for (int i27 = 0; i27 < list6.size(); i27++) {
                            int iMo21383r3 = ((AbstractC17093X2) list6.get(i27)).mo21383r();
                            iM21424l1 = C2503i.m3994a(iMo21383r3, iMo21383r3, iM21424l1);
                        }
                    }
                    iM3994a2 += iM21424l1;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 29:
                    List list7 = (List) unsafe.getObject(abstractC17045Q2, j10);
                    size3 = list7.size();
                    if (size3 == 0) {
                        iM21424l1 = 0;
                    } else {
                        iM21517s = C17171h4.m21515q(list7);
                        iM21424l2 = AbstractC17147e3.m21424l1(i18);
                        iM21424l1 = (iM21424l2 * size3) + iM21517s;
                    }
                    iM3994a2 += iM21424l1;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 30:
                    List list8 = (List) unsafe.getObject(abstractC17045Q2, j10);
                    size3 = list8.size();
                    if (size3 == 0) {
                        iM21424l1 = 0;
                    } else {
                        iM21517s = C17171h4.m21503e(list8);
                        iM21424l2 = AbstractC17147e3.m21424l1(i18);
                        iM21424l1 = (iM21424l2 * size3) + iM21517s;
                    }
                    iM3994a2 += iM21424l1;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 31:
                    size2 = ((List) unsafe.getObject(abstractC17045Q2, j10)).size();
                    if (size2 == 0) {
                        i11 = 0;
                    } else {
                        iM21425m4 = AbstractC17147e3.m21425m1(i18 << 3) + 4;
                        i11 = iM21425m4 * size2;
                    }
                    iM3994a2 += i11;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 32:
                    size = ((List) unsafe.getObject(abstractC17045Q2, j10)).size();
                    if (size == 0) {
                        i12 = 0;
                    } else {
                        iM21425m3 = AbstractC17147e3.m21425m1(i18 << 3) + 8;
                        i12 = iM21425m3 * size;
                    }
                    iM3994a2 += i12;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 33:
                    List list9 = (List) unsafe.getObject(abstractC17045Q2, j10);
                    size3 = list9.size();
                    if (size3 == 0) {
                        iM21424l1 = 0;
                    } else {
                        iM21517s = C17171h4.m21511m(list9);
                        iM21424l2 = AbstractC17147e3.m21424l1(i18);
                        iM21424l1 = (iM21424l2 * size3) + iM21517s;
                    }
                    iM3994a2 += iM21424l1;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 34:
                    List list10 = (List) unsafe.getObject(abstractC17045Q2, j10);
                    size3 = list10.size();
                    if (size3 == 0) {
                        iM21424l1 = 0;
                    } else {
                        iM21517s = C17171h4.m21513o(list10);
                        iM21424l2 = AbstractC17147e3.m21424l1(i18);
                        iM21424l1 = (iM21424l2 * size3) + iM21517s;
                    }
                    iM3994a2 += iM21424l1;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 35:
                    size4 = ((List) unsafe.getObject(abstractC17045Q2, j10)).size() << 3;
                    if (size4 > 0) {
                        iM21424l4 = AbstractC17147e3.m21424l1(i18);
                        iM21425m5 = AbstractC17147e3.m21425m1(size4);
                        i11 = iM21425m5 + iM21424l4 + size4;
                        iM3994a2 += i11;
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 36:
                    size4 = ((List) unsafe.getObject(abstractC17045Q2, j10)).size() << 2;
                    if (size4 > 0) {
                        iM21424l4 = AbstractC17147e3.m21424l1(i18);
                        iM21425m5 = AbstractC17147e3.m21425m1(size4);
                        i11 = iM21425m5 + iM21424l4 + size4;
                        iM3994a2 += i11;
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 37:
                    size4 = C17171h4.m21509k((List) unsafe.getObject(abstractC17045Q2, j10));
                    if (size4 > 0) {
                        iM21424l4 = AbstractC17147e3.m21424l1(i18);
                        iM21425m5 = AbstractC17147e3.m21425m1(size4);
                        i11 = iM21425m5 + iM21424l4 + size4;
                        iM3994a2 += i11;
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 38:
                    size4 = C17171h4.m21517s((List) unsafe.getObject(abstractC17045Q2, j10));
                    if (size4 > 0) {
                        iM21424l4 = AbstractC17147e3.m21424l1(i18);
                        iM21425m5 = AbstractC17147e3.m21425m1(size4);
                        i11 = iM21425m5 + iM21424l4 + size4;
                        iM3994a2 += i11;
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 39:
                    size4 = C17171h4.m21507i((List) unsafe.getObject(abstractC17045Q2, j10));
                    if (size4 > 0) {
                        iM21424l4 = AbstractC17147e3.m21424l1(i18);
                        iM21425m5 = AbstractC17147e3.m21425m1(size4);
                        i11 = iM21425m5 + iM21424l4 + size4;
                        iM3994a2 += i11;
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 40:
                    size4 = ((List) unsafe.getObject(abstractC17045Q2, j10)).size() << 3;
                    if (size4 > 0) {
                        iM21424l4 = AbstractC17147e3.m21424l1(i18);
                        iM21425m5 = AbstractC17147e3.m21425m1(size4);
                        i11 = iM21425m5 + iM21424l4 + size4;
                        iM3994a2 += i11;
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 41:
                    size4 = ((List) unsafe.getObject(abstractC17045Q2, j10)).size() << 2;
                    if (size4 > 0) {
                        iM21424l4 = AbstractC17147e3.m21424l1(i18);
                        iM21425m5 = AbstractC17147e3.m21425m1(size4);
                        i11 = iM21425m5 + iM21424l4 + size4;
                        iM3994a2 += i11;
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 42:
                    size4 = ((List) unsafe.getObject(abstractC17045Q2, j10)).size();
                    if (size4 > 0) {
                        iM21424l4 = AbstractC17147e3.m21424l1(i18);
                        iM21425m5 = AbstractC17147e3.m21425m1(size4);
                        i11 = iM21425m5 + iM21424l4 + size4;
                        iM3994a2 += i11;
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 43:
                    size4 = C17171h4.m21515q((List) unsafe.getObject(abstractC17045Q2, j10));
                    if (size4 > 0) {
                        iM21424l4 = AbstractC17147e3.m21424l1(i18);
                        iM21425m5 = AbstractC17147e3.m21425m1(size4);
                        i11 = iM21425m5 + iM21424l4 + size4;
                        iM3994a2 += i11;
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 44:
                    size4 = C17171h4.m21503e((List) unsafe.getObject(abstractC17045Q2, j10));
                    if (size4 > 0) {
                        iM21424l4 = AbstractC17147e3.m21424l1(i18);
                        iM21425m5 = AbstractC17147e3.m21425m1(size4);
                        i11 = iM21425m5 + iM21424l4 + size4;
                        iM3994a2 += i11;
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 45:
                    size4 = ((List) unsafe.getObject(abstractC17045Q2, j10)).size() << 2;
                    if (size4 > 0) {
                        iM21424l4 = AbstractC17147e3.m21424l1(i18);
                        iM21425m5 = AbstractC17147e3.m21425m1(size4);
                        i11 = iM21425m5 + iM21424l4 + size4;
                        iM3994a2 += i11;
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 46:
                    size4 = ((List) unsafe.getObject(abstractC17045Q2, j10)).size() << 3;
                    if (size4 > 0) {
                        iM21424l4 = AbstractC17147e3.m21424l1(i18);
                        iM21425m5 = AbstractC17147e3.m21425m1(size4);
                        i11 = iM21425m5 + iM21424l4 + size4;
                        iM3994a2 += i11;
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 47:
                    size4 = C17171h4.m21511m((List) unsafe.getObject(abstractC17045Q2, j10));
                    if (size4 > 0) {
                        iM21424l4 = AbstractC17147e3.m21424l1(i18);
                        iM21425m5 = AbstractC17147e3.m21425m1(size4);
                        i11 = iM21425m5 + iM21424l4 + size4;
                        iM3994a2 += i11;
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 48:
                    size4 = C17171h4.m21513o((List) unsafe.getObject(abstractC17045Q2, j10));
                    if (size4 > 0) {
                        iM21424l4 = AbstractC17147e3.m21424l1(i18);
                        iM21425m5 = AbstractC17147e3.m21425m1(size4);
                        i11 = iM21425m5 + iM21424l4 + size4;
                        iM3994a2 += i11;
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 49:
                    List list11 = (List) unsafe.getObject(abstractC17045Q2, j10);
                    InterfaceC17156f4 interfaceC17156f4M21349D3 = c17087w3.m21349D(i14);
                    int size9 = list11.size();
                    if (size9 == 0) {
                        iM21420h1 = 0;
                    } else {
                        iM21420h1 = 0;
                        for (int i28 = 0; i28 < size9; i28++) {
                            iM21420h1 += AbstractC17147e3.m21420h1(i18, (InterfaceC17066T3) list11.get(i28), interfaceC17156f4M21349D3);
                        }
                    }
                    iM3994a2 += iM21420h1;
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 50:
                    C17046Q3 c17046q3 = (C17046Q3) unsafe.getObject(abstractC17045Q2, j10);
                    if (c17046q3.isEmpty()) {
                        continue;
                    } else {
                        Iterator it2 = c17046q3.entrySet().iterator();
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
                    if (c17087w3.m21371y(i18, i14, abstractC17045Q2)) {
                        iM3994a2 = C2503i.m3994a(i18 << 3, 8, iM3994a2);
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 52:
                    if (c17087w3.m21371y(i18, i14, abstractC17045Q2)) {
                        iM3994a2 = C2503i.m3994a(i18 << 3, 4, iM3994a2);
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 53:
                    if (c17087w3.m21371y(i18, i14, abstractC17045Q2)) {
                        long jM21341B = m21341B(j10, abstractC17045Q2);
                        iM21425m6 = AbstractC17147e3.m21425m1(i18 << 3);
                        iM21423k3 = AbstractC17147e3.m21423k1(jM21341B);
                        i12 = iM21423k3 + iM21425m6;
                        iM3994a2 += i12;
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 54:
                    if (c17087w3.m21371y(i18, i14, abstractC17045Q2)) {
                        long jM21341B2 = m21341B(j10, abstractC17045Q2);
                        iM21425m6 = AbstractC17147e3.m21425m1(i18 << 3);
                        iM21423k3 = AbstractC17147e3.m21423k1(jM21341B2);
                        i12 = iM21423k3 + iM21425m6;
                        iM3994a2 += i12;
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 55:
                    if (c17087w3.m21371y(i18, i14, abstractC17045Q2)) {
                        int iM21345w = m21345w(j10, abstractC17045Q2);
                        iM21425m7 = AbstractC17147e3.m21425m1(i18 << 3);
                        iM21423k4 = AbstractC17147e3.m21423k1(iM21345w);
                        iM3994a = iM21423k4 + iM21425m7;
                        iM3994a2 += iM3994a;
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 56:
                    if (c17087w3.m21371y(i18, i14, abstractC17045Q2)) {
                        iM3994a2 = C2503i.m3994a(i18 << 3, 8, iM3994a2);
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 57:
                    if (c17087w3.m21371y(i18, i14, abstractC17045Q2)) {
                        iM3994a2 = C2503i.m3994a(i18 << 3, 4, iM3994a2);
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 58:
                    if (c17087w3.m21371y(i18, i14, abstractC17045Q2)) {
                        iM3994a2 = C2503i.m3994a(i18 << 3, 1, iM3994a2);
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 59:
                    if (c17087w3.m21371y(i18, i14, abstractC17045Q2)) {
                        Object object3 = unsafe.getObject(abstractC17045Q2, j10);
                        if (object3 instanceof AbstractC17093X2) {
                            iM3994a = AbstractC17147e3.m21422j1(i18, (AbstractC17093X2) object3);
                        } else {
                            iM21425m7 = AbstractC17147e3.m21425m1(i18 << 3);
                            iM21423k4 = AbstractC17147e3.m21421i1((String) object3);
                            iM3994a = iM21423k4 + iM21425m7;
                        }
                        iM3994a2 += iM3994a;
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 60:
                    if (c17087w3.m21371y(i18, i14, abstractC17045Q2)) {
                        Object object4 = unsafe.getObject(abstractC17045Q2, j10);
                        InterfaceC17156f4 interfaceC17156f4M21349D4 = c17087w3.m21349D(i14);
                        if (object4 instanceof C16997J3) {
                            int iM21425m10 = AbstractC17147e3.m21425m1(i18 << 3);
                            int iM20879a3 = ((C16997J3) object4).m20879a();
                            iM3994a = C2503i.m3994a(iM20879a3, iM20879a3, iM21425m10);
                        } else {
                            int iM21425m11 = AbstractC17147e3.m21425m1(i18 << 3);
                            int iMo21244d3 = ((AbstractC17045Q2) ((InterfaceC17066T3) object4)).mo21244d(interfaceC17156f4M21349D4);
                            iM3994a = C2503i.m3994a(iMo21244d3, iMo21244d3, iM21425m11);
                        }
                        iM3994a2 += iM3994a;
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 61:
                    if (c17087w3.m21371y(i18, i14, abstractC17045Q2)) {
                        iM3994a = AbstractC17147e3.m21422j1(i18, (AbstractC17093X2) unsafe.getObject(abstractC17045Q2, j10));
                        iM3994a2 += iM3994a;
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 62:
                    if (c17087w3.m21371y(i18, i14, abstractC17045Q2)) {
                        iM3994a = AbstractC17147e3.m21426n1(i18, m21345w(j10, abstractC17045Q2));
                        iM3994a2 += iM3994a;
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 63:
                    if (c17087w3.m21371y(i18, i14, abstractC17045Q2)) {
                        int iM21345w2 = m21345w(j10, abstractC17045Q2);
                        iM21425m7 = AbstractC17147e3.m21425m1(i18 << 3);
                        iM21423k4 = AbstractC17147e3.m21423k1(iM21345w2);
                        iM3994a = iM21423k4 + iM21425m7;
                        iM3994a2 += iM3994a;
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 64:
                    if (c17087w3.m21371y(i18, i14, abstractC17045Q2)) {
                        iM3994a2 = C2503i.m3994a(i18 << 3, 4, iM3994a2);
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 65:
                    if (c17087w3.m21371y(i18, i14, abstractC17045Q2)) {
                        iM3994a2 = C2503i.m3994a(i18 << 3, 8, iM3994a2);
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 66:
                    if (c17087w3.m21371y(i18, i14, abstractC17045Q2)) {
                        int iM21345w3 = m21345w(j10, abstractC17045Q2);
                        iM3994a2 = C2503i.m3994a((iM21345w3 >> 31) ^ (iM21345w3 << 1), AbstractC17147e3.m21425m1(i18 << 3), iM3994a2);
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 67:
                    if (c17087w3.m21371y(i18, i14, abstractC17045Q2)) {
                        long jM21341B3 = m21341B(j10, abstractC17045Q2);
                        iM21425m6 = AbstractC17147e3.m21425m1(i18 << 3);
                        iM21423k3 = AbstractC17147e3.m21423k1((jM21341B3 >> 63) ^ (jM21341B3 << 1));
                        i12 = iM21423k3 + iM21425m6;
                        iM3994a2 += i12;
                    }
                    i14 += 3;
                    i13 = 1048575;
                    break;
                case 68:
                    if (c17087w3.m21371y(i18, i14, abstractC17045Q2)) {
                        iM3994a = AbstractC17147e3.m21420h1(i18, (InterfaceC17066T3) unsafe.getObject(abstractC17045Q2, j10), c17087w3.m21349D(i14));
                        iM3994a2 += iM3994a;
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
    @Override // com.google.android.gms.internal.measurement.InterfaceC17156f4
    /* JADX INFO: renamed from: f */
    public final void mo21356f(T t9, InterfaceC16956D4 interfaceC16956D4) throws IOException {
        Map.Entry entry;
        char c10;
        int i10;
        int i11;
        int i12;
        boolean z10;
        C17087W3<T> c17087w3 = this;
        interfaceC16956D4.getClass();
        boolean z11 = c17087w3.f55085f;
        C17191k3 c17191k3 = c17087w3.f55089j;
        if (z11) {
            c17191k3.getClass();
            C17205m3<AbstractC17254t3.c> c17205m3 = ((AbstractC17254t3.d) t9).zzc;
            if (c17205m3.f55265a.isEmpty()) {
                entry = null;
            } else {
                entry = (Map.Entry) c17205m3.m21609d().next();
            }
        } else {
            entry = null;
        }
        Map.Entry entry2 = entry;
        int[] iArr = c17087w3.f55080a;
        int length = iArr.length;
        Unsafe unsafe = f55079l;
        int i13 = 0;
        int i14 = 1048575;
        int i15 = 0;
        while (i13 < length) {
            int iM21370v = c17087w3.m21370v(i13);
            int i16 = iArr[i13];
            int i17 = (267386880 & iM21370v) >>> 20;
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
                c17191k3.getClass();
                throw new NoSuchMethodError();
            }
            long j10 = iM21370v & 1048575;
            C17191k3 c17191k4 = c17191k3;
            switch (i17) {
                case 0:
                    if (c17087w3.m21367s(t9, i13, i14, i15, i10)) {
                        double dMo21656a = C17234q4.f55307c.mo21656a(j10, t9);
                        AbstractC17147e3.a aVar = ((C17163g3) interfaceC16956D4).f55198a;
                        aVar.getClass();
                        aVar.m21438u1(i16, Double.doubleToRawLongBits(dMo21656a));
                    }
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 1:
                    if (c17087w3.m21367s(t9, i13, i14, i15, i10)) {
                        float fMo21661h = C17234q4.f55307c.mo21661h(j10, t9);
                        AbstractC17147e3.a aVar2 = ((C17163g3) interfaceC16956D4).f55198a;
                        aVar2.getClass();
                        aVar2.m21437t1(i16, Float.floatToRawIntBits(fMo21661h));
                    }
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 2:
                    if (c17087w3.m21367s(t9, i13, i14, i15, i10)) {
                        ((C17163g3) interfaceC16956D4).f55198a.m21429C1(i16, unsafe.getLong(t9, j10));
                    }
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 3:
                    if (c17087w3.m21367s(t9, i13, i14, i15, i10)) {
                        ((C17163g3) interfaceC16956D4).f55198a.m21429C1(i16, unsafe.getLong(t9, j10));
                    }
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 4:
                    if (c17087w3.m21367s(t9, i13, i14, i15, i10)) {
                        ((C17163g3) interfaceC16956D4).f55198a.m21428B1(i16, unsafe.getInt(t9, j10));
                    }
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 5:
                    if (c17087w3.m21367s(t9, i13, i14, i15, i10)) {
                        ((C17163g3) interfaceC16956D4).f55198a.m21438u1(i16, unsafe.getLong(t9, j10));
                    }
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 6:
                    if (c17087w3.m21367s(t9, i13, i14, i15, i10)) {
                        ((C17163g3) interfaceC16956D4).f55198a.m21437t1(i16, unsafe.getInt(t9, j10));
                    }
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 7:
                    if (c17087w3.m21367s(t9, i13, i14, i15, i10)) {
                        ((C17163g3) interfaceC16956D4).f55198a.m21441x1(i16, C17234q4.f55307c.mo21662i(j10, t9));
                    }
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 8:
                    if (c17087w3.m21367s(t9, i13, i14, i15, i10)) {
                        Object object = unsafe.getObject(t9, j10);
                        if (object instanceof String) {
                            ((C17163g3) interfaceC16956D4).f55198a.m21440w1(i16, (String) object);
                        } else {
                            ((C17163g3) interfaceC16956D4).f55198a.m21439v1(i16, (AbstractC17093X2) object);
                        }
                    }
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 9:
                    if (c17087w3.m21367s(t9, i13, i14, i15, i10)) {
                        Object object2 = unsafe.getObject(t9, j10);
                        InterfaceC17156f4 interfaceC17156f4M21349D = c17087w3.m21349D(i13);
                        InterfaceC17066T3 interfaceC17066T3 = (InterfaceC17066T3) object2;
                        AbstractC17147e3.a aVar3 = ((C17163g3) interfaceC16956D4).f55198a;
                        aVar3.m21432F1(i16, 2);
                        aVar3.m21431E1(((AbstractC17045Q2) interfaceC17066T3).mo21244d(interfaceC17156f4M21349D));
                        interfaceC17156f4M21349D.mo21356f(interfaceC17066T3, aVar3.f55168b);
                    }
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 10:
                    if (c17087w3.m21367s(t9, i13, i14, i15, i10)) {
                        ((C17163g3) interfaceC16956D4).f55198a.m21439v1(i16, (AbstractC17093X2) unsafe.getObject(t9, j10));
                    }
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 11:
                    if (c17087w3.m21367s(t9, i13, i14, i15, i10)) {
                        ((C17163g3) interfaceC16956D4).f55198a.m21433G1(i16, unsafe.getInt(t9, j10));
                    }
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 12:
                    if (c17087w3.m21367s(t9, i13, i14, i15, i10)) {
                        ((C17163g3) interfaceC16956D4).f55198a.m21428B1(i16, unsafe.getInt(t9, j10));
                    }
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 13:
                    if (c17087w3.m21367s(t9, i13, i14, i15, i10)) {
                        ((C17163g3) interfaceC16956D4).f55198a.m21437t1(i16, unsafe.getInt(t9, j10));
                    }
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 14:
                    if (c17087w3.m21367s(t9, i13, i14, i15, i10)) {
                        ((C17163g3) interfaceC16956D4).f55198a.m21438u1(i16, unsafe.getLong(t9, j10));
                    }
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 15:
                    if (c17087w3.m21367s(t9, i13, i14, i15, i10)) {
                        int i20 = unsafe.getInt(t9, j10);
                        ((C17163g3) interfaceC16956D4).f55198a.m21433G1(i16, (i20 >> 31) ^ (i20 << 1));
                    }
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 16:
                    if (c17087w3.m21367s(t9, i13, i14, i15, i10)) {
                        long j11 = unsafe.getLong(t9, j10);
                        ((C17163g3) interfaceC16956D4).f55198a.m21429C1(i16, (j11 >> 63) ^ (j11 << 1));
                    }
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 17:
                    if (c17087w3.m21367s(t9, i13, i14, i15, i10)) {
                        ((C17163g3) interfaceC16956D4).m21465a(i16, unsafe.getObject(t9, j10), c17087w3.m21349D(i13));
                    }
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 18:
                    i11 = i13;
                    C17171h4.m21504f(iArr[i11], (List) unsafe.getObject(t9, j10), interfaceC16956D4, false);
                    i13 = i11;
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 19:
                    i11 = i13;
                    C17171h4.m21510l(iArr[i11], (List) unsafe.getObject(t9, j10), interfaceC16956D4, false);
                    i13 = i11;
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 20:
                    i11 = i13;
                    C17171h4.m21514p(iArr[i11], (List) unsafe.getObject(t9, j10), interfaceC16956D4, false);
                    i13 = i11;
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 21:
                    i11 = i13;
                    C17171h4.m21522x(iArr[i11], (List) unsafe.getObject(t9, j10), interfaceC16956D4, false);
                    i13 = i11;
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 22:
                    i11 = i13;
                    C17171h4.m21512n(iArr[i11], (List) unsafe.getObject(t9, j10), interfaceC16956D4, false);
                    i13 = i11;
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 23:
                    i11 = i13;
                    C17171h4.m21508j(iArr[i11], (List) unsafe.getObject(t9, j10), interfaceC16956D4, false);
                    i13 = i11;
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 24:
                    i11 = i13;
                    C17171h4.m21506h(iArr[i11], (List) unsafe.getObject(t9, j10), interfaceC16956D4, false);
                    i13 = i11;
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 25:
                    i11 = i13;
                    C17171h4.m21499a(iArr[i11], (List) unsafe.getObject(t9, j10), interfaceC16956D4, false);
                    i13 = i11;
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 26:
                    i12 = i13;
                    int i21 = iArr[i12];
                    List list = (List) unsafe.getObject(t9, j10);
                    if (list != null && !list.isEmpty()) {
                        boolean z12 = list instanceof InterfaceC16990I3;
                        AbstractC17147e3.a aVar4 = ((C17163g3) interfaceC16956D4).f55198a;
                        if (z12) {
                            InterfaceC16990I3 interfaceC16990I3 = (InterfaceC16990I3) list;
                            for (int i22 = 0; i22 < list.size(); i22++) {
                                Object objM20848a = interfaceC16990I3.m20848a();
                                if (objM20848a instanceof String) {
                                    aVar4.m21440w1(i21, (String) objM20848a);
                                } else {
                                    aVar4.m21439v1(i21, (AbstractC17093X2) objM20848a);
                                }
                            }
                        } else {
                            for (int i23 = 0; i23 < list.size(); i23++) {
                                aVar4.m21440w1(i21, (String) list.get(i23));
                            }
                        }
                    }
                    i13 = i12;
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 27:
                    int i24 = iArr[i13];
                    List list2 = (List) unsafe.getObject(t9, j10);
                    InterfaceC17156f4 interfaceC17156f4M21349D2 = c17087w3.m21349D(i13);
                    if (list2 != null && !list2.isEmpty()) {
                        C17163g3 c17163g3 = (C17163g3) interfaceC16956D4;
                        int i25 = 0;
                        while (i25 < list2.size()) {
                            InterfaceC17066T3 interfaceC17066T4 = (InterfaceC17066T3) list2.get(i25);
                            AbstractC17147e3.a aVar5 = c17163g3.f55198a;
                            aVar5.m21432F1(i24, 2);
                            aVar5.m21431E1(((AbstractC17045Q2) interfaceC17066T4).mo21244d(interfaceC17156f4M21349D2));
                            interfaceC17156f4M21349D2.mo21356f(interfaceC17066T4, aVar5.f55168b);
                            i25++;
                            i13 = i13;
                        }
                    }
                    i12 = i13;
                    i13 = i12;
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 28:
                    int i26 = iArr[i13];
                    List list3 = (List) unsafe.getObject(t9, j10);
                    if (list3 != null && !list3.isEmpty()) {
                        C17163g3 c17163g4 = (C17163g3) interfaceC16956D4;
                        for (int i27 = 0; i27 < list3.size(); i27++) {
                            c17163g4.f55198a.m21439v1(i26, (AbstractC17093X2) list3.get(i27));
                        }
                    }
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 29:
                    z10 = false;
                    C17171h4.m21521w(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC16956D4, false);
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 30:
                    z10 = false;
                    C17171h4.m21505g(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC16956D4, false);
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 31:
                    z10 = false;
                    C17171h4.m21516r(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC16956D4, false);
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 32:
                    z10 = false;
                    C17171h4.m21518t(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC16956D4, false);
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 33:
                    z10 = false;
                    C17171h4.m21519u(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC16956D4, false);
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 34:
                    z10 = false;
                    C17171h4.m21520v(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC16956D4, false);
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 35:
                    C17171h4.m21504f(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC16956D4, c10);
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 36:
                    C17171h4.m21510l(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC16956D4, c10);
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 37:
                    C17171h4.m21514p(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC16956D4, c10);
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 38:
                    C17171h4.m21522x(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC16956D4, c10);
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 39:
                    C17171h4.m21512n(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC16956D4, c10);
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 40:
                    C17171h4.m21508j(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC16956D4, c10);
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 41:
                    C17171h4.m21506h(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC16956D4, c10);
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 42:
                    C17171h4.m21499a(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC16956D4, c10);
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 43:
                    C17171h4.m21521w(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC16956D4, c10);
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 44:
                    C17171h4.m21505g(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC16956D4, c10);
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 45:
                    C17171h4.m21516r(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC16956D4, c10);
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 46:
                    C17171h4.m21518t(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC16956D4, c10);
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 47:
                    C17171h4.m21519u(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC16956D4, c10);
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 48:
                    C17171h4.m21520v(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC16956D4, c10);
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 49:
                    int i28 = iArr[i13];
                    List list4 = (List) unsafe.getObject(t9, j10);
                    InterfaceC17156f4 interfaceC17156f4M21349D3 = c17087w3.m21349D(i13);
                    if (list4 != null && !list4.isEmpty()) {
                        C17163g3 c17163g5 = (C17163g3) interfaceC16956D4;
                        for (int i29 = 0; i29 < list4.size(); i29++) {
                            c17163g5.m21465a(i28, list4.get(i29), interfaceC17156f4M21349D3);
                        }
                    }
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 50:
                    if (unsafe.getObject(t9, j10) != null) {
                        throw new NoSuchMethodError();
                    }
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 51:
                    if (c17087w3.m21371y(i16, i13, t9)) {
                        double dDoubleValue = ((Double) C17234q4.m21655j(j10, t9)).doubleValue();
                        AbstractC17147e3.a aVar6 = ((C17163g3) interfaceC16956D4).f55198a;
                        aVar6.getClass();
                        aVar6.m21438u1(i16, Double.doubleToRawLongBits(dDoubleValue));
                    }
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 52:
                    if (c17087w3.m21371y(i16, i13, t9)) {
                        float fFloatValue = ((Float) C17234q4.m21655j(j10, t9)).floatValue();
                        AbstractC17147e3.a aVar7 = ((C17163g3) interfaceC16956D4).f55198a;
                        aVar7.getClass();
                        aVar7.m21437t1(i16, Float.floatToRawIntBits(fFloatValue));
                    }
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 53:
                    if (c17087w3.m21371y(i16, i13, t9)) {
                        ((C17163g3) interfaceC16956D4).f55198a.m21429C1(i16, m21341B(j10, t9));
                    }
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 54:
                    if (c17087w3.m21371y(i16, i13, t9)) {
                        ((C17163g3) interfaceC16956D4).f55198a.m21429C1(i16, m21341B(j10, t9));
                    }
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 55:
                    if (c17087w3.m21371y(i16, i13, t9)) {
                        ((C17163g3) interfaceC16956D4).f55198a.m21428B1(i16, m21345w(j10, t9));
                    }
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 56:
                    if (c17087w3.m21371y(i16, i13, t9)) {
                        ((C17163g3) interfaceC16956D4).f55198a.m21438u1(i16, m21341B(j10, t9));
                    }
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 57:
                    if (c17087w3.m21371y(i16, i13, t9)) {
                        ((C17163g3) interfaceC16956D4).f55198a.m21437t1(i16, m21345w(j10, t9));
                    }
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 58:
                    if (c17087w3.m21371y(i16, i13, t9)) {
                        ((C17163g3) interfaceC16956D4).f55198a.m21441x1(i16, ((Boolean) C17234q4.m21655j(j10, t9)).booleanValue());
                    }
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 59:
                    if (c17087w3.m21371y(i16, i13, t9)) {
                        Object object3 = unsafe.getObject(t9, j10);
                        if (object3 instanceof String) {
                            ((C17163g3) interfaceC16956D4).f55198a.m21440w1(i16, (String) object3);
                        } else {
                            ((C17163g3) interfaceC16956D4).f55198a.m21439v1(i16, (AbstractC17093X2) object3);
                        }
                    }
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 60:
                    if (c17087w3.m21371y(i16, i13, t9)) {
                        Object object4 = unsafe.getObject(t9, j10);
                        InterfaceC17156f4 interfaceC17156f4M21349D4 = c17087w3.m21349D(i13);
                        InterfaceC17066T3 interfaceC17066T5 = (InterfaceC17066T3) object4;
                        AbstractC17147e3.a aVar8 = ((C17163g3) interfaceC16956D4).f55198a;
                        aVar8.m21432F1(i16, 2);
                        aVar8.m21431E1(((AbstractC17045Q2) interfaceC17066T5).mo21244d(interfaceC17156f4M21349D4));
                        interfaceC17156f4M21349D4.mo21356f(interfaceC17066T5, aVar8.f55168b);
                    }
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 61:
                    if (c17087w3.m21371y(i16, i13, t9)) {
                        ((C17163g3) interfaceC16956D4).f55198a.m21439v1(i16, (AbstractC17093X2) unsafe.getObject(t9, j10));
                    }
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 62:
                    if (c17087w3.m21371y(i16, i13, t9)) {
                        ((C17163g3) interfaceC16956D4).f55198a.m21433G1(i16, m21345w(j10, t9));
                    }
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 63:
                    if (c17087w3.m21371y(i16, i13, t9)) {
                        ((C17163g3) interfaceC16956D4).f55198a.m21428B1(i16, m21345w(j10, t9));
                    }
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 64:
                    if (c17087w3.m21371y(i16, i13, t9)) {
                        ((C17163g3) interfaceC16956D4).f55198a.m21437t1(i16, m21345w(j10, t9));
                    }
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 65:
                    if (c17087w3.m21371y(i16, i13, t9)) {
                        ((C17163g3) interfaceC16956D4).f55198a.m21438u1(i16, m21341B(j10, t9));
                    }
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 66:
                    if (c17087w3.m21371y(i16, i13, t9)) {
                        int iM21345w = m21345w(j10, t9);
                        ((C17163g3) interfaceC16956D4).f55198a.m21433G1(i16, (iM21345w >> 31) ^ (iM21345w << 1));
                    }
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 67:
                    if (c17087w3.m21371y(i16, i13, t9)) {
                        long jM21341B = m21341B(j10, t9);
                        ((C17163g3) interfaceC16956D4).f55198a.m21429C1(i16, (jM21341B << c10) ^ (jM21341B >> 63));
                    }
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                case 68:
                    if (c17087w3.m21371y(i16, i13, t9)) {
                        ((C17163g3) interfaceC16956D4).m21465a(i16, unsafe.getObject(t9, j10), c17087w3.m21349D(i13));
                    }
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
                default:
                    i13 += 3;
                    c17087w3 = this;
                    c17191k3 = c17191k4;
                    break;
            }
        }
        C17191k3 c17191k5 = c17191k3;
        if (entry2 != null) {
            c17191k5.getClass();
            throw new NoSuchMethodError();
        }
        ((AbstractC17254t3) t9).zzb.m21628d(interfaceC16956D4);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17156f4
    /* JADX INFO: renamed from: g */
    public final void mo21357g(T t9, byte[] bArr, int i10, int i11, C17086W2 c17086w2) throws IOException {
        m21361k(t9, bArr, i10, i11, 0, c17086w2);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003c  */
    @Override // com.google.android.gms.internal.measurement.InterfaceC17156f4
    /* JADX INFO: renamed from: h */
    public final boolean mo21358h(AbstractC17254t3 abstractC17254t3, AbstractC17254t3 abstractC17254t4) {
        int[] iArr = this.f55080a;
        int length = iArr.length;
        int i10 = 0;
        while (true) {
            boolean zM21502d = true;
            if (i10 < length) {
                int iM21370v = m21370v(i10);
                long j10 = iM21370v & 1048575;
                switch ((iM21370v & 267386880) >>> 20) {
                    case 0:
                        if (!m21347A(abstractC17254t3, abstractC17254t4, i10)) {
                            zM21502d = false;
                        } else {
                            C17234q4.b bVar = C17234q4.f55307c;
                            if (Double.doubleToLongBits(bVar.mo21656a(j10, abstractC17254t3)) != Double.doubleToLongBits(bVar.mo21656a(j10, abstractC17254t4))) {
                                zM21502d = false;
                            }
                        }
                        break;
                    case 1:
                        if (!m21347A(abstractC17254t3, abstractC17254t4, i10)) {
                            zM21502d = false;
                        } else {
                            C17234q4.b bVar2 = C17234q4.f55307c;
                            if (Float.floatToIntBits(bVar2.mo21661h(j10, abstractC17254t3)) != Float.floatToIntBits(bVar2.mo21661h(j10, abstractC17254t4))) {
                                zM21502d = false;
                            }
                        }
                        break;
                    case 2:
                        if (!m21347A(abstractC17254t3, abstractC17254t4, i10)) {
                            zM21502d = false;
                        } else {
                            C17234q4.b bVar3 = C17234q4.f55307c;
                            if (bVar3.m21666k(j10, abstractC17254t3) != bVar3.m21666k(j10, abstractC17254t4)) {
                                zM21502d = false;
                            }
                        }
                        break;
                    case 3:
                        if (!m21347A(abstractC17254t3, abstractC17254t4, i10)) {
                            zM21502d = false;
                        } else {
                            C17234q4.b bVar4 = C17234q4.f55307c;
                            if (bVar4.m21666k(j10, abstractC17254t3) != bVar4.m21666k(j10, abstractC17254t4)) {
                                zM21502d = false;
                            }
                        }
                        break;
                    case 4:
                        if (!m21347A(abstractC17254t3, abstractC17254t4, i10)) {
                            zM21502d = false;
                        } else {
                            C17234q4.b bVar5 = C17234q4.f55307c;
                            if (bVar5.m21665j(j10, abstractC17254t3) != bVar5.m21665j(j10, abstractC17254t4)) {
                                zM21502d = false;
                            }
                        }
                        break;
                    case 5:
                        if (!m21347A(abstractC17254t3, abstractC17254t4, i10)) {
                            zM21502d = false;
                        } else {
                            C17234q4.b bVar6 = C17234q4.f55307c;
                            if (bVar6.m21666k(j10, abstractC17254t3) != bVar6.m21666k(j10, abstractC17254t4)) {
                                zM21502d = false;
                            }
                        }
                        break;
                    case 6:
                        if (!m21347A(abstractC17254t3, abstractC17254t4, i10)) {
                            zM21502d = false;
                        } else {
                            C17234q4.b bVar7 = C17234q4.f55307c;
                            if (bVar7.m21665j(j10, abstractC17254t3) != bVar7.m21665j(j10, abstractC17254t4)) {
                                zM21502d = false;
                            }
                        }
                        break;
                    case 7:
                        if (!m21347A(abstractC17254t3, abstractC17254t4, i10)) {
                            zM21502d = false;
                        } else {
                            C17234q4.b bVar8 = C17234q4.f55307c;
                            if (bVar8.mo21662i(j10, abstractC17254t3) != bVar8.mo21662i(j10, abstractC17254t4)) {
                                zM21502d = false;
                            }
                        }
                        break;
                    case 8:
                        if (!m21347A(abstractC17254t3, abstractC17254t4, i10) || !C17171h4.m21502d(C17234q4.m21655j(j10, abstractC17254t3), C17234q4.m21655j(j10, abstractC17254t4))) {
                            zM21502d = false;
                        }
                        break;
                    case 9:
                        if (!m21347A(abstractC17254t3, abstractC17254t4, i10) || !C17171h4.m21502d(C17234q4.m21655j(j10, abstractC17254t3), C17234q4.m21655j(j10, abstractC17254t4))) {
                            zM21502d = false;
                        }
                        break;
                    case 10:
                        if (!m21347A(abstractC17254t3, abstractC17254t4, i10) || !C17171h4.m21502d(C17234q4.m21655j(j10, abstractC17254t3), C17234q4.m21655j(j10, abstractC17254t4))) {
                            zM21502d = false;
                        }
                        break;
                    case 11:
                        if (!m21347A(abstractC17254t3, abstractC17254t4, i10)) {
                            zM21502d = false;
                        } else {
                            C17234q4.b bVar9 = C17234q4.f55307c;
                            if (bVar9.m21665j(j10, abstractC17254t3) != bVar9.m21665j(j10, abstractC17254t4)) {
                                zM21502d = false;
                            }
                        }
                        break;
                    case 12:
                        if (!m21347A(abstractC17254t3, abstractC17254t4, i10)) {
                            zM21502d = false;
                        } else {
                            C17234q4.b bVar10 = C17234q4.f55307c;
                            if (bVar10.m21665j(j10, abstractC17254t3) != bVar10.m21665j(j10, abstractC17254t4)) {
                                zM21502d = false;
                            }
                        }
                        break;
                    case 13:
                        if (!m21347A(abstractC17254t3, abstractC17254t4, i10)) {
                            zM21502d = false;
                        } else {
                            C17234q4.b bVar11 = C17234q4.f55307c;
                            if (bVar11.m21665j(j10, abstractC17254t3) != bVar11.m21665j(j10, abstractC17254t4)) {
                                zM21502d = false;
                            }
                        }
                        break;
                    case 14:
                        if (!m21347A(abstractC17254t3, abstractC17254t4, i10)) {
                            zM21502d = false;
                        } else {
                            C17234q4.b bVar12 = C17234q4.f55307c;
                            if (bVar12.m21666k(j10, abstractC17254t3) != bVar12.m21666k(j10, abstractC17254t4)) {
                                zM21502d = false;
                            }
                        }
                        break;
                    case 15:
                        if (!m21347A(abstractC17254t3, abstractC17254t4, i10)) {
                            zM21502d = false;
                        } else {
                            C17234q4.b bVar13 = C17234q4.f55307c;
                            if (bVar13.m21665j(j10, abstractC17254t3) != bVar13.m21665j(j10, abstractC17254t4)) {
                                zM21502d = false;
                            }
                        }
                        break;
                    case 16:
                        if (!m21347A(abstractC17254t3, abstractC17254t4, i10)) {
                            zM21502d = false;
                        } else {
                            C17234q4.b bVar14 = C17234q4.f55307c;
                            if (bVar14.m21666k(j10, abstractC17254t3) != bVar14.m21666k(j10, abstractC17254t4)) {
                                zM21502d = false;
                            }
                        }
                        break;
                    case 17:
                        if (!m21347A(abstractC17254t3, abstractC17254t4, i10) || !C17171h4.m21502d(C17234q4.m21655j(j10, abstractC17254t3), C17234q4.m21655j(j10, abstractC17254t4))) {
                            zM21502d = false;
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
                        zM21502d = C17171h4.m21502d(C17234q4.m21655j(j10, abstractC17254t3), C17234q4.m21655j(j10, abstractC17254t4));
                        break;
                    case 50:
                        zM21502d = C17171h4.m21502d(C17234q4.m21655j(j10, abstractC17254t3), C17234q4.m21655j(j10, abstractC17254t4));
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
                        C17234q4.b bVar15 = C17234q4.f55307c;
                        if (bVar15.m21665j(j11, abstractC17254t3) != bVar15.m21665j(j11, abstractC17254t4) || !C17171h4.m21502d(C17234q4.m21655j(j10, abstractC17254t3), C17234q4.m21655j(j10, abstractC17254t4))) {
                            zM21502d = false;
                        }
                        break;
                }
                if (zM21502d) {
                    i10 += 3;
                }
            } else if (abstractC17254t3.zzb.equals(abstractC17254t4.zzb)) {
                if (!this.f55085f) {
                    return true;
                }
                C17191k3 c17191k3 = this.f55089j;
                c17191k3.getClass();
                C17205m3<AbstractC17254t3.c> c17205m3 = ((AbstractC17254t3.d) abstractC17254t3).zzc;
                c17191k3.getClass();
                return c17205m3.equals(((AbstractC17254t3.d) abstractC17254t4).zzc);
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17156f4
    /* JADX INFO: renamed from: i */
    public final void mo21359i(T t9, T t10) {
        T t11;
        if (!m21342F(t9)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(t9)));
        }
        t10.getClass();
        int i10 = 0;
        while (true) {
            int[] iArr = this.f55080a;
            if (i10 >= iArr.length) {
                T t12 = t9;
                C17171h4.m21501c(t12, t10);
                if (this.f55085f) {
                    C17171h4.m21500b(this.f55089j, t12, t10);
                    return;
                }
                return;
            }
            int iM21370v = m21370v(i10);
            long j10 = iM21370v & 1048575;
            int i11 = iArr[i10];
            switch ((iM21370v & 267386880) >>> 20) {
                case 0:
                    t11 = t9;
                    if (m21372z(i10, t10)) {
                        C17234q4.b bVar = C17234q4.f55307c;
                        bVar.mo21658d(t11, j10, bVar.mo21656a(j10, t10));
                        m21368t(i10, t11);
                        continue;
                    }
                    i10 += 3;
                    t9 = t11;
                    break;
                case 1:
                    t11 = t9;
                    if (m21372z(i10, t10)) {
                        C17234q4.b bVar2 = C17234q4.f55307c;
                        bVar2.mo21659e(t11, j10, bVar2.mo21661h(j10, t10));
                        m21368t(i10, t11);
                    } else {
                        continue;
                    }
                    i10 += 3;
                    t9 = t11;
                    break;
                case 2:
                    t11 = t9;
                    if (m21372z(i10, t10)) {
                        C17234q4.b bVar3 = C17234q4.f55307c;
                        bVar3.m21664f(t11, j10, bVar3.m21666k(j10, t10));
                        m21368t(i10, t11);
                    } else {
                        continue;
                    }
                    i10 += 3;
                    t9 = t11;
                    break;
                case 3:
                    t11 = t9;
                    if (m21372z(i10, t10)) {
                        C17234q4.b bVar4 = C17234q4.f55307c;
                        bVar4.m21664f(t11, j10, bVar4.m21666k(j10, t10));
                        m21368t(i10, t11);
                    } else {
                        continue;
                    }
                    i10 += 3;
                    t9 = t11;
                    break;
                case 4:
                    t11 = t9;
                    if (m21372z(i10, t10)) {
                        C17234q4.m21647b(C17234q4.f55307c.m21665j(j10, t10), j10, t11);
                        m21368t(i10, t11);
                    } else {
                        continue;
                    }
                    i10 += 3;
                    t9 = t11;
                    break;
                case 5:
                    t11 = t9;
                    if (m21372z(i10, t10)) {
                        C17234q4.b bVar5 = C17234q4.f55307c;
                        bVar5.m21664f(t11, j10, bVar5.m21666k(j10, t10));
                        m21368t(i10, t11);
                    } else {
                        continue;
                    }
                    i10 += 3;
                    t9 = t11;
                    break;
                case 6:
                    t11 = t9;
                    if (m21372z(i10, t10)) {
                        C17234q4.m21647b(C17234q4.f55307c.m21665j(j10, t10), j10, t11);
                        m21368t(i10, t11);
                    } else {
                        continue;
                    }
                    i10 += 3;
                    t9 = t11;
                    break;
                case 7:
                    t11 = t9;
                    if (m21372z(i10, t10)) {
                        C17234q4.b bVar6 = C17234q4.f55307c;
                        bVar6.mo21660g(bVar6.mo21662i(j10, t10), j10, t11);
                        m21368t(i10, t11);
                    } else {
                        continue;
                    }
                    i10 += 3;
                    t9 = t11;
                    break;
                case 8:
                    t11 = t9;
                    if (m21372z(i10, t10)) {
                        C17234q4.m21648c(j10, t11, C17234q4.m21655j(j10, t10));
                        m21368t(i10, t11);
                    } else {
                        continue;
                    }
                    i10 += 3;
                    t9 = t11;
                    break;
                case 9:
                    t11 = t9;
                    m21366r(t11, t10, i10);
                    continue;
                    i10 += 3;
                    t9 = t11;
                    break;
                case 10:
                    t11 = t9;
                    if (m21372z(i10, t10)) {
                        C17234q4.m21648c(j10, t11, C17234q4.m21655j(j10, t10));
                        m21368t(i10, t11);
                    } else {
                        continue;
                    }
                    i10 += 3;
                    t9 = t11;
                    break;
                case 11:
                    t11 = t9;
                    if (m21372z(i10, t10)) {
                        C17234q4.m21647b(C17234q4.f55307c.m21665j(j10, t10), j10, t11);
                        m21368t(i10, t11);
                    } else {
                        continue;
                    }
                    i10 += 3;
                    t9 = t11;
                    break;
                case 12:
                    t11 = t9;
                    if (m21372z(i10, t10)) {
                        C17234q4.m21647b(C17234q4.f55307c.m21665j(j10, t10), j10, t11);
                        m21368t(i10, t11);
                    } else {
                        continue;
                    }
                    i10 += 3;
                    t9 = t11;
                    break;
                case 13:
                    t11 = t9;
                    if (m21372z(i10, t10)) {
                        C17234q4.m21647b(C17234q4.f55307c.m21665j(j10, t10), j10, t11);
                        m21368t(i10, t11);
                    } else {
                        continue;
                    }
                    i10 += 3;
                    t9 = t11;
                    break;
                case 14:
                    t11 = t9;
                    if (m21372z(i10, t10)) {
                        C17234q4.b bVar7 = C17234q4.f55307c;
                        bVar7.m21664f(t11, j10, bVar7.m21666k(j10, t10));
                        m21368t(i10, t11);
                    } else {
                        continue;
                    }
                    i10 += 3;
                    t9 = t11;
                    break;
                case 15:
                    t11 = t9;
                    if (m21372z(i10, t10)) {
                        C17234q4.m21647b(C17234q4.f55307c.m21665j(j10, t10), j10, t11);
                        m21368t(i10, t11);
                    } else {
                        continue;
                    }
                    i10 += 3;
                    t9 = t11;
                    break;
                case 16:
                    if (m21372z(i10, t10)) {
                        C17234q4.b bVar8 = C17234q4.f55307c;
                        t11 = t9;
                        bVar8.m21664f(t11, j10, bVar8.m21666k(j10, t10));
                        m21368t(i10, t11);
                    }
                    i10 += 3;
                    t9 = t11;
                    break;
                case 17:
                    m21366r(t9, t10, i10);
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
                    InterfaceC16948C3 interfaceC16948C3Mo20759l = (InterfaceC16948C3) C17234q4.m21655j(j10, t9);
                    InterfaceC16948C3 interfaceC16948C3 = (InterfaceC16948C3) C17234q4.m21655j(j10, t10);
                    int size = interfaceC16948C3Mo20759l.size();
                    int size2 = interfaceC16948C3.size();
                    if (size > 0 && size2 > 0) {
                        if (!interfaceC16948C3Mo20759l.mo20758c()) {
                            interfaceC16948C3Mo20759l = interfaceC16948C3Mo20759l.mo20759l(size2 + size);
                        }
                        interfaceC16948C3Mo20759l.addAll(interfaceC16948C3);
                    }
                    if (size > 0) {
                        interfaceC16948C3 = interfaceC16948C3Mo20759l;
                    }
                    C17234q4.m21648c(j10, t9, interfaceC16948C3);
                    break;
                case 50:
                    C17046Q3 c17046q3 = (C17046Q3) C17234q4.m21655j(j10, t9);
                    C17046Q3 c17046q4 = (C17046Q3) C17234q4.m21655j(j10, t10);
                    if (!c17046q4.isEmpty()) {
                        if (!c17046q3.f55028a) {
                            if (c17046q3.isEmpty()) {
                                c17046q3 = new C17046Q3();
                            } else {
                                C17046Q3 c17046q5 = new C17046Q3(c17046q3);
                                c17046q5.f55028a = true;
                                c17046q3 = c17046q5;
                            }
                        }
                        c17046q3.m21250b();
                        if (!c17046q4.isEmpty()) {
                            c17046q3.putAll(c17046q4);
                        }
                    }
                    C17234q4.m21648c(j10, t9, c17046q3);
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
                    if (m21371y(i11, i10, t10)) {
                        C17234q4.m21648c(j10, t9, C17234q4.m21655j(j10, t10));
                        C17234q4.m21647b(i11, iArr[i10 + 2] & 1048575, t9);
                    }
                    break;
                case 60:
                    m21369u(t9, i10, t10);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (m21371y(i11, i10, t10)) {
                        C17234q4.m21648c(j10, t9, C17234q4.m21655j(j10, t10));
                        C17234q4.m21647b(i11, iArr[i10 + 2] & 1048575, t9);
                    }
                    break;
                case 68:
                    m21369u(t9, i10, t10);
                    break;
            }
            t11 = t9;
            i10 += 3;
            t9 = t11;
        }
    }

    /* JADX INFO: renamed from: j */
    public final int m21360j(int i10, int i11) {
        int[] iArr = this.f55080a;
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
    /* JADX INFO: renamed from: k */
    public final int m21361k(T r32, byte[] r33, int r34, int r35, int r36, com.google.android.gms.internal.measurement.C17086W2 r37) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 4362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C17087W3.m21361k(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.measurement.W2):int");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: m */
    public final Object m21362m(int i10, int i11, Object obj) {
        InterfaceC17156f4 interfaceC17156f4M21349D = m21349D(i11);
        if (!m21371y(i10, i11, obj)) {
            return interfaceC17156f4M21349D.mo21351a();
        }
        Object object = f55079l.getObject(obj, m21370v(i11) & 1048575);
        if (m21342F(object)) {
            return object;
        }
        AbstractC17254t3 abstractC17254t3Mo21351a = interfaceC17156f4M21349D.mo21351a();
        if (object != null) {
            interfaceC17156f4M21349D.mo21359i(abstractC17254t3Mo21351a, object);
        }
        return abstractC17254t3Mo21351a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: n */
    public final Object m21363n(int i10, Object obj) {
        InterfaceC17156f4 interfaceC17156f4M21349D = m21349D(i10);
        long jM21370v = m21370v(i10) & 1048575;
        if (!m21372z(i10, obj)) {
            return interfaceC17156f4M21349D.mo21351a();
        }
        Object object = f55079l.getObject(obj, jM21370v);
        if (m21342F(object)) {
            return object;
        }
        AbstractC17254t3 abstractC17254t3Mo21351a = interfaceC17156f4M21349D.mo21351a();
        if (object != null) {
            interfaceC17156f4M21349D.mo21359i(abstractC17254t3Mo21351a, object);
        }
        return abstractC17254t3Mo21351a;
    }

    /* JADX INFO: renamed from: p */
    public final void m21364p(int i10, int i11, Object obj, Object obj2) {
        f55079l.putObject(obj, m21370v(i11) & 1048575, obj2);
        C17234q4.m21647b(i10, this.f55080a[i11 + 2] & 1048575, obj);
    }

    /* JADX INFO: renamed from: q */
    public final void m21365q(T t9, int i10, Object obj) {
        f55079l.putObject(t9, m21370v(i10) & 1048575, obj);
        m21368t(i10, t9);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: r */
    public final void m21366r(T t9, T t10, int i10) {
        if (m21372z(i10, t10)) {
            long jM21370v = m21370v(i10) & 1048575;
            Unsafe unsafe = f55079l;
            Object object = unsafe.getObject(t10, jM21370v);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f55080a[i10] + " is present but null: " + String.valueOf(t10));
            }
            InterfaceC17156f4 interfaceC17156f4M21349D = m21349D(i10);
            if (!m21372z(i10, t9)) {
                if (m21342F(object)) {
                    AbstractC17254t3 abstractC17254t3Mo21351a = interfaceC17156f4M21349D.mo21351a();
                    interfaceC17156f4M21349D.mo21359i(abstractC17254t3Mo21351a, object);
                    unsafe.putObject(t9, jM21370v, abstractC17254t3Mo21351a);
                } else {
                    unsafe.putObject(t9, jM21370v, object);
                }
                m21368t(i10, t9);
                return;
            }
            Object object2 = unsafe.getObject(t9, jM21370v);
            if (!m21342F(object2)) {
                AbstractC17254t3 abstractC17254t3Mo21351a2 = interfaceC17156f4M21349D.mo21351a();
                interfaceC17156f4M21349D.mo21359i(abstractC17254t3Mo21351a2, object2);
                unsafe.putObject(t9, jM21370v, abstractC17254t3Mo21351a2);
                object2 = abstractC17254t3Mo21351a2;
            }
            interfaceC17156f4M21349D.mo21359i(object2, object);
        }
    }

    /* JADX INFO: renamed from: s */
    public final boolean m21367s(T t9, int i10, int i11, int i12, int i13) {
        if (i11 == 1048575) {
            return m21372z(i10, t9);
        }
        return (i12 & i13) != 0;
    }

    /* JADX INFO: renamed from: t */
    public final void m21368t(int i10, Object obj) {
        int i11 = this.f55080a[i10 + 2];
        long j10 = 1048575 & i11;
        if (j10 == 1048575) {
            return;
        }
        C17234q4.m21647b((1 << (i11 >>> 20)) | C17234q4.f55307c.m21665j(j10, obj), j10, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: u */
    public final void m21369u(Object obj, int i10, Object obj2) {
        int[] iArr = this.f55080a;
        int i11 = iArr[i10];
        if (m21371y(i11, i10, obj2)) {
            long jM21370v = m21370v(i10) & 1048575;
            Unsafe unsafe = f55079l;
            Object object = unsafe.getObject(obj2, jM21370v);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i10] + " is present but null: " + String.valueOf(obj2));
            }
            InterfaceC17156f4 interfaceC17156f4M21349D = m21349D(i10);
            if (!m21371y(i11, i10, obj)) {
                if (m21342F(object)) {
                    AbstractC17254t3 abstractC17254t3Mo21351a = interfaceC17156f4M21349D.mo21351a();
                    interfaceC17156f4M21349D.mo21359i(abstractC17254t3Mo21351a, object);
                    unsafe.putObject(obj, jM21370v, abstractC17254t3Mo21351a);
                } else {
                    unsafe.putObject(obj, jM21370v, object);
                }
                C17234q4.m21647b(i11, iArr[i10 + 2] & 1048575, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jM21370v);
            if (!m21342F(object2)) {
                AbstractC17254t3 abstractC17254t3Mo21351a2 = interfaceC17156f4M21349D.mo21351a();
                interfaceC17156f4M21349D.mo21359i(abstractC17254t3Mo21351a2, object2);
                unsafe.putObject(obj, jM21370v, abstractC17254t3Mo21351a2);
                object2 = abstractC17254t3Mo21351a2;
            }
            interfaceC17156f4M21349D.mo21359i(object2, object);
        }
    }

    /* JADX INFO: renamed from: v */
    public final int m21370v(int i10) {
        return this.f55080a[i10 + 1];
    }

    /* JADX INFO: renamed from: y */
    public final boolean m21371y(int i10, int i11, Object obj) {
        return C17234q4.f55307c.m21665j((long) (this.f55080a[i11 + 2] & 1048575), obj) == i10;
    }

    /* JADX INFO: renamed from: z */
    public final boolean m21372z(int i10, Object obj) {
        int i11 = this.f55080a[i10 + 2];
        long j10 = i11 & 1048575;
        if (j10 == 1048575) {
            int iM21370v = m21370v(i10);
            long j11 = iM21370v & 1048575;
            switch ((iM21370v & 267386880) >>> 20) {
                case 0:
                    if (Double.doubleToRawLongBits(C17234q4.f55307c.mo21656a(j11, obj)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(C17234q4.f55307c.mo21661h(j11, obj)) == 0) {
                        return false;
                    }
                    break;
                case 2:
                    if (C17234q4.f55307c.m21666k(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (C17234q4.f55307c.m21666k(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (C17234q4.f55307c.m21665j(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (C17234q4.f55307c.m21666k(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 6:
                    if (C17234q4.f55307c.m21665j(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 7:
                    return C17234q4.f55307c.mo21662i(j11, obj);
                case 8:
                    Object objM21655j = C17234q4.m21655j(j11, obj);
                    if (objM21655j instanceof String) {
                        if (((String) objM21655j).isEmpty()) {
                            return false;
                        }
                    } else {
                        if (!(objM21655j instanceof AbstractC17093X2)) {
                            throw new IllegalArgumentException();
                        }
                        if (AbstractC17093X2.f55096b.equals(objM21655j)) {
                            return false;
                        }
                    }
                case 9:
                    if (C17234q4.m21655j(j11, obj) == null) {
                        return false;
                    }
                    break;
                case 10:
                    if (AbstractC17093X2.f55096b.equals(C17234q4.m21655j(j11, obj))) {
                        return false;
                    }
                    break;
                case 11:
                    if (C17234q4.f55307c.m21665j(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (C17234q4.f55307c.m21665j(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (C17234q4.f55307c.m21665j(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (C17234q4.f55307c.m21666k(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (C17234q4.f55307c.m21665j(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (C17234q4.f55307c.m21666k(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (C17234q4.m21655j(j11, obj) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i11 >>> 20)) & C17234q4.f55307c.m21665j(j10, obj)) == 0) {
            return false;
        }
        return true;
    }
}
