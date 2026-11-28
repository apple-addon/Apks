package tf;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import com.apple.android.music.R;
import p491Xe.C7829b;
import p788o3.C21044b;

/* JADX INFO: renamed from: tf.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23333f extends AbstractC23328a<View> {

    /* JADX INFO: renamed from: g */
    public final float f78009g;

    /* JADX INFO: renamed from: h */
    public final float f78010h;

    public C23333f(View view) {
        super(view);
        Resources resources = view.getResources();
        this.f78009g = resources.getDimension(R.dimen.m3_back_progress_bottom_container_max_scale_x_distance);
        this.f78010h = resources.getDimension(R.dimen.m3_back_progress_bottom_container_max_scale_y_distance);
    }

    /* JADX INFO: renamed from: a */
    public final AnimatorSet m29637a() {
        AnimatorSet animatorSet = new AnimatorSet();
        V v9 = this.f77996b;
        animatorSet.playTogether(ObjectAnimator.ofFloat(v9, (Property<V, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(v9, (Property<V, Float>) View.SCALE_Y, 1.0f));
        if (v9 instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) v9;
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                animatorSet.playTogether(ObjectAnimator.ofFloat(viewGroup.getChildAt(i10), (Property<View, Float>) View.SCALE_Y, 1.0f));
            }
        }
        animatorSet.setInterpolator(new C21044b());
        return animatorSet;
    }

    /* JADX INFO: renamed from: b */
    public final void m29638b(float f10) {
        float interpolation = this.f77995a.getInterpolation(f10);
        V v9 = this.f77996b;
        float width = v9.getWidth();
        float height = v9.getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        float f11 = this.f78009g / width;
        float f12 = this.f78010h / height;
        float fM10265a = 1.0f - C7829b.m10265a(0.0f, f11, interpolation);
        float fM10265a2 = 1.0f - C7829b.m10265a(0.0f, f12, interpolation);
        v9.setScaleX(fM10265a);
        v9.setPivotY(height);
        v9.setScaleY(fM10265a2);
        if (v9 instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) v9;
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                View childAt = viewGroup.getChildAt(i10);
                childAt.setPivotY(-childAt.getTop());
                childAt.setScaleY(fM10265a2 != 0.0f ? fM10265a / fM10265a2 : 1.0f);
            }
        }
    }
}
