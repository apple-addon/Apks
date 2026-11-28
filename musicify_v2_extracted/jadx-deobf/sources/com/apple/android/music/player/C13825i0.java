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

/* JADX INFO: renamed from: com.apple.android.music.player.i0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaSessionManager$CastSessionManagerListener$onSessionEnded$1", m24904f = "MediaSessionManager.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C13825i0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C13834m0 f48228a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C13834m0.a f48229b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13825i0(C13834m0.a aVar, C13834m0 c13834m0, Continuation continuation) {
        super(2, continuation);
        this.f48228a = c13834m0;
        this.f48229b = aVar;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C13825i0(this.f48229b, this.f48228a, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C13825i0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        Bundle bundle;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        Bundle bundle2 = new Bundle();
        C13834m0 c13834m0 = this.f48228a;
        AbstractServiceC2541A1.b bVar = c13834m0.f48261b;
        if (bVar != null && (bundle = bVar.f9044a.f8167D) != null) {
            bundle2.putAll(bundle);
        }
        bundle2.remove(MediaSessionConstants.EXTRA_CONNECTED_CAST);
        AbstractServiceC2541A1.b bVar2 = c13834m0.f48261b;
        if (bVar2 != null) {
            bVar2.m4592e(bundle2);
        }
        C13834m0.m17465i(c13834m0, !this.f48229b.f48287b);
        return Unit.f64582a;
    }
}
