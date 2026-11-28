package com.apple.android.music.utils;

import android.graphics.Color;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final F f51085a = new F();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f51086a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b f51087b;

        public a(b bVar, b bVar2) {
            this.f51086a = bVar;
            this.f51087b = bVar2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.l.c(this.f51086a, aVar.f51086a) && kotlin.jvm.internal.l.c(this.f51087b, aVar.f51087b);
        }

        public final int hashCode() {
            int iHashCode = this.f51086a.hashCode() * 31;
            b bVar = this.f51087b;
            return iHashCode + (bVar == null ? 0 : bVar.hashCode());
        }

        public final String toString() {
            return "ColorAdjustmentResult(original=" + this.f51086a + ", adjusted=" + this.f51087b + ")";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f51088a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final e f51089b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final c f51090c;

        public b(String str, e eVar, c cVar) {
            this.f51088a = str;
            this.f51089b = eVar;
            this.f51090c = cVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return kotlin.jvm.internal.l.c(this.f51088a, bVar.f51088a) && kotlin.jvm.internal.l.c(this.f51089b, bVar.f51089b) && kotlin.jvm.internal.l.c(this.f51090c, bVar.f51090c);
        }

        public final int hashCode() {
            return this.f51090c.hashCode() + ((this.f51089b.hashCode() + (this.f51088a.hashCode() * 31)) * 31);
        }

        public final String toString() {
            return "ColorData(hex=" + this.f51088a + ", rgb=" + this.f51089b + ", hcl=" + this.f51090c + ")";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f51091a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f51092b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f51093c;

        public c(float f10, float f11, float f12) {
            this.f51091a = f10;
            this.f51092b = f11;
            this.f51093c = f12;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Float.compare(this.f51091a, cVar.f51091a) == 0 && Float.compare(this.f51092b, cVar.f51092b) == 0 && Float.compare(this.f51093c, cVar.f51093c) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f51093c) + F9.g.b(this.f51092b, Float.hashCode(this.f51091a) * 31, 31);
        }

        public final String toString() {
            return "HCL(h=" + this.f51091a + ", c=" + this.f51092b + ", l=" + this.f51093c + ")";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f51094a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f51095b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f51096c;

        public d(float f10, float f11, float f12) {
            this.f51094a = f10;
            this.f51095b = f11;
            this.f51096c = f12;
        }

        public static d a(d dVar) {
            return new d(dVar.f51094a, dVar.f51095b, dVar.f51096c);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return Float.compare(this.f51094a, dVar.f51094a) == 0 && Float.compare(this.f51095b, dVar.f51095b) == 0 && Float.compare(this.f51096c, dVar.f51096c) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f51096c) + F9.g.b(this.f51095b, Float.hashCode(this.f51094a) * 31, 31);
        }

        public final String toString() {
            return "Oklch(l=" + this.f51094a + ", c=" + this.f51095b + ", h=" + this.f51096c + ")";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f51097a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f51098b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f51099c;

        public e(int i10, int i11, int i12) {
            this.f51097a = i10;
            this.f51098b = i11;
            this.f51099c = i12;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return this.f51097a == eVar.f51097a && this.f51098b == eVar.f51098b && this.f51099c == eVar.f51099c;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f51099c) + I.W.a(this.f51098b, Integer.hashCode(this.f51097a) * 31, 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("RGB(r=");
            sb2.append(this.f51097a);
            sb2.append(", g=");
            sb2.append(this.f51098b);
            sb2.append(", b=");
            return G8.m.b(this.f51099c, ")", sb2);
        }
    }

    static {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        AppleMusicApplication.a.a().getColor(R.color.gray_7b);
    }

    public static int a(int i10, int i11, boolean z10) {
        float f10 = ((i11 >> 24) & 255) / 255.0f;
        F f11 = f51085a;
        if (!z10) {
            f11.getClass();
            return l(f10, i10, i11);
        }
        f11.getClass();
        float fRed = Color.red(i10) / 255.0f;
        float fGreen = Color.green(i10) / 255.0f;
        float fBlue = Color.blue(i10) / 255.0f;
        int iAlpha = Color.alpha(i10);
        float fRed2 = (Color.red(i11) / 255.0f) * f10;
        float fGreen2 = (Color.green(i11) / 255.0f) * f10;
        float fBlue2 = (Color.blue(i11) / 255.0f) * f10;
        float f12 = 255;
        return Color.argb(iAlpha, (int) (Math.min(1.0f, fRed + fRed2) * f12), (int) (Math.min(1.0f, fGreen + fGreen2) * f12), (int) (Math.min(1.0f, fBlue + fBlue2) * f12));
    }

    public static float b(int i10) {
        float[] fArr = {n(Color.red(i10)), n(Color.green(i10)), n(Color.blue(i10))};
        return (fArr[2] * 0.060609758f) + (fArr[1] * 0.71689504f) + (fArr[0] * 0.2224952f);
    }

    public static float c(int i10) {
        int iRed = Color.red(i10);
        return ((Color.blue(i10) * 144) + ((Color.green(i10) * 587) + (iRed * BR.needsInputCode))) / 1000.0f;
    }

    public static float d(int i10, int i11) {
        int iRed = Color.red(i10);
        int iGreen = Color.green(i10);
        int iBlue = Color.blue(i10);
        int iRed2 = Color.red(i11);
        int iGreen2 = Color.green(i11);
        int iBlue2 = Color.blue(i11);
        return (Math.max(iBlue, iBlue2) - Math.min(iBlue, iBlue2)) + (Math.max(iGreen, iGreen2) - Math.min(iGreen, iGreen2)) + (Math.max(iRed, iRed2) - Math.min(iRed, iRed2));
    }

    public static final int e(float f10, int i10) {
        return Color.argb((int) Math.min(Color.alpha(i10) * f10, 255.0f), Color.red(i10), Color.green(i10), Color.blue(i10));
    }

    public static final int f(float f10, int i10) {
        int iRed = Color.red(-16777216) - Color.red(i10);
        int iGreen = Color.green(-16777216) - Color.green(i10);
        int iBlue = Color.blue(-16777216) - Color.blue(i10);
        return Color.argb((int) (((Color.alpha(-16777216) - Color.alpha(i10)) * f10) + Color.alpha(i10)), (int) ((iRed * f10) + Color.red(i10)), (int) ((iGreen * f10) + Color.green(i10)), (int) ((iBlue * f10) + Color.blue(i10)));
    }

    public static final String g(int i10) {
        return String.format("%08X", Arrays.copyOf(new Object[]{Integer.valueOf(i10)}, 1));
    }

    public static boolean h(String str) {
        return p272n2.a.e(o(str)) < 0.18000000715255737d;
    }

    public static final boolean i(int i10) {
        f51085a.getClass();
        return ((int) Math.abs(c(i10) - c(-1))) + ((int) d(i10, -1)) >= ((int) Math.abs(c(i10) - c(-16777216))) + ((int) d(i10, -16777216));
    }

    public static final String j(long j10) {
        return String.format("%06X", Arrays.copyOf(new Object[]{Long.valueOf(j10 & 16777215)}, 1));
    }

    public static e k(d dVar) {
        double d10 = (dVar.f51096c * 3.1415927f) / 180.0f;
        float fCos = dVar.f51095b * ((float) Math.cos(d10));
        float fSin = dVar.f51095b * ((float) Math.sin(d10));
        float f10 = dVar.f51094a;
        float f11 = (0.21580376f * fSin) + (0.39633778f * fCos) + f10;
        float f12 = (f10 - (0.105561346f * fCos)) - (0.06385417f * fSin);
        float f13 = (f10 - (fCos * 0.08948418f)) - (fSin * 1.2914855f);
        float f14 = f11 * f11 * f11;
        float f15 = f12 * f12 * f12;
        float f16 = f13 * f13 * f13;
        float f17 = (0.23096994f * f16) + ((4.0767417f * f14) - (3.3077116f * f15));
        float f18 = ((2.6097574f * f15) + ((-1.268438f) * f14)) - (0.34131938f * f16);
        float f19 = (f16 * 1.7076147f) + ((f14 * (-0.0041960864f)) - (f15 * 0.7034186f));
        float f20 = 255;
        return new e(p347qi.a.b(Math.min(Math.max(0.0f, f17 <= 0.0031308f ? f17 * 12.92f : (((float) Math.pow(f17, 0.41666666f)) * 1.055f) - 0.055f), 1.0f) * f20), p347qi.a.b(Math.min(Math.max(0.0f, f18 <= 0.0031308f ? f18 * 12.92f : (((float) Math.pow(f18, 0.41666666f)) * 1.055f) - 0.055f), 1.0f) * f20), p347qi.a.b(Math.min(Math.max(0.0f, f19 <= 0.0031308f ? f19 * 12.92f : (((float) Math.pow(f19, 0.41666666f)) * 1.055f) - 0.055f), 1.0f) * f20));
    }

    public static final int l(float f10, int i10, int i11) {
        float fRed = Color.red(i10) / 255.0f;
        float fGreen = Color.green(i10) / 255.0f;
        float fBlue = Color.blue(i10) / 255.0f;
        float f11 = 255;
        return Color.argb(Color.alpha(i10), p425ui.j.h(p347qi.a.b(Math.max(0.0f, (fRed + ((Color.red(i11) / 255.0f) * f10)) - f10) * f11), 0, 255), p425ui.j.h(p347qi.a.b(Math.max(0.0f, (fGreen + ((Color.green(i11) / 255.0f) * f10)) - f10) * f11), 0, 255), p425ui.j.h(p347qi.a.b(Math.max(0.0f, (fBlue + ((Color.blue(i11) / 255.0f) * f10)) - f10) * f11), 0, 255));
    }

    public static d m(e eVar) {
        f51085a.getClass();
        float fN = n(eVar.f51097a);
        float fN2 = n(eVar.f51098b);
        float fN3 = n(eVar.f51099c);
        float f10 = (0.051445995f * fN3) + (0.53633255f * fN2) + (0.41222146f * fN);
        float f11 = (0.10739696f * fN3) + (0.6806995f * fN2) + (0.2119035f * fN);
        float f12 = (fN3 * 0.6299787f) + (fN2 * 0.28171885f) + (fN * 0.08830246f);
        float fD = Mf.e.d(f10);
        float fD2 = Mf.e.d(f11);
        float fD3 = Mf.e.d(f12);
        float f13 = ((0.7936178f * fD2) + (0.21045426f * fD)) - (0.004072047f * fD3);
        float f14 = (0.4505937f * fD3) + ((1.9779985f * fD) - (2.4285922f * fD2));
        float f15 = ((fD2 * 0.78277177f) + (fD * 0.025904037f)) - (fD3 * 0.80867577f);
        float fSqrt = (float) Math.sqrt((f15 * f15) + (f14 * f14));
        float fAtan2 = (((float) Math.atan2(f15, f14)) * 180.0f) / 3.1415927f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        }
        return new d(f13, fSqrt, fAtan2);
    }

    public static float n(int i10) {
        float f10 = i10 / 255.0f;
        return f10 <= 0.04045f ? f10 / 12.92f : (float) Math.pow((f10 + 0.055f) / 1.055f, 2.4f);
    }

    public static final int o(String str) {
        f51085a.getClass();
        if (str == null) {
            return -1;
        }
        if (!Gj.w.E(str, "#", false)) {
            str = "#".concat(str);
        }
        try {
            return Color.parseColor(str);
        } catch (IllegalArgumentException unused) {
            return -1;
        }
    }
}
