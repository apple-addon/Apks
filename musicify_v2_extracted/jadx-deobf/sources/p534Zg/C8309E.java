package p534Zg;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Map;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p551ah.C8515a;
import p551ah.InterfaceC8517c;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Zg.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "com.google.firebase.sessions.SessionLifecycleClient$ClientUpdateHandler$handleSessionUpdate$1", m24904f = "SessionLifecycleClient.kt", m24905l = {74}, m24906m = "invokeSuspend")
public final class C8309E extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f28867a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f28868b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8309E(String str, Continuation<? super C8309E> continuation) {
        super(2, continuation);
        this.f28868b = str;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C8309E(this.f28868b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C8309E) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f28867a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C8515a c8515a = C8515a.f29489a;
            this.f28867a = 1;
            obj = c8515a.m11025b(this);
            if (obj == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        for (InterfaceC8517c interfaceC8517c : ((Map) obj).values()) {
            interfaceC8517c.mo11028c(new InterfaceC8517c.b(this.f28868b));
            Objects.toString(interfaceC8517c.mo11027b());
        }
        return Unit.f64582a;
    }
}
