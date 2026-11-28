package C3;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import p468x2.InterfaceC6773q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class J implements rf.j.a, InterfaceC6773q {
    public static String b(long j10, String str) {
        return str + j10;
    }

    @Override // rf.j.a
    public void a(ValueAnimator valueAnimator, View view) {
        Float f10 = (Float) valueAnimator.getAnimatedValue();
        view.setScaleX(f10.floatValue());
        view.setScaleY(f10.floatValue());
    }

    @Override // p468x2.InterfaceC6773q
    public p468x2.V f(View v9, p468x2.V v10) {
        kotlin.jvm.internal.l.g(v9, "v");
        p272n2.b bVarG = v10.f82818a.g(1);
        kotlin.jvm.internal.l.f(bVarG, "getInsets(...)");
        ViewGroup.LayoutParams layoutParams = v9.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = bVarG.f65671b;
        marginLayoutParams.leftMargin = bVarG.f65670a;
        marginLayoutParams.bottomMargin = 0;
        marginLayoutParams.rightMargin = bVarG.f65672c;
        v9.setLayoutParams(marginLayoutParams);
        return v10;
    }
}
