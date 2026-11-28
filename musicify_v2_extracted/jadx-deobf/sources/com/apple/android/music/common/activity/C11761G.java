package com.apple.android.music.common.activity;

import ai.C8531h;
import ai.C8541r;
import com.apple.android.music.common.C11954v0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4054H;
import p292Nj.InterfaceC4052G;
import p355Qj.C4873k0;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.common.activity.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.common.activity.FavoritingListenerHelper$Companion$startListeningFavoriteUpdateEvents$1", m24904f = "FavoritingListenerHelper.kt", m24905l = {30}, m24906m = "invokeSuspend")
public final class C11761G extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f42410a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f42411b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21233l<C11954v0, Unit> f42412c;

    /* JADX INFO: renamed from: com.apple.android.music.common.activity.G$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC4052G f42413a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC21233l<C11954v0, Unit> f42414b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC4052G interfaceC4052G, InterfaceC21233l<? super C11954v0, Unit> interfaceC21233l) {
            this.f42413a = interfaceC4052G;
            this.f42414b = interfaceC21233l;
        }

        @Override // p355Qj.InterfaceC4866h
        public final Object emit(Object obj, Continuation continuation) {
            C11954v0 c11954v0 = (C11954v0) obj;
            String str = c11954v0.f42984a;
            if (C4054H.m6148g(this.f42413a)) {
                this.f42414b.invoke(c11954v0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C11761G(InterfaceC21233l<? super C11954v0, Unit> interfaceC21233l, Continuation<? super C11761G> continuation) {
        super(2, continuation);
        this.f42412c = interfaceC21233l;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C11761G c11761g = new C11761G(this.f42412c, continuation);
        c11761g.f42411b = obj;
        return c11761g;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C11761G) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f42410a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f42411b;
            C4873k0 c4873k0 = C11760F.f42404a;
            if (c4873k0 == null) {
                return Unit.f64582a;
            }
            a aVar = new a(interfaceC4052G, this.f42412c);
            this.f42410a = 1;
            if (c4873k0.f16331a.collect(aVar, this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        throw new C8531h();
    }
}
