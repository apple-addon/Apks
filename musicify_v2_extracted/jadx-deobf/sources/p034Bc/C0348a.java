package p034Bc;

import android.content.Context;
import android.content.SharedPreferences;
import com.apple.android.music.mediaapi.models.internals.Offer;
import com.apple.android.music.playback.util.HlsDownloadInfo;
import com.apple.android.music.replayinapp.ReplayRoomFragment;
import com.apple.android.music.settings2.model.SettingsViewModel;
import com.apple.mediaservices.amskit.AMSExceptionKt;
import com.apple.mediaservices.amskit.datastorage.AMSAnyImpl;
import com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask;
import com.apple.mediaservices.amskit.purchase.PurchaseTaskResult;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p302O8.C4407a;
import p306Oc.C4446c;
import p437V.InterfaceC6952x;
import p438V0.C7013u;
import p438V0.InterfaceC6967M;
import p660gk.C18812g;
import p803oi.InterfaceC21233l;
import p920w0.C23958N2;

/* JADX INFO: renamed from: Bc.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0348a implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1215a;

    public /* synthetic */ C0348a(int i10) {
        this.f1215a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f1215a) {
            case 0:
                return ((AMSAnyImpl) obj).wrap();
            case 1:
                return SettingsViewModel.getDiagnosticsCategory$lambda$17(((Boolean) obj).booleanValue());
            case 2:
                boolean z10 = ((Integer) obj).intValue() == 2;
                SharedPreferences.Editor editorEdit = C4407a.a.m6741a((Context) C4446c.m6770h().m26776a().f2300a).edit();
                editorEdit.putBoolean("key_auto_connection", z10);
                editorEdit.apply();
                return Unit.f64582a;
            case 3:
                return HlsDownloadInfo.json$lambda$0((C18812g) obj);
            case 4:
                C18812g Json = (C18812g) obj;
                C19981l.m26525g(Json, "$this$Json");
                Json.f60472c = true;
                Json.f60473d = true;
                Json.f60474e = false;
                return Unit.f64582a;
            case 5:
                return AMSExceptionKt.amsErrorsSequence$lambda$0((Throwable) obj);
            case 6:
                return AndroidPurchaseTask.applePurchase$lambda$2((PurchaseTaskResult) obj);
            case 7:
                InterfaceC6967M graphicsLayer = (InterfaceC6967M) obj;
                C19981l.m26525g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.mo9350e(15);
                return Unit.f64582a;
            case 8:
                Integer it = (Integer) obj;
                C19981l.m26525g(it, "it");
                return new C7013u(it.intValue(), it.intValue(), 0);
            case 9:
                return Offer.Companion.OffersSerializer.jsonWithSettings$lambda$0((C18812g) obj);
            case 10:
                float f10 = C23958N2.f80208a;
                return Boolean.TRUE;
            default:
                return ReplayRoomFragment.headers$lambda$2((InterfaceC6952x) obj);
        }
    }
}
