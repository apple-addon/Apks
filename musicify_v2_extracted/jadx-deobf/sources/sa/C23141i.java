package sa;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import pa.C21546a;

/* JADX INFO: renamed from: sa.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.remoteclient.transport.ProtoSession$reconnect$1", m24904f = "ProtoSession.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C23141i extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C23138f f77256a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23141i(C23138f c23138f, Continuation<? super C23141i> continuation) {
        super(2, continuation);
        this.f77256a = c23138f;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C23141i(this.f77256a, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C23141i) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        C23138f c23138f = this.f77256a;
        C21546a c21546a = c23138f.f77246j;
        if (c21546a != null) {
            c23138f.m29457b(c21546a);
        }
        return Unit.f64582a;
    }
}
