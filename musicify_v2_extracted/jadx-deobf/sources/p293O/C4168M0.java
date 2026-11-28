package p293O;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19961C;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: O.M0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.ScrollExtensionsKt$scrollBy$2", m24904f = "ScrollExtensions.kt", m24905l = {}, m24906m = "invokeSuspend", m24907v = 1)
public final class C4168M0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4172O0, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f13977a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19961C f13978b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ float f13979c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4168M0(C19961C c19961c, float f10, Continuation<? super C4168M0> continuation) {
        super(2, continuation);
        this.f13978b = c19961c;
        this.f13979c = f10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C4168M0 c4168m0 = new C4168M0(this.f13978b, this.f13979c, continuation);
        c4168m0.f13977a = obj;
        return c4168m0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4172O0 interfaceC4172O0, Continuation<? super Unit> continuation) {
        return ((C4168M0) create(interfaceC4172O0, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        this.f13978b.f64584a = ((InterfaceC4172O0) this.f13977a).mo6310c(this.f13979c);
        return Unit.f64582a;
    }
}
