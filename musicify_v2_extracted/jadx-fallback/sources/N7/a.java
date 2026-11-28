package N7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements Q2.b.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ N7.b f13207a;

    public a(N7.b r1) {
            r0 = this;
            r0.<init>()
            r0.f13207a = r1
            return
    }

    @Override // Q2.b.i
    public final void b() {
            r3 = this;
            N7.b r0 = r3.f13207a
            Q2.d r1 = r0.f13208a
            java.util.ArrayList<Q2.b$i> r1 = r1.f15638k
            int r3 = r1.indexOf(r3)
            r2 = 0
            if (r3 < 0) goto L10
            r1.set(r3, r2)
        L10:
            java.util.ArrayList r3 = r0.getListeners()
            if (r3 == 0) goto L45
            java.util.ArrayList r3 = r0.getListeners()
            java.lang.Object r3 = r3.clone()
            boolean r1 = r3 instanceof java.util.ArrayList
            if (r1 == 0) goto L25
            r2 = r3
            java.util.ArrayList r2 = (java.util.ArrayList) r2
        L25:
            if (r2 == 0) goto L45
            java.util.Iterator r3 = r2.iterator()
            java.lang.String r1 = "iterator(...)"
            kotlin.jvm.internal.l.f(r3, r1)
        L30:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L45
            java.lang.Object r1 = r3.next()
            java.lang.String r2 = "next(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            android.animation.Animator$AnimatorListener r1 = (android.animation.Animator.AnimatorListener) r1
            r1.onAnimationEnd(r0)
            goto L30
        L45:
            return
    }
}
