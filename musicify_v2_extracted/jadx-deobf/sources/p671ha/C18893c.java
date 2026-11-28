package p671ha;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.graphics.Outline;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import p910v5.AbstractC23659p;
import p910v5.C23665v;

/* JADX INFO: renamed from: ha.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C18893c extends AbstractC23659p {

    /* JADX INFO: renamed from: f0 */
    public static final String[] f60672f0 = {"ChangeCornerRadius:radius"};

    /* JADX INFO: renamed from: e0 */
    public final a f60673e0 = new a(Float.class, "cornerRadius");

    /* JADX INFO: renamed from: ha.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends Property<View, Float> {
        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ Float get(View view) {
            return Float.valueOf(0.0f);
        }

        @Override // android.util.Property
        public final void set(View view, Float f10) {
            View view2 = view;
            Float f11 = f10;
            if (view2 instanceof CardView) {
                ((CardView) view2).setRadius(f11.floatValue());
            } else {
                view2.setOutlineProvider(new C18892b(f11));
            }
        }
    }

    /* JADX INFO: renamed from: K */
    public static void m25125K(C23665v c23665v) {
        float radius;
        View view = c23665v.f79143b;
        if (view instanceof CardView) {
            radius = ((CardView) view).getRadius();
        } else {
            Outline outline = new Outline();
            view.getOutlineProvider().getOutline(view, outline);
            radius = outline.getRadius();
        }
        c23665v.f79142a.put("ChangeCornerRadius:radius", Float.valueOf(radius));
    }

    @Override // p910v5.AbstractC23659p
    /* JADX INFO: renamed from: e */
    public final void mo25121e(C23665v c23665v) {
        m25125K(c23665v);
    }

    @Override // p910v5.AbstractC23659p
    /* JADX INFO: renamed from: h */
    public final void mo25122h(C23665v c23665v) {
        m25125K(c23665v);
    }

    @Override // p910v5.AbstractC23659p
    /* JADX INFO: renamed from: l */
    public final Animator mo25123l(ViewGroup viewGroup, C23665v c23665v, C23665v c23665v2) {
        if (c23665v == null || c23665v2 == null) {
            return null;
        }
        View view = c23665v2.f79143b;
        view.setClipToOutline(true);
        return ObjectAnimator.ofFloat(view, this.f60673e0, ((Float) c23665v.f79142a.get("ChangeCornerRadius:radius")).floatValue(), ((Float) c23665v2.f79142a.get("ChangeCornerRadius:radius")).floatValue());
    }

    @Override // p910v5.AbstractC23659p
    /* JADX INFO: renamed from: r */
    public final String[] mo25124r() {
        return f60672f0;
    }
}
