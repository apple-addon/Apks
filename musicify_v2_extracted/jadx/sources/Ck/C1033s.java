package Ck;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: Ck.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "sh.calvin.reorderable.ReorderableCollectionItemScopeImpl$draggableHandle$1$2$1$1", f = "ReorderableLazyCollection.kt", l = {760}, m = "invokeSuspend")
public final class C1033s extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1034t f2397b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<U0.c> f2398c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<O1.l> f2399d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1033s(C1034t c1034t, InterfaceC7000t0<U0.c> interfaceC7000t0, InterfaceC7000t0<O1.l> interfaceC7000t1, Continuation<? super C1033s> continuation) {
        super(2, continuation);
        this.f2397b = c1034t;
        this.f2398c = interfaceC7000t0;
        this.f2399d = interfaceC7000t1;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C1033s(this.f2397b, this.f2398c, this.f2399d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C1033s) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f2396a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            long j10 = this.f2398c.getValue().f21743a;
            C1034t c1034t = this.f2397b;
            long jE = U0.c.e(j10, ((U0.c) c1034t.f2404c.invoke()).f21743a);
            float fIntBitsToFloat = Float.intBitsToFloat((int) (jE >> 32));
            InterfaceC7000t0<O1.l> interfaceC7000t0 = this.f2399d;
            float f10 = (((int) (interfaceC7000t0.getValue().f14406a >> 32)) / 2.0f) + fIntBitsToFloat;
            float fIntBitsToFloat2 = (((int) (interfaceC7000t0.getValue().f14406a & 4294967295L)) / 2.0f) + Float.intBitsToFloat((int) (jE & 4294967295L));
            long jFloatToRawIntBits = Float.floatToRawIntBits(f10);
            long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L;
            Object obj2 = c1034t.f2403b;
            this.f2396a = 1;
            if (c1034t.f2402a.g(obj2, jFloatToRawIntBits2 | (jFloatToRawIntBits << 32), this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        return Unit.f62964a;
    }
}
