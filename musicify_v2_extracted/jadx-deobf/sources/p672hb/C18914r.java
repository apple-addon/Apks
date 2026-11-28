package p672hb;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p282N8.C3932d;
import p292Nj.InterfaceC4052G;
import p368Rb.C5054I;
import p693ib.C19135c;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: hb.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.songcredits2.composables.SongCreditsScreenKt$SongCreditsScreen$2$1$1$3$1$1$1", m24904f = "SongCreditsScreen.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C18914r extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19135c f60745a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f60746b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C3932d f60747c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18914r(C19135c c19135c, int i10, C3932d c3932d, Continuation<? super C18914r> continuation) {
        super(2, continuation);
        this.f60745a = c19135c;
        this.f60746b = i10;
        this.f60747c = c3932d;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C18914r(this.f60745a, this.f60746b, this.f60747c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C18914r) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        String str = this.f60745a.f61329a;
        C5054I.m7347c(str, this.f60746b, "shelf", 0, null, str, null, null, false, null, this.f60747c, null, null, 7128);
        return Unit.f64582a;
    }
}
