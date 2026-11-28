package p168Hi;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1138e;
import p375Ri.AbstractC5448L;
import p782nj.C20889d;
import p803oi.InterfaceC21222a;
import p980yi.C25489p0;
import p980yi.C25499y;

/* JADX INFO: renamed from: Hi.d0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2009d0 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6549a;

    /* JADX INFO: renamed from: b */
    public final Object f6550b;

    public /* synthetic */ C2009d0(Object obj, int i10) {
        this.f6549a = i10;
        this.f6550b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f6549a) {
            case 0:
                return (List) ((C2011e0.a) this.f6550b).f6557x.getValue();
            case 1:
                return ((AbstractC5448L) this.f6550b).mo8066h(C20889d.f67772o, null);
            default:
                Collection<InterfaceC1138e> collectionMo1234z = ((C25499y.a) this.f6550b).m31638b().mo1234z();
                C19981l.m26524f(collectionMo1234z, "getSealedSubclasses(...)");
                ArrayList arrayList = new ArrayList();
                for (InterfaceC1138e interfaceC1138e : collectionMo1234z) {
                    C19981l.m26523e(interfaceC1138e, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    Class<?> clsM31632k = C25489p0.m31632k(interfaceC1138e);
                    C25499y c25499y = clsM31632k != null ? new C25499y(clsM31632k) : null;
                    if (c25499y != null) {
                        arrayList.add(c25499y);
                    }
                }
                return arrayList;
        }
    }
}
