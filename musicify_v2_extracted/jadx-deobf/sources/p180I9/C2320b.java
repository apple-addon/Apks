package p180I9;

import ai.C8541r;
import com.apple.android.music.mediaapi.models.MediaEntity;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: I9.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$1", m24904f = "MediaApiPlaylistSessionImpl.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C2320b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2322d f7467a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MediaEntity f7468b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2320b(C2322d c2322d, MediaEntity mediaEntity, Continuation<? super C2320b> continuation) {
        super(2, continuation);
        this.f7467a = c2322d;
        this.f7468b = mediaEntity;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C2320b(this.f7467a, this.f7468b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C2320b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        C2322d c2322d = this.f7467a;
        c2322d.f7490r = C4101g.m6221c(c2322d.f7487o, null, null, new C2327i(c2322d, this.f7468b, null), 3);
        return Unit.f64582a;
    }
}
