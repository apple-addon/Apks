package p064Ck;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Ck.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "sh.calvin.reorderable.ReorderableLazyCollectionState$moveDraggingItemToEnd$job$1", m24904f = "ReorderableLazyCollection.kt", m24905l = {573}, m24906m = "invokeSuspend")
public final class C0665M extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f2246a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0663K<Object> f2247b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC0700l<Object> f2248c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC0700l<Object> f2249d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0665M(C0663K<Object> c0663k, InterfaceC0700l<Object> interfaceC0700l, InterfaceC0700l<Object> interfaceC0700l2, Continuation<? super C0665M> continuation) {
        super(2, continuation);
        this.f2247b = c0663k;
        this.f2248c = interfaceC0700l;
        this.f2249d = interfaceC0700l2;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C0665M(this.f2247b, this.f2248c, this.f2249d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C0665M) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f2246a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.f2246a = 1;
            if (C0663K.m1254b(this.f2247b, this.f2248c, this.f2249d, this) == enumC18475a) {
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
