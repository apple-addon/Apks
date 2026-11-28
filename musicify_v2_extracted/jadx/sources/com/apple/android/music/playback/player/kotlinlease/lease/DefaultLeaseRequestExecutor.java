package com.apple.android.music.playback.player.kotlinlease.lease;

import D1.v;
import Gj.C1149a;
import H1.n;
import Nb.d;
import Nj.G;
import Nj.Q0;
import Nj.S0;
import com.apple.android.music.foothill.javanative.FootHillPublic;
import com.apple.android.music.playback.util.PlayerConstants;
import com.apple.android.music.storeapi.model.responses.subscription.FairplaySubscriptionStatus;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import p020ai.r;
import p150gi.c;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p400tb.f;
import p400tb.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0096@¢\u0006\u0002\u0010\fJ\b\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0096@¢\u0006\u0002\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/DefaultLeaseRequestExecutor;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutor;", "<init>", "()V", "execute", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;", PlayerConstants.KEY_ITEMID, "", "action", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;", "playbackQueryParams", "", "(Ljava/lang/Long;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stopSubscriptionLease", "", "getSubscriptionStatus", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DefaultLeaseRequestExecutor implements LeaseRequestExecutor {
    private static final long SUBSCRIPTION_STATUS_TIMEOUT;
    private static final String TAG = "DefaultLeaseRequestExecutor";

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor", f = "DefaultLeaseRequestExecutor.kt", l = {44}, m = "execute")
    public static final class AnonymousClass1 extends c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DefaultLeaseRequestExecutor.this.execute(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor$getSubscriptionStatus$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor", f = "DefaultLeaseRequestExecutor.kt", l = {103}, m = "getSubscriptionStatus")
    public static final class C38561 extends c {
        int label;
        /* synthetic */ Object result;

        public C38561(Continuation<? super C38561> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DefaultLeaseRequestExecutor.this.getSubscriptionStatus(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor$getSubscriptionStatus$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)I"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.playback.player.kotlinlease.lease.DefaultLeaseRequestExecutor$getSubscriptionStatus$2", f = "DefaultLeaseRequestExecutor.kt", l = {104}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends i implements p<G, Continuation<? super Integer>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Integer> continuation) {
            return ((AnonymousClass2) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Exception {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                r.b(obj);
                v.e();
                this.label = 1;
                obj = d.a(this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            FairplaySubscriptionStatus fairplaySubscriptionStatus = (FairplaySubscriptionStatus) obj;
            LeaseAssetRequestUtils.INSTANCE.importKeyBagIfPresent(new LeasePlaybackResponse(fairplaySubscriptionStatus.getSubKeyBag(), (String) null, 0.0d, (String) null, (Boolean) null, (List) null, (Double) null, (Integer) null, (StoreErrorCondition) null, (Integer) null, 1022, (C5263g) null));
            return fairplaySubscriptionStatus.getStatusCode();
        }
    }

    static {
        int i10 = Hj.a.f6551d;
        SUBSCRIPTION_STATUS_TIMEOUT = C1149a.u(10000, Hj.c.MILLISECONDS);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.apple.android.music.playback.player.kotlinlease.lease.LeaseRequestExecutor
    public Object execute(Long l, LeaseAction leaseAction, String str, Continuation<? super LeasePlaybackResponse> continuation) {
        AnonymousClass1 anonymousClass1;
        LeaseAction leaseAction2 = leaseAction;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objA = anonymousClass1.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = anonymousClass1.label;
        boolean z10 = true;
        try {
            if (i11 == 0) {
                r.b(objA);
                Objects.toString(leaseAction2);
                p400tb.c cVarCreateRequestOperation = LeaseAssetRequestUtils.INSTANCE.createRequestOperation(l, leaseAction2);
                anonymousClass1.L$0 = leaseAction2;
                anonymousClass1.label = 1;
                cVarCreateRequestOperation.getClass();
                objA = p400tb.c.a(cVarCreateRequestOperation, anonymousClass1);
                if (objA == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                leaseAction2 = (LeaseAction) anonymousClass1.L$0;
                r.b(objA);
            }
            f fVar = (f) objA;
            n.i(fVar);
            LeasePlaybackResponse leasePlaybackResponse = LeasePlaybackResponseExtensionKt.toLeasePlaybackResponse(fVar);
            if (leasePlaybackResponse == null) {
                return new LeasePlaybackResponse((String) null, (String) null, 0.0d, (String) null, (Boolean) null, (List) null, (Double) null, (Integer) null, new StoreErrorCondition(-2, ErrorCategory.STATUS, "Failed to parse lease response"), (Integer) null, 767, (C5263g) null);
            }
            if (leaseAction2 != LeaseAction.Renew) {
                z10 = false;
            }
            LeaseAssetRequestUtils.importSubKeyBagIfPresent(leasePlaybackResponse, z10);
            Integer failureType = leasePlaybackResponse.getFailureType();
            StoreErrorCondition storeErrorCondition = failureType != null ? new StoreErrorCondition(failureType.intValue(), ErrorCategory.STATUS, "") : null;
            return storeErrorCondition == null ? leasePlaybackResponse : LeasePlaybackResponse.copy$default(leasePlaybackResponse, null, null, 0.0d, null, null, null, null, null, storeErrorCondition, null, 767, null);
        } catch (R8.b e10) {
            e10.getMessage();
            return new LeasePlaybackResponse((String) null, (String) null, 0.0d, (String) null, (Boolean) null, (List) null, (Double) null, (Integer) null, new StoreErrorCondition(-3, ErrorCategory.FAIRPLAY, "statusCode: " + e10.f16959b + ", footHillError: " + e10.f16958a + ", message: " + e10.getMessage()), (Integer) null, 767, (C5263g) null);
        } catch (g e11) {
            e11.getMessage();
            int i12 = e11.f76212a;
            return new LeasePlaybackResponse((String) null, (String) null, 0.0d, (String) null, (Boolean) null, (List) null, (Double) null, (Integer) null, new StoreErrorCondition(i12 == 0 ? -1 : -2, ErrorCategory.STATUS, "statusCode: " + i12 + ", message: " + e11.getMessage() + ", body: " + e11.f76214c), (Integer) null, 767, (C5263g) null);
        } catch (Exception e12) {
            e12.getMessage();
            String message = e12.getMessage();
            if (message == null) {
                message = "Unknown error";
            }
            return new LeasePlaybackResponse((String) null, (String) null, 0.0d, (String) null, (Boolean) null, (List) null, (Double) null, (Integer) null, new StoreErrorCondition(0, null, message, 2, null), (Integer) null, 767, (C5263g) null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.android.music.playback.player.kotlinlease.lease.LeaseRequestExecutor
    public Object getSubscriptionStatus(Continuation<? super Integer> continuation) {
        C38561 c38561;
        if (continuation instanceof C38561) {
            c38561 = (C38561) continuation;
            int i10 = c38561.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c38561.label = i10 - Integer.MIN_VALUE;
            } else {
                c38561 = new C38561(continuation);
            }
        } else {
            c38561 = new C38561(continuation);
        }
        Object objC = c38561.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c38561.label;
        try {
            if (i11 == 0) {
                r.b(objC);
                long j10 = SUBSCRIPTION_STATUS_TIMEOUT;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(null);
                c38561.label = 1;
                objC = S0.c(j10, anonymousClass2, c38561);
                if (objC == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(objC);
            }
            return (Integer) objC;
        } catch (Q0 unused) {
            return null;
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    @Override // com.apple.android.music.playback.player.kotlinlease.lease.LeaseRequestExecutor
    public void stopSubscriptionLease() {
        H1.a.n(FootHillPublic.INSTANCE.FairPlayStopSubscriptionLease(v.e().h().f64311b.h()));
    }
}
