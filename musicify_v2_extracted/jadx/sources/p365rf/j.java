package p365rf;

import I3.C1283d;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.view.View;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f75051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View[] f75052b;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void a(ValueAnimator valueAnimator, View view);
    }

    @SuppressLint({"LambdaLast"})
    public j(a aVar, View... viewArr) {
        this.f75051a = aVar;
        this.f75052b = viewArr;
    }

    public static j a(View... viewArr) {
        return new j(new C1283d(), viewArr);
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        for (View view : this.f75052b) {
            this.f75051a.a(valueAnimator, view);
        }
    }
}
