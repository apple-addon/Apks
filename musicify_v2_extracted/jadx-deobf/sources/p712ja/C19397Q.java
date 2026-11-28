package p712ja;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p296O2.C4306a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: ja.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.preferences.EncryptedTokenStore$writeSuspending$2", m24904f = "EncryptedTokenStore.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C19397Q extends AbstractC18781i implements InterfaceC21237p<C4306a, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f62122a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f62123b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19397Q(String str, Continuation<? super C19397Q> continuation) {
        super(2, continuation);
        this.f62123b = str;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C19397Q c19397q = new C19397Q(this.f62123b, continuation);
        c19397q.f62122a = obj;
        return c19397q;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(C4306a c4306a, Continuation<? super Unit> continuation) {
        return ((C19397Q) create(c4306a, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        C4306a c4306a = (C4306a) this.f62122a;
        C19402T.f62131a.getClass();
        String str = this.f62123b;
        c4306a.m6536g(C19402T.m25706a(str));
        c4306a.m6536g(C19402T.m25708d(str));
        return Unit.f64582a;
    }
}
