package androidx.compose.p555ui.platform;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p192J0.C2436d;
import p213K0.C3068a;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: androidx.compose.ui.platform.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8826c extends AbstractC19983n implements InterfaceC21222a<Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ LifecycleRetainedValuesStoreOwner.C8823b f30597a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8826c(LifecycleRetainedValuesStoreOwner.C8823b c8823b) {
        super(0);
        this.f30597a = c8823b;
    }

    @Override // p803oi.InterfaceC21222a
    public final Unit invoke() {
        C2436d c2436d = (C2436d) this.f30597a.f30430a.f2389a;
        if (!c2436d.f7928b) {
            if (c2436d.f7929c) {
                C3068a.m4888a("ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?");
            }
            c2436d.m3837a();
            c2436d.f7929c = true;
        }
        return Unit.f64582a;
    }
}
