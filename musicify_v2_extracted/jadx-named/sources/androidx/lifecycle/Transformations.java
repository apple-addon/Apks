package androidx.lifecycle;

import kotlin.Unit;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p170I.C2054G0;
import p389Sb.C5863F5;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Transformations {
    /* JADX INFO: renamed from: a */
    public static final MediatorLiveData m12794a(AbstractC9138H abstractC9138H, InterfaceC21233l interfaceC21233l) {
        C19981l.m26525g(abstractC9138H, "<this>");
        MediatorLiveData mediatorLiveData = abstractC9138H.isInitialized() ? new MediatorLiveData(interfaceC21233l.invoke(abstractC9138H.getValue())) : new MediatorLiveData();
        mediatorLiveData.addSource(abstractC9138H, new Transformations$sam$androidx_lifecycle_Observer$0(new C2054G0(mediatorLiveData, 1, interfaceC21233l)));
        return mediatorLiveData;
    }

    /* JADX INFO: renamed from: b */
    public static final MediatorLiveData m12795b(AbstractC9138H abstractC9138H, final InterfaceC21233l interfaceC21233l) {
        AbstractC9138H abstractC9138H2;
        C19981l.m26525g(abstractC9138H, "<this>");
        final C19964F c19964f = new C19964F();
        final MediatorLiveData mediatorLiveData = (abstractC9138H.isInitialized() && (abstractC9138H2 = (AbstractC9138H) interfaceC21233l.invoke(abstractC9138H.getValue())) != null && abstractC9138H2.isInitialized()) ? new MediatorLiveData(abstractC9138H2.getValue()) : new MediatorLiveData();
        mediatorLiveData.addSource(abstractC9138H, new Transformations$sam$androidx_lifecycle_Observer$0(new InterfaceC21233l() { // from class: androidx.lifecycle.a0
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r3v2, types: [T, androidx.lifecycle.H] */
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj) {
                ?? r10 = (AbstractC9138H) interfaceC21233l.invoke(obj);
                C19964F c19964f2 = c19964f;
                T t9 = c19964f2.f64587a;
                if (t9 != r10) {
                    MediatorLiveData mediatorLiveData2 = mediatorLiveData;
                    if (t9 != 0) {
                        mediatorLiveData2.removeSource((AbstractC9138H) t9);
                    }
                    c19964f2.f64587a = r10;
                    if (r10 != 0) {
                        mediatorLiveData2.addSource(r10, new Transformations$sam$androidx_lifecycle_Observer$0(new C5863F5(mediatorLiveData2, 1)));
                    }
                }
                return Unit.f64582a;
            }
        }));
        return mediatorLiveData;
    }
}
