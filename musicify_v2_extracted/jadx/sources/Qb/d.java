package Qb;

import D1.v;
import Nj.G;
import com.apple.android.music.figarometrics.events.BuyConfirmedEvent;
import com.apple.android.music.model.subscription.MusicEnumsKt;
import com.apple.android.music.model.subscription.MusicStatus;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.responses.PurchaseStatus;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatus;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic;
import java.io.IOException;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p150gi.i;
import p308oi.p;
import p457wb.t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.subscription.SubscriptionCoordinator$initiateSubscriptionPurchase$2", f = "SubscriptionCoordinator.kt", l = {BR.isExplanationVisible, BR.isUsedInSwipingLists}, m = "invokeSuspend")
public final class d extends i implements p<G, Continuation<? super g>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f15806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f15807b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f15808c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(String str, Continuation<? super d> continuation) {
        super(2, continuation);
        this.f15808c = str;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new d(this.f15808c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super g> continuation) {
        return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:60:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ff A[Catch: all -> 0x0016, g -> 0x0019, IOException -> 0x0107, t -> 0x010e, Merged into TryCatch #2 {all -> 0x0016, g -> 0x0019, IOException -> 0x0107, t -> 0x010e, blocks: (B:7:0x0011, B:55:0x00df, B:57:0x00ef, B:59:0x00f5, B:61:0x00fb, B:63:0x00ff, B:64:0x0102, B:73:0x0115, B:67:0x0107, B:70:0x010e, B:15:0x0024, B:21:0x0049, B:23:0x0067, B:25:0x006d, B:27:0x0073, B:29:0x0087, B:32:0x008f, B:34:0x0095, B:37:0x009d, B:39:0x00a3, B:41:0x00a9, B:44:0x00b1, B:46:0x00b7, B:49:0x00be, B:51:0x00d3, B:50:0x00c9, B:18:0x0036), top: B:78:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0102 A[Catch: all -> 0x0016, g -> 0x0019, IOException -> 0x0107, t -> 0x010e, Merged into TryCatch #2 {all -> 0x0016, g -> 0x0019, IOException -> 0x0107, t -> 0x010e, blocks: (B:7:0x0011, B:55:0x00df, B:57:0x00ef, B:59:0x00f5, B:61:0x00fb, B:63:0x00ff, B:64:0x0102, B:73:0x0115, B:67:0x0107, B:70:0x010e, B:15:0x0024, B:21:0x0049, B:23:0x0067, B:25:0x006d, B:27:0x0073, B:29:0x0087, B:32:0x008f, B:34:0x0095, B:37:0x009d, B:39:0x00a3, B:41:0x00a9, B:44:0x00b1, B:46:0x00b7, B:49:0x00be, B:51:0x00d3, B:50:0x00c9, B:18:0x0036), top: B:78:0x0009 }, TRY_LEAVE] */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar;
        Long lR;
        SubscriptionStatus subscriptionStatus;
        MusicStatus musicStatus;
        g gVar;
        SubscriptionStatusMusic music;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f15807b;
        try {
            if (i10 == 0) {
                r.b(obj);
                a.f15783c = true;
                a.f15781a.getClass();
                a.f15787g = 0L;
                a.f15786f = 0;
                v.e();
                String str = this.f15808c;
                this.f15807b = 1;
                obj = Hb.v.c(Hb.v.a(str), this);
                if (obj == aVar2) {
                }
                return aVar2;
            }
            if (i10 == 1) {
                r.b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar = this.f15806a;
                r.b(obj);
            }
            aVar.getClass();
            a.f15788h = (SubscriptionStatus) obj;
            a.f15781a.getClass();
            subscriptionStatus = a.f15788h;
            if (subscriptionStatus != null || (music = subscriptionStatus.getMusic()) == null) {
                musicStatus = null;
            } else {
                musicStatus = MusicEnumsKt.toMusicStatus(music);
            }
            if (musicStatus == MusicStatus.ENABLED) {
                gVar = g.SUCCESS;
            } else {
                gVar = g.FAILED;
            }
            a.f15783c = false;
            return gVar;
            PurchaseStatus purchaseStatus = (PurchaseStatus) obj;
            a aVar3 = a.f15781a;
            purchaseStatus.getStatus();
            purchaseStatus.getFailureType();
            purchaseStatus.getCancelPurchaseBatch();
            purchaseStatus.getCustomerMessage();
            purchaseStatus.getErrorCode();
            purchaseStatus.getTriggerDownload();
            a aVar4 = a.f15781a;
            String failureType = purchaseStatus.getFailureType();
            long jLongValue = (failureType == null || (lR = Gj.v.r(failureType)) == null) ? 0L : lR.longValue();
            aVar4.getClass();
            a.f15787g = jLongValue;
            purchaseStatus.getCustomerMessage();
            if (l.c(purchaseStatus.getCancelPurchaseBatch(), Boolean.TRUE)) {
                purchaseStatus.getCustomerMessage();
                g gVar2 = g.CANCELLED;
                a.f15783c = false;
                return gVar2;
            }
            if (a.f15787g != 0) {
                purchaseStatus.getCustomerMessage();
                g gVar3 = g.FAILED;
                a.f15783c = false;
                return gVar3;
            }
            Integer status = purchaseStatus.getStatus();
            if (status != null && status.intValue() != 0) {
                purchaseStatus.getCustomerMessage();
                g gVar4 = g.FAILED;
                a.f15783c = false;
                return gVar4;
            }
            Map<String, Object> metrics = purchaseStatus.getMetrics();
            if (metrics == null || metrics.isEmpty()) {
                com.apple.android.music.metrics.b.s(new BuyConfirmedEvent(BuyConfirmedEvent.Type.SUBSCRIPTION_PURCHASE, 0));
            } else {
                com.apple.android.music.metrics.b.s(new BuyConfirmedEvent(BuyConfirmedEvent.Type.SUBSCRIPTION_PURCHASE, metrics));
            }
            this.f15806a = aVar4;
            this.f15807b = 2;
            obj = a.c(true, true, this);
            if (obj != aVar2) {
                aVar = aVar4;
                aVar.getClass();
                a.f15788h = (SubscriptionStatus) obj;
                a.f15781a.getClass();
                subscriptionStatus = a.f15788h;
                if (subscriptionStatus != null) {
                    musicStatus = null;
                } else {
                    musicStatus = null;
                }
                if (musicStatus == MusicStatus.ENABLED) {
                    gVar = g.SUCCESS;
                } else {
                    gVar = g.FAILED;
                }
                a.f15783c = false;
                return gVar;
            }
            return aVar2;
        } catch (p400tb.g e10) {
            a aVar5 = a.f15781a;
            com.apple.android.music.metrics.b.s(new BuyConfirmedEvent(BuyConfirmedEvent.Type.SUBSCRIPTION_PURCHASE, e10.f76212a));
            a aVar6 = a.f15781a;
            int i11 = e10.f76212a;
            aVar6.getClass();
            a.f15786f = i11;
            return g.FAILED;
        } catch (IOException unused) {
            a aVar7 = a.f15781a;
            return g.FAILED;
        } catch (t unused2) {
            a aVar8 = a.f15781a;
            return g.CANCELLED;
        } finally {
            a.f15783c = false;
        }
    }
}
