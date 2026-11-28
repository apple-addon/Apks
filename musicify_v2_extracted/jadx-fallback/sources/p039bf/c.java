package p039bf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends android.animation.AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f36107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.appcompat.widget.ActionMenuView f36108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f36109c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f36110d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.bottomappbar.BottomAppBar f36111e;

    public c(com.google.android.material.bottomappbar.BottomAppBar r1, androidx.appcompat.widget.ActionMenuView r2, int r3, boolean r4) {
            r0 = this;
            r0.f36111e = r1
            r0.f36108b = r2
            r0.f36109c = r3
            r0.f36110d = r4
            r0.<init>()
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(android.animation.Animator r1) {
            r0 = this;
            r1 = 1
            r0.f36107a = r1
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(android.animation.Animator r4) {
            r3 = this;
            boolean r4 = r3.f36107a
            if (r4 != 0) goto L13
            com.google.android.material.bottomappbar.BottomAppBar r4 = r3.f36111e
            r4.getClass()
            androidx.appcompat.widget.ActionMenuView r0 = r3.f36108b
            int r1 = r3.f36109c
            boolean r3 = r3.f36110d
            r2 = 0
            r4.L(r0, r1, r3, r2)
        L13:
            return
    }
}
