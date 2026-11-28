package p482xh;

import com.google.android.gms.internal.measurement.C4609h0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.n;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.l;
import p308oi.p;

/* JADX INFO: renamed from: xh.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@e(c = "io.morfly.compose.bottomsheet.material3.AnchoredDraggableState$anchoredDrag$2", f = "AnchoredDraggable.kt", l = {528}, m = "invokeSuspend")
public final class C6867l extends i implements l<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f84045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C6870o<Object> f84046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C6871p f84047c;

    /* JADX INFO: renamed from: xh.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends n implements p308oi.a<Y<Object>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C6870o<Object> f84048a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C6870o<Object> c6870o) {
            super(0);
            this.f84048a = c6870o;
        }

        @Override // p308oi.a
        public final Y<Object> invoke() {
            return this.f84048a.e();
        }
    }

    /* JADX INFO: renamed from: xh.l$b */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "io.morfly.compose.bottomsheet.material3.AnchoredDraggableState$anchoredDrag$2$2", f = "AnchoredDraggable.kt", l = {529}, m = "invokeSuspend")
    public static final class b extends i implements p<Y<Object>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f84049a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f84050b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ C6871p f84051c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ C6870o<Object> f84052d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Continuation continuation, C6871p c6871p, C6870o c6870o) {
            super(2, continuation);
            this.f84051c = c6871p;
            this.f84052d = c6870o;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(continuation, this.f84051c, this.f84052d);
            bVar.f84050b = obj;
            return bVar;
        }

        @Override // p308oi.p
        public final Object invoke(Y<Object> y10, Continuation<? super Unit> continuation) {
            return ((b) create(y10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f84049a;
            if (i10 == 0) {
                r.b(obj);
                Y<Object> y10 = (Y) this.f84050b;
                C6870o.a aVar2 = this.f84052d.f84078n;
                this.f84049a = 1;
                if (this.f84051c.invoke(aVar2, y10, this) == aVar) {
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
    public C6867l(Continuation continuation, C6871p c6871p, C6870o c6870o) {
        super(1, continuation);
        this.f84046b = c6870o;
        this.f84047c = c6871p;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C6867l(continuation, this.f84047c, this.f84046b);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((C6867l) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f84045a;
        if (i10 == 0) {
            r.b(obj);
            C6870o<Object> c6870o = this.f84046b;
            a aVar2 = new a(c6870o);
            b bVar = new b(null, this.f84047c, c6870o);
            this.f84045a = 1;
            if (C4609h0.b(aVar2, bVar, this) == aVar) {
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
