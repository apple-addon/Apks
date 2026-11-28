package I;

import I.AbstractC1262s;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: I.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1231c<T, V extends AbstractC1262s> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S0<T, V> f6715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f6716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C1253n<T, V> f6717c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p506z0.C0 f6718d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p506z0.C0 f6719e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C1236e0 f6720f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C1250l0<T> f6721g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final V f6722h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final V f6723i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final V f6724j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final V f6725k;

    /* JADX INFO: renamed from: I.c$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.animation.core.Animatable$snapTo$2", f = "Animatable.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.l<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C1231c<T, V> f6726a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ T f6727b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C1231c<T, V> c1231c, T t9, Continuation<? super a> continuation) {
            super(1, continuation);
            this.f6726a = c1231c;
            this.f6727b = t9;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new a(this.f6726a, this.f6727b, continuation);
        }

        @Override // p308oi.l
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((a) create(continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            C1231c<T, V> c1231c = this.f6726a;
            C1231c.b(c1231c);
            Object objA = C1231c.a(c1231c, this.f6727b);
            c1231c.f6717c.f6803b.setValue(objA);
            c1231c.f6719e.setValue(objA);
            return Unit.f62964a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1231c(Object obj, S0 s10, Object obj2) {
        this.f6715a = s10;
        this.f6716b = obj2;
        C1253n<T, V> c1253n = new C1253n<>(s10, obj, null, 60);
        this.f6717c = c1253n;
        this.f6718d = C4.f.h(Boolean.FALSE);
        this.f6719e = C4.f.h(obj);
        this.f6720f = new C1236e0();
        this.f6721g = new C1250l0<>(obj2, 3);
        V v9 = c1253n.f6804c;
        V v10 = v9 instanceof C1255o ? C1235e.f6735e : v9 instanceof C1257p ? C1235e.f6736f : v9 instanceof C1259q ? C1235e.f6737g : C1235e.f6738h;
        kotlin.jvm.internal.l.e(v10, "null cannot be cast to non-null type V of androidx.compose.animation.core.Animatable");
        this.f6722h = v10;
        V v11 = c1253n.f6804c;
        V v12 = v11 instanceof C1255o ? C1235e.f6731a : v11 instanceof C1257p ? C1235e.f6732b : v11 instanceof C1259q ? C1235e.f6733c : C1235e.f6734d;
        kotlin.jvm.internal.l.e(v12, "null cannot be cast to non-null type V of androidx.compose.animation.core.Animatable");
        this.f6723i = v12;
        this.f6724j = v10;
        this.f6725k = v12;
    }

    public static final Object a(C1231c c1231c, Object obj) {
        V v9 = c1231c.f6722h;
        V v10 = c1231c.f6724j;
        boolean zC = kotlin.jvm.internal.l.c(v10, v9);
        V v11 = c1231c.f6725k;
        if (!zC || !kotlin.jvm.internal.l.c(v11, c1231c.f6723i)) {
            S0<T, V> s10 = c1231c.f6715a;
            V vInvoke = s10.a().invoke(obj);
            int iB = vInvoke.b();
            boolean z10 = false;
            for (int i10 = 0; i10 < iB; i10++) {
                if (vInvoke.a(i10) < v10.a(i10) || vInvoke.a(i10) > v11.a(i10)) {
                    vInvoke.e(p425ui.j.g(vInvoke.a(i10), v10.a(i10), v11.a(i10)), i10);
                    z10 = true;
                }
            }
            if (z10) {
                return s10.b().invoke(vInvoke);
            }
        }
        return obj;
    }

    public static final void b(C1231c c1231c) {
        C1253n<T, V> c1253n = c1231c.f6717c;
        c1253n.f6804c.d();
        c1253n.f6805d = Long.MIN_VALUE;
        c1231c.f6718d.setValue(Boolean.FALSE);
    }

    public static Object c(C1231c c1231c, Object obj, InterfaceC1249l interfaceC1249l, p308oi.l lVar, Continuation continuation, int i10) {
        if ((i10 & 2) != 0) {
            interfaceC1249l = c1231c.f6721g;
        }
        InterfaceC1249l interfaceC1249l2 = interfaceC1249l;
        T tInvoke = c1231c.f6715a.b().invoke(c1231c.f6717c.f6804c);
        if ((i10 & 8) != 0) {
            lVar = null;
        }
        Object objD = c1231c.d();
        S0<T, V> s10 = c1231c.f6715a;
        return C1236e0.a(c1231c.f6720f, new C1229b(c1231c, tInvoke, new C1271w0(interfaceC1249l2, s10, objD, obj, s10.a().invoke(tInvoke)), c1231c.f6717c.f6805d, lVar, null), continuation);
    }

    public final T d() {
        return this.f6717c.f6803b.getValue();
    }

    public final Object e(T t9, Continuation<? super Unit> continuation) {
        Object objA = C1236e0.a(this.f6720f, new a(this, t9, null), continuation);
        return objA == p129fi.a.COROUTINE_SUSPENDED ? objA : Unit.f62964a;
    }

    public final Object f(p150gi.i iVar) {
        Object objA = C1236e0.a(this.f6720f, new C1233d(this, null), iVar);
        return objA == p129fi.a.COROUTINE_SUSPENDED ? objA : Unit.f62964a;
    }

    public /* synthetic */ C1231c(Object obj, S0 s10, Object obj2, int i10) {
        this(obj, s10, (i10 & 4) != 0 ? null : obj2);
    }
}
