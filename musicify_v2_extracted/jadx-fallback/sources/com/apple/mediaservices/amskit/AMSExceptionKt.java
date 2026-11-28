package com.apple.mediaservices.amskit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00000\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0019\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001*\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006\u001a)\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\tH\u0080\bø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"}, d2 = {"", "LFj/i;", "causeSequence", "(Ljava/lang/Throwable;)LFj/i;", "Lcom/apple/mediaservices/amskit/AMSException;", "amsErrorsSequence", "(Lcom/apple/mediaservices/amskit/AMSException;)LFj/i;", "", "value", "Lkotlin/Function0;", "lazyMessage", "", "amsRequire", "(ZLoi/a;)V", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AMSExceptionKt {

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.AMSExceptionKt$causeSequence$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LFj/k;", "", "", "<anonymous>", "(LFj/k;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.AMSExceptionKt$causeSequence$1", f = "AMSException.kt", l = {684}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends p150gi.h implements p308oi.p<Fj.k<? super java.lang.Throwable>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ java.lang.Throwable $this_causeSequence;
        private /* synthetic */ java.lang.Object L$0;
        java.lang.Object L$1;
        int label;

        public AnonymousClass1(java.lang.Throwable r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.AMSExceptionKt.AnonymousClass1> r2) {
                r0 = this;
                r0.$this_causeSequence = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.mediaservices.amskit.AMSExceptionKt$causeSequence$1 r0 = new com.apple.mediaservices.amskit.AMSExceptionKt$causeSequence$1
                java.lang.Throwable r1 = r1.$this_causeSequence
                r0.<init>(r1, r3)
                r0.L$0 = r2
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Fj.k<? super java.lang.Throwable> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.AMSExceptionKt$causeSequence$1 r0 = (com.apple.mediaservices.amskit.AMSExceptionKt.AnonymousClass1) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Fj.k<? super java.lang.Throwable> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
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
                goto L36
            L15:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L1d:
                p020ai.r.b(r5)
                java.lang.Object r5 = r4.L$0
                Fj.k r5 = (Fj.k) r5
                java.lang.Throwable r1 = r4.$this_causeSequence
                r3 = r5
            L27:
                if (r1 == 0) goto L3b
                r4.L$0 = r3
                r4.L$1 = r1
                r4.label = r2
                fi.a r5 = r3.a(r1, r4)
                if (r5 != r0) goto L36
                return r0
            L36:
                java.lang.Throwable r1 = r1.getCause()
                goto L27
            L3b:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.AMSException a(java.lang.Throwable r0) {
            com.apple.mediaservices.amskit.AMSException r0 = amsErrorsSequence$lambda$0(r0)
            return r0
    }

    public static final Fj.i<com.apple.mediaservices.amskit.AMSException> amsErrorsSequence(com.apple.mediaservices.amskit.AMSException r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            Fj.i r2 = causeSequence(r2)
            Bc.a r0 = new Bc.a
            r1 = 5
            r0.<init>(r1)
            Fj.x r2 = Fj.t.H(r2, r0)
            return r2
    }

    private static final com.apple.mediaservices.amskit.AMSException amsErrorsSequence$lambda$0(java.lang.Throwable r1) {
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r1, r0)
            boolean r0 = r1 instanceof com.apple.mediaservices.amskit.AMSException
            if (r0 == 0) goto Lc
            com.apple.mediaservices.amskit.AMSException r1 = (com.apple.mediaservices.amskit.AMSException) r1
            return r1
        Lc:
            r1 = 0
            return r1
    }

    public static final void amsRequire(boolean r1, p308oi.a<? extends com.apple.mediaservices.amskit.AMSException> r2) {
            java.lang.String r0 = "lazyMessage"
            kotlin.jvm.internal.l.g(r2, r0)
            if (r1 == 0) goto L8
            return
        L8:
            java.lang.Object r1 = r2.invoke()
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            throw r1
    }

    public static final Fj.i<java.lang.Throwable> causeSequence(java.lang.Throwable r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.AMSExceptionKt$causeSequence$1 r0 = new com.apple.mediaservices.amskit.AMSExceptionKt$causeSequence$1
            r1 = 0
            r0.<init>(r2, r1)
            Fj.l r2 = new Fj.l
            r2.<init>(r0)
            return r2
    }
}
