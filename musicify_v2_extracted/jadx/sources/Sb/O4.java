package Sb;

import com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider;
import com.apple.mediaservices.amskit.accounts.MediaAccount;
import com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask;
import kotlin.Unit;
import p506z0.C7006w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class O4 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19675a;

    public /* synthetic */ O4(int i10) {
        this.f19675a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f19675a) {
            case 0:
                p447w1.L semantics = (p447w1.L) obj;
                kotlin.jvm.internal.l.g(semantics, "$this$semantics");
                return Unit.f62964a;
            case 1:
                p447w1.L clearAndSetSemantics = (p447w1.L) obj;
                kotlin.jvm.internal.l.g(clearAndSetSemantics, "$this$clearAndSetSemantics");
                return Unit.f62964a;
            case 2:
                return Unit.f62964a;
            case 3:
                return RadioPlaybackQueueItemProvider.lambda$fetchStoreMetadata$4((Throwable) obj);
            case 4:
                return AndroidPurchaseTask.playStorePurchase$lambda$5$lambda$4((MediaAccount) obj);
            case 5:
                p447w1.L clearAndSetSemantics2 = (p447w1.L) obj;
                kotlin.jvm.internal.l.g(clearAndSetSemantics2, "$this$clearAndSetSemantics");
                return Unit.f62964a;
            case 6:
                androidx.compose.ui.platform.c cVar = ((C7006w0.a) obj).f86204a;
                if (cVar != null) {
                    cVar.invoke();
                }
                return Unit.f62964a;
            default:
                kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlin.Int");
                return new D1.n(((Integer) obj).intValue());
        }
    }
}
