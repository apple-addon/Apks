package com.apple.android.music.player;

import ai.C8541r;
import android.os.Bundle;
import com.apple.android.music.playback.MediaSessionConstants;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p196J4.AbstractServiceC2541A1;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.player.k0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaSessionManager$CastSessionManagerListener$onSessionStarted$1", m24904f = "MediaSessionManager.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C13830k0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C13834m0 f48247a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f48248b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13830k0(C13834m0 c13834m0, String str, Continuation<? super C13830k0> continuation) {
        super(2, continuation);
        this.f48247a = c13834m0;
        this.f48248b = str;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C13830k0(this.f48247a, this.f48248b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C13830k0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        Bundle bundle;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        AbstractServiceC2541A1.b bVar = this.f48247a.f48261b;
        if (bVar != null) {
            if (bVar == null || (bundle = bVar.f9044a.f8167D) == null) {
                bundle = new Bundle();
            }
            bundle.putString(MediaSessionConstants.EXTRA_CONNECTED_CAST, this.f48248b);
            bVar.m4592e(bundle);
        }
        return Unit.f64582a;
    }
}
