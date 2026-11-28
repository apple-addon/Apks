package p682i0;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: i0.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.text.contextmenu.provider.BasicTextContextMenuProvider$showTextContextMenu$2", m24904f = "BasicTextContextMenuProvider.kt", m24905l = {130}, m24906m = "invokeSuspend", m24907v = 1)
public final class C19032d extends AbstractC18781i implements InterfaceC21233l<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f60960a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19031c f60961b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C19031c.a f60962c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19032d(C19031c c19031c, C19031c.a aVar, Continuation<? super C19032d> continuation) {
        super(1, continuation);
        this.f60961b = c19031c;
        this.f60962c = aVar;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C19032d(this.f60961b, this.f60962c, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((C19032d) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        C19031c.a aVar = this.f60962c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f60960a;
        C19031c c19031c = this.f60961b;
        try {
            if (i10 == 0) {
                C8541r.m11034b(obj);
                c19031c.f60957c.setValue(aVar);
                this.f60960a = 1;
                Object objMo6939F = aVar.f60959b.mo6939F(this);
                if (objMo6939F != enumC18475a) {
                    objMo6939F = Unit.f64582a;
                }
                if (objMo6939F == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            c19031c.f60957c.setValue(null);
            return Unit.f64582a;
        } catch (Throwable th2) {
            c19031c.f60957c.setValue(null);
            throw th2;
        }
    }
}
