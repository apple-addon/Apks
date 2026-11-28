package androidx.datastore.preferences.protobuf;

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
import java.util.Objects;
import java.util.logging.Logger;
import p134G4.C1505A;
import p150H.C1787a;
import p195J3.C2460I;
import p195J3.C2462J;
import p276N2.C3810g;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8910U<T> implements InterfaceC8927f0<T> {

    /* JADX INFO: renamed from: p */
    public static final int[] f31078p = new int[0];

    /* JADX INFO: renamed from: q */
    public static final Unsafe f31079q = C8945o0.m12012i();

    /* JADX INFO: renamed from: a */
    public final int[] f31080a;

    /* JADX INFO: renamed from: b */
    public final Object[] f31081b;

    /* JADX INFO: renamed from: c */
    public final int f31082c;

    /* JADX INFO: renamed from: d */
    public final int f31083d;

    /* JADX INFO: renamed from: e */
    public final AbstractC8957w f31084e;

    /* JADX INFO: renamed from: f */
    public final boolean f31085f;

    /* JADX INFO: renamed from: g */
    public final boolean f31086g;

    /* JADX INFO: renamed from: h */
    public final int[] f31087h;

    /* JADX INFO: renamed from: i */
    public final int f31088i;

    /* JADX INFO: renamed from: j */
    public final int f31089j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC8912W f31090k;

    /* JADX INFO: renamed from: l */
    public final InterfaceC8895E f31091l;

    /* JADX INFO: renamed from: m */
    public final AbstractC8939l0<?, ?> f31092m;

    /* JADX INFO: renamed from: n */
    public final AbstractC8946p<?> f31093n;

    /* JADX INFO: renamed from: o */
    public final InterfaceC8902L f31094o;

    public C8910U(int[] iArr, Object[] objArr, int i10, int i11, AbstractC8957w abstractC8957w, int[] iArr2, int i12, int i13, InterfaceC8912W interfaceC8912W, InterfaceC8895E interfaceC8895E, AbstractC8939l0 abstractC8939l0, AbstractC8946p abstractC8946p, InterfaceC8902L interfaceC8902L) {
        this.f31080a = iArr;
        this.f31081b = objArr;
        this.f31082c = i10;
        this.f31083d = i11;
        this.f31086g = Objects.nonNull(abstractC8957w);
        this.f31085f = abstractC8946p != null && abstractC8946p.mo12042e(abstractC8957w);
        this.f31087h = iArr2;
        this.f31088i = i12;
        this.f31089j = i13;
        this.f31090k = interfaceC8912W;
        this.f31091l = interfaceC8895E;
        this.f31092m = abstractC8939l0;
        this.f31093n = abstractC8946p;
        this.f31084e = abstractC8957w;
        this.f31094o = interfaceC8902L;
    }

    /* JADX INFO: renamed from: A */
    public static int m11757A(long j10, Object obj) {
        return ((Integer) C8945o0.f31198c.m12033h(j10, obj)).intValue();
    }

    /* JADX INFO: renamed from: B */
    public static long m11758B(long j10, Object obj) {
        return ((Long) C8945o0.f31198c.m12033h(j10, obj)).longValue();
    }

    /* JADX INFO: renamed from: H */
    public static Field m11759H(Class<?> cls, String str) {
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

    /* JADX INFO: renamed from: M */
    public static int m11760M(int i10) {
        return (i10 & 267386880) >>> 20;
    }

    /* JADX INFO: renamed from: Q */
    public static void m11761Q(int i10, Object obj, InterfaceC8953s0 interfaceC8953s0) throws IOException {
        if (obj instanceof String) {
            ((C8938l) interfaceC8953s0).f31181a.mo11944A(i10, (String) obj);
        } else {
            ((C8938l) interfaceC8953s0).m11976a(i10, (AbstractC8930h) obj);
        }
    }

    /* JADX INFO: renamed from: q */
    public static boolean m11762q(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC8957w) {
            return ((AbstractC8957w) obj).m12073j();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:166:0x0359  */
    /* JADX WARN: Code duplicated, block: B:182:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:185:0x03b2  */
    /* JADX INFO: renamed from: y */
    public static <T> C8910U<T> m11763y(C8925e0 c8925e0, InterfaceC8912W interfaceC8912W, InterfaceC8895E interfaceC8895E, AbstractC8939l0<?, ?> abstractC8939l0, AbstractC8946p<?> abstractC8946p, InterfaceC8902L interfaceC8902L) {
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
        Field fieldM11759H;
        char cCharAt9;
        int i32;
        int i33;
        Field fieldM11759H2;
        Field fieldM11759H3;
        int i34;
        char cCharAt10;
        int i35;
        int i36;
        char cCharAt11;
        int i37;
        char cCharAt12;
        int i38;
        char cCharAt13;
        String str = c8925e0.f31113b;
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
            iArr = f31078p;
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
        Unsafe unsafe = f31079q;
        Class<?> cls = c8925e0.f31112a.getClass();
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
            Object[] objArr2 = c8925e0.f31114c;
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
                } else if (i90 == 12 && (c8925e0.mo11751c().equals(EnumC8919b0.PROTO2) || (iCharAt11 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0)) {
                    objArr[C2462J.m3877b(i73, 3, 2, 1)] = objArr2[i15];
                    i15++;
                }
                int i92 = i89 * 2;
                Object obj = objArr2[i92];
                if (obj instanceof Field) {
                    fieldM11759H2 = (Field) obj;
                } else {
                    fieldM11759H2 = m11759H(cls, (String) obj);
                    objArr2[i92] = fieldM11759H2;
                }
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldM11759H2);
                int i93 = i92 + 1;
                Object obj2 = objArr2[i93];
                if (obj2 instanceof Field) {
                    fieldM11759H3 = (Field) obj2;
                } else {
                    fieldM11759H3 = m11759H(cls, (String) obj2);
                    objArr2[i93] = fieldM11759H3;
                }
                i27 = i70;
                i31 = iObjectFieldOffset3;
                i29 = i91;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM11759H3);
                i30 = 0;
            } else {
                iArr3 = iArr3;
                int i94 = i15 + 1;
                Field fieldM11759H4 = m11759H(cls, (String) objArr2[i15]);
                if (i83 == 9 || i83 == 17) {
                    i27 = i70;
                    objArr[C2462J.m3877b(i73, 3, 2, 1)] = fieldM11759H4.getType();
                } else {
                    if (i83 == 27 || i83 == 49) {
                        i27 = i70;
                        i32 = i15 + 2;
                        objArr[C2462J.m3877b(i73, 3, 2, 1)] = objArr2[i94];
                    } else if (i83 == 12 || i83 == 30 || i83 == 44) {
                        i27 = i70;
                        if (c8925e0.mo11751c() == EnumC8919b0.PROTO2 || (iCharAt11 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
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
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM11759H4);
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
                                fieldM11759H = (Field) obj3;
                            } else {
                                fieldM11759H = m11759H(cls, (String) obj3);
                                objArr2[i101] = fieldM11759H;
                            }
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM11759H);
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
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM11759H4);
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
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM11759H4);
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
        c8925e0.mo11751c();
        return new C8910U<>(iArr3, objArr, i11, i14, c8925e0.f31112a, iArr, i16, i70, interfaceC8912W, interfaceC8895E, abstractC8939l0, abstractC8946p, interfaceC8902L);
    }

    /* JADX INFO: renamed from: z */
    public static long m11764z(int i10) {
        return i10 & 1048575;
    }

    /* JADX INFO: renamed from: C */
    public final int m11765C(int i10) {
        if (i10 >= this.f31082c && i10 <= this.f31083d) {
            int[] iArr = this.f31080a;
            int length = (iArr.length / 3) - 1;
            int i11 = 0;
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
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: D */
    public final void m11766D(Object obj, long j10, C8934j c8934j, InterfaceC8927f0 interfaceC8927f0, C8944o c8944o) throws IOException {
        int iMo11876u;
        C8959y.c cVarMo11727a = this.f31091l.mo11727a(j10, obj);
        int i10 = c8934j.f31167b;
        if ((i10 & 7) != 3) {
            throw C8960z.m12086b();
        }
        do {
            Object objMo11780d = interfaceC8927f0.mo11780d();
            c8934j.m11912b(objMo11780d, interfaceC8927f0, c8944o);
            interfaceC8927f0.mo11778b(objMo11780d);
            cVarMo11727a.add(objMo11780d);
            AbstractC8932i abstractC8932i = c8934j.f31166a;
            if (abstractC8932i.mo11858c() || c8934j.f31169d != 0) {
                return;
            } else {
                iMo11876u = abstractC8932i.mo11876u();
            }
        } while (iMo11876u == i10);
        c8934j.f31169d = iMo11876u;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: E */
    public final void m11767E(Object obj, int i10, C8934j c8934j, InterfaceC8927f0 interfaceC8927f0, C8944o c8944o) throws IOException {
        int iMo11876u;
        C8959y.c cVarMo11727a = this.f31091l.mo11727a(i10 & 1048575, obj);
        int i11 = c8934j.f31167b;
        if ((i11 & 7) != 2) {
            throw C8960z.m12086b();
        }
        do {
            Object objMo11780d = interfaceC8927f0.mo11780d();
            c8934j.m11913c(objMo11780d, interfaceC8927f0, c8944o);
            interfaceC8927f0.mo11778b(objMo11780d);
            cVarMo11727a.add(objMo11780d);
            AbstractC8932i abstractC8932i = c8934j.f31166a;
            if (abstractC8932i.mo11858c() || c8934j.f31169d != 0) {
                return;
            } else {
                iMo11876u = abstractC8932i.mo11876u();
            }
        } while (iMo11876u == i11);
        c8934j.f31169d = iMo11876u;
    }

    /* JADX INFO: renamed from: F */
    public final void m11768F(int i10, C8934j c8934j, Object obj) throws IOException {
        if ((536870912 & i10) != 0) {
            c8934j.m11933w(2);
            C8945o0.m12018o(i10 & 1048575, obj, c8934j.f31166a.mo11875t());
        } else if (!this.f31086g) {
            C8945o0.m12018o(i10 & 1048575, obj, c8934j.m11915e());
        } else {
            c8934j.m11933w(2);
            C8945o0.m12018o(i10 & 1048575, obj, c8934j.f31166a.mo11874s());
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m11769G(int i10, C8934j c8934j, Object obj) throws IOException {
        boolean z10 = (536870912 & i10) != 0;
        InterfaceC8895E interfaceC8895E = this.f31091l;
        if (z10) {
            c8934j.m11929s(interfaceC8895E.mo11727a(i10 & 1048575, obj), true);
        } else {
            c8934j.m11929s(interfaceC8895E.mo11727a(i10 & 1048575, obj), false);
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m11770I(int i10, Object obj) {
        int i11 = this.f31080a[i10 + 2];
        long j10 = 1048575 & i11;
        if (j10 == 1048575) {
            return;
        }
        C8945o0.m12016m((1 << (i11 >>> 20)) | C8945o0.f31198c.m12031f(j10, obj), j10, obj);
    }

    /* JADX INFO: renamed from: J */
    public final void m11771J(int i10, int i11, Object obj) {
        C8945o0.m12016m(i10, this.f31080a[i11 + 2] & 1048575, obj);
    }

    /* JADX INFO: renamed from: K */
    public final void m11772K(Object obj, int i10, InterfaceC8907Q interfaceC8907Q) {
        f31079q.putObject(obj, m11774N(i10) & 1048575, interfaceC8907Q);
        m11770I(i10, obj);
    }

    /* JADX INFO: renamed from: L */
    public final void m11773L(Object obj, int i10, int i11, InterfaceC8907Q interfaceC8907Q) {
        f31079q.putObject(obj, m11774N(i11) & 1048575, interfaceC8907Q);
        m11771J(i10, i11, obj);
    }

    /* JADX INFO: renamed from: N */
    public final int m11774N(int i10) {
        return this.f31080a[i10 + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: O */
    public final void m11775O(T t9, InterfaceC8953s0 interfaceC8953s0) throws IOException {
        Map.Entry entry;
        char c10;
        int i10;
        boolean z10;
        C8910U<T> c8910u = this;
        boolean z11 = c8910u.f31085f;
        AbstractC8946p<?> abstractC8946p = c8910u.f31093n;
        if (z11) {
            C8952s<T> c8952sMo12040c = abstractC8946p.mo12040c(t9);
            if (c8952sMo12040c.f31209a.isEmpty()) {
                entry = null;
            } else {
                entry = (Map.Entry) c8952sMo12040c.m12061g().next();
            }
        } else {
            entry = null;
        }
        int[] iArr = c8910u.f31080a;
        int length = iArr.length;
        Unsafe unsafe = f31079q;
        int i11 = 1048575;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13 += 3) {
            int iM11774N = c8910u.m11774N(i13);
            int i14 = iArr[i13];
            int iM11760M = m11760M(iM11774N);
            if (iM11760M <= 17) {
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
                abstractC8946p.mo12038a(entry);
                if (i14 >= 0) {
                    abstractC8946p.mo12047j(entry);
                    throw null;
                }
            }
            long j10 = iM11774N & 1048575;
            switch (iM11760M) {
                case 0:
                    if (c8910u.m11792p(t9, i13, i11, i12, i10)) {
                        double dMo12021d = C8945o0.f31198c.mo12021d(j10, t9);
                        AbstractC8936k abstractC8936k = ((C8938l) interfaceC8953s0).f31181a;
                        abstractC8936k.getClass();
                        abstractC8936k.mo11959s(i14, Double.doubleToRawLongBits(dMo12021d));
                    }
                    break;
                case 1:
                    if (c8910u.m11792p(t9, i13, i11, i12, i10)) {
                        float fMo12022e = C8945o0.f31198c.mo12022e(j10, t9);
                        AbstractC8936k abstractC8936k2 = ((C8938l) interfaceC8953s0).f31181a;
                        abstractC8936k2.getClass();
                        abstractC8936k2.mo11957q(i14, Float.floatToRawIntBits(fMo12022e));
                    }
                    c8910u = this;
                    break;
                case 2:
                    if (c8910u.m11792p(t9, i13, i11, i12, i10)) {
                        ((C8938l) interfaceC8953s0).f31181a.mo11949F(i14, unsafe.getLong(t9, j10));
                    }
                    c8910u = this;
                    break;
                case 3:
                    if (c8910u.m11792p(t9, i13, i11, i12, i10)) {
                        ((C8938l) interfaceC8953s0).f31181a.mo11949F(i14, unsafe.getLong(t9, j10));
                    }
                    c8910u = this;
                    break;
                case 4:
                    if (c8910u.m11792p(t9, i13, i11, i12, i10)) {
                        ((C8938l) interfaceC8953s0).f31181a.mo11961u(i14, unsafe.getInt(t9, j10));
                    }
                    c8910u = this;
                    break;
                case 5:
                    if (c8910u.m11792p(t9, i13, i11, i12, i10)) {
                        ((C8938l) interfaceC8953s0).f31181a.mo11959s(i14, unsafe.getLong(t9, j10));
                    }
                    c8910u = this;
                    break;
                case 6:
                    if (c8910u.m11792p(t9, i13, i11, i12, i10)) {
                        ((C8938l) interfaceC8953s0).f31181a.mo11957q(i14, unsafe.getInt(t9, j10));
                    }
                    c8910u = this;
                    break;
                case 7:
                    if (c8910u.m11792p(t9, i13, i11, i12, i10)) {
                        ((C8938l) interfaceC8953s0).f31181a.mo11953m(i14, C8945o0.f31198c.mo12020c(j10, t9));
                    }
                    c8910u = this;
                    break;
                case 8:
                    if (c8910u.m11792p(t9, i13, i11, i12, i10)) {
                        m11761Q(i14, unsafe.getObject(t9, j10), interfaceC8953s0);
                    }
                    c8910u = this;
                    break;
                case 9:
                    if (c8910u.m11792p(t9, i13, i11, i12, i10)) {
                        ((C8938l) interfaceC8953s0).f31181a.mo11963w(i14, (InterfaceC8907Q) unsafe.getObject(t9, j10), c8910u.m11790n(i13));
                    }
                    break;
                case 10:
                    if (c8910u.m11792p(t9, i13, i11, i12, i10)) {
                        ((C8938l) interfaceC8953s0).m11976a(i14, (AbstractC8930h) unsafe.getObject(t9, j10));
                    }
                    c8910u = this;
                    break;
                case 11:
                    if (c8910u.m11792p(t9, i13, i11, i12, i10)) {
                        ((C8938l) interfaceC8953s0).f31181a.mo11947D(i14, unsafe.getInt(t9, j10));
                    }
                    c8910u = this;
                    break;
                case 12:
                    if (c8910u.m11792p(t9, i13, i11, i12, i10)) {
                        ((C8938l) interfaceC8953s0).f31181a.mo11961u(i14, unsafe.getInt(t9, j10));
                    }
                    c8910u = this;
                    break;
                case 13:
                    if (c8910u.m11792p(t9, i13, i11, i12, i10)) {
                        ((C8938l) interfaceC8953s0).f31181a.mo11957q(i14, unsafe.getInt(t9, j10));
                    }
                    c8910u = this;
                    break;
                case 14:
                    if (c8910u.m11792p(t9, i13, i11, i12, i10)) {
                        ((C8938l) interfaceC8953s0).f31181a.mo11959s(i14, unsafe.getLong(t9, j10));
                    }
                    c8910u = this;
                    break;
                case 15:
                    if (c8910u.m11792p(t9, i13, i11, i12, i10)) {
                        int i17 = unsafe.getInt(t9, j10);
                        ((C8938l) interfaceC8953s0).f31181a.mo11947D(i14, (i17 >> 31) ^ (i17 << 1));
                    }
                    c8910u = this;
                    break;
                case 16:
                    if (c8910u.m11792p(t9, i13, i11, i12, i10)) {
                        long j11 = unsafe.getLong(t9, j10);
                        ((C8938l) interfaceC8953s0).f31181a.mo11949F(i14, (j11 << 1) ^ (j11 >> 63));
                    }
                    c8910u = this;
                    break;
                case 17:
                    if (c8910u.m11792p(t9, i13, i11, i12, i10)) {
                        ((C8938l) interfaceC8953s0).m11977b(i14, unsafe.getObject(t9, j10), c8910u.m11790n(i13));
                    }
                    break;
                case 18:
                    z10 = false;
                    C8929g0.m11834p(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC8953s0, false);
                    break;
                case 19:
                    z10 = false;
                    C8929g0.m11838t(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC8953s0, false);
                    break;
                case 20:
                    z10 = false;
                    C8929g0.m11841w(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC8953s0, false);
                    break;
                case 21:
                    z10 = false;
                    C8929g0.m11818E(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC8953s0, false);
                    break;
                case 22:
                    z10 = false;
                    C8929g0.m11840v(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC8953s0, false);
                    break;
                case 23:
                    z10 = false;
                    C8929g0.m11837s(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC8953s0, false);
                    break;
                case 24:
                    z10 = false;
                    C8929g0.m11836r(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC8953s0, false);
                    break;
                case 25:
                    z10 = false;
                    C8929g0.m11832n(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC8953s0, false);
                    break;
                case 26:
                    C8929g0.m11816C(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC8953s0);
                    break;
                case 27:
                    C8929g0.m11842x(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC8953s0, c8910u.m11790n(i13));
                    break;
                case 28:
                    C8929g0.m11833o(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC8953s0);
                    break;
                case 29:
                    z10 = false;
                    C8929g0.m11817D(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC8953s0, false);
                    break;
                case 30:
                    z10 = false;
                    C8929g0.m11835q(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC8953s0, false);
                    break;
                case 31:
                    z10 = false;
                    C8929g0.m11843y(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC8953s0, false);
                    break;
                case 32:
                    z10 = false;
                    C8929g0.m11844z(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC8953s0, false);
                    break;
                case 33:
                    z10 = false;
                    C8929g0.m11814A(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC8953s0, false);
                    break;
                case 34:
                    z10 = false;
                    C8929g0.m11815B(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC8953s0, false);
                    break;
                case 35:
                    C8929g0.m11834p(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC8953s0, c10);
                    break;
                case 36:
                    C8929g0.m11838t(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC8953s0, c10);
                    break;
                case 37:
                    C8929g0.m11841w(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC8953s0, c10);
                    break;
                case 38:
                    C8929g0.m11818E(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC8953s0, c10);
                    break;
                case 39:
                    C8929g0.m11840v(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC8953s0, c10);
                    break;
                case 40:
                    C8929g0.m11837s(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC8953s0, c10);
                    break;
                case 41:
                    C8929g0.m11836r(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC8953s0, c10);
                    break;
                case 42:
                    C8929g0.m11832n(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC8953s0, c10);
                    break;
                case 43:
                    C8929g0.m11817D(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC8953s0, c10);
                    break;
                case 44:
                    C8929g0.m11835q(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC8953s0, c10);
                    break;
                case 45:
                    C8929g0.m11843y(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC8953s0, c10);
                    break;
                case 46:
                    C8929g0.m11844z(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC8953s0, c10);
                    break;
                case 47:
                    C8929g0.m11814A(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC8953s0, c10);
                    break;
                case 48:
                    C8929g0.m11815B(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC8953s0, c10);
                    break;
                case 49:
                    C8929g0.m11839u(iArr[i13], (List) unsafe.getObject(t9, j10), interfaceC8953s0, c8910u.m11790n(i13));
                    break;
                case 50:
                    c8910u.m11776P(interfaceC8953s0, i14, unsafe.getObject(t9, j10), i13);
                    break;
                case 51:
                    if (c8910u.m11793r(i14, i13, t9)) {
                        double dDoubleValue = ((Double) C8945o0.f31198c.m12033h(j10, t9)).doubleValue();
                        AbstractC8936k abstractC8936k3 = ((C8938l) interfaceC8953s0).f31181a;
                        abstractC8936k3.getClass();
                        abstractC8936k3.mo11959s(i14, Double.doubleToRawLongBits(dDoubleValue));
                    }
                    break;
                case 52:
                    if (c8910u.m11793r(i14, i13, t9)) {
                        float fFloatValue = ((Float) C8945o0.f31198c.m12033h(j10, t9)).floatValue();
                        AbstractC8936k abstractC8936k4 = ((C8938l) interfaceC8953s0).f31181a;
                        abstractC8936k4.getClass();
                        abstractC8936k4.mo11957q(i14, Float.floatToRawIntBits(fFloatValue));
                    }
                    break;
                case 53:
                    if (c8910u.m11793r(i14, i13, t9)) {
                        ((C8938l) interfaceC8953s0).f31181a.mo11949F(i14, m11758B(j10, t9));
                    }
                    break;
                case 54:
                    if (c8910u.m11793r(i14, i13, t9)) {
                        ((C8938l) interfaceC8953s0).f31181a.mo11949F(i14, m11758B(j10, t9));
                    }
                    break;
                case 55:
                    if (c8910u.m11793r(i14, i13, t9)) {
                        ((C8938l) interfaceC8953s0).f31181a.mo11961u(i14, m11757A(j10, t9));
                    }
                    break;
                case 56:
                    if (c8910u.m11793r(i14, i13, t9)) {
                        ((C8938l) interfaceC8953s0).f31181a.mo11959s(i14, m11758B(j10, t9));
                    }
                    break;
                case 57:
                    if (c8910u.m11793r(i14, i13, t9)) {
                        ((C8938l) interfaceC8953s0).f31181a.mo11957q(i14, m11757A(j10, t9));
                    }
                    break;
                case 58:
                    if (c8910u.m11793r(i14, i13, t9)) {
                        ((C8938l) interfaceC8953s0).f31181a.mo11953m(i14, ((Boolean) C8945o0.f31198c.m12033h(j10, t9)).booleanValue());
                    }
                    break;
                case 59:
                    if (c8910u.m11793r(i14, i13, t9)) {
                        m11761Q(i14, unsafe.getObject(t9, j10), interfaceC8953s0);
                    }
                    break;
                case 60:
                    if (c8910u.m11793r(i14, i13, t9)) {
                        ((C8938l) interfaceC8953s0).f31181a.mo11963w(i14, (InterfaceC8907Q) unsafe.getObject(t9, j10), c8910u.m11790n(i13));
                    }
                    break;
                case 61:
                    if (c8910u.m11793r(i14, i13, t9)) {
                        ((C8938l) interfaceC8953s0).m11976a(i14, (AbstractC8930h) unsafe.getObject(t9, j10));
                    }
                    break;
                case 62:
                    if (c8910u.m11793r(i14, i13, t9)) {
                        ((C8938l) interfaceC8953s0).f31181a.mo11947D(i14, m11757A(j10, t9));
                    }
                    break;
                case 63:
                    if (c8910u.m11793r(i14, i13, t9)) {
                        ((C8938l) interfaceC8953s0).f31181a.mo11961u(i14, m11757A(j10, t9));
                    }
                    break;
                case 64:
                    if (c8910u.m11793r(i14, i13, t9)) {
                        ((C8938l) interfaceC8953s0).f31181a.mo11957q(i14, m11757A(j10, t9));
                    }
                    break;
                case 65:
                    if (c8910u.m11793r(i14, i13, t9)) {
                        ((C8938l) interfaceC8953s0).f31181a.mo11959s(i14, m11758B(j10, t9));
                    }
                    break;
                case 66:
                    if (c8910u.m11793r(i14, i13, t9)) {
                        int iM11757A = m11757A(j10, t9);
                        ((C8938l) interfaceC8953s0).f31181a.mo11947D(i14, (iM11757A >> 31) ^ (iM11757A << 1));
                    }
                    break;
                case 67:
                    if (c8910u.m11793r(i14, i13, t9)) {
                        long jM11758B = m11758B(j10, t9);
                        ((C8938l) interfaceC8953s0).f31181a.mo11949F(i14, (jM11758B << c10) ^ (jM11758B >> 63));
                    }
                    break;
                case 68:
                    if (c8910u.m11793r(i14, i13, t9)) {
                        ((C8938l) interfaceC8953s0).m11977b(i14, unsafe.getObject(t9, j10), c8910u.m11790n(i13));
                    }
                    break;
                default:
                    break;
            }
        }
        if (entry != null) {
            abstractC8946p.mo12047j(entry);
            throw null;
        }
        AbstractC8939l0<?, ?> abstractC8939l0 = c8910u.f31092m;
        abstractC8939l0.mo11996r(abstractC8939l0.mo11985g(t9), interfaceC8953s0);
    }

    /* JADX INFO: renamed from: P */
    public final <K, V> void m11776P(InterfaceC8953s0 interfaceC8953s0, int i10, Object obj, int i11) throws IOException {
        if (obj != null) {
            Object objM11789m = m11789m(i11);
            InterfaceC8902L interfaceC8902L = this.f31094o;
            C8900J.a<?, ?> aVarMo11742b = interfaceC8902L.mo11742b(objM11789m);
            C8901K c8901kMo11744d = interfaceC8902L.mo11744d(obj);
            AbstractC8936k abstractC8936k = ((C8938l) interfaceC8953s0).f31181a;
            abstractC8936k.getClass();
            for (Map.Entry<K, V> entry : c8901kMo11744d.entrySet()) {
                abstractC8936k.mo11946C(i10, 2);
                abstractC8936k.mo11948E(C8900J.m11736a(aVarMo11742b, entry.getKey(), entry.getValue()));
                C8900J.m11737b(abstractC8936k, aVarMo11742b, entry.getKey(), entry.getValue());
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x0025  */
    @Override // androidx.datastore.preferences.protobuf.InterfaceC8927f0
    /* JADX INFO: renamed from: a */
    public final void mo11777a(T t9, T t10) {
        T t11;
        if (!m11762q(t9)) {
            throw new IllegalArgumentException(C1505A.m2595b(t9, "Mutating immutable message: "));
        }
        t10.getClass();
        int i10 = 0;
        while (true) {
            int[] iArr = this.f31080a;
            if (i10 >= iArr.length) {
                T t12 = t9;
                Class<?> cls = C8929g0.f31119a;
                AbstractC8939l0<?, ?> abstractC8939l0 = this.f31092m;
                abstractC8939l0.mo11993o(t12, abstractC8939l0.mo11989k(abstractC8939l0.mo11985g(t12), abstractC8939l0.mo11985g(t10)));
                if (this.f31085f) {
                    C8929g0.m11829k(this.f31093n, t12, t10);
                    return;
                }
                return;
            }
            int iM11774N = m11774N(i10);
            long j10 = 1048575 & iM11774N;
            int i11 = iArr[i10];
            switch (m11760M(iM11774N)) {
                case 0:
                    if (!m11791o(i10, t10)) {
                        t11 = t9;
                    } else {
                        C8945o0.e eVar = C8945o0.f31198c;
                        t11 = t9;
                        eVar.mo12025l(t11, j10, eVar.mo12021d(j10, t10));
                        m11770I(i10, t11);
                    }
                    break;
                case 1:
                    if (m11791o(i10, t10)) {
                        C8945o0.e eVar2 = C8945o0.f31198c;
                        eVar2.mo12026m(t9, j10, eVar2.mo12022e(j10, t10));
                        m11770I(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 2:
                    if (m11791o(i10, t10)) {
                        C8945o0.m12017n(t9, j10, C8945o0.f31198c.m12032g(j10, t10));
                        m11770I(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 3:
                    if (m11791o(i10, t10)) {
                        C8945o0.m12017n(t9, j10, C8945o0.f31198c.m12032g(j10, t10));
                        m11770I(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 4:
                    if (m11791o(i10, t10)) {
                        C8945o0.m12016m(C8945o0.f31198c.m12031f(j10, t10), j10, t9);
                        m11770I(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 5:
                    if (m11791o(i10, t10)) {
                        C8945o0.m12017n(t9, j10, C8945o0.f31198c.m12032g(j10, t10));
                        m11770I(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 6:
                    if (m11791o(i10, t10)) {
                        C8945o0.m12016m(C8945o0.f31198c.m12031f(j10, t10), j10, t9);
                        m11770I(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 7:
                    if (m11791o(i10, t10)) {
                        C8945o0.e eVar3 = C8945o0.f31198c;
                        eVar3.mo12023j(eVar3.mo12020c(j10, t10), j10, t9);
                        m11770I(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 8:
                    if (m11791o(i10, t10)) {
                        C8945o0.m12018o(j10, t9, C8945o0.f31198c.m12033h(j10, t10));
                        m11770I(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 9:
                    m11796u(t9, i10, t10);
                    t11 = t9;
                    break;
                case 10:
                    if (m11791o(i10, t10)) {
                        C8945o0.m12018o(j10, t9, C8945o0.f31198c.m12033h(j10, t10));
                        m11770I(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 11:
                    if (m11791o(i10, t10)) {
                        C8945o0.m12016m(C8945o0.f31198c.m12031f(j10, t10), j10, t9);
                        m11770I(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 12:
                    if (m11791o(i10, t10)) {
                        C8945o0.m12016m(C8945o0.f31198c.m12031f(j10, t10), j10, t9);
                        m11770I(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 13:
                    if (m11791o(i10, t10)) {
                        C8945o0.m12016m(C8945o0.f31198c.m12031f(j10, t10), j10, t9);
                        m11770I(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 14:
                    if (m11791o(i10, t10)) {
                        C8945o0.m12017n(t9, j10, C8945o0.f31198c.m12032g(j10, t10));
                        m11770I(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 15:
                    if (m11791o(i10, t10)) {
                        C8945o0.m12016m(C8945o0.f31198c.m12031f(j10, t10), j10, t9);
                        m11770I(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 16:
                    if (m11791o(i10, t10)) {
                        C8945o0.m12017n(t9, j10, C8945o0.f31198c.m12032g(j10, t10));
                        m11770I(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 17:
                    m11796u(t9, i10, t10);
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
                    this.f31091l.mo11728b(j10, t9, t10);
                    t11 = t9;
                    break;
                case 50:
                    Class<?> cls2 = C8929g0.f31119a;
                    C8945o0.e eVar4 = C8945o0.f31198c;
                    C8945o0.m12018o(j10, t9, this.f31094o.mo11741a(eVar4.m12033h(j10, t9), eVar4.m12033h(j10, t10)));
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
                    if (m11793r(i11, i10, t10)) {
                        C8945o0.m12018o(j10, t9, C8945o0.f31198c.m12033h(j10, t10));
                        m11771J(i11, i10, t9);
                    }
                    t11 = t9;
                    break;
                case 60:
                    m11797v(t9, i10, t10);
                    t11 = t9;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (m11793r(i11, i10, t10)) {
                        C8945o0.m12018o(j10, t9, C8945o0.f31198c.m12033h(j10, t10));
                        m11771J(i11, i10, t9);
                    }
                    t11 = t9;
                    break;
                case 68:
                    m11797v(t9, i10, t10);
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
    @Override // androidx.datastore.preferences.protobuf.InterfaceC8927f0
    /* JADX INFO: renamed from: b */
    public final void mo11778b(T t9) {
        if (m11762q(t9)) {
            if (t9 instanceof AbstractC8957w) {
                AbstractC8957w abstractC8957w = (AbstractC8957w) t9;
                abstractC8957w.mo11804e(Log.LOG_LEVEL_OFF);
                abstractC8957w.memoizedHashCode = 0;
                abstractC8957w.m12074k();
            }
            int[] iArr = this.f31080a;
            int length = iArr.length;
            for (int i10 = 0; i10 < length; i10 += 3) {
                int iM11774N = m11774N(i10);
                long j10 = 1048575 & iM11774N;
                int iM11760M = m11760M(iM11774N);
                if (iM11760M != 9) {
                    if (iM11760M != 60 && iM11760M != 68) {
                        switch (iM11760M) {
                            case 17:
                                if (m11791o(i10, t9)) {
                                    m11790n(i10).mo11778b(f31079q.getObject(t9, j10));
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
                                this.f31091l.mo11729c(j10, t9);
                                break;
                            case 50:
                                Unsafe unsafe = f31079q;
                                Object object = unsafe.getObject(t9, j10);
                                if (object != null) {
                                    unsafe.putObject(t9, j10, this.f31094o.mo11745e(object));
                                }
                                break;
                        }
                    } else if (m11793r(iArr[i10], i10, t9)) {
                        m11790n(i10).mo11778b(f31079q.getObject(t9, j10));
                    }
                } else if (m11791o(i10, t9)) {
                    m11790n(i10).mo11778b(f31079q.getObject(t9, j10));
                }
            }
            this.f31092m.mo11988j(t9);
            if (this.f31085f) {
                this.f31093n.mo12043f(t9);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [androidx.datastore.preferences.protobuf.f0] */
    /* JADX WARN: Type inference failed for: r2v8, types: [androidx.datastore.preferences.protobuf.f0] */
    /* JADX WARN: Type inference failed for: r2v9, types: [androidx.datastore.preferences.protobuf.f0] */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25, types: [androidx.datastore.preferences.protobuf.f0] */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    @Override // androidx.datastore.preferences.protobuf.InterfaceC8927f0
    /* JADX INFO: renamed from: c */
    public final boolean mo11779c(T t9) {
        int i10;
        int i11;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        while (i14 < this.f31088i) {
            int i15 = this.f31087h[i14];
            int[] iArr = this.f31080a;
            int i16 = iArr[i15];
            int iM11774N = m11774N(i15);
            int i17 = iArr[i15 + 2];
            int i18 = i17 & 1048575;
            int i19 = 1 << (i17 >>> 20);
            if (i18 != i12) {
                if (i18 != 1048575) {
                    i13 = f31079q.getInt(t9, i18);
                }
                i11 = i13;
                i10 = i18;
            } else {
                int i20 = i13;
                i10 = i12;
                i11 = i20;
            }
            if ((268435456 & iM11774N) == 0 || m11792p(t9, i15, i10, i11, i19)) {
                int iM11760M = m11760M(iM11774N);
                if (iM11760M == 9 || iM11760M == 17) {
                    if (m11792p(t9, i15, i10, i11, i19)) {
                        if (!m11790n(i15).mo11779c(C8945o0.f31198c.m12033h(iM11774N & 1048575, t9))) {
                        }
                    } else {
                        continue;
                    }
                    i14++;
                    i12 = i10;
                    i13 = i11;
                } else {
                    if (iM11760M != 27) {
                        if (iM11760M == 60 || iM11760M == 68) {
                            if (m11793r(i16, i15, t9)) {
                                if (!m11790n(i15).mo11779c(C8945o0.f31198c.m12033h(iM11774N & 1048575, t9))) {
                                }
                            } else {
                                continue;
                            }
                            i14++;
                            i12 = i10;
                            i13 = i11;
                        } else if (iM11760M != 49) {
                            if (iM11760M != 50) {
                                continue;
                            } else {
                                Object objM12033h = C8945o0.f31198c.m12033h(iM11774N & 1048575, t9);
                                InterfaceC8902L interfaceC8902L = this.f31094o;
                                C8901K c8901kMo11744d = interfaceC8902L.mo11744d(objM12033h);
                                if (!c8901kMo11744d.isEmpty() && interfaceC8902L.mo11742b(m11789m(i15)).f31071b.m12052a() == EnumC8951r0.MESSAGE) {
                                    ?? M11808a = 0;
                                    for (Object obj : c8901kMo11744d.values()) {
                                        M11808a = M11808a;
                                        if (M11808a == 0) {
                                            M11808a = C8921c0.f31102c.m11808a(obj.getClass());
                                        }
                                        if (!M11808a.mo11779c(obj)) {
                                        }
                                    }
                                }
                            }
                            i14++;
                            i12 = i10;
                            i13 = i11;
                        }
                    }
                    List list = (List) C8945o0.f31198c.m12033h(iM11774N & 1048575, t9);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        ?? M11790n = m11790n(i15);
                        for (int i21 = 0; i21 < list.size(); i21++) {
                            if (M11790n.mo11779c(list.get(i21))) {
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
        if (this.f31085f) {
            this.f31093n.mo12040c(t9).m12060e();
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC8927f0
    /* JADX INFO: renamed from: d */
    public final T mo11780d() {
        return (T) this.f31090k.mo11801a(this.f31084e);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:140:0x0381 A[PHI: r18
      0x0381: PHI (r18v47 int) = 
      (r18v30 int)
      (r18v31 int)
      (r18v32 int)
      (r18v36 int)
      (r18v38 int)
      (r18v39 int)
      (r18v40 int)
      (r18v44 int)
      (r18v48 int)
     binds: [B:214:0x0541, B:210:0x0525, B:206:0x0509, B:178:0x0478, B:160:0x0408, B:156:0x03ee, B:152:0x03d4, B:145:0x039e, B:139:0x037f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.datastore.preferences.protobuf.InterfaceC8927f0
    /* JADX INFO: renamed from: e */
    public final int mo11781e(AbstractC8916a abstractC8916a) {
        int i10;
        int i11;
        int iM11941h;
        int iM11941h2;
        int iM11941h3;
        int iM11943j;
        int iM11941h4;
        int iM11943j2;
        int iM11941h5;
        int iM11941h6;
        int iM11935b;
        int iM11941h7;
        int size;
        int iM11827i;
        int iM11941h8;
        int iM11941h9;
        int size2;
        int iM11941h10;
        int iM11942i;
        int iMo11803d;
        int iMo11746f;
        int iM11941h11;
        int iM11941h12;
        int iM11941h13;
        int iM11943j3;
        int iM11941h14;
        int iM11943j4;
        C8910U c8910u = this;
        AbstractC8916a abstractC8916a2 = abstractC8916a;
        int i12 = 1;
        Unsafe unsafe = f31079q;
        int i13 = 0;
        int i14 = 0;
        int iM11935b2 = 0;
        int i15 = 1048575;
        while (true) {
            int[] iArr = c8910u.f31080a;
            if (i13 >= iArr.length) {
                AbstractC8939l0<?, ?> abstractC8939l0 = c8910u.f31092m;
                int iMo11986h = abstractC8939l0.mo11986h(abstractC8939l0.mo11985g(abstractC8916a2)) + iM11935b2;
                if (!c8910u.f31085f) {
                    return iMo11986h;
                }
                C8931h0 c8931h0 = c8910u.f31093n.mo12040c(abstractC8916a2).f31209a;
                int size3 = c8931h0.f31148a.size();
                int iM12055c = 0;
                for (int i16 = 0; i16 < size3; i16++) {
                    Map.Entry<C8952s.b<Object>, Object> entryM11902c = c8931h0.m11902c(i16);
                    iM12055c += C8952s.m12055c(entryM11902c.getKey(), entryM11902c.getValue());
                }
                for (Map.Entry entry : c8931h0.m11903d()) {
                    iM12055c += C8952s.m12055c((C8952s.b) entry.getKey(), entry.getValue());
                }
                return iMo11986h + iM12055c;
            }
            int iM11774N = c8910u.m11774N(i13);
            int iM11760M = m11760M(iM11774N);
            int i17 = iArr[i13];
            int i18 = iArr[i13 + 2];
            int i19 = i18 & 1048575;
            if (iM11760M <= 17) {
                if (i19 != i15) {
                    i14 = i19 == 1048575 ? 0 : unsafe.getInt(abstractC8916a2, i19);
                    i15 = i19;
                }
                i10 = i12 << (i18 >>> 20);
            } else {
                i10 = 0;
            }
            long j10 = iM11774N & 1048575;
            if (iM11760M >= EnumC8954t.DOUBLE_LIST_PACKED.m12066a()) {
                EnumC8954t.SINT64_LIST_PACKED.m12066a();
            }
            switch (iM11760M) {
                case 0:
                    i11 = i12;
                    if (c8910u.m11792p(abstractC8916a2, i13, i15, i14, i10)) {
                        iM11941h = AbstractC8936k.m11941h(i17) + 8;
                        iM11935b2 += iM11941h;
                    }
                    break;
                case 1:
                    i11 = i12;
                    if (c8910u.m11792p(abstractC8916a2, i13, i15, i14, i10)) {
                        iM11941h2 = AbstractC8936k.m11941h(i17);
                        iM11941h6 = iM11941h2 + 4;
                        iM11935b2 += iM11941h6;
                    }
                    c8910u = this;
                    abstractC8916a2 = abstractC8916a;
                    break;
                case 2:
                    i11 = i12;
                    if (c8910u.m11792p(abstractC8916a2, i13, i15, i14, i10)) {
                        long j11 = unsafe.getLong(abstractC8916a2, j10);
                        iM11941h3 = AbstractC8936k.m11941h(i17);
                        iM11943j = AbstractC8936k.m11943j(j11);
                        iM11935b2 += iM11943j + iM11941h3;
                    }
                    c8910u = this;
                    break;
                case 3:
                    i11 = i12;
                    if (c8910u.m11792p(abstractC8916a2, i13, i15, i14, i10)) {
                        long j12 = unsafe.getLong(abstractC8916a2, j10);
                        iM11941h3 = AbstractC8936k.m11941h(i17);
                        iM11943j = AbstractC8936k.m11943j(j12);
                        iM11935b2 += iM11943j + iM11941h3;
                    }
                    c8910u = this;
                    break;
                case 4:
                    i11 = i12;
                    if (c8910u.m11792p(abstractC8916a2, i13, i15, i14, i10)) {
                        int i20 = unsafe.getInt(abstractC8916a2, j10);
                        iM11941h4 = AbstractC8936k.m11941h(i17);
                        iM11943j2 = AbstractC8936k.m11943j(i20);
                        iM11935b = iM11943j2 + iM11941h4;
                        iM11935b2 += iM11935b;
                    }
                    c8910u = this;
                    break;
                case 5:
                    i11 = i12;
                    if (c8910u.m11792p(abstractC8916a2, i13, i15, i14, i10)) {
                        iM11941h5 = AbstractC8936k.m11941h(i17);
                        iM11941h6 = iM11941h5 + 8;
                        iM11935b2 += iM11941h6;
                    }
                    c8910u = this;
                    abstractC8916a2 = abstractC8916a;
                    break;
                case 6:
                    i11 = i12;
                    if (c8910u.m11792p(abstractC8916a2, i13, i15, i14, i10)) {
                        iM11941h2 = AbstractC8936k.m11941h(i17);
                        iM11941h6 = iM11941h2 + 4;
                        iM11935b2 += iM11941h6;
                    }
                    c8910u = this;
                    abstractC8916a2 = abstractC8916a;
                    break;
                case 7:
                    i11 = i12;
                    if (c8910u.m11792p(abstractC8916a2, i13, i15, i14, i10)) {
                        iM11941h6 = AbstractC8936k.m11941h(i17) + 1;
                        iM11935b2 += iM11941h6;
                    }
                    c8910u = this;
                    abstractC8916a2 = abstractC8916a;
                    break;
                case 8:
                    i11 = i12;
                    if (c8910u.m11792p(abstractC8916a2, i13, i15, i14, i10)) {
                        Object object = unsafe.getObject(abstractC8916a2, j10);
                        iM11935b2 = (object instanceof AbstractC8930h ? AbstractC8936k.m11935b(i17, (AbstractC8930h) object) : AbstractC8936k.m11940g((String) object) + AbstractC8936k.m11941h(i17)) + iM11935b2;
                    }
                    c8910u = this;
                    break;
                case 9:
                    i11 = i12;
                    if (c8910u.m11792p(abstractC8916a2, i13, i15, i14, i10)) {
                        Object object2 = unsafe.getObject(abstractC8916a2, j10);
                        InterfaceC8927f0 interfaceC8927f0M11790n = c8910u.m11790n(i13);
                        Class<?> cls = C8929g0.f31119a;
                        if (object2 instanceof C8893C) {
                            iM11941h = AbstractC8936k.m11937d((C8893C) object2) + AbstractC8936k.m11941h(i17);
                        } else {
                            int iM11941h15 = AbstractC8936k.m11941h(i17);
                            int iMo11803d2 = ((AbstractC8916a) ((InterfaceC8907Q) object2)).mo11803d(interfaceC8927f0M11790n);
                            iM11941h = AbstractC8936k.m11942i(iMo11803d2) + iMo11803d2 + iM11941h15;
                        }
                        iM11935b2 += iM11941h;
                    }
                    break;
                case 10:
                    i11 = i12;
                    if (c8910u.m11792p(abstractC8916a2, i13, i15, i14, i10)) {
                        iM11935b = AbstractC8936k.m11935b(i17, (AbstractC8930h) unsafe.getObject(abstractC8916a2, j10));
                        iM11935b2 += iM11935b;
                    }
                    c8910u = this;
                    break;
                case 11:
                    i11 = i12;
                    if (c8910u.m11792p(abstractC8916a2, i13, i15, i14, i10)) {
                        int i21 = unsafe.getInt(abstractC8916a2, j10);
                        iM11941h4 = AbstractC8936k.m11941h(i17);
                        iM11943j2 = AbstractC8936k.m11942i(i21);
                        iM11935b = iM11943j2 + iM11941h4;
                        iM11935b2 += iM11935b;
                    }
                    c8910u = this;
                    break;
                case 12:
                    i11 = i12;
                    if (c8910u.m11792p(abstractC8916a2, i13, i15, i14, i10)) {
                        int i22 = unsafe.getInt(abstractC8916a2, j10);
                        iM11941h4 = AbstractC8936k.m11941h(i17);
                        iM11943j2 = AbstractC8936k.m11943j(i22);
                        iM11935b = iM11943j2 + iM11941h4;
                        iM11935b2 += iM11935b;
                    }
                    c8910u = this;
                    break;
                case 13:
                    i11 = i12;
                    if (c8910u.m11792p(abstractC8916a2, i13, i15, i14, i10)) {
                        iM11941h2 = AbstractC8936k.m11941h(i17);
                        iM11941h6 = iM11941h2 + 4;
                        iM11935b2 += iM11941h6;
                    }
                    c8910u = this;
                    abstractC8916a2 = abstractC8916a;
                    break;
                case 14:
                    i11 = i12;
                    if (c8910u.m11792p(abstractC8916a2, i13, i15, i14, i10)) {
                        iM11941h5 = AbstractC8936k.m11941h(i17);
                        iM11941h6 = iM11941h5 + 8;
                        iM11935b2 += iM11941h6;
                    }
                    c8910u = this;
                    abstractC8916a2 = abstractC8916a;
                    break;
                case 15:
                    i11 = i12;
                    if (c8910u.m11792p(abstractC8916a2, i13, i15, i14, i10)) {
                        int i23 = unsafe.getInt(abstractC8916a2, j10);
                        iM11941h4 = AbstractC8936k.m11941h(i17);
                        iM11943j2 = AbstractC8936k.m11938e(i23);
                        iM11935b = iM11943j2 + iM11941h4;
                        iM11935b2 += iM11935b;
                    }
                    c8910u = this;
                    break;
                case 16:
                    i11 = i12;
                    if (c8910u.m11792p(abstractC8916a2, i13, i15, i14, i10)) {
                        long j13 = unsafe.getLong(abstractC8916a2, j10);
                        iM11941h3 = AbstractC8936k.m11941h(i17);
                        iM11943j = AbstractC8936k.m11939f(j13);
                        iM11935b2 += iM11943j + iM11941h3;
                    }
                    c8910u = this;
                    break;
                case 17:
                    i11 = i12;
                    if (c8910u.m11792p(abstractC8916a2, i13, i15, i14, i10)) {
                        iM11941h = ((AbstractC8916a) ((InterfaceC8907Q) unsafe.getObject(abstractC8916a2, j10))).mo11803d(c8910u.m11790n(i13)) + (AbstractC8936k.m11941h(i17) * 2);
                        iM11935b2 += iM11941h;
                    }
                    break;
                case 18:
                    i11 = i12;
                    iM11941h = C8929g0.m11821c(i17, (List) unsafe.getObject(abstractC8916a2, j10));
                    iM11935b2 += iM11941h;
                    break;
                case 19:
                    i11 = i12;
                    iM11941h = C8929g0.m11820b(i17, (List) unsafe.getObject(abstractC8916a2, j10));
                    iM11935b2 += iM11941h;
                    break;
                case 20:
                    i11 = i12;
                    List list = (List) unsafe.getObject(abstractC8916a2, j10);
                    Class<?> cls2 = C8929g0.f31119a;
                    if (list.size() == 0) {
                        iM11941h7 = 0;
                    } else {
                        iM11941h7 = (AbstractC8936k.m11941h(i17) * list.size()) + C8929g0.m11823e(list);
                    }
                    iM11935b2 += iM11941h7;
                    break;
                case 21:
                    i11 = i12;
                    List list2 = (List) unsafe.getObject(abstractC8916a2, j10);
                    Class<?> cls3 = C8929g0.f31119a;
                    size = list2.size();
                    if (size == 0) {
                        iM11941h7 = 0;
                    } else {
                        iM11827i = C8929g0.m11827i(list2);
                        iM11941h8 = AbstractC8936k.m11941h(i17);
                        iM11941h7 = (iM11941h8 * size) + iM11827i;
                    }
                    iM11935b2 += iM11941h7;
                    break;
                case 22:
                    i11 = i12;
                    List list3 = (List) unsafe.getObject(abstractC8916a2, j10);
                    Class<?> cls4 = C8929g0.f31119a;
                    size = list3.size();
                    if (size == 0) {
                        iM11941h7 = 0;
                    } else {
                        iM11827i = C8929g0.m11822d(list3);
                        iM11941h8 = AbstractC8936k.m11941h(i17);
                        iM11941h7 = (iM11941h8 * size) + iM11827i;
                    }
                    iM11935b2 += iM11941h7;
                    break;
                case 23:
                    i11 = i12;
                    iM11941h = C8929g0.m11821c(i17, (List) unsafe.getObject(abstractC8916a2, j10));
                    iM11935b2 += iM11941h;
                    break;
                case 24:
                    i11 = i12;
                    iM11941h = C8929g0.m11820b(i17, (List) unsafe.getObject(abstractC8916a2, j10));
                    iM11935b2 += iM11941h;
                    break;
                case 25:
                    i11 = i12;
                    List list4 = (List) unsafe.getObject(abstractC8916a2, j10);
                    Class<?> cls5 = C8929g0.f31119a;
                    int size4 = list4.size();
                    iM11935b2 += size4 == 0 ? 0 : (AbstractC8936k.m11941h(i17) + 1) * size4;
                    break;
                case 26:
                    i11 = i12;
                    List list5 = (List) unsafe.getObject(abstractC8916a2, j10);
                    Class<?> cls6 = C8929g0.f31119a;
                    int size5 = list5.size();
                    if (size5 == 0) {
                        iM11941h7 = 0;
                    } else {
                        iM11941h7 = AbstractC8936k.m11941h(i17) * size5;
                        if (list5 instanceof InterfaceC8894D) {
                            InterfaceC8894D interfaceC8894D = (InterfaceC8894D) list5;
                            for (int i24 = 0; i24 < size5; i24++) {
                                Object objM11725w = interfaceC8894D.m11725w();
                                iM11941h7 = (objM11725w instanceof AbstractC8930h ? AbstractC8936k.m11936c((AbstractC8930h) objM11725w) : AbstractC8936k.m11940g((String) objM11725w)) + iM11941h7;
                            }
                        } else {
                            for (int i25 = 0; i25 < size5; i25++) {
                                Object obj = list5.get(i25);
                                iM11941h7 = (obj instanceof AbstractC8930h ? AbstractC8936k.m11936c((AbstractC8930h) obj) : AbstractC8936k.m11940g((String) obj)) + iM11941h7;
                            }
                        }
                    }
                    iM11935b2 += iM11941h7;
                    break;
                case 27:
                    i11 = i12;
                    List list6 = (List) unsafe.getObject(abstractC8916a2, j10);
                    InterfaceC8927f0 interfaceC8927f0M11790n2 = c8910u.m11790n(i13);
                    Class<?> cls7 = C8929g0.f31119a;
                    int size6 = list6.size();
                    if (size6 == 0) {
                        iM11941h9 = 0;
                    } else {
                        iM11941h9 = AbstractC8936k.m11941h(i17) * size6;
                        for (int i26 = 0; i26 < size6; i26++) {
                            Object obj2 = list6.get(i26);
                            if (obj2 instanceof C8893C) {
                                iM11941h9 = AbstractC8936k.m11937d((C8893C) obj2) + iM11941h9;
                            } else {
                                int iMo11803d3 = ((AbstractC8916a) ((InterfaceC8907Q) obj2)).mo11803d(interfaceC8927f0M11790n2);
                                iM11941h9 = AbstractC8936k.m11942i(iMo11803d3) + iMo11803d3 + iM11941h9;
                            }
                        }
                    }
                    iM11935b2 += iM11941h9;
                    break;
                case 28:
                    i11 = i12;
                    List list7 = (List) unsafe.getObject(abstractC8916a2, j10);
                    Class<?> cls8 = C8929g0.f31119a;
                    int size7 = list7.size();
                    if (size7 == 0) {
                        iM11941h7 = 0;
                    } else {
                        iM11941h7 = AbstractC8936k.m11941h(i17) * size7;
                        for (int i27 = 0; i27 < list7.size(); i27++) {
                            iM11941h7 += AbstractC8936k.m11936c((AbstractC8930h) list7.get(i27));
                        }
                    }
                    iM11935b2 += iM11941h7;
                    break;
                case 29:
                    i11 = i12;
                    List list8 = (List) unsafe.getObject(abstractC8916a2, j10);
                    Class<?> cls9 = C8929g0.f31119a;
                    size = list8.size();
                    if (size == 0) {
                        iM11941h7 = 0;
                    } else {
                        iM11827i = C8929g0.m11826h(list8);
                        iM11941h8 = AbstractC8936k.m11941h(i17);
                        iM11941h7 = (iM11941h8 * size) + iM11827i;
                    }
                    iM11935b2 += iM11941h7;
                    break;
                case 30:
                    i11 = i12;
                    List list9 = (List) unsafe.getObject(abstractC8916a2, j10);
                    Class<?> cls10 = C8929g0.f31119a;
                    size = list9.size();
                    if (size == 0) {
                        iM11941h7 = 0;
                    } else {
                        iM11827i = C8929g0.m11819a(list9);
                        iM11941h8 = AbstractC8936k.m11941h(i17);
                        iM11941h7 = (iM11941h8 * size) + iM11827i;
                    }
                    iM11935b2 += iM11941h7;
                    break;
                case 31:
                    i11 = i12;
                    iM11941h = C8929g0.m11820b(i17, (List) unsafe.getObject(abstractC8916a2, j10));
                    iM11935b2 += iM11941h;
                    break;
                case 32:
                    i11 = i12;
                    iM11941h = C8929g0.m11821c(i17, (List) unsafe.getObject(abstractC8916a2, j10));
                    iM11935b2 += iM11941h;
                    break;
                case 33:
                    i11 = i12;
                    List list10 = (List) unsafe.getObject(abstractC8916a2, j10);
                    Class<?> cls11 = C8929g0.f31119a;
                    size = list10.size();
                    if (size == 0) {
                        iM11941h7 = 0;
                    } else {
                        iM11827i = C8929g0.m11824f(list10);
                        iM11941h8 = AbstractC8936k.m11941h(i17);
                        iM11941h7 = (iM11941h8 * size) + iM11827i;
                    }
                    iM11935b2 += iM11941h7;
                    break;
                case 34:
                    i11 = i12;
                    List list11 = (List) unsafe.getObject(abstractC8916a2, j10);
                    Class<?> cls12 = C8929g0.f31119a;
                    size = list11.size();
                    if (size == 0) {
                        iM11941h7 = 0;
                    } else {
                        iM11827i = C8929g0.m11825g(list11);
                        iM11941h8 = AbstractC8936k.m11941h(i17);
                        iM11941h7 = (iM11941h8 * size) + iM11827i;
                    }
                    iM11935b2 += iM11941h7;
                    break;
                case 35:
                    i11 = i12;
                    List list12 = (List) unsafe.getObject(abstractC8916a2, j10);
                    Class<?> cls13 = C8929g0.f31119a;
                    size2 = list12.size() * 8;
                    if (size2 > 0) {
                        iM11941h10 = AbstractC8936k.m11941h(i17);
                        iM11942i = AbstractC8936k.m11942i(size2);
                        iM11935b2 += iM11942i + iM11941h10 + size2;
                    }
                    break;
                case 36:
                    i11 = i12;
                    List list13 = (List) unsafe.getObject(abstractC8916a2, j10);
                    Class<?> cls14 = C8929g0.f31119a;
                    size2 = list13.size() * 4;
                    if (size2 > 0) {
                        iM11941h10 = AbstractC8936k.m11941h(i17);
                        iM11942i = AbstractC8936k.m11942i(size2);
                        iM11935b2 += iM11942i + iM11941h10 + size2;
                    }
                    break;
                case 37:
                    i11 = i12;
                    size2 = C8929g0.m11823e((List) unsafe.getObject(abstractC8916a2, j10));
                    if (size2 > 0) {
                        iM11941h10 = AbstractC8936k.m11941h(i17);
                        iM11942i = AbstractC8936k.m11942i(size2);
                        iM11935b2 += iM11942i + iM11941h10 + size2;
                    }
                    break;
                case 38:
                    i11 = i12;
                    size2 = C8929g0.m11827i((List) unsafe.getObject(abstractC8916a2, j10));
                    if (size2 > 0) {
                        iM11941h10 = AbstractC8936k.m11941h(i17);
                        iM11942i = AbstractC8936k.m11942i(size2);
                        iM11935b2 += iM11942i + iM11941h10 + size2;
                    }
                    break;
                case 39:
                    i11 = i12;
                    size2 = C8929g0.m11822d((List) unsafe.getObject(abstractC8916a2, j10));
                    if (size2 > 0) {
                        iM11941h10 = AbstractC8936k.m11941h(i17);
                        iM11942i = AbstractC8936k.m11942i(size2);
                        iM11935b2 += iM11942i + iM11941h10 + size2;
                    }
                    break;
                case 40:
                    i11 = i12;
                    List list14 = (List) unsafe.getObject(abstractC8916a2, j10);
                    Class<?> cls15 = C8929g0.f31119a;
                    size2 = list14.size() * 8;
                    if (size2 > 0) {
                        iM11941h10 = AbstractC8936k.m11941h(i17);
                        iM11942i = AbstractC8936k.m11942i(size2);
                        iM11935b2 += iM11942i + iM11941h10 + size2;
                    }
                    break;
                case 41:
                    i11 = i12;
                    List list15 = (List) unsafe.getObject(abstractC8916a2, j10);
                    Class<?> cls16 = C8929g0.f31119a;
                    size2 = list15.size() * 4;
                    if (size2 > 0) {
                        iM11941h10 = AbstractC8936k.m11941h(i17);
                        iM11942i = AbstractC8936k.m11942i(size2);
                        iM11935b2 += iM11942i + iM11941h10 + size2;
                    }
                    break;
                case 42:
                    i11 = i12;
                    List list16 = (List) unsafe.getObject(abstractC8916a2, j10);
                    Class<?> cls17 = C8929g0.f31119a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        iM11941h10 = AbstractC8936k.m11941h(i17);
                        iM11942i = AbstractC8936k.m11942i(size2);
                        iM11935b2 += iM11942i + iM11941h10 + size2;
                    }
                    break;
                case 43:
                    i11 = i12;
                    size2 = C8929g0.m11826h((List) unsafe.getObject(abstractC8916a2, j10));
                    if (size2 > 0) {
                        iM11941h10 = AbstractC8936k.m11941h(i17);
                        iM11942i = AbstractC8936k.m11942i(size2);
                        iM11935b2 += iM11942i + iM11941h10 + size2;
                    }
                    break;
                case 44:
                    i11 = i12;
                    size2 = C8929g0.m11819a((List) unsafe.getObject(abstractC8916a2, j10));
                    if (size2 > 0) {
                        iM11941h10 = AbstractC8936k.m11941h(i17);
                        iM11942i = AbstractC8936k.m11942i(size2);
                        iM11935b2 += iM11942i + iM11941h10 + size2;
                    }
                    break;
                case 45:
                    i11 = i12;
                    List list17 = (List) unsafe.getObject(abstractC8916a2, j10);
                    Class<?> cls18 = C8929g0.f31119a;
                    size2 = list17.size() * 4;
                    if (size2 > 0) {
                        iM11941h10 = AbstractC8936k.m11941h(i17);
                        iM11942i = AbstractC8936k.m11942i(size2);
                        iM11935b2 += iM11942i + iM11941h10 + size2;
                    }
                    break;
                case 46:
                    i11 = i12;
                    List list18 = (List) unsafe.getObject(abstractC8916a2, j10);
                    Class<?> cls19 = C8929g0.f31119a;
                    size2 = list18.size() * 8;
                    if (size2 > 0) {
                        iM11941h10 = AbstractC8936k.m11941h(i17);
                        iM11942i = AbstractC8936k.m11942i(size2);
                        iM11935b2 += iM11942i + iM11941h10 + size2;
                    }
                    break;
                case 47:
                    i11 = i12;
                    size2 = C8929g0.m11824f((List) unsafe.getObject(abstractC8916a2, j10));
                    if (size2 > 0) {
                        iM11941h10 = AbstractC8936k.m11941h(i17);
                        iM11942i = AbstractC8936k.m11942i(size2);
                        iM11935b2 += iM11942i + iM11941h10 + size2;
                    }
                    break;
                case 48:
                    i11 = i12;
                    size2 = C8929g0.m11825g((List) unsafe.getObject(abstractC8916a2, j10));
                    if (size2 > 0) {
                        iM11941h10 = AbstractC8936k.m11941h(i17);
                        iM11942i = AbstractC8936k.m11942i(size2);
                        iM11935b2 += iM11942i + iM11941h10 + size2;
                    }
                    break;
                case 49:
                    List list19 = (List) unsafe.getObject(abstractC8916a2, j10);
                    InterfaceC8927f0 interfaceC8927f0M11790n3 = c8910u.m11790n(i13);
                    Class<?> cls20 = C8929g0.f31119a;
                    int size8 = list19.size();
                    if (size8 == 0) {
                        iMo11803d = 0;
                    } else {
                        int i28 = 0;
                        iMo11803d = 0;
                        while (i28 < size8) {
                            iMo11803d += ((AbstractC8916a) ((InterfaceC8907Q) list19.get(i28))).mo11803d(interfaceC8927f0M11790n3) + (AbstractC8936k.m11941h(i17) * 2);
                            i28++;
                            i12 = i12;
                        }
                    }
                    i11 = i12;
                    iM11935b2 += iMo11803d;
                    break;
                case 50:
                    iMo11746f = c8910u.f31094o.mo11746f(unsafe.getObject(abstractC8916a2, j10), i17, c8910u.m11789m(i13));
                    iM11935b2 += iMo11746f;
                    i11 = i12;
                    break;
                case 51:
                    if (c8910u.m11793r(i17, i13, abstractC8916a2)) {
                        iM11941h11 = AbstractC8936k.m11941h(i17);
                        iMo11746f = iM11941h11 + 8;
                        iM11935b2 += iMo11746f;
                    }
                    i11 = i12;
                    break;
                case 52:
                    if (c8910u.m11793r(i17, i13, abstractC8916a2)) {
                        iM11941h12 = AbstractC8936k.m11941h(i17);
                        iMo11746f = iM11941h12 + 4;
                        iM11935b2 += iMo11746f;
                    }
                    i11 = i12;
                    break;
                case 53:
                    if (c8910u.m11793r(i17, i13, abstractC8916a2)) {
                        long jM11758B = m11758B(j10, abstractC8916a2);
                        iM11941h13 = AbstractC8936k.m11941h(i17);
                        iM11943j3 = AbstractC8936k.m11943j(jM11758B);
                        iM11935b2 += iM11943j3 + iM11941h13;
                    }
                    i11 = i12;
                    break;
                case 54:
                    if (c8910u.m11793r(i17, i13, abstractC8916a2)) {
                        long jM11758B2 = m11758B(j10, abstractC8916a2);
                        iM11941h13 = AbstractC8936k.m11941h(i17);
                        iM11943j3 = AbstractC8936k.m11943j(jM11758B2);
                        iM11935b2 += iM11943j3 + iM11941h13;
                    }
                    i11 = i12;
                    break;
                case 55:
                    if (c8910u.m11793r(i17, i13, abstractC8916a2)) {
                        int iM11757A = m11757A(j10, abstractC8916a2);
                        iM11941h14 = AbstractC8936k.m11941h(i17);
                        iM11943j4 = AbstractC8936k.m11943j(iM11757A);
                        iMo11746f = iM11943j4 + iM11941h14;
                        iM11935b2 += iMo11746f;
                    }
                    i11 = i12;
                    break;
                case 56:
                    if (c8910u.m11793r(i17, i13, abstractC8916a2)) {
                        iM11941h11 = AbstractC8936k.m11941h(i17);
                        iMo11746f = iM11941h11 + 8;
                        iM11935b2 += iMo11746f;
                    }
                    i11 = i12;
                    break;
                case 57:
                    if (c8910u.m11793r(i17, i13, abstractC8916a2)) {
                        iM11941h12 = AbstractC8936k.m11941h(i17);
                        iMo11746f = iM11941h12 + 4;
                        iM11935b2 += iMo11746f;
                    }
                    i11 = i12;
                    break;
                case 58:
                    if (c8910u.m11793r(i17, i13, abstractC8916a2)) {
                        iMo11746f = AbstractC8936k.m11941h(i17) + i12;
                        iM11935b2 += iMo11746f;
                    }
                    i11 = i12;
                    break;
                case 59:
                    if (c8910u.m11793r(i17, i13, abstractC8916a2)) {
                        Object object3 = unsafe.getObject(abstractC8916a2, j10);
                        iM11935b2 = (object3 instanceof AbstractC8930h ? AbstractC8936k.m11935b(i17, (AbstractC8930h) object3) : AbstractC8936k.m11940g((String) object3) + AbstractC8936k.m11941h(i17)) + iM11935b2;
                    }
                    i11 = i12;
                    break;
                case 60:
                    if (c8910u.m11793r(i17, i13, abstractC8916a2)) {
                        Object object4 = unsafe.getObject(abstractC8916a2, j10);
                        InterfaceC8927f0 interfaceC8927f0M11790n4 = c8910u.m11790n(i13);
                        Class<?> cls21 = C8929g0.f31119a;
                        if (object4 instanceof C8893C) {
                            iM11941h14 = AbstractC8936k.m11941h(i17);
                            iM11943j4 = AbstractC8936k.m11937d((C8893C) object4);
                            iMo11746f = iM11943j4 + iM11941h14;
                        } else {
                            int iM11941h16 = AbstractC8936k.m11941h(i17);
                            int iMo11803d4 = ((AbstractC8916a) ((InterfaceC8907Q) object4)).mo11803d(interfaceC8927f0M11790n4);
                            iMo11746f = AbstractC8936k.m11942i(iMo11803d4) + iMo11803d4 + iM11941h16;
                        }
                        iM11935b2 += iMo11746f;
                    }
                    i11 = i12;
                    break;
                case 61:
                    if (c8910u.m11793r(i17, i13, abstractC8916a2)) {
                        iMo11746f = AbstractC8936k.m11935b(i17, (AbstractC8930h) unsafe.getObject(abstractC8916a2, j10));
                        iM11935b2 += iMo11746f;
                    }
                    i11 = i12;
                    break;
                case 62:
                    if (c8910u.m11793r(i17, i13, abstractC8916a2)) {
                        int iM11757A2 = m11757A(j10, abstractC8916a2);
                        iM11941h14 = AbstractC8936k.m11941h(i17);
                        iM11943j4 = AbstractC8936k.m11942i(iM11757A2);
                        iMo11746f = iM11943j4 + iM11941h14;
                        iM11935b2 += iMo11746f;
                    }
                    i11 = i12;
                    break;
                case 63:
                    if (c8910u.m11793r(i17, i13, abstractC8916a2)) {
                        int iM11757A3 = m11757A(j10, abstractC8916a2);
                        iM11941h14 = AbstractC8936k.m11941h(i17);
                        iM11943j4 = AbstractC8936k.m11943j(iM11757A3);
                        iMo11746f = iM11943j4 + iM11941h14;
                        iM11935b2 += iMo11746f;
                    }
                    i11 = i12;
                    break;
                case 64:
                    if (c8910u.m11793r(i17, i13, abstractC8916a2)) {
                        iM11941h12 = AbstractC8936k.m11941h(i17);
                        iMo11746f = iM11941h12 + 4;
                        iM11935b2 += iMo11746f;
                    }
                    i11 = i12;
                    break;
                case 65:
                    if (c8910u.m11793r(i17, i13, abstractC8916a2)) {
                        iM11941h11 = AbstractC8936k.m11941h(i17);
                        iMo11746f = iM11941h11 + 8;
                        iM11935b2 += iMo11746f;
                    }
                    i11 = i12;
                    break;
                case 66:
                    if (c8910u.m11793r(i17, i13, abstractC8916a2)) {
                        int iM11757A4 = m11757A(j10, abstractC8916a2);
                        iM11941h14 = AbstractC8936k.m11941h(i17);
                        iM11943j4 = AbstractC8936k.m11938e(iM11757A4);
                        iMo11746f = iM11943j4 + iM11941h14;
                        iM11935b2 += iMo11746f;
                    }
                    i11 = i12;
                    break;
                case 67:
                    if (c8910u.m11793r(i17, i13, abstractC8916a2)) {
                        long jM11758B3 = m11758B(j10, abstractC8916a2);
                        iM11941h13 = AbstractC8936k.m11941h(i17);
                        iM11943j3 = AbstractC8936k.m11939f(jM11758B3);
                        iM11935b2 += iM11943j3 + iM11941h13;
                    }
                    i11 = i12;
                    break;
                case 68:
                    if (c8910u.m11793r(i17, i13, abstractC8916a2)) {
                        iMo11746f = ((AbstractC8916a) ((InterfaceC8907Q) unsafe.getObject(abstractC8916a2, j10))).mo11803d(c8910u.m11790n(i13)) + (AbstractC8936k.m11941h(i17) * 2);
                        iM11935b2 += iMo11746f;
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

    @Override // androidx.datastore.preferences.protobuf.InterfaceC8927f0
    /* JADX INFO: renamed from: f */
    public final void mo11782f(Object obj, C8934j c8934j, C8944o c8944o) throws IOException {
        c8944o.getClass();
        if (!m11762q(obj)) {
            throw new IllegalArgumentException(C1505A.m2595b(obj, "Mutating immutable message: "));
        }
        m11794s(this.f31092m, this.f31093n, obj, c8934j, c8944o);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00e1 A[PHI: r3
      0x00e1: PHI (r3v32 int) = (r3v10 int), (r3v33 int) binds: [B:83:0x0216, B:41:0x00df] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.datastore.preferences.protobuf.InterfaceC8927f0
    /* JADX INFO: renamed from: g */
    public final int mo11783g(AbstractC8957w abstractC8957w) {
        int i10;
        int iM12083b;
        int i11;
        int[] iArr = this.f31080a;
        int length = iArr.length;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13 += 3) {
            int iM11774N = m11774N(i13);
            int i14 = iArr[i13];
            long j10 = 1048575 & iM11774N;
            int i15 = 1237;
            int iHashCode = 37;
            switch (m11760M(iM11774N)) {
                case 0:
                    i10 = i12 * 53;
                    iM12083b = C8959y.m12083b(Double.doubleToLongBits(C8945o0.f31198c.mo12021d(j10, abstractC8957w)));
                    i12 = iM12083b + i10;
                    break;
                case 1:
                    i10 = i12 * 53;
                    iM12083b = Float.floatToIntBits(C8945o0.f31198c.mo12022e(j10, abstractC8957w));
                    i12 = iM12083b + i10;
                    break;
                case 2:
                    i10 = i12 * 53;
                    iM12083b = C8959y.m12083b(C8945o0.f31198c.m12032g(j10, abstractC8957w));
                    i12 = iM12083b + i10;
                    break;
                case 3:
                    i10 = i12 * 53;
                    iM12083b = C8959y.m12083b(C8945o0.f31198c.m12032g(j10, abstractC8957w));
                    i12 = iM12083b + i10;
                    break;
                case 4:
                    i10 = i12 * 53;
                    iM12083b = C8945o0.f31198c.m12031f(j10, abstractC8957w);
                    i12 = iM12083b + i10;
                    break;
                case 5:
                    i10 = i12 * 53;
                    iM12083b = C8959y.m12083b(C8945o0.f31198c.m12032g(j10, abstractC8957w));
                    i12 = iM12083b + i10;
                    break;
                case 6:
                    i10 = i12 * 53;
                    iM12083b = C8945o0.f31198c.m12031f(j10, abstractC8957w);
                    i12 = iM12083b + i10;
                    break;
                case 7:
                    i11 = i12 * 53;
                    boolean zMo12020c = C8945o0.f31198c.mo12020c(j10, abstractC8957w);
                    Charset charset = C8959y.f31224a;
                    if (zMo12020c) {
                        i15 = 1231;
                    }
                    i12 = i15 + i11;
                    break;
                case 8:
                    i10 = i12 * 53;
                    iM12083b = ((String) C8945o0.f31198c.m12033h(j10, abstractC8957w)).hashCode();
                    i12 = iM12083b + i10;
                    break;
                case 9:
                    Object objM12033h = C8945o0.f31198c.m12033h(j10, abstractC8957w);
                    if (objM12033h != null) {
                        iHashCode = objM12033h.hashCode();
                    }
                    i12 = (i12 * 53) + iHashCode;
                    break;
                case 10:
                    i10 = i12 * 53;
                    iM12083b = C8945o0.f31198c.m12033h(j10, abstractC8957w).hashCode();
                    i12 = iM12083b + i10;
                    break;
                case 11:
                    i10 = i12 * 53;
                    iM12083b = C8945o0.f31198c.m12031f(j10, abstractC8957w);
                    i12 = iM12083b + i10;
                    break;
                case 12:
                    i10 = i12 * 53;
                    iM12083b = C8945o0.f31198c.m12031f(j10, abstractC8957w);
                    i12 = iM12083b + i10;
                    break;
                case 13:
                    i10 = i12 * 53;
                    iM12083b = C8945o0.f31198c.m12031f(j10, abstractC8957w);
                    i12 = iM12083b + i10;
                    break;
                case 14:
                    i10 = i12 * 53;
                    iM12083b = C8959y.m12083b(C8945o0.f31198c.m12032g(j10, abstractC8957w));
                    i12 = iM12083b + i10;
                    break;
                case 15:
                    i10 = i12 * 53;
                    iM12083b = C8945o0.f31198c.m12031f(j10, abstractC8957w);
                    i12 = iM12083b + i10;
                    break;
                case 16:
                    i10 = i12 * 53;
                    iM12083b = C8959y.m12083b(C8945o0.f31198c.m12032g(j10, abstractC8957w));
                    i12 = iM12083b + i10;
                    break;
                case 17:
                    Object objM12033h2 = C8945o0.f31198c.m12033h(j10, abstractC8957w);
                    if (objM12033h2 != null) {
                        iHashCode = objM12033h2.hashCode();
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
                    iM12083b = C8945o0.f31198c.m12033h(j10, abstractC8957w).hashCode();
                    i12 = iM12083b + i10;
                    break;
                case 50:
                    i10 = i12 * 53;
                    iM12083b = C8945o0.f31198c.m12033h(j10, abstractC8957w).hashCode();
                    i12 = iM12083b + i10;
                    break;
                case 51:
                    if (m11793r(i14, i13, abstractC8957w)) {
                        i10 = i12 * 53;
                        iM12083b = C8959y.m12083b(Double.doubleToLongBits(((Double) C8945o0.f31198c.m12033h(j10, abstractC8957w)).doubleValue()));
                        i12 = iM12083b + i10;
                    }
                    break;
                case 52:
                    if (m11793r(i14, i13, abstractC8957w)) {
                        i10 = i12 * 53;
                        iM12083b = Float.floatToIntBits(((Float) C8945o0.f31198c.m12033h(j10, abstractC8957w)).floatValue());
                        i12 = iM12083b + i10;
                    }
                    break;
                case 53:
                    if (m11793r(i14, i13, abstractC8957w)) {
                        i10 = i12 * 53;
                        iM12083b = C8959y.m12083b(m11758B(j10, abstractC8957w));
                        i12 = iM12083b + i10;
                    }
                    break;
                case 54:
                    if (m11793r(i14, i13, abstractC8957w)) {
                        i10 = i12 * 53;
                        iM12083b = C8959y.m12083b(m11758B(j10, abstractC8957w));
                        i12 = iM12083b + i10;
                    }
                    break;
                case 55:
                    if (m11793r(i14, i13, abstractC8957w)) {
                        i10 = i12 * 53;
                        iM12083b = m11757A(j10, abstractC8957w);
                        i12 = iM12083b + i10;
                    }
                    break;
                case 56:
                    if (m11793r(i14, i13, abstractC8957w)) {
                        i10 = i12 * 53;
                        iM12083b = C8959y.m12083b(m11758B(j10, abstractC8957w));
                        i12 = iM12083b + i10;
                    }
                    break;
                case 57:
                    if (m11793r(i14, i13, abstractC8957w)) {
                        i10 = i12 * 53;
                        iM12083b = m11757A(j10, abstractC8957w);
                        i12 = iM12083b + i10;
                    }
                    break;
                case 58:
                    if (m11793r(i14, i13, abstractC8957w)) {
                        i11 = i12 * 53;
                        boolean zBooleanValue = ((Boolean) C8945o0.f31198c.m12033h(j10, abstractC8957w)).booleanValue();
                        Charset charset2 = C8959y.f31224a;
                        if (zBooleanValue) {
                            i15 = 1231;
                        }
                        i12 = i15 + i11;
                    }
                    break;
                case 59:
                    if (m11793r(i14, i13, abstractC8957w)) {
                        i10 = i12 * 53;
                        iM12083b = ((String) C8945o0.f31198c.m12033h(j10, abstractC8957w)).hashCode();
                        i12 = iM12083b + i10;
                    }
                    break;
                case 60:
                    if (m11793r(i14, i13, abstractC8957w)) {
                        i10 = i12 * 53;
                        iM12083b = C8945o0.f31198c.m12033h(j10, abstractC8957w).hashCode();
                        i12 = iM12083b + i10;
                    }
                    break;
                case 61:
                    if (m11793r(i14, i13, abstractC8957w)) {
                        i10 = i12 * 53;
                        iM12083b = C8945o0.f31198c.m12033h(j10, abstractC8957w).hashCode();
                        i12 = iM12083b + i10;
                    }
                    break;
                case 62:
                    if (m11793r(i14, i13, abstractC8957w)) {
                        i10 = i12 * 53;
                        iM12083b = m11757A(j10, abstractC8957w);
                        i12 = iM12083b + i10;
                    }
                    break;
                case 63:
                    if (m11793r(i14, i13, abstractC8957w)) {
                        i10 = i12 * 53;
                        iM12083b = m11757A(j10, abstractC8957w);
                        i12 = iM12083b + i10;
                    }
                    break;
                case 64:
                    if (m11793r(i14, i13, abstractC8957w)) {
                        i10 = i12 * 53;
                        iM12083b = m11757A(j10, abstractC8957w);
                        i12 = iM12083b + i10;
                    }
                    break;
                case 65:
                    if (m11793r(i14, i13, abstractC8957w)) {
                        i10 = i12 * 53;
                        iM12083b = C8959y.m12083b(m11758B(j10, abstractC8957w));
                        i12 = iM12083b + i10;
                    }
                    break;
                case 66:
                    if (m11793r(i14, i13, abstractC8957w)) {
                        i10 = i12 * 53;
                        iM12083b = m11757A(j10, abstractC8957w);
                        i12 = iM12083b + i10;
                    }
                    break;
                case 67:
                    if (m11793r(i14, i13, abstractC8957w)) {
                        i10 = i12 * 53;
                        iM12083b = C8959y.m12083b(m11758B(j10, abstractC8957w));
                        i12 = iM12083b + i10;
                    }
                    break;
                case 68:
                    if (m11793r(i14, i13, abstractC8957w)) {
                        i10 = i12 * 53;
                        iM12083b = C8945o0.f31198c.m12033h(j10, abstractC8957w).hashCode();
                        i12 = iM12083b + i10;
                    }
                    break;
            }
        }
        int iHashCode2 = this.f31092m.mo11985g(abstractC8957w).hashCode() + (i12 * 53);
        if (!this.f31085f) {
            return iHashCode2;
        }
        return this.f31093n.mo12040c(abstractC8957w).f31209a.hashCode() + (iHashCode2 * 53);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006e  */
    @Override // androidx.datastore.preferences.protobuf.InterfaceC8927f0
    /* JADX INFO: renamed from: h */
    public final void mo11784h(T t9, InterfaceC8953s0 interfaceC8953s0) throws IOException {
        Map.Entry entry;
        Iterator it;
        C8938l c8938l = (C8938l) interfaceC8953s0;
        c8938l.getClass();
        if (InterfaceC8953s0.a.ASCENDING != InterfaceC8953s0.a.DESCENDING) {
            m11775O(t9, interfaceC8953s0);
            return;
        }
        AbstractC8939l0<?, ?> abstractC8939l0 = this.f31092m;
        abstractC8939l0.mo11996r(abstractC8939l0.mo11985g(t9), interfaceC8953s0);
        boolean z10 = this.f31085f;
        AbstractC8946p<?> abstractC8946p = this.f31093n;
        if (z10) {
            C8952s<T> c8952sMo12040c = abstractC8946p.mo12040c(t9);
            if (c8952sMo12040c.f31209a.isEmpty()) {
                entry = null;
            } else {
                C8931h0 c8931h0 = c8952sMo12040c.f31209a;
                if (c8931h0.isEmpty()) {
                    it = Collections.emptyIterator();
                } else if (c8952sMo12040c.f31211c) {
                    if (c8931h0.f31153f == null) {
                        c8931h0.f31153f = new C8933i0.b();
                    }
                    it = new C8892B.b(c8931h0.f31153f.iterator());
                } else {
                    if (c8931h0.f31153f == null) {
                        c8931h0.f31153f = new C8933i0.b();
                    }
                    it = c8931h0.f31153f.iterator();
                }
                entry = (Map.Entry) it.next();
            }
        } else {
            entry = null;
        }
        int[] iArr = this.f31080a;
        for (int length = iArr.length - 3; length >= 0; length -= 3) {
            int iM11774N = m11774N(length);
            int i10 = iArr[length];
            if (entry != null) {
                abstractC8946p.mo12038a(entry);
                if (i10 < 0) {
                    abstractC8946p.mo12047j(entry);
                    throw null;
                }
            }
            switch (m11760M(iM11774N)) {
                case 0:
                    if (m11791o(length, t9)) {
                        double dMo12021d = C8945o0.f31198c.mo12021d(iM11774N & 1048575, t9);
                        AbstractC8936k abstractC8936k = c8938l.f31181a;
                        abstractC8936k.getClass();
                        abstractC8936k.mo11959s(i10, Double.doubleToRawLongBits(dMo12021d));
                    }
                    break;
                case 1:
                    if (m11791o(length, t9)) {
                        float fMo12022e = C8945o0.f31198c.mo12022e(iM11774N & 1048575, t9);
                        AbstractC8936k abstractC8936k2 = c8938l.f31181a;
                        abstractC8936k2.getClass();
                        abstractC8936k2.mo11957q(i10, Float.floatToRawIntBits(fMo12022e));
                    }
                    break;
                case 2:
                    if (m11791o(length, t9)) {
                        c8938l.f31181a.mo11949F(i10, C8945o0.f31198c.m12032g(iM11774N & 1048575, t9));
                    }
                    break;
                case 3:
                    if (m11791o(length, t9)) {
                        c8938l.f31181a.mo11949F(i10, C8945o0.f31198c.m12032g(iM11774N & 1048575, t9));
                    }
                    break;
                case 4:
                    if (m11791o(length, t9)) {
                        c8938l.f31181a.mo11961u(i10, C8945o0.f31198c.m12031f(iM11774N & 1048575, t9));
                    }
                    break;
                case 5:
                    if (m11791o(length, t9)) {
                        c8938l.f31181a.mo11959s(i10, C8945o0.f31198c.m12032g(iM11774N & 1048575, t9));
                    }
                    break;
                case 6:
                    if (m11791o(length, t9)) {
                        c8938l.f31181a.mo11957q(i10, C8945o0.f31198c.m12031f(iM11774N & 1048575, t9));
                    }
                    break;
                case 7:
                    if (m11791o(length, t9)) {
                        c8938l.f31181a.mo11953m(i10, C8945o0.f31198c.mo12020c(iM11774N & 1048575, t9));
                    }
                    break;
                case 8:
                    if (m11791o(length, t9)) {
                        m11761Q(i10, C8945o0.f31198c.m12033h(iM11774N & 1048575, t9), interfaceC8953s0);
                    }
                    break;
                case 9:
                    if (m11791o(length, t9)) {
                        c8938l.f31181a.mo11963w(i10, (InterfaceC8907Q) C8945o0.f31198c.m12033h(iM11774N & 1048575, t9), m11790n(length));
                    }
                    break;
                case 10:
                    if (m11791o(length, t9)) {
                        c8938l.m11976a(i10, (AbstractC8930h) C8945o0.f31198c.m12033h(iM11774N & 1048575, t9));
                    }
                    break;
                case 11:
                    if (m11791o(length, t9)) {
                        c8938l.f31181a.mo11947D(i10, C8945o0.f31198c.m12031f(iM11774N & 1048575, t9));
                    }
                    break;
                case 12:
                    if (m11791o(length, t9)) {
                        c8938l.f31181a.mo11961u(i10, C8945o0.f31198c.m12031f(iM11774N & 1048575, t9));
                    }
                    break;
                case 13:
                    if (m11791o(length, t9)) {
                        c8938l.f31181a.mo11957q(i10, C8945o0.f31198c.m12031f(iM11774N & 1048575, t9));
                    }
                    break;
                case 14:
                    if (m11791o(length, t9)) {
                        c8938l.f31181a.mo11959s(i10, C8945o0.f31198c.m12032g(iM11774N & 1048575, t9));
                    }
                    break;
                case 15:
                    if (m11791o(length, t9)) {
                        int iM12031f = C8945o0.f31198c.m12031f(iM11774N & 1048575, t9);
                        c8938l.f31181a.mo11947D(i10, (iM12031f >> 31) ^ (iM12031f << 1));
                    }
                    break;
                case 16:
                    if (m11791o(length, t9)) {
                        long jM12032g = C8945o0.f31198c.m12032g(iM11774N & 1048575, t9);
                        c8938l.f31181a.mo11949F(i10, (jM12032g << 1) ^ (jM12032g >> 63));
                    }
                    break;
                case 17:
                    if (m11791o(length, t9)) {
                        c8938l.m11977b(i10, C8945o0.f31198c.m12033h(iM11774N & 1048575, t9), m11790n(length));
                    }
                    break;
                case 18:
                    C8929g0.m11834p(iArr[length], (List) C8945o0.f31198c.m12033h(iM11774N & 1048575, t9), interfaceC8953s0, false);
                    break;
                case 19:
                    C8929g0.m11838t(iArr[length], (List) C8945o0.f31198c.m12033h(iM11774N & 1048575, t9), interfaceC8953s0, false);
                    break;
                case 20:
                    C8929g0.m11841w(iArr[length], (List) C8945o0.f31198c.m12033h(iM11774N & 1048575, t9), interfaceC8953s0, false);
                    break;
                case 21:
                    C8929g0.m11818E(iArr[length], (List) C8945o0.f31198c.m12033h(iM11774N & 1048575, t9), interfaceC8953s0, false);
                    break;
                case 22:
                    C8929g0.m11840v(iArr[length], (List) C8945o0.f31198c.m12033h(iM11774N & 1048575, t9), interfaceC8953s0, false);
                    break;
                case 23:
                    C8929g0.m11837s(iArr[length], (List) C8945o0.f31198c.m12033h(iM11774N & 1048575, t9), interfaceC8953s0, false);
                    break;
                case 24:
                    C8929g0.m11836r(iArr[length], (List) C8945o0.f31198c.m12033h(iM11774N & 1048575, t9), interfaceC8953s0, false);
                    break;
                case 25:
                    C8929g0.m11832n(iArr[length], (List) C8945o0.f31198c.m12033h(iM11774N & 1048575, t9), interfaceC8953s0, false);
                    break;
                case 26:
                    C8929g0.m11816C(iArr[length], (List) C8945o0.f31198c.m12033h(iM11774N & 1048575, t9), interfaceC8953s0);
                    break;
                case 27:
                    C8929g0.m11842x(iArr[length], (List) C8945o0.f31198c.m12033h(iM11774N & 1048575, t9), interfaceC8953s0, m11790n(length));
                    break;
                case 28:
                    C8929g0.m11833o(iArr[length], (List) C8945o0.f31198c.m12033h(iM11774N & 1048575, t9), interfaceC8953s0);
                    break;
                case 29:
                    C8929g0.m11817D(iArr[length], (List) C8945o0.f31198c.m12033h(iM11774N & 1048575, t9), interfaceC8953s0, false);
                    break;
                case 30:
                    C8929g0.m11835q(iArr[length], (List) C8945o0.f31198c.m12033h(iM11774N & 1048575, t9), interfaceC8953s0, false);
                    break;
                case 31:
                    C8929g0.m11843y(iArr[length], (List) C8945o0.f31198c.m12033h(iM11774N & 1048575, t9), interfaceC8953s0, false);
                    break;
                case 32:
                    C8929g0.m11844z(iArr[length], (List) C8945o0.f31198c.m12033h(iM11774N & 1048575, t9), interfaceC8953s0, false);
                    break;
                case 33:
                    C8929g0.m11814A(iArr[length], (List) C8945o0.f31198c.m12033h(iM11774N & 1048575, t9), interfaceC8953s0, false);
                    break;
                case 34:
                    C8929g0.m11815B(iArr[length], (List) C8945o0.f31198c.m12033h(iM11774N & 1048575, t9), interfaceC8953s0, false);
                    break;
                case 35:
                    C8929g0.m11834p(iArr[length], (List) C8945o0.f31198c.m12033h(iM11774N & 1048575, t9), interfaceC8953s0, true);
                    break;
                case 36:
                    C8929g0.m11838t(iArr[length], (List) C8945o0.f31198c.m12033h(iM11774N & 1048575, t9), interfaceC8953s0, true);
                    break;
                case 37:
                    C8929g0.m11841w(iArr[length], (List) C8945o0.f31198c.m12033h(iM11774N & 1048575, t9), interfaceC8953s0, true);
                    break;
                case 38:
                    C8929g0.m11818E(iArr[length], (List) C8945o0.f31198c.m12033h(iM11774N & 1048575, t9), interfaceC8953s0, true);
                    break;
                case 39:
                    C8929g0.m11840v(iArr[length], (List) C8945o0.f31198c.m12033h(iM11774N & 1048575, t9), interfaceC8953s0, true);
                    break;
                case 40:
                    C8929g0.m11837s(iArr[length], (List) C8945o0.f31198c.m12033h(iM11774N & 1048575, t9), interfaceC8953s0, true);
                    break;
                case 41:
                    C8929g0.m11836r(iArr[length], (List) C8945o0.f31198c.m12033h(iM11774N & 1048575, t9), interfaceC8953s0, true);
                    break;
                case 42:
                    C8929g0.m11832n(iArr[length], (List) C8945o0.f31198c.m12033h(iM11774N & 1048575, t9), interfaceC8953s0, true);
                    break;
                case 43:
                    C8929g0.m11817D(iArr[length], (List) C8945o0.f31198c.m12033h(iM11774N & 1048575, t9), interfaceC8953s0, true);
                    break;
                case 44:
                    C8929g0.m11835q(iArr[length], (List) C8945o0.f31198c.m12033h(iM11774N & 1048575, t9), interfaceC8953s0, true);
                    break;
                case 45:
                    C8929g0.m11843y(iArr[length], (List) C8945o0.f31198c.m12033h(iM11774N & 1048575, t9), interfaceC8953s0, true);
                    break;
                case 46:
                    C8929g0.m11844z(iArr[length], (List) C8945o0.f31198c.m12033h(iM11774N & 1048575, t9), interfaceC8953s0, true);
                    break;
                case 47:
                    C8929g0.m11814A(iArr[length], (List) C8945o0.f31198c.m12033h(iM11774N & 1048575, t9), interfaceC8953s0, true);
                    break;
                case 48:
                    C8929g0.m11815B(iArr[length], (List) C8945o0.f31198c.m12033h(iM11774N & 1048575, t9), interfaceC8953s0, true);
                    break;
                case 49:
                    C8929g0.m11839u(iArr[length], (List) C8945o0.f31198c.m12033h(iM11774N & 1048575, t9), interfaceC8953s0, m11790n(length));
                    break;
                case 50:
                    m11776P(interfaceC8953s0, i10, C8945o0.f31198c.m12033h(iM11774N & 1048575, t9), length);
                    break;
                case 51:
                    if (m11793r(i10, length, t9)) {
                        double dDoubleValue = ((Double) C8945o0.f31198c.m12033h(iM11774N & 1048575, t9)).doubleValue();
                        AbstractC8936k abstractC8936k3 = c8938l.f31181a;
                        abstractC8936k3.getClass();
                        abstractC8936k3.mo11959s(i10, Double.doubleToRawLongBits(dDoubleValue));
                    }
                    break;
                case 52:
                    if (m11793r(i10, length, t9)) {
                        float fFloatValue = ((Float) C8945o0.f31198c.m12033h(iM11774N & 1048575, t9)).floatValue();
                        AbstractC8936k abstractC8936k4 = c8938l.f31181a;
                        abstractC8936k4.getClass();
                        abstractC8936k4.mo11957q(i10, Float.floatToRawIntBits(fFloatValue));
                    }
                    break;
                case 53:
                    if (m11793r(i10, length, t9)) {
                        c8938l.f31181a.mo11949F(i10, m11758B(iM11774N & 1048575, t9));
                    }
                    break;
                case 54:
                    if (m11793r(i10, length, t9)) {
                        c8938l.f31181a.mo11949F(i10, m11758B(iM11774N & 1048575, t9));
                    }
                    break;
                case 55:
                    if (m11793r(i10, length, t9)) {
                        c8938l.f31181a.mo11961u(i10, m11757A(iM11774N & 1048575, t9));
                    }
                    break;
                case 56:
                    if (m11793r(i10, length, t9)) {
                        c8938l.f31181a.mo11959s(i10, m11758B(iM11774N & 1048575, t9));
                    }
                    break;
                case 57:
                    if (m11793r(i10, length, t9)) {
                        c8938l.f31181a.mo11957q(i10, m11757A(iM11774N & 1048575, t9));
                    }
                    break;
                case 58:
                    if (m11793r(i10, length, t9)) {
                        c8938l.f31181a.mo11953m(i10, ((Boolean) C8945o0.f31198c.m12033h(iM11774N & 1048575, t9)).booleanValue());
                    }
                    break;
                case 59:
                    if (m11793r(i10, length, t9)) {
                        m11761Q(i10, C8945o0.f31198c.m12033h(iM11774N & 1048575, t9), interfaceC8953s0);
                    }
                    break;
                case 60:
                    if (m11793r(i10, length, t9)) {
                        c8938l.f31181a.mo11963w(i10, (InterfaceC8907Q) C8945o0.f31198c.m12033h(iM11774N & 1048575, t9), m11790n(length));
                    }
                    break;
                case 61:
                    if (m11793r(i10, length, t9)) {
                        c8938l.m11976a(i10, (AbstractC8930h) C8945o0.f31198c.m12033h(iM11774N & 1048575, t9));
                    }
                    break;
                case 62:
                    if (m11793r(i10, length, t9)) {
                        c8938l.f31181a.mo11947D(i10, m11757A(iM11774N & 1048575, t9));
                    }
                    break;
                case 63:
                    if (m11793r(i10, length, t9)) {
                        c8938l.f31181a.mo11961u(i10, m11757A(iM11774N & 1048575, t9));
                    }
                    break;
                case 64:
                    if (m11793r(i10, length, t9)) {
                        c8938l.f31181a.mo11957q(i10, m11757A(iM11774N & 1048575, t9));
                    }
                    break;
                case 65:
                    if (m11793r(i10, length, t9)) {
                        c8938l.f31181a.mo11959s(i10, m11758B(iM11774N & 1048575, t9));
                    }
                    break;
                case 66:
                    if (m11793r(i10, length, t9)) {
                        int iM11757A = m11757A(iM11774N & 1048575, t9);
                        c8938l.f31181a.mo11947D(i10, (iM11757A >> 31) ^ (iM11757A << 1));
                    }
                    break;
                case 67:
                    if (m11793r(i10, length, t9)) {
                        long jM11758B = m11758B(iM11774N & 1048575, t9);
                        c8938l.f31181a.mo11949F(i10, (jM11758B << 1) ^ (jM11758B >> 63));
                    }
                    break;
                case 68:
                    if (m11793r(i10, length, t9)) {
                        c8938l.m11977b(i10, C8945o0.f31198c.m12033h(iM11774N & 1048575, t9), m11790n(length));
                    }
                    break;
            }
        }
        if (entry == null) {
            return;
        }
        abstractC8946p.mo12047j(entry);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003d  */
    @Override // androidx.datastore.preferences.protobuf.InterfaceC8927f0
    /* JADX INFO: renamed from: i */
    public final boolean mo11785i(AbstractC8957w abstractC8957w, AbstractC8957w abstractC8957w2) {
        int[] iArr = this.f31080a;
        int length = iArr.length;
        int i10 = 0;
        while (true) {
            boolean zM11830l = true;
            if (i10 < length) {
                int iM11774N = m11774N(i10);
                long j10 = iM11774N & 1048575;
                switch (m11760M(iM11774N)) {
                    case 0:
                        if (!m11786j(abstractC8957w, abstractC8957w2, i10)) {
                            zM11830l = false;
                        } else {
                            C8945o0.e eVar = C8945o0.f31198c;
                            if (Double.doubleToLongBits(eVar.mo12021d(j10, abstractC8957w)) != Double.doubleToLongBits(eVar.mo12021d(j10, abstractC8957w2))) {
                                zM11830l = false;
                            }
                        }
                        break;
                    case 1:
                        if (!m11786j(abstractC8957w, abstractC8957w2, i10)) {
                            zM11830l = false;
                        } else {
                            C8945o0.e eVar2 = C8945o0.f31198c;
                            if (Float.floatToIntBits(eVar2.mo12022e(j10, abstractC8957w)) != Float.floatToIntBits(eVar2.mo12022e(j10, abstractC8957w2))) {
                                zM11830l = false;
                            }
                        }
                        break;
                    case 2:
                        if (!m11786j(abstractC8957w, abstractC8957w2, i10)) {
                            zM11830l = false;
                        } else {
                            C8945o0.e eVar3 = C8945o0.f31198c;
                            if (eVar3.m12032g(j10, abstractC8957w) != eVar3.m12032g(j10, abstractC8957w2)) {
                                zM11830l = false;
                            }
                        }
                        break;
                    case 3:
                        if (!m11786j(abstractC8957w, abstractC8957w2, i10)) {
                            zM11830l = false;
                        } else {
                            C8945o0.e eVar4 = C8945o0.f31198c;
                            if (eVar4.m12032g(j10, abstractC8957w) != eVar4.m12032g(j10, abstractC8957w2)) {
                                zM11830l = false;
                            }
                        }
                        break;
                    case 4:
                        if (!m11786j(abstractC8957w, abstractC8957w2, i10)) {
                            zM11830l = false;
                        } else {
                            C8945o0.e eVar5 = C8945o0.f31198c;
                            if (eVar5.m12031f(j10, abstractC8957w) != eVar5.m12031f(j10, abstractC8957w2)) {
                                zM11830l = false;
                            }
                        }
                        break;
                    case 5:
                        if (!m11786j(abstractC8957w, abstractC8957w2, i10)) {
                            zM11830l = false;
                        } else {
                            C8945o0.e eVar6 = C8945o0.f31198c;
                            if (eVar6.m12032g(j10, abstractC8957w) != eVar6.m12032g(j10, abstractC8957w2)) {
                                zM11830l = false;
                            }
                        }
                        break;
                    case 6:
                        if (!m11786j(abstractC8957w, abstractC8957w2, i10)) {
                            zM11830l = false;
                        } else {
                            C8945o0.e eVar7 = C8945o0.f31198c;
                            if (eVar7.m12031f(j10, abstractC8957w) != eVar7.m12031f(j10, abstractC8957w2)) {
                                zM11830l = false;
                            }
                        }
                        break;
                    case 7:
                        if (!m11786j(abstractC8957w, abstractC8957w2, i10)) {
                            zM11830l = false;
                        } else {
                            C8945o0.e eVar8 = C8945o0.f31198c;
                            if (eVar8.mo12020c(j10, abstractC8957w) != eVar8.mo12020c(j10, abstractC8957w2)) {
                                zM11830l = false;
                            }
                        }
                        break;
                    case 8:
                        if (!m11786j(abstractC8957w, abstractC8957w2, i10)) {
                            zM11830l = false;
                        } else {
                            C8945o0.e eVar9 = C8945o0.f31198c;
                            if (!C8929g0.m11830l(eVar9.m12033h(j10, abstractC8957w), eVar9.m12033h(j10, abstractC8957w2))) {
                                zM11830l = false;
                            }
                        }
                        break;
                    case 9:
                        if (!m11786j(abstractC8957w, abstractC8957w2, i10)) {
                            zM11830l = false;
                        } else {
                            C8945o0.e eVar10 = C8945o0.f31198c;
                            if (!C8929g0.m11830l(eVar10.m12033h(j10, abstractC8957w), eVar10.m12033h(j10, abstractC8957w2))) {
                                zM11830l = false;
                            }
                        }
                        break;
                    case 10:
                        if (!m11786j(abstractC8957w, abstractC8957w2, i10)) {
                            zM11830l = false;
                        } else {
                            C8945o0.e eVar11 = C8945o0.f31198c;
                            if (!C8929g0.m11830l(eVar11.m12033h(j10, abstractC8957w), eVar11.m12033h(j10, abstractC8957w2))) {
                                zM11830l = false;
                            }
                        }
                        break;
                    case 11:
                        if (!m11786j(abstractC8957w, abstractC8957w2, i10)) {
                            zM11830l = false;
                        } else {
                            C8945o0.e eVar12 = C8945o0.f31198c;
                            if (eVar12.m12031f(j10, abstractC8957w) != eVar12.m12031f(j10, abstractC8957w2)) {
                                zM11830l = false;
                            }
                        }
                        break;
                    case 12:
                        if (!m11786j(abstractC8957w, abstractC8957w2, i10)) {
                            zM11830l = false;
                        } else {
                            C8945o0.e eVar13 = C8945o0.f31198c;
                            if (eVar13.m12031f(j10, abstractC8957w) != eVar13.m12031f(j10, abstractC8957w2)) {
                                zM11830l = false;
                            }
                        }
                        break;
                    case 13:
                        if (!m11786j(abstractC8957w, abstractC8957w2, i10)) {
                            zM11830l = false;
                        } else {
                            C8945o0.e eVar14 = C8945o0.f31198c;
                            if (eVar14.m12031f(j10, abstractC8957w) != eVar14.m12031f(j10, abstractC8957w2)) {
                                zM11830l = false;
                            }
                        }
                        break;
                    case 14:
                        if (!m11786j(abstractC8957w, abstractC8957w2, i10)) {
                            zM11830l = false;
                        } else {
                            C8945o0.e eVar15 = C8945o0.f31198c;
                            if (eVar15.m12032g(j10, abstractC8957w) != eVar15.m12032g(j10, abstractC8957w2)) {
                                zM11830l = false;
                            }
                        }
                        break;
                    case 15:
                        if (!m11786j(abstractC8957w, abstractC8957w2, i10)) {
                            zM11830l = false;
                        } else {
                            C8945o0.e eVar16 = C8945o0.f31198c;
                            if (eVar16.m12031f(j10, abstractC8957w) != eVar16.m12031f(j10, abstractC8957w2)) {
                                zM11830l = false;
                            }
                        }
                        break;
                    case 16:
                        if (!m11786j(abstractC8957w, abstractC8957w2, i10)) {
                            zM11830l = false;
                        } else {
                            C8945o0.e eVar17 = C8945o0.f31198c;
                            if (eVar17.m12032g(j10, abstractC8957w) != eVar17.m12032g(j10, abstractC8957w2)) {
                                zM11830l = false;
                            }
                        }
                        break;
                    case 17:
                        if (!m11786j(abstractC8957w, abstractC8957w2, i10)) {
                            zM11830l = false;
                        } else {
                            C8945o0.e eVar18 = C8945o0.f31198c;
                            if (!C8929g0.m11830l(eVar18.m12033h(j10, abstractC8957w), eVar18.m12033h(j10, abstractC8957w2))) {
                                zM11830l = false;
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
                        C8945o0.e eVar19 = C8945o0.f31198c;
                        zM11830l = C8929g0.m11830l(eVar19.m12033h(j10, abstractC8957w), eVar19.m12033h(j10, abstractC8957w2));
                        break;
                    case 50:
                        C8945o0.e eVar20 = C8945o0.f31198c;
                        zM11830l = C8929g0.m11830l(eVar20.m12033h(j10, abstractC8957w), eVar20.m12033h(j10, abstractC8957w2));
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
                        C8945o0.e eVar21 = C8945o0.f31198c;
                        if (eVar21.m12031f(j11, abstractC8957w) != eVar21.m12031f(j11, abstractC8957w2) || !C8929g0.m11830l(eVar21.m12033h(j10, abstractC8957w), eVar21.m12033h(j10, abstractC8957w2))) {
                            zM11830l = false;
                        }
                        break;
                }
                if (zM11830l) {
                    i10 += 3;
                }
            } else {
                AbstractC8939l0<?, ?> abstractC8939l0 = this.f31092m;
                if (abstractC8939l0.mo11985g(abstractC8957w).equals(abstractC8939l0.mo11985g(abstractC8957w2))) {
                    if (!this.f31085f) {
                        return true;
                    }
                    AbstractC8946p<?> abstractC8946p = this.f31093n;
                    return abstractC8946p.mo12040c(abstractC8957w).equals(abstractC8946p.mo12040c(abstractC8957w2));
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m11786j(AbstractC8957w abstractC8957w, AbstractC8957w abstractC8957w2, int i10) {
        return m11791o(i10, abstractC8957w) == m11791o(i10, abstractC8957w2);
    }

    /* JADX INFO: renamed from: k */
    public final <UT, UB> UB m11787k(Object obj, int i10, UB ub2, AbstractC8939l0<UT, UB> abstractC8939l0, Object obj2) {
        C8959y.b bVarM11788l;
        int i11 = this.f31080a[i10];
        Object objM12033h = C8945o0.f31198c.m12033h(m11774N(i10) & 1048575, obj);
        if (objM12033h == null || (bVarM11788l = m11788l(i10)) == null) {
            return ub2;
        }
        InterfaceC8902L interfaceC8902L = this.f31094o;
        C8901K c8901kMo11743c = interfaceC8902L.mo11743c(objM12033h);
        C8900J.a<?, ?> aVarMo11742b = interfaceC8902L.mo11742b(m11789m(i10));
        Iterator it = c8901kMo11743c.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            ((Integer) entry.getValue()).getClass();
            if (!bVarM11788l.m12084a()) {
                if (ub2 == null) {
                    ub2 = (UB) abstractC8939l0.mo11984f(obj2);
                }
                int iM11736a = C8900J.m11736a(aVarMo11742b, entry.getKey(), entry.getValue());
                byte[] bArr = new byte[iM11736a];
                Logger logger = AbstractC8936k.f31171b;
                AbstractC8936k.b bVar = new AbstractC8936k.b(bArr, iM11736a);
                try {
                    C8900J.m11737b(bVar, aVarMo11742b, entry.getKey(), entry.getValue());
                    if (bVar.f31178e - bVar.f31179f != 0) {
                        throw new IllegalStateException("Did not write as much data as expected.");
                    }
                    abstractC8939l0.mo11982d(ub2, i11, new AbstractC8930h.f(bArr));
                    it.remove();
                } catch (IOException e10) {
                    throw new RuntimeException(e10);
                }
            }
        }
        return ub2;
    }

    /* JADX INFO: renamed from: l */
    public final C8959y.b m11788l(int i10) {
        return (C8959y.b) this.f31081b[C2462J.m3877b(i10, 3, 2, 1)];
    }

    /* JADX INFO: renamed from: m */
    public final Object m11789m(int i10) {
        return this.f31081b[(i10 / 3) * 2];
    }

    /* JADX INFO: renamed from: n */
    public final InterfaceC8927f0 m11790n(int i10) {
        int i11 = (i10 / 3) * 2;
        Object[] objArr = this.f31081b;
        InterfaceC8927f0 interfaceC8927f0 = (InterfaceC8927f0) objArr[i11];
        if (interfaceC8927f0 != null) {
            return interfaceC8927f0;
        }
        InterfaceC8927f0<T> interfaceC8927f0M11808a = C8921c0.f31102c.m11808a((Class) objArr[i11 + 1]);
        objArr[i11] = interfaceC8927f0M11808a;
        return interfaceC8927f0M11808a;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m11791o(int i10, Object obj) {
        int i11 = this.f31080a[i10 + 2];
        long j10 = i11 & 1048575;
        if (j10 == 1048575) {
            int iM11774N = m11774N(i10);
            long j11 = iM11774N & 1048575;
            switch (m11760M(iM11774N)) {
                case 0:
                    if (Double.doubleToRawLongBits(C8945o0.f31198c.mo12021d(j11, obj)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(C8945o0.f31198c.mo12022e(j11, obj)) == 0) {
                        return false;
                    }
                    break;
                case 2:
                    if (C8945o0.f31198c.m12032g(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (C8945o0.f31198c.m12032g(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (C8945o0.f31198c.m12031f(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (C8945o0.f31198c.m12032g(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 6:
                    if (C8945o0.f31198c.m12031f(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 7:
                    return C8945o0.f31198c.mo12020c(j11, obj);
                case 8:
                    Object objM12033h = C8945o0.f31198c.m12033h(j11, obj);
                    if (objM12033h instanceof String) {
                        return !((String) objM12033h).isEmpty();
                    }
                    if (objM12033h instanceof AbstractC8930h) {
                        return !AbstractC8930h.f31122b.equals(objM12033h);
                    }
                    throw new IllegalArgumentException();
                case 9:
                    if (C8945o0.f31198c.m12033h(j11, obj) == null) {
                        return false;
                    }
                    break;
                case 10:
                    return !AbstractC8930h.f31122b.equals(C8945o0.f31198c.m12033h(j11, obj));
                case 11:
                    if (C8945o0.f31198c.m12031f(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (C8945o0.f31198c.m12031f(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (C8945o0.f31198c.m12031f(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (C8945o0.f31198c.m12032g(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (C8945o0.f31198c.m12031f(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (C8945o0.f31198c.m12032g(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (C8945o0.f31198c.m12033h(j11, obj) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i11 >>> 20)) & C8945o0.f31198c.m12031f(j10, obj)) == 0) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m11792p(T t9, int i10, int i11, int i12, int i13) {
        if (i11 == 1048575) {
            return m11791o(i10, t9);
        }
        return (i12 & i13) != 0;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m11793r(int i10, int i11, Object obj) {
        return C8945o0.f31198c.m12031f((long) (this.f31080a[i11 + 2] & 1048575), obj) == i10;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 21761. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: s */
    public final void m11794s(androidx.datastore.preferences.protobuf.AbstractC8939l0 r19, androidx.datastore.preferences.protobuf.AbstractC8946p r20, java.lang.Object r21, androidx.datastore.preferences.protobuf.C8934j r22, androidx.datastore.preferences.protobuf.C8944o r23) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 2176
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.C8910U.m11794s(androidx.datastore.preferences.protobuf.l0, androidx.datastore.preferences.protobuf.p, java.lang.Object, androidx.datastore.preferences.protobuf.j, androidx.datastore.preferences.protobuf.o):void");
    }

    /* JADX INFO: renamed from: t */
    public final void m11795t(Object obj, int i10, Object obj2, C8944o c8944o, C8934j c8934j) throws IOException {
        long jM11774N = m11774N(i10) & 1048575;
        Object objM12033h = C8945o0.f31198c.m12033h(jM11774N, obj);
        InterfaceC8902L interfaceC8902L = this.f31094o;
        if (objM12033h == null) {
            objM12033h = interfaceC8902L.mo11748h();
            C8945o0.m12018o(jM11774N, obj, objM12033h);
        } else if (interfaceC8902L.mo11747g(objM12033h)) {
            C8901K c8901kMo11748h = interfaceC8902L.mo11748h();
            interfaceC8902L.mo11741a(c8901kMo11748h, objM12033h);
            C8945o0.m12018o(jM11774N, obj, c8901kMo11748h);
            objM12033h = c8901kMo11748h;
        }
        C8901K c8901kMo11743c = interfaceC8902L.mo11743c(objM12033h);
        C8900J.a<?, ?> aVarMo11742b = interfaceC8902L.mo11742b(obj2);
        c8934j.m11933w(2);
        AbstractC8932i abstractC8932i = c8934j.f31166a;
        int iMo11860e = abstractC8932i.mo11860e(abstractC8932i.mo11877v());
        aVarMo11742b.getClass();
        Object objM11919i = "";
        C3810g c3810g = aVarMo11742b.f31072c;
        Object objM11919i2 = c3810g;
        while (true) {
            try {
                int iM11911a = c8934j.m11911a();
                if (iM11911a == Integer.MAX_VALUE || abstractC8932i.mo11858c()) {
                    break;
                }
                if (iM11911a == 1) {
                    objM11919i = c8934j.m11919i(aVarMo11742b.f31070a, null, null);
                } else if (iM11911a != 2) {
                    try {
                        if (!c8934j.m11934x()) {
                            throw new C8960z("Unable to parse map entry.");
                        }
                    } catch (C8960z.a unused) {
                        if (!c8934j.m11934x()) {
                            throw new C8960z("Unable to parse map entry.");
                        }
                    }
                } else {
                    objM11919i2 = c8934j.m11919i(aVarMo11742b.f31071b, c3810g.getClass(), c8944o);
                }
            } catch (Throwable th2) {
                abstractC8932i.mo11859d(iMo11860e);
                throw th2;
            }
        }
        c8901kMo11743c.put(objM11919i, objM11919i2);
        abstractC8932i.mo11859d(iMo11860e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: u */
    public final void m11796u(Object obj, int i10, Object obj2) {
        if (m11791o(i10, obj2)) {
            long jM11774N = m11774N(i10) & 1048575;
            Unsafe unsafe = f31079q;
            Object object = unsafe.getObject(obj2, jM11774N);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f31080a[i10] + " is present but null: " + obj2);
            }
            InterfaceC8927f0 interfaceC8927f0M11790n = m11790n(i10);
            if (!m11791o(i10, obj)) {
                if (m11762q(object)) {
                    Object objMo11780d = interfaceC8927f0M11790n.mo11780d();
                    interfaceC8927f0M11790n.mo11777a(objMo11780d, object);
                    unsafe.putObject(obj, jM11774N, objMo11780d);
                } else {
                    unsafe.putObject(obj, jM11774N, object);
                }
                m11770I(i10, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jM11774N);
            if (!m11762q(object2)) {
                Object objMo11780d2 = interfaceC8927f0M11790n.mo11780d();
                interfaceC8927f0M11790n.mo11777a(objMo11780d2, object2);
                unsafe.putObject(obj, jM11774N, objMo11780d2);
                object2 = objMo11780d2;
            }
            interfaceC8927f0M11790n.mo11777a(object2, object);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: v */
    public final void m11797v(Object obj, int i10, Object obj2) {
        int[] iArr = this.f31080a;
        int i11 = iArr[i10];
        if (m11793r(i11, i10, obj2)) {
            long jM11774N = m11774N(i10) & 1048575;
            Unsafe unsafe = f31079q;
            Object object = unsafe.getObject(obj2, jM11774N);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i10] + " is present but null: " + obj2);
            }
            InterfaceC8927f0 interfaceC8927f0M11790n = m11790n(i10);
            if (!m11793r(i11, i10, obj)) {
                if (m11762q(object)) {
                    Object objMo11780d = interfaceC8927f0M11790n.mo11780d();
                    interfaceC8927f0M11790n.mo11777a(objMo11780d, object);
                    unsafe.putObject(obj, jM11774N, objMo11780d);
                } else {
                    unsafe.putObject(obj, jM11774N, object);
                }
                m11771J(i11, i10, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jM11774N);
            if (!m11762q(object2)) {
                Object objMo11780d2 = interfaceC8927f0M11790n.mo11780d();
                interfaceC8927f0M11790n.mo11777a(objMo11780d2, object2);
                unsafe.putObject(obj, jM11774N, objMo11780d2);
                object2 = objMo11780d2;
            }
            interfaceC8927f0M11790n.mo11777a(object2, object);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: w */
    public final Object m11798w(int i10, Object obj) {
        InterfaceC8927f0 interfaceC8927f0M11790n = m11790n(i10);
        long jM11774N = m11774N(i10) & 1048575;
        if (!m11791o(i10, obj)) {
            return interfaceC8927f0M11790n.mo11780d();
        }
        Object object = f31079q.getObject(obj, jM11774N);
        if (m11762q(object)) {
            return object;
        }
        Object objMo11780d = interfaceC8927f0M11790n.mo11780d();
        if (object != null) {
            interfaceC8927f0M11790n.mo11777a(objMo11780d, object);
        }
        return objMo11780d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: x */
    public final Object m11799x(int i10, int i11, Object obj) {
        InterfaceC8927f0 interfaceC8927f0M11790n = m11790n(i11);
        if (!m11793r(i10, i11, obj)) {
            return interfaceC8927f0M11790n.mo11780d();
        }
        Object object = f31079q.getObject(obj, m11774N(i11) & 1048575);
        if (m11762q(object)) {
            return object;
        }
        Object objMo11780d = interfaceC8927f0M11790n.mo11780d();
        if (object != null) {
            interfaceC8927f0M11790n.mo11777a(objMo11780d, object);
        }
        return objMo11780d;
    }
}
