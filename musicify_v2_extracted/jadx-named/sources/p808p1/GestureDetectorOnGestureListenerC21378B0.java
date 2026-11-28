package p808p1;

import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.compose.p555ui.platform.ViewTreeObserverOnGlobalLayoutListenerC8824a;
import kotlin.Unit;

/* JADX INFO: renamed from: p1.B0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class GestureDetectorOnGestureListenerC21378B0 implements GestureDetector.OnGestureListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C21381C0 f69460a;

    public GestureDetectorOnGestureListenerC21378B0(C21381C0 c21381c0) {
        this.f69460a = c21381c0;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        C21381C0 c21381c0 = this.f69460a;
        if (!c21381c0.f69465c) {
            int i10 = c21381c0.f69464b;
            ViewTreeObserverOnGlobalLayoutListenerC8824a.i iVar = c21381c0.f69463a;
            if (i10 == 1) {
                if (Math.abs(f10) > Math.abs(f11)) {
                    ViewTreeObserverOnGlobalLayoutListenerC8824a.this.getFocusOwner().mo8560c(f10 > 0.0f ? 1 : 2, false);
                    Unit unit = Unit.f64582a;
                    return true;
                }
            } else if (i10 == 2 && Math.abs(f11) > Math.abs(f10)) {
                ViewTreeObserverOnGlobalLayoutListenerC8824a.this.getFocusOwner().mo8560c(f11 > 0.0f ? 1 : 2, false);
                Unit unit2 = Unit.f64582a;
            }
        }
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
