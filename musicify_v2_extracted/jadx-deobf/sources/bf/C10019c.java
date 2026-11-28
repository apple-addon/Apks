package bf;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.appcompat.widget.ActionMenuView;
import com.google.android.material.bottomappbar.BottomAppBar;

/* JADX INFO: renamed from: bf.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10019c extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public boolean f36668a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ActionMenuView f36669b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f36670c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f36671d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ BottomAppBar f36672e;

    public C10019c(BottomAppBar bottomAppBar, ActionMenuView actionMenuView, int i10, boolean z10) {
        this.f36672e = bottomAppBar;
        this.f36669b = actionMenuView;
        this.f36670c = i10;
        this.f36671d = z10;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f36668a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (this.f36668a) {
            return;
        }
        BottomAppBar bottomAppBar = this.f36672e;
        bottomAppBar.getClass();
        bottomAppBar.m22226L(this.f36669b, this.f36670c, this.f36671d, false);
    }
}
