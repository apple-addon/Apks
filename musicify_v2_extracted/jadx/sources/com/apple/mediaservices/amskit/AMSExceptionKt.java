package com.apple.mediaservices.amskit;

import Bc.a;
import Fj.i;
import Fj.k;
import Fj.t;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p150gi.e;
import p150gi.h;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00000\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0019\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001*\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006\u001a)\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\tH\u0080\bø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"}, d2 = {"", "LFj/i;", "causeSequence", "(Ljava/lang/Throwable;)LFj/i;", "Lcom/apple/mediaservices/amskit/AMSException;", "amsErrorsSequence", "(Lcom/apple/mediaservices/amskit/AMSException;)LFj/i;", "", "value", "Lkotlin/Function0;", "lazyMessage", "", "amsRequire", "(ZLoi/a;)V", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AMSExceptionKt {

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.AMSExceptionKt$causeSequence$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LFj/k;", "", "", "<anonymous>", "(LFj/k;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.mediaservices.amskit.AMSExceptionKt$causeSequence$1", f = "AMSException.kt", l = {684}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends h implements p<k<? super Throwable>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Throwable $this_causeSequence;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Throwable th2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$this_causeSequence = th2;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_causeSequence, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0029  */
        /* JADX WARN: Code duplicated, block: B:12:0x0035 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0033 -> B:13:0x0036). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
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
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.mediaservices.amskit.AMSExceptionKt.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // p308oi.p
        public final Object invoke(k<? super Throwable> kVar, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(kVar, continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    public static final i<AMSException> amsErrorsSequence(AMSException aMSException) {
        l.g(aMSException, "<this>");
        return t.H(causeSequence(aMSException), new a(5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AMSException amsErrorsSequence$lambda$0(Throwable e10) {
        l.g(e10, "e");
        if (e10 instanceof AMSException) {
            return (AMSException) e10;
        }
        return null;
    }

    public static final void amsRequire(boolean z10, p308oi.a<? extends AMSException> lazyMessage) {
        l.g(lazyMessage, "lazyMessage");
        if (!z10) {
            throw lazyMessage.invoke();
        }
    }

    public static final i<Throwable> causeSequence(Throwable th2) {
        l.g(th2, "<this>");
        return new Fj.l(new AnonymousClass1(th2, null));
    }
}
