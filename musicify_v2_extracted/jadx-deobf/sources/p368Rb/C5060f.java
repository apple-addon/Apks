package p368Rb;

import com.apple.android.music.mediaapi.models.anthem.StationType;
import com.apple.android.music.mli.MLIViewModel;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject;
import kotlin.Unit;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: Rb.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5060f implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17214a;

    public /* synthetic */ C5060f(int i10) {
        this.f17214a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f17214a) {
            case 0:
                C5068n.m7361a("LocalPageBaseMetricProvider");
                throw null;
            case 1:
                return Unit.f64582a;
            case 2:
                throw new IllegalStateException("No default glance id");
            case 3:
                return MLIViewModel.mediaApi_delegate$lambda$1();
            case 4:
                return StringOrObject._init_$_anonymous_();
            default:
                return StationType._init_$_anonymous_();
        }
    }
}
