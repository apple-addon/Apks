package p312p1;

import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.compose.ui.platform.a;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B0 implements GestureDetector.OnGestureListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0 f67776a;

    public B0(C0 c10) {
        this.f67776a = c10;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        C0 c10 = this.f67776a;
        if (!c10.f67781c) {
            int i10 = c10.f67780b;
            a.i iVar = c10.f67779a;
            if (i10 == 1) {
                if (Math.abs(f10) > Math.abs(f11)) {
                    a.this.getFocusOwner().c(f10 > 0.0f ? 1 : 2, false);
                    Unit unit = Unit.f62964a;
                    return true;
                }
            } else if (i10 == 2 && Math.abs(f11) > Math.abs(f10)) {
                a.this.getFocusOwner().c(f11 > 0.0f ? 1 : 2, false);
                Unit unit2 = Unit.f62964a;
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
