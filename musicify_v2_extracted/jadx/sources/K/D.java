package K;

import com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider;
import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor;
import com.apple.mediaservices.amskit.privacy.SyncPrivacyTask;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import p507z1.C7015c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class D implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9435a;

    public /* synthetic */ D(int i10) {
        this.f9435a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) throws Exception {
        switch (this.f9435a) {
            case 0:
                ((X0.c) obj).Z1();
                return Unit.f62964a;
            case 1:
                kotlin.jvm.internal.l.g((p447w1.L) obj, "$this$semantics");
                return Unit.f62964a;
            case 2:
                p447w1.L semantics = (p447w1.L) obj;
                kotlin.jvm.internal.l.g(semantics, "$this$semantics");
                p447w1.H.c(semantics);
                return Unit.f62964a;
            case 3:
                return Boolean.FALSE;
            case 4:
                return RadioPlaybackQueueItemProvider.lambda$fetchStoreMetadata$2((Throwable) obj);
            case 5:
                return SyncPrivacyTask.sync$lambda$0((MediaAccountAdaptor) obj);
            case 6:
                V0.M graphicsLayer = (V0.M) obj;
                kotlin.jvm.internal.l.g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.e(15);
                return Unit.f62964a;
            case 7:
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                p295o5.c cVarJ0 = _connection.J0("DELETE FROM cachedaudioanalysis");
                try {
                    cVarJ0.H0();
                    return Unit.f62964a;
                } finally {
                    cVarJ0.close();
                }
            case 8:
                p447w1.H.f((p447w1.L) obj);
                return Unit.f62964a;
            case 9:
                kotlin.jvm.internal.l.g((p447w1.L) obj, "$this$semantics");
                return Unit.f62964a;
            default:
                kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list = (List) obj;
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    Object obj2 = list.get(i10);
                    L0.u uVar = p507z1.H.f86249c;
                    C7015c.d dVar = null;
                    if (!kotlin.jvm.internal.l.c(obj2, Boolean.FALSE) && obj2 != null) {
                        dVar = (C7015c.d) ((p308oi.l) uVar.f11357b).invoke(obj2);
                    }
                    kotlin.jvm.internal.l.d(dVar);
                    arrayList.add(dVar);
                }
                return arrayList;
        }
    }
}
