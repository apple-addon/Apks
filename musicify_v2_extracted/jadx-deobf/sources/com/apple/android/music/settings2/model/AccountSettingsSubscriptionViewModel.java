package com.apple.android.music.settings2.model;

import ai.C8541r;
import androidx.lifecycle.AbstractC9159b0;
import androidx.lifecycle.C9161c0;
import bi.C10077p;
import bi.C10085x;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.storeapi.model.responses.subscription.Plan;
import com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p220K7.C3242a;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p324P9.C4594f;
import p355Qj.C4828D;
import p355Qj.C4873k0;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4871j0;
import p355Qj.InterfaceC4899x0;
import p388Sa.C5778O;
import p388Sa.C5789a;
import p388Sa.C5791b;
import p388Sa.C5793c;
import p388Sa.C5796d0;
import p388Sa.C5798e0;
import p388Sa.C5802g0;
import p712ja.C19418a1;
import p712ja.C19430e1;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\bJ\r\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0003J\u0015\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0017\u001a\u00020\u00062\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\u0004\b\u0017\u0010\u0018JC\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\t2\u001a\u0010\u001b\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0014\u0018\u00010\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001d\u001a\u00020\u0010¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020!0$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001c\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010#R\u001f\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040$8\u0006¢\u0006\f\n\u0004\b*\u0010&\u001a\u0004\b+\u0010(R\u0016\u0010,\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006."}, m26487d2 = {"Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;", "Landroidx/lifecycle/b0;", "<init>", "()V", "Lcom/apple/android/music/settings2/model/c;", "change", "", "setPendingChange", "(Lcom/apple/android/music/settings2/model/c;)V", "LK7/a;", "offer", "LSa/O;", "toRenewalOptionUIItem", "(LK7/a;)LSa/O;", "onChangeHandled", "observeSubscriptionChanges", "", "isLoading", "setLoading", "(Z)V", "", "Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;", "subscriptions", "showSubscriptionList", "(Ljava/util/List;)V", "currentSubscription", "Lkotlin/Pair;", "offers", "cancellation", "showRenewalOptions", "showSubscriptionDetails", "(LK7/a;Lkotlin/Pair;LK7/a;Z)V", "LQj/j0;", "LSa/g0;", "_state", "LQj/j0;", "LQj/x0;", "state", "LQj/x0;", "getState", "()LQj/x0;", "_pendingChange", "pendingChange", "getPendingChange", "isObservingSubscriptionChanges", "Z", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AccountSettingsSubscriptionViewModel extends AbstractC9159b0 {
    public static final int $stable = 8;
    private final InterfaceC4871j0<InterfaceC15101c> _pendingChange;
    private final InterfaceC4871j0<C5802g0> _state;
    private boolean isObservingSubscriptionChanges;
    private final InterfaceC4899x0<InterfaceC15101c> pendingChange;
    private final InterfaceC4899x0<C5802g0> state;

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel$observeSubscriptionChanges$1", m24904f = "AccountSettingsSubscriptionViewModel.kt", m24905l = {94}, m24906m = "invokeSuspend")
    public static final class C14979a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f50957a;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel$a$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ AccountSettingsSubscriptionViewModel f50959a;

            public a(AccountSettingsSubscriptionViewModel accountSettingsSubscriptionViewModel) {
                this.f50959a = accountSettingsSubscriptionViewModel;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                this.f50959a._pendingChange.setValue(InterfaceC15101c.b.f51374a);
                return Unit.f64582a;
            }
        }

        public C14979a(Continuation<? super C14979a> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AccountSettingsSubscriptionViewModel.this.new C14979a(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14979a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f50957a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C19418a1.f62237a.getClass();
                C4828D c4828dM16686p = C12947Q0.m16686p(new C19430e1(C19418a1.m25769j().m25678c(C19418a1.f62231D, C19418a1.f62232E)), 1);
                a aVar = new a(AccountSettingsSubscriptionViewModel.this);
                this.f50957a = 1;
                Object objCollect = c4828dM16686p.collect(new C5789a(aVar), this);
                if (objCollect != enumC18475a) {
                    objCollect = Unit.f64582a;
                }
                if (objCollect == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel$observeSubscriptionChanges$2", m24904f = "AccountSettingsSubscriptionViewModel.kt", m24905l = {100}, m24906m = "invokeSuspend")
    public static final class C14980b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f50960a;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ AccountSettingsSubscriptionViewModel f50962a;

            public a(AccountSettingsSubscriptionViewModel accountSettingsSubscriptionViewModel) {
                this.f50962a = accountSettingsSubscriptionViewModel;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                this.f50962a.setPendingChange(new InterfaceC15101c.c((String) obj));
                return Unit.f64582a;
            }
        }

        public C14980b(Continuation<? super C14980b> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AccountSettingsSubscriptionViewModel.this.new C14980b(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14980b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f50960a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C19418a1.f62237a.getClass();
                C4828D c4828dM16686p = C12947Q0.m16686p(C19418a1.m25769j().m25678c(C19418a1.f62262z, ""), 1);
                a aVar = new a(AccountSettingsSubscriptionViewModel.this);
                this.f50960a = 1;
                if (c4828dM16686p.collect(aVar, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel$observeSubscriptionChanges$3", m24904f = "AccountSettingsSubscriptionViewModel.kt", m24905l = {112}, m24906m = "invokeSuspend")
    public static final class C14981c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f50963a;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ AccountSettingsSubscriptionViewModel f50965a;

            public a(AccountSettingsSubscriptionViewModel accountSettingsSubscriptionViewModel) {
                this.f50965a = accountSettingsSubscriptionViewModel;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                this.f50965a.setPendingChange(InterfaceC15101c.a.f51373a);
                return Unit.f64582a;
            }
        }

        public C14981c(Continuation<? super C14981c> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AccountSettingsSubscriptionViewModel.this.new C14981c(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14981c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f50963a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C4594f.f15522a.getClass();
                C4873k0 c4873k0 = C4594f.f15531j;
                a aVar = new a(AccountSettingsSubscriptionViewModel.this);
                this.f50963a = 1;
                Object objCollect = c4873k0.f16331a.collect(new C5791b(new C5793c(aVar)), this);
                if (objCollect != enumC18475a) {
                    objCollect = Unit.f64582a;
                }
                if (objCollect != enumC18475a) {
                    objCollect = Unit.f64582a;
                }
                if (objCollect == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    public AccountSettingsSubscriptionViewModel() {
        C4901y0 c4901y0M7132a = C4903z0.m7132a(new C5802g0((ArrayList) null, (C5796d0) null, 7));
        this._state = c4901y0M7132a;
        this.state = C12947Q0.m16676f(c4901y0M7132a);
        C4901y0 c4901y0M7132a2 = C4903z0.m7132a(null);
        this._pendingChange = c4901y0M7132a2;
        this.pendingChange = C12947Q0.m16676f(c4901y0M7132a2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setPendingChange(InterfaceC15101c change) {
        InterfaceC15101c value;
        InterfaceC15101c interfaceC15101c;
        InterfaceC4871j0<InterfaceC15101c> interfaceC4871j0 = this._pendingChange;
        do {
            value = interfaceC4871j0.getValue();
            interfaceC15101c = value;
            if (!(interfaceC15101c instanceof InterfaceC15101c.b)) {
                interfaceC15101c = change;
            }
        } while (!interfaceC4871j0.compareAndSet(value, interfaceC15101c));
    }

    private final C5778O toRenewalOptionUIItem(C3242a offer) {
        String str = offer.f10824h;
        String str2 = offer.f10817a;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = str2;
        String str4 = offer.f10818b;
        String str5 = (str4 == null || str4.length() <= 0) ? null : str4;
        int i10 = offer.f10825i;
        Integer numValueOf = Integer.valueOf(i10);
        if (i10 == 0) {
            numValueOf = null;
        }
        return new C5778O(str, str3, str5, numValueOf, offer.f10821e, offer.f10823g);
    }

    public final InterfaceC4899x0<InterfaceC15101c> getPendingChange() {
        return this.pendingChange;
    }

    public final InterfaceC4899x0<C5802g0> getState() {
        return this.state;
    }

    public final void observeSubscriptionChanges() {
        if (this.isObservingSubscriptionChanges) {
            return;
        }
        this.isObservingSubscriptionChanges = true;
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C14979a(null), 3);
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C14980b(null), 3);
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C14981c(null), 3);
    }

    public final void onChangeHandled(InterfaceC15101c change) {
        InterfaceC15101c value;
        InterfaceC15101c interfaceC15101c;
        C19981l.m26525g(change, "change");
        InterfaceC4871j0<InterfaceC15101c> interfaceC4871j0 = this._pendingChange;
        do {
            value = interfaceC4871j0.getValue();
            interfaceC15101c = value;
            if (C19981l.m26521c(interfaceC15101c, change)) {
                interfaceC15101c = null;
            }
        } while (!interfaceC4871j0.compareAndSet(value, interfaceC15101c));
    }

    public final void setLoading(boolean isLoading) {
        C5802g0 value;
        List<C5798e0> subscriptions;
        C5796d0 c5796d0;
        InterfaceC4871j0<C5802g0> interfaceC4871j0 = this._state;
        do {
            value = interfaceC4871j0.getValue();
            C5802g0 c5802g0 = value;
            subscriptions = c5802g0.f19539b;
            c5796d0 = c5802g0.f19540c;
            c5802g0.getClass();
            C19981l.m26525g(subscriptions, "subscriptions");
        } while (!interfaceC4871j0.compareAndSet(value, new C5802g0(isLoading, subscriptions, c5796d0)));
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0059  */
    public final void showSubscriptionDetails(C3242a currentSubscription, Pair<C3242a, ? extends List<C3242a>> offers, C3242a cancellation, boolean showRenewalOptions) {
        List list;
        ArrayList arrayList;
        List<C3242a> second;
        C3242a first;
        C19981l.m26525g(currentSubscription, "currentSubscription");
        InterfaceC4871j0<C5802g0> interfaceC4871j0 = this._state;
        String str = currentSubscription.f10818b;
        String str2 = currentSubscription.f10820d;
        String str3 = currentSubscription.f10819c;
        String str4 = currentSubscription.f10822f;
        String str5 = currentSubscription.f10821e;
        String str6 = (!showRenewalOptions || offers == null || (first = offers.getFirst()) == null) ? null : first.f10817a;
        C10085x c10085x = C10085x.f36819a;
        if (showRenewalOptions) {
            if (offers == null || (second = offers.getSecond()) == null) {
                arrayList = null;
            } else {
                List<C3242a> list2 = second;
                arrayList = new ArrayList(C10077p.m14397A(list2, 10));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(toRenewalOptionUIItem((C3242a) it.next()));
                }
            }
            if (arrayList == null) {
                list = c10085x;
            } else {
                list = arrayList;
            }
        } else {
            list = c10085x;
        }
        interfaceC4871j0.setValue(new C5802g0((ArrayList) null, new C5796d0(str, str2, str3, str4, str5, str6, list, cancellation != null ? cancellation.f10817a : null, ((cancellation != null ? cancellation.f10817a : null) != null || cancellation == null) ? null : cancellation.f10818b), 2));
    }

    public final void showSubscriptionList(List<SubscriptionDetail> subscriptions) {
        C19981l.m26525g(subscriptions, "subscriptions");
        InterfaceC4871j0<C5802g0> interfaceC4871j0 = this._state;
        List<SubscriptionDetail> list = subscriptions;
        ArrayList arrayList = new ArrayList(C10077p.m14397A(list, 10));
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                interfaceC4871j0.setValue(new C5802g0(arrayList, (C5796d0) null, 4));
                return;
            }
            SubscriptionDetail subscriptionDetail = (SubscriptionDetail) it.next();
            String subscriptionId = subscriptionDetail.getSubscriptionId();
            Plan latestPlan = subscriptionDetail.getLatestPlan();
            String displayName = latestPlan != null ? latestPlan.getDisplayName() : null;
            if (displayName == null) {
                displayName = "";
            }
            arrayList.add(new C5798e0(subscriptionId, displayName, subscriptionDetail.getServiceType()));
        }
    }
}
