package p631f2;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.Display;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.widget.AbstractC8838b;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.C8839c;
import androidx.constraintlayout.widget.C8840d;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.C16311C;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p003A3.RunnableC0054i;
import p133G3.C1491f;
import p195J3.C2446B;
import p195J3.C2491c;
import p253M0.C3578k;
import p479X1.AbstractC7575b;
import p479X1.C7574a;
import p479X1.C7576c;
import p479X1.C7584k;
import p573c2.C10107a;
import p573c2.C10111e;
import p573c2.C10112f;
import p573c2.C10113g;
import p573c2.C10114h;
import p573c2.C10116j;
import p573c2.C10118l;
import p573c2.C10119m;
import p573c2.InterfaceC10115i;
import p593d2.C18033b;
import p612e2.AbstractC18229c;
import p612e2.AbstractC18230d;
import p612e2.C18228b;
import p650g2.C18629a;
import p650g2.C18632d;
import p650g2.C18634f;
import p943x2.InterfaceC24893o;

/* JADX INFO: renamed from: f2.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C18374q extends ConstraintLayout implements InterfaceC24893o {

    /* JADX INFO: renamed from: i1 */
    public static boolean f59154i1;

    /* JADX INFO: renamed from: A0 */
    public float f59155A0;

    /* JADX INFO: renamed from: B0 */
    public float f59156B0;

    /* JADX INFO: renamed from: C0 */
    public long f59157C0;

    /* JADX INFO: renamed from: D0 */
    public float f59158D0;

    /* JADX INFO: renamed from: E0 */
    public boolean f59159E0;

    /* JADX INFO: renamed from: F0 */
    public ArrayList<C18372o> f59160F0;

    /* JADX INFO: renamed from: G0 */
    public ArrayList<C18372o> f59161G0;

    /* JADX INFO: renamed from: H0 */
    public CopyOnWriteArrayList<i> f59162H0;

    /* JADX INFO: renamed from: I0 */
    public int f59163I0;

    /* JADX INFO: renamed from: J0 */
    public long f59164J0;

    /* JADX INFO: renamed from: K0 */
    public float f59165K0;

    /* JADX INFO: renamed from: L0 */
    public int f59166L0;

    /* JADX INFO: renamed from: M0 */
    public float f59167M0;

    /* JADX INFO: renamed from: N0 */
    public boolean f59168N0;

    /* JADX INFO: renamed from: O0 */
    public int f59169O0;

    /* JADX INFO: renamed from: P0 */
    public int f59170P0;

    /* JADX INFO: renamed from: Q0 */
    public int f59171Q0;

    /* JADX INFO: renamed from: R0 */
    public int f59172R0;

    /* JADX INFO: renamed from: S0 */
    public int f59173S0;

    /* JADX INFO: renamed from: T0 */
    public int f59174T0;

    /* JADX INFO: renamed from: U */
    public C18376s f59175U;

    /* JADX INFO: renamed from: U0 */
    public float f59176U0;

    /* JADX INFO: renamed from: V */
    public AbstractInterpolatorC18373p f59177V;

    /* JADX INFO: renamed from: V0 */
    public final C3578k f59178V0;

    /* JADX INFO: renamed from: W */
    public Interpolator f59179W;

    /* JADX INFO: renamed from: W0 */
    public boolean f59180W0;

    /* JADX INFO: renamed from: X0 */
    public h f59181X0;

    /* JADX INFO: renamed from: Y0 */
    public RunnableC0054i f59182Y0;

    /* JADX INFO: renamed from: Z0 */
    public final Rect f59183Z0;

    /* JADX INFO: renamed from: a0 */
    public float f59184a0;

    /* JADX INFO: renamed from: a1 */
    public boolean f59185a1;

    /* JADX INFO: renamed from: b0 */
    public int f59186b0;

    /* JADX INFO: renamed from: b1 */
    public j f59187b1;

    /* JADX INFO: renamed from: c0 */
    public int f59188c0;

    /* JADX INFO: renamed from: c1 */
    public final f f59189c1;

    /* JADX INFO: renamed from: d0 */
    public int f59190d0;

    /* JADX INFO: renamed from: d1 */
    public boolean f59191d1;

    /* JADX INFO: renamed from: e0 */
    public int f59192e0;

    /* JADX INFO: renamed from: e1 */
    public final RectF f59193e1;

    /* JADX INFO: renamed from: f0 */
    public int f59194f0;

    /* JADX INFO: renamed from: f1 */
    public View f59195f1;

    /* JADX INFO: renamed from: g0 */
    public boolean f59196g0;

    /* JADX INFO: renamed from: g1 */
    public Matrix f59197g1;

    /* JADX INFO: renamed from: h0 */
    public final HashMap<View, C18371n> f59198h0;

    /* JADX INFO: renamed from: h1 */
    public final ArrayList<Integer> f59199h1;

    /* JADX INFO: renamed from: i0 */
    public long f59200i0;

    /* JADX INFO: renamed from: j0 */
    public float f59201j0;

    /* JADX INFO: renamed from: k0 */
    public float f59202k0;

    /* JADX INFO: renamed from: l0 */
    public float f59203l0;

    /* JADX INFO: renamed from: m0 */
    public long f59204m0;

    /* JADX INFO: renamed from: n0 */
    public float f59205n0;

    /* JADX INFO: renamed from: o0 */
    public boolean f59206o0;

    /* JADX INFO: renamed from: p0 */
    public boolean f59207p0;

    /* JADX INFO: renamed from: q0 */
    public i f59208q0;

    /* JADX INFO: renamed from: r0 */
    public int f59209r0;

    /* JADX INFO: renamed from: s0 */
    public e f59210s0;

    /* JADX INFO: renamed from: t0 */
    public boolean f59211t0;

    /* JADX INFO: renamed from: u0 */
    public final C18228b f59212u0;

    /* JADX INFO: renamed from: v0 */
    public final d f59213v0;

    /* JADX INFO: renamed from: w0 */
    public C18359b f59214w0;

    /* JADX INFO: renamed from: x0 */
    public int f59215x0;

    /* JADX INFO: renamed from: y0 */
    public int f59216y0;

    /* JADX INFO: renamed from: z0 */
    public boolean f59217z0;

    /* JADX INFO: renamed from: f2.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ View f59218a;

        public a(View view) {
            this.f59218a = view;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f59218a.setNestedScrollingEnabled(true);
        }
    }

    /* JADX INFO: renamed from: f2.q$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C18374q.this.f59181X0.m24519a();
        }
    }

    /* JADX INFO: renamed from: f2.q$c */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f59220a;

        static {
            int[] iArr = new int[j.values().length];
            f59220a = iArr;
            try {
                iArr[j.UNDEFINED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f59220a[j.SETUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f59220a[j.MOVING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f59220a[j.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: f2.q$d */
    /* JADX INFO: compiled from: MusicApp */
    public class d extends AbstractInterpolatorC18373p {

        /* JADX INFO: renamed from: a */
        public float f59221a = 0.0f;

        /* JADX INFO: renamed from: b */
        public float f59222b = 0.0f;

        /* JADX INFO: renamed from: c */
        public float f59223c;

        public d() {
        }

        @Override // p631f2.AbstractInterpolatorC18373p
        /* JADX INFO: renamed from: a */
        public final float mo24242a() {
            return C18374q.this.f59184a0;
        }

        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f10) {
            float f11 = this.f59221a;
            C18374q c18374q = C18374q.this;
            if (f11 > 0.0f) {
                float f12 = this.f59223c;
                if (f11 / f12 < f10) {
                    f10 = f11 / f12;
                }
                c18374q.f59184a0 = f11 - (f12 * f10);
                return ((f11 * f10) - (((f12 * f10) * f10) / 2.0f)) + this.f59222b;
            }
            float f13 = this.f59223c;
            if ((-f11) / f13 < f10) {
                f10 = (-f11) / f13;
            }
            c18374q.f59184a0 = (f13 * f10) + f11;
            return (((f13 * f10) * f10) / 2.0f) + (f11 * f10) + this.f59222b;
        }
    }

    /* JADX INFO: renamed from: f2.q$e */
    /* JADX INFO: compiled from: MusicApp */
    public class e {

        /* JADX INFO: renamed from: a */
        public float[] f59225a;

        /* JADX INFO: renamed from: b */
        public final int[] f59226b;

        /* JADX INFO: renamed from: c */
        public final float[] f59227c;

        /* JADX INFO: renamed from: d */
        public Path f59228d;

        /* JADX INFO: renamed from: e */
        public final Paint f59229e;

        /* JADX INFO: renamed from: f */
        public final Paint f59230f;

        /* JADX INFO: renamed from: g */
        public final Paint f59231g;

        /* JADX INFO: renamed from: h */
        public final Paint f59232h;

        /* JADX INFO: renamed from: i */
        public final Paint f59233i;

        /* JADX INFO: renamed from: j */
        public final float[] f59234j;

        /* JADX INFO: renamed from: k */
        public int f59235k;

        /* JADX INFO: renamed from: l */
        public final Rect f59236l = new Rect();

        /* JADX INFO: renamed from: m */
        public final int f59237m = 1;

        public e() {
            Paint paint = new Paint();
            this.f59229e = paint;
            paint.setAntiAlias(true);
            paint.setColor(-21965);
            paint.setStrokeWidth(2.0f);
            Paint.Style style = Paint.Style.STROKE;
            paint.setStyle(style);
            Paint paint2 = new Paint();
            this.f59230f = paint2;
            paint2.setAntiAlias(true);
            paint2.setColor(-2067046);
            paint2.setStrokeWidth(2.0f);
            paint2.setStyle(style);
            Paint paint3 = new Paint();
            this.f59231g = paint3;
            paint3.setAntiAlias(true);
            paint3.setColor(-13391360);
            paint3.setStrokeWidth(2.0f);
            paint3.setStyle(style);
            Paint paint4 = new Paint();
            this.f59232h = paint4;
            paint4.setAntiAlias(true);
            paint4.setColor(-13391360);
            paint4.setTextSize(C18374q.this.getContext().getResources().getDisplayMetrics().density * 12.0f);
            this.f59234j = new float[8];
            Paint paint5 = new Paint();
            this.f59233i = paint5;
            paint5.setAntiAlias(true);
            paint3.setPathEffect(new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f));
            this.f59227c = new float[100];
            this.f59226b = new int[50];
        }

        /* JADX INFO: renamed from: a */
        public final void m24507a(Canvas canvas, int i10, int i11, C18371n c18371n) {
            Canvas canvas2;
            int width;
            int height;
            float f10;
            int[] iArr = this.f59226b;
            boolean z10 = false;
            int i12 = 4;
            if (i10 == 4) {
                int i13 = 0;
                boolean z11 = false;
                boolean z12 = false;
                while (i13 < this.f59235k) {
                    int i14 = iArr[i13];
                    boolean z13 = z11;
                    if (i14 == 1) {
                        z13 = true;
                    }
                    if (i14 == 0) {
                        z12 = true;
                    }
                    i13++;
                    z11 = z13;
                    z12 = z12;
                }
                if (z11) {
                    float[] fArr = this.f59225a;
                    canvas.drawLine(fArr[0], fArr[1], fArr[fArr.length - 2], fArr[fArr.length - 1], this.f59231g);
                }
                if (z12) {
                    m24508b(canvas);
                }
            }
            if (i10 == 2) {
                float[] fArr2 = this.f59225a;
                canvas2 = canvas;
                canvas2.drawLine(fArr2[0], fArr2[1], fArr2[fArr2.length - 2], fArr2[fArr2.length - 1], this.f59231g);
            } else {
                canvas2 = canvas;
            }
            if (i10 == 3) {
                m24508b(canvas);
            }
            canvas2.drawLines(this.f59225a, this.f59229e);
            View view = c18371n.f59125b;
            if (view != null) {
                width = view.getWidth();
                height = c18371n.f59125b.getHeight();
            } else {
                width = 0;
                height = 0;
            }
            int i15 = 1;
            while (i15 < i11 - 1) {
                if (i10 != i12 || iArr[i15 - 1] != 0) {
                    int i16 = i15 * 2;
                    float[] fArr3 = this.f59227c;
                    float f11 = fArr3[i16];
                    float f12 = fArr3[i16 + 1];
                    this.f59228d.reset();
                    this.f59228d.moveTo(f11, f12 + 10.0f);
                    this.f59228d.lineTo(f11 + 10.0f, f12);
                    this.f59228d.lineTo(f11, f12 - 10.0f);
                    this.f59228d.lineTo(f11 - 10.0f, f12);
                    this.f59228d.close();
                    int i17 = i15 - 1;
                    c18371n.f59144u.get(i17);
                    Paint paint = this.f59233i;
                    if (i10 == i12) {
                        int i18 = iArr[i17];
                        if (i18 == 1) {
                            m24510d(canvas2, f11 - 0.0f, f12 - 0.0f);
                        } else if (i18 == 0) {
                            m24509c(canvas2, f11 - 0.0f, f12 - 0.0f);
                        } else {
                            if (i18 == 2) {
                                f10 = f12;
                                m24511e(canvas2, f11 - 0.0f, f10 - 0.0f, width, height);
                            }
                            canvas2.drawPath(this.f59228d, paint);
                        }
                        f10 = f12;
                        canvas2.drawPath(this.f59228d, paint);
                    } else {
                        f10 = f12;
                    }
                    if (i10 == 2) {
                        m24510d(canvas2, f11 - 0.0f, f10 - 0.0f);
                    }
                    if (i10 == 3) {
                        m24509c(canvas2, f11 - 0.0f, f10 - 0.0f);
                    }
                    if (i10 == 6) {
                        m24511e(canvas2, f11 - 0.0f, f10 - 0.0f, width, height);
                    }
                    canvas2.drawPath(this.f59228d, paint);
                }
                i15++;
                z10 = z10;
                i12 = 4;
            }
            boolean z14 = z10;
            float[] fArr4 = this.f59225a;
            if (fArr4.length > 1) {
                float f13 = fArr4[z14 ? 1 : 0];
                float f14 = fArr4[1];
                Paint paint2 = this.f59230f;
                canvas2.drawCircle(f13, f14, 8.0f, paint2);
                float[] fArr5 = this.f59225a;
                canvas2.drawCircle(fArr5[fArr5.length - 2], fArr5[fArr5.length - 1], 8.0f, paint2);
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m24508b(Canvas canvas) {
            float[] fArr = this.f59225a;
            float f10 = fArr[0];
            float f11 = fArr[1];
            float f12 = fArr[fArr.length - 2];
            float f13 = fArr[fArr.length - 1];
            float fMin = Math.min(f10, f12);
            float fMax = Math.max(f11, f13);
            float fMax2 = Math.max(f10, f12);
            float fMax3 = Math.max(f11, f13);
            Paint paint = this.f59231g;
            canvas.drawLine(fMin, fMax, fMax2, fMax3, paint);
            canvas.drawLine(Math.min(f10, f12), Math.min(f11, f13), Math.min(f10, f12), Math.max(f11, f13), paint);
        }

        /* JADX INFO: renamed from: c */
        public final void m24509c(Canvas canvas, float f10, float f11) {
            float[] fArr = this.f59225a;
            float f12 = fArr[0];
            float f13 = fArr[1];
            float f14 = fArr[fArr.length - 2];
            float f15 = fArr[fArr.length - 1];
            float fMin = Math.min(f12, f14);
            float fMax = Math.max(f13, f15);
            float fMin2 = f10 - Math.min(f12, f14);
            float fMax2 = Math.max(f13, f15) - f11;
            String str = "" + (((int) (((double) ((fMin2 * 100.0f) / Math.abs(f14 - f12))) + 0.5d)) / 100.0f);
            Paint paint = this.f59232h;
            paint.getTextBounds(str, 0, str.length(), this.f59236l);
            Rect rect = this.f59236l;
            canvas.drawText(str, ((fMin2 / 2.0f) - (rect.width() / 2)) + fMin, f11 - 20.0f, paint);
            float fMin3 = Math.min(f12, f14);
            Paint paint2 = this.f59231g;
            canvas.drawLine(f10, f11, fMin3, f11, paint2);
            String str2 = "" + (((int) (((double) ((fMax2 * 100.0f) / Math.abs(f15 - f13))) + 0.5d)) / 100.0f);
            paint.getTextBounds(str2, 0, str2.length(), this.f59236l);
            canvas.drawText(str2, f10 + 5.0f, fMax - ((fMax2 / 2.0f) - (rect.height() / 2)), paint);
            canvas.drawLine(f10, f11, f10, Math.max(f13, f15), paint2);
        }

        /* JADX INFO: renamed from: d */
        public final void m24510d(Canvas canvas, float f10, float f11) {
            float[] fArr = this.f59225a;
            float f12 = fArr[0];
            float f13 = fArr[1];
            float f14 = fArr[fArr.length - 2];
            float f15 = fArr[fArr.length - 1];
            float fHypot = (float) Math.hypot(f12 - f14, f13 - f15);
            float f16 = f14 - f12;
            float f17 = f15 - f13;
            float f18 = (((f11 - f13) * f17) + ((f10 - f12) * f16)) / (fHypot * fHypot);
            float f19 = (f16 * f18) + f12;
            float f20 = (f18 * f17) + f13;
            Path path = new Path();
            path.moveTo(f10, f11);
            path.lineTo(f19, f20);
            float fHypot2 = (float) Math.hypot(f19 - f10, f20 - f11);
            String str = "" + (((int) ((fHypot2 * 100.0f) / fHypot)) / 100.0f);
            Paint paint = this.f59232h;
            paint.getTextBounds(str, 0, str.length(), this.f59236l);
            canvas.drawTextOnPath(str, path, (fHypot2 / 2.0f) - (this.f59236l.width() / 2), -20.0f, paint);
            canvas.drawLine(f10, f11, f19, f20, this.f59231g);
        }

        /* JADX INFO: renamed from: e */
        public final void m24511e(Canvas canvas, float f10, float f11, int i10, int i11) {
            StringBuilder sb2 = new StringBuilder("");
            C18374q c18374q = C18374q.this;
            sb2.append(((int) (((double) (((f10 - (i10 / 2)) * 100.0f) / (c18374q.getWidth() - i10))) + 0.5d)) / 100.0f);
            String string = sb2.toString();
            Paint paint = this.f59232h;
            paint.getTextBounds(string, 0, string.length(), this.f59236l);
            Rect rect = this.f59236l;
            canvas.drawText(string, ((f10 / 2.0f) - (rect.width() / 2)) + 0.0f, f11 - 20.0f, paint);
            float fMin = Math.min(0.0f, 1.0f);
            Paint paint2 = this.f59231g;
            canvas.drawLine(f10, f11, fMin, f11, paint2);
            String str = "" + (((int) (((double) (((f11 - (i11 / 2)) * 100.0f) / (c18374q.getHeight() - i11))) + 0.5d)) / 100.0f);
            paint.getTextBounds(str, 0, str.length(), this.f59236l);
            canvas.drawText(str, f10 + 5.0f, 0.0f - ((f11 / 2.0f) - (rect.height() / 2)), paint);
            canvas.drawLine(f10, f11, f10, Math.max(0.0f, 1.0f), paint2);
        }
    }

    /* JADX INFO: renamed from: f2.q$f */
    /* JADX INFO: compiled from: MusicApp */
    public class f {

        /* JADX INFO: renamed from: a */
        public C10112f f59239a = new C10112f();

        /* JADX INFO: renamed from: b */
        public C10112f f59240b = new C10112f();

        /* JADX INFO: renamed from: c */
        public C8839c f59241c = null;

        /* JADX INFO: renamed from: d */
        public C8839c f59242d = null;

        /* JADX INFO: renamed from: e */
        public int f59243e;

        /* JADX INFO: renamed from: f */
        public int f59244f;

        public f() {
        }

        /* JADX INFO: renamed from: c */
        public static void m24512c(C10112f c10112f, C10112f c10112f2) {
            C10111e c10116j;
            ArrayList<C10111e> arrayList = c10112f.f37125v0;
            HashMap<C10111e, C10111e> map = new HashMap<>();
            map.put(c10112f, c10112f2);
            c10112f2.f37125v0.clear();
            c10112f2.mo14499k(c10112f, map);
            for (C10111e c10111e : arrayList) {
                if (c10111e instanceof C10107a) {
                    c10116j = new C10107a();
                } else if (c10111e instanceof C10114h) {
                    c10116j = new C10114h();
                } else if (c10111e instanceof C10113g) {
                    c10116j = new C10113g();
                } else if (c10111e instanceof C10118l) {
                    c10116j = new C10118l();
                } else {
                    c10116j = c10111e instanceof InterfaceC10115i ? new C10116j() : new C10111e();
                }
                c10112f2.m14580a(c10116j);
                map.put(c10111e, c10116j);
            }
            for (C10111e c10111e2 : arrayList) {
                map.get(c10111e2).mo14499k(c10111e2, map);
            }
        }

        /* JADX INFO: renamed from: d */
        public static C10111e m24513d(C10112f c10112f, View view) {
            if (c10112f.f37009i0 == view) {
                return c10112f;
            }
            ArrayList<C10111e> arrayList = c10112f.f37125v0;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                C10111e c10111e = arrayList.get(i10);
                if (c10111e.f37009i0 == view) {
                    return c10111e;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: a */
        public final void m24514a() {
            int[] iArr;
            Interpolator interpolatorLoadInterpolator;
            C18374q c18374q = C18374q.this;
            int childCount = c18374q.getChildCount();
            c18374q.f59198h0.clear();
            SparseArray sparseArray = new SparseArray();
            int[] iArr2 = new int[childCount];
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = c18374q.getChildAt(i10);
                C18371n c18371n = new C18371n(childAt);
                int id2 = childAt.getId();
                iArr2[i10] = id2;
                sparseArray.put(id2, c18371n);
                c18374q.f59198h0.put(childAt, c18371n);
            }
            int i11 = 0;
            while (i11 < childCount) {
                View childAt2 = c18374q.getChildAt(i11);
                C18371n c18371n2 = c18374q.f59198h0.get(childAt2);
                if (c18371n2 == null) {
                    iArr = iArr2;
                } else {
                    C8839c c8839c = this.f59241c;
                    C18369l c18369l = c18371n2.f59131h;
                    C18375r c18375r = c18371n2.f59129f;
                    if (c8839c != null) {
                        C10111e c10111eM24513d = m24513d(this.f59239a, childAt2);
                        if (c10111eM24513d != null) {
                            Rect rectM24488q = C18374q.m24488q(c18374q, c10111eM24513d);
                            C8839c c8839c2 = this.f59241c;
                            int width = c18374q.getWidth();
                            int height = c18374q.getHeight();
                            int i12 = c8839c2.f30740c;
                            if (i12 != 0) {
                                C18371n.m24481f(rectM24488q, c18371n2.f59124a, i12, width, height);
                            }
                            c18375r.f59260c = 0.0f;
                            c18375r.f59261d = 0.0f;
                            c18371n2.m24486e(c18375r);
                            iArr = iArr2;
                            c18375r.m24524n(rectM24488q.left, rectM24488q.top, rectM24488q.width(), rectM24488q.height());
                            C8839c.a aVarM11572i = c8839c2.m11572i(c18371n2.f59126c);
                            c18375r.m24522a(aVarM11572i);
                            C8839c.c cVar = aVarM11572i.f30747d;
                            c18371n2.f59135l = cVar.f30840g;
                            c18369l.m24480n(rectM24488q, c8839c2, i12, c18371n2.f59126c);
                            c18371n2.f59118C = aVarM11572i.f30749f.f30861i;
                            c18371n2.f59120E = cVar.f30843j;
                            c18371n2.f59121F = cVar.f30842i;
                            Context context = c18371n2.f59125b.getContext();
                            int i13 = cVar.f30845l;
                            String str = cVar.f30844k;
                            int i14 = cVar.f30846m;
                            if (i13 == -2) {
                                interpolatorLoadInterpolator = AnimationUtils.loadInterpolator(context, i14);
                            } else if (i13 == -1) {
                                interpolatorLoadInterpolator = new InterpolatorC18370m(C7576c.m10067c(str));
                            } else if (i13 == 0) {
                                interpolatorLoadInterpolator = new AccelerateDecelerateInterpolator();
                            } else if (i13 == 1) {
                                interpolatorLoadInterpolator = new AccelerateInterpolator();
                            } else if (i13 == 2) {
                                interpolatorLoadInterpolator = new DecelerateInterpolator();
                            } else if (i13 != 4) {
                                interpolatorLoadInterpolator = i13 != 5 ? null : new OvershootInterpolator();
                            } else {
                                interpolatorLoadInterpolator = new BounceInterpolator();
                            }
                            c18371n2.f59122G = interpolatorLoadInterpolator;
                        } else {
                            iArr = iArr2;
                            if (c18374q.f59209r0 != 0) {
                                C18358a.m24460a();
                                C18358a.m24462c(childAt2);
                                childAt2.getClass();
                            }
                        }
                    } else {
                        iArr = iArr2;
                    }
                    if (this.f59242d != null) {
                        C10111e c10111eM24513d2 = m24513d(this.f59240b, childAt2);
                        if (c10111eM24513d2 != null) {
                            Rect rectM24488q2 = C18374q.m24488q(c18374q, c10111eM24513d2);
                            C8839c c8839c3 = this.f59242d;
                            int width2 = c18374q.getWidth();
                            int height2 = c18374q.getHeight();
                            int i15 = c8839c3.f30740c;
                            if (i15 != 0) {
                                C18371n.m24481f(rectM24488q2, c18371n2.f59124a, i15, width2, height2);
                                rectM24488q2 = c18371n2.f59124a;
                            }
                            C18375r c18375r2 = c18371n2.f59130g;
                            c18375r2.f59260c = 1.0f;
                            c18375r2.f59261d = 1.0f;
                            c18371n2.m24486e(c18375r2);
                            c18375r2.m24524n(rectM24488q2.left, rectM24488q2.top, rectM24488q2.width(), rectM24488q2.height());
                            c18375r2.m24522a(c8839c3.m11572i(c18371n2.f59126c));
                            c18371n2.f59132i.m24480n(rectM24488q2, c8839c3, i15, c18371n2.f59126c);
                        } else if (c18374q.f59209r0 != 0) {
                            C18358a.m24460a();
                            C18358a.m24462c(childAt2);
                            childAt2.getClass();
                        }
                    }
                }
                i11++;
                iArr2 = iArr;
            }
            int[] iArr3 = iArr2;
            for (int i16 = 0; i16 < childCount; i16++) {
                C18371n c18371n3 = (C18371n) sparseArray.get(iArr3[i16]);
                int i17 = c18371n3.f59129f.f59268l;
                if (i17 != -1) {
                    C18371n c18371n4 = (C18371n) sparseArray.get(i17);
                    c18371n3.f59129f.m24525p(c18371n4, c18371n4.f59129f);
                    c18371n3.f59130g.m24525p(c18371n4, c18371n4.f59130g);
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m24515b(int i10, int i11) {
            C18374q c18374q = C18374q.this;
            int optimizationLevel = c18374q.getOptimizationLevel();
            if (c18374q.f59188c0 == c18374q.getStartState()) {
                C10112f c10112f = this.f59240b;
                C8839c c8839c = this.f59242d;
                c18374q.m11542l(c10112f, optimizationLevel, (c8839c == null || c8839c.f30740c == 0) ? i10 : i11, (c8839c == null || c8839c.f30740c == 0) ? i11 : i10);
                C8839c c8839c2 = this.f59241c;
                if (c8839c2 != null) {
                    C10112f c10112f2 = this.f59239a;
                    int i12 = c8839c2.f30740c;
                    int i13 = i12 == 0 ? i10 : i11;
                    if (i12 == 0) {
                        i10 = i11;
                    }
                    c18374q.m11542l(c10112f2, optimizationLevel, i13, i10);
                    return;
                }
                return;
            }
            C8839c c8839c3 = this.f59241c;
            if (c8839c3 != null) {
                C10112f c10112f3 = this.f59239a;
                int i14 = c8839c3.f30740c;
                c18374q.m11542l(c10112f3, optimizationLevel, i14 == 0 ? i10 : i11, i14 == 0 ? i11 : i10);
            }
            C10112f c10112f4 = this.f59240b;
            C8839c c8839c4 = this.f59242d;
            int i15 = (c8839c4 == null || c8839c4.f30740c == 0) ? i10 : i11;
            if (c8839c4 == null || c8839c4.f30740c == 0) {
                i10 = i11;
            }
            c18374q.m11542l(c10112f4, optimizationLevel, i15, i10);
        }

        /* JADX INFO: renamed from: e */
        public final void m24516e(C8839c c8839c, C8839c c8839c2) {
            this.f59241c = c8839c;
            this.f59242d = c8839c2;
            this.f59239a = new C10112f();
            C10112f c10112f = new C10112f();
            this.f59240b = c10112f;
            C10112f c10112f2 = this.f59239a;
            boolean z10 = C18374q.f59154i1;
            C18374q c18374q = C18374q.this;
            C10112f c10112f3 = c18374q.f30627c;
            C18033b.b bVar = c10112f3.f37060z0;
            c10112f2.f37060z0 = bVar;
            c10112f2.f37058x0.f58029f = bVar;
            C18033b.b bVar2 = c10112f3.f37060z0;
            c10112f.f37060z0 = bVar2;
            c10112f.f37058x0.f58029f = bVar2;
            c10112f2.f37125v0.clear();
            this.f59240b.f37125v0.clear();
            m24512c(c18374q.f30627c, this.f59239a);
            m24512c(c18374q.f30627c, this.f59240b);
            if (c18374q.f59203l0 > 0.5d) {
                if (c8839c != null) {
                    m24518g(this.f59239a, c8839c);
                }
                m24518g(this.f59240b, c8839c2);
            } else {
                m24518g(this.f59240b, c8839c2);
                if (c8839c != null) {
                    m24518g(this.f59239a, c8839c);
                }
            }
            this.f59239a.f37040A0 = c18374q.m11539f();
            C10112f c10112f4 = this.f59239a;
            c10112f4.f37057w0.m24021c(c10112f4);
            this.f59240b.f37040A0 = c18374q.m11539f();
            C10112f c10112f5 = this.f59240b;
            c10112f5.f37057w0.m24021c(c10112f5);
            ViewGroup.LayoutParams layoutParams = c18374q.getLayoutParams();
            if (layoutParams != null) {
                if (layoutParams.width == -2) {
                    C10112f c10112f6 = this.f59239a;
                    C10111e.b bVar3 = C10111e.b.WRAP_CONTENT;
                    c10112f6.m14531S(bVar3);
                    this.f59240b.m14531S(bVar3);
                }
                if (layoutParams.height == -2) {
                    C10112f c10112f7 = this.f59239a;
                    C10111e.b bVar4 = C10111e.b.WRAP_CONTENT;
                    c10112f7.m14533U(bVar4);
                    this.f59240b.m14533U(bVar4);
                }
            }
        }

        /* JADX INFO: renamed from: f */
        public final void m24517f() {
            HashMap<View, C18371n> map;
            C18374q c18374q = C18374q.this;
            int i10 = c18374q.f59192e0;
            int i11 = c18374q.f59194f0;
            int mode = View.MeasureSpec.getMode(i10);
            int mode2 = View.MeasureSpec.getMode(i11);
            c18374q.f59173S0 = mode;
            c18374q.f59174T0 = mode2;
            c18374q.getOptimizationLevel();
            m24515b(i10, i11);
            int i12 = 0;
            if (!(c18374q.getParent() instanceof C18374q) || mode != 1073741824 || mode2 != 1073741824) {
                m24515b(i10, i11);
                c18374q.f59169O0 = this.f59239a.m14551v();
                c18374q.f59170P0 = this.f59239a.m14547p();
                c18374q.f59171Q0 = this.f59240b.m14551v();
                int iM14547p = this.f59240b.m14547p();
                c18374q.f59172R0 = iM14547p;
                c18374q.f59168N0 = (c18374q.f59169O0 == c18374q.f59171Q0 && c18374q.f59170P0 == iM14547p) ? false : true;
            }
            int i13 = c18374q.f59169O0;
            int i14 = c18374q.f59170P0;
            int i15 = c18374q.f59173S0;
            if (i15 == Integer.MIN_VALUE || i15 == 0) {
                i13 = (int) ((c18374q.f59176U0 * (c18374q.f59171Q0 - i13)) + i13);
            }
            int i16 = c18374q.f59174T0;
            if (i16 == Integer.MIN_VALUE || i16 == 0) {
                i14 = (int) ((c18374q.f59176U0 * (c18374q.f59172R0 - i14)) + i14);
            }
            C10112f c10112f = this.f59239a;
            c18374q.m11541h(i10, i11, i13, i14, c10112f.f37049J0 || this.f59240b.f37049J0, c10112f.f37050K0 || this.f59240b.f37050K0);
            int childCount = c18374q.getChildCount();
            c18374q.f59189c1.m24514a();
            c18374q.f59207p0 = true;
            SparseArray sparseArray = new SparseArray();
            int i17 = 0;
            while (true) {
                map = c18374q.f59198h0;
                if (i17 >= childCount) {
                    break;
                }
                View childAt = c18374q.getChildAt(i17);
                sparseArray.put(childAt.getId(), map.get(childAt));
                i17++;
            }
            int width = c18374q.getWidth();
            int height = c18374q.getHeight();
            C18376s.b bVar = c18374q.f59175U.f59273c;
            int i18 = bVar != null ? bVar.f59306p : -1;
            if (i18 != -1) {
                for (int i19 = 0; i19 < childCount; i19++) {
                    C18371n c18371n = map.get(c18374q.getChildAt(i19));
                    if (c18371n != null) {
                        c18371n.f59117B = i18;
                    }
                }
            }
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            int[] iArr = new int[map.size()];
            int i20 = 0;
            for (int i21 = 0; i21 < childCount; i21++) {
                C18371n c18371n2 = map.get(c18374q.getChildAt(i21));
                int i22 = c18371n2.f59129f.f59268l;
                if (i22 != -1) {
                    sparseBooleanArray.put(i22, true);
                    iArr[i20] = c18371n2.f59129f.f59268l;
                    i20++;
                }
            }
            for (int i23 = 0; i23 < i20; i23++) {
                C18371n c18371n3 = map.get(c18374q.findViewById(iArr[i23]));
                if (c18371n3 != null) {
                    c18374q.f59175U.m24530e(c18371n3);
                    c18374q.getNanoTime();
                    c18371n3.m24487g(width, height);
                }
            }
            for (int i24 = 0; i24 < childCount; i24++) {
                View childAt2 = c18374q.getChildAt(i24);
                C18371n c18371n4 = map.get(childAt2);
                if (!sparseBooleanArray.get(childAt2.getId()) && c18371n4 != null) {
                    c18374q.f59175U.m24530e(c18371n4);
                    c18374q.getNanoTime();
                    c18371n4.m24487g(width, height);
                }
            }
            C18376s.b bVar2 = c18374q.f59175U.f59273c;
            float f10 = bVar2 != null ? bVar2.f59299i : 0.0f;
            if (f10 != 0.0f) {
                boolean z10 = ((double) f10) < 0.0d;
                float fAbs = Math.abs(f10);
                float fMax = -3.4028235E38f;
                float fMin = Float.MAX_VALUE;
                float fMax2 = -3.4028235E38f;
                float fMin2 = Float.MAX_VALUE;
                for (int i25 = 0; i25 < childCount; i25++) {
                    C18371n c18371n5 = map.get(c18374q.getChildAt(i25));
                    if (!Float.isNaN(c18371n5.f59135l)) {
                        for (int i26 = 0; i26 < childCount; i26++) {
                            C18371n c18371n6 = map.get(c18374q.getChildAt(i26));
                            if (!Float.isNaN(c18371n6.f59135l)) {
                                fMin = Math.min(fMin, c18371n6.f59135l);
                                fMax = Math.max(fMax, c18371n6.f59135l);
                            }
                        }
                        while (i12 < childCount) {
                            C18371n c18371n7 = map.get(c18374q.getChildAt(i12));
                            if (!Float.isNaN(c18371n7.f59135l)) {
                                c18371n7.f59137n = 1.0f / (1.0f - fAbs);
                                if (z10) {
                                    c18371n7.f59136m = fAbs - (((fMax - c18371n7.f59135l) / (fMax - fMin)) * fAbs);
                                } else {
                                    c18371n7.f59136m = fAbs - (((c18371n7.f59135l - fMin) * fAbs) / (fMax - fMin));
                                }
                            }
                            i12++;
                        }
                        return;
                    }
                    C18375r c18375r = c18371n5.f59130g;
                    float f11 = c18375r.f59262e;
                    float f12 = c18375r.f59263f;
                    float f13 = z10 ? f12 - f11 : f12 + f11;
                    fMin2 = Math.min(fMin2, f13);
                    fMax2 = Math.max(fMax2, f13);
                }
                while (i12 < childCount) {
                    C18371n c18371n8 = map.get(c18374q.getChildAt(i12));
                    C18375r c18375r2 = c18371n8.f59130g;
                    float f14 = c18375r2.f59262e;
                    float f15 = c18375r2.f59263f;
                    float f16 = z10 ? f15 - f14 : f15 + f14;
                    c18371n8.f59137n = 1.0f / (1.0f - fAbs);
                    c18371n8.f59136m = fAbs - (((f16 - fMin2) * fAbs) / (fMax2 - fMin2));
                    i12++;
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: g */
        public final void m24518g(C10112f c10112f, C8839c c8839c) {
            C8839c.a aVar;
            C8839c.a aVar2;
            SparseArray<C10111e> sparseArray = new SparseArray<>();
            C8840d.a aVar3 = new C8840d.a();
            sparseArray.clear();
            sparseArray.put(0, c10112f);
            C18374q c18374q = C18374q.this;
            sparseArray.put(c18374q.getId(), c10112f);
            if (c8839c != null && c8839c.f30740c != 0) {
                C10112f c10112f2 = this.f59240b;
                int optimizationLevel = c18374q.getOptimizationLevel();
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(c18374q.getHeight(), C16311C.BUFFER_FLAG_ENCRYPTED);
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(c18374q.getWidth(), C16311C.BUFFER_FLAG_ENCRYPTED);
                boolean z10 = C18374q.f59154i1;
                c18374q.m11542l(c10112f2, optimizationLevel, iMakeMeasureSpec, iMakeMeasureSpec2);
            }
            for (C10111e c10111e : c10112f.f37125v0) {
                c10111e.f37013k0 = true;
                sparseArray.put(((View) c10111e.f37009i0).getId(), c10111e);
            }
            for (C10111e c10111e2 : c10112f.f37125v0) {
                View view = (View) c10111e2.f37009i0;
                int id2 = view.getId();
                HashMap<Integer, C8839c.a> map = c8839c.f30743f;
                if (map.containsKey(Integer.valueOf(id2)) && (aVar2 = map.get(Integer.valueOf(id2))) != null) {
                    aVar2.m11576a(aVar3);
                }
                c10111e2.m14535W(c8839c.m11572i(view.getId()).f30748e.f30795c);
                c10111e2.m14530R(c8839c.m11572i(view.getId()).f30748e.f30797d);
                if (view instanceof AbstractC8838b) {
                    AbstractC8838b abstractC8838b = (AbstractC8838b) view;
                    int id3 = abstractC8838b.getId();
                    HashMap<Integer, C8839c.a> map2 = c8839c.f30743f;
                    if (map2.containsKey(Integer.valueOf(id3)) && (aVar = map2.get(Integer.valueOf(id3))) != null && (c10111e2 instanceof C10116j)) {
                        abstractC8838b.mo11531i(aVar, (C10116j) c10111e2, aVar3, sparseArray);
                    }
                    if (view instanceof Barrier) {
                        ((Barrier) view).m11559k();
                    }
                }
                aVar3.resolveLayoutDirection(c18374q.getLayoutDirection());
                boolean z11 = C18374q.f59154i1;
                c18374q.m11535b(false, view, c10111e2, aVar3, sparseArray);
                if (c8839c.m11572i(view.getId()).f30746c.f30849c == 1) {
                    c10111e2.f37011j0 = view.getVisibility();
                } else {
                    c10111e2.f37011j0 = c8839c.m11572i(view.getId()).f30746c.f30848b;
                }
            }
            for (C10111e c10111e3 : c10112f.f37125v0) {
                if (c10111e3 instanceof C10119m) {
                    AbstractC8838b abstractC8838b2 = (AbstractC8838b) c10111e3.f37009i0;
                    InterfaceC10115i interfaceC10115i = (InterfaceC10115i) c10111e3;
                    abstractC8838b2.getClass();
                    interfaceC10115i.mo14574b();
                    for (int i10 = 0; i10 < abstractC8838b2.f30728b; i10++) {
                        interfaceC10115i.mo14573a(sparseArray.get(abstractC8838b2.f30727a[i10]));
                    }
                    C10119m c10119m = (C10119m) interfaceC10115i;
                    for (int i11 = 0; i11 < c10119m.f37112w0; i11++) {
                        C10111e c10111e4 = c10119m.f37111v0[i11];
                        if (c10111e4 != null) {
                            c10111e4.f36973H = true;
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: f2.q$g */
    /* JADX INFO: compiled from: MusicApp */
    public static class g {

        /* JADX INFO: renamed from: b */
        public static final g f59246b = new g();

        /* JADX INFO: renamed from: a */
        public VelocityTracker f59247a;
    }

    /* JADX INFO: renamed from: f2.q$h */
    /* JADX INFO: compiled from: MusicApp */
    public class h {

        /* JADX INFO: renamed from: a */
        public float f59248a = Float.NaN;

        /* JADX INFO: renamed from: b */
        public float f59249b = Float.NaN;

        /* JADX INFO: renamed from: c */
        public int f59250c = -1;

        /* JADX INFO: renamed from: d */
        public int f59251d = -1;

        public h() {
        }

        /* JADX INFO: renamed from: a */
        public final void m24519a() {
            int i10 = this.f59250c;
            C18374q c18374q = C18374q.this;
            if (i10 != -1 || this.f59251d != -1) {
                if (i10 == -1) {
                    c18374q.m24495G(this.f59251d);
                } else {
                    int i11 = this.f59251d;
                    if (i11 == -1) {
                        c18374q.m24492D(i10);
                    } else {
                        c18374q.m24493E(i10, i11);
                    }
                }
                c18374q.setState(j.SETUP);
            }
            if (Float.isNaN(this.f59249b)) {
                if (Float.isNaN(this.f59248a)) {
                    return;
                }
                c18374q.setProgress(this.f59248a);
            } else {
                c18374q.m24491C(this.f59248a, this.f59249b);
                this.f59248a = Float.NaN;
                this.f59249b = Float.NaN;
                this.f59250c = -1;
                this.f59251d = -1;
            }
        }
    }

    /* JADX INFO: renamed from: f2.q$i */
    /* JADX INFO: compiled from: MusicApp */
    public interface i {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: f2.q$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class j {
        private static final /* synthetic */ j[] $VALUES;
        public static final j FINISHED;
        public static final j MOVING;
        public static final j SETUP;
        public static final j UNDEFINED;

        static {
            j jVar = new j("UNDEFINED", 0);
            UNDEFINED = jVar;
            j jVar2 = new j("SETUP", 1);
            SETUP = jVar2;
            j jVar3 = new j("MOVING", 2);
            MOVING = jVar3;
            j jVar4 = new j("FINISHED", 3);
            FINISHED = jVar4;
            $VALUES = new j[]{jVar, jVar2, jVar3, jVar4};
        }

        public j() {
            throw null;
        }

        public static j valueOf(String str) {
            return (j) Enum.valueOf(j.class, str);
        }

        public static j[] values() {
            return (j[]) $VALUES.clone();
        }
    }

    public C18374q(Context context) {
        super(context);
        this.f59179W = null;
        this.f59184a0 = 0.0f;
        this.f59186b0 = -1;
        this.f59188c0 = -1;
        this.f59190d0 = -1;
        this.f59192e0 = 0;
        this.f59194f0 = 0;
        this.f59196g0 = true;
        this.f59198h0 = new HashMap<>();
        this.f59200i0 = 0L;
        this.f59201j0 = 1.0f;
        this.f59202k0 = 0.0f;
        this.f59203l0 = 0.0f;
        this.f59205n0 = 0.0f;
        this.f59207p0 = false;
        this.f59209r0 = 0;
        this.f59211t0 = false;
        this.f59212u0 = new C18228b();
        this.f59213v0 = new d();
        this.f59217z0 = false;
        this.f59159E0 = false;
        this.f59160F0 = null;
        this.f59161G0 = null;
        this.f59162H0 = null;
        this.f59163I0 = 0;
        this.f59164J0 = -1L;
        this.f59165K0 = 0.0f;
        this.f59166L0 = 0;
        this.f59167M0 = 0.0f;
        this.f59168N0 = false;
        this.f59178V0 = new C3578k();
        this.f59180W0 = false;
        this.f59182Y0 = null;
        new HashMap();
        this.f59183Z0 = new Rect();
        this.f59185a1 = false;
        this.f59187b1 = j.UNDEFINED;
        this.f59189c1 = new f();
        this.f59191d1 = false;
        this.f59193e1 = new RectF();
        this.f59195f1 = null;
        this.f59197g1 = null;
        this.f59199h1 = new ArrayList<>();
        m24505y(null);
    }

    /* JADX INFO: renamed from: q */
    public static Rect m24488q(C18374q c18374q, C10111e c10111e) {
        int iM14553x = c10111e.m14553x();
        Rect rect = c18374q.f59183Z0;
        rect.top = iM14553x;
        rect.left = c10111e.m14552w();
        rect.right = c10111e.m14551v() + rect.left;
        rect.bottom = c10111e.m14547p() + rect.top;
        return rect;
    }

    /* JADX INFO: renamed from: A */
    public final void m24489A() {
        CopyOnWriteArrayList<i> copyOnWriteArrayList;
        if (this.f59208q0 == null && ((copyOnWriteArrayList = this.f59162H0) == null || copyOnWriteArrayList.isEmpty())) {
            return;
        }
        ArrayList<Integer> arrayList = this.f59199h1;
        for (Integer num : arrayList) {
            if (this.f59208q0 != null) {
                num.getClass();
            }
            CopyOnWriteArrayList<i> copyOnWriteArrayList2 = this.f59162H0;
            if (copyOnWriteArrayList2 != null) {
                for (i iVar : copyOnWriteArrayList2) {
                    num.getClass();
                    iVar.getClass();
                }
            }
        }
        arrayList.clear();
    }

    /* JADX INFO: renamed from: B */
    public final void m24490B() {
        this.f59189c1.m24517f();
        invalidate();
    }

    /* JADX INFO: renamed from: C */
    public final void m24491C(float f10, float f11) {
        if (!super.isAttachedToWindow()) {
            if (this.f59181X0 == null) {
                this.f59181X0 = new h();
            }
            h hVar = this.f59181X0;
            hVar.f59248a = f10;
            hVar.f59249b = f11;
            return;
        }
        setProgress(f10);
        setState(j.MOVING);
        this.f59184a0 = f11;
        if (f11 != 0.0f) {
            m24498r(f11 > 0.0f ? 1.0f : 0.0f);
        } else {
            if (f10 == 0.0f || f10 == 1.0f) {
                return;
            }
            m24498r(f10 > 0.5f ? 1.0f : 0.0f);
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m24492D(int i10) {
        setState(j.SETUP);
        this.f59188c0 = i10;
        this.f59186b0 = -1;
        this.f59190d0 = -1;
        C18629a c18629a = this.f30635l;
        if (c18629a == null) {
            C18376s c18376s = this.f59175U;
            if (c18376s != null) {
                c18376s.m24527b(i10).m11568b(this);
                return;
            }
            return;
        }
        float f10 = -1;
        int i11 = c18629a.f60045b;
        SparseArray<C18629a.a> sparseArray = c18629a.f60047d;
        int i12 = 0;
        ConstraintLayout constraintLayout = c18629a.f60044a;
        if (i11 != i10) {
            c18629a.f60045b = i10;
            C18629a.a aVar = sparseArray.get(i10);
            while (true) {
                ArrayList<C18629a.b> arrayList = aVar.f60050b;
                if (i12 >= arrayList.size()) {
                    i12 = -1;
                    break;
                } else if (arrayList.get(i12).m24764a(f10, f10)) {
                    break;
                } else {
                    i12++;
                }
            }
            ArrayList<C18629a.b> arrayList2 = aVar.f60050b;
            C8839c c8839c = i12 == -1 ? aVar.f60052d : arrayList2.get(i12).f60058f;
            if (i12 != -1) {
                int i13 = arrayList2.get(i12).f60057e;
            }
            if (c8839c == null) {
                return;
            }
            c18629a.f60046c = i12;
            c8839c.m11568b(constraintLayout);
            return;
        }
        C18629a.a aVarValueAt = i10 == -1 ? sparseArray.valueAt(0) : sparseArray.get(i11);
        int i14 = c18629a.f60046c;
        if (i14 == -1 || !aVarValueAt.f60050b.get(i14).m24764a(f10, f10)) {
            while (true) {
                ArrayList<C18629a.b> arrayList3 = aVarValueAt.f60050b;
                if (i12 >= arrayList3.size()) {
                    i12 = -1;
                    break;
                } else if (arrayList3.get(i12).m24764a(f10, f10)) {
                    break;
                } else {
                    i12++;
                }
            }
            if (c18629a.f60046c == i12) {
                return;
            }
            ArrayList<C18629a.b> arrayList4 = aVarValueAt.f60050b;
            C8839c c8839c2 = i12 == -1 ? null : arrayList4.get(i12).f60058f;
            if (i12 != -1) {
                int i15 = arrayList4.get(i12).f60057e;
            }
            if (c8839c2 == null) {
                return;
            }
            c18629a.f60046c = i12;
            c8839c2.m11568b(constraintLayout);
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m24493E(int i10, int i11) {
        if (!super.isAttachedToWindow()) {
            if (this.f59181X0 == null) {
                this.f59181X0 = new h();
            }
            h hVar = this.f59181X0;
            hVar.f59250c = i10;
            hVar.f59251d = i11;
            return;
        }
        C18376s c18376s = this.f59175U;
        if (c18376s != null) {
            this.f59186b0 = i10;
            this.f59190d0 = i11;
            c18376s.m24538m(i10, i11);
            this.f59189c1.m24516e(this.f59175U.m24527b(i10), this.f59175U.m24527b(i11));
            m24490B();
            this.f59203l0 = 0.0f;
            m24498r(0.0f);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0076  */
    /* JADX WARN: Code duplicated, block: B:31:0x0088  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a0  */
    /* JADX INFO: renamed from: F */
    public final void m24494F(float f10, float f11, int i10) {
        float f12;
        C18379v c18379v;
        C18379v c18379v2;
        C18379v c18379v3;
        C18379v c18379v4;
        C18379v c18379v5;
        C18379v c18379v6;
        C18379v c18379v7;
        C18376s.b bVar;
        float f13;
        C18379v c18379v8;
        float f14 = f10;
        if (this.f59175U == null || this.f59203l0 == f14) {
            return;
        }
        this.f59211t0 = true;
        this.f59200i0 = getNanoTime();
        C18376s c18376s = this.f59175U;
        C18376s.b bVar2 = c18376s.f59273c;
        float f15 = (bVar2 != null ? bVar2.f59298h : c18376s.f59280j) / 1000.0f;
        this.f59201j0 = f15;
        this.f59205n0 = f14;
        this.f59207p0 = true;
        C18228b c18228b = this.f59212u0;
        float f16 = 0.0f;
        if (i10 != 0 && i10 != 1 && i10 != 2) {
            d dVar = this.f59213v0;
            f12 = 1.0f;
            if (i10 == 4) {
                float f17 = this.f59203l0;
                float fM24531f = c18376s.m24531f();
                dVar.f59221a = f11;
                dVar.f59222b = f17;
                dVar.f59223c = fM24531f;
                this.f59177V = dVar;
            } else if (i10 == 5) {
                float f18 = this.f59203l0;
                float fM24531f2 = c18376s.m24531f();
                if (f11 > 0.0f) {
                    float f19 = f11 / fM24531f2;
                    if (((f11 * f19) - (((fM24531f2 * f19) * f19) / 2.0f)) + f18 > 1.0f) {
                        float f20 = this.f59203l0;
                        float fM24531f3 = this.f59175U.m24531f();
                        dVar.f59221a = f11;
                        dVar.f59222b = f20;
                        dVar.f59223c = fM24531f3;
                        this.f59177V = dVar;
                    } else {
                        float f21 = this.f59203l0;
                        float f22 = this.f59201j0;
                        float fM24531f4 = this.f59175U.m24531f();
                        bVar = this.f59175U.f59273c;
                        if (bVar != null || (c18379v8 = bVar.f59302l) == null) {
                            f13 = 0.0f;
                        } else {
                            f13 = c18379v8.f59336s;
                        }
                        this.f59212u0.m24243b(f21, f14, f11, f22, fM24531f4, f13);
                        this.f59184a0 = 0.0f;
                        int i11 = this.f59188c0;
                        this.f59205n0 = f14;
                        this.f59188c0 = i11;
                        this.f59177V = c18228b;
                    }
                } else {
                    float f23 = (-f11) / fM24531f2;
                    if ((((fM24531f2 * f23) * f23) / 2.0f) + (f11 * f23) + f18 < 0.0f) {
                        float f24 = this.f59203l0;
                        float fM24531f5 = this.f59175U.m24531f();
                        dVar.f59221a = f11;
                        dVar.f59222b = f24;
                        dVar.f59223c = fM24531f5;
                        this.f59177V = dVar;
                    } else {
                        float f25 = this.f59203l0;
                        float f26 = this.f59201j0;
                        float fM24531f6 = this.f59175U.m24531f();
                        bVar = this.f59175U.f59273c;
                        if (bVar != null) {
                            f13 = 0.0f;
                        } else {
                            f13 = 0.0f;
                        }
                        this.f59212u0.m24243b(f25, f14, f11, f26, fM24531f6, f13);
                        this.f59184a0 = 0.0f;
                        int i12 = this.f59188c0;
                        this.f59205n0 = f14;
                        this.f59188c0 = i12;
                        this.f59177V = c18228b;
                    }
                }
            } else if (i10 == 6 || i10 == 7) {
            }
            this.f59206o0 = false;
            this.f59200i0 = getNanoTime();
            invalidate();
        }
        f12 = 1.0f;
        if (i10 == 1 || i10 == 7) {
            f14 = 0.0f;
        } else if (i10 == 2 || i10 == 6) {
            f14 = f12;
        }
        if (((bVar2 == null || (c18379v7 = bVar2.f59302l) == null) ? 0 : c18379v7.f59317D) == 0) {
            float f27 = this.f59203l0;
            float fM24531f7 = c18376s.m24531f();
            C18376s.b bVar3 = this.f59175U.f59273c;
            if (bVar3 != null && (c18379v6 = bVar3.f59302l) != null) {
                f16 = c18379v6.f59336s;
            }
            this.f59212u0.m24243b(f27, f14, f11, f15, fM24531f7, f16);
        } else {
            float f28 = this.f59203l0;
            float f29 = (bVar2 == null || (c18379v5 = bVar2.f59302l) == null) ? 0.0f : c18379v5.f59343z;
            float f30 = (bVar2 == null || (c18379v4 = bVar2.f59302l) == null) ? 0.0f : c18379v4.f59314A;
            float f31 = (bVar2 == null || (c18379v3 = bVar2.f59302l) == null) ? 0.0f : c18379v3.f59342y;
            float f32 = (bVar2 == null || (c18379v2 = bVar2.f59302l) == null) ? 0.0f : c18379v2.f59315B;
            int i13 = (bVar2 == null || (c18379v = bVar2.f59302l) == null) ? 0 : c18379v.f59316C;
            if (c18228b.f58595b == null) {
                C7584k c7584k = new C7584k();
                c7584k.f25798a = 0.5d;
                c7584k.f25806i = 0;
                c18228b.f58595b = c7584k;
            }
            C7584k c7584k2 = c18228b.f58595b;
            c18228b.f58596c = c7584k2;
            c7584k2.f25800c = f14;
            c7584k2.f25798a = f31;
            c7584k2.f25802e = f28;
            c7584k2.f25799b = f30;
            c7584k2.f25804g = f29;
            c7584k2.f25805h = f32;
            c7584k2.f25806i = i13;
            c7584k2.f25801d = 0.0f;
        }
        int i14 = this.f59188c0;
        this.f59205n0 = f14;
        this.f59188c0 = i14;
        this.f59177V = c18228b;
        this.f59206o0 = false;
        this.f59200i0 = getNanoTime();
        invalidate();
    }

    /* JADX INFO: renamed from: G */
    public final void m24495G(int i10) {
        C18634f c18634f;
        if (!super.isAttachedToWindow()) {
            if (this.f59181X0 == null) {
                this.f59181X0 = new h();
            }
            this.f59181X0.f59251d = i10;
            return;
        }
        C18376s c18376s = this.f59175U;
        if (c18376s != null && (c18634f = c18376s.f59272b) != null) {
            int i11 = this.f59188c0;
            float f10 = -1;
            C18634f.a aVar = c18634f.f60087b.get(i10);
            if (aVar != null) {
                ArrayList<C18634f.b> arrayList = aVar.f60089b;
                int i12 = aVar.f60090c;
                if (f10 != -1.0f && f10 != -1.0f) {
                    Iterator<C18634f.b> it = arrayList.iterator();
                    C18634f.b bVar = null;
                    while (true) {
                        if (!it.hasNext()) {
                            if (bVar != null) {
                                i11 = bVar.f60095e;
                                break;
                            } else {
                                i11 = i12;
                                break;
                            }
                        }
                        C18634f.b next = it.next();
                        if (next.m24766a(f10, f10)) {
                            if (i11 == next.f60095e) {
                                break;
                            } else {
                                bVar = next;
                            }
                        }
                    }
                } else if (i12 != i11) {
                    Iterator<C18634f.b> it2 = arrayList.iterator();
                    do {
                        if (!it2.hasNext()) {
                            i11 = i12;
                            break;
                        }
                    } while (i11 != it2.next().f60095e);
                }
            } else {
                i11 = i10;
            }
            if (i11 != -1) {
                i10 = i11;
            }
        }
        int i13 = this.f59188c0;
        if (i13 == i10) {
            return;
        }
        if (this.f59186b0 == i10) {
            m24498r(0.0f);
            return;
        }
        if (this.f59190d0 == i10) {
            m24498r(1.0f);
            return;
        }
        this.f59190d0 = i10;
        if (i13 != -1) {
            m24493E(i13, i10);
            m24498r(1.0f);
            this.f59203l0 = 0.0f;
            m24498r(1.0f);
            this.f59182Y0 = null;
            return;
        }
        this.f59211t0 = false;
        this.f59205n0 = 1.0f;
        this.f59202k0 = 0.0f;
        this.f59203l0 = 0.0f;
        this.f59204m0 = getNanoTime();
        this.f59200i0 = getNanoTime();
        this.f59206o0 = false;
        this.f59177V = null;
        C18376s c18376s2 = this.f59175U;
        C18376s.b bVar2 = c18376s2.f59273c;
        this.f59201j0 = (bVar2 != null ? bVar2.f59298h : c18376s2.f59280j) / 1000.0f;
        this.f59186b0 = -1;
        c18376s2.m24538m(-1, this.f59190d0);
        SparseArray sparseArray = new SparseArray();
        int childCount = getChildCount();
        HashMap<View, C18371n> map = this.f59198h0;
        map.clear();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            map.put(childAt, new C18371n(childAt));
            sparseArray.put(childAt.getId(), map.get(childAt));
        }
        this.f59207p0 = true;
        C8839c c8839cM24527b = this.f59175U.m24527b(i10);
        f fVar = this.f59189c1;
        fVar.m24516e(null, c8839cM24527b);
        m24490B();
        fVar.m24514a();
        int childCount2 = getChildCount();
        for (int i15 = 0; i15 < childCount2; i15++) {
            View childAt2 = getChildAt(i15);
            C18371n c18371n = map.get(childAt2);
            if (c18371n != null) {
                C18375r c18375r = c18371n.f59129f;
                c18375r.f59260c = 0.0f;
                c18375r.f59261d = 0.0f;
                c18375r.m24524n(childAt2.getX(), childAt2.getY(), childAt2.getWidth(), childAt2.getHeight());
                C18369l c18369l = c18371n.f59131h;
                c18369l.getClass();
                childAt2.getX();
                childAt2.getY();
                childAt2.getWidth();
                childAt2.getHeight();
                c18369l.m24479e(childAt2);
            }
        }
        int width = getWidth();
        int height = getHeight();
        for (int i16 = 0; i16 < childCount; i16++) {
            C18371n c18371n2 = map.get(getChildAt(i16));
            if (c18371n2 != null) {
                this.f59175U.m24530e(c18371n2);
                getNanoTime();
                c18371n2.m24487g(width, height);
            }
        }
        C18376s.b bVar3 = this.f59175U.f59273c;
        float f11 = bVar3 != null ? bVar3.f59299i : 0.0f;
        if (f11 != 0.0f) {
            float fMin = Float.MAX_VALUE;
            float fMax = -3.4028235E38f;
            for (int i17 = 0; i17 < childCount; i17++) {
                C18375r c18375r2 = map.get(getChildAt(i17)).f59130g;
                float f12 = c18375r2.f59263f + c18375r2.f59262e;
                fMin = Math.min(fMin, f12);
                fMax = Math.max(fMax, f12);
            }
            for (int i18 = 0; i18 < childCount; i18++) {
                C18371n c18371n3 = map.get(getChildAt(i18));
                C18375r c18375r3 = c18371n3.f59130g;
                float f13 = c18375r3.f59262e;
                float f14 = c18375r3.f59263f;
                c18371n3.f59137n = 1.0f / (1.0f - f11);
                c18371n3.f59136m = f11 - ((((f13 + f14) - fMin) * f11) / (fMax - fMin));
            }
        }
        this.f59202k0 = 0.0f;
        this.f59203l0 = 0.0f;
        this.f59207p0 = true;
        invalidate();
    }

    /* JADX INFO: renamed from: H */
    public final void m24496H(int i10, C8839c c8839c) {
        C18376s c18376s = this.f59175U;
        if (c18376s != null) {
            c18376s.f59277g.put(i10, c8839c);
        }
        this.f59189c1.m24516e(this.f59175U.m24527b(this.f59186b0), this.f59175U.m24527b(this.f59190d0));
        m24490B();
        if (this.f59188c0 == i10) {
            c8839c.m11568b(this);
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m24497I(int i10, View... viewArr) {
        C18376s c18376s = this.f59175U;
        if (c18376s != null) {
            C18382y c18382y = c18376s.f59287q;
            c18382y.getClass();
            ArrayList arrayList = new ArrayList();
            for (C18381x c18381x : c18382y.f59380b) {
                if (c18381x.f59345a == i10) {
                    for (View view : viewArr) {
                        if (c18381x.m24545b(view)) {
                            arrayList.add(view);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        View[] viewArr2 = (View[]) arrayList.toArray(new View[0]);
                        C18374q c18374q = c18382y.f59379a;
                        int currentState = c18374q.getCurrentState();
                        if (c18381x.f59349e == 2) {
                            c18381x.m24544a(c18382y, c18382y.f59379a, currentState, null, viewArr2);
                        } else if (currentState == -1) {
                            c18374q.toString();
                        } else {
                            C18376s c18376s2 = c18374q.f59175U;
                            C8839c c8839cM24527b = c18376s2 == null ? null : c18376s2.m24527b(currentState);
                            if (c8839cM24527b != null) {
                                c18381x.m24544a(c18382y, c18382y.f59379a, currentState, c8839cM24527b, viewArr2);
                            }
                        }
                        arrayList.clear();
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:129:0x0309 A[PHI: r4
      0x0309: PHI (r4v25 float) = (r4v24 float), (r4v33 float) binds: [B:120:0x02e5, B:125:0x02f2] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int i10;
        int i11;
        int i12;
        Iterator<C18371n> it;
        int i13;
        char c10;
        C18375r c18375r;
        int i14;
        Paint paint;
        Paint paint2;
        C18382y c18382y;
        ArrayList<C18381x.a> arrayList;
        int i15 = 0;
        m24500t(false);
        C18376s c18376s = this.f59175U;
        if (c18376s != null && (c18382y = c18376s.f59287q) != null && (arrayList = c18382y.f59382d) != null) {
            Iterator<C18381x.a> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                it2.next().m24548a();
            }
            ArrayList<C18381x.a> arrayList2 = c18382y.f59382d;
            ArrayList<C18381x.a> arrayList3 = c18382y.f59383e;
            arrayList2.removeAll(arrayList3);
            arrayList3.clear();
            if (c18382y.f59382d.isEmpty()) {
                c18382y.f59382d = null;
            }
        }
        super.dispatchDraw(canvas);
        if (this.f59175U == null) {
            return;
        }
        int i16 = 1;
        if ((this.f59209r0 & 1) == 1 && !isInEditMode()) {
            this.f59163I0++;
            long nanoTime = getNanoTime();
            long j10 = this.f59164J0;
            if (j10 != -1) {
                long j11 = nanoTime - j10;
                if (j11 > 200000000) {
                    this.f59165K0 = ((int) ((this.f59163I0 / (j11 * 1.0E-9f)) * 100.0f)) / 100.0f;
                    this.f59163I0 = 0;
                    this.f59164J0 = nanoTime;
                }
            } else {
                this.f59164J0 = nanoTime;
            }
            Paint paint3 = new Paint();
            paint3.setTextSize(42.0f);
            float progress = ((int) (getProgress() * 1000.0f)) / 10.0f;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f59165K0);
            sb2.append(" fps ");
            int i17 = this.f59186b0;
            StringBuilder sbM2562c = C1491f.m2562c(C2446B.m3847a(sb2, i17 == -1 ? "UNDEFINED" : getContext().getResources().getResourceEntryName(i17), " -> "));
            int i18 = this.f59190d0;
            sbM2562c.append(i18 == -1 ? "UNDEFINED" : getContext().getResources().getResourceEntryName(i18));
            sbM2562c.append(" (progress: ");
            sbM2562c.append(progress);
            sbM2562c.append(" ) state=");
            int i19 = this.f59188c0;
            sbM2562c.append(i19 == -1 ? "undefined" : i19 != -1 ? getContext().getResources().getResourceEntryName(i19) : "UNDEFINED");
            String string = sbM2562c.toString();
            paint3.setColor(-16777216);
            canvas.drawText(string, 11.0f, getHeight() - 29, paint3);
            paint3.setColor(-7864184);
            canvas.drawText(string, 10.0f, getHeight() - 30, paint3);
        }
        if (this.f59209r0 > 1) {
            if (this.f59210s0 == null) {
                this.f59210s0 = new e();
            }
            e eVar = this.f59210s0;
            HashMap<View, C18371n> map = this.f59198h0;
            C18376s c18376s2 = this.f59175U;
            C18376s.b bVar = c18376s2.f59273c;
            int i20 = bVar != null ? bVar.f59298h : c18376s2.f59280j;
            int i21 = this.f59209r0;
            eVar.getClass();
            if (map == null || map.size() == 0) {
                return;
            }
            canvas.save();
            C18374q c18374q = C18374q.this;
            boolean zIsInEditMode = c18374q.isInEditMode();
            Paint paint4 = eVar.f59229e;
            if (!zIsInEditMode && (i21 & 1) == 2) {
                String str = c18374q.getContext().getResources().getResourceName(c18374q.f59190d0) + ":" + c18374q.getProgress();
                canvas.drawText(str, 10.0f, c18374q.getHeight() - 30, eVar.f59232h);
                canvas.drawText(str, 11.0f, c18374q.getHeight() - 29, paint4);
            }
            Iterator<C18371n> it3 = map.values().iterator();
            while (it3.hasNext()) {
                C18371n next = it3.next();
                int iMax = next.f59129f.f59259b;
                ArrayList<C18375r> arrayList4 = next.f59144u;
                Iterator<C18375r> it4 = arrayList4.iterator();
                while (it4.hasNext()) {
                    iMax = Math.max(iMax, it4.next().f59259b);
                }
                int iMax2 = Math.max(iMax, next.f59130g.f59259b);
                if (i21 > 0 && iMax2 == 0) {
                    iMax2 = i16;
                }
                if (iMax2 != 0) {
                    float[] fArr = eVar.f59227c;
                    if (fArr != null) {
                        double[] dArrMo10058f = next.f59133j[i15].mo10058f();
                        int[] iArr = eVar.f59226b;
                        if (iArr != null) {
                            Iterator<C18375r> it5 = arrayList4.iterator();
                            int i22 = i15;
                            while (it5.hasNext()) {
                                iArr[i22] = it5.next().f59255L;
                                i22++;
                                i15 = i15;
                            }
                        }
                        i10 = i15;
                        int i23 = i10;
                        int i24 = i23;
                        while (i23 < dArrMo10058f.length) {
                            double[] dArr = dArrMo10058f;
                            next.f59133j[i10].mo10055c(dArr[i23], next.f59139p);
                            next.f59129f.m24523g(dArr[i23], next.f59138o, next.f59139p, fArr, i24);
                            i24 += 2;
                            i23++;
                            dArrMo10058f = dArr;
                        }
                        i15 = i24 / 2;
                    } else {
                        i10 = i15;
                    }
                    eVar.f59235k = i15;
                    if (iMax2 >= i16) {
                        int i25 = i20 / 16;
                        float[] fArr2 = eVar.f59225a;
                        if (fArr2 == null || fArr2.length != i25 * 2) {
                            eVar.f59225a = new float[i25 * 2];
                            eVar.f59228d = new Path();
                        }
                        int i26 = eVar.f59237m;
                        float f10 = i26;
                        canvas.translate(f10, f10);
                        paint4.setColor(1996488704);
                        Paint paint5 = eVar.f59233i;
                        paint5.setColor(1996488704);
                        Paint paint6 = eVar.f59230f;
                        paint6.setColor(1996488704);
                        Paint paint7 = eVar.f59231g;
                        paint7.setColor(1996488704);
                        float[] fArr3 = eVar.f59225a;
                        i11 = i21;
                        float f11 = 1.0f / (i25 - 1);
                        float f12 = 1.0f;
                        HashMap<String, AbstractC18230d> map2 = next.f59148y;
                        AbstractC18230d abstractC18230d = map2 == null ? null : map2.get("translationX");
                        it = it3;
                        HashMap<String, AbstractC18230d> map3 = next.f59148y;
                        i13 = i20;
                        AbstractC18230d abstractC18230d2 = map3 == null ? null : map3.get("translationY");
                        HashMap<String, AbstractC18229c> map4 = next.f59149z;
                        AbstractC18229c abstractC18229c = map4 == null ? null : map4.get("translationX");
                        HashMap<String, AbstractC18229c> map5 = next.f59149z;
                        AbstractC18229c abstractC18229c2 = map5 == null ? null : map5.get("translationY");
                        int i27 = i10;
                        while (true) {
                            c18375r = next.f59129f;
                            float f13 = Float.NaN;
                            i14 = i26;
                            if (i27 >= i25) {
                                break;
                            }
                            float fMin = i27 * f11;
                            int i28 = i25;
                            float f14 = next.f59137n;
                            if (f14 != f12) {
                                float f15 = next.f59136m;
                                if (fMin < f15) {
                                    fMin = 0.0f;
                                }
                                if (fMin > f15) {
                                    paint = paint5;
                                    paint2 = paint6;
                                    if (fMin < 1.0d) {
                                        fMin = Math.min((fMin - f15) * f14, f12);
                                    }
                                } else {
                                    paint = paint5;
                                    paint2 = paint6;
                                }
                            } else {
                                paint = paint5;
                                paint2 = paint6;
                            }
                            double dMo10068a = fMin;
                            C7576c c7576c = c18375r.f59258a;
                            float f16 = 0.0f;
                            for (C18375r c18375r2 : arrayList4) {
                                int i29 = i27;
                                C7576c c7576c2 = c18375r2.f59258a;
                                if (c7576c2 != null) {
                                    float f17 = c18375r2.f59260c;
                                    if (f17 < fMin) {
                                        f16 = f17;
                                        c7576c = c7576c2;
                                    } else if (Float.isNaN(f13)) {
                                        f13 = c18375r2.f59260c;
                                    }
                                }
                                i27 = i29;
                            }
                            int i30 = i27;
                            if (c7576c != null) {
                                if (Float.isNaN(f13)) {
                                    f13 = 1.0f;
                                }
                                float f18 = f13 - f16;
                                dMo10068a = (((float) c7576c.mo10068a((fMin - f16) / f18)) * f18) + f16;
                            }
                            next.f59133j[i10].mo10055c(dMo10068a, next.f59139p);
                            C7574a c7574a = next.f59134k;
                            if (c7574a != null) {
                                double[] dArr2 = next.f59139p;
                                if (dArr2.length > 0) {
                                    c7574a.mo10055c(dMo10068a, dArr2);
                                }
                            }
                            int i31 = i30 * 2;
                            next.f59129f.m24523g(dMo10068a, next.f59138o, next.f59139p, fArr3, i31);
                            if (abstractC18229c != null) {
                                fArr3[i31] = abstractC18229c.m10072a(fMin) + fArr3[i31];
                            } else if (abstractC18230d != null) {
                                fArr3[i31] = abstractC18230d.m10080a(fMin) + fArr3[i31];
                            }
                            if (abstractC18229c2 != null) {
                                int i32 = i31 + 1;
                                fArr3[i32] = abstractC18229c2.m10072a(fMin) + fArr3[i32];
                            } else if (abstractC18230d2 != null) {
                                int i33 = i31 + 1;
                                fArr3[i33] = abstractC18230d2.m10080a(fMin) + fArr3[i33];
                            }
                            i27 = i30 + 1;
                            i26 = i14;
                            i25 = i28;
                            paint5 = paint;
                            paint6 = paint2;
                            f12 = 1.0f;
                        }
                        eVar.m24507a(canvas, iMax2, eVar.f59235k, next);
                        paint4.setColor(-21965);
                        paint6.setColor(-2067046);
                        paint5.setColor(-2067046);
                        paint7.setColor(-13391360);
                        float f19 = -i14;
                        canvas.translate(f19, f19);
                        eVar.m24507a(canvas, iMax2, eVar.f59235k, next);
                        char c11 = 5;
                        if (iMax2 == 5) {
                            eVar.f59228d.reset();
                            int i34 = i10;
                            while (i34 <= 50) {
                                next.f59133j[i10].mo10055c(next.m24482a(i34 / 50, null), next.f59139p);
                                int[] iArr2 = next.f59138o;
                                double[] dArr3 = next.f59139p;
                                float f20 = c18375r.f59262e;
                                float fCos = c18375r.f59263f;
                                float f21 = c18375r.f59264g;
                                float f22 = c18375r.f59265h;
                                char c12 = c11;
                                int i35 = i10;
                                while (i35 < iArr2.length) {
                                    int[] iArr3 = iArr2;
                                    float f23 = (float) dArr3[i35];
                                    int i36 = iArr3[i35];
                                    if (i36 == 1) {
                                        f20 = f23;
                                    } else if (i36 == 2) {
                                        fCos = f23;
                                    } else if (i36 == 3) {
                                        f21 = f23;
                                    } else if (i36 == 4) {
                                        f22 = f23;
                                    }
                                    i35++;
                                    iArr2 = iArr3;
                                }
                                if (c18375r.f59270y != null) {
                                    double d10 = 0.0f;
                                    double d11 = f20;
                                    double d12 = fCos;
                                    float fSin = (float) (((Math.sin(d12) * d11) + d10) - ((double) (f21 / 2.0f)));
                                    fCos = (float) ((d10 - (Math.cos(d12) * d11)) - ((double) (f22 / 2.0f)));
                                    f20 = fSin;
                                }
                                float f24 = f21 + f20;
                                float f25 = f22 + fCos;
                                Float.isNaN(Float.NaN);
                                Float.isNaN(Float.NaN);
                                float f26 = f20 + 0.0f;
                                float f27 = fCos + 0.0f;
                                float f28 = f24 + 0.0f;
                                float f29 = f25 + 0.0f;
                                float[] fArr4 = eVar.f59234j;
                                fArr4[i10] = f26;
                                fArr4[1] = f27;
                                fArr4[2] = f28;
                                fArr4[3] = f27;
                                fArr4[4] = f28;
                                fArr4[c12] = f29;
                                fArr4[6] = f26;
                                fArr4[7] = f29;
                                eVar.f59228d.moveTo(f26, f27);
                                eVar.f59228d.lineTo(fArr4[2], fArr4[3]);
                                eVar.f59228d.lineTo(fArr4[4], fArr4[c12]);
                                eVar.f59228d.lineTo(fArr4[6], fArr4[7]);
                                eVar.f59228d.close();
                                i34++;
                                c11 = c12;
                            }
                            c10 = 2;
                            i12 = 1;
                            paint4.setColor(1140850688);
                            canvas.translate(2.0f, 2.0f);
                            canvas.drawPath(eVar.f59228d, paint4);
                            canvas.translate(-2.0f, -2.0f);
                            paint4.setColor(-65536);
                            canvas.drawPath(eVar.f59228d, paint4);
                        } else {
                            c10 = 2;
                            i12 = 1;
                        }
                    } else {
                        i11 = i21;
                        i12 = i16;
                        it = it3;
                        i13 = i20;
                        c10 = 2;
                    }
                    i16 = i12;
                    i21 = i11;
                    it3 = it;
                    i15 = i10;
                    i20 = i13;
                }
            }
            canvas.restore();
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    /* JADX INFO: renamed from: g */
    public final void mo11540g(int i10) {
        this.f30635l = null;
    }

    public int[] getConstraintSetIds() {
        C18376s c18376s = this.f59175U;
        if (c18376s == null) {
            return null;
        }
        SparseArray<C8839c> sparseArray = c18376s.f59277g;
        int size = sparseArray.size();
        int[] iArr = new int[size];
        for (int i10 = 0; i10 < size; i10++) {
            iArr[i10] = sparseArray.keyAt(i10);
        }
        return iArr;
    }

    public int getCurrentState() {
        return this.f59188c0;
    }

    public ArrayList<C18376s.b> getDefinedTransitions() {
        C18376s c18376s = this.f59175U;
        if (c18376s == null) {
            return null;
        }
        return c18376s.f59274d;
    }

    public C18359b getDesignTool() {
        if (this.f59214w0 == null) {
            this.f59214w0 = new C18359b();
        }
        return this.f59214w0;
    }

    public int getEndState() {
        return this.f59190d0;
    }

    public long getNanoTime() {
        return System.nanoTime();
    }

    public float getProgress() {
        return this.f59203l0;
    }

    public C18376s getScene() {
        return this.f59175U;
    }

    public int getStartState() {
        return this.f59186b0;
    }

    public float getTargetPosition() {
        return this.f59205n0;
    }

    public Bundle getTransitionState() {
        if (this.f59181X0 == null) {
            this.f59181X0 = new h();
        }
        h hVar = this.f59181X0;
        C18374q c18374q = C18374q.this;
        hVar.f59251d = c18374q.f59190d0;
        hVar.f59250c = c18374q.f59186b0;
        hVar.f59249b = c18374q.getVelocity();
        hVar.f59248a = c18374q.getProgress();
        h hVar2 = this.f59181X0;
        hVar2.getClass();
        Bundle bundle = new Bundle();
        bundle.putFloat("motion.progress", hVar2.f59248a);
        bundle.putFloat("motion.velocity", hVar2.f59249b);
        bundle.putInt("motion.StartState", hVar2.f59250c);
        bundle.putInt("motion.EndState", hVar2.f59251d);
        return bundle;
    }

    public long getTransitionTimeMs() {
        C18376s c18376s = this.f59175U;
        if (c18376s != null) {
            C18376s.b bVar = c18376s.f59273c;
            this.f59201j0 = (bVar != null ? bVar.f59298h : c18376s.f59280j) / 1000.0f;
        }
        return (long) (this.f59201j0 * 1000.0f);
    }

    public float getVelocity() {
        return this.f59184a0;
    }

    @Override // p943x2.InterfaceC24892n
    /* JADX INFO: renamed from: i */
    public final void mo7161i(View view, View view2, int i10, int i11) {
        this.f59157C0 = getNanoTime();
        this.f59158D0 = 0.0f;
        this.f59155A0 = 0.0f;
        this.f59156B0 = 0.0f;
    }

    @Override // p943x2.InterfaceC24892n
    /* JADX INFO: renamed from: j */
    public final void mo7162j(View view, int i10) {
        C18379v c18379v;
        C18376s c18376s = this.f59175U;
        if (c18376s != null) {
            float f10 = this.f59158D0;
            if (f10 == 0.0f) {
                return;
            }
            float f11 = this.f59155A0 / f10;
            float f12 = this.f59156B0 / f10;
            C18376s.b bVar = c18376s.f59273c;
            if (bVar == null || (c18379v = bVar.f59302l) == null) {
                return;
            }
            c18379v.f59330m = false;
            C18374q c18374q = c18379v.f59335r;
            float progress = c18374q.getProgress();
            c18379v.f59335r.m24503w(c18379v.f59321d, progress, c18379v.f59325h, c18379v.f59324g, c18379v.f59331n);
            float f13 = c18379v.f59328k;
            float[] fArr = c18379v.f59331n;
            float f14 = f13 != 0.0f ? (f11 * f13) / fArr[0] : (f12 * c18379v.f59329l) / fArr[1];
            if (!Float.isNaN(f14)) {
                progress += f14 / 3.0f;
            }
            if (progress != 0.0f) {
                boolean z10 = progress != 1.0f;
                int i11 = c18379v.f59320c;
                if ((i11 != 3) && z10) {
                    c18374q.m24494F(((double) progress) >= 0.5d ? 1.0f : 0.0f, f14, i11);
                }
            }
        }
    }

    @Override // p943x2.InterfaceC24892n
    /* JADX INFO: renamed from: k */
    public final void mo7163k(View view, int i10, int i11, int[] iArr, int i12) {
        C18376s.b bVar;
        boolean z10;
        float f10;
        C18379v c18379v;
        float f11;
        C18379v c18379v2;
        C18379v c18379v3;
        C18379v c18379v4;
        int i13;
        C18376s c18376s = this.f59175U;
        if (c18376s == null || (bVar = c18376s.f59273c) == null || (z10 = bVar.f59305o)) {
            return;
        }
        int i14 = -1;
        if (z10 || (c18379v4 = bVar.f59302l) == null || (i13 = c18379v4.f59322e) == -1 || view.getId() == i13) {
            C18376s.b bVar2 = c18376s.f59273c;
            if ((bVar2 == null || (c18379v3 = bVar2.f59302l) == null) ? false : c18379v3.f59338u) {
                C18379v c18379v5 = bVar.f59302l;
                if (c18379v5 != null && (c18379v5.f59340w & 4) != 0) {
                    i14 = i11;
                }
                float f12 = this.f59202k0;
                if ((f12 == 1.0f || f12 == 0.0f) && view.canScrollVertically(i14)) {
                    return;
                }
            }
            C18379v c18379v6 = bVar.f59302l;
            if (c18379v6 == null || (c18379v6.f59340w & 1) == 0) {
                f10 = 0.0f;
            } else {
                float f13 = i10;
                float f14 = i11;
                C18376s.b bVar3 = c18376s.f59273c;
                if (bVar3 == null || (c18379v2 = bVar3.f59302l) == null) {
                    f10 = 0.0f;
                    f11 = 0.0f;
                } else {
                    f10 = 0.0f;
                    c18379v2.f59335r.m24503w(c18379v2.f59321d, c18379v2.f59335r.getProgress(), c18379v2.f59325h, c18379v2.f59324g, c18379v2.f59331n);
                    float f15 = c18379v2.f59328k;
                    float[] fArr = c18379v2.f59331n;
                    if (f15 != 0.0f) {
                        if (fArr[0] == 0.0f) {
                            fArr[0] = 1.0E-7f;
                        }
                        f11 = (f13 * f15) / fArr[0];
                    } else {
                        if (fArr[1] == 0.0f) {
                            fArr[1] = 1.0E-7f;
                        }
                        f11 = (f14 * c18379v2.f59329l) / fArr[1];
                    }
                }
                float f16 = this.f59203l0;
                if ((f16 <= f10 && f11 < f10) || (f16 >= 1.0f && f11 > f10)) {
                    view.setNestedScrollingEnabled(false);
                    view.post(new a(view));
                    return;
                }
            }
            float f17 = this.f59202k0;
            long nanoTime = getNanoTime();
            float f18 = i10;
            this.f59155A0 = f18;
            float f19 = i11;
            this.f59156B0 = f19;
            this.f59158D0 = (float) ((nanoTime - this.f59157C0) * 1.0E-9d);
            this.f59157C0 = nanoTime;
            C18376s.b bVar4 = c18376s.f59273c;
            if (bVar4 != null && (c18379v = bVar4.f59302l) != null) {
                C18374q c18374q = c18379v.f59335r;
                float progress = c18374q.getProgress();
                if (!c18379v.f59330m) {
                    c18379v.f59330m = true;
                    c18374q.setProgress(progress);
                }
                c18379v.f59335r.m24503w(c18379v.f59321d, progress, c18379v.f59325h, c18379v.f59324g, c18379v.f59331n);
                float f20 = c18379v.f59328k;
                float[] fArr2 = c18379v.f59331n;
                if (Math.abs((c18379v.f59329l * fArr2[1]) + (f20 * fArr2[0])) < 0.01d) {
                    fArr2[0] = 0.01f;
                    fArr2[1] = 0.01f;
                }
                float f21 = c18379v.f59328k;
                float fMax = Math.max(Math.min(progress + (f21 != f10 ? (f18 * f21) / fArr2[0] : (f19 * c18379v.f59329l) / fArr2[1]), 1.0f), f10);
                if (fMax != c18374q.getProgress()) {
                    c18374q.setProgress(fMax);
                }
            }
            if (f17 != this.f59202k0) {
                iArr[0] = i10;
                iArr[1] = i11;
            }
            m24500t(false);
            if (iArr[0] == 0 && iArr[1] == 0) {
                return;
            }
            this.f59217z0 = true;
        }
    }

    @Override // p943x2.InterfaceC24893o
    /* JADX INFO: renamed from: m */
    public final void mo7164m(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        if (this.f59217z0 || i10 != 0 || i11 != 0) {
            iArr[0] = iArr[0] + i12;
            iArr[1] = iArr[1] + i13;
        }
        this.f59217z0 = false;
    }

    @Override // p943x2.InterfaceC24892n
    /* JADX INFO: renamed from: o */
    public final boolean mo7166o(View view, View view2, int i10, int i11) {
        C18376s.b bVar;
        C18379v c18379v;
        C18376s c18376s = this.f59175U;
        return (c18376s == null || (bVar = c18376s.f59273c) == null || (c18379v = bVar.f59302l) == null || (c18379v.f59340w & 2) != 0) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        C18376s.b bVar;
        int i10;
        super.onAttachedToWindow();
        Display display = getDisplay();
        if (display != null) {
            display.getRotation();
        }
        C18376s c18376s = this.f59175U;
        if (c18376s != null && (i10 = this.f59188c0) != -1) {
            C8839c c8839cM24527b = c18376s.m24527b(i10);
            C18376s c18376s2 = this.f59175U;
            int i11 = 0;
            loop0: while (true) {
                SparseArray<C8839c> sparseArray = c18376s2.f59277g;
                if (i11 >= sparseArray.size()) {
                    break;
                }
                int iKeyAt = sparseArray.keyAt(i11);
                SparseIntArray sparseIntArray = c18376s2.f59279i;
                int i12 = sparseIntArray.get(iKeyAt);
                int size = sparseIntArray.size();
                while (i12 > 0) {
                    if (i12 == iKeyAt) {
                        break loop0;
                    }
                    int i13 = size - 1;
                    if (size < 0) {
                        break loop0;
                    }
                    i12 = sparseIntArray.get(i12);
                    size = i13;
                }
                c18376s2.m24537l(iKeyAt, this);
                i11++;
            }
            if (c8839cM24527b != null) {
                c8839cM24527b.m11568b(this);
            }
            this.f59186b0 = this.f59188c0;
        }
        m24506z();
        h hVar = this.f59181X0;
        if (hVar != null) {
            if (this.f59185a1) {
                post(new b());
                return;
            } else {
                hVar.m24519a();
                return;
            }
        }
        C18376s c18376s3 = this.f59175U;
        if (c18376s3 == null || (bVar = c18376s3.f59273c) == null || bVar.f59304n != 4) {
            return;
        }
        m24498r(1.0f);
        this.f59182Y0 = null;
        setState(j.SETUP);
        setState(j.MOVING);
    }

    /* JADX WARN: Code duplicated, block: B:130:0x0103 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:0x010e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x00f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x00f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x00f6  */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        C18379v c18379v;
        int i10;
        RectF rectFM24542b;
        C18374q c18374q;
        int currentState;
        C18376s c18376s = this.f59175U;
        if (c18376s == null || !this.f59196g0) {
            return false;
        }
        C18382y c18382y = c18376s.f59287q;
        if (c18382y == null || (currentState = (c18374q = c18382y.f59379a).getCurrentState()) == -1) {
            z10 = false;
        } else {
            HashSet<View> hashSet = c18382y.f59381c;
            ArrayList<C18381x> arrayList = c18382y.f59380b;
            if (hashSet == null) {
                c18382y.f59381c = new HashSet<>();
                for (C18381x c18381x : arrayList) {
                    int childCount = c18374q.getChildCount();
                    for (int i11 = 0; i11 < childCount; i11++) {
                        View childAt = c18374q.getChildAt(i11);
                        if (c18381x.m24546c(childAt)) {
                            childAt.getId();
                            c18382y.f59381c.add(childAt);
                        }
                    }
                }
            }
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            Rect rect = new Rect();
            int action = motionEvent.getAction();
            ArrayList<C18381x.a> arrayList2 = c18382y.f59382d;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                for (C18381x.a aVar : c18382y.f59382d) {
                    if (action != 1) {
                        if (action != 2) {
                            aVar.getClass();
                        } else {
                            View view = aVar.f59368c.f59125b;
                            Rect rect2 = aVar.f59377l;
                            view.getHitRect(rect2);
                            if (!rect2.contains((int) x10, (int) y10) && !aVar.f59373h) {
                                aVar.m24549b();
                            }
                        }
                    } else if (!aVar.f59373h) {
                        aVar.m24549b();
                    }
                }
            }
            z10 = false;
            if (action == 0 || action == 1) {
                C18376s c18376s2 = c18374q.f59175U;
                C8839c c8839cM24527b = c18376s2 == null ? null : c18376s2.m24527b(currentState);
                for (C18381x c18381x2 : arrayList) {
                    int i12 = c18381x2.f59346b;
                    if (i12 == 1) {
                        if (action == 0) {
                            for (View view2 : c18382y.f59381c) {
                                if (c18381x2.m24546c(view2)) {
                                    view2.getHitRect(rect);
                                    if (rect.contains((int) x10, (int) y10)) {
                                        c18381x2.m24544a(c18382y, c18382y.f59379a, currentState, c8839cM24527b, view2);
                                    }
                                }
                            }
                        }
                    } else if (i12 == 2) {
                        if (action == 1) {
                            while (r2.hasNext()) {
                                if (c18381x2.m24546c(view2)) {
                                    view2.getHitRect(rect);
                                    if (rect.contains((int) x10, (int) y10)) {
                                        c18381x2.m24544a(c18382y, c18382y.f59379a, currentState, c8839cM24527b, view2);
                                    }
                                }
                            }
                        }
                    } else if (i12 == 3 && action == 0) {
                        while (r2.hasNext()) {
                            if (c18381x2.m24546c(view2)) {
                                view2.getHitRect(rect);
                                if (rect.contains((int) x10, (int) y10)) {
                                    c18381x2.m24544a(c18382y, c18382y.f59379a, currentState, c8839cM24527b, view2);
                                }
                            }
                        }
                    }
                }
            }
        }
        C18376s.b bVar = this.f59175U.f59273c;
        if (bVar == null || bVar.f59305o || (c18379v = bVar.f59302l) == null) {
            return z10;
        }
        if ((motionEvent.getAction() == 0 && (rectFM24542b = c18379v.m24542b(this, new RectF())) != null && !rectFM24542b.contains(motionEvent.getX(), motionEvent.getY())) || (i10 = c18379v.f59322e) == -1) {
            return z10;
        }
        View view3 = this.f59195f1;
        if (view3 == null || view3.getId() != i10) {
            this.f59195f1 = findViewById(i10);
        }
        View view4 = this.f59195f1;
        if (view4 == null) {
            return z10;
        }
        RectF rectF = this.f59193e1;
        rectF.set(view4.getLeft(), this.f59195f1.getTop(), this.f59195f1.getRight(), this.f59195f1.getBottom());
        return (!rectF.contains(motionEvent.getX(), motionEvent.getY()) || m24504x((float) this.f59195f1.getLeft(), (float) this.f59195f1.getTop(), this.f59195f1, motionEvent)) ? z10 : onTouchEvent(motionEvent);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        this.f59180W0 = true;
        try {
            if (this.f59175U == null) {
                super.onLayout(z10, i10, i11, i12, i13);
                return;
            }
            int i14 = i12 - i10;
            int i15 = i13 - i11;
            if (this.f59215x0 != i14 || this.f59216y0 != i15) {
                m24490B();
                m24500t(true);
            }
            this.f59215x0 = i14;
            this.f59216y0 = i15;
        } finally {
            this.f59180W0 = false;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        boolean z10;
        if (this.f59175U == null) {
            super.onMeasure(i10, i11);
            return;
        }
        boolean z11 = true;
        boolean z12 = (this.f59192e0 == i10 && this.f59194f0 == i11) ? false : true;
        if (this.f59191d1) {
            this.f59191d1 = false;
            m24506z();
            m24489A();
            z12 = true;
        }
        if (this.f30632h) {
            z12 = true;
        }
        this.f59192e0 = i10;
        this.f59194f0 = i11;
        int iM24532g = this.f59175U.m24532g();
        C18376s.b bVar = this.f59175U.f59273c;
        int i12 = bVar == null ? -1 : bVar.f59293c;
        C10112f c10112f = this.f30627c;
        f fVar = this.f59189c1;
        if ((!z12 && iM24532g == fVar.f59243e && i12 == fVar.f59244f) || this.f59186b0 == -1) {
            if (z12) {
                super.onMeasure(i10, i11);
            }
            z10 = true;
        } else {
            super.onMeasure(i10, i11);
            fVar.m24516e(this.f59175U.m24527b(iM24532g), this.f59175U.m24527b(i12));
            fVar.m24517f();
            fVar.f59243e = iM24532g;
            fVar.f59244f = i12;
            z10 = false;
        }
        if (this.f59168N0 || z10) {
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            int iM14551v = c10112f.m14551v() + getPaddingRight() + getPaddingLeft();
            int iM14547p = c10112f.m14547p() + paddingBottom;
            int i13 = this.f59173S0;
            if (i13 == Integer.MIN_VALUE || i13 == 0) {
                int i14 = this.f59169O0;
                iM14551v = (int) ((this.f59176U0 * (this.f59171Q0 - i14)) + i14);
                requestLayout();
            }
            int i15 = this.f59174T0;
            if (i15 == Integer.MIN_VALUE || i15 == 0) {
                int i16 = this.f59170P0;
                iM14547p = (int) ((this.f59176U0 * (this.f59172R0 - i16)) + i16);
                requestLayout();
            }
            setMeasuredDimension(iM14551v, iM14547p);
        }
        float fSignum = Math.signum(this.f59205n0 - this.f59203l0);
        long nanoTime = getNanoTime();
        AbstractInterpolatorC18373p abstractInterpolatorC18373p = this.f59177V;
        float interpolation = this.f59203l0 + (!(abstractInterpolatorC18373p instanceof C18228b) ? (((nanoTime - this.f59204m0) * fSignum) * 1.0E-9f) / this.f59201j0 : 0.0f);
        if (this.f59206o0) {
            interpolation = this.f59205n0;
        }
        if ((fSignum <= 0.0f || interpolation < this.f59205n0) && (fSignum > 0.0f || interpolation > this.f59205n0)) {
            z11 = false;
        } else {
            interpolation = this.f59205n0;
        }
        if (abstractInterpolatorC18373p != null && !z11) {
            interpolation = this.f59211t0 ? abstractInterpolatorC18373p.getInterpolation((nanoTime - this.f59200i0) * 1.0E-9f) : abstractInterpolatorC18373p.getInterpolation(interpolation);
        }
        if ((fSignum > 0.0f && interpolation >= this.f59205n0) || (fSignum <= 0.0f && interpolation <= this.f59205n0)) {
            interpolation = this.f59205n0;
        }
        this.f59176U0 = interpolation;
        int childCount = getChildCount();
        long nanoTime2 = getNanoTime();
        Interpolator interpolator = this.f59179W;
        if (interpolator != null) {
            interpolation = interpolator.getInterpolation(interpolation);
        }
        float f10 = interpolation;
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            C18371n c18371n = this.f59198h0.get(childAt);
            if (c18371n != null) {
                c18371n.m24485d(f10, nanoTime2, this.f59178V0, childAt);
            }
        }
        if (this.f59168N0) {
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f10, float f11) {
        return false;
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i10) {
        C18379v c18379v;
        C18376s c18376s = this.f59175U;
        if (c18376s != null) {
            boolean zM11539f = m11539f();
            c18376s.f59286p = zM11539f;
            C18376s.b bVar = c18376s.f59273c;
            if (bVar == null || (c18379v = bVar.f59302l) == null) {
                return;
            }
            c18379v.m24543c(zM11539f);
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:0x021d  */
    /* JADX WARN: Code duplicated, block: B:113:0x0223  */
    /* JADX WARN: Code duplicated, block: B:115:0x0227  */
    /* JADX WARN: Code duplicated, block: B:121:0x023b  */
    /* JADX WARN: Code duplicated, block: B:123:0x023f  */
    /* JADX WARN: Code duplicated, block: B:126:0x0248  */
    /* JADX WARN: Code duplicated, block: B:128:0x0258  */
    /* JADX WARN: Code duplicated, block: B:131:0x025d  */
    /* JADX WARN: Code duplicated, block: B:133:0x0276  */
    /* JADX WARN: Code duplicated, block: B:134:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:136:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:142:0x0329  */
    /* JADX WARN: Code duplicated, block: B:143:0x032c  */
    /* JADX WARN: Code duplicated, block: B:145:0x0332  */
    /* JADX WARN: Code duplicated, block: B:148:0x033d  */
    /* JADX WARN: Code duplicated, block: B:150:0x0341  */
    /* JADX WARN: Code duplicated, block: B:152:0x0349  */
    /* JADX WARN: Code duplicated, block: B:153:0x0352  */
    /* JADX WARN: Code duplicated, block: B:156:0x035a  */
    /* JADX WARN: Code duplicated, block: B:157:0x0380  */
    /* JADX WARN: Code duplicated, block: B:160:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:162:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:164:0x03ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:165:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:166:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:170:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:173:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:174:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:177:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:178:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:180:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:182:0x0405  */
    /* JADX WARN: Code duplicated, block: B:184:0x040f  */
    /* JADX WARN: Code duplicated, block: B:187:0x0418  */
    /* JADX WARN: Code duplicated, block: B:188:0x041d  */
    /* JADX WARN: Code duplicated, block: B:191:0x0422  */
    /* JADX WARN: Code duplicated, block: B:192:0x0427  */
    /* JADX WARN: Code duplicated, block: B:195:0x043f  */
    /* JADX WARN: Code duplicated, block: B:197:0x0470  */
    /* JADX WARN: Code duplicated, block: B:199:0x0475  */
    /* JADX WARN: Code duplicated, block: B:200:0x04ac A[PHI: r6 r7
      0x04ac: PHI (r6v43 float) = (r6v35 float), (r6v56 float) binds: [B:198:0x0473, B:196:0x0465] A[DONT_GENERATE, DONT_INLINE]
      0x04ac: PHI (r7v11 float) = (r7v6 float), (r7v21 float) binds: [B:198:0x0473, B:196:0x0465] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:202:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:203:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:206:0x0502  */
    /* JADX WARN: Code duplicated, block: B:208:0x0511  */
    /* JADX WARN: Code duplicated, block: B:211:0x0518  */
    /* JADX WARN: Code duplicated, block: B:236:0x0573  */
    /* JADX WARN: Code duplicated, block: B:238:0x0579  */
    /* JADX WARN: Code duplicated, block: B:240:0x057f  */
    /* JADX WARN: Code duplicated, block: B:241:0x0586  */
    /* JADX WARN: Code duplicated, block: B:242:0x0597  */
    /* JADX WARN: Code duplicated, block: B:244:0x05a5  */
    /* JADX WARN: Code duplicated, block: B:247:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:249:0x05b1  */
    /* JADX WARN: Code duplicated, block: B:252:0x05b6  */
    /* JADX WARN: Code duplicated, block: B:254:0x05d5  */
    /* JADX WARN: Code duplicated, block: B:256:0x05d9  */
    /* JADX WARN: Code duplicated, block: B:258:0x05e1  */
    /* JADX WARN: Code duplicated, block: B:261:0x05ec  */
    /* JADX WARN: Code duplicated, block: B:262:0x0608  */
    /* JADX WARN: Code duplicated, block: B:265:0x0641  */
    /* JADX WARN: Code duplicated, block: B:268:0x064c  */
    /* JADX WARN: Code duplicated, block: B:269:0x0650  */
    /* JADX WARN: Code duplicated, block: B:272:0x0665  */
    /* JADX WARN: Code duplicated, block: B:275:0x066e  */
    /* JADX WARN: Code duplicated, block: B:278:0x067d  */
    /* JADX WARN: Code duplicated, block: B:280:0x0683  */
    /* JADX WARN: Code duplicated, block: B:282:0x0689 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:283:0x068b  */
    /* JADX WARN: Code duplicated, block: B:284:0x068d  */
    /* JADX WARN: Code duplicated, block: B:288:0x0698  */
    /* JADX WARN: Code duplicated, block: B:291:0x06a1  */
    /* JADX WARN: Code duplicated, block: B:292:0x06a6  */
    /* JADX WARN: Code duplicated, block: B:295:0x06ab  */
    /* JADX WARN: Code duplicated, block: B:296:0x06b0  */
    /* JADX WARN: Code duplicated, block: B:299:0x06b8  */
    /* JADX WARN: Code duplicated, block: B:300:0x06be  */
    /* JADX WARN: Code duplicated, block: B:302:0x06c7  */
    /* JADX WARN: Code duplicated, block: B:304:0x06d8  */
    /* JADX WARN: Code duplicated, block: B:306:0x06df  */
    /* JADX WARN: Code duplicated, block: B:309:0x06e8  */
    /* JADX WARN: Code duplicated, block: B:310:0x06ed  */
    /* JADX WARN: Code duplicated, block: B:313:0x06f2  */
    /* JADX WARN: Code duplicated, block: B:314:0x06f7  */
    /* JADX WARN: Code duplicated, block: B:317:0x0701  */
    /* JADX WARN: Code duplicated, block: B:318:0x071b  */
    /* JADX WARN: Code duplicated, block: B:321:0x0742  */
    /* JADX WARN: Code duplicated, block: B:322:0x0744  */
    /* JADX WARN: Code duplicated, block: B:325:0x074c  */
    /* JADX WARN: Code duplicated, block: B:327:0x0753  */
    /* JADX WARN: Code duplicated, block: B:330:0x075a  */
    /* JADX WARN: Code duplicated, block: B:355:0x07aa  */
    /* JADX WARN: Code duplicated, block: B:357:0x07b0  */
    /* JADX WARN: Code duplicated, block: B:359:0x07b6  */
    /* JADX WARN: Code duplicated, block: B:360:0x07bc  */
    /* JADX WARN: Code duplicated, block: B:363:0x07de  */
    /* JADX WARN: Code duplicated, block: B:367:0x07e6  */
    /* JADX WARN: Code duplicated, block: B:368:0x07ed  */
    /* JADX WARN: Code duplicated, block: B:371:0x07f5  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v15 */
    /* JADX WARN: Type inference failed for: r18v24 */
    /* JADX WARN: Type inference failed for: r18v25 */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C18376s.b bVar;
        g gVar;
        VelocityTracker velocityTracker;
        g gVar2;
        int i10;
        C18379v c18379v;
        g gVar3;
        boolean z10;
        float[] fArr;
        C18374q c18374q;
        VelocityTracker velocityTracker2;
        int action;
        VelocityTracker velocityTracker3;
        VelocityTracker velocityTracker4;
        float xVelocity;
        VelocityTracker velocityTracker5;
        float yVelocity;
        float progress;
        int i11;
        char c10;
        char c11;
        float f10;
        float f11;
        float f12;
        float fAbs;
        float f13;
        int i12;
        float rawY;
        float rawX;
        float progress2;
        int i13;
        float f14;
        char c12;
        char c13;
        float f15;
        float fMax;
        float progress3;
        boolean z11;
        VelocityTracker velocityTracker6;
        VelocityTracker velocityTracker7;
        float xVelocity2;
        VelocityTracker velocityTracker8;
        float yVelocity2;
        float f16;
        VelocityTracker velocityTracker9;
        int action2;
        int[] iArr;
        VelocityTracker velocityTracker10;
        VelocityTracker velocityTracker11;
        float xVelocity3;
        VelocityTracker velocityTracker12;
        float yVelocity3;
        float progress4;
        int i14;
        int i15;
        float right;
        float f17;
        int top;
        int bottom;
        int i16;
        float degrees;
        float f18;
        int i17;
        float width;
        float height;
        int i18;
        int i19;
        View viewFindViewById;
        float rawX2;
        float rawY2;
        double dAtan2;
        float fAtan2;
        float progress5;
        C18374q c18374q2;
        boolean z12;
        int i20;
        float f19;
        ?? r18;
        float fMax2;
        float progress6;
        boolean z13;
        VelocityTracker velocityTracker13;
        VelocityTracker velocityTracker14;
        float xVelocity4;
        VelocityTracker velocityTracker15;
        float yVelocity4;
        MotionEvent motionEvent2;
        C18376s.b bVar2;
        int iM24765a;
        Iterator it;
        C18376s c18376s = this.f59175U;
        if (c18376s == null || !this.f59196g0 || !c18376s.m24539n()) {
            return super.onTouchEvent(motionEvent);
        }
        C18376s c18376s2 = this.f59175U;
        C18376s.b bVar3 = c18376s2.f59273c;
        if (bVar3 != null && bVar3.f59305o) {
            return super.onTouchEvent(motionEvent);
        }
        int currentState = getCurrentState();
        RectF rectF = new RectF();
        g gVar4 = c18376s2.f59285o;
        C18374q c18374q3 = c18376s2.f59271a;
        if (gVar4 == null) {
            c18374q3.getClass();
            g gVar5 = g.f59246b;
            gVar5.f59247a = VelocityTracker.obtain();
            c18376s2.f59285o = gVar5;
        }
        VelocityTracker velocityTracker16 = c18376s2.f59285o.f59247a;
        if (velocityTracker16 != null) {
            velocityTracker16.addMovement(motionEvent);
        }
        if (currentState != -1) {
            int action3 = motionEvent.getAction();
            if (action3 == 0) {
                c18376s2.f59288r = motionEvent.getRawX();
                c18376s2.f59289s = motionEvent.getRawY();
                c18376s2.f59282l = motionEvent;
                c18376s2.f59283m = false;
                C18379v c18379v2 = c18376s2.f59273c.f59302l;
                if (c18379v2 != null) {
                    RectF rectFM24541a = c18379v2.m24541a(c18374q3, rectF);
                    if (rectFM24541a == null || rectFM24541a.contains(c18376s2.f59282l.getX(), c18376s2.f59282l.getY())) {
                        RectF rectFM24542b = c18376s2.f59273c.f59302l.m24542b(c18374q3, rectF);
                        if (rectFM24542b == null || rectFM24542b.contains(c18376s2.f59282l.getX(), c18376s2.f59282l.getY())) {
                            c18376s2.f59284n = false;
                        } else {
                            c18376s2.f59284n = true;
                        }
                        C18379v c18379v3 = c18376s2.f59273c.f59302l;
                        float f20 = c18376s2.f59288r;
                        float f21 = c18376s2.f59289s;
                        c18379v3.f59333p = f20;
                        c18379v3.f59334q = f21;
                    } else {
                        c18376s2.f59282l = null;
                        c18376s2.f59283m = true;
                    }
                }
            } else if (action3 == 2 && !c18376s2.f59283m) {
                float rawY3 = motionEvent.getRawY() - c18376s2.f59289s;
                float rawX3 = motionEvent.getRawX() - c18376s2.f59288r;
                if ((rawX3 != 0.0d || rawY3 != 0.0d) && (motionEvent2 = c18376s2.f59282l) != null) {
                    if (currentState != -1) {
                        C18634f c18634f = c18376s2.f59272b;
                        if (c18634f == null || (iM24765a = c18634f.m24765a(currentState)) == -1) {
                            iM24765a = currentState;
                        }
                        ArrayList arrayList = new ArrayList();
                        for (C18376s.b bVar4 : c18376s2.f59274d) {
                            if (bVar4.f59294d == iM24765a || bVar4.f59293c == iM24765a) {
                                arrayList.add(bVar4);
                            }
                        }
                        RectF rectF2 = new RectF();
                        Iterator it2 = arrayList.iterator();
                        float f22 = 0.0f;
                        bVar2 = null;
                        while (it2.hasNext()) {
                            C18376s.b bVar5 = (C18376s.b) it2.next();
                            if (bVar5.f59305o) {
                                it = it2;
                            } else {
                                C18379v c18379v4 = bVar5.f59302l;
                                if (c18379v4 != null) {
                                    c18379v4.m24543c(c18376s2.f59286p);
                                    RectF rectFM24542b2 = bVar5.f59302l.m24542b(c18374q3, rectF2);
                                    if (rectFM24542b2 != null) {
                                        it = it2;
                                        if (!rectFM24542b2.contains(motionEvent2.getX(), motionEvent2.getY())) {
                                        }
                                    } else {
                                        it = it2;
                                    }
                                    RectF rectFM24541a2 = bVar5.f59302l.m24541a(c18374q3, rectF2);
                                    if (rectFM24541a2 == null || rectFM24541a2.contains(motionEvent2.getX(), motionEvent2.getY())) {
                                        C18379v c18379v5 = bVar5.f59302l;
                                        float fAtan3 = (c18379v5.f59329l * rawY3) + (c18379v5.f59328k * rawX3);
                                        if (c18379v5.f59327j) {
                                            float x10 = motionEvent2.getX();
                                            bVar5.f59302l.getClass();
                                            float f23 = x10 - 0.5f;
                                            float y10 = motionEvent2.getY();
                                            bVar5.f59302l.getClass();
                                            float f24 = y10 - 0.5f;
                                            fAtan3 = ((float) (Math.atan2(rawY3 + f24, rawX3 + f23) - Math.atan2(f23, f24))) * 10.0f;
                                        }
                                        float f25 = fAtan3 * (bVar5.f59293c == currentState ? -1.0f : 1.1f);
                                        if (f25 > f22) {
                                            f22 = f25;
                                            bVar2 = bVar5;
                                        }
                                        it2 = it;
                                        rectF2 = rectF2;
                                    }
                                } else {
                                    it = it2;
                                    rectF2 = rectF2;
                                    f22 = f22;
                                    bVar2 = bVar2;
                                }
                                f22 = f22;
                                bVar2 = bVar2;
                                it2 = it;
                                rectF2 = rectF2;
                            }
                            it2 = it;
                        }
                    } else {
                        bVar2 = c18376s2.f59273c;
                    }
                    if (bVar2 != null) {
                        setTransition(bVar2);
                        RectF rectFM24542b3 = c18376s2.f59273c.f59302l.m24542b(c18374q3, rectF);
                        c18376s2.f59284n = (rectFM24542b3 == null || rectFM24542b3.contains(c18376s2.f59282l.getX(), c18376s2.f59282l.getY())) ? false : true;
                        C18379v c18379v6 = c18376s2.f59273c.f59302l;
                        float f26 = c18376s2.f59288r;
                        float f27 = c18376s2.f59289s;
                        c18379v6.f59333p = f26;
                        c18379v6.f59334q = f27;
                        c18379v6.f59330m = false;
                    }
                    if (!c18376s2.f59283m) {
                        bVar = c18376s2.f59273c;
                        if (bVar != null) {
                            gVar3 = c18376s2.f59285o;
                            z10 = c18379v.f59327j;
                            fArr = c18379v.f59331n;
                            c18374q = c18379v.f59335r;
                            if (z10) {
                                velocityTracker9 = gVar3.f59247a;
                                if (velocityTracker9 != null) {
                                    velocityTracker9.addMovement(motionEvent);
                                }
                                action2 = motionEvent.getAction();
                                if (action2 != 0) {
                                    iArr = c18379v.f59332o;
                                    if (action2 == 1) {
                                        c18379v.f59330m = false;
                                        velocityTracker10 = gVar3.f59247a;
                                        if (velocityTracker10 != null) {
                                            velocityTracker10.computeCurrentVelocity(16);
                                        }
                                        velocityTracker11 = gVar3.f59247a;
                                        if (velocityTracker11 != null) {
                                            xVelocity3 = velocityTracker11.getXVelocity();
                                        } else {
                                            xVelocity3 = 0.0f;
                                        }
                                        velocityTracker12 = gVar3.f59247a;
                                        if (velocityTracker12 != null) {
                                            yVelocity3 = velocityTracker12.getYVelocity();
                                        } else {
                                            yVelocity3 = 0.0f;
                                        }
                                        progress4 = c18374q.getProgress();
                                        float width2 = c18374q.getWidth() / 2.0f;
                                        float height2 = c18374q.getHeight() / 2.0f;
                                        i14 = c18379v.f59326i;
                                        if (i14 != -1) {
                                            View viewFindViewById2 = c18374q.findViewById(i14);
                                            c18374q.getLocationOnScreen(iArr);
                                            right = iArr[0] + ((viewFindViewById2.getRight() + viewFindViewById2.getLeft()) / 2.0f);
                                            f17 = iArr[1];
                                            top = viewFindViewById2.getTop();
                                            bottom = viewFindViewById2.getBottom();
                                        } else {
                                            i15 = c18379v.f59321d;
                                            if (i15 != -1) {
                                                View viewFindViewById3 = c18374q.findViewById(c18374q.f59198h0.get(c18374q.findViewById(i15)).f59129f.f59268l);
                                                c18374q.getLocationOnScreen(iArr);
                                                right = iArr[0] + ((viewFindViewById3.getRight() + viewFindViewById3.getLeft()) / 2.0f);
                                                f17 = iArr[1];
                                                top = viewFindViewById3.getTop();
                                                bottom = viewFindViewById3.getBottom();
                                            } else {
                                                float rawX4 = motionEvent.getRawX() - width2;
                                                float rawY4 = motionEvent.getRawY() - height2;
                                                double degrees2 = Math.toDegrees(Math.atan2(rawY4, rawX4));
                                                i16 = c18379v.f59321d;
                                                if (i16 != -1) {
                                                    c18379v.f59335r.m24503w(i16, progress4, c18379v.f59325h, c18379v.f59324g, c18379v.f59331n);
                                                    fArr[1] = (float) Math.toDegrees(fArr[1]);
                                                } else {
                                                    fArr[1] = 360.0f;
                                                }
                                                degrees = ((float) (Math.toDegrees(Math.atan2(yVelocity3 + rawY4, xVelocity3 + rawX4)) - degrees2)) * 62.5f;
                                                if (Float.isNaN(degrees)) {
                                                    f18 = progress4;
                                                } else {
                                                    f18 = (((degrees * 3.0f) * c18379v.f59339v) / fArr[1]) + progress4;
                                                }
                                                if (f18 == 0.0f) {
                                                    if (0.0f < f18) {
                                                        c18374q.setState(j.FINISHED);
                                                    } else {
                                                        c18374q.setState(j.FINISHED);
                                                    }
                                                } else if (0.0f < f18) {
                                                    c18374q.setState(j.FINISHED);
                                                } else {
                                                    c18374q.setState(j.FINISHED);
                                                }
                                            }
                                        }
                                        float f28 = right;
                                        height2 = ((bottom + top) / 2.0f) + f17;
                                        width2 = f28;
                                        float rawX5 = motionEvent.getRawX() - width2;
                                        float rawY5 = motionEvent.getRawY() - height2;
                                        double degrees3 = Math.toDegrees(Math.atan2(rawY5, rawX5));
                                        i16 = c18379v.f59321d;
                                        if (i16 != -1) {
                                            c18379v.f59335r.m24503w(i16, progress4, c18379v.f59325h, c18379v.f59324g, c18379v.f59331n);
                                            fArr[1] = (float) Math.toDegrees(fArr[1]);
                                        } else {
                                            fArr[1] = 360.0f;
                                        }
                                        degrees = ((float) (Math.toDegrees(Math.atan2(yVelocity3 + rawY5, xVelocity3 + rawX5)) - degrees3)) * 62.5f;
                                        if (Float.isNaN(degrees)) {
                                            f18 = (((degrees * 3.0f) * c18379v.f59339v) / fArr[1]) + progress4;
                                        } else {
                                            f18 = progress4;
                                        }
                                        if (f18 == 0.0f) {
                                            if (0.0f < f18) {
                                                c18374q.setState(j.FINISHED);
                                            } else {
                                                c18374q.setState(j.FINISHED);
                                            }
                                        } else if (0.0f < f18) {
                                            c18374q.setState(j.FINISHED);
                                        } else {
                                            c18374q.setState(j.FINISHED);
                                        }
                                    } else if (action2 == 2) {
                                        motionEvent.getRawY();
                                        motionEvent.getRawX();
                                        width = c18374q.getWidth() / 2.0f;
                                        height = c18374q.getHeight() / 2.0f;
                                        i18 = c18379v.f59326i;
                                        if (i18 != -1) {
                                            View viewFindViewById4 = c18374q.findViewById(i18);
                                            c18374q.getLocationOnScreen(iArr);
                                            float right2 = iArr[0] + ((viewFindViewById4.getRight() + viewFindViewById4.getLeft()) / 2.0f);
                                            height = ((viewFindViewById4.getBottom() + viewFindViewById4.getTop()) / 2.0f) + iArr[1];
                                            width = right2;
                                        } else {
                                            i19 = c18379v.f59321d;
                                            if (i19 != -1) {
                                                c18374q.getLocationOnScreen(iArr);
                                                width = iArr[0] + ((viewFindViewById.getRight() + viewFindViewById.getLeft()) / 2.0f);
                                                height = iArr[1] + ((viewFindViewById.getBottom() + viewFindViewById.getTop()) / 2.0f);
                                            }
                                        }
                                        rawX2 = motionEvent.getRawX() - width;
                                        rawY2 = motionEvent.getRawY() - height;
                                        dAtan2 = Math.atan2(motionEvent.getRawY() - height, motionEvent.getRawX() - width);
                                        fAtan2 = (float) (((dAtan2 - Math.atan2(c18379v.f59334q - height, c18379v.f59333p - width)) * 180.0d) / 3.141592653589793d);
                                        if (fAtan2 > 330.0f) {
                                            fAtan2 -= 360.0f;
                                        } else if (fAtan2 < -330.0f) {
                                            fAtan2 += 360.0f;
                                        }
                                        if (Math.abs(fAtan2) <= 0.01d) {
                                            progress5 = c18374q.getProgress();
                                            if (c18379v.f59330m) {
                                                c18374q2 = c18374q;
                                                z12 = true;
                                            } else {
                                                z12 = true;
                                                c18379v.f59330m = true;
                                                c18374q2 = c18374q;
                                                c18374q2.setProgress(progress5);
                                            }
                                            i20 = c18379v.f59321d;
                                            if (i20 != -1) {
                                                boolean z14 = z12;
                                                f19 = progress5;
                                                c18379v.f59335r.m24503w(i20, f19, c18379v.f59325h, c18379v.f59324g, c18379v.f59331n);
                                                fArr[z14 ? 1 : 0] = (float) Math.toDegrees(fArr[z14 ? 1 : 0]);
                                                r18 = z14;
                                            } else {
                                                f19 = progress5;
                                                boolean z15 = z12;
                                                fArr[z15 ? 1 : 0] = 360.0f;
                                                r18 = z15;
                                            }
                                            fMax2 = Math.max(Math.min(((c18379v.f59339v * fAtan2) / fArr[r18]) + f19, 1.0f), 0.0f);
                                            progress6 = c18374q2.getProgress();
                                            if (fMax2 != progress6) {
                                                if (progress6 != 0.0f) {
                                                    if (progress6 == 0.0f) {
                                                        z13 = true;
                                                    } else {
                                                        z13 = false;
                                                    }
                                                    c18374q2.m24499s(z13);
                                                } else {
                                                    if (progress6 == 0.0f) {
                                                        z13 = true;
                                                    } else {
                                                        z13 = false;
                                                    }
                                                    c18374q2.m24499s(z13);
                                                }
                                                c18374q2.setProgress(fMax2);
                                                velocityTracker13 = gVar3.f59247a;
                                                if (velocityTracker13 != null) {
                                                    velocityTracker13.computeCurrentVelocity(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                                                }
                                                velocityTracker14 = gVar3.f59247a;
                                                if (velocityTracker14 != null) {
                                                    xVelocity4 = velocityTracker14.getXVelocity();
                                                } else {
                                                    xVelocity4 = 0.0f;
                                                }
                                                velocityTracker15 = gVar3.f59247a;
                                                if (velocityTracker15 != null) {
                                                    yVelocity4 = velocityTracker15.getYVelocity();
                                                } else {
                                                    yVelocity4 = 0.0f;
                                                }
                                                double d10 = yVelocity4;
                                                double d11 = xVelocity4;
                                                c18374q2.f59184a0 = (float) Math.toDegrees((float) ((Math.sin(Math.atan2(d10, d11) - dAtan2) * Math.hypot(d10, d11)) / Math.hypot(rawX2, rawY2)));
                                            } else {
                                                c18374q2.f59184a0 = 0.0f;
                                            }
                                            c18379v.f59333p = motionEvent.getRawX();
                                            c18379v.f59334q = motionEvent.getRawY();
                                        } else {
                                            progress5 = c18374q.getProgress();
                                            if (c18379v.f59330m) {
                                                z12 = true;
                                                c18379v.f59330m = true;
                                                c18374q2 = c18374q;
                                                c18374q2.setProgress(progress5);
                                            } else {
                                                c18374q2 = c18374q;
                                                z12 = true;
                                            }
                                            i20 = c18379v.f59321d;
                                            if (i20 != -1) {
                                                boolean z16 = z12;
                                                f19 = progress5;
                                                c18379v.f59335r.m24503w(i20, f19, c18379v.f59325h, c18379v.f59324g, c18379v.f59331n);
                                                fArr[z16 ? 1 : 0] = (float) Math.toDegrees(fArr[z16 ? 1 : 0]);
                                                r18 = z16;
                                            } else {
                                                f19 = progress5;
                                                boolean z17 = z12;
                                                fArr[z17 ? 1 : 0] = 360.0f;
                                                r18 = z17;
                                            }
                                            fMax2 = Math.max(Math.min(((c18379v.f59339v * fAtan2) / fArr[r18]) + f19, 1.0f), 0.0f);
                                            progress6 = c18374q2.getProgress();
                                            if (fMax2 != progress6) {
                                                if (progress6 != 0.0f) {
                                                    if (progress6 == 0.0f) {
                                                        z13 = true;
                                                    } else {
                                                        z13 = false;
                                                    }
                                                    c18374q2.m24499s(z13);
                                                } else {
                                                    if (progress6 == 0.0f) {
                                                        z13 = true;
                                                    } else {
                                                        z13 = false;
                                                    }
                                                    c18374q2.m24499s(z13);
                                                }
                                                c18374q2.setProgress(fMax2);
                                                velocityTracker13 = gVar3.f59247a;
                                                if (velocityTracker13 != null) {
                                                    velocityTracker13.computeCurrentVelocity(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                                                }
                                                velocityTracker14 = gVar3.f59247a;
                                                if (velocityTracker14 != null) {
                                                    xVelocity4 = velocityTracker14.getXVelocity();
                                                } else {
                                                    xVelocity4 = 0.0f;
                                                }
                                                velocityTracker15 = gVar3.f59247a;
                                                if (velocityTracker15 != null) {
                                                    yVelocity4 = velocityTracker15.getYVelocity();
                                                } else {
                                                    yVelocity4 = 0.0f;
                                                }
                                                double d12 = yVelocity4;
                                                double d13 = xVelocity4;
                                                c18374q2.f59184a0 = (float) Math.toDegrees((float) ((Math.sin(Math.atan2(d12, d13) - dAtan2) * Math.hypot(d12, d13)) / Math.hypot(rawX2, rawY2)));
                                            } else {
                                                c18374q2.f59184a0 = 0.0f;
                                            }
                                            c18379v.f59333p = motionEvent.getRawX();
                                            c18379v.f59334q = motionEvent.getRawY();
                                        }
                                    }
                                } else {
                                    c18379v.f59333p = motionEvent.getRawX();
                                    c18379v.f59334q = motionEvent.getRawY();
                                    c18379v.f59330m = false;
                                }
                            } else {
                                velocityTracker2 = gVar3.f59247a;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.addMovement(motionEvent);
                                }
                                action = motionEvent.getAction();
                                if (action == 0) {
                                    c18379v.f59333p = motionEvent.getRawX();
                                    c18379v.f59334q = motionEvent.getRawY();
                                    c18379v.f59330m = false;
                                } else if (action == 1) {
                                    c18379v.f59330m = false;
                                    velocityTracker3 = gVar3.f59247a;
                                    if (velocityTracker3 != null) {
                                        velocityTracker3.computeCurrentVelocity(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                                    }
                                    velocityTracker4 = gVar3.f59247a;
                                    if (velocityTracker4 != null) {
                                        xVelocity = velocityTracker4.getXVelocity();
                                    } else {
                                        xVelocity = 0.0f;
                                    }
                                    velocityTracker5 = gVar3.f59247a;
                                    if (velocityTracker5 != null) {
                                        yVelocity = velocityTracker5.getYVelocity();
                                    } else {
                                        yVelocity = 0.0f;
                                    }
                                    progress = c18374q.getProgress();
                                    i11 = c18379v.f59321d;
                                    if (i11 != -1) {
                                        c18379v.f59335r.m24503w(i11, progress, c18379v.f59325h, c18379v.f59324g, c18379v.f59331n);
                                        c10 = 1;
                                        c11 = 0;
                                    } else {
                                        float fMin = Math.min(c18374q.getWidth(), c18374q.getHeight());
                                        c10 = 1;
                                        fArr[1] = c18379v.f59329l * fMin;
                                        c11 = 0;
                                        fArr[0] = fMin * c18379v.f59328k;
                                    }
                                    f10 = c18379v.f59328k;
                                    f11 = fArr[c11];
                                    f12 = fArr[c10];
                                    if (f10 != 0.0f) {
                                        fAbs = xVelocity / f11;
                                    } else {
                                        fAbs = yVelocity / f12;
                                    }
                                    if (Float.isNaN(fAbs)) {
                                        f13 = progress;
                                    } else {
                                        f13 = (fAbs / 3.0f) + progress;
                                    }
                                    if (f13 == 0.0f) {
                                        if (0.0f < f13) {
                                            c18374q.setState(j.FINISHED);
                                        } else {
                                            c18374q.setState(j.FINISHED);
                                        }
                                    } else if (0.0f < f13) {
                                        c18374q.setState(j.FINISHED);
                                    } else {
                                        c18374q.setState(j.FINISHED);
                                    }
                                } else if (action == 2) {
                                    rawY = motionEvent.getRawY() - c18379v.f59334q;
                                    rawX = motionEvent.getRawX() - c18379v.f59333p;
                                    if (Math.abs((c18379v.f59329l * rawY) + (c18379v.f59328k * rawX)) <= c18379v.f59341x) {
                                        progress2 = c18374q.getProgress();
                                        if (!c18379v.f59330m) {
                                            c18379v.f59330m = true;
                                            c18374q.setProgress(progress2);
                                        }
                                        i13 = c18379v.f59321d;
                                        if (i13 != -1) {
                                            f14 = progress2;
                                            c18379v.f59335r.m24503w(i13, f14, c18379v.f59325h, c18379v.f59324g, c18379v.f59331n);
                                            c12 = 1;
                                            c13 = 0;
                                        } else {
                                            f14 = progress2;
                                            float fMin2 = Math.min(c18374q.getWidth(), c18374q.getHeight());
                                            c12 = 1;
                                            fArr[1] = c18379v.f59329l * fMin2;
                                            c13 = 0;
                                            fArr[0] = fMin2 * c18379v.f59328k;
                                        }
                                        if (Math.abs(((c18379v.f59329l * fArr[c12]) + (c18379v.f59328k * fArr[c13])) * c18379v.f59339v) < 0.01d) {
                                            fArr[0] = 0.01f;
                                            fArr[c12] = 0.01f;
                                        }
                                        if (c18379v.f59328k != 0.0f) {
                                            f15 = rawX / fArr[0];
                                        } else {
                                            f15 = rawY / fArr[c12];
                                        }
                                        fMax = Math.max(Math.min(f14 + f15, 1.0f), 0.0f);
                                        if (c18379v.f59320c == 6) {
                                            fMax = Math.max(fMax, 0.01f);
                                        }
                                        if (c18379v.f59320c == 7) {
                                            fMax = Math.min(fMax, 0.99f);
                                        }
                                        progress3 = c18374q.getProgress();
                                        if (fMax != progress3) {
                                            if (progress3 != 0.0f) {
                                                if (progress3 == 0.0f) {
                                                    z11 = true;
                                                } else {
                                                    z11 = false;
                                                }
                                                c18374q.m24499s(z11);
                                            } else {
                                                if (progress3 == 0.0f) {
                                                    z11 = true;
                                                } else {
                                                    z11 = false;
                                                }
                                                c18374q.m24499s(z11);
                                            }
                                            c18374q.setProgress(fMax);
                                            velocityTracker6 = gVar3.f59247a;
                                            if (velocityTracker6 != null) {
                                                velocityTracker6.computeCurrentVelocity(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                                            }
                                            velocityTracker7 = gVar3.f59247a;
                                            if (velocityTracker7 != null) {
                                                xVelocity2 = velocityTracker7.getXVelocity();
                                            } else {
                                                xVelocity2 = 0.0f;
                                            }
                                            velocityTracker8 = gVar3.f59247a;
                                            if (velocityTracker8 != null) {
                                                yVelocity2 = velocityTracker8.getYVelocity();
                                            } else {
                                                yVelocity2 = 0.0f;
                                            }
                                            if (c18379v.f59328k != 0.0f) {
                                                f16 = xVelocity2 / fArr[0];
                                            } else {
                                                f16 = yVelocity2 / fArr[1];
                                            }
                                            c18374q.f59184a0 = f16;
                                        } else {
                                            c18374q.f59184a0 = 0.0f;
                                        }
                                        c18379v.f59333p = motionEvent.getRawX();
                                        c18379v.f59334q = motionEvent.getRawY();
                                    } else {
                                        progress2 = c18374q.getProgress();
                                        if (!c18379v.f59330m) {
                                            c18379v.f59330m = true;
                                            c18374q.setProgress(progress2);
                                        }
                                        i13 = c18379v.f59321d;
                                        if (i13 != -1) {
                                            f14 = progress2;
                                            c18379v.f59335r.m24503w(i13, f14, c18379v.f59325h, c18379v.f59324g, c18379v.f59331n);
                                            c12 = 1;
                                            c13 = 0;
                                        } else {
                                            f14 = progress2;
                                            float fMin3 = Math.min(c18374q.getWidth(), c18374q.getHeight());
                                            c12 = 1;
                                            fArr[1] = c18379v.f59329l * fMin3;
                                            c13 = 0;
                                            fArr[0] = fMin3 * c18379v.f59328k;
                                        }
                                        if (Math.abs(((c18379v.f59329l * fArr[c12]) + (c18379v.f59328k * fArr[c13])) * c18379v.f59339v) < 0.01d) {
                                            fArr[0] = 0.01f;
                                            fArr[c12] = 0.01f;
                                        }
                                        if (c18379v.f59328k != 0.0f) {
                                            f15 = rawX / fArr[0];
                                        } else {
                                            f15 = rawY / fArr[c12];
                                        }
                                        fMax = Math.max(Math.min(f14 + f15, 1.0f), 0.0f);
                                        if (c18379v.f59320c == 6) {
                                            fMax = Math.max(fMax, 0.01f);
                                        }
                                        if (c18379v.f59320c == 7) {
                                            fMax = Math.min(fMax, 0.99f);
                                        }
                                        progress3 = c18374q.getProgress();
                                        if (fMax != progress3) {
                                            if (progress3 != 0.0f) {
                                                if (progress3 == 0.0f) {
                                                    z11 = true;
                                                } else {
                                                    z11 = false;
                                                }
                                                c18374q.m24499s(z11);
                                            } else {
                                                if (progress3 == 0.0f) {
                                                    z11 = true;
                                                } else {
                                                    z11 = false;
                                                }
                                                c18374q.m24499s(z11);
                                            }
                                            c18374q.setProgress(fMax);
                                            velocityTracker6 = gVar3.f59247a;
                                            if (velocityTracker6 != null) {
                                                velocityTracker6.computeCurrentVelocity(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                                            }
                                            velocityTracker7 = gVar3.f59247a;
                                            if (velocityTracker7 != null) {
                                                xVelocity2 = velocityTracker7.getXVelocity();
                                            } else {
                                                xVelocity2 = 0.0f;
                                            }
                                            velocityTracker8 = gVar3.f59247a;
                                            if (velocityTracker8 != null) {
                                                yVelocity2 = velocityTracker8.getYVelocity();
                                            } else {
                                                yVelocity2 = 0.0f;
                                            }
                                            if (c18379v.f59328k != 0.0f) {
                                                f16 = xVelocity2 / fArr[0];
                                            } else {
                                                f16 = yVelocity2 / fArr[1];
                                            }
                                            c18374q.f59184a0 = f16;
                                        } else {
                                            c18374q.f59184a0 = 0.0f;
                                        }
                                        c18379v.f59333p = motionEvent.getRawX();
                                        c18379v.f59334q = motionEvent.getRawY();
                                    }
                                }
                            }
                        }
                        c18376s2.f59288r = motionEvent.getRawX();
                        c18376s2.f59289s = motionEvent.getRawY();
                        if (motionEvent.getAction() == 1) {
                            velocityTracker = gVar.f59247a;
                            if (velocityTracker != null) {
                                velocityTracker.recycle();
                                gVar2 = null;
                                gVar.f59247a = null;
                            } else {
                                gVar2 = null;
                            }
                            c18376s2.f59285o = gVar2;
                            i10 = this.f59188c0;
                            if (i10 != -1) {
                                c18376s2.m24526a(i10, this);
                            }
                        }
                    }
                }
            } else if (!c18376s2.f59283m) {
                bVar = c18376s2.f59273c;
                if (bVar != null) {
                    gVar3 = c18376s2.f59285o;
                    z10 = c18379v.f59327j;
                    fArr = c18379v.f59331n;
                    c18374q = c18379v.f59335r;
                    if (z10) {
                        velocityTracker9 = gVar3.f59247a;
                        if (velocityTracker9 != null) {
                            velocityTracker9.addMovement(motionEvent);
                        }
                        action2 = motionEvent.getAction();
                        if (action2 != 0) {
                            iArr = c18379v.f59332o;
                            if (action2 == 1) {
                                c18379v.f59330m = false;
                                velocityTracker10 = gVar3.f59247a;
                                if (velocityTracker10 != null) {
                                    velocityTracker10.computeCurrentVelocity(16);
                                }
                                velocityTracker11 = gVar3.f59247a;
                                if (velocityTracker11 != null) {
                                    xVelocity3 = velocityTracker11.getXVelocity();
                                } else {
                                    xVelocity3 = 0.0f;
                                }
                                velocityTracker12 = gVar3.f59247a;
                                if (velocityTracker12 != null) {
                                    yVelocity3 = velocityTracker12.getYVelocity();
                                } else {
                                    yVelocity3 = 0.0f;
                                }
                                progress4 = c18374q.getProgress();
                                float width3 = c18374q.getWidth() / 2.0f;
                                float height3 = c18374q.getHeight() / 2.0f;
                                i14 = c18379v.f59326i;
                                if (i14 != -1) {
                                    View viewFindViewById5 = c18374q.findViewById(i14);
                                    c18374q.getLocationOnScreen(iArr);
                                    right = iArr[0] + ((viewFindViewById5.getRight() + viewFindViewById5.getLeft()) / 2.0f);
                                    f17 = iArr[1];
                                    top = viewFindViewById5.getTop();
                                    bottom = viewFindViewById5.getBottom();
                                } else {
                                    i15 = c18379v.f59321d;
                                    if (i15 != -1) {
                                        View viewFindViewById6 = c18374q.findViewById(c18374q.f59198h0.get(c18374q.findViewById(i15)).f59129f.f59268l);
                                        c18374q.getLocationOnScreen(iArr);
                                        right = iArr[0] + ((viewFindViewById6.getRight() + viewFindViewById6.getLeft()) / 2.0f);
                                        f17 = iArr[1];
                                        top = viewFindViewById6.getTop();
                                        bottom = viewFindViewById6.getBottom();
                                    } else {
                                        float rawX6 = motionEvent.getRawX() - width3;
                                        float rawY6 = motionEvent.getRawY() - height3;
                                        double degrees4 = Math.toDegrees(Math.atan2(rawY6, rawX6));
                                        i16 = c18379v.f59321d;
                                        if (i16 != -1) {
                                            c18379v.f59335r.m24503w(i16, progress4, c18379v.f59325h, c18379v.f59324g, c18379v.f59331n);
                                            fArr[1] = (float) Math.toDegrees(fArr[1]);
                                        } else {
                                            fArr[1] = 360.0f;
                                        }
                                        degrees = ((float) (Math.toDegrees(Math.atan2(yVelocity3 + rawY6, xVelocity3 + rawX6)) - degrees4)) * 62.5f;
                                        if (Float.isNaN(degrees)) {
                                            f18 = (((degrees * 3.0f) * c18379v.f59339v) / fArr[1]) + progress4;
                                        } else {
                                            f18 = progress4;
                                        }
                                        if (f18 == 0.0f) {
                                            if (0.0f < f18) {
                                                c18374q.setState(j.FINISHED);
                                            } else {
                                                c18374q.setState(j.FINISHED);
                                            }
                                        } else if (0.0f < f18) {
                                            c18374q.setState(j.FINISHED);
                                        } else {
                                            c18374q.setState(j.FINISHED);
                                        }
                                    }
                                }
                                float f29 = right;
                                height3 = ((bottom + top) / 2.0f) + f17;
                                width3 = f29;
                                float rawX7 = motionEvent.getRawX() - width3;
                                float rawY7 = motionEvent.getRawY() - height3;
                                double degrees5 = Math.toDegrees(Math.atan2(rawY7, rawX7));
                                i16 = c18379v.f59321d;
                                if (i16 != -1) {
                                    c18379v.f59335r.m24503w(i16, progress4, c18379v.f59325h, c18379v.f59324g, c18379v.f59331n);
                                    fArr[1] = (float) Math.toDegrees(fArr[1]);
                                } else {
                                    fArr[1] = 360.0f;
                                }
                                degrees = ((float) (Math.toDegrees(Math.atan2(yVelocity3 + rawY7, xVelocity3 + rawX7)) - degrees5)) * 62.5f;
                                if (Float.isNaN(degrees)) {
                                    f18 = (((degrees * 3.0f) * c18379v.f59339v) / fArr[1]) + progress4;
                                } else {
                                    f18 = progress4;
                                }
                                if (f18 == 0.0f) {
                                    if (0.0f < f18) {
                                        c18374q.setState(j.FINISHED);
                                    } else {
                                        c18374q.setState(j.FINISHED);
                                    }
                                } else if (0.0f < f18) {
                                    c18374q.setState(j.FINISHED);
                                } else {
                                    c18374q.setState(j.FINISHED);
                                }
                            } else if (action2 == 2) {
                                motionEvent.getRawY();
                                motionEvent.getRawX();
                                width = c18374q.getWidth() / 2.0f;
                                height = c18374q.getHeight() / 2.0f;
                                i18 = c18379v.f59326i;
                                if (i18 != -1) {
                                    View viewFindViewById7 = c18374q.findViewById(i18);
                                    c18374q.getLocationOnScreen(iArr);
                                    float right3 = iArr[0] + ((viewFindViewById7.getRight() + viewFindViewById7.getLeft()) / 2.0f);
                                    height = ((viewFindViewById7.getBottom() + viewFindViewById7.getTop()) / 2.0f) + iArr[1];
                                    width = right3;
                                } else {
                                    i19 = c18379v.f59321d;
                                    if (i19 != -1) {
                                        c18374q.getLocationOnScreen(iArr);
                                        width = iArr[0] + ((viewFindViewById.getRight() + viewFindViewById.getLeft()) / 2.0f);
                                        height = iArr[1] + ((viewFindViewById.getBottom() + viewFindViewById.getTop()) / 2.0f);
                                    }
                                }
                                rawX2 = motionEvent.getRawX() - width;
                                rawY2 = motionEvent.getRawY() - height;
                                dAtan2 = Math.atan2(motionEvent.getRawY() - height, motionEvent.getRawX() - width);
                                fAtan2 = (float) (((dAtan2 - Math.atan2(c18379v.f59334q - height, c18379v.f59333p - width)) * 180.0d) / 3.141592653589793d);
                                if (fAtan2 > 330.0f) {
                                    fAtan2 -= 360.0f;
                                } else if (fAtan2 < -330.0f) {
                                    fAtan2 += 360.0f;
                                }
                                if (Math.abs(fAtan2) <= 0.01d) {
                                    progress5 = c18374q.getProgress();
                                    if (c18379v.f59330m) {
                                        z12 = true;
                                        c18379v.f59330m = true;
                                        c18374q2 = c18374q;
                                        c18374q2.setProgress(progress5);
                                    } else {
                                        c18374q2 = c18374q;
                                        z12 = true;
                                    }
                                    i20 = c18379v.f59321d;
                                    if (i20 != -1) {
                                        boolean z18 = z12;
                                        f19 = progress5;
                                        c18379v.f59335r.m24503w(i20, f19, c18379v.f59325h, c18379v.f59324g, c18379v.f59331n);
                                        fArr[z18 ? 1 : 0] = (float) Math.toDegrees(fArr[z18 ? 1 : 0]);
                                        r18 = z18;
                                    } else {
                                        f19 = progress5;
                                        boolean z19 = z12;
                                        fArr[z19 ? 1 : 0] = 360.0f;
                                        r18 = z19;
                                    }
                                    fMax2 = Math.max(Math.min(((c18379v.f59339v * fAtan2) / fArr[r18]) + f19, 1.0f), 0.0f);
                                    progress6 = c18374q2.getProgress();
                                    if (fMax2 != progress6) {
                                        if (progress6 != 0.0f) {
                                            if (progress6 == 0.0f) {
                                                z13 = true;
                                            } else {
                                                z13 = false;
                                            }
                                            c18374q2.m24499s(z13);
                                        } else {
                                            if (progress6 == 0.0f) {
                                                z13 = true;
                                            } else {
                                                z13 = false;
                                            }
                                            c18374q2.m24499s(z13);
                                        }
                                        c18374q2.setProgress(fMax2);
                                        velocityTracker13 = gVar3.f59247a;
                                        if (velocityTracker13 != null) {
                                            velocityTracker13.computeCurrentVelocity(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                                        }
                                        velocityTracker14 = gVar3.f59247a;
                                        if (velocityTracker14 != null) {
                                            xVelocity4 = velocityTracker14.getXVelocity();
                                        } else {
                                            xVelocity4 = 0.0f;
                                        }
                                        velocityTracker15 = gVar3.f59247a;
                                        if (velocityTracker15 != null) {
                                            yVelocity4 = velocityTracker15.getYVelocity();
                                        } else {
                                            yVelocity4 = 0.0f;
                                        }
                                        double d14 = yVelocity4;
                                        double d15 = xVelocity4;
                                        c18374q2.f59184a0 = (float) Math.toDegrees((float) ((Math.sin(Math.atan2(d14, d15) - dAtan2) * Math.hypot(d14, d15)) / Math.hypot(rawX2, rawY2)));
                                    } else {
                                        c18374q2.f59184a0 = 0.0f;
                                    }
                                    c18379v.f59333p = motionEvent.getRawX();
                                    c18379v.f59334q = motionEvent.getRawY();
                                } else {
                                    progress5 = c18374q.getProgress();
                                    if (c18379v.f59330m) {
                                        z12 = true;
                                        c18379v.f59330m = true;
                                        c18374q2 = c18374q;
                                        c18374q2.setProgress(progress5);
                                    } else {
                                        c18374q2 = c18374q;
                                        z12 = true;
                                    }
                                    i20 = c18379v.f59321d;
                                    if (i20 != -1) {
                                        boolean z110 = z12;
                                        f19 = progress5;
                                        c18379v.f59335r.m24503w(i20, f19, c18379v.f59325h, c18379v.f59324g, c18379v.f59331n);
                                        fArr[z110 ? 1 : 0] = (float) Math.toDegrees(fArr[z110 ? 1 : 0]);
                                        r18 = z110;
                                    } else {
                                        f19 = progress5;
                                        boolean z111 = z12;
                                        fArr[z111 ? 1 : 0] = 360.0f;
                                        r18 = z111;
                                    }
                                    fMax2 = Math.max(Math.min(((c18379v.f59339v * fAtan2) / fArr[r18]) + f19, 1.0f), 0.0f);
                                    progress6 = c18374q2.getProgress();
                                    if (fMax2 != progress6) {
                                        if (progress6 != 0.0f) {
                                            if (progress6 == 0.0f) {
                                                z13 = true;
                                            } else {
                                                z13 = false;
                                            }
                                            c18374q2.m24499s(z13);
                                        } else {
                                            if (progress6 == 0.0f) {
                                                z13 = true;
                                            } else {
                                                z13 = false;
                                            }
                                            c18374q2.m24499s(z13);
                                        }
                                        c18374q2.setProgress(fMax2);
                                        velocityTracker13 = gVar3.f59247a;
                                        if (velocityTracker13 != null) {
                                            velocityTracker13.computeCurrentVelocity(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                                        }
                                        velocityTracker14 = gVar3.f59247a;
                                        if (velocityTracker14 != null) {
                                            xVelocity4 = velocityTracker14.getXVelocity();
                                        } else {
                                            xVelocity4 = 0.0f;
                                        }
                                        velocityTracker15 = gVar3.f59247a;
                                        if (velocityTracker15 != null) {
                                            yVelocity4 = velocityTracker15.getYVelocity();
                                        } else {
                                            yVelocity4 = 0.0f;
                                        }
                                        double d16 = yVelocity4;
                                        double d17 = xVelocity4;
                                        c18374q2.f59184a0 = (float) Math.toDegrees((float) ((Math.sin(Math.atan2(d16, d17) - dAtan2) * Math.hypot(d16, d17)) / Math.hypot(rawX2, rawY2)));
                                    } else {
                                        c18374q2.f59184a0 = 0.0f;
                                    }
                                    c18379v.f59333p = motionEvent.getRawX();
                                    c18379v.f59334q = motionEvent.getRawY();
                                }
                            }
                        } else {
                            c18379v.f59333p = motionEvent.getRawX();
                            c18379v.f59334q = motionEvent.getRawY();
                            c18379v.f59330m = false;
                        }
                    } else {
                        velocityTracker2 = gVar3.f59247a;
                        if (velocityTracker2 != null) {
                            velocityTracker2.addMovement(motionEvent);
                        }
                        action = motionEvent.getAction();
                        if (action == 0) {
                            c18379v.f59333p = motionEvent.getRawX();
                            c18379v.f59334q = motionEvent.getRawY();
                            c18379v.f59330m = false;
                        } else if (action == 1) {
                            c18379v.f59330m = false;
                            velocityTracker3 = gVar3.f59247a;
                            if (velocityTracker3 != null) {
                                velocityTracker3.computeCurrentVelocity(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                            }
                            velocityTracker4 = gVar3.f59247a;
                            if (velocityTracker4 != null) {
                                xVelocity = velocityTracker4.getXVelocity();
                            } else {
                                xVelocity = 0.0f;
                            }
                            velocityTracker5 = gVar3.f59247a;
                            if (velocityTracker5 != null) {
                                yVelocity = velocityTracker5.getYVelocity();
                            } else {
                                yVelocity = 0.0f;
                            }
                            progress = c18374q.getProgress();
                            i11 = c18379v.f59321d;
                            if (i11 != -1) {
                                c18379v.f59335r.m24503w(i11, progress, c18379v.f59325h, c18379v.f59324g, c18379v.f59331n);
                                c10 = 1;
                                c11 = 0;
                            } else {
                                float fMin4 = Math.min(c18374q.getWidth(), c18374q.getHeight());
                                c10 = 1;
                                fArr[1] = c18379v.f59329l * fMin4;
                                c11 = 0;
                                fArr[0] = fMin4 * c18379v.f59328k;
                            }
                            f10 = c18379v.f59328k;
                            f11 = fArr[c11];
                            f12 = fArr[c10];
                            if (f10 != 0.0f) {
                                fAbs = xVelocity / f11;
                            } else {
                                fAbs = yVelocity / f12;
                            }
                            if (Float.isNaN(fAbs)) {
                                f13 = (fAbs / 3.0f) + progress;
                            } else {
                                f13 = progress;
                            }
                            if (f13 == 0.0f) {
                                if (0.0f < f13) {
                                    c18374q.setState(j.FINISHED);
                                } else {
                                    c18374q.setState(j.FINISHED);
                                }
                            } else if (0.0f < f13) {
                                c18374q.setState(j.FINISHED);
                            } else {
                                c18374q.setState(j.FINISHED);
                            }
                        } else if (action == 2) {
                            rawY = motionEvent.getRawY() - c18379v.f59334q;
                            rawX = motionEvent.getRawX() - c18379v.f59333p;
                            if (Math.abs((c18379v.f59329l * rawY) + (c18379v.f59328k * rawX)) <= c18379v.f59341x) {
                                progress2 = c18374q.getProgress();
                                if (!c18379v.f59330m) {
                                    c18379v.f59330m = true;
                                    c18374q.setProgress(progress2);
                                }
                                i13 = c18379v.f59321d;
                                if (i13 != -1) {
                                    f14 = progress2;
                                    c18379v.f59335r.m24503w(i13, f14, c18379v.f59325h, c18379v.f59324g, c18379v.f59331n);
                                    c12 = 1;
                                    c13 = 0;
                                } else {
                                    f14 = progress2;
                                    float fMin5 = Math.min(c18374q.getWidth(), c18374q.getHeight());
                                    c12 = 1;
                                    fArr[1] = c18379v.f59329l * fMin5;
                                    c13 = 0;
                                    fArr[0] = fMin5 * c18379v.f59328k;
                                }
                                if (Math.abs(((c18379v.f59329l * fArr[c12]) + (c18379v.f59328k * fArr[c13])) * c18379v.f59339v) < 0.01d) {
                                    fArr[0] = 0.01f;
                                    fArr[c12] = 0.01f;
                                }
                                if (c18379v.f59328k != 0.0f) {
                                    f15 = rawX / fArr[0];
                                } else {
                                    f15 = rawY / fArr[c12];
                                }
                                fMax = Math.max(Math.min(f14 + f15, 1.0f), 0.0f);
                                if (c18379v.f59320c == 6) {
                                    fMax = Math.max(fMax, 0.01f);
                                }
                                if (c18379v.f59320c == 7) {
                                    fMax = Math.min(fMax, 0.99f);
                                }
                                progress3 = c18374q.getProgress();
                                if (fMax != progress3) {
                                    if (progress3 != 0.0f) {
                                        if (progress3 == 0.0f) {
                                            z11 = true;
                                        } else {
                                            z11 = false;
                                        }
                                        c18374q.m24499s(z11);
                                    } else {
                                        if (progress3 == 0.0f) {
                                            z11 = true;
                                        } else {
                                            z11 = false;
                                        }
                                        c18374q.m24499s(z11);
                                    }
                                    c18374q.setProgress(fMax);
                                    velocityTracker6 = gVar3.f59247a;
                                    if (velocityTracker6 != null) {
                                        velocityTracker6.computeCurrentVelocity(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                                    }
                                    velocityTracker7 = gVar3.f59247a;
                                    if (velocityTracker7 != null) {
                                        xVelocity2 = velocityTracker7.getXVelocity();
                                    } else {
                                        xVelocity2 = 0.0f;
                                    }
                                    velocityTracker8 = gVar3.f59247a;
                                    if (velocityTracker8 != null) {
                                        yVelocity2 = velocityTracker8.getYVelocity();
                                    } else {
                                        yVelocity2 = 0.0f;
                                    }
                                    if (c18379v.f59328k != 0.0f) {
                                        f16 = xVelocity2 / fArr[0];
                                    } else {
                                        f16 = yVelocity2 / fArr[1];
                                    }
                                    c18374q.f59184a0 = f16;
                                } else {
                                    c18374q.f59184a0 = 0.0f;
                                }
                                c18379v.f59333p = motionEvent.getRawX();
                                c18379v.f59334q = motionEvent.getRawY();
                            } else {
                                progress2 = c18374q.getProgress();
                                if (!c18379v.f59330m) {
                                    c18379v.f59330m = true;
                                    c18374q.setProgress(progress2);
                                }
                                i13 = c18379v.f59321d;
                                if (i13 != -1) {
                                    f14 = progress2;
                                    c18379v.f59335r.m24503w(i13, f14, c18379v.f59325h, c18379v.f59324g, c18379v.f59331n);
                                    c12 = 1;
                                    c13 = 0;
                                } else {
                                    f14 = progress2;
                                    float fMin6 = Math.min(c18374q.getWidth(), c18374q.getHeight());
                                    c12 = 1;
                                    fArr[1] = c18379v.f59329l * fMin6;
                                    c13 = 0;
                                    fArr[0] = fMin6 * c18379v.f59328k;
                                }
                                if (Math.abs(((c18379v.f59329l * fArr[c12]) + (c18379v.f59328k * fArr[c13])) * c18379v.f59339v) < 0.01d) {
                                    fArr[0] = 0.01f;
                                    fArr[c12] = 0.01f;
                                }
                                if (c18379v.f59328k != 0.0f) {
                                    f15 = rawX / fArr[0];
                                } else {
                                    f15 = rawY / fArr[c12];
                                }
                                fMax = Math.max(Math.min(f14 + f15, 1.0f), 0.0f);
                                if (c18379v.f59320c == 6) {
                                    fMax = Math.max(fMax, 0.01f);
                                }
                                if (c18379v.f59320c == 7) {
                                    fMax = Math.min(fMax, 0.99f);
                                }
                                progress3 = c18374q.getProgress();
                                if (fMax != progress3) {
                                    if (progress3 != 0.0f) {
                                        if (progress3 == 0.0f) {
                                            z11 = true;
                                        } else {
                                            z11 = false;
                                        }
                                        c18374q.m24499s(z11);
                                    } else {
                                        if (progress3 == 0.0f) {
                                            z11 = true;
                                        } else {
                                            z11 = false;
                                        }
                                        c18374q.m24499s(z11);
                                    }
                                    c18374q.setProgress(fMax);
                                    velocityTracker6 = gVar3.f59247a;
                                    if (velocityTracker6 != null) {
                                        velocityTracker6.computeCurrentVelocity(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                                    }
                                    velocityTracker7 = gVar3.f59247a;
                                    if (velocityTracker7 != null) {
                                        xVelocity2 = velocityTracker7.getXVelocity();
                                    } else {
                                        xVelocity2 = 0.0f;
                                    }
                                    velocityTracker8 = gVar3.f59247a;
                                    if (velocityTracker8 != null) {
                                        yVelocity2 = velocityTracker8.getYVelocity();
                                    } else {
                                        yVelocity2 = 0.0f;
                                    }
                                    if (c18379v.f59328k != 0.0f) {
                                        f16 = xVelocity2 / fArr[0];
                                    } else {
                                        f16 = yVelocity2 / fArr[1];
                                    }
                                    c18374q.f59184a0 = f16;
                                } else {
                                    c18374q.f59184a0 = 0.0f;
                                }
                                c18379v.f59333p = motionEvent.getRawX();
                                c18379v.f59334q = motionEvent.getRawY();
                            }
                        }
                    }
                }
                c18376s2.f59288r = motionEvent.getRawX();
                c18376s2.f59289s = motionEvent.getRawY();
                if (motionEvent.getAction() == 1) {
                    velocityTracker = gVar.f59247a;
                    if (velocityTracker != null) {
                        velocityTracker.recycle();
                        gVar2 = null;
                        gVar.f59247a = null;
                    } else {
                        gVar2 = null;
                    }
                    c18376s2.f59285o = gVar2;
                    i10 = this.f59188c0;
                    if (i10 != -1) {
                        c18376s2.m24526a(i10, this);
                    }
                }
            }
        } else if (!c18376s2.f59283m) {
            bVar = c18376s2.f59273c;
            if (bVar != null && (c18379v = bVar.f59302l) != null && !c18376s2.f59284n) {
                gVar3 = c18376s2.f59285o;
                z10 = c18379v.f59327j;
                fArr = c18379v.f59331n;
                c18374q = c18379v.f59335r;
                if (z10) {
                    velocityTracker9 = gVar3.f59247a;
                    if (velocityTracker9 != null) {
                        velocityTracker9.addMovement(motionEvent);
                    }
                    action2 = motionEvent.getAction();
                    if (action2 != 0) {
                        iArr = c18379v.f59332o;
                        if (action2 == 1) {
                            c18379v.f59330m = false;
                            velocityTracker10 = gVar3.f59247a;
                            if (velocityTracker10 != null) {
                                velocityTracker10.computeCurrentVelocity(16);
                            }
                            velocityTracker11 = gVar3.f59247a;
                            if (velocityTracker11 != null) {
                                xVelocity3 = velocityTracker11.getXVelocity();
                            } else {
                                xVelocity3 = 0.0f;
                            }
                            velocityTracker12 = gVar3.f59247a;
                            if (velocityTracker12 != null) {
                                yVelocity3 = velocityTracker12.getYVelocity();
                            } else {
                                yVelocity3 = 0.0f;
                            }
                            progress4 = c18374q.getProgress();
                            float width4 = c18374q.getWidth() / 2.0f;
                            float height4 = c18374q.getHeight() / 2.0f;
                            i14 = c18379v.f59326i;
                            if (i14 != -1) {
                                View viewFindViewById8 = c18374q.findViewById(i14);
                                c18374q.getLocationOnScreen(iArr);
                                right = iArr[0] + ((viewFindViewById8.getRight() + viewFindViewById8.getLeft()) / 2.0f);
                                f17 = iArr[1];
                                top = viewFindViewById8.getTop();
                                bottom = viewFindViewById8.getBottom();
                            } else {
                                i15 = c18379v.f59321d;
                                if (i15 != -1) {
                                    View viewFindViewById9 = c18374q.findViewById(c18374q.f59198h0.get(c18374q.findViewById(i15)).f59129f.f59268l);
                                    c18374q.getLocationOnScreen(iArr);
                                    right = iArr[0] + ((viewFindViewById9.getRight() + viewFindViewById9.getLeft()) / 2.0f);
                                    f17 = iArr[1];
                                    top = viewFindViewById9.getTop();
                                    bottom = viewFindViewById9.getBottom();
                                } else {
                                    float rawX8 = motionEvent.getRawX() - width4;
                                    float rawY8 = motionEvent.getRawY() - height4;
                                    double degrees6 = Math.toDegrees(Math.atan2(rawY8, rawX8));
                                    i16 = c18379v.f59321d;
                                    if (i16 != -1) {
                                        c18379v.f59335r.m24503w(i16, progress4, c18379v.f59325h, c18379v.f59324g, c18379v.f59331n);
                                        fArr[1] = (float) Math.toDegrees(fArr[1]);
                                    } else {
                                        fArr[1] = 360.0f;
                                    }
                                    degrees = ((float) (Math.toDegrees(Math.atan2(yVelocity3 + rawY8, xVelocity3 + rawX8)) - degrees6)) * 62.5f;
                                    if (Float.isNaN(degrees)) {
                                        f18 = (((degrees * 3.0f) * c18379v.f59339v) / fArr[1]) + progress4;
                                    } else {
                                        f18 = progress4;
                                    }
                                    if (f18 == 0.0f && f18 != 1.0f && (i17 = c18379v.f59320c) != 3) {
                                        float fAbs2 = (degrees * c18379v.f59339v) / fArr[1];
                                        float f30 = ((double) f18) < 0.5d ? 0.0f : 1.0f;
                                        if (i17 == 6) {
                                            if (progress4 + fAbs2 < 0.0f) {
                                                fAbs2 = Math.abs(fAbs2);
                                            }
                                            f30 = 1.0f;
                                        }
                                        if (c18379v.f59320c == 7) {
                                            if (progress4 + fAbs2 > 1.0f) {
                                                fAbs2 = -Math.abs(fAbs2);
                                            }
                                            f30 = 0.0f;
                                        }
                                        c18374q.m24494F(f30, fAbs2 * 3.0f, c18379v.f59320c);
                                        if (0.0f >= progress4 || 1.0f <= progress4) {
                                            c18374q.setState(j.FINISHED);
                                        }
                                    } else if (0.0f < f18 || 1.0f <= f18) {
                                        c18374q.setState(j.FINISHED);
                                    }
                                }
                            }
                            float f210 = right;
                            height4 = ((bottom + top) / 2.0f) + f17;
                            width4 = f210;
                            float rawX9 = motionEvent.getRawX() - width4;
                            float rawY9 = motionEvent.getRawY() - height4;
                            double degrees7 = Math.toDegrees(Math.atan2(rawY9, rawX9));
                            i16 = c18379v.f59321d;
                            if (i16 != -1) {
                                c18379v.f59335r.m24503w(i16, progress4, c18379v.f59325h, c18379v.f59324g, c18379v.f59331n);
                                fArr[1] = (float) Math.toDegrees(fArr[1]);
                            } else {
                                fArr[1] = 360.0f;
                            }
                            degrees = ((float) (Math.toDegrees(Math.atan2(yVelocity3 + rawY9, xVelocity3 + rawX9)) - degrees7)) * 62.5f;
                            if (Float.isNaN(degrees)) {
                                f18 = (((degrees * 3.0f) * c18379v.f59339v) / fArr[1]) + progress4;
                            } else {
                                f18 = progress4;
                            }
                            if (f18 == 0.0f) {
                                if (0.0f < f18) {
                                    c18374q.setState(j.FINISHED);
                                } else {
                                    c18374q.setState(j.FINISHED);
                                }
                            } else if (0.0f < f18) {
                                c18374q.setState(j.FINISHED);
                            } else {
                                c18374q.setState(j.FINISHED);
                            }
                        } else if (action2 == 2) {
                            motionEvent.getRawY();
                            motionEvent.getRawX();
                            width = c18374q.getWidth() / 2.0f;
                            height = c18374q.getHeight() / 2.0f;
                            i18 = c18379v.f59326i;
                            if (i18 != -1) {
                                View viewFindViewById10 = c18374q.findViewById(i18);
                                c18374q.getLocationOnScreen(iArr);
                                float right4 = iArr[0] + ((viewFindViewById10.getRight() + viewFindViewById10.getLeft()) / 2.0f);
                                height = ((viewFindViewById10.getBottom() + viewFindViewById10.getTop()) / 2.0f) + iArr[1];
                                width = right4;
                            } else {
                                i19 = c18379v.f59321d;
                                if (i19 != -1 && (viewFindViewById = c18374q.findViewById(c18374q.f59198h0.get(c18374q.findViewById(i19)).f59129f.f59268l)) != null) {
                                    c18374q.getLocationOnScreen(iArr);
                                    width = iArr[0] + ((viewFindViewById.getRight() + viewFindViewById.getLeft()) / 2.0f);
                                    height = iArr[1] + ((viewFindViewById.getBottom() + viewFindViewById.getTop()) / 2.0f);
                                }
                            }
                            rawX2 = motionEvent.getRawX() - width;
                            rawY2 = motionEvent.getRawY() - height;
                            dAtan2 = Math.atan2(motionEvent.getRawY() - height, motionEvent.getRawX() - width);
                            fAtan2 = (float) (((dAtan2 - Math.atan2(c18379v.f59334q - height, c18379v.f59333p - width)) * 180.0d) / 3.141592653589793d);
                            if (fAtan2 > 330.0f) {
                                fAtan2 -= 360.0f;
                            } else if (fAtan2 < -330.0f) {
                                fAtan2 += 360.0f;
                            }
                            if (Math.abs(fAtan2) <= 0.01d || c18379v.f59330m) {
                                progress5 = c18374q.getProgress();
                                if (c18379v.f59330m) {
                                    z12 = true;
                                    c18379v.f59330m = true;
                                    c18374q2 = c18374q;
                                    c18374q2.setProgress(progress5);
                                } else {
                                    c18374q2 = c18374q;
                                    z12 = true;
                                }
                                i20 = c18379v.f59321d;
                                if (i20 != -1) {
                                    boolean z112 = z12;
                                    f19 = progress5;
                                    c18379v.f59335r.m24503w(i20, f19, c18379v.f59325h, c18379v.f59324g, c18379v.f59331n);
                                    fArr[z112 ? 1 : 0] = (float) Math.toDegrees(fArr[z112 ? 1 : 0]);
                                    r18 = z112;
                                } else {
                                    f19 = progress5;
                                    boolean z113 = z12;
                                    fArr[z113 ? 1 : 0] = 360.0f;
                                    r18 = z113;
                                }
                                fMax2 = Math.max(Math.min(((c18379v.f59339v * fAtan2) / fArr[r18]) + f19, 1.0f), 0.0f);
                                progress6 = c18374q2.getProgress();
                                if (fMax2 != progress6) {
                                    if (progress6 != 0.0f || progress6 == 1.0f) {
                                        if (progress6 == 0.0f) {
                                            z13 = true;
                                        } else {
                                            z13 = false;
                                        }
                                        c18374q2.m24499s(z13);
                                    }
                                    c18374q2.setProgress(fMax2);
                                    velocityTracker13 = gVar3.f59247a;
                                    if (velocityTracker13 != null) {
                                        velocityTracker13.computeCurrentVelocity(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                                    }
                                    velocityTracker14 = gVar3.f59247a;
                                    if (velocityTracker14 != null) {
                                        xVelocity4 = velocityTracker14.getXVelocity();
                                    } else {
                                        xVelocity4 = 0.0f;
                                    }
                                    velocityTracker15 = gVar3.f59247a;
                                    if (velocityTracker15 != null) {
                                        yVelocity4 = velocityTracker15.getYVelocity();
                                    } else {
                                        yVelocity4 = 0.0f;
                                    }
                                    double d18 = yVelocity4;
                                    double d19 = xVelocity4;
                                    c18374q2.f59184a0 = (float) Math.toDegrees((float) ((Math.sin(Math.atan2(d18, d19) - dAtan2) * Math.hypot(d18, d19)) / Math.hypot(rawX2, rawY2)));
                                } else {
                                    c18374q2.f59184a0 = 0.0f;
                                }
                                c18379v.f59333p = motionEvent.getRawX();
                                c18379v.f59334q = motionEvent.getRawY();
                            }
                        }
                    } else {
                        c18379v.f59333p = motionEvent.getRawX();
                        c18379v.f59334q = motionEvent.getRawY();
                        c18379v.f59330m = false;
                    }
                } else {
                    velocityTracker2 = gVar3.f59247a;
                    if (velocityTracker2 != null) {
                        velocityTracker2.addMovement(motionEvent);
                    }
                    action = motionEvent.getAction();
                    if (action == 0) {
                        c18379v.f59333p = motionEvent.getRawX();
                        c18379v.f59334q = motionEvent.getRawY();
                        c18379v.f59330m = false;
                    } else if (action == 1) {
                        c18379v.f59330m = false;
                        velocityTracker3 = gVar3.f59247a;
                        if (velocityTracker3 != null) {
                            velocityTracker3.computeCurrentVelocity(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                        }
                        velocityTracker4 = gVar3.f59247a;
                        if (velocityTracker4 != null) {
                            xVelocity = velocityTracker4.getXVelocity();
                        } else {
                            xVelocity = 0.0f;
                        }
                        velocityTracker5 = gVar3.f59247a;
                        if (velocityTracker5 != null) {
                            yVelocity = velocityTracker5.getYVelocity();
                        } else {
                            yVelocity = 0.0f;
                        }
                        progress = c18374q.getProgress();
                        i11 = c18379v.f59321d;
                        if (i11 != -1) {
                            c18379v.f59335r.m24503w(i11, progress, c18379v.f59325h, c18379v.f59324g, c18379v.f59331n);
                            c10 = 1;
                            c11 = 0;
                        } else {
                            float fMin7 = Math.min(c18374q.getWidth(), c18374q.getHeight());
                            c10 = 1;
                            fArr[1] = c18379v.f59329l * fMin7;
                            c11 = 0;
                            fArr[0] = fMin7 * c18379v.f59328k;
                        }
                        f10 = c18379v.f59328k;
                        f11 = fArr[c11];
                        f12 = fArr[c10];
                        if (f10 != 0.0f) {
                            fAbs = xVelocity / f11;
                        } else {
                            fAbs = yVelocity / f12;
                        }
                        if (Float.isNaN(fAbs)) {
                            f13 = (fAbs / 3.0f) + progress;
                        } else {
                            f13 = progress;
                        }
                        if (f13 == 0.0f && f13 != 1.0f && (i12 = c18379v.f59320c) != 3) {
                            float f31 = ((double) f13) < 0.5d ? 0.0f : 1.0f;
                            if (i12 == 6) {
                                if (progress + fAbs < 0.0f) {
                                    fAbs = Math.abs(fAbs);
                                }
                                f31 = 1.0f;
                            }
                            if (c18379v.f59320c == 7) {
                                if (progress + fAbs > 1.0f) {
                                    fAbs = -Math.abs(fAbs);
                                }
                                f31 = 0.0f;
                            }
                            c18374q.m24494F(f31, fAbs, c18379v.f59320c);
                            if (0.0f >= progress || 1.0f <= progress) {
                                c18374q.setState(j.FINISHED);
                            }
                        } else if (0.0f < f13 || 1.0f <= f13) {
                            c18374q.setState(j.FINISHED);
                        }
                    } else if (action == 2) {
                        rawY = motionEvent.getRawY() - c18379v.f59334q;
                        rawX = motionEvent.getRawX() - c18379v.f59333p;
                        if (Math.abs((c18379v.f59329l * rawY) + (c18379v.f59328k * rawX)) <= c18379v.f59341x || c18379v.f59330m) {
                            progress2 = c18374q.getProgress();
                            if (!c18379v.f59330m) {
                                c18379v.f59330m = true;
                                c18374q.setProgress(progress2);
                            }
                            i13 = c18379v.f59321d;
                            if (i13 != -1) {
                                f14 = progress2;
                                c18379v.f59335r.m24503w(i13, f14, c18379v.f59325h, c18379v.f59324g, c18379v.f59331n);
                                c12 = 1;
                                c13 = 0;
                            } else {
                                f14 = progress2;
                                float fMin8 = Math.min(c18374q.getWidth(), c18374q.getHeight());
                                c12 = 1;
                                fArr[1] = c18379v.f59329l * fMin8;
                                c13 = 0;
                                fArr[0] = fMin8 * c18379v.f59328k;
                            }
                            if (Math.abs(((c18379v.f59329l * fArr[c12]) + (c18379v.f59328k * fArr[c13])) * c18379v.f59339v) < 0.01d) {
                                fArr[0] = 0.01f;
                                fArr[c12] = 0.01f;
                            }
                            if (c18379v.f59328k != 0.0f) {
                                f15 = rawX / fArr[0];
                            } else {
                                f15 = rawY / fArr[c12];
                            }
                            fMax = Math.max(Math.min(f14 + f15, 1.0f), 0.0f);
                            if (c18379v.f59320c == 6) {
                                fMax = Math.max(fMax, 0.01f);
                            }
                            if (c18379v.f59320c == 7) {
                                fMax = Math.min(fMax, 0.99f);
                            }
                            progress3 = c18374q.getProgress();
                            if (fMax != progress3) {
                                if (progress3 != 0.0f || progress3 == 1.0f) {
                                    if (progress3 == 0.0f) {
                                        z11 = true;
                                    } else {
                                        z11 = false;
                                    }
                                    c18374q.m24499s(z11);
                                }
                                c18374q.setProgress(fMax);
                                velocityTracker6 = gVar3.f59247a;
                                if (velocityTracker6 != null) {
                                    velocityTracker6.computeCurrentVelocity(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                                }
                                velocityTracker7 = gVar3.f59247a;
                                if (velocityTracker7 != null) {
                                    xVelocity2 = velocityTracker7.getXVelocity();
                                } else {
                                    xVelocity2 = 0.0f;
                                }
                                velocityTracker8 = gVar3.f59247a;
                                if (velocityTracker8 != null) {
                                    yVelocity2 = velocityTracker8.getYVelocity();
                                } else {
                                    yVelocity2 = 0.0f;
                                }
                                if (c18379v.f59328k != 0.0f) {
                                    f16 = xVelocity2 / fArr[0];
                                } else {
                                    f16 = yVelocity2 / fArr[1];
                                }
                                c18374q.f59184a0 = f16;
                            } else {
                                c18374q.f59184a0 = 0.0f;
                            }
                            c18379v.f59333p = motionEvent.getRawX();
                            c18379v.f59334q = motionEvent.getRawY();
                        }
                    }
                }
            }
            c18376s2.f59288r = motionEvent.getRawX();
            c18376s2.f59289s = motionEvent.getRawY();
            if (motionEvent.getAction() == 1 && (gVar = c18376s2.f59285o) != null) {
                velocityTracker = gVar.f59247a;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    gVar2 = null;
                    gVar.f59247a = null;
                } else {
                    gVar2 = null;
                }
                c18376s2.f59285o = gVar2;
                i10 = this.f59188c0;
                if (i10 != -1) {
                    c18376s2.m24526a(i10, this);
                }
            }
        }
        C18376s.b bVar6 = this.f59175U.f59273c;
        if ((bVar6.f59308r & 4) != 0) {
            return bVar6.f59302l.f59330m;
        }
        return true;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof C18372o) {
            C18372o c18372o = (C18372o) view;
            if (this.f59162H0 == null) {
                this.f59162H0 = new CopyOnWriteArrayList<>();
            }
            this.f59162H0.add(c18372o);
            if (c18372o.f59150j) {
                if (this.f59160F0 == null) {
                    this.f59160F0 = new ArrayList<>();
                }
                this.f59160F0.add(c18372o);
            }
            if (c18372o.f59151k) {
                if (this.f59161G0 == null) {
                    this.f59161G0 = new ArrayList<>();
                }
                this.f59161G0.add(c18372o);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        ArrayList<C18372o> arrayList = this.f59160F0;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        ArrayList<C18372o> arrayList2 = this.f59161G0;
        if (arrayList2 != null) {
            arrayList2.remove(view);
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m24498r(float f10) {
        C18376s c18376s = this.f59175U;
        if (c18376s == null) {
            return;
        }
        float f11 = this.f59203l0;
        float f12 = this.f59202k0;
        if (f11 != f12 && this.f59206o0) {
            this.f59203l0 = f12;
        }
        float f13 = this.f59203l0;
        if (f13 == f10) {
            return;
        }
        this.f59211t0 = false;
        this.f59205n0 = f10;
        C18376s.b bVar = c18376s.f59273c;
        this.f59201j0 = (bVar != null ? bVar.f59298h : c18376s.f59280j) / 1000.0f;
        setProgress(f10);
        this.f59177V = null;
        this.f59179W = this.f59175U.m24529d();
        this.f59206o0 = false;
        this.f59200i0 = getNanoTime();
        this.f59207p0 = true;
        this.f59202k0 = f13;
        this.f59203l0 = f13;
        invalidate();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        C18376s c18376s;
        C18376s.b bVar;
        if (!this.f59168N0 && this.f59188c0 == -1 && (c18376s = this.f59175U) != null && (bVar = c18376s.f59273c) != null) {
            int i10 = bVar.f59307q;
            if (i10 == 0) {
                return;
            }
            if (i10 == 2) {
                int childCount = getChildCount();
                for (int i11 = 0; i11 < childCount; i11++) {
                    this.f59198h0.get(getChildAt(i11)).f59127d = true;
                }
                return;
            }
        }
        super.requestLayout();
    }

    /* JADX INFO: renamed from: s */
    public final void m24499s(boolean z10) {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            C18371n c18371n = this.f59198h0.get(getChildAt(i10));
            if (c18371n != null && EnumC13331b.ACTION_CONTEXT_BUTTON.equals(C18358a.m24462c(c18371n.f59125b)) && c18371n.f59116A != null) {
                int i11 = 0;
                while (true) {
                    C18368k[] c18368kArr = c18371n.f59116A;
                    if (i11 < c18368kArr.length) {
                        c18368kArr[i11].m24475g(c18371n.f59125b, z10 ? -100.0f : 100.0f);
                        i11++;
                    }
                }
            }
        }
    }

    public void setDebugMode(int i10) {
        this.f59209r0 = i10;
        invalidate();
    }

    public void setDelayedApplicationOfInitialState(boolean z10) {
        this.f59185a1 = z10;
    }

    public void setInteractionEnabled(boolean z10) {
        this.f59196g0 = z10;
    }

    public void setInterpolatedProgress(float f10) {
        if (this.f59175U != null) {
            setState(j.MOVING);
            Interpolator interpolatorM24529d = this.f59175U.m24529d();
            if (interpolatorM24529d != null) {
                setProgress(interpolatorM24529d.getInterpolation(f10));
                return;
            }
        }
        setProgress(f10);
    }

    public void setOnHide(float f10) {
        ArrayList<C18372o> arrayList = this.f59161G0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f59161G0.get(i10).setProgress(f10);
            }
        }
    }

    public void setOnShow(float f10) {
        ArrayList<C18372o> arrayList = this.f59160F0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f59160F0.get(i10).setProgress(f10);
            }
        }
    }

    public void setProgress(float f10) {
        if (f10 >= 0.0f) {
            int i10 = (f10 > 1.0f ? 1 : (f10 == 1.0f ? 0 : -1));
        }
        if (!super.isAttachedToWindow()) {
            if (this.f59181X0 == null) {
                this.f59181X0 = new h();
            }
            this.f59181X0.f59248a = f10;
            return;
        }
        if (f10 <= 0.0f) {
            if (this.f59203l0 == 1.0f && this.f59188c0 == this.f59190d0) {
                setState(j.MOVING);
            }
            this.f59188c0 = this.f59186b0;
            if (this.f59203l0 == 0.0f) {
                setState(j.FINISHED);
            }
        } else if (f10 >= 1.0f) {
            if (this.f59203l0 == 0.0f && this.f59188c0 == this.f59186b0) {
                setState(j.MOVING);
            }
            this.f59188c0 = this.f59190d0;
            if (this.f59203l0 == 1.0f) {
                setState(j.FINISHED);
            }
        } else {
            this.f59188c0 = -1;
            setState(j.MOVING);
        }
        if (this.f59175U == null) {
            return;
        }
        this.f59206o0 = true;
        this.f59205n0 = f10;
        this.f59202k0 = f10;
        this.f59204m0 = -1L;
        this.f59200i0 = -1L;
        this.f59177V = null;
        this.f59207p0 = true;
        invalidate();
    }

    public void setScene(C18376s c18376s) {
        C18379v c18379v;
        this.f59175U = c18376s;
        boolean zM11539f = m11539f();
        c18376s.f59286p = zM11539f;
        C18376s.b bVar = c18376s.f59273c;
        if (bVar != null && (c18379v = bVar.f59302l) != null) {
            c18379v.m24543c(zM11539f);
        }
        m24490B();
    }

    public void setStartState(int i10) {
        if (super.isAttachedToWindow()) {
            this.f59188c0 = i10;
            return;
        }
        if (this.f59181X0 == null) {
            this.f59181X0 = new h();
        }
        h hVar = this.f59181X0;
        hVar.f59250c = i10;
        hVar.f59251d = i10;
    }

    public void setState(j jVar) {
        j jVar2 = j.FINISHED;
        if (jVar == jVar2 && this.f59188c0 == -1) {
            return;
        }
        j jVar3 = this.f59187b1;
        this.f59187b1 = jVar;
        j jVar4 = j.MOVING;
        if (jVar3 == jVar4 && jVar == jVar4) {
            m24501u();
        }
        int i10 = c.f59220a[jVar3.ordinal()];
        if (i10 != 1 && i10 != 2) {
            if (i10 == 3 && jVar == jVar2) {
                m24502v();
                return;
            }
            return;
        }
        if (jVar == jVar4) {
            m24501u();
        }
        if (jVar == jVar2) {
            m24502v();
        }
    }

    public void setTransition(int i10) {
        C18376s.b next;
        float f10;
        C18376s c18376s = this.f59175U;
        if (c18376s != null) {
            Iterator<C18376s.b> it = c18376s.f59274d.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (next.f59291a != i10);
            this.f59186b0 = next.f59294d;
            this.f59190d0 = next.f59293c;
            if (!super.isAttachedToWindow()) {
                if (this.f59181X0 == null) {
                    this.f59181X0 = new h();
                }
                h hVar = this.f59181X0;
                hVar.f59250c = this.f59186b0;
                hVar.f59251d = this.f59190d0;
                return;
            }
            int i11 = this.f59188c0;
            if (i11 == this.f59186b0) {
                f10 = 0.0f;
            } else {
                f10 = i11 == this.f59190d0 ? 1.0f : Float.NaN;
            }
            C18376s c18376s2 = this.f59175U;
            c18376s2.f59273c = next;
            C18379v c18379v = next.f59302l;
            if (c18379v != null) {
                c18379v.m24543c(c18376s2.f59286p);
            }
            this.f59189c1.m24516e(this.f59175U.m24527b(this.f59186b0), this.f59175U.m24527b(this.f59190d0));
            m24490B();
            if (this.f59203l0 != f10) {
                if (f10 == 0.0f) {
                    m24499s(true);
                    this.f59175U.m24527b(this.f59186b0).m11568b(this);
                } else if (f10 == 1.0f) {
                    m24499s(false);
                    this.f59175U.m24527b(this.f59190d0).m11568b(this);
                }
            }
            this.f59203l0 = Float.isNaN(f10) ? 0.0f : f10;
            if (!Float.isNaN(f10)) {
                setProgress(f10);
            } else {
                C18358a.m24460a();
                m24498r(0.0f);
            }
        }
    }

    public void setTransitionDuration(int i10) {
        C18376s c18376s = this.f59175U;
        if (c18376s == null) {
            return;
        }
        C18376s.b bVar = c18376s.f59273c;
        if (bVar != null) {
            bVar.f59298h = Math.max(i10, 8);
        } else {
            c18376s.f59280j = i10;
        }
    }

    public void setTransitionListener(i iVar) {
        this.f59208q0 = iVar;
    }

    public void setTransitionState(Bundle bundle) {
        if (this.f59181X0 == null) {
            this.f59181X0 = new h();
        }
        h hVar = this.f59181X0;
        hVar.getClass();
        hVar.f59248a = bundle.getFloat("motion.progress");
        hVar.f59249b = bundle.getFloat("motion.velocity");
        hVar.f59250c = bundle.getInt("motion.StartState");
        hVar.f59251d = bundle.getInt("motion.EndState");
        if (super.isAttachedToWindow()) {
            this.f59181X0.m24519a();
        }
    }

    /* JADX WARN: Code duplicated, block: B:117:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:127:0x01da  */
    /* JADX WARN: Code duplicated, block: B:129:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:143:0x020e  */
    /* JADX WARN: Code duplicated, block: B:180:0x0182 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00db A[PHI: r3
      0x00db: PHI (r3v50 float) = (r3v49 float), (r3v51 float), (r3v51 float) binds: [B:47:0x00a9, B:58:0x00cf, B:60:0x00d3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:72:0x0106  */
    /* JADX WARN: Code duplicated, block: B:74:0x010d  */
    /* JADX WARN: Code duplicated, block: B:86:0x012b  */
    /* JADX WARN: Code duplicated, block: B:89:0x0142  */
    /* JADX WARN: Code duplicated, block: B:90:0x0144  */
    /* JADX WARN: Code duplicated, block: B:93:0x014d  */
    /* JADX WARN: Code duplicated, block: B:96:0x0164  */
    /* JADX WARN: Code duplicated, block: B:98:0x0173  */
    /* JADX INFO: renamed from: t */
    public final void m24500t(boolean z10) {
        boolean z11;
        char c10;
        int childCount;
        long nanoTime;
        Interpolator interpolator;
        float interpolation;
        Interpolator interpolator2;
        int i10;
        int i11;
        int i12;
        int i13;
        View childAt;
        C18371n c18371n;
        boolean z12;
        if (this.f59204m0 == -1) {
            this.f59204m0 = getNanoTime();
        }
        float f10 = this.f59203l0;
        if (f10 > 0.0f && f10 < 1.0f) {
            this.f59188c0 = -1;
        }
        boolean z13 = false;
        if (this.f59159E0 || (this.f59207p0 && (z10 || this.f59205n0 != f10))) {
            float fSignum = Math.signum(this.f59205n0 - f10);
            long nanoTime2 = getNanoTime();
            AbstractInterpolatorC18373p abstractInterpolatorC18373p = this.f59177V;
            float f11 = abstractInterpolatorC18373p == null ? (((nanoTime2 - this.f59204m0) * fSignum) * 1.0E-9f) / this.f59201j0 : 0.0f;
            float f12 = this.f59203l0 + f11;
            if (this.f59206o0) {
                f12 = this.f59205n0;
            }
            if ((fSignum <= 0.0f || f12 < this.f59205n0) && (fSignum > 0.0f || f12 > this.f59205n0)) {
                z11 = false;
            } else {
                f12 = this.f59205n0;
                this.f59207p0 = false;
                z11 = true;
            }
            this.f59203l0 = f12;
            this.f59202k0 = f12;
            this.f59204m0 = nanoTime2;
            if (abstractInterpolatorC18373p == null || z11) {
                this.f59184a0 = f11;
            } else {
                if (this.f59211t0) {
                    float interpolation2 = abstractInterpolatorC18373p.getInterpolation((nanoTime2 - this.f59200i0) * 1.0E-9f);
                    AbstractInterpolatorC18373p abstractInterpolatorC18373p2 = this.f59177V;
                    C18228b c18228b = this.f59212u0;
                    c10 = abstractInterpolatorC18373p2 == c18228b ? c18228b.f58596c.mo10084b() ? (char) 2 : (char) 1 : (char) 0;
                    this.f59203l0 = interpolation2;
                    this.f59204m0 = nanoTime2;
                    AbstractInterpolatorC18373p abstractInterpolatorC18373p3 = this.f59177V;
                    if (abstractInterpolatorC18373p3 != null) {
                        float fMo24242a = abstractInterpolatorC18373p3.mo24242a();
                        this.f59184a0 = fMo24242a;
                        if (Math.abs(fMo24242a) * this.f59201j0 <= 1.0E-5f && c10 == 2) {
                            this.f59207p0 = false;
                        }
                        if (fMo24242a > 0.0f && interpolation2 >= 1.0f) {
                            this.f59203l0 = 1.0f;
                            this.f59207p0 = false;
                            interpolation2 = 1.0f;
                        }
                        if (fMo24242a >= 0.0f || interpolation2 > 0.0f) {
                            f12 = interpolation2;
                        } else {
                            this.f59203l0 = 0.0f;
                            this.f59207p0 = false;
                            f12 = 0.0f;
                        }
                    } else {
                        f12 = interpolation2;
                    }
                } else {
                    float interpolation3 = abstractInterpolatorC18373p.getInterpolation(f12);
                    AbstractInterpolatorC18373p abstractInterpolatorC18373p4 = this.f59177V;
                    if (abstractInterpolatorC18373p4 != null) {
                        this.f59184a0 = abstractInterpolatorC18373p4.mo24242a();
                    } else {
                        this.f59184a0 = ((abstractInterpolatorC18373p4.getInterpolation(f12 + f11) - interpolation3) * fSignum) / f11;
                    }
                    f12 = interpolation3;
                }
                if (Math.abs(this.f59184a0) > 1.0E-5f) {
                    setState(j.MOVING);
                }
                if (c10 != 1) {
                    if ((fSignum <= 0.0f && f12 >= this.f59205n0) || (fSignum <= 0.0f && f12 <= this.f59205n0)) {
                        f12 = this.f59205n0;
                        this.f59207p0 = false;
                    }
                    if (f12 < 1.0f || f12 <= 0.0f) {
                        this.f59207p0 = false;
                        setState(j.FINISHED);
                    }
                }
                childCount = getChildCount();
                this.f59159E0 = false;
                nanoTime = getNanoTime();
                this.f59176U0 = f12;
                interpolator = this.f59179W;
                if (interpolator == null) {
                    interpolation = f12;
                } else {
                    interpolation = interpolator.getInterpolation(f12);
                }
                interpolator2 = this.f59179W;
                if (interpolator2 != null) {
                    float interpolation4 = interpolator2.getInterpolation((fSignum / this.f59201j0) + f12);
                    this.f59184a0 = interpolation4;
                    this.f59184a0 = interpolation4 - this.f59179W.getInterpolation(f12);
                }
                for (i10 = 0; i10 < childCount; i10++) {
                    childAt = getChildAt(i10);
                    c18371n = this.f59198h0.get(childAt);
                    if (c18371n != null) {
                        this.f59159E0 = c18371n.m24485d(interpolation, nanoTime, this.f59178V0, childAt) | this.f59159E0;
                    }
                }
                boolean z14 = (fSignum <= 0.0f && f12 >= this.f59205n0) || (fSignum <= 0.0f && f12 <= this.f59205n0);
                if (!this.f59159E0 && !this.f59207p0 && z14) {
                    setState(j.FINISHED);
                }
                if (this.f59168N0) {
                    requestLayout();
                }
                this.f59159E0 = (!z14) | this.f59159E0;
                if (f12 <= 0.0f && (i13 = this.f59186b0) != -1 && this.f59188c0 != i13) {
                    this.f59188c0 = i13;
                    this.f59175U.m24527b(i13).m11567a(this);
                    setState(j.FINISHED);
                    z13 = true;
                }
                if (f12 >= 1.0d) {
                    i11 = this.f59188c0;
                    i12 = this.f59190d0;
                    if (i11 != i12) {
                        this.f59188c0 = i12;
                        this.f59175U.m24527b(i12).m11567a(this);
                        setState(j.FINISHED);
                        z13 = true;
                    }
                }
                if (!this.f59159E0 || this.f59207p0) {
                    invalidate();
                } else if ((fSignum > 0.0f && f12 == 1.0f) || (fSignum < 0.0f && f12 == 0.0f)) {
                    setState(j.FINISHED);
                }
                if (!this.f59159E0 && !this.f59207p0 && ((fSignum > 0.0f && f12 == 1.0f) || (fSignum < 0.0f && f12 == 0.0f))) {
                    m24506z();
                }
            }
            c10 = 0;
            if (Math.abs(this.f59184a0) > 1.0E-5f) {
                setState(j.MOVING);
            }
            if (c10 != 1) {
                if (fSignum <= 0.0f) {
                    f12 = this.f59205n0;
                    this.f59207p0 = false;
                } else {
                    f12 = this.f59205n0;
                    this.f59207p0 = false;
                }
                if (f12 < 1.0f) {
                    this.f59207p0 = false;
                    setState(j.FINISHED);
                } else {
                    this.f59207p0 = false;
                    setState(j.FINISHED);
                }
            }
            childCount = getChildCount();
            this.f59159E0 = false;
            nanoTime = getNanoTime();
            this.f59176U0 = f12;
            interpolator = this.f59179W;
            if (interpolator == null) {
                interpolation = f12;
            } else {
                interpolation = interpolator.getInterpolation(f12);
            }
            interpolator2 = this.f59179W;
            if (interpolator2 != null) {
                float interpolation5 = interpolator2.getInterpolation((fSignum / this.f59201j0) + f12);
                this.f59184a0 = interpolation5;
                this.f59184a0 = interpolation5 - this.f59179W.getInterpolation(f12);
            }
            while (i10 < childCount) {
                childAt = getChildAt(i10);
                c18371n = this.f59198h0.get(childAt);
                if (c18371n != null) {
                    this.f59159E0 = c18371n.m24485d(interpolation, nanoTime, this.f59178V0, childAt) | this.f59159E0;
                }
            }
            if (fSignum <= 0.0f) {
            }
            if (!this.f59159E0) {
                setState(j.FINISHED);
            }
            if (this.f59168N0) {
                requestLayout();
            }
            this.f59159E0 = (!z14) | this.f59159E0;
            if (f12 <= 0.0f) {
                this.f59188c0 = i13;
                this.f59175U.m24527b(i13).m11567a(this);
                setState(j.FINISHED);
                z13 = true;
            }
            if (f12 >= 1.0d) {
                i11 = this.f59188c0;
                i12 = this.f59190d0;
                if (i11 != i12) {
                    this.f59188c0 = i12;
                    this.f59175U.m24527b(i12).m11567a(this);
                    setState(j.FINISHED);
                    z13 = true;
                }
            }
            if (this.f59159E0) {
                invalidate();
            } else {
                invalidate();
            }
            if (!this.f59159E0) {
                m24506z();
            }
        }
        float f13 = this.f59203l0;
        if (f13 < 1.0f) {
            if (f13 <= 0.0f) {
                int i14 = this.f59188c0;
                int i15 = this.f59186b0;
                z12 = i14 == i15 ? z13 : true;
                this.f59188c0 = i15;
            }
            this.f59191d1 |= z13;
            if (z13 && !this.f59180W0) {
                requestLayout();
            }
            this.f59202k0 = this.f59203l0;
        }
        int i16 = this.f59188c0;
        int i17 = this.f59190d0;
        z12 = i16 == i17 ? z13 : true;
        this.f59188c0 = i17;
        z13 = z12;
        this.f59191d1 |= z13;
        if (z13) {
            requestLayout();
        }
        this.f59202k0 = this.f59203l0;
    }

    @Override // android.view.View
    public final String toString() {
        Context context = getContext();
        return C18358a.m24461b(context, this.f59186b0) + "->" + C18358a.m24461b(context, this.f59190d0) + " (pos:" + this.f59203l0 + " Dpos/Dt:" + this.f59184a0;
    }

    /* JADX INFO: renamed from: u */
    public final void m24501u() {
        CopyOnWriteArrayList<i> copyOnWriteArrayList;
        CopyOnWriteArrayList<i> copyOnWriteArrayList2;
        if ((this.f59208q0 == null && ((copyOnWriteArrayList2 = this.f59162H0) == null || copyOnWriteArrayList2.isEmpty())) || this.f59167M0 == this.f59202k0) {
            return;
        }
        if (this.f59166L0 != -1 && (copyOnWriteArrayList = this.f59162H0) != null) {
            Iterator<i> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                it.next().getClass();
            }
        }
        this.f59166L0 = -1;
        this.f59167M0 = this.f59202k0;
        CopyOnWriteArrayList<i> copyOnWriteArrayList3 = this.f59162H0;
        if (copyOnWriteArrayList3 != null) {
            Iterator<i> it2 = copyOnWriteArrayList3.iterator();
            while (it2.hasNext()) {
                it2.next().getClass();
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m24502v() {
        CopyOnWriteArrayList<i> copyOnWriteArrayList;
        if ((this.f59208q0 != null || ((copyOnWriteArrayList = this.f59162H0) != null && !copyOnWriteArrayList.isEmpty())) && this.f59166L0 == -1) {
            this.f59166L0 = this.f59188c0;
            ArrayList<Integer> arrayList = this.f59199h1;
            int iIntValue = !arrayList.isEmpty() ? ((Integer) C2491c.m3973b(1, arrayList)).intValue() : -1;
            int i10 = this.f59188c0;
            if (iIntValue != i10 && i10 != -1) {
                arrayList.add(Integer.valueOf(i10));
            }
        }
        m24489A();
        RunnableC0054i runnableC0054i = this.f59182Y0;
        if (runnableC0054i != null) {
            runnableC0054i.run();
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m24503w(int i10, float f10, float f11, float f12, float[] fArr) {
        double[] dArr;
        View viewM11536c = m11536c(i10);
        C18371n c18371n = this.f59198h0.get(viewM11536c);
        if (c18371n == null) {
            if (viewM11536c == null) {
                return;
            }
            viewM11536c.getContext().getResources().getResourceName(i10);
            return;
        }
        float[] fArr2 = c18371n.f59145v;
        float fM24482a = c18371n.m24482a(f10, fArr2);
        AbstractC7575b[] abstractC7575bArr = c18371n.f59133j;
        int i11 = 0;
        if (abstractC7575bArr != null) {
            double d10 = fM24482a;
            abstractC7575bArr[0].mo10057e(d10, c18371n.f59140q);
            c18371n.f59133j[0].mo10055c(d10, c18371n.f59139p);
            float f13 = fArr2[0];
            while (true) {
                dArr = c18371n.f59140q;
                if (i11 >= dArr.length) {
                    break;
                }
                dArr[i11] = dArr[i11] * ((double) f13);
                i11++;
            }
            C7574a c7574a = c18371n.f59134k;
            if (c7574a != null) {
                double[] dArr2 = c18371n.f59139p;
                if (dArr2.length > 0) {
                    c7574a.mo10055c(d10, dArr2);
                    c18371n.f59134k.mo10057e(d10, c18371n.f59140q);
                    int[] iArr = c18371n.f59138o;
                    double[] dArr3 = c18371n.f59140q;
                    double[] dArr4 = c18371n.f59139p;
                    c18371n.f59129f.getClass();
                    C18375r.m24521o(f11, f12, fArr, iArr, dArr3, dArr4);
                }
            } else {
                int[] iArr2 = c18371n.f59138o;
                double[] dArr5 = c18371n.f59139p;
                c18371n.f59129f.getClass();
                C18375r.m24521o(f11, f12, fArr, iArr2, dArr, dArr5);
            }
        } else {
            C18375r c18375r = c18371n.f59130g;
            float f14 = c18375r.f59262e;
            C18375r c18375r2 = c18371n.f59129f;
            float f15 = f14 - c18375r2.f59262e;
            float f16 = c18375r.f59263f - c18375r2.f59263f;
            float f17 = c18375r.f59264g - c18375r2.f59264g;
            float f18 = (c18375r.f59265h - c18375r2.f59265h) + f16;
            fArr[0] = ((f17 + f15) * f11) + ((1.0f - f11) * f15);
            fArr[1] = (f18 * f12) + ((1.0f - f12) * f16);
        }
        viewM11536c.getY();
    }

    /* JADX INFO: renamed from: x */
    public final boolean m24504x(float f10, float f11, View view, MotionEvent motionEvent) {
        boolean z10;
        boolean zOnTouchEvent;
        if (!(view instanceof ViewGroup)) {
            z10 = false;
            break;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                z10 = false;
                break;
            }
            View childAt = viewGroup.getChildAt(childCount);
            if (m24504x((childAt.getLeft() + f10) - view.getScrollX(), (childAt.getTop() + f11) - view.getScrollY(), childAt, motionEvent)) {
                z10 = true;
                break;
            }
            childCount--;
        }
        if (!z10) {
            float right = (view.getRight() + f10) - view.getLeft();
            float bottom = (view.getBottom() + f11) - view.getTop();
            RectF rectF = this.f59193e1;
            rectF.set(f10, f11, right, bottom);
            if (motionEvent.getAction() != 0 || rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                float f12 = -f10;
                float f13 = -f11;
                Matrix matrix = view.getMatrix();
                if (matrix.isIdentity()) {
                    motionEvent.offsetLocation(f12, f13);
                    zOnTouchEvent = view.onTouchEvent(motionEvent);
                    motionEvent.offsetLocation(-f12, -f13);
                } else {
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.offsetLocation(f12, f13);
                    if (this.f59197g1 == null) {
                        this.f59197g1 = new Matrix();
                    }
                    matrix.invert(this.f59197g1);
                    motionEventObtain.transform(this.f59197g1);
                    zOnTouchEvent = view.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                }
                if (zOnTouchEvent) {
                    return true;
                }
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: y */
    public final void m24505y(AttributeSet attributeSet) {
        C18376s c18376s;
        C18376s c18376s2;
        f59154i1 = isInEditMode();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C18632d.f60073o);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            boolean z10 = true;
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 2) {
                    this.f59175U = new C18376s(getContext(), this, typedArrayObtainStyledAttributes.getResourceId(index, -1));
                } else if (index == 1) {
                    this.f59188c0 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                } else if (index == 4) {
                    this.f59205n0 = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
                    this.f59207p0 = true;
                } else if (index == 0) {
                    z10 = typedArrayObtainStyledAttributes.getBoolean(index, z10);
                } else if (index == 5) {
                    if (this.f59209r0 == 0) {
                        this.f59209r0 = typedArrayObtainStyledAttributes.getBoolean(index, false) ? 2 : 0;
                    }
                } else if (index == 3) {
                    this.f59209r0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            if (!z10) {
                this.f59175U = null;
            }
        }
        if (this.f59209r0 != 0 && (c18376s2 = this.f59175U) != null) {
            int iM24532g = c18376s2.m24532g();
            C18376s c18376s3 = this.f59175U;
            C8839c c8839cM24527b = c18376s3.m24527b(c18376s3.m24532g());
            C18358a.m24461b(getContext(), iM24532g);
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                if (c8839cM24527b.m11573j(childAt.getId()) == null) {
                    C18358a.m24462c(childAt);
                }
            }
            Integer[] numArr = (Integer[]) c8839cM24527b.f30743f.keySet().toArray(new Integer[0]);
            int length = numArr.length;
            int[] iArr = new int[length];
            for (int i12 = 0; i12 < length; i12++) {
                iArr[i12] = numArr[i12].intValue();
            }
            for (int i13 = 0; i13 < length; i13++) {
                int i14 = iArr[i13];
                C18358a.m24461b(getContext(), i14);
                findViewById(iArr[i13]);
                int i15 = c8839cM24527b.m11572i(i14).f30748e.f30797d;
                int i16 = c8839cM24527b.m11572i(i14).f30748e.f30795c;
            }
            SparseIntArray sparseIntArray = new SparseIntArray();
            SparseIntArray sparseIntArray2 = new SparseIntArray();
            for (C18376s.b bVar : this.f59175U.f59274d) {
                C18376s.b bVar2 = this.f59175U.f59273c;
                int i17 = bVar.f59294d;
                int i18 = bVar.f59293c;
                C18358a.m24461b(getContext(), i17);
                C18358a.m24461b(getContext(), i18);
                sparseIntArray.get(i17);
                sparseIntArray2.get(i18);
                sparseIntArray.put(i17, i18);
                sparseIntArray2.put(i18, i17);
                this.f59175U.m24527b(i17);
                this.f59175U.m24527b(i18);
            }
        }
        if (this.f59188c0 != -1 || (c18376s = this.f59175U) == null) {
            return;
        }
        this.f59188c0 = c18376s.m24532g();
        this.f59186b0 = this.f59175U.m24532g();
        C18376s.b bVar3 = this.f59175U.f59273c;
        this.f59190d0 = bVar3 != null ? bVar3.f59293c : -1;
    }

    /* JADX INFO: renamed from: z */
    public final void m24506z() {
        C18376s.b bVar;
        C18379v c18379v;
        View viewFindViewById;
        View viewFindViewById2;
        C18376s c18376s = this.f59175U;
        if (c18376s == null) {
            return;
        }
        if (c18376s.m24526a(this.f59188c0, this)) {
            requestLayout();
            return;
        }
        int i10 = this.f59188c0;
        View view = null;
        if (i10 != -1) {
            C18376s c18376s2 = this.f59175U;
            ArrayList<C18376s.b> arrayList = c18376s2.f59274d;
            for (C18376s.b bVar2 : arrayList) {
                if (bVar2.f59303m.size() > 0) {
                    Iterator<C18376s.b.a> it = bVar2.f59303m.iterator();
                    while (it.hasNext()) {
                        int i11 = it.next().f59310b;
                        if (i11 != -1 && (viewFindViewById2 = findViewById(i11)) != null) {
                            viewFindViewById2.setOnClickListener(null);
                        }
                    }
                }
            }
            ArrayList<C18376s.b> arrayList2 = c18376s2.f59276f;
            for (C18376s.b bVar3 : arrayList2) {
                if (bVar3.f59303m.size() > 0) {
                    Iterator<C18376s.b.a> it2 = bVar3.f59303m.iterator();
                    while (it2.hasNext()) {
                        int i12 = it2.next().f59310b;
                        if (i12 != -1 && (viewFindViewById = findViewById(i12)) != null) {
                            viewFindViewById.setOnClickListener(null);
                        }
                    }
                }
            }
            for (C18376s.b bVar4 : arrayList) {
                if (bVar4.f59303m.size() > 0) {
                    Iterator<C18376s.b.a> it3 = bVar4.f59303m.iterator();
                    while (it3.hasNext()) {
                        it3.next().m24540a(this, i10, bVar4);
                    }
                }
            }
            for (C18376s.b bVar5 : arrayList2) {
                if (bVar5.f59303m.size() > 0) {
                    Iterator<C18376s.b.a> it4 = bVar5.f59303m.iterator();
                    while (it4.hasNext()) {
                        it4.next().m24540a(this, i10, bVar5);
                    }
                }
            }
        }
        if (!this.f59175U.m24539n() || (bVar = this.f59175U.f59273c) == null || (c18379v = bVar.f59302l) == null) {
            return;
        }
        int i13 = c18379v.f59321d;
        if (i13 != -1) {
            C18374q c18374q = c18379v.f59335r;
            View viewFindViewById3 = c18374q.findViewById(i13);
            if (viewFindViewById3 == null) {
                C18358a.m24461b(c18374q.getContext(), c18379v.f59321d);
            }
            view = viewFindViewById3;
        }
        if (view instanceof NestedScrollView) {
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            nestedScrollView.setOnTouchListener(new ViewOnTouchListenerC18377t());
            nestedScrollView.setOnScrollChangeListener(new C18378u());
        }
    }

    public void setTransition(C18376s.b bVar) {
        C18379v c18379v;
        C18376s c18376s = this.f59175U;
        c18376s.f59273c = bVar;
        if (bVar != null && (c18379v = bVar.f59302l) != null) {
            c18379v.m24543c(c18376s.f59286p);
        }
        setState(j.SETUP);
        int i10 = this.f59188c0;
        C18376s.b bVar2 = this.f59175U.f59273c;
        if (i10 == (bVar2 == null ? -1 : bVar2.f59293c)) {
            this.f59203l0 = 1.0f;
            this.f59202k0 = 1.0f;
            this.f59205n0 = 1.0f;
        } else {
            this.f59203l0 = 0.0f;
            this.f59202k0 = 0.0f;
            this.f59205n0 = 0.0f;
        }
        this.f59204m0 = (bVar.f59308r & 1) != 0 ? -1L : getNanoTime();
        int iM24532g = this.f59175U.m24532g();
        C18376s c18376s2 = this.f59175U;
        C18376s.b bVar3 = c18376s2.f59273c;
        int i11 = bVar3 != null ? bVar3.f59293c : -1;
        if (iM24532g == this.f59186b0 && i11 == this.f59190d0) {
            return;
        }
        this.f59186b0 = iM24532g;
        this.f59190d0 = i11;
        c18376s2.m24538m(iM24532g, i11);
        C8839c c8839cM24527b = this.f59175U.m24527b(this.f59186b0);
        C8839c c8839cM24527b2 = this.f59175U.m24527b(this.f59190d0);
        f fVar = this.f59189c1;
        fVar.m24516e(c8839cM24527b, c8839cM24527b2);
        int i12 = this.f59186b0;
        int i13 = this.f59190d0;
        fVar.f59243e = i12;
        fVar.f59244f = i13;
        fVar.m24517f();
        m24490B();
    }

    public C18374q(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f59179W = null;
        this.f59184a0 = 0.0f;
        this.f59186b0 = -1;
        this.f59188c0 = -1;
        this.f59190d0 = -1;
        this.f59192e0 = 0;
        this.f59194f0 = 0;
        this.f59196g0 = true;
        this.f59198h0 = new HashMap<>();
        this.f59200i0 = 0L;
        this.f59201j0 = 1.0f;
        this.f59202k0 = 0.0f;
        this.f59203l0 = 0.0f;
        this.f59205n0 = 0.0f;
        this.f59207p0 = false;
        this.f59209r0 = 0;
        this.f59211t0 = false;
        this.f59212u0 = new C18228b();
        this.f59213v0 = new d();
        this.f59217z0 = false;
        this.f59159E0 = false;
        this.f59160F0 = null;
        this.f59161G0 = null;
        this.f59162H0 = null;
        this.f59163I0 = 0;
        this.f59164J0 = -1L;
        this.f59165K0 = 0.0f;
        this.f59166L0 = 0;
        this.f59167M0 = 0.0f;
        this.f59168N0 = false;
        this.f59178V0 = new C3578k();
        this.f59180W0 = false;
        this.f59182Y0 = null;
        new HashMap();
        this.f59183Z0 = new Rect();
        this.f59185a1 = false;
        this.f59187b1 = j.UNDEFINED;
        this.f59189c1 = new f();
        this.f59191d1 = false;
        this.f59193e1 = new RectF();
        this.f59195f1 = null;
        this.f59197g1 = null;
        this.f59199h1 = new ArrayList<>();
        m24505y(attributeSet);
    }

    public C18374q(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f59179W = null;
        this.f59184a0 = 0.0f;
        this.f59186b0 = -1;
        this.f59188c0 = -1;
        this.f59190d0 = -1;
        this.f59192e0 = 0;
        this.f59194f0 = 0;
        this.f59196g0 = true;
        this.f59198h0 = new HashMap<>();
        this.f59200i0 = 0L;
        this.f59201j0 = 1.0f;
        this.f59202k0 = 0.0f;
        this.f59203l0 = 0.0f;
        this.f59205n0 = 0.0f;
        this.f59207p0 = false;
        this.f59209r0 = 0;
        this.f59211t0 = false;
        this.f59212u0 = new C18228b();
        this.f59213v0 = new d();
        this.f59217z0 = false;
        this.f59159E0 = false;
        this.f59160F0 = null;
        this.f59161G0 = null;
        this.f59162H0 = null;
        this.f59163I0 = 0;
        this.f59164J0 = -1L;
        this.f59165K0 = 0.0f;
        this.f59166L0 = 0;
        this.f59167M0 = 0.0f;
        this.f59168N0 = false;
        this.f59178V0 = new C3578k();
        this.f59180W0 = false;
        this.f59182Y0 = null;
        new HashMap();
        this.f59183Z0 = new Rect();
        this.f59185a1 = false;
        this.f59187b1 = j.UNDEFINED;
        this.f59189c1 = new f();
        this.f59191d1 = false;
        this.f59193e1 = new RectF();
        this.f59195f1 = null;
        this.f59197g1 = null;
        this.f59199h1 = new ArrayList<>();
        m24505y(attributeSet);
    }

    @Override // p943x2.InterfaceC24892n
    /* JADX INFO: renamed from: n */
    public final void mo7165n(View view, int i10, int i11, int i12, int i13, int i14) {
    }
}
