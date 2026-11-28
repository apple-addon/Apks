package p331q0;

import K.l1;
import Re.C1906e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.l;
import p308oi.p;

/* JADX INFO: renamed from: q0.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.material.AnchoredDraggableState$anchoredDrag$2", f = "AnchoredDraggable.kt", l = {524}, m = "invokeSuspend", v = 1)
public final class C5757f extends i implements l<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f69158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C5765j<Object> f69159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C5761h f69160c;

    /* JADX INFO: renamed from: q0.f$a */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.compose.material.AnchoredDraggableState$anchoredDrag$2$2", f = "AnchoredDraggable.kt", l = {525}, m = "invokeSuspend", v = 1)
    public static final class a extends i implements p<J<Object>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f69161a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f69162b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ C5761h f69163c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ C5765j<Object> f69164d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Continuation continuation, C5761h c5761h, C5765j c5765j) {
            super(2, continuation);
            this.f69163c = c5761h;
            this.f69164d = c5765j;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(continuation, this.f69163c, this.f69164d);
            aVar.f69162b = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(J<Object> j10, Continuation<? super Unit> continuation) {
            return ((a) create(j10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f69161a;
            if (i10 == 0) {
                r.b(obj);
                J<Object> j10 = (J) this.f69162b;
                C5759g c5759g = this.f69164d.f69211k;
                this.f69161a = 1;
                if (this.f69163c.invoke(c5759g, j10, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5757f(Continuation continuation, C5761h c5761h, C5765j c5765j) {
        super(1, continuation);
        this.f69159b = c5765j;
        this.f69160c = c5761h;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C5757f(continuation, this.f69160c, this.f69159b);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((C5757f) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f69158a;
        if (i10 == 0) {
            r.b(obj);
            C5765j<Object> c5765j = this.f69159b;
            l1 l1Var = new l1(c5765j, 5);
            a aVar2 = new a(null, this.f69160c, c5765j);
            this.f69158a = 1;
            if (C1906e.b(l1Var, aVar2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        return Unit.f62964a;
    }
}
