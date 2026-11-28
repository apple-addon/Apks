package com.apple.android.music.commerce.billing.repository;

import ai.C8541r;
import com.apple.android.music.commerce.model.AMPurchase;
import com.apple.android.music.commerce.model.UpdateTokenResponse;
import com.apple.android.music.figarometrics.events.BuyConfirmedEvent;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19960B;
import kotlin.jvm.internal.C19981l;
import p199J7.C2851c;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
@InterfaceC18777e(m24903c = "com.apple.android.music.commerce.billing.repository.BillingDataRepository$ackPurchases$2$1", m24904f = "BillingDataRepository.kt", m24905l = {C13449BR.duration}, m24906m = "invokeSuspend")
public final class BillingDataRepository$ackPurchases$2$1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
    final /* synthetic */ AMPurchase $it;
    final /* synthetic */ C19960B $purchasedAcked;
    int label;
    final /* synthetic */ BillingDataRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BillingDataRepository$ackPurchases$2$1(AMPurchase aMPurchase, BillingDataRepository billingDataRepository, C19960B c19960b, Continuation<? super BillingDataRepository$ackPurchases$2$1> continuation) {
        super(2, continuation);
        this.$it = aMPurchase;
        this.this$0 = billingDataRepository;
        this.$purchasedAcked = c19960b;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BillingDataRepository$ackPurchases$2$1(this.$it, this.this$0, this.$purchasedAcked, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((BillingDataRepository$ackPurchases$2$1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0045 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0047  */
    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0051  */
    /* JADX WARN: Code duplicated, block: B:30:0x0056  */
    /* JADX WARN: Code duplicated, block: B:32:0x005c  */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            Objects.toString(this.$it);
            BillingDataRepository billingDataRepository = this.this$0;
            AMPurchase aMPurchase = this.$it;
            this.label = 1;
            obj = billingDataRepository.updatePurchaseToken(aMPurchase, this);
            if (obj == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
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
                C19981l.m26523e(responseCode, "null cannot be cast to non-null type kotlin.Int");
                EnumC13331b.m16920s(new BuyConfirmedEvent(type, responseCode.intValue()));
            }
        } else {
            C2851c[] errors = updateTokenResponse != null ? updateTokenResponse.getErrors() : null;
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
                    C19981l.m26523e(responseCode2, "null cannot be cast to non-null type kotlin.Int");
                    EnumC13331b.m16920s(new BuyConfirmedEvent(type2, responseCode2.intValue()));
                }
            }
        }
        this.$purchasedAcked.f64583a = true;
        return Unit.f64582a;
    }
}
