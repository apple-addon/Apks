package p047C3;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.C19981l;
import p771n2.C20728b;
import p855rf.C22970j;
import p943x2.C24877V;
import p943x2.InterfaceC24895q;

/* JADX INFO: renamed from: C3.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0496J implements C22970j.a, InterfaceC24895q {
    /* JADX INFO: renamed from: b */
    public static String m865b(long j10, String str) {
        return str + j10;
    }

    @Override // p855rf.C22970j.a
    /* JADX INFO: renamed from: a */
    public void mo866a(ValueAnimator valueAnimator, View view) {
        Float f10 = (Float) valueAnimator.getAnimatedValue();
        view.setScaleX(f10.floatValue());
        view.setScaleY(f10.floatValue());
    }

    @Override // p943x2.InterfaceC24895q
    /* JADX INFO: renamed from: f */
    public C24877V mo223f(View v9, C24877V c24877v) {
        C19981l.m26525g(v9, "v");
        C20728b c20728bMo30999g = c24877v.f84666a.mo30999g(1);
        C19981l.m26524f(c20728bMo30999g, "getInsets(...)");
        ViewGroup.LayoutParams layoutParams = v9.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = c20728bMo30999g.f67327b;
        marginLayoutParams.leftMargin = c20728bMo30999g.f67326a;
        marginLayoutParams.bottomMargin = 0;
        marginLayoutParams.rightMargin = c20728bMo30999g.f67328c;
        v9.setLayoutParams(marginLayoutParams);
        return c24877v;
    }
}
