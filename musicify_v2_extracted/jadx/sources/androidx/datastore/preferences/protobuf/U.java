package androidx.datastore.preferences.protobuf;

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
import java.util.Objects;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class U<T> implements f0<T> {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int[] f30624p = new int[0];

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Unsafe f30625q = o0.i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f30626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f30627b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f30628c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f30629d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AbstractC2849w f30630e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f30631f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f30632g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f30633h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f30634i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f30635j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final W f30636k;
    public final E l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final l0<?, ?> f30637m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final AbstractC2843p<?> f30638n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final L f30639o;

    public U(int[] iArr, Object[] objArr, int i10, int i11, AbstractC2849w abstractC2849w, int[] iArr2, int i12, int i13, W w, E e10, l0 l0Var, AbstractC2843p abstractC2843p, L l) {
        this.f30626a = iArr;
        this.f30627b = objArr;
        this.f30628c = i10;
        this.f30629d = i11;
        this.f30632g = Objects.nonNull(abstractC2849w);
        this.f30631f = abstractC2843p != null && abstractC2843p.e(abstractC2849w);
        this.f30633h = iArr2;
        this.f30634i = i12;
        this.f30635j = i13;
        this.f30636k = w;
        this.l = e10;
        this.f30637m = l0Var;
        this.f30638n = abstractC2843p;
        this.f30630e = abstractC2849w;
        this.f30639o = l;
    }

    public static int A(long j10, Object obj) {
        return ((Integer) o0.f30742c.h(j10, obj)).intValue();
    }

    public static long B(long j10, Object obj) {
        return ((Long) o0.f30742c.h(j10, obj)).longValue();
    }

    public static Field H(Class<?> cls, String str) {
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

    public static int M(int i10) {
        return (i10 & 267386880) >>> 20;
    }

    public static void Q(int i10, Object obj, s0 s0Var) throws IOException {
        if (obj instanceof String) {
            ((C2839l) s0Var).f30725a.A(i10, (String) obj);
        } else {
            ((C2839l) s0Var).a(i10, (AbstractC2835h) obj);
        }
    }

    public static boolean q(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC2849w) {
            return ((AbstractC2849w) obj).j();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:166:0x0359  */
    /* JADX WARN: Code duplicated, block: B:182:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:185:0x03b2  */
    public static <T> U<T> y(e0 e0Var, W w, E e10, l0<?, ?> l0Var, AbstractC2843p<?> abstractC2843p, L l) {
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
        Field fieldH;
        char cCharAt9;
        int i32;
        int i33;
        Field fieldH2;
        Field fieldH3;
        int i34;
        char cCharAt10;
        int i35;
        int i36;
        char cCharAt11;
        int i37;
        char cCharAt12;
        int i38;
        char cCharAt13;
        String str = e0Var.f30658b;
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
            iArr = f30624p;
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
        Unsafe unsafe = f30625q;
        Class<?> cls = e0Var.f30657a.getClass();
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
            Object[] objArr2 = e0Var.f30659c;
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
                } else if (i90 == 12 && (e0Var.c().equals(b0.PROTO2) || (iCharAt11 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0)) {
                    objArr[J3.J.b(i73, 3, 2, 1)] = objArr2[i15];
                    i15++;
                }
                int i92 = i89 * 2;
                Object obj = objArr2[i92];
                if (obj instanceof Field) {
                    fieldH2 = (Field) obj;
                } else {
                    fieldH2 = H(cls, (String) obj);
                    objArr2[i92] = fieldH2;
                }
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldH2);
                int i93 = i92 + 1;
                Object obj2 = objArr2[i93];
                if (obj2 instanceof Field) {
                    fieldH3 = (Field) obj2;
                } else {
                    fieldH3 = H(cls, (String) obj2);
                    objArr2[i93] = fieldH3;
                }
                i27 = i70;
                i31 = iObjectFieldOffset3;
                i29 = i91;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldH3);
                i30 = 0;
            } else {
                iArr3 = iArr3;
                int i94 = i15 + 1;
                Field fieldH4 = H(cls, (String) objArr2[i15]);
                if (i83 == 9 || i83 == 17) {
                    i27 = i70;
                    objArr[J3.J.b(i73, 3, 2, 1)] = fieldH4.getType();
                } else {
                    if (i83 == 27 || i83 == 49) {
                        i27 = i70;
                        i32 = i15 + 2;
                        objArr[J3.J.b(i73, 3, 2, 1)] = objArr2[i94];
                    } else if (i83 == 12 || i83 == 30 || i83 == 44) {
                        i27 = i70;
                        if (e0Var.c() == b0.PROTO2 || (iCharAt11 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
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
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldH4);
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
                                fieldH = (Field) obj3;
                            } else {
                                fieldH = H(cls, (String) obj3);
                                objArr2[i101] = fieldH;
                            }
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldH);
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
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldH4);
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
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldH4);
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
        e0Var.c();
        return new U<>(iArr3, objArr, i11, i14, e0Var.f30657a, iArr, i16, i70, w, e10, l0Var, abstractC2843p, l);
    }

    public static long z(int i10) {
        return i10 & 1048575;
    }

    public final int C(int i10) {
        if (i10 >= this.f30628c && i10 <= this.f30629d) {
            int[] iArr = this.f30626a;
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
    public final void D(Object obj, long j10, C2837j c2837j, f0 f0Var, C2842o c2842o) throws IOException {
        int iU;
        C2851y.c cVarA = this.l.a(j10, obj);
        int i10 = c2837j.f30711b;
        if ((i10 & 7) != 3) {
            throw C2852z.b();
        }
        do {
            Object objD = f0Var.d();
            c2837j.b(objD, f0Var, c2842o);
            f0Var.b(objD);
            cVarA.add(objD);
            AbstractC2836i abstractC2836i = c2837j.f30710a;
            if (abstractC2836i.c() || c2837j.f30713d != 0) {
                return;
            } else {
                iU = abstractC2836i.u();
            }
        } while (iU == i10);
        c2837j.f30713d = iU;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void E(Object obj, int i10, C2837j c2837j, f0 f0Var, C2842o c2842o) throws IOException {
        int iU;
        C2851y.c cVarA = this.l.a(i10 & 1048575, obj);
        int i11 = c2837j.f30711b;
        if ((i11 & 7) != 2) {
            throw C2852z.b();
        }
        do {
            Object objD = f0Var.d();
            c2837j.c(objD, f0Var, c2842o);
            f0Var.b(objD);
            cVarA.add(objD);
            AbstractC2836i abstractC2836i = c2837j.f30710a;
            if (abstractC2836i.c() || c2837j.f30713d != 0) {
                return;
            } else {
                iU = abstractC2836i.u();
            }
        } while (iU == i11);
        c2837j.f30713d = iU;
    }

    public final void F(int i10, C2837j c2837j, Object obj) throws IOException {
        if ((536870912 & i10) != 0) {
            c2837j.w(2);
            o0.o(i10 & 1048575, obj, c2837j.f30710a.t());
        } else if (!this.f30632g) {
            o0.o(i10 & 1048575, obj, c2837j.e());
        } else {
            c2837j.w(2);
            o0.o(i10 & 1048575, obj, c2837j.f30710a.s());
        }
    }

    public final void G(int i10, C2837j c2837j, Object obj) throws IOException {
        boolean z10 = (536870912 & i10) != 0;
        E e10 = this.l;
        if (z10) {
            c2837j.s(e10.a(i10 & 1048575, obj), true);
        } else {
            c2837j.s(e10.a(i10 & 1048575, obj), false);
        }
    }

    public final void I(int i10, Object obj) {
        int i11 = this.f30626a[i10 + 2];
        long j10 = 1048575 & i11;
        if (j10 == 1048575) {
            return;
        }
        o0.m((1 << (i11 >>> 20)) | o0.f30742c.f(j10, obj), j10, obj);
    }

    public final void J(int i10, int i11, Object obj) {
        o0.m(i10, this.f30626a[i11 + 2] & 1048575, obj);
    }

    public final void K(Object obj, int i10, Q q2) {
        f30625q.putObject(obj, N(i10) & 1048575, q2);
        I(i10, obj);
    }

    public final void L(Object obj, int i10, int i11, Q q2) {
        f30625q.putObject(obj, N(i11) & 1048575, q2);
        J(i10, i11, obj);
    }

    public final int N(int i10) {
        return this.f30626a[i10 + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void O(T t9, s0 s0Var) throws IOException {
        Map.Entry entry;
        char c10;
        int i10;
        boolean z10;
        U<T> u9 = this;
        boolean z11 = u9.f30631f;
        AbstractC2843p<?> abstractC2843p = u9.f30638n;
        if (z11) {
            C2845s<T> c2845sC = abstractC2843p.c(t9);
            if (c2845sC.f30753a.isEmpty()) {
                entry = null;
            } else {
                entry = (Map.Entry) c2845sC.g().next();
            }
        } else {
            entry = null;
        }
        int[] iArr = u9.f30626a;
        int length = iArr.length;
        Unsafe unsafe = f30625q;
        int i11 = 1048575;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13 += 3) {
            int iN = u9.N(i13);
            int i14 = iArr[i13];
            int iM = M(iN);
            if (iM <= 17) {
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
                abstractC2843p.a(entry);
                if (i14 >= 0) {
                    abstractC2843p.j(entry);
                    throw null;
                }
            }
            long j10 = iN & 1048575;
            switch (iM) {
                case 0:
                    if (u9.p(t9, i13, i11, i12, i10)) {
                        double d10 = o0.f30742c.d(j10, t9);
                        AbstractC2838k abstractC2838k = ((C2839l) s0Var).f30725a;
                        abstractC2838k.getClass();
                        abstractC2838k.s(i14, Double.doubleToRawLongBits(d10));
                    }
                    break;
                case 1:
                    if (u9.p(t9, i13, i11, i12, i10)) {
                        float fE = o0.f30742c.e(j10, t9);
                        AbstractC2838k abstractC2838k2 = ((C2839l) s0Var).f30725a;
                        abstractC2838k2.getClass();
                        abstractC2838k2.q(i14, Float.floatToRawIntBits(fE));
                    }
                    u9 = this;
                    break;
                case 2:
                    if (u9.p(t9, i13, i11, i12, i10)) {
                        ((C2839l) s0Var).f30725a.F(i14, unsafe.getLong(t9, j10));
                    }
                    u9 = this;
                    break;
                case 3:
                    if (u9.p(t9, i13, i11, i12, i10)) {
                        ((C2839l) s0Var).f30725a.F(i14, unsafe.getLong(t9, j10));
                    }
                    u9 = this;
                    break;
                case 4:
                    if (u9.p(t9, i13, i11, i12, i10)) {
                        ((C2839l) s0Var).f30725a.u(i14, unsafe.getInt(t9, j10));
                    }
                    u9 = this;
                    break;
                case 5:
                    if (u9.p(t9, i13, i11, i12, i10)) {
                        ((C2839l) s0Var).f30725a.s(i14, unsafe.getLong(t9, j10));
                    }
                    u9 = this;
                    break;
                case 6:
                    if (u9.p(t9, i13, i11, i12, i10)) {
                        ((C2839l) s0Var).f30725a.q(i14, unsafe.getInt(t9, j10));
                    }
                    u9 = this;
                    break;
                case 7:
                    if (u9.p(t9, i13, i11, i12, i10)) {
                        ((C2839l) s0Var).f30725a.m(i14, o0.f30742c.c(j10, t9));
                    }
                    u9 = this;
                    break;
                case 8:
                    if (u9.p(t9, i13, i11, i12, i10)) {
                        Q(i14, unsafe.getObject(t9, j10), s0Var);
                    }
                    u9 = this;
                    break;
                case 9:
                    if (u9.p(t9, i13, i11, i12, i10)) {
                        ((C2839l) s0Var).f30725a.w(i14, (Q) unsafe.getObject(t9, j10), u9.n(i13));
                    }
                    break;
                case 10:
                    if (u9.p(t9, i13, i11, i12, i10)) {
                        ((C2839l) s0Var).a(i14, (AbstractC2835h) unsafe.getObject(t9, j10));
                    }
                    u9 = this;
                    break;
                case 11:
                    if (u9.p(t9, i13, i11, i12, i10)) {
                        ((C2839l) s0Var).f30725a.D(i14, unsafe.getInt(t9, j10));
                    }
                    u9 = this;
                    break;
                case 12:
                    if (u9.p(t9, i13, i11, i12, i10)) {
                        ((C2839l) s0Var).f30725a.u(i14, unsafe.getInt(t9, j10));
                    }
                    u9 = this;
                    break;
                case 13:
                    if (u9.p(t9, i13, i11, i12, i10)) {
                        ((C2839l) s0Var).f30725a.q(i14, unsafe.getInt(t9, j10));
                    }
                    u9 = this;
                    break;
                case 14:
                    if (u9.p(t9, i13, i11, i12, i10)) {
                        ((C2839l) s0Var).f30725a.s(i14, unsafe.getLong(t9, j10));
                    }
                    u9 = this;
                    break;
                case 15:
                    if (u9.p(t9, i13, i11, i12, i10)) {
                        int i17 = unsafe.getInt(t9, j10);
                        ((C2839l) s0Var).f30725a.D(i14, (i17 >> 31) ^ (i17 << 1));
                    }
                    u9 = this;
                    break;
                case 16:
                    if (u9.p(t9, i13, i11, i12, i10)) {
                        long j11 = unsafe.getLong(t9, j10);
                        ((C2839l) s0Var).f30725a.F(i14, (j11 << 1) ^ (j11 >> 63));
                    }
                    u9 = this;
                    break;
                case 17:
                    if (u9.p(t9, i13, i11, i12, i10)) {
                        ((C2839l) s0Var).b(i14, unsafe.getObject(t9, j10), u9.n(i13));
                    }
                    break;
                case 18:
                    z10 = false;
                    g0.p(iArr[i13], (List) unsafe.getObject(t9, j10), s0Var, false);
                    break;
                case 19:
                    z10 = false;
                    g0.t(iArr[i13], (List) unsafe.getObject(t9, j10), s0Var, false);
                    break;
                case 20:
                    z10 = false;
                    g0.w(iArr[i13], (List) unsafe.getObject(t9, j10), s0Var, false);
                    break;
                case 21:
                    z10 = false;
                    g0.E(iArr[i13], (List) unsafe.getObject(t9, j10), s0Var, false);
                    break;
                case 22:
                    z10 = false;
                    g0.v(iArr[i13], (List) unsafe.getObject(t9, j10), s0Var, false);
                    break;
                case 23:
                    z10 = false;
                    g0.s(iArr[i13], (List) unsafe.getObject(t9, j10), s0Var, false);
                    break;
                case 24:
                    z10 = false;
                    g0.r(iArr[i13], (List) unsafe.getObject(t9, j10), s0Var, false);
                    break;
                case 25:
                    z10 = false;
                    g0.n(iArr[i13], (List) unsafe.getObject(t9, j10), s0Var, false);
                    break;
                case 26:
                    g0.C(iArr[i13], (List) unsafe.getObject(t9, j10), s0Var);
                    break;
                case 27:
                    g0.x(iArr[i13], (List) unsafe.getObject(t9, j10), s0Var, u9.n(i13));
                    break;
                case 28:
                    g0.o(iArr[i13], (List) unsafe.getObject(t9, j10), s0Var);
                    break;
                case 29:
                    z10 = false;
                    g0.D(iArr[i13], (List) unsafe.getObject(t9, j10), s0Var, false);
                    break;
                case 30:
                    z10 = false;
                    g0.q(iArr[i13], (List) unsafe.getObject(t9, j10), s0Var, false);
                    break;
                case 31:
                    z10 = false;
                    g0.y(iArr[i13], (List) unsafe.getObject(t9, j10), s0Var, false);
                    break;
                case 32:
                    z10 = false;
                    g0.z(iArr[i13], (List) unsafe.getObject(t9, j10), s0Var, false);
                    break;
                case 33:
                    z10 = false;
                    g0.A(iArr[i13], (List) unsafe.getObject(t9, j10), s0Var, false);
                    break;
                case 34:
                    z10 = false;
                    g0.B(iArr[i13], (List) unsafe.getObject(t9, j10), s0Var, false);
                    break;
                case 35:
                    g0.p(iArr[i13], (List) unsafe.getObject(t9, j10), s0Var, c10);
                    break;
                case 36:
                    g0.t(iArr[i13], (List) unsafe.getObject(t9, j10), s0Var, c10);
                    break;
                case 37:
                    g0.w(iArr[i13], (List) unsafe.getObject(t9, j10), s0Var, c10);
                    break;
                case 38:
                    g0.E(iArr[i13], (List) unsafe.getObject(t9, j10), s0Var, c10);
                    break;
                case 39:
                    g0.v(iArr[i13], (List) unsafe.getObject(t9, j10), s0Var, c10);
                    break;
                case 40:
                    g0.s(iArr[i13], (List) unsafe.getObject(t9, j10), s0Var, c10);
                    break;
                case 41:
                    g0.r(iArr[i13], (List) unsafe.getObject(t9, j10), s0Var, c10);
                    break;
                case 42:
                    g0.n(iArr[i13], (List) unsafe.getObject(t9, j10), s0Var, c10);
                    break;
                case 43:
                    g0.D(iArr[i13], (List) unsafe.getObject(t9, j10), s0Var, c10);
                    break;
                case 44:
                    g0.q(iArr[i13], (List) unsafe.getObject(t9, j10), s0Var, c10);
                    break;
                case 45:
                    g0.y(iArr[i13], (List) unsafe.getObject(t9, j10), s0Var, c10);
                    break;
                case 46:
                    g0.z(iArr[i13], (List) unsafe.getObject(t9, j10), s0Var, c10);
                    break;
                case 47:
                    g0.A(iArr[i13], (List) unsafe.getObject(t9, j10), s0Var, c10);
                    break;
                case 48:
                    g0.B(iArr[i13], (List) unsafe.getObject(t9, j10), s0Var, c10);
                    break;
                case 49:
                    g0.u(iArr[i13], (List) unsafe.getObject(t9, j10), s0Var, u9.n(i13));
                    break;
                case 50:
                    u9.P(s0Var, i14, unsafe.getObject(t9, j10), i13);
                    break;
                case 51:
                    if (u9.r(i14, i13, t9)) {
                        double dDoubleValue = ((Double) o0.f30742c.h(j10, t9)).doubleValue();
                        AbstractC2838k abstractC2838k3 = ((C2839l) s0Var).f30725a;
                        abstractC2838k3.getClass();
                        abstractC2838k3.s(i14, Double.doubleToRawLongBits(dDoubleValue));
                    }
                    break;
                case 52:
                    if (u9.r(i14, i13, t9)) {
                        float fFloatValue = ((Float) o0.f30742c.h(j10, t9)).floatValue();
                        AbstractC2838k abstractC2838k4 = ((C2839l) s0Var).f30725a;
                        abstractC2838k4.getClass();
                        abstractC2838k4.q(i14, Float.floatToRawIntBits(fFloatValue));
                    }
                    break;
                case 53:
                    if (u9.r(i14, i13, t9)) {
                        ((C2839l) s0Var).f30725a.F(i14, B(j10, t9));
                    }
                    break;
                case 54:
                    if (u9.r(i14, i13, t9)) {
                        ((C2839l) s0Var).f30725a.F(i14, B(j10, t9));
                    }
                    break;
                case 55:
                    if (u9.r(i14, i13, t9)) {
                        ((C2839l) s0Var).f30725a.u(i14, A(j10, t9));
                    }
                    break;
                case 56:
                    if (u9.r(i14, i13, t9)) {
                        ((C2839l) s0Var).f30725a.s(i14, B(j10, t9));
                    }
                    break;
                case 57:
                    if (u9.r(i14, i13, t9)) {
                        ((C2839l) s0Var).f30725a.q(i14, A(j10, t9));
                    }
                    break;
                case 58:
                    if (u9.r(i14, i13, t9)) {
                        ((C2839l) s0Var).f30725a.m(i14, ((Boolean) o0.f30742c.h(j10, t9)).booleanValue());
                    }
                    break;
                case 59:
                    if (u9.r(i14, i13, t9)) {
                        Q(i14, unsafe.getObject(t9, j10), s0Var);
                    }
                    break;
                case 60:
                    if (u9.r(i14, i13, t9)) {
                        ((C2839l) s0Var).f30725a.w(i14, (Q) unsafe.getObject(t9, j10), u9.n(i13));
                    }
                    break;
                case 61:
                    if (u9.r(i14, i13, t9)) {
                        ((C2839l) s0Var).a(i14, (AbstractC2835h) unsafe.getObject(t9, j10));
                    }
                    break;
                case 62:
                    if (u9.r(i14, i13, t9)) {
                        ((C2839l) s0Var).f30725a.D(i14, A(j10, t9));
                    }
                    break;
                case 63:
                    if (u9.r(i14, i13, t9)) {
                        ((C2839l) s0Var).f30725a.u(i14, A(j10, t9));
                    }
                    break;
                case 64:
                    if (u9.r(i14, i13, t9)) {
                        ((C2839l) s0Var).f30725a.q(i14, A(j10, t9));
                    }
                    break;
                case 65:
                    if (u9.r(i14, i13, t9)) {
                        ((C2839l) s0Var).f30725a.s(i14, B(j10, t9));
                    }
                    break;
                case 66:
                    if (u9.r(i14, i13, t9)) {
                        int iA = A(j10, t9);
                        ((C2839l) s0Var).f30725a.D(i14, (iA >> 31) ^ (iA << 1));
                    }
                    break;
                case 67:
                    if (u9.r(i14, i13, t9)) {
                        long jB = B(j10, t9);
                        ((C2839l) s0Var).f30725a.F(i14, (jB << c10) ^ (jB >> 63));
                    }
                    break;
                case 68:
                    if (u9.r(i14, i13, t9)) {
                        ((C2839l) s0Var).b(i14, unsafe.getObject(t9, j10), u9.n(i13));
                    }
                    break;
                default:
                    break;
            }
        }
        if (entry != null) {
            abstractC2843p.j(entry);
            throw null;
        }
        l0<?, ?> l0Var = u9.f30637m;
        l0Var.r(l0Var.g(t9), s0Var);
    }

    public final <K, V> void P(s0 s0Var, int i10, Object obj, int i11) throws IOException {
        if (obj != null) {
            Object objM = m(i11);
            L l = this.f30639o;
            J.a<?, ?> aVarB = l.b(objM);
            K kD = l.d(obj);
            AbstractC2838k abstractC2838k = ((C2839l) s0Var).f30725a;
            abstractC2838k.getClass();
            for (Map.Entry<K, V> entry : kD.entrySet()) {
                abstractC2838k.C(i10, 2);
                abstractC2838k.E(J.a(aVarB, entry.getKey(), entry.getValue()));
                J.b(abstractC2838k, aVarB, entry.getKey(), entry.getValue());
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x0025  */
    @Override // androidx.datastore.preferences.protobuf.f0
    public final void a(T t9, T t10) {
        T t11;
        if (!q(t9)) {
            throw new IllegalArgumentException(G4.A.b(t9, "Mutating immutable message: "));
        }
        t10.getClass();
        int i10 = 0;
        while (true) {
            int[] iArr = this.f30626a;
            if (i10 >= iArr.length) {
                T t12 = t9;
                Class<?> cls = g0.f30664a;
                l0<?, ?> l0Var = this.f30637m;
                l0Var.o(t12, l0Var.k(l0Var.g(t12), l0Var.g(t10)));
                if (this.f30631f) {
                    g0.k(this.f30638n, t12, t10);
                    return;
                }
                return;
            }
            int iN = N(i10);
            long j10 = 1048575 & iN;
            int i11 = iArr[i10];
            switch (M(iN)) {
                case 0:
                    if (!o(i10, t10)) {
                        t11 = t9;
                    } else {
                        o0.e eVar = o0.f30742c;
                        t11 = t9;
                        eVar.l(t11, j10, eVar.d(j10, t10));
                        I(i10, t11);
                    }
                    break;
                case 1:
                    if (o(i10, t10)) {
                        o0.e eVar2 = o0.f30742c;
                        eVar2.m(t9, j10, eVar2.e(j10, t10));
                        I(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 2:
                    if (o(i10, t10)) {
                        o0.n(t9, j10, o0.f30742c.g(j10, t10));
                        I(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 3:
                    if (o(i10, t10)) {
                        o0.n(t9, j10, o0.f30742c.g(j10, t10));
                        I(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 4:
                    if (o(i10, t10)) {
                        o0.m(o0.f30742c.f(j10, t10), j10, t9);
                        I(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 5:
                    if (o(i10, t10)) {
                        o0.n(t9, j10, o0.f30742c.g(j10, t10));
                        I(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 6:
                    if (o(i10, t10)) {
                        o0.m(o0.f30742c.f(j10, t10), j10, t9);
                        I(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 7:
                    if (o(i10, t10)) {
                        o0.e eVar3 = o0.f30742c;
                        eVar3.j(eVar3.c(j10, t10), j10, t9);
                        I(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 8:
                    if (o(i10, t10)) {
                        o0.o(j10, t9, o0.f30742c.h(j10, t10));
                        I(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 9:
                    u(t9, i10, t10);
                    t11 = t9;
                    break;
                case 10:
                    if (o(i10, t10)) {
                        o0.o(j10, t9, o0.f30742c.h(j10, t10));
                        I(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 11:
                    if (o(i10, t10)) {
                        o0.m(o0.f30742c.f(j10, t10), j10, t9);
                        I(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 12:
                    if (o(i10, t10)) {
                        o0.m(o0.f30742c.f(j10, t10), j10, t9);
                        I(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 13:
                    if (o(i10, t10)) {
                        o0.m(o0.f30742c.f(j10, t10), j10, t9);
                        I(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 14:
                    if (o(i10, t10)) {
                        o0.n(t9, j10, o0.f30742c.g(j10, t10));
                        I(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 15:
                    if (o(i10, t10)) {
                        o0.m(o0.f30742c.f(j10, t10), j10, t9);
                        I(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 16:
                    if (o(i10, t10)) {
                        o0.n(t9, j10, o0.f30742c.g(j10, t10));
                        I(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 17:
                    u(t9, i10, t10);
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
                    Class<?> cls2 = g0.f30664a;
                    o0.e eVar4 = o0.f30742c;
                    o0.o(j10, t9, this.f30639o.a(eVar4.h(j10, t9), eVar4.h(j10, t10)));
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
                    if (r(i11, i10, t10)) {
                        o0.o(j10, t9, o0.f30742c.h(j10, t10));
                        J(i11, i10, t9);
                    }
                    t11 = t9;
                    break;
                case 60:
                    v(t9, i10, t10);
                    t11 = t9;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (r(i11, i10, t10)) {
                        o0.o(j10, t9, o0.f30742c.h(j10, t10));
                        J(i11, i10, t9);
                    }
                    t11 = t9;
                    break;
                case 68:
                    v(t9, i10, t10);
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
    @Override // androidx.datastore.preferences.protobuf.f0
    public final void b(T t9) {
        if (q(t9)) {
            if (t9 instanceof AbstractC2849w) {
                AbstractC2849w abstractC2849w = (AbstractC2849w) t9;
                abstractC2849w.e(Log.LOG_LEVEL_OFF);
                abstractC2849w.memoizedHashCode = 0;
                abstractC2849w.k();
            }
            int[] iArr = this.f30626a;
            int length = iArr.length;
            for (int i10 = 0; i10 < length; i10 += 3) {
                int iN = N(i10);
                long j10 = 1048575 & iN;
                int iM = M(iN);
                if (iM != 9) {
                    if (iM != 60 && iM != 68) {
                        switch (iM) {
                            case 17:
                                if (o(i10, t9)) {
                                    n(i10).b(f30625q.getObject(t9, j10));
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
                                Unsafe unsafe = f30625q;
                                Object object = unsafe.getObject(t9, j10);
                                if (object != null) {
                                    unsafe.putObject(t9, j10, this.f30639o.e(object));
                                }
                                break;
                        }
                    } else if (r(iArr[i10], i10, t9)) {
                        n(i10).b(f30625q.getObject(t9, j10));
                    }
                } else if (o(i10, t9)) {
                    n(i10).b(f30625q.getObject(t9, j10));
                }
            }
            this.f30637m.j(t9);
            if (this.f30631f) {
                this.f30638n.f(t9);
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
    @Override // androidx.datastore.preferences.protobuf.f0
    public final boolean c(T t9) {
        int i10;
        int i11;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        while (i14 < this.f30634i) {
            int i15 = this.f30633h[i14];
            int[] iArr = this.f30626a;
            int i16 = iArr[i15];
            int iN = N(i15);
            int i17 = iArr[i15 + 2];
            int i18 = i17 & 1048575;
            int i19 = 1 << (i17 >>> 20);
            if (i18 != i12) {
                if (i18 != 1048575) {
                    i13 = f30625q.getInt(t9, i18);
                }
                i11 = i13;
                i10 = i18;
            } else {
                int i20 = i13;
                i10 = i12;
                i11 = i20;
            }
            if ((268435456 & iN) == 0 || p(t9, i15, i10, i11, i19)) {
                int iM = M(iN);
                if (iM == 9 || iM == 17) {
                    if (p(t9, i15, i10, i11, i19)) {
                        if (!n(i15).c(o0.f30742c.h(iN & 1048575, t9))) {
                        }
                    } else {
                        continue;
                    }
                    i14++;
                    i12 = i10;
                    i13 = i11;
                } else {
                    if (iM != 27) {
                        if (iM == 60 || iM == 68) {
                            if (r(i16, i15, t9)) {
                                if (!n(i15).c(o0.f30742c.h(iN & 1048575, t9))) {
                                }
                            } else {
                                continue;
                            }
                            i14++;
                            i12 = i10;
                            i13 = i11;
                        } else if (iM != 49) {
                            if (iM != 50) {
                                continue;
                            } else {
                                Object objH = o0.f30742c.h(iN & 1048575, t9);
                                L l = this.f30639o;
                                K kD = l.d(objH);
                                if (!kD.isEmpty() && l.b(m(i15)).f30617b.a() == r0.MESSAGE) {
                                    ?? A2 = 0;
                                    for (Object obj : kD.values()) {
                                        A2 = A2;
                                        if (A2 == 0) {
                                            A2 = c0.f30647c.a(obj.getClass());
                                        }
                                        if (!A2.c(obj)) {
                                        }
                                    }
                                }
                            }
                            i14++;
                            i12 = i10;
                            i13 = i11;
                        }
                    }
                    List list = (List) o0.f30742c.h(iN & 1048575, t9);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        ?? N10 = n(i15);
                        for (int i21 = 0; i21 < list.size(); i21++) {
                            if (N10.c(list.get(i21))) {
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
        if (this.f30631f) {
            this.f30638n.c(t9).e();
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public final T d() {
        return (T) this.f30636k.a(this.f30630e);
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
    @Override // androidx.datastore.preferences.protobuf.f0
    public final int e(AbstractC2828a abstractC2828a) {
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
        int iD;
        int iF;
        int iH11;
        int iH12;
        int iH13;
        int iJ3;
        int iH14;
        int iJ4;
        U u9 = this;
        AbstractC2828a abstractC2828a2 = abstractC2828a;
        int i14 = 1;
        Unsafe unsafe = f30625q;
        int i15 = 0;
        int i16 = 0;
        int iB2 = 0;
        int i17 = 1048575;
        while (true) {
            int[] iArr = u9.f30626a;
            if (i15 >= iArr.length) {
                l0<?, ?> l0Var = u9.f30637m;
                int iH15 = l0Var.h(l0Var.g(abstractC2828a2)) + iB2;
                if (!u9.f30631f) {
                    return iH15;
                }
                h0 h0Var = u9.f30638n.c(abstractC2828a2).f30753a;
                int size3 = h0Var.f30692a.size();
                int iC = 0;
                for (int i18 = 0; i18 < size3; i18++) {
                    Map.Entry<C2845s.b<Object>, Object> entryC = h0Var.c(i18);
                    iC += C2845s.c(entryC.getKey(), entryC.getValue());
                }
                for (Map.Entry entry : h0Var.d()) {
                    iC += C2845s.c((C2845s.b) entry.getKey(), entry.getValue());
                }
                return iH15 + iC;
            }
            int iN = u9.N(i15);
            int iM = M(iN);
            int i19 = iArr[i15];
            int i20 = iArr[i15 + 2];
            int i21 = i20 & 1048575;
            if (iM <= 17) {
                if (i21 != i17) {
                    i16 = i21 == 1048575 ? 0 : unsafe.getInt(abstractC2828a2, i21);
                    i17 = i21;
                }
                i10 = i14 << (i20 >>> 20);
            } else {
                i10 = 0;
            }
            long j10 = iN & 1048575;
            if (iM >= EnumC2846t.DOUBLE_LIST_PACKED.a()) {
                EnumC2846t.SINT64_LIST_PACKED.a();
            }
            switch (iM) {
                case 0:
                    i11 = i14;
                    if (u9.p(abstractC2828a2, i15, i17, i16, i10)) {
                        iH = AbstractC2838k.h(i19) + 8;
                        iB2 += iH;
                    }
                    break;
                case 1:
                    i11 = i14;
                    if (u9.p(abstractC2828a2, i15, i17, i16, i10)) {
                        iH2 = AbstractC2838k.h(i19);
                        iH6 = iH2 + 4;
                        iB2 += iH6;
                    }
                    u9 = this;
                    abstractC2828a2 = abstractC2828a;
                    break;
                case 2:
                    i11 = i14;
                    if (u9.p(abstractC2828a2, i15, i17, i16, i10)) {
                        long j11 = unsafe.getLong(abstractC2828a2, j10);
                        iH3 = AbstractC2838k.h(i19);
                        iJ = AbstractC2838k.j(j11);
                        iB2 += iJ + iH3;
                    }
                    u9 = this;
                    break;
                case 3:
                    i11 = i14;
                    if (u9.p(abstractC2828a2, i15, i17, i16, i10)) {
                        long j12 = unsafe.getLong(abstractC2828a2, j10);
                        iH3 = AbstractC2838k.h(i19);
                        iJ = AbstractC2838k.j(j12);
                        iB2 += iJ + iH3;
                    }
                    u9 = this;
                    break;
                case 4:
                    i11 = i14;
                    if (u9.p(abstractC2828a2, i15, i17, i16, i10)) {
                        int i22 = unsafe.getInt(abstractC2828a2, j10);
                        iH4 = AbstractC2838k.h(i19);
                        iJ2 = AbstractC2838k.j(i22);
                        iB = iJ2 + iH4;
                        iB2 += iB;
                    }
                    u9 = this;
                    break;
                case 5:
                    i11 = i14;
                    if (u9.p(abstractC2828a2, i15, i17, i16, i10)) {
                        iH5 = AbstractC2838k.h(i19);
                        iH6 = iH5 + 8;
                        iB2 += iH6;
                    }
                    u9 = this;
                    abstractC2828a2 = abstractC2828a;
                    break;
                case 6:
                    i11 = i14;
                    if (u9.p(abstractC2828a2, i15, i17, i16, i10)) {
                        iH2 = AbstractC2838k.h(i19);
                        iH6 = iH2 + 4;
                        iB2 += iH6;
                    }
                    u9 = this;
                    abstractC2828a2 = abstractC2828a;
                    break;
                case 7:
                    i11 = i14;
                    if (u9.p(abstractC2828a2, i15, i17, i16, i10)) {
                        iH6 = AbstractC2838k.h(i19) + 1;
                        iB2 += iH6;
                    }
                    u9 = this;
                    abstractC2828a2 = abstractC2828a;
                    break;
                case 8:
                    i11 = i14;
                    if (u9.p(abstractC2828a2, i15, i17, i16, i10)) {
                        Object object = unsafe.getObject(abstractC2828a2, j10);
                        iB2 = (object instanceof AbstractC2835h ? AbstractC2838k.b(i19, (AbstractC2835h) object) : AbstractC2838k.g((String) object) + AbstractC2838k.h(i19)) + iB2;
                    }
                    u9 = this;
                    break;
                case 9:
                    i11 = i14;
                    if (u9.p(abstractC2828a2, i15, i17, i16, i10)) {
                        Object object2 = unsafe.getObject(abstractC2828a2, j10);
                        f0 f0VarN = u9.n(i15);
                        Class<?> cls = g0.f30664a;
                        if (object2 instanceof C) {
                            iH = AbstractC2838k.d((C) object2) + AbstractC2838k.h(i19);
                        } else {
                            int iH16 = AbstractC2838k.h(i19);
                            int iD2 = ((AbstractC2828a) ((Q) object2)).d(f0VarN);
                            iH = AbstractC2838k.i(iD2) + iD2 + iH16;
                        }
                        iB2 += iH;
                    }
                    break;
                case 10:
                    i11 = i14;
                    if (u9.p(abstractC2828a2, i15, i17, i16, i10)) {
                        iB = AbstractC2838k.b(i19, (AbstractC2835h) unsafe.getObject(abstractC2828a2, j10));
                        iB2 += iB;
                    }
                    u9 = this;
                    break;
                case 11:
                    i11 = i14;
                    if (u9.p(abstractC2828a2, i15, i17, i16, i10)) {
                        int i23 = unsafe.getInt(abstractC2828a2, j10);
                        iH4 = AbstractC2838k.h(i19);
                        iJ2 = AbstractC2838k.i(i23);
                        iB = iJ2 + iH4;
                        iB2 += iB;
                    }
                    u9 = this;
                    break;
                case 12:
                    i11 = i14;
                    if (u9.p(abstractC2828a2, i15, i17, i16, i10)) {
                        int i24 = unsafe.getInt(abstractC2828a2, j10);
                        iH4 = AbstractC2838k.h(i19);
                        iJ2 = AbstractC2838k.j(i24);
                        iB = iJ2 + iH4;
                        iB2 += iB;
                    }
                    u9 = this;
                    break;
                case 13:
                    i11 = i14;
                    if (u9.p(abstractC2828a2, i15, i17, i16, i10)) {
                        iH2 = AbstractC2838k.h(i19);
                        iH6 = iH2 + 4;
                        iB2 += iH6;
                    }
                    u9 = this;
                    abstractC2828a2 = abstractC2828a;
                    break;
                case 14:
                    i11 = i14;
                    if (u9.p(abstractC2828a2, i15, i17, i16, i10)) {
                        iH5 = AbstractC2838k.h(i19);
                        iH6 = iH5 + 8;
                        iB2 += iH6;
                    }
                    u9 = this;
                    abstractC2828a2 = abstractC2828a;
                    break;
                case 15:
                    i11 = i14;
                    if (u9.p(abstractC2828a2, i15, i17, i16, i10)) {
                        int i25 = unsafe.getInt(abstractC2828a2, j10);
                        iH4 = AbstractC2838k.h(i19);
                        iJ2 = AbstractC2838k.e(i25);
                        iB = iJ2 + iH4;
                        iB2 += iB;
                    }
                    u9 = this;
                    break;
                case 16:
                    i11 = i14;
                    if (u9.p(abstractC2828a2, i15, i17, i16, i10)) {
                        long j13 = unsafe.getLong(abstractC2828a2, j10);
                        iH3 = AbstractC2838k.h(i19);
                        iJ = AbstractC2838k.f(j13);
                        iB2 += iJ + iH3;
                    }
                    u9 = this;
                    break;
                case 17:
                    i11 = i14;
                    if (u9.p(abstractC2828a2, i15, i17, i16, i10)) {
                        iH = ((AbstractC2828a) ((Q) unsafe.getObject(abstractC2828a2, j10))).d(u9.n(i15)) + (AbstractC2838k.h(i19) * 2);
                        iB2 += iH;
                    }
                    break;
                case 18:
                    i11 = i14;
                    iH = g0.c(i19, (List) unsafe.getObject(abstractC2828a2, j10));
                    iB2 += iH;
                    break;
                case 19:
                    i11 = i14;
                    iH = g0.b(i19, (List) unsafe.getObject(abstractC2828a2, j10));
                    iB2 += iH;
                    break;
                case 20:
                    i11 = i14;
                    List list = (List) unsafe.getObject(abstractC2828a2, j10);
                    Class<?> cls2 = g0.f30664a;
                    if (list.size() == 0) {
                        iH7 = 0;
                    } else {
                        iH7 = (AbstractC2838k.h(i19) * list.size()) + g0.e(list);
                    }
                    iB2 += iH7;
                    break;
                case 21:
                    i11 = i14;
                    List list2 = (List) unsafe.getObject(abstractC2828a2, j10);
                    Class<?> cls3 = g0.f30664a;
                    size = list2.size();
                    if (size == 0) {
                        iH7 = 0;
                    } else {
                        i12 = g0.i(list2);
                        iH8 = AbstractC2838k.h(i19);
                        iH7 = (iH8 * size) + i12;
                    }
                    iB2 += iH7;
                    break;
                case 22:
                    i11 = i14;
                    List list3 = (List) unsafe.getObject(abstractC2828a2, j10);
                    Class<?> cls4 = g0.f30664a;
                    size = list3.size();
                    if (size == 0) {
                        iH7 = 0;
                    } else {
                        i12 = g0.d(list3);
                        iH8 = AbstractC2838k.h(i19);
                        iH7 = (iH8 * size) + i12;
                    }
                    iB2 += iH7;
                    break;
                case 23:
                    i11 = i14;
                    iH = g0.c(i19, (List) unsafe.getObject(abstractC2828a2, j10));
                    iB2 += iH;
                    break;
                case 24:
                    i11 = i14;
                    iH = g0.b(i19, (List) unsafe.getObject(abstractC2828a2, j10));
                    iB2 += iH;
                    break;
                case 25:
                    i11 = i14;
                    List list4 = (List) unsafe.getObject(abstractC2828a2, j10);
                    Class<?> cls5 = g0.f30664a;
                    int size4 = list4.size();
                    iB2 += size4 == 0 ? 0 : (AbstractC2838k.h(i19) + 1) * size4;
                    break;
                case 26:
                    i11 = i14;
                    List list5 = (List) unsafe.getObject(abstractC2828a2, j10);
                    Class<?> cls6 = g0.f30664a;
                    int size5 = list5.size();
                    if (size5 == 0) {
                        iH7 = 0;
                    } else {
                        iH7 = AbstractC2838k.h(i19) * size5;
                        if (list5 instanceof D) {
                            D d10 = (D) list5;
                            for (int i26 = 0; i26 < size5; i26++) {
                                Object objW = d10.w();
                                iH7 = (objW instanceof AbstractC2835h ? AbstractC2838k.c((AbstractC2835h) objW) : AbstractC2838k.g((String) objW)) + iH7;
                            }
                        } else {
                            for (int i27 = 0; i27 < size5; i27++) {
                                Object obj = list5.get(i27);
                                iH7 = (obj instanceof AbstractC2835h ? AbstractC2838k.c((AbstractC2835h) obj) : AbstractC2838k.g((String) obj)) + iH7;
                            }
                        }
                    }
                    iB2 += iH7;
                    break;
                case 27:
                    i11 = i14;
                    List list6 = (List) unsafe.getObject(abstractC2828a2, j10);
                    f0 f0VarN2 = u9.n(i15);
                    Class<?> cls7 = g0.f30664a;
                    int size6 = list6.size();
                    if (size6 == 0) {
                        iH9 = 0;
                    } else {
                        iH9 = AbstractC2838k.h(i19) * size6;
                        for (int i28 = 0; i28 < size6; i28++) {
                            Object obj2 = list6.get(i28);
                            if (obj2 instanceof C) {
                                iH9 = AbstractC2838k.d((C) obj2) + iH9;
                            } else {
                                int iD3 = ((AbstractC2828a) ((Q) obj2)).d(f0VarN2);
                                iH9 = AbstractC2838k.i(iD3) + iD3 + iH9;
                            }
                        }
                    }
                    iB2 += iH9;
                    break;
                case 28:
                    i11 = i14;
                    List list7 = (List) unsafe.getObject(abstractC2828a2, j10);
                    Class<?> cls8 = g0.f30664a;
                    int size7 = list7.size();
                    if (size7 == 0) {
                        iH7 = 0;
                    } else {
                        iH7 = AbstractC2838k.h(i19) * size7;
                        for (int i29 = 0; i29 < list7.size(); i29++) {
                            iH7 += AbstractC2838k.c((AbstractC2835h) list7.get(i29));
                        }
                    }
                    iB2 += iH7;
                    break;
                case 29:
                    i11 = i14;
                    List list8 = (List) unsafe.getObject(abstractC2828a2, j10);
                    Class<?> cls9 = g0.f30664a;
                    size = list8.size();
                    if (size == 0) {
                        iH7 = 0;
                    } else {
                        i12 = g0.h(list8);
                        iH8 = AbstractC2838k.h(i19);
                        iH7 = (iH8 * size) + i12;
                    }
                    iB2 += iH7;
                    break;
                case 30:
                    i11 = i14;
                    List list9 = (List) unsafe.getObject(abstractC2828a2, j10);
                    Class<?> cls10 = g0.f30664a;
                    size = list9.size();
                    if (size == 0) {
                        iH7 = 0;
                    } else {
                        i12 = g0.a(list9);
                        iH8 = AbstractC2838k.h(i19);
                        iH7 = (iH8 * size) + i12;
                    }
                    iB2 += iH7;
                    break;
                case 31:
                    i11 = i14;
                    iH = g0.b(i19, (List) unsafe.getObject(abstractC2828a2, j10));
                    iB2 += iH;
                    break;
                case 32:
                    i11 = i14;
                    iH = g0.c(i19, (List) unsafe.getObject(abstractC2828a2, j10));
                    iB2 += iH;
                    break;
                case 33:
                    i11 = i14;
                    List list10 = (List) unsafe.getObject(abstractC2828a2, j10);
                    Class<?> cls11 = g0.f30664a;
                    size = list10.size();
                    if (size == 0) {
                        iH7 = 0;
                    } else {
                        i12 = g0.f(list10);
                        iH8 = AbstractC2838k.h(i19);
                        iH7 = (iH8 * size) + i12;
                    }
                    iB2 += iH7;
                    break;
                case 34:
                    i11 = i14;
                    List list11 = (List) unsafe.getObject(abstractC2828a2, j10);
                    Class<?> cls12 = g0.f30664a;
                    size = list11.size();
                    if (size == 0) {
                        iH7 = 0;
                    } else {
                        i12 = g0.g(list11);
                        iH8 = AbstractC2838k.h(i19);
                        iH7 = (iH8 * size) + i12;
                    }
                    iB2 += iH7;
                    break;
                case 35:
                    i11 = i14;
                    List list12 = (List) unsafe.getObject(abstractC2828a2, j10);
                    Class<?> cls13 = g0.f30664a;
                    size2 = list12.size() * 8;
                    if (size2 > 0) {
                        iH10 = AbstractC2838k.h(i19);
                        i13 = AbstractC2838k.i(size2);
                        iB2 += i13 + iH10 + size2;
                    }
                    break;
                case 36:
                    i11 = i14;
                    List list13 = (List) unsafe.getObject(abstractC2828a2, j10);
                    Class<?> cls14 = g0.f30664a;
                    size2 = list13.size() * 4;
                    if (size2 > 0) {
                        iH10 = AbstractC2838k.h(i19);
                        i13 = AbstractC2838k.i(size2);
                        iB2 += i13 + iH10 + size2;
                    }
                    break;
                case 37:
                    i11 = i14;
                    size2 = g0.e((List) unsafe.getObject(abstractC2828a2, j10));
                    if (size2 > 0) {
                        iH10 = AbstractC2838k.h(i19);
                        i13 = AbstractC2838k.i(size2);
                        iB2 += i13 + iH10 + size2;
                    }
                    break;
                case 38:
                    i11 = i14;
                    size2 = g0.i((List) unsafe.getObject(abstractC2828a2, j10));
                    if (size2 > 0) {
                        iH10 = AbstractC2838k.h(i19);
                        i13 = AbstractC2838k.i(size2);
                        iB2 += i13 + iH10 + size2;
                    }
                    break;
                case 39:
                    i11 = i14;
                    size2 = g0.d((List) unsafe.getObject(abstractC2828a2, j10));
                    if (size2 > 0) {
                        iH10 = AbstractC2838k.h(i19);
                        i13 = AbstractC2838k.i(size2);
                        iB2 += i13 + iH10 + size2;
                    }
                    break;
                case 40:
                    i11 = i14;
                    List list14 = (List) unsafe.getObject(abstractC2828a2, j10);
                    Class<?> cls15 = g0.f30664a;
                    size2 = list14.size() * 8;
                    if (size2 > 0) {
                        iH10 = AbstractC2838k.h(i19);
                        i13 = AbstractC2838k.i(size2);
                        iB2 += i13 + iH10 + size2;
                    }
                    break;
                case 41:
                    i11 = i14;
                    List list15 = (List) unsafe.getObject(abstractC2828a2, j10);
                    Class<?> cls16 = g0.f30664a;
                    size2 = list15.size() * 4;
                    if (size2 > 0) {
                        iH10 = AbstractC2838k.h(i19);
                        i13 = AbstractC2838k.i(size2);
                        iB2 += i13 + iH10 + size2;
                    }
                    break;
                case 42:
                    i11 = i14;
                    List list16 = (List) unsafe.getObject(abstractC2828a2, j10);
                    Class<?> cls17 = g0.f30664a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        iH10 = AbstractC2838k.h(i19);
                        i13 = AbstractC2838k.i(size2);
                        iB2 += i13 + iH10 + size2;
                    }
                    break;
                case 43:
                    i11 = i14;
                    size2 = g0.h((List) unsafe.getObject(abstractC2828a2, j10));
                    if (size2 > 0) {
                        iH10 = AbstractC2838k.h(i19);
                        i13 = AbstractC2838k.i(size2);
                        iB2 += i13 + iH10 + size2;
                    }
                    break;
                case 44:
                    i11 = i14;
                    size2 = g0.a((List) unsafe.getObject(abstractC2828a2, j10));
                    if (size2 > 0) {
                        iH10 = AbstractC2838k.h(i19);
                        i13 = AbstractC2838k.i(size2);
                        iB2 += i13 + iH10 + size2;
                    }
                    break;
                case 45:
                    i11 = i14;
                    List list17 = (List) unsafe.getObject(abstractC2828a2, j10);
                    Class<?> cls18 = g0.f30664a;
                    size2 = list17.size() * 4;
                    if (size2 > 0) {
                        iH10 = AbstractC2838k.h(i19);
                        i13 = AbstractC2838k.i(size2);
                        iB2 += i13 + iH10 + size2;
                    }
                    break;
                case 46:
                    i11 = i14;
                    List list18 = (List) unsafe.getObject(abstractC2828a2, j10);
                    Class<?> cls19 = g0.f30664a;
                    size2 = list18.size() * 8;
                    if (size2 > 0) {
                        iH10 = AbstractC2838k.h(i19);
                        i13 = AbstractC2838k.i(size2);
                        iB2 += i13 + iH10 + size2;
                    }
                    break;
                case 47:
                    i11 = i14;
                    size2 = g0.f((List) unsafe.getObject(abstractC2828a2, j10));
                    if (size2 > 0) {
                        iH10 = AbstractC2838k.h(i19);
                        i13 = AbstractC2838k.i(size2);
                        iB2 += i13 + iH10 + size2;
                    }
                    break;
                case 48:
                    i11 = i14;
                    size2 = g0.g((List) unsafe.getObject(abstractC2828a2, j10));
                    if (size2 > 0) {
                        iH10 = AbstractC2838k.h(i19);
                        i13 = AbstractC2838k.i(size2);
                        iB2 += i13 + iH10 + size2;
                    }
                    break;
                case 49:
                    List list19 = (List) unsafe.getObject(abstractC2828a2, j10);
                    f0 f0VarN3 = u9.n(i15);
                    Class<?> cls20 = g0.f30664a;
                    int size8 = list19.size();
                    if (size8 == 0) {
                        iD = 0;
                    } else {
                        int i30 = 0;
                        iD = 0;
                        while (i30 < size8) {
                            iD += ((AbstractC2828a) ((Q) list19.get(i30))).d(f0VarN3) + (AbstractC2838k.h(i19) * 2);
                            i30++;
                            i14 = i14;
                        }
                    }
                    i11 = i14;
                    iB2 += iD;
                    break;
                case 50:
                    iF = u9.f30639o.f(unsafe.getObject(abstractC2828a2, j10), i19, u9.m(i15));
                    iB2 += iF;
                    i11 = i14;
                    break;
                case 51:
                    if (u9.r(i19, i15, abstractC2828a2)) {
                        iH11 = AbstractC2838k.h(i19);
                        iF = iH11 + 8;
                        iB2 += iF;
                    }
                    i11 = i14;
                    break;
                case 52:
                    if (u9.r(i19, i15, abstractC2828a2)) {
                        iH12 = AbstractC2838k.h(i19);
                        iF = iH12 + 4;
                        iB2 += iF;
                    }
                    i11 = i14;
                    break;
                case 53:
                    if (u9.r(i19, i15, abstractC2828a2)) {
                        long jB = B(j10, abstractC2828a2);
                        iH13 = AbstractC2838k.h(i19);
                        iJ3 = AbstractC2838k.j(jB);
                        iB2 += iJ3 + iH13;
                    }
                    i11 = i14;
                    break;
                case 54:
                    if (u9.r(i19, i15, abstractC2828a2)) {
                        long jB2 = B(j10, abstractC2828a2);
                        iH13 = AbstractC2838k.h(i19);
                        iJ3 = AbstractC2838k.j(jB2);
                        iB2 += iJ3 + iH13;
                    }
                    i11 = i14;
                    break;
                case 55:
                    if (u9.r(i19, i15, abstractC2828a2)) {
                        int iA = A(j10, abstractC2828a2);
                        iH14 = AbstractC2838k.h(i19);
                        iJ4 = AbstractC2838k.j(iA);
                        iF = iJ4 + iH14;
                        iB2 += iF;
                    }
                    i11 = i14;
                    break;
                case 56:
                    if (u9.r(i19, i15, abstractC2828a2)) {
                        iH11 = AbstractC2838k.h(i19);
                        iF = iH11 + 8;
                        iB2 += iF;
                    }
                    i11 = i14;
                    break;
                case 57:
                    if (u9.r(i19, i15, abstractC2828a2)) {
                        iH12 = AbstractC2838k.h(i19);
                        iF = iH12 + 4;
                        iB2 += iF;
                    }
                    i11 = i14;
                    break;
                case 58:
                    if (u9.r(i19, i15, abstractC2828a2)) {
                        iF = AbstractC2838k.h(i19) + i14;
                        iB2 += iF;
                    }
                    i11 = i14;
                    break;
                case 59:
                    if (u9.r(i19, i15, abstractC2828a2)) {
                        Object object3 = unsafe.getObject(abstractC2828a2, j10);
                        iB2 = (object3 instanceof AbstractC2835h ? AbstractC2838k.b(i19, (AbstractC2835h) object3) : AbstractC2838k.g((String) object3) + AbstractC2838k.h(i19)) + iB2;
                    }
                    i11 = i14;
                    break;
                case 60:
                    if (u9.r(i19, i15, abstractC2828a2)) {
                        Object object4 = unsafe.getObject(abstractC2828a2, j10);
                        f0 f0VarN4 = u9.n(i15);
                        Class<?> cls21 = g0.f30664a;
                        if (object4 instanceof C) {
                            iH14 = AbstractC2838k.h(i19);
                            iJ4 = AbstractC2838k.d((C) object4);
                            iF = iJ4 + iH14;
                        } else {
                            int iH17 = AbstractC2838k.h(i19);
                            int iD4 = ((AbstractC2828a) ((Q) object4)).d(f0VarN4);
                            iF = AbstractC2838k.i(iD4) + iD4 + iH17;
                        }
                        iB2 += iF;
                    }
                    i11 = i14;
                    break;
                case 61:
                    if (u9.r(i19, i15, abstractC2828a2)) {
                        iF = AbstractC2838k.b(i19, (AbstractC2835h) unsafe.getObject(abstractC2828a2, j10));
                        iB2 += iF;
                    }
                    i11 = i14;
                    break;
                case 62:
                    if (u9.r(i19, i15, abstractC2828a2)) {
                        int iA2 = A(j10, abstractC2828a2);
                        iH14 = AbstractC2838k.h(i19);
                        iJ4 = AbstractC2838k.i(iA2);
                        iF = iJ4 + iH14;
                        iB2 += iF;
                    }
                    i11 = i14;
                    break;
                case 63:
                    if (u9.r(i19, i15, abstractC2828a2)) {
                        int iA3 = A(j10, abstractC2828a2);
                        iH14 = AbstractC2838k.h(i19);
                        iJ4 = AbstractC2838k.j(iA3);
                        iF = iJ4 + iH14;
                        iB2 += iF;
                    }
                    i11 = i14;
                    break;
                case 64:
                    if (u9.r(i19, i15, abstractC2828a2)) {
                        iH12 = AbstractC2838k.h(i19);
                        iF = iH12 + 4;
                        iB2 += iF;
                    }
                    i11 = i14;
                    break;
                case 65:
                    if (u9.r(i19, i15, abstractC2828a2)) {
                        iH11 = AbstractC2838k.h(i19);
                        iF = iH11 + 8;
                        iB2 += iF;
                    }
                    i11 = i14;
                    break;
                case 66:
                    if (u9.r(i19, i15, abstractC2828a2)) {
                        int iA4 = A(j10, abstractC2828a2);
                        iH14 = AbstractC2838k.h(i19);
                        iJ4 = AbstractC2838k.e(iA4);
                        iF = iJ4 + iH14;
                        iB2 += iF;
                    }
                    i11 = i14;
                    break;
                case 67:
                    if (u9.r(i19, i15, abstractC2828a2)) {
                        long jB3 = B(j10, abstractC2828a2);
                        iH13 = AbstractC2838k.h(i19);
                        iJ3 = AbstractC2838k.f(jB3);
                        iB2 += iJ3 + iH13;
                    }
                    i11 = i14;
                    break;
                case 68:
                    if (u9.r(i19, i15, abstractC2828a2)) {
                        iF = ((AbstractC2828a) ((Q) unsafe.getObject(abstractC2828a2, j10))).d(u9.n(i15)) + (AbstractC2838k.h(i19) * 2);
                        iB2 += iF;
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

    @Override // androidx.datastore.preferences.protobuf.f0
    public final void f(Object obj, C2837j c2837j, C2842o c2842o) throws IOException {
        c2842o.getClass();
        if (!q(obj)) {
            throw new IllegalArgumentException(G4.A.b(obj, "Mutating immutable message: "));
        }
        s(this.f30637m, this.f30638n, obj, c2837j, c2842o);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00e1 A[PHI: r3
      0x00e1: PHI (r3v32 int) = (r3v10 int), (r3v33 int) binds: [B:83:0x0216, B:41:0x00df] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.datastore.preferences.protobuf.f0
    public final int g(AbstractC2849w abstractC2849w) {
        int i10;
        int iB;
        int i11;
        int[] iArr = this.f30626a;
        int length = iArr.length;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13 += 3) {
            int iN = N(i13);
            int i14 = iArr[i13];
            long j10 = 1048575 & iN;
            int i15 = 1237;
            int iHashCode = 37;
            switch (M(iN)) {
                case 0:
                    i10 = i12 * 53;
                    iB = C2851y.b(Double.doubleToLongBits(o0.f30742c.d(j10, abstractC2849w)));
                    i12 = iB + i10;
                    break;
                case 1:
                    i10 = i12 * 53;
                    iB = Float.floatToIntBits(o0.f30742c.e(j10, abstractC2849w));
                    i12 = iB + i10;
                    break;
                case 2:
                    i10 = i12 * 53;
                    iB = C2851y.b(o0.f30742c.g(j10, abstractC2849w));
                    i12 = iB + i10;
                    break;
                case 3:
                    i10 = i12 * 53;
                    iB = C2851y.b(o0.f30742c.g(j10, abstractC2849w));
                    i12 = iB + i10;
                    break;
                case 4:
                    i10 = i12 * 53;
                    iB = o0.f30742c.f(j10, abstractC2849w);
                    i12 = iB + i10;
                    break;
                case 5:
                    i10 = i12 * 53;
                    iB = C2851y.b(o0.f30742c.g(j10, abstractC2849w));
                    i12 = iB + i10;
                    break;
                case 6:
                    i10 = i12 * 53;
                    iB = o0.f30742c.f(j10, abstractC2849w);
                    i12 = iB + i10;
                    break;
                case 7:
                    i11 = i12 * 53;
                    boolean zC = o0.f30742c.c(j10, abstractC2849w);
                    Charset charset = C2851y.f30768a;
                    if (zC) {
                        i15 = 1231;
                    }
                    i12 = i15 + i11;
                    break;
                case 8:
                    i10 = i12 * 53;
                    iB = ((String) o0.f30742c.h(j10, abstractC2849w)).hashCode();
                    i12 = iB + i10;
                    break;
                case 9:
                    Object objH = o0.f30742c.h(j10, abstractC2849w);
                    if (objH != null) {
                        iHashCode = objH.hashCode();
                    }
                    i12 = (i12 * 53) + iHashCode;
                    break;
                case 10:
                    i10 = i12 * 53;
                    iB = o0.f30742c.h(j10, abstractC2849w).hashCode();
                    i12 = iB + i10;
                    break;
                case 11:
                    i10 = i12 * 53;
                    iB = o0.f30742c.f(j10, abstractC2849w);
                    i12 = iB + i10;
                    break;
                case 12:
                    i10 = i12 * 53;
                    iB = o0.f30742c.f(j10, abstractC2849w);
                    i12 = iB + i10;
                    break;
                case 13:
                    i10 = i12 * 53;
                    iB = o0.f30742c.f(j10, abstractC2849w);
                    i12 = iB + i10;
                    break;
                case 14:
                    i10 = i12 * 53;
                    iB = C2851y.b(o0.f30742c.g(j10, abstractC2849w));
                    i12 = iB + i10;
                    break;
                case 15:
                    i10 = i12 * 53;
                    iB = o0.f30742c.f(j10, abstractC2849w);
                    i12 = iB + i10;
                    break;
                case 16:
                    i10 = i12 * 53;
                    iB = C2851y.b(o0.f30742c.g(j10, abstractC2849w));
                    i12 = iB + i10;
                    break;
                case 17:
                    Object objH2 = o0.f30742c.h(j10, abstractC2849w);
                    if (objH2 != null) {
                        iHashCode = objH2.hashCode();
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
                    iB = o0.f30742c.h(j10, abstractC2849w).hashCode();
                    i12 = iB + i10;
                    break;
                case 50:
                    i10 = i12 * 53;
                    iB = o0.f30742c.h(j10, abstractC2849w).hashCode();
                    i12 = iB + i10;
                    break;
                case 51:
                    if (r(i14, i13, abstractC2849w)) {
                        i10 = i12 * 53;
                        iB = C2851y.b(Double.doubleToLongBits(((Double) o0.f30742c.h(j10, abstractC2849w)).doubleValue()));
                        i12 = iB + i10;
                    }
                    break;
                case 52:
                    if (r(i14, i13, abstractC2849w)) {
                        i10 = i12 * 53;
                        iB = Float.floatToIntBits(((Float) o0.f30742c.h(j10, abstractC2849w)).floatValue());
                        i12 = iB + i10;
                    }
                    break;
                case 53:
                    if (r(i14, i13, abstractC2849w)) {
                        i10 = i12 * 53;
                        iB = C2851y.b(B(j10, abstractC2849w));
                        i12 = iB + i10;
                    }
                    break;
                case 54:
                    if (r(i14, i13, abstractC2849w)) {
                        i10 = i12 * 53;
                        iB = C2851y.b(B(j10, abstractC2849w));
                        i12 = iB + i10;
                    }
                    break;
                case 55:
                    if (r(i14, i13, abstractC2849w)) {
                        i10 = i12 * 53;
                        iB = A(j10, abstractC2849w);
                        i12 = iB + i10;
                    }
                    break;
                case 56:
                    if (r(i14, i13, abstractC2849w)) {
                        i10 = i12 * 53;
                        iB = C2851y.b(B(j10, abstractC2849w));
                        i12 = iB + i10;
                    }
                    break;
                case 57:
                    if (r(i14, i13, abstractC2849w)) {
                        i10 = i12 * 53;
                        iB = A(j10, abstractC2849w);
                        i12 = iB + i10;
                    }
                    break;
                case 58:
                    if (r(i14, i13, abstractC2849w)) {
                        i11 = i12 * 53;
                        boolean zBooleanValue = ((Boolean) o0.f30742c.h(j10, abstractC2849w)).booleanValue();
                        Charset charset2 = C2851y.f30768a;
                        if (zBooleanValue) {
                            i15 = 1231;
                        }
                        i12 = i15 + i11;
                    }
                    break;
                case 59:
                    if (r(i14, i13, abstractC2849w)) {
                        i10 = i12 * 53;
                        iB = ((String) o0.f30742c.h(j10, abstractC2849w)).hashCode();
                        i12 = iB + i10;
                    }
                    break;
                case 60:
                    if (r(i14, i13, abstractC2849w)) {
                        i10 = i12 * 53;
                        iB = o0.f30742c.h(j10, abstractC2849w).hashCode();
                        i12 = iB + i10;
                    }
                    break;
                case 61:
                    if (r(i14, i13, abstractC2849w)) {
                        i10 = i12 * 53;
                        iB = o0.f30742c.h(j10, abstractC2849w).hashCode();
                        i12 = iB + i10;
                    }
                    break;
                case 62:
                    if (r(i14, i13, abstractC2849w)) {
                        i10 = i12 * 53;
                        iB = A(j10, abstractC2849w);
                        i12 = iB + i10;
                    }
                    break;
                case 63:
                    if (r(i14, i13, abstractC2849w)) {
                        i10 = i12 * 53;
                        iB = A(j10, abstractC2849w);
                        i12 = iB + i10;
                    }
                    break;
                case 64:
                    if (r(i14, i13, abstractC2849w)) {
                        i10 = i12 * 53;
                        iB = A(j10, abstractC2849w);
                        i12 = iB + i10;
                    }
                    break;
                case 65:
                    if (r(i14, i13, abstractC2849w)) {
                        i10 = i12 * 53;
                        iB = C2851y.b(B(j10, abstractC2849w));
                        i12 = iB + i10;
                    }
                    break;
                case 66:
                    if (r(i14, i13, abstractC2849w)) {
                        i10 = i12 * 53;
                        iB = A(j10, abstractC2849w);
                        i12 = iB + i10;
                    }
                    break;
                case 67:
                    if (r(i14, i13, abstractC2849w)) {
                        i10 = i12 * 53;
                        iB = C2851y.b(B(j10, abstractC2849w));
                        i12 = iB + i10;
                    }
                    break;
                case 68:
                    if (r(i14, i13, abstractC2849w)) {
                        i10 = i12 * 53;
                        iB = o0.f30742c.h(j10, abstractC2849w).hashCode();
                        i12 = iB + i10;
                    }
                    break;
            }
        }
        int iHashCode2 = this.f30637m.g(abstractC2849w).hashCode() + (i12 * 53);
        if (!this.f30631f) {
            return iHashCode2;
        }
        return this.f30638n.c(abstractC2849w).f30753a.hashCode() + (iHashCode2 * 53);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006e  */
    @Override // androidx.datastore.preferences.protobuf.f0
    public final void h(T t9, s0 s0Var) throws IOException {
        Map.Entry entry;
        Iterator it;
        C2839l c2839l = (C2839l) s0Var;
        c2839l.getClass();
        if (s0.a.ASCENDING != s0.a.DESCENDING) {
            O(t9, s0Var);
            return;
        }
        l0<?, ?> l0Var = this.f30637m;
        l0Var.r(l0Var.g(t9), s0Var);
        boolean z10 = this.f30631f;
        AbstractC2843p<?> abstractC2843p = this.f30638n;
        if (z10) {
            C2845s<T> c2845sC = abstractC2843p.c(t9);
            if (c2845sC.f30753a.isEmpty()) {
                entry = null;
            } else {
                h0 h0Var = c2845sC.f30753a;
                if (h0Var.isEmpty()) {
                    it = Collections.emptyIterator();
                } else if (c2845sC.f30755c) {
                    if (h0Var.f30697f == null) {
                        h0Var.f30697f = new i0.b();
                    }
                    it = new B.b(h0Var.f30697f.iterator());
                } else {
                    if (h0Var.f30697f == null) {
                        h0Var.f30697f = new i0.b();
                    }
                    it = h0Var.f30697f.iterator();
                }
                entry = (Map.Entry) it.next();
            }
        } else {
            entry = null;
        }
        int[] iArr = this.f30626a;
        for (int length = iArr.length - 3; length >= 0; length -= 3) {
            int iN = N(length);
            int i10 = iArr[length];
            if (entry != null) {
                abstractC2843p.a(entry);
                if (i10 < 0) {
                    abstractC2843p.j(entry);
                    throw null;
                }
            }
            switch (M(iN)) {
                case 0:
                    if (o(length, t9)) {
                        double d10 = o0.f30742c.d(iN & 1048575, t9);
                        AbstractC2838k abstractC2838k = c2839l.f30725a;
                        abstractC2838k.getClass();
                        abstractC2838k.s(i10, Double.doubleToRawLongBits(d10));
                    }
                    break;
                case 1:
                    if (o(length, t9)) {
                        float fE = o0.f30742c.e(iN & 1048575, t9);
                        AbstractC2838k abstractC2838k2 = c2839l.f30725a;
                        abstractC2838k2.getClass();
                        abstractC2838k2.q(i10, Float.floatToRawIntBits(fE));
                    }
                    break;
                case 2:
                    if (o(length, t9)) {
                        c2839l.f30725a.F(i10, o0.f30742c.g(iN & 1048575, t9));
                    }
                    break;
                case 3:
                    if (o(length, t9)) {
                        c2839l.f30725a.F(i10, o0.f30742c.g(iN & 1048575, t9));
                    }
                    break;
                case 4:
                    if (o(length, t9)) {
                        c2839l.f30725a.u(i10, o0.f30742c.f(iN & 1048575, t9));
                    }
                    break;
                case 5:
                    if (o(length, t9)) {
                        c2839l.f30725a.s(i10, o0.f30742c.g(iN & 1048575, t9));
                    }
                    break;
                case 6:
                    if (o(length, t9)) {
                        c2839l.f30725a.q(i10, o0.f30742c.f(iN & 1048575, t9));
                    }
                    break;
                case 7:
                    if (o(length, t9)) {
                        c2839l.f30725a.m(i10, o0.f30742c.c(iN & 1048575, t9));
                    }
                    break;
                case 8:
                    if (o(length, t9)) {
                        Q(i10, o0.f30742c.h(iN & 1048575, t9), s0Var);
                    }
                    break;
                case 9:
                    if (o(length, t9)) {
                        c2839l.f30725a.w(i10, (Q) o0.f30742c.h(iN & 1048575, t9), n(length));
                    }
                    break;
                case 10:
                    if (o(length, t9)) {
                        c2839l.a(i10, (AbstractC2835h) o0.f30742c.h(iN & 1048575, t9));
                    }
                    break;
                case 11:
                    if (o(length, t9)) {
                        c2839l.f30725a.D(i10, o0.f30742c.f(iN & 1048575, t9));
                    }
                    break;
                case 12:
                    if (o(length, t9)) {
                        c2839l.f30725a.u(i10, o0.f30742c.f(iN & 1048575, t9));
                    }
                    break;
                case 13:
                    if (o(length, t9)) {
                        c2839l.f30725a.q(i10, o0.f30742c.f(iN & 1048575, t9));
                    }
                    break;
                case 14:
                    if (o(length, t9)) {
                        c2839l.f30725a.s(i10, o0.f30742c.g(iN & 1048575, t9));
                    }
                    break;
                case 15:
                    if (o(length, t9)) {
                        int iF = o0.f30742c.f(iN & 1048575, t9);
                        c2839l.f30725a.D(i10, (iF >> 31) ^ (iF << 1));
                    }
                    break;
                case 16:
                    if (o(length, t9)) {
                        long jG = o0.f30742c.g(iN & 1048575, t9);
                        c2839l.f30725a.F(i10, (jG << 1) ^ (jG >> 63));
                    }
                    break;
                case 17:
                    if (o(length, t9)) {
                        c2839l.b(i10, o0.f30742c.h(iN & 1048575, t9), n(length));
                    }
                    break;
                case 18:
                    g0.p(iArr[length], (List) o0.f30742c.h(iN & 1048575, t9), s0Var, false);
                    break;
                case 19:
                    g0.t(iArr[length], (List) o0.f30742c.h(iN & 1048575, t9), s0Var, false);
                    break;
                case 20:
                    g0.w(iArr[length], (List) o0.f30742c.h(iN & 1048575, t9), s0Var, false);
                    break;
                case 21:
                    g0.E(iArr[length], (List) o0.f30742c.h(iN & 1048575, t9), s0Var, false);
                    break;
                case 22:
                    g0.v(iArr[length], (List) o0.f30742c.h(iN & 1048575, t9), s0Var, false);
                    break;
                case 23:
                    g0.s(iArr[length], (List) o0.f30742c.h(iN & 1048575, t9), s0Var, false);
                    break;
                case 24:
                    g0.r(iArr[length], (List) o0.f30742c.h(iN & 1048575, t9), s0Var, false);
                    break;
                case 25:
                    g0.n(iArr[length], (List) o0.f30742c.h(iN & 1048575, t9), s0Var, false);
                    break;
                case 26:
                    g0.C(iArr[length], (List) o0.f30742c.h(iN & 1048575, t9), s0Var);
                    break;
                case 27:
                    g0.x(iArr[length], (List) o0.f30742c.h(iN & 1048575, t9), s0Var, n(length));
                    break;
                case 28:
                    g0.o(iArr[length], (List) o0.f30742c.h(iN & 1048575, t9), s0Var);
                    break;
                case 29:
                    g0.D(iArr[length], (List) o0.f30742c.h(iN & 1048575, t9), s0Var, false);
                    break;
                case 30:
                    g0.q(iArr[length], (List) o0.f30742c.h(iN & 1048575, t9), s0Var, false);
                    break;
                case 31:
                    g0.y(iArr[length], (List) o0.f30742c.h(iN & 1048575, t9), s0Var, false);
                    break;
                case 32:
                    g0.z(iArr[length], (List) o0.f30742c.h(iN & 1048575, t9), s0Var, false);
                    break;
                case 33:
                    g0.A(iArr[length], (List) o0.f30742c.h(iN & 1048575, t9), s0Var, false);
                    break;
                case 34:
                    g0.B(iArr[length], (List) o0.f30742c.h(iN & 1048575, t9), s0Var, false);
                    break;
                case 35:
                    g0.p(iArr[length], (List) o0.f30742c.h(iN & 1048575, t9), s0Var, true);
                    break;
                case 36:
                    g0.t(iArr[length], (List) o0.f30742c.h(iN & 1048575, t9), s0Var, true);
                    break;
                case 37:
                    g0.w(iArr[length], (List) o0.f30742c.h(iN & 1048575, t9), s0Var, true);
                    break;
                case 38:
                    g0.E(iArr[length], (List) o0.f30742c.h(iN & 1048575, t9), s0Var, true);
                    break;
                case 39:
                    g0.v(iArr[length], (List) o0.f30742c.h(iN & 1048575, t9), s0Var, true);
                    break;
                case 40:
                    g0.s(iArr[length], (List) o0.f30742c.h(iN & 1048575, t9), s0Var, true);
                    break;
                case 41:
                    g0.r(iArr[length], (List) o0.f30742c.h(iN & 1048575, t9), s0Var, true);
                    break;
                case 42:
                    g0.n(iArr[length], (List) o0.f30742c.h(iN & 1048575, t9), s0Var, true);
                    break;
                case 43:
                    g0.D(iArr[length], (List) o0.f30742c.h(iN & 1048575, t9), s0Var, true);
                    break;
                case 44:
                    g0.q(iArr[length], (List) o0.f30742c.h(iN & 1048575, t9), s0Var, true);
                    break;
                case 45:
                    g0.y(iArr[length], (List) o0.f30742c.h(iN & 1048575, t9), s0Var, true);
                    break;
                case 46:
                    g0.z(iArr[length], (List) o0.f30742c.h(iN & 1048575, t9), s0Var, true);
                    break;
                case 47:
                    g0.A(iArr[length], (List) o0.f30742c.h(iN & 1048575, t9), s0Var, true);
                    break;
                case 48:
                    g0.B(iArr[length], (List) o0.f30742c.h(iN & 1048575, t9), s0Var, true);
                    break;
                case 49:
                    g0.u(iArr[length], (List) o0.f30742c.h(iN & 1048575, t9), s0Var, n(length));
                    break;
                case 50:
                    P(s0Var, i10, o0.f30742c.h(iN & 1048575, t9), length);
                    break;
                case 51:
                    if (r(i10, length, t9)) {
                        double dDoubleValue = ((Double) o0.f30742c.h(iN & 1048575, t9)).doubleValue();
                        AbstractC2838k abstractC2838k3 = c2839l.f30725a;
                        abstractC2838k3.getClass();
                        abstractC2838k3.s(i10, Double.doubleToRawLongBits(dDoubleValue));
                    }
                    break;
                case 52:
                    if (r(i10, length, t9)) {
                        float fFloatValue = ((Float) o0.f30742c.h(iN & 1048575, t9)).floatValue();
                        AbstractC2838k abstractC2838k4 = c2839l.f30725a;
                        abstractC2838k4.getClass();
                        abstractC2838k4.q(i10, Float.floatToRawIntBits(fFloatValue));
                    }
                    break;
                case 53:
                    if (r(i10, length, t9)) {
                        c2839l.f30725a.F(i10, B(iN & 1048575, t9));
                    }
                    break;
                case 54:
                    if (r(i10, length, t9)) {
                        c2839l.f30725a.F(i10, B(iN & 1048575, t9));
                    }
                    break;
                case 55:
                    if (r(i10, length, t9)) {
                        c2839l.f30725a.u(i10, A(iN & 1048575, t9));
                    }
                    break;
                case 56:
                    if (r(i10, length, t9)) {
                        c2839l.f30725a.s(i10, B(iN & 1048575, t9));
                    }
                    break;
                case 57:
                    if (r(i10, length, t9)) {
                        c2839l.f30725a.q(i10, A(iN & 1048575, t9));
                    }
                    break;
                case 58:
                    if (r(i10, length, t9)) {
                        c2839l.f30725a.m(i10, ((Boolean) o0.f30742c.h(iN & 1048575, t9)).booleanValue());
                    }
                    break;
                case 59:
                    if (r(i10, length, t9)) {
                        Q(i10, o0.f30742c.h(iN & 1048575, t9), s0Var);
                    }
                    break;
                case 60:
                    if (r(i10, length, t9)) {
                        c2839l.f30725a.w(i10, (Q) o0.f30742c.h(iN & 1048575, t9), n(length));
                    }
                    break;
                case 61:
                    if (r(i10, length, t9)) {
                        c2839l.a(i10, (AbstractC2835h) o0.f30742c.h(iN & 1048575, t9));
                    }
                    break;
                case 62:
                    if (r(i10, length, t9)) {
                        c2839l.f30725a.D(i10, A(iN & 1048575, t9));
                    }
                    break;
                case 63:
                    if (r(i10, length, t9)) {
                        c2839l.f30725a.u(i10, A(iN & 1048575, t9));
                    }
                    break;
                case 64:
                    if (r(i10, length, t9)) {
                        c2839l.f30725a.q(i10, A(iN & 1048575, t9));
                    }
                    break;
                case 65:
                    if (r(i10, length, t9)) {
                        c2839l.f30725a.s(i10, B(iN & 1048575, t9));
                    }
                    break;
                case 66:
                    if (r(i10, length, t9)) {
                        int iA = A(iN & 1048575, t9);
                        c2839l.f30725a.D(i10, (iA >> 31) ^ (iA << 1));
                    }
                    break;
                case 67:
                    if (r(i10, length, t9)) {
                        long jB = B(iN & 1048575, t9);
                        c2839l.f30725a.F(i10, (jB << 1) ^ (jB >> 63));
                    }
                    break;
                case 68:
                    if (r(i10, length, t9)) {
                        c2839l.b(i10, o0.f30742c.h(iN & 1048575, t9), n(length));
                    }
                    break;
            }
        }
        if (entry == null) {
            return;
        }
        abstractC2843p.j(entry);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003d  */
    @Override // androidx.datastore.preferences.protobuf.f0
    public final boolean i(AbstractC2849w abstractC2849w, AbstractC2849w abstractC2849w2) {
        int[] iArr = this.f30626a;
        int length = iArr.length;
        int i10 = 0;
        while (true) {
            boolean zL = true;
            if (i10 < length) {
                int iN = N(i10);
                long j10 = iN & 1048575;
                switch (M(iN)) {
                    case 0:
                        if (!j(abstractC2849w, abstractC2849w2, i10)) {
                            zL = false;
                        } else {
                            o0.e eVar = o0.f30742c;
                            if (Double.doubleToLongBits(eVar.d(j10, abstractC2849w)) != Double.doubleToLongBits(eVar.d(j10, abstractC2849w2))) {
                                zL = false;
                            }
                        }
                        break;
                    case 1:
                        if (!j(abstractC2849w, abstractC2849w2, i10)) {
                            zL = false;
                        } else {
                            o0.e eVar2 = o0.f30742c;
                            if (Float.floatToIntBits(eVar2.e(j10, abstractC2849w)) != Float.floatToIntBits(eVar2.e(j10, abstractC2849w2))) {
                                zL = false;
                            }
                        }
                        break;
                    case 2:
                        if (!j(abstractC2849w, abstractC2849w2, i10)) {
                            zL = false;
                        } else {
                            o0.e eVar3 = o0.f30742c;
                            if (eVar3.g(j10, abstractC2849w) != eVar3.g(j10, abstractC2849w2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 3:
                        if (!j(abstractC2849w, abstractC2849w2, i10)) {
                            zL = false;
                        } else {
                            o0.e eVar4 = o0.f30742c;
                            if (eVar4.g(j10, abstractC2849w) != eVar4.g(j10, abstractC2849w2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 4:
                        if (!j(abstractC2849w, abstractC2849w2, i10)) {
                            zL = false;
                        } else {
                            o0.e eVar5 = o0.f30742c;
                            if (eVar5.f(j10, abstractC2849w) != eVar5.f(j10, abstractC2849w2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 5:
                        if (!j(abstractC2849w, abstractC2849w2, i10)) {
                            zL = false;
                        } else {
                            o0.e eVar6 = o0.f30742c;
                            if (eVar6.g(j10, abstractC2849w) != eVar6.g(j10, abstractC2849w2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 6:
                        if (!j(abstractC2849w, abstractC2849w2, i10)) {
                            zL = false;
                        } else {
                            o0.e eVar7 = o0.f30742c;
                            if (eVar7.f(j10, abstractC2849w) != eVar7.f(j10, abstractC2849w2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 7:
                        if (!j(abstractC2849w, abstractC2849w2, i10)) {
                            zL = false;
                        } else {
                            o0.e eVar8 = o0.f30742c;
                            if (eVar8.c(j10, abstractC2849w) != eVar8.c(j10, abstractC2849w2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 8:
                        if (!j(abstractC2849w, abstractC2849w2, i10)) {
                            zL = false;
                        } else {
                            o0.e eVar9 = o0.f30742c;
                            if (!g0.l(eVar9.h(j10, abstractC2849w), eVar9.h(j10, abstractC2849w2))) {
                                zL = false;
                            }
                        }
                        break;
                    case 9:
                        if (!j(abstractC2849w, abstractC2849w2, i10)) {
                            zL = false;
                        } else {
                            o0.e eVar10 = o0.f30742c;
                            if (!g0.l(eVar10.h(j10, abstractC2849w), eVar10.h(j10, abstractC2849w2))) {
                                zL = false;
                            }
                        }
                        break;
                    case 10:
                        if (!j(abstractC2849w, abstractC2849w2, i10)) {
                            zL = false;
                        } else {
                            o0.e eVar11 = o0.f30742c;
                            if (!g0.l(eVar11.h(j10, abstractC2849w), eVar11.h(j10, abstractC2849w2))) {
                                zL = false;
                            }
                        }
                        break;
                    case 11:
                        if (!j(abstractC2849w, abstractC2849w2, i10)) {
                            zL = false;
                        } else {
                            o0.e eVar12 = o0.f30742c;
                            if (eVar12.f(j10, abstractC2849w) != eVar12.f(j10, abstractC2849w2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 12:
                        if (!j(abstractC2849w, abstractC2849w2, i10)) {
                            zL = false;
                        } else {
                            o0.e eVar13 = o0.f30742c;
                            if (eVar13.f(j10, abstractC2849w) != eVar13.f(j10, abstractC2849w2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 13:
                        if (!j(abstractC2849w, abstractC2849w2, i10)) {
                            zL = false;
                        } else {
                            o0.e eVar14 = o0.f30742c;
                            if (eVar14.f(j10, abstractC2849w) != eVar14.f(j10, abstractC2849w2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 14:
                        if (!j(abstractC2849w, abstractC2849w2, i10)) {
                            zL = false;
                        } else {
                            o0.e eVar15 = o0.f30742c;
                            if (eVar15.g(j10, abstractC2849w) != eVar15.g(j10, abstractC2849w2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 15:
                        if (!j(abstractC2849w, abstractC2849w2, i10)) {
                            zL = false;
                        } else {
                            o0.e eVar16 = o0.f30742c;
                            if (eVar16.f(j10, abstractC2849w) != eVar16.f(j10, abstractC2849w2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 16:
                        if (!j(abstractC2849w, abstractC2849w2, i10)) {
                            zL = false;
                        } else {
                            o0.e eVar17 = o0.f30742c;
                            if (eVar17.g(j10, abstractC2849w) != eVar17.g(j10, abstractC2849w2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 17:
                        if (!j(abstractC2849w, abstractC2849w2, i10)) {
                            zL = false;
                        } else {
                            o0.e eVar18 = o0.f30742c;
                            if (!g0.l(eVar18.h(j10, abstractC2849w), eVar18.h(j10, abstractC2849w2))) {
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
                        o0.e eVar19 = o0.f30742c;
                        zL = g0.l(eVar19.h(j10, abstractC2849w), eVar19.h(j10, abstractC2849w2));
                        break;
                    case 50:
                        o0.e eVar20 = o0.f30742c;
                        zL = g0.l(eVar20.h(j10, abstractC2849w), eVar20.h(j10, abstractC2849w2));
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
                        o0.e eVar21 = o0.f30742c;
                        if (eVar21.f(j11, abstractC2849w) != eVar21.f(j11, abstractC2849w2) || !g0.l(eVar21.h(j10, abstractC2849w), eVar21.h(j10, abstractC2849w2))) {
                            zL = false;
                        }
                        break;
                }
                if (zL) {
                    i10 += 3;
                }
            } else {
                l0<?, ?> l0Var = this.f30637m;
                if (l0Var.g(abstractC2849w).equals(l0Var.g(abstractC2849w2))) {
                    if (!this.f30631f) {
                        return true;
                    }
                    AbstractC2843p<?> abstractC2843p = this.f30638n;
                    return abstractC2843p.c(abstractC2849w).equals(abstractC2843p.c(abstractC2849w2));
                }
            }
        }
        return false;
    }

    public final boolean j(AbstractC2849w abstractC2849w, AbstractC2849w abstractC2849w2, int i10) {
        return o(i10, abstractC2849w) == o(i10, abstractC2849w2);
    }

    public final <UT, UB> UB k(Object obj, int i10, UB ub2, l0<UT, UB> l0Var, Object obj2) {
        C2851y.b bVarL;
        int i11 = this.f30626a[i10];
        Object objH = o0.f30742c.h(N(i10) & 1048575, obj);
        if (objH == null || (bVarL = l(i10)) == null) {
            return ub2;
        }
        L l = this.f30639o;
        K kC = l.c(objH);
        J.a<?, ?> aVarB = l.b(m(i10));
        Iterator it = kC.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            ((Integer) entry.getValue()).getClass();
            if (!bVarL.a()) {
                if (ub2 == null) {
                    ub2 = (UB) l0Var.f(obj2);
                }
                int iA = J.a(aVarB, entry.getKey(), entry.getValue());
                byte[] bArr = new byte[iA];
                Logger logger = AbstractC2838k.f30715b;
                AbstractC2838k.b bVar = new AbstractC2838k.b(bArr, iA);
                try {
                    J.b(bVar, aVarB, entry.getKey(), entry.getValue());
                    if (bVar.f30722e - bVar.f30723f != 0) {
                        throw new IllegalStateException("Did not write as much data as expected.");
                    }
                    l0Var.d(ub2, i11, new AbstractC2835h.f(bArr));
                    it.remove();
                } catch (IOException e10) {
                    throw new RuntimeException(e10);
                }
            }
        }
        return ub2;
    }

    public final C2851y.b l(int i10) {
        return (C2851y.b) this.f30627b[J3.J.b(i10, 3, 2, 1)];
    }

    public final Object m(int i10) {
        return this.f30627b[(i10 / 3) * 2];
    }

    public final f0 n(int i10) {
        int i11 = (i10 / 3) * 2;
        Object[] objArr = this.f30627b;
        f0 f0Var = (f0) objArr[i11];
        if (f0Var != null) {
            return f0Var;
        }
        f0<T> f0VarA = c0.f30647c.a((Class) objArr[i11 + 1]);
        objArr[i11] = f0VarA;
        return f0VarA;
    }

    public final boolean o(int i10, Object obj) {
        int i11 = this.f30626a[i10 + 2];
        long j10 = i11 & 1048575;
        if (j10 == 1048575) {
            int iN = N(i10);
            long j11 = iN & 1048575;
            switch (M(iN)) {
                case 0:
                    if (Double.doubleToRawLongBits(o0.f30742c.d(j11, obj)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(o0.f30742c.e(j11, obj)) == 0) {
                        return false;
                    }
                    break;
                case 2:
                    if (o0.f30742c.g(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (o0.f30742c.g(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (o0.f30742c.f(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (o0.f30742c.g(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 6:
                    if (o0.f30742c.f(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 7:
                    return o0.f30742c.c(j11, obj);
                case 8:
                    Object objH = o0.f30742c.h(j11, obj);
                    if (objH instanceof String) {
                        return !((String) objH).isEmpty();
                    }
                    if (objH instanceof AbstractC2835h) {
                        return !AbstractC2835h.f30667b.equals(objH);
                    }
                    throw new IllegalArgumentException();
                case 9:
                    if (o0.f30742c.h(j11, obj) == null) {
                        return false;
                    }
                    break;
                case 10:
                    return !AbstractC2835h.f30667b.equals(o0.f30742c.h(j11, obj));
                case 11:
                    if (o0.f30742c.f(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (o0.f30742c.f(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (o0.f30742c.f(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (o0.f30742c.g(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (o0.f30742c.f(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (o0.f30742c.g(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (o0.f30742c.h(j11, obj) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i11 >>> 20)) & o0.f30742c.f(j10, obj)) == 0) {
            return false;
        }
        return true;
    }

    public final boolean p(T t9, int i10, int i11, int i12, int i13) {
        if (i11 == 1048575) {
            return o(i10, t9);
        }
        return (i12 & i13) != 0;
    }

    public final boolean r(int i10, int i11, Object obj) {
        return o0.f30742c.f((long) (this.f30626a[i11 + 2] & 1048575), obj) == i10;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 21761. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final void s(androidx.datastore.preferences.protobuf.l0 r19, androidx.datastore.preferences.protobuf.AbstractC2843p r20, java.lang.Object r21, androidx.datastore.preferences.protobuf.C2837j r22, androidx.datastore.preferences.protobuf.C2842o r23) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 2176
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.U.s(androidx.datastore.preferences.protobuf.l0, androidx.datastore.preferences.protobuf.p, java.lang.Object, androidx.datastore.preferences.protobuf.j, androidx.datastore.preferences.protobuf.o):void");
    }

    public final void t(Object obj, int i10, Object obj2, C2842o c2842o, C2837j c2837j) throws IOException {
        long jN = N(i10) & 1048575;
        Object objH = o0.f30742c.h(jN, obj);
        L l = this.f30639o;
        if (objH == null) {
            objH = l.h();
            o0.o(jN, obj, objH);
        } else if (l.g(objH)) {
            K kH = l.h();
            l.a(kH, objH);
            o0.o(jN, obj, kH);
            objH = kH;
        }
        K kC = l.c(objH);
        J.a<?, ?> aVarB = l.b(obj2);
        c2837j.w(2);
        AbstractC2836i abstractC2836i = c2837j.f30710a;
        int iE = abstractC2836i.e(abstractC2836i.v());
        aVarB.getClass();
        Object objI = "";
        N2.g gVar = aVarB.f30618c;
        Object objI2 = gVar;
        while (true) {
            try {
                int iA = c2837j.a();
                if (iA == Integer.MAX_VALUE || abstractC2836i.c()) {
                    break;
                }
                if (iA == 1) {
                    objI = c2837j.i(aVarB.f30616a, null, null);
                } else if (iA != 2) {
                    try {
                        if (!c2837j.x()) {
                            throw new C2852z("Unable to parse map entry.");
                        }
                    } catch (C2852z.a unused) {
                        if (!c2837j.x()) {
                            throw new C2852z("Unable to parse map entry.");
                        }
                    }
                } else {
                    objI2 = c2837j.i(aVarB.f30617b, gVar.getClass(), c2842o);
                }
            } catch (Throwable th2) {
                abstractC2836i.d(iE);
                throw th2;
            }
        }
        kC.put(objI, objI2);
        abstractC2836i.d(iE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void u(Object obj, int i10, Object obj2) {
        if (o(i10, obj2)) {
            long jN = N(i10) & 1048575;
            Unsafe unsafe = f30625q;
            Object object = unsafe.getObject(obj2, jN);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f30626a[i10] + " is present but null: " + obj2);
            }
            f0 f0VarN = n(i10);
            if (!o(i10, obj)) {
                if (q(object)) {
                    Object objD = f0VarN.d();
                    f0VarN.a(objD, object);
                    unsafe.putObject(obj, jN, objD);
                } else {
                    unsafe.putObject(obj, jN, object);
                }
                I(i10, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jN);
            if (!q(object2)) {
                Object objD2 = f0VarN.d();
                f0VarN.a(objD2, object2);
                unsafe.putObject(obj, jN, objD2);
                object2 = objD2;
            }
            f0VarN.a(object2, object);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void v(Object obj, int i10, Object obj2) {
        int[] iArr = this.f30626a;
        int i11 = iArr[i10];
        if (r(i11, i10, obj2)) {
            long jN = N(i10) & 1048575;
            Unsafe unsafe = f30625q;
            Object object = unsafe.getObject(obj2, jN);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i10] + " is present but null: " + obj2);
            }
            f0 f0VarN = n(i10);
            if (!r(i11, i10, obj)) {
                if (q(object)) {
                    Object objD = f0VarN.d();
                    f0VarN.a(objD, object);
                    unsafe.putObject(obj, jN, objD);
                } else {
                    unsafe.putObject(obj, jN, object);
                }
                J(i11, i10, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jN);
            if (!q(object2)) {
                Object objD2 = f0VarN.d();
                f0VarN.a(objD2, object2);
                unsafe.putObject(obj, jN, objD2);
                object2 = objD2;
            }
            f0VarN.a(object2, object);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object w(int i10, Object obj) {
        f0 f0VarN = n(i10);
        long jN = N(i10) & 1048575;
        if (!o(i10, obj)) {
            return f0VarN.d();
        }
        Object object = f30625q.getObject(obj, jN);
        if (q(object)) {
            return object;
        }
        Object objD = f0VarN.d();
        if (object != null) {
            f0VarN.a(objD, object);
        }
        return objD;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object x(int i10, int i11, Object obj) {
        f0 f0VarN = n(i11);
        if (!r(i10, i11, obj)) {
            return f0VarN.d();
        }
        Object object = f30625q.getObject(obj, N(i11) & 1048575);
        if (q(object)) {
            return object;
        }
        Object objD = f0VarN.d();
        if (object != null) {
            f0VarN.a(objD, object);
        }
        return objD;
    }
}
