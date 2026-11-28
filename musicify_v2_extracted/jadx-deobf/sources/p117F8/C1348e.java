package p117F8;

import ai.C8541r;
import com.apple.android.music.playback.player.mediasource.PurchaseAssetUtils;
import com.apple.android.music.playback.player.mediasource.PurchaseResponse;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p047C3.C0496J;
import p159H8.C1909b;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: F8.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.download.v3.producer.DownloadablesFactoryImpl$fetchAssetData$purchaseResponse$1", m24904f = "DownloadablesFactoryImpl.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C1348e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super PurchaseResponse>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1345b f4091a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1909b f4092b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f4093c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f4094d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1348e(C1345b c1345b, C1909b c1909b, String str, String str2, Continuation<? super C1348e> continuation) {
        super(2, continuation);
        this.f4091a = c1345b;
        this.f4092b = c1909b;
        this.f4093c = str;
        this.f4094d = str2;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C1348e(this.f4091a, this.f4092b, this.f4093c, this.f4094d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super PurchaseResponse> continuation) {
        return ((C1348e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        String str;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        PurchaseAssetUtils purchaseAssetUtils = PurchaseAssetUtils.INSTANCE;
        C1909b c1909b = this.f4092b;
        int i10 = c1909b.f6234c;
        C1345b c1345b = this.f4091a;
        c1345b.getClass();
        if (i10 != 1) {
            str = i10 != 2 ? "subDownload" : "paidRedownloadProduct";
        } else {
            str = "redownloadProduct";
        }
        long j10 = c1909b.f6233b;
        int i11 = c1909b.f6234c;
        c1345b.getClass();
        String str2 = this.f4093c;
        String strM865b = this.f4094d;
        if (i11 != 1) {
            if (i11 != 2) {
                strM865b = "productType=" + str2 + "&price=0&salableAdamId=" + j10 + "&pricingParameters=SUBS";
            } else if (strM865b == null || strM865b.length() == 0) {
                strM865b = C0496J.m865b(j10, "sagaId=");
            }
        } else if (strM865b == null || strM865b.length() == 0) {
            strM865b = "salableAdamId=" + j10 + "&price=0&pricingParameters=HQRDL&productType=" + str2;
        }
        return purchaseAssetUtils.requestDownloadableAsset(str, strM865b);
    }
}
