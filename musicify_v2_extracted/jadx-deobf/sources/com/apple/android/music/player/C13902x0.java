package com.apple.android.music.player;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4054H;
import p292Nj.C4075S;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.player.x0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.player.MetadataEnrichmentApplicator$debounceWithEnrichmentRequest$1", m24904f = "MetadataEnrichmentApplicator.kt", m24905l = {C13449BR.heroBGColor}, m24906m = "invokeSuspend")
public final class C13902x0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f48439a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f48440b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C13647c f48441c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13902x0(C13647c c13647c, Continuation continuation) {
        super(2, continuation);
        this.f48441c = c13647c;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C13902x0 c13902x0 = new C13902x0(this.f48441c, continuation);
        c13902x0.f48440b = obj;
        return c13902x0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C13902x0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        InterfaceC4052G interfaceC4052G;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f48439a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4052G interfaceC4052G2 = (InterfaceC4052G) this.f48440b;
            long j10 = C13900w0.f48433b;
            this.f48440b = interfaceC4052G2;
            this.f48439a = 1;
            if (C4075S.m6179c(j10, this) == enumC18475a) {
                return enumC18475a;
            }
            interfaceC4052G = interfaceC4052G2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC4052G = (InterfaceC4052G) this.f48440b;
            C8541r.m11034b(obj);
        }
        if (C4054H.m6148g(interfaceC4052G)) {
            this.f48441c.invoke();
        }
        return Unit.f64582a;
    }
}
