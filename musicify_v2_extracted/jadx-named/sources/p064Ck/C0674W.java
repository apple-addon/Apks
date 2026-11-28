package p064Ck;

import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.library3.C13044y;
import com.apple.android.music.library3.C13046z;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.model.AccountNotificationsStateResponse;
import com.apple.android.music.model.PushNotificationSetting;
import com.apple.android.music.player2.EnumC13977m;
import com.apple.android.music.replayinapp.ReplayRoomFragment;
import java.io.File;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p040Bi.C0414e;
import p087E.C0911a;
import p089E1.C0953M;
import p292Nj.C4101g;
import p438V0.InterfaceC6967M;
import p591d0.C18029a;
import p660gk.C18810e;
import p660gk.C18831z;
import p662h0.C18846c;
import p786o1.C21004i;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p794o9.C21143f;
import p803oi.InterfaceC21233l;
import p920w0.C24116i6;
import p941x0.C24768C;
import p984z0.C25611p0;
import p984z0.C25626u0;

/* JADX INFO: renamed from: Ck.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C0674W implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2279a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2280b;

    public /* synthetic */ C0674W(Object obj, int i10) {
        this.f2279a = i10;
        this.f2280b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) throws Exception {
        Object obj2 = this.f2280b;
        switch (this.f2279a) {
            case 0:
                InterfaceC6967M graphicsLayer = (InterfaceC6967M) obj;
                C19981l.m26525g(graphicsLayer, "$this$graphicsLayer");
                C0683c0 c0683c0 = (C0683c0) obj2;
                graphicsLayer.mo9340F(Float.intBitsToFloat((int) (c0683c0.f2235t.m3481d().f22019a & 4294967295L)));
                graphicsLayer.mo9344L1(Float.intBitsToFloat((int) (c0683c0.f2235t.m3481d().f22019a >> 32)));
                return Unit.f64582a;
            case 1:
                return Boolean.valueOf(((List) obj).retainAll((Collection) obj2));
            case 2:
                Throwable th2 = (Throwable) obj;
                LibraryComposeContentFragment libraryComposeContentFragment = (LibraryComposeContentFragment) obj2;
                libraryComposeContentFragment.f45627x = null;
                if (th2 == null) {
                    InterfaceC9131C value = libraryComposeContentFragment.getViewLifecycleOwnerLiveData().getValue();
                    if (value == null) {
                        return Unit.f64582a;
                    }
                    C4101g.m6221c(C0911a.m1575g(value), new C13046z(libraryComposeContentFragment, value), null, new C13044y(libraryComposeContentFragment, null), 2);
                } else {
                    th2.toString();
                }
                return Unit.f64582a;
            case 3:
                return Integer.valueOf(((EnumC13977m[]) obj2)[((Integer) obj).intValue()].getId());
            case 4:
                C18810e putJsonArray = (C18810e) obj;
                C19981l.m26525g(putJsonArray, "$this$putJsonArray");
                List<PushNotificationSetting> pushNotificationSettings = ((AccountNotificationsStateResponse) obj2).getPushNotificationSettings();
                if (pushNotificationSettings != null) {
                    for (PushNotificationSetting pushNotificationSetting : pushNotificationSettings) {
                        C18831z c18831z = new C18831z();
                        C0953M.m1676q(c18831z, "name", pushNotificationSetting.getName());
                        C0953M.m1675p(c18831z, "isEnabled", pushNotificationSetting.getIsEnabled());
                        Unit unit = Unit.f64582a;
                        putJsonArray.m25055a(c18831z.m25079a());
                    }
                }
                return Unit.f64582a;
            case 5:
                C18846c c18846c = (C18846c) obj2;
                c18846c.f60537Q.invoke((C18029a) obj, C21004i.m27763a(c18846c, AndroidCompositionLocals_androidKt.f30409b));
                return Unit.f64582a;
            case 6:
                String str = (String) obj2;
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0("SELECT * FROM cachedaudioanalysis WHERE id IN (?)");
                try {
                    interfaceC21052cMo24558J0.mo13840J(1, str);
                    return interfaceC21052cMo24558J0.mo13839H0() ? new C21143f(interfaceC21052cMo24558J0.mo13849y0(C0414e.m737f(interfaceC21052cMo24558J0, "id")), interfaceC21052cMo24558J0.mo13849y0(C0414e.m737f(interfaceC21052cMo24558J0, "json_value")), (int) interfaceC21052cMo24558J0.mo13845n0(C0414e.m737f(interfaceC21052cMo24558J0, "source")), interfaceC21052cMo24558J0.mo13845n0(C0414e.m737f(interfaceC21052cMo24558J0, "timestamp")), (int) interfaceC21052cMo24558J0.mo13845n0(C0414e.m737f(interfaceC21052cMo24558J0, "hasFades"))) : null;
                } finally {
                    interfaceC21052cMo24558J0.close();
                }
            case 7:
                return ReplayRoomFragment.shareAction$lambda$17((ReplayRoomFragment) obj2, (File) obj);
            case 8:
                return new C24768C((C24116i6) obj2);
            default:
                return Boolean.valueOf(C19981l.m26521c(((C25626u0) obj).f88101b, (C25611p0) obj2));
        }
    }
}
