package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParserException;
import p479X1.C7576c;
import p631f2.C18358a;
import p631f2.C18374q;
import p650g2.C18631c;
import p650g2.C18632d;
import p650g2.C18633e;

/* JADX INFO: renamed from: androidx.constraintlayout.widget.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8839c {

    /* JADX INFO: renamed from: g */
    public static final int[] f30735g = {0, 4, 8};

    /* JADX INFO: renamed from: h */
    public static final SparseIntArray f30736h;

    /* JADX INFO: renamed from: i */
    public static final SparseIntArray f30737i;

    /* JADX INFO: renamed from: a */
    public String f30738a;

    /* JADX INFO: renamed from: b */
    public String f30739b = "";

    /* JADX INFO: renamed from: c */
    public int f30740c = 0;

    /* JADX INFO: renamed from: d */
    public final HashMap<String, C8837a> f30741d = new HashMap<>();

    /* JADX INFO: renamed from: e */
    public boolean f30742e = true;

    /* JADX INFO: renamed from: f */
    public final HashMap<Integer, a> f30743f = new HashMap<>();

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public int f30744a;

        /* JADX INFO: renamed from: b */
        public String f30745b;

        /* JADX INFO: renamed from: c */
        public final d f30746c;

        /* JADX INFO: renamed from: d */
        public final c f30747d;

        /* JADX INFO: renamed from: e */
        public final b f30748e;

        /* JADX INFO: renamed from: f */
        public final e f30749f;

        /* JADX INFO: renamed from: g */
        public HashMap<String, C8837a> f30750g;

        /* JADX INFO: renamed from: h */
        public C26088a f30751h;

        /* JADX INFO: renamed from: androidx.constraintlayout.widget.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C26088a {

            /* JADX INFO: renamed from: a */
            public int[] f30752a = new int[10];

            /* JADX INFO: renamed from: b */
            public int[] f30753b = new int[10];

            /* JADX INFO: renamed from: c */
            public int f30754c = 0;

            /* JADX INFO: renamed from: d */
            public int[] f30755d = new int[10];

            /* JADX INFO: renamed from: e */
            public float[] f30756e = new float[10];

            /* JADX INFO: renamed from: f */
            public int f30757f = 0;

            /* JADX INFO: renamed from: g */
            public int[] f30758g = new int[5];

            /* JADX INFO: renamed from: h */
            public String[] f30759h = new String[5];

            /* JADX INFO: renamed from: i */
            public int f30760i = 0;

            /* JADX INFO: renamed from: j */
            public int[] f30761j = new int[4];

            /* JADX INFO: renamed from: k */
            public boolean[] f30762k = new boolean[4];

            /* JADX INFO: renamed from: l */
            public int f30763l = 0;

            /* JADX INFO: renamed from: a */
            public final void m11580a(float f10, int i10) {
                int i11 = this.f30757f;
                int[] iArr = this.f30755d;
                if (i11 >= iArr.length) {
                    this.f30755d = Arrays.copyOf(iArr, iArr.length * 2);
                    float[] fArr = this.f30756e;
                    this.f30756e = Arrays.copyOf(fArr, fArr.length * 2);
                }
                int[] iArr2 = this.f30755d;
                int i12 = this.f30757f;
                iArr2[i12] = i10;
                float[] fArr2 = this.f30756e;
                this.f30757f = i12 + 1;
                fArr2[i12] = f10;
            }

            /* JADX INFO: renamed from: b */
            public final void m11581b(int i10, int i11) {
                int i12 = this.f30754c;
                int[] iArr = this.f30752a;
                if (i12 >= iArr.length) {
                    this.f30752a = Arrays.copyOf(iArr, iArr.length * 2);
                    int[] iArr2 = this.f30753b;
                    this.f30753b = Arrays.copyOf(iArr2, iArr2.length * 2);
                }
                int[] iArr3 = this.f30752a;
                int i13 = this.f30754c;
                iArr3[i13] = i10;
                int[] iArr4 = this.f30753b;
                this.f30754c = i13 + 1;
                iArr4[i13] = i11;
            }

            /* JADX INFO: renamed from: c */
            public final void m11582c(int i10, String str) {
                int i11 = this.f30760i;
                int[] iArr = this.f30758g;
                if (i11 >= iArr.length) {
                    this.f30758g = Arrays.copyOf(iArr, iArr.length * 2);
                    String[] strArr = this.f30759h;
                    this.f30759h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
                }
                int[] iArr2 = this.f30758g;
                int i12 = this.f30760i;
                iArr2[i12] = i10;
                String[] strArr2 = this.f30759h;
                this.f30760i = i12 + 1;
                strArr2[i12] = str;
            }

            /* JADX INFO: renamed from: d */
            public final void m11583d(int i10, boolean z10) {
                int i11 = this.f30763l;
                int[] iArr = this.f30761j;
                if (i11 >= iArr.length) {
                    this.f30761j = Arrays.copyOf(iArr, iArr.length * 2);
                    boolean[] zArr = this.f30762k;
                    this.f30762k = Arrays.copyOf(zArr, zArr.length * 2);
                }
                int[] iArr2 = this.f30761j;
                int i12 = this.f30763l;
                iArr2[i12] = i10;
                boolean[] zArr2 = this.f30762k;
                this.f30763l = i12 + 1;
                zArr2[i12] = z10;
            }

            /* JADX INFO: renamed from: e */
            public final void m11584e(a aVar) {
                for (int i10 = 0; i10 < this.f30754c; i10++) {
                    int i11 = this.f30752a[i10];
                    int i12 = this.f30753b[i10];
                    int[] iArr = C8839c.f30735g;
                    if (i11 == 6) {
                        aVar.f30748e.f30768D = i12;
                    } else if (i11 == 7) {
                        aVar.f30748e.f30769E = i12;
                    } else if (i11 == 8) {
                        aVar.f30748e.f30775K = i12;
                    } else if (i11 == 27) {
                        aVar.f30748e.f30770F = i12;
                    } else if (i11 == 28) {
                        aVar.f30748e.f30772H = i12;
                    } else if (i11 == 41) {
                        aVar.f30748e.f30787W = i12;
                    } else if (i11 == 42) {
                        aVar.f30748e.f30788X = i12;
                    } else if (i11 == 61) {
                        aVar.f30748e.f30765A = i12;
                    } else if (i11 == 62) {
                        aVar.f30748e.f30766B = i12;
                    } else if (i11 == 72) {
                        aVar.f30748e.f30804g0 = i12;
                    } else if (i11 == 73) {
                        aVar.f30748e.f30806h0 = i12;
                    } else if (i11 == 88) {
                        aVar.f30747d.f30845l = i12;
                    } else if (i11 == 89) {
                        aVar.f30747d.f30846m = i12;
                    } else if (i11 == 2) {
                        aVar.f30748e.f30774J = i12;
                    } else if (i11 == 31) {
                        aVar.f30748e.f30776L = i12;
                    } else if (i11 == 34) {
                        aVar.f30748e.f30773I = i12;
                    } else if (i11 == 38) {
                        aVar.f30744a = i12;
                    } else if (i11 == 64) {
                        aVar.f30747d.f30835b = i12;
                    } else if (i11 == 66) {
                        aVar.f30747d.f30839f = i12;
                    } else if (i11 == 76) {
                        aVar.f30747d.f30838e = i12;
                    } else if (i11 == 78) {
                        aVar.f30746c.f30849c = i12;
                    } else if (i11 == 97) {
                        aVar.f30748e.f30822p0 = i12;
                    } else if (i11 == 93) {
                        aVar.f30748e.f30777M = i12;
                    } else if (i11 != 94) {
                        switch (i11) {
                            case 11:
                                aVar.f30748e.f30781Q = i12;
                                break;
                            case 12:
                                aVar.f30748e.f30782R = i12;
                                break;
                            case 13:
                                aVar.f30748e.f30778N = i12;
                                break;
                            case 14:
                                aVar.f30748e.f30780P = i12;
                                break;
                            case 15:
                                aVar.f30748e.f30783S = i12;
                                break;
                            case 16:
                                aVar.f30748e.f30779O = i12;
                                break;
                            case 17:
                                aVar.f30748e.f30799e = i12;
                                break;
                            case 18:
                                aVar.f30748e.f30801f = i12;
                                break;
                            default:
                                switch (i11) {
                                    case 21:
                                        aVar.f30748e.f30797d = i12;
                                        break;
                                    case 22:
                                        aVar.f30746c.f30848b = i12;
                                        break;
                                    case 23:
                                        aVar.f30748e.f30795c = i12;
                                        break;
                                    case 24:
                                        aVar.f30748e.f30771G = i12;
                                        break;
                                    default:
                                        switch (i11) {
                                            case 54:
                                                aVar.f30748e.f30789Y = i12;
                                                break;
                                            case 55:
                                                aVar.f30748e.f30790Z = i12;
                                                break;
                                            case 56:
                                                aVar.f30748e.f30792a0 = i12;
                                                break;
                                            case 57:
                                                aVar.f30748e.f30794b0 = i12;
                                                break;
                                            case 58:
                                                aVar.f30748e.f30796c0 = i12;
                                                break;
                                            case 59:
                                                aVar.f30748e.f30798d0 = i12;
                                                break;
                                            default:
                                                switch (i11) {
                                                    case 82:
                                                        aVar.f30747d.f30836c = i12;
                                                        break;
                                                    case 83:
                                                        aVar.f30749f.f30861i = i12;
                                                        break;
                                                    case 84:
                                                        aVar.f30747d.f30843j = i12;
                                                        break;
                                                }
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                    } else {
                        aVar.f30748e.f30784T = i12;
                    }
                }
                for (int i13 = 0; i13 < this.f30757f; i13++) {
                    int i14 = this.f30755d[i13];
                    float f10 = this.f30756e[i13];
                    int[] iArr2 = C8839c.f30735g;
                    if (i14 == 19) {
                        aVar.f30748e.f30803g = f10;
                    } else if (i14 == 20) {
                        aVar.f30748e.f30830x = f10;
                    } else if (i14 == 37) {
                        aVar.f30748e.f30831y = f10;
                    } else if (i14 == 60) {
                        aVar.f30749f.f30854b = f10;
                    } else if (i14 == 63) {
                        aVar.f30748e.f30767C = f10;
                    } else if (i14 == 79) {
                        aVar.f30747d.f30840g = f10;
                    } else if (i14 == 85) {
                        aVar.f30747d.f30842i = f10;
                    } else if (i14 == 39) {
                        aVar.f30748e.f30786V = f10;
                    } else if (i14 != 40) {
                        switch (i14) {
                            case 43:
                                aVar.f30746c.f30850d = f10;
                                break;
                            case 44:
                                e eVar = aVar.f30749f;
                                eVar.f30866n = f10;
                                eVar.f30865m = true;
                                break;
                            case 45:
                                aVar.f30749f.f30855c = f10;
                                break;
                            case 46:
                                aVar.f30749f.f30856d = f10;
                                break;
                            case 47:
                                aVar.f30749f.f30857e = f10;
                                break;
                            case 48:
                                aVar.f30749f.f30858f = f10;
                                break;
                            case 49:
                                aVar.f30749f.f30859g = f10;
                                break;
                            case 50:
                                aVar.f30749f.f30860h = f10;
                                break;
                            case 51:
                                aVar.f30749f.f30862j = f10;
                                break;
                            case 52:
                                aVar.f30749f.f30863k = f10;
                                break;
                            case 53:
                                aVar.f30749f.f30864l = f10;
                                break;
                            default:
                                switch (i14) {
                                    case 67:
                                        aVar.f30747d.f30841h = f10;
                                        break;
                                    case 68:
                                        aVar.f30746c.f30851e = f10;
                                        break;
                                    case 69:
                                        aVar.f30748e.f30800e0 = f10;
                                        break;
                                    case 70:
                                        aVar.f30748e.f30802f0 = f10;
                                        break;
                                }
                                break;
                        }
                    } else {
                        aVar.f30748e.f30785U = f10;
                    }
                }
                for (int i15 = 0; i15 < this.f30760i; i15++) {
                    int i16 = this.f30758g[i15];
                    String str = this.f30759h[i15];
                    int[] iArr3 = C8839c.f30735g;
                    if (i16 == 5) {
                        aVar.f30748e.f30832z = str;
                    } else if (i16 == 65) {
                        aVar.f30747d.f30837d = str;
                    } else if (i16 == 74) {
                        b bVar = aVar.f30748e;
                        bVar.f30812k0 = str;
                        bVar.f30810j0 = null;
                    } else if (i16 == 77) {
                        aVar.f30748e.f30814l0 = str;
                    } else if (i16 == 90) {
                        aVar.f30747d.f30844k = str;
                    }
                }
                for (int i17 = 0; i17 < this.f30763l; i17++) {
                    int i18 = this.f30761j[i17];
                    boolean z10 = this.f30762k[i17];
                    int[] iArr4 = C8839c.f30735g;
                    if (i18 == 44) {
                        aVar.f30749f.f30865m = z10;
                    } else if (i18 == 75) {
                        aVar.f30748e.f30820o0 = z10;
                    } else if (i18 == 80) {
                        aVar.f30748e.f30816m0 = z10;
                    } else if (i18 == 81) {
                        aVar.f30748e.f30818n0 = z10;
                    }
                }
            }
        }

        public a() {
            d dVar = new d();
            dVar.f30847a = false;
            dVar.f30848b = 0;
            dVar.f30849c = 0;
            dVar.f30850d = 1.0f;
            dVar.f30851e = Float.NaN;
            this.f30746c = dVar;
            c cVar = new c();
            cVar.f30834a = false;
            cVar.f30835b = -1;
            cVar.f30836c = 0;
            cVar.f30837d = null;
            cVar.f30838e = -1;
            cVar.f30839f = 0;
            cVar.f30840g = Float.NaN;
            cVar.f30841h = Float.NaN;
            cVar.f30842i = Float.NaN;
            cVar.f30843j = -1;
            cVar.f30844k = null;
            cVar.f30845l = -3;
            cVar.f30846m = -1;
            this.f30747d = cVar;
            this.f30748e = new b();
            e eVar = new e();
            eVar.f30853a = false;
            eVar.f30854b = 0.0f;
            eVar.f30855c = 0.0f;
            eVar.f30856d = 0.0f;
            eVar.f30857e = 1.0f;
            eVar.f30858f = 1.0f;
            eVar.f30859g = Float.NaN;
            eVar.f30860h = Float.NaN;
            eVar.f30861i = -1;
            eVar.f30862j = 0.0f;
            eVar.f30863k = 0.0f;
            eVar.f30864l = 0.0f;
            eVar.f30865m = false;
            eVar.f30866n = 0.0f;
            this.f30749f = eVar;
            this.f30750g = new HashMap<>();
        }

        /* JADX INFO: renamed from: a */
        public final void m11576a(ConstraintLayout.C8835b c8835b) {
            b bVar = this.f30748e;
            c8835b.f30673e = bVar.f30807i;
            c8835b.f30675f = bVar.f30809j;
            c8835b.f30677g = bVar.f30811k;
            c8835b.f30679h = bVar.f30813l;
            c8835b.f30681i = bVar.f30815m;
            c8835b.f30683j = bVar.f30817n;
            c8835b.f30685k = bVar.f30819o;
            c8835b.f30687l = bVar.f30821p;
            c8835b.f30689m = bVar.f30823q;
            c8835b.f30691n = bVar.f30824r;
            c8835b.f30693o = bVar.f30825s;
            c8835b.f30700s = bVar.f30826t;
            c8835b.f30701t = bVar.f30827u;
            c8835b.f30702u = bVar.f30828v;
            c8835b.f30703v = bVar.f30829w;
            ((ViewGroup.MarginLayoutParams) c8835b).leftMargin = bVar.f30771G;
            ((ViewGroup.MarginLayoutParams) c8835b).rightMargin = bVar.f30772H;
            ((ViewGroup.MarginLayoutParams) c8835b).topMargin = bVar.f30773I;
            ((ViewGroup.MarginLayoutParams) c8835b).bottomMargin = bVar.f30774J;
            c8835b.f30639A = bVar.f30783S;
            c8835b.f30640B = bVar.f30782R;
            c8835b.f30705x = bVar.f30779O;
            c8835b.f30707z = bVar.f30781Q;
            c8835b.f30643E = bVar.f30830x;
            c8835b.f30644F = bVar.f30831y;
            c8835b.f30695p = bVar.f30765A;
            c8835b.f30697q = bVar.f30766B;
            c8835b.f30699r = bVar.f30767C;
            c8835b.f30645G = bVar.f30832z;
            c8835b.f30658T = bVar.f30768D;
            c8835b.f30659U = bVar.f30769E;
            c8835b.f30647I = bVar.f30785U;
            c8835b.f30646H = bVar.f30786V;
            c8835b.f30649K = bVar.f30788X;
            c8835b.f30648J = bVar.f30787W;
            c8835b.f30661W = bVar.f30816m0;
            c8835b.f30662X = bVar.f30818n0;
            c8835b.f30650L = bVar.f30789Y;
            c8835b.f30651M = bVar.f30790Z;
            c8835b.f30654P = bVar.f30792a0;
            c8835b.f30655Q = bVar.f30794b0;
            c8835b.f30652N = bVar.f30796c0;
            c8835b.f30653O = bVar.f30798d0;
            c8835b.f30656R = bVar.f30800e0;
            c8835b.f30657S = bVar.f30802f0;
            c8835b.f30660V = bVar.f30770F;
            c8835b.f30669c = bVar.f30803g;
            c8835b.f30665a = bVar.f30799e;
            c8835b.f30667b = bVar.f30801f;
            ((ViewGroup.MarginLayoutParams) c8835b).width = bVar.f30795c;
            ((ViewGroup.MarginLayoutParams) c8835b).height = bVar.f30797d;
            String str = bVar.f30814l0;
            if (str != null) {
                c8835b.f30663Y = str;
            }
            c8835b.f30664Z = bVar.f30822p0;
            c8835b.setMarginStart(bVar.f30776L);
            c8835b.setMarginEnd(bVar.f30775K);
            c8835b.m11544a();
        }

        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final a clone() {
            a aVar = new a();
            aVar.f30748e.m11585a(this.f30748e);
            aVar.f30747d.m11587a(this.f30747d);
            d dVar = aVar.f30746c;
            d dVar2 = this.f30746c;
            dVar.f30847a = dVar2.f30847a;
            dVar.f30848b = dVar2.f30848b;
            dVar.f30850d = dVar2.f30850d;
            dVar.f30851e = dVar2.f30851e;
            dVar.f30849c = dVar2.f30849c;
            aVar.f30749f.m11590a(this.f30749f);
            aVar.f30744a = this.f30744a;
            aVar.f30751h = this.f30751h;
            return aVar;
        }

        /* JADX INFO: renamed from: c */
        public final void m11578c(int i10, ConstraintLayout.C8835b c8835b) {
            this.f30744a = i10;
            int i11 = c8835b.f30673e;
            b bVar = this.f30748e;
            bVar.f30807i = i11;
            bVar.f30809j = c8835b.f30675f;
            bVar.f30811k = c8835b.f30677g;
            bVar.f30813l = c8835b.f30679h;
            bVar.f30815m = c8835b.f30681i;
            bVar.f30817n = c8835b.f30683j;
            bVar.f30819o = c8835b.f30685k;
            bVar.f30821p = c8835b.f30687l;
            bVar.f30823q = c8835b.f30689m;
            bVar.f30824r = c8835b.f30691n;
            bVar.f30825s = c8835b.f30693o;
            bVar.f30826t = c8835b.f30700s;
            bVar.f30827u = c8835b.f30701t;
            bVar.f30828v = c8835b.f30702u;
            bVar.f30829w = c8835b.f30703v;
            bVar.f30830x = c8835b.f30643E;
            bVar.f30831y = c8835b.f30644F;
            bVar.f30832z = c8835b.f30645G;
            bVar.f30765A = c8835b.f30695p;
            bVar.f30766B = c8835b.f30697q;
            bVar.f30767C = c8835b.f30699r;
            bVar.f30768D = c8835b.f30658T;
            bVar.f30769E = c8835b.f30659U;
            bVar.f30770F = c8835b.f30660V;
            bVar.f30803g = c8835b.f30669c;
            bVar.f30799e = c8835b.f30665a;
            bVar.f30801f = c8835b.f30667b;
            bVar.f30795c = ((ViewGroup.MarginLayoutParams) c8835b).width;
            bVar.f30797d = ((ViewGroup.MarginLayoutParams) c8835b).height;
            bVar.f30771G = ((ViewGroup.MarginLayoutParams) c8835b).leftMargin;
            bVar.f30772H = ((ViewGroup.MarginLayoutParams) c8835b).rightMargin;
            bVar.f30773I = ((ViewGroup.MarginLayoutParams) c8835b).topMargin;
            bVar.f30774J = ((ViewGroup.MarginLayoutParams) c8835b).bottomMargin;
            bVar.f30777M = c8835b.f30642D;
            bVar.f30785U = c8835b.f30647I;
            bVar.f30786V = c8835b.f30646H;
            bVar.f30788X = c8835b.f30649K;
            bVar.f30787W = c8835b.f30648J;
            bVar.f30816m0 = c8835b.f30661W;
            bVar.f30818n0 = c8835b.f30662X;
            bVar.f30789Y = c8835b.f30650L;
            bVar.f30790Z = c8835b.f30651M;
            bVar.f30792a0 = c8835b.f30654P;
            bVar.f30794b0 = c8835b.f30655Q;
            bVar.f30796c0 = c8835b.f30652N;
            bVar.f30798d0 = c8835b.f30653O;
            bVar.f30800e0 = c8835b.f30656R;
            bVar.f30802f0 = c8835b.f30657S;
            bVar.f30814l0 = c8835b.f30663Y;
            bVar.f30779O = c8835b.f30705x;
            bVar.f30781Q = c8835b.f30707z;
            bVar.f30778N = c8835b.f30704w;
            bVar.f30780P = c8835b.f30706y;
            bVar.f30783S = c8835b.f30639A;
            bVar.f30782R = c8835b.f30640B;
            bVar.f30784T = c8835b.f30641C;
            bVar.f30822p0 = c8835b.f30664Z;
            bVar.f30775K = c8835b.getMarginEnd();
            bVar.f30776L = c8835b.getMarginStart();
        }

        /* JADX INFO: renamed from: d */
        public final void m11579d(int i10, C8840d.a aVar) {
            m11578c(i10, aVar);
            this.f30746c.f30850d = aVar.f30872r0;
            float f10 = aVar.f30875u0;
            e eVar = this.f30749f;
            eVar.f30854b = f10;
            eVar.f30855c = aVar.f30876v0;
            eVar.f30856d = aVar.f30877w0;
            eVar.f30857e = aVar.f30878x0;
            eVar.f30858f = aVar.f30879y0;
            eVar.f30859g = aVar.f30880z0;
            eVar.f30860h = aVar.f30868A0;
            eVar.f30862j = aVar.f30869B0;
            eVar.f30863k = aVar.f30870C0;
            eVar.f30864l = aVar.f30871D0;
            eVar.f30866n = aVar.f30874t0;
            eVar.f30865m = aVar.f30873s0;
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: q0 */
        public static final SparseIntArray f30764q0;

        /* JADX INFO: renamed from: c */
        public int f30795c;

        /* JADX INFO: renamed from: d */
        public int f30797d;

        /* JADX INFO: renamed from: j0 */
        public int[] f30810j0;

        /* JADX INFO: renamed from: k0 */
        public String f30812k0;

        /* JADX INFO: renamed from: l0 */
        public String f30814l0;

        /* JADX INFO: renamed from: a */
        public boolean f30791a = false;

        /* JADX INFO: renamed from: b */
        public boolean f30793b = false;

        /* JADX INFO: renamed from: e */
        public int f30799e = -1;

        /* JADX INFO: renamed from: f */
        public int f30801f = -1;

        /* JADX INFO: renamed from: g */
        public float f30803g = -1.0f;

        /* JADX INFO: renamed from: h */
        public boolean f30805h = true;

        /* JADX INFO: renamed from: i */
        public int f30807i = -1;

        /* JADX INFO: renamed from: j */
        public int f30809j = -1;

        /* JADX INFO: renamed from: k */
        public int f30811k = -1;

        /* JADX INFO: renamed from: l */
        public int f30813l = -1;

        /* JADX INFO: renamed from: m */
        public int f30815m = -1;

        /* JADX INFO: renamed from: n */
        public int f30817n = -1;

        /* JADX INFO: renamed from: o */
        public int f30819o = -1;

        /* JADX INFO: renamed from: p */
        public int f30821p = -1;

        /* JADX INFO: renamed from: q */
        public int f30823q = -1;

        /* JADX INFO: renamed from: r */
        public int f30824r = -1;

        /* JADX INFO: renamed from: s */
        public int f30825s = -1;

        /* JADX INFO: renamed from: t */
        public int f30826t = -1;

        /* JADX INFO: renamed from: u */
        public int f30827u = -1;

        /* JADX INFO: renamed from: v */
        public int f30828v = -1;

        /* JADX INFO: renamed from: w */
        public int f30829w = -1;

        /* JADX INFO: renamed from: x */
        public float f30830x = 0.5f;

        /* JADX INFO: renamed from: y */
        public float f30831y = 0.5f;

        /* JADX INFO: renamed from: z */
        public String f30832z = null;

        /* JADX INFO: renamed from: A */
        public int f30765A = -1;

        /* JADX INFO: renamed from: B */
        public int f30766B = 0;

        /* JADX INFO: renamed from: C */
        public float f30767C = 0.0f;

        /* JADX INFO: renamed from: D */
        public int f30768D = -1;

        /* JADX INFO: renamed from: E */
        public int f30769E = -1;

        /* JADX INFO: renamed from: F */
        public int f30770F = -1;

        /* JADX INFO: renamed from: G */
        public int f30771G = 0;

        /* JADX INFO: renamed from: H */
        public int f30772H = 0;

        /* JADX INFO: renamed from: I */
        public int f30773I = 0;

        /* JADX INFO: renamed from: J */
        public int f30774J = 0;

        /* JADX INFO: renamed from: K */
        public int f30775K = 0;

        /* JADX INFO: renamed from: L */
        public int f30776L = 0;

        /* JADX INFO: renamed from: M */
        public int f30777M = 0;

        /* JADX INFO: renamed from: N */
        public int f30778N = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: O */
        public int f30779O = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: P */
        public int f30780P = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: Q */
        public int f30781Q = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: R */
        public int f30782R = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: S */
        public int f30783S = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: T */
        public int f30784T = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: U */
        public float f30785U = -1.0f;

        /* JADX INFO: renamed from: V */
        public float f30786V = -1.0f;

        /* JADX INFO: renamed from: W */
        public int f30787W = 0;

        /* JADX INFO: renamed from: X */
        public int f30788X = 0;

        /* JADX INFO: renamed from: Y */
        public int f30789Y = 0;

        /* JADX INFO: renamed from: Z */
        public int f30790Z = 0;

        /* JADX INFO: renamed from: a0 */
        public int f30792a0 = 0;

        /* JADX INFO: renamed from: b0 */
        public int f30794b0 = 0;

        /* JADX INFO: renamed from: c0 */
        public int f30796c0 = 0;

        /* JADX INFO: renamed from: d0 */
        public int f30798d0 = 0;

        /* JADX INFO: renamed from: e0 */
        public float f30800e0 = 1.0f;

        /* JADX INFO: renamed from: f0 */
        public float f30802f0 = 1.0f;

        /* JADX INFO: renamed from: g0 */
        public int f30804g0 = -1;

        /* JADX INFO: renamed from: h0 */
        public int f30806h0 = 0;

        /* JADX INFO: renamed from: i0 */
        public int f30808i0 = -1;

        /* JADX INFO: renamed from: m0 */
        public boolean f30816m0 = false;

        /* JADX INFO: renamed from: n0 */
        public boolean f30818n0 = false;

        /* JADX INFO: renamed from: o0 */
        public boolean f30820o0 = true;

        /* JADX INFO: renamed from: p0 */
        public int f30822p0 = 0;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f30764q0 = sparseIntArray;
            sparseIntArray.append(43, 24);
            sparseIntArray.append(44, 25);
            sparseIntArray.append(46, 28);
            sparseIntArray.append(47, 29);
            sparseIntArray.append(52, 35);
            sparseIntArray.append(51, 34);
            sparseIntArray.append(24, 4);
            sparseIntArray.append(23, 3);
            sparseIntArray.append(19, 1);
            sparseIntArray.append(61, 6);
            sparseIntArray.append(62, 7);
            sparseIntArray.append(31, 17);
            sparseIntArray.append(32, 18);
            sparseIntArray.append(33, 19);
            sparseIntArray.append(15, 90);
            sparseIntArray.append(0, 26);
            sparseIntArray.append(48, 31);
            sparseIntArray.append(49, 32);
            sparseIntArray.append(30, 10);
            sparseIntArray.append(29, 9);
            sparseIntArray.append(66, 13);
            sparseIntArray.append(69, 16);
            sparseIntArray.append(67, 14);
            sparseIntArray.append(64, 11);
            sparseIntArray.append(68, 15);
            sparseIntArray.append(65, 12);
            sparseIntArray.append(55, 38);
            sparseIntArray.append(41, 37);
            sparseIntArray.append(40, 39);
            sparseIntArray.append(54, 40);
            sparseIntArray.append(39, 20);
            sparseIntArray.append(53, 36);
            sparseIntArray.append(28, 5);
            sparseIntArray.append(42, 91);
            sparseIntArray.append(50, 91);
            sparseIntArray.append(45, 91);
            sparseIntArray.append(22, 91);
            sparseIntArray.append(18, 91);
            sparseIntArray.append(3, 23);
            sparseIntArray.append(5, 27);
            sparseIntArray.append(7, 30);
            sparseIntArray.append(8, 8);
            sparseIntArray.append(4, 33);
            sparseIntArray.append(6, 2);
            sparseIntArray.append(1, 22);
            sparseIntArray.append(2, 21);
            sparseIntArray.append(56, 41);
            sparseIntArray.append(34, 42);
            sparseIntArray.append(17, 41);
            sparseIntArray.append(16, 42);
            sparseIntArray.append(71, 76);
            sparseIntArray.append(25, 61);
            sparseIntArray.append(27, 62);
            sparseIntArray.append(26, 63);
            sparseIntArray.append(60, 69);
            sparseIntArray.append(38, 70);
            sparseIntArray.append(12, 71);
            sparseIntArray.append(10, 72);
            sparseIntArray.append(11, 73);
            sparseIntArray.append(13, 74);
            sparseIntArray.append(9, 75);
        }

        /* JADX INFO: renamed from: a */
        public final void m11585a(b bVar) {
            this.f30791a = bVar.f30791a;
            this.f30795c = bVar.f30795c;
            this.f30793b = bVar.f30793b;
            this.f30797d = bVar.f30797d;
            this.f30799e = bVar.f30799e;
            this.f30801f = bVar.f30801f;
            this.f30803g = bVar.f30803g;
            this.f30805h = bVar.f30805h;
            this.f30807i = bVar.f30807i;
            this.f30809j = bVar.f30809j;
            this.f30811k = bVar.f30811k;
            this.f30813l = bVar.f30813l;
            this.f30815m = bVar.f30815m;
            this.f30817n = bVar.f30817n;
            this.f30819o = bVar.f30819o;
            this.f30821p = bVar.f30821p;
            this.f30823q = bVar.f30823q;
            this.f30824r = bVar.f30824r;
            this.f30825s = bVar.f30825s;
            this.f30826t = bVar.f30826t;
            this.f30827u = bVar.f30827u;
            this.f30828v = bVar.f30828v;
            this.f30829w = bVar.f30829w;
            this.f30830x = bVar.f30830x;
            this.f30831y = bVar.f30831y;
            this.f30832z = bVar.f30832z;
            this.f30765A = bVar.f30765A;
            this.f30766B = bVar.f30766B;
            this.f30767C = bVar.f30767C;
            this.f30768D = bVar.f30768D;
            this.f30769E = bVar.f30769E;
            this.f30770F = bVar.f30770F;
            this.f30771G = bVar.f30771G;
            this.f30772H = bVar.f30772H;
            this.f30773I = bVar.f30773I;
            this.f30774J = bVar.f30774J;
            this.f30775K = bVar.f30775K;
            this.f30776L = bVar.f30776L;
            this.f30777M = bVar.f30777M;
            this.f30778N = bVar.f30778N;
            this.f30779O = bVar.f30779O;
            this.f30780P = bVar.f30780P;
            this.f30781Q = bVar.f30781Q;
            this.f30782R = bVar.f30782R;
            this.f30783S = bVar.f30783S;
            this.f30784T = bVar.f30784T;
            this.f30785U = bVar.f30785U;
            this.f30786V = bVar.f30786V;
            this.f30787W = bVar.f30787W;
            this.f30788X = bVar.f30788X;
            this.f30789Y = bVar.f30789Y;
            this.f30790Z = bVar.f30790Z;
            this.f30792a0 = bVar.f30792a0;
            this.f30794b0 = bVar.f30794b0;
            this.f30796c0 = bVar.f30796c0;
            this.f30798d0 = bVar.f30798d0;
            this.f30800e0 = bVar.f30800e0;
            this.f30802f0 = bVar.f30802f0;
            this.f30804g0 = bVar.f30804g0;
            this.f30806h0 = bVar.f30806h0;
            this.f30808i0 = bVar.f30808i0;
            this.f30814l0 = bVar.f30814l0;
            int[] iArr = bVar.f30810j0;
            if (iArr == null || bVar.f30812k0 != null) {
                this.f30810j0 = null;
            } else {
                this.f30810j0 = Arrays.copyOf(iArr, iArr.length);
            }
            this.f30812k0 = bVar.f30812k0;
            this.f30816m0 = bVar.f30816m0;
            this.f30818n0 = bVar.f30818n0;
            this.f30820o0 = bVar.f30820o0;
            this.f30822p0 = bVar.f30822p0;
        }

        /* JADX INFO: renamed from: b */
        public final void m11586b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C18632d.f60070l);
            this.f30793b = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                SparseIntArray sparseIntArray = f30764q0;
                int i11 = sparseIntArray.get(index);
                switch (i11) {
                    case 1:
                        this.f30823q = C8839c.m11563m(typedArrayObtainStyledAttributes, index, this.f30823q);
                        break;
                    case 2:
                        this.f30774J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30774J);
                        break;
                    case 3:
                        this.f30821p = C8839c.m11563m(typedArrayObtainStyledAttributes, index, this.f30821p);
                        break;
                    case 4:
                        this.f30819o = C8839c.m11563m(typedArrayObtainStyledAttributes, index, this.f30819o);
                        break;
                    case 5:
                        this.f30832z = typedArrayObtainStyledAttributes.getString(index);
                        break;
                    case 6:
                        this.f30768D = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f30768D);
                        break;
                    case 7:
                        this.f30769E = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f30769E);
                        break;
                    case 8:
                        this.f30775K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30775K);
                        break;
                    case 9:
                        this.f30829w = C8839c.m11563m(typedArrayObtainStyledAttributes, index, this.f30829w);
                        break;
                    case 10:
                        this.f30828v = C8839c.m11563m(typedArrayObtainStyledAttributes, index, this.f30828v);
                        break;
                    case 11:
                        this.f30781Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30781Q);
                        break;
                    case 12:
                        this.f30782R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30782R);
                        break;
                    case 13:
                        this.f30778N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30778N);
                        break;
                    case 14:
                        this.f30780P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30780P);
                        break;
                    case 15:
                        this.f30783S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30783S);
                        break;
                    case 16:
                        this.f30779O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30779O);
                        break;
                    case 17:
                        this.f30799e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f30799e);
                        break;
                    case 18:
                        this.f30801f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f30801f);
                        break;
                    case 19:
                        this.f30803g = typedArrayObtainStyledAttributes.getFloat(index, this.f30803g);
                        break;
                    case 20:
                        this.f30830x = typedArrayObtainStyledAttributes.getFloat(index, this.f30830x);
                        break;
                    case 21:
                        this.f30797d = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f30797d);
                        break;
                    case 22:
                        this.f30795c = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f30795c);
                        break;
                    case 23:
                        this.f30771G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30771G);
                        break;
                    case 24:
                        this.f30807i = C8839c.m11563m(typedArrayObtainStyledAttributes, index, this.f30807i);
                        break;
                    case 25:
                        this.f30809j = C8839c.m11563m(typedArrayObtainStyledAttributes, index, this.f30809j);
                        break;
                    case 26:
                        this.f30770F = typedArrayObtainStyledAttributes.getInt(index, this.f30770F);
                        break;
                    case 27:
                        this.f30772H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30772H);
                        break;
                    case 28:
                        this.f30811k = C8839c.m11563m(typedArrayObtainStyledAttributes, index, this.f30811k);
                        break;
                    case 29:
                        this.f30813l = C8839c.m11563m(typedArrayObtainStyledAttributes, index, this.f30813l);
                        break;
                    case 30:
                        this.f30776L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30776L);
                        break;
                    case 31:
                        this.f30826t = C8839c.m11563m(typedArrayObtainStyledAttributes, index, this.f30826t);
                        break;
                    case 32:
                        this.f30827u = C8839c.m11563m(typedArrayObtainStyledAttributes, index, this.f30827u);
                        break;
                    case 33:
                        this.f30773I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30773I);
                        break;
                    case 34:
                        this.f30817n = C8839c.m11563m(typedArrayObtainStyledAttributes, index, this.f30817n);
                        break;
                    case 35:
                        this.f30815m = C8839c.m11563m(typedArrayObtainStyledAttributes, index, this.f30815m);
                        break;
                    case 36:
                        this.f30831y = typedArrayObtainStyledAttributes.getFloat(index, this.f30831y);
                        break;
                    case 37:
                        this.f30786V = typedArrayObtainStyledAttributes.getFloat(index, this.f30786V);
                        break;
                    case 38:
                        this.f30785U = typedArrayObtainStyledAttributes.getFloat(index, this.f30785U);
                        break;
                    case 39:
                        this.f30787W = typedArrayObtainStyledAttributes.getInt(index, this.f30787W);
                        break;
                    case 40:
                        this.f30788X = typedArrayObtainStyledAttributes.getInt(index, this.f30788X);
                        break;
                    case 41:
                        C8839c.m11564n(this, typedArrayObtainStyledAttributes, index, 0);
                        break;
                    case 42:
                        C8839c.m11564n(this, typedArrayObtainStyledAttributes, index, 1);
                        break;
                    default:
                        switch (i11) {
                            case 61:
                                this.f30765A = C8839c.m11563m(typedArrayObtainStyledAttributes, index, this.f30765A);
                                break;
                            case 62:
                                this.f30766B = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30766B);
                                break;
                            case 63:
                                this.f30767C = typedArrayObtainStyledAttributes.getFloat(index, this.f30767C);
                                break;
                            default:
                                switch (i11) {
                                    case 69:
                                        this.f30800e0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case 70:
                                        this.f30802f0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case 71:
                                        break;
                                    case 72:
                                        this.f30804g0 = typedArrayObtainStyledAttributes.getInt(index, this.f30804g0);
                                        break;
                                    case 73:
                                        this.f30806h0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30806h0);
                                        break;
                                    case 74:
                                        this.f30812k0 = typedArrayObtainStyledAttributes.getString(index);
                                        break;
                                    case 75:
                                        this.f30820o0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f30820o0);
                                        break;
                                    case 76:
                                        this.f30822p0 = typedArrayObtainStyledAttributes.getInt(index, this.f30822p0);
                                        break;
                                    case 77:
                                        this.f30824r = C8839c.m11563m(typedArrayObtainStyledAttributes, index, this.f30824r);
                                        break;
                                    case 78:
                                        this.f30825s = C8839c.m11563m(typedArrayObtainStyledAttributes, index, this.f30825s);
                                        break;
                                    case 79:
                                        this.f30784T = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30784T);
                                        break;
                                    case 80:
                                        this.f30777M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30777M);
                                        break;
                                    case 81:
                                        this.f30789Y = typedArrayObtainStyledAttributes.getInt(index, this.f30789Y);
                                        break;
                                    case 82:
                                        this.f30790Z = typedArrayObtainStyledAttributes.getInt(index, this.f30790Z);
                                        break;
                                    case 83:
                                        this.f30794b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30794b0);
                                        break;
                                    case 84:
                                        this.f30792a0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30792a0);
                                        break;
                                    case 85:
                                        this.f30798d0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30798d0);
                                        break;
                                    case 86:
                                        this.f30796c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30796c0);
                                        break;
                                    case 87:
                                        this.f30816m0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f30816m0);
                                        break;
                                    case 88:
                                        this.f30818n0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f30818n0);
                                        break;
                                    case 89:
                                        this.f30814l0 = typedArrayObtainStyledAttributes.getString(index);
                                        break;
                                    case 90:
                                        this.f30805h = typedArrayObtainStyledAttributes.getBoolean(index, this.f30805h);
                                        break;
                                    case 91:
                                        Integer.toHexString(index);
                                        sparseIntArray.get(index);
                                        break;
                                    default:
                                        Integer.toHexString(index);
                                        sparseIntArray.get(index);
                                        break;
                                }
                                break;
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.c$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: n */
        public static final SparseIntArray f30833n;

        /* JADX INFO: renamed from: a */
        public boolean f30834a;

        /* JADX INFO: renamed from: b */
        public int f30835b;

        /* JADX INFO: renamed from: c */
        public int f30836c;

        /* JADX INFO: renamed from: d */
        public String f30837d;

        /* JADX INFO: renamed from: e */
        public int f30838e;

        /* JADX INFO: renamed from: f */
        public int f30839f;

        /* JADX INFO: renamed from: g */
        public float f30840g;

        /* JADX INFO: renamed from: h */
        public float f30841h;

        /* JADX INFO: renamed from: i */
        public float f30842i;

        /* JADX INFO: renamed from: j */
        public int f30843j;

        /* JADX INFO: renamed from: k */
        public String f30844k;

        /* JADX INFO: renamed from: l */
        public int f30845l;

        /* JADX INFO: renamed from: m */
        public int f30846m;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f30833n = sparseIntArray;
            sparseIntArray.append(3, 1);
            sparseIntArray.append(5, 2);
            sparseIntArray.append(9, 3);
            sparseIntArray.append(2, 4);
            sparseIntArray.append(1, 5);
            sparseIntArray.append(0, 6);
            sparseIntArray.append(4, 7);
            sparseIntArray.append(8, 8);
            sparseIntArray.append(7, 9);
            sparseIntArray.append(6, 10);
        }

        /* JADX INFO: renamed from: a */
        public final void m11587a(c cVar) {
            this.f30834a = cVar.f30834a;
            this.f30835b = cVar.f30835b;
            this.f30837d = cVar.f30837d;
            this.f30838e = cVar.f30838e;
            this.f30839f = cVar.f30839f;
            this.f30841h = cVar.f30841h;
            this.f30840g = cVar.f30840g;
        }

        /* JADX INFO: renamed from: b */
        public final void m11588b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C18632d.f60071m);
            this.f30834a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                switch (f30833n.get(index)) {
                    case 1:
                        this.f30841h = typedArrayObtainStyledAttributes.getFloat(index, this.f30841h);
                        break;
                    case 2:
                        this.f30838e = typedArrayObtainStyledAttributes.getInt(index, this.f30838e);
                        break;
                    case 3:
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            this.f30837d = typedArrayObtainStyledAttributes.getString(index);
                        } else {
                            this.f30837d = C7576c.f25754c[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                        }
                        break;
                    case 4:
                        this.f30839f = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.f30835b = C8839c.m11563m(typedArrayObtainStyledAttributes, index, this.f30835b);
                        break;
                    case 6:
                        this.f30836c = typedArrayObtainStyledAttributes.getInteger(index, this.f30836c);
                        break;
                    case 7:
                        this.f30840g = typedArrayObtainStyledAttributes.getFloat(index, this.f30840g);
                        break;
                    case 8:
                        this.f30843j = typedArrayObtainStyledAttributes.getInteger(index, this.f30843j);
                        break;
                    case 9:
                        this.f30842i = typedArrayObtainStyledAttributes.getFloat(index, this.f30842i);
                        break;
                    case 10:
                        int i11 = typedArrayObtainStyledAttributes.peekValue(index).type;
                        if (i11 == 1) {
                            int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            this.f30846m = resourceId;
                            if (resourceId != -1) {
                                this.f30845l = -2;
                            }
                        } else if (i11 == 3) {
                            String string = typedArrayObtainStyledAttributes.getString(index);
                            this.f30844k = string;
                            if (string.indexOf("/") > 0) {
                                this.f30846m = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                this.f30845l = -2;
                            } else {
                                this.f30845l = -1;
                            }
                        } else {
                            this.f30845l = typedArrayObtainStyledAttributes.getInteger(index, this.f30846m);
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.c$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d {

        /* JADX INFO: renamed from: a */
        public boolean f30847a;

        /* JADX INFO: renamed from: b */
        public int f30848b;

        /* JADX INFO: renamed from: c */
        public int f30849c;

        /* JADX INFO: renamed from: d */
        public float f30850d;

        /* JADX INFO: renamed from: e */
        public float f30851e;

        /* JADX INFO: renamed from: a */
        public final void m11589a(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C18632d.f60077s);
            this.f30847a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 1) {
                    this.f30850d = typedArrayObtainStyledAttributes.getFloat(index, this.f30850d);
                } else if (index == 0) {
                    int i11 = typedArrayObtainStyledAttributes.getInt(index, this.f30848b);
                    this.f30848b = i11;
                    this.f30848b = C8839c.f30735g[i11];
                } else if (index == 4) {
                    this.f30849c = typedArrayObtainStyledAttributes.getInt(index, this.f30849c);
                } else if (index == 3) {
                    this.f30851e = typedArrayObtainStyledAttributes.getFloat(index, this.f30851e);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.c$e */
    /* JADX INFO: compiled from: MusicApp */
    public static class e {

        /* JADX INFO: renamed from: o */
        public static final SparseIntArray f30852o;

        /* JADX INFO: renamed from: a */
        public boolean f30853a;

        /* JADX INFO: renamed from: b */
        public float f30854b;

        /* JADX INFO: renamed from: c */
        public float f30855c;

        /* JADX INFO: renamed from: d */
        public float f30856d;

        /* JADX INFO: renamed from: e */
        public float f30857e;

        /* JADX INFO: renamed from: f */
        public float f30858f;

        /* JADX INFO: renamed from: g */
        public float f30859g;

        /* JADX INFO: renamed from: h */
        public float f30860h;

        /* JADX INFO: renamed from: i */
        public int f30861i;

        /* JADX INFO: renamed from: j */
        public float f30862j;

        /* JADX INFO: renamed from: k */
        public float f30863k;

        /* JADX INFO: renamed from: l */
        public float f30864l;

        /* JADX INFO: renamed from: m */
        public boolean f30865m;

        /* JADX INFO: renamed from: n */
        public float f30866n;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f30852o = sparseIntArray;
            sparseIntArray.append(6, 1);
            sparseIntArray.append(7, 2);
            sparseIntArray.append(8, 3);
            sparseIntArray.append(4, 4);
            sparseIntArray.append(5, 5);
            sparseIntArray.append(0, 6);
            sparseIntArray.append(1, 7);
            sparseIntArray.append(2, 8);
            sparseIntArray.append(3, 9);
            sparseIntArray.append(9, 10);
            sparseIntArray.append(10, 11);
            sparseIntArray.append(11, 12);
        }

        /* JADX INFO: renamed from: a */
        public final void m11590a(e eVar) {
            this.f30853a = eVar.f30853a;
            this.f30854b = eVar.f30854b;
            this.f30855c = eVar.f30855c;
            this.f30856d = eVar.f30856d;
            this.f30857e = eVar.f30857e;
            this.f30858f = eVar.f30858f;
            this.f30859g = eVar.f30859g;
            this.f30860h = eVar.f30860h;
            this.f30861i = eVar.f30861i;
            this.f30862j = eVar.f30862j;
            this.f30863k = eVar.f30863k;
            this.f30864l = eVar.f30864l;
            this.f30865m = eVar.f30865m;
            this.f30866n = eVar.f30866n;
        }

        /* JADX INFO: renamed from: b */
        public final void m11591b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C18632d.f60080v);
            this.f30853a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                switch (f30852o.get(index)) {
                    case 1:
                        this.f30854b = typedArrayObtainStyledAttributes.getFloat(index, this.f30854b);
                        break;
                    case 2:
                        this.f30855c = typedArrayObtainStyledAttributes.getFloat(index, this.f30855c);
                        break;
                    case 3:
                        this.f30856d = typedArrayObtainStyledAttributes.getFloat(index, this.f30856d);
                        break;
                    case 4:
                        this.f30857e = typedArrayObtainStyledAttributes.getFloat(index, this.f30857e);
                        break;
                    case 5:
                        this.f30858f = typedArrayObtainStyledAttributes.getFloat(index, this.f30858f);
                        break;
                    case 6:
                        this.f30859g = typedArrayObtainStyledAttributes.getDimension(index, this.f30859g);
                        break;
                    case 7:
                        this.f30860h = typedArrayObtainStyledAttributes.getDimension(index, this.f30860h);
                        break;
                    case 8:
                        this.f30862j = typedArrayObtainStyledAttributes.getDimension(index, this.f30862j);
                        break;
                    case 9:
                        this.f30863k = typedArrayObtainStyledAttributes.getDimension(index, this.f30863k);
                        break;
                    case 10:
                        this.f30864l = typedArrayObtainStyledAttributes.getDimension(index, this.f30864l);
                        break;
                    case 11:
                        this.f30865m = true;
                        this.f30866n = typedArrayObtainStyledAttributes.getDimension(index, this.f30866n);
                        break;
                    case 12:
                        this.f30861i = C8839c.m11563m(typedArrayObtainStyledAttributes, index, this.f30861i);
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f30736h = sparseIntArray;
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        f30737i = sparseIntArray2;
        sparseIntArray.append(82, 25);
        sparseIntArray.append(83, 26);
        sparseIntArray.append(85, 29);
        sparseIntArray.append(86, 30);
        sparseIntArray.append(92, 36);
        sparseIntArray.append(91, 35);
        sparseIntArray.append(63, 4);
        sparseIntArray.append(62, 3);
        sparseIntArray.append(58, 1);
        sparseIntArray.append(60, 91);
        sparseIntArray.append(59, 92);
        sparseIntArray.append(101, 6);
        sparseIntArray.append(102, 7);
        sparseIntArray.append(70, 17);
        sparseIntArray.append(71, 18);
        sparseIntArray.append(72, 19);
        sparseIntArray.append(54, 99);
        sparseIntArray.append(0, 27);
        sparseIntArray.append(87, 32);
        sparseIntArray.append(88, 33);
        sparseIntArray.append(69, 10);
        sparseIntArray.append(68, 9);
        sparseIntArray.append(106, 13);
        sparseIntArray.append(109, 16);
        sparseIntArray.append(107, 14);
        sparseIntArray.append(104, 11);
        sparseIntArray.append(108, 15);
        sparseIntArray.append(105, 12);
        sparseIntArray.append(95, 40);
        sparseIntArray.append(80, 39);
        sparseIntArray.append(79, 41);
        sparseIntArray.append(94, 42);
        sparseIntArray.append(78, 20);
        sparseIntArray.append(93, 37);
        sparseIntArray.append(67, 5);
        sparseIntArray.append(81, 87);
        sparseIntArray.append(90, 87);
        sparseIntArray.append(84, 87);
        sparseIntArray.append(61, 87);
        sparseIntArray.append(57, 87);
        sparseIntArray.append(5, 24);
        sparseIntArray.append(7, 28);
        sparseIntArray.append(23, 31);
        sparseIntArray.append(24, 8);
        sparseIntArray.append(6, 34);
        sparseIntArray.append(8, 2);
        sparseIntArray.append(3, 23);
        sparseIntArray.append(4, 21);
        sparseIntArray.append(96, 95);
        sparseIntArray.append(73, 96);
        sparseIntArray.append(2, 22);
        sparseIntArray.append(13, 43);
        sparseIntArray.append(26, 44);
        sparseIntArray.append(21, 45);
        sparseIntArray.append(22, 46);
        sparseIntArray.append(20, 60);
        sparseIntArray.append(18, 47);
        sparseIntArray.append(19, 48);
        sparseIntArray.append(14, 49);
        sparseIntArray.append(15, 50);
        sparseIntArray.append(16, 51);
        sparseIntArray.append(17, 52);
        sparseIntArray.append(25, 53);
        sparseIntArray.append(97, 54);
        sparseIntArray.append(74, 55);
        sparseIntArray.append(98, 56);
        sparseIntArray.append(75, 57);
        sparseIntArray.append(99, 58);
        sparseIntArray.append(76, 59);
        sparseIntArray.append(64, 61);
        sparseIntArray.append(66, 62);
        sparseIntArray.append(65, 63);
        sparseIntArray.append(28, 64);
        sparseIntArray.append(121, 65);
        sparseIntArray.append(35, 66);
        sparseIntArray.append(122, 67);
        sparseIntArray.append(113, 79);
        sparseIntArray.append(1, 38);
        sparseIntArray.append(112, 68);
        sparseIntArray.append(100, 69);
        sparseIntArray.append(77, 70);
        sparseIntArray.append(111, 97);
        sparseIntArray.append(32, 71);
        sparseIntArray.append(30, 72);
        sparseIntArray.append(31, 73);
        sparseIntArray.append(33, 74);
        sparseIntArray.append(29, 75);
        sparseIntArray.append(114, 76);
        sparseIntArray.append(89, 77);
        sparseIntArray.append(C13449BR.elapsedTimeFormatted, 78);
        sparseIntArray.append(56, 80);
        sparseIntArray.append(55, 81);
        sparseIntArray.append(C13449BR.displayTextTitle, 82);
        sparseIntArray.append(120, 83);
        sparseIntArray.append(C13449BR.duration, 84);
        sparseIntArray.append(C13449BR.drawableResId, 85);
        sparseIntArray.append(C13449BR.downloaded, 86);
        sparseIntArray2.append(85, 6);
        sparseIntArray2.append(85, 7);
        sparseIntArray2.append(0, 27);
        sparseIntArray2.append(89, 13);
        sparseIntArray2.append(92, 16);
        sparseIntArray2.append(90, 14);
        sparseIntArray2.append(87, 11);
        sparseIntArray2.append(91, 15);
        sparseIntArray2.append(88, 12);
        sparseIntArray2.append(78, 40);
        sparseIntArray2.append(71, 39);
        sparseIntArray2.append(70, 41);
        sparseIntArray2.append(77, 42);
        sparseIntArray2.append(69, 20);
        sparseIntArray2.append(76, 37);
        sparseIntArray2.append(60, 5);
        sparseIntArray2.append(72, 87);
        sparseIntArray2.append(75, 87);
        sparseIntArray2.append(73, 87);
        sparseIntArray2.append(57, 87);
        sparseIntArray2.append(56, 87);
        sparseIntArray2.append(5, 24);
        sparseIntArray2.append(7, 28);
        sparseIntArray2.append(23, 31);
        sparseIntArray2.append(24, 8);
        sparseIntArray2.append(6, 34);
        sparseIntArray2.append(8, 2);
        sparseIntArray2.append(3, 23);
        sparseIntArray2.append(4, 21);
        sparseIntArray2.append(79, 95);
        sparseIntArray2.append(64, 96);
        sparseIntArray2.append(2, 22);
        sparseIntArray2.append(13, 43);
        sparseIntArray2.append(26, 44);
        sparseIntArray2.append(21, 45);
        sparseIntArray2.append(22, 46);
        sparseIntArray2.append(20, 60);
        sparseIntArray2.append(18, 47);
        sparseIntArray2.append(19, 48);
        sparseIntArray2.append(14, 49);
        sparseIntArray2.append(15, 50);
        sparseIntArray2.append(16, 51);
        sparseIntArray2.append(17, 52);
        sparseIntArray2.append(25, 53);
        sparseIntArray2.append(80, 54);
        sparseIntArray2.append(65, 55);
        sparseIntArray2.append(81, 56);
        sparseIntArray2.append(66, 57);
        sparseIntArray2.append(82, 58);
        sparseIntArray2.append(67, 59);
        sparseIntArray2.append(59, 62);
        sparseIntArray2.append(58, 63);
        sparseIntArray2.append(28, 64);
        sparseIntArray2.append(105, 65);
        sparseIntArray2.append(34, 66);
        sparseIntArray2.append(106, 67);
        sparseIntArray2.append(96, 79);
        sparseIntArray2.append(1, 38);
        sparseIntArray2.append(97, 98);
        sparseIntArray2.append(95, 68);
        sparseIntArray2.append(83, 69);
        sparseIntArray2.append(68, 70);
        sparseIntArray2.append(32, 71);
        sparseIntArray2.append(30, 72);
        sparseIntArray2.append(31, 73);
        sparseIntArray2.append(33, 74);
        sparseIntArray2.append(29, 75);
        sparseIntArray2.append(98, 76);
        sparseIntArray2.append(74, 77);
        sparseIntArray2.append(107, 78);
        sparseIntArray2.append(55, 80);
        sparseIntArray2.append(54, 81);
        sparseIntArray2.append(100, 82);
        sparseIntArray2.append(104, 83);
        sparseIntArray2.append(103, 84);
        sparseIntArray2.append(102, 85);
        sparseIntArray2.append(101, 86);
        sparseIntArray2.append(94, 97);
    }

    /* JADX INFO: renamed from: d */
    public static a m11560d(Context context, XmlResourceParser xmlResourceParser) {
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlResourceParser);
        a aVar = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSetAsAttributeSet, C18632d.f60062d);
        m11566p(aVar, typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        return aVar;
    }

    /* JADX INFO: renamed from: g */
    public static int[] m11561g(Barrier barrier, String str) {
        int iIntValue;
        String[] strArrSplit = str.split(",");
        Context context = barrier.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i10 = 0;
        int i11 = 0;
        while (i10 < strArrSplit.length) {
            String strTrim = strArrSplit[i10].trim();
            Integer num = null;
            try {
                iIntValue = C18631c.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && barrier.isInEditMode() && (barrier.getParent() instanceof ConstraintLayout)) {
                ConstraintLayout constraintLayout = (ConstraintLayout) barrier.getParent();
                if (strTrim != null) {
                    HashMap<String, Integer> map = constraintLayout.f30637y;
                    if (map != null && map.containsKey(strTrim)) {
                        num = constraintLayout.f30637y.get(strTrim);
                    }
                } else {
                    constraintLayout.getClass();
                }
                if (num != null && (num instanceof Integer)) {
                    iIntValue = num.intValue();
                }
            }
            iArr[i11] = iIntValue;
            i10++;
            i11++;
        }
        return i11 != strArrSplit.length ? Arrays.copyOf(iArr, i11) : iArr;
    }

    /* JADX INFO: renamed from: h */
    public static a m11562h(Context context, AttributeSet attributeSet, boolean z10) {
        a aVar = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z10 ? C18632d.f60062d : C18632d.f60059a);
        if (z10) {
            m11566p(aVar, typedArrayObtainStyledAttributes);
        } else {
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            int i10 = 0;
            while (true) {
                b bVar = aVar.f30748e;
                if (i10 < indexCount) {
                    int index = typedArrayObtainStyledAttributes.getIndex(i10);
                    d dVar = aVar.f30746c;
                    e eVar = aVar.f30749f;
                    c cVar = aVar.f30747d;
                    if (index != 1 && 23 != index && 24 != index) {
                        cVar.f30834a = true;
                        bVar.f30793b = true;
                        dVar.f30847a = true;
                        eVar.f30853a = true;
                    }
                    SparseIntArray sparseIntArray = f30736h;
                    switch (sparseIntArray.get(index)) {
                        case 1:
                            bVar.f30823q = m11563m(typedArrayObtainStyledAttributes, index, bVar.f30823q);
                            break;
                        case 2:
                            bVar.f30774J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f30774J);
                            break;
                        case 3:
                            bVar.f30821p = m11563m(typedArrayObtainStyledAttributes, index, bVar.f30821p);
                            break;
                        case 4:
                            bVar.f30819o = m11563m(typedArrayObtainStyledAttributes, index, bVar.f30819o);
                            break;
                        case 5:
                            bVar.f30832z = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 6:
                            bVar.f30768D = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, bVar.f30768D);
                            break;
                        case 7:
                            bVar.f30769E = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, bVar.f30769E);
                            break;
                        case 8:
                            bVar.f30775K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f30775K);
                            break;
                        case 9:
                            bVar.f30829w = m11563m(typedArrayObtainStyledAttributes, index, bVar.f30829w);
                            break;
                        case 10:
                            bVar.f30828v = m11563m(typedArrayObtainStyledAttributes, index, bVar.f30828v);
                            break;
                        case 11:
                            bVar.f30781Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f30781Q);
                            break;
                        case 12:
                            bVar.f30782R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f30782R);
                            break;
                        case 13:
                            bVar.f30778N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f30778N);
                            break;
                        case 14:
                            bVar.f30780P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f30780P);
                            break;
                        case 15:
                            bVar.f30783S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f30783S);
                            break;
                        case 16:
                            bVar.f30779O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f30779O);
                            break;
                        case 17:
                            bVar.f30799e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, bVar.f30799e);
                            break;
                        case 18:
                            bVar.f30801f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, bVar.f30801f);
                            break;
                        case 19:
                            bVar.f30803g = typedArrayObtainStyledAttributes.getFloat(index, bVar.f30803g);
                            break;
                        case 20:
                            bVar.f30830x = typedArrayObtainStyledAttributes.getFloat(index, bVar.f30830x);
                            break;
                        case 21:
                            bVar.f30797d = typedArrayObtainStyledAttributes.getLayoutDimension(index, bVar.f30797d);
                            break;
                        case 22:
                            int i11 = typedArrayObtainStyledAttributes.getInt(index, dVar.f30848b);
                            dVar.f30848b = i11;
                            dVar.f30848b = f30735g[i11];
                            break;
                        case 23:
                            bVar.f30795c = typedArrayObtainStyledAttributes.getLayoutDimension(index, bVar.f30795c);
                            break;
                        case 24:
                            bVar.f30771G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f30771G);
                            break;
                        case 25:
                            bVar.f30807i = m11563m(typedArrayObtainStyledAttributes, index, bVar.f30807i);
                            break;
                        case 26:
                            bVar.f30809j = m11563m(typedArrayObtainStyledAttributes, index, bVar.f30809j);
                            break;
                        case 27:
                            bVar.f30770F = typedArrayObtainStyledAttributes.getInt(index, bVar.f30770F);
                            break;
                        case 28:
                            bVar.f30772H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f30772H);
                            break;
                        case 29:
                            bVar.f30811k = m11563m(typedArrayObtainStyledAttributes, index, bVar.f30811k);
                            break;
                        case 30:
                            bVar.f30813l = m11563m(typedArrayObtainStyledAttributes, index, bVar.f30813l);
                            break;
                        case 31:
                            bVar.f30776L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f30776L);
                            break;
                        case 32:
                            bVar.f30826t = m11563m(typedArrayObtainStyledAttributes, index, bVar.f30826t);
                            break;
                        case 33:
                            bVar.f30827u = m11563m(typedArrayObtainStyledAttributes, index, bVar.f30827u);
                            break;
                        case 34:
                            bVar.f30773I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f30773I);
                            break;
                        case 35:
                            bVar.f30817n = m11563m(typedArrayObtainStyledAttributes, index, bVar.f30817n);
                            break;
                        case 36:
                            bVar.f30815m = m11563m(typedArrayObtainStyledAttributes, index, bVar.f30815m);
                            break;
                        case 37:
                            bVar.f30831y = typedArrayObtainStyledAttributes.getFloat(index, bVar.f30831y);
                            break;
                        case 38:
                            aVar.f30744a = typedArrayObtainStyledAttributes.getResourceId(index, aVar.f30744a);
                            break;
                        case 39:
                            bVar.f30786V = typedArrayObtainStyledAttributes.getFloat(index, bVar.f30786V);
                            break;
                        case 40:
                            bVar.f30785U = typedArrayObtainStyledAttributes.getFloat(index, bVar.f30785U);
                            break;
                        case 41:
                            bVar.f30787W = typedArrayObtainStyledAttributes.getInt(index, bVar.f30787W);
                            break;
                        case 42:
                            bVar.f30788X = typedArrayObtainStyledAttributes.getInt(index, bVar.f30788X);
                            break;
                        case 43:
                            dVar.f30850d = typedArrayObtainStyledAttributes.getFloat(index, dVar.f30850d);
                            break;
                        case 44:
                            eVar.f30865m = true;
                            eVar.f30866n = typedArrayObtainStyledAttributes.getDimension(index, eVar.f30866n);
                            break;
                        case 45:
                            eVar.f30855c = typedArrayObtainStyledAttributes.getFloat(index, eVar.f30855c);
                            break;
                        case 46:
                            eVar.f30856d = typedArrayObtainStyledAttributes.getFloat(index, eVar.f30856d);
                            break;
                        case 47:
                            eVar.f30857e = typedArrayObtainStyledAttributes.getFloat(index, eVar.f30857e);
                            break;
                        case 48:
                            eVar.f30858f = typedArrayObtainStyledAttributes.getFloat(index, eVar.f30858f);
                            break;
                        case 49:
                            eVar.f30859g = typedArrayObtainStyledAttributes.getDimension(index, eVar.f30859g);
                            break;
                        case 50:
                            eVar.f30860h = typedArrayObtainStyledAttributes.getDimension(index, eVar.f30860h);
                            break;
                        case 51:
                            eVar.f30862j = typedArrayObtainStyledAttributes.getDimension(index, eVar.f30862j);
                            break;
                        case 52:
                            eVar.f30863k = typedArrayObtainStyledAttributes.getDimension(index, eVar.f30863k);
                            break;
                        case 53:
                            eVar.f30864l = typedArrayObtainStyledAttributes.getDimension(index, eVar.f30864l);
                            break;
                        case 54:
                            bVar.f30789Y = typedArrayObtainStyledAttributes.getInt(index, bVar.f30789Y);
                            break;
                        case 55:
                            bVar.f30790Z = typedArrayObtainStyledAttributes.getInt(index, bVar.f30790Z);
                            break;
                        case 56:
                            bVar.f30792a0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f30792a0);
                            break;
                        case 57:
                            bVar.f30794b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f30794b0);
                            break;
                        case 58:
                            bVar.f30796c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f30796c0);
                            break;
                        case 59:
                            bVar.f30798d0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f30798d0);
                            break;
                        case 60:
                            eVar.f30854b = typedArrayObtainStyledAttributes.getFloat(index, eVar.f30854b);
                            break;
                        case 61:
                            bVar.f30765A = m11563m(typedArrayObtainStyledAttributes, index, bVar.f30765A);
                            break;
                        case 62:
                            bVar.f30766B = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f30766B);
                            break;
                        case 63:
                            bVar.f30767C = typedArrayObtainStyledAttributes.getFloat(index, bVar.f30767C);
                            break;
                        case 64:
                            cVar.f30835b = m11563m(typedArrayObtainStyledAttributes, index, cVar.f30835b);
                            break;
                        case 65:
                            if (typedArrayObtainStyledAttributes.peekValue(index).type != 3) {
                                cVar.f30837d = C7576c.f25754c[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                            } else {
                                cVar.f30837d = typedArrayObtainStyledAttributes.getString(index);
                            }
                            break;
                        case 66:
                            cVar.f30839f = typedArrayObtainStyledAttributes.getInt(index, 0);
                            break;
                        case 67:
                            cVar.f30841h = typedArrayObtainStyledAttributes.getFloat(index, cVar.f30841h);
                            break;
                        case 68:
                            dVar.f30851e = typedArrayObtainStyledAttributes.getFloat(index, dVar.f30851e);
                            break;
                        case 69:
                            bVar.f30800e0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                            break;
                        case 70:
                            bVar.f30802f0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                            break;
                        case 71:
                            break;
                        case 72:
                            bVar.f30804g0 = typedArrayObtainStyledAttributes.getInt(index, bVar.f30804g0);
                            break;
                        case 73:
                            bVar.f30806h0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f30806h0);
                            break;
                        case 74:
                            bVar.f30812k0 = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 75:
                            bVar.f30820o0 = typedArrayObtainStyledAttributes.getBoolean(index, bVar.f30820o0);
                            break;
                        case 76:
                            cVar.f30838e = typedArrayObtainStyledAttributes.getInt(index, cVar.f30838e);
                            break;
                        case 77:
                            bVar.f30814l0 = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 78:
                            dVar.f30849c = typedArrayObtainStyledAttributes.getInt(index, dVar.f30849c);
                            break;
                        case 79:
                            cVar.f30840g = typedArrayObtainStyledAttributes.getFloat(index, cVar.f30840g);
                            break;
                        case 80:
                            bVar.f30816m0 = typedArrayObtainStyledAttributes.getBoolean(index, bVar.f30816m0);
                            break;
                        case 81:
                            bVar.f30818n0 = typedArrayObtainStyledAttributes.getBoolean(index, bVar.f30818n0);
                            break;
                        case 82:
                            cVar.f30836c = typedArrayObtainStyledAttributes.getInteger(index, cVar.f30836c);
                            break;
                        case 83:
                            eVar.f30861i = m11563m(typedArrayObtainStyledAttributes, index, eVar.f30861i);
                            break;
                        case 84:
                            cVar.f30843j = typedArrayObtainStyledAttributes.getInteger(index, cVar.f30843j);
                            break;
                        case 85:
                            cVar.f30842i = typedArrayObtainStyledAttributes.getFloat(index, cVar.f30842i);
                            break;
                        case 86:
                            int i12 = typedArrayObtainStyledAttributes.peekValue(index).type;
                            if (i12 == 1) {
                                int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                cVar.f30846m = resourceId;
                                if (resourceId != -1) {
                                    cVar.f30845l = -2;
                                }
                            } else if (i12 != 3) {
                                cVar.f30845l = typedArrayObtainStyledAttributes.getInteger(index, cVar.f30846m);
                            } else {
                                String string = typedArrayObtainStyledAttributes.getString(index);
                                cVar.f30844k = string;
                                if (string.indexOf("/") <= 0) {
                                    cVar.f30845l = -1;
                                } else {
                                    cVar.f30846m = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                    cVar.f30845l = -2;
                                }
                            }
                            break;
                        case 87:
                            Integer.toHexString(index);
                            sparseIntArray.get(index);
                            break;
                        case 88:
                        case 89:
                        case 90:
                        default:
                            Integer.toHexString(index);
                            sparseIntArray.get(index);
                            break;
                        case 91:
                            bVar.f30824r = m11563m(typedArrayObtainStyledAttributes, index, bVar.f30824r);
                            break;
                        case 92:
                            bVar.f30825s = m11563m(typedArrayObtainStyledAttributes, index, bVar.f30825s);
                            break;
                        case 93:
                            bVar.f30777M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f30777M);
                            break;
                        case 94:
                            bVar.f30784T = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f30784T);
                            break;
                        case 95:
                            m11564n(bVar, typedArrayObtainStyledAttributes, index, 0);
                            break;
                        case 96:
                            m11564n(bVar, typedArrayObtainStyledAttributes, index, 1);
                            break;
                        case 97:
                            bVar.f30822p0 = typedArrayObtainStyledAttributes.getInt(index, bVar.f30822p0);
                            break;
                    }
                    i10++;
                } else if (bVar.f30812k0 != null) {
                    bVar.f30810j0 = null;
                }
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return aVar;
    }

    /* JADX INFO: renamed from: m */
    public static int m11563m(TypedArray typedArray, int i10, int i11) {
        int resourceId = typedArray.getResourceId(i10, i11);
        return resourceId == -1 ? typedArray.getInt(i10, -1) : resourceId;
    }

    /* JADX WARN: Code duplicated, block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x0036  */
    /* JADX WARN: Code duplicated, block: B:22:0x003a  */
    /* JADX WARN: Code duplicated, block: B:24:0x003f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0044  */
    /* JADX WARN: Code duplicated, block: B:28:0x0048  */
    /* JADX WARN: Code duplicated, block: B:30:0x004c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0051  */
    /* JADX WARN: Code duplicated, block: B:34:0x0056  */
    /* JADX WARN: Code duplicated, block: B:36:0x005a  */
    /* JADX WARN: Code duplicated, block: B:38:0x005e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0067  */
    /* JADX INFO: renamed from: n */
    public static void m11564n(Object obj, TypedArray typedArray, int i10, int i11) {
        int dimensionPixelSize;
        a.C26088a c26088a;
        b bVar;
        ConstraintLayout.C8835b c8835b;
        if (obj == null) {
            return;
        }
        int i12 = typedArray.peekValue(i10).type;
        boolean z10 = true;
        int i13 = 0;
        if (i12 != 3) {
            if (i12 != 5) {
                dimensionPixelSize = typedArray.getInt(i10, 0);
                if (dimensionPixelSize == -4) {
                    i13 = -2;
                } else if (dimensionPixelSize == -3 || (dimensionPixelSize != -2 && dimensionPixelSize != -1)) {
                    z10 = false;
                }
                if (obj instanceof ConstraintLayout.C8835b) {
                    c8835b = (ConstraintLayout.C8835b) obj;
                    if (i11 == 0) {
                        ((ViewGroup.MarginLayoutParams) c8835b).width = i13;
                        c8835b.f30661W = z10;
                        return;
                    } else {
                        ((ViewGroup.MarginLayoutParams) c8835b).height = i13;
                        c8835b.f30662X = z10;
                        return;
                    }
                }
                if (obj instanceof b) {
                    bVar = (b) obj;
                    if (i11 == 0) {
                        bVar.f30795c = i13;
                        bVar.f30816m0 = z10;
                        return;
                    } else {
                        bVar.f30797d = i13;
                        bVar.f30818n0 = z10;
                        return;
                    }
                }
                if (obj instanceof a.C26088a) {
                    c26088a = (a.C26088a) obj;
                    if (i11 == 0) {
                        c26088a.m11581b(23, i13);
                        c26088a.m11583d(80, z10);
                        return;
                    } else {
                        c26088a.m11581b(21, i13);
                        c26088a.m11583d(81, z10);
                        return;
                    }
                }
                return;
            }
            dimensionPixelSize = typedArray.getDimensionPixelSize(i10, 0);
            z10 = false;
            i13 = dimensionPixelSize;
            if (obj instanceof ConstraintLayout.C8835b) {
                c8835b = (ConstraintLayout.C8835b) obj;
                if (i11 == 0) {
                    ((ViewGroup.MarginLayoutParams) c8835b).width = i13;
                    c8835b.f30661W = z10;
                    return;
                } else {
                    ((ViewGroup.MarginLayoutParams) c8835b).height = i13;
                    c8835b.f30662X = z10;
                    return;
                }
            }
            if (obj instanceof b) {
                bVar = (b) obj;
                if (i11 == 0) {
                    bVar.f30795c = i13;
                    bVar.f30816m0 = z10;
                    return;
                } else {
                    bVar.f30797d = i13;
                    bVar.f30818n0 = z10;
                    return;
                }
            }
            if (obj instanceof a.C26088a) {
                c26088a = (a.C26088a) obj;
                if (i11 == 0) {
                    c26088a.m11581b(23, i13);
                    c26088a.m11583d(80, z10);
                    return;
                } else {
                    c26088a.m11581b(21, i13);
                    c26088a.m11583d(81, z10);
                    return;
                }
            }
            return;
        }
        String string = typedArray.getString(i10);
        if (string == null) {
            return;
        }
        int iIndexOf = string.indexOf(61);
        int length = string.length();
        if (iIndexOf <= 0 || iIndexOf >= length - 1) {
            return;
        }
        String strSubstring = string.substring(0, iIndexOf);
        String strSubstring2 = string.substring(iIndexOf + 1);
        if (strSubstring2.length() > 0) {
            String strTrim = strSubstring.trim();
            String strTrim2 = strSubstring2.trim();
            if ("ratio".equalsIgnoreCase(strTrim)) {
                if (obj instanceof ConstraintLayout.C8835b) {
                    ConstraintLayout.C8835b c8835b2 = (ConstraintLayout.C8835b) obj;
                    if (i11 == 0) {
                        ((ViewGroup.MarginLayoutParams) c8835b2).width = 0;
                    } else {
                        ((ViewGroup.MarginLayoutParams) c8835b2).height = 0;
                    }
                    m11565o(c8835b2, strTrim2);
                    return;
                }
                if (obj instanceof b) {
                    ((b) obj).f30832z = strTrim2;
                    return;
                } else {
                    if (obj instanceof a.C26088a) {
                        ((a.C26088a) obj).m11582c(5, strTrim2);
                        return;
                    }
                    return;
                }
            }
            try {
                if ("weight".equalsIgnoreCase(strTrim)) {
                    float f10 = Float.parseFloat(strTrim2);
                    if (obj instanceof ConstraintLayout.C8835b) {
                        ConstraintLayout.C8835b c8835b3 = (ConstraintLayout.C8835b) obj;
                        if (i11 == 0) {
                            ((ViewGroup.MarginLayoutParams) c8835b3).width = 0;
                            c8835b3.f30646H = f10;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) c8835b3).height = 0;
                            c8835b3.f30647I = f10;
                            return;
                        }
                    }
                    if (obj instanceof b) {
                        b bVar2 = (b) obj;
                        if (i11 == 0) {
                            bVar2.f30795c = 0;
                            bVar2.f30786V = f10;
                            return;
                        } else {
                            bVar2.f30797d = 0;
                            bVar2.f30785U = f10;
                            return;
                        }
                    }
                    if (obj instanceof a.C26088a) {
                        a.C26088a c26088a2 = (a.C26088a) obj;
                        if (i11 == 0) {
                            c26088a2.m11581b(23, 0);
                            c26088a2.m11580a(f10, 39);
                            return;
                        } else {
                            c26088a2.m11581b(21, 0);
                            c26088a2.m11580a(f10, 40);
                            return;
                        }
                    }
                    return;
                }
                if ("parent".equalsIgnoreCase(strTrim)) {
                    float fMax = Math.max(0.0f, Math.min(1.0f, Float.parseFloat(strTrim2)));
                    if (obj instanceof ConstraintLayout.C8835b) {
                        ConstraintLayout.C8835b c8835b4 = (ConstraintLayout.C8835b) obj;
                        if (i11 == 0) {
                            ((ViewGroup.MarginLayoutParams) c8835b4).width = 0;
                            c8835b4.f30656R = fMax;
                            c8835b4.f30650L = 2;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) c8835b4).height = 0;
                            c8835b4.f30657S = fMax;
                            c8835b4.f30651M = 2;
                            return;
                        }
                    }
                    if (obj instanceof b) {
                        b bVar3 = (b) obj;
                        if (i11 == 0) {
                            bVar3.f30795c = 0;
                            bVar3.f30800e0 = fMax;
                            bVar3.f30789Y = 2;
                            return;
                        } else {
                            bVar3.f30797d = 0;
                            bVar3.f30802f0 = fMax;
                            bVar3.f30790Z = 2;
                            return;
                        }
                    }
                    if (obj instanceof a.C26088a) {
                        a.C26088a c26088a3 = (a.C26088a) obj;
                        if (i11 == 0) {
                            c26088a3.m11581b(23, 0);
                            c26088a3.m11581b(54, 2);
                        } else {
                            c26088a3.m11581b(21, 0);
                            c26088a3.m11581b(55, 2);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public static void m11565o(ConstraintLayout.C8835b c8835b, String str) {
        if (str != null) {
            int length = str.length();
            int iIndexOf = str.indexOf(44);
            int i10 = 0;
            int i11 = -1;
            if (iIndexOf > 0 && iIndexOf < length - 1) {
                String strSubstring = str.substring(0, iIndexOf);
                if (!strSubstring.equalsIgnoreCase("W")) {
                    i10 = strSubstring.equalsIgnoreCase("H") ? 1 : -1;
                }
                i11 = i10;
                i10 = iIndexOf + 1;
            }
            int iIndexOf2 = str.indexOf(58);
            try {
                if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                    String strSubstring2 = str.substring(i10);
                    if (strSubstring2.length() > 0) {
                        Float.parseFloat(strSubstring2);
                    }
                } else {
                    String strSubstring3 = str.substring(i10, iIndexOf2);
                    String strSubstring4 = str.substring(iIndexOf2 + 1);
                    if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                        float f10 = Float.parseFloat(strSubstring3);
                        float f11 = Float.parseFloat(strSubstring4);
                        if (f10 > 0.0f && f11 > 0.0f) {
                            if (i11 == 1) {
                                Math.abs(f11 / f10);
                            } else {
                                Math.abs(f10 / f11);
                            }
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        c8835b.f30645G = str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: p */
    public static void m11566p(a aVar, TypedArray typedArray) {
        int i10;
        int indexCount = typedArray.getIndexCount();
        a.C26088a c26088a = new a.C26088a();
        aVar.f30751h = c26088a;
        c cVar = aVar.f30747d;
        int i11 = 0;
        cVar.f30834a = false;
        b bVar = aVar.f30748e;
        bVar.f30793b = false;
        d dVar = aVar.f30746c;
        dVar.f30847a = false;
        e eVar = aVar.f30749f;
        eVar.f30853a = false;
        int i12 = 0;
        while (i12 < indexCount) {
            int index = typedArray.getIndex(i12);
            int i13 = f30737i.get(index);
            SparseIntArray sparseIntArray = f30736h;
            switch (i13) {
                case 2:
                    i10 = i11;
                    c26088a.m11581b(2, typedArray.getDimensionPixelSize(index, bVar.f30774J));
                    break;
                case 3:
                case 4:
                case 9:
                case 10:
                case 25:
                case 26:
                case 29:
                case 30:
                case 32:
                case 33:
                case 35:
                case 36:
                case 61:
                case 88:
                case 89:
                case 90:
                case 91:
                case 92:
                default:
                    Integer.toHexString(index);
                    sparseIntArray.get(index);
                    i10 = i11;
                    break;
                case 5:
                    i10 = i11;
                    c26088a.m11582c(5, typedArray.getString(index));
                    break;
                case 6:
                    i10 = i11;
                    c26088a.m11581b(6, typedArray.getDimensionPixelOffset(index, bVar.f30768D));
                    break;
                case 7:
                    i10 = i11;
                    c26088a.m11581b(7, typedArray.getDimensionPixelOffset(index, bVar.f30769E));
                    break;
                case 8:
                    i10 = i11;
                    c26088a.m11581b(8, typedArray.getDimensionPixelSize(index, bVar.f30775K));
                    break;
                case 11:
                    i10 = i11;
                    c26088a.m11581b(11, typedArray.getDimensionPixelSize(index, bVar.f30781Q));
                    break;
                case 12:
                    i10 = i11;
                    c26088a.m11581b(12, typedArray.getDimensionPixelSize(index, bVar.f30782R));
                    break;
                case 13:
                    i10 = i11;
                    c26088a.m11581b(13, typedArray.getDimensionPixelSize(index, bVar.f30778N));
                    break;
                case 14:
                    i10 = i11;
                    c26088a.m11581b(14, typedArray.getDimensionPixelSize(index, bVar.f30780P));
                    break;
                case 15:
                    i10 = i11;
                    c26088a.m11581b(15, typedArray.getDimensionPixelSize(index, bVar.f30783S));
                    break;
                case 16:
                    i10 = i11;
                    c26088a.m11581b(16, typedArray.getDimensionPixelSize(index, bVar.f30779O));
                    break;
                case 17:
                    i10 = i11;
                    c26088a.m11581b(17, typedArray.getDimensionPixelOffset(index, bVar.f30799e));
                    break;
                case 18:
                    i10 = i11;
                    c26088a.m11581b(18, typedArray.getDimensionPixelOffset(index, bVar.f30801f));
                    break;
                case 19:
                    i10 = i11;
                    c26088a.m11580a(typedArray.getFloat(index, bVar.f30803g), 19);
                    break;
                case 20:
                    i10 = i11;
                    c26088a.m11580a(typedArray.getFloat(index, bVar.f30830x), 20);
                    break;
                case 21:
                    i10 = i11;
                    c26088a.m11581b(21, typedArray.getLayoutDimension(index, bVar.f30797d));
                    break;
                case 22:
                    i10 = i11;
                    c26088a.m11581b(22, f30735g[typedArray.getInt(index, dVar.f30848b)]);
                    break;
                case 23:
                    i10 = i11;
                    c26088a.m11581b(23, typedArray.getLayoutDimension(index, bVar.f30795c));
                    break;
                case 24:
                    i10 = i11;
                    c26088a.m11581b(24, typedArray.getDimensionPixelSize(index, bVar.f30771G));
                    break;
                case 27:
                    i10 = i11;
                    c26088a.m11581b(27, typedArray.getInt(index, bVar.f30770F));
                    break;
                case 28:
                    i10 = i11;
                    c26088a.m11581b(28, typedArray.getDimensionPixelSize(index, bVar.f30772H));
                    break;
                case 31:
                    i10 = i11;
                    c26088a.m11581b(31, typedArray.getDimensionPixelSize(index, bVar.f30776L));
                    break;
                case 34:
                    i10 = i11;
                    c26088a.m11581b(34, typedArray.getDimensionPixelSize(index, bVar.f30773I));
                    break;
                case 37:
                    i10 = i11;
                    c26088a.m11580a(typedArray.getFloat(index, bVar.f30831y), 37);
                    break;
                case 38:
                    i10 = i11;
                    int resourceId = typedArray.getResourceId(index, aVar.f30744a);
                    aVar.f30744a = resourceId;
                    c26088a.m11581b(38, resourceId);
                    break;
                case 39:
                    i10 = i11;
                    c26088a.m11580a(typedArray.getFloat(index, bVar.f30786V), 39);
                    break;
                case 40:
                    i10 = i11;
                    c26088a.m11580a(typedArray.getFloat(index, bVar.f30785U), 40);
                    break;
                case 41:
                    i10 = i11;
                    c26088a.m11581b(41, typedArray.getInt(index, bVar.f30787W));
                    break;
                case 42:
                    i10 = i11;
                    c26088a.m11581b(42, typedArray.getInt(index, bVar.f30788X));
                    break;
                case 43:
                    i10 = i11;
                    c26088a.m11580a(typedArray.getFloat(index, dVar.f30850d), 43);
                    break;
                case 44:
                    i10 = i11;
                    c26088a.m11583d(44, true);
                    c26088a.m11580a(typedArray.getDimension(index, eVar.f30866n), 44);
                    break;
                case 45:
                    i10 = i11;
                    c26088a.m11580a(typedArray.getFloat(index, eVar.f30855c), 45);
                    break;
                case 46:
                    i10 = i11;
                    c26088a.m11580a(typedArray.getFloat(index, eVar.f30856d), 46);
                    break;
                case 47:
                    i10 = i11;
                    c26088a.m11580a(typedArray.getFloat(index, eVar.f30857e), 47);
                    break;
                case 48:
                    i10 = i11;
                    c26088a.m11580a(typedArray.getFloat(index, eVar.f30858f), 48);
                    break;
                case 49:
                    i10 = i11;
                    c26088a.m11580a(typedArray.getDimension(index, eVar.f30859g), 49);
                    break;
                case 50:
                    i10 = i11;
                    c26088a.m11580a(typedArray.getDimension(index, eVar.f30860h), 50);
                    break;
                case 51:
                    i10 = i11;
                    c26088a.m11580a(typedArray.getDimension(index, eVar.f30862j), 51);
                    break;
                case 52:
                    i10 = i11;
                    c26088a.m11580a(typedArray.getDimension(index, eVar.f30863k), 52);
                    break;
                case 53:
                    i10 = i11;
                    c26088a.m11580a(typedArray.getDimension(index, eVar.f30864l), 53);
                    break;
                case 54:
                    i10 = i11;
                    c26088a.m11581b(54, typedArray.getInt(index, bVar.f30789Y));
                    break;
                case 55:
                    i10 = i11;
                    c26088a.m11581b(55, typedArray.getInt(index, bVar.f30790Z));
                    break;
                case 56:
                    i10 = i11;
                    c26088a.m11581b(56, typedArray.getDimensionPixelSize(index, bVar.f30792a0));
                    break;
                case 57:
                    i10 = i11;
                    c26088a.m11581b(57, typedArray.getDimensionPixelSize(index, bVar.f30794b0));
                    break;
                case 58:
                    i10 = i11;
                    c26088a.m11581b(58, typedArray.getDimensionPixelSize(index, bVar.f30796c0));
                    break;
                case 59:
                    i10 = i11;
                    c26088a.m11581b(59, typedArray.getDimensionPixelSize(index, bVar.f30798d0));
                    break;
                case 60:
                    i10 = i11;
                    c26088a.m11580a(typedArray.getFloat(index, eVar.f30854b), 60);
                    break;
                case 62:
                    i10 = i11;
                    c26088a.m11581b(62, typedArray.getDimensionPixelSize(index, bVar.f30766B));
                    break;
                case 63:
                    i10 = i11;
                    c26088a.m11580a(typedArray.getFloat(index, bVar.f30767C), 63);
                    break;
                case 64:
                    i10 = i11;
                    c26088a.m11581b(64, m11563m(typedArray, index, cVar.f30835b));
                    break;
                case 65:
                    i10 = i11;
                    if (typedArray.peekValue(index).type != 3) {
                        c26088a.m11582c(65, C7576c.f25754c[typedArray.getInteger(index, i10)]);
                    } else {
                        c26088a.m11582c(65, typedArray.getString(index));
                    }
                    break;
                case 66:
                    i10 = 0;
                    c26088a.m11581b(66, typedArray.getInt(index, 0));
                    break;
                case 67:
                    c26088a.m11580a(typedArray.getFloat(index, cVar.f30841h), 67);
                    i10 = 0;
                    break;
                case 68:
                    c26088a.m11580a(typedArray.getFloat(index, dVar.f30851e), 68);
                    i10 = 0;
                    break;
                case 69:
                    c26088a.m11580a(typedArray.getFloat(index, 1.0f), 69);
                    i10 = 0;
                    break;
                case 70:
                    c26088a.m11580a(typedArray.getFloat(index, 1.0f), 70);
                    i10 = 0;
                    break;
                case 71:
                    i10 = i11;
                    break;
                case 72:
                    c26088a.m11581b(72, typedArray.getInt(index, bVar.f30804g0));
                    i10 = 0;
                    break;
                case 73:
                    c26088a.m11581b(73, typedArray.getDimensionPixelSize(index, bVar.f30806h0));
                    i10 = 0;
                    break;
                case 74:
                    c26088a.m11582c(74, typedArray.getString(index));
                    i10 = 0;
                    break;
                case 75:
                    c26088a.m11583d(75, typedArray.getBoolean(index, bVar.f30820o0));
                    i10 = 0;
                    break;
                case 76:
                    c26088a.m11581b(76, typedArray.getInt(index, cVar.f30838e));
                    i10 = 0;
                    break;
                case 77:
                    c26088a.m11582c(77, typedArray.getString(index));
                    i10 = 0;
                    break;
                case 78:
                    c26088a.m11581b(78, typedArray.getInt(index, dVar.f30849c));
                    i10 = 0;
                    break;
                case 79:
                    c26088a.m11580a(typedArray.getFloat(index, cVar.f30840g), 79);
                    i10 = 0;
                    break;
                case 80:
                    c26088a.m11583d(80, typedArray.getBoolean(index, bVar.f30816m0));
                    i10 = 0;
                    break;
                case 81:
                    c26088a.m11583d(81, typedArray.getBoolean(index, bVar.f30818n0));
                    i10 = 0;
                    break;
                case 82:
                    c26088a.m11581b(82, typedArray.getInteger(index, cVar.f30836c));
                    i10 = 0;
                    break;
                case 83:
                    c26088a.m11581b(83, m11563m(typedArray, index, eVar.f30861i));
                    i10 = 0;
                    break;
                case 84:
                    c26088a.m11581b(84, typedArray.getInteger(index, cVar.f30843j));
                    i10 = 0;
                    break;
                case 85:
                    c26088a.m11580a(typedArray.getFloat(index, cVar.f30842i), 85);
                    i10 = 0;
                    break;
                case 86:
                    int i14 = typedArray.peekValue(index).type;
                    if (i14 == 1) {
                        int resourceId2 = typedArray.getResourceId(index, -1);
                        cVar.f30846m = resourceId2;
                        c26088a.m11581b(89, resourceId2);
                        if (cVar.f30846m != -1) {
                            cVar.f30845l = -2;
                            c26088a.m11581b(88, -2);
                        }
                    } else if (i14 == 3) {
                        String string = typedArray.getString(index);
                        cVar.f30844k = string;
                        c26088a.m11582c(90, string);
                        if (cVar.f30844k.indexOf("/") > 0) {
                            int resourceId3 = typedArray.getResourceId(index, -1);
                            cVar.f30846m = resourceId3;
                            c26088a.m11581b(89, resourceId3);
                            cVar.f30845l = -2;
                            c26088a.m11581b(88, -2);
                        } else {
                            cVar.f30845l = -1;
                            c26088a.m11581b(88, -1);
                        }
                    } else {
                        int integer = typedArray.getInteger(index, cVar.f30846m);
                        cVar.f30845l = integer;
                        c26088a.m11581b(88, integer);
                    }
                    i10 = 0;
                    break;
                case 87:
                    Integer.toHexString(index);
                    sparseIntArray.get(index);
                    i10 = i11;
                    break;
                case 93:
                    c26088a.m11581b(93, typedArray.getDimensionPixelSize(index, bVar.f30777M));
                    i10 = i11;
                    break;
                case 94:
                    c26088a.m11581b(94, typedArray.getDimensionPixelSize(index, bVar.f30784T));
                    i10 = i11;
                    break;
                case 95:
                    m11564n(c26088a, typedArray, index, i11);
                    i10 = i11;
                    break;
                case 96:
                    m11564n(c26088a, typedArray, index, 1);
                    i10 = i11;
                    break;
                case 97:
                    c26088a.m11581b(97, typedArray.getInt(index, bVar.f30822p0));
                    i10 = i11;
                    break;
                case 98:
                    if (C18374q.f59154i1) {
                        int resourceId4 = typedArray.getResourceId(index, aVar.f30744a);
                        aVar.f30744a = resourceId4;
                        if (resourceId4 == -1) {
                            aVar.f30745b = typedArray.getString(index);
                        }
                    } else if (typedArray.peekValue(index).type == 3) {
                        aVar.f30745b = typedArray.getString(index);
                    } else {
                        aVar.f30744a = typedArray.getResourceId(index, aVar.f30744a);
                    }
                    i10 = i11;
                    break;
                case 99:
                    c26088a.m11583d(99, typedArray.getBoolean(index, bVar.f30805h));
                    i10 = i11;
                    break;
            }
            i12++;
            i11 = i10;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m11567a(C18374q c18374q) {
        a aVar;
        int childCount = c18374q.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = c18374q.getChildAt(i10);
            int id2 = childAt.getId();
            HashMap<Integer, a> map = this.f30743f;
            if (!map.containsKey(Integer.valueOf(id2))) {
                C18358a.m24462c(childAt);
            } else {
                if (this.f30742e && id2 == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (map.containsKey(Integer.valueOf(id2)) && (aVar = map.get(Integer.valueOf(id2))) != null) {
                    C8837a.m11547e(childAt, aVar.f30750g);
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m11568b(ConstraintLayout constraintLayout) {
        m11569c(constraintLayout);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    /* JADX INFO: renamed from: c */
    public final void m11569c(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        HashMap<Integer, a> map = this.f30743f;
        HashSet<Integer> hashSet = new HashSet(map.keySet());
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            int id2 = childAt.getId();
            if (!map.containsKey(Integer.valueOf(id2))) {
                C18358a.m24462c(childAt);
            } else {
                if (this.f30742e && id2 == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id2 != -1 && map.containsKey(Integer.valueOf(id2))) {
                    hashSet.remove(Integer.valueOf(id2));
                    a aVar = map.get(Integer.valueOf(id2));
                    if (aVar != null) {
                        if (childAt instanceof Barrier) {
                            b bVar = aVar.f30748e;
                            bVar.f30808i0 = 1;
                            Barrier barrier = (Barrier) childAt;
                            barrier.setId(id2);
                            barrier.setType(bVar.f30804g0);
                            barrier.setMargin(bVar.f30806h0);
                            barrier.setAllowsGoneWidget(bVar.f30820o0);
                            int[] iArr = bVar.f30810j0;
                            if (iArr != null) {
                                barrier.setReferencedIds(iArr);
                            } else {
                                String str = bVar.f30812k0;
                                if (str != null) {
                                    int[] iArrM11561g = m11561g(barrier, str);
                                    bVar.f30810j0 = iArrM11561g;
                                    barrier.setReferencedIds(iArrM11561g);
                                }
                            }
                        }
                        ConstraintLayout.C8835b c8835b = (ConstraintLayout.C8835b) childAt.getLayoutParams();
                        c8835b.m11544a();
                        aVar.m11576a(c8835b);
                        C8837a.m11547e(childAt, aVar.f30750g);
                        childAt.setLayoutParams(c8835b);
                        d dVar = aVar.f30746c;
                        if (dVar.f30849c == 0) {
                            childAt.setVisibility(dVar.f30848b);
                        }
                        childAt.setAlpha(dVar.f30850d);
                        e eVar = aVar.f30749f;
                        childAt.setRotation(eVar.f30854b);
                        childAt.setRotationX(eVar.f30855c);
                        childAt.setRotationY(eVar.f30856d);
                        childAt.setScaleX(eVar.f30857e);
                        childAt.setScaleY(eVar.f30858f);
                        if (eVar.f30861i != -1) {
                            View viewFindViewById = ((View) childAt.getParent()).findViewById(eVar.f30861i);
                            if (viewFindViewById != null) {
                                float bottom = (viewFindViewById.getBottom() + viewFindViewById.getTop()) / 2.0f;
                                float right = (viewFindViewById.getRight() + viewFindViewById.getLeft()) / 2.0f;
                                if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                    float left = right - childAt.getLeft();
                                    float top = bottom - childAt.getTop();
                                    childAt.setPivotX(left);
                                    childAt.setPivotY(top);
                                }
                            }
                        } else {
                            if (!Float.isNaN(eVar.f30859g)) {
                                childAt.setPivotX(eVar.f30859g);
                            }
                            if (!Float.isNaN(eVar.f30860h)) {
                                childAt.setPivotY(eVar.f30860h);
                            }
                        }
                        childAt.setTranslationX(eVar.f30862j);
                        childAt.setTranslationY(eVar.f30863k);
                        childAt.setTranslationZ(eVar.f30864l);
                        if (eVar.f30865m) {
                            childAt.setElevation(eVar.f30866n);
                        }
                    }
                }
            }
        }
        for (Integer num : hashSet) {
            a aVar2 = map.get(num);
            if (aVar2 != null) {
                b bVar2 = aVar2.f30748e;
                if (bVar2.f30808i0 == 1) {
                    Barrier barrier2 = new Barrier(constraintLayout.getContext());
                    barrier2.setId(num.intValue());
                    int[] iArr2 = bVar2.f30810j0;
                    if (iArr2 != null) {
                        barrier2.setReferencedIds(iArr2);
                    } else {
                        String str2 = bVar2.f30812k0;
                        if (str2 != null) {
                            int[] iArrM11561g2 = m11561g(barrier2, str2);
                            bVar2.f30810j0 = iArrM11561g2;
                            barrier2.setReferencedIds(iArrM11561g2);
                        }
                    }
                    barrier2.setType(bVar2.f30804g0);
                    barrier2.setMargin(bVar2.f30806h0);
                    C18633e c18633e = ConstraintLayout.f30620T;
                    ConstraintLayout.C8835b c8835b2 = new ConstraintLayout.C8835b(-2);
                    barrier2.m11559k();
                    aVar2.m11576a(c8835b2);
                    constraintLayout.addView(barrier2, c8835b2);
                }
                if (bVar2.f30791a) {
                    View guideline = new Guideline(constraintLayout.getContext());
                    guideline.setId(num.intValue());
                    C18633e c18633e2 = ConstraintLayout.f30620T;
                    ConstraintLayout.C8835b c8835b3 = new ConstraintLayout.C8835b(-2);
                    aVar2.m11576a(c8835b3);
                    constraintLayout.addView(guideline, c8835b3);
                }
            }
        }
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt2 = constraintLayout.getChildAt(i11);
            if (childAt2 instanceof AbstractC8838b) {
                ((AbstractC8838b) childAt2).mo11556e(constraintLayout);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m11570e(ConstraintLayout constraintLayout) {
        int i10;
        int i11;
        C8839c c8839c = this;
        int childCount = constraintLayout.getChildCount();
        HashMap<Integer, a> map = c8839c.f30743f;
        map.clear();
        int i12 = 0;
        while (i12 < childCount) {
            View childAt = constraintLayout.getChildAt(i12);
            ConstraintLayout.C8835b c8835b = (ConstraintLayout.C8835b) childAt.getLayoutParams();
            int id2 = childAt.getId();
            if (c8839c.f30742e && id2 == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!map.containsKey(Integer.valueOf(id2))) {
                map.put(Integer.valueOf(id2), new a());
            }
            a aVar = map.get(Integer.valueOf(id2));
            if (aVar == null) {
                i10 = childCount;
            } else {
                HashMap<String, C8837a> map2 = c8839c.f30741d;
                HashMap<String, C8837a> map3 = new HashMap<>();
                Class<?> cls = childAt.getClass();
                for (String str : map2.keySet()) {
                    C8837a c8837a = map2.get(str);
                    try {
                        if (str.equals("BackgroundColor")) {
                            map3.put(str, new C8837a(c8837a, Integer.valueOf(((ColorDrawable) childAt.getBackground()).getColor())));
                            i11 = childCount;
                        } else {
                            i11 = childCount;
                            try {
                                map3.put(str, new C8837a(c8837a, cls.getMethod("getMap" + str, new Class[0]).invoke(childAt, new Object[0])));
                            } catch (IllegalAccessException e10) {
                                e = e10;
                                e.printStackTrace();
                            } catch (NoSuchMethodException e11) {
                                e = e11;
                                e.printStackTrace();
                            } catch (InvocationTargetException e12) {
                                e = e12;
                                e.printStackTrace();
                            }
                        }
                    } catch (IllegalAccessException e13) {
                        e = e13;
                        i11 = childCount;
                    } catch (NoSuchMethodException e14) {
                        e = e14;
                        i11 = childCount;
                    } catch (InvocationTargetException e15) {
                        e = e15;
                        i11 = childCount;
                    }
                    childCount = i11;
                }
                i10 = childCount;
                aVar.f30750g = map3;
                aVar.m11578c(id2, c8835b);
                int visibility = childAt.getVisibility();
                d dVar = aVar.f30746c;
                dVar.f30848b = visibility;
                dVar.f30850d = childAt.getAlpha();
                float rotation = childAt.getRotation();
                e eVar = aVar.f30749f;
                eVar.f30854b = rotation;
                eVar.f30855c = childAt.getRotationX();
                eVar.f30856d = childAt.getRotationY();
                eVar.f30857e = childAt.getScaleX();
                eVar.f30858f = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    eVar.f30859g = pivotX;
                    eVar.f30860h = pivotY;
                }
                eVar.f30862j = childAt.getTranslationX();
                eVar.f30863k = childAt.getTranslationY();
                eVar.f30864l = childAt.getTranslationZ();
                if (eVar.f30865m) {
                    eVar.f30866n = childAt.getElevation();
                }
                if (childAt instanceof Barrier) {
                    Barrier barrier = (Barrier) childAt;
                    boolean allowsGoneWidget = barrier.getAllowsGoneWidget();
                    b bVar = aVar.f30748e;
                    bVar.f30820o0 = allowsGoneWidget;
                    bVar.f30810j0 = barrier.getReferencedIds();
                    bVar.f30804g0 = barrier.getType();
                    bVar.f30806h0 = barrier.getMargin();
                }
            }
            i12++;
            c8839c = this;
            childCount = i10;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m11571f(int i10) {
        HashMap<Integer, a> map = this.f30743f;
        Integer numValueOf = Integer.valueOf(R.id.divider);
        if (!map.containsKey(numValueOf)) {
            map.put(numValueOf, new a());
        }
        a aVar = map.get(numValueOf);
        if (aVar == null) {
            return;
        }
        b bVar = aVar.f30748e;
        bVar.f30827u = i10;
        bVar.f30826t = -1;
        bVar.f30776L = 0;
    }

    /* JADX INFO: renamed from: i */
    public final a m11572i(int i10) {
        HashMap<Integer, a> map = this.f30743f;
        if (!map.containsKey(Integer.valueOf(i10))) {
            map.put(Integer.valueOf(i10), new a());
        }
        return map.get(Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: j */
    public final a m11573j(int i10) {
        HashMap<Integer, a> map = this.f30743f;
        if (map.containsKey(Integer.valueOf(i10))) {
            return map.get(Integer.valueOf(i10));
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public final void m11574k(Context context, int i10) {
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    a aVarM11562h = m11562h(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        aVarM11562h.f30748e.f30791a = true;
                    }
                    this.f30743f.put(Integer.valueOf(aVarM11562h.f30744a), aVarM11562h);
                }
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: l */
    public final void m11575l(Context context, XmlResourceParser xmlResourceParser) {
        try {
            int eventType = xmlResourceParser.getEventType();
            a aVarM11562h = null;
            while (eventType != 1) {
                if (eventType == 0) {
                    xmlResourceParser.getName();
                } else if (eventType == 2) {
                    switch (xmlResourceParser.getName()) {
                        case "Constraint":
                            aVarM11562h = m11562h(context, Xml.asAttributeSet(xmlResourceParser), false);
                            break;
                        case "ConstraintOverride":
                            aVarM11562h = m11562h(context, Xml.asAttributeSet(xmlResourceParser), true);
                            break;
                        case "Guideline":
                            aVarM11562h = m11562h(context, Xml.asAttributeSet(xmlResourceParser), false);
                            b bVar = aVarM11562h.f30748e;
                            bVar.f30791a = true;
                            bVar.f30793b = true;
                            break;
                        case "Barrier":
                            aVarM11562h = m11562h(context, Xml.asAttributeSet(xmlResourceParser), false);
                            aVarM11562h.f30748e.f30808i0 = 1;
                            break;
                        case "PropertySet":
                            if (aVarM11562h == null) {
                                throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                            }
                            aVarM11562h.f30746c.m11589a(context, Xml.asAttributeSet(xmlResourceParser));
                            break;
                            break;
                        case "Transform":
                            if (aVarM11562h == null) {
                                throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                            }
                            aVarM11562h.f30749f.m11591b(context, Xml.asAttributeSet(xmlResourceParser));
                            break;
                            break;
                        case "Layout":
                            if (aVarM11562h == null) {
                                throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                            }
                            aVarM11562h.f30748e.m11586b(context, Xml.asAttributeSet(xmlResourceParser));
                            break;
                            break;
                        case "Motion":
                            if (aVarM11562h == null) {
                                throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                            }
                            aVarM11562h.f30747d.m11588b(context, Xml.asAttributeSet(xmlResourceParser));
                            break;
                            break;
                        case "CustomAttribute":
                        case "CustomMethod":
                            if (aVarM11562h == null) {
                                throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                            }
                            C8837a.m11546d(context, xmlResourceParser, aVarM11562h.f30750g);
                            break;
                            break;
                    }
                } else if (eventType == 3) {
                    String lowerCase = xmlResourceParser.getName().toLowerCase(Locale.ROOT);
                    switch (lowerCase.hashCode()) {
                        case -2075718416:
                            if (lowerCase.equals("guideline")) {
                            }
                            break;
                        case -190376483:
                            if (lowerCase.equals("constraint")) {
                            }
                            break;
                        case 426575017:
                            if (lowerCase.equals("constraintoverride")) {
                            }
                            break;
                        case 2146106725:
                            if (lowerCase.equals("constraintset")) {
                            }
                            break;
                    }
                    if (r4 == 0) {
                        return;
                    }
                    if (r4 == 1 || r4 == 2 || r4 == 3) {
                        this.f30743f.put(Integer.valueOf(aVarM11562h.f30744a), aVarM11562h);
                        aVarM11562h = null;
                    }
                }
                eventType = xmlResourceParser.next();
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }
}
