package Sa;

import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment;
import com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest;
import com.apple.android.music.settings2.model.InternalDebugSettingsViewModel;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl;
import java.util.HashMap;
import kotlin.Unit;
import p331q0.C5776o0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class D implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19207a;

    public /* synthetic */ D(int i10) {
        this.f19207a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) throws Exception {
        switch (this.f19207a) {
            case 0:
                return InternalDebugSettingsViewModel.getPreferenceItems$lambda$4(((Boolean) obj).booleanValue());
            case 1:
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                p295o5.c cVarJ0 = _connection.J0("DELETE FROM WorkProgress");
                try {
                    cVarJ0.H0();
                    return Unit.f62964a;
                } finally {
                    cVarJ0.close();
                }
            case 2:
                p506z0.S DisposableEffect = (p506z0.S) obj;
                HashMap<String, String> map = PlaylistEditCoverFragment.f38841g;
                kotlin.jvm.internal.l.g(DisposableEffect, "$this$DisposableEffect");
                com.apple.android.music.metrics.c.i(DisposableEffect, PlaylistEditCoverFragment.f38841g);
                return new PlaylistEditCoverFragment.c();
            case 3:
                return FPDILicenseRequest.Companion.causes$lambda$0((Throwable) obj);
            case 4:
                return ((AMSAnyMapImpl) obj).wrap();
            case 5:
                I.X.b bVar = (I.X.b) obj;
                bVar.f6689a = 1332;
                bVar.b(0, Float.valueOf(0.0f)).f500b = C5776o0.f69252b;
                bVar.b(666, Float.valueOf(290.0f));
                return Unit.f62964a;
            case 6:
                gk.g Json = (gk.g) obj;
                kotlin.jvm.internal.l.g(Json, "$this$Json");
                Json.f58912c = true;
                Json.f58913d = true;
                return Unit.f62964a;
            default:
                kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlin.Int");
                return new K1.f.c(((Integer) obj).intValue());
        }
    }
}
