package com.apple.android.music.navigation.deeplink;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4125s;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.navigation.deeplink.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.navigation.deeplink.SdkAuthHandler$awaitPendingResult$2", m24904f = "SdkAuthHandler.kt", m24905l = {102}, m24906m = "invokeSuspend")
public final class C13385C extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super C13386D>, Object> {

    /* JADX INFO: renamed from: a */
    public int f46817a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4125s f46818b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13385C(C4125s c4125s, Continuation continuation) {
        super(2, continuation);
        this.f46818b = c4125s;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C13385C(this.f46818b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super C13386D> continuation) {
        return ((C13385C) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws Throwable {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f46817a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
        this.f46817a = 1;
        Object objM6278O = this.f46818b.m6278O(this);
        return objM6278O == enumC18475a ? enumC18475a : objM6278O;
    }
}
