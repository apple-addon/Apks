package p763m7;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import bi.C10075n;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.utils.C15493F;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: m7.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C20584c {

    /* JADX INFO: renamed from: g */
    public static final a f66765g = new a();

    /* JADX INFO: renamed from: h */
    public static final String f66766h = C20584c.class.getSimpleName();

    /* JADX INFO: renamed from: a */
    public final int f66767a;

    /* JADX INFO: renamed from: b */
    public final int f66768b;

    /* JADX INFO: renamed from: c */
    public final boolean f66769c;

    /* JADX INFO: renamed from: d */
    public final boolean f66770d;

    /* JADX INFO: renamed from: e */
    public volatile C20589h f66771e;

    /* JADX INFO: renamed from: f */
    public volatile C20586e f66772f;

    /* JADX INFO: renamed from: m7.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static ValueAnimator m27129a(final View view, int i10, int i11) {
            C19981l.m26525g(view, "view");
            Object tag = view.getTag(R.id.background_color_animator_tag);
            if (tag != null) {
                ValueAnimator valueAnimator = tag instanceof ValueAnimator ? (ValueAnimator) tag : null;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
            }
            ValueAnimator valueAnimatorOfArgb = ValueAnimator.ofArgb(i10, i11);
            valueAnimatorOfArgb.setDuration(250L);
            valueAnimatorOfArgb.setInterpolator(new DecelerateInterpolator());
            valueAnimatorOfArgb.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: m7.a
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator animation) {
                    C19981l.m26525g(animation, "animation");
                    Object animatedValue = animation.getAnimatedValue();
                    C19981l.m26523e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                    view.setBackgroundColor(((Integer) animatedValue).intValue());
                }
            });
            valueAnimatorOfArgb.addListener(new C20583b(view));
            view.setTag(R.id.background_color_animator_tag, valueAnimatorOfArgb);
            valueAnimatorOfArgb.start();
            return valueAnimatorOfArgb;
        }

        /* JADX INFO: renamed from: b */
        public static boolean m27130b(int i10, Artwork artwork) {
            String[] textGradient;
            String str = (artwork == null || (textGradient = artwork.getTextGradient()) == null) ? null : (String) C10075n.m14359S(textGradient);
            if (str != null) {
                C20584c.f66765g.getClass();
                C15493F.f52463a.getClass();
                return !(C15493F.m19322b(C15493F.m19335o(str)) < 0.43f);
            }
            a aVar = C20584c.f66765g;
            C15493F.f52463a.getClass();
            return C15493F.m19322b(i10) < 0.43f;
        }
    }

    public C20584c(int i10, int i11, boolean z10, boolean z11) {
        this.f66767a = i10;
        this.f66768b = i11;
        this.f66769c = z10;
        this.f66770d = z11;
    }

    /* JADX INFO: renamed from: a */
    public C20585d mo26707a() {
        int[][] iArr = C20585d.f66773l;
        return C20585d.b.m27131a(m27128d());
    }

    /* JADX INFO: renamed from: b */
    public int mo27126b() {
        return this.f66768b;
    }

    /* JADX INFO: renamed from: c */
    public final C20585d.a m27127c() {
        int iMo27126b = mo27126b();
        boolean zM27128d = m27128d();
        C20586e c20586e = this.f66772f;
        if (c20586e != null) {
            if (c20586e.f66797a != iMo27126b || c20586e.f66798b != zM27128d) {
                c20586e = null;
            }
            if (c20586e != null) {
                return c20586e.f66799c;
            }
        }
        int[][] iArr = C20585d.f66773l;
        C20585d c20585dM27131a = C20585d.b.m27131a(zM27128d);
        boolean z10 = this.f66770d;
        c20585dM27131a.getClass();
        C20585d.a aVar = new C20585d.a(iMo27126b, c20585dM27131a, zM27128d, z10);
        this.f66772f = new C20586e(iMo27126b, zM27128d, aVar);
        return aVar;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m27128d() {
        int iMo27126b = mo27126b();
        C20589h c20589h = this.f66771e;
        if (c20589h != null) {
            if (c20589h.f66806a != iMo27126b) {
                c20589h = null;
            }
            if (c20589h != null) {
                return c20589h.f66807b;
            }
        }
        f66765g.getClass();
        boolean zM27130b = a.m27130b(iMo27126b, null);
        this.f66771e = new C20589h(iMo27126b, zM27130b);
        return zM27130b;
    }
}
