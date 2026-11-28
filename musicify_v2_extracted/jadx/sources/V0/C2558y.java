package V0;

import H.C1151a;

/* JADX INFO: renamed from: V0.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class C2558y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f23304b = F3.m.e(4278190080L);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f23305c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f23306d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f23307e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f23308f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final long f23309g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final long f23310h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final long f23311i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f23312j = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f23313a;

    /* JADX INFO: renamed from: V0.y$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static long a(float f10, float f11, float f12) {
            int i10 = C2558y.f23312j;
            W0.o oVar = W0.e.f24666e;
            if (0.0f > f10 || f10 > 360.0f || 0.0f > f11 || f11 > 1.0f || 0.0f > f12 || f12 > 1.0f) {
                Q.a("HSL (" + f10 + ", " + f11 + ", " + f12 + ") must be in range (0..360, 0..1, 0..1)");
            }
            return F3.m.b(b(0, f10, f11, f12), b(8, f10, f11, f12), b(4, f10, f11, f12), 1.0f, oVar);
        }

        public static float b(int i10, float f10, float f11, float f12) {
            float f13 = ((f10 / 30.0f) + i10) % 12.0f;
            return f12 - (Math.max(-1.0f, Math.min(f13 - 3, Math.min(9 - f13, 1.0f))) * (Math.min(f12, 1.0f - f12) * f11));
        }
    }

    static {
        F3.m.e(4282664004L);
        f23305c = F3.m.e(4287137928L);
        f23306d = F3.m.e(4291611852L);
        f23307e = F3.m.e(4294967295L);
        f23308f = F3.m.e(4294901760L);
        F3.m.e(4278255360L);
        f23309g = F3.m.e(4278190335L);
        F3.m.e(4294967040L);
        F3.m.e(4278255615L);
        F3.m.e(4294902015L);
        f23310h = F3.m.c(0);
        f23311i = F3.m.b(0.0f, 0.0f, 0.0f, 0.0f, W0.e.f24681u);
    }

    public /* synthetic */ C2558y(long j10) {
        this.f23313a = j10;
    }

    public static final long a(long j10, W0.c cVar) {
        W0.g gVarD;
        W0.c cVarF = f(j10);
        int i10 = cVarF.f24661c;
        int i11 = cVar.f24661c;
        if ((i10 | i11) < 0) {
            gVarD = W0.d.d(cVarF, cVar);
        } else {
            F.B<W0.g> b10 = W0.h.f24692a;
            int i12 = i10 | (i11 << 6);
            W0.g gVarB = b10.b(i12);
            if (gVarB == null) {
                gVarB = W0.d.d(cVarF, cVar);
                b10.i(i12, gVarB);
            }
            gVarD = gVarB;
        }
        return gVarD.a(j10);
    }

    public static long b(long j10, float f10) {
        return F3.m.b(h(j10), g(j10), e(j10), f10, f(j10));
    }

    public static final boolean c(long j10, long j11) {
        return j10 == j11;
    }

    public static final float d(long j10) {
        float fT;
        float f10;
        if ((63 & j10) == 0) {
            fT = (float) E1.M.t((j10 >>> 56) & 255);
            f10 = 255.0f;
        } else {
            fT = (float) E1.M.t((j10 >>> 6) & 1023);
            f10 = 1023.0f;
        }
        return fT / f10;
    }

    public static final float e(long j10) {
        int i10;
        int i11;
        int i12;
        if ((63 & j10) == 0) {
            return ((float) E1.M.t((j10 >>> 32) & 255)) / 255.0f;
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
                float fIntBitsToFloat = Float.intBitsToFloat(i15 + 1056964608) - H.f23181a;
                return i13 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i12 = 0;
            i11 = 0;
        }
        return Float.intBitsToFloat((i12 << 23) | (i13 << 16) | i11);
    }

    public static final W0.c f(long j10) {
        float[] fArr = W0.e.f24662a;
        return W0.e.f24684y[(int) (j10 & 63)];
    }

    public static final float g(long j10) {
        int i10;
        int i11;
        int i12;
        if ((63 & j10) == 0) {
            return ((float) E1.M.t((j10 >>> 40) & 255)) / 255.0f;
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
                float fIntBitsToFloat = Float.intBitsToFloat(i15 + 1056964608) - H.f23181a;
                return i13 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i12 = 0;
            i11 = 0;
        }
        return Float.intBitsToFloat((i12 << 23) | (i13 << 16) | i11);
    }

    public static final float h(long j10) {
        int i10;
        int i11;
        int i12;
        if ((63 & j10) == 0) {
            return ((float) E1.M.t((j10 >>> 48) & 255)) / 255.0f;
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
                float fIntBitsToFloat = Float.intBitsToFloat(i15 + 1056964608) - H.f23181a;
                return i13 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i12 = 0;
            i11 = 0;
        }
        return Float.intBitsToFloat((i12 << 23) | (i13 << 16) | i11);
    }

    public static String i(long j10) {
        StringBuilder sb2 = new StringBuilder("Color(");
        sb2.append(h(j10));
        sb2.append(", ");
        sb2.append(g(j10));
        sb2.append(", ");
        sb2.append(e(j10));
        sb2.append(", ");
        sb2.append(d(j10));
        sb2.append(", ");
        return C1151a.f(sb2, f(j10).f24659a, ')');
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2558y) {
            return this.f23313a == ((C2558y) obj).f23313a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f23313a);
    }

    public final String toString() {
        return i(this.f23313a);
    }
}
