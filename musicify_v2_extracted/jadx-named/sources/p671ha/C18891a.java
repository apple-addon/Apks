package p671ha;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;
import kotlin.jvm.internal.C19981l;
import p910v5.AbstractC23659p;
import p910v5.C23665v;

/* JADX INFO: renamed from: ha.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C18891a extends AbstractC23659p {

    /* JADX INFO: renamed from: e0 */
    public static final String[] f60670e0 = {"ChangeAlpha:alpha"};

    @Override // p910v5.AbstractC23659p
    /* JADX INFO: renamed from: e */
    public final void mo25121e(C23665v c23665v) {
        HashMap values = c23665v.f79142a;
        C19981l.m26524f(values, "values");
        values.put("ChangeAlpha:alpha", Float.valueOf(c23665v.f79143b.getAlpha()));
    }

    @Override // p910v5.AbstractC23659p
    /* JADX INFO: renamed from: h */
    public final void mo25122h(C23665v c23665v) {
        HashMap values = c23665v.f79142a;
        C19981l.m26524f(values, "values");
        values.put("ChangeAlpha:alpha", Float.valueOf(c23665v.f79143b.getAlpha()));
    }

    @Override // p910v5.AbstractC23659p
    /* JADX INFO: renamed from: l */
    public final Animator mo25123l(ViewGroup sceneRoot, C23665v c23665v, C23665v c23665v2) {
        C19981l.m26525g(sceneRoot, "sceneRoot");
        if (c23665v == null || c23665v2 == null) {
            return null;
        }
        Object obj = c23665v.f79142a.get("ChangeAlpha:alpha");
        C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) obj).floatValue();
        Object obj2 = c23665v2.f79142a.get("ChangeAlpha:alpha");
        C19981l.m26523e(obj2, "null cannot be cast to non-null type kotlin.Float");
        return ObjectAnimator.ofFloat(c23665v2.f79143b, (Property<View, Float>) View.ALPHA, fFloatValue, ((Float) obj2).floatValue());
    }

    @Override // p910v5.AbstractC23659p
    /* JADX INFO: renamed from: r */
    public final String[] mo25124r() {
        return f60670e0;
    }
}
