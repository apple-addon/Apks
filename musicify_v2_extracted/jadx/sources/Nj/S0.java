package Nj;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class S0 {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.TimeoutKt", f = "Timeout.kt", l = {102}, m = "withTimeoutOrNull")
    public static final class a<T> extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p308oi.p f13583a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public kotlin.jvm.internal.F f13584b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f13585c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f13586d;

        public a() {
            throw null;
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f13585c = obj;
            this.f13586d |= Integer.MIN_VALUE;
            return S0.d(0L, null, this);
        }
    }

    public static final <U, T extends U> Object a(R0<U, ? super T> r10, p308oi.p<? super G, ? super Continuation<? super T>, ? extends Object> pVar) {
        C1727u0.l(r10, new C1692c0(S.d(r10.f22960d.getContext()).h(r10.f13582e, r10, r10.f13599c)));
        return H1.a.l(r10, false, r10, pVar);
    }

    public static final <T> Object b(long j10, p308oi.p<? super G, ? super Continuation<? super T>, ? extends Object> pVar, Continuation<? super T> continuation) {
        if (j10 <= 0) {
            throw new Q0("Timed out immediately", null);
        }
        Object objA = a(new R0(j10, continuation), pVar);
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        return objA;
    }

    public static final <T> Object c(long j10, p308oi.p<? super G, ? super Continuation<? super T>, ? extends Object> pVar, Continuation<? super T> continuation) {
        return b(S.e(j10), pVar, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v1, types: [Nj.R0, T] */
    public static final <T> Object d(long j10, p308oi.p<? super G, ? super Continuation<? super T>, ? extends Object> pVar, Continuation<? super T> continuation) {
        a aVar;
        kotlin.jvm.internal.F f10;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f13586d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f13586d = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.f13585c;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar.f13586d;
        if (i11 == 0) {
            p020ai.r.b(obj);
            if (j10 <= 0) {
                return null;
            }
            kotlin.jvm.internal.F f11 = new kotlin.jvm.internal.F();
            try {
                aVar.f13583a = pVar;
                aVar.f13584b = f11;
                aVar.f13586d = 1;
                ?? r10 = (T) new R0(j10, aVar);
                f11.f62969a = r10;
                Object objA = a(r10, pVar);
                return objA == aVar2 ? aVar2 : objA;
            } catch (Q0 e10) {
                e = e10;
                f10 = f11;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f10 = aVar.f13584b;
            try {
                p020ai.r.b(obj);
                return obj;
            } catch (Q0 e11) {
                e = e11;
            }
        }
        if (e.f13581a == f10.f62969a) {
            return null;
        }
        throw e;
    }
}
