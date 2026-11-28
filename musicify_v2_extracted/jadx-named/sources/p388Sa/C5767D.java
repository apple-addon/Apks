package p388Sa;

import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest;
import com.apple.android.music.settings2.model.InternalDebugSettingsViewModel;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p170I.C2086X;
import p214K1.C3074f;
import p660gk.C18812g;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21233l;
import p822q0.C21818o0;
import p984z0.C25549S;

/* JADX INFO: renamed from: Sa.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5767D implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19454a;

    public /* synthetic */ C5767D(int i10) {
        this.f19454a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) throws Exception {
        switch (this.f19454a) {
            case 0:
                return InternalDebugSettingsViewModel.getPreferenceItems$lambda$4(((Boolean) obj).booleanValue());
            case 1:
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0("DELETE FROM WorkProgress");
                try {
                    interfaceC21052cMo24558J0.mo13839H0();
                    return Unit.f64582a;
                } finally {
                    interfaceC21052cMo24558J0.close();
                }
            case 2:
                C25549S DisposableEffect = (C25549S) obj;
                HashMap<String, String> map = PlaylistEditCoverFragment.f40012g;
                C19981l.m26525g(DisposableEffect, "$this$DisposableEffect");
                C13332c.m16938i(DisposableEffect, PlaylistEditCoverFragment.f40012g);
                return new PlaylistEditCoverFragment.C10870c();
            case 3:
                return FPDILicenseRequest.Companion.causes$lambda$0((Throwable) obj);
            case 4:
                return ((AMSAnyMapImpl) obj).wrap();
            case 5:
                C2086X.b bVar = (C2086X.b) obj;
                bVar.f6754a = 1332;
                bVar.m3473b(0, Float.valueOf(0.0f)).f472b = C21818o0.f70953b;
                bVar.m3473b(666, Float.valueOf(290.0f));
                return Unit.f64582a;
            case 6:
                C18812g Json = (C18812g) obj;
                C19981l.m26525g(Json, "$this$Json");
                Json.f60472c = true;
                Json.f60473d = true;
                return Unit.f64582a;
            default:
                C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.Int");
                return new C3074f.c(((Integer) obj).intValue());
        }
    }
}
