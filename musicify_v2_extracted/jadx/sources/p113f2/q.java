package p113f2;

import J3.B;
import J3.C1330c;
import M0.k;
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
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p048c2.l;
import p048c2.m;
import p468x2.InterfaceC6771o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class q extends ConstraintLayout implements InterfaceC6771o {

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public static boolean f57622i1;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public float f57623A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public float f57624B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public long f57625C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public float f57626D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public boolean f57627E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public ArrayList<o> f57628F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public ArrayList<o> f57629G0;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public CopyOnWriteArrayList<i> f57630H0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public int f57631I0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public long f57632J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public float f57633K0;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public int f57634L0;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    public float f57635M0;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    public boolean f57636N0;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public int f57637O0;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    public int f57638P0;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    public int f57639Q0;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    public int f57640R0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    public int f57641S0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    public int f57642T0;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public s f57643U;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    public float f57644U0;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public p f57645V;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    public final k f57646V0;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public Interpolator f57647W;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    public boolean f57648W0;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    public h f57649X0;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    public A3.i f57650Y0;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    public final Rect f57651Z0;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public float f57652a0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public boolean f57653a1;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f57654b0;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public j f57655b1;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f57656c0;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public final f f57657c1;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f57658d0;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public boolean f57659d1;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f57660e0;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public final RectF f57661e1;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f57662f0;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    public View f57663f1;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f57664g0;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public Matrix f57665g1;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final HashMap<View, n> f57666h0;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    public final ArrayList<Integer> f57667h1;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public long f57668i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public float f57669j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public float f57670k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public float f57671l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public long f57672m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public float f57673n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public boolean f57674o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public boolean f57675p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public i f57676q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f57677r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public e f57678s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public boolean f57679t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final p092e2.b f57680u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final d f57681v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public p113f2.b f57682w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public int f57683x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public int f57684y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public boolean f57685z0;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f57686a;

        public a(View view) {
            this.f57686a = view;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f57686a.setNestedScrollingEnabled(true);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            q.this.f57649X0.a();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f57688a;

        static {
            int[] iArr = new int[j.values().length];
            f57688a = iArr;
            try {
                iArr[j.UNDEFINED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f57688a[j.SETUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f57688a[j.MOVING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f57688a[j.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d extends p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f57689a = 0.0f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f57690b = 0.0f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f57691c;

        public d() {
        }

        @Override // p113f2.p
        public final float a() {
            return q.this.f57652a0;
        }

        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f10) {
            float f11 = this.f57689a;
            q qVar = q.this;
            if (f11 > 0.0f) {
                float f12 = this.f57691c;
                if (f11 / f12 < f10) {
                    f10 = f11 / f12;
                }
                qVar.f57652a0 = f11 - (f12 * f10);
                return ((f11 * f10) - (((f12 * f10) * f10) / 2.0f)) + this.f57690b;
            }
            float f13 = this.f57691c;
            if ((-f11) / f13 < f10) {
                f10 = (-f11) / f13;
            }
            qVar.f57652a0 = (f13 * f10) + f11;
            return (((f13 * f10) * f10) / 2.0f) + (f11 * f10) + this.f57690b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float[] f57693a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f57694b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float[] f57695c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Path f57696d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Paint f57697e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Paint f57698f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Paint f57699g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Paint f57700h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final Paint f57701i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final float[] f57702j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f57703k;
        public final Rect l = new Rect();

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final int f57704m = 1;

        public e() {
            Paint paint = new Paint();
            this.f57697e = paint;
            paint.setAntiAlias(true);
            paint.setColor(-21965);
            paint.setStrokeWidth(2.0f);
            Paint.Style style = Paint.Style.STROKE;
            paint.setStyle(style);
            Paint paint2 = new Paint();
            this.f57698f = paint2;
            paint2.setAntiAlias(true);
            paint2.setColor(-2067046);
            paint2.setStrokeWidth(2.0f);
            paint2.setStyle(style);
            Paint paint3 = new Paint();
            this.f57699g = paint3;
            paint3.setAntiAlias(true);
            paint3.setColor(-13391360);
            paint3.setStrokeWidth(2.0f);
            paint3.setStyle(style);
            Paint paint4 = new Paint();
            this.f57700h = paint4;
            paint4.setAntiAlias(true);
            paint4.setColor(-13391360);
            paint4.setTextSize(q.this.getContext().getResources().getDisplayMetrics().density * 12.0f);
            this.f57702j = new float[8];
            Paint paint5 = new Paint();
            this.f57701i = paint5;
            paint5.setAntiAlias(true);
            paint3.setPathEffect(new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f));
            this.f57695c = new float[100];
            this.f57694b = new int[50];
        }

        public final void a(Canvas canvas, int i10, int i11, n nVar) {
            Canvas canvas2;
            int width;
            int height;
            float f10;
            int[] iArr = this.f57694b;
            boolean z10 = false;
            int i12 = 4;
            if (i10 == 4) {
                int i13 = 0;
                boolean z11 = false;
                boolean z12 = false;
                while (i13 < this.f57703k) {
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
                    float[] fArr = this.f57693a;
                    canvas.drawLine(fArr[0], fArr[1], fArr[fArr.length - 2], fArr[fArr.length - 1], this.f57699g);
                }
                if (z12) {
                    b(canvas);
                }
            }
            if (i10 == 2) {
                float[] fArr2 = this.f57693a;
                canvas2 = canvas;
                canvas2.drawLine(fArr2[0], fArr2[1], fArr2[fArr2.length - 2], fArr2[fArr2.length - 1], this.f57699g);
            } else {
                canvas2 = canvas;
            }
            if (i10 == 3) {
                b(canvas);
            }
            canvas2.drawLines(this.f57693a, this.f57697e);
            View view = nVar.f57596b;
            if (view != null) {
                width = view.getWidth();
                height = nVar.f57596b.getHeight();
            } else {
                width = 0;
                height = 0;
            }
            int i15 = 1;
            while (i15 < i11 - 1) {
                if (i10 != i12 || iArr[i15 - 1] != 0) {
                    int i16 = i15 * 2;
                    float[] fArr3 = this.f57695c;
                    float f11 = fArr3[i16];
                    float f12 = fArr3[i16 + 1];
                    this.f57696d.reset();
                    this.f57696d.moveTo(f11, f12 + 10.0f);
                    this.f57696d.lineTo(f11 + 10.0f, f12);
                    this.f57696d.lineTo(f11, f12 - 10.0f);
                    this.f57696d.lineTo(f11 - 10.0f, f12);
                    this.f57696d.close();
                    int i17 = i15 - 1;
                    nVar.f57614u.get(i17);
                    Paint paint = this.f57701i;
                    if (i10 == i12) {
                        int i18 = iArr[i17];
                        if (i18 == 1) {
                            d(canvas2, f11 - 0.0f, f12 - 0.0f);
                        } else if (i18 == 0) {
                            c(canvas2, f11 - 0.0f, f12 - 0.0f);
                        } else {
                            if (i18 == 2) {
                                f10 = f12;
                                e(canvas2, f11 - 0.0f, f10 - 0.0f, width, height);
                            }
                            canvas2.drawPath(this.f57696d, paint);
                        }
                        f10 = f12;
                        canvas2.drawPath(this.f57696d, paint);
                    } else {
                        f10 = f12;
                    }
                    if (i10 == 2) {
                        d(canvas2, f11 - 0.0f, f10 - 0.0f);
                    }
                    if (i10 == 3) {
                        c(canvas2, f11 - 0.0f, f10 - 0.0f);
                    }
                    if (i10 == 6) {
                        e(canvas2, f11 - 0.0f, f10 - 0.0f, width, height);
                    }
                    canvas2.drawPath(this.f57696d, paint);
                }
                i15++;
                z10 = z10;
                i12 = 4;
            }
            boolean z14 = z10;
            float[] fArr4 = this.f57693a;
            if (fArr4.length > 1) {
                float f13 = fArr4[z14 ? 1 : 0];
                float f14 = fArr4[1];
                Paint paint2 = this.f57698f;
                canvas2.drawCircle(f13, f14, 8.0f, paint2);
                float[] fArr5 = this.f57693a;
                canvas2.drawCircle(fArr5[fArr5.length - 2], fArr5[fArr5.length - 1], 8.0f, paint2);
            }
        }

        public final void b(Canvas canvas) {
            float[] fArr = this.f57693a;
            float f10 = fArr[0];
            float f11 = fArr[1];
            float f12 = fArr[fArr.length - 2];
            float f13 = fArr[fArr.length - 1];
            float fMin = Math.min(f10, f12);
            float fMax = Math.max(f11, f13);
            float fMax2 = Math.max(f10, f12);
            float fMax3 = Math.max(f11, f13);
            Paint paint = this.f57699g;
            canvas.drawLine(fMin, fMax, fMax2, fMax3, paint);
            canvas.drawLine(Math.min(f10, f12), Math.min(f11, f13), Math.min(f10, f12), Math.max(f11, f13), paint);
        }

        public final void c(Canvas canvas, float f10, float f11) {
            float[] fArr = this.f57693a;
            float f12 = fArr[0];
            float f13 = fArr[1];
            float f14 = fArr[fArr.length - 2];
            float f15 = fArr[fArr.length - 1];
            float fMin = Math.min(f12, f14);
            float fMax = Math.max(f13, f15);
            float fMin2 = f10 - Math.min(f12, f14);
            float fMax2 = Math.max(f13, f15) - f11;
            String str = "" + (((int) (((double) ((fMin2 * 100.0f) / Math.abs(f14 - f12))) + 0.5d)) / 100.0f);
            Paint paint = this.f57700h;
            paint.getTextBounds(str, 0, str.length(), this.l);
            Rect rect = this.l;
            canvas.drawText(str, ((fMin2 / 2.0f) - (rect.width() / 2)) + fMin, f11 - 20.0f, paint);
            float fMin3 = Math.min(f12, f14);
            Paint paint2 = this.f57699g;
            canvas.drawLine(f10, f11, fMin3, f11, paint2);
            String str2 = "" + (((int) (((double) ((fMax2 * 100.0f) / Math.abs(f15 - f13))) + 0.5d)) / 100.0f);
            paint.getTextBounds(str2, 0, str2.length(), this.l);
            canvas.drawText(str2, f10 + 5.0f, fMax - ((fMax2 / 2.0f) - (rect.height() / 2)), paint);
            canvas.drawLine(f10, f11, f10, Math.max(f13, f15), paint2);
        }

        public final void d(Canvas canvas, float f10, float f11) {
            float[] fArr = this.f57693a;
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
            Paint paint = this.f57700h;
            paint.getTextBounds(str, 0, str.length(), this.l);
            canvas.drawTextOnPath(str, path, (fHypot2 / 2.0f) - (this.l.width() / 2), -20.0f, paint);
            canvas.drawLine(f10, f11, f19, f20, this.f57699g);
        }

        public final void e(Canvas canvas, float f10, float f11, int i10, int i11) {
            StringBuilder sb2 = new StringBuilder("");
            q qVar = q.this;
            sb2.append(((int) (((double) (((f10 - (i10 / 2)) * 100.0f) / (qVar.getWidth() - i10))) + 0.5d)) / 100.0f);
            String string = sb2.toString();
            Paint paint = this.f57700h;
            paint.getTextBounds(string, 0, string.length(), this.l);
            Rect rect = this.l;
            canvas.drawText(string, ((f10 / 2.0f) - (rect.width() / 2)) + 0.0f, f11 - 20.0f, paint);
            float fMin = Math.min(0.0f, 1.0f);
            Paint paint2 = this.f57699g;
            canvas.drawLine(f10, f11, fMin, f11, paint2);
            String str = "" + (((int) (((double) (((f11 - (i11 / 2)) * 100.0f) / (qVar.getHeight() - i11))) + 0.5d)) / 100.0f);
            paint.getTextBounds(str, 0, str.length(), this.l);
            canvas.drawText(str, f10 + 5.0f, 0.0f - ((f11 / 2.0f) - (rect.height() / 2)), paint);
            canvas.drawLine(f10, f11, f10, Math.max(0.0f, 1.0f), paint2);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p048c2.f f57706a = new p048c2.f();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public p048c2.f f57707b = new p048c2.f();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public androidx.constraintlayout.widget.c f57708c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public androidx.constraintlayout.widget.c f57709d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f57710e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f57711f;

        public f() {
        }

        public static void c(p048c2.f fVar, p048c2.f fVar2) {
            p048c2.e jVar;
            ArrayList<p048c2.e> arrayList = fVar.f36557v0;
            HashMap<p048c2.e, p048c2.e> map = new HashMap<>();
            map.put(fVar, fVar2);
            fVar2.f36557v0.clear();
            fVar2.k(fVar, map);
            for (p048c2.e eVar : arrayList) {
                if (eVar instanceof p048c2.a) {
                    jVar = new p048c2.a();
                } else if (eVar instanceof p048c2.h) {
                    jVar = new p048c2.h();
                } else if (eVar instanceof p048c2.g) {
                    jVar = new p048c2.g();
                } else if (eVar instanceof l) {
                    jVar = new l();
                } else {
                    jVar = eVar instanceof p048c2.i ? new p048c2.j() : new p048c2.e();
                }
                fVar2.a(jVar);
                map.put(eVar, jVar);
            }
            for (p048c2.e eVar2 : arrayList) {
                map.get(eVar2).k(eVar2, map);
            }
        }

        public static p048c2.e d(p048c2.f fVar, View view) {
            if (fVar.f36444i0 == view) {
                return fVar;
            }
            ArrayList<p048c2.e> arrayList = fVar.f36557v0;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                p048c2.e eVar = arrayList.get(i10);
                if (eVar.f36444i0 == view) {
                    return eVar;
                }
            }
            return null;
        }

        public final void a() {
            int[] iArr;
            Interpolator interpolatorLoadInterpolator;
            q qVar = q.this;
            int childCount = qVar.getChildCount();
            qVar.f57666h0.clear();
            SparseArray sparseArray = new SparseArray();
            int[] iArr2 = new int[childCount];
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = qVar.getChildAt(i10);
                n nVar = new n(childAt);
                int id2 = childAt.getId();
                iArr2[i10] = id2;
                sparseArray.put(id2, nVar);
                qVar.f57666h0.put(childAt, nVar);
            }
            int i11 = 0;
            while (i11 < childCount) {
                View childAt2 = qVar.getChildAt(i11);
                n nVar2 = qVar.f57666h0.get(childAt2);
                if (nVar2 == null) {
                    iArr = iArr2;
                } else {
                    androidx.constraintlayout.widget.c cVar = this.f57708c;
                    l lVar = nVar2.f57602h;
                    r rVar = nVar2.f57600f;
                    if (cVar != null) {
                        p048c2.e eVarD = d(this.f57706a, childAt2);
                        if (eVarD != null) {
                            Rect rectQ = q.q(qVar, eVarD);
                            androidx.constraintlayout.widget.c cVar2 = this.f57708c;
                            int width = qVar.getWidth();
                            int height = qVar.getHeight();
                            int i12 = cVar2.f30295c;
                            if (i12 != 0) {
                                n.f(rectQ, nVar2.f57595a, i12, width, height);
                            }
                            rVar.f57727c = 0.0f;
                            rVar.f57728d = 0.0f;
                            nVar2.e(rVar);
                            iArr = iArr2;
                            rVar.n(rectQ.left, rectQ.top, rectQ.width(), rectQ.height());
                            androidx.constraintlayout.widget.c.a aVarI = cVar2.i(nVar2.f57597c);
                            rVar.a(aVarI);
                            androidx.constraintlayout.widget.c.C0352c c0352c = aVarI.f30302d;
                            nVar2.l = c0352c.f30392g;
                            lVar.n(rectQ, cVar2, i12, nVar2.f57597c);
                            nVar2.f57589C = aVarI.f30304f.f30412i;
                            nVar2.f57591E = c0352c.f30395j;
                            nVar2.f57592F = c0352c.f30394i;
                            Context context = nVar2.f57596b.getContext();
                            int i13 = c0352c.l;
                            String str = c0352c.f30396k;
                            int i14 = c0352c.f30397m;
                            if (i13 == -2) {
                                interpolatorLoadInterpolator = AnimationUtils.loadInterpolator(context, i14);
                            } else if (i13 == -1) {
                                interpolatorLoadInterpolator = new m(X1.c.c(str));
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
                            nVar2.f57593G = interpolatorLoadInterpolator;
                        } else {
                            iArr = iArr2;
                            if (qVar.f57677r0 != 0) {
                                p113f2.a.a();
                                p113f2.a.c(childAt2);
                                childAt2.getClass();
                            }
                        }
                    } else {
                        iArr = iArr2;
                    }
                    if (this.f57709d != null) {
                        p048c2.e eVarD2 = d(this.f57707b, childAt2);
                        if (eVarD2 != null) {
                            Rect rectQ2 = q.q(qVar, eVarD2);
                            androidx.constraintlayout.widget.c cVar3 = this.f57709d;
                            int width2 = qVar.getWidth();
                            int height2 = qVar.getHeight();
                            int i15 = cVar3.f30295c;
                            if (i15 != 0) {
                                n.f(rectQ2, nVar2.f57595a, i15, width2, height2);
                                rectQ2 = nVar2.f57595a;
                            }
                            r rVar2 = nVar2.f57601g;
                            rVar2.f57727c = 1.0f;
                            rVar2.f57728d = 1.0f;
                            nVar2.e(rVar2);
                            rVar2.n(rectQ2.left, rectQ2.top, rectQ2.width(), rectQ2.height());
                            rVar2.a(cVar3.i(nVar2.f57597c));
                            nVar2.f57603i.n(rectQ2, cVar3, i15, nVar2.f57597c);
                        } else if (qVar.f57677r0 != 0) {
                            p113f2.a.a();
                            p113f2.a.c(childAt2);
                            childAt2.getClass();
                        }
                    }
                }
                i11++;
                iArr2 = iArr;
            }
            int[] iArr3 = iArr2;
            for (int i16 = 0; i16 < childCount; i16++) {
                n nVar3 = (n) sparseArray.get(iArr3[i16]);
                int i17 = nVar3.f57600f.l;
                if (i17 != -1) {
                    n nVar4 = (n) sparseArray.get(i17);
                    nVar3.f57600f.p(nVar4, nVar4.f57600f);
                    nVar3.f57601g.p(nVar4, nVar4.f57601g);
                }
            }
        }

        public final void b(int i10, int i11) {
            q qVar = q.this;
            int optimizationLevel = qVar.getOptimizationLevel();
            if (qVar.f57656c0 == qVar.getStartState()) {
                p048c2.f fVar = this.f57707b;
                androidx.constraintlayout.widget.c cVar = this.f57709d;
                qVar.l(fVar, optimizationLevel, (cVar == null || cVar.f30295c == 0) ? i10 : i11, (cVar == null || cVar.f30295c == 0) ? i11 : i10);
                androidx.constraintlayout.widget.c cVar2 = this.f57708c;
                if (cVar2 != null) {
                    p048c2.f fVar2 = this.f57706a;
                    int i12 = cVar2.f30295c;
                    int i13 = i12 == 0 ? i10 : i11;
                    if (i12 == 0) {
                        i10 = i11;
                    }
                    qVar.l(fVar2, optimizationLevel, i13, i10);
                    return;
                }
                return;
            }
            androidx.constraintlayout.widget.c cVar3 = this.f57708c;
            if (cVar3 != null) {
                p048c2.f fVar3 = this.f57706a;
                int i14 = cVar3.f30295c;
                qVar.l(fVar3, optimizationLevel, i14 == 0 ? i10 : i11, i14 == 0 ? i11 : i10);
            }
            p048c2.f fVar4 = this.f57707b;
            androidx.constraintlayout.widget.c cVar4 = this.f57709d;
            int i15 = (cVar4 == null || cVar4.f30295c == 0) ? i10 : i11;
            if (cVar4 == null || cVar4.f30295c == 0) {
                i10 = i11;
            }
            qVar.l(fVar4, optimizationLevel, i15, i10);
        }

        public final void e(androidx.constraintlayout.widget.c cVar, androidx.constraintlayout.widget.c cVar2) {
            this.f57708c = cVar;
            this.f57709d = cVar2;
            this.f57706a = new p048c2.f();
            p048c2.f fVar = new p048c2.f();
            this.f57707b = fVar;
            p048c2.f fVar2 = this.f57706a;
            boolean z10 = q.f57622i1;
            q qVar = q.this;
            p048c2.f fVar3 = qVar.f30185c;
            p070d2.b.InterfaceC0658b interfaceC0658b = fVar3.f36493z0;
            fVar2.f36493z0 = interfaceC0658b;
            fVar2.f36491x0.f56531f = interfaceC0658b;
            p070d2.b.InterfaceC0658b interfaceC0658b2 = fVar3.f36493z0;
            fVar.f36493z0 = interfaceC0658b2;
            fVar.f36491x0.f56531f = interfaceC0658b2;
            fVar2.f36557v0.clear();
            this.f57707b.f36557v0.clear();
            c(qVar.f30185c, this.f57706a);
            c(qVar.f30185c, this.f57707b);
            if (qVar.f57671l0 > 0.5d) {
                if (cVar != null) {
                    g(this.f57706a, cVar);
                }
                g(this.f57707b, cVar2);
            } else {
                g(this.f57707b, cVar2);
                if (cVar != null) {
                    g(this.f57706a, cVar);
                }
            }
            this.f57706a.f36473A0 = qVar.f();
            p048c2.f fVar4 = this.f57706a;
            fVar4.f36490w0.c(fVar4);
            this.f57707b.f36473A0 = qVar.f();
            p048c2.f fVar5 = this.f57707b;
            fVar5.f36490w0.c(fVar5);
            ViewGroup.LayoutParams layoutParams = qVar.getLayoutParams();
            if (layoutParams != null) {
                if (layoutParams.width == -2) {
                    p048c2.f fVar6 = this.f57706a;
                    c2.e.b bVar = c2.e.b.WRAP_CONTENT;
                    fVar6.S(bVar);
                    this.f57707b.S(bVar);
                }
                if (layoutParams.height == -2) {
                    p048c2.f fVar7 = this.f57706a;
                    c2.e.b bVar2 = c2.e.b.WRAP_CONTENT;
                    fVar7.U(bVar2);
                    this.f57707b.U(bVar2);
                }
            }
        }

        public final void f() {
            HashMap<View, n> map;
            q qVar = q.this;
            int i10 = qVar.f57660e0;
            int i11 = qVar.f57662f0;
            int mode = View.MeasureSpec.getMode(i10);
            int mode2 = View.MeasureSpec.getMode(i11);
            qVar.f57641S0 = mode;
            qVar.f57642T0 = mode2;
            qVar.getOptimizationLevel();
            b(i10, i11);
            int i12 = 0;
            if (!(qVar.getParent() instanceof q) || mode != 1073741824 || mode2 != 1073741824) {
                b(i10, i11);
                qVar.f57637O0 = this.f57706a.v();
                qVar.f57638P0 = this.f57706a.p();
                qVar.f57639Q0 = this.f57707b.v();
                int iP = this.f57707b.p();
                qVar.f57640R0 = iP;
                qVar.f57636N0 = (qVar.f57637O0 == qVar.f57639Q0 && qVar.f57638P0 == iP) ? false : true;
            }
            int i13 = qVar.f57637O0;
            int i14 = qVar.f57638P0;
            int i15 = qVar.f57641S0;
            if (i15 == Integer.MIN_VALUE || i15 == 0) {
                i13 = (int) ((qVar.f57644U0 * (qVar.f57639Q0 - i13)) + i13);
            }
            int i16 = qVar.f57642T0;
            if (i16 == Integer.MIN_VALUE || i16 == 0) {
                i14 = (int) ((qVar.f57644U0 * (qVar.f57640R0 - i14)) + i14);
            }
            p048c2.f fVar = this.f57706a;
            qVar.h(i10, i11, i13, i14, fVar.f36482J0 || this.f57707b.f36482J0, fVar.f36483K0 || this.f57707b.f36483K0);
            int childCount = qVar.getChildCount();
            qVar.f57657c1.a();
            qVar.f57675p0 = true;
            SparseArray sparseArray = new SparseArray();
            int i17 = 0;
            while (true) {
                map = qVar.f57666h0;
                if (i17 >= childCount) {
                    break;
                }
                View childAt = qVar.getChildAt(i17);
                sparseArray.put(childAt.getId(), map.get(childAt));
                i17++;
            }
            int width = qVar.getWidth();
            int height = qVar.getHeight();
            s.b bVar = qVar.f57643U.f57739c;
            int i18 = bVar != null ? bVar.f57770p : -1;
            if (i18 != -1) {
                for (int i19 = 0; i19 < childCount; i19++) {
                    n nVar = map.get(qVar.getChildAt(i19));
                    if (nVar != null) {
                        nVar.f57588B = i18;
                    }
                }
            }
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            int[] iArr = new int[map.size()];
            int i20 = 0;
            for (int i21 = 0; i21 < childCount; i21++) {
                n nVar2 = map.get(qVar.getChildAt(i21));
                int i22 = nVar2.f57600f.l;
                if (i22 != -1) {
                    sparseBooleanArray.put(i22, true);
                    iArr[i20] = nVar2.f57600f.l;
                    i20++;
                }
            }
            for (int i23 = 0; i23 < i20; i23++) {
                n nVar3 = map.get(qVar.findViewById(iArr[i23]));
                if (nVar3 != null) {
                    qVar.f57643U.e(nVar3);
                    qVar.getNanoTime();
                    nVar3.g(width, height);
                }
            }
            for (int i24 = 0; i24 < childCount; i24++) {
                View childAt2 = qVar.getChildAt(i24);
                n nVar4 = map.get(childAt2);
                if (!sparseBooleanArray.get(childAt2.getId()) && nVar4 != null) {
                    qVar.f57643U.e(nVar4);
                    qVar.getNanoTime();
                    nVar4.g(width, height);
                }
            }
            s.b bVar2 = qVar.f57643U.f57739c;
            float f10 = bVar2 != null ? bVar2.f57764i : 0.0f;
            if (f10 != 0.0f) {
                boolean z10 = ((double) f10) < 0.0d;
                float fAbs = Math.abs(f10);
                float fMax = -3.4028235E38f;
                float fMin = Float.MAX_VALUE;
                float fMax2 = -3.4028235E38f;
                float fMin2 = Float.MAX_VALUE;
                for (int i25 = 0; i25 < childCount; i25++) {
                    n nVar5 = map.get(qVar.getChildAt(i25));
                    if (!Float.isNaN(nVar5.l)) {
                        for (int i26 = 0; i26 < childCount; i26++) {
                            n nVar6 = map.get(qVar.getChildAt(i26));
                            if (!Float.isNaN(nVar6.l)) {
                                fMin = Math.min(fMin, nVar6.l);
                                fMax = Math.max(fMax, nVar6.l);
                            }
                        }
                        while (i12 < childCount) {
                            n nVar7 = map.get(qVar.getChildAt(i12));
                            if (!Float.isNaN(nVar7.l)) {
                                nVar7.f57607n = 1.0f / (1.0f - fAbs);
                                if (z10) {
                                    nVar7.f57606m = fAbs - (((fMax - nVar7.l) / (fMax - fMin)) * fAbs);
                                } else {
                                    nVar7.f57606m = fAbs - (((nVar7.l - fMin) * fAbs) / (fMax - fMin));
                                }
                            }
                            i12++;
                        }
                        return;
                    }
                    r rVar = nVar5.f57601g;
                    float f11 = rVar.f57729e;
                    float f12 = rVar.f57730f;
                    float f13 = z10 ? f12 - f11 : f12 + f11;
                    fMin2 = Math.min(fMin2, f13);
                    fMax2 = Math.max(fMax2, f13);
                }
                while (i12 < childCount) {
                    n nVar8 = map.get(qVar.getChildAt(i12));
                    r rVar2 = nVar8.f57601g;
                    float f14 = rVar2.f57729e;
                    float f15 = rVar2.f57730f;
                    float f16 = z10 ? f15 - f14 : f15 + f14;
                    nVar8.f57607n = 1.0f / (1.0f - fAbs);
                    nVar8.f57606m = fAbs - (((f16 - fMin2) * fAbs) / (fMax2 - fMin2));
                    i12++;
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void g(p048c2.f fVar, androidx.constraintlayout.widget.c cVar) {
            androidx.constraintlayout.widget.c.a aVar;
            androidx.constraintlayout.widget.c.a aVar2;
            SparseArray<p048c2.e> sparseArray = new SparseArray<>();
            androidx.constraintlayout.widget.d.a aVar3 = new androidx.constraintlayout.widget.d.a();
            sparseArray.clear();
            sparseArray.put(0, fVar);
            q qVar = q.this;
            sparseArray.put(qVar.getId(), fVar);
            if (cVar != null && cVar.f30295c != 0) {
                p048c2.f fVar2 = this.f57707b;
                int optimizationLevel = qVar.getOptimizationLevel();
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(qVar.getHeight(), C.BUFFER_FLAG_ENCRYPTED);
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(qVar.getWidth(), C.BUFFER_FLAG_ENCRYPTED);
                boolean z10 = q.f57622i1;
                qVar.l(fVar2, optimizationLevel, iMakeMeasureSpec, iMakeMeasureSpec2);
            }
            for (p048c2.e eVar : fVar.f36557v0) {
                eVar.f36448k0 = true;
                sparseArray.put(((View) eVar.f36444i0).getId(), eVar);
            }
            for (p048c2.e eVar2 : fVar.f36557v0) {
                View view = (View) eVar2.f36444i0;
                int id2 = view.getId();
                HashMap<Integer, androidx.constraintlayout.widget.c.a> map = cVar.f30298f;
                if (map.containsKey(Integer.valueOf(id2)) && (aVar2 = map.get(Integer.valueOf(id2))) != null) {
                    aVar2.a(aVar3);
                }
                eVar2.W(cVar.i(view.getId()).f30303e.f30349c);
                eVar2.R(cVar.i(view.getId()).f30303e.f30351d);
                if (view instanceof androidx.constraintlayout.widget.b) {
                    androidx.constraintlayout.widget.b bVar = (androidx.constraintlayout.widget.b) view;
                    int id3 = bVar.getId();
                    HashMap<Integer, androidx.constraintlayout.widget.c.a> map2 = cVar.f30298f;
                    if (map2.containsKey(Integer.valueOf(id3)) && (aVar = map2.get(Integer.valueOf(id3))) != null && (eVar2 instanceof p048c2.j)) {
                        bVar.i(aVar, (p048c2.j) eVar2, aVar3, sparseArray);
                    }
                    if (view instanceof Barrier) {
                        ((Barrier) view).k();
                    }
                }
                aVar3.resolveLayoutDirection(qVar.getLayoutDirection());
                boolean z11 = q.f57622i1;
                qVar.b(false, view, eVar2, aVar3, sparseArray);
                if (cVar.i(view.getId()).f30301c.f30400c == 1) {
                    eVar2.f36446j0 = view.getVisibility();
                } else {
                    eVar2.f36446j0 = cVar.i(view.getId()).f30301c.f30399b;
                }
            }
            for (p048c2.e eVar3 : fVar.f36557v0) {
                if (eVar3 instanceof m) {
                    androidx.constraintlayout.widget.b bVar2 = (androidx.constraintlayout.widget.b) eVar3.f36444i0;
                    p048c2.i iVar = (p048c2.i) eVar3;
                    bVar2.getClass();
                    iVar.b();
                    for (int i10 = 0; i10 < bVar2.f30283b; i10++) {
                        iVar.a(sparseArray.get(bVar2.f30282a[i10]));
                    }
                    m mVar = (m) iVar;
                    for (int i11 = 0; i11 < mVar.f36544w0; i11++) {
                        p048c2.e eVar4 = mVar.f36543v0[i11];
                        if (eVar4 != null) {
                            eVar4.f36408H = true;
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final g f57713b = new g();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public VelocityTracker f57714a;
    }

    /* JADX INFO: compiled from: MusicApp */
    public class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f57715a = Float.NaN;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f57716b = Float.NaN;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f57717c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f57718d = -1;

        public h() {
        }

        public final void a() {
            int i10 = this.f57717c;
            q qVar = q.this;
            if (i10 != -1 || this.f57718d != -1) {
                if (i10 == -1) {
                    qVar.G(this.f57718d);
                } else {
                    int i11 = this.f57718d;
                    if (i11 == -1) {
                        qVar.D(i10);
                    } else {
                        qVar.E(i10, i11);
                    }
                }
                qVar.setState(j.SETUP);
            }
            if (Float.isNaN(this.f57716b)) {
                if (Float.isNaN(this.f57715a)) {
                    return;
                }
                qVar.setProgress(this.f57715a);
            } else {
                qVar.C(this.f57715a, this.f57716b);
                this.f57715a = Float.NaN;
                this.f57716b = Float.NaN;
                this.f57717c = -1;
                this.f57718d = -1;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface i {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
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

    public q(Context context) {
        super(context);
        this.f57647W = null;
        this.f57652a0 = 0.0f;
        this.f57654b0 = -1;
        this.f57656c0 = -1;
        this.f57658d0 = -1;
        this.f57660e0 = 0;
        this.f57662f0 = 0;
        this.f57664g0 = true;
        this.f57666h0 = new HashMap<>();
        this.f57668i0 = 0L;
        this.f57669j0 = 1.0f;
        this.f57670k0 = 0.0f;
        this.f57671l0 = 0.0f;
        this.f57673n0 = 0.0f;
        this.f57675p0 = false;
        this.f57677r0 = 0;
        this.f57679t0 = false;
        this.f57680u0 = new p092e2.b();
        this.f57681v0 = new d();
        this.f57685z0 = false;
        this.f57627E0 = false;
        this.f57628F0 = null;
        this.f57629G0 = null;
        this.f57630H0 = null;
        this.f57631I0 = 0;
        this.f57632J0 = -1L;
        this.f57633K0 = 0.0f;
        this.f57634L0 = 0;
        this.f57635M0 = 0.0f;
        this.f57636N0 = false;
        this.f57646V0 = new k();
        this.f57648W0 = false;
        this.f57650Y0 = null;
        new HashMap();
        this.f57651Z0 = new Rect();
        this.f57653a1 = false;
        this.f57655b1 = j.UNDEFINED;
        this.f57657c1 = new f();
        this.f57659d1 = false;
        this.f57661e1 = new RectF();
        this.f57663f1 = null;
        this.f57665g1 = null;
        this.f57667h1 = new ArrayList<>();
        y(null);
    }

    public static Rect q(q qVar, p048c2.e eVar) {
        int iX = eVar.x();
        Rect rect = qVar.f57651Z0;
        rect.top = iX;
        rect.left = eVar.w();
        rect.right = eVar.v() + rect.left;
        rect.bottom = eVar.p() + rect.top;
        return rect;
    }

    public final void A() {
        CopyOnWriteArrayList<i> copyOnWriteArrayList;
        if (this.f57676q0 == null && ((copyOnWriteArrayList = this.f57630H0) == null || copyOnWriteArrayList.isEmpty())) {
            return;
        }
        ArrayList<Integer> arrayList = this.f57667h1;
        for (Integer num : arrayList) {
            if (this.f57676q0 != null) {
                num.getClass();
            }
            CopyOnWriteArrayList<i> copyOnWriteArrayList2 = this.f57630H0;
            if (copyOnWriteArrayList2 != null) {
                for (i iVar : copyOnWriteArrayList2) {
                    num.getClass();
                    iVar.getClass();
                }
            }
        }
        arrayList.clear();
    }

    public final void B() {
        this.f57657c1.f();
        invalidate();
    }

    public final void C(float f10, float f11) {
        if (!super.isAttachedToWindow()) {
            if (this.f57649X0 == null) {
                this.f57649X0 = new h();
            }
            h hVar = this.f57649X0;
            hVar.f57715a = f10;
            hVar.f57716b = f11;
            return;
        }
        setProgress(f10);
        setState(j.MOVING);
        this.f57652a0 = f11;
        if (f11 != 0.0f) {
            r(f11 > 0.0f ? 1.0f : 0.0f);
        } else {
            if (f10 == 0.0f || f10 == 1.0f) {
                return;
            }
            r(f10 > 0.5f ? 1.0f : 0.0f);
        }
    }

    public final void D(int i10) {
        setState(j.SETUP);
        this.f57656c0 = i10;
        this.f57654b0 = -1;
        this.f57658d0 = -1;
        p134g2.a aVar = this.l;
        if (aVar == null) {
            s sVar = this.f57643U;
            if (sVar != null) {
                sVar.b(i10).b(this);
                return;
            }
            return;
        }
        float f10 = -1;
        int i11 = aVar.f58492b;
        SparseArray<p134g2.a.C0690a> sparseArray = aVar.f58494d;
        int i12 = 0;
        ConstraintLayout constraintLayout = aVar.f58491a;
        if (i11 != i10) {
            aVar.f58492b = i10;
            p134g2.a.C0690a c0690a = sparseArray.get(i10);
            while (true) {
                ArrayList<g2.a.b> arrayList = c0690a.f58497b;
                if (i12 >= arrayList.size()) {
                    i12 = -1;
                    break;
                } else if (arrayList.get(i12).a(f10, f10)) {
                    break;
                } else {
                    i12++;
                }
            }
            ArrayList<g2.a.b> arrayList2 = c0690a.f58497b;
            androidx.constraintlayout.widget.c cVar = i12 == -1 ? c0690a.f58499d : arrayList2.get(i12).f58505f;
            if (i12 != -1) {
                int i13 = arrayList2.get(i12).f58504e;
            }
            if (cVar == null) {
                return;
            }
            aVar.f58493c = i12;
            cVar.b(constraintLayout);
            return;
        }
        p134g2.a.C0690a c0690aValueAt = i10 == -1 ? sparseArray.valueAt(0) : sparseArray.get(i11);
        int i14 = aVar.f58493c;
        if (i14 == -1 || !c0690aValueAt.f58497b.get(i14).a(f10, f10)) {
            while (true) {
                ArrayList<g2.a.b> arrayList3 = c0690aValueAt.f58497b;
                if (i12 >= arrayList3.size()) {
                    i12 = -1;
                    break;
                } else if (arrayList3.get(i12).a(f10, f10)) {
                    break;
                } else {
                    i12++;
                }
            }
            if (aVar.f58493c == i12) {
                return;
            }
            ArrayList<g2.a.b> arrayList4 = c0690aValueAt.f58497b;
            androidx.constraintlayout.widget.c cVar2 = i12 == -1 ? null : arrayList4.get(i12).f58505f;
            if (i12 != -1) {
                int i15 = arrayList4.get(i12).f58504e;
            }
            if (cVar2 == null) {
                return;
            }
            aVar.f58493c = i12;
            cVar2.b(constraintLayout);
        }
    }

    public final void E(int i10, int i11) {
        if (!super.isAttachedToWindow()) {
            if (this.f57649X0 == null) {
                this.f57649X0 = new h();
            }
            h hVar = this.f57649X0;
            hVar.f57717c = i10;
            hVar.f57718d = i11;
            return;
        }
        s sVar = this.f57643U;
        if (sVar != null) {
            this.f57654b0 = i10;
            this.f57658d0 = i11;
            sVar.m(i10, i11);
            this.f57657c1.e(this.f57643U.b(i10), this.f57643U.b(i11));
            B();
            this.f57671l0 = 0.0f;
            r(0.0f);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0076  */
    /* JADX WARN: Code duplicated, block: B:31:0x0088  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a0  */
    public final void F(float f10, float f11, int i10) {
        float f12;
        v vVar;
        v vVar2;
        v vVar3;
        v vVar4;
        v vVar5;
        v vVar6;
        v vVar7;
        s.b bVar;
        float f13;
        v vVar8;
        float f14 = f10;
        if (this.f57643U == null || this.f57671l0 == f14) {
            return;
        }
        this.f57679t0 = true;
        this.f57668i0 = getNanoTime();
        s sVar = this.f57643U;
        s.b bVar2 = sVar.f57739c;
        float f15 = (bVar2 != null ? bVar2.f57763h : sVar.f57746j) / 1000.0f;
        this.f57669j0 = f15;
        this.f57673n0 = f14;
        this.f57675p0 = true;
        p092e2.b bVar3 = this.f57680u0;
        float f16 = 0.0f;
        if (i10 != 0 && i10 != 1 && i10 != 2) {
            d dVar = this.f57681v0;
            f12 = 1.0f;
            if (i10 == 4) {
                float f17 = this.f57671l0;
                float f18 = sVar.f();
                dVar.f57689a = f11;
                dVar.f57690b = f17;
                dVar.f57691c = f18;
                this.f57645V = dVar;
            } else if (i10 == 5) {
                float f19 = this.f57671l0;
                float f20 = sVar.f();
                if (f11 > 0.0f) {
                    float f21 = f11 / f20;
                    if (((f11 * f21) - (((f20 * f21) * f21) / 2.0f)) + f19 > 1.0f) {
                        float f22 = this.f57671l0;
                        float f23 = this.f57643U.f();
                        dVar.f57689a = f11;
                        dVar.f57690b = f22;
                        dVar.f57691c = f23;
                        this.f57645V = dVar;
                    } else {
                        float f24 = this.f57671l0;
                        float f25 = this.f57669j0;
                        float f26 = this.f57643U.f();
                        bVar = this.f57643U.f57739c;
                        if (bVar != null || (vVar8 = bVar.l) == null) {
                            f13 = 0.0f;
                        } else {
                            f13 = vVar8.f57799s;
                        }
                        this.f57680u0.b(f24, f14, f11, f25, f26, f13);
                        this.f57652a0 = 0.0f;
                        int i11 = this.f57656c0;
                        this.f57673n0 = f14;
                        this.f57656c0 = i11;
                        this.f57645V = bVar3;
                    }
                } else {
                    float f27 = (-f11) / f20;
                    if ((((f20 * f27) * f27) / 2.0f) + (f11 * f27) + f19 < 0.0f) {
                        float f28 = this.f57671l0;
                        float f29 = this.f57643U.f();
                        dVar.f57689a = f11;
                        dVar.f57690b = f28;
                        dVar.f57691c = f29;
                        this.f57645V = dVar;
                    } else {
                        float f210 = this.f57671l0;
                        float f211 = this.f57669j0;
                        float f212 = this.f57643U.f();
                        bVar = this.f57643U.f57739c;
                        if (bVar != null) {
                            f13 = 0.0f;
                        } else {
                            f13 = 0.0f;
                        }
                        this.f57680u0.b(f210, f14, f11, f211, f212, f13);
                        this.f57652a0 = 0.0f;
                        int i12 = this.f57656c0;
                        this.f57673n0 = f14;
                        this.f57656c0 = i12;
                        this.f57645V = bVar3;
                    }
                }
            } else if (i10 == 6 || i10 == 7) {
            }
            this.f57674o0 = false;
            this.f57668i0 = getNanoTime();
            invalidate();
        }
        f12 = 1.0f;
        if (i10 == 1 || i10 == 7) {
            f14 = 0.0f;
        } else if (i10 == 2 || i10 == 6) {
            f14 = f12;
        }
        if (((bVar2 == null || (vVar7 = bVar2.l) == null) ? 0 : vVar7.f57781D) == 0) {
            float f30 = this.f57671l0;
            float f31 = sVar.f();
            s.b bVar4 = this.f57643U.f57739c;
            if (bVar4 != null && (vVar6 = bVar4.l) != null) {
                f16 = vVar6.f57799s;
            }
            this.f57680u0.b(f30, f14, f11, f15, f31, f16);
        } else {
            float f32 = this.f57671l0;
            float f33 = (bVar2 == null || (vVar5 = bVar2.l) == null) ? 0.0f : vVar5.f57805z;
            float f34 = (bVar2 == null || (vVar4 = bVar2.l) == null) ? 0.0f : vVar4.f57778A;
            float f35 = (bVar2 == null || (vVar3 = bVar2.l) == null) ? 0.0f : vVar3.f57804y;
            float f36 = (bVar2 == null || (vVar2 = bVar2.l) == null) ? 0.0f : vVar2.f57779B;
            int i13 = (bVar2 == null || (vVar = bVar2.l) == null) ? 0 : vVar.f57780C;
            if (bVar3.f57082b == null) {
                X1.k kVar = new X1.k();
                kVar.f25454a = 0.5d;
                kVar.f25462i = 0;
                bVar3.f57082b = kVar;
            }
            X1.k kVar2 = bVar3.f57082b;
            bVar3.f57083c = kVar2;
            kVar2.f25456c = f14;
            kVar2.f25454a = f35;
            kVar2.f25458e = f32;
            kVar2.f25455b = f34;
            kVar2.f25460g = f33;
            kVar2.f25461h = f36;
            kVar2.f25462i = i13;
            kVar2.f25457d = 0.0f;
        }
        int i14 = this.f57656c0;
        this.f57673n0 = f14;
        this.f57656c0 = i14;
        this.f57645V = bVar3;
        this.f57674o0 = false;
        this.f57668i0 = getNanoTime();
        invalidate();
    }

    public final void G(int i10) {
        p134g2.f fVar;
        if (!super.isAttachedToWindow()) {
            if (this.f57649X0 == null) {
                this.f57649X0 = new h();
            }
            this.f57649X0.f57718d = i10;
            return;
        }
        s sVar = this.f57643U;
        if (sVar != null && (fVar = sVar.f57738b) != null) {
            int i11 = this.f57656c0;
            float f10 = -1;
            g2.f.a aVar = fVar.f58532b.get(i10);
            if (aVar != null) {
                ArrayList<g2.f.b> arrayList = aVar.f58534b;
                int i12 = aVar.f58535c;
                if (f10 != -1.0f && f10 != -1.0f) {
                    Iterator<g2.f.b> it = arrayList.iterator();
                    g2.f.b bVar = null;
                    while (true) {
                        if (!it.hasNext()) {
                            if (bVar != null) {
                                i11 = bVar.f58540e;
                                break;
                            } else {
                                i11 = i12;
                                break;
                            }
                        }
                        g2.f.b next = it.next();
                        if (next.a(f10, f10)) {
                            if (i11 == next.f58540e) {
                                break;
                            } else {
                                bVar = next;
                            }
                        }
                    }
                } else if (i12 != i11) {
                    Iterator<g2.f.b> it2 = arrayList.iterator();
                    do {
                        if (!it2.hasNext()) {
                            i11 = i12;
                            break;
                        }
                    } while (i11 != it2.next().f58540e);
                }
            } else {
                i11 = i10;
            }
            if (i11 != -1) {
                i10 = i11;
            }
        }
        int i13 = this.f57656c0;
        if (i13 == i10) {
            return;
        }
        if (this.f57654b0 == i10) {
            r(0.0f);
            return;
        }
        if (this.f57658d0 == i10) {
            r(1.0f);
            return;
        }
        this.f57658d0 = i10;
        if (i13 != -1) {
            E(i13, i10);
            r(1.0f);
            this.f57671l0 = 0.0f;
            r(1.0f);
            this.f57650Y0 = null;
            return;
        }
        this.f57679t0 = false;
        this.f57673n0 = 1.0f;
        this.f57670k0 = 0.0f;
        this.f57671l0 = 0.0f;
        this.f57672m0 = getNanoTime();
        this.f57668i0 = getNanoTime();
        this.f57674o0 = false;
        this.f57645V = null;
        s sVar2 = this.f57643U;
        s.b bVar2 = sVar2.f57739c;
        this.f57669j0 = (bVar2 != null ? bVar2.f57763h : sVar2.f57746j) / 1000.0f;
        this.f57654b0 = -1;
        sVar2.m(-1, this.f57658d0);
        SparseArray sparseArray = new SparseArray();
        int childCount = getChildCount();
        HashMap<View, n> map = this.f57666h0;
        map.clear();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            map.put(childAt, new n(childAt));
            sparseArray.put(childAt.getId(), map.get(childAt));
        }
        this.f57675p0 = true;
        androidx.constraintlayout.widget.c cVarB = this.f57643U.b(i10);
        f fVar2 = this.f57657c1;
        fVar2.e(null, cVarB);
        B();
        fVar2.a();
        int childCount2 = getChildCount();
        for (int i15 = 0; i15 < childCount2; i15++) {
            View childAt2 = getChildAt(i15);
            n nVar = map.get(childAt2);
            if (nVar != null) {
                r rVar = nVar.f57600f;
                rVar.f57727c = 0.0f;
                rVar.f57728d = 0.0f;
                rVar.n(childAt2.getX(), childAt2.getY(), childAt2.getWidth(), childAt2.getHeight());
                l lVar = nVar.f57602h;
                lVar.getClass();
                childAt2.getX();
                childAt2.getY();
                childAt2.getWidth();
                childAt2.getHeight();
                lVar.e(childAt2);
            }
        }
        int width = getWidth();
        int height = getHeight();
        for (int i16 = 0; i16 < childCount; i16++) {
            n nVar2 = map.get(getChildAt(i16));
            if (nVar2 != null) {
                this.f57643U.e(nVar2);
                getNanoTime();
                nVar2.g(width, height);
            }
        }
        s.b bVar3 = this.f57643U.f57739c;
        float f11 = bVar3 != null ? bVar3.f57764i : 0.0f;
        if (f11 != 0.0f) {
            float fMin = Float.MAX_VALUE;
            float fMax = -3.4028235E38f;
            for (int i17 = 0; i17 < childCount; i17++) {
                r rVar2 = map.get(getChildAt(i17)).f57601g;
                float f12 = rVar2.f57730f + rVar2.f57729e;
                fMin = Math.min(fMin, f12);
                fMax = Math.max(fMax, f12);
            }
            for (int i18 = 0; i18 < childCount; i18++) {
                n nVar3 = map.get(getChildAt(i18));
                r rVar3 = nVar3.f57601g;
                float f13 = rVar3.f57729e;
                float f14 = rVar3.f57730f;
                nVar3.f57607n = 1.0f / (1.0f - f11);
                nVar3.f57606m = f11 - ((((f13 + f14) - fMin) * f11) / (fMax - fMin));
            }
        }
        this.f57670k0 = 0.0f;
        this.f57671l0 = 0.0f;
        this.f57675p0 = true;
        invalidate();
    }

    public final void H(int i10, androidx.constraintlayout.widget.c cVar) {
        s sVar = this.f57643U;
        if (sVar != null) {
            sVar.f57743g.put(i10, cVar);
        }
        this.f57657c1.e(this.f57643U.b(this.f57654b0), this.f57643U.b(this.f57658d0));
        B();
        if (this.f57656c0 == i10) {
            cVar.b(this);
        }
    }

    public final void I(int i10, View... viewArr) {
        s sVar = this.f57643U;
        if (sVar != null) {
            y yVar = sVar.f57752q;
            yVar.getClass();
            ArrayList arrayList = new ArrayList();
            for (x xVar : yVar.f57840b) {
                if (xVar.f57807a == i10) {
                    for (View view : viewArr) {
                        if (xVar.b(view)) {
                            arrayList.add(view);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        View[] viewArr2 = (View[]) arrayList.toArray(new View[0]);
                        q qVar = yVar.f57839a;
                        int currentState = qVar.getCurrentState();
                        if (xVar.f57811e == 2) {
                            xVar.a(yVar, yVar.f57839a, currentState, null, viewArr2);
                        } else if (currentState == -1) {
                            qVar.toString();
                        } else {
                            s sVar2 = qVar.f57643U;
                            androidx.constraintlayout.widget.c cVarB = sVar2 == null ? null : sVar2.b(currentState);
                            if (cVarB != null) {
                                xVar.a(yVar, yVar.f57839a, currentState, cVarB, viewArr2);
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
        Iterator<n> it;
        int i13;
        char c10;
        r rVar;
        int i14;
        Paint paint;
        Paint paint2;
        y yVar;
        ArrayList<x.a> arrayList;
        int i15 = 0;
        t(false);
        s sVar = this.f57643U;
        if (sVar != null && (yVar = sVar.f57752q) != null && (arrayList = yVar.f57842d) != null) {
            Iterator<x.a> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                it2.next().a();
            }
            ArrayList<x.a> arrayList2 = yVar.f57842d;
            ArrayList<x.a> arrayList3 = yVar.f57843e;
            arrayList2.removeAll(arrayList3);
            arrayList3.clear();
            if (yVar.f57842d.isEmpty()) {
                yVar.f57842d = null;
            }
        }
        super.dispatchDraw(canvas);
        if (this.f57643U == null) {
            return;
        }
        int i16 = 1;
        if ((this.f57677r0 & 1) == 1 && !isInEditMode()) {
            this.f57631I0++;
            long nanoTime = getNanoTime();
            long j10 = this.f57632J0;
            if (j10 != -1) {
                long j11 = nanoTime - j10;
                if (j11 > 200000000) {
                    this.f57633K0 = ((int) ((this.f57631I0 / (j11 * 1.0E-9f)) * 100.0f)) / 100.0f;
                    this.f57631I0 = 0;
                    this.f57632J0 = nanoTime;
                }
            } else {
                this.f57632J0 = nanoTime;
            }
            Paint paint3 = new Paint();
            paint3.setTextSize(42.0f);
            float progress = ((int) (getProgress() * 1000.0f)) / 10.0f;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f57633K0);
            sb2.append(" fps ");
            int i17 = this.f57654b0;
            StringBuilder sbC = G3.f.c(B.a(sb2, i17 == -1 ? "UNDEFINED" : getContext().getResources().getResourceEntryName(i17), " -> "));
            int i18 = this.f57658d0;
            sbC.append(i18 == -1 ? "UNDEFINED" : getContext().getResources().getResourceEntryName(i18));
            sbC.append(" (progress: ");
            sbC.append(progress);
            sbC.append(" ) state=");
            int i19 = this.f57656c0;
            sbC.append(i19 == -1 ? "undefined" : i19 != -1 ? getContext().getResources().getResourceEntryName(i19) : "UNDEFINED");
            String string = sbC.toString();
            paint3.setColor(-16777216);
            canvas.drawText(string, 11.0f, getHeight() - 29, paint3);
            paint3.setColor(-7864184);
            canvas.drawText(string, 10.0f, getHeight() - 30, paint3);
        }
        if (this.f57677r0 > 1) {
            if (this.f57678s0 == null) {
                this.f57678s0 = new e();
            }
            e eVar = this.f57678s0;
            HashMap<View, n> map = this.f57666h0;
            s sVar2 = this.f57643U;
            s.b bVar = sVar2.f57739c;
            int i20 = bVar != null ? bVar.f57763h : sVar2.f57746j;
            int i21 = this.f57677r0;
            eVar.getClass();
            if (map == null || map.size() == 0) {
                return;
            }
            canvas.save();
            q qVar = q.this;
            boolean zIsInEditMode = qVar.isInEditMode();
            Paint paint4 = eVar.f57697e;
            if (!zIsInEditMode && (i21 & 1) == 2) {
                String str = qVar.getContext().getResources().getResourceName(qVar.f57658d0) + ":" + qVar.getProgress();
                canvas.drawText(str, 10.0f, qVar.getHeight() - 30, eVar.f57700h);
                canvas.drawText(str, 11.0f, qVar.getHeight() - 29, paint4);
            }
            Iterator<n> it3 = map.values().iterator();
            while (it3.hasNext()) {
                n next = it3.next();
                int iMax = next.f57600f.f57726b;
                ArrayList<r> arrayList4 = next.f57614u;
                Iterator<r> it4 = arrayList4.iterator();
                while (it4.hasNext()) {
                    iMax = Math.max(iMax, it4.next().f57726b);
                }
                int iMax2 = Math.max(iMax, next.f57601g.f57726b);
                if (i21 > 0 && iMax2 == 0) {
                    iMax2 = i16;
                }
                if (iMax2 != 0) {
                    float[] fArr = eVar.f57695c;
                    if (fArr != null) {
                        double[] dArrF = next.f57604j[i15].f();
                        int[] iArr = eVar.f57694b;
                        if (iArr != null) {
                            Iterator<r> it5 = arrayList4.iterator();
                            int i22 = i15;
                            while (it5.hasNext()) {
                                iArr[i22] = it5.next().f57722L;
                                i22++;
                                i15 = i15;
                            }
                        }
                        i10 = i15;
                        int i23 = i10;
                        int i24 = i23;
                        while (i23 < dArrF.length) {
                            double[] dArr = dArrF;
                            next.f57604j[i10].c(dArr[i23], next.f57609p);
                            next.f57600f.g(dArr[i23], next.f57608o, next.f57609p, fArr, i24);
                            i24 += 2;
                            i23++;
                            dArrF = dArr;
                        }
                        i15 = i24 / 2;
                    } else {
                        i10 = i15;
                    }
                    eVar.f57703k = i15;
                    if (iMax2 >= i16) {
                        int i25 = i20 / 16;
                        float[] fArr2 = eVar.f57693a;
                        if (fArr2 == null || fArr2.length != i25 * 2) {
                            eVar.f57693a = new float[i25 * 2];
                            eVar.f57696d = new Path();
                        }
                        int i26 = eVar.f57704m;
                        float f10 = i26;
                        canvas.translate(f10, f10);
                        paint4.setColor(1996488704);
                        Paint paint5 = eVar.f57701i;
                        paint5.setColor(1996488704);
                        Paint paint6 = eVar.f57698f;
                        paint6.setColor(1996488704);
                        Paint paint7 = eVar.f57699g;
                        paint7.setColor(1996488704);
                        float[] fArr3 = eVar.f57693a;
                        i11 = i21;
                        float f11 = 1.0f / (i25 - 1);
                        float f12 = 1.0f;
                        HashMap<String, p092e2.d> map2 = next.f57617y;
                        p092e2.d dVar = map2 == null ? null : map2.get("translationX");
                        it = it3;
                        HashMap<String, p092e2.d> map3 = next.f57617y;
                        i13 = i20;
                        p092e2.d dVar2 = map3 == null ? null : map3.get("translationY");
                        HashMap<String, p092e2.c> map4 = next.f57618z;
                        p092e2.c cVar = map4 == null ? null : map4.get("translationX");
                        HashMap<String, p092e2.c> map5 = next.f57618z;
                        p092e2.c cVar2 = map5 == null ? null : map5.get("translationY");
                        int i27 = i10;
                        while (true) {
                            rVar = next.f57600f;
                            float f13 = Float.NaN;
                            i14 = i26;
                            if (i27 >= i25) {
                                break;
                            }
                            float fMin = i27 * f11;
                            int i28 = i25;
                            float f14 = next.f57607n;
                            if (f14 != f12) {
                                float f15 = next.f57606m;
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
                            double dA = fMin;
                            X1.c cVar3 = rVar.f57725a;
                            float f16 = 0.0f;
                            for (r rVar2 : arrayList4) {
                                int i29 = i27;
                                X1.c cVar4 = rVar2.f57725a;
                                if (cVar4 != null) {
                                    float f17 = rVar2.f57727c;
                                    if (f17 < fMin) {
                                        f16 = f17;
                                        cVar3 = cVar4;
                                    } else if (Float.isNaN(f13)) {
                                        f13 = rVar2.f57727c;
                                    }
                                }
                                i27 = i29;
                            }
                            int i30 = i27;
                            if (cVar3 != null) {
                                if (Float.isNaN(f13)) {
                                    f13 = 1.0f;
                                }
                                float f18 = f13 - f16;
                                dA = (((float) cVar3.a((fMin - f16) / f18)) * f18) + f16;
                            }
                            next.f57604j[i10].c(dA, next.f57609p);
                            X1.a aVar = next.f57605k;
                            if (aVar != null) {
                                double[] dArr2 = next.f57609p;
                                if (dArr2.length > 0) {
                                    aVar.c(dA, dArr2);
                                }
                            }
                            int i31 = i30 * 2;
                            next.f57600f.g(dA, next.f57608o, next.f57609p, fArr3, i31);
                            if (cVar != null) {
                                fArr3[i31] = cVar.a(fMin) + fArr3[i31];
                            } else if (dVar != null) {
                                fArr3[i31] = dVar.a(fMin) + fArr3[i31];
                            }
                            if (cVar2 != null) {
                                int i32 = i31 + 1;
                                fArr3[i32] = cVar2.a(fMin) + fArr3[i32];
                            } else if (dVar2 != null) {
                                int i33 = i31 + 1;
                                fArr3[i33] = dVar2.a(fMin) + fArr3[i33];
                            }
                            i27 = i30 + 1;
                            i26 = i14;
                            i25 = i28;
                            paint5 = paint;
                            paint6 = paint2;
                            f12 = 1.0f;
                        }
                        eVar.a(canvas, iMax2, eVar.f57703k, next);
                        paint4.setColor(-21965);
                        paint6.setColor(-2067046);
                        paint5.setColor(-2067046);
                        paint7.setColor(-13391360);
                        float f19 = -i14;
                        canvas.translate(f19, f19);
                        eVar.a(canvas, iMax2, eVar.f57703k, next);
                        char c11 = 5;
                        if (iMax2 == 5) {
                            eVar.f57696d.reset();
                            int i34 = i10;
                            while (i34 <= 50) {
                                next.f57604j[i10].c(next.a(i34 / 50, null), next.f57609p);
                                int[] iArr2 = next.f57608o;
                                double[] dArr3 = next.f57609p;
                                float f20 = rVar.f57729e;
                                float fCos = rVar.f57730f;
                                float f21 = rVar.f57731g;
                                float f22 = rVar.f57732h;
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
                                if (rVar.f57736y != null) {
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
                                float[] fArr4 = eVar.f57702j;
                                fArr4[i10] = f26;
                                fArr4[1] = f27;
                                fArr4[2] = f28;
                                fArr4[3] = f27;
                                fArr4[4] = f28;
                                fArr4[c12] = f29;
                                fArr4[6] = f26;
                                fArr4[7] = f29;
                                eVar.f57696d.moveTo(f26, f27);
                                eVar.f57696d.lineTo(fArr4[2], fArr4[3]);
                                eVar.f57696d.lineTo(fArr4[4], fArr4[c12]);
                                eVar.f57696d.lineTo(fArr4[6], fArr4[7]);
                                eVar.f57696d.close();
                                i34++;
                                c11 = c12;
                            }
                            c10 = 2;
                            i12 = 1;
                            paint4.setColor(1140850688);
                            canvas.translate(2.0f, 2.0f);
                            canvas.drawPath(eVar.f57696d, paint4);
                            canvas.translate(-2.0f, -2.0f);
                            paint4.setColor(-65536);
                            canvas.drawPath(eVar.f57696d, paint4);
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
    public final void g(int i10) {
        this.l = null;
    }

    public int[] getConstraintSetIds() {
        s sVar = this.f57643U;
        if (sVar == null) {
            return null;
        }
        SparseArray<androidx.constraintlayout.widget.c> sparseArray = sVar.f57743g;
        int size = sparseArray.size();
        int[] iArr = new int[size];
        for (int i10 = 0; i10 < size; i10++) {
            iArr[i10] = sparseArray.keyAt(i10);
        }
        return iArr;
    }

    public int getCurrentState() {
        return this.f57656c0;
    }

    public ArrayList<s.b> getDefinedTransitions() {
        s sVar = this.f57643U;
        if (sVar == null) {
            return null;
        }
        return sVar.f57740d;
    }

    public p113f2.b getDesignTool() {
        if (this.f57682w0 == null) {
            this.f57682w0 = new p113f2.b();
        }
        return this.f57682w0;
    }

    public int getEndState() {
        return this.f57658d0;
    }

    public long getNanoTime() {
        return System.nanoTime();
    }

    public float getProgress() {
        return this.f57671l0;
    }

    public s getScene() {
        return this.f57643U;
    }

    public int getStartState() {
        return this.f57654b0;
    }

    public float getTargetPosition() {
        return this.f57673n0;
    }

    public Bundle getTransitionState() {
        if (this.f57649X0 == null) {
            this.f57649X0 = new h();
        }
        h hVar = this.f57649X0;
        q qVar = q.this;
        hVar.f57718d = qVar.f57658d0;
        hVar.f57717c = qVar.f57654b0;
        hVar.f57716b = qVar.getVelocity();
        hVar.f57715a = qVar.getProgress();
        h hVar2 = this.f57649X0;
        hVar2.getClass();
        Bundle bundle = new Bundle();
        bundle.putFloat("motion.progress", hVar2.f57715a);
        bundle.putFloat("motion.velocity", hVar2.f57716b);
        bundle.putInt("motion.StartState", hVar2.f57717c);
        bundle.putInt("motion.EndState", hVar2.f57718d);
        return bundle;
    }

    public long getTransitionTimeMs() {
        s sVar = this.f57643U;
        if (sVar != null) {
            s.b bVar = sVar.f57739c;
            this.f57669j0 = (bVar != null ? bVar.f57763h : sVar.f57746j) / 1000.0f;
        }
        return (long) (this.f57669j0 * 1000.0f);
    }

    public float getVelocity() {
        return this.f57652a0;
    }

    @Override // p468x2.InterfaceC6770n
    public final void i(View view, View view2, int i10, int i11) {
        this.f57625C0 = getNanoTime();
        this.f57626D0 = 0.0f;
        this.f57623A0 = 0.0f;
        this.f57624B0 = 0.0f;
    }

    @Override // p468x2.InterfaceC6770n
    public final void j(View view, int i10) {
        v vVar;
        s sVar = this.f57643U;
        if (sVar != null) {
            float f10 = this.f57626D0;
            if (f10 == 0.0f) {
                return;
            }
            float f11 = this.f57623A0 / f10;
            float f12 = this.f57624B0 / f10;
            s.b bVar = sVar.f57739c;
            if (bVar == null || (vVar = bVar.l) == null) {
                return;
            }
            vVar.f57793m = false;
            q qVar = vVar.f57798r;
            float progress = qVar.getProgress();
            vVar.f57798r.w(vVar.f57785d, progress, vVar.f57789h, vVar.f57788g, vVar.f57794n);
            float f13 = vVar.f57792k;
            float[] fArr = vVar.f57794n;
            float f14 = f13 != 0.0f ? (f11 * f13) / fArr[0] : (f12 * vVar.l) / fArr[1];
            if (!Float.isNaN(f14)) {
                progress += f14 / 3.0f;
            }
            if (progress != 0.0f) {
                boolean z10 = progress != 1.0f;
                int i11 = vVar.f57784c;
                if ((i11 != 3) && z10) {
                    qVar.F(((double) progress) >= 0.5d ? 1.0f : 0.0f, f14, i11);
                }
            }
        }
    }

    @Override // p468x2.InterfaceC6770n
    public final void k(View view, int i10, int i11, int[] iArr, int i12) {
        s.b bVar;
        boolean z10;
        float f10;
        v vVar;
        float f11;
        v vVar2;
        v vVar3;
        v vVar4;
        int i13;
        s sVar = this.f57643U;
        if (sVar == null || (bVar = sVar.f57739c) == null || (z10 = bVar.f57769o)) {
            return;
        }
        int i14 = -1;
        if (z10 || (vVar4 = bVar.l) == null || (i13 = vVar4.f57786e) == -1 || view.getId() == i13) {
            s.b bVar2 = sVar.f57739c;
            if ((bVar2 == null || (vVar3 = bVar2.l) == null) ? false : vVar3.f57801u) {
                v vVar5 = bVar.l;
                if (vVar5 != null && (vVar5.w & 4) != 0) {
                    i14 = i11;
                }
                float f12 = this.f57670k0;
                if ((f12 == 1.0f || f12 == 0.0f) && view.canScrollVertically(i14)) {
                    return;
                }
            }
            v vVar6 = bVar.l;
            if (vVar6 == null || (vVar6.w & 1) == 0) {
                f10 = 0.0f;
            } else {
                float f13 = i10;
                float f14 = i11;
                s.b bVar3 = sVar.f57739c;
                if (bVar3 == null || (vVar2 = bVar3.l) == null) {
                    f10 = 0.0f;
                    f11 = 0.0f;
                } else {
                    f10 = 0.0f;
                    vVar2.f57798r.w(vVar2.f57785d, vVar2.f57798r.getProgress(), vVar2.f57789h, vVar2.f57788g, vVar2.f57794n);
                    float f15 = vVar2.f57792k;
                    float[] fArr = vVar2.f57794n;
                    if (f15 != 0.0f) {
                        if (fArr[0] == 0.0f) {
                            fArr[0] = 1.0E-7f;
                        }
                        f11 = (f13 * f15) / fArr[0];
                    } else {
                        if (fArr[1] == 0.0f) {
                            fArr[1] = 1.0E-7f;
                        }
                        f11 = (f14 * vVar2.l) / fArr[1];
                    }
                }
                float f16 = this.f57671l0;
                if ((f16 <= f10 && f11 < f10) || (f16 >= 1.0f && f11 > f10)) {
                    view.setNestedScrollingEnabled(false);
                    view.post(new a(view));
                    return;
                }
            }
            float f17 = this.f57670k0;
            long nanoTime = getNanoTime();
            float f18 = i10;
            this.f57623A0 = f18;
            float f19 = i11;
            this.f57624B0 = f19;
            this.f57626D0 = (float) ((nanoTime - this.f57625C0) * 1.0E-9d);
            this.f57625C0 = nanoTime;
            s.b bVar4 = sVar.f57739c;
            if (bVar4 != null && (vVar = bVar4.l) != null) {
                q qVar = vVar.f57798r;
                float progress = qVar.getProgress();
                if (!vVar.f57793m) {
                    vVar.f57793m = true;
                    qVar.setProgress(progress);
                }
                vVar.f57798r.w(vVar.f57785d, progress, vVar.f57789h, vVar.f57788g, vVar.f57794n);
                float f20 = vVar.f57792k;
                float[] fArr2 = vVar.f57794n;
                if (Math.abs((vVar.l * fArr2[1]) + (f20 * fArr2[0])) < 0.01d) {
                    fArr2[0] = 0.01f;
                    fArr2[1] = 0.01f;
                }
                float f21 = vVar.f57792k;
                float fMax = Math.max(Math.min(progress + (f21 != f10 ? (f18 * f21) / fArr2[0] : (f19 * vVar.l) / fArr2[1]), 1.0f), f10);
                if (fMax != qVar.getProgress()) {
                    qVar.setProgress(fMax);
                }
            }
            if (f17 != this.f57670k0) {
                iArr[0] = i10;
                iArr[1] = i11;
            }
            t(false);
            if (iArr[0] == 0 && iArr[1] == 0) {
                return;
            }
            this.f57685z0 = true;
        }
    }

    @Override // p468x2.InterfaceC6771o
    public final void m(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        if (this.f57685z0 || i10 != 0 || i11 != 0) {
            iArr[0] = iArr[0] + i12;
            iArr[1] = iArr[1] + i13;
        }
        this.f57685z0 = false;
    }

    @Override // p468x2.InterfaceC6770n
    public final boolean o(View view, View view2, int i10, int i11) {
        s.b bVar;
        v vVar;
        s sVar = this.f57643U;
        return (sVar == null || (bVar = sVar.f57739c) == null || (vVar = bVar.l) == null || (vVar.w & 2) != 0) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        s.b bVar;
        int i10;
        super.onAttachedToWindow();
        Display display = getDisplay();
        if (display != null) {
            display.getRotation();
        }
        s sVar = this.f57643U;
        if (sVar != null && (i10 = this.f57656c0) != -1) {
            androidx.constraintlayout.widget.c cVarB = sVar.b(i10);
            s sVar2 = this.f57643U;
            int i11 = 0;
            loop0: while (true) {
                SparseArray<androidx.constraintlayout.widget.c> sparseArray = sVar2.f57743g;
                if (i11 >= sparseArray.size()) {
                    break;
                }
                int iKeyAt = sparseArray.keyAt(i11);
                SparseIntArray sparseIntArray = sVar2.f57745i;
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
                sVar2.l(iKeyAt, this);
                i11++;
            }
            if (cVarB != null) {
                cVarB.b(this);
            }
            this.f57654b0 = this.f57656c0;
        }
        z();
        h hVar = this.f57649X0;
        if (hVar != null) {
            if (this.f57653a1) {
                post(new b());
                return;
            } else {
                hVar.a();
                return;
            }
        }
        s sVar3 = this.f57643U;
        if (sVar3 == null || (bVar = sVar3.f57739c) == null || bVar.f57768n != 4) {
            return;
        }
        r(1.0f);
        this.f57650Y0 = null;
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
        v vVar;
        int i10;
        RectF rectFB;
        q qVar;
        int currentState;
        s sVar = this.f57643U;
        if (sVar == null || !this.f57664g0) {
            return false;
        }
        y yVar = sVar.f57752q;
        if (yVar == null || (currentState = (qVar = yVar.f57839a).getCurrentState()) == -1) {
            z10 = false;
        } else {
            HashSet<View> hashSet = yVar.f57841c;
            ArrayList<x> arrayList = yVar.f57840b;
            if (hashSet == null) {
                yVar.f57841c = new HashSet<>();
                for (x xVar : arrayList) {
                    int childCount = qVar.getChildCount();
                    for (int i11 = 0; i11 < childCount; i11++) {
                        View childAt = qVar.getChildAt(i11);
                        if (xVar.c(childAt)) {
                            childAt.getId();
                            yVar.f57841c.add(childAt);
                        }
                    }
                }
            }
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            Rect rect = new Rect();
            int action = motionEvent.getAction();
            ArrayList<x.a> arrayList2 = yVar.f57842d;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                for (x.a aVar : yVar.f57842d) {
                    if (action != 1) {
                        if (action != 2) {
                            aVar.getClass();
                        } else {
                            View view = aVar.f57829c.f57596b;
                            Rect rect2 = aVar.l;
                            view.getHitRect(rect2);
                            if (!rect2.contains((int) x10, (int) y10) && !aVar.f57834h) {
                                aVar.b();
                            }
                        }
                    } else if (!aVar.f57834h) {
                        aVar.b();
                    }
                }
            }
            z10 = false;
            if (action == 0 || action == 1) {
                s sVar2 = qVar.f57643U;
                androidx.constraintlayout.widget.c cVarB = sVar2 == null ? null : sVar2.b(currentState);
                for (x xVar2 : arrayList) {
                    int i12 = xVar2.f57808b;
                    if (i12 == 1) {
                        if (action == 0) {
                            for (View view2 : yVar.f57841c) {
                                if (xVar2.c(view2)) {
                                    view2.getHitRect(rect);
                                    if (rect.contains((int) x10, (int) y10)) {
                                        xVar2.a(yVar, yVar.f57839a, currentState, cVarB, view2);
                                    }
                                }
                            }
                        }
                    } else if (i12 == 2) {
                        if (action == 1) {
                            while (r2.hasNext()) {
                                if (xVar2.c(view2)) {
                                    view2.getHitRect(rect);
                                    if (rect.contains((int) x10, (int) y10)) {
                                        xVar2.a(yVar, yVar.f57839a, currentState, cVarB, view2);
                                    }
                                }
                            }
                        }
                    } else if (i12 == 3 && action == 0) {
                        while (r2.hasNext()) {
                            if (xVar2.c(view2)) {
                                view2.getHitRect(rect);
                                if (rect.contains((int) x10, (int) y10)) {
                                    xVar2.a(yVar, yVar.f57839a, currentState, cVarB, view2);
                                }
                            }
                        }
                    }
                }
            }
        }
        s.b bVar = this.f57643U.f57739c;
        if (bVar == null || bVar.f57769o || (vVar = bVar.l) == null) {
            return z10;
        }
        if ((motionEvent.getAction() == 0 && (rectFB = vVar.b(this, new RectF())) != null && !rectFB.contains(motionEvent.getX(), motionEvent.getY())) || (i10 = vVar.f57786e) == -1) {
            return z10;
        }
        View view3 = this.f57663f1;
        if (view3 == null || view3.getId() != i10) {
            this.f57663f1 = findViewById(i10);
        }
        View view4 = this.f57663f1;
        if (view4 == null) {
            return z10;
        }
        RectF rectF = this.f57661e1;
        rectF.set(view4.getLeft(), this.f57663f1.getTop(), this.f57663f1.getRight(), this.f57663f1.getBottom());
        return (!rectF.contains(motionEvent.getX(), motionEvent.getY()) || x((float) this.f57663f1.getLeft(), (float) this.f57663f1.getTop(), this.f57663f1, motionEvent)) ? z10 : onTouchEvent(motionEvent);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        this.f57648W0 = true;
        try {
            if (this.f57643U == null) {
                super.onLayout(z10, i10, i11, i12, i13);
                return;
            }
            int i14 = i12 - i10;
            int i15 = i13 - i11;
            if (this.f57683x0 != i14 || this.f57684y0 != i15) {
                B();
                t(true);
            }
            this.f57683x0 = i14;
            this.f57684y0 = i15;
        } finally {
            this.f57648W0 = false;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        boolean z10;
        if (this.f57643U == null) {
            super.onMeasure(i10, i11);
            return;
        }
        boolean z11 = true;
        boolean z12 = (this.f57660e0 == i10 && this.f57662f0 == i11) ? false : true;
        if (this.f57659d1) {
            this.f57659d1 = false;
            z();
            A();
            z12 = true;
        }
        if (this.f30190h) {
            z12 = true;
        }
        this.f57660e0 = i10;
        this.f57662f0 = i11;
        int iG = this.f57643U.g();
        s.b bVar = this.f57643U.f57739c;
        int i12 = bVar == null ? -1 : bVar.f57758c;
        p048c2.f fVar = this.f30185c;
        f fVar2 = this.f57657c1;
        if ((!z12 && iG == fVar2.f57710e && i12 == fVar2.f57711f) || this.f57654b0 == -1) {
            if (z12) {
                super.onMeasure(i10, i11);
            }
            z10 = true;
        } else {
            super.onMeasure(i10, i11);
            fVar2.e(this.f57643U.b(iG), this.f57643U.b(i12));
            fVar2.f();
            fVar2.f57710e = iG;
            fVar2.f57711f = i12;
            z10 = false;
        }
        if (this.f57636N0 || z10) {
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            int iV = fVar.v() + getPaddingRight() + getPaddingLeft();
            int iP = fVar.p() + paddingBottom;
            int i13 = this.f57641S0;
            if (i13 == Integer.MIN_VALUE || i13 == 0) {
                int i14 = this.f57637O0;
                iV = (int) ((this.f57644U0 * (this.f57639Q0 - i14)) + i14);
                requestLayout();
            }
            int i15 = this.f57642T0;
            if (i15 == Integer.MIN_VALUE || i15 == 0) {
                int i16 = this.f57638P0;
                iP = (int) ((this.f57644U0 * (this.f57640R0 - i16)) + i16);
                requestLayout();
            }
            setMeasuredDimension(iV, iP);
        }
        float fSignum = Math.signum(this.f57673n0 - this.f57671l0);
        long nanoTime = getNanoTime();
        p pVar = this.f57645V;
        float interpolation = this.f57671l0 + (!(pVar instanceof p092e2.b) ? (((nanoTime - this.f57672m0) * fSignum) * 1.0E-9f) / this.f57669j0 : 0.0f);
        if (this.f57674o0) {
            interpolation = this.f57673n0;
        }
        if ((fSignum <= 0.0f || interpolation < this.f57673n0) && (fSignum > 0.0f || interpolation > this.f57673n0)) {
            z11 = false;
        } else {
            interpolation = this.f57673n0;
        }
        if (pVar != null && !z11) {
            interpolation = this.f57679t0 ? pVar.getInterpolation((nanoTime - this.f57668i0) * 1.0E-9f) : pVar.getInterpolation(interpolation);
        }
        if ((fSignum > 0.0f && interpolation >= this.f57673n0) || (fSignum <= 0.0f && interpolation <= this.f57673n0)) {
            interpolation = this.f57673n0;
        }
        this.f57644U0 = interpolation;
        int childCount = getChildCount();
        long nanoTime2 = getNanoTime();
        Interpolator interpolator = this.f57647W;
        if (interpolator != null) {
            interpolation = interpolator.getInterpolation(interpolation);
        }
        float f10 = interpolation;
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            n nVar = this.f57666h0.get(childAt);
            if (nVar != null) {
                nVar.d(f10, nanoTime2, this.f57646V0, childAt);
            }
        }
        if (this.f57636N0) {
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
        v vVar;
        s sVar = this.f57643U;
        if (sVar != null) {
            boolean zF = f();
            sVar.f57751p = zF;
            s.b bVar = sVar.f57739c;
            if (bVar == null || (vVar = bVar.l) == null) {
                return;
            }
            vVar.c(zF);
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
        s.b bVar;
        g gVar;
        VelocityTracker velocityTracker;
        g gVar2;
        int i10;
        v vVar;
        g gVar3;
        boolean z10;
        float[] fArr;
        q qVar;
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
        q qVar2;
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
        s.b bVar2;
        int iA;
        Iterator it;
        s sVar = this.f57643U;
        if (sVar == null || !this.f57664g0 || !sVar.n()) {
            return super.onTouchEvent(motionEvent);
        }
        s sVar2 = this.f57643U;
        s.b bVar3 = sVar2.f57739c;
        if (bVar3 != null && bVar3.f57769o) {
            return super.onTouchEvent(motionEvent);
        }
        int currentState = getCurrentState();
        RectF rectF = new RectF();
        g gVar4 = sVar2.f57750o;
        q qVar3 = sVar2.f57737a;
        if (gVar4 == null) {
            qVar3.getClass();
            g gVar5 = g.f57713b;
            gVar5.f57714a = VelocityTracker.obtain();
            sVar2.f57750o = gVar5;
        }
        VelocityTracker velocityTracker16 = sVar2.f57750o.f57714a;
        if (velocityTracker16 != null) {
            velocityTracker16.addMovement(motionEvent);
        }
        if (currentState != -1) {
            int action3 = motionEvent.getAction();
            if (action3 == 0) {
                sVar2.f57753r = motionEvent.getRawX();
                sVar2.f57754s = motionEvent.getRawY();
                sVar2.l = motionEvent;
                sVar2.f57748m = false;
                v vVar2 = sVar2.f57739c.l;
                if (vVar2 != null) {
                    RectF rectFA = vVar2.a(qVar3, rectF);
                    if (rectFA == null || rectFA.contains(sVar2.l.getX(), sVar2.l.getY())) {
                        RectF rectFB = sVar2.f57739c.l.b(qVar3, rectF);
                        if (rectFB == null || rectFB.contains(sVar2.l.getX(), sVar2.l.getY())) {
                            sVar2.f57749n = false;
                        } else {
                            sVar2.f57749n = true;
                        }
                        v vVar3 = sVar2.f57739c.l;
                        float f20 = sVar2.f57753r;
                        float f21 = sVar2.f57754s;
                        vVar3.f57796p = f20;
                        vVar3.f57797q = f21;
                    } else {
                        sVar2.l = null;
                        sVar2.f57748m = true;
                    }
                }
            } else if (action3 == 2 && !sVar2.f57748m) {
                float rawY3 = motionEvent.getRawY() - sVar2.f57754s;
                float rawX3 = motionEvent.getRawX() - sVar2.f57753r;
                if ((rawX3 != 0.0d || rawY3 != 0.0d) && (motionEvent2 = sVar2.l) != null) {
                    if (currentState != -1) {
                        p134g2.f fVar = sVar2.f57738b;
                        if (fVar == null || (iA = fVar.a(currentState)) == -1) {
                            iA = currentState;
                        }
                        ArrayList arrayList = new ArrayList();
                        for (s.b bVar4 : sVar2.f57740d) {
                            if (bVar4.f57759d == iA || bVar4.f57758c == iA) {
                                arrayList.add(bVar4);
                            }
                        }
                        RectF rectF2 = new RectF();
                        Iterator it2 = arrayList.iterator();
                        float f22 = 0.0f;
                        bVar2 = null;
                        while (it2.hasNext()) {
                            s.b bVar5 = (s.b) it2.next();
                            if (bVar5.f57769o) {
                                it = it2;
                            } else {
                                v vVar4 = bVar5.l;
                                if (vVar4 != null) {
                                    vVar4.c(sVar2.f57751p);
                                    RectF rectFB2 = bVar5.l.b(qVar3, rectF2);
                                    if (rectFB2 != null) {
                                        it = it2;
                                        if (!rectFB2.contains(motionEvent2.getX(), motionEvent2.getY())) {
                                        }
                                    } else {
                                        it = it2;
                                    }
                                    RectF rectFA2 = bVar5.l.a(qVar3, rectF2);
                                    if (rectFA2 == null || rectFA2.contains(motionEvent2.getX(), motionEvent2.getY())) {
                                        v vVar5 = bVar5.l;
                                        float fAtan3 = (vVar5.l * rawY3) + (vVar5.f57792k * rawX3);
                                        if (vVar5.f57791j) {
                                            float x10 = motionEvent2.getX();
                                            bVar5.l.getClass();
                                            float f23 = x10 - 0.5f;
                                            float y10 = motionEvent2.getY();
                                            bVar5.l.getClass();
                                            float f24 = y10 - 0.5f;
                                            fAtan3 = ((float) (Math.atan2(rawY3 + f24, rawX3 + f23) - Math.atan2(f23, f24))) * 10.0f;
                                        }
                                        float f25 = fAtan3 * (bVar5.f57758c == currentState ? -1.0f : 1.1f);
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
                        bVar2 = sVar2.f57739c;
                    }
                    if (bVar2 != null) {
                        setTransition(bVar2);
                        RectF rectFB3 = sVar2.f57739c.l.b(qVar3, rectF);
                        sVar2.f57749n = (rectFB3 == null || rectFB3.contains(sVar2.l.getX(), sVar2.l.getY())) ? false : true;
                        v vVar6 = sVar2.f57739c.l;
                        float f26 = sVar2.f57753r;
                        float f27 = sVar2.f57754s;
                        vVar6.f57796p = f26;
                        vVar6.f57797q = f27;
                        vVar6.f57793m = false;
                    }
                    if (!sVar2.f57748m) {
                        bVar = sVar2.f57739c;
                        if (bVar != null) {
                            gVar3 = sVar2.f57750o;
                            z10 = vVar.f57791j;
                            fArr = vVar.f57794n;
                            qVar = vVar.f57798r;
                            if (z10) {
                                velocityTracker9 = gVar3.f57714a;
                                if (velocityTracker9 != null) {
                                    velocityTracker9.addMovement(motionEvent);
                                }
                                action2 = motionEvent.getAction();
                                if (action2 != 0) {
                                    iArr = vVar.f57795o;
                                    if (action2 == 1) {
                                        vVar.f57793m = false;
                                        velocityTracker10 = gVar3.f57714a;
                                        if (velocityTracker10 != null) {
                                            velocityTracker10.computeCurrentVelocity(16);
                                        }
                                        velocityTracker11 = gVar3.f57714a;
                                        if (velocityTracker11 != null) {
                                            xVelocity3 = velocityTracker11.getXVelocity();
                                        } else {
                                            xVelocity3 = 0.0f;
                                        }
                                        velocityTracker12 = gVar3.f57714a;
                                        if (velocityTracker12 != null) {
                                            yVelocity3 = velocityTracker12.getYVelocity();
                                        } else {
                                            yVelocity3 = 0.0f;
                                        }
                                        progress4 = qVar.getProgress();
                                        float width2 = qVar.getWidth() / 2.0f;
                                        float height2 = qVar.getHeight() / 2.0f;
                                        i14 = vVar.f57790i;
                                        if (i14 != -1) {
                                            View viewFindViewById2 = qVar.findViewById(i14);
                                            qVar.getLocationOnScreen(iArr);
                                            right = iArr[0] + ((viewFindViewById2.getRight() + viewFindViewById2.getLeft()) / 2.0f);
                                            f17 = iArr[1];
                                            top = viewFindViewById2.getTop();
                                            bottom = viewFindViewById2.getBottom();
                                        } else {
                                            i15 = vVar.f57785d;
                                            if (i15 != -1) {
                                                View viewFindViewById3 = qVar.findViewById(qVar.f57666h0.get(qVar.findViewById(i15)).f57600f.l);
                                                qVar.getLocationOnScreen(iArr);
                                                right = iArr[0] + ((viewFindViewById3.getRight() + viewFindViewById3.getLeft()) / 2.0f);
                                                f17 = iArr[1];
                                                top = viewFindViewById3.getTop();
                                                bottom = viewFindViewById3.getBottom();
                                            } else {
                                                float rawX4 = motionEvent.getRawX() - width2;
                                                float rawY4 = motionEvent.getRawY() - height2;
                                                double degrees2 = Math.toDegrees(Math.atan2(rawY4, rawX4));
                                                i16 = vVar.f57785d;
                                                if (i16 != -1) {
                                                    vVar.f57798r.w(i16, progress4, vVar.f57789h, vVar.f57788g, vVar.f57794n);
                                                    fArr[1] = (float) Math.toDegrees(fArr[1]);
                                                } else {
                                                    fArr[1] = 360.0f;
                                                }
                                                degrees = ((float) (Math.toDegrees(Math.atan2(yVelocity3 + rawY4, xVelocity3 + rawX4)) - degrees2)) * 62.5f;
                                                if (Float.isNaN(degrees)) {
                                                    f18 = progress4;
                                                } else {
                                                    f18 = (((degrees * 3.0f) * vVar.f57802v) / fArr[1]) + progress4;
                                                }
                                                if (f18 == 0.0f) {
                                                    if (0.0f < f18) {
                                                        qVar.setState(j.FINISHED);
                                                    } else {
                                                        qVar.setState(j.FINISHED);
                                                    }
                                                } else if (0.0f < f18) {
                                                    qVar.setState(j.FINISHED);
                                                } else {
                                                    qVar.setState(j.FINISHED);
                                                }
                                            }
                                        }
                                        float f28 = right;
                                        height2 = ((bottom + top) / 2.0f) + f17;
                                        width2 = f28;
                                        float rawX5 = motionEvent.getRawX() - width2;
                                        float rawY5 = motionEvent.getRawY() - height2;
                                        double degrees3 = Math.toDegrees(Math.atan2(rawY5, rawX5));
                                        i16 = vVar.f57785d;
                                        if (i16 != -1) {
                                            vVar.f57798r.w(i16, progress4, vVar.f57789h, vVar.f57788g, vVar.f57794n);
                                            fArr[1] = (float) Math.toDegrees(fArr[1]);
                                        } else {
                                            fArr[1] = 360.0f;
                                        }
                                        degrees = ((float) (Math.toDegrees(Math.atan2(yVelocity3 + rawY5, xVelocity3 + rawX5)) - degrees3)) * 62.5f;
                                        if (Float.isNaN(degrees)) {
                                            f18 = (((degrees * 3.0f) * vVar.f57802v) / fArr[1]) + progress4;
                                        } else {
                                            f18 = progress4;
                                        }
                                        if (f18 == 0.0f) {
                                            if (0.0f < f18) {
                                                qVar.setState(j.FINISHED);
                                            } else {
                                                qVar.setState(j.FINISHED);
                                            }
                                        } else if (0.0f < f18) {
                                            qVar.setState(j.FINISHED);
                                        } else {
                                            qVar.setState(j.FINISHED);
                                        }
                                    } else if (action2 == 2) {
                                        motionEvent.getRawY();
                                        motionEvent.getRawX();
                                        width = qVar.getWidth() / 2.0f;
                                        height = qVar.getHeight() / 2.0f;
                                        i18 = vVar.f57790i;
                                        if (i18 != -1) {
                                            View viewFindViewById4 = qVar.findViewById(i18);
                                            qVar.getLocationOnScreen(iArr);
                                            float right2 = iArr[0] + ((viewFindViewById4.getRight() + viewFindViewById4.getLeft()) / 2.0f);
                                            height = ((viewFindViewById4.getBottom() + viewFindViewById4.getTop()) / 2.0f) + iArr[1];
                                            width = right2;
                                        } else {
                                            i19 = vVar.f57785d;
                                            if (i19 != -1) {
                                                qVar.getLocationOnScreen(iArr);
                                                width = iArr[0] + ((viewFindViewById.getRight() + viewFindViewById.getLeft()) / 2.0f);
                                                height = iArr[1] + ((viewFindViewById.getBottom() + viewFindViewById.getTop()) / 2.0f);
                                            }
                                        }
                                        rawX2 = motionEvent.getRawX() - width;
                                        rawY2 = motionEvent.getRawY() - height;
                                        dAtan2 = Math.atan2(motionEvent.getRawY() - height, motionEvent.getRawX() - width);
                                        fAtan2 = (float) (((dAtan2 - Math.atan2(vVar.f57797q - height, vVar.f57796p - width)) * 180.0d) / 3.141592653589793d);
                                        if (fAtan2 > 330.0f) {
                                            fAtan2 -= 360.0f;
                                        } else if (fAtan2 < -330.0f) {
                                            fAtan2 += 360.0f;
                                        }
                                        if (Math.abs(fAtan2) <= 0.01d) {
                                            progress5 = qVar.getProgress();
                                            if (vVar.f57793m) {
                                                qVar2 = qVar;
                                                z12 = true;
                                            } else {
                                                z12 = true;
                                                vVar.f57793m = true;
                                                qVar2 = qVar;
                                                qVar2.setProgress(progress5);
                                            }
                                            i20 = vVar.f57785d;
                                            if (i20 != -1) {
                                                boolean z14 = z12;
                                                f19 = progress5;
                                                vVar.f57798r.w(i20, f19, vVar.f57789h, vVar.f57788g, vVar.f57794n);
                                                fArr[z14 ? 1 : 0] = (float) Math.toDegrees(fArr[z14 ? 1 : 0]);
                                                r18 = z14;
                                            } else {
                                                f19 = progress5;
                                                boolean z15 = z12;
                                                fArr[z15 ? 1 : 0] = 360.0f;
                                                r18 = z15;
                                            }
                                            fMax2 = Math.max(Math.min(((vVar.f57802v * fAtan2) / fArr[r18]) + f19, 1.0f), 0.0f);
                                            progress6 = qVar2.getProgress();
                                            if (fMax2 != progress6) {
                                                if (progress6 != 0.0f) {
                                                    if (progress6 == 0.0f) {
                                                        z13 = true;
                                                    } else {
                                                        z13 = false;
                                                    }
                                                    qVar2.s(z13);
                                                } else {
                                                    if (progress6 == 0.0f) {
                                                        z13 = true;
                                                    } else {
                                                        z13 = false;
                                                    }
                                                    qVar2.s(z13);
                                                }
                                                qVar2.setProgress(fMax2);
                                                velocityTracker13 = gVar3.f57714a;
                                                if (velocityTracker13 != null) {
                                                    velocityTracker13.computeCurrentVelocity(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                                                }
                                                velocityTracker14 = gVar3.f57714a;
                                                if (velocityTracker14 != null) {
                                                    xVelocity4 = velocityTracker14.getXVelocity();
                                                } else {
                                                    xVelocity4 = 0.0f;
                                                }
                                                velocityTracker15 = gVar3.f57714a;
                                                if (velocityTracker15 != null) {
                                                    yVelocity4 = velocityTracker15.getYVelocity();
                                                } else {
                                                    yVelocity4 = 0.0f;
                                                }
                                                double d10 = yVelocity4;
                                                double d11 = xVelocity4;
                                                qVar2.f57652a0 = (float) Math.toDegrees((float) ((Math.sin(Math.atan2(d10, d11) - dAtan2) * Math.hypot(d10, d11)) / Math.hypot(rawX2, rawY2)));
                                            } else {
                                                qVar2.f57652a0 = 0.0f;
                                            }
                                            vVar.f57796p = motionEvent.getRawX();
                                            vVar.f57797q = motionEvent.getRawY();
                                        } else {
                                            progress5 = qVar.getProgress();
                                            if (vVar.f57793m) {
                                                z12 = true;
                                                vVar.f57793m = true;
                                                qVar2 = qVar;
                                                qVar2.setProgress(progress5);
                                            } else {
                                                qVar2 = qVar;
                                                z12 = true;
                                            }
                                            i20 = vVar.f57785d;
                                            if (i20 != -1) {
                                                boolean z16 = z12;
                                                f19 = progress5;
                                                vVar.f57798r.w(i20, f19, vVar.f57789h, vVar.f57788g, vVar.f57794n);
                                                fArr[z16 ? 1 : 0] = (float) Math.toDegrees(fArr[z16 ? 1 : 0]);
                                                r18 = z16;
                                            } else {
                                                f19 = progress5;
                                                boolean z17 = z12;
                                                fArr[z17 ? 1 : 0] = 360.0f;
                                                r18 = z17;
                                            }
                                            fMax2 = Math.max(Math.min(((vVar.f57802v * fAtan2) / fArr[r18]) + f19, 1.0f), 0.0f);
                                            progress6 = qVar2.getProgress();
                                            if (fMax2 != progress6) {
                                                if (progress6 != 0.0f) {
                                                    if (progress6 == 0.0f) {
                                                        z13 = true;
                                                    } else {
                                                        z13 = false;
                                                    }
                                                    qVar2.s(z13);
                                                } else {
                                                    if (progress6 == 0.0f) {
                                                        z13 = true;
                                                    } else {
                                                        z13 = false;
                                                    }
                                                    qVar2.s(z13);
                                                }
                                                qVar2.setProgress(fMax2);
                                                velocityTracker13 = gVar3.f57714a;
                                                if (velocityTracker13 != null) {
                                                    velocityTracker13.computeCurrentVelocity(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                                                }
                                                velocityTracker14 = gVar3.f57714a;
                                                if (velocityTracker14 != null) {
                                                    xVelocity4 = velocityTracker14.getXVelocity();
                                                } else {
                                                    xVelocity4 = 0.0f;
                                                }
                                                velocityTracker15 = gVar3.f57714a;
                                                if (velocityTracker15 != null) {
                                                    yVelocity4 = velocityTracker15.getYVelocity();
                                                } else {
                                                    yVelocity4 = 0.0f;
                                                }
                                                double d12 = yVelocity4;
                                                double d13 = xVelocity4;
                                                qVar2.f57652a0 = (float) Math.toDegrees((float) ((Math.sin(Math.atan2(d12, d13) - dAtan2) * Math.hypot(d12, d13)) / Math.hypot(rawX2, rawY2)));
                                            } else {
                                                qVar2.f57652a0 = 0.0f;
                                            }
                                            vVar.f57796p = motionEvent.getRawX();
                                            vVar.f57797q = motionEvent.getRawY();
                                        }
                                    }
                                } else {
                                    vVar.f57796p = motionEvent.getRawX();
                                    vVar.f57797q = motionEvent.getRawY();
                                    vVar.f57793m = false;
                                }
                            } else {
                                velocityTracker2 = gVar3.f57714a;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.addMovement(motionEvent);
                                }
                                action = motionEvent.getAction();
                                if (action == 0) {
                                    vVar.f57796p = motionEvent.getRawX();
                                    vVar.f57797q = motionEvent.getRawY();
                                    vVar.f57793m = false;
                                } else if (action == 1) {
                                    vVar.f57793m = false;
                                    velocityTracker3 = gVar3.f57714a;
                                    if (velocityTracker3 != null) {
                                        velocityTracker3.computeCurrentVelocity(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                                    }
                                    velocityTracker4 = gVar3.f57714a;
                                    if (velocityTracker4 != null) {
                                        xVelocity = velocityTracker4.getXVelocity();
                                    } else {
                                        xVelocity = 0.0f;
                                    }
                                    velocityTracker5 = gVar3.f57714a;
                                    if (velocityTracker5 != null) {
                                        yVelocity = velocityTracker5.getYVelocity();
                                    } else {
                                        yVelocity = 0.0f;
                                    }
                                    progress = qVar.getProgress();
                                    i11 = vVar.f57785d;
                                    if (i11 != -1) {
                                        vVar.f57798r.w(i11, progress, vVar.f57789h, vVar.f57788g, vVar.f57794n);
                                        c10 = 1;
                                        c11 = 0;
                                    } else {
                                        float fMin = Math.min(qVar.getWidth(), qVar.getHeight());
                                        c10 = 1;
                                        fArr[1] = vVar.l * fMin;
                                        c11 = 0;
                                        fArr[0] = fMin * vVar.f57792k;
                                    }
                                    f10 = vVar.f57792k;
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
                                            qVar.setState(j.FINISHED);
                                        } else {
                                            qVar.setState(j.FINISHED);
                                        }
                                    } else if (0.0f < f13) {
                                        qVar.setState(j.FINISHED);
                                    } else {
                                        qVar.setState(j.FINISHED);
                                    }
                                } else if (action == 2) {
                                    rawY = motionEvent.getRawY() - vVar.f57797q;
                                    rawX = motionEvent.getRawX() - vVar.f57796p;
                                    if (Math.abs((vVar.l * rawY) + (vVar.f57792k * rawX)) <= vVar.f57803x) {
                                        progress2 = qVar.getProgress();
                                        if (!vVar.f57793m) {
                                            vVar.f57793m = true;
                                            qVar.setProgress(progress2);
                                        }
                                        i13 = vVar.f57785d;
                                        if (i13 != -1) {
                                            f14 = progress2;
                                            vVar.f57798r.w(i13, f14, vVar.f57789h, vVar.f57788g, vVar.f57794n);
                                            c12 = 1;
                                            c13 = 0;
                                        } else {
                                            f14 = progress2;
                                            float fMin2 = Math.min(qVar.getWidth(), qVar.getHeight());
                                            c12 = 1;
                                            fArr[1] = vVar.l * fMin2;
                                            c13 = 0;
                                            fArr[0] = fMin2 * vVar.f57792k;
                                        }
                                        if (Math.abs(((vVar.l * fArr[c12]) + (vVar.f57792k * fArr[c13])) * vVar.f57802v) < 0.01d) {
                                            fArr[0] = 0.01f;
                                            fArr[c12] = 0.01f;
                                        }
                                        if (vVar.f57792k != 0.0f) {
                                            f15 = rawX / fArr[0];
                                        } else {
                                            f15 = rawY / fArr[c12];
                                        }
                                        fMax = Math.max(Math.min(f14 + f15, 1.0f), 0.0f);
                                        if (vVar.f57784c == 6) {
                                            fMax = Math.max(fMax, 0.01f);
                                        }
                                        if (vVar.f57784c == 7) {
                                            fMax = Math.min(fMax, 0.99f);
                                        }
                                        progress3 = qVar.getProgress();
                                        if (fMax != progress3) {
                                            if (progress3 != 0.0f) {
                                                if (progress3 == 0.0f) {
                                                    z11 = true;
                                                } else {
                                                    z11 = false;
                                                }
                                                qVar.s(z11);
                                            } else {
                                                if (progress3 == 0.0f) {
                                                    z11 = true;
                                                } else {
                                                    z11 = false;
                                                }
                                                qVar.s(z11);
                                            }
                                            qVar.setProgress(fMax);
                                            velocityTracker6 = gVar3.f57714a;
                                            if (velocityTracker6 != null) {
                                                velocityTracker6.computeCurrentVelocity(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                                            }
                                            velocityTracker7 = gVar3.f57714a;
                                            if (velocityTracker7 != null) {
                                                xVelocity2 = velocityTracker7.getXVelocity();
                                            } else {
                                                xVelocity2 = 0.0f;
                                            }
                                            velocityTracker8 = gVar3.f57714a;
                                            if (velocityTracker8 != null) {
                                                yVelocity2 = velocityTracker8.getYVelocity();
                                            } else {
                                                yVelocity2 = 0.0f;
                                            }
                                            if (vVar.f57792k != 0.0f) {
                                                f16 = xVelocity2 / fArr[0];
                                            } else {
                                                f16 = yVelocity2 / fArr[1];
                                            }
                                            qVar.f57652a0 = f16;
                                        } else {
                                            qVar.f57652a0 = 0.0f;
                                        }
                                        vVar.f57796p = motionEvent.getRawX();
                                        vVar.f57797q = motionEvent.getRawY();
                                    } else {
                                        progress2 = qVar.getProgress();
                                        if (!vVar.f57793m) {
                                            vVar.f57793m = true;
                                            qVar.setProgress(progress2);
                                        }
                                        i13 = vVar.f57785d;
                                        if (i13 != -1) {
                                            f14 = progress2;
                                            vVar.f57798r.w(i13, f14, vVar.f57789h, vVar.f57788g, vVar.f57794n);
                                            c12 = 1;
                                            c13 = 0;
                                        } else {
                                            f14 = progress2;
                                            float fMin3 = Math.min(qVar.getWidth(), qVar.getHeight());
                                            c12 = 1;
                                            fArr[1] = vVar.l * fMin3;
                                            c13 = 0;
                                            fArr[0] = fMin3 * vVar.f57792k;
                                        }
                                        if (Math.abs(((vVar.l * fArr[c12]) + (vVar.f57792k * fArr[c13])) * vVar.f57802v) < 0.01d) {
                                            fArr[0] = 0.01f;
                                            fArr[c12] = 0.01f;
                                        }
                                        if (vVar.f57792k != 0.0f) {
                                            f15 = rawX / fArr[0];
                                        } else {
                                            f15 = rawY / fArr[c12];
                                        }
                                        fMax = Math.max(Math.min(f14 + f15, 1.0f), 0.0f);
                                        if (vVar.f57784c == 6) {
                                            fMax = Math.max(fMax, 0.01f);
                                        }
                                        if (vVar.f57784c == 7) {
                                            fMax = Math.min(fMax, 0.99f);
                                        }
                                        progress3 = qVar.getProgress();
                                        if (fMax != progress3) {
                                            if (progress3 != 0.0f) {
                                                if (progress3 == 0.0f) {
                                                    z11 = true;
                                                } else {
                                                    z11 = false;
                                                }
                                                qVar.s(z11);
                                            } else {
                                                if (progress3 == 0.0f) {
                                                    z11 = true;
                                                } else {
                                                    z11 = false;
                                                }
                                                qVar.s(z11);
                                            }
                                            qVar.setProgress(fMax);
                                            velocityTracker6 = gVar3.f57714a;
                                            if (velocityTracker6 != null) {
                                                velocityTracker6.computeCurrentVelocity(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                                            }
                                            velocityTracker7 = gVar3.f57714a;
                                            if (velocityTracker7 != null) {
                                                xVelocity2 = velocityTracker7.getXVelocity();
                                            } else {
                                                xVelocity2 = 0.0f;
                                            }
                                            velocityTracker8 = gVar3.f57714a;
                                            if (velocityTracker8 != null) {
                                                yVelocity2 = velocityTracker8.getYVelocity();
                                            } else {
                                                yVelocity2 = 0.0f;
                                            }
                                            if (vVar.f57792k != 0.0f) {
                                                f16 = xVelocity2 / fArr[0];
                                            } else {
                                                f16 = yVelocity2 / fArr[1];
                                            }
                                            qVar.f57652a0 = f16;
                                        } else {
                                            qVar.f57652a0 = 0.0f;
                                        }
                                        vVar.f57796p = motionEvent.getRawX();
                                        vVar.f57797q = motionEvent.getRawY();
                                    }
                                }
                            }
                        }
                        sVar2.f57753r = motionEvent.getRawX();
                        sVar2.f57754s = motionEvent.getRawY();
                        if (motionEvent.getAction() == 1) {
                            velocityTracker = gVar.f57714a;
                            if (velocityTracker != null) {
                                velocityTracker.recycle();
                                gVar2 = null;
                                gVar.f57714a = null;
                            } else {
                                gVar2 = null;
                            }
                            sVar2.f57750o = gVar2;
                            i10 = this.f57656c0;
                            if (i10 != -1) {
                                sVar2.a(i10, this);
                            }
                        }
                    }
                }
            } else if (!sVar2.f57748m) {
                bVar = sVar2.f57739c;
                if (bVar != null) {
                    gVar3 = sVar2.f57750o;
                    z10 = vVar.f57791j;
                    fArr = vVar.f57794n;
                    qVar = vVar.f57798r;
                    if (z10) {
                        velocityTracker9 = gVar3.f57714a;
                        if (velocityTracker9 != null) {
                            velocityTracker9.addMovement(motionEvent);
                        }
                        action2 = motionEvent.getAction();
                        if (action2 != 0) {
                            iArr = vVar.f57795o;
                            if (action2 == 1) {
                                vVar.f57793m = false;
                                velocityTracker10 = gVar3.f57714a;
                                if (velocityTracker10 != null) {
                                    velocityTracker10.computeCurrentVelocity(16);
                                }
                                velocityTracker11 = gVar3.f57714a;
                                if (velocityTracker11 != null) {
                                    xVelocity3 = velocityTracker11.getXVelocity();
                                } else {
                                    xVelocity3 = 0.0f;
                                }
                                velocityTracker12 = gVar3.f57714a;
                                if (velocityTracker12 != null) {
                                    yVelocity3 = velocityTracker12.getYVelocity();
                                } else {
                                    yVelocity3 = 0.0f;
                                }
                                progress4 = qVar.getProgress();
                                float width3 = qVar.getWidth() / 2.0f;
                                float height3 = qVar.getHeight() / 2.0f;
                                i14 = vVar.f57790i;
                                if (i14 != -1) {
                                    View viewFindViewById5 = qVar.findViewById(i14);
                                    qVar.getLocationOnScreen(iArr);
                                    right = iArr[0] + ((viewFindViewById5.getRight() + viewFindViewById5.getLeft()) / 2.0f);
                                    f17 = iArr[1];
                                    top = viewFindViewById5.getTop();
                                    bottom = viewFindViewById5.getBottom();
                                } else {
                                    i15 = vVar.f57785d;
                                    if (i15 != -1) {
                                        View viewFindViewById6 = qVar.findViewById(qVar.f57666h0.get(qVar.findViewById(i15)).f57600f.l);
                                        qVar.getLocationOnScreen(iArr);
                                        right = iArr[0] + ((viewFindViewById6.getRight() + viewFindViewById6.getLeft()) / 2.0f);
                                        f17 = iArr[1];
                                        top = viewFindViewById6.getTop();
                                        bottom = viewFindViewById6.getBottom();
                                    } else {
                                        float rawX6 = motionEvent.getRawX() - width3;
                                        float rawY6 = motionEvent.getRawY() - height3;
                                        double degrees4 = Math.toDegrees(Math.atan2(rawY6, rawX6));
                                        i16 = vVar.f57785d;
                                        if (i16 != -1) {
                                            vVar.f57798r.w(i16, progress4, vVar.f57789h, vVar.f57788g, vVar.f57794n);
                                            fArr[1] = (float) Math.toDegrees(fArr[1]);
                                        } else {
                                            fArr[1] = 360.0f;
                                        }
                                        degrees = ((float) (Math.toDegrees(Math.atan2(yVelocity3 + rawY6, xVelocity3 + rawX6)) - degrees4)) * 62.5f;
                                        if (Float.isNaN(degrees)) {
                                            f18 = (((degrees * 3.0f) * vVar.f57802v) / fArr[1]) + progress4;
                                        } else {
                                            f18 = progress4;
                                        }
                                        if (f18 == 0.0f) {
                                            if (0.0f < f18) {
                                                qVar.setState(j.FINISHED);
                                            } else {
                                                qVar.setState(j.FINISHED);
                                            }
                                        } else if (0.0f < f18) {
                                            qVar.setState(j.FINISHED);
                                        } else {
                                            qVar.setState(j.FINISHED);
                                        }
                                    }
                                }
                                float f29 = right;
                                height3 = ((bottom + top) / 2.0f) + f17;
                                width3 = f29;
                                float rawX7 = motionEvent.getRawX() - width3;
                                float rawY7 = motionEvent.getRawY() - height3;
                                double degrees5 = Math.toDegrees(Math.atan2(rawY7, rawX7));
                                i16 = vVar.f57785d;
                                if (i16 != -1) {
                                    vVar.f57798r.w(i16, progress4, vVar.f57789h, vVar.f57788g, vVar.f57794n);
                                    fArr[1] = (float) Math.toDegrees(fArr[1]);
                                } else {
                                    fArr[1] = 360.0f;
                                }
                                degrees = ((float) (Math.toDegrees(Math.atan2(yVelocity3 + rawY7, xVelocity3 + rawX7)) - degrees5)) * 62.5f;
                                if (Float.isNaN(degrees)) {
                                    f18 = (((degrees * 3.0f) * vVar.f57802v) / fArr[1]) + progress4;
                                } else {
                                    f18 = progress4;
                                }
                                if (f18 == 0.0f) {
                                    if (0.0f < f18) {
                                        qVar.setState(j.FINISHED);
                                    } else {
                                        qVar.setState(j.FINISHED);
                                    }
                                } else if (0.0f < f18) {
                                    qVar.setState(j.FINISHED);
                                } else {
                                    qVar.setState(j.FINISHED);
                                }
                            } else if (action2 == 2) {
                                motionEvent.getRawY();
                                motionEvent.getRawX();
                                width = qVar.getWidth() / 2.0f;
                                height = qVar.getHeight() / 2.0f;
                                i18 = vVar.f57790i;
                                if (i18 != -1) {
                                    View viewFindViewById7 = qVar.findViewById(i18);
                                    qVar.getLocationOnScreen(iArr);
                                    float right3 = iArr[0] + ((viewFindViewById7.getRight() + viewFindViewById7.getLeft()) / 2.0f);
                                    height = ((viewFindViewById7.getBottom() + viewFindViewById7.getTop()) / 2.0f) + iArr[1];
                                    width = right3;
                                } else {
                                    i19 = vVar.f57785d;
                                    if (i19 != -1) {
                                        qVar.getLocationOnScreen(iArr);
                                        width = iArr[0] + ((viewFindViewById.getRight() + viewFindViewById.getLeft()) / 2.0f);
                                        height = iArr[1] + ((viewFindViewById.getBottom() + viewFindViewById.getTop()) / 2.0f);
                                    }
                                }
                                rawX2 = motionEvent.getRawX() - width;
                                rawY2 = motionEvent.getRawY() - height;
                                dAtan2 = Math.atan2(motionEvent.getRawY() - height, motionEvent.getRawX() - width);
                                fAtan2 = (float) (((dAtan2 - Math.atan2(vVar.f57797q - height, vVar.f57796p - width)) * 180.0d) / 3.141592653589793d);
                                if (fAtan2 > 330.0f) {
                                    fAtan2 -= 360.0f;
                                } else if (fAtan2 < -330.0f) {
                                    fAtan2 += 360.0f;
                                }
                                if (Math.abs(fAtan2) <= 0.01d) {
                                    progress5 = qVar.getProgress();
                                    if (vVar.f57793m) {
                                        z12 = true;
                                        vVar.f57793m = true;
                                        qVar2 = qVar;
                                        qVar2.setProgress(progress5);
                                    } else {
                                        qVar2 = qVar;
                                        z12 = true;
                                    }
                                    i20 = vVar.f57785d;
                                    if (i20 != -1) {
                                        boolean z18 = z12;
                                        f19 = progress5;
                                        vVar.f57798r.w(i20, f19, vVar.f57789h, vVar.f57788g, vVar.f57794n);
                                        fArr[z18 ? 1 : 0] = (float) Math.toDegrees(fArr[z18 ? 1 : 0]);
                                        r18 = z18;
                                    } else {
                                        f19 = progress5;
                                        boolean z19 = z12;
                                        fArr[z19 ? 1 : 0] = 360.0f;
                                        r18 = z19;
                                    }
                                    fMax2 = Math.max(Math.min(((vVar.f57802v * fAtan2) / fArr[r18]) + f19, 1.0f), 0.0f);
                                    progress6 = qVar2.getProgress();
                                    if (fMax2 != progress6) {
                                        if (progress6 != 0.0f) {
                                            if (progress6 == 0.0f) {
                                                z13 = true;
                                            } else {
                                                z13 = false;
                                            }
                                            qVar2.s(z13);
                                        } else {
                                            if (progress6 == 0.0f) {
                                                z13 = true;
                                            } else {
                                                z13 = false;
                                            }
                                            qVar2.s(z13);
                                        }
                                        qVar2.setProgress(fMax2);
                                        velocityTracker13 = gVar3.f57714a;
                                        if (velocityTracker13 != null) {
                                            velocityTracker13.computeCurrentVelocity(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                                        }
                                        velocityTracker14 = gVar3.f57714a;
                                        if (velocityTracker14 != null) {
                                            xVelocity4 = velocityTracker14.getXVelocity();
                                        } else {
                                            xVelocity4 = 0.0f;
                                        }
                                        velocityTracker15 = gVar3.f57714a;
                                        if (velocityTracker15 != null) {
                                            yVelocity4 = velocityTracker15.getYVelocity();
                                        } else {
                                            yVelocity4 = 0.0f;
                                        }
                                        double d14 = yVelocity4;
                                        double d15 = xVelocity4;
                                        qVar2.f57652a0 = (float) Math.toDegrees((float) ((Math.sin(Math.atan2(d14, d15) - dAtan2) * Math.hypot(d14, d15)) / Math.hypot(rawX2, rawY2)));
                                    } else {
                                        qVar2.f57652a0 = 0.0f;
                                    }
                                    vVar.f57796p = motionEvent.getRawX();
                                    vVar.f57797q = motionEvent.getRawY();
                                } else {
                                    progress5 = qVar.getProgress();
                                    if (vVar.f57793m) {
                                        z12 = true;
                                        vVar.f57793m = true;
                                        qVar2 = qVar;
                                        qVar2.setProgress(progress5);
                                    } else {
                                        qVar2 = qVar;
                                        z12 = true;
                                    }
                                    i20 = vVar.f57785d;
                                    if (i20 != -1) {
                                        boolean z110 = z12;
                                        f19 = progress5;
                                        vVar.f57798r.w(i20, f19, vVar.f57789h, vVar.f57788g, vVar.f57794n);
                                        fArr[z110 ? 1 : 0] = (float) Math.toDegrees(fArr[z110 ? 1 : 0]);
                                        r18 = z110;
                                    } else {
                                        f19 = progress5;
                                        boolean z111 = z12;
                                        fArr[z111 ? 1 : 0] = 360.0f;
                                        r18 = z111;
                                    }
                                    fMax2 = Math.max(Math.min(((vVar.f57802v * fAtan2) / fArr[r18]) + f19, 1.0f), 0.0f);
                                    progress6 = qVar2.getProgress();
                                    if (fMax2 != progress6) {
                                        if (progress6 != 0.0f) {
                                            if (progress6 == 0.0f) {
                                                z13 = true;
                                            } else {
                                                z13 = false;
                                            }
                                            qVar2.s(z13);
                                        } else {
                                            if (progress6 == 0.0f) {
                                                z13 = true;
                                            } else {
                                                z13 = false;
                                            }
                                            qVar2.s(z13);
                                        }
                                        qVar2.setProgress(fMax2);
                                        velocityTracker13 = gVar3.f57714a;
                                        if (velocityTracker13 != null) {
                                            velocityTracker13.computeCurrentVelocity(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                                        }
                                        velocityTracker14 = gVar3.f57714a;
                                        if (velocityTracker14 != null) {
                                            xVelocity4 = velocityTracker14.getXVelocity();
                                        } else {
                                            xVelocity4 = 0.0f;
                                        }
                                        velocityTracker15 = gVar3.f57714a;
                                        if (velocityTracker15 != null) {
                                            yVelocity4 = velocityTracker15.getYVelocity();
                                        } else {
                                            yVelocity4 = 0.0f;
                                        }
                                        double d16 = yVelocity4;
                                        double d17 = xVelocity4;
                                        qVar2.f57652a0 = (float) Math.toDegrees((float) ((Math.sin(Math.atan2(d16, d17) - dAtan2) * Math.hypot(d16, d17)) / Math.hypot(rawX2, rawY2)));
                                    } else {
                                        qVar2.f57652a0 = 0.0f;
                                    }
                                    vVar.f57796p = motionEvent.getRawX();
                                    vVar.f57797q = motionEvent.getRawY();
                                }
                            }
                        } else {
                            vVar.f57796p = motionEvent.getRawX();
                            vVar.f57797q = motionEvent.getRawY();
                            vVar.f57793m = false;
                        }
                    } else {
                        velocityTracker2 = gVar3.f57714a;
                        if (velocityTracker2 != null) {
                            velocityTracker2.addMovement(motionEvent);
                        }
                        action = motionEvent.getAction();
                        if (action == 0) {
                            vVar.f57796p = motionEvent.getRawX();
                            vVar.f57797q = motionEvent.getRawY();
                            vVar.f57793m = false;
                        } else if (action == 1) {
                            vVar.f57793m = false;
                            velocityTracker3 = gVar3.f57714a;
                            if (velocityTracker3 != null) {
                                velocityTracker3.computeCurrentVelocity(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                            }
                            velocityTracker4 = gVar3.f57714a;
                            if (velocityTracker4 != null) {
                                xVelocity = velocityTracker4.getXVelocity();
                            } else {
                                xVelocity = 0.0f;
                            }
                            velocityTracker5 = gVar3.f57714a;
                            if (velocityTracker5 != null) {
                                yVelocity = velocityTracker5.getYVelocity();
                            } else {
                                yVelocity = 0.0f;
                            }
                            progress = qVar.getProgress();
                            i11 = vVar.f57785d;
                            if (i11 != -1) {
                                vVar.f57798r.w(i11, progress, vVar.f57789h, vVar.f57788g, vVar.f57794n);
                                c10 = 1;
                                c11 = 0;
                            } else {
                                float fMin4 = Math.min(qVar.getWidth(), qVar.getHeight());
                                c10 = 1;
                                fArr[1] = vVar.l * fMin4;
                                c11 = 0;
                                fArr[0] = fMin4 * vVar.f57792k;
                            }
                            f10 = vVar.f57792k;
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
                                    qVar.setState(j.FINISHED);
                                } else {
                                    qVar.setState(j.FINISHED);
                                }
                            } else if (0.0f < f13) {
                                qVar.setState(j.FINISHED);
                            } else {
                                qVar.setState(j.FINISHED);
                            }
                        } else if (action == 2) {
                            rawY = motionEvent.getRawY() - vVar.f57797q;
                            rawX = motionEvent.getRawX() - vVar.f57796p;
                            if (Math.abs((vVar.l * rawY) + (vVar.f57792k * rawX)) <= vVar.f57803x) {
                                progress2 = qVar.getProgress();
                                if (!vVar.f57793m) {
                                    vVar.f57793m = true;
                                    qVar.setProgress(progress2);
                                }
                                i13 = vVar.f57785d;
                                if (i13 != -1) {
                                    f14 = progress2;
                                    vVar.f57798r.w(i13, f14, vVar.f57789h, vVar.f57788g, vVar.f57794n);
                                    c12 = 1;
                                    c13 = 0;
                                } else {
                                    f14 = progress2;
                                    float fMin5 = Math.min(qVar.getWidth(), qVar.getHeight());
                                    c12 = 1;
                                    fArr[1] = vVar.l * fMin5;
                                    c13 = 0;
                                    fArr[0] = fMin5 * vVar.f57792k;
                                }
                                if (Math.abs(((vVar.l * fArr[c12]) + (vVar.f57792k * fArr[c13])) * vVar.f57802v) < 0.01d) {
                                    fArr[0] = 0.01f;
                                    fArr[c12] = 0.01f;
                                }
                                if (vVar.f57792k != 0.0f) {
                                    f15 = rawX / fArr[0];
                                } else {
                                    f15 = rawY / fArr[c12];
                                }
                                fMax = Math.max(Math.min(f14 + f15, 1.0f), 0.0f);
                                if (vVar.f57784c == 6) {
                                    fMax = Math.max(fMax, 0.01f);
                                }
                                if (vVar.f57784c == 7) {
                                    fMax = Math.min(fMax, 0.99f);
                                }
                                progress3 = qVar.getProgress();
                                if (fMax != progress3) {
                                    if (progress3 != 0.0f) {
                                        if (progress3 == 0.0f) {
                                            z11 = true;
                                        } else {
                                            z11 = false;
                                        }
                                        qVar.s(z11);
                                    } else {
                                        if (progress3 == 0.0f) {
                                            z11 = true;
                                        } else {
                                            z11 = false;
                                        }
                                        qVar.s(z11);
                                    }
                                    qVar.setProgress(fMax);
                                    velocityTracker6 = gVar3.f57714a;
                                    if (velocityTracker6 != null) {
                                        velocityTracker6.computeCurrentVelocity(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                                    }
                                    velocityTracker7 = gVar3.f57714a;
                                    if (velocityTracker7 != null) {
                                        xVelocity2 = velocityTracker7.getXVelocity();
                                    } else {
                                        xVelocity2 = 0.0f;
                                    }
                                    velocityTracker8 = gVar3.f57714a;
                                    if (velocityTracker8 != null) {
                                        yVelocity2 = velocityTracker8.getYVelocity();
                                    } else {
                                        yVelocity2 = 0.0f;
                                    }
                                    if (vVar.f57792k != 0.0f) {
                                        f16 = xVelocity2 / fArr[0];
                                    } else {
                                        f16 = yVelocity2 / fArr[1];
                                    }
                                    qVar.f57652a0 = f16;
                                } else {
                                    qVar.f57652a0 = 0.0f;
                                }
                                vVar.f57796p = motionEvent.getRawX();
                                vVar.f57797q = motionEvent.getRawY();
                            } else {
                                progress2 = qVar.getProgress();
                                if (!vVar.f57793m) {
                                    vVar.f57793m = true;
                                    qVar.setProgress(progress2);
                                }
                                i13 = vVar.f57785d;
                                if (i13 != -1) {
                                    f14 = progress2;
                                    vVar.f57798r.w(i13, f14, vVar.f57789h, vVar.f57788g, vVar.f57794n);
                                    c12 = 1;
                                    c13 = 0;
                                } else {
                                    f14 = progress2;
                                    float fMin6 = Math.min(qVar.getWidth(), qVar.getHeight());
                                    c12 = 1;
                                    fArr[1] = vVar.l * fMin6;
                                    c13 = 0;
                                    fArr[0] = fMin6 * vVar.f57792k;
                                }
                                if (Math.abs(((vVar.l * fArr[c12]) + (vVar.f57792k * fArr[c13])) * vVar.f57802v) < 0.01d) {
                                    fArr[0] = 0.01f;
                                    fArr[c12] = 0.01f;
                                }
                                if (vVar.f57792k != 0.0f) {
                                    f15 = rawX / fArr[0];
                                } else {
                                    f15 = rawY / fArr[c12];
                                }
                                fMax = Math.max(Math.min(f14 + f15, 1.0f), 0.0f);
                                if (vVar.f57784c == 6) {
                                    fMax = Math.max(fMax, 0.01f);
                                }
                                if (vVar.f57784c == 7) {
                                    fMax = Math.min(fMax, 0.99f);
                                }
                                progress3 = qVar.getProgress();
                                if (fMax != progress3) {
                                    if (progress3 != 0.0f) {
                                        if (progress3 == 0.0f) {
                                            z11 = true;
                                        } else {
                                            z11 = false;
                                        }
                                        qVar.s(z11);
                                    } else {
                                        if (progress3 == 0.0f) {
                                            z11 = true;
                                        } else {
                                            z11 = false;
                                        }
                                        qVar.s(z11);
                                    }
                                    qVar.setProgress(fMax);
                                    velocityTracker6 = gVar3.f57714a;
                                    if (velocityTracker6 != null) {
                                        velocityTracker6.computeCurrentVelocity(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                                    }
                                    velocityTracker7 = gVar3.f57714a;
                                    if (velocityTracker7 != null) {
                                        xVelocity2 = velocityTracker7.getXVelocity();
                                    } else {
                                        xVelocity2 = 0.0f;
                                    }
                                    velocityTracker8 = gVar3.f57714a;
                                    if (velocityTracker8 != null) {
                                        yVelocity2 = velocityTracker8.getYVelocity();
                                    } else {
                                        yVelocity2 = 0.0f;
                                    }
                                    if (vVar.f57792k != 0.0f) {
                                        f16 = xVelocity2 / fArr[0];
                                    } else {
                                        f16 = yVelocity2 / fArr[1];
                                    }
                                    qVar.f57652a0 = f16;
                                } else {
                                    qVar.f57652a0 = 0.0f;
                                }
                                vVar.f57796p = motionEvent.getRawX();
                                vVar.f57797q = motionEvent.getRawY();
                            }
                        }
                    }
                }
                sVar2.f57753r = motionEvent.getRawX();
                sVar2.f57754s = motionEvent.getRawY();
                if (motionEvent.getAction() == 1) {
                    velocityTracker = gVar.f57714a;
                    if (velocityTracker != null) {
                        velocityTracker.recycle();
                        gVar2 = null;
                        gVar.f57714a = null;
                    } else {
                        gVar2 = null;
                    }
                    sVar2.f57750o = gVar2;
                    i10 = this.f57656c0;
                    if (i10 != -1) {
                        sVar2.a(i10, this);
                    }
                }
            }
        } else if (!sVar2.f57748m) {
            bVar = sVar2.f57739c;
            if (bVar != null && (vVar = bVar.l) != null && !sVar2.f57749n) {
                gVar3 = sVar2.f57750o;
                z10 = vVar.f57791j;
                fArr = vVar.f57794n;
                qVar = vVar.f57798r;
                if (z10) {
                    velocityTracker9 = gVar3.f57714a;
                    if (velocityTracker9 != null) {
                        velocityTracker9.addMovement(motionEvent);
                    }
                    action2 = motionEvent.getAction();
                    if (action2 != 0) {
                        iArr = vVar.f57795o;
                        if (action2 == 1) {
                            vVar.f57793m = false;
                            velocityTracker10 = gVar3.f57714a;
                            if (velocityTracker10 != null) {
                                velocityTracker10.computeCurrentVelocity(16);
                            }
                            velocityTracker11 = gVar3.f57714a;
                            if (velocityTracker11 != null) {
                                xVelocity3 = velocityTracker11.getXVelocity();
                            } else {
                                xVelocity3 = 0.0f;
                            }
                            velocityTracker12 = gVar3.f57714a;
                            if (velocityTracker12 != null) {
                                yVelocity3 = velocityTracker12.getYVelocity();
                            } else {
                                yVelocity3 = 0.0f;
                            }
                            progress4 = qVar.getProgress();
                            float width4 = qVar.getWidth() / 2.0f;
                            float height4 = qVar.getHeight() / 2.0f;
                            i14 = vVar.f57790i;
                            if (i14 != -1) {
                                View viewFindViewById8 = qVar.findViewById(i14);
                                qVar.getLocationOnScreen(iArr);
                                right = iArr[0] + ((viewFindViewById8.getRight() + viewFindViewById8.getLeft()) / 2.0f);
                                f17 = iArr[1];
                                top = viewFindViewById8.getTop();
                                bottom = viewFindViewById8.getBottom();
                            } else {
                                i15 = vVar.f57785d;
                                if (i15 != -1) {
                                    View viewFindViewById9 = qVar.findViewById(qVar.f57666h0.get(qVar.findViewById(i15)).f57600f.l);
                                    qVar.getLocationOnScreen(iArr);
                                    right = iArr[0] + ((viewFindViewById9.getRight() + viewFindViewById9.getLeft()) / 2.0f);
                                    f17 = iArr[1];
                                    top = viewFindViewById9.getTop();
                                    bottom = viewFindViewById9.getBottom();
                                } else {
                                    float rawX8 = motionEvent.getRawX() - width4;
                                    float rawY8 = motionEvent.getRawY() - height4;
                                    double degrees6 = Math.toDegrees(Math.atan2(rawY8, rawX8));
                                    i16 = vVar.f57785d;
                                    if (i16 != -1) {
                                        vVar.f57798r.w(i16, progress4, vVar.f57789h, vVar.f57788g, vVar.f57794n);
                                        fArr[1] = (float) Math.toDegrees(fArr[1]);
                                    } else {
                                        fArr[1] = 360.0f;
                                    }
                                    degrees = ((float) (Math.toDegrees(Math.atan2(yVelocity3 + rawY8, xVelocity3 + rawX8)) - degrees6)) * 62.5f;
                                    if (Float.isNaN(degrees)) {
                                        f18 = (((degrees * 3.0f) * vVar.f57802v) / fArr[1]) + progress4;
                                    } else {
                                        f18 = progress4;
                                    }
                                    if (f18 == 0.0f && f18 != 1.0f && (i17 = vVar.f57784c) != 3) {
                                        float fAbs2 = (degrees * vVar.f57802v) / fArr[1];
                                        float f30 = ((double) f18) < 0.5d ? 0.0f : 1.0f;
                                        if (i17 == 6) {
                                            if (progress4 + fAbs2 < 0.0f) {
                                                fAbs2 = Math.abs(fAbs2);
                                            }
                                            f30 = 1.0f;
                                        }
                                        if (vVar.f57784c == 7) {
                                            if (progress4 + fAbs2 > 1.0f) {
                                                fAbs2 = -Math.abs(fAbs2);
                                            }
                                            f30 = 0.0f;
                                        }
                                        qVar.F(f30, fAbs2 * 3.0f, vVar.f57784c);
                                        if (0.0f >= progress4 || 1.0f <= progress4) {
                                            qVar.setState(j.FINISHED);
                                        }
                                    } else if (0.0f < f18 || 1.0f <= f18) {
                                        qVar.setState(j.FINISHED);
                                    }
                                }
                            }
                            float f210 = right;
                            height4 = ((bottom + top) / 2.0f) + f17;
                            width4 = f210;
                            float rawX9 = motionEvent.getRawX() - width4;
                            float rawY9 = motionEvent.getRawY() - height4;
                            double degrees7 = Math.toDegrees(Math.atan2(rawY9, rawX9));
                            i16 = vVar.f57785d;
                            if (i16 != -1) {
                                vVar.f57798r.w(i16, progress4, vVar.f57789h, vVar.f57788g, vVar.f57794n);
                                fArr[1] = (float) Math.toDegrees(fArr[1]);
                            } else {
                                fArr[1] = 360.0f;
                            }
                            degrees = ((float) (Math.toDegrees(Math.atan2(yVelocity3 + rawY9, xVelocity3 + rawX9)) - degrees7)) * 62.5f;
                            if (Float.isNaN(degrees)) {
                                f18 = (((degrees * 3.0f) * vVar.f57802v) / fArr[1]) + progress4;
                            } else {
                                f18 = progress4;
                            }
                            if (f18 == 0.0f) {
                                if (0.0f < f18) {
                                    qVar.setState(j.FINISHED);
                                } else {
                                    qVar.setState(j.FINISHED);
                                }
                            } else if (0.0f < f18) {
                                qVar.setState(j.FINISHED);
                            } else {
                                qVar.setState(j.FINISHED);
                            }
                        } else if (action2 == 2) {
                            motionEvent.getRawY();
                            motionEvent.getRawX();
                            width = qVar.getWidth() / 2.0f;
                            height = qVar.getHeight() / 2.0f;
                            i18 = vVar.f57790i;
                            if (i18 != -1) {
                                View viewFindViewById10 = qVar.findViewById(i18);
                                qVar.getLocationOnScreen(iArr);
                                float right4 = iArr[0] + ((viewFindViewById10.getRight() + viewFindViewById10.getLeft()) / 2.0f);
                                height = ((viewFindViewById10.getBottom() + viewFindViewById10.getTop()) / 2.0f) + iArr[1];
                                width = right4;
                            } else {
                                i19 = vVar.f57785d;
                                if (i19 != -1 && (viewFindViewById = qVar.findViewById(qVar.f57666h0.get(qVar.findViewById(i19)).f57600f.l)) != null) {
                                    qVar.getLocationOnScreen(iArr);
                                    width = iArr[0] + ((viewFindViewById.getRight() + viewFindViewById.getLeft()) / 2.0f);
                                    height = iArr[1] + ((viewFindViewById.getBottom() + viewFindViewById.getTop()) / 2.0f);
                                }
                            }
                            rawX2 = motionEvent.getRawX() - width;
                            rawY2 = motionEvent.getRawY() - height;
                            dAtan2 = Math.atan2(motionEvent.getRawY() - height, motionEvent.getRawX() - width);
                            fAtan2 = (float) (((dAtan2 - Math.atan2(vVar.f57797q - height, vVar.f57796p - width)) * 180.0d) / 3.141592653589793d);
                            if (fAtan2 > 330.0f) {
                                fAtan2 -= 360.0f;
                            } else if (fAtan2 < -330.0f) {
                                fAtan2 += 360.0f;
                            }
                            if (Math.abs(fAtan2) <= 0.01d || vVar.f57793m) {
                                progress5 = qVar.getProgress();
                                if (vVar.f57793m) {
                                    z12 = true;
                                    vVar.f57793m = true;
                                    qVar2 = qVar;
                                    qVar2.setProgress(progress5);
                                } else {
                                    qVar2 = qVar;
                                    z12 = true;
                                }
                                i20 = vVar.f57785d;
                                if (i20 != -1) {
                                    boolean z112 = z12;
                                    f19 = progress5;
                                    vVar.f57798r.w(i20, f19, vVar.f57789h, vVar.f57788g, vVar.f57794n);
                                    fArr[z112 ? 1 : 0] = (float) Math.toDegrees(fArr[z112 ? 1 : 0]);
                                    r18 = z112;
                                } else {
                                    f19 = progress5;
                                    boolean z113 = z12;
                                    fArr[z113 ? 1 : 0] = 360.0f;
                                    r18 = z113;
                                }
                                fMax2 = Math.max(Math.min(((vVar.f57802v * fAtan2) / fArr[r18]) + f19, 1.0f), 0.0f);
                                progress6 = qVar2.getProgress();
                                if (fMax2 != progress6) {
                                    if (progress6 != 0.0f || progress6 == 1.0f) {
                                        if (progress6 == 0.0f) {
                                            z13 = true;
                                        } else {
                                            z13 = false;
                                        }
                                        qVar2.s(z13);
                                    }
                                    qVar2.setProgress(fMax2);
                                    velocityTracker13 = gVar3.f57714a;
                                    if (velocityTracker13 != null) {
                                        velocityTracker13.computeCurrentVelocity(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                                    }
                                    velocityTracker14 = gVar3.f57714a;
                                    if (velocityTracker14 != null) {
                                        xVelocity4 = velocityTracker14.getXVelocity();
                                    } else {
                                        xVelocity4 = 0.0f;
                                    }
                                    velocityTracker15 = gVar3.f57714a;
                                    if (velocityTracker15 != null) {
                                        yVelocity4 = velocityTracker15.getYVelocity();
                                    } else {
                                        yVelocity4 = 0.0f;
                                    }
                                    double d18 = yVelocity4;
                                    double d19 = xVelocity4;
                                    qVar2.f57652a0 = (float) Math.toDegrees((float) ((Math.sin(Math.atan2(d18, d19) - dAtan2) * Math.hypot(d18, d19)) / Math.hypot(rawX2, rawY2)));
                                } else {
                                    qVar2.f57652a0 = 0.0f;
                                }
                                vVar.f57796p = motionEvent.getRawX();
                                vVar.f57797q = motionEvent.getRawY();
                            }
                        }
                    } else {
                        vVar.f57796p = motionEvent.getRawX();
                        vVar.f57797q = motionEvent.getRawY();
                        vVar.f57793m = false;
                    }
                } else {
                    velocityTracker2 = gVar3.f57714a;
                    if (velocityTracker2 != null) {
                        velocityTracker2.addMovement(motionEvent);
                    }
                    action = motionEvent.getAction();
                    if (action == 0) {
                        vVar.f57796p = motionEvent.getRawX();
                        vVar.f57797q = motionEvent.getRawY();
                        vVar.f57793m = false;
                    } else if (action == 1) {
                        vVar.f57793m = false;
                        velocityTracker3 = gVar3.f57714a;
                        if (velocityTracker3 != null) {
                            velocityTracker3.computeCurrentVelocity(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                        }
                        velocityTracker4 = gVar3.f57714a;
                        if (velocityTracker4 != null) {
                            xVelocity = velocityTracker4.getXVelocity();
                        } else {
                            xVelocity = 0.0f;
                        }
                        velocityTracker5 = gVar3.f57714a;
                        if (velocityTracker5 != null) {
                            yVelocity = velocityTracker5.getYVelocity();
                        } else {
                            yVelocity = 0.0f;
                        }
                        progress = qVar.getProgress();
                        i11 = vVar.f57785d;
                        if (i11 != -1) {
                            vVar.f57798r.w(i11, progress, vVar.f57789h, vVar.f57788g, vVar.f57794n);
                            c10 = 1;
                            c11 = 0;
                        } else {
                            float fMin7 = Math.min(qVar.getWidth(), qVar.getHeight());
                            c10 = 1;
                            fArr[1] = vVar.l * fMin7;
                            c11 = 0;
                            fArr[0] = fMin7 * vVar.f57792k;
                        }
                        f10 = vVar.f57792k;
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
                        if (f13 == 0.0f && f13 != 1.0f && (i12 = vVar.f57784c) != 3) {
                            float f31 = ((double) f13) < 0.5d ? 0.0f : 1.0f;
                            if (i12 == 6) {
                                if (progress + fAbs < 0.0f) {
                                    fAbs = Math.abs(fAbs);
                                }
                                f31 = 1.0f;
                            }
                            if (vVar.f57784c == 7) {
                                if (progress + fAbs > 1.0f) {
                                    fAbs = -Math.abs(fAbs);
                                }
                                f31 = 0.0f;
                            }
                            qVar.F(f31, fAbs, vVar.f57784c);
                            if (0.0f >= progress || 1.0f <= progress) {
                                qVar.setState(j.FINISHED);
                            }
                        } else if (0.0f < f13 || 1.0f <= f13) {
                            qVar.setState(j.FINISHED);
                        }
                    } else if (action == 2) {
                        rawY = motionEvent.getRawY() - vVar.f57797q;
                        rawX = motionEvent.getRawX() - vVar.f57796p;
                        if (Math.abs((vVar.l * rawY) + (vVar.f57792k * rawX)) <= vVar.f57803x || vVar.f57793m) {
                            progress2 = qVar.getProgress();
                            if (!vVar.f57793m) {
                                vVar.f57793m = true;
                                qVar.setProgress(progress2);
                            }
                            i13 = vVar.f57785d;
                            if (i13 != -1) {
                                f14 = progress2;
                                vVar.f57798r.w(i13, f14, vVar.f57789h, vVar.f57788g, vVar.f57794n);
                                c12 = 1;
                                c13 = 0;
                            } else {
                                f14 = progress2;
                                float fMin8 = Math.min(qVar.getWidth(), qVar.getHeight());
                                c12 = 1;
                                fArr[1] = vVar.l * fMin8;
                                c13 = 0;
                                fArr[0] = fMin8 * vVar.f57792k;
                            }
                            if (Math.abs(((vVar.l * fArr[c12]) + (vVar.f57792k * fArr[c13])) * vVar.f57802v) < 0.01d) {
                                fArr[0] = 0.01f;
                                fArr[c12] = 0.01f;
                            }
                            if (vVar.f57792k != 0.0f) {
                                f15 = rawX / fArr[0];
                            } else {
                                f15 = rawY / fArr[c12];
                            }
                            fMax = Math.max(Math.min(f14 + f15, 1.0f), 0.0f);
                            if (vVar.f57784c == 6) {
                                fMax = Math.max(fMax, 0.01f);
                            }
                            if (vVar.f57784c == 7) {
                                fMax = Math.min(fMax, 0.99f);
                            }
                            progress3 = qVar.getProgress();
                            if (fMax != progress3) {
                                if (progress3 != 0.0f || progress3 == 1.0f) {
                                    if (progress3 == 0.0f) {
                                        z11 = true;
                                    } else {
                                        z11 = false;
                                    }
                                    qVar.s(z11);
                                }
                                qVar.setProgress(fMax);
                                velocityTracker6 = gVar3.f57714a;
                                if (velocityTracker6 != null) {
                                    velocityTracker6.computeCurrentVelocity(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                                }
                                velocityTracker7 = gVar3.f57714a;
                                if (velocityTracker7 != null) {
                                    xVelocity2 = velocityTracker7.getXVelocity();
                                } else {
                                    xVelocity2 = 0.0f;
                                }
                                velocityTracker8 = gVar3.f57714a;
                                if (velocityTracker8 != null) {
                                    yVelocity2 = velocityTracker8.getYVelocity();
                                } else {
                                    yVelocity2 = 0.0f;
                                }
                                if (vVar.f57792k != 0.0f) {
                                    f16 = xVelocity2 / fArr[0];
                                } else {
                                    f16 = yVelocity2 / fArr[1];
                                }
                                qVar.f57652a0 = f16;
                            } else {
                                qVar.f57652a0 = 0.0f;
                            }
                            vVar.f57796p = motionEvent.getRawX();
                            vVar.f57797q = motionEvent.getRawY();
                        }
                    }
                }
            }
            sVar2.f57753r = motionEvent.getRawX();
            sVar2.f57754s = motionEvent.getRawY();
            if (motionEvent.getAction() == 1 && (gVar = sVar2.f57750o) != null) {
                velocityTracker = gVar.f57714a;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    gVar2 = null;
                    gVar.f57714a = null;
                } else {
                    gVar2 = null;
                }
                sVar2.f57750o = gVar2;
                i10 = this.f57656c0;
                if (i10 != -1) {
                    sVar2.a(i10, this);
                }
            }
        }
        s.b bVar6 = this.f57643U.f57739c;
        if ((bVar6.f57772r & 4) != 0) {
            return bVar6.l.f57793m;
        }
        return true;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof o) {
            o oVar = (o) view;
            if (this.f57630H0 == null) {
                this.f57630H0 = new CopyOnWriteArrayList<>();
            }
            this.f57630H0.add(oVar);
            if (oVar.f57619j) {
                if (this.f57628F0 == null) {
                    this.f57628F0 = new ArrayList<>();
                }
                this.f57628F0.add(oVar);
            }
            if (oVar.f57620k) {
                if (this.f57629G0 == null) {
                    this.f57629G0 = new ArrayList<>();
                }
                this.f57629G0.add(oVar);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        ArrayList<o> arrayList = this.f57628F0;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        ArrayList<o> arrayList2 = this.f57629G0;
        if (arrayList2 != null) {
            arrayList2.remove(view);
        }
    }

    public final void r(float f10) {
        s sVar = this.f57643U;
        if (sVar == null) {
            return;
        }
        float f11 = this.f57671l0;
        float f12 = this.f57670k0;
        if (f11 != f12 && this.f57674o0) {
            this.f57671l0 = f12;
        }
        float f13 = this.f57671l0;
        if (f13 == f10) {
            return;
        }
        this.f57679t0 = false;
        this.f57673n0 = f10;
        s.b bVar = sVar.f57739c;
        this.f57669j0 = (bVar != null ? bVar.f57763h : sVar.f57746j) / 1000.0f;
        setProgress(f10);
        this.f57645V = null;
        this.f57647W = this.f57643U.d();
        this.f57674o0 = false;
        this.f57668i0 = getNanoTime();
        this.f57675p0 = true;
        this.f57670k0 = f13;
        this.f57671l0 = f13;
        invalidate();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        s sVar;
        s.b bVar;
        if (!this.f57636N0 && this.f57656c0 == -1 && (sVar = this.f57643U) != null && (bVar = sVar.f57739c) != null) {
            int i10 = bVar.f57771q;
            if (i10 == 0) {
                return;
            }
            if (i10 == 2) {
                int childCount = getChildCount();
                for (int i11 = 0; i11 < childCount; i11++) {
                    this.f57666h0.get(getChildAt(i11)).f57598d = true;
                }
                return;
            }
        }
        super.requestLayout();
    }

    public final void s(boolean z10) {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            n nVar = this.f57666h0.get(getChildAt(i10));
            if (nVar != null && com.apple.android.music.metrics.b.ACTION_CONTEXT_BUTTON.equals(p113f2.a.c(nVar.f57596b)) && nVar.f57587A != null) {
                int i11 = 0;
                while (true) {
                    k[] kVarArr = nVar.f57587A;
                    if (i11 < kVarArr.length) {
                        kVarArr[i11].g(nVar.f57596b, z10 ? -100.0f : 100.0f);
                        i11++;
                    }
                }
            }
        }
    }

    public void setDebugMode(int i10) {
        this.f57677r0 = i10;
        invalidate();
    }

    public void setDelayedApplicationOfInitialState(boolean z10) {
        this.f57653a1 = z10;
    }

    public void setInteractionEnabled(boolean z10) {
        this.f57664g0 = z10;
    }

    public void setInterpolatedProgress(float f10) {
        if (this.f57643U != null) {
            setState(j.MOVING);
            Interpolator interpolatorD = this.f57643U.d();
            if (interpolatorD != null) {
                setProgress(interpolatorD.getInterpolation(f10));
                return;
            }
        }
        setProgress(f10);
    }

    public void setOnHide(float f10) {
        ArrayList<o> arrayList = this.f57629G0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f57629G0.get(i10).setProgress(f10);
            }
        }
    }

    public void setOnShow(float f10) {
        ArrayList<o> arrayList = this.f57628F0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f57628F0.get(i10).setProgress(f10);
            }
        }
    }

    public void setProgress(float f10) {
        if (f10 >= 0.0f) {
            int i10 = (f10 > 1.0f ? 1 : (f10 == 1.0f ? 0 : -1));
        }
        if (!super.isAttachedToWindow()) {
            if (this.f57649X0 == null) {
                this.f57649X0 = new h();
            }
            this.f57649X0.f57715a = f10;
            return;
        }
        if (f10 <= 0.0f) {
            if (this.f57671l0 == 1.0f && this.f57656c0 == this.f57658d0) {
                setState(j.MOVING);
            }
            this.f57656c0 = this.f57654b0;
            if (this.f57671l0 == 0.0f) {
                setState(j.FINISHED);
            }
        } else if (f10 >= 1.0f) {
            if (this.f57671l0 == 0.0f && this.f57656c0 == this.f57654b0) {
                setState(j.MOVING);
            }
            this.f57656c0 = this.f57658d0;
            if (this.f57671l0 == 1.0f) {
                setState(j.FINISHED);
            }
        } else {
            this.f57656c0 = -1;
            setState(j.MOVING);
        }
        if (this.f57643U == null) {
            return;
        }
        this.f57674o0 = true;
        this.f57673n0 = f10;
        this.f57670k0 = f10;
        this.f57672m0 = -1L;
        this.f57668i0 = -1L;
        this.f57645V = null;
        this.f57675p0 = true;
        invalidate();
    }

    public void setScene(s sVar) {
        v vVar;
        this.f57643U = sVar;
        boolean zF = f();
        sVar.f57751p = zF;
        s.b bVar = sVar.f57739c;
        if (bVar != null && (vVar = bVar.l) != null) {
            vVar.c(zF);
        }
        B();
    }

    public void setStartState(int i10) {
        if (super.isAttachedToWindow()) {
            this.f57656c0 = i10;
            return;
        }
        if (this.f57649X0 == null) {
            this.f57649X0 = new h();
        }
        h hVar = this.f57649X0;
        hVar.f57717c = i10;
        hVar.f57718d = i10;
    }

    public void setState(j jVar) {
        j jVar2 = j.FINISHED;
        if (jVar == jVar2 && this.f57656c0 == -1) {
            return;
        }
        j jVar3 = this.f57655b1;
        this.f57655b1 = jVar;
        j jVar4 = j.MOVING;
        if (jVar3 == jVar4 && jVar == jVar4) {
            u();
        }
        int i10 = c.f57688a[jVar3.ordinal()];
        if (i10 != 1 && i10 != 2) {
            if (i10 == 3 && jVar == jVar2) {
                v();
                return;
            }
            return;
        }
        if (jVar == jVar4) {
            u();
        }
        if (jVar == jVar2) {
            v();
        }
    }

    public void setTransition(int i10) {
        s.b next;
        float f10;
        s sVar = this.f57643U;
        if (sVar != null) {
            Iterator<s.b> it = sVar.f57740d.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (next.f57756a != i10);
            this.f57654b0 = next.f57759d;
            this.f57658d0 = next.f57758c;
            if (!super.isAttachedToWindow()) {
                if (this.f57649X0 == null) {
                    this.f57649X0 = new h();
                }
                h hVar = this.f57649X0;
                hVar.f57717c = this.f57654b0;
                hVar.f57718d = this.f57658d0;
                return;
            }
            int i11 = this.f57656c0;
            if (i11 == this.f57654b0) {
                f10 = 0.0f;
            } else {
                f10 = i11 == this.f57658d0 ? 1.0f : Float.NaN;
            }
            s sVar2 = this.f57643U;
            sVar2.f57739c = next;
            v vVar = next.l;
            if (vVar != null) {
                vVar.c(sVar2.f57751p);
            }
            this.f57657c1.e(this.f57643U.b(this.f57654b0), this.f57643U.b(this.f57658d0));
            B();
            if (this.f57671l0 != f10) {
                if (f10 == 0.0f) {
                    s(true);
                    this.f57643U.b(this.f57654b0).b(this);
                } else if (f10 == 1.0f) {
                    s(false);
                    this.f57643U.b(this.f57658d0).b(this);
                }
            }
            this.f57671l0 = Float.isNaN(f10) ? 0.0f : f10;
            if (!Float.isNaN(f10)) {
                setProgress(f10);
            } else {
                p113f2.a.a();
                r(0.0f);
            }
        }
    }

    public void setTransitionDuration(int i10) {
        s sVar = this.f57643U;
        if (sVar == null) {
            return;
        }
        s.b bVar = sVar.f57739c;
        if (bVar != null) {
            bVar.f57763h = Math.max(i10, 8);
        } else {
            sVar.f57746j = i10;
        }
    }

    public void setTransitionListener(i iVar) {
        this.f57676q0 = iVar;
    }

    public void setTransitionState(Bundle bundle) {
        if (this.f57649X0 == null) {
            this.f57649X0 = new h();
        }
        h hVar = this.f57649X0;
        hVar.getClass();
        hVar.f57715a = bundle.getFloat("motion.progress");
        hVar.f57716b = bundle.getFloat("motion.velocity");
        hVar.f57717c = bundle.getInt("motion.StartState");
        hVar.f57718d = bundle.getInt("motion.EndState");
        if (super.isAttachedToWindow()) {
            this.f57649X0.a();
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
    public final void t(boolean z10) {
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
        n nVar;
        boolean z12;
        if (this.f57672m0 == -1) {
            this.f57672m0 = getNanoTime();
        }
        float f10 = this.f57671l0;
        if (f10 > 0.0f && f10 < 1.0f) {
            this.f57656c0 = -1;
        }
        boolean z13 = false;
        if (this.f57627E0 || (this.f57675p0 && (z10 || this.f57673n0 != f10))) {
            float fSignum = Math.signum(this.f57673n0 - f10);
            long nanoTime2 = getNanoTime();
            p pVar = this.f57645V;
            float f11 = pVar == null ? (((nanoTime2 - this.f57672m0) * fSignum) * 1.0E-9f) / this.f57669j0 : 0.0f;
            float f12 = this.f57671l0 + f11;
            if (this.f57674o0) {
                f12 = this.f57673n0;
            }
            if ((fSignum <= 0.0f || f12 < this.f57673n0) && (fSignum > 0.0f || f12 > this.f57673n0)) {
                z11 = false;
            } else {
                f12 = this.f57673n0;
                this.f57675p0 = false;
                z11 = true;
            }
            this.f57671l0 = f12;
            this.f57670k0 = f12;
            this.f57672m0 = nanoTime2;
            if (pVar == null || z11) {
                this.f57652a0 = f11;
            } else {
                if (this.f57679t0) {
                    float interpolation2 = pVar.getInterpolation((nanoTime2 - this.f57668i0) * 1.0E-9f);
                    p pVar2 = this.f57645V;
                    p092e2.b bVar = this.f57680u0;
                    c10 = pVar2 == bVar ? bVar.f57083c.b() ? (char) 2 : (char) 1 : (char) 0;
                    this.f57671l0 = interpolation2;
                    this.f57672m0 = nanoTime2;
                    p pVar3 = this.f57645V;
                    if (pVar3 != null) {
                        float fA = pVar3.a();
                        this.f57652a0 = fA;
                        if (Math.abs(fA) * this.f57669j0 <= 1.0E-5f && c10 == 2) {
                            this.f57675p0 = false;
                        }
                        if (fA > 0.0f && interpolation2 >= 1.0f) {
                            this.f57671l0 = 1.0f;
                            this.f57675p0 = false;
                            interpolation2 = 1.0f;
                        }
                        if (fA >= 0.0f || interpolation2 > 0.0f) {
                            f12 = interpolation2;
                        } else {
                            this.f57671l0 = 0.0f;
                            this.f57675p0 = false;
                            f12 = 0.0f;
                        }
                    } else {
                        f12 = interpolation2;
                    }
                } else {
                    float interpolation3 = pVar.getInterpolation(f12);
                    p pVar4 = this.f57645V;
                    if (pVar4 != null) {
                        this.f57652a0 = pVar4.a();
                    } else {
                        this.f57652a0 = ((pVar4.getInterpolation(f12 + f11) - interpolation3) * fSignum) / f11;
                    }
                    f12 = interpolation3;
                }
                if (Math.abs(this.f57652a0) > 1.0E-5f) {
                    setState(j.MOVING);
                }
                if (c10 != 1) {
                    if ((fSignum <= 0.0f && f12 >= this.f57673n0) || (fSignum <= 0.0f && f12 <= this.f57673n0)) {
                        f12 = this.f57673n0;
                        this.f57675p0 = false;
                    }
                    if (f12 < 1.0f || f12 <= 0.0f) {
                        this.f57675p0 = false;
                        setState(j.FINISHED);
                    }
                }
                childCount = getChildCount();
                this.f57627E0 = false;
                nanoTime = getNanoTime();
                this.f57644U0 = f12;
                interpolator = this.f57647W;
                if (interpolator == null) {
                    interpolation = f12;
                } else {
                    interpolation = interpolator.getInterpolation(f12);
                }
                interpolator2 = this.f57647W;
                if (interpolator2 != null) {
                    float interpolation4 = interpolator2.getInterpolation((fSignum / this.f57669j0) + f12);
                    this.f57652a0 = interpolation4;
                    this.f57652a0 = interpolation4 - this.f57647W.getInterpolation(f12);
                }
                for (i10 = 0; i10 < childCount; i10++) {
                    childAt = getChildAt(i10);
                    nVar = this.f57666h0.get(childAt);
                    if (nVar != null) {
                        this.f57627E0 = nVar.d(interpolation, nanoTime, this.f57646V0, childAt) | this.f57627E0;
                    }
                }
                boolean z14 = (fSignum <= 0.0f && f12 >= this.f57673n0) || (fSignum <= 0.0f && f12 <= this.f57673n0);
                if (!this.f57627E0 && !this.f57675p0 && z14) {
                    setState(j.FINISHED);
                }
                if (this.f57636N0) {
                    requestLayout();
                }
                this.f57627E0 = (!z14) | this.f57627E0;
                if (f12 <= 0.0f && (i13 = this.f57654b0) != -1 && this.f57656c0 != i13) {
                    this.f57656c0 = i13;
                    this.f57643U.b(i13).a(this);
                    setState(j.FINISHED);
                    z13 = true;
                }
                if (f12 >= 1.0d) {
                    i11 = this.f57656c0;
                    i12 = this.f57658d0;
                    if (i11 != i12) {
                        this.f57656c0 = i12;
                        this.f57643U.b(i12).a(this);
                        setState(j.FINISHED);
                        z13 = true;
                    }
                }
                if (!this.f57627E0 || this.f57675p0) {
                    invalidate();
                } else if ((fSignum > 0.0f && f12 == 1.0f) || (fSignum < 0.0f && f12 == 0.0f)) {
                    setState(j.FINISHED);
                }
                if (!this.f57627E0 && !this.f57675p0 && ((fSignum > 0.0f && f12 == 1.0f) || (fSignum < 0.0f && f12 == 0.0f))) {
                    z();
                }
            }
            c10 = 0;
            if (Math.abs(this.f57652a0) > 1.0E-5f) {
                setState(j.MOVING);
            }
            if (c10 != 1) {
                if (fSignum <= 0.0f) {
                    f12 = this.f57673n0;
                    this.f57675p0 = false;
                } else {
                    f12 = this.f57673n0;
                    this.f57675p0 = false;
                }
                if (f12 < 1.0f) {
                    this.f57675p0 = false;
                    setState(j.FINISHED);
                } else {
                    this.f57675p0 = false;
                    setState(j.FINISHED);
                }
            }
            childCount = getChildCount();
            this.f57627E0 = false;
            nanoTime = getNanoTime();
            this.f57644U0 = f12;
            interpolator = this.f57647W;
            if (interpolator == null) {
                interpolation = f12;
            } else {
                interpolation = interpolator.getInterpolation(f12);
            }
            interpolator2 = this.f57647W;
            if (interpolator2 != null) {
                float interpolation5 = interpolator2.getInterpolation((fSignum / this.f57669j0) + f12);
                this.f57652a0 = interpolation5;
                this.f57652a0 = interpolation5 - this.f57647W.getInterpolation(f12);
            }
            while (i10 < childCount) {
                childAt = getChildAt(i10);
                nVar = this.f57666h0.get(childAt);
                if (nVar != null) {
                    this.f57627E0 = nVar.d(interpolation, nanoTime, this.f57646V0, childAt) | this.f57627E0;
                }
            }
            if (fSignum <= 0.0f) {
            }
            if (!this.f57627E0) {
                setState(j.FINISHED);
            }
            if (this.f57636N0) {
                requestLayout();
            }
            this.f57627E0 = (!z14) | this.f57627E0;
            if (f12 <= 0.0f) {
                this.f57656c0 = i13;
                this.f57643U.b(i13).a(this);
                setState(j.FINISHED);
                z13 = true;
            }
            if (f12 >= 1.0d) {
                i11 = this.f57656c0;
                i12 = this.f57658d0;
                if (i11 != i12) {
                    this.f57656c0 = i12;
                    this.f57643U.b(i12).a(this);
                    setState(j.FINISHED);
                    z13 = true;
                }
            }
            if (this.f57627E0) {
                invalidate();
            } else {
                invalidate();
            }
            if (!this.f57627E0) {
                z();
            }
        }
        float f13 = this.f57671l0;
        if (f13 < 1.0f) {
            if (f13 <= 0.0f) {
                int i14 = this.f57656c0;
                int i15 = this.f57654b0;
                z12 = i14 == i15 ? z13 : true;
                this.f57656c0 = i15;
            }
            this.f57659d1 |= z13;
            if (z13 && !this.f57648W0) {
                requestLayout();
            }
            this.f57670k0 = this.f57671l0;
        }
        int i16 = this.f57656c0;
        int i17 = this.f57658d0;
        z12 = i16 == i17 ? z13 : true;
        this.f57656c0 = i17;
        z13 = z12;
        this.f57659d1 |= z13;
        if (z13) {
            requestLayout();
        }
        this.f57670k0 = this.f57671l0;
    }

    @Override // android.view.View
    public final String toString() {
        Context context = getContext();
        return p113f2.a.b(context, this.f57654b0) + "->" + p113f2.a.b(context, this.f57658d0) + " (pos:" + this.f57671l0 + " Dpos/Dt:" + this.f57652a0;
    }

    public final void u() {
        CopyOnWriteArrayList<i> copyOnWriteArrayList;
        CopyOnWriteArrayList<i> copyOnWriteArrayList2;
        if ((this.f57676q0 == null && ((copyOnWriteArrayList2 = this.f57630H0) == null || copyOnWriteArrayList2.isEmpty())) || this.f57635M0 == this.f57670k0) {
            return;
        }
        if (this.f57634L0 != -1 && (copyOnWriteArrayList = this.f57630H0) != null) {
            Iterator<i> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                it.next().getClass();
            }
        }
        this.f57634L0 = -1;
        this.f57635M0 = this.f57670k0;
        CopyOnWriteArrayList<i> copyOnWriteArrayList3 = this.f57630H0;
        if (copyOnWriteArrayList3 != null) {
            Iterator<i> it2 = copyOnWriteArrayList3.iterator();
            while (it2.hasNext()) {
                it2.next().getClass();
            }
        }
    }

    public final void v() {
        CopyOnWriteArrayList<i> copyOnWriteArrayList;
        if ((this.f57676q0 != null || ((copyOnWriteArrayList = this.f57630H0) != null && !copyOnWriteArrayList.isEmpty())) && this.f57634L0 == -1) {
            this.f57634L0 = this.f57656c0;
            ArrayList<Integer> arrayList = this.f57667h1;
            int iIntValue = !arrayList.isEmpty() ? ((Integer) C1330c.b(1, arrayList)).intValue() : -1;
            int i10 = this.f57656c0;
            if (iIntValue != i10 && i10 != -1) {
                arrayList.add(Integer.valueOf(i10));
            }
        }
        A();
        A3.i iVar = this.f57650Y0;
        if (iVar != null) {
            iVar.run();
        }
    }

    public final void w(int i10, float f10, float f11, float f12, float[] fArr) {
        double[] dArr;
        View viewC = c(i10);
        n nVar = this.f57666h0.get(viewC);
        if (nVar == null) {
            if (viewC == null) {
                return;
            }
            viewC.getContext().getResources().getResourceName(i10);
            return;
        }
        float[] fArr2 = nVar.f57615v;
        float fA = nVar.a(f10, fArr2);
        X1.b[] bVarArr = nVar.f57604j;
        int i11 = 0;
        if (bVarArr != null) {
            double d10 = fA;
            bVarArr[0].e(d10, nVar.f57610q);
            nVar.f57604j[0].c(d10, nVar.f57609p);
            float f13 = fArr2[0];
            while (true) {
                dArr = nVar.f57610q;
                if (i11 >= dArr.length) {
                    break;
                }
                dArr[i11] = dArr[i11] * ((double) f13);
                i11++;
            }
            X1.a aVar = nVar.f57605k;
            if (aVar != null) {
                double[] dArr2 = nVar.f57609p;
                if (dArr2.length > 0) {
                    aVar.c(d10, dArr2);
                    nVar.f57605k.e(d10, nVar.f57610q);
                    int[] iArr = nVar.f57608o;
                    double[] dArr3 = nVar.f57610q;
                    double[] dArr4 = nVar.f57609p;
                    nVar.f57600f.getClass();
                    r.o(f11, f12, fArr, iArr, dArr3, dArr4);
                }
            } else {
                int[] iArr2 = nVar.f57608o;
                double[] dArr5 = nVar.f57609p;
                nVar.f57600f.getClass();
                r.o(f11, f12, fArr, iArr2, dArr, dArr5);
            }
        } else {
            r rVar = nVar.f57601g;
            float f14 = rVar.f57729e;
            r rVar2 = nVar.f57600f;
            float f15 = f14 - rVar2.f57729e;
            float f16 = rVar.f57730f - rVar2.f57730f;
            float f17 = rVar.f57731g - rVar2.f57731g;
            float f18 = (rVar.f57732h - rVar2.f57732h) + f16;
            fArr[0] = ((f17 + f15) * f11) + ((1.0f - f11) * f15);
            fArr[1] = (f18 * f12) + ((1.0f - f12) * f16);
        }
        viewC.getY();
    }

    public final boolean x(float f10, float f11, View view, MotionEvent motionEvent) {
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
            if (x((childAt.getLeft() + f10) - view.getScrollX(), (childAt.getTop() + f11) - view.getScrollY(), childAt, motionEvent)) {
                z10 = true;
                break;
            }
            childCount--;
        }
        if (!z10) {
            float right = (view.getRight() + f10) - view.getLeft();
            float bottom = (view.getBottom() + f11) - view.getTop();
            RectF rectF = this.f57661e1;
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
                    if (this.f57665g1 == null) {
                        this.f57665g1 = new Matrix();
                    }
                    matrix.invert(this.f57665g1);
                    motionEventObtain.transform(this.f57665g1);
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

    public final void y(AttributeSet attributeSet) {
        s sVar;
        s sVar2;
        f57622i1 = isInEditMode();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, p134g2.d.f58519o);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            boolean z10 = true;
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 2) {
                    this.f57643U = new s(getContext(), this, typedArrayObtainStyledAttributes.getResourceId(index, -1));
                } else if (index == 1) {
                    this.f57656c0 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                } else if (index == 4) {
                    this.f57673n0 = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
                    this.f57675p0 = true;
                } else if (index == 0) {
                    z10 = typedArrayObtainStyledAttributes.getBoolean(index, z10);
                } else if (index == 5) {
                    if (this.f57677r0 == 0) {
                        this.f57677r0 = typedArrayObtainStyledAttributes.getBoolean(index, false) ? 2 : 0;
                    }
                } else if (index == 3) {
                    this.f57677r0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            if (!z10) {
                this.f57643U = null;
            }
        }
        if (this.f57677r0 != 0 && (sVar2 = this.f57643U) != null) {
            int iG = sVar2.g();
            s sVar3 = this.f57643U;
            androidx.constraintlayout.widget.c cVarB = sVar3.b(sVar3.g());
            p113f2.a.b(getContext(), iG);
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                if (cVarB.j(childAt.getId()) == null) {
                    p113f2.a.c(childAt);
                }
            }
            Integer[] numArr = (Integer[]) cVarB.f30298f.keySet().toArray(new Integer[0]);
            int length = numArr.length;
            int[] iArr = new int[length];
            for (int i12 = 0; i12 < length; i12++) {
                iArr[i12] = numArr[i12].intValue();
            }
            for (int i13 = 0; i13 < length; i13++) {
                int i14 = iArr[i13];
                p113f2.a.b(getContext(), i14);
                findViewById(iArr[i13]);
                int i15 = cVarB.i(i14).f30303e.f30351d;
                int i16 = cVarB.i(i14).f30303e.f30349c;
            }
            SparseIntArray sparseIntArray = new SparseIntArray();
            SparseIntArray sparseIntArray2 = new SparseIntArray();
            for (s.b bVar : this.f57643U.f57740d) {
                s.b bVar2 = this.f57643U.f57739c;
                int i17 = bVar.f57759d;
                int i18 = bVar.f57758c;
                p113f2.a.b(getContext(), i17);
                p113f2.a.b(getContext(), i18);
                sparseIntArray.get(i17);
                sparseIntArray2.get(i18);
                sparseIntArray.put(i17, i18);
                sparseIntArray2.put(i18, i17);
                this.f57643U.b(i17);
                this.f57643U.b(i18);
            }
        }
        if (this.f57656c0 != -1 || (sVar = this.f57643U) == null) {
            return;
        }
        this.f57656c0 = sVar.g();
        this.f57654b0 = this.f57643U.g();
        s.b bVar3 = this.f57643U.f57739c;
        this.f57658d0 = bVar3 != null ? bVar3.f57758c : -1;
    }

    public final void z() {
        s.b bVar;
        v vVar;
        View viewFindViewById;
        View viewFindViewById2;
        s sVar = this.f57643U;
        if (sVar == null) {
            return;
        }
        if (sVar.a(this.f57656c0, this)) {
            requestLayout();
            return;
        }
        int i10 = this.f57656c0;
        View view = null;
        if (i10 != -1) {
            s sVar2 = this.f57643U;
            ArrayList<s.b> arrayList = sVar2.f57740d;
            for (s.b bVar2 : arrayList) {
                if (bVar2.f57767m.size() > 0) {
                    Iterator<s.b.a> it = bVar2.f57767m.iterator();
                    while (it.hasNext()) {
                        int i11 = it.next().f57774b;
                        if (i11 != -1 && (viewFindViewById2 = findViewById(i11)) != null) {
                            viewFindViewById2.setOnClickListener(null);
                        }
                    }
                }
            }
            ArrayList<s.b> arrayList2 = sVar2.f57742f;
            for (s.b bVar3 : arrayList2) {
                if (bVar3.f57767m.size() > 0) {
                    Iterator<s.b.a> it2 = bVar3.f57767m.iterator();
                    while (it2.hasNext()) {
                        int i12 = it2.next().f57774b;
                        if (i12 != -1 && (viewFindViewById = findViewById(i12)) != null) {
                            viewFindViewById.setOnClickListener(null);
                        }
                    }
                }
            }
            for (s.b bVar4 : arrayList) {
                if (bVar4.f57767m.size() > 0) {
                    Iterator<s.b.a> it3 = bVar4.f57767m.iterator();
                    while (it3.hasNext()) {
                        it3.next().a(this, i10, bVar4);
                    }
                }
            }
            for (s.b bVar5 : arrayList2) {
                if (bVar5.f57767m.size() > 0) {
                    Iterator<s.b.a> it4 = bVar5.f57767m.iterator();
                    while (it4.hasNext()) {
                        it4.next().a(this, i10, bVar5);
                    }
                }
            }
        }
        if (!this.f57643U.n() || (bVar = this.f57643U.f57739c) == null || (vVar = bVar.l) == null) {
            return;
        }
        int i13 = vVar.f57785d;
        if (i13 != -1) {
            q qVar = vVar.f57798r;
            View viewFindViewById3 = qVar.findViewById(i13);
            if (viewFindViewById3 == null) {
                p113f2.a.b(qVar.getContext(), vVar.f57785d);
            }
            view = viewFindViewById3;
        }
        if (view instanceof NestedScrollView) {
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            nestedScrollView.setOnTouchListener(new t());
            nestedScrollView.setOnScrollChangeListener(new u());
        }
    }

    public void setTransition(s.b bVar) {
        v vVar;
        s sVar = this.f57643U;
        sVar.f57739c = bVar;
        if (bVar != null && (vVar = bVar.l) != null) {
            vVar.c(sVar.f57751p);
        }
        setState(j.SETUP);
        int i10 = this.f57656c0;
        s.b bVar2 = this.f57643U.f57739c;
        if (i10 == (bVar2 == null ? -1 : bVar2.f57758c)) {
            this.f57671l0 = 1.0f;
            this.f57670k0 = 1.0f;
            this.f57673n0 = 1.0f;
        } else {
            this.f57671l0 = 0.0f;
            this.f57670k0 = 0.0f;
            this.f57673n0 = 0.0f;
        }
        this.f57672m0 = (bVar.f57772r & 1) != 0 ? -1L : getNanoTime();
        int iG = this.f57643U.g();
        s sVar2 = this.f57643U;
        s.b bVar3 = sVar2.f57739c;
        int i11 = bVar3 != null ? bVar3.f57758c : -1;
        if (iG == this.f57654b0 && i11 == this.f57658d0) {
            return;
        }
        this.f57654b0 = iG;
        this.f57658d0 = i11;
        sVar2.m(iG, i11);
        androidx.constraintlayout.widget.c cVarB = this.f57643U.b(this.f57654b0);
        androidx.constraintlayout.widget.c cVarB2 = this.f57643U.b(this.f57658d0);
        f fVar = this.f57657c1;
        fVar.e(cVarB, cVarB2);
        int i12 = this.f57654b0;
        int i13 = this.f57658d0;
        fVar.f57710e = i12;
        fVar.f57711f = i13;
        fVar.f();
        B();
    }

    public q(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f57647W = null;
        this.f57652a0 = 0.0f;
        this.f57654b0 = -1;
        this.f57656c0 = -1;
        this.f57658d0 = -1;
        this.f57660e0 = 0;
        this.f57662f0 = 0;
        this.f57664g0 = true;
        this.f57666h0 = new HashMap<>();
        this.f57668i0 = 0L;
        this.f57669j0 = 1.0f;
        this.f57670k0 = 0.0f;
        this.f57671l0 = 0.0f;
        this.f57673n0 = 0.0f;
        this.f57675p0 = false;
        this.f57677r0 = 0;
        this.f57679t0 = false;
        this.f57680u0 = new p092e2.b();
        this.f57681v0 = new d();
        this.f57685z0 = false;
        this.f57627E0 = false;
        this.f57628F0 = null;
        this.f57629G0 = null;
        this.f57630H0 = null;
        this.f57631I0 = 0;
        this.f57632J0 = -1L;
        this.f57633K0 = 0.0f;
        this.f57634L0 = 0;
        this.f57635M0 = 0.0f;
        this.f57636N0 = false;
        this.f57646V0 = new k();
        this.f57648W0 = false;
        this.f57650Y0 = null;
        new HashMap();
        this.f57651Z0 = new Rect();
        this.f57653a1 = false;
        this.f57655b1 = j.UNDEFINED;
        this.f57657c1 = new f();
        this.f57659d1 = false;
        this.f57661e1 = new RectF();
        this.f57663f1 = null;
        this.f57665g1 = null;
        this.f57667h1 = new ArrayList<>();
        y(attributeSet);
    }

    public q(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f57647W = null;
        this.f57652a0 = 0.0f;
        this.f57654b0 = -1;
        this.f57656c0 = -1;
        this.f57658d0 = -1;
        this.f57660e0 = 0;
        this.f57662f0 = 0;
        this.f57664g0 = true;
        this.f57666h0 = new HashMap<>();
        this.f57668i0 = 0L;
        this.f57669j0 = 1.0f;
        this.f57670k0 = 0.0f;
        this.f57671l0 = 0.0f;
        this.f57673n0 = 0.0f;
        this.f57675p0 = false;
        this.f57677r0 = 0;
        this.f57679t0 = false;
        this.f57680u0 = new p092e2.b();
        this.f57681v0 = new d();
        this.f57685z0 = false;
        this.f57627E0 = false;
        this.f57628F0 = null;
        this.f57629G0 = null;
        this.f57630H0 = null;
        this.f57631I0 = 0;
        this.f57632J0 = -1L;
        this.f57633K0 = 0.0f;
        this.f57634L0 = 0;
        this.f57635M0 = 0.0f;
        this.f57636N0 = false;
        this.f57646V0 = new k();
        this.f57648W0 = false;
        this.f57650Y0 = null;
        new HashMap();
        this.f57651Z0 = new Rect();
        this.f57653a1 = false;
        this.f57655b1 = j.UNDEFINED;
        this.f57657c1 = new f();
        this.f57659d1 = false;
        this.f57661e1 = new RectF();
        this.f57663f1 = null;
        this.f57665g1 = null;
        this.f57667h1 = new ArrayList<>();
        y(attributeSet);
    }

    @Override // p468x2.InterfaceC6770n
    public final void n(View view, int i10, int i11, int i12, int i13, int i14) {
    }
}
