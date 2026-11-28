package p365rf;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<b> f75104a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ValueAnimator f75105b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f75106c = new a();

    /* JADX INFO: compiled from: MusicApp */
    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            s sVar = s.this;
            if (sVar.f75105b == animator) {
                sVar.f75105b = null;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {
    }

    public final void a(int[] iArr, ValueAnimator valueAnimator) {
        b bVar = new b();
        valueAnimator.addListener(this.f75106c);
        this.f75104a.add(bVar);
    }
}
