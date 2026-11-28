package p312p1;

import android.os.Build;
import android.view.ViewConfiguration;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class W implements p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewConfiguration f67861a;

    public W(ViewConfiguration viewConfiguration) {
        this.f67861a = viewConfiguration;
    }

    @Override // p312p1.p1
    public final long a() {
        return ViewConfiguration.getDoubleTapTimeout();
    }

    @Override // p312p1.p1
    public final long b() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // p312p1.p1
    public final float c() {
        return this.f67861a.getScaledMinimumFlingVelocity();
    }

    @Override // p312p1.p1
    public final float d() {
        if (Build.VERSION.SDK_INT >= 34) {
            return this.f67861a.getScaledHandwritingSlop();
        }
        return 2.0f;
    }

    @Override // p312p1.p1
    public final float f() {
        return this.f67861a.getScaledMaximumFlingVelocity();
    }

    @Override // p312p1.p1
    public final float g() {
        return this.f67861a.getScaledTouchSlop();
    }

    @Override // p312p1.p1
    public final float h() {
        if (Build.VERSION.SDK_INT >= 34) {
            return this.f67861a.getScaledHandwritingGestureLineMargin();
        }
        return 16.0f;
    }
}
