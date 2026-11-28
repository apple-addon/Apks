package p808p1;

import android.os.Build;
import android.view.ViewConfiguration;

/* JADX INFO: renamed from: p1.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21420W implements InterfaceC21475p1 {

    /* JADX INFO: renamed from: a */
    public final ViewConfiguration f69546a;

    public C21420W(ViewConfiguration viewConfiguration) {
        this.f69546a = viewConfiguration;
    }

    @Override // p808p1.InterfaceC21475p1
    /* JADX INFO: renamed from: a */
    public final long mo27610a() {
        return ViewConfiguration.getDoubleTapTimeout();
    }

    @Override // p808p1.InterfaceC21475p1
    /* JADX INFO: renamed from: b */
    public final long mo27611b() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // p808p1.InterfaceC21475p1
    /* JADX INFO: renamed from: c */
    public final float mo28159c() {
        return this.f69546a.getScaledMinimumFlingVelocity();
    }

    @Override // p808p1.InterfaceC21475p1
    /* JADX INFO: renamed from: d */
    public final float mo28160d() {
        if (Build.VERSION.SDK_INT >= 34) {
            return this.f69546a.getScaledHandwritingSlop();
        }
        return 2.0f;
    }

    @Override // p808p1.InterfaceC21475p1
    /* JADX INFO: renamed from: f */
    public final float mo28161f() {
        return this.f69546a.getScaledMaximumFlingVelocity();
    }

    @Override // p808p1.InterfaceC21475p1
    /* JADX INFO: renamed from: g */
    public final float mo27613g() {
        return this.f69546a.getScaledTouchSlop();
    }

    @Override // p808p1.InterfaceC21475p1
    /* JADX INFO: renamed from: h */
    public final float mo28162h() {
        if (Build.VERSION.SDK_INT >= 34) {
            return this.f69546a.getScaledHandwritingGestureLineMargin();
        }
        return 16.0f;
    }
}
