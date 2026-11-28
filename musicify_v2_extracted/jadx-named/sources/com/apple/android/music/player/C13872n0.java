package com.apple.android.music.player;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p582ce.C10309b;
import p582ce.C10312e;
import p582ce.C10317j;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.player.n0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaSessionManager$endCastSession$1", m24904f = "MediaSessionManager.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C13872n0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C13834m0 f48313a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f48314b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13872n0(C13834m0 c13834m0, boolean z10, Continuation<? super C13872n0> continuation) {
        super(2, continuation);
        this.f48313a = c13834m0;
        this.f48314b = z10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C13872n0(this.f48313a, this.f48314b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C13872n0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        C10317j c10317jM14783c;
        C10312e c10312eM14804c;
        C10309b c10309b;
        C10317j c10317jM14783c2;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        C13834m0 c13834m0 = this.f48313a;
        C10309b c10309b2 = c13834m0.f48264e;
        if (c10309b2 != null && (c10317jM14783c = c10309b2.m14783c()) != null && (c10312eM14804c = c10317jM14783c.m14804c()) != null && c10312eM14804c.m14800c() && (c10309b = c13834m0.f48264e) != null && (c10317jM14783c2 = c10309b.m14783c()) != null) {
            c10317jM14783c2.m14803b(this.f48314b);
        }
        return Unit.f64582a;
    }
}
