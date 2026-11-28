package S1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r extends kotlin.jvm.internal.n implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.view.ViewGroup f19077b;

    public /* synthetic */ r(android.view.ViewGroup r1, int r2) {
            r0 = this;
            r0.f19076a = r2
            r0.f19077b = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f19076a
            switch(r0) {
                case 0: goto L20;
                default: goto L5;
            }
        L5:
            android.view.MotionEvent r2 = (android.view.MotionEvent) r2
            int r0 = r2.getActionMasked()
            android.view.ViewGroup r1 = r1.f19077b
            R1.s r1 = (R1.s) r1
            switch(r0) {
                case 0: goto L17;
                case 1: goto L17;
                case 2: goto L17;
                case 3: goto L17;
                case 4: goto L17;
                case 5: goto L17;
                case 6: goto L17;
                default: goto L12;
            }
        L12:
            boolean r1 = r1.dispatchGenericMotionEvent(r2)
            goto L1b
        L17:
            boolean r1 = r1.dispatchTouchEvent(r2)
        L1b:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            return r1
        L20:
            m1.A r2 = (p252m1.A) r2
            m1.A r2 = r2.E()
            kotlin.jvm.internal.l.d(r2)
            android.view.ViewGroup r1 = r1.f19077b
            S1.L r1 = (S1.L) r1
            r1.n(r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
