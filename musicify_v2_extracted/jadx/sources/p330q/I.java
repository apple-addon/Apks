package p330q;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import p310p.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class I implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f68692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f68693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f68694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f68695d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f68696e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b f68697f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f68698g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f68699h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f68700j = new int[2];

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ViewParent parent = I.this.f68695d.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            I i10 = I.this;
            i10.a();
            View view = i10.f68695d;
            if (view.isEnabled() && !view.isLongClickable() && i10.c()) {
                view.getParent().requestDisallowInterceptTouchEvent(true);
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                view.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
                i10.f68698g = true;
            }
        }
    }

    public I(View view) {
        this.f68695d = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f68692a = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f68693b = tapTimeout;
        this.f68694c = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    public final void a() {
        b bVar = this.f68697f;
        View view = this.f68695d;
        if (bVar != null) {
            view.removeCallbacks(bVar);
        }
        a aVar = this.f68696e;
        if (aVar != null) {
            view.removeCallbacks(aVar);
        }
    }

    public abstract f b();

    public abstract boolean c();

    public boolean d() {
        f fVarB = b();
        if (fVarB == null || !fVarB.b()) {
            return true;
        }
        fVarB.dismiss();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005c  */
    /* JADX WARN: Code duplicated, block: B:24:0x0062  */
    /* JADX WARN: Code duplicated, block: B:25:0x0065  */
    /* JADX WARN: Code duplicated, block: B:50:0x00cb  */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z10;
        G gO;
        boolean z11 = this.f68698g;
        View view2 = this.f68695d;
        if (z11) {
            f fVarB = b();
            if (fVarB != null && fVarB.b() && (gO = fVarB.o()) != null && gO.isShown()) {
                MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
                int[] iArr = this.f68700j;
                view2.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(iArr[0], iArr[1]);
                gO.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(-iArr[0], -iArr[1]);
                boolean zB = gO.b(motionEventObtainNoHistory, this.f68699h);
                motionEventObtainNoHistory.recycle();
                int actionMasked = motionEvent.getActionMasked();
                boolean z12 = (actionMasked == 1 || actionMasked == 3) ? false : true;
                if (zB && z12) {
                    z10 = true;
                } else if (d()) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            } else if (d()) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            if (view2.isEnabled()) {
                int actionMasked2 = motionEvent.getActionMasked();
                if (actionMasked2 == 0) {
                    this.f68699h = motionEvent.getPointerId(0);
                    if (this.f68696e == null) {
                        this.f68696e = new a();
                    }
                    view2.postDelayed(this.f68696e, this.f68693b);
                    if (this.f68697f == null) {
                        this.f68697f = new b();
                    }
                    view2.postDelayed(this.f68697f, this.f68694c);
                } else if (actionMasked2 == 1) {
                    a();
                } else if (actionMasked2 == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.f68699h);
                    if (iFindPointerIndex >= 0) {
                        float x10 = motionEvent.getX(iFindPointerIndex);
                        float y10 = motionEvent.getY(iFindPointerIndex);
                        float f10 = this.f68692a;
                        float f11 = -f10;
                        if (x10 < f11 || y10 < f11 || x10 >= (view2.getRight() - view2.getLeft()) + f10 || y10 >= (view2.getBottom() - view2.getTop()) + f10) {
                            a();
                            view2.getParent().requestDisallowInterceptTouchEvent(true);
                            if (c()) {
                                z10 = true;
                            }
                        }
                    }
                } else if (actionMasked2 == 3) {
                    a();
                }
                z10 = false;
            } else {
                z10 = false;
            }
            if (z10) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                view2.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
        }
        this.f68698g = z10;
        return z10 || z11;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f68698g = false;
        this.f68699h = -1;
        a aVar = this.f68696e;
        if (aVar != null) {
            this.f68695d.removeCallbacks(aVar);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
