package p170I;

import com.apple.android.music.settings2.model.AccountSettingsViewModel;
import com.apple.android.music.settings2.model.SettingsViewModel;
import com.apple.mediaservices.amskit.bindings.EncodeHttpRequestBindings;
import com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask;
import java.util.Collection;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p066D0.C0744n;
import p078Dc.C0844a;
import p214K1.C3069a;
import p253M0.C3581n;
import p378S0.C5656f;
import p419U0.C6544d;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: I.g1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2112g1 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6831a;

    public /* synthetic */ C2112g1(int i10) {
        this.f6831a = i10;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) throws Exception {
        switch (this.f6831a) {
            case 0:
                C6544d c6544d = (C6544d) obj;
                return new C2143r(c6544d.f22021a, c6544d.f22022b, c6544d.f22023c, c6544d.f22024d);
            case 1:
                synchronized (C3581n.f12048c) {
                    ?? r10 = C3581n.f12054i;
                    int size = ((Collection) r10).size();
                    for (int i10 = 0; i10 < size; i10++) {
                        ((InterfaceC21233l) r10.get(i10)).invoke(obj);
                    }
                }
                return Unit.f64582a;
            case 2:
                return AccountSettingsViewModel.getPreferenceItems$lambda$13(((Boolean) obj).booleanValue());
            case 3:
                return SettingsViewModel.getSignedOutAccountPreference$lambda$27$lambda$26((Throwable) obj);
            case 4:
                C5656f drawWithCache = (C5656f) obj;
                C19981l.m26525g(drawWithCache, "$this$drawWithCache");
                return drawWithCache.m8253b(new C0844a(4));
            case 5:
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0("UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)");
                try {
                    interfaceC21052cMo24558J0.mo13839H0();
                    return Integer.valueOf(C0744n.m1356g(_connection));
                } finally {
                    interfaceC21052cMo24558J0.close();
                }
            case 6:
                return Unit.f64582a;
            case 7:
                return EncodeHTTPRequestTask.perform$lambda$0((EncodeHttpRequestBindings.Result) obj);
            default:
                C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.Float");
                return new C3069a(((Float) obj).floatValue());
        }
    }
}
