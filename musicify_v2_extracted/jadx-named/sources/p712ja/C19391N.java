package p712ja;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: ja.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.preferences.EncryptedTokenStore$write$1", m24904f = "EncryptedTokenStore.kt", m24905l = {200}, m24906m = "invokeSuspend")
public final class C19391N extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f62109a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f62110b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f62111c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19391N(String str, String str2, Continuation<? super C19391N> continuation) {
        super(2, continuation);
        this.f62110b = str;
        this.f62111c = str2;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C19391N(this.f62110b, this.f62111c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C19391N) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f62109a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C19402T c19402t = C19402T.f62131a;
            this.f62109a = 1;
            if (c19402t.m25712g(this.f62110b, this.f62111c, this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
    }
}
