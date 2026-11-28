package p834qf;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.floatingactionbutton.C17630d;
import com.google.android.material.floatingactionbutton.C17631e;

/* JADX INFO: renamed from: qf.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22807c extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public boolean f76032a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f76033b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C17630d f76034c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C17631e f76035d;

    public C22807c(C17631e c17631e, boolean z10, C17630d c17630d) {
        this.f76035d = c17631e;
        this.f76033b = z10;
        this.f76034c = c17630d;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f76032a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        C17631e c17631e = this.f76035d;
        c17631e.f56300r = 0;
        c17631e.f56294l = null;
        if (this.f76032a) {
            return;
        }
        boolean z10 = this.f76033b;
        c17631e.f56304v.m29280b(z10 ? 8 : 4, z10);
        C17630d c17630d = this.f76034c;
        if (c17630d != null) {
            c17630d.f56268a.mo14258a(c17630d.f56269b);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        C17631e c17631e = this.f76035d;
        c17631e.f56304v.m29280b(0, this.f76033b);
        c17631e.f56300r = 1;
        c17631e.f56294l = animator;
        this.f76032a = false;
    }
}
