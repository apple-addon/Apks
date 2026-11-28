package J4;

import C3.InterfaceC0997o;
import android.animation.ValueAnimator;
import android.view.View;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.library2.LibraryMainContentEpoxyController;
import java.util.Objects;

/* JADX INFO: renamed from: J4.w1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1480w1 implements BinderC1495z1.a, InterfaceC0997o, AbstractC3245w.b, p311p0.E, rf.j.a {
    public static String d(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    @Override // rf.j.a
    public void a(ValueAnimator valueAnimator, View view) {
        view.setTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    @Override // C3.InterfaceC0997o
    public void accept(Object obj) {
        ((n4) obj).pause();
    }

    @Override // com.airbnb.epoxy.AbstractC3245w.b
    public int b(int i10, int i11, int i12) {
        return LibraryMainContentEpoxyController.buildModels$lambda$4$lambda$3(i10, i11, i12);
    }

    @Override // p311p0.E
    public p311p0.D c(p311p0.d0 d0Var) {
        return p311p0.H.a(d0Var, p0.E.a.C0793a.f67508a);
    }

    @Override // J4.BinderC1495z1.a
    public void f(C1391e1 c1391e1) {
        B bT0 = c1391e1.t0();
        B bT1 = c1391e1.t0();
        Objects.requireNonNull(bT1);
        bT0.p0(new RunnableC1430m0(bT1, 0));
    }
}
