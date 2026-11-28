package com.apple.android.music.pushnotifications.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/b0;", "VM", "Ls3/a;", "invoke", "()Ls3/a;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
public final class NotificationsUpsellFragment$special$$inlined$viewModels$default$4 extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
    final /* synthetic */ p308oi.a $extrasProducer;
    final /* synthetic */ p020ai.k $owner$delegate;

    public NotificationsUpsellFragment$special$$inlined$viewModels$default$4(p308oi.a r1, p020ai.k r2) {
            r0 = this;
            r0.$extrasProducer = r1
            r0.$owner$delegate = r2
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // p308oi.a
    public /* bridge */ /* synthetic */ p374s3.a invoke() {
            r0 = this;
            s3.a r0 = r0.invoke2()
            return r0
    }

    @Override // p308oi.a
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final p374s3.a invoke2() {
            r1 = this;
            oi.a r0 = r1.$extrasProducer
            if (r0 == 0) goto Le
            java.lang.Object r0 = r0.invoke()
            s3.a r0 = (p374s3.a) r0
            if (r0 != 0) goto Ld
            goto Le
        Ld:
            return r0
        Le:
            ai.k r1 = r1.$owner$delegate
            java.lang.Object r1 = r1.getValue()
            androidx.lifecycle.g0 r1 = (androidx.lifecycle.g0) r1
            boolean r0 = r1 instanceof androidx.lifecycle.InterfaceC2919q
            if (r0 == 0) goto L1d
            androidx.lifecycle.q r1 = (androidx.lifecycle.InterfaceC2919q) r1
            goto L1e
        L1d:
            r1 = 0
        L1e:
            if (r1 == 0) goto L25
            s3.a r1 = r1.getDefaultViewModelCreationExtras()
            return r1
        L25:
            s3.a$a r1 = p374s3.a.C0822a.f75177b
            return r1
    }
}
