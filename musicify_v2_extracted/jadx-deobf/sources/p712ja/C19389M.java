package p712ja;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p296O2.C4306a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: ja.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.preferences.EncryptedTokenStore$readSuspending$2", m24904f = "EncryptedTokenStore.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C19389M extends AbstractC18781i implements InterfaceC21237p<C4306a, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f62099a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f62100b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19389M(String str, Continuation<? super C19389M> continuation) {
        super(2, continuation);
        this.f62100b = str;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C19389M c19389m = new C19389M(this.f62100b, continuation);
        c19389m.f62099a = obj;
        return c19389m;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(C4306a c4306a, Continuation<? super Unit> continuation) {
        return ((C19389M) create(c4306a, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        C4306a c4306a = (C4306a) this.f62099a;
        C19402T.f62131a.getClass();
        String str = this.f62100b;
        c4306a.m6536g(C19402T.m25706a(str));
        c4306a.m6536g(C19402T.m25708d(str));
        return Unit.f64582a;
    }
}
