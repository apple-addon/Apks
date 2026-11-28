package tf;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.RoundedCorner;
import android.view.View;
import android.view.WindowInsets;
import com.apple.android.music.R;

/* JADX INFO: renamed from: tf.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23335h extends AbstractC23328a<View> {

    /* JADX INFO: renamed from: g */
    public final float f78012g;

    /* JADX INFO: renamed from: h */
    public final float f78013h;

    /* JADX INFO: renamed from: i */
    public float f78014i;

    /* JADX INFO: renamed from: j */
    public Rect f78015j;

    /* JADX INFO: renamed from: k */
    public Rect f78016k;

    /* JADX INFO: renamed from: l */
    public Integer f78017l;

    /* JADX INFO: renamed from: tf.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ View f78018a;

        public a(View view) {
            this.f78018a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            View view = this.f78018a;
            if (view != null) {
                view.setVisibility(0);
            }
        }
    }

    public C23335h(View view) {
        super(view);
        Resources resources = view.getResources();
        this.f78012g = resources.getDimension(R.dimen.m3_back_progress_main_container_min_edge_gap);
        this.f78013h = resources.getDimension(R.dimen.m3_back_progress_main_container_max_translation_y);
    }

    /* JADX INFO: renamed from: a */
    public final AnimatorSet m29639a(View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        V v9 = this.f77996b;
        animatorSet.playTogether(ObjectAnimator.ofFloat(v9, (Property<V, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(v9, (Property<V, Float>) View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(v9, (Property<V, Float>) View.TRANSLATION_X, 0.0f), ObjectAnimator.ofFloat(v9, (Property<V, Float>) View.TRANSLATION_Y, 0.0f));
        animatorSet.addListener(new a(view));
        return animatorSet;
    }

    /* JADX INFO: renamed from: b */
    public final int m29640b() {
        WindowInsets rootWindowInsets;
        if (this.f78017l == null) {
            int[] iArr = new int[2];
            V v9 = this.f77996b;
            v9.getLocationOnScreen(iArr);
            int iMax = 0;
            if (iArr[1] == 0 && Build.VERSION.SDK_INT >= 31 && (rootWindowInsets = v9.getRootWindowInsets()) != null) {
                RoundedCorner roundedCorner = rootWindowInsets.getRoundedCorner(0);
                int radius = roundedCorner != null ? roundedCorner.getRadius() : 0;
                RoundedCorner roundedCorner2 = rootWindowInsets.getRoundedCorner(1);
                int iMax2 = Math.max(radius, roundedCorner2 != null ? roundedCorner2.getRadius() : 0);
                RoundedCorner roundedCorner3 = rootWindowInsets.getRoundedCorner(3);
                int radius2 = roundedCorner3 != null ? roundedCorner3.getRadius() : 0;
                RoundedCorner roundedCorner4 = rootWindowInsets.getRoundedCorner(2);
                iMax = Math.max(iMax2, Math.max(radius2, roundedCorner4 != null ? roundedCorner4.getRadius() : 0));
            }
            this.f78017l = Integer.valueOf(iMax);
        }
        return this.f78017l.intValue();
    }
}
