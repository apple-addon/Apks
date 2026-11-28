package p312p1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class W implements p312p1.p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.view.ViewConfiguration f67861a;

    public W(android.view.ViewConfiguration r1) {
            r0 = this;
            r0.<init>()
            r0.f67861a = r1
            return
    }

    @Override // p312p1.p1
    public final long a() {
            r2 = this;
            int r2 = android.view.ViewConfiguration.getDoubleTapTimeout()
            long r0 = (long) r2
            return r0
    }

    @Override // p312p1.p1
    public final long b() {
            r2 = this;
            int r2 = android.view.ViewConfiguration.getLongPressTimeout()
            long r0 = (long) r2
            return r0
    }

    @Override // p312p1.p1
    public final float c() {
            r0 = this;
            android.view.ViewConfiguration r0 = r0.f67861a
            int r0 = r0.getScaledMinimumFlingVelocity()
            float r0 = (float) r0
            return r0
    }

    @Override // p312p1.p1
    public final float d() {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto Le
            android.view.ViewConfiguration r2 = r2.f67861a
            int r2 = A1.C0940d.a(r2)
            float r2 = (float) r2
            return r2
        Le:
            r2 = 1073741824(0x40000000, float:2.0)
            return r2
    }

    @Override // p312p1.p1
    public final float f() {
            r0 = this;
            android.view.ViewConfiguration r0 = r0.f67861a
            int r0 = r0.getScaledMaximumFlingVelocity()
            float r0 = (float) r0
            return r0
    }

    @Override // p312p1.p1
    public final float g() {
            r0 = this;
            android.view.ViewConfiguration r0 = r0.f67861a
            int r0 = r0.getScaledTouchSlop()
            float r0 = (float) r0
            return r0
    }

    @Override // p312p1.p1
    public final float h() {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto Le
            android.view.ViewConfiguration r2 = r2.f67861a
            int r2 = A1.C0939c.b(r2)
            float r2 = (float) r2
            return r2
        Le:
            r2 = 1098907648(0x41800000, float:16.0)
            return r2
    }
}
