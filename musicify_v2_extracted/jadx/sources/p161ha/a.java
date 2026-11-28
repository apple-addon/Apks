package p161ha;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;
import kotlin.jvm.internal.l;
import p433v5.p;
import p433v5.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends p {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final String[] f59110e0 = {"ChangeAlpha:alpha"};

    @Override // p433v5.p
    public final void e(v vVar) {
        HashMap values = vVar.f77385a;
        l.f(values, "values");
        values.put("ChangeAlpha:alpha", Float.valueOf(vVar.f77386b.getAlpha()));
    }

    @Override // p433v5.p
    public final void h(v vVar) {
        HashMap values = vVar.f77385a;
        l.f(values, "values");
        values.put("ChangeAlpha:alpha", Float.valueOf(vVar.f77386b.getAlpha()));
    }

    @Override // p433v5.p
    public final Animator l(ViewGroup sceneRoot, v vVar, v vVar2) {
        l.g(sceneRoot, "sceneRoot");
        if (vVar == null || vVar2 == null) {
            return null;
        }
        Object obj = vVar.f77385a.get("ChangeAlpha:alpha");
        l.e(obj, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) obj).floatValue();
        Object obj2 = vVar2.f77385a.get("ChangeAlpha:alpha");
        l.e(obj2, "null cannot be cast to non-null type kotlin.Float");
        return ObjectAnimator.ofFloat(vVar2.f77386b, (Property<View, Float>) View.ALPHA, fFloatValue, ((Float) obj2).floatValue());
    }

    @Override // p433v5.p
    public final String[] r() {
        return f59110e0;
    }
}
