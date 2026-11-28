package p365rf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j implements android.animation.ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final rf.j.a f75051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.view.View[] f75052b;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void a(android.animation.ValueAnimator r1, android.view.View r2);
    }

    @android.annotation.SuppressLint({"LambdaLast"})
    public j(rf.j.a r1, android.view.View... r2) {
            r0 = this;
            r0.<init>()
            r0.f75051a = r1
            r0.f75052b = r2
            return
    }

    public static p365rf.j a(android.view.View... r2) {
            rf.j r0 = new rf.j
            I3.d r1 = new I3.d
            r1.<init>()
            r0.<init>(r1, r2)
            return r0
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(android.animation.ValueAnimator r6) {
            r5 = this;
            android.view.View[] r0 = r5.f75052b
            int r1 = r0.length
            r2 = 0
        L4:
            if (r2 >= r1) goto L10
            r3 = r0[r2]
            rf.j$a r4 = r5.f75051a
            r4.a(r6, r3)
            int r2 = r2 + 1
            goto L4
        L10:
            return
    }
}
