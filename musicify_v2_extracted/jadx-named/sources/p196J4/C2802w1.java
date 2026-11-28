package p196J4;

import android.animation.ValueAnimator;
import android.view.View;
import com.airbnb.epoxy.AbstractC10469w;
import com.apple.android.music.library2.LibraryMainContentEpoxyController;
import java.util.Objects;
import p047C3.InterfaceC0540o;
import p807p0.C21300D;
import p807p0.C21304H;
import p807p0.C21329d0;
import p807p0.InterfaceC21301E;
import p855rf.C22970j;

/* JADX INFO: renamed from: J4.w1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2802w1 implements BinderC2820z1.a, InterfaceC0540o, AbstractC10469w.b, InterfaceC21301E, C22970j.a {
    /* JADX INFO: renamed from: d */
    public static String m4655d(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    @Override // p855rf.C22970j.a
    /* JADX INFO: renamed from: a */
    public void mo866a(ValueAnimator valueAnimator, View view) {
        view.setTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    @Override // p047C3.InterfaceC0540o
    public void accept(Object obj) {
        ((C2751n4) obj).pause();
    }

    @Override // com.airbnb.epoxy.AbstractC10469w.b
    /* JADX INFO: renamed from: b */
    public int mo13b(int i10, int i11, int i12) {
        return LibraryMainContentEpoxyController.buildModels$lambda$4$lambda$3(i10, i11, i12);
    }

    @Override // p807p0.InterfaceC21301E
    /* JADX INFO: renamed from: c */
    public C21300D mo3580c(C21329d0 c21329d0) {
        return C21304H.m28059a(c21329d0, InterfaceC21301E.a.C26257a.f69188a);
    }

    @Override // p196J4.BinderC2820z1.a
    /* JADX INFO: renamed from: f */
    public void mo3987f(C2694e1 c2694e1) {
        C2544B c2544bMo4350t0 = c2694e1.mo4350t0();
        C2544B c2544bMo4350t1 = c2694e1.mo4350t0();
        Objects.requireNonNull(c2544bMo4350t1);
        c2544bMo4350t0.m4126p0(new RunnableC2741m0(c2544bMo4350t1, 0));
    }
}
