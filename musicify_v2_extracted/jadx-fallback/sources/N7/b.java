package N7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends android.animation.Animator implements N7.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Q2.d f13208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f13209b;

    public b(Q2.d r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.f13208a = r1
            r0.f13209b = r2
            N7.a r2 = new N7.a
            r2.<init>(r0)
            java.util.ArrayList<Q2.b$i> r0 = r1.f15638k
            boolean r1 = r0.contains(r2)
            if (r1 != 0) goto L17
            r0.add(r2)
        L17:
            return
    }

    @Override // android.animation.Animator
    public final void cancel() {
            r4 = this;
            Q2.d r0 = r4.f13208a
            boolean r1 = r0.f15633f
            if (r1 == 0) goto L57
            java.util.ArrayList r1 = r4.getListeners()
            if (r1 == 0) goto L3c
            java.util.ArrayList r1 = r4.getListeners()
            java.lang.Object r1 = r1.clone()
            boolean r2 = r1 instanceof java.util.ArrayList
            if (r2 == 0) goto L1b
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            goto L1c
        L1b:
            r1 = 0
        L1c:
            if (r1 == 0) goto L3c
            java.util.Iterator r1 = r1.iterator()
            java.lang.String r2 = "iterator(...)"
            kotlin.jvm.internal.l.f(r1, r2)
        L27:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L3c
            java.lang.Object r2 = r1.next()
            java.lang.String r3 = "next(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            android.animation.Animator$AnimatorListener r2 = (android.animation.Animator.AnimatorListener) r2
            r2.onAnimationCancel(r4)
            goto L27
        L3c:
            android.os.Looper r4 = android.os.Looper.myLooper()
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            if (r4 != r1) goto L4f
            boolean r4 = r0.f15633f
            if (r4 == 0) goto L57
            r4 = 1
            r0.c(r4)
            return
        L4f:
            android.util.AndroidRuntimeException r4 = new android.util.AndroidRuntimeException
            java.lang.String r0 = "Animations may only be canceled on the main thread"
            r4.<init>(r0)
            throw r4
        L57:
            return
    }

    @Override // android.animation.Animator
    public final void end() {
            r2 = this;
            Q2.d r2 = r2.f13208a
            boolean r0 = r2.f15633f
            if (r0 == 0) goto L10
            r2.e()
            long r0 = android.os.SystemClock.uptimeMillis()
            r2.a(r0)
        L10:
            return
    }

    @Override // android.animation.Animator
    public final long getDuration() {
            r4 = this;
            Q2.d r4 = r4.f13208a
            Q2.e r4 = r4.f15643s
            double r0 = r4.f15647b
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto Lf
            r0 = 0
            return r0
        Lf:
            r0 = -1
            return r0
    }

    @Override // android.animation.Animator
    public final long getStartDelay() {
            r2 = this;
            r0 = 0
            return r0
    }

    @Override // N7.c
    public final java.lang.Object getTag() {
            r0 = this;
            java.lang.String r0 = r0.f13209b
            return r0
    }

    @Override // android.animation.Animator
    public final boolean isRunning() {
            r0 = this;
            Q2.d r0 = r0.f13208a
            boolean r0 = r0.f15633f
            return r0
    }

    @Override // android.animation.Animator
    public final android.animation.Animator setDuration(long r1) {
            r0 = this;
            return r0
    }

    @Override // android.animation.Animator
    public final void setInterpolator(android.animation.TimeInterpolator r1) {
            r0 = this;
            return
    }

    @Override // android.animation.Animator
    public final void setStartDelay(long r1) {
            r0 = this;
            return
    }

    @Override // android.animation.Animator
    public final void start() {
            r3 = this;
            Q2.d r0 = r3.f13208a
            boolean r1 = r0.f15633f
            if (r1 != 0) goto L3f
            r0.f()
            java.util.ArrayList r0 = r3.getListeners()
            if (r0 == 0) goto L3f
            java.util.ArrayList r0 = r3.getListeners()
            java.lang.Object r0 = r0.clone()
            boolean r1 = r0 instanceof java.util.ArrayList
            if (r1 == 0) goto L1e
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            goto L1f
        L1e:
            r0 = 0
        L1f:
            if (r0 == 0) goto L3f
            java.util.Iterator r0 = r0.iterator()
            java.lang.String r1 = "iterator(...)"
            kotlin.jvm.internal.l.f(r0, r1)
        L2a:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L3f
            java.lang.Object r1 = r0.next()
            java.lang.String r2 = "next(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            android.animation.Animator$AnimatorListener r1 = (android.animation.Animator.AnimatorListener) r1
            r1.onAnimationStart(r3)
            goto L2a
        L3f:
            return
    }
}
