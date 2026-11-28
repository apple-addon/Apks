package com.apple.android.music.utils;

import android.graphics.Color;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import java.util.Arrays;
import kotlin.jvm.internal.C19981l;
import p118F9.C1361g;
import p138G8.C1592m;
import p149Gj.C1732w;
import p170I.C2084W;
import p268Mf.C3725e;
import p771n2.C20727a;
import p837qi.C22829a;
import p902ui.C23539j;

/* JADX INFO: renamed from: com.apple.android.music.utils.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15493F {

    /* JADX INFO: renamed from: a */
    public static final C15493F f52463a = new C15493F();

    /* JADX INFO: renamed from: com.apple.android.music.utils.F$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final b f52464a;

        /* JADX INFO: renamed from: b */
        public final b f52465b;

        public a(b bVar, b bVar2) {
            this.f52464a = bVar;
            this.f52465b = bVar2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C19981l.m26521c(this.f52464a, aVar.f52464a) && C19981l.m26521c(this.f52465b, aVar.f52465b);
        }

        public final int hashCode() {
            int iHashCode = this.f52464a.hashCode() * 31;
            b bVar = this.f52465b;
            return iHashCode + (bVar == null ? 0 : bVar.hashCode());
        }

        public final String toString() {
            return "ColorAdjustmentResult(original=" + this.f52464a + ", adjusted=" + this.f52465b + ")";
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.F$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final String f52466a;

        /* JADX INFO: renamed from: b */
        public final e f52467b;

        /* JADX INFO: renamed from: c */
        public final c f52468c;

        public b(String str, e eVar, c cVar) {
            this.f52466a = str;
            this.f52467b = eVar;
            this.f52468c = cVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return C19981l.m26521c(this.f52466a, bVar.f52466a) && C19981l.m26521c(this.f52467b, bVar.f52467b) && C19981l.m26521c(this.f52468c, bVar.f52468c);
        }

        public final int hashCode() {
            return this.f52468c.hashCode() + ((this.f52467b.hashCode() + (this.f52466a.hashCode() * 31)) * 31);
        }

        public final String toString() {
            return "ColorData(hex=" + this.f52466a + ", rgb=" + this.f52467b + ", hcl=" + this.f52468c + ")";
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.F$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final float f52469a;

        /* JADX INFO: renamed from: b */
        public final float f52470b;

        /* JADX INFO: renamed from: c */
        public final float f52471c;

        public c(float f10, float f11, float f12) {
            this.f52469a = f10;
            this.f52470b = f11;
            this.f52471c = f12;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Float.compare(this.f52469a, cVar.f52469a) == 0 && Float.compare(this.f52470b, cVar.f52470b) == 0 && Float.compare(this.f52471c, cVar.f52471c) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f52471c) + C1361g.m2290b(this.f52470b, Float.hashCode(this.f52469a) * 31, 31);
        }

        public final String toString() {
            return "HCL(h=" + this.f52469a + ", c=" + this.f52470b + ", l=" + this.f52471c + ")";
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.F$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public float f52472a;

        /* JADX INFO: renamed from: b */
        public float f52473b;

        /* JADX INFO: renamed from: c */
        public final float f52474c;

        public d(float f10, float f11, float f12) {
            this.f52472a = f10;
            this.f52473b = f11;
            this.f52474c = f12;
        }

        /* JADX INFO: renamed from: a */
        public static d m19336a(d dVar) {
            return new d(dVar.f52472a, dVar.f52473b, dVar.f52474c);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return Float.compare(this.f52472a, dVar.f52472a) == 0 && Float.compare(this.f52473b, dVar.f52473b) == 0 && Float.compare(this.f52474c, dVar.f52474c) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f52474c) + C1361g.m2290b(this.f52473b, Float.hashCode(this.f52472a) * 31, 31);
        }

        public final String toString() {
            return "Oklch(l=" + this.f52472a + ", c=" + this.f52473b + ", h=" + this.f52474c + ")";
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.F$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e {

        /* JADX INFO: renamed from: a */
        public final int f52475a;

        /* JADX INFO: renamed from: b */
        public final int f52476b;

        /* JADX INFO: renamed from: c */
        public final int f52477c;

        public e(int i10, int i11, int i12) {
            this.f52475a = i10;
            this.f52476b = i11;
            this.f52477c = i12;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return this.f52475a == eVar.f52475a && this.f52476b == eVar.f52476b && this.f52477c == eVar.f52477c;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f52477c) + C2084W.m3470a(this.f52476b, Integer.hashCode(this.f52475a) * 31, 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("RGB(r=");
            sb2.append(this.f52475a);
            sb2.append(", g=");
            sb2.append(this.f52476b);
            sb2.append(", b=");
            return C1592m.m2677b(this.f52477c, ")", sb2);
        }
    }

    static {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        AppleMusicApplication.C10541a.m15193a().getColor(R.color.gray_7b);
    }

    /* JADX INFO: renamed from: a */
    public static int m19321a(int i10, int i11, boolean z10) {
        float f10 = ((i11 >> 24) & 255) / 255.0f;
        C15493F c15493f = f52463a;
        if (!z10) {
            c15493f.getClass();
            return m19332l(f10, i10, i11);
        }
        c15493f.getClass();
        float fRed = Color.red(i10) / 255.0f;
        float fGreen = Color.green(i10) / 255.0f;
        float fBlue = Color.blue(i10) / 255.0f;
        int iAlpha = Color.alpha(i10);
        float fRed2 = (Color.red(i11) / 255.0f) * f10;
        float fGreen2 = (Color.green(i11) / 255.0f) * f10;
        float fBlue2 = (Color.blue(i11) / 255.0f) * f10;
        float f11 = 255;
        return Color.argb(iAlpha, (int) (Math.min(1.0f, fRed + fRed2) * f11), (int) (Math.min(1.0f, fGreen + fGreen2) * f11), (int) (Math.min(1.0f, fBlue + fBlue2) * f11));
    }

    /* JADX INFO: renamed from: b */
    public static float m19322b(int i10) {
        float[] fArr = {m19334n(Color.red(i10)), m19334n(Color.green(i10)), m19334n(Color.blue(i10))};
        return (fArr[2] * 0.060609758f) + (fArr[1] * 0.71689504f) + (fArr[0] * 0.2224952f);
    }

    /* JADX INFO: renamed from: c */
    public static float m19323c(int i10) {
        int iRed = Color.red(i10);
        return ((Color.blue(i10) * 144) + ((Color.green(i10) * 587) + (iRed * C13449BR.needsInputCode))) / 1000.0f;
    }

    /* JADX INFO: renamed from: d */
    public static float m19324d(int i10, int i11) {
        int iRed = Color.red(i10);
        int iGreen = Color.green(i10);
        int iBlue = Color.blue(i10);
        int iRed2 = Color.red(i11);
        int iGreen2 = Color.green(i11);
        int iBlue2 = Color.blue(i11);
        return (Math.max(iBlue, iBlue2) - Math.min(iBlue, iBlue2)) + (Math.max(iGreen, iGreen2) - Math.min(iGreen, iGreen2)) + (Math.max(iRed, iRed2) - Math.min(iRed, iRed2));
    }

    /* JADX INFO: renamed from: e */
    public static final int m19325e(float f10, int i10) {
        return Color.argb((int) Math.min(Color.alpha(i10) * f10, 255.0f), Color.red(i10), Color.green(i10), Color.blue(i10));
    }

    /* JADX INFO: renamed from: f */
    public static final int m19326f(float f10, int i10) {
        int iRed = Color.red(-16777216) - Color.red(i10);
        int iGreen = Color.green(-16777216) - Color.green(i10);
        int iBlue = Color.blue(-16777216) - Color.blue(i10);
        return Color.argb((int) (((Color.alpha(-16777216) - Color.alpha(i10)) * f10) + Color.alpha(i10)), (int) ((iRed * f10) + Color.red(i10)), (int) ((iGreen * f10) + Color.green(i10)), (int) ((iBlue * f10) + Color.blue(i10)));
    }

    /* JADX INFO: renamed from: g */
    public static final String m19327g(int i10) {
        return String.format("%08X", Arrays.copyOf(new Object[]{Integer.valueOf(i10)}, 1));
    }

    /* JADX INFO: renamed from: h */
    public static boolean m19328h(String str) {
        return C20727a.m27289e(m19335o(str)) < 0.18000000715255737d;
    }

    /* JADX INFO: renamed from: i */
    public static final boolean m19329i(int i10) {
        f52463a.getClass();
        return ((int) Math.abs(m19323c(i10) - m19323c(-1))) + ((int) m19324d(i10, -1)) >= ((int) Math.abs(m19323c(i10) - m19323c(-16777216))) + ((int) m19324d(i10, -16777216));
    }

    /* JADX INFO: renamed from: j */
    public static final String m19330j(long j10) {
        return String.format("%06X", Arrays.copyOf(new Object[]{Long.valueOf(j10 & 16777215)}, 1));
    }

    /* JADX INFO: renamed from: k */
    public static e m19331k(d dVar) {
        double d10 = (dVar.f52474c * 3.1415927f) / 180.0f;
        float fCos = dVar.f52473b * ((float) Math.cos(d10));
        float fSin = dVar.f52473b * ((float) Math.sin(d10));
        float f10 = dVar.f52472a;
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
        return new e(C22829a.m29134b(Math.min(Math.max(0.0f, f17 <= 0.0031308f ? f17 * 12.92f : (((float) Math.pow(f17, 0.41666666f)) * 1.055f) - 0.055f), 1.0f) * f20), C22829a.m29134b(Math.min(Math.max(0.0f, f18 <= 0.0031308f ? f18 * 12.92f : (((float) Math.pow(f18, 0.41666666f)) * 1.055f) - 0.055f), 1.0f) * f20), C22829a.m29134b(Math.min(Math.max(0.0f, f19 <= 0.0031308f ? f19 * 12.92f : (((float) Math.pow(f19, 0.41666666f)) * 1.055f) - 0.055f), 1.0f) * f20));
    }

    /* JADX INFO: renamed from: l */
    public static final int m19332l(float f10, int i10, int i11) {
        float fRed = Color.red(i10) / 255.0f;
        float fGreen = Color.green(i10) / 255.0f;
        float fBlue = Color.blue(i10) / 255.0f;
        float f11 = 255;
        return Color.argb(Color.alpha(i10), C23539j.m29860h(C22829a.m29134b(Math.max(0.0f, (fRed + ((Color.red(i11) / 255.0f) * f10)) - f10) * f11), 0, 255), C23539j.m29860h(C22829a.m29134b(Math.max(0.0f, (fGreen + ((Color.green(i11) / 255.0f) * f10)) - f10) * f11), 0, 255), C23539j.m29860h(C22829a.m29134b(Math.max(0.0f, (fBlue + ((Color.blue(i11) / 255.0f) * f10)) - f10) * f11), 0, 255));
    }

    /* JADX INFO: renamed from: m */
    public static d m19333m(e eVar) {
        f52463a.getClass();
        float fM19334n = m19334n(eVar.f52475a);
        float fM19334n2 = m19334n(eVar.f52476b);
        float fM19334n3 = m19334n(eVar.f52477c);
        float f10 = (0.051445995f * fM19334n3) + (0.53633255f * fM19334n2) + (0.41222146f * fM19334n);
        float f11 = (0.10739696f * fM19334n3) + (0.6806995f * fM19334n2) + (0.2119035f * fM19334n);
        float f12 = (fM19334n3 * 0.6299787f) + (fM19334n2 * 0.28171885f) + (fM19334n * 0.08830246f);
        float fM5743d = C3725e.m5743d(f10);
        float fM5743d2 = C3725e.m5743d(f11);
        float fM5743d3 = C3725e.m5743d(f12);
        float f13 = ((0.7936178f * fM5743d2) + (0.21045426f * fM5743d)) - (0.004072047f * fM5743d3);
        float f14 = (0.4505937f * fM5743d3) + ((1.9779985f * fM5743d) - (2.4285922f * fM5743d2));
        float f15 = ((fM5743d2 * 0.78277177f) + (fM5743d * 0.025904037f)) - (fM5743d3 * 0.80867577f);
        float fSqrt = (float) Math.sqrt((f15 * f15) + (f14 * f14));
        float fAtan2 = (((float) Math.atan2(f15, f14)) * 180.0f) / 3.1415927f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        }
        return new d(f13, fSqrt, fAtan2);
    }

    /* JADX INFO: renamed from: n */
    public static float m19334n(int i10) {
        float f10 = i10 / 255.0f;
        return f10 <= 0.04045f ? f10 / 12.92f : (float) Math.pow((f10 + 0.055f) / 1.055f, 2.4f);
    }

    /* JADX INFO: renamed from: o */
    public static final int m19335o(String str) {
        f52463a.getClass();
        if (str == null) {
            return -1;
        }
        if (!C1732w.m2973E(str, "#", false)) {
            str = "#".concat(str);
        }
        try {
            return Color.parseColor(str);
        } catch (IllegalArgumentException unused) {
            return -1;
        }
    }
}
