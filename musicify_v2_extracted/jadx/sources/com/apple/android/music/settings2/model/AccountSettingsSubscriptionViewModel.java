package com.apple.android.music.settings2.model;

import Nj.C1699g;
import Nj.G;
import P9.f;
import Qj.D;
import Qj.InterfaceC1833h;
import Qj.j0;
import Qj.k0;
import Qj.x0;
import Qj.y0;
import Qj.z0;
import Sa.C2127a;
import Sa.C2128b;
import Sa.C2129c;
import Sa.O;
import Sa.d0;
import Sa.e0;
import Sa.g0;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.storeapi.model.responses.subscription.Plan;
import com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.x;
import p150gi.e;
import p150gi.i;
import p202ja.a1;
import p202ja.e1;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\bJ\r\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0003J\u0015\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0017\u001a\u00020\u00062\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\u0004\b\u0017\u0010\u0018JC\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\t2\u001a\u0010\u001b\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0014\u0018\u00010\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001d\u001a\u00020\u0010¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020!0$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001c\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010#R\u001f\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040$8\u0006¢\u0006\f\n\u0004\b*\u0010&\u001a\u0004\b+\u0010(R\u0016\u0010,\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006."}, d2 = {"Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;", "Landroidx/lifecycle/b0;", "<init>", "()V", "Lcom/apple/android/music/settings2/model/c;", "change", "", "setPendingChange", "(Lcom/apple/android/music/settings2/model/c;)V", "LK7/a;", "offer", "LSa/O;", "toRenewalOptionUIItem", "(LK7/a;)LSa/O;", "onChangeHandled", "observeSubscriptionChanges", "", "isLoading", "setLoading", "(Z)V", "", "Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;", "subscriptions", "showSubscriptionList", "(Ljava/util/List;)V", "currentSubscription", "Lkotlin/Pair;", "offers", "cancellation", "showRenewalOptions", "showSubscriptionDetails", "(LK7/a;Lkotlin/Pair;LK7/a;Z)V", "LQj/j0;", "LSa/g0;", "_state", "LQj/j0;", "LQj/x0;", "state", "LQj/x0;", "getState", "()LQj/x0;", "_pendingChange", "pendingChange", "getPendingChange", "isObservingSubscriptionChanges", "Z", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AccountSettingsSubscriptionViewModel extends b0 {
    public static final int $stable = 8;
    private final j0<com.apple.android.music.settings2.model.c> _pendingChange;
    private final j0<g0> _state;
    private boolean isObservingSubscriptionChanges;
    private final x0<com.apple.android.music.settings2.model.c> pendingChange;
    private final x0<g0> state;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel$observeSubscriptionChanges$1", f = "AccountSettingsSubscriptionViewModel.kt", l = {94}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49586a;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0578a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ AccountSettingsSubscriptionViewModel f49588a;

            public C0578a(AccountSettingsSubscriptionViewModel accountSettingsSubscriptionViewModel) {
                this.f49588a = accountSettingsSubscriptionViewModel;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                this.f49588a._pendingChange.setValue(com.apple.android.music.settings2.model.c.b.f50003a);
                return Unit.f62964a;
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AccountSettingsSubscriptionViewModel.this.new a(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49586a;
            if (i10 == 0) {
                r.b(obj);
                a1.f60659a.getClass();
                D dP = Q0.p(new e1(a1.j().c(a1.f60653D, a1.f60654E)), 1);
                C0578a c0578a = new C0578a(AccountSettingsSubscriptionViewModel.this);
                this.f49586a = 1;
                Object objCollect = dP.collect(new C2127a(c0578a), this);
                if (objCollect != aVar) {
                    objCollect = Unit.f62964a;
                }
                if (objCollect == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel$observeSubscriptionChanges$2", f = "AccountSettingsSubscriptionViewModel.kt", l = {100}, m = "invokeSuspend")
    public static final class b extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49589a;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ AccountSettingsSubscriptionViewModel f49591a;

            public a(AccountSettingsSubscriptionViewModel accountSettingsSubscriptionViewModel) {
                this.f49591a = accountSettingsSubscriptionViewModel;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                this.f49591a.setPendingChange(new com.apple.android.music.settings2.model.c.C0603c((String) obj));
                return Unit.f62964a;
            }
        }

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AccountSettingsSubscriptionViewModel.this.new b(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49589a;
            if (i10 == 0) {
                r.b(obj);
                a1.f60659a.getClass();
                D dP = Q0.p(a1.j().c(a1.f60682z, ""), 1);
                a aVar2 = new a(AccountSettingsSubscriptionViewModel.this);
                this.f49589a = 1;
                if (dP.collect(aVar2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel$observeSubscriptionChanges$3", f = "AccountSettingsSubscriptionViewModel.kt", l = {112}, m = "invokeSuspend")
    public static final class c extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49592a;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ AccountSettingsSubscriptionViewModel f49594a;

            public a(AccountSettingsSubscriptionViewModel accountSettingsSubscriptionViewModel) {
                this.f49594a = accountSettingsSubscriptionViewModel;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                this.f49594a.setPendingChange(com.apple.android.music.settings2.model.c.a.f50002a);
                return Unit.f62964a;
            }
        }

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AccountSettingsSubscriptionViewModel.this.new c(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49592a;
            if (i10 == 0) {
                r.b(obj);
                f.f15333a.getClass();
                k0 k0Var = f.f15342j;
                a aVar2 = new a(AccountSettingsSubscriptionViewModel.this);
                this.f49592a = 1;
                Object objCollect = k0Var.f16132a.collect(new C2128b(new C2129c(aVar2)), this);
                if (objCollect != aVar) {
                    objCollect = Unit.f62964a;
                }
                if (objCollect != aVar) {
                    objCollect = Unit.f62964a;
                }
                if (objCollect == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    public AccountSettingsSubscriptionViewModel() {
        y0 y0VarA = z0.a(new g0((ArrayList) null, (d0) null, 7));
        this._state = y0VarA;
        this.state = Q0.f(y0VarA);
        y0 y0VarA2 = z0.a(null);
        this._pendingChange = y0VarA2;
        this.pendingChange = Q0.f(y0VarA2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setPendingChange(com.apple.android.music.settings2.model.c change) {
        com.apple.android.music.settings2.model.c value;
        com.apple.android.music.settings2.model.c cVar;
        j0<com.apple.android.music.settings2.model.c> j0Var = this._pendingChange;
        do {
            value = j0Var.getValue();
            cVar = value;
            if (!(cVar instanceof com.apple.android.music.settings2.model.c.b)) {
                cVar = change;
            }
        } while (!j0Var.compareAndSet(value, cVar));
    }

    private final O toRenewalOptionUIItem(K7.a offer) {
        String str = offer.f10702h;
        String str2 = offer.f10695a;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = str2;
        String str4 = offer.f10696b;
        String str5 = (str4 == null || str4.length() <= 0) ? null : str4;
        int i10 = offer.f10703i;
        Integer numValueOf = Integer.valueOf(i10);
        if (i10 == 0) {
            numValueOf = null;
        }
        return new O(str, str3, str5, numValueOf, offer.f10699e, offer.f10701g);
    }

    public final x0<com.apple.android.music.settings2.model.c> getPendingChange() {
        return this.pendingChange;
    }

    public final x0<g0> getState() {
        return this.state;
    }

    public final void observeSubscriptionChanges() {
        if (this.isObservingSubscriptionChanges) {
            return;
        }
        this.isObservingSubscriptionChanges = true;
        C1699g.c(c0.a(this), null, null, new a(null), 3);
        C1699g.c(c0.a(this), null, null, new b(null), 3);
        C1699g.c(c0.a(this), null, null, new c(null), 3);
    }

    public final void onChangeHandled(com.apple.android.music.settings2.model.c change) {
        com.apple.android.music.settings2.model.c value;
        com.apple.android.music.settings2.model.c cVar;
        l.g(change, "change");
        j0<com.apple.android.music.settings2.model.c> j0Var = this._pendingChange;
        do {
            value = j0Var.getValue();
            cVar = value;
            if (l.c(cVar, change)) {
                cVar = null;
            }
        } while (!j0Var.compareAndSet(value, cVar));
    }

    public final void setLoading(boolean isLoading) {
        g0 value;
        List<e0> subscriptions;
        d0 d0Var;
        j0<g0> j0Var = this._state;
        do {
            value = j0Var.getValue();
            g0 g0Var = value;
            subscriptions = g0Var.f19292b;
            d0Var = g0Var.f19293c;
            g0Var.getClass();
            l.g(subscriptions, "subscriptions");
        } while (!j0Var.compareAndSet(value, new g0(isLoading, subscriptions, d0Var)));
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0059  */
    public final void showSubscriptionDetails(K7.a currentSubscription, Pair<K7.a, ? extends List<K7.a>> offers, K7.a cancellation, boolean showRenewalOptions) {
        List list;
        ArrayList arrayList;
        List<K7.a> second;
        K7.a first;
        l.g(currentSubscription, "currentSubscription");
        j0<g0> j0Var = this._state;
        String str = currentSubscription.f10696b;
        String str2 = currentSubscription.f10698d;
        String str3 = currentSubscription.f10697c;
        String str4 = currentSubscription.f10700f;
        String str5 = currentSubscription.f10699e;
        String str6 = (!showRenewalOptions || offers == null || (first = offers.getFirst()) == null) ? null : first.f10695a;
        x xVar = x.f36258a;
        if (showRenewalOptions) {
            if (offers == null || (second = offers.getSecond()) == null) {
                arrayList = null;
            } else {
                List<K7.a> list2 = second;
                arrayList = new ArrayList(p042bi.p.A(list2, 10));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(toRenewalOptionUIItem((K7.a) it.next()));
                }
            }
            if (arrayList == null) {
                list = xVar;
            } else {
                list = arrayList;
            }
        } else {
            list = xVar;
        }
        j0Var.setValue(new g0((ArrayList) null, new d0(str, str2, str3, str4, str5, str6, list, cancellation != null ? cancellation.f10695a : null, ((cancellation != null ? cancellation.f10695a : null) != null || cancellation == null) ? null : cancellation.f10696b), 2));
    }

    public final void showSubscriptionList(List<SubscriptionDetail> subscriptions) {
        l.g(subscriptions, "subscriptions");
        j0<g0> j0Var = this._state;
        List<SubscriptionDetail> list = subscriptions;
        ArrayList arrayList = new ArrayList(p042bi.p.A(list, 10));
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                j0Var.setValue(new g0(arrayList, (d0) null, 4));
                return;
            }
            SubscriptionDetail subscriptionDetail = (SubscriptionDetail) it.next();
            String subscriptionId = subscriptionDetail.getSubscriptionId();
            Plan latestPlan = subscriptionDetail.getLatestPlan();
            String displayName = latestPlan != null ? latestPlan.getDisplayName() : null;
            if (displayName == null) {
                displayName = "";
            }
            arrayList.add(new e0(subscriptionId, displayName, subscriptionDetail.getServiceType()));
        }
    }
}
