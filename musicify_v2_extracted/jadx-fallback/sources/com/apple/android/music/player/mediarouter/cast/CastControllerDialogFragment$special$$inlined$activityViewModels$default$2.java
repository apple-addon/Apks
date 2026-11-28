package com.apple.android.music.player.mediarouter.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/b0;", "VM", "Ls3/a;", "invoke", "()Ls3/a;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
public final class CastControllerDialogFragment$special$$inlined$activityViewModels$default$2 extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
    final /* synthetic */ p308oi.a $extrasProducer;
    final /* synthetic */ androidx.fragment.app.ComponentCallbacksC2867o $this_activityViewModels;

    public CastControllerDialogFragment$special$$inlined$activityViewModels$default$2(p308oi.a r1, androidx.fragment.app.ComponentCallbacksC2867o r2) {
            r0 = this;
            r0.$extrasProducer = r1
            r0.$this_activityViewModels = r2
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
            androidx.fragment.app.o r1 = r1.$this_activityViewModels
            androidx.fragment.app.t r1 = r1.requireActivity()
            s3.a r1 = r1.getDefaultViewModelCreationExtras()
            return r1
    }
}
