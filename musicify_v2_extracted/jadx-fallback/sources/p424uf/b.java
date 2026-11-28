package p424uf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends android.animation.AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.drawerlayout.widget.DrawerLayout f76881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.navigation.NavigationView f76882b;

    public b(androidx.drawerlayout.widget.DrawerLayout r1, com.google.android.material.navigation.NavigationView r2) {
            r0 = this;
            r0.f76881a = r1
            r0.f76882b = r2
            r0.<init>()
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(android.animation.Animator r2) {
            r1 = this;
            com.google.android.material.navigation.NavigationView r2 = r1.f76882b
            androidx.drawerlayout.widget.DrawerLayout r1 = r1.f76881a
            r0 = 0
            r1.c(r2, r0)
            r2 = -1728053248(0xffffffff99000000, float:-6.617445E-24)
            r1.setScrimColor(r2)
            return
    }
}
