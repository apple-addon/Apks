package p064Ck;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Ck.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "sh.calvin.reorderable.ReorderableLazyCollectionKt$ReorderableCollectionItem$3$1", m24904f = "ReorderableLazyCollection.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C0726y extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f2449a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0663K<?> f2450b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f2451c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0726y(boolean z10, C0663K<?> c0663k, Object obj, Continuation<? super C0726y> continuation) {
        super(2, continuation);
        this.f2449a = z10;
        this.f2450b = c0663k;
        this.f2451c = obj;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C0726y(this.f2449a, this.f2450b, this.f2451c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C0726y) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        Object obj2 = this.f2451c;
        boolean z10 = this.f2449a;
        C0663K<?> c0663k = this.f2450b;
        if (z10) {
            c0663k.f2233r.add(obj2);
        } else {
            c0663k.f2233r.remove(obj2);
        }
        return Unit.f64582a;
    }
}
