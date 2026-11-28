package androidx.compose.ui.platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements androidx.compose.ui.platform.LifecycleRetainedValuesStoreOwner.a, kotlin.jvm.internal.InterfaceC5264h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p506z0.AbstractC7007x f30173a;

    public i(p506z0.AbstractC7007x r1) {
            r0 = this;
            r0.<init>()
            r0.f30173a = r1
            return
    }

    @Override // androidx.compose.ui.platform.LifecycleRetainedValuesStoreOwner.a
    public final p506z0.InterfaceC6968f a(androidx.compose.ui.platform.c r1) {
            r0 = this;
            z0.x r0 = r0.f30173a
            z0.f r0 = r0.u(r1)
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof androidx.compose.ui.platform.LifecycleRetainedValuesStoreOwner.a
            r1 = 0
            if (r0 == 0) goto L18
            boolean r0 = r3 instanceof kotlin.jvm.internal.InterfaceC5264h
            if (r0 == 0) goto L18
            ai.f r2 = r2.getFunctionDelegate()
            kotlin.jvm.internal.h r3 = (kotlin.jvm.internal.InterfaceC5264h) r3
            ai.f r3 = r3.getFunctionDelegate()
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            return r2
        L18:
            return r1
    }

    @Override // kotlin.jvm.internal.InterfaceC5264h
    public final p020ai.InterfaceC2826f<?> getFunctionDelegate() {
            r7 = this;
            kotlin.jvm.internal.k r0 = new kotlin.jvm.internal.k
            java.lang.String r5 = "scheduleFrameEndCallback(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/CancellationHandle;"
            r6 = 0
            r1 = 1
            z0.x r2 = r7.f30173a
            java.lang.Class<z0.x> r3 = p506z0.AbstractC7007x.class
            java.lang.String r4 = "scheduleFrameEndCallback"
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    public final int hashCode() {
            r0 = this;
            ai.f r0 = r0.getFunctionDelegate()
            int r0 = r0.hashCode()
            return r0
    }
}
