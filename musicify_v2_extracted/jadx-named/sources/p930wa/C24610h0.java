package p930wa;

import ai.C8541r;
import com.google.android.exoplayer2.util.MimeTypes;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p282N8.C3932d;
import p292Nj.InterfaceC4052G;
import p368Rb.C5054I;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: wa.h0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.replayinapp.ReplayInAppScreenKt$tabBarContent$3$1$1", m24904f = "ReplayInAppScreen.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C24610h0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC24556B0 f83923a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C3932d f83924b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24610h0(InterfaceC24556B0 interfaceC24556B0, C3932d c3932d, Continuation<? super C24610h0> continuation) {
        super(2, continuation);
        this.f83923a = interfaceC24556B0;
        this.f83924b = c3932d;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C24610h0(this.f83923a, this.f83924b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C24610h0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        C5054I.m7347c(this.f83923a.getId(), 0, MimeTypes.BASE_TYPE_TEXT, 0, null, null, null, null, false, null, this.f83924b, null, null, 7160);
        return Unit.f64582a;
    }
}
