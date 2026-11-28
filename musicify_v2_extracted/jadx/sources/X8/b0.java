package X8;

import com.apple.android.music.common.recyclerview.AbsolutePeekCarousel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b0 extends p054c8.a {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final /* synthetic */ m0 f25978X;

    public b0(m0 m0Var) {
        this.f25978X = m0Var;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final void u(AbsolutePeekCarousel absolutePeekCarousel) {
        AbsolutePeekCarousel view = absolutePeekCarousel;
        kotlin.jvm.internal.l.g(view, "view");
        m0 m0Var = this.f25978X;
        m0Var.getClass();
        m0Var.f26057g.f48633a.add(view);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final void v(AbsolutePeekCarousel absolutePeekCarousel) {
        AbsolutePeekCarousel view = absolutePeekCarousel;
        kotlin.jvm.internal.l.g(view, "view");
        m0 m0Var = this.f25978X;
        m0Var.getClass();
        m0Var.f26057g.f48633a.remove(view);
    }
}
