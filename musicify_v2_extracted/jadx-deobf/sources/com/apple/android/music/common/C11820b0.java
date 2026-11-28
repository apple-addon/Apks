package com.apple.android.music.common;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p712ja.C19422c;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.common.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.common.MainActivity$showPrivacyIfNotAcknowledged$shownWhatsNew$1", m24904f = "MainActivity.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C11820b0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Boolean>, Object> {
    public C11820b0() {
        throw null;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C11820b0(2, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Boolean> continuation) {
        return ((C11820b0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        C19422c.f62311a.getClass();
        Boolean bool = (Boolean) C19422c.m25780f().m25679d(C19422c.f62343y, Boolean.FALSE);
        bool.getClass();
        return bool;
    }
}
