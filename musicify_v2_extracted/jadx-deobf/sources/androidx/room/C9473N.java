package androidx.room;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p388Sa.C5814s;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: androidx.room.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.room.TriggerBasedInvalidationTracker$refreshInvalidationAsync$3", m24904f = "InvalidationTracker.kt", m24905l = {389}, m24906m = "invokeSuspend")
public final class C9473N extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f34184a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9466I f34185b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C5814s f34186c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9473N(C9466I c9466i, C5814s c5814s, Continuation continuation) {
        super(2, continuation);
        this.f34185b = c9466i;
        this.f34186c = c5814s;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C9473N(this.f34185b, this.f34186c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C9473N) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f34184a;
        C5814s c5814s = this.f34186c;
        try {
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C9466I c9466i = this.f34185b;
                this.f34184a = 1;
                obj = C9466I.m13817b(c9466i, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            c5814s.invoke();
            return Unit.f64582a;
        } catch (Throwable th2) {
            c5814s.invoke();
            throw th2;
        }
    }
}
