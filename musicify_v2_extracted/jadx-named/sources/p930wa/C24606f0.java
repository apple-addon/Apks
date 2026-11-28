package p930wa;

import ai.C8541r;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p282N8.C3932d;
import p292Nj.InterfaceC4052G;
import p368Rb.C5054I;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: wa.f0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.replayinapp.ReplayInAppScreenKt$mainContent$3$11$1", m24904f = "ReplayInAppScreen.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C24606f0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f83912a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f83913b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Relationship f83914c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C3932d f83915d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24606f0(String str, int i10, Relationship relationship, C3932d c3932d, Continuation<? super C24606f0> continuation) {
        super(2, continuation);
        this.f83912a = str;
        this.f83913b = i10;
        this.f83914c = relationship;
        this.f83915d = c3932d;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C24606f0(this.f83912a, this.f83913b, this.f83914c, this.f83915d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C24606f0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        C5054I.m7347c(this.f83912a, this.f83913b, "shelf", 0, null, this.f83914c.getTitle(), null, null, false, null, this.f83915d, null, null, 7128);
        return Unit.f64582a;
    }
}
