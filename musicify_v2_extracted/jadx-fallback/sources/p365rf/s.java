package p365rf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList<rf.s.b> f75104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public android.animation.ValueAnimator f75105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final rf.s.a f75106c;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends android.animation.AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p365rf.s f75107a;

        public a(p365rf.s r1) {
                r0 = this;
                r0.f75107a = r1
                r0.<init>()
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(android.animation.Animator r2) {
                r1 = this;
                rf.s r1 = r1.f75107a
                android.animation.ValueAnimator r0 = r1.f75105b
                if (r0 != r2) goto L9
                r2 = 0
                r1.f75105b = r2
            L9:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {
    }

    public s() {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f75104a = r0
            r0 = 0
            r1.f75105b = r0
            rf.s$a r0 = new rf.s$a
            r0.<init>(r1)
            r1.f75106c = r0
            return
    }

    public final void a(int[] r2, android.animation.ValueAnimator r3) {
            r1 = this;
            rf.s$b r2 = new rf.s$b
            r2.<init>()
            rf.s$a r0 = r1.f75106c
            r3.addListener(r0)
            java.util.ArrayList<rf.s$b> r1 = r1.f75104a
            r1.add(r2)
            return
    }
}
