package p031B9;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: B9.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.token.MediaApiTokenProviderImpl$clearTokens$2", m24904f = "MediaApiTokenProviderImpl.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C0271b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0277h f948a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0271b(C0277h c0277h, Continuation<? super C0271b> continuation) {
        super(2, continuation);
        this.f948a = c0277h;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C0271b(this.f948a, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C0271b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        C0277h c0277h = this.f948a;
        String str = c0277h.f963b;
        c0277h.f962a.mo27153g("");
        c0277h.f962a.mo27148b("musicAndroid", "");
        return Unit.f64582a;
    }
}
