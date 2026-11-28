package Ye;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.util.Log;
import java.util.WeakHashMap;
import p468x2.E;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class d<V extends View> extends f<V> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f26954c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public OverScroller f26955d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f26956e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f26957f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f26958g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f26959h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public VelocityTracker f26960j;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final CoordinatorLayout f26961a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final V f26962b;

        public a(CoordinatorLayout coordinatorLayout, V v9) {
            this.f26961a = coordinatorLayout;
            this.f26962b = v9;
        }

        @Override // java.lang.Runnable
        public final void run() {
            d dVar;
            OverScroller overScroller;
            V v9 = this.f26962b;
            if (v9 == null || (overScroller = (dVar = d.this).f26955d) == null) {
                return;
            }
            boolean zComputeScrollOffset = overScroller.computeScrollOffset();
            CoordinatorLayout coordinatorLayout = this.f26961a;
            if (!zComputeScrollOffset) {
                dVar.D(coordinatorLayout, v9);
                return;
            }
            dVar.F(coordinatorLayout, v9, dVar.f26955d.getCurrY());
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            v9.postOnAnimation(this);
        }
    }

    public d() {
        this.f26957f = -1;
        this.f26959h = -1;
    }

    public boolean A(V v9) {
        return false;
    }

    public int B(V v9) {
        return -v9.getHeight();
    }

    public int C(V v9) {
        return v9.getHeight();
    }

    public int E(CoordinatorLayout coordinatorLayout, V v9, int i10, int i11, int i12) {
        int iF;
        int iX = x();
        if (i11 == 0 || iX < i11 || iX > i12 || iX == (iF = Bd.c.f(i10, i11, i12))) {
            return 0;
        }
        g gVar = this.f26968a;
        if (gVar != null) {
            gVar.b(iF);
        } else {
            this.f26969b = iF;
        }
        return iX - iF;
    }

    public final void F(CoordinatorLayout coordinatorLayout, View view, int i10) {
        E(coordinatorLayout, view, i10, Integer.MIN_VALUE, Log.LOG_LEVEL_OFF);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0046  */
    /* JADX WARN: Code duplicated, block: B:26:0x0060  */
    /* JADX WARN: Code duplicated, block: B:29:0x0065  */
    /* JADX WARN: Code duplicated, block: B:31:0x0071  */
    /* JADX WARN: Code duplicated, block: B:40:0x008b  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, V v9, MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        int y10;
        boolean z10;
        OverScroller overScroller;
        int iFindPointerIndex;
        if (this.f26959h < 0) {
            this.f26959h = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.f26956e) {
            int i10 = this.f26957f;
            if (i10 != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i10)) != -1) {
                int y11 = (int) motionEvent.getY(iFindPointerIndex);
                if (Math.abs(y11 - this.f26958g) > this.f26959h) {
                    this.f26958g = y11;
                    return true;
                }
                if (motionEvent.getActionMasked() == 0) {
                    this.f26957f = -1;
                    int x10 = (int) motionEvent.getX();
                    y10 = (int) motionEvent.getY();
                    if (A(v9)) {
                        z10 = false;
                    } else {
                        z10 = false;
                    }
                    this.f26956e = z10;
                    if (z10) {
                        this.f26958g = y10;
                        this.f26957f = motionEvent.getPointerId(0);
                        if (this.f26960j == null) {
                            this.f26960j = VelocityTracker.obtain();
                        }
                        overScroller = this.f26955d;
                        if (overScroller != null) {
                            this.f26955d.abortAnimation();
                            return true;
                        }
                    }
                }
                velocityTracker = this.f26960j;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
            }
        } else {
            if (motionEvent.getActionMasked() == 0) {
                this.f26957f = -1;
                int x11 = (int) motionEvent.getX();
                y10 = (int) motionEvent.getY();
                if (A(v9) || !coordinatorLayout.l(v9, x11, y10)) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                this.f26956e = z10;
                if (z10) {
                    this.f26958g = y10;
                    this.f26957f = motionEvent.getPointerId(0);
                    if (this.f26960j == null) {
                        this.f26960j = VelocityTracker.obtain();
                    }
                    overScroller = this.f26955d;
                    if (overScroller != null && !overScroller.isFinished()) {
                        this.f26955d.abortAnimation();
                        return true;
                    }
                }
            }
            velocityTracker = this.f26960j;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00da A[ADDED_TO_REGION] */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean w(CoordinatorLayout coordinatorLayout, V v9, MotionEvent motionEvent) {
        boolean z10;
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f26957f);
                if (iFindPointerIndex != -1) {
                    int y10 = (int) motionEvent.getY(iFindPointerIndex);
                    int i10 = this.f26958g - y10;
                    this.f26958g = y10;
                    E(coordinatorLayout, v9, y() - i10, B(v9), 0);
                }
            }
            if (actionMasked != 3) {
                if (actionMasked == 6) {
                    int i11 = motionEvent.getActionIndex() == 0 ? 1 : 0;
                    this.f26957f = motionEvent.getPointerId(i11);
                    this.f26958g = (int) (motionEvent.getY(i11) + 0.5f);
                }
            }
            z10 = false;
            velocityTracker2 = this.f26960j;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            return !this.f26956e || z10;
        }
        VelocityTracker velocityTracker3 = this.f26960j;
        if (velocityTracker3 != null) {
            velocityTracker3.addMovement(motionEvent);
            this.f26960j.computeCurrentVelocity(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
            float yVelocity = this.f26960j.getYVelocity(this.f26957f);
            int i12 = -C(v9);
            Runnable runnable = this.f26954c;
            if (runnable != null) {
                v9.removeCallbacks(runnable);
                this.f26954c = null;
            }
            if (this.f26955d == null) {
                this.f26955d = new OverScroller(v9.getContext());
            }
            this.f26955d.fling(0, x(), 0, Math.round(yVelocity), 0, 0, i12, 0);
            if (this.f26955d.computeScrollOffset()) {
                a aVar = new a(coordinatorLayout, v9);
                this.f26954c = aVar;
                WeakHashMap<View, Q> weakHashMap = E.f82782a;
                v9.postOnAnimation(aVar);
            } else {
                D(coordinatorLayout, v9);
            }
            z10 = true;
        }
        this.f26956e = false;
        this.f26957f = -1;
        velocityTracker = this.f26960j;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f26960j = null;
        }
        velocityTracker2 = this.f26960j;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        if (this.f26956e) {
        }
        z10 = false;
        this.f26956e = false;
        this.f26957f = -1;
        velocityTracker = this.f26960j;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f26960j = null;
        }
        velocityTracker2 = this.f26960j;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        if (this.f26956e) {
        }
    }

    public d(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f26957f = -1;
        this.f26959h = -1;
    }

    public void D(CoordinatorLayout coordinatorLayout, V v9) {
    }
}
