package p312p1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B0 implements android.view.GestureDetector.OnGestureListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p312p1.C0 f67776a;

    public B0(p312p1.C0 r1) {
            r0 = this;
            r0.<init>()
            r0.f67776a = r1
            return
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(android.view.MotionEvent r1) {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(android.view.MotionEvent r4, android.view.MotionEvent r5, float r6, float r7) {
            r3 = this;
            p1.C0 r3 = r3.f67776a
            boolean r4 = r3.f67781c
            r5 = 1
            if (r4 == 0) goto L8
            goto L4c
        L8:
            int r4 = r3.f67780b
            r0 = 0
            androidx.compose.ui.platform.a$i r3 = r3.f67779a
            r1 = 0
            r2 = 2
            if (r4 != r5) goto L2e
            float r4 = java.lang.Math.abs(r6)
            float r7 = java.lang.Math.abs(r7)
            int r4 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r4 <= 0) goto L4c
            int r4 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r4 <= 0) goto L22
            r2 = r5
        L22:
            androidx.compose.ui.platform.a r3 = r3.f30097a
            T0.r r3 = r3.getFocusOwner()
            r3.c(r2, r0)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r5
        L2e:
            if (r4 != r2) goto L4c
            float r4 = java.lang.Math.abs(r7)
            float r6 = java.lang.Math.abs(r6)
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 <= 0) goto L4c
            int r4 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r4 <= 0) goto L41
            r2 = r5
        L41:
            androidx.compose.ui.platform.a r3 = r3.f30097a
            T0.r r3 = r3.getFocusOwner()
            r3.c(r2, r0)
            kotlin.Unit r3 = kotlin.Unit.f62964a
        L4c:
            return r5
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(android.view.MotionEvent r1) {
            r0 = this;
            return
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(android.view.MotionEvent r1, android.view.MotionEvent r2, float r3, float r4) {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(android.view.MotionEvent r1) {
            r0 = this;
            return
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(android.view.MotionEvent r1) {
            r0 = this;
            r0 = 1
            return r0
    }
}
