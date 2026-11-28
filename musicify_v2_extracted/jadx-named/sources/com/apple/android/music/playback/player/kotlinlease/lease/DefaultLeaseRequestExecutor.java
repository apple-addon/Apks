package com.apple.android.music.playback.player.kotlinlease.lease;

import ai.C8541r;
import com.apple.android.music.foothill.javanative.FootHillPublic;
import com.apple.android.music.playback.util.PlayerConstants;
import com.apple.android.music.storeapi.model.responses.subscription.FairplaySubscriptionStatus;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import p067D1.C0767v;
import p149Gj.C1710a;
import p152H1.C1865a;
import p152H1.C1878n;
import p169Hj.C2035a;
import p169Hj.EnumC2037c;
import p284Nb.C3963d;
import p292Nj.C4073Q0;
import p292Nj.C4076S0;
import p292Nj.InterfaceC4052G;
import p365R8.C5043b;
import p803oi.InterfaceC21237p;
import p883tb.AbstractC23310c;
import p883tb.C23313f;
import p883tb.C23314g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0096@¢\u0006\u0002\u0010\fJ\b\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0096@¢\u0006\u0002\u0010\u0011¨\u0006\u0013"}, m26487d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/DefaultLeaseRequestExecutor;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutor;", "<init>", "()V", "execute", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;", PlayerConstants.KEY_ITEMID, "", "action", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;", "playbackQueryParams", "", "(Ljava/lang/Long;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stopSubscriptionLease", "", "getSubscriptionStatus", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class DefaultLeaseRequestExecutor implements LeaseRequestExecutor {
    private static final long SUBSCRIPTION_STATUS_TIMEOUT;
    private static final String TAG = "DefaultLeaseRequestExecutor";

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor$execute$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor", m24904f = "DefaultLeaseRequestExecutor.kt", m24905l = {44}, m24906m = "execute")
    public static final class C135051 extends AbstractC18775c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C135051(Continuation<? super C135051> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DefaultLeaseRequestExecutor.this.execute(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor$getSubscriptionStatus$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor", m24904f = "DefaultLeaseRequestExecutor.kt", m24905l = {103}, m24906m = "getSubscriptionStatus")
    public static final class C135061 extends AbstractC18775c {
        int label;
        /* synthetic */ Object result;

        public C135061(Continuation<? super C135061> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DefaultLeaseRequestExecutor.this.getSubscriptionStatus(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor$getSubscriptionStatus$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)I"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor$getSubscriptionStatus$2", m24904f = "DefaultLeaseRequestExecutor.kt", m24905l = {104}, m24906m = "invokeSuspend")
    public static final class C135072 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Integer>, Object> {
        int label;

        public C135072(Continuation<? super C135072> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C135072(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Integer> continuation) {
            return ((C135072) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Exception {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C0767v.m1394e();
                this.label = 1;
                obj = C3963d.m6055a(this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            FairplaySubscriptionStatus fairplaySubscriptionStatus = (FairplaySubscriptionStatus) obj;
            LeaseAssetRequestUtils.INSTANCE.importKeyBagIfPresent(new LeasePlaybackResponse(fairplaySubscriptionStatus.getSubKeyBag(), (String) null, 0.0d, (String) null, (Boolean) null, (List) null, (Double) null, (Integer) null, (StoreErrorCondition) null, (Integer) null, 1022, (C19976g) null));
            return fairplaySubscriptionStatus.getStatusCode();
        }
    }

    static {
        int i10 = C2035a.f6615d;
        SUBSCRIPTION_STATUS_TIMEOUT = C1710a.m2907u(10000, EnumC2037c.MILLISECONDS);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.apple.android.music.playback.player.kotlinlease.lease.LeaseRequestExecutor
    public Object execute(Long l, LeaseAction leaseAction, String str, Continuation<? super LeasePlaybackResponse> continuation) {
        C135051 c135051;
        LeaseAction leaseAction2 = leaseAction;
        if (continuation instanceof C135051) {
            c135051 = (C135051) continuation;
            int i10 = c135051.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c135051.label = i10 - Integer.MIN_VALUE;
            } else {
                c135051 = new C135051(continuation);
            }
        } else {
            c135051 = new C135051(continuation);
        }
        Object objM29616a = c135051.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c135051.label;
        boolean z10 = true;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM29616a);
                Objects.toString(leaseAction2);
                AbstractC23310c abstractC23310cCreateRequestOperation = LeaseAssetRequestUtils.INSTANCE.createRequestOperation(l, leaseAction2);
                c135051.L$0 = leaseAction2;
                c135051.label = 1;
                abstractC23310cCreateRequestOperation.getClass();
                objM29616a = AbstractC23310c.m29616a(abstractC23310cCreateRequestOperation, c135051);
                if (objM29616a == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                leaseAction2 = (LeaseAction) c135051.L$0;
                C8541r.m11034b(objM29616a);
            }
            C23313f c23313f = (C23313f) objM29616a;
            C1878n.m3126i(c23313f);
            LeasePlaybackResponse leasePlaybackResponse = LeasePlaybackResponseExtensionKt.toLeasePlaybackResponse(c23313f);
            if (leasePlaybackResponse == null) {
                return new LeasePlaybackResponse((String) null, (String) null, 0.0d, (String) null, (Boolean) null, (List) null, (Double) null, (Integer) null, new StoreErrorCondition(-2, ErrorCategory.STATUS, "Failed to parse lease response"), (Integer) null, 767, (C19976g) null);
            }
            if (leaseAction2 != LeaseAction.Renew) {
                z10 = false;
            }
            LeaseAssetRequestUtils.importSubKeyBagIfPresent(leasePlaybackResponse, z10);
            Integer failureType = leasePlaybackResponse.getFailureType();
            StoreErrorCondition storeErrorCondition = failureType != null ? new StoreErrorCondition(failureType.intValue(), ErrorCategory.STATUS, "") : null;
            return storeErrorCondition == null ? leasePlaybackResponse : LeasePlaybackResponse.copy$default(leasePlaybackResponse, null, null, 0.0d, null, null, null, null, null, storeErrorCondition, null, 767, null);
        } catch (C5043b e10) {
            e10.getMessage();
            return new LeasePlaybackResponse((String) null, (String) null, 0.0d, (String) null, (Boolean) null, (List) null, (Double) null, (Integer) null, new StoreErrorCondition(-3, ErrorCategory.FAIRPLAY, "statusCode: " + e10.f17175b + ", footHillError: " + e10.f17174a + ", message: " + e10.getMessage()), (Integer) null, 767, (C19976g) null);
        } catch (C23314g e11) {
            e11.getMessage();
            int i12 = e11.f77957a;
            return new LeasePlaybackResponse((String) null, (String) null, 0.0d, (String) null, (Boolean) null, (List) null, (Double) null, (Integer) null, new StoreErrorCondition(i12 == 0 ? -1 : -2, ErrorCategory.STATUS, "statusCode: " + i12 + ", message: " + e11.getMessage() + ", body: " + e11.f77959c), (Integer) null, 767, (C19976g) null);
        } catch (Exception e12) {
            e12.getMessage();
            String message = e12.getMessage();
            if (message == null) {
                message = "Unknown error";
            }
            return new LeasePlaybackResponse((String) null, (String) null, 0.0d, (String) null, (Boolean) null, (List) null, (Double) null, (Integer) null, new StoreErrorCondition(0, null, message, 2, null), (Integer) null, 767, (C19976g) null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.android.music.playback.player.kotlinlease.lease.LeaseRequestExecutor
    public Object getSubscriptionStatus(Continuation<? super Integer> continuation) {
        C135061 c135061;
        if (continuation instanceof C135061) {
            c135061 = (C135061) continuation;
            int i10 = c135061.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c135061.label = i10 - Integer.MIN_VALUE;
            } else {
                c135061 = new C135061(continuation);
            }
        } else {
            c135061 = new C135061(continuation);
        }
        Object objM6184c = c135061.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c135061.label;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM6184c);
                long j10 = SUBSCRIPTION_STATUS_TIMEOUT;
                C135072 c135072 = new C135072(null);
                c135061.label = 1;
                objM6184c = C4076S0.m6184c(j10, c135072, c135061);
                if (objM6184c == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(objM6184c);
            }
            return (Integer) objM6184c;
        } catch (C4073Q0 unused) {
            return null;
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    @Override // com.apple.android.music.playback.player.kotlinlease.lease.LeaseRequestExecutor
    public void stopSubscriptionLease() {
        C1865a.m3098n(FootHillPublic.INSTANCE.FairPlayStopSubscriptionLease(C0767v.m1394e().m26796h().f65953b.m16353h()));
    }
}
