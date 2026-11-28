package androidx.compose.ui.platform;

import kotlin.jvm.internal.C5267k;
import kotlin.jvm.internal.InterfaceC5264h;
import kotlin.jvm.internal.l;
import p020ai.InterfaceC2826f;
import p506z0.AbstractC7007x;
import p506z0.InterfaceC6968f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements LifecycleRetainedValuesStoreOwner.a, InterfaceC5264h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC7007x f30173a;

    public i(AbstractC7007x abstractC7007x) {
        this.f30173a = abstractC7007x;
    }

    @Override // androidx.compose.ui.platform.LifecycleRetainedValuesStoreOwner.a
    public final InterfaceC6968f a(c cVar) {
        return this.f30173a.u(cVar);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof LifecycleRetainedValuesStoreOwner.a) && (obj instanceof InterfaceC5264h)) {
            return l.c(getFunctionDelegate(), ((InterfaceC5264h) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.InterfaceC5264h
    public final InterfaceC2826f<?> getFunctionDelegate() {
        return new C5267k(1, this.f30173a, AbstractC7007x.class, "scheduleFrameEndCallback", "scheduleFrameEndCallback(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/CancellationHandle;", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
