package p347Qb;

import ai.C8541r;
import com.apple.android.music.figarometrics.events.BuyConfirmedEvent;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.subscription.MusicEnumsKt;
import com.apple.android.music.model.subscription.MusicStatus;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.responses.PurchaseStatus;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatus;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.IOException;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p149Gj.C1731v;
import p161Hb.C1934v;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p883tb.C23314g;
import p931wb.C24669t;

/* JADX INFO: renamed from: Qb.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.subscription.SubscriptionCoordinator$initiateSubscriptionPurchase$2", m24904f = "SubscriptionCoordinator.kt", m24905l = {C13449BR.isExplanationVisible, C13449BR.isUsedInSwipingLists}, m24906m = "invokeSuspend")
public final class C4780d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super EnumC4783g>, Object> {

    /* JADX INFO: renamed from: a */
    public C4777a f16002a;

    /* JADX INFO: renamed from: b */
    public int f16003b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f16004c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4780d(String str, Continuation<? super C4780d> continuation) {
        super(2, continuation);
        this.f16004c = str;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C4780d(this.f16004c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super EnumC4783g> continuation) {
        return ((C4780d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:60:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ff A[Catch: all -> 0x0016, g -> 0x0019, IOException -> 0x0107, t -> 0x010e, Merged into TryCatch #2 {all -> 0x0016, g -> 0x0019, IOException -> 0x0107, t -> 0x010e, blocks: (B:7:0x0011, B:55:0x00df, B:57:0x00ef, B:59:0x00f5, B:61:0x00fb, B:63:0x00ff, B:64:0x0102, B:73:0x0115, B:67:0x0107, B:70:0x010e, B:15:0x0024, B:21:0x0049, B:23:0x0067, B:25:0x006d, B:27:0x0073, B:29:0x0087, B:32:0x008f, B:34:0x0095, B:37:0x009d, B:39:0x00a3, B:41:0x00a9, B:44:0x00b1, B:46:0x00b7, B:49:0x00be, B:51:0x00d3, B:50:0x00c9, B:18:0x0036), top: B:78:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0102 A[Catch: all -> 0x0016, g -> 0x0019, IOException -> 0x0107, t -> 0x010e, Merged into TryCatch #2 {all -> 0x0016, g -> 0x0019, IOException -> 0x0107, t -> 0x010e, blocks: (B:7:0x0011, B:55:0x00df, B:57:0x00ef, B:59:0x00f5, B:61:0x00fb, B:63:0x00ff, B:64:0x0102, B:73:0x0115, B:67:0x0107, B:70:0x010e, B:15:0x0024, B:21:0x0049, B:23:0x0067, B:25:0x006d, B:27:0x0073, B:29:0x0087, B:32:0x008f, B:34:0x0095, B:37:0x009d, B:39:0x00a3, B:41:0x00a9, B:44:0x00b1, B:46:0x00b7, B:49:0x00be, B:51:0x00d3, B:50:0x00c9, B:18:0x0036), top: B:78:0x0009 }, TRY_LEAVE] */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        C4777a c4777a;
        Long lM2968r;
        SubscriptionStatus subscriptionStatus;
        MusicStatus musicStatus;
        EnumC4783g enumC4783g;
        SubscriptionStatusMusic music;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f16003b;
        try {
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C4777a.f15979c = true;
                C4777a.f15977a.getClass();
                C4777a.f15983g = 0L;
                C4777a.f15982f = 0;
                C0767v.m1394e();
                String str = this.f16004c;
                this.f16003b = 1;
                obj = C1934v.m3225c(C1934v.m3223a(str), this);
                if (obj == enumC18475a) {
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                C8541r.m11034b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c4777a = this.f16002a;
                C8541r.m11034b(obj);
            }
            c4777a.getClass();
            C4777a.f15984h = (SubscriptionStatus) obj;
            C4777a.f15977a.getClass();
            subscriptionStatus = C4777a.f15984h;
            if (subscriptionStatus != null || (music = subscriptionStatus.getMusic()) == null) {
                musicStatus = null;
            } else {
                musicStatus = MusicEnumsKt.toMusicStatus(music);
            }
            if (musicStatus == MusicStatus.ENABLED) {
                enumC4783g = EnumC4783g.SUCCESS;
            } else {
                enumC4783g = EnumC4783g.FAILED;
            }
            C4777a.f15979c = false;
            return enumC4783g;
            PurchaseStatus purchaseStatus = (PurchaseStatus) obj;
            C4777a c4777a2 = C4777a.f15977a;
            purchaseStatus.getStatus();
            purchaseStatus.getFailureType();
            purchaseStatus.getCancelPurchaseBatch();
            purchaseStatus.getCustomerMessage();
            purchaseStatus.getErrorCode();
            purchaseStatus.getTriggerDownload();
            C4777a c4777a3 = C4777a.f15977a;
            String failureType = purchaseStatus.getFailureType();
            long jLongValue = (failureType == null || (lM2968r = C1731v.m2968r(failureType)) == null) ? 0L : lM2968r.longValue();
            c4777a3.getClass();
            C4777a.f15983g = jLongValue;
            purchaseStatus.getCustomerMessage();
            if (C19981l.m26521c(purchaseStatus.getCancelPurchaseBatch(), Boolean.TRUE)) {
                purchaseStatus.getCustomerMessage();
                EnumC4783g enumC4783g2 = EnumC4783g.CANCELLED;
                C4777a.f15979c = false;
                return enumC4783g2;
            }
            if (C4777a.f15983g != 0) {
                purchaseStatus.getCustomerMessage();
                EnumC4783g enumC4783g3 = EnumC4783g.FAILED;
                C4777a.f15979c = false;
                return enumC4783g3;
            }
            Integer status = purchaseStatus.getStatus();
            if (status != null && status.intValue() != 0) {
                purchaseStatus.getCustomerMessage();
                EnumC4783g enumC4783g4 = EnumC4783g.FAILED;
                C4777a.f15979c = false;
                return enumC4783g4;
            }
            Map<String, Object> metrics = purchaseStatus.getMetrics();
            if (metrics == null || metrics.isEmpty()) {
                EnumC13331b.m16920s(new BuyConfirmedEvent(BuyConfirmedEvent.Type.SUBSCRIPTION_PURCHASE, 0));
            } else {
                EnumC13331b.m16920s(new BuyConfirmedEvent(BuyConfirmedEvent.Type.SUBSCRIPTION_PURCHASE, metrics));
            }
            this.f16002a = c4777a3;
            this.f16003b = 2;
            obj = C4777a.m7049c(true, true, this);
            if (obj != enumC18475a) {
                c4777a = c4777a3;
                c4777a.getClass();
                C4777a.f15984h = (SubscriptionStatus) obj;
                C4777a.f15977a.getClass();
                subscriptionStatus = C4777a.f15984h;
                if (subscriptionStatus != null) {
                    musicStatus = null;
                } else {
                    musicStatus = null;
                }
                if (musicStatus == MusicStatus.ENABLED) {
                    enumC4783g = EnumC4783g.SUCCESS;
                } else {
                    enumC4783g = EnumC4783g.FAILED;
                }
                C4777a.f15979c = false;
                return enumC4783g;
            }
            return enumC18475a;
        } catch (C23314g e10) {
            C4777a c4777a4 = C4777a.f15977a;
            EnumC13331b.m16920s(new BuyConfirmedEvent(BuyConfirmedEvent.Type.SUBSCRIPTION_PURCHASE, e10.f77957a));
            C4777a c4777a5 = C4777a.f15977a;
            int i11 = e10.f77957a;
            c4777a5.getClass();
            C4777a.f15982f = i11;
            return EnumC4783g.FAILED;
        } catch (IOException unused) {
            C4777a c4777a6 = C4777a.f15977a;
            return EnumC4783g.FAILED;
        } catch (C24669t unused2) {
            C4777a c4777a7 = C4777a.f15977a;
            return EnumC4783g.CANCELLED;
        } finally {
            C4777a.f15979c = false;
        }
    }
}
