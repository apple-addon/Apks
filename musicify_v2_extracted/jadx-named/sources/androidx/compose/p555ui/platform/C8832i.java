package androidx.compose.p555ui.platform;

import ai.InterfaceC8529f;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.InterfaceC19977h;
import p984z0.AbstractC25634x;
import p984z0.InterfaceC25580f;

/* JADX INFO: renamed from: androidx.compose.ui.platform.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C8832i implements LifecycleRetainedValuesStoreOwner.InterfaceC8822a, InterfaceC19977h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC25634x f30613a;

    public C8832i(AbstractC25634x abstractC25634x) {
        this.f30613a = abstractC25634x;
    }

    @Override // androidx.compose.p555ui.platform.LifecycleRetainedValuesStoreOwner.InterfaceC8822a
    /* JADX INFO: renamed from: a */
    public final InterfaceC25580f mo11447a(C8826c c8826c) {
        return this.f30613a.mo31745u(c8826c);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof LifecycleRetainedValuesStoreOwner.InterfaceC8822a) && (obj instanceof InterfaceC19977h)) {
            return C19981l.m26521c(getFunctionDelegate(), ((InterfaceC19977h) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.InterfaceC19977h
    public final InterfaceC8529f<?> getFunctionDelegate() {
        return new C19980k(1, this.f30613a, AbstractC25634x.class, "scheduleFrameEndCallback", "scheduleFrameEndCallback(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/CancellationHandle;", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
