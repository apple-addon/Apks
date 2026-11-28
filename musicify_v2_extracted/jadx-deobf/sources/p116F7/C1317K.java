package p116F7;

import com.apple.android.music.library3.C12947Q0;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.internal.C19981l;
import p073D7.InterfaceC0815u;
import p211Jj.InterfaceC2940a;
import p232Kj.C3385d;
import p355Qj.C4875l0;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: F7.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C1317K {

    /* JADX INFO: renamed from: a */
    public final C4901y0 f4000a;

    /* JADX INFO: renamed from: b */
    public final C4875l0 f4001b;

    public C1317K() {
        C3385d c3385d = C3385d.f11397c;
        C19981l.m26523e(c3385d, "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap<K of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf, V of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf>");
        C4901y0 c4901y0M7132a = C4903z0.m7132a(c3385d);
        this.f4000a = c4901y0M7132a;
        this.f4001b = C12947Q0.m16676f(c4901y0M7132a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final void m2253a(Collection<String> collection, InterfaceC21237p<? super String, ? super InterfaceC0815u.a, InterfaceC0815u.a> interfaceC21237p) {
        C4901y0 c4901y0;
        Object value;
        InterfaceC2940a.a aVarMo4777r;
        do {
            c4901y0 = this.f4000a;
            value = c4901y0.getValue();
            InterfaceC2940a interfaceC2940a = (InterfaceC2940a) value;
            Set setKeySet = collection == null ? interfaceC2940a.keySet() : collection;
            aVarMo4777r = interfaceC2940a.mo4777r();
            for (String str : setKeySet) {
                InterfaceC0815u.a aVar = (InterfaceC0815u.a) aVarMo4777r.get(str);
                if (aVar != null) {
                    InterfaceC0815u.a aVarInvoke = interfaceC21237p.invoke(str, aVar);
                    if (!C19981l.m26521c(aVarInvoke, aVar)) {
                        aVarMo4777r.put(str, aVarInvoke);
                    }
                }
            }
        } while (!c4901y0.compareAndSet(value, aVarMo4777r.build()));
    }
}
