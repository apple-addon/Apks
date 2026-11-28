package p712ja;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p296O2.AbstractC4310e;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: ja.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.preferences.AppStatePreferencesManager$setUpdateMandatoryBlocking$1", m24904f = "AppStatePreferencesManager.kt", m24905l = {585}, m24906m = "invokeSuspend")
public final class C19444k extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f62450a;

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C19444k(2, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C19444k) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f62450a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C19422c.f62311a.getClass();
            C19374E0 c19374e0M25780f = C19422c.m25780f();
            AbstractC4310e.a<Boolean> aVar = C19422c.f62330l;
            Boolean bool = Boolean.TRUE;
            this.f62450a = 1;
            if (c19374e0M25780f.m25682g(aVar, bool, this) == enumC18475a) {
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
