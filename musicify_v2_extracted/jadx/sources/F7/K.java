package F7;

import Qj.l0;
import Qj.y0;
import Qj.z0;
import com.apple.android.music.library3.Q0;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y0 f3987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l0 f3988b;

    public K() {
        Kj.d dVar = Kj.d.f11271c;
        kotlin.jvm.internal.l.e(dVar, "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap<K of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf, V of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf>");
        y0 y0VarA = z0.a(dVar);
        this.f3987a = y0VarA;
        this.f3988b = Q0.f(y0VarA);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(Collection<String> collection, p308oi.p<? super String, ? super D7.u.a, D7.u.a> pVar) {
        y0 y0Var;
        Object value;
        Jj.a.InterfaceC0080a interfaceC0080aR;
        do {
            y0Var = this.f3987a;
            value = y0Var.getValue();
            Jj.a aVar = (Jj.a) value;
            Set setKeySet = collection == null ? aVar.keySet() : collection;
            interfaceC0080aR = aVar.r();
            for (String str : setKeySet) {
                D7.u.a aVar2 = (D7.u.a) interfaceC0080aR.get(str);
                if (aVar2 != null) {
                    D7.u.a aVarInvoke = pVar.invoke(str, aVar2);
                    if (!kotlin.jvm.internal.l.c(aVarInvoke, aVar2)) {
                        interfaceC0080aR.put(str, aVarInvoke);
                    }
                }
            }
        } while (!y0Var.compareAndSet(value, interfaceC0080aR.build()));
    }
}
