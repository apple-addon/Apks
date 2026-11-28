package p482xh;

import com.google.android.gms.internal.measurement.C4609h0;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.n;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.l;
import p308oi.p;

/* JADX INFO: renamed from: xh.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@e(c = "io.morfly.compose.bottomsheet.material3.AnchoredDraggableState$anchoredDrag$4", f = "AnchoredDraggable.kt", l = {575}, m = "invokeSuspend")
public final class C6869n extends i implements l<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f84057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C6870o<Object> f84058b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f84059c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C6861f f84060d;

    /* JADX INFO: renamed from: xh.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends n implements p308oi.a<Pair<? extends Y<Object>, Object>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C6870o<Object> f84061a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C6870o<Object> c6870o) {
            super(0);
            this.f84061a = c6870o;
        }

        @Override // p308oi.a
        public final Pair<? extends Y<Object>, Object> invoke() {
            C6870o<Object> c6870o = this.f84061a;
            return new Pair<>(c6870o.e(), c6870o.f84073h.getValue());
        }
    }

    /* JADX INFO: renamed from: xh.n$b */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "io.morfly.compose.bottomsheet.material3.AnchoredDraggableState$anchoredDrag$4$2", f = "AnchoredDraggable.kt", l = {578}, m = "invokeSuspend")
    public static final class b extends i implements p<Pair<? extends Y<Object>, Object>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f84062a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f84063b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ C6861f f84064c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ C6870o<Object> f84065d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C6861f c6861f, C6870o c6870o, Continuation continuation) {
            super(2, continuation);
            this.f84064c = c6861f;
            this.f84065d = c6870o;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f84064c, this.f84065d, continuation);
            bVar.f84063b = obj;
            return bVar;
        }

        @Override // p308oi.p
        public final Object invoke(Pair<? extends Y<Object>, Object> pair, Continuation<? super Unit> continuation) {
            return ((b) create(pair, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f84062a;
            if (i10 == 0) {
                r.b(obj);
                Pair pair = (Pair) this.f84063b;
                Y<Object> y10 = (Y) pair.component1();
                Object objComponent2 = pair.component2();
                C6870o.a aVar2 = this.f84065d.f84078n;
                this.f84062a = 1;
                if (this.f84064c.invoke(aVar2, y10, objComponent2, this) == aVar) {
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
    public C6869n(C6870o c6870o, Object obj, C6861f c6861f, Continuation continuation) {
        super(1, continuation);
        this.f84058b = c6870o;
        this.f84059c = obj;
        this.f84060d = c6861f;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C6869n(this.f84058b, this.f84059c, this.f84060d, continuation);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((C6869n) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f84057a;
        if (i10 == 0) {
            r.b(obj);
            C6870o<Object> c6870o = this.f84058b;
            c6870o.l.setValue(this.f84059c);
            a aVar2 = new a(c6870o);
            b bVar = new b(this.f84060d, c6870o, null);
            this.f84057a = 1;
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
