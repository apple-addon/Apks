package Qj;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: Qj.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1823b<T> extends C1827d<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p150gi.i f16064e;

    /* JADX INFO: renamed from: Qj.b$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.CallbackFlowBuilder", f = "Builders.kt", l = {330}, m = "collectTo")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Pj.t f16065a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f16066b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f16068d;

        public a(p150gi.c cVar) {
            super(cVar);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f16066b = obj;
            this.f16068d |= Integer.MIN_VALUE;
            return C1823b.this.f(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1823b(p308oi.p<? super Pj.t<? super T>, ? super Continuation<? super Unit>, ? extends Object> pVar, p108ei.e eVar, int i10, Pj.a aVar) {
        super(pVar, eVar, i10, aVar);
        this.f16064e = (p150gi.i) pVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // Qj.C1827d, Rj.g
    public final Object f(Pj.t<? super T> tVar, Continuation<? super Unit> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f16068d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f16068d = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a((p150gi.c) continuation);
            }
        } else {
            aVar = new a((p150gi.c) continuation);
        }
        Object obj = aVar.f16066b;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar.f16068d;
        if (i11 == 0) {
            p020ai.r.b(obj);
            aVar.f16065a = tVar;
            aVar.f16068d = 1;
            if (super.f(tVar, aVar) == aVar2) {
                return aVar2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            tVar = aVar.f16065a;
            p020ai.r.b(obj);
        }
        if (tVar.J()) {
            return Unit.f62964a;
        }
        throw new IllegalStateException("'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.");
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [gi.i, oi.p] */
    @Override // Qj.C1827d, Rj.g
    public final Rj.g<T> g(p108ei.e eVar, int i10, Pj.a aVar) {
        return new C1823b(this.f16064e, eVar, i10, aVar);
    }
}
