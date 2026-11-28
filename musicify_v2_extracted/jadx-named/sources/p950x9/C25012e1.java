package p950x9;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p721jk.C19575D;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: x9.e1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiOkHttpUtils$executeApiRequest$3", m24904f = "MediaApiOkHttpUtils.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C25012e1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19575D f85267a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25012e1(C19575D c19575d, Continuation<? super C25012e1> continuation) {
        super(2, continuation);
        this.f85267a = c19575d;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C25012e1(this.f85267a, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C25012e1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        C19575D c19575d = this.f85267a;
        if (c19575d == null) {
            return null;
        }
        c19575d.close();
        return Unit.f64582a;
    }
}
