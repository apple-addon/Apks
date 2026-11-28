package K2;

import Qj.InterfaceC1833h;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: K2.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.core.DataStoreImpl$incrementCollector$2$1", f = "DataStoreImpl.kt", l = {134, 135}, m = "invokeSuspend")
public final class C1591t extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1585m<Object> f10103b;

    /* JADX INFO: renamed from: K2.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C1585m<T> f10104a;

        public a(C1585m<T> c1585m) {
            this.f10104a = c1585m;
        }

        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation continuation) {
            C1585m<T> c1585m = this.f10104a;
            if (c1585m.f10054h.a() instanceof W) {
                return Unit.f62964a;
            }
            Object objE = C1585m.e(c1585m, true, continuation);
            return objE == p129fi.a.COROUTINE_SUSPENDED ? objE : Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1591t(C1585m<Object> c1585m, Continuation<? super C1591t> continuation) {
        super(2, continuation);
        this.f10103b = c1585m;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C1591t(this.f10103b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C1591t) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x004d, code lost:
    
        if (r6.collect(r1, r5) == r0) goto L18;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) throws java.lang.Throwable {
        /*
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f10102a
            K2.m<java.lang.Object> r2 = r5.f10103b
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1e
            if (r1 == r4) goto L1a
            if (r1 != r3) goto L12
            p020ai.r.b(r6)
            goto L50
        L12:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L1a:
            p020ai.r.b(r6)
            goto L35
        L1e:
            p020ai.r.b(r6)
            r5.f10102a = r4
            K2.m<T>$a r6 = r2.f10055i
            java.lang.Object r6 = r6.f500b
            Nj.s r6 = (Nj.C1722s) r6
            java.lang.Object r6 = r6.O(r5)
            if (r6 != r0) goto L30
            goto L32
        L30:
            kotlin.Unit r6 = kotlin.Unit.f62964a
        L32:
            if (r6 != r0) goto L35
            goto L4f
        L35:
            K2.Y r6 = r2.g()
            Qj.m0 r6 = r6.b()
            r1 = -1
            Qj.g r6 = com.apple.android.music.library3.Q0.g(r6, r1)
            K2.t$a r1 = new K2.t$a
            r1.<init>(r2)
            r5.f10102a = r3
            java.lang.Object r5 = r6.collect(r1, r5)
            if (r5 != r0) goto L50
        L4f:
            return r0
        L50:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: K2.C1591t.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
