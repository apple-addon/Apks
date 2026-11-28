package p438V0;

import ni.InterfaceC20884b;
import p089E1.C0953M;
import p108F.C1175B;
import p112F3.C1255m;
import p150H.C1787a;
import p458W0.AbstractC7368c;
import p458W0.C7369d;
import p458W0.C7370e;
import p458W0.C7372g;
import p458W0.C7373h;
import p458W0.C7380o;

/* JADX INFO: renamed from: V0.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C7017y {

    /* JADX INFO: renamed from: b */
    public static final long f23605b = C1255m.m2191e(4278190080L);

    /* JADX INFO: renamed from: c */
    public static final long f23606c;

    /* JADX INFO: renamed from: d */
    public static final long f23607d;

    /* JADX INFO: renamed from: e */
    public static final long f23608e;

    /* JADX INFO: renamed from: f */
    public static final long f23609f;

    /* JADX INFO: renamed from: g */
    public static final long f23610g;

    /* JADX INFO: renamed from: h */
    public static final long f23611h;

    /* JADX INFO: renamed from: i */
    public static final long f23612i;

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ int f23613j = 0;

    /* JADX INFO: renamed from: a */
    public final long f23614a;

    /* JADX INFO: renamed from: V0.y$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static long m9477a(float f10, float f11, float f12) {
            int i10 = C7017y.f23613j;
            C7380o c7380o = C7370e.f24988e;
            if (0.0f > f10 || f10 > 360.0f || 0.0f > f11 || f11 > 1.0f || 0.0f > f12 || f12 > 1.0f) {
                C6971Q.m9362a("HSL (" + f10 + ", " + f11 + ", " + f12 + ") must be in range (0..360, 0..1, 0..1)");
            }
            return C1255m.m2188b(m9478b(0, f10, f11, f12), m9478b(8, f10, f11, f12), m9478b(4, f10, f11, f12), 1.0f, c7380o);
        }

        /* JADX INFO: renamed from: b */
        public static float m9478b(int i10, float f10, float f11, float f12) {
            float f13 = ((f10 / 30.0f) + i10) % 12.0f;
            return f12 - (Math.max(-1.0f, Math.min(f13 - 3, Math.min(9 - f13, 1.0f))) * (Math.min(f12, 1.0f - f12) * f11));
        }
    }

    static {
        C1255m.m2191e(4282664004L);
        f23606c = C1255m.m2191e(4287137928L);
        f23607d = C1255m.m2191e(4291611852L);
        f23608e = C1255m.m2191e(4294967295L);
        f23609f = C1255m.m2191e(4294901760L);
        C1255m.m2191e(4278255360L);
        f23610g = C1255m.m2191e(4278190335L);
        C1255m.m2191e(4294967040L);
        C1255m.m2191e(4278255615L);
        C1255m.m2191e(4294902015L);
        f23611h = C1255m.m2189c(0);
        f23612i = C1255m.m2188b(0.0f, 0.0f, 0.0f, 0.0f, C7370e.f25004u);
    }

    public /* synthetic */ C7017y(long j10) {
        this.f23614a = j10;
    }

    /* JADX INFO: renamed from: a */
    public static final long m9468a(long j10, AbstractC7368c abstractC7368c) {
        C7372g c7372gM9821d;
        AbstractC7368c abstractC7368cM9473f = m9473f(j10);
        int i10 = abstractC7368cM9473f.f24983c;
        int i11 = abstractC7368c.f24983c;
        if ((i10 | i11) < 0) {
            c7372gM9821d = C7369d.m9821d(abstractC7368cM9473f, abstractC7368c);
        } else {
            C1175B<C7372g> c1175b = C7373h.f25016a;
            int i12 = i10 | (i11 << 6);
            C7372g c7372gM2118b = c1175b.m2118b(i12);
            if (c7372gM2118b == null) {
                c7372gM2118b = C7369d.m9821d(abstractC7368cM9473f, abstractC7368c);
                c1175b.m2002i(i12, c7372gM2118b);
            }
            c7372gM9821d = c7372gM2118b;
        }
        return c7372gM9821d.mo9829a(j10);
    }

    /* JADX INFO: renamed from: b */
    public static long m9469b(long j10, float f10) {
        return C1255m.m2188b(m9475h(j10), m9474g(j10), m9472e(j10), f10, m9473f(j10));
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m9470c(long j10, long j11) {
        return j10 == j11;
    }

    /* JADX INFO: renamed from: d */
    public static final float m9471d(long j10) {
        float fM1679t;
        float f10;
        if ((63 & j10) == 0) {
            fM1679t = (float) C0953M.m1679t((j10 >>> 56) & 255);
            f10 = 255.0f;
        } else {
            fM1679t = (float) C0953M.m1679t((j10 >>> 6) & 1023);
            f10 = 1023.0f;
        }
        return fM1679t / f10;
    }

    /* JADX INFO: renamed from: e */
    public static final float m9472e(long j10) {
        int i10;
        int i11;
        int i12;
        if ((63 & j10) == 0) {
            return ((float) C0953M.m1679t((j10 >>> 32) & 255)) / 255.0f;
        }
        short s10 = (short) ((j10 >>> 16) & 65535);
        int i13 = Short.MIN_VALUE & s10;
        int i14 = ((65535 & s10) >>> 10) & 31;
        int i15 = s10 & 1023;
        if (i14 != 0) {
            int i16 = i15 << 13;
            if (i14 == 31) {
                i10 = 255;
                if (i16 != 0) {
                    i16 |= 4194304;
                }
            } else {
                i10 = i14 + 112;
            }
            int i17 = i10;
            i11 = i16;
            i12 = i17;
        } else {
            if (i15 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i15 + 1056964608) - C6962H.f23480a;
                return i13 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i12 = 0;
            i11 = 0;
        }
        return Float.intBitsToFloat((i12 << 23) | (i13 << 16) | i11);
    }

    /* JADX INFO: renamed from: f */
    public static final AbstractC7368c m9473f(long j10) {
        float[] fArr = C7370e.f24984a;
        return C7370e.f25008y[(int) (j10 & 63)];
    }

    /* JADX INFO: renamed from: g */
    public static final float m9474g(long j10) {
        int i10;
        int i11;
        int i12;
        if ((63 & j10) == 0) {
            return ((float) C0953M.m1679t((j10 >>> 40) & 255)) / 255.0f;
        }
        short s10 = (short) ((j10 >>> 32) & 65535);
        int i13 = Short.MIN_VALUE & s10;
        int i14 = ((65535 & s10) >>> 10) & 31;
        int i15 = s10 & 1023;
        if (i14 != 0) {
            int i16 = i15 << 13;
            if (i14 == 31) {
                i10 = 255;
                if (i16 != 0) {
                    i16 |= 4194304;
                }
            } else {
                i10 = i14 + 112;
            }
            int i17 = i10;
            i11 = i16;
            i12 = i17;
        } else {
            if (i15 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i15 + 1056964608) - C6962H.f23480a;
                return i13 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i12 = 0;
            i11 = 0;
        }
        return Float.intBitsToFloat((i12 << 23) | (i13 << 16) | i11);
    }

    /* JADX INFO: renamed from: h */
    public static final float m9475h(long j10) {
        int i10;
        int i11;
        int i12;
        if ((63 & j10) == 0) {
            return ((float) C0953M.m1679t((j10 >>> 48) & 255)) / 255.0f;
        }
        short s10 = (short) ((j10 >>> 48) & 65535);
        int i13 = Short.MIN_VALUE & s10;
        int i14 = ((65535 & s10) >>> 10) & 31;
        int i15 = s10 & 1023;
        if (i14 != 0) {
            int i16 = i15 << 13;
            if (i14 == 31) {
                i10 = 255;
                if (i16 != 0) {
                    i16 |= 4194304;
                }
            } else {
                i10 = i14 + 112;
            }
            int i17 = i10;
            i11 = i16;
            i12 = i17;
        } else {
            if (i15 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i15 + 1056964608) - C6962H.f23480a;
                return i13 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i12 = 0;
            i11 = 0;
        }
        return Float.intBitsToFloat((i12 << 23) | (i13 << 16) | i11);
    }

    /* JADX INFO: renamed from: i */
    public static String m9476i(long j10) {
        StringBuilder sb2 = new StringBuilder("Color(");
        sb2.append(m9475h(j10));
        sb2.append(", ");
        sb2.append(m9474g(j10));
        sb2.append(", ");
        sb2.append(m9472e(j10));
        sb2.append(", ");
        sb2.append(m9471d(j10));
        sb2.append(", ");
        return C1787a.m3020f(sb2, m9473f(j10).f24981a, ')');
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C7017y) {
            return this.f23614a == ((C7017y) obj).f23614a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f23614a);
    }

    public final String toString() {
        return m9476i(this.f23614a);
    }
}
