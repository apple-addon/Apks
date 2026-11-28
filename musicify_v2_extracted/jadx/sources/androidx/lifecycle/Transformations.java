package androidx.lifecycle;

import I.G0;
import Sb.F5;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Transformations {
    public static final MediatorLiveData a(H h3, p308oi.l lVar) {
        kotlin.jvm.internal.l.g(h3, "<this>");
        MediatorLiveData mediatorLiveData = h3.isInitialized() ? new MediatorLiveData(lVar.invoke(h3.getValue())) : new MediatorLiveData();
        mediatorLiveData.addSource(h3, new Transformations$sam$androidx_lifecycle_Observer$0(new G0(mediatorLiveData, 1, lVar)));
        return mediatorLiveData;
    }

    public static final MediatorLiveData b(H h3, final p308oi.l lVar) {
        H h10;
        kotlin.jvm.internal.l.g(h3, "<this>");
        final kotlin.jvm.internal.F f10 = new kotlin.jvm.internal.F();
        final MediatorLiveData mediatorLiveData = (h3.isInitialized() && (h10 = (H) lVar.invoke(h3.getValue())) != null && h10.isInitialized()) ? new MediatorLiveData(h10.getValue()) : new MediatorLiveData();
        mediatorLiveData.addSource(h3, new Transformations$sam$androidx_lifecycle_Observer$0(new p308oi.l() { // from class: androidx.lifecycle.a0
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r3v2, types: [T, androidx.lifecycle.H] */
            @Override // p308oi.l
            public final Object invoke(Object obj) {
                ?? r10 = (H) lVar.invoke(obj);
                kotlin.jvm.internal.F f11 = f10;
                T t9 = f11.f62969a;
                if (t9 != r10) {
                    MediatorLiveData mediatorLiveData2 = mediatorLiveData;
                    if (t9 != 0) {
                        mediatorLiveData2.removeSource((H) t9);
                    }
                    f11.f62969a = r10;
                    if (r10 != 0) {
                        mediatorLiveData2.addSource(r10, new Transformations$sam$androidx_lifecycle_Observer$0(new F5(mediatorLiveData2, 1)));
                    }
                }
                return Unit.f62964a;
            }
        }));
        return mediatorLiveData;
    }
}
