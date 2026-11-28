package p024B2;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import java.util.WeakHashMap;
import p821q.C21679G;
import p943x2.C24861E;
import p943x2.C24873Q;

/* JADX INFO: renamed from: B2.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractViewOnTouchListenerC0221a implements View.OnTouchListener {

    /* JADX INFO: renamed from: Q */
    public static final int f761Q = ViewConfiguration.getTapTimeout();

    /* JADX INFO: renamed from: H */
    public boolean f762H;

    /* JADX INFO: renamed from: L */
    public boolean f763L;

    /* JADX INFO: renamed from: M */
    public boolean f764M;

    /* JADX INFO: renamed from: a */
    public final a f765a;

    /* JADX INFO: renamed from: b */
    public final AccelerateInterpolator f766b;

    /* JADX INFO: renamed from: c */
    public final ListView f767c;

    /* JADX INFO: renamed from: d */
    public b f768d;

    /* JADX INFO: renamed from: e */
    public final float[] f769e;

    /* JADX INFO: renamed from: f */
    public final float[] f770f;

    /* JADX INFO: renamed from: g */
    public final int f771g;

    /* JADX INFO: renamed from: h */
    public final int f772h;

    /* JADX INFO: renamed from: j */
    public final float[] f773j;

    /* JADX INFO: renamed from: k */
    public final float[] f774k;

    /* JADX INFO: renamed from: l */
    public final float[] f775l;

    /* JADX INFO: renamed from: x */
    public boolean f776x;

    /* JADX INFO: renamed from: y */
    public boolean f777y;

    /* JADX INFO: renamed from: B2.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public int f778a;

        /* JADX INFO: renamed from: b */
        public int f779b;

        /* JADX INFO: renamed from: c */
        public float f780c;

        /* JADX INFO: renamed from: d */
        public float f781d;

        /* JADX INFO: renamed from: e */
        public long f782e;

        /* JADX INFO: renamed from: f */
        public long f783f;

        /* JADX INFO: renamed from: g */
        public long f784g;

        /* JADX INFO: renamed from: h */
        public float f785h;

        /* JADX INFO: renamed from: i */
        public int f786i;

        /* JADX INFO: renamed from: a */
        public final float m445a(long j10) {
            long j11 = this.f782e;
            if (j10 < j11) {
                return 0.0f;
            }
            long j12 = this.f784g;
            if (j12 < 0 || j10 < j12) {
                return AbstractViewOnTouchListenerC0221a.m440b((j10 - j11) / this.f778a, 0.0f, 1.0f) * 0.5f;
            }
            float f10 = this.f785h;
            return (AbstractViewOnTouchListenerC0221a.m440b((j10 - j12) / this.f786i, 0.0f, 1.0f) * f10) + (1.0f - f10);
        }
    }

    /* JADX INFO: renamed from: B2.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            AbstractViewOnTouchListenerC0221a abstractViewOnTouchListenerC0221a = AbstractViewOnTouchListenerC0221a.this;
            if (abstractViewOnTouchListenerC0221a.f763L) {
                boolean z10 = abstractViewOnTouchListenerC0221a.f777y;
                a aVar = abstractViewOnTouchListenerC0221a.f765a;
                if (z10) {
                    abstractViewOnTouchListenerC0221a.f777y = false;
                    long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                    aVar.f782e = jCurrentAnimationTimeMillis;
                    aVar.f784g = -1L;
                    aVar.f783f = jCurrentAnimationTimeMillis;
                    aVar.f785h = 0.5f;
                }
                if ((aVar.f784g > 0 && AnimationUtils.currentAnimationTimeMillis() > aVar.f784g + ((long) aVar.f786i)) || !abstractViewOnTouchListenerC0221a.m444e()) {
                    abstractViewOnTouchListenerC0221a.f763L = false;
                    return;
                }
                boolean z11 = abstractViewOnTouchListenerC0221a.f762H;
                ListView listView = abstractViewOnTouchListenerC0221a.f767c;
                if (z11) {
                    abstractViewOnTouchListenerC0221a.f762H = false;
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    listView.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                }
                if (aVar.f783f == 0) {
                    throw new RuntimeException("Cannot compute scroll delta before calling start()");
                }
                long jCurrentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                float fM445a = aVar.m445a(jCurrentAnimationTimeMillis2);
                long j10 = jCurrentAnimationTimeMillis2 - aVar.f783f;
                aVar.f783f = jCurrentAnimationTimeMillis2;
                ((C0223c) abstractViewOnTouchListenerC0221a).f788T.scrollListBy((int) (j10 * ((fM445a * 4.0f) + ((-4.0f) * fM445a * fM445a)) * aVar.f781d));
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                listView.postOnAnimation(this);
            }
        }
    }

    public AbstractViewOnTouchListenerC0221a(ListView listView) {
        a aVar = new a();
        aVar.f782e = Long.MIN_VALUE;
        aVar.f784g = -1L;
        aVar.f783f = 0L;
        this.f765a = aVar;
        this.f766b = new AccelerateInterpolator();
        float[] fArr = {0.0f, 0.0f};
        this.f769e = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f770f = fArr2;
        float[] fArr3 = {0.0f, 0.0f};
        this.f773j = fArr3;
        float[] fArr4 = {0.0f, 0.0f};
        this.f774k = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f775l = fArr5;
        this.f767c = listView;
        float f10 = Resources.getSystem().getDisplayMetrics().density;
        float f11 = ((int) ((1575.0f * f10) + 0.5f)) / 1000.0f;
        fArr5[0] = f11;
        fArr5[1] = f11;
        float f12 = ((int) ((f10 * 315.0f) + 0.5f)) / 1000.0f;
        fArr4[0] = f12;
        fArr4[1] = f12;
        this.f771g = 1;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.f772h = f761Q;
        aVar.f778a = 500;
        aVar.f779b = 500;
    }

    /* JADX INFO: renamed from: b */
    public static float m440b(float f10, float f11, float f12) {
        if (f10 > f12) {
            return f12;
        }
        return f10 < f11 ? f11 : f10;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    /* JADX WARN: Code duplicated, block: B:15:0x004b  */
    /* JADX WARN: Code duplicated, block: B:17:0x0051  */
    /* JADX INFO: renamed from: a */
    public final float m441a(int i10, float f10, float f11, float f12) {
        float fM440b;
        float interpolation;
        float fM440b2 = m440b(this.f769e[i10] * f11, 0.0f, this.f770f[i10]);
        float fM442c = m442c(f11 - f10, fM440b2) - m442c(f10, fM440b2);
        AccelerateInterpolator accelerateInterpolator = this.f766b;
        if (fM442c >= 0.0f) {
            if (fM442c > 0.0f) {
                interpolation = accelerateInterpolator.getInterpolation(fM442c);
            } else {
                fM440b = 0.0f;
            }
            if (fM440b == 0.0f) {
                return 0.0f;
            }
            float f13 = this.f773j[i10];
            float f14 = this.f774k[i10];
            float f15 = this.f775l[i10];
            float f16 = f13 * f12;
            return fM440b > 0.0f ? m440b(fM440b * f16, f14, f15) : -m440b((-fM440b) * f16, f14, f15);
        }
        interpolation = -accelerateInterpolator.getInterpolation(-fM442c);
        fM440b = m440b(interpolation, -1.0f, 1.0f);
        if (fM440b == 0.0f) {
            return 0.0f;
        }
        float f17 = this.f773j[i10];
        float f18 = this.f774k[i10];
        float f19 = this.f775l[i10];
        float f110 = f17 * f12;
        if (fM440b > 0.0f) {
        }
    }

    /* JADX INFO: renamed from: c */
    public final float m442c(float f10, float f11) {
        if (f11 != 0.0f) {
            int i10 = this.f771g;
            if (i10 == 0 || i10 == 1) {
                if (f10 < f11) {
                    if (f10 >= 0.0f) {
                        return 1.0f - (f10 / f11);
                    }
                    if (this.f763L && i10 == 1) {
                        return 1.0f;
                    }
                }
            } else if (i10 == 2 && f10 < 0.0f) {
                return f10 / (-f11);
            }
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: d */
    public final void m443d() {
        int i10 = 0;
        if (this.f777y) {
            this.f763L = false;
            return;
        }
        a aVar = this.f765a;
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        int i11 = (int) (jCurrentAnimationTimeMillis - aVar.f782e);
        int i12 = aVar.f779b;
        if (i11 > i12) {
            i10 = i12;
        } else if (i11 >= 0) {
            i10 = i11;
        }
        aVar.f786i = i10;
        aVar.f785h = aVar.m445a(jCurrentAnimationTimeMillis);
        aVar.f784g = jCurrentAnimationTimeMillis;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m444e() {
        C21679G c21679g;
        int count;
        a aVar = this.f765a;
        float f10 = aVar.f781d;
        int iAbs = (int) (f10 / Math.abs(f10));
        Math.abs(aVar.f780c);
        if (iAbs != 0 && (count = (c21679g = ((C0223c) this).f788T).getCount()) != 0) {
            int childCount = c21679g.getChildCount();
            int firstVisiblePosition = c21679g.getFirstVisiblePosition();
            int i10 = firstVisiblePosition + childCount;
            if (iAbs <= 0 ? !(iAbs >= 0 || (firstVisiblePosition <= 0 && c21679g.getChildAt(0).getTop() >= 0)) : !(i10 >= count && c21679g.getChildAt(childCount - 1).getBottom() <= c21679g.getHeight())) {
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
    */
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i10;
        if (this.f764M) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                    }
                }
                m443d();
                return false;
            }
            this.f762H = true;
            this.f776x = false;
            float x10 = motionEvent.getX();
            float width = view.getWidth();
            ListView listView = this.f767c;
            float fM441a = m441a(0, x10, width, listView.getWidth());
            float fM441a2 = m441a(1, motionEvent.getY(), view.getHeight(), listView.getHeight());
            a aVar = this.f765a;
            aVar.f780c = fM441a;
            aVar.f781d = fM441a2;
            if (!this.f763L && m444e()) {
                if (this.f768d == null) {
                    this.f768d = new b();
                }
                this.f763L = true;
                this.f777y = true;
                if (this.f776x || (i10 = this.f772h) <= 0) {
                    this.f768d.run();
                } else {
                    b bVar = this.f768d;
                    long j10 = i10;
                    WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                    listView.postOnAnimationDelayed(bVar, j10);
                }
                this.f776x = true;
            }
        }
        return false;
    }
}
