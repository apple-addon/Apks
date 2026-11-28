package androidx.compose.ui.platform;

import kotlin.Unit;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends n implements p308oi.a<Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LifecycleRetainedValuesStoreOwner.b f30157a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(LifecycleRetainedValuesStoreOwner.b bVar) {
        super(0);
        this.f30157a = bVar;
    }

    @Override // p308oi.a
    public final Unit invoke() {
        J0.d dVar = (J0.d) this.f30157a.f29992a.f2390a;
        if (!dVar.f7839b) {
            if (dVar.f7840c) {
                K0.a.a("ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?");
            }
            dVar.a();
            dVar.f7840c = true;
        }
        return Unit.f62964a;
    }
}
