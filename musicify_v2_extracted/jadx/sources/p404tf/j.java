package p404tf;

import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.util.Property;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import com.apple.android.music.R;
import java.util.WeakHashMap;
import p089e.C4946b;
import p293o3.b;
import p468x2.E;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends a<View> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f76276g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f76277h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f76278i;

    public j(View view) {
        super(view);
        Resources resources = view.getResources();
        this.f76276g = resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_x_distance_shrink);
        this.f76277h = resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_x_distance_grow);
        this.f76278i = resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_y_distance);
    }

    public final void a() {
        C4946b c4946b = this.f76255f;
        this.f76255f = null;
        if (c4946b == null) {
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        V v9 = this.f76251b;
        animatorSet.playTogether(ObjectAnimator.ofFloat(v9, (Property<V, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(v9, (Property<V, Float>) View.SCALE_Y, 1.0f));
        if (v9 instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) v9;
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                animatorSet.playTogether(ObjectAnimator.ofFloat(viewGroup.getChildAt(i10), (Property<View, Float>) View.SCALE_Y, 1.0f));
            }
        }
        animatorSet.setDuration(this.f76254e);
        animatorSet.start();
    }

    public final void b(C4946b c4946b, int i10, AnimatorListenerAdapter animatorListenerAdapter, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        int i11;
        boolean z10 = c4946b.f56991d == 0;
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        V v9 = this.f76251b;
        boolean z11 = (Gravity.getAbsoluteGravity(i10, v9.getLayoutDirection()) & 3) == 3;
        float scaleX = v9.getScaleX() * v9.getWidth();
        ViewGroup.LayoutParams layoutParams = v9.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            i11 = z11 ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
        } else {
            i11 = 0;
        }
        float f10 = scaleX + i11;
        Property property = View.TRANSLATION_X;
        if (z11) {
            f10 = -f10;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(v9, (Property<V, Float>) property, f10);
        if (animatorUpdateListener != null) {
            objectAnimatorOfFloat.addUpdateListener(animatorUpdateListener);
        }
        objectAnimatorOfFloat.setInterpolator(new b());
        objectAnimatorOfFloat.setDuration(Xe.b.c(c4946b.f56990c, this.f76252c, this.f76253d));
        objectAnimatorOfFloat.addListener(new i(this, z10, i10));
        objectAnimatorOfFloat.addListener(animatorListenerAdapter);
        objectAnimatorOfFloat.start();
    }

    public final void c(float f10, int i10, boolean z10) {
        float interpolation = this.f76250a.getInterpolation(f10);
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        V v9 = this.f76251b;
        boolean z11 = (Gravity.getAbsoluteGravity(i10, v9.getLayoutDirection()) & 3) == 3;
        boolean z12 = z10 == z11;
        int width = v9.getWidth();
        int height = v9.getHeight();
        float f11 = width;
        if (f11 > 0.0f) {
            float f12 = height;
            if (f12 <= 0.0f) {
                return;
            }
            float f13 = this.f76276g / f11;
            float f14 = this.f76277h / f11;
            float f15 = this.f76278i / f12;
            if (z11) {
                f11 = 0.0f;
            }
            v9.setPivotX(f11);
            if (!z12) {
                f14 = -f13;
            }
            float fA = Xe.b.a(0.0f, f14, interpolation);
            float f16 = fA + 1.0f;
            v9.setScaleX(f16);
            float fA2 = 1.0f - Xe.b.a(0.0f, f15, interpolation);
            v9.setScaleY(fA2);
            if (v9 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) v9;
                for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
                    View childAt = viewGroup.getChildAt(i11);
                    childAt.setPivotX(z11 ? childAt.getWidth() + (width - childAt.getRight()) : -childAt.getLeft());
                    childAt.setPivotY(-childAt.getTop());
                    float f17 = z12 ? 1.0f - fA : 1.0f;
                    float f18 = fA2 != 0.0f ? (f16 / fA2) * f17 : 1.0f;
                    childAt.setScaleX(f17);
                    childAt.setScaleY(f18);
                }
            }
        }
    }
}
