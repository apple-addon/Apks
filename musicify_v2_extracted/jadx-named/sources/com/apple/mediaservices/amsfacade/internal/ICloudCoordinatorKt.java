package com.apple.mediaservices.amsfacade.internal;

import com.apple.mediaservices.amskit.AMSException;
import gi.AbstractC18780h;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p128Fj.AbstractC1462k;
import p128Fj.C1463l;
import p128Fj.InterfaceC1460i;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\"\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, m26487d2 = {"", "exception", "LFj/i;", "Lcom/apple/mediaservices/amskit/AMSException;", "amsErrorsSequence", "(Ljava/lang/Throwable;)LFj/i;", "", "TAG", "Ljava/lang/String;", "app_fuseRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ICloudCoordinatorKt {
    private static final String TAG = "AmsICloudCoordinator";

    /* JADX INFO: renamed from: com.apple.mediaservices.amsfacade.internal.ICloudCoordinatorKt$amsErrorsSequence$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m26487d2 = {"LFj/k;", "Lcom/apple/mediaservices/amskit/AMSException;", "", "<anonymous>", "(LFj/k;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsfacade.internal.ICloudCoordinatorKt$amsErrorsSequence$1", m24904f = "ICloudCoordinator.kt", m24905l = {131}, m24906m = "invokeSuspend")
    public static final class C157281 extends AbstractC18780h implements InterfaceC21237p<AbstractC1462k<? super AMSException>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Throwable $exception;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C157281(Throwable th2, Continuation<? super C157281> continuation) {
            super(2, continuation);
            this.$exception = th2;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C157281 c157281 = new C157281(this.$exception, continuation);
            c157281.L$0 = obj;
            return c157281;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(AbstractC1462k<? super AMSException> abstractC1462k, Continuation<? super Unit> continuation) {
            return ((C157281) create(abstractC1462k, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0029  */
        /* JADX WARN: Code duplicated, block: B:12:0x002d  */
        /* JADX WARN: Code duplicated, block: B:13:0x0031  */
        /* JADX WARN: Code duplicated, block: B:15:0x0034  */
        /* JADX WARN: Code duplicated, block: B:17:0x0040 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:19:0x0046  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003e -> B:18:0x0041). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:17:0x0040
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // gi.AbstractC18773a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                fi.a r0 = fi.EnumC18475a.COROUTINE_SUSPENDED
                int r1 = r4.label
                r2 = 1
                if (r1 == 0) goto L1d
                if (r1 != r2) goto L15
                java.lang.Object r1 = r4.L$1
                java.lang.Throwable r1 = (java.lang.Throwable) r1
                java.lang.Object r3 = r4.L$0
                Fj.k r3 = (p128Fj.AbstractC1462k) r3
                ai.C8541r.m11034b(r5)
                goto L41
            L15:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L1d:
                ai.C8541r.m11034b(r5)
                java.lang.Object r5 = r4.L$0
                Fj.k r5 = (p128Fj.AbstractC1462k) r5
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
                fi.a r5 = r3.mo2501a(r5, r4)
                if (r5 != r0) goto L41
                return r0
            L41:
                java.lang.Throwable r1 = r1.getCause()
                goto L27
            L46:
                kotlin.Unit r4 = kotlin.Unit.f64582a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.mediaservices.amsfacade.internal.ICloudCoordinatorKt.C157281.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC1460i<AMSException> amsErrorsSequence(Throwable th2) {
        return new C1463l(new C157281(th2, null));
    }
}
