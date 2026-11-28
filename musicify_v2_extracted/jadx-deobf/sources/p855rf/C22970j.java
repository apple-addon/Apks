package p855rf;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import p174I3.C2212d;

/* JADX INFO: renamed from: rf.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22970j implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final a f76775a;

    /* JADX INFO: renamed from: b */
    public final View[] f76776b;

    /* JADX INFO: renamed from: rf.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo866a(ValueAnimator valueAnimator, View view);
    }

    @SuppressLint({"LambdaLast"})
    public C22970j(a aVar, View... viewArr) {
        this.f76775a = aVar;
        this.f76776b = viewArr;
    }

    /* JADX INFO: renamed from: a */
    public static C22970j m29307a(View... viewArr) {
        return new C22970j(new C2212d(), viewArr);
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        for (View view : this.f76776b) {
            this.f76775a.mo866a(valueAnimator, view);
        }
    }
}
