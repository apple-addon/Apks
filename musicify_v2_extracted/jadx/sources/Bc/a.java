package Bc;

import V.InterfaceC2532x;
import V0.C2554u;
import V0.M;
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
import gk.g;
import kotlin.Unit;
import p308oi.l;
import p446w0.N2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1233a;

    public /* synthetic */ a(int i10) {
        this.f1233a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f1233a) {
            case 0:
                return ((AMSAnyImpl) obj).wrap();
            case 1:
                return SettingsViewModel.getDiagnosticsCategory$lambda$17(((Boolean) obj).booleanValue());
            case 2:
                boolean z10 = ((Integer) obj).intValue() == 2;
                SharedPreferences.Editor editorEdit = O8.a.C0148a.a((Context) Oc.c.h().a().f2301a).edit();
                editorEdit.putBoolean("key_auto_connection", z10);
                editorEdit.apply();
                return Unit.f62964a;
            case 3:
                return HlsDownloadInfo.json$lambda$0((g) obj);
            case 4:
                g Json = (g) obj;
                kotlin.jvm.internal.l.g(Json, "$this$Json");
                Json.f58912c = true;
                Json.f58913d = true;
                Json.f58914e = false;
                return Unit.f62964a;
            case 5:
                return AMSExceptionKt.amsErrorsSequence$lambda$0((Throwable) obj);
            case 6:
                return AndroidPurchaseTask.applePurchase$lambda$2((PurchaseTaskResult) obj);
            case 7:
                M graphicsLayer = (M) obj;
                kotlin.jvm.internal.l.g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.e(15);
                return Unit.f62964a;
            case 8:
                Integer it = (Integer) obj;
                kotlin.jvm.internal.l.g(it, "it");
                return new C2554u(it.intValue(), it.intValue(), 0);
            case 9:
                return Offer.Companion.OffersSerializer.jsonWithSettings$lambda$0((g) obj);
            case 10:
                float f10 = N2.f78429a;
                return Boolean.TRUE;
            default:
                return ReplayRoomFragment.headers$lambda$2((InterfaceC2532x) obj);
        }
    }
}
