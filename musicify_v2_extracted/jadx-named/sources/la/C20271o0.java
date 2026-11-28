package la;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p295O1.C4292f;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: la.o0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.profiles2.ArtistHeaderBackgroundKt$ArtistHeaderArtwork$2$1$1", m24904f = "ArtistHeaderBackground.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C20271o0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f65741a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f65742b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f65743c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ float f65744d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20271o0(boolean z10, boolean z11, boolean z12, float f10, Continuation<? super C20271o0> continuation) {
        super(2, continuation);
        this.f65741a = z10;
        this.f65742b = z11;
        this.f65743c = z12;
        this.f65744d = f10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C20271o0(this.f65741a, this.f65742b, this.f65743c, this.f65744d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C20271o0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        C4292f.m6473g(this.f65744d);
        return Unit.f64582a;
    }
}
