package com.apple.mediaservices.amsfacade.internal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\"\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"", "exception", "LFj/i;", "Lcom/apple/mediaservices/amskit/AMSException;", "amsErrorsSequence", "(Ljava/lang/Throwable;)LFj/i;", "", "TAG", "Ljava/lang/String;", "app_fuseRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ICloudCoordinatorKt {
    private static final java.lang.String TAG = "AmsICloudCoordinator";

    /* JADX INFO: renamed from: com.apple.mediaservices.amsfacade.internal.ICloudCoordinatorKt$amsErrorsSequence$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LFj/k;", "Lcom/apple/mediaservices/amskit/AMSException;", "", "<anonymous>", "(LFj/k;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amsfacade.internal.ICloudCoordinatorKt$amsErrorsSequence$1", f = "ICloudCoordinator.kt", l = {131}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends p150gi.h implements p308oi.p<Fj.k<? super com.apple.mediaservices.amskit.AMSException>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ java.lang.Throwable $exception;
        private /* synthetic */ java.lang.Object L$0;
        java.lang.Object L$1;
        int label;

        public AnonymousClass1(java.lang.Throwable r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsfacade.internal.ICloudCoordinatorKt.AnonymousClass1> r2) {
                r0 = this;
                r0.$exception = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.mediaservices.amsfacade.internal.ICloudCoordinatorKt$amsErrorsSequence$1 r0 = new com.apple.mediaservices.amsfacade.internal.ICloudCoordinatorKt$amsErrorsSequence$1
                java.lang.Throwable r1 = r1.$exception
                r0.<init>(r1, r3)
                r0.L$0 = r2
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Fj.k<? super com.apple.mediaservices.amskit.AMSException> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amsfacade.internal.ICloudCoordinatorKt$amsErrorsSequence$1 r0 = (com.apple.mediaservices.amsfacade.internal.ICloudCoordinatorKt.AnonymousClass1) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Fj.k<? super com.apple.mediaservices.amskit.AMSException> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Fj.k r1 = (Fj.k) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.label
                r2 = 1
                if (r1 == 0) goto L1d
                if (r1 != r2) goto L15
                java.lang.Object r1 = r4.L$1
                java.lang.Throwable r1 = (java.lang.Throwable) r1
                java.lang.Object r3 = r4.L$0
                Fj.k r3 = (Fj.k) r3
                p020ai.r.b(r5)
                goto L41
            L15:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L1d:
                p020ai.r.b(r5)
                java.lang.Object r5 = r4.L$0
                Fj.k r5 = (Fj.k) r5
                java.lang.Throwable r1 = r4.$exception
                r3 = r5
            L27:
                if (r1 == 0) goto L46
                boolean r5 = r1 instanceof com.apple.mediaservices.amskit.AMSException
                if (r5 == 0) goto L31
                r5 = r1
                com.apple.mediaservices.amskit.AMSException r5 = (com.apple.mediaservices.amskit.AMSException) r5
                goto L32
            L31:
                r5 = 0
            L32:
                if (r5 == 0) goto L41
                r4.L$0 = r3
                r4.L$1 = r1
                r4.label = r2
                fi.a r5 = r3.a(r5, r4)
                if (r5 != r0) goto L41
                return r0
            L41:
                java.lang.Throwable r1 = r1.getCause()
                goto L27
            L46:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    public static final /* synthetic */ Fj.i access$amsErrorsSequence(java.lang.Throwable r0) {
            Fj.i r0 = amsErrorsSequence(r0)
            return r0
    }

    private static final Fj.i<com.apple.mediaservices.amskit.AMSException> amsErrorsSequence(java.lang.Throwable r2) {
            com.apple.mediaservices.amsfacade.internal.ICloudCoordinatorKt$amsErrorsSequence$1 r0 = new com.apple.mediaservices.amsfacade.internal.ICloudCoordinatorKt$amsErrorsSequence$1
            r1 = 0
            r0.<init>(r2, r1)
            Fj.l r2 = new Fj.l
            r2.<init>(r0)
            return r2
    }
}
