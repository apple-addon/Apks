package p161ha;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.graphics.Outline;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import p433v5.p;
import p433v5.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends p {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final String[] f59112f0 = {"ChangeCornerRadius:radius"};

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final a f59113e0 = new a(Float.class, "cornerRadius");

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
                view2.setOutlineProvider(new b(f11));
            }
        }
    }

    public static void K(v vVar) {
        float radius;
        View view = vVar.f77386b;
        if (view instanceof CardView) {
            radius = ((CardView) view).getRadius();
        } else {
            Outline outline = new Outline();
            view.getOutlineProvider().getOutline(view, outline);
            radius = outline.getRadius();
        }
        vVar.f77385a.put("ChangeCornerRadius:radius", Float.valueOf(radius));
    }

    @Override // p433v5.p
    public final void e(v vVar) {
        K(vVar);
    }

    @Override // p433v5.p
    public final void h(v vVar) {
        K(vVar);
    }

    @Override // p433v5.p
    public final Animator l(ViewGroup viewGroup, v vVar, v vVar2) {
        if (vVar == null || vVar2 == null) {
            return null;
        }
        View view = vVar2.f77386b;
        view.setClipToOutline(true);
        return ObjectAnimator.ofFloat(view, this.f59113e0, ((Float) vVar.f77385a.get("ChangeCornerRadius:radius")).floatValue(), ((Float) vVar2.f77385a.get("ChangeCornerRadius:radius")).floatValue());
    }

    @Override // p433v5.p
    public final String[] r() {
        return f59112f0;
    }
}
