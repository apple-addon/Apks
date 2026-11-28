package p900uf;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.navigation.NavigationView;

/* JADX INFO: renamed from: uf.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23516b extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ DrawerLayout f78635a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ NavigationView f78636b;

    public C23516b(DrawerLayout drawerLayout, NavigationView navigationView) {
        this.f78635a = drawerLayout;
        this.f78636b = navigationView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        NavigationView navigationView = this.f78636b;
        DrawerLayout drawerLayout = this.f78635a;
        drawerLayout.m12096c(navigationView, false);
        drawerLayout.setScrimColor(-1728053248);
    }
}
