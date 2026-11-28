package com.apple.android.music.commerce.fragments;

import Qj.InterfaceC1833h;
import Qj.k0;
import android.util.Log;
import com.apple.android.music.model.subscription.MusicEnumsKt;
import com.apple.android.music.model.subscription.MusicStatus;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.commerce.fragments.OffersBaseFragment$listenToAppEvents$1", f = "OffersBaseFragment.kt", l = {127}, m = "invokeSuspend")
public final class C3380n extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f40256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC3382p f40257b;

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AbstractC3382p f40258a;

        /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C0486a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f40259a;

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
                f40259a = iArr;
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.n$a$b */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.commerce.fragments.OffersBaseFragment$listenToAppEvents$1$2", f = "OffersBaseFragment.kt", l = {134}, m = "emit")
        public static final class b extends p150gi.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public a f40260a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public /* synthetic */ Object f40261b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ a<T> f40262c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f40263d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(a<? super T> aVar, Continuation<? super b> continuation) {
                super(continuation);
                this.f40262c = aVar;
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                this.f40261b = obj;
                this.f40263d |= Integer.MIN_VALUE;
                return this.f40262c.emit(null, this);
            }
        }

        public a(AbstractC3382p abstractC3382p) {
            this.f40258a = abstractC3382p;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // Qj.InterfaceC1833h
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object emit(P9.a aVar, Continuation<? super Unit> continuation) {
            b bVar;
            if (continuation instanceof b) {
                bVar = (b) continuation;
                int i10 = bVar.f40263d;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    bVar.f40263d = i10 - Integer.MIN_VALUE;
                } else {
                    bVar = new b(this, continuation);
                }
            } else {
                bVar = new b(this, continuation);
            }
            Object obj = bVar.f40261b;
            p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
            int i11 = bVar.f40263d;
            if (i11 == 0) {
                p020ai.r.b(obj);
                int i12 = C0486a.f40259a[aVar.f15327a.ordinal()];
                AbstractC3382p abstractC3382p = this.f40258a;
                String str = abstractC3382p.f40268a;
                if (i12 != 1) {
                    if (i12 != 2) {
                        Nj.K.c(Log.w(str, "listenToAppEvents: unhandled event " + aVar.f15327a));
                    } else {
                        Object obj2 = aVar.f15328b;
                        kotlin.jvm.internal.l.e(obj2, "null cannot be cast to non-null type com.apple.android.music.notifications.SubscriptionStatusData");
                        P9.i iVar = (P9.i) obj2;
                        if (abstractC3382p.h1(iVar)) {
                            abstractC3382p.k1();
                        } else {
                            SubscriptionStatusMusic music = iVar.f15358c.getMusic();
                            if ((music != null ? MusicEnumsKt.toMusicStatus(music) : null) == MusicStatus.ENABLED) {
                                AbstractC3382p.d1(abstractC3382p, 3);
                            } else {
                                abstractC3382p.k1();
                            }
                        }
                    }
                } else if (A.b.g()) {
                    Qb.a aVar3 = Qb.a.f15781a;
                    bVar.f40260a = this;
                    bVar.f40263d = 1;
                    aVar3.getClass();
                    if (Qb.a.d(aVar3, true, bVar, 2) == aVar2) {
                        return aVar2;
                    }
                } else {
                    Nj.K.c(Log.d(str, " listenToAppEvents: not logged in"));
                }
                return Unit.f62964a;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = bVar.f40260a;
            p020ai.r.b(obj);
            this.f40258a.onSignInSuccessful();
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3380n(AbstractC3382p abstractC3382p, Continuation<? super C3380n> continuation) {
        super(2, continuation);
        this.f40257b = abstractC3382p;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3380n(this.f40257b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C3380n) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f40256a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            P9.f.f15333a.getClass();
            k0 k0Var = P9.f.f15342j;
            a aVar2 = new a(this.f40257b);
            this.f40256a = 1;
            Object objCollect = k0Var.f16132a.collect(new C3381o(aVar2), this);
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
