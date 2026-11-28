package E7;

import Nj.G;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection2.helper.ContainerLibraryAttributesRefresher$refresh$job$1", f = "ContainerLibraryAttributesRefresher.kt", l = {48, 51}, m = "invokeSuspend")
public final class p extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f3240b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r f3241c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(r rVar, Continuation<? super p> continuation) {
        super(2, continuation);
        this.f3241c = rVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        p pVar = new p(this.f3241c, continuation);
        pVar.f3240b = obj;
        return pVar;
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((p) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004c, code lost:
    
        if (r1.emit(r6, r5) == r0) goto L19;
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
            int r1 = r5.f3239a
            r2 = 2
            r3 = 1
            E7.r r4 = r5.f3241c
            if (r1 == 0) goto L22
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            p020ai.r.b(r6)     // Catch: java.util.concurrent.CancellationException -> L4f java.lang.Exception -> L51
            goto L51
        L12:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L1a:
            java.lang.Object r1 = r5.f3240b
            Nj.G r1 = (Nj.G) r1
            p020ai.r.b(r6)     // Catch: java.util.concurrent.CancellationException -> L4f java.lang.Exception -> L51
            goto L37
        L22:
            p020ai.r.b(r6)
            java.lang.Object r6 = r5.f3240b
            r1 = r6
            Nj.G r1 = (Nj.G) r1
            F7.y r6 = r4.f3246b     // Catch: java.util.concurrent.CancellationException -> L4f java.lang.Exception -> L51
            r5.f3240b = r1     // Catch: java.util.concurrent.CancellationException -> L4f java.lang.Exception -> L51
            r5.f3239a = r3     // Catch: java.util.concurrent.CancellationException -> L4f java.lang.Exception -> L51
            java.lang.Object r6 = r6.invoke(r5)     // Catch: java.util.concurrent.CancellationException -> L4f java.lang.Exception -> L51
            if (r6 != r0) goto L37
            goto L4e
        L37:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r6 = (com.apple.android.music.mediaapi.models.internals.LibraryAttributes) r6     // Catch: java.util.concurrent.CancellationException -> L4f java.lang.Exception -> L51
            Nj.H.f(r1)     // Catch: java.util.concurrent.CancellationException -> L4f java.lang.Exception -> L51
            F7.r r1 = r4.f3247c     // Catch: java.util.concurrent.CancellationException -> L4f java.lang.Exception -> L51
            r1.invoke(r6)     // Catch: java.util.concurrent.CancellationException -> L4f java.lang.Exception -> L51
            Qj.o0 r1 = r4.f3248d     // Catch: java.util.concurrent.CancellationException -> L4f java.lang.Exception -> L51
            r3 = 0
            r5.f3240b = r3     // Catch: java.util.concurrent.CancellationException -> L4f java.lang.Exception -> L51
            r5.f3239a = r2     // Catch: java.util.concurrent.CancellationException -> L4f java.lang.Exception -> L51
            java.lang.Object r5 = r1.emit(r6, r5)     // Catch: java.util.concurrent.CancellationException -> L4f java.lang.Exception -> L51
            if (r5 != r0) goto L51
        L4e:
            return r0
        L4f:
            r5 = move-exception
            goto L54
        L51:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L54:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: E7.p.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
