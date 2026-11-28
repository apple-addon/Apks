package K2;

import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.core.DataStoreImpl$readState$2", f = "DataStoreImpl.kt", l = {BR.isDownloading, BR.isFloatingSearchBarHidden}, m = "invokeSuspend")
public final class B extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super k0<Object>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1585m<Object> f9898b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(C1585m c1585m, Continuation continuation) {
        super(2, continuation);
        this.f9898b = c1585m;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new B(this.f9898b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super k0<Object>> continuation) {
        return ((B) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
    
        if (r6 == r0) goto L20;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f9897a
            r2 = 2
            r3 = 1
            K2.m<java.lang.Object> r4 = r5.f9898b
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            p020ai.r.b(r6)
            goto L45
        L12:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L1a:
            p020ai.r.b(r6)     // Catch: java.lang.Throwable -> L48
            goto L3b
        L1e:
            p020ai.r.b(r6)
            K2.K r6 = r4.f10054h
            K2.k0 r6 = r6.a()
            boolean r6 = r6 instanceof K2.W
            if (r6 == 0) goto L32
            K2.K r5 = r4.f10054h
            K2.k0 r5 = r5.a()
            return r5
        L32:
            r5.f9897a = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r6 = r4.h(r5)     // Catch: java.lang.Throwable -> L48
            if (r6 != r0) goto L3b
            goto L44
        L3b:
            r5.f9897a = r2
            r6 = 0
            java.lang.Object r6 = K2.C1585m.e(r4, r6, r5)
            if (r6 != r0) goto L45
        L44:
            return r0
        L45:
            K2.k0 r6 = (K2.k0) r6
            return r6
        L48:
            r5 = move-exception
            K2.a0 r6 = new K2.a0
            r0 = -1
            r6.<init>(r0, r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: K2.B.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
