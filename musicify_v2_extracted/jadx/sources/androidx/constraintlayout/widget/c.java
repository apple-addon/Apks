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
import com.apple.android.music.playback.BR;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParserException;
import p113f2.q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f30290g = {0, 4, 8};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final SparseIntArray f30291h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final SparseIntArray f30292i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f30293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f30294b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f30295c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap<String, androidx.constraintlayout.widget.a> f30296d = new HashMap<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f30297e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap<Integer, a> f30298f = new HashMap<>();

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f30299a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f30300b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final d f30301c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final C0352c f30302d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final b f30303e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final e f30304f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public HashMap<String, androidx.constraintlayout.widget.a> f30305g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public C0351a f30306h;

        /* JADX INFO: renamed from: androidx.constraintlayout.widget.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C0351a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int[] f30307a = new int[10];

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int[] f30308b = new int[10];

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f30309c = 0;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int[] f30310d = new int[10];

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public float[] f30311e = new float[10];

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public int f30312f = 0;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public int[] f30313g = new int[5];

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public String[] f30314h = new String[5];

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public int f30315i = 0;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public int[] f30316j = new int[4];

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            public boolean[] f30317k = new boolean[4];
            public int l = 0;

            public final void a(float f10, int i10) {
                int i11 = this.f30312f;
                int[] iArr = this.f30310d;
                if (i11 >= iArr.length) {
                    this.f30310d = Arrays.copyOf(iArr, iArr.length * 2);
                    float[] fArr = this.f30311e;
                    this.f30311e = Arrays.copyOf(fArr, fArr.length * 2);
                }
                int[] iArr2 = this.f30310d;
                int i12 = this.f30312f;
                iArr2[i12] = i10;
                float[] fArr2 = this.f30311e;
                this.f30312f = i12 + 1;
                fArr2[i12] = f10;
            }

            public final void b(int i10, int i11) {
                int i12 = this.f30309c;
                int[] iArr = this.f30307a;
                if (i12 >= iArr.length) {
                    this.f30307a = Arrays.copyOf(iArr, iArr.length * 2);
                    int[] iArr2 = this.f30308b;
                    this.f30308b = Arrays.copyOf(iArr2, iArr2.length * 2);
                }
                int[] iArr3 = this.f30307a;
                int i13 = this.f30309c;
                iArr3[i13] = i10;
                int[] iArr4 = this.f30308b;
                this.f30309c = i13 + 1;
                iArr4[i13] = i11;
            }

            public final void c(int i10, String str) {
                int i11 = this.f30315i;
                int[] iArr = this.f30313g;
                if (i11 >= iArr.length) {
                    this.f30313g = Arrays.copyOf(iArr, iArr.length * 2);
                    String[] strArr = this.f30314h;
                    this.f30314h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
                }
                int[] iArr2 = this.f30313g;
                int i12 = this.f30315i;
                iArr2[i12] = i10;
                String[] strArr2 = this.f30314h;
                this.f30315i = i12 + 1;
                strArr2[i12] = str;
            }

            public final void d(int i10, boolean z10) {
                int i11 = this.l;
                int[] iArr = this.f30316j;
                if (i11 >= iArr.length) {
                    this.f30316j = Arrays.copyOf(iArr, iArr.length * 2);
                    boolean[] zArr = this.f30317k;
                    this.f30317k = Arrays.copyOf(zArr, zArr.length * 2);
                }
                int[] iArr2 = this.f30316j;
                int i12 = this.l;
                iArr2[i12] = i10;
                boolean[] zArr2 = this.f30317k;
                this.l = i12 + 1;
                zArr2[i12] = z10;
            }

            public final void e(a aVar) {
                for (int i10 = 0; i10 < this.f30309c; i10++) {
                    int i11 = this.f30307a[i10];
                    int i12 = this.f30308b[i10];
                    int[] iArr = c.f30290g;
                    if (i11 == 6) {
                        aVar.f30303e.f30322D = i12;
                    } else if (i11 == 7) {
                        aVar.f30303e.f30323E = i12;
                    } else if (i11 == 8) {
                        aVar.f30303e.f30329K = i12;
                    } else if (i11 == 27) {
                        aVar.f30303e.f30324F = i12;
                    } else if (i11 == 28) {
                        aVar.f30303e.f30326H = i12;
                    } else if (i11 == 41) {
                        aVar.f30303e.f30341W = i12;
                    } else if (i11 == 42) {
                        aVar.f30303e.f30342X = i12;
                    } else if (i11 == 61) {
                        aVar.f30303e.f30319A = i12;
                    } else if (i11 == 62) {
                        aVar.f30303e.f30320B = i12;
                    } else if (i11 == 72) {
                        aVar.f30303e.f30358g0 = i12;
                    } else if (i11 == 73) {
                        aVar.f30303e.f30360h0 = i12;
                    } else if (i11 == 88) {
                        aVar.f30302d.l = i12;
                    } else if (i11 == 89) {
                        aVar.f30302d.f30397m = i12;
                    } else if (i11 == 2) {
                        aVar.f30303e.f30328J = i12;
                    } else if (i11 == 31) {
                        aVar.f30303e.f30330L = i12;
                    } else if (i11 == 34) {
                        aVar.f30303e.f30327I = i12;
                    } else if (i11 == 38) {
                        aVar.f30299a = i12;
                    } else if (i11 == 64) {
                        aVar.f30302d.f30387b = i12;
                    } else if (i11 == 66) {
                        aVar.f30302d.f30391f = i12;
                    } else if (i11 == 76) {
                        aVar.f30302d.f30390e = i12;
                    } else if (i11 == 78) {
                        aVar.f30301c.f30400c = i12;
                    } else if (i11 == 97) {
                        aVar.f30303e.f30375p0 = i12;
                    } else if (i11 == 93) {
                        aVar.f30303e.f30331M = i12;
                    } else if (i11 != 94) {
                        switch (i11) {
                            case 11:
                                aVar.f30303e.f30335Q = i12;
                                break;
                            case 12:
                                aVar.f30303e.f30336R = i12;
                                break;
                            case 13:
                                aVar.f30303e.f30332N = i12;
                                break;
                            case 14:
                                aVar.f30303e.f30334P = i12;
                                break;
                            case 15:
                                aVar.f30303e.f30337S = i12;
                                break;
                            case 16:
                                aVar.f30303e.f30333O = i12;
                                break;
                            case 17:
                                aVar.f30303e.f30353e = i12;
                                break;
                            case 18:
                                aVar.f30303e.f30355f = i12;
                                break;
                            default:
                                switch (i11) {
                                    case 21:
                                        aVar.f30303e.f30351d = i12;
                                        break;
                                    case 22:
                                        aVar.f30301c.f30399b = i12;
                                        break;
                                    case 23:
                                        aVar.f30303e.f30349c = i12;
                                        break;
                                    case 24:
                                        aVar.f30303e.f30325G = i12;
                                        break;
                                    default:
                                        switch (i11) {
                                            case 54:
                                                aVar.f30303e.f30343Y = i12;
                                                break;
                                            case 55:
                                                aVar.f30303e.f30344Z = i12;
                                                break;
                                            case 56:
                                                aVar.f30303e.f30346a0 = i12;
                                                break;
                                            case 57:
                                                aVar.f30303e.f30348b0 = i12;
                                                break;
                                            case 58:
                                                aVar.f30303e.f30350c0 = i12;
                                                break;
                                            case 59:
                                                aVar.f30303e.f30352d0 = i12;
                                                break;
                                            default:
                                                switch (i11) {
                                                    case 82:
                                                        aVar.f30302d.f30388c = i12;
                                                        break;
                                                    case 83:
                                                        aVar.f30304f.f30412i = i12;
                                                        break;
                                                    case 84:
                                                        aVar.f30302d.f30395j = i12;
                                                        break;
                                                }
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                    } else {
                        aVar.f30303e.f30338T = i12;
                    }
                }
                for (int i13 = 0; i13 < this.f30312f; i13++) {
                    int i14 = this.f30310d[i13];
                    float f10 = this.f30311e[i13];
                    int[] iArr2 = c.f30290g;
                    if (i14 == 19) {
                        aVar.f30303e.f30357g = f10;
                    } else if (i14 == 20) {
                        aVar.f30303e.f30382x = f10;
                    } else if (i14 == 37) {
                        aVar.f30303e.f30383y = f10;
                    } else if (i14 == 60) {
                        aVar.f30304f.f30405b = f10;
                    } else if (i14 == 63) {
                        aVar.f30303e.f30321C = f10;
                    } else if (i14 == 79) {
                        aVar.f30302d.f30392g = f10;
                    } else if (i14 == 85) {
                        aVar.f30302d.f30394i = f10;
                    } else if (i14 == 39) {
                        aVar.f30303e.f30340V = f10;
                    } else if (i14 != 40) {
                        switch (i14) {
                            case 43:
                                aVar.f30301c.f30401d = f10;
                                break;
                            case 44:
                                e eVar = aVar.f30304f;
                                eVar.f30416n = f10;
                                eVar.f30415m = true;
                                break;
                            case 45:
                                aVar.f30304f.f30406c = f10;
                                break;
                            case 46:
                                aVar.f30304f.f30407d = f10;
                                break;
                            case 47:
                                aVar.f30304f.f30408e = f10;
                                break;
                            case 48:
                                aVar.f30304f.f30409f = f10;
                                break;
                            case 49:
                                aVar.f30304f.f30410g = f10;
                                break;
                            case 50:
                                aVar.f30304f.f30411h = f10;
                                break;
                            case 51:
                                aVar.f30304f.f30413j = f10;
                                break;
                            case 52:
                                aVar.f30304f.f30414k = f10;
                                break;
                            case 53:
                                aVar.f30304f.l = f10;
                                break;
                            default:
                                switch (i14) {
                                    case 67:
                                        aVar.f30302d.f30393h = f10;
                                        break;
                                    case 68:
                                        aVar.f30301c.f30402e = f10;
                                        break;
                                    case 69:
                                        aVar.f30303e.f30354e0 = f10;
                                        break;
                                    case 70:
                                        aVar.f30303e.f30356f0 = f10;
                                        break;
                                }
                                break;
                        }
                    } else {
                        aVar.f30303e.f30339U = f10;
                    }
                }
                for (int i15 = 0; i15 < this.f30315i; i15++) {
                    int i16 = this.f30313g[i15];
                    String str = this.f30314h[i15];
                    int[] iArr3 = c.f30290g;
                    if (i16 == 5) {
                        aVar.f30303e.f30384z = str;
                    } else if (i16 == 65) {
                        aVar.f30302d.f30389d = str;
                    } else if (i16 == 74) {
                        b bVar = aVar.f30303e;
                        bVar.f30366k0 = str;
                        bVar.f30364j0 = null;
                    } else if (i16 == 77) {
                        aVar.f30303e.f30367l0 = str;
                    } else if (i16 == 90) {
                        aVar.f30302d.f30396k = str;
                    }
                }
                for (int i17 = 0; i17 < this.l; i17++) {
                    int i18 = this.f30316j[i17];
                    boolean z10 = this.f30317k[i17];
                    int[] iArr4 = c.f30290g;
                    if (i18 == 44) {
                        aVar.f30304f.f30415m = z10;
                    } else if (i18 == 75) {
                        aVar.f30303e.f30373o0 = z10;
                    } else if (i18 == 80) {
                        aVar.f30303e.f30369m0 = z10;
                    } else if (i18 == 81) {
                        aVar.f30303e.f30371n0 = z10;
                    }
                }
            }
        }

        public a() {
            d dVar = new d();
            dVar.f30398a = false;
            dVar.f30399b = 0;
            dVar.f30400c = 0;
            dVar.f30401d = 1.0f;
            dVar.f30402e = Float.NaN;
            this.f30301c = dVar;
            C0352c c0352c = new C0352c();
            c0352c.f30386a = false;
            c0352c.f30387b = -1;
            c0352c.f30388c = 0;
            c0352c.f30389d = null;
            c0352c.f30390e = -1;
            c0352c.f30391f = 0;
            c0352c.f30392g = Float.NaN;
            c0352c.f30393h = Float.NaN;
            c0352c.f30394i = Float.NaN;
            c0352c.f30395j = -1;
            c0352c.f30396k = null;
            c0352c.l = -3;
            c0352c.f30397m = -1;
            this.f30302d = c0352c;
            this.f30303e = new b();
            e eVar = new e();
            eVar.f30404a = false;
            eVar.f30405b = 0.0f;
            eVar.f30406c = 0.0f;
            eVar.f30407d = 0.0f;
            eVar.f30408e = 1.0f;
            eVar.f30409f = 1.0f;
            eVar.f30410g = Float.NaN;
            eVar.f30411h = Float.NaN;
            eVar.f30412i = -1;
            eVar.f30413j = 0.0f;
            eVar.f30414k = 0.0f;
            eVar.l = 0.0f;
            eVar.f30415m = false;
            eVar.f30416n = 0.0f;
            this.f30304f = eVar;
            this.f30305g = new HashMap<>();
        }

        public final void a(ConstraintLayout.b bVar) {
            b bVar2 = this.f30303e;
            bVar.f30230e = bVar2.f30361i;
            bVar.f30232f = bVar2.f30363j;
            bVar.f30234g = bVar2.f30365k;
            bVar.f30236h = bVar2.l;
            bVar.f30238i = bVar2.f30368m;
            bVar.f30240j = bVar2.f30370n;
            bVar.f30242k = bVar2.f30372o;
            bVar.l = bVar2.f30374p;
            bVar.f30245m = bVar2.f30376q;
            bVar.f30247n = bVar2.f30377r;
            bVar.f30249o = bVar2.f30378s;
            bVar.f30256s = bVar2.f30379t;
            bVar.f30257t = bVar2.f30380u;
            bVar.f30258u = bVar2.f30381v;
            bVar.f30259v = bVar2.w;
            ((ViewGroup.MarginLayoutParams) bVar).leftMargin = bVar2.f30325G;
            ((ViewGroup.MarginLayoutParams) bVar).rightMargin = bVar2.f30326H;
            ((ViewGroup.MarginLayoutParams) bVar).topMargin = bVar2.f30327I;
            ((ViewGroup.MarginLayoutParams) bVar).bottomMargin = bVar2.f30328J;
            bVar.f30196A = bVar2.f30337S;
            bVar.f30197B = bVar2.f30336R;
            bVar.f30260x = bVar2.f30333O;
            bVar.f30262z = bVar2.f30335Q;
            bVar.f30200E = bVar2.f30382x;
            bVar.f30201F = bVar2.f30383y;
            bVar.f30251p = bVar2.f30319A;
            bVar.f30253q = bVar2.f30320B;
            bVar.f30255r = bVar2.f30321C;
            bVar.f30202G = bVar2.f30384z;
            bVar.f30215T = bVar2.f30322D;
            bVar.f30216U = bVar2.f30323E;
            bVar.f30204I = bVar2.f30339U;
            bVar.f30203H = bVar2.f30340V;
            bVar.f30206K = bVar2.f30342X;
            bVar.f30205J = bVar2.f30341W;
            bVar.f30218W = bVar2.f30369m0;
            bVar.f30219X = bVar2.f30371n0;
            bVar.f30207L = bVar2.f30343Y;
            bVar.f30208M = bVar2.f30344Z;
            bVar.f30211P = bVar2.f30346a0;
            bVar.f30212Q = bVar2.f30348b0;
            bVar.f30209N = bVar2.f30350c0;
            bVar.f30210O = bVar2.f30352d0;
            bVar.f30213R = bVar2.f30354e0;
            bVar.f30214S = bVar2.f30356f0;
            bVar.f30217V = bVar2.f30324F;
            bVar.f30226c = bVar2.f30357g;
            bVar.f30222a = bVar2.f30353e;
            bVar.f30224b = bVar2.f30355f;
            ((ViewGroup.MarginLayoutParams) bVar).width = bVar2.f30349c;
            ((ViewGroup.MarginLayoutParams) bVar).height = bVar2.f30351d;
            String str = bVar2.f30367l0;
            if (str != null) {
                bVar.f30220Y = str;
            }
            bVar.f30221Z = bVar2.f30375p0;
            bVar.setMarginStart(bVar2.f30330L);
            bVar.setMarginEnd(bVar2.f30329K);
            bVar.a();
        }

        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final a clone() {
            a aVar = new a();
            aVar.f30303e.a(this.f30303e);
            aVar.f30302d.a(this.f30302d);
            d dVar = aVar.f30301c;
            d dVar2 = this.f30301c;
            dVar.f30398a = dVar2.f30398a;
            dVar.f30399b = dVar2.f30399b;
            dVar.f30401d = dVar2.f30401d;
            dVar.f30402e = dVar2.f30402e;
            dVar.f30400c = dVar2.f30400c;
            aVar.f30304f.a(this.f30304f);
            aVar.f30299a = this.f30299a;
            aVar.f30306h = this.f30306h;
            return aVar;
        }

        public final void c(int i10, ConstraintLayout.b bVar) {
            this.f30299a = i10;
            int i11 = bVar.f30230e;
            b bVar2 = this.f30303e;
            bVar2.f30361i = i11;
            bVar2.f30363j = bVar.f30232f;
            bVar2.f30365k = bVar.f30234g;
            bVar2.l = bVar.f30236h;
            bVar2.f30368m = bVar.f30238i;
            bVar2.f30370n = bVar.f30240j;
            bVar2.f30372o = bVar.f30242k;
            bVar2.f30374p = bVar.l;
            bVar2.f30376q = bVar.f30245m;
            bVar2.f30377r = bVar.f30247n;
            bVar2.f30378s = bVar.f30249o;
            bVar2.f30379t = bVar.f30256s;
            bVar2.f30380u = bVar.f30257t;
            bVar2.f30381v = bVar.f30258u;
            bVar2.w = bVar.f30259v;
            bVar2.f30382x = bVar.f30200E;
            bVar2.f30383y = bVar.f30201F;
            bVar2.f30384z = bVar.f30202G;
            bVar2.f30319A = bVar.f30251p;
            bVar2.f30320B = bVar.f30253q;
            bVar2.f30321C = bVar.f30255r;
            bVar2.f30322D = bVar.f30215T;
            bVar2.f30323E = bVar.f30216U;
            bVar2.f30324F = bVar.f30217V;
            bVar2.f30357g = bVar.f30226c;
            bVar2.f30353e = bVar.f30222a;
            bVar2.f30355f = bVar.f30224b;
            bVar2.f30349c = ((ViewGroup.MarginLayoutParams) bVar).width;
            bVar2.f30351d = ((ViewGroup.MarginLayoutParams) bVar).height;
            bVar2.f30325G = ((ViewGroup.MarginLayoutParams) bVar).leftMargin;
            bVar2.f30326H = ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
            bVar2.f30327I = ((ViewGroup.MarginLayoutParams) bVar).topMargin;
            bVar2.f30328J = ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
            bVar2.f30331M = bVar.f30199D;
            bVar2.f30339U = bVar.f30204I;
            bVar2.f30340V = bVar.f30203H;
            bVar2.f30342X = bVar.f30206K;
            bVar2.f30341W = bVar.f30205J;
            bVar2.f30369m0 = bVar.f30218W;
            bVar2.f30371n0 = bVar.f30219X;
            bVar2.f30343Y = bVar.f30207L;
            bVar2.f30344Z = bVar.f30208M;
            bVar2.f30346a0 = bVar.f30211P;
            bVar2.f30348b0 = bVar.f30212Q;
            bVar2.f30350c0 = bVar.f30209N;
            bVar2.f30352d0 = bVar.f30210O;
            bVar2.f30354e0 = bVar.f30213R;
            bVar2.f30356f0 = bVar.f30214S;
            bVar2.f30367l0 = bVar.f30220Y;
            bVar2.f30333O = bVar.f30260x;
            bVar2.f30335Q = bVar.f30262z;
            bVar2.f30332N = bVar.w;
            bVar2.f30334P = bVar.f30261y;
            bVar2.f30337S = bVar.f30196A;
            bVar2.f30336R = bVar.f30197B;
            bVar2.f30338T = bVar.f30198C;
            bVar2.f30375p0 = bVar.f30221Z;
            bVar2.f30329K = bVar.getMarginEnd();
            bVar2.f30330L = bVar.getMarginStart();
        }

        public final void d(int i10, androidx.constraintlayout.widget.d.a aVar) {
            c(i10, aVar);
            this.f30301c.f30401d = aVar.f30422r0;
            float f10 = aVar.f30425u0;
            e eVar = this.f30304f;
            eVar.f30405b = f10;
            eVar.f30406c = aVar.f30426v0;
            eVar.f30407d = aVar.f30427w0;
            eVar.f30408e = aVar.f30428x0;
            eVar.f30409f = aVar.f30429y0;
            eVar.f30410g = aVar.f30430z0;
            eVar.f30411h = aVar.f30418A0;
            eVar.f30413j = aVar.f30419B0;
            eVar.f30414k = aVar.f30420C0;
            eVar.l = aVar.f30421D0;
            eVar.f30416n = aVar.f30424t0;
            eVar.f30415m = aVar.f30423s0;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: q0, reason: collision with root package name */
        public static final SparseIntArray f30318q0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f30349c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f30351d;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        public int[] f30364j0;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        public String f30366k0;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        public String f30367l0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f30345a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f30347b = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f30353e = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f30355f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f30357g = -1.0f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f30359h = true;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f30361i = -1;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f30363j = -1;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f30365k = -1;
        public int l = -1;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f30368m = -1;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f30370n = -1;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f30372o = -1;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f30374p = -1;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f30376q = -1;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f30377r = -1;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f30378s = -1;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f30379t = -1;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f30380u = -1;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f30381v = -1;
        public int w = -1;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public float f30382x = 0.5f;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public float f30383y = 0.5f;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public String f30384z = null;

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public int f30319A = -1;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public int f30320B = 0;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public float f30321C = 0.0f;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        public int f30322D = -1;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public int f30323E = -1;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        public int f30324F = -1;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        public int f30325G = 0;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public int f30326H = 0;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        public int f30327I = 0;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        public int f30328J = 0;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        public int f30329K = 0;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public int f30330L = 0;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public int f30331M = 0;

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        public int f30332N = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: O, reason: collision with root package name */
        public int f30333O = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: P, reason: collision with root package name */
        public int f30334P = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        public int f30335Q = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: R, reason: collision with root package name */
        public int f30336R = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: S, reason: collision with root package name */
        public int f30337S = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public int f30338T = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        public float f30339U = -1.0f;

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        public float f30340V = -1.0f;

        /* JADX INFO: renamed from: W, reason: collision with root package name */
        public int f30341W = 0;

        /* JADX INFO: renamed from: X, reason: collision with root package name */
        public int f30342X = 0;

        /* JADX INFO: renamed from: Y, reason: collision with root package name */
        public int f30343Y = 0;

        /* JADX INFO: renamed from: Z, reason: collision with root package name */
        public int f30344Z = 0;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public int f30346a0 = 0;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        public int f30348b0 = 0;

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        public int f30350c0 = 0;

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        public int f30352d0 = 0;

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        public float f30354e0 = 1.0f;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public float f30356f0 = 1.0f;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        public int f30358g0 = -1;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        public int f30360h0 = 0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        public int f30362i0 = -1;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        public boolean f30369m0 = false;

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        public boolean f30371n0 = false;

        /* JADX INFO: renamed from: o0, reason: collision with root package name */
        public boolean f30373o0 = true;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        public int f30375p0 = 0;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f30318q0 = sparseIntArray;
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

        public final void a(b bVar) {
            this.f30345a = bVar.f30345a;
            this.f30349c = bVar.f30349c;
            this.f30347b = bVar.f30347b;
            this.f30351d = bVar.f30351d;
            this.f30353e = bVar.f30353e;
            this.f30355f = bVar.f30355f;
            this.f30357g = bVar.f30357g;
            this.f30359h = bVar.f30359h;
            this.f30361i = bVar.f30361i;
            this.f30363j = bVar.f30363j;
            this.f30365k = bVar.f30365k;
            this.l = bVar.l;
            this.f30368m = bVar.f30368m;
            this.f30370n = bVar.f30370n;
            this.f30372o = bVar.f30372o;
            this.f30374p = bVar.f30374p;
            this.f30376q = bVar.f30376q;
            this.f30377r = bVar.f30377r;
            this.f30378s = bVar.f30378s;
            this.f30379t = bVar.f30379t;
            this.f30380u = bVar.f30380u;
            this.f30381v = bVar.f30381v;
            this.w = bVar.w;
            this.f30382x = bVar.f30382x;
            this.f30383y = bVar.f30383y;
            this.f30384z = bVar.f30384z;
            this.f30319A = bVar.f30319A;
            this.f30320B = bVar.f30320B;
            this.f30321C = bVar.f30321C;
            this.f30322D = bVar.f30322D;
            this.f30323E = bVar.f30323E;
            this.f30324F = bVar.f30324F;
            this.f30325G = bVar.f30325G;
            this.f30326H = bVar.f30326H;
            this.f30327I = bVar.f30327I;
            this.f30328J = bVar.f30328J;
            this.f30329K = bVar.f30329K;
            this.f30330L = bVar.f30330L;
            this.f30331M = bVar.f30331M;
            this.f30332N = bVar.f30332N;
            this.f30333O = bVar.f30333O;
            this.f30334P = bVar.f30334P;
            this.f30335Q = bVar.f30335Q;
            this.f30336R = bVar.f30336R;
            this.f30337S = bVar.f30337S;
            this.f30338T = bVar.f30338T;
            this.f30339U = bVar.f30339U;
            this.f30340V = bVar.f30340V;
            this.f30341W = bVar.f30341W;
            this.f30342X = bVar.f30342X;
            this.f30343Y = bVar.f30343Y;
            this.f30344Z = bVar.f30344Z;
            this.f30346a0 = bVar.f30346a0;
            this.f30348b0 = bVar.f30348b0;
            this.f30350c0 = bVar.f30350c0;
            this.f30352d0 = bVar.f30352d0;
            this.f30354e0 = bVar.f30354e0;
            this.f30356f0 = bVar.f30356f0;
            this.f30358g0 = bVar.f30358g0;
            this.f30360h0 = bVar.f30360h0;
            this.f30362i0 = bVar.f30362i0;
            this.f30367l0 = bVar.f30367l0;
            int[] iArr = bVar.f30364j0;
            if (iArr == null || bVar.f30366k0 != null) {
                this.f30364j0 = null;
            } else {
                this.f30364j0 = Arrays.copyOf(iArr, iArr.length);
            }
            this.f30366k0 = bVar.f30366k0;
            this.f30369m0 = bVar.f30369m0;
            this.f30371n0 = bVar.f30371n0;
            this.f30373o0 = bVar.f30373o0;
            this.f30375p0 = bVar.f30375p0;
        }

        public final void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p134g2.d.l);
            this.f30347b = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                SparseIntArray sparseIntArray = f30318q0;
                int i11 = sparseIntArray.get(index);
                switch (i11) {
                    case 1:
                        this.f30376q = c.m(typedArrayObtainStyledAttributes, index, this.f30376q);
                        break;
                    case 2:
                        this.f30328J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30328J);
                        break;
                    case 3:
                        this.f30374p = c.m(typedArrayObtainStyledAttributes, index, this.f30374p);
                        break;
                    case 4:
                        this.f30372o = c.m(typedArrayObtainStyledAttributes, index, this.f30372o);
                        break;
                    case 5:
                        this.f30384z = typedArrayObtainStyledAttributes.getString(index);
                        break;
                    case 6:
                        this.f30322D = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f30322D);
                        break;
                    case 7:
                        this.f30323E = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f30323E);
                        break;
                    case 8:
                        this.f30329K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30329K);
                        break;
                    case 9:
                        this.w = c.m(typedArrayObtainStyledAttributes, index, this.w);
                        break;
                    case 10:
                        this.f30381v = c.m(typedArrayObtainStyledAttributes, index, this.f30381v);
                        break;
                    case 11:
                        this.f30335Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30335Q);
                        break;
                    case 12:
                        this.f30336R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30336R);
                        break;
                    case 13:
                        this.f30332N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30332N);
                        break;
                    case 14:
                        this.f30334P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30334P);
                        break;
                    case 15:
                        this.f30337S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30337S);
                        break;
                    case 16:
                        this.f30333O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30333O);
                        break;
                    case 17:
                        this.f30353e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f30353e);
                        break;
                    case 18:
                        this.f30355f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f30355f);
                        break;
                    case 19:
                        this.f30357g = typedArrayObtainStyledAttributes.getFloat(index, this.f30357g);
                        break;
                    case 20:
                        this.f30382x = typedArrayObtainStyledAttributes.getFloat(index, this.f30382x);
                        break;
                    case 21:
                        this.f30351d = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f30351d);
                        break;
                    case 22:
                        this.f30349c = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f30349c);
                        break;
                    case 23:
                        this.f30325G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30325G);
                        break;
                    case 24:
                        this.f30361i = c.m(typedArrayObtainStyledAttributes, index, this.f30361i);
                        break;
                    case 25:
                        this.f30363j = c.m(typedArrayObtainStyledAttributes, index, this.f30363j);
                        break;
                    case 26:
                        this.f30324F = typedArrayObtainStyledAttributes.getInt(index, this.f30324F);
                        break;
                    case 27:
                        this.f30326H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30326H);
                        break;
                    case 28:
                        this.f30365k = c.m(typedArrayObtainStyledAttributes, index, this.f30365k);
                        break;
                    case 29:
                        this.l = c.m(typedArrayObtainStyledAttributes, index, this.l);
                        break;
                    case 30:
                        this.f30330L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30330L);
                        break;
                    case 31:
                        this.f30379t = c.m(typedArrayObtainStyledAttributes, index, this.f30379t);
                        break;
                    case 32:
                        this.f30380u = c.m(typedArrayObtainStyledAttributes, index, this.f30380u);
                        break;
                    case 33:
                        this.f30327I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30327I);
                        break;
                    case 34:
                        this.f30370n = c.m(typedArrayObtainStyledAttributes, index, this.f30370n);
                        break;
                    case 35:
                        this.f30368m = c.m(typedArrayObtainStyledAttributes, index, this.f30368m);
                        break;
                    case 36:
                        this.f30383y = typedArrayObtainStyledAttributes.getFloat(index, this.f30383y);
                        break;
                    case 37:
                        this.f30340V = typedArrayObtainStyledAttributes.getFloat(index, this.f30340V);
                        break;
                    case 38:
                        this.f30339U = typedArrayObtainStyledAttributes.getFloat(index, this.f30339U);
                        break;
                    case 39:
                        this.f30341W = typedArrayObtainStyledAttributes.getInt(index, this.f30341W);
                        break;
                    case 40:
                        this.f30342X = typedArrayObtainStyledAttributes.getInt(index, this.f30342X);
                        break;
                    case 41:
                        c.n(this, typedArrayObtainStyledAttributes, index, 0);
                        break;
                    case 42:
                        c.n(this, typedArrayObtainStyledAttributes, index, 1);
                        break;
                    default:
                        switch (i11) {
                            case 61:
                                this.f30319A = c.m(typedArrayObtainStyledAttributes, index, this.f30319A);
                                break;
                            case 62:
                                this.f30320B = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30320B);
                                break;
                            case 63:
                                this.f30321C = typedArrayObtainStyledAttributes.getFloat(index, this.f30321C);
                                break;
                            default:
                                switch (i11) {
                                    case 69:
                                        this.f30354e0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case 70:
                                        this.f30356f0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case 71:
                                        break;
                                    case 72:
                                        this.f30358g0 = typedArrayObtainStyledAttributes.getInt(index, this.f30358g0);
                                        break;
                                    case 73:
                                        this.f30360h0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30360h0);
                                        break;
                                    case 74:
                                        this.f30366k0 = typedArrayObtainStyledAttributes.getString(index);
                                        break;
                                    case 75:
                                        this.f30373o0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f30373o0);
                                        break;
                                    case 76:
                                        this.f30375p0 = typedArrayObtainStyledAttributes.getInt(index, this.f30375p0);
                                        break;
                                    case 77:
                                        this.f30377r = c.m(typedArrayObtainStyledAttributes, index, this.f30377r);
                                        break;
                                    case 78:
                                        this.f30378s = c.m(typedArrayObtainStyledAttributes, index, this.f30378s);
                                        break;
                                    case 79:
                                        this.f30338T = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30338T);
                                        break;
                                    case 80:
                                        this.f30331M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30331M);
                                        break;
                                    case 81:
                                        this.f30343Y = typedArrayObtainStyledAttributes.getInt(index, this.f30343Y);
                                        break;
                                    case 82:
                                        this.f30344Z = typedArrayObtainStyledAttributes.getInt(index, this.f30344Z);
                                        break;
                                    case 83:
                                        this.f30348b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30348b0);
                                        break;
                                    case 84:
                                        this.f30346a0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30346a0);
                                        break;
                                    case 85:
                                        this.f30352d0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30352d0);
                                        break;
                                    case 86:
                                        this.f30350c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30350c0);
                                        break;
                                    case 87:
                                        this.f30369m0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f30369m0);
                                        break;
                                    case 88:
                                        this.f30371n0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f30371n0);
                                        break;
                                    case 89:
                                        this.f30367l0 = typedArrayObtainStyledAttributes.getString(index);
                                        break;
                                    case 90:
                                        this.f30359h = typedArrayObtainStyledAttributes.getBoolean(index, this.f30359h);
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

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0352c {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final SparseIntArray f30385n;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f30386a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f30387b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f30388c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f30389d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f30390e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f30391f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f30392g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f30393h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f30394i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f30395j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public String f30396k;
        public int l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f30397m;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f30385n = sparseIntArray;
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

        public final void a(C0352c c0352c) {
            this.f30386a = c0352c.f30386a;
            this.f30387b = c0352c.f30387b;
            this.f30389d = c0352c.f30389d;
            this.f30390e = c0352c.f30390e;
            this.f30391f = c0352c.f30391f;
            this.f30393h = c0352c.f30393h;
            this.f30392g = c0352c.f30392g;
        }

        public final void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p134g2.d.f58517m);
            this.f30386a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                switch (f30385n.get(index)) {
                    case 1:
                        this.f30393h = typedArrayObtainStyledAttributes.getFloat(index, this.f30393h);
                        break;
                    case 2:
                        this.f30390e = typedArrayObtainStyledAttributes.getInt(index, this.f30390e);
                        break;
                    case 3:
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            this.f30389d = typedArrayObtainStyledAttributes.getString(index);
                        } else {
                            this.f30389d = X1.c.f25410c[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                        }
                        break;
                    case 4:
                        this.f30391f = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.f30387b = c.m(typedArrayObtainStyledAttributes, index, this.f30387b);
                        break;
                    case 6:
                        this.f30388c = typedArrayObtainStyledAttributes.getInteger(index, this.f30388c);
                        break;
                    case 7:
                        this.f30392g = typedArrayObtainStyledAttributes.getFloat(index, this.f30392g);
                        break;
                    case 8:
                        this.f30395j = typedArrayObtainStyledAttributes.getInteger(index, this.f30395j);
                        break;
                    case 9:
                        this.f30394i = typedArrayObtainStyledAttributes.getFloat(index, this.f30394i);
                        break;
                    case 10:
                        int i11 = typedArrayObtainStyledAttributes.peekValue(index).type;
                        if (i11 == 1) {
                            int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            this.f30397m = resourceId;
                            if (resourceId != -1) {
                                this.l = -2;
                            }
                        } else if (i11 == 3) {
                            String string = typedArrayObtainStyledAttributes.getString(index);
                            this.f30396k = string;
                            if (string.indexOf("/") > 0) {
                                this.f30397m = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                this.l = -2;
                            } else {
                                this.l = -1;
                            }
                        } else {
                            this.l = typedArrayObtainStyledAttributes.getInteger(index, this.f30397m);
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f30398a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f30399b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f30400c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f30401d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f30402e;

        public final void a(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p134g2.d.f58523s);
            this.f30398a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 1) {
                    this.f30401d = typedArrayObtainStyledAttributes.getFloat(index, this.f30401d);
                } else if (index == 0) {
                    int i11 = typedArrayObtainStyledAttributes.getInt(index, this.f30399b);
                    this.f30399b = i11;
                    this.f30399b = c.f30290g[i11];
                } else if (index == 4) {
                    this.f30400c = typedArrayObtainStyledAttributes.getInt(index, this.f30400c);
                } else if (index == 3) {
                    this.f30402e = typedArrayObtainStyledAttributes.getFloat(index, this.f30402e);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final SparseIntArray f30403o;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f30404a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f30405b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f30406c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f30407d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f30408e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f30409f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f30410g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f30411h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f30412i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f30413j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f30414k;
        public float l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f30415m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public float f30416n;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f30403o = sparseIntArray;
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

        public final void a(e eVar) {
            this.f30404a = eVar.f30404a;
            this.f30405b = eVar.f30405b;
            this.f30406c = eVar.f30406c;
            this.f30407d = eVar.f30407d;
            this.f30408e = eVar.f30408e;
            this.f30409f = eVar.f30409f;
            this.f30410g = eVar.f30410g;
            this.f30411h = eVar.f30411h;
            this.f30412i = eVar.f30412i;
            this.f30413j = eVar.f30413j;
            this.f30414k = eVar.f30414k;
            this.l = eVar.l;
            this.f30415m = eVar.f30415m;
            this.f30416n = eVar.f30416n;
        }

        public final void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p134g2.d.f58526v);
            this.f30404a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                switch (f30403o.get(index)) {
                    case 1:
                        this.f30405b = typedArrayObtainStyledAttributes.getFloat(index, this.f30405b);
                        break;
                    case 2:
                        this.f30406c = typedArrayObtainStyledAttributes.getFloat(index, this.f30406c);
                        break;
                    case 3:
                        this.f30407d = typedArrayObtainStyledAttributes.getFloat(index, this.f30407d);
                        break;
                    case 4:
                        this.f30408e = typedArrayObtainStyledAttributes.getFloat(index, this.f30408e);
                        break;
                    case 5:
                        this.f30409f = typedArrayObtainStyledAttributes.getFloat(index, this.f30409f);
                        break;
                    case 6:
                        this.f30410g = typedArrayObtainStyledAttributes.getDimension(index, this.f30410g);
                        break;
                    case 7:
                        this.f30411h = typedArrayObtainStyledAttributes.getDimension(index, this.f30411h);
                        break;
                    case 8:
                        this.f30413j = typedArrayObtainStyledAttributes.getDimension(index, this.f30413j);
                        break;
                    case 9:
                        this.f30414k = typedArrayObtainStyledAttributes.getDimension(index, this.f30414k);
                        break;
                    case 10:
                        this.l = typedArrayObtainStyledAttributes.getDimension(index, this.l);
                        break;
                    case 11:
                        this.f30415m = true;
                        this.f30416n = typedArrayObtainStyledAttributes.getDimension(index, this.f30416n);
                        break;
                    case 12:
                        this.f30412i = c.m(typedArrayObtainStyledAttributes, index, this.f30412i);
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f30291h = sparseIntArray;
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        f30292i = sparseIntArray2;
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
        sparseIntArray.append(BR.elapsedTimeFormatted, 78);
        sparseIntArray.append(56, 80);
        sparseIntArray.append(55, 81);
        sparseIntArray.append(BR.displayTextTitle, 82);
        sparseIntArray.append(120, 83);
        sparseIntArray.append(BR.duration, 84);
        sparseIntArray.append(BR.drawableResId, 85);
        sparseIntArray.append(BR.downloaded, 86);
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

    public static a d(Context context, XmlResourceParser xmlResourceParser) {
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlResourceParser);
        a aVar = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSetAsAttributeSet, p134g2.d.f58509d);
        p(aVar, typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        return aVar;
    }

    public static int[] g(Barrier barrier, String str) {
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
                iIntValue = p134g2.c.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && barrier.isInEditMode() && (barrier.getParent() instanceof ConstraintLayout)) {
                ConstraintLayout constraintLayout = (ConstraintLayout) barrier.getParent();
                if (strTrim != null) {
                    HashMap<String, Integer> map = constraintLayout.f30194y;
                    if (map != null && map.containsKey(strTrim)) {
                        num = constraintLayout.f30194y.get(strTrim);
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

    public static a h(Context context, AttributeSet attributeSet, boolean z10) {
        a aVar = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z10 ? p134g2.d.f58509d : p134g2.d.f58506a);
        if (z10) {
            p(aVar, typedArrayObtainStyledAttributes);
        } else {
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            int i10 = 0;
            while (true) {
                b bVar = aVar.f30303e;
                if (i10 < indexCount) {
                    int index = typedArrayObtainStyledAttributes.getIndex(i10);
                    d dVar = aVar.f30301c;
                    e eVar = aVar.f30304f;
                    C0352c c0352c = aVar.f30302d;
                    if (index != 1 && 23 != index && 24 != index) {
                        c0352c.f30386a = true;
                        bVar.f30347b = true;
                        dVar.f30398a = true;
                        eVar.f30404a = true;
                    }
                    SparseIntArray sparseIntArray = f30291h;
                    switch (sparseIntArray.get(index)) {
                        case 1:
                            bVar.f30376q = m(typedArrayObtainStyledAttributes, index, bVar.f30376q);
                            break;
                        case 2:
                            bVar.f30328J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f30328J);
                            break;
                        case 3:
                            bVar.f30374p = m(typedArrayObtainStyledAttributes, index, bVar.f30374p);
                            break;
                        case 4:
                            bVar.f30372o = m(typedArrayObtainStyledAttributes, index, bVar.f30372o);
                            break;
                        case 5:
                            bVar.f30384z = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 6:
                            bVar.f30322D = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, bVar.f30322D);
                            break;
                        case 7:
                            bVar.f30323E = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, bVar.f30323E);
                            break;
                        case 8:
                            bVar.f30329K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f30329K);
                            break;
                        case 9:
                            bVar.w = m(typedArrayObtainStyledAttributes, index, bVar.w);
                            break;
                        case 10:
                            bVar.f30381v = m(typedArrayObtainStyledAttributes, index, bVar.f30381v);
                            break;
                        case 11:
                            bVar.f30335Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f30335Q);
                            break;
                        case 12:
                            bVar.f30336R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f30336R);
                            break;
                        case 13:
                            bVar.f30332N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f30332N);
                            break;
                        case 14:
                            bVar.f30334P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f30334P);
                            break;
                        case 15:
                            bVar.f30337S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f30337S);
                            break;
                        case 16:
                            bVar.f30333O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f30333O);
                            break;
                        case 17:
                            bVar.f30353e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, bVar.f30353e);
                            break;
                        case 18:
                            bVar.f30355f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, bVar.f30355f);
                            break;
                        case 19:
                            bVar.f30357g = typedArrayObtainStyledAttributes.getFloat(index, bVar.f30357g);
                            break;
                        case 20:
                            bVar.f30382x = typedArrayObtainStyledAttributes.getFloat(index, bVar.f30382x);
                            break;
                        case 21:
                            bVar.f30351d = typedArrayObtainStyledAttributes.getLayoutDimension(index, bVar.f30351d);
                            break;
                        case 22:
                            int i11 = typedArrayObtainStyledAttributes.getInt(index, dVar.f30399b);
                            dVar.f30399b = i11;
                            dVar.f30399b = f30290g[i11];
                            break;
                        case 23:
                            bVar.f30349c = typedArrayObtainStyledAttributes.getLayoutDimension(index, bVar.f30349c);
                            break;
                        case 24:
                            bVar.f30325G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f30325G);
                            break;
                        case 25:
                            bVar.f30361i = m(typedArrayObtainStyledAttributes, index, bVar.f30361i);
                            break;
                        case 26:
                            bVar.f30363j = m(typedArrayObtainStyledAttributes, index, bVar.f30363j);
                            break;
                        case 27:
                            bVar.f30324F = typedArrayObtainStyledAttributes.getInt(index, bVar.f30324F);
                            break;
                        case 28:
                            bVar.f30326H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f30326H);
                            break;
                        case 29:
                            bVar.f30365k = m(typedArrayObtainStyledAttributes, index, bVar.f30365k);
                            break;
                        case 30:
                            bVar.l = m(typedArrayObtainStyledAttributes, index, bVar.l);
                            break;
                        case 31:
                            bVar.f30330L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f30330L);
                            break;
                        case 32:
                            bVar.f30379t = m(typedArrayObtainStyledAttributes, index, bVar.f30379t);
                            break;
                        case 33:
                            bVar.f30380u = m(typedArrayObtainStyledAttributes, index, bVar.f30380u);
                            break;
                        case 34:
                            bVar.f30327I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f30327I);
                            break;
                        case 35:
                            bVar.f30370n = m(typedArrayObtainStyledAttributes, index, bVar.f30370n);
                            break;
                        case 36:
                            bVar.f30368m = m(typedArrayObtainStyledAttributes, index, bVar.f30368m);
                            break;
                        case 37:
                            bVar.f30383y = typedArrayObtainStyledAttributes.getFloat(index, bVar.f30383y);
                            break;
                        case 38:
                            aVar.f30299a = typedArrayObtainStyledAttributes.getResourceId(index, aVar.f30299a);
                            break;
                        case 39:
                            bVar.f30340V = typedArrayObtainStyledAttributes.getFloat(index, bVar.f30340V);
                            break;
                        case 40:
                            bVar.f30339U = typedArrayObtainStyledAttributes.getFloat(index, bVar.f30339U);
                            break;
                        case 41:
                            bVar.f30341W = typedArrayObtainStyledAttributes.getInt(index, bVar.f30341W);
                            break;
                        case 42:
                            bVar.f30342X = typedArrayObtainStyledAttributes.getInt(index, bVar.f30342X);
                            break;
                        case 43:
                            dVar.f30401d = typedArrayObtainStyledAttributes.getFloat(index, dVar.f30401d);
                            break;
                        case 44:
                            eVar.f30415m = true;
                            eVar.f30416n = typedArrayObtainStyledAttributes.getDimension(index, eVar.f30416n);
                            break;
                        case 45:
                            eVar.f30406c = typedArrayObtainStyledAttributes.getFloat(index, eVar.f30406c);
                            break;
                        case 46:
                            eVar.f30407d = typedArrayObtainStyledAttributes.getFloat(index, eVar.f30407d);
                            break;
                        case 47:
                            eVar.f30408e = typedArrayObtainStyledAttributes.getFloat(index, eVar.f30408e);
                            break;
                        case 48:
                            eVar.f30409f = typedArrayObtainStyledAttributes.getFloat(index, eVar.f30409f);
                            break;
                        case 49:
                            eVar.f30410g = typedArrayObtainStyledAttributes.getDimension(index, eVar.f30410g);
                            break;
                        case 50:
                            eVar.f30411h = typedArrayObtainStyledAttributes.getDimension(index, eVar.f30411h);
                            break;
                        case 51:
                            eVar.f30413j = typedArrayObtainStyledAttributes.getDimension(index, eVar.f30413j);
                            break;
                        case 52:
                            eVar.f30414k = typedArrayObtainStyledAttributes.getDimension(index, eVar.f30414k);
                            break;
                        case 53:
                            eVar.l = typedArrayObtainStyledAttributes.getDimension(index, eVar.l);
                            break;
                        case 54:
                            bVar.f30343Y = typedArrayObtainStyledAttributes.getInt(index, bVar.f30343Y);
                            break;
                        case 55:
                            bVar.f30344Z = typedArrayObtainStyledAttributes.getInt(index, bVar.f30344Z);
                            break;
                        case 56:
                            bVar.f30346a0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f30346a0);
                            break;
                        case 57:
                            bVar.f30348b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f30348b0);
                            break;
                        case 58:
                            bVar.f30350c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f30350c0);
                            break;
                        case 59:
                            bVar.f30352d0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f30352d0);
                            break;
                        case 60:
                            eVar.f30405b = typedArrayObtainStyledAttributes.getFloat(index, eVar.f30405b);
                            break;
                        case 61:
                            bVar.f30319A = m(typedArrayObtainStyledAttributes, index, bVar.f30319A);
                            break;
                        case 62:
                            bVar.f30320B = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f30320B);
                            break;
                        case 63:
                            bVar.f30321C = typedArrayObtainStyledAttributes.getFloat(index, bVar.f30321C);
                            break;
                        case 64:
                            c0352c.f30387b = m(typedArrayObtainStyledAttributes, index, c0352c.f30387b);
                            break;
                        case 65:
                            if (typedArrayObtainStyledAttributes.peekValue(index).type != 3) {
                                c0352c.f30389d = X1.c.f25410c[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                            } else {
                                c0352c.f30389d = typedArrayObtainStyledAttributes.getString(index);
                            }
                            break;
                        case 66:
                            c0352c.f30391f = typedArrayObtainStyledAttributes.getInt(index, 0);
                            break;
                        case 67:
                            c0352c.f30393h = typedArrayObtainStyledAttributes.getFloat(index, c0352c.f30393h);
                            break;
                        case 68:
                            dVar.f30402e = typedArrayObtainStyledAttributes.getFloat(index, dVar.f30402e);
                            break;
                        case 69:
                            bVar.f30354e0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                            break;
                        case 70:
                            bVar.f30356f0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                            break;
                        case 71:
                            break;
                        case 72:
                            bVar.f30358g0 = typedArrayObtainStyledAttributes.getInt(index, bVar.f30358g0);
                            break;
                        case 73:
                            bVar.f30360h0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f30360h0);
                            break;
                        case 74:
                            bVar.f30366k0 = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 75:
                            bVar.f30373o0 = typedArrayObtainStyledAttributes.getBoolean(index, bVar.f30373o0);
                            break;
                        case 76:
                            c0352c.f30390e = typedArrayObtainStyledAttributes.getInt(index, c0352c.f30390e);
                            break;
                        case 77:
                            bVar.f30367l0 = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 78:
                            dVar.f30400c = typedArrayObtainStyledAttributes.getInt(index, dVar.f30400c);
                            break;
                        case 79:
                            c0352c.f30392g = typedArrayObtainStyledAttributes.getFloat(index, c0352c.f30392g);
                            break;
                        case 80:
                            bVar.f30369m0 = typedArrayObtainStyledAttributes.getBoolean(index, bVar.f30369m0);
                            break;
                        case 81:
                            bVar.f30371n0 = typedArrayObtainStyledAttributes.getBoolean(index, bVar.f30371n0);
                            break;
                        case 82:
                            c0352c.f30388c = typedArrayObtainStyledAttributes.getInteger(index, c0352c.f30388c);
                            break;
                        case 83:
                            eVar.f30412i = m(typedArrayObtainStyledAttributes, index, eVar.f30412i);
                            break;
                        case 84:
                            c0352c.f30395j = typedArrayObtainStyledAttributes.getInteger(index, c0352c.f30395j);
                            break;
                        case 85:
                            c0352c.f30394i = typedArrayObtainStyledAttributes.getFloat(index, c0352c.f30394i);
                            break;
                        case 86:
                            int i12 = typedArrayObtainStyledAttributes.peekValue(index).type;
                            if (i12 == 1) {
                                int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                c0352c.f30397m = resourceId;
                                if (resourceId != -1) {
                                    c0352c.l = -2;
                                }
                            } else if (i12 != 3) {
                                c0352c.l = typedArrayObtainStyledAttributes.getInteger(index, c0352c.f30397m);
                            } else {
                                String string = typedArrayObtainStyledAttributes.getString(index);
                                c0352c.f30396k = string;
                                if (string.indexOf("/") <= 0) {
                                    c0352c.l = -1;
                                } else {
                                    c0352c.f30397m = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                    c0352c.l = -2;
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
                            bVar.f30377r = m(typedArrayObtainStyledAttributes, index, bVar.f30377r);
                            break;
                        case 92:
                            bVar.f30378s = m(typedArrayObtainStyledAttributes, index, bVar.f30378s);
                            break;
                        case 93:
                            bVar.f30331M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f30331M);
                            break;
                        case 94:
                            bVar.f30338T = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f30338T);
                            break;
                        case 95:
                            n(bVar, typedArrayObtainStyledAttributes, index, 0);
                            break;
                        case 96:
                            n(bVar, typedArrayObtainStyledAttributes, index, 1);
                            break;
                        case 97:
                            bVar.f30375p0 = typedArrayObtainStyledAttributes.getInt(index, bVar.f30375p0);
                            break;
                    }
                    i10++;
                } else if (bVar.f30366k0 != null) {
                    bVar.f30364j0 = null;
                }
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return aVar;
    }

    public static int m(TypedArray typedArray, int i10, int i11) {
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
    public static void n(Object obj, TypedArray typedArray, int i10, int i11) {
        int dimensionPixelSize;
        a.C0351a c0351a;
        b bVar;
        ConstraintLayout.b bVar2;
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
                if (obj instanceof ConstraintLayout.b) {
                    bVar2 = (ConstraintLayout.b) obj;
                    if (i11 == 0) {
                        ((ViewGroup.MarginLayoutParams) bVar2).width = i13;
                        bVar2.f30218W = z10;
                        return;
                    } else {
                        ((ViewGroup.MarginLayoutParams) bVar2).height = i13;
                        bVar2.f30219X = z10;
                        return;
                    }
                }
                if (obj instanceof b) {
                    bVar = (b) obj;
                    if (i11 == 0) {
                        bVar.f30349c = i13;
                        bVar.f30369m0 = z10;
                        return;
                    } else {
                        bVar.f30351d = i13;
                        bVar.f30371n0 = z10;
                        return;
                    }
                }
                if (obj instanceof a.C0351a) {
                    c0351a = (a.C0351a) obj;
                    if (i11 == 0) {
                        c0351a.b(23, i13);
                        c0351a.d(80, z10);
                        return;
                    } else {
                        c0351a.b(21, i13);
                        c0351a.d(81, z10);
                        return;
                    }
                }
                return;
            }
            dimensionPixelSize = typedArray.getDimensionPixelSize(i10, 0);
            z10 = false;
            i13 = dimensionPixelSize;
            if (obj instanceof ConstraintLayout.b) {
                bVar2 = (ConstraintLayout.b) obj;
                if (i11 == 0) {
                    ((ViewGroup.MarginLayoutParams) bVar2).width = i13;
                    bVar2.f30218W = z10;
                    return;
                } else {
                    ((ViewGroup.MarginLayoutParams) bVar2).height = i13;
                    bVar2.f30219X = z10;
                    return;
                }
            }
            if (obj instanceof b) {
                bVar = (b) obj;
                if (i11 == 0) {
                    bVar.f30349c = i13;
                    bVar.f30369m0 = z10;
                    return;
                } else {
                    bVar.f30351d = i13;
                    bVar.f30371n0 = z10;
                    return;
                }
            }
            if (obj instanceof a.C0351a) {
                c0351a = (a.C0351a) obj;
                if (i11 == 0) {
                    c0351a.b(23, i13);
                    c0351a.d(80, z10);
                    return;
                } else {
                    c0351a.b(21, i13);
                    c0351a.d(81, z10);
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
                if (obj instanceof ConstraintLayout.b) {
                    ConstraintLayout.b bVar3 = (ConstraintLayout.b) obj;
                    if (i11 == 0) {
                        ((ViewGroup.MarginLayoutParams) bVar3).width = 0;
                    } else {
                        ((ViewGroup.MarginLayoutParams) bVar3).height = 0;
                    }
                    o(bVar3, strTrim2);
                    return;
                }
                if (obj instanceof b) {
                    ((b) obj).f30384z = strTrim2;
                    return;
                } else {
                    if (obj instanceof a.C0351a) {
                        ((a.C0351a) obj).c(5, strTrim2);
                        return;
                    }
                    return;
                }
            }
            try {
                if ("weight".equalsIgnoreCase(strTrim)) {
                    float f10 = Float.parseFloat(strTrim2);
                    if (obj instanceof ConstraintLayout.b) {
                        ConstraintLayout.b bVar4 = (ConstraintLayout.b) obj;
                        if (i11 == 0) {
                            ((ViewGroup.MarginLayoutParams) bVar4).width = 0;
                            bVar4.f30203H = f10;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) bVar4).height = 0;
                            bVar4.f30204I = f10;
                            return;
                        }
                    }
                    if (obj instanceof b) {
                        b bVar5 = (b) obj;
                        if (i11 == 0) {
                            bVar5.f30349c = 0;
                            bVar5.f30340V = f10;
                            return;
                        } else {
                            bVar5.f30351d = 0;
                            bVar5.f30339U = f10;
                            return;
                        }
                    }
                    if (obj instanceof a.C0351a) {
                        a.C0351a c0351a2 = (a.C0351a) obj;
                        if (i11 == 0) {
                            c0351a2.b(23, 0);
                            c0351a2.a(f10, 39);
                            return;
                        } else {
                            c0351a2.b(21, 0);
                            c0351a2.a(f10, 40);
                            return;
                        }
                    }
                    return;
                }
                if ("parent".equalsIgnoreCase(strTrim)) {
                    float fMax = Math.max(0.0f, Math.min(1.0f, Float.parseFloat(strTrim2)));
                    if (obj instanceof ConstraintLayout.b) {
                        ConstraintLayout.b bVar6 = (ConstraintLayout.b) obj;
                        if (i11 == 0) {
                            ((ViewGroup.MarginLayoutParams) bVar6).width = 0;
                            bVar6.f30213R = fMax;
                            bVar6.f30207L = 2;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) bVar6).height = 0;
                            bVar6.f30214S = fMax;
                            bVar6.f30208M = 2;
                            return;
                        }
                    }
                    if (obj instanceof b) {
                        b bVar7 = (b) obj;
                        if (i11 == 0) {
                            bVar7.f30349c = 0;
                            bVar7.f30354e0 = fMax;
                            bVar7.f30343Y = 2;
                            return;
                        } else {
                            bVar7.f30351d = 0;
                            bVar7.f30356f0 = fMax;
                            bVar7.f30344Z = 2;
                            return;
                        }
                    }
                    if (obj instanceof a.C0351a) {
                        a.C0351a c0351a3 = (a.C0351a) obj;
                        if (i11 == 0) {
                            c0351a3.b(23, 0);
                            c0351a3.b(54, 2);
                        } else {
                            c0351a3.b(21, 0);
                            c0351a3.b(55, 2);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    public static void o(ConstraintLayout.b bVar, String str) {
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
        bVar.f30202G = str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static void p(a aVar, TypedArray typedArray) {
        int i10;
        int indexCount = typedArray.getIndexCount();
        a.C0351a c0351a = new a.C0351a();
        aVar.f30306h = c0351a;
        C0352c c0352c = aVar.f30302d;
        int i11 = 0;
        c0352c.f30386a = false;
        b bVar = aVar.f30303e;
        bVar.f30347b = false;
        d dVar = aVar.f30301c;
        dVar.f30398a = false;
        e eVar = aVar.f30304f;
        eVar.f30404a = false;
        int i12 = 0;
        while (i12 < indexCount) {
            int index = typedArray.getIndex(i12);
            int i13 = f30292i.get(index);
            SparseIntArray sparseIntArray = f30291h;
            switch (i13) {
                case 2:
                    i10 = i11;
                    c0351a.b(2, typedArray.getDimensionPixelSize(index, bVar.f30328J));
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
                    c0351a.c(5, typedArray.getString(index));
                    break;
                case 6:
                    i10 = i11;
                    c0351a.b(6, typedArray.getDimensionPixelOffset(index, bVar.f30322D));
                    break;
                case 7:
                    i10 = i11;
                    c0351a.b(7, typedArray.getDimensionPixelOffset(index, bVar.f30323E));
                    break;
                case 8:
                    i10 = i11;
                    c0351a.b(8, typedArray.getDimensionPixelSize(index, bVar.f30329K));
                    break;
                case 11:
                    i10 = i11;
                    c0351a.b(11, typedArray.getDimensionPixelSize(index, bVar.f30335Q));
                    break;
                case 12:
                    i10 = i11;
                    c0351a.b(12, typedArray.getDimensionPixelSize(index, bVar.f30336R));
                    break;
                case 13:
                    i10 = i11;
                    c0351a.b(13, typedArray.getDimensionPixelSize(index, bVar.f30332N));
                    break;
                case 14:
                    i10 = i11;
                    c0351a.b(14, typedArray.getDimensionPixelSize(index, bVar.f30334P));
                    break;
                case 15:
                    i10 = i11;
                    c0351a.b(15, typedArray.getDimensionPixelSize(index, bVar.f30337S));
                    break;
                case 16:
                    i10 = i11;
                    c0351a.b(16, typedArray.getDimensionPixelSize(index, bVar.f30333O));
                    break;
                case 17:
                    i10 = i11;
                    c0351a.b(17, typedArray.getDimensionPixelOffset(index, bVar.f30353e));
                    break;
                case 18:
                    i10 = i11;
                    c0351a.b(18, typedArray.getDimensionPixelOffset(index, bVar.f30355f));
                    break;
                case 19:
                    i10 = i11;
                    c0351a.a(typedArray.getFloat(index, bVar.f30357g), 19);
                    break;
                case 20:
                    i10 = i11;
                    c0351a.a(typedArray.getFloat(index, bVar.f30382x), 20);
                    break;
                case 21:
                    i10 = i11;
                    c0351a.b(21, typedArray.getLayoutDimension(index, bVar.f30351d));
                    break;
                case 22:
                    i10 = i11;
                    c0351a.b(22, f30290g[typedArray.getInt(index, dVar.f30399b)]);
                    break;
                case 23:
                    i10 = i11;
                    c0351a.b(23, typedArray.getLayoutDimension(index, bVar.f30349c));
                    break;
                case 24:
                    i10 = i11;
                    c0351a.b(24, typedArray.getDimensionPixelSize(index, bVar.f30325G));
                    break;
                case 27:
                    i10 = i11;
                    c0351a.b(27, typedArray.getInt(index, bVar.f30324F));
                    break;
                case 28:
                    i10 = i11;
                    c0351a.b(28, typedArray.getDimensionPixelSize(index, bVar.f30326H));
                    break;
                case 31:
                    i10 = i11;
                    c0351a.b(31, typedArray.getDimensionPixelSize(index, bVar.f30330L));
                    break;
                case 34:
                    i10 = i11;
                    c0351a.b(34, typedArray.getDimensionPixelSize(index, bVar.f30327I));
                    break;
                case 37:
                    i10 = i11;
                    c0351a.a(typedArray.getFloat(index, bVar.f30383y), 37);
                    break;
                case 38:
                    i10 = i11;
                    int resourceId = typedArray.getResourceId(index, aVar.f30299a);
                    aVar.f30299a = resourceId;
                    c0351a.b(38, resourceId);
                    break;
                case 39:
                    i10 = i11;
                    c0351a.a(typedArray.getFloat(index, bVar.f30340V), 39);
                    break;
                case 40:
                    i10 = i11;
                    c0351a.a(typedArray.getFloat(index, bVar.f30339U), 40);
                    break;
                case 41:
                    i10 = i11;
                    c0351a.b(41, typedArray.getInt(index, bVar.f30341W));
                    break;
                case 42:
                    i10 = i11;
                    c0351a.b(42, typedArray.getInt(index, bVar.f30342X));
                    break;
                case 43:
                    i10 = i11;
                    c0351a.a(typedArray.getFloat(index, dVar.f30401d), 43);
                    break;
                case 44:
                    i10 = i11;
                    c0351a.d(44, true);
                    c0351a.a(typedArray.getDimension(index, eVar.f30416n), 44);
                    break;
                case 45:
                    i10 = i11;
                    c0351a.a(typedArray.getFloat(index, eVar.f30406c), 45);
                    break;
                case 46:
                    i10 = i11;
                    c0351a.a(typedArray.getFloat(index, eVar.f30407d), 46);
                    break;
                case 47:
                    i10 = i11;
                    c0351a.a(typedArray.getFloat(index, eVar.f30408e), 47);
                    break;
                case 48:
                    i10 = i11;
                    c0351a.a(typedArray.getFloat(index, eVar.f30409f), 48);
                    break;
                case 49:
                    i10 = i11;
                    c0351a.a(typedArray.getDimension(index, eVar.f30410g), 49);
                    break;
                case 50:
                    i10 = i11;
                    c0351a.a(typedArray.getDimension(index, eVar.f30411h), 50);
                    break;
                case 51:
                    i10 = i11;
                    c0351a.a(typedArray.getDimension(index, eVar.f30413j), 51);
                    break;
                case 52:
                    i10 = i11;
                    c0351a.a(typedArray.getDimension(index, eVar.f30414k), 52);
                    break;
                case 53:
                    i10 = i11;
                    c0351a.a(typedArray.getDimension(index, eVar.l), 53);
                    break;
                case 54:
                    i10 = i11;
                    c0351a.b(54, typedArray.getInt(index, bVar.f30343Y));
                    break;
                case 55:
                    i10 = i11;
                    c0351a.b(55, typedArray.getInt(index, bVar.f30344Z));
                    break;
                case 56:
                    i10 = i11;
                    c0351a.b(56, typedArray.getDimensionPixelSize(index, bVar.f30346a0));
                    break;
                case 57:
                    i10 = i11;
                    c0351a.b(57, typedArray.getDimensionPixelSize(index, bVar.f30348b0));
                    break;
                case 58:
                    i10 = i11;
                    c0351a.b(58, typedArray.getDimensionPixelSize(index, bVar.f30350c0));
                    break;
                case 59:
                    i10 = i11;
                    c0351a.b(59, typedArray.getDimensionPixelSize(index, bVar.f30352d0));
                    break;
                case 60:
                    i10 = i11;
                    c0351a.a(typedArray.getFloat(index, eVar.f30405b), 60);
                    break;
                case 62:
                    i10 = i11;
                    c0351a.b(62, typedArray.getDimensionPixelSize(index, bVar.f30320B));
                    break;
                case 63:
                    i10 = i11;
                    c0351a.a(typedArray.getFloat(index, bVar.f30321C), 63);
                    break;
                case 64:
                    i10 = i11;
                    c0351a.b(64, m(typedArray, index, c0352c.f30387b));
                    break;
                case 65:
                    i10 = i11;
                    if (typedArray.peekValue(index).type != 3) {
                        c0351a.c(65, X1.c.f25410c[typedArray.getInteger(index, i10)]);
                    } else {
                        c0351a.c(65, typedArray.getString(index));
                    }
                    break;
                case 66:
                    i10 = 0;
                    c0351a.b(66, typedArray.getInt(index, 0));
                    break;
                case 67:
                    c0351a.a(typedArray.getFloat(index, c0352c.f30393h), 67);
                    i10 = 0;
                    break;
                case 68:
                    c0351a.a(typedArray.getFloat(index, dVar.f30402e), 68);
                    i10 = 0;
                    break;
                case 69:
                    c0351a.a(typedArray.getFloat(index, 1.0f), 69);
                    i10 = 0;
                    break;
                case 70:
                    c0351a.a(typedArray.getFloat(index, 1.0f), 70);
                    i10 = 0;
                    break;
                case 71:
                    i10 = i11;
                    break;
                case 72:
                    c0351a.b(72, typedArray.getInt(index, bVar.f30358g0));
                    i10 = 0;
                    break;
                case 73:
                    c0351a.b(73, typedArray.getDimensionPixelSize(index, bVar.f30360h0));
                    i10 = 0;
                    break;
                case 74:
                    c0351a.c(74, typedArray.getString(index));
                    i10 = 0;
                    break;
                case 75:
                    c0351a.d(75, typedArray.getBoolean(index, bVar.f30373o0));
                    i10 = 0;
                    break;
                case 76:
                    c0351a.b(76, typedArray.getInt(index, c0352c.f30390e));
                    i10 = 0;
                    break;
                case 77:
                    c0351a.c(77, typedArray.getString(index));
                    i10 = 0;
                    break;
                case 78:
                    c0351a.b(78, typedArray.getInt(index, dVar.f30400c));
                    i10 = 0;
                    break;
                case 79:
                    c0351a.a(typedArray.getFloat(index, c0352c.f30392g), 79);
                    i10 = 0;
                    break;
                case 80:
                    c0351a.d(80, typedArray.getBoolean(index, bVar.f30369m0));
                    i10 = 0;
                    break;
                case 81:
                    c0351a.d(81, typedArray.getBoolean(index, bVar.f30371n0));
                    i10 = 0;
                    break;
                case 82:
                    c0351a.b(82, typedArray.getInteger(index, c0352c.f30388c));
                    i10 = 0;
                    break;
                case 83:
                    c0351a.b(83, m(typedArray, index, eVar.f30412i));
                    i10 = 0;
                    break;
                case 84:
                    c0351a.b(84, typedArray.getInteger(index, c0352c.f30395j));
                    i10 = 0;
                    break;
                case 85:
                    c0351a.a(typedArray.getFloat(index, c0352c.f30394i), 85);
                    i10 = 0;
                    break;
                case 86:
                    int i14 = typedArray.peekValue(index).type;
                    if (i14 == 1) {
                        int resourceId2 = typedArray.getResourceId(index, -1);
                        c0352c.f30397m = resourceId2;
                        c0351a.b(89, resourceId2);
                        if (c0352c.f30397m != -1) {
                            c0352c.l = -2;
                            c0351a.b(88, -2);
                        }
                    } else if (i14 == 3) {
                        String string = typedArray.getString(index);
                        c0352c.f30396k = string;
                        c0351a.c(90, string);
                        if (c0352c.f30396k.indexOf("/") > 0) {
                            int resourceId3 = typedArray.getResourceId(index, -1);
                            c0352c.f30397m = resourceId3;
                            c0351a.b(89, resourceId3);
                            c0352c.l = -2;
                            c0351a.b(88, -2);
                        } else {
                            c0352c.l = -1;
                            c0351a.b(88, -1);
                        }
                    } else {
                        int integer = typedArray.getInteger(index, c0352c.f30397m);
                        c0352c.l = integer;
                        c0351a.b(88, integer);
                    }
                    i10 = 0;
                    break;
                case 87:
                    Integer.toHexString(index);
                    sparseIntArray.get(index);
                    i10 = i11;
                    break;
                case 93:
                    c0351a.b(93, typedArray.getDimensionPixelSize(index, bVar.f30331M));
                    i10 = i11;
                    break;
                case 94:
                    c0351a.b(94, typedArray.getDimensionPixelSize(index, bVar.f30338T));
                    i10 = i11;
                    break;
                case 95:
                    n(c0351a, typedArray, index, i11);
                    i10 = i11;
                    break;
                case 96:
                    n(c0351a, typedArray, index, 1);
                    i10 = i11;
                    break;
                case 97:
                    c0351a.b(97, typedArray.getInt(index, bVar.f30375p0));
                    i10 = i11;
                    break;
                case 98:
                    if (q.f57622i1) {
                        int resourceId4 = typedArray.getResourceId(index, aVar.f30299a);
                        aVar.f30299a = resourceId4;
                        if (resourceId4 == -1) {
                            aVar.f30300b = typedArray.getString(index);
                        }
                    } else if (typedArray.peekValue(index).type == 3) {
                        aVar.f30300b = typedArray.getString(index);
                    } else {
                        aVar.f30299a = typedArray.getResourceId(index, aVar.f30299a);
                    }
                    i10 = i11;
                    break;
                case 99:
                    c0351a.d(99, typedArray.getBoolean(index, bVar.f30359h));
                    i10 = i11;
                    break;
            }
            i12++;
            i11 = i10;
        }
    }

    public final void a(q qVar) {
        a aVar;
        int childCount = qVar.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = qVar.getChildAt(i10);
            int id2 = childAt.getId();
            HashMap<Integer, a> map = this.f30298f;
            if (!map.containsKey(Integer.valueOf(id2))) {
                p113f2.a.c(childAt);
            } else {
                if (this.f30297e && id2 == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (map.containsKey(Integer.valueOf(id2)) && (aVar = map.get(Integer.valueOf(id2))) != null) {
                    androidx.constraintlayout.widget.a.e(childAt, aVar.f30305g);
                }
            }
        }
    }

    public final void b(ConstraintLayout constraintLayout) {
        c(constraintLayout);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    public final void c(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        HashMap<Integer, a> map = this.f30298f;
        HashSet<Integer> hashSet = new HashSet(map.keySet());
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            int id2 = childAt.getId();
            if (!map.containsKey(Integer.valueOf(id2))) {
                p113f2.a.c(childAt);
            } else {
                if (this.f30297e && id2 == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id2 != -1 && map.containsKey(Integer.valueOf(id2))) {
                    hashSet.remove(Integer.valueOf(id2));
                    a aVar = map.get(Integer.valueOf(id2));
                    if (aVar != null) {
                        if (childAt instanceof Barrier) {
                            b bVar = aVar.f30303e;
                            bVar.f30362i0 = 1;
                            Barrier barrier = (Barrier) childAt;
                            barrier.setId(id2);
                            barrier.setType(bVar.f30358g0);
                            barrier.setMargin(bVar.f30360h0);
                            barrier.setAllowsGoneWidget(bVar.f30373o0);
                            int[] iArr = bVar.f30364j0;
                            if (iArr != null) {
                                barrier.setReferencedIds(iArr);
                            } else {
                                String str = bVar.f30366k0;
                                if (str != null) {
                                    int[] iArrG = g(barrier, str);
                                    bVar.f30364j0 = iArrG;
                                    barrier.setReferencedIds(iArrG);
                                }
                            }
                        }
                        ConstraintLayout.b bVar2 = (ConstraintLayout.b) childAt.getLayoutParams();
                        bVar2.a();
                        aVar.a(bVar2);
                        androidx.constraintlayout.widget.a.e(childAt, aVar.f30305g);
                        childAt.setLayoutParams(bVar2);
                        d dVar = aVar.f30301c;
                        if (dVar.f30400c == 0) {
                            childAt.setVisibility(dVar.f30399b);
                        }
                        childAt.setAlpha(dVar.f30401d);
                        e eVar = aVar.f30304f;
                        childAt.setRotation(eVar.f30405b);
                        childAt.setRotationX(eVar.f30406c);
                        childAt.setRotationY(eVar.f30407d);
                        childAt.setScaleX(eVar.f30408e);
                        childAt.setScaleY(eVar.f30409f);
                        if (eVar.f30412i != -1) {
                            View viewFindViewById = ((View) childAt.getParent()).findViewById(eVar.f30412i);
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
                            if (!Float.isNaN(eVar.f30410g)) {
                                childAt.setPivotX(eVar.f30410g);
                            }
                            if (!Float.isNaN(eVar.f30411h)) {
                                childAt.setPivotY(eVar.f30411h);
                            }
                        }
                        childAt.setTranslationX(eVar.f30413j);
                        childAt.setTranslationY(eVar.f30414k);
                        childAt.setTranslationZ(eVar.l);
                        if (eVar.f30415m) {
                            childAt.setElevation(eVar.f30416n);
                        }
                    }
                }
            }
        }
        for (Integer num : hashSet) {
            a aVar2 = map.get(num);
            if (aVar2 != null) {
                b bVar3 = aVar2.f30303e;
                if (bVar3.f30362i0 == 1) {
                    Barrier barrier2 = new Barrier(constraintLayout.getContext());
                    barrier2.setId(num.intValue());
                    int[] iArr2 = bVar3.f30364j0;
                    if (iArr2 != null) {
                        barrier2.setReferencedIds(iArr2);
                    } else {
                        String str2 = bVar3.f30366k0;
                        if (str2 != null) {
                            int[] iArrG2 = g(barrier2, str2);
                            bVar3.f30364j0 = iArrG2;
                            barrier2.setReferencedIds(iArrG2);
                        }
                    }
                    barrier2.setType(bVar3.f30358g0);
                    barrier2.setMargin(bVar3.f30360h0);
                    p134g2.e eVar2 = ConstraintLayout.f30178T;
                    ConstraintLayout.b bVar4 = new ConstraintLayout.b(-2);
                    barrier2.k();
                    aVar2.a(bVar4);
                    constraintLayout.addView(barrier2, bVar4);
                }
                if (bVar3.f30345a) {
                    View guideline = new Guideline(constraintLayout.getContext());
                    guideline.setId(num.intValue());
                    p134g2.e eVar3 = ConstraintLayout.f30178T;
                    ConstraintLayout.b bVar5 = new ConstraintLayout.b(-2);
                    aVar2.a(bVar5);
                    constraintLayout.addView(guideline, bVar5);
                }
            }
        }
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt2 = constraintLayout.getChildAt(i11);
            if (childAt2 instanceof androidx.constraintlayout.widget.b) {
                ((androidx.constraintlayout.widget.b) childAt2).e(constraintLayout);
            }
        }
    }

    public final void e(ConstraintLayout constraintLayout) {
        int i10;
        int i11;
        c cVar = this;
        int childCount = constraintLayout.getChildCount();
        HashMap<Integer, a> map = cVar.f30298f;
        map.clear();
        int i12 = 0;
        while (i12 < childCount) {
            View childAt = constraintLayout.getChildAt(i12);
            ConstraintLayout.b bVar = (ConstraintLayout.b) childAt.getLayoutParams();
            int id2 = childAt.getId();
            if (cVar.f30297e && id2 == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!map.containsKey(Integer.valueOf(id2))) {
                map.put(Integer.valueOf(id2), new a());
            }
            a aVar = map.get(Integer.valueOf(id2));
            if (aVar == null) {
                i10 = childCount;
            } else {
                HashMap<String, androidx.constraintlayout.widget.a> map2 = cVar.f30296d;
                HashMap<String, androidx.constraintlayout.widget.a> map3 = new HashMap<>();
                Class<?> cls = childAt.getClass();
                for (String str : map2.keySet()) {
                    androidx.constraintlayout.widget.a aVar2 = map2.get(str);
                    try {
                        if (str.equals("BackgroundColor")) {
                            map3.put(str, new androidx.constraintlayout.widget.a(aVar2, Integer.valueOf(((ColorDrawable) childAt.getBackground()).getColor())));
                            i11 = childCount;
                        } else {
                            i11 = childCount;
                            try {
                                map3.put(str, new androidx.constraintlayout.widget.a(aVar2, cls.getMethod("getMap" + str, new Class[0]).invoke(childAt, new Object[0])));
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
                aVar.f30305g = map3;
                aVar.c(id2, bVar);
                int visibility = childAt.getVisibility();
                d dVar = aVar.f30301c;
                dVar.f30399b = visibility;
                dVar.f30401d = childAt.getAlpha();
                float rotation = childAt.getRotation();
                e eVar = aVar.f30304f;
                eVar.f30405b = rotation;
                eVar.f30406c = childAt.getRotationX();
                eVar.f30407d = childAt.getRotationY();
                eVar.f30408e = childAt.getScaleX();
                eVar.f30409f = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    eVar.f30410g = pivotX;
                    eVar.f30411h = pivotY;
                }
                eVar.f30413j = childAt.getTranslationX();
                eVar.f30414k = childAt.getTranslationY();
                eVar.l = childAt.getTranslationZ();
                if (eVar.f30415m) {
                    eVar.f30416n = childAt.getElevation();
                }
                if (childAt instanceof Barrier) {
                    Barrier barrier = (Barrier) childAt;
                    boolean allowsGoneWidget = barrier.getAllowsGoneWidget();
                    b bVar2 = aVar.f30303e;
                    bVar2.f30373o0 = allowsGoneWidget;
                    bVar2.f30364j0 = barrier.getReferencedIds();
                    bVar2.f30358g0 = barrier.getType();
                    bVar2.f30360h0 = barrier.getMargin();
                }
            }
            i12++;
            cVar = this;
            childCount = i10;
        }
    }

    public final void f(int i10) {
        HashMap<Integer, a> map = this.f30298f;
        Integer numValueOf = Integer.valueOf(R.id.divider);
        if (!map.containsKey(numValueOf)) {
            map.put(numValueOf, new a());
        }
        a aVar = map.get(numValueOf);
        if (aVar == null) {
            return;
        }
        b bVar = aVar.f30303e;
        bVar.f30380u = i10;
        bVar.f30379t = -1;
        bVar.f30330L = 0;
    }

    public final a i(int i10) {
        HashMap<Integer, a> map = this.f30298f;
        if (!map.containsKey(Integer.valueOf(i10))) {
            map.put(Integer.valueOf(i10), new a());
        }
        return map.get(Integer.valueOf(i10));
    }

    public final a j(int i10) {
        HashMap<Integer, a> map = this.f30298f;
        if (map.containsKey(Integer.valueOf(i10))) {
            return map.get(Integer.valueOf(i10));
        }
        return null;
    }

    public final void k(Context context, int i10) {
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    a aVarH = h(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        aVarH.f30303e.f30345a = true;
                    }
                    this.f30298f.put(Integer.valueOf(aVarH.f30299a), aVarH);
                }
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void l(Context context, XmlResourceParser xmlResourceParser) {
        try {
            int eventType = xmlResourceParser.getEventType();
            a aVarH = null;
            while (eventType != 1) {
                if (eventType == 0) {
                    xmlResourceParser.getName();
                } else if (eventType == 2) {
                    switch (xmlResourceParser.getName()) {
                        case "Constraint":
                            aVarH = h(context, Xml.asAttributeSet(xmlResourceParser), false);
                            break;
                        case "ConstraintOverride":
                            aVarH = h(context, Xml.asAttributeSet(xmlResourceParser), true);
                            break;
                        case "Guideline":
                            aVarH = h(context, Xml.asAttributeSet(xmlResourceParser), false);
                            b bVar = aVarH.f30303e;
                            bVar.f30345a = true;
                            bVar.f30347b = true;
                            break;
                        case "Barrier":
                            aVarH = h(context, Xml.asAttributeSet(xmlResourceParser), false);
                            aVarH.f30303e.f30362i0 = 1;
                            break;
                        case "PropertySet":
                            if (aVarH == null) {
                                throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                            }
                            aVarH.f30301c.a(context, Xml.asAttributeSet(xmlResourceParser));
                            break;
                            break;
                        case "Transform":
                            if (aVarH == null) {
                                throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                            }
                            aVarH.f30304f.b(context, Xml.asAttributeSet(xmlResourceParser));
                            break;
                            break;
                        case "Layout":
                            if (aVarH == null) {
                                throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                            }
                            aVarH.f30303e.b(context, Xml.asAttributeSet(xmlResourceParser));
                            break;
                            break;
                        case "Motion":
                            if (aVarH == null) {
                                throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                            }
                            aVarH.f30302d.b(context, Xml.asAttributeSet(xmlResourceParser));
                            break;
                            break;
                        case "CustomAttribute":
                        case "CustomMethod":
                            if (aVarH == null) {
                                throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                            }
                            androidx.constraintlayout.widget.a.d(context, xmlResourceParser, aVarH.f30305g);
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
                        this.f30298f.put(Integer.valueOf(aVarH.f30299a), aVarH);
                        aVarH = null;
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
