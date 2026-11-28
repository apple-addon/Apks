package com.apple.android.music.commerce.fragments;

import J3.C1344j;
import Nj.C1699g;
import Qj.InterfaceC1833h;
import Qj.k0;
import android.util.Log;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.commerce.jsinterface.ITunes;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatus;
import com.apple.android.music.utils.StoreListener;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.commerce.fragments.StorePageFragment$listenToAppEvents$1", f = "StorePageFragment.kt", l = {953}, m = "invokeSuspend")
public final class T extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f40165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ StorePageFragment f40166b;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.fragments.StorePageFragment$listenToAppEvents$1$1", f = "StorePageFragment.kt", l = {958}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40167a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f40168b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ StorePageFragment f40169c;

        /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.T$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0483a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ StorePageFragment f40170a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Nj.G f40171b;

            /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.T$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public /* synthetic */ class C0484a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f40172a;

                static {
                    int[] iArr = new int[com.apple.android.music.viewmodel.e.values().length];
                    try {
                        iArr[com.apple.android.music.viewmodel.e.ACCOUNT_CHANGE.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[com.apple.android.music.viewmodel.e.SUBSCRIPTION_STATUS_CHANGED.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    f40172a = iArr;
                }
            }

            /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.T$a$a$b */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "com.apple.android.music.commerce.fragments.StorePageFragment$listenToAppEvents$1$1$2", f = "StorePageFragment.kt", l = {966}, m = "emit")
            public static final class b extends p150gi.c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public C0483a f40173a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public /* synthetic */ Object f40174b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ C0483a<T> f40175c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public int f40176d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public b(C0483a<? super T> c0483a, Continuation<? super b> continuation) {
                    super(continuation);
                    this.f40175c = c0483a;
                }

                @Override // p150gi.a
                public final Object invokeSuspend(Object obj) {
                    this.f40174b = obj;
                    this.f40176d |= Integer.MIN_VALUE;
                    return this.f40175c.emit(null, this);
                }
            }

            public C0483a(StorePageFragment storePageFragment, Nj.G g10) {
                this.f40170a = storePageFragment;
                this.f40171b = g10;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // Qj.InterfaceC1833h
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(P9.a aVar, Continuation<? super Unit> continuation) {
                b bVar;
                if (continuation instanceof b) {
                    bVar = (b) continuation;
                    int i10 = bVar.f40176d;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        bVar.f40176d = i10 - Integer.MIN_VALUE;
                    } else {
                        bVar = new b(this, continuation);
                    }
                } else {
                    bVar = new b(this, continuation);
                }
                Object obj = bVar.f40174b;
                p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
                int i11 = bVar.f40176d;
                if (i11 == 0) {
                    p020ai.r.b(obj);
                    int i12 = C0484a.f40172a[aVar.f15327a.ordinal()];
                    StorePageFragment storePageFragment = this.f40170a;
                    if (i12 == 1) {
                        C1699g.c(E.a.g(storePageFragment), null, null, new V(2, null), 3);
                        storePageFragment.M1("javascript:Android.accountChanged()");
                        if (D1.v.e().a().isLoggedIn()) {
                            Qb.a aVar3 = Qb.a.f15781a;
                            bVar.f40173a = this;
                            bVar.f40176d = 1;
                            aVar3.getClass();
                            if (Qb.a.d(aVar3, true, bVar, 2) == aVar2) {
                                return aVar2;
                            }
                        } else {
                            Nj.K.c(Log.d("StorePageFragment", " listenToAppEvents: not logged in"));
                        }
                    } else if (i12 != 2) {
                        Nj.K.c(Log.e("StorePageFragment", "listenToAppEvents: unhandled event " + aVar.f15327a));
                    } else if (storePageFragment.A1().getWaitForLatestSubStatusToCloseBundle() != null) {
                        MutableLiveData<Boolean> mutableLiveData = StoreListener.f51181k;
                        if (mutableLiveData != null) {
                            mutableLiveData.setValue(Boolean.TRUE);
                        }
                        storePageFragment.r1(storePageFragment.A1().getWaitForLatestSubStatusToCloseBundle());
                        storePageFragment.A1().setWaitForLatestSubStatusToCloseBundle(null);
                    } else {
                        Object obj2 = aVar.f15328b;
                        P9.i iVar = obj2 instanceof P9.i ? (P9.i) obj2 : null;
                        if (iVar == null) {
                            return Unit.f62964a;
                        }
                        storePageFragment.A1().getSubscriptionCheckCallback();
                        String subscriptionCheckCallback = storePageFragment.A1().getSubscriptionCheckCallback();
                        SubscriptionStatus subscriptionStatus = iVar.f15358c;
                        if (subscriptionCheckCallback != null) {
                            storePageFragment.M1(C1344j.e("javascript:", storePageFragment.A1().getSubscriptionCheckCallback(), "( '", ITunes.getSubscriptionResponseWrapped(subscriptionStatus), "');"));
                        }
                        storePageFragment.isVisible();
                        storePageFragment.A1().getUrl();
                        Objects.toString(storePageFragment);
                        if (iVar.f15357b) {
                            storePageFragment.showLoader(false);
                            storePageFragment.P1(subscriptionStatus);
                        } else {
                            Nj.K.c(Log.d("StorePageFragment", "onEvent: no change in subscription status.. status = " + iVar.f15356a));
                        }
                    }
                    return Unit.f62964a;
                }
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = bVar.f40173a;
                p020ai.r.b(obj);
                this.f40170a.g1(null);
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(StorePageFragment storePageFragment, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f40169c = storePageFragment;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f40169c, continuation);
            aVar.f40168b = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f40167a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                Nj.G g10 = (Nj.G) this.f40168b;
                P9.f.f15333a.getClass();
                k0 k0Var = P9.f.f15342j;
                C0483a c0483a = new C0483a(this.f40169c, g10);
                this.f40167a = 1;
                Object objCollect = k0Var.f16132a.collect(new U(c0483a), this);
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
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T(StorePageFragment storePageFragment, Continuation<? super T> continuation) {
        super(2, continuation);
        this.f40166b = storePageFragment;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new T(this.f40166b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((T) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f40165a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            StorePageFragment storePageFragment = this.f40166b;
            androidx.lifecycle.C viewLifecycleOwner = storePageFragment.getViewLifecycleOwner();
            kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            AbstractC2922u.b bVar = AbstractC2922u.b.STARTED;
            a aVar2 = new a(storePageFragment, null);
            this.f40165a = 1;
            if (androidx.lifecycle.P.b(viewLifecycleOwner, bVar, aVar2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        return Unit.f62964a;
    }
}
