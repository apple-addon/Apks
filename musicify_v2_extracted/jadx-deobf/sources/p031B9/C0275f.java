package p031B9;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: B9.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.token.MediaApiTokenProviderImpl$getUserTokenAsync$1", m24904f = "MediaApiTokenProviderImpl.kt", m24905l = {125}, m24906m = "invokeSuspend")
public final class C0275f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super String>, Object> {

    /* JADX INFO: renamed from: a */
    public int f958a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0277h f959b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0275f(C0277h c0277h, Continuation<? super C0275f> continuation) {
        super(2, continuation);
        this.f959b = c0277h;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C0275f(this.f959b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super String> continuation) {
        return ((C0275f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws Throwable {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f958a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
        this.f958a = 1;
        C0277h c0277h = this.f959b;
        Object objM6224f = C4101g.m6224f(c0277h.f964c, new C0274e(c0277h, null), this);
        return objM6224f == enumC18475a ? enumC18475a : objM6224f;
    }
}
