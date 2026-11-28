package p389Sb;

import androidx.compose.p555ui.platform.C8826c;
import com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider;
import com.apple.mediaservices.amskit.accounts.MediaAccount;
import com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p067D1.C0759n;
import p803oi.InterfaceC21233l;
import p921w1.InterfaceC24253L;
import p984z0.C25632w0;

/* JADX INFO: renamed from: Sb.O4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5925O4 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19929a;

    public /* synthetic */ C5925O4(int i10) {
        this.f19929a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f19929a) {
            case 0:
                InterfaceC24253L semantics = (InterfaceC24253L) obj;
                C19981l.m26525g(semantics, "$this$semantics");
                return Unit.f64582a;
            case 1:
                InterfaceC24253L clearAndSetSemantics = (InterfaceC24253L) obj;
                C19981l.m26525g(clearAndSetSemantics, "$this$clearAndSetSemantics");
                return Unit.f64582a;
            case 2:
                return Unit.f64582a;
            case 3:
                return RadioPlaybackQueueItemProvider.lambda$fetchStoreMetadata$4((Throwable) obj);
            case 4:
                return AndroidPurchaseTask.playStorePurchase$lambda$5$lambda$4((MediaAccount) obj);
            case 5:
                InterfaceC24253L clearAndSetSemantics2 = (InterfaceC24253L) obj;
                C19981l.m26525g(clearAndSetSemantics2, "$this$clearAndSetSemantics");
                return Unit.f64582a;
            case 6:
                C8826c c8826c = ((C25632w0.a) obj).f88119a;
                if (c8826c != null) {
                    c8826c.invoke();
                }
                return Unit.f64582a;
            default:
                C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.Int");
                return new C0759n(((Integer) obj).intValue());
        }
    }
}
