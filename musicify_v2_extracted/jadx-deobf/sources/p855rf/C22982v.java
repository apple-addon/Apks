package p855rf;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.HashMap;
import p910v5.AbstractC23659p;
import p910v5.C23665v;

/* JADX INFO: renamed from: rf.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22982v extends AbstractC23659p {

    /* JADX INFO: renamed from: rf.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ TextView f76853a;

        public a(TextView textView) {
            this.f76853a = textView;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            TextView textView = this.f76853a;
            textView.setScaleX(fFloatValue);
            textView.setScaleY(fFloatValue);
        }
    }

    @Override // p910v5.AbstractC23659p
    /* JADX INFO: renamed from: e */
    public final void mo25121e(C23665v c23665v) {
        View view = c23665v.f79143b;
        if (view instanceof TextView) {
            c23665v.f79142a.put("android:textscale:scale", Float.valueOf(((TextView) view).getScaleX()));
        }
    }

    @Override // p910v5.AbstractC23659p
    /* JADX INFO: renamed from: h */
    public final void mo25122h(C23665v c23665v) {
        View view = c23665v.f79143b;
        if (view instanceof TextView) {
            c23665v.f79142a.put("android:textscale:scale", Float.valueOf(((TextView) view).getScaleX()));
        }
    }

    @Override // p910v5.AbstractC23659p
    /* JADX INFO: renamed from: l */
    public final Animator mo25123l(ViewGroup viewGroup, C23665v c23665v, C23665v c23665v2) {
        if (c23665v == null || c23665v2 == null || !(c23665v.f79143b instanceof TextView)) {
            return null;
        }
        View view = c23665v2.f79143b;
        if (!(view instanceof TextView)) {
            return null;
        }
        TextView textView = (TextView) view;
        HashMap map = c23665v.f79142a;
        HashMap map2 = c23665v2.f79142a;
        float fFloatValue = map.get("android:textscale:scale") != null ? ((Float) map.get("android:textscale:scale")).floatValue() : 1.0f;
        float fFloatValue2 = map2.get("android:textscale:scale") != null ? ((Float) map2.get("android:textscale:scale")).floatValue() : 1.0f;
        if (fFloatValue == fFloatValue2) {
            return null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fFloatValue, fFloatValue2);
        valueAnimatorOfFloat.addUpdateListener(new a(textView));
        return valueAnimatorOfFloat;
    }
}
