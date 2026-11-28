package T4;

import Qj.C1826c0;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import androidx.paging.C2932e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: T4.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.CachedPageEventFlow$job$1", f = "CachedPageEventFlow.kt", l = {76}, m = "invokeSuspend")
public final class C2354d extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f20949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1832g<androidx.paging.C<Object>> f20950b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C2932e<Object> f20951c;

    /* JADX INFO: renamed from: T4.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C2932e<T> f20952a;

        /* JADX INFO: renamed from: T4.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.paging.CachedPageEventFlow$job$1$1", f = "CachedPageEventFlow.kt", l = {77, 78}, m = "emit")
        public static final class C0211a extends p150gi.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public a f20953a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public p042bi.A f20954b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public /* synthetic */ Object f20955c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ a<T> f20956d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f20957e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0211a(a<? super T> aVar, Continuation<? super C0211a> continuation) {
                super(continuation);
                this.f20956d = aVar;
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                this.f20955c = obj;
                this.f20957e |= Integer.MIN_VALUE;
                return this.f20956d.emit(null, this);
            }
        }

        public a(C2932e<T> c2932e) {
            this.f20952a = c2932e;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x005d, code lost:
        
            if (r5.b(r6, r0) == r1) goto L21;
         */
        @Override // Qj.InterfaceC1833h
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(p042bi.A<? extends androidx.paging.C<T>> r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof T4.C2354d.a.C0211a
                if (r0 == 0) goto L13
                r0 = r7
                T4.d$a$a r0 = (T4.C2354d.a.C0211a) r0
                int r1 = r0.f20957e
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f20957e = r1
                goto L18
            L13:
                T4.d$a$a r0 = new T4.d$a$a
                r0.<init>(r5, r7)
            L18:
                java.lang.Object r7 = r0.f20955c
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f20957e
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L3a
                if (r2 == r4) goto L32
                if (r2 != r3) goto L2a
                p020ai.r.b(r7)
                goto L60
            L2a:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L32:
                bi.A r6 = r0.f20954b
                T4.d$a r5 = r0.f20953a
                p020ai.r.b(r7)
                goto L4e
            L3a:
                p020ai.r.b(r7)
                androidx.paging.e<T> r7 = r5.f20952a
                Qj.o0 r7 = r7.f32711b
                r0.f20953a = r5
                r0.f20954b = r6
                r0.f20957e = r4
                java.lang.Object r7 = r7.emit(r6, r0)
                if (r7 != r1) goto L4e
                goto L5f
            L4e:
                androidx.paging.e<T> r5 = r5.f20952a
                androidx.paging.k<T> r5 = r5.f32710a
                r7 = 0
                r0.f20953a = r7
                r0.f20954b = r7
                r0.f20957e = r3
                java.lang.Object r5 = r5.b(r6, r0)
                if (r5 != r1) goto L60
            L5f:
                return r1
            L60:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: T4.C2354d.a.emit(bi.A, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C2354d(InterfaceC1832g<? extends androidx.paging.C<Object>> interfaceC1832g, C2932e<Object> c2932e, Continuation<? super C2354d> continuation) {
        super(2, continuation);
        this.f20950b = interfaceC1832g;
        this.f20951c = c2932e;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C2354d(this.f20950b, this.f20951c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C2354d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        Object obj2 = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f20949a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            a aVar = new a(this.f20951c);
            this.f20949a = 1;
            Object objCollect = this.f20950b.collect(new C1826c0(aVar, new kotlin.jvm.internal.D()), this);
            if (objCollect != obj2) {
                objCollect = Unit.f62964a;
            }
            if (objCollect == obj2) {
                return obj2;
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
