package F8;

import C3.J;
import Nj.G;
import com.apple.android.music.playback.player.mediasource.PurchaseAssetUtils;
import com.apple.android.music.playback.player.mediasource.PurchaseResponse;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.download.v3.producer.DownloadablesFactoryImpl$fetchAssetData$purchaseResponse$1", f = "DownloadablesFactoryImpl.kt", l = {}, m = "invokeSuspend")
public final class e extends p150gi.i implements p<G, Continuation<? super PurchaseResponse>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f4076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H8.b f4077b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f4078c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f4079d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(b bVar, H8.b bVar2, String str, String str2, Continuation<? super e> continuation) {
        super(2, continuation);
        this.f4076a = bVar;
        this.f4077b = bVar2;
        this.f4078c = str;
        this.f4079d = str2;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new e(this.f4076a, this.f4077b, this.f4078c, this.f4079d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super PurchaseResponse> continuation) {
        return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        String str;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        r.b(obj);
        PurchaseAssetUtils purchaseAssetUtils = PurchaseAssetUtils.INSTANCE;
        H8.b bVar = this.f4077b;
        int i10 = bVar.f6181c;
        b bVar2 = this.f4076a;
        bVar2.getClass();
        if (i10 != 1) {
            str = i10 != 2 ? "subDownload" : "paidRedownloadProduct";
        } else {
            str = "redownloadProduct";
        }
        long j10 = bVar.f6180b;
        int i11 = bVar.f6181c;
        bVar2.getClass();
        String str2 = this.f4078c;
        String strB = this.f4079d;
        if (i11 != 1) {
            if (i11 != 2) {
                strB = "productType=" + str2 + "&price=0&salableAdamId=" + j10 + "&pricingParameters=SUBS";
            } else if (strB == null || strB.length() == 0) {
                strB = J.b(j10, "sagaId=");
            }
        } else if (strB == null || strB.length() == 0) {
            strB = "salableAdamId=" + j10 + "&price=0&pricingParameters=HQRDL&productType=" + str2;
        }
        return purchaseAssetUtils.requestDownloadableAsset(str, strB);
    }
}
