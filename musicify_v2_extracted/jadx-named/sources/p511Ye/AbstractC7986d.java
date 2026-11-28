package p511Ye;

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
import p035Bd.C0354c;
import p943x2.C24861E;
import p943x2.C24873Q;

/* JADX INFO: renamed from: Ye.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC7986d<V extends View> extends C7988f<V> {

    /* JADX INFO: renamed from: c */
    public a f27321c;

    /* JADX INFO: renamed from: d */
    public OverScroller f27322d;

    /* JADX INFO: renamed from: e */
    public boolean f27323e;

    /* JADX INFO: renamed from: f */
    public int f27324f;

    /* JADX INFO: renamed from: g */
    public int f27325g;

    /* JADX INFO: renamed from: h */
    public int f27326h;

    /* JADX INFO: renamed from: j */
    public VelocityTracker f27327j;

    /* JADX INFO: renamed from: Ye.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final CoordinatorLayout f27328a;

        /* JADX INFO: renamed from: b */
        public final V f27329b;

        public a(CoordinatorLayout coordinatorLayout, V v9) {
            this.f27328a = coordinatorLayout;
            this.f27329b = v9;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AbstractC7986d abstractC7986d;
            OverScroller overScroller;
            V v9 = this.f27329b;
            if (v9 == null || (overScroller = (abstractC7986d = AbstractC7986d.this).f27322d) == null) {
                return;
            }
            boolean zComputeScrollOffset = overScroller.computeScrollOffset();
            CoordinatorLayout coordinatorLayout = this.f27328a;
            if (!zComputeScrollOffset) {
                abstractC7986d.mo10431D(coordinatorLayout, v9);
                return;
            }
            abstractC7986d.m10433F(coordinatorLayout, v9, abstractC7986d.f27322d.getCurrY());
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            v9.postOnAnimation(this);
        }
    }

    public AbstractC7986d() {
        this.f27324f = -1;
        this.f27326h = -1;
    }

    /* JADX INFO: renamed from: A */
    public boolean mo10428A(V v9) {
        return false;
    }

    /* JADX INFO: renamed from: B */
    public int mo10429B(V v9) {
        return -v9.getHeight();
    }

    /* JADX INFO: renamed from: C */
    public int mo10430C(V v9) {
        return v9.getHeight();
    }

    /* JADX INFO: renamed from: E */
    public int mo10432E(CoordinatorLayout coordinatorLayout, V v9, int i10, int i11, int i12) {
        int iM562f;
        int iM10442x = m10442x();
        if (i11 == 0 || iM10442x < i11 || iM10442x > i12 || iM10442x == (iM562f = C0354c.m562f(i10, i11, i12))) {
            return 0;
        }
        C7989g c7989g = this.f27335a;
        if (c7989g != null) {
            c7989g.m10445b(iM562f);
        } else {
            this.f27336b = iM562f;
        }
        return iM10442x - iM562f;
    }

    /* JADX INFO: renamed from: F */
    public final void m10433F(CoordinatorLayout coordinatorLayout, View view, int i10) {
        mo10432E(coordinatorLayout, view, i10, Integer.MIN_VALUE, Log.LOG_LEVEL_OFF);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0046  */
    /* JADX WARN: Code duplicated, block: B:26:0x0060  */
    /* JADX WARN: Code duplicated, block: B:29:0x0065  */
    /* JADX WARN: Code duplicated, block: B:31:0x0071  */
    /* JADX WARN: Code duplicated, block: B:40:0x008b  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: l */
    public boolean mo10434l(CoordinatorLayout coordinatorLayout, V v9, MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        int y10;
        boolean z10;
        OverScroller overScroller;
        int iFindPointerIndex;
        if (this.f27326h < 0) {
            this.f27326h = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.f27323e) {
            int i10 = this.f27324f;
            if (i10 != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i10)) != -1) {
                int y11 = (int) motionEvent.getY(iFindPointerIndex);
                if (Math.abs(y11 - this.f27325g) > this.f27326h) {
                    this.f27325g = y11;
                    return true;
                }
                if (motionEvent.getActionMasked() == 0) {
                    this.f27324f = -1;
                    int x10 = (int) motionEvent.getX();
                    y10 = (int) motionEvent.getY();
                    if (mo10428A(v9)) {
                        z10 = false;
                    } else {
                        z10 = false;
                    }
                    this.f27323e = z10;
                    if (z10) {
                        this.f27325g = y10;
                        this.f27324f = motionEvent.getPointerId(0);
                        if (this.f27327j == null) {
                            this.f27327j = VelocityTracker.obtain();
                        }
                        overScroller = this.f27322d;
                        if (overScroller != null) {
                            this.f27322d.abortAnimation();
                            return true;
                        }
                    }
                }
                velocityTracker = this.f27327j;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
            }
        } else {
            if (motionEvent.getActionMasked() == 0) {
                this.f27324f = -1;
                int x11 = (int) motionEvent.getX();
                y10 = (int) motionEvent.getY();
                if (mo10428A(v9) || !coordinatorLayout.m11603l(v9, x11, y10)) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                this.f27323e = z10;
                if (z10) {
                    this.f27325g = y10;
                    this.f27324f = motionEvent.getPointerId(0);
                    if (this.f27327j == null) {
                        this.f27327j = VelocityTracker.obtain();
                    }
                    overScroller = this.f27322d;
                    if (overScroller != null && !overScroller.isFinished()) {
                        this.f27322d.abortAnimation();
                        return true;
                    }
                }
            }
            velocityTracker = this.f27327j;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00da A[ADDED_TO_REGION] */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: w */
    public boolean mo10435w(CoordinatorLayout coordinatorLayout, V v9, MotionEvent motionEvent) {
        boolean z10;
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f27324f);
                if (iFindPointerIndex != -1) {
                    int y10 = (int) motionEvent.getY(iFindPointerIndex);
                    int i10 = this.f27325g - y10;
                    this.f27325g = y10;
                    mo10432E(coordinatorLayout, v9, mo10443y() - i10, mo10429B(v9), 0);
                }
            }
            if (actionMasked != 3) {
                if (actionMasked == 6) {
                    int i11 = motionEvent.getActionIndex() == 0 ? 1 : 0;
                    this.f27324f = motionEvent.getPointerId(i11);
                    this.f27325g = (int) (motionEvent.getY(i11) + 0.5f);
                }
            }
            z10 = false;
            velocityTracker2 = this.f27327j;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            return !this.f27323e || z10;
        }
        VelocityTracker velocityTracker3 = this.f27327j;
        if (velocityTracker3 != null) {
            velocityTracker3.addMovement(motionEvent);
            this.f27327j.computeCurrentVelocity(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
            float yVelocity = this.f27327j.getYVelocity(this.f27324f);
            int i12 = -mo10430C(v9);
            Runnable runnable = this.f27321c;
            if (runnable != null) {
                v9.removeCallbacks(runnable);
                this.f27321c = null;
            }
            if (this.f27322d == null) {
                this.f27322d = new OverScroller(v9.getContext());
            }
            this.f27322d.fling(0, m10442x(), 0, Math.round(yVelocity), 0, 0, i12, 0);
            if (this.f27322d.computeScrollOffset()) {
                a aVar = new a(coordinatorLayout, v9);
                this.f27321c = aVar;
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                v9.postOnAnimation(aVar);
            } else {
                mo10431D(coordinatorLayout, v9);
            }
            z10 = true;
        }
        this.f27323e = false;
        this.f27324f = -1;
        velocityTracker = this.f27327j;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f27327j = null;
        }
        velocityTracker2 = this.f27327j;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        if (this.f27323e) {
        }
        z10 = false;
        this.f27323e = false;
        this.f27324f = -1;
        velocityTracker = this.f27327j;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f27327j = null;
        }
        velocityTracker2 = this.f27327j;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        if (this.f27323e) {
        }
    }

    public AbstractC7986d(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f27324f = -1;
        this.f27326h = -1;
    }

    /* JADX INFO: renamed from: D */
    public void mo10431D(CoordinatorLayout coordinatorLayout, V v9) {
    }
}
