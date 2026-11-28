package Qb;

import Nj.G;
import android.content.Context;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.mediaapi.models.internals.Offer;
import com.apple.android.music.mediaapi.models.internals.SubscriptionOffers;
import com.apple.android.music.utils.I0;
import com.apple.android.music.utils.N0;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.i;
import p202ja.a1;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.subscription.SubscriptionCoordinator$getSubscriptionOfferString$3", f = "SubscriptionCoordinator.kt", l = {654}, m = "invokeSuspend")
public final class c extends i implements p<G, Continuation<? super String>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f15805b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(String str, Continuation<? super c> continuation) {
        super(2, continuation);
        this.f15805b = str;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new c(this.f15805b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super String> continuation) {
        return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        SubscriptionOffers subscriptionOffersA;
        Offer offer;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f15804a;
        if (i10 == 0) {
            r.b(obj);
            if (!a1.d()) {
                return "";
            }
            a1.f60659a.getClass();
            String strG = a1.g();
            if (strG.length() > 0) {
                subscriptionOffersA = N0.a(strG);
            } else {
                a aVar2 = a.f15781a;
                this.f15804a = 1;
                aVar2.getClass();
                obj = a.g(false, this);
                if (obj == aVar) {
                    return aVar;
                }
            }
            if (subscriptionOffersA.getOffers().isEmpty() && (offer = subscriptionOffersA.getOffers().get(0)) != null) {
                I0 i11 = I0.f51136a;
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                Context contextA = AppleMusicApplication.a.a();
                HashMap map = new HashMap();
                String str = this.f15805b;
                i11.getClass();
                String strJ = I0.j(contextA, str, offer, map);
                return strJ == null ? "" : strJ;
            }
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        r.b(obj);
        subscriptionOffersA = (SubscriptionOffers) obj;
        return subscriptionOffersA.getOffers().isEmpty() ? "" : "";
    }
}
