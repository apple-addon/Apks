package com.apple.android.music.commerce.fragments;

import ai.C8541r;
import android.util.Log;
import com.apple.android.music.model.subscription.MusicEnumsKt;
import com.apple.android.music.model.subscription.MusicStatus;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic;
import com.apple.android.music.viewmodel.EnumC15618e;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p292Nj.C4060K;
import p292Nj.InterfaceC4052G;
import p324P9.C4589a;
import p324P9.C4594f;
import p324P9.C4597i;
import p347Qb.C4777a;
import p355Qj.C4873k0;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.commerce.fragments.OffersBaseFragment$listenToAppEvents$1", m24904f = "OffersBaseFragment.kt", m24905l = {127}, m24906m = "invokeSuspend")
public final class C11392n extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f41439a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC11394p f41440b;

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC11394p f41441a;

        /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C26151a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f41442a;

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
                f41442a = iArr;
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.n$a$b */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.fragments.OffersBaseFragment$listenToAppEvents$1$2", m24904f = "OffersBaseFragment.kt", m24905l = {134}, m24906m = "emit")
        public static final class b extends AbstractC18775c {

            /* JADX INFO: renamed from: a */
            public a f41443a;

            /* JADX INFO: renamed from: b */
            public /* synthetic */ Object f41444b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ a<T> f41445c;

            /* JADX INFO: renamed from: d */
            public int f41446d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(a<? super T> aVar, Continuation<? super b> continuation) {
                super(continuation);
                this.f41445c = aVar;
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                this.f41444b = obj;
                this.f41446d |= Integer.MIN_VALUE;
                return this.f41445c.emit(null, this);
            }
        }

        public a(AbstractC11394p abstractC11394p) {
            this.f41441a = abstractC11394p;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p355Qj.InterfaceC4866h
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object emit(C4589a c4589a, Continuation<? super Unit> continuation) {
            b bVar;
            if (continuation instanceof b) {
                bVar = (b) continuation;
                int i10 = bVar.f41446d;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    bVar.f41446d = i10 - Integer.MIN_VALUE;
                } else {
                    bVar = new b(this, continuation);
                }
            } else {
                bVar = new b(this, continuation);
            }
            Object obj = bVar.f41444b;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = bVar.f41446d;
            if (i11 == 0) {
                C8541r.m11034b(obj);
                int i12 = C26151a.f41442a[c4589a.f15516a.ordinal()];
                AbstractC11394p abstractC11394p = this.f41441a;
                String str = abstractC11394p.f41451a;
                if (i12 != 1) {
                    if (i12 != 2) {
                        C4060K.m6151c(Log.w(str, "listenToAppEvents: unhandled event " + c4589a.f15516a));
                    } else {
                        Object obj2 = c4589a.f15517b;
                        C19981l.m26523e(obj2, "null cannot be cast to non-null type com.apple.android.music.notifications.SubscriptionStatusData");
                        C4597i c4597i = (C4597i) obj2;
                        if (abstractC11394p.mo15684h1(c4597i)) {
                            abstractC11394p.mo15685k1();
                        } else {
                            SubscriptionStatusMusic music = c4597i.f15548c.getMusic();
                            if ((music != null ? MusicEnumsKt.toMusicStatus(music) : null) == MusicStatus.ENABLED) {
                                AbstractC11394p.m15728d1(abstractC11394p, 3);
                            } else {
                                abstractC11394p.mo15685k1();
                            }
                        }
                    }
                } else if (C0001b.m7g()) {
                    C4777a c4777a = C4777a.f15977a;
                    bVar.f41443a = this;
                    bVar.f41446d = 1;
                    c4777a.getClass();
                    if (C4777a.m7050d(c4777a, true, bVar, 2) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    C4060K.m6151c(Log.d(str, " listenToAppEvents: not logged in"));
                }
                return Unit.f64582a;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = bVar.f41443a;
            C8541r.m11034b(obj);
            this.f41441a.onSignInSuccessful();
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11392n(AbstractC11394p abstractC11394p, Continuation<? super C11392n> continuation) {
        super(2, continuation);
        this.f41440b = abstractC11394p;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C11392n(this.f41440b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C11392n) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f41439a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C4594f.f15522a.getClass();
            C4873k0 c4873k0 = C4594f.f15531j;
            a aVar = new a(this.f41440b);
            this.f41439a = 1;
            Object objCollect = c4873k0.f16331a.collect(new C11393o(aVar), this);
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
