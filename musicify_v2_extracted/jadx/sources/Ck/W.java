package Ck;

import Nj.C1699g;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.library3.C3721y;
import com.apple.android.music.library3.C3723z;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.model.AccountNotificationsStateResponse;
import com.apple.android.music.model.PushNotificationSetting;
import com.apple.android.music.player2.EnumC3996m;
import com.apple.android.music.replayinapp.ReplayRoomFragment;
import java.io.File;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import p291o1.C5567i;
import p446w0.i6;
import p506z0.C6993p0;
import p506z0.C7002u0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class W implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2281b;

    public /* synthetic */ W(Object obj, int i10) {
        this.f2280a = i10;
        this.f2281b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) throws Exception {
        Object obj2 = this.f2281b;
        switch (this.f2280a) {
            case 0:
                V0.M graphicsLayer = (V0.M) obj;
                kotlin.jvm.internal.l.g(graphicsLayer, "$this$graphicsLayer");
                c0 c0Var = (c0) obj2;
                graphicsLayer.F(Float.intBitsToFloat((int) (c0Var.f2236t.d().f21743a & 4294967295L)));
                graphicsLayer.L1(Float.intBitsToFloat((int) (c0Var.f2236t.d().f21743a >> 32)));
                return Unit.f62964a;
            case 1:
                return Boolean.valueOf(((List) obj).retainAll((Collection) obj2));
            case 2:
                Throwable th2 = (Throwable) obj;
                LibraryComposeContentFragment libraryComposeContentFragment = (LibraryComposeContentFragment) obj2;
                libraryComposeContentFragment.f44397x = null;
                if (th2 == null) {
                    androidx.lifecycle.C value = libraryComposeContentFragment.getViewLifecycleOwnerLiveData().getValue();
                    if (value == null) {
                        return Unit.f62964a;
                    }
                    C1699g.c(E.a.g(value), new C3723z(libraryComposeContentFragment, value), null, new C3721y(libraryComposeContentFragment, null), 2);
                } else {
                    th2.toString();
                }
                return Unit.f62964a;
            case 3:
                return Integer.valueOf(((EnumC3996m[]) obj2)[((Integer) obj).intValue()].getId());
            case 4:
                gk.e putJsonArray = (gk.e) obj;
                kotlin.jvm.internal.l.g(putJsonArray, "$this$putJsonArray");
                List<PushNotificationSetting> pushNotificationSettings = ((AccountNotificationsStateResponse) obj2).getPushNotificationSettings();
                if (pushNotificationSettings != null) {
                    for (PushNotificationSetting pushNotificationSetting : pushNotificationSettings) {
                        gk.z zVar = new gk.z();
                        E1.M.q(zVar, "name", pushNotificationSetting.getName());
                        E1.M.p(zVar, "isEnabled", pushNotificationSetting.getIsEnabled());
                        Unit unit = Unit.f62964a;
                        putJsonArray.a(zVar.a());
                    }
                }
                return Unit.f62964a;
            case 5:
                p153h0.c cVar = (p153h0.c) obj2;
                cVar.f58977Q.invoke((p068d0.a) obj, C5567i.a(cVar, AndroidCompositionLocals_androidKt.f29972b));
                return Unit.f62964a;
            case 6:
                String str = (String) obj2;
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                p295o5.c cVarJ0 = _connection.J0("SELECT * FROM cachedaudioanalysis WHERE id IN (?)");
                try {
                    cVarJ0.J(1, str);
                    return cVarJ0.H0() ? new p299o9.f(cVarJ0.y0(Bi.e.f(cVarJ0, "id")), cVarJ0.y0(Bi.e.f(cVarJ0, "json_value")), (int) cVarJ0.n0(Bi.e.f(cVarJ0, "source")), cVarJ0.n0(Bi.e.f(cVarJ0, "timestamp")), (int) cVarJ0.n0(Bi.e.f(cVarJ0, "hasFades"))) : null;
                } finally {
                    cVarJ0.close();
                }
            case 7:
                return ReplayRoomFragment.shareAction$lambda$17((ReplayRoomFragment) obj2, (File) obj);
            case 8:
                return new p466x0.C((i6) obj2);
            default:
                return Boolean.valueOf(kotlin.jvm.internal.l.c(((C7002u0) obj).f86186b, (C6993p0) obj2));
        }
    }
}
