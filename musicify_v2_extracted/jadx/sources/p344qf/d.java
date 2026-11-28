package p344qf;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.floatingactionbutton.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f74322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.floatingactionbutton.d f74323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f74324c;

    public d(e eVar, boolean z10, com.google.android.material.floatingactionbutton.d dVar) {
        this.f74324c = eVar;
        this.f74322a = z10;
        this.f74323b = dVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        e eVar = this.f74324c;
        eVar.f54841r = 0;
        eVar.l = null;
        com.google.android.material.floatingactionbutton.d dVar = this.f74323b;
        if (dVar != null) {
            dVar.f54810a.b();
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        e eVar = this.f74324c;
        eVar.f54845v.b(0, this.f74322a);
        eVar.f54841r = 2;
        eVar.l = animator;
    }
}
