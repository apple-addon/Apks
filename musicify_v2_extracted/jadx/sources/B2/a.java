package B2;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import java.util.WeakHashMap;
import p330q.G;
import p468x2.E;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements View.OnTouchListener {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final int f784Q = ViewConfiguration.getTapTimeout();

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f785H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f786L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f787M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0010a f788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AccelerateInterpolator f789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ListView f790c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b f791d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float[] f792e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float[] f793f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f794g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f795h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float[] f796j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float[] f797k;
    public final float[] l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f798x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f799y;

    /* JADX INFO: renamed from: B2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0010a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f800a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f801b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f802c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f803d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f804e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f805f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f806g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f807h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f808i;

        public final float a(long j10) {
            long j11 = this.f804e;
            if (j10 < j11) {
                return 0.0f;
            }
            long j12 = this.f806g;
            if (j12 < 0 || j10 < j12) {
                return a.b((j10 - j11) / this.f800a, 0.0f, 1.0f) * 0.5f;
            }
            float f10 = this.f807h;
            return (a.b((j10 - j12) / this.f808i, 0.0f, 1.0f) * f10) + (1.0f - f10);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            a aVar = a.this;
            if (aVar.f786L) {
                boolean z10 = aVar.f799y;
                C0010a c0010a = aVar.f788a;
                if (z10) {
                    aVar.f799y = false;
                    long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                    c0010a.f804e = jCurrentAnimationTimeMillis;
                    c0010a.f806g = -1L;
                    c0010a.f805f = jCurrentAnimationTimeMillis;
                    c0010a.f807h = 0.5f;
                }
                if ((c0010a.f806g > 0 && AnimationUtils.currentAnimationTimeMillis() > c0010a.f806g + ((long) c0010a.f808i)) || !aVar.e()) {
                    aVar.f786L = false;
                    return;
                }
                boolean z11 = aVar.f785H;
                ListView listView = aVar.f790c;
                if (z11) {
                    aVar.f785H = false;
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    listView.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                }
                if (c0010a.f805f == 0) {
                    throw new RuntimeException("Cannot compute scroll delta before calling start()");
                }
                long jCurrentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                float fA = c0010a.a(jCurrentAnimationTimeMillis2);
                long j10 = jCurrentAnimationTimeMillis2 - c0010a.f805f;
                c0010a.f805f = jCurrentAnimationTimeMillis2;
                ((c) aVar).f810T.scrollListBy((int) (j10 * ((fA * 4.0f) + ((-4.0f) * fA * fA)) * c0010a.f803d));
                WeakHashMap<View, Q> weakHashMap = E.f82782a;
                listView.postOnAnimation(this);
            }
        }
    }

    public a(ListView listView) {
        C0010a c0010a = new C0010a();
        c0010a.f804e = Long.MIN_VALUE;
        c0010a.f806g = -1L;
        c0010a.f805f = 0L;
        this.f788a = c0010a;
        this.f789b = new AccelerateInterpolator();
        float[] fArr = {0.0f, 0.0f};
        this.f792e = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f793f = fArr2;
        float[] fArr3 = {0.0f, 0.0f};
        this.f796j = fArr3;
        float[] fArr4 = {0.0f, 0.0f};
        this.f797k = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.l = fArr5;
        this.f790c = listView;
        float f10 = Resources.getSystem().getDisplayMetrics().density;
        float f11 = ((int) ((1575.0f * f10) + 0.5f)) / 1000.0f;
        fArr5[0] = f11;
        fArr5[1] = f11;
        float f12 = ((int) ((f10 * 315.0f) + 0.5f)) / 1000.0f;
        fArr4[0] = f12;
        fArr4[1] = f12;
        this.f794g = 1;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.f795h = f784Q;
        c0010a.f800a = 500;
        c0010a.f801b = 500;
    }

    public static float b(float f10, float f11, float f12) {
        if (f10 > f12) {
            return f12;
        }
        return f10 < f11 ? f11 : f10;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    /* JADX WARN: Code duplicated, block: B:15:0x004b  */
    /* JADX WARN: Code duplicated, block: B:17:0x0051  */
    public final float a(int i10, float f10, float f11, float f12) {
        float fB;
        float interpolation;
        float fB2 = b(this.f792e[i10] * f11, 0.0f, this.f793f[i10]);
        float fC = c(f11 - f10, fB2) - c(f10, fB2);
        AccelerateInterpolator accelerateInterpolator = this.f789b;
        if (fC >= 0.0f) {
            if (fC > 0.0f) {
                interpolation = accelerateInterpolator.getInterpolation(fC);
            } else {
                fB = 0.0f;
            }
            if (fB == 0.0f) {
                return 0.0f;
            }
            float f13 = this.f796j[i10];
            float f14 = this.f797k[i10];
            float f15 = this.l[i10];
            float f16 = f13 * f12;
            return fB > 0.0f ? b(fB * f16, f14, f15) : -b((-fB) * f16, f14, f15);
        }
        interpolation = -accelerateInterpolator.getInterpolation(-fC);
        fB = b(interpolation, -1.0f, 1.0f);
        if (fB == 0.0f) {
            return 0.0f;
        }
        float f17 = this.f796j[i10];
        float f18 = this.f797k[i10];
        float f19 = this.l[i10];
        float f110 = f17 * f12;
        if (fB > 0.0f) {
        }
    }

    public final float c(float f10, float f11) {
        if (f11 != 0.0f) {
            int i10 = this.f794g;
            if (i10 == 0 || i10 == 1) {
                if (f10 < f11) {
                    if (f10 >= 0.0f) {
                        return 1.0f - (f10 / f11);
                    }
                    if (this.f786L && i10 == 1) {
                        return 1.0f;
                    }
                }
            } else if (i10 == 2 && f10 < 0.0f) {
                return f10 / (-f11);
            }
        }
        return 0.0f;
    }

    public final void d() {
        int i10 = 0;
        if (this.f799y) {
            this.f786L = false;
            return;
        }
        C0010a c0010a = this.f788a;
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        int i11 = (int) (jCurrentAnimationTimeMillis - c0010a.f804e);
        int i12 = c0010a.f801b;
        if (i11 > i12) {
            i10 = i12;
        } else if (i11 >= 0) {
            i10 = i11;
        }
        c0010a.f808i = i10;
        c0010a.f807h = c0010a.a(jCurrentAnimationTimeMillis);
        c0010a.f806g = jCurrentAnimationTimeMillis;
    }

    public final boolean e() {
        G g10;
        int count;
        C0010a c0010a = this.f788a;
        float f10 = c0010a.f803d;
        int iAbs = (int) (f10 / Math.abs(f10));
        Math.abs(c0010a.f802c);
        if (iAbs != 0 && (count = (g10 = ((c) this).f810T).getCount()) != 0) {
            int childCount = g10.getChildCount();
            int firstVisiblePosition = g10.getFirstVisiblePosition();
            int i10 = firstVisiblePosition + childCount;
            if (iAbs <= 0 ? !(iAbs >= 0 || (firstVisiblePosition <= 0 && g10.getChildAt(0).getTop() >= 0)) : !(i10 >= count && g10.getChildAt(childCount - 1).getBottom() <= g10.getHeight())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0014, code lost:
    
        if (r0 != 3) goto L30;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouch(android.view.View r8, android.view.MotionEvent r9) {
        /*
            r7 = this;
            boolean r0 = r7.f787M
            r1 = 0
            if (r0 != 0) goto L7
            goto L7c
        L7:
            int r0 = r9.getActionMasked()
            r2 = 1
            if (r0 == 0) goto L1b
            if (r0 == r2) goto L17
            r3 = 2
            if (r0 == r3) goto L1f
            r8 = 3
            if (r0 == r8) goto L17
            goto L7c
        L17:
            r7.d()
            return r1
        L1b:
            r7.f785H = r2
            r7.f798x = r1
        L1f:
            float r0 = r9.getX()
            int r3 = r8.getWidth()
            float r3 = (float) r3
            android.widget.ListView r4 = r7.f790c
            int r5 = r4.getWidth()
            float r5 = (float) r5
            float r0 = r7.a(r1, r0, r3, r5)
            float r9 = r9.getY()
            int r8 = r8.getHeight()
            float r8 = (float) r8
            int r3 = r4.getHeight()
            float r3 = (float) r3
            float r8 = r7.a(r2, r9, r8, r3)
            B2.a$a r9 = r7.f788a
            r9.f802c = r0
            r9.f803d = r8
            boolean r8 = r7.f786L
            if (r8 != 0) goto L7c
            boolean r8 = r7.e()
            if (r8 == 0) goto L7c
            B2.a$b r8 = r7.f791d
            if (r8 != 0) goto L60
            B2.a$b r8 = new B2.a$b
            r8.<init>()
            r7.f791d = r8
        L60:
            r7.f786L = r2
            r7.f799y = r2
            boolean r8 = r7.f798x
            if (r8 != 0) goto L75
            int r8 = r7.f795h
            if (r8 <= 0) goto L75
            B2.a$b r9 = r7.f791d
            long r5 = (long) r8
            java.util.WeakHashMap<android.view.View, x2.Q> r8 = p468x2.E.f82782a
            r4.postOnAnimationDelayed(r9, r5)
            goto L7a
        L75:
            B2.a$b r8 = r7.f791d
            r8.run()
        L7a:
            r7.f798x = r2
        L7c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.a.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
