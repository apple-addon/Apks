package p258m7;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.utils.F;
import kotlin.jvm.internal.l;
import p042bi.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f65114g = new a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f65115h = c.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f65116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f65117b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f65118c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f65119d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile h f65120e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile e f65121f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static ValueAnimator a(final View view, int i10, int i11) {
            l.g(view, "view");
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
                    l.g(animation, "animation");
                    Object animatedValue = animation.getAnimatedValue();
                    l.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                    view.setBackgroundColor(((Integer) animatedValue).intValue());
                }
            });
            valueAnimatorOfArgb.addListener(new b(view));
            view.setTag(R.id.background_color_animator_tag, valueAnimatorOfArgb);
            valueAnimatorOfArgb.start();
            return valueAnimatorOfArgb;
        }

        public static boolean b(int i10, Artwork artwork) {
            String[] textGradient;
            String str = (artwork == null || (textGradient = artwork.getTextGradient()) == null) ? null : (String) n.S(textGradient);
            if (str != null) {
                c.f65114g.getClass();
                F.f51085a.getClass();
                return !(F.b(F.o(str)) < 0.43f);
            }
            a aVar = c.f65114g;
            F.f51085a.getClass();
            return F.b(i10) < 0.43f;
        }
    }

    public c(int i10, int i11, boolean z10, boolean z11) {
        this.f65116a = i10;
        this.f65117b = i11;
        this.f65118c = z10;
        this.f65119d = z11;
    }

    public d a() {
        int[][] iArr = d.l;
        return d.b.a(d());
    }

    public int b() {
        return this.f65117b;
    }

    public final d.a c() {
        int iB = b();
        boolean zD = d();
        e eVar = this.f65121f;
        if (eVar != null) {
            if (eVar.f65145a != iB || eVar.f65146b != zD) {
                eVar = null;
            }
            if (eVar != null) {
                return eVar.f65147c;
            }
        }
        int[][] iArr = d.l;
        d dVarA = d.b.a(zD);
        boolean z10 = this.f65119d;
        dVarA.getClass();
        d.a aVar = new d.a(iB, dVarA, zD, z10);
        this.f65121f = new e(iB, zD, aVar);
        return aVar;
    }

    public final boolean d() {
        int iB = b();
        h hVar = this.f65120e;
        if (hVar != null) {
            if (hVar.f65154a != iB) {
                hVar = null;
            }
            if (hVar != null) {
                return hVar.f65155b;
            }
        }
        f65114g.getClass();
        boolean zB = a.b(iB, null);
        this.f65120e = new h(iB, zB);
        return zB;
    }
}
