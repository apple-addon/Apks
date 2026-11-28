package p347Qb;

import ai.C8541r;
import android.content.Context;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.mediaapi.models.internals.Offer;
import com.apple.android.music.mediaapi.models.internals.SubscriptionOffers;
import com.apple.android.music.utils.C15500I0;
import com.apple.android.music.utils.C15511N0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p712ja.C19418a1;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Qb.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.subscription.SubscriptionCoordinator$getSubscriptionOfferString$3", m24904f = "SubscriptionCoordinator.kt", m24905l = {654}, m24906m = "invokeSuspend")
public final class C4779c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super String>, Object> {

    /* JADX INFO: renamed from: a */
    public int f16000a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f16001b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4779c(String str, Continuation<? super C4779c> continuation) {
        super(2, continuation);
        this.f16001b = str;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C4779c(this.f16001b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super String> continuation) {
        return ((C4779c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        SubscriptionOffers subscriptionOffersM19371a;
        Offer offer;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f16000a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            if (!C19418a1.m25763d()) {
                return "";
            }
            C19418a1.f62237a.getClass();
            String strM25766g = C19418a1.m25766g();
            if (strM25766g.length() > 0) {
                subscriptionOffersM19371a = C15511N0.m19371a(strM25766g);
            } else {
                C4777a c4777a = C4777a.f15977a;
                this.f16000a = 1;
                c4777a.getClass();
                obj = C4777a.m7053g(false, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            }
            if (subscriptionOffersM19371a.getOffers().isEmpty() && (offer = subscriptionOffersM19371a.getOffers().get(0)) != null) {
                C15500I0 c15500i0 = C15500I0.f52516a;
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
                HashMap map = new HashMap();
                String str = this.f16001b;
                c15500i0.getClass();
                String strM19345j = C15500I0.m19345j(contextM15193a, str, offer, map);
                return strM19345j == null ? "" : strM19345j;
            }
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C8541r.m11034b(obj);
        subscriptionOffersM19371a = (SubscriptionOffers) obj;
        return subscriptionOffersM19371a.getOffers().isEmpty() ? "" : "";
    }
}
