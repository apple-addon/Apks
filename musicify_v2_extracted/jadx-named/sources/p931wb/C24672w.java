package p931wb;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p306Oc.C4446c;
import p779nb.AbstractC20779a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: wb.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.protocolactions.ReAuthOn403ProtocolAction$SignInConsolidator$signIn$2", m24904f = "ReAuthOn403ProtocolAction.kt", m24905l = {87}, m24906m = "invokeSuspend")
public final class C24672w extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f84132a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f84133b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C24671v.b f84134c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24672w(String str, C24671v.b bVar, Continuation<? super C24672w> continuation) {
        super(2, continuation);
        this.f84133b = str;
        this.f84134c = bVar;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C24672w(this.f84133b, this.f84134c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C24672w) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f84132a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            AbstractC20779a abstractC20779aM26780e = C4446c.m6770h().m26780e();
            this.f84132a = 1;
            if (abstractC20779aM26780e.mo24817e(this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        this.f84134c.f84131a.set(false);
        return Unit.f64582a;
    }
}
