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

/* JADX INFO: renamed from: wa.e0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.replayinapp.ReplayInAppScreenKt$mainContent$3$1$1", m24904f = "ReplayInAppScreen.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C24604e0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f83906a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f83907b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C3932d f83908c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24604e0(String str, String str2, C3932d c3932d, Continuation<? super C24604e0> continuation) {
        super(2, continuation);
        this.f83906a = str;
        this.f83907b = str2;
        this.f83908c = c3932d;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C24604e0(this.f83906a, this.f83907b, this.f83908c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C24604e0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        C5054I.m7347c(this.f83906a, 0, "PosterItem", 0, null, this.f83907b, null, null, false, null, this.f83908c, null, null, 7128);
        return Unit.f64582a;
    }
}
