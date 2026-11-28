package Rb;

import com.apple.android.music.mediaapi.models.anthem.StationType;
import com.apple.android.music.mli.MLIViewModel;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject;
import kotlin.Unit;

/* JADX INFO: renamed from: Rb.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C1877f implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16998a;

    public /* synthetic */ C1877f(int i10) {
        this.f16998a = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f16998a) {
            case 0:
                n.a("LocalPageBaseMetricProvider");
                throw null;
            case 1:
                return Unit.f62964a;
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
