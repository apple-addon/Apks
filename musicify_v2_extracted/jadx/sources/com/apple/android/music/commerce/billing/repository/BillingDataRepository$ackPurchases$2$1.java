package com.apple.android.music.commerce.billing.repository;

import J7.c;
import Nj.G;
import com.apple.android.music.commerce.model.AMPurchase;
import com.apple.android.music.commerce.model.UpdateTokenResponse;
import com.apple.android.music.figarometrics.events.BuyConfirmedEvent;
import com.apple.android.music.metrics.b;
import com.apple.android.music.playback.BR;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.B;
import kotlin.jvm.internal.l;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
@e(c = "com.apple.android.music.commerce.billing.repository.BillingDataRepository$ackPurchases$2$1", f = "BillingDataRepository.kt", l = {BR.duration}, m = "invokeSuspend")
public final class BillingDataRepository$ackPurchases$2$1 extends i implements p<G, Continuation<? super Unit>, Object> {
    final /* synthetic */ AMPurchase $it;
    final /* synthetic */ B $purchasedAcked;
    int label;
    final /* synthetic */ BillingDataRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BillingDataRepository$ackPurchases$2$1(AMPurchase aMPurchase, BillingDataRepository billingDataRepository, B b10, Continuation<? super BillingDataRepository$ackPurchases$2$1> continuation) {
        super(2, continuation);
        this.$it = aMPurchase;
        this.this$0 = billingDataRepository;
        this.$purchasedAcked = b10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BillingDataRepository$ackPurchases$2$1(this.$it, this.this$0, this.$purchasedAcked, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((BillingDataRepository$ackPurchases$2$1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0045 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0047  */
    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0051  */
    /* JADX WARN: Code duplicated, block: B:30:0x0056  */
    /* JADX WARN: Code duplicated, block: B:32:0x005c  */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            r.b(obj);
            Objects.toString(this.$it);
            BillingDataRepository billingDataRepository = this.this$0;
            AMPurchase aMPurchase = this.$it;
            this.label = 1;
            obj = billingDataRepository.updatePurchaseToken(aMPurchase, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        UpdateTokenResponse updateTokenResponse = (UpdateTokenResponse) obj;
        if ((updateTokenResponse != null ? updateTokenResponse.getError() : null) != null) {
            if (updateTokenResponse != null) {
                updateTokenResponse.getError();
            }
            if (updateTokenResponse != null) {
                updateTokenResponse.getErrors();
            }
            if (updateTokenResponse != null) {
                updateTokenResponse.getResponseCode();
            }
            if ((updateTokenResponse != null ? updateTokenResponse.getResponseCode() : null) != null) {
                BuyConfirmedEvent.Type type = BuyConfirmedEvent.Type.SUBSCRIPTION_PURCHASE;
                Integer responseCode = updateTokenResponse.getResponseCode();
                l.e(responseCode, "null cannot be cast to non-null type kotlin.Int");
                b.s(new BuyConfirmedEvent(type, responseCode.intValue()));
            }
        } else {
            c[] errors = updateTokenResponse != null ? updateTokenResponse.getErrors() : null;
            if (errors != null && errors.length != 0) {
                if (updateTokenResponse != null) {
                    updateTokenResponse.getError();
                }
                if (updateTokenResponse != null) {
                    updateTokenResponse.getErrors();
                }
                if (updateTokenResponse != null) {
                    updateTokenResponse.getResponseCode();
                }
                if ((updateTokenResponse != null ? updateTokenResponse.getResponseCode() : null) != null) {
                    BuyConfirmedEvent.Type type2 = BuyConfirmedEvent.Type.SUBSCRIPTION_PURCHASE;
                    Integer responseCode2 = updateTokenResponse.getResponseCode();
                    l.e(responseCode2, "null cannot be cast to non-null type kotlin.Int");
                    b.s(new BuyConfirmedEvent(type2, responseCode2.intValue()));
                }
            }
        }
        this.$purchasedAcked.f62965a = true;
        return Unit.f62964a;
    }
}
