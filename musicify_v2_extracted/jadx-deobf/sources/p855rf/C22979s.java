package p855rf;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.util.ArrayList;

/* JADX INFO: renamed from: rf.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22979s {

    /* JADX INFO: renamed from: a */
    public final ArrayList<b> f76829a = new ArrayList<>();

    /* JADX INFO: renamed from: b */
    public ValueAnimator f76830b = null;

    /* JADX INFO: renamed from: c */
    public final a f76831c = new a();

    /* JADX INFO: renamed from: rf.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            C22979s c22979s = C22979s.this;
            if (c22979s.f76830b == animator) {
                c22979s.f76830b = null;
            }
        }
    }

    /* JADX INFO: renamed from: rf.s$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {
    }

    /* JADX INFO: renamed from: a */
    public final void m29311a(int[] iArr, ValueAnimator valueAnimator) {
        b bVar = new b();
        valueAnimator.addListener(this.f76831c);
        this.f76829a.add(bVar);
    }
}
