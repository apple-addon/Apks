package p180I9;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p139G9.C1612g;
import p222K9.EnumC3245b;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: I9.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$getPlaylistIdeas$2", m24904f = "MediaApiPlaylistSessionImpl.kt", m24905l = {1308}, m24906m = "invokeSuspend")
public final class C2328j extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f7562a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2322d f7563b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2328j(C2322d c2322d, Continuation<? super C2328j> continuation) {
        super(2, continuation);
        this.f7563b = c2322d;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C2328j(this.f7563b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C2328j) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f7562a;
        C2322d c2322d = this.f7563b;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C1612g c1612g = c2322d.f7496x;
            this.f7562a = 1;
            obj = c1612g.m2704d(this);
            if (obj == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        C2322d.m3662X(c2322d, EnumC3245b.IDEAS, (List) obj, null, 12);
        return Unit.f64582a;
    }
}
