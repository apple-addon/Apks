package com.apple.android.music.pushnotifications.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/b0;", "VM", "Landroidx/lifecycle/e0$c;", "invoke", "()Landroidx/lifecycle/e0$c;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
public final class NotificationsUpsellFragment$special$$inlined$viewModels$default$5 extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {
    final /* synthetic */ p020ai.k $owner$delegate;
    final /* synthetic */ androidx.fragment.app.ComponentCallbacksC2867o $this_viewModels;

    public NotificationsUpsellFragment$special$$inlined$viewModels$default$5(androidx.fragment.app.ComponentCallbacksC2867o r1, p020ai.k r2) {
            r0 = this;
            r0.$this_viewModels = r1
            r0.$owner$delegate = r2
            r1 = 0
            r0.<init>(r1)
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // p308oi.a
    public final androidx.lifecycle.e0.c invoke() {
            r2 = this;
            ai.k r0 = r2.$owner$delegate
            java.lang.Object r0 = r0.getValue()
            androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
            boolean r1 = r0 instanceof androidx.lifecycle.InterfaceC2919q
            if (r1 == 0) goto Lf
            androidx.lifecycle.q r0 = (androidx.lifecycle.InterfaceC2919q) r0
            goto L10
        Lf:
            r0 = 0
        L10:
            if (r0 == 0) goto L1a
            androidx.lifecycle.e0$c r0 = r0.getDefaultViewModelProviderFactory()
            if (r0 != 0) goto L19
            goto L1a
        L19:
            return r0
        L1a:
            androidx.fragment.app.o r2 = r2.$this_viewModels
            androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
            java.lang.String r0 = "defaultViewModelProviderFactory"
            kotlin.jvm.internal.l.f(r2, r0)
            return r2
    }

    @Override // p308oi.a
    public /* bridge */ /* synthetic */ androidx.lifecycle.e0.c invoke() {
            r0 = this;
            androidx.lifecycle.e0$c r0 = r0.invoke()
            return r0
    }
}
