package Hi;

import Ei.InterfaceC1072e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p503yi.C6951y;
import p503yi.p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f6488b;

    public /* synthetic */ d0(Object obj, int i10) {
        this.f6487a = i10;
        this.f6488b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f6487a) {
            case 0:
                return (List) ((e0.a) this.f6488b).f6494x.getValue();
            case 1:
                return ((Ri.L) this.f6488b).h(p288nj.d.f66111o, null);
            default:
                Collection<InterfaceC1072e> collectionZ = ((C6951y.a) this.f6488b).b().z();
                kotlin.jvm.internal.l.f(collectionZ, "getSealedSubclasses(...)");
                ArrayList arrayList = new ArrayList();
                for (InterfaceC1072e interfaceC1072e : collectionZ) {
                    kotlin.jvm.internal.l.e(interfaceC1072e, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    Class<?> clsK = p0.k(interfaceC1072e);
                    C6951y c6951y = clsK != null ? new C6951y(clsK) : null;
                    if (c6951y != null) {
                        arrayList.add(c6951y);
                    }
                }
                return arrayList;
        }
    }
}
