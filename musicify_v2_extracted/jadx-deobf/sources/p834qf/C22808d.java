package p834qf;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.floatingactionbutton.C17630d;
import com.google.android.material.floatingactionbutton.C17631e;

/* JADX INFO: renamed from: qf.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22808d extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f76036a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17630d f76037b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C17631e f76038c;

    public C22808d(C17631e c17631e, boolean z10, C17630d c17630d) {
        this.f76038c = c17631e;
        this.f76036a = z10;
        this.f76037b = c17630d;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        C17631e c17631e = this.f76038c;
        c17631e.f56300r = 0;
        c17631e.f56294l = null;
        C17630d c17630d = this.f76037b;
        if (c17630d != null) {
            c17630d.f56268a.mo14259b();
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        C17631e c17631e = this.f76038c;
        c17631e.f56304v.m29280b(0, this.f76036a);
        c17631e.f56300r = 2;
        c17631e.f56294l = animator;
    }
}
