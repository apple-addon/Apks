package p930wa;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p282N8.C3932d;
import p292Nj.InterfaceC4052G;
import p368Rb.C5054I;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: wa.g0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.replayinapp.ReplayInAppScreenKt$mainContent$3$4$1", m24904f = "ReplayInAppScreen.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C24608g0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f83920a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f83921b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C3932d f83922c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24608g0(int i10, String str, C3932d c3932d, Continuation<? super C24608g0> continuation) {
        super(2, continuation);
        this.f83920a = i10;
        this.f83921b = str;
        this.f83922c = c3932d;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C24608g0(this.f83920a, this.f83921b, this.f83922c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C24608g0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        C5054I.m7347c("seeAll", this.f83920a, "shelf", 0, null, this.f83921b, null, null, false, null, this.f83922c, null, null, 7128);
        return Unit.f64582a;
    }
}
