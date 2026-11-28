package p347Qb;

import ai.C8541r;
import android.util.Log;
import com.apple.android.music.model.subscription.MusicStatus;
import com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor;
import com.apple.android.music.storeapi.model.Bag;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import lb.C20307b;
import p067D1.C0767v;
import p292Nj.C4060K;
import p292Nj.InterfaceC4052G;
import p296O2.AbstractC4310e;
import p712ja.C19418a1;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Qb.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.subscription.SubscriptionCoordinator$refreshFairplaySubscriptionStatus$2", m24904f = "SubscriptionCoordinator.kt", m24905l = {566, 574}, m24906m = "invokeSuspend")
public final class C4781e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f16005a;

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C4781e(2, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C4781e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x007f, code lost:
    
        if (r10.getSubscriptionStatus(r9) == r0) goto L27;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Long l;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f16005a;
        try {
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C4777a.f15977a.getClass();
                if (C19418a1.m25768i() == MusicStatus.ENABLED) {
                    C20307b c20307bM1394e = C0767v.m1394e();
                    this.f16005a = 1;
                    obj = C20307b.m26789b(c20307bM1394e, null, this, 3);
                    if (obj == enumC18475a) {
                    }
                    return enumC18475a;
                }
                return Unit.f64582a;
            }
            if (i10 == 1) {
                C8541r.m11034b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            C19418a1 c19418a1 = C19418a1.f62237a;
            long jCurrentTimeMillis = System.currentTimeMillis();
            c19418a1.getClass();
            C19418a1.m25769j().m25683h(C19418a1.f62229B, Long.valueOf(jCurrentTimeMillis));
            return Unit.f64582a;
            long jIntFromKey = ((long) ((Bag) obj).intFromKey("subscription-status-refresh-interval-in-seconds", 0)) * 1000;
            C19418a1.f62237a.getClass();
            AbstractC4310e abstractC4310e = (AbstractC4310e) C19418a1.f62235H.getValue();
            long jLongValue = (abstractC4310e == null || (l = (Long) abstractC4310e.mo6534c(C19418a1.f62229B)) == null) ? 0L : l.longValue();
            C4777a c4777a = C4777a.f15977a;
            if (System.currentTimeMillis() - jLongValue >= jIntFromKey) {
                DefaultLeaseRequestExecutor defaultLeaseRequestExecutor = new DefaultLeaseRequestExecutor();
                this.f16005a = 2;
            }
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception e11) {
            C4060K.m6151c(Log.e(C4777a.f15978b, "refreshSubscription failed", e11));
        }
        return Unit.f64582a;
    }
}
