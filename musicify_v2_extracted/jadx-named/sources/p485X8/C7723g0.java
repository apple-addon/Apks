package p485X8;

import com.apple.android.music.common.recyclerview.AbsolutePeekCarousel;
import kotlin.jvm.internal.C19981l;
import p579c8.C10150a;

/* JADX INFO: renamed from: X8.g0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C7723g0 extends C10150a {

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ C7735m0 f26358X;

    public C7723g0(C7735m0 c7735m0) {
        this.f26358X = c7735m0;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: u */
    public final void mo2366u(AbsolutePeekCarousel absolutePeekCarousel) {
        AbsolutePeekCarousel view = absolutePeekCarousel;
        C19981l.m26525g(view, "view");
        C7735m0 c7735m0 = this.f26358X;
        c7735m0.getClass();
        c7735m0.f26406g.f49994a.add(view);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: v */
    public final void mo10216v(AbsolutePeekCarousel absolutePeekCarousel) {
        AbsolutePeekCarousel view = absolutePeekCarousel;
        C19981l.m26525g(view, "view");
        C7735m0 c7735m0 = this.f26358X;
        c7735m0.getClass();
        c7735m0.f26406g.f49994a.remove(view);
    }
}
