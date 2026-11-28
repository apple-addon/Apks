package F8;

import Nj.G;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.download.v3.producer.DownloadablesFactoryImpl$switchToInternalStorage$2", f = "DownloadablesFactoryImpl.kt", l = {548, 549}, m = "invokeSuspend")
public final class g extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4081a;

    public g() {
        throw null;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new g(2, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0045, code lost:
    
        if (p202ja.J.i(r1, r4) == r0) goto L15;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f4081a
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            p020ai.r.b(r5)
            goto L48
        L10:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L18:
            p020ai.r.b(r5)
            goto L2f
        L1c:
            p020ai.r.b(r5)
            ja.J r5 = p202ja.J.f60481a
            com.apple.android.music.download.g r1 = com.apple.android.music.download.g.APPSPACE
            r4.f4081a = r3
            r5.getClass()
            java.lang.Object r5 = p202ja.J.j(r1, r4)
            if (r5 != r0) goto L2f
            goto L47
        L2f:
            ja.J r5 = p202ja.J.f60481a
            Ma.b$b r1 = Ma.b.EnumC0117b.DOWNLOAD_LOCATION_INTERNAL_STORAGE
            java.lang.String r1 = r1.toString()
            java.lang.String r3 = "toString(...)"
            kotlin.jvm.internal.l.f(r1, r3)
            r4.f4081a = r2
            r5.getClass()
            java.lang.Object r4 = p202ja.J.i(r1, r4)
            if (r4 != r0) goto L48
        L47:
            return r0
        L48:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: F8.g.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
