package p821q;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import p806p.InterfaceC21293f;

/* JADX INFO: renamed from: q.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractViewOnTouchListenerC21681I implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a */
    public final float f70385a;

    /* JADX INFO: renamed from: b */
    public final int f70386b;

    /* JADX INFO: renamed from: c */
    public final int f70387c;

    /* JADX INFO: renamed from: d */
    public final View f70388d;

    /* JADX INFO: renamed from: e */
    public a f70389e;

    /* JADX INFO: renamed from: f */
    public b f70390f;

    /* JADX INFO: renamed from: g */
    public boolean f70391g;

    /* JADX INFO: renamed from: h */
    public int f70392h;

    /* JADX INFO: renamed from: j */
    public final int[] f70393j = new int[2];

    /* JADX INFO: renamed from: q.I$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ViewParent parent = AbstractViewOnTouchListenerC21681I.this.f70388d.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    /* JADX INFO: renamed from: q.I$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            AbstractViewOnTouchListenerC21681I abstractViewOnTouchListenerC21681I = AbstractViewOnTouchListenerC21681I.this;
            abstractViewOnTouchListenerC21681I.m28345a();
            View view = abstractViewOnTouchListenerC21681I.f70388d;
            if (view.isEnabled() && !view.isLongClickable() && abstractViewOnTouchListenerC21681I.mo11202c()) {
                view.getParent().requestDisallowInterceptTouchEvent(true);
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                view.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
                abstractViewOnTouchListenerC21681I.f70391g = true;
            }
        }
    }

    public AbstractViewOnTouchListenerC21681I(View view) {
        this.f70388d = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f70385a = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f70386b = tapTimeout;
        this.f70387c = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    /* JADX INFO: renamed from: a */
    public final void m28345a() {
        b bVar = this.f70390f;
        View view = this.f70388d;
        if (bVar != null) {
            view.removeCallbacks(bVar);
        }
        a aVar = this.f70389e;
        if (aVar != null) {
            view.removeCallbacks(aVar);
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract InterfaceC21293f mo11201b();

    /* JADX INFO: renamed from: c */
    public abstract boolean mo11202c();

    /* JADX INFO: renamed from: d */
    public boolean mo11355d() {
        InterfaceC21293f interfaceC21293fMo11201b = mo11201b();
        if (interfaceC21293fMo11201b == null || !interfaceC21293fMo11201b.mo11208b()) {
            return true;
        }
        interfaceC21293fMo11201b.dismiss();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005c  */
    /* JADX WARN: Code duplicated, block: B:24:0x0062  */
    /* JADX WARN: Code duplicated, block: B:25:0x0065  */
    /* JADX WARN: Code duplicated, block: B:50:0x00cb  */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z10;
        C21679G c21679gMo11217o;
        boolean z11 = this.f70391g;
        View view2 = this.f70388d;
        if (z11) {
            InterfaceC21293f interfaceC21293fMo11201b = mo11201b();
            if (interfaceC21293fMo11201b != null && interfaceC21293fMo11201b.mo11208b() && (c21679gMo11217o = interfaceC21293fMo11201b.mo11217o()) != null && c21679gMo11217o.isShown()) {
                MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
                int[] iArr = this.f70393j;
                view2.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(iArr[0], iArr[1]);
                c21679gMo11217o.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(-iArr[0], -iArr[1]);
                boolean zM28341b = c21679gMo11217o.m28341b(motionEventObtainNoHistory, this.f70392h);
                motionEventObtainNoHistory.recycle();
                int actionMasked = motionEvent.getActionMasked();
                boolean z12 = (actionMasked == 1 || actionMasked == 3) ? false : true;
                if (zM28341b && z12) {
                    z10 = true;
                } else if (mo11355d()) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            } else if (mo11355d()) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            if (view2.isEnabled()) {
                int actionMasked2 = motionEvent.getActionMasked();
                if (actionMasked2 == 0) {
                    this.f70392h = motionEvent.getPointerId(0);
                    if (this.f70389e == null) {
                        this.f70389e = new a();
                    }
                    view2.postDelayed(this.f70389e, this.f70386b);
                    if (this.f70390f == null) {
                        this.f70390f = new b();
                    }
                    view2.postDelayed(this.f70390f, this.f70387c);
                } else if (actionMasked2 == 1) {
                    m28345a();
                } else if (actionMasked2 == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.f70392h);
                    if (iFindPointerIndex >= 0) {
                        float x10 = motionEvent.getX(iFindPointerIndex);
                        float y10 = motionEvent.getY(iFindPointerIndex);
                        float f10 = this.f70385a;
                        float f11 = -f10;
                        if (x10 < f11 || y10 < f11 || x10 >= (view2.getRight() - view2.getLeft()) + f10 || y10 >= (view2.getBottom() - view2.getTop()) + f10) {
                            m28345a();
                            view2.getParent().requestDisallowInterceptTouchEvent(true);
                            if (mo11202c()) {
                                z10 = true;
                            }
                        }
                    }
                } else if (actionMasked2 == 3) {
                    m28345a();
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
        this.f70391g = z10;
        return z10 || z11;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f70391g = false;
        this.f70392h = -1;
        a aVar = this.f70389e;
        if (aVar != null) {
            this.f70388d.removeCallbacks(aVar);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
