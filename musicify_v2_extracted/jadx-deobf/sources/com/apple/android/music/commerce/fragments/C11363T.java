package com.apple.android.music.commerce.fragments;

import ai.C8541r;
import android.util.Log;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9146P;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.commerce.jsinterface.ITunes;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatus;
import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.viewmodel.EnumC15618e;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p087E.C0911a;
import p195J3.C2505j;
import p292Nj.C4060K;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p324P9.C4589a;
import p324P9.C4594f;
import p324P9.C4597i;
import p347Qb.C4777a;
import p355Qj.C4873k0;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.commerce.fragments.StorePageFragment$listenToAppEvents$1", m24904f = "StorePageFragment.kt", m24905l = {953}, m24906m = "invokeSuspend")
public final class C11363T extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f41347a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ StorePageFragment f41348b;

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.T$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.fragments.StorePageFragment$listenToAppEvents$1$1", m24904f = "StorePageFragment.kt", m24905l = {958}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f41349a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f41350b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ StorePageFragment f41351c;

        /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.T$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26149a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ StorePageFragment f41352a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ InterfaceC4052G f41353b;

            /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.T$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public /* synthetic */ class C26150a {

                /* JADX INFO: renamed from: a */
                public static final /* synthetic */ int[] f41354a;

                static {
                    int[] iArr = new int[EnumC15618e.values().length];
                    try {
                        iArr[EnumC15618e.ACCOUNT_CHANGE.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[EnumC15618e.SUBSCRIPTION_STATUS_CHANGED.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    f41354a = iArr;
                }
            }

            /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.T$a$a$b */
            /* JADX INFO: compiled from: MusicApp */
            @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.fragments.StorePageFragment$listenToAppEvents$1$1$2", m24904f = "StorePageFragment.kt", m24905l = {966}, m24906m = "emit")
            public static final class b extends AbstractC18775c {

                /* JADX INFO: renamed from: a */
                public C26149a f41355a;

                /* JADX INFO: renamed from: b */
                public /* synthetic */ Object f41356b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ C26149a<T> f41357c;

                /* JADX INFO: renamed from: d */
                public int f41358d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public b(C26149a<? super T> c26149a, Continuation<? super b> continuation) {
                    super(continuation);
                    this.f41357c = c26149a;
                }

                @Override // gi.AbstractC18773a
                public final Object invokeSuspend(Object obj) {
                    this.f41356b = obj;
                    this.f41358d |= Integer.MIN_VALUE;
                    return this.f41357c.emit(null, this);
                }
            }

            public C26149a(StorePageFragment storePageFragment, InterfaceC4052G interfaceC4052G) {
                this.f41352a = storePageFragment;
                this.f41353b = interfaceC4052G;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // p355Qj.InterfaceC4866h
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(C4589a c4589a, Continuation<? super Unit> continuation) {
                b bVar;
                if (continuation instanceof b) {
                    bVar = (b) continuation;
                    int i10 = bVar.f41358d;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        bVar.f41358d = i10 - Integer.MIN_VALUE;
                    } else {
                        bVar = new b(this, continuation);
                    }
                } else {
                    bVar = new b(this, continuation);
                }
                Object obj = bVar.f41356b;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i11 = bVar.f41358d;
                if (i11 == 0) {
                    C8541r.m11034b(obj);
                    int i12 = C26150a.f41354a[c4589a.f15516a.ordinal()];
                    StorePageFragment storePageFragment = this.f41352a;
                    if (i12 == 1) {
                        C4101g.m6221c(C0911a.m1575g(storePageFragment), null, null, new C11365V(2, null), 3);
                        storePageFragment.m15707M1("javascript:Android.accountChanged()");
                        if (C0767v.m1394e().m26791a().isLoggedIn()) {
                            C4777a c4777a = C4777a.f15977a;
                            bVar.f41355a = this;
                            bVar.f41358d = 1;
                            c4777a.getClass();
                            if (C4777a.m7050d(c4777a, true, bVar, 2) == enumC18475a) {
                                return enumC18475a;
                            }
                        } else {
                            C4060K.m6151c(Log.d("StorePageFragment", " listenToAppEvents: not logged in"));
                        }
                    } else if (i12 != 2) {
                        C4060K.m6151c(Log.e("StorePageFragment", "listenToAppEvents: unhandled event " + c4589a.f15516a));
                    } else if (storePageFragment.mo15664A1().getWaitForLatestSubStatusToCloseBundle() != null) {
                        MutableLiveData<Boolean> mutableLiveData = StoreListener.f52561k;
                        if (mutableLiveData != null) {
                            mutableLiveData.setValue(Boolean.TRUE);
                        }
                        storePageFragment.m15714r1(storePageFragment.mo15664A1().getWaitForLatestSubStatusToCloseBundle());
                        storePageFragment.mo15664A1().setWaitForLatestSubStatusToCloseBundle(null);
                    } else {
                        Object obj2 = c4589a.f15517b;
                        C4597i c4597i = obj2 instanceof C4597i ? (C4597i) obj2 : null;
                        if (c4597i == null) {
                            return Unit.f64582a;
                        }
                        storePageFragment.mo15664A1().getSubscriptionCheckCallback();
                        String subscriptionCheckCallback = storePageFragment.mo15664A1().getSubscriptionCheckCallback();
                        SubscriptionStatus subscriptionStatus = c4597i.f15548c;
                        if (subscriptionCheckCallback != null) {
                            storePageFragment.m15707M1(C2505j.m3999e("javascript:", storePageFragment.mo15664A1().getSubscriptionCheckCallback(), "( '", ITunes.getSubscriptionResponseWrapped(subscriptionStatus), "');"));
                        }
                        storePageFragment.isVisible();
                        storePageFragment.mo15664A1().getUrl();
                        Objects.toString(storePageFragment);
                        if (c4597i.f15547b) {
                            storePageFragment.showLoader(false);
                            storePageFragment.m15710P1(subscriptionStatus);
                        } else {
                            C4060K.m6151c(Log.d("StorePageFragment", "onEvent: no change in subscription status.. status = " + c4597i.f15546a));
                        }
                    }
                    return Unit.f64582a;
                }
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = bVar.f41355a;
                C8541r.m11034b(obj);
                this.f41352a.mo15670g1(null);
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(StorePageFragment storePageFragment, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f41351c = storePageFragment;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f41351c, continuation);
            aVar.f41350b = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f41349a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f41350b;
                C4594f.f15522a.getClass();
                C4873k0 c4873k0 = C4594f.f15531j;
                C26149a c26149a = new C26149a(this.f41351c, interfaceC4052G);
                this.f41349a = 1;
                Object objCollect = c4873k0.f16331a.collect(new C11364U(c26149a), this);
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11363T(StorePageFragment storePageFragment, Continuation<? super C11363T> continuation) {
        super(2, continuation);
        this.f41348b = storePageFragment;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C11363T(this.f41348b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C11363T) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f41347a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            StorePageFragment storePageFragment = this.f41348b;
            InterfaceC9131C viewLifecycleOwner = storePageFragment.getViewLifecycleOwner();
            C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            AbstractC9187u.b bVar = AbstractC9187u.b.STARTED;
            a aVar = new a(storePageFragment, null);
            this.f41347a = 1;
            if (C9146P.m12787b(viewLifecycleOwner, bVar, aVar, this) == enumC18475a) {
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
