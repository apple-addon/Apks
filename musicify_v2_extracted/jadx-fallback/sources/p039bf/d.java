package p039bf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends android.animation.AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f36113b;

    public /* synthetic */ d(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f36112a = r2
            r0.f36113b = r1
            r0.<init>()
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(android.animation.Animator r2) {
            r1 = this;
            int r0 = r1.f36112a
            switch(r0) {
                case 1: goto L9;
                default: goto L5;
            }
        L5:
            super.onAnimationCancel(r2)
            return
        L9:
            java.lang.Object r1 = r1.f36113b
            qf.a r1 = (p344qf.a) r1
            r1.c()
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(android.animation.Animator r2) {
            r1 = this;
            int r0 = r1.f36112a
            switch(r0) {
                case 1: goto L9;
                default: goto L5;
            }
        L5:
            super.onAnimationEnd(r2)
            return
        L9:
            java.lang.Object r1 = r1.f36113b
            qf.a r1 = (p344qf.a) r1
            r1.b()
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(android.animation.Animator r2) {
            r1 = this;
            int r0 = r1.f36112a
            switch(r0) {
                case 0: goto Ld;
                default: goto L5;
            }
        L5:
            java.lang.Object r1 = r1.f36113b
            qf.a r1 = (p344qf.a) r1
            r1.onAnimationStart(r2)
            return
        Ld:
            java.lang.Object r1 = r1.f36113b
            com.google.android.material.bottomappbar.BottomAppBar r1 = (com.google.android.material.bottomappbar.BottomAppBar) r1
            com.google.android.material.bottomappbar.BottomAppBar$a r0 = r1.f54351U0
            r0.onAnimationStart(r2)
            android.view.View r2 = r1.D()
            boolean r0 = r2 instanceof com.google.android.material.floatingactionbutton.FloatingActionButton
            if (r0 == 0) goto L21
            com.google.android.material.floatingactionbutton.FloatingActionButton r2 = (com.google.android.material.floatingactionbutton.FloatingActionButton) r2
            goto L22
        L21:
            r2 = 0
        L22:
            if (r2 == 0) goto L2b
            float r1 = com.google.android.material.bottomappbar.BottomAppBar.x(r1)
            r2.setTranslationX(r1)
        L2b:
            return
    }
}
