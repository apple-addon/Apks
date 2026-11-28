package com.apple.android.music.utils;

import ai.C8541r;
import com.apple.android.music.storeapi.model.Bag;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import lb.C20307b;
import p067D1.C0767v;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.utils.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.utils.AppUtil$setInternalCookie$1", m24904f = "AppUtil.kt", m24905l = {554}, m24906m = "invokeSuspend")
public final class C15571l extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Bag>, Object> {

    /* JADX INFO: renamed from: a */
    public int f52713a;

    public C15571l() {
        throw null;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C15571l(2, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Bag> continuation) {
        return ((C15571l) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws Exception {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f52713a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
        C15564i c15564i = C15564i.f52666a;
        C20307b c20307bM1394e = C0767v.m1394e();
        C20307b.a aVar = C20307b.a.IgnoresCache;
        this.f52713a = 1;
        Object objM26789b = C20307b.m26789b(c20307bM1394e, aVar, this, 2);
        return objM26789b == enumC18475a ? enumC18475a : objM26789b;
    }
}
