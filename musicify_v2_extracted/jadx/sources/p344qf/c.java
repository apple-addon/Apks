package p344qf;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.floatingactionbutton.d;
import com.google.android.material.floatingactionbutton.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f74318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f74319b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f74320c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f74321d;

    public c(e eVar, boolean z10, d dVar) {
        this.f74321d = eVar;
        this.f74319b = z10;
        this.f74320c = dVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f74318a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        e eVar = this.f74321d;
        eVar.f54841r = 0;
        eVar.l = null;
        if (this.f74318a) {
            return;
        }
        boolean z10 = this.f74319b;
        eVar.f54845v.b(z10 ? 8 : 4, z10);
        d dVar = this.f74320c;
        if (dVar != null) {
            dVar.f54810a.a(dVar.f54811b);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        e eVar = this.f74321d;
        eVar.f54845v.b(0, this.f74319b);
        eVar.f54841r = 1;
        eVar.l = animator;
        this.f74318a = false;
    }
}
