package p064Ck;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p335Q.C4699a;
import p335Q.C4700b;
import p335Q.InterfaceC4709k;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Ck.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "sh.calvin.reorderable.DraggableKt$draggable$3$1$1$1$1$1", m24904f = "draggable.kt", m24905l = {36}, m24906m = "invokeSuspend")
public final class C0686e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f2311a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4709k f2312b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C4700b f2313c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0686e(InterfaceC4709k interfaceC4709k, C4700b c4700b, Continuation<? super C0686e> continuation) {
        super(2, continuation);
        this.f2312b = interfaceC4709k;
        this.f2313c = c4700b;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C0686e(this.f2312b, this.f2313c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C0686e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f2311a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4709k interfaceC4709k = this.f2312b;
            if (interfaceC4709k != null) {
                C4699a c4699a = new C4699a(this.f2313c);
                this.f2311a = 1;
                if (interfaceC4709k.mo6986b(c4699a, this) == enumC18475a) {
                    return enumC18475a;
                }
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
