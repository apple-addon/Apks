package tf;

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
import p491Xe.C7829b;
import p609e.C18191b;
import p788o3.C21044b;
import p943x2.C24861E;
import p943x2.C24873Q;

/* JADX INFO: renamed from: tf.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23337j extends AbstractC23328a<View> {

    /* JADX INFO: renamed from: g */
    public final float f78022g;

    /* JADX INFO: renamed from: h */
    public final float f78023h;

    /* JADX INFO: renamed from: i */
    public final float f78024i;

    public C23337j(View view) {
        super(view);
        Resources resources = view.getResources();
        this.f78022g = resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_x_distance_shrink);
        this.f78023h = resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_x_distance_grow);
        this.f78024i = resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_y_distance);
    }

    /* JADX INFO: renamed from: a */
    public final void m29641a() {
        C18191b c18191b = this.f78000f;
        this.f78000f = null;
        if (c18191b == null) {
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        V v9 = this.f77996b;
        animatorSet.playTogether(ObjectAnimator.ofFloat(v9, (Property<V, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(v9, (Property<V, Float>) View.SCALE_Y, 1.0f));
        if (v9 instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) v9;
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                animatorSet.playTogether(ObjectAnimator.ofFloat(viewGroup.getChildAt(i10), (Property<View, Float>) View.SCALE_Y, 1.0f));
            }
        }
        animatorSet.setDuration(this.f77999e);
        animatorSet.start();
    }

    /* JADX INFO: renamed from: b */
    public final void m29642b(C18191b c18191b, int i10, AnimatorListenerAdapter animatorListenerAdapter, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        int i11;
        boolean z10 = c18191b.f58503d == 0;
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        V v9 = this.f77996b;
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
        objectAnimatorOfFloat.setInterpolator(new C21044b());
        objectAnimatorOfFloat.setDuration(C7829b.m10267c(c18191b.f58502c, this.f77997c, this.f77998d));
        objectAnimatorOfFloat.addListener(new C23336i(this, z10, i10));
        objectAnimatorOfFloat.addListener(animatorListenerAdapter);
        objectAnimatorOfFloat.start();
    }

    /* JADX INFO: renamed from: c */
    public final void m29643c(float f10, int i10, boolean z10) {
        float interpolation = this.f77995a.getInterpolation(f10);
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        V v9 = this.f77996b;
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
            float f13 = this.f78022g / f11;
            float f14 = this.f78023h / f11;
            float f15 = this.f78024i / f12;
            if (z11) {
                f11 = 0.0f;
            }
            v9.setPivotX(f11);
            if (!z12) {
                f14 = -f13;
            }
            float fM10265a = C7829b.m10265a(0.0f, f14, interpolation);
            float f16 = fM10265a + 1.0f;
            v9.setScaleX(f16);
            float fM10265a2 = 1.0f - C7829b.m10265a(0.0f, f15, interpolation);
            v9.setScaleY(fM10265a2);
            if (v9 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) v9;
                for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
                    View childAt = viewGroup.getChildAt(i11);
                    childAt.setPivotX(z11 ? childAt.getWidth() + (width - childAt.getRight()) : -childAt.getLeft());
                    childAt.setPivotY(-childAt.getTop());
                    float f17 = z12 ? 1.0f - fM10265a : 1.0f;
                    float f18 = fM10265a2 != 0.0f ? (f16 / fM10265a2) * f17 : 1.0f;
                    childAt.setScaleX(f17);
                    childAt.setScaleY(f18);
                }
            }
        }
    }
}
