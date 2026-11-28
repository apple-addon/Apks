package p212K;

import com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider;
import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor;
import com.apple.mediaservices.amskit.privacy.SyncPrivacyTask;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p234L0.C3428u;
import p438V0.InterfaceC6967M;
import p478X0.InterfaceC7566c;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21233l;
import p921w1.C24249H;
import p921w1.InterfaceC24253L;
import p985z1.C25650H;
import p985z1.C25672c;

/* JADX INFO: renamed from: K.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2947D implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9547a;

    public /* synthetic */ C2947D(int i10) {
        this.f9547a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) throws Exception {
        switch (this.f9547a) {
            case 0:
                ((InterfaceC7566c) obj).mo10035Z1();
                return Unit.f64582a;
            case 1:
                C19981l.m26525g((InterfaceC24253L) obj, "$this$semantics");
                return Unit.f64582a;
            case 2:
                InterfaceC24253L semantics = (InterfaceC24253L) obj;
                C19981l.m26525g(semantics, "$this$semantics");
                C24249H.m30463c(semantics);
                return Unit.f64582a;
            case 3:
                return Boolean.FALSE;
            case 4:
                return RadioPlaybackQueueItemProvider.lambda$fetchStoreMetadata$2((Throwable) obj);
            case 5:
                return SyncPrivacyTask.sync$lambda$0((MediaAccountAdaptor) obj);
            case 6:
                InterfaceC6967M graphicsLayer = (InterfaceC6967M) obj;
                C19981l.m26525g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.mo9350e(15);
                return Unit.f64582a;
            case 7:
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0("DELETE FROM cachedaudioanalysis");
                try {
                    interfaceC21052cMo24558J0.mo13839H0();
                    return Unit.f64582a;
                } finally {
                    interfaceC21052cMo24558J0.close();
                }
            case 8:
                C24249H.m30466f((InterfaceC24253L) obj);
                return Unit.f64582a;
            case 9:
                C19981l.m26525g((InterfaceC24253L) obj, "$this$semantics");
                return Unit.f64582a;
            default:
                C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list = (List) obj;
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    Object obj2 = list.get(i10);
                    C3428u c3428u = C25650H.f88164c;
                    C25672c.d dVar = null;
                    if (!C19981l.m26521c(obj2, Boolean.FALSE) && obj2 != null) {
                        dVar = (C25672c.d) ((InterfaceC21233l) c3428u.f11483b).invoke(obj2);
                    }
                    C19981l.m26522d(dVar);
                    arrayList.add(dVar);
                }
                return arrayList;
        }
    }
}
