package p112F3;

import android.os.Bundle;
import com.google.android.exoplayer2.C16311C;
import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p035Bd.C0354c;
import p174I3.C2213d0;
import p195J3.C2519q;
import p196J4.C2595L0;
import p289Ng.InterfaceC3996f;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p371Re.InterfaceC5193Q;
import p372Rf.AbstractC5423v;
import p438V0.C6966L;
import p438V0.C6971Q;
import p438V0.C7017y;
import p458W0.AbstractC7368c;
import p458W0.C7367b;
import p458W0.C7370e;
import p458W0.C7377l;
import p458W0.C7380o;

/* JADX INFO: renamed from: F3.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1255m implements InterfaceC3996f, InterfaceC5193Q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3768a;

    public /* synthetic */ C1255m(int i10) {
        this.f3768a = i10;
    }

    /* JADX INFO: renamed from: A */
    public static final long m2176A(long j10, long j11) {
        float f10;
        float f11;
        long jM9468a = C7017y.m9468a(j10, C7017y.m9473f(j11));
        float fM9471d = C7017y.m9471d(j11);
        float fM9471d2 = C7017y.m9471d(jM9468a);
        float f12 = 1.0f - fM9471d2;
        float f13 = (fM9471d * f12) + fM9471d2;
        float fM9475h = C7017y.m9475h(jM9468a);
        float fM9475h2 = C7017y.m9475h(j11);
        float f14 = 0.0f;
        if (f13 == 0.0f) {
            f10 = 0.0f;
        } else {
            f10 = (((fM9475h2 * fM9471d) * f12) + (fM9475h * fM9471d2)) / f13;
        }
        float fM9474g = C7017y.m9474g(jM9468a);
        float fM9474g2 = C7017y.m9474g(j11);
        if (f13 == 0.0f) {
            f11 = 0.0f;
        } else {
            f11 = (((fM9474g2 * fM9471d) * f12) + (fM9474g * fM9471d2)) / f13;
        }
        float fM9472e = C7017y.m9472e(jM9468a);
        float fM9472e2 = C7017y.m9472e(j11);
        if (f13 != 0.0f) {
            f14 = (((fM9472e2 * fM9471d) * f12) + (fM9472e * fM9471d2)) / f13;
        }
        return m2194h(f10, f11, f14, f13, C7017y.m9473f(j11));
    }

    /* JADX INFO: renamed from: B */
    public static Object m2177B(int i10) {
        if (i10 < 2 || i10 > 1073741824 || Integer.highestOneBit(i10) != i10) {
            throw new IllegalArgumentException(C2519q.m4020b(52, i10, "must be power of 2 between 2^1 and 2^30: "));
        }
        if (i10 <= 256) {
            return new byte[i10];
        }
        return i10 <= 65536 ? new short[i10] : new int[i10];
    }

    /* JADX INFO: renamed from: C */
    public static final long m2178C(long j10, long j11, float f10) {
        C7377l c7377l = C7370e.f25007x;
        long jM9468a = C7017y.m9468a(j10, c7377l);
        long jM9468a2 = C7017y.m9468a(j11, c7377l);
        float fM9471d = C7017y.m9471d(jM9468a);
        float fM9475h = C7017y.m9475h(jM9468a);
        float fM9474g = C7017y.m9474g(jM9468a);
        float fM9472e = C7017y.m9472e(jM9468a);
        float fM9471d2 = C7017y.m9471d(jM9468a2);
        float fM9475h2 = C7017y.m9475h(jM9468a2);
        float fM9474g2 = C7017y.m9474g(jM9468a2);
        float fM9472e2 = C7017y.m9472e(jM9468a2);
        if (f10 < 0.0f) {
            f10 = 0.0f;
        }
        if (f10 > 1.0f) {
            f10 = 1.0f;
        }
        return C7017y.m9468a(m2194h(C4303q.m6514m(fM9475h, fM9475h2, f10), C4303q.m6514m(fM9474g, fM9474g2, f10), C4303q.m6514m(fM9472e, fM9472e2, f10), C4303q.m6514m(fM9471d, fM9471d2, f10), c7377l), C7017y.m9473f(j11));
    }

    /* JADX INFO: renamed from: D */
    public static final float m2179D(long j10) {
        AbstractC7368c abstractC7368cM9473f = C7017y.m9473f(j10);
        if (!C7367b.m9808a(abstractC7368cM9473f.f24982b, C7367b.f24976a)) {
            C6971Q.m9362a("The specified color must be encoded in an RGB color space. The supplied color space is " + ((Object) C7367b.m9809b(abstractC7368cM9473f.f24982b)));
        }
        double dM9475h = C7017y.m9475h(j10);
        C2595L0 c2595l0 = ((C7380o) abstractC7368cM9473f).f25041p;
        double dMo8h = c2595l0.mo8h(dM9475h);
        float fMo8h = (float) ((c2595l0.mo8h(C7017y.m9472e(j10)) * 0.0722d) + (c2595l0.mo8h(C7017y.m9474g(j10)) * 0.7152d) + (dMo8h * 0.2126d));
        if (fMo8h < 0.0f) {
            fMo8h = 0.0f;
        }
        if (fMo8h > 1.0f) {
            return 1.0f;
        }
        return fMo8h;
    }

    /* JADX INFO: renamed from: E */
    public static int m2180E(int i10, int i11, int i12) {
        return (i10 & (~i12)) | (i11 & i12);
    }

    /* JADX INFO: renamed from: F */
    public static int m2181F(int i10) {
        return (i10 + 1) * (i10 < 32 ? 4 : 2);
    }

    /* JADX INFO: renamed from: G */
    public static final byte[] m2182G(InputStream inputStream) throws IOException {
        C19981l.m26525g(inputStream, "<this>");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(C16311C.ROLE_FLAG_EASY_TO_READ, inputStream.available()));
        byte[] bArr = new byte[C16311C.ROLE_FLAG_EASY_TO_READ];
        int i10 = inputStream.read(bArr);
        while (i10 >= 0) {
            byteArrayOutputStream.write(bArr, 0, i10);
            i10 = inputStream.read(bArr);
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        C19981l.m26524f(byteArray, "toByteArray(...)");
        return byteArray;
    }

    /* JADX INFO: renamed from: H */
    public static int m2183H(Object obj, Object obj2, int i10, Object obj3, int[] iArr, Object[] objArr, Object[] objArr2) {
        int iM571o = C0354c.m571o(obj);
        int i11 = iM571o & i10;
        int iM2185J = m2185J(i11, obj3);
        if (iM2185J != 0) {
            int i12 = ~i10;
            int i13 = iM571o & i12;
            int i14 = -1;
            while (true) {
                int i15 = iM2185J - 1;
                int i16 = iArr[i15];
                if ((i16 & i12) == i13 && C20236f0.m26736r(obj, objArr[i15]) && (objArr2 == null || C20236f0.m26736r(obj2, objArr2[i15]))) {
                    int i17 = i16 & i10;
                    if (i14 == -1) {
                        m2186K(i11, i17, obj3);
                        return i15;
                    }
                    iArr[i14] = m2180E(iArr[i14], i17, i10);
                    return i15;
                }
                int i18 = i16 & i10;
                if (i18 == 0) {
                    break;
                }
                i14 = i15;
                iM2185J = i18;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: I */
    public static final InterfaceC4280i m2184I(InterfaceC4280i interfaceC4280i, float f10, float f11) {
        return (f10 == 1.0f && f11 == 1.0f) ? interfaceC4280i : C6966L.m9338c(interfaceC4280i, f10, f11, 0.0f, 0.0f, null, false, 524284);
    }

    /* JADX INFO: renamed from: J */
    public static int m2185J(int i10, Object obj) {
        if (obj instanceof byte[]) {
            return ((byte[]) obj)[i10] & 255;
        }
        return obj instanceof short[] ? ((short[]) obj)[i10] & 65535 : ((int[]) obj)[i10];
    }

    /* JADX INFO: renamed from: K */
    public static void m2186K(int i10, int i11, Object obj) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i10] = (byte) i11;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i10] = (short) i11;
        } else {
            ((int[]) obj)[i10] = i11;
        }
    }

    /* JADX INFO: renamed from: L */
    public static final int m2187L(long j10) {
        float[] fArr = C7370e.f24984a;
        return (int) (C7017y.m9468a(j10, C7370e.f24988e) >>> 32);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0136  */
    /* JADX WARN: Code duplicated, block: B:103:0x0140  */
    /* JADX WARN: Code duplicated, block: B:108:0x0157  */
    /* JADX WARN: Code duplicated, block: B:112:0x015e  */
    /* JADX WARN: Code duplicated, block: B:115:0x016b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x016d  */
    /* JADX WARN: Code duplicated, block: B:117:0x0170  */
    /* JADX WARN: Code duplicated, block: B:119:0x0174  */
    /* JADX WARN: Code duplicated, block: B:120:0x0176 A[PHI: r2
      0x0176: PHI (r2v5 int) = (r2v2 int), (r2v4 int), (r2v0 int) binds: [B:127:0x018b, B:119:0x0174, B:115:0x016b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:121:0x0178 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:122:0x017a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:123:0x017c  */
    /* JADX WARN: Code duplicated, block: B:125:0x0184  */
    /* JADX WARN: Code duplicated, block: B:127:0x018b  */
    /* JADX WARN: Code duplicated, block: B:128:0x018d  */
    /* JADX WARN: Code duplicated, block: B:130:0x0193  */
    /* JADX WARN: Code duplicated, block: B:132:0x019c  */
    /* JADX WARN: Code duplicated, block: B:137:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:141:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:81:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:84:0x010b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x010d  */
    /* JADX WARN: Code duplicated, block: B:86:0x0110  */
    /* JADX WARN: Code duplicated, block: B:88:0x0113  */
    /* JADX WARN: Code duplicated, block: B:90:0x0117  */
    /* JADX WARN: Code duplicated, block: B:91:0x011b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x011d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x011f  */
    /* JADX WARN: Code duplicated, block: B:95:0x0128  */
    /* JADX WARN: Code duplicated, block: B:98:0x012e  */
    /* JADX WARN: Code duplicated, block: B:99:0x0130  */
    /* JADX INFO: renamed from: b */
    public static final long m2188b(float f10, float f11, float f12, float f13, AbstractC7368c abstractC7368c) {
        int i10;
        int i11;
        int i12;
        float fMo9812c;
        float fMo9811b;
        int iFloatToRawIntBits;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        float fMo9812c2;
        float fMo9811b2;
        int iFloatToRawIntBits2;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        float f14;
        int i28 = 31;
        if (abstractC7368c.mo9813d()) {
            float f15 = f13 < 0.0f ? 0.0f : f13;
            if (f15 > 1.0f) {
                f15 = 1.0f;
            }
            int i29 = ((int) ((f15 * 255.0f) + 0.5f)) << 24;
            float f16 = f10 < 0.0f ? 0.0f : f10;
            if (f16 > 1.0f) {
                f16 = 1.0f;
            }
            int i30 = i29 | (((int) ((f16 * 255.0f) + 0.5f)) << 16);
            float f17 = f11 < 0.0f ? 0.0f : f11;
            if (f17 > 1.0f) {
                f17 = 1.0f;
            }
            int i31 = i30 | (((int) ((f17 * 255.0f) + 0.5f)) << 8);
            f14 = f12 >= 0.0f ? f12 : 0.0f;
            long j10 = ((long) (i31 | ((int) (((f14 <= 1.0f ? f14 : 1.0f) * 255.0f) + 0.5f)))) << 32;
            int i32 = C7017y.f23613j;
            return j10;
        }
        int i33 = C7367b.f24980e;
        if (((int) (abstractC7368c.f24982b >> 32)) != 3) {
            C6971Q.m9362a("Color only works with ColorSpaces with 3 components");
        }
        int i34 = abstractC7368c.f24983c;
        if (i34 == -1) {
            C6971Q.m9362a("Unknown color space, please use a color space in ColorSpaces");
        }
        float fMo9812c3 = abstractC7368c.mo9812c(0);
        float fMo9811b3 = abstractC7368c.mo9811b(0);
        if (f10 >= fMo9812c3) {
            fMo9812c3 = f10;
        }
        if (fMo9812c3 <= fMo9811b3) {
            fMo9811b3 = fMo9812c3;
        }
        int iFloatToRawIntBits3 = Float.floatToRawIntBits(fMo9811b3);
        int i35 = iFloatToRawIntBits3 >>> 31;
        int i36 = (iFloatToRawIntBits3 >>> 23) & 255;
        int i37 = iFloatToRawIntBits3 & 8388607;
        if (i36 == 255) {
            i11 = i37 != 0 ? 512 : 0;
            i10 = 31;
        } else {
            i10 = i36 - 112;
            if (i10 >= 31) {
                i10 = 49;
                i11 = 0;
            } else {
                if (i10 > 0) {
                    int i38 = i37 >> 13;
                    if ((iFloatToRawIntBits3 & 4096) != 0) {
                        i12 = (((i10 << 10) | i38) + 1) | (i35 << 15);
                    } else {
                        i11 = i38;
                    }
                    short s10 = (short) i12;
                    fMo9812c = abstractC7368c.mo9812c(1);
                    fMo9811b = abstractC7368c.mo9811b(1);
                    if (f11 >= fMo9812c) {
                        fMo9812c = f11;
                    }
                    if (fMo9812c <= fMo9811b) {
                        fMo9811b = fMo9812c;
                    }
                    iFloatToRawIntBits = Float.floatToRawIntBits(fMo9811b);
                    i13 = iFloatToRawIntBits >>> 31;
                    i14 = (iFloatToRawIntBits >>> 23) & 255;
                    i15 = iFloatToRawIntBits & 8388607;
                    if (i14 == 255) {
                        if (i15 != 0) {
                            i18 = 512;
                        } else {
                            i18 = 0;
                        }
                        i16 = 31;
                    } else {
                        i16 = i14 - 112;
                        if (i16 >= 31) {
                            i16 = 49;
                            i18 = 0;
                        } else {
                            if (i16 <= 0) {
                                i17 = i15 >> 13;
                                if ((iFloatToRawIntBits & 4096) != 0) {
                                    i19 = (((i16 << 10) | i17) + 1) | (i13 << 15);
                                } else {
                                    i18 = i17;
                                }
                                short s11 = (short) i19;
                                fMo9812c2 = abstractC7368c.mo9812c(2);
                                fMo9811b2 = abstractC7368c.mo9811b(2);
                                if (f12 >= fMo9812c2) {
                                    fMo9812c2 = f12;
                                }
                                if (fMo9812c2 <= fMo9811b2) {
                                    fMo9811b2 = fMo9812c2;
                                }
                                iFloatToRawIntBits2 = Float.floatToRawIntBits(fMo9811b2);
                                i21 = iFloatToRawIntBits2 >>> 31;
                                i22 = (iFloatToRawIntBits2 >>> 23) & 255;
                                i23 = 8388607 & iFloatToRawIntBits2;
                                if (i22 == 255) {
                                    if (i23 != 0) {
                                        i25 = 512;
                                    } else {
                                        i25 = 0;
                                    }
                                    i26 = (i21 << 15) | (i28 << 10) | i25;
                                } else {
                                    i24 = i22 - 112;
                                    if (i24 >= 31) {
                                        i28 = 49;
                                    } else {
                                        if (i24 <= 0) {
                                            i25 = i23 >> 13;
                                            if ((iFloatToRawIntBits2 & 4096) != 0) {
                                                i26 = (((i24 << 10) | i25) + 1) | (i21 << 15);
                                            } else {
                                                i28 = i24;
                                            }
                                        } else if (i24 >= -10) {
                                            i27 = (i23 | 8388608) >> (1 - i24);
                                            if ((i27 & 4096) != 0) {
                                                i27 += C16311C.ROLE_FLAG_EASY_TO_READ;
                                            }
                                            i25 = i27 >> 13;
                                            i28 = 0;
                                        } else {
                                            i28 = 0;
                                        }
                                        i26 = (i21 << 15) | (i28 << 10) | i25;
                                    }
                                    i25 = 0;
                                    i26 = (i21 << 15) | (i28 << 10) | i25;
                                }
                                short s12 = (short) i26;
                                f14 = f13 >= 0.0f ? f13 : 0.0f;
                                long j11 = ((((long) ((int) (((f14 <= 1.0f ? f14 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | ((((long) s10) & 65535) << 48) | ((((long) s11) & 65535) << 32) | ((((long) s12) & 65535) << 16) | (((long) i34) & 63);
                                int i39 = C7017y.f23613j;
                                return j11;
                            }
                            if (i16 >= -10) {
                                i20 = (i15 | 8388608) >> (1 - i16);
                                if ((i20 & 4096) != 0) {
                                    i20 += C16311C.ROLE_FLAG_EASY_TO_READ;
                                }
                                i18 = i20 >> 13;
                            } else {
                                i18 = 0;
                            }
                            i16 = 0;
                        }
                    }
                    i19 = i18 | (i13 << 15) | (i16 << 10);
                    short s13 = (short) i19;
                    fMo9812c2 = abstractC7368c.mo9812c(2);
                    fMo9811b2 = abstractC7368c.mo9811b(2);
                    if (f12 >= fMo9812c2) {
                        fMo9812c2 = f12;
                    }
                    if (fMo9812c2 <= fMo9811b2) {
                        fMo9811b2 = fMo9812c2;
                    }
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(fMo9811b2);
                    i21 = iFloatToRawIntBits2 >>> 31;
                    i22 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i23 = 8388607 & iFloatToRawIntBits2;
                    if (i22 == 255) {
                        if (i23 != 0) {
                            i25 = 512;
                        } else {
                            i25 = 0;
                        }
                        i26 = (i21 << 15) | (i28 << 10) | i25;
                    } else {
                        i24 = i22 - 112;
                        if (i24 >= 31) {
                            i28 = 49;
                        } else {
                            if (i24 <= 0) {
                                i25 = i23 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    i26 = (((i24 << 10) | i25) + 1) | (i21 << 15);
                                } else {
                                    i28 = i24;
                                }
                            } else if (i24 >= -10) {
                                i27 = (i23 | 8388608) >> (1 - i24);
                                if ((i27 & 4096) != 0) {
                                    i27 += C16311C.ROLE_FLAG_EASY_TO_READ;
                                }
                                i25 = i27 >> 13;
                                i28 = 0;
                            } else {
                                i28 = 0;
                            }
                            i26 = (i21 << 15) | (i28 << 10) | i25;
                        }
                        i25 = 0;
                        i26 = (i21 << 15) | (i28 << 10) | i25;
                    }
                    short s14 = (short) i26;
                    if (f13 >= 0.0f) {
                    }
                    long j12 = ((((long) ((int) (((f14 <= 1.0f ? f14 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | ((((long) s10) & 65535) << 48) | ((((long) s13) & 65535) << 32) | ((((long) s14) & 65535) << 16) | (((long) i34) & 63);
                    int i310 = C7017y.f23613j;
                    return j12;
                }
                if (i10 >= -10) {
                    int i40 = (i37 | 8388608) >> (1 - i10);
                    if ((i40 & 4096) != 0) {
                        i40 += C16311C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i11 = i40 >> 13;
                } else {
                    i11 = 0;
                }
                i10 = 0;
            }
        }
        i12 = i11 | (i35 << 15) | (i10 << 10);
        short s15 = (short) i12;
        fMo9812c = abstractC7368c.mo9812c(1);
        fMo9811b = abstractC7368c.mo9811b(1);
        if (f11 >= fMo9812c) {
            fMo9812c = f11;
        }
        if (fMo9812c <= fMo9811b) {
            fMo9811b = fMo9812c;
        }
        iFloatToRawIntBits = Float.floatToRawIntBits(fMo9811b);
        i13 = iFloatToRawIntBits >>> 31;
        i14 = (iFloatToRawIntBits >>> 23) & 255;
        i15 = iFloatToRawIntBits & 8388607;
        if (i14 == 255) {
            if (i15 != 0) {
                i18 = 512;
            } else {
                i18 = 0;
            }
            i16 = 31;
        } else {
            i16 = i14 - 112;
            if (i16 >= 31) {
                i16 = 49;
                i18 = 0;
            } else {
                if (i16 <= 0) {
                    i17 = i15 >> 13;
                    if ((iFloatToRawIntBits & 4096) != 0) {
                        i19 = (((i16 << 10) | i17) + 1) | (i13 << 15);
                    } else {
                        i18 = i17;
                    }
                    short s16 = (short) i19;
                    fMo9812c2 = abstractC7368c.mo9812c(2);
                    fMo9811b2 = abstractC7368c.mo9811b(2);
                    if (f12 >= fMo9812c2) {
                        fMo9812c2 = f12;
                    }
                    if (fMo9812c2 <= fMo9811b2) {
                        fMo9811b2 = fMo9812c2;
                    }
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(fMo9811b2);
                    i21 = iFloatToRawIntBits2 >>> 31;
                    i22 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i23 = 8388607 & iFloatToRawIntBits2;
                    if (i22 == 255) {
                        if (i23 != 0) {
                            i25 = 512;
                        } else {
                            i25 = 0;
                        }
                        i26 = (i21 << 15) | (i28 << 10) | i25;
                    } else {
                        i24 = i22 - 112;
                        if (i24 >= 31) {
                            i28 = 49;
                        } else {
                            if (i24 <= 0) {
                                i25 = i23 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    i26 = (((i24 << 10) | i25) + 1) | (i21 << 15);
                                } else {
                                    i28 = i24;
                                }
                            } else if (i24 >= -10) {
                                i27 = (i23 | 8388608) >> (1 - i24);
                                if ((i27 & 4096) != 0) {
                                    i27 += C16311C.ROLE_FLAG_EASY_TO_READ;
                                }
                                i25 = i27 >> 13;
                                i28 = 0;
                            } else {
                                i28 = 0;
                            }
                            i26 = (i21 << 15) | (i28 << 10) | i25;
                        }
                        i25 = 0;
                        i26 = (i21 << 15) | (i28 << 10) | i25;
                    }
                    short s17 = (short) i26;
                    if (f13 >= 0.0f) {
                    }
                    long j13 = ((((long) ((int) (((f14 <= 1.0f ? f14 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | ((((long) s15) & 65535) << 48) | ((((long) s16) & 65535) << 32) | ((((long) s17) & 65535) << 16) | (((long) i34) & 63);
                    int i311 = C7017y.f23613j;
                    return j13;
                }
                if (i16 >= -10) {
                    i20 = (i15 | 8388608) >> (1 - i16);
                    if ((i20 & 4096) != 0) {
                        i20 += C16311C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i18 = i20 >> 13;
                } else {
                    i18 = 0;
                }
                i16 = 0;
            }
        }
        i19 = i18 | (i13 << 15) | (i16 << 10);
        short s18 = (short) i19;
        fMo9812c2 = abstractC7368c.mo9812c(2);
        fMo9811b2 = abstractC7368c.mo9811b(2);
        if (f12 >= fMo9812c2) {
            fMo9812c2 = f12;
        }
        if (fMo9812c2 <= fMo9811b2) {
            fMo9811b2 = fMo9812c2;
        }
        iFloatToRawIntBits2 = Float.floatToRawIntBits(fMo9811b2);
        i21 = iFloatToRawIntBits2 >>> 31;
        i22 = (iFloatToRawIntBits2 >>> 23) & 255;
        i23 = 8388607 & iFloatToRawIntBits2;
        if (i22 == 255) {
            if (i23 != 0) {
                i25 = 512;
            } else {
                i25 = 0;
            }
            i26 = (i21 << 15) | (i28 << 10) | i25;
        } else {
            i24 = i22 - 112;
            if (i24 >= 31) {
                i28 = 49;
            } else {
                if (i24 <= 0) {
                    i25 = i23 >> 13;
                    if ((iFloatToRawIntBits2 & 4096) != 0) {
                        i26 = (((i24 << 10) | i25) + 1) | (i21 << 15);
                    } else {
                        i28 = i24;
                    }
                } else if (i24 >= -10) {
                    i27 = (i23 | 8388608) >> (1 - i24);
                    if ((i27 & 4096) != 0) {
                        i27 += C16311C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i25 = i27 >> 13;
                    i28 = 0;
                } else {
                    i28 = 0;
                }
                i26 = (i21 << 15) | (i28 << 10) | i25;
            }
            i25 = 0;
            i26 = (i21 << 15) | (i28 << 10) | i25;
        }
        short s19 = (short) i26;
        if (f13 >= 0.0f) {
        }
        long j14 = ((((long) ((int) (((f14 <= 1.0f ? f14 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | ((((long) s15) & 65535) << 48) | ((((long) s18) & 65535) << 32) | ((((long) s19) & 65535) << 16) | (((long) i34) & 63);
        int i312 = C7017y.f23613j;
        return j14;
    }

    /* JADX INFO: renamed from: c */
    public static final long m2189c(int i10) {
        long j10 = ((long) i10) << 32;
        int i11 = C7017y.f23613j;
        return j10;
    }

    /* JADX INFO: renamed from: d */
    public static final long m2190d(int i10, int i11, int i12, int i13) {
        return m2189c(((i10 & 255) << 16) | ((i13 & 255) << 24) | ((i11 & 255) << 8) | (i12 & 255));
    }

    /* JADX INFO: renamed from: e */
    public static final long m2191e(long j10) {
        long j11 = j10 << 32;
        int i10 = C7017y.f23613j;
        return j11;
    }

    /* JADX INFO: renamed from: f */
    public static long m2192f(float f10, float f11, float f12, float f13, int i10) {
        if ((i10 & 8) != 0) {
            f13 = 1.0f;
        }
        return m2188b(f10, f11, f12, f13, C7370e.f24988e);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0092 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0094  */
    /* JADX WARN: Code duplicated, block: B:32:0x0096  */
    /* JADX WARN: Code duplicated, block: B:34:0x0099  */
    /* JADX WARN: Code duplicated, block: B:36:0x009d  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:65:0x0101  */
    /* JADX WARN: Code duplicated, block: B:66:0x0103  */
    /* JADX WARN: Code duplicated, block: B:68:0x0109  */
    /* JADX WARN: Code duplicated, block: B:70:0x0113  */
    /* JADX INFO: renamed from: h */
    public static final long m2194h(float f10, float f11, float f12, float f13, AbstractC7368c abstractC7368c) {
        int i10;
        int i11;
        int i12;
        int iFloatToRawIntBits;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int iFloatToRawIntBits2;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27 = 31;
        if (abstractC7368c.mo9813d()) {
            long j10 = ((long) ((((((int) ((f13 * 255.0f) + 0.5f)) << 24) | (((int) ((f10 * 255.0f) + 0.5f)) << 16)) | (((int) ((f11 * 255.0f) + 0.5f)) << 8)) | ((int) ((255.0f * f12) + 0.5f)))) << 32;
            int i28 = C7017y.f23613j;
            return j10;
        }
        int iFloatToRawIntBits3 = Float.floatToRawIntBits(f10);
        int i29 = iFloatToRawIntBits3 >>> 31;
        int i30 = (iFloatToRawIntBits3 >>> 23) & 255;
        int i31 = iFloatToRawIntBits3 & 8388607;
        int i32 = 0;
        if (i30 == 255) {
            i11 = i31 != 0 ? 512 : 0;
            i10 = 31;
        } else {
            i10 = i30 - 112;
            if (i10 >= 31) {
                i10 = 49;
                i11 = 0;
            } else {
                if (i10 > 0) {
                    int i33 = i31 >> 13;
                    if ((iFloatToRawIntBits3 & 4096) != 0) {
                        i12 = (((i10 << 10) | i33) + 1) | (i29 << 15);
                    } else {
                        i11 = i33;
                    }
                    short s10 = (short) i12;
                    iFloatToRawIntBits = Float.floatToRawIntBits(f11);
                    i13 = iFloatToRawIntBits >>> 31;
                    i14 = (iFloatToRawIntBits >>> 23) & 255;
                    i15 = iFloatToRawIntBits & 8388607;
                    if (i14 == 255) {
                        if (i15 != 0) {
                            i18 = 512;
                        } else {
                            i18 = 0;
                        }
                        i16 = 31;
                    } else {
                        i16 = i14 - 112;
                        if (i16 >= 31) {
                            i16 = 49;
                            i18 = 0;
                        } else {
                            if (i16 <= 0) {
                                i17 = i15 >> 13;
                                if ((iFloatToRawIntBits & 4096) != 0) {
                                    i19 = (((i16 << 10) | i17) + 1) | (i13 << 15);
                                } else {
                                    i18 = i17;
                                }
                                short s11 = (short) i19;
                                iFloatToRawIntBits2 = Float.floatToRawIntBits(f12);
                                i21 = iFloatToRawIntBits2 >>> 31;
                                i22 = (iFloatToRawIntBits2 >>> 23) & 255;
                                i23 = 8388607 & iFloatToRawIntBits2;
                                if (i22 == 255) {
                                    i32 = i23 == 0 ? 0 : 512;
                                } else {
                                    i24 = i22 - 112;
                                    if (i24 >= 31) {
                                        i27 = 49;
                                    } else {
                                        if (i24 <= 0) {
                                            i32 = i23 >> 13;
                                            if ((iFloatToRawIntBits2 & 4096) != 0) {
                                                i25 = (((i24 << 10) | i32) + 1) | (i21 << 15);
                                            } else {
                                                i27 = i24;
                                            }
                                            long jMax = ((((long) s10) & 65535) << 48) | ((((long) s11) & 65535) << 32) | ((((long) ((short) i25)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f13, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) abstractC7368c.f24983c) & 63);
                                            int i34 = C7017y.f23613j;
                                            return jMax;
                                        }
                                        if (i24 >= -10) {
                                            i26 = (i23 | 8388608) >> (1 - i24);
                                            if ((i26 & 4096) != 0) {
                                                i26 += C16311C.ROLE_FLAG_EASY_TO_READ;
                                            }
                                            i32 = i26 >> 13;
                                            i27 = 0;
                                        } else {
                                            i27 = 0;
                                        }
                                    }
                                }
                                i25 = (i27 << 10) | (i21 << 15) | i32;
                                long jMax2 = ((((long) s10) & 65535) << 48) | ((((long) s11) & 65535) << 32) | ((((long) ((short) i25)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f13, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) abstractC7368c.f24983c) & 63);
                                int i35 = C7017y.f23613j;
                                return jMax2;
                            }
                            if (i16 >= -10) {
                                i20 = (i15 | 8388608) >> (1 - i16);
                                if ((i20 & 4096) != 0) {
                                    i20 += C16311C.ROLE_FLAG_EASY_TO_READ;
                                }
                                i18 = i20 >> 13;
                                i16 = 0;
                            } else {
                                i18 = 0;
                                i16 = 0;
                            }
                        }
                    }
                    i19 = i18 | (i13 << 15) | (i16 << 10);
                    short s12 = (short) i19;
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(f12);
                    i21 = iFloatToRawIntBits2 >>> 31;
                    i22 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i23 = 8388607 & iFloatToRawIntBits2;
                    if (i22 == 255) {
                        i32 = i23 == 0 ? 0 : 512;
                    } else {
                        i24 = i22 - 112;
                        if (i24 >= 31) {
                            i27 = 49;
                        } else {
                            if (i24 <= 0) {
                                i32 = i23 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    i25 = (((i24 << 10) | i32) + 1) | (i21 << 15);
                                } else {
                                    i27 = i24;
                                }
                                long jMax3 = ((((long) s10) & 65535) << 48) | ((((long) s12) & 65535) << 32) | ((((long) ((short) i25)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f13, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) abstractC7368c.f24983c) & 63);
                                int i36 = C7017y.f23613j;
                                return jMax3;
                            }
                            if (i24 >= -10) {
                                i26 = (i23 | 8388608) >> (1 - i24);
                                if ((i26 & 4096) != 0) {
                                    i26 += C16311C.ROLE_FLAG_EASY_TO_READ;
                                }
                                i32 = i26 >> 13;
                                i27 = 0;
                            } else {
                                i27 = 0;
                            }
                        }
                    }
                    i25 = (i27 << 10) | (i21 << 15) | i32;
                    long jMax4 = ((((long) s10) & 65535) << 48) | ((((long) s12) & 65535) << 32) | ((((long) ((short) i25)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f13, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) abstractC7368c.f24983c) & 63);
                    int i37 = C7017y.f23613j;
                    return jMax4;
                }
                if (i10 >= -10) {
                    int i38 = (i31 | 8388608) >> (1 - i10);
                    if ((i38 & 4096) != 0) {
                        i38 += C16311C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i11 = i38 >> 13;
                    i10 = 0;
                } else {
                    i11 = 0;
                    i10 = 0;
                }
            }
        }
        i12 = i11 | (i29 << 15) | (i10 << 10);
        short s13 = (short) i12;
        iFloatToRawIntBits = Float.floatToRawIntBits(f11);
        i13 = iFloatToRawIntBits >>> 31;
        i14 = (iFloatToRawIntBits >>> 23) & 255;
        i15 = iFloatToRawIntBits & 8388607;
        if (i14 == 255) {
            if (i15 != 0) {
                i18 = 512;
            } else {
                i18 = 0;
            }
            i16 = 31;
        } else {
            i16 = i14 - 112;
            if (i16 >= 31) {
                i16 = 49;
                i18 = 0;
            } else {
                if (i16 <= 0) {
                    i17 = i15 >> 13;
                    if ((iFloatToRawIntBits & 4096) != 0) {
                        i19 = (((i16 << 10) | i17) + 1) | (i13 << 15);
                    } else {
                        i18 = i17;
                    }
                    short s14 = (short) i19;
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(f12);
                    i21 = iFloatToRawIntBits2 >>> 31;
                    i22 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i23 = 8388607 & iFloatToRawIntBits2;
                    if (i22 == 255) {
                        i32 = i23 == 0 ? 0 : 512;
                    } else {
                        i24 = i22 - 112;
                        if (i24 >= 31) {
                            i27 = 49;
                        } else {
                            if (i24 <= 0) {
                                i32 = i23 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    i25 = (((i24 << 10) | i32) + 1) | (i21 << 15);
                                } else {
                                    i27 = i24;
                                }
                                long jMax5 = ((((long) s13) & 65535) << 48) | ((((long) s14) & 65535) << 32) | ((((long) ((short) i25)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f13, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) abstractC7368c.f24983c) & 63);
                                int i39 = C7017y.f23613j;
                                return jMax5;
                            }
                            if (i24 >= -10) {
                                i26 = (i23 | 8388608) >> (1 - i24);
                                if ((i26 & 4096) != 0) {
                                    i26 += C16311C.ROLE_FLAG_EASY_TO_READ;
                                }
                                i32 = i26 >> 13;
                                i27 = 0;
                            } else {
                                i27 = 0;
                            }
                        }
                    }
                    i25 = (i27 << 10) | (i21 << 15) | i32;
                    long jMax6 = ((((long) s13) & 65535) << 48) | ((((long) s14) & 65535) << 32) | ((((long) ((short) i25)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f13, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) abstractC7368c.f24983c) & 63);
                    int i310 = C7017y.f23613j;
                    return jMax6;
                }
                if (i16 >= -10) {
                    i20 = (i15 | 8388608) >> (1 - i16);
                    if ((i20 & 4096) != 0) {
                        i20 += C16311C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i18 = i20 >> 13;
                    i16 = 0;
                } else {
                    i18 = 0;
                    i16 = 0;
                }
            }
        }
        i19 = i18 | (i13 << 15) | (i16 << 10);
        short s15 = (short) i19;
        iFloatToRawIntBits2 = Float.floatToRawIntBits(f12);
        i21 = iFloatToRawIntBits2 >>> 31;
        i22 = (iFloatToRawIntBits2 >>> 23) & 255;
        i23 = 8388607 & iFloatToRawIntBits2;
        if (i22 == 255) {
            i32 = i23 == 0 ? 0 : 512;
        } else {
            i24 = i22 - 112;
            if (i24 >= 31) {
                i27 = 49;
            } else {
                if (i24 <= 0) {
                    i32 = i23 >> 13;
                    if ((iFloatToRawIntBits2 & 4096) != 0) {
                        i25 = (((i24 << 10) | i32) + 1) | (i21 << 15);
                    } else {
                        i27 = i24;
                    }
                    long jMax7 = ((((long) s13) & 65535) << 48) | ((((long) s15) & 65535) << 32) | ((((long) ((short) i25)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f13, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) abstractC7368c.f24983c) & 63);
                    int i311 = C7017y.f23613j;
                    return jMax7;
                }
                if (i24 >= -10) {
                    i26 = (i23 | 8388608) >> (1 - i24);
                    if ((i26 & 4096) != 0) {
                        i26 += C16311C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i32 = i26 >> 13;
                    i27 = 0;
                } else {
                    i27 = 0;
                }
            }
        }
        i25 = (i27 << 10) | (i21 << 15) | i32;
        long jMax8 = ((((long) s13) & 65535) << 48) | ((((long) s15) & 65535) << 32) | ((((long) ((short) i25)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f13, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) abstractC7368c.f24983c) & 63);
        int i312 = C7017y.f23613j;
        return jMax8;
    }

    /* JADX INFO: renamed from: i */
    public static final ArrayList m2195i(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            AbstractC5423v abstractC5423v = (AbstractC5423v) it.next();
            Bundle bundle = new Bundle();
            bundle.putInt("event_type", abstractC5423v.mo8048a());
            bundle.putLong("event_timestamp", abstractC5423v.mo8049b());
            arrayList2.add(bundle);
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: j */
    public static String m2196j(int i10, int i11, String str) {
        if (i10 < 0) {
            return C0354c.m567k("%s (%s) must not be negative", str, Integer.valueOf(i10));
        }
        if (i11 >= 0) {
            return C0354c.m567k("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i10), Integer.valueOf(i11));
        }
        throw new IllegalArgumentException(C2519q.m4020b(26, i11, "negative size: "));
    }

    /* JADX INFO: renamed from: k */
    public static void m2197k(int i10, String str, boolean z10) {
        if (!z10) {
            throw new IllegalArgumentException(C0354c.m567k(str, Integer.valueOf(i10)));
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m2198l(String str, int i10, int i11, boolean z10) {
        if (!z10) {
            throw new IllegalArgumentException(C0354c.m567k(str, Integer.valueOf(i10), Integer.valueOf(i11)));
        }
    }

    /* JADX INFO: renamed from: m */
    public static void m2199m(String str, boolean z10) {
        if (!z10) {
            throw new IllegalArgumentException(String.valueOf(str));
        }
    }

    /* JADX INFO: renamed from: n */
    public static void m2200n(boolean z10) {
        if (!z10) {
            throw new IllegalArgumentException();
        }
    }

    /* JADX INFO: renamed from: o */
    public static void m2201o(boolean z10, String str, long j10) {
        if (!z10) {
            throw new IllegalArgumentException(C0354c.m567k(str, Long.valueOf(j10)));
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m2202p(boolean z10, String str, long j10, long j11) {
        if (!z10) {
            throw new IllegalArgumentException(C0354c.m567k(str, Long.valueOf(j10), Long.valueOf(j11)));
        }
    }

    /* JADX INFO: renamed from: q */
    public static void m2203q(boolean z10, String str, Comparable comparable) {
        if (!z10) {
            throw new IllegalArgumentException(C0354c.m567k(str, comparable));
        }
    }

    /* JADX INFO: renamed from: r */
    public static void m2204r(boolean z10, String str, Object obj, Comparable comparable) {
        if (!z10) {
            throw new IllegalArgumentException(C0354c.m567k(str, obj, comparable));
        }
    }

    /* JADX INFO: renamed from: s */
    public static void m2205s(int i10, int i11) {
        String strM567k;
        if (i10 < 0 || i10 >= i11) {
            if (i10 < 0) {
                strM567k = C0354c.m567k("%s (%s) must not be negative", "index", Integer.valueOf(i10));
            } else {
                if (i11 < 0) {
                    throw new IllegalArgumentException(C2519q.m4020b(26, i11, "negative size: "));
                }
                strM567k = C0354c.m567k("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i10), Integer.valueOf(i11));
            }
            throw new IndexOutOfBoundsException(strM567k);
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m2206t(C2213d0 c2213d0) {
        c2213d0.getClass();
    }

    /* JADX INFO: renamed from: u */
    public static void m2207u(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m2208v(int i10, int i11) {
        if (i10 < 0 || i10 > i11) {
            throw new IndexOutOfBoundsException(m2196j(i10, i11, "index"));
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m2209w(int i10, int i11, int i12) {
        String strM2196j;
        if (i10 < 0 || i11 < i10 || i11 > i12) {
            if (i10 < 0 || i10 > i12) {
                strM2196j = m2196j(i10, i12, "start index");
            } else {
                strM2196j = (i11 < 0 || i11 > i12) ? m2196j(i11, i12, "end index") : C0354c.m567k("end index (%s) must not be less than start index (%s)", Integer.valueOf(i11), Integer.valueOf(i10));
            }
            throw new IndexOutOfBoundsException(strM2196j);
        }
    }

    /* JADX INFO: renamed from: x */
    public static void m2210x(String str, boolean z10) {
        if (!z10) {
            throw new IllegalStateException(String.valueOf(str));
        }
    }

    /* JADX INFO: renamed from: y */
    public static void m2211y(boolean z10) {
        if (!z10) {
            throw new IllegalStateException();
        }
    }

    /* JADX INFO: renamed from: z */
    public static void m2212z(InterfaceC1248f interfaceC1248f) {
        if (interfaceC1248f != null) {
            try {
                interfaceC1248f.close();
            } catch (IOException unused) {
            }
        }
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        switch (this.f3768a) {
            case 2:
                return Integer.valueOf((int) ((InterfaceC17012L4) C16991I4.f54898b.get()).mo20890D());
            default:
                return Integer.valueOf((int) ((InterfaceC17012L4) C16991I4.f54898b.get()).mo20931j());
        }
    }
}
