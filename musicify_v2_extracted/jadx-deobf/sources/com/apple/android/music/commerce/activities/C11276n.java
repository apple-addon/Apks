package com.apple.android.music.commerce.activities;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatus;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p298O4.C4391x;
import p347Qb.C4777a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.commerce.activities.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.commerce.activities.StoreBaseActivityKt$forceSubscriptionStatus$1", m24904f = "StoreBaseActivityKt.kt", m24905l = {C13449BR.isUsedInSwipingLists}, m24906m = "invokeSuspend")
public final class C11276n extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f41192a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4391x f41193b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11276n(C4391x c4391x, Continuation continuation) {
        super(2, continuation);
        this.f41193b = c4391x;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C11276n(this.f41193b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C11276n) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f41192a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C4777a c4777a = C4777a.f15977a;
            this.f41192a = 1;
            c4777a.getClass();
            obj = C4777a.m7050d(c4777a, true, this, 2);
            if (obj == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        SubscriptionStatus subscriptionStatus = (SubscriptionStatus) obj;
        if (subscriptionStatus != null) {
            this.f41193b.invoke(subscriptionStatus);
        }
        return Unit.f64582a;
    }
}
