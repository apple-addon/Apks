package p195j3;

import Nj.G;
import android.content.Context;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p506z0.A;
import p506z0.U0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.glance.session.SessionWorkerKt$runSession$3", f = "SessionWorker.kt", l = {BR.inviter_email_id, BR.isAddMusicMode}, m = "invokeSuspend", v = 1)
public final class w extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Throwable f60125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f60126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ A f60127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractC5090j f60128d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f60129e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ U0 f60130f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ G f60131g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(A a10, AbstractC5090j abstractC5090j, Context context, U0 u9, G g10, Continuation continuation) {
        super(2, continuation);
        this.f60127c = a10;
        this.f60128d = abstractC5090j;
        this.f60129e = context;
        this.f60130f = u9;
        this.f60131g = g10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new w(this.f60127c, this.f60128d, this.f60129e, this.f60130f, this.f60131g, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((w) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0038, code lost:
    
        if (r6 == r0) goto L22;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f60126b
            r2 = 1
            android.content.Context r3 = r6.f60129e
            j3.j r4 = r6.f60128d
            r5 = 2
            if (r1 == 0) goto L24
            if (r1 == r2) goto L1e
            if (r1 != r5) goto L16
            java.lang.Throwable r0 = r6.f60125a
            p020ai.r.b(r7)
            goto L53
        L16:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1e:
            p020ai.r.b(r7)     // Catch: java.lang.Throwable -> L22 java.util.concurrent.CancellationException -> L5a
            goto L5a
        L22:
            r7 = move-exception
            goto L3b
        L24:
            p020ai.r.b(r7)
            z0.A r7 = r6.f60127c     // Catch: java.lang.Throwable -> L22 java.util.concurrent.CancellationException -> L5a
            H0.h r1 = r4.f(r3)     // Catch: java.lang.Throwable -> L22 java.util.concurrent.CancellationException -> L5a
            r7.c(r1)     // Catch: java.lang.Throwable -> L22 java.util.concurrent.CancellationException -> L5a
            z0.U0 r7 = r6.f60130f     // Catch: java.lang.Throwable -> L22 java.util.concurrent.CancellationException -> L5a
            r6.f60126b = r2     // Catch: java.lang.Throwable -> L22 java.util.concurrent.CancellationException -> L5a
            java.lang.Object r6 = r7.P(r6)     // Catch: java.lang.Throwable -> L22 java.util.concurrent.CancellationException -> L5a
            if (r6 != r0) goto L5a
            goto L51
        L3b:
            r6.f60125a = r7
            r6.f60126b = r5
            java.util.concurrent.atomic.AtomicBoolean r1 = r4.f60084c
            r1.set(r2)
            kotlin.Unit r1 = r4.c(r3, r7)
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            if (r1 != r2) goto L4d
            goto L4f
        L4d:
            kotlin.Unit r1 = kotlin.Unit.f62964a
        L4f:
            if (r1 != r0) goto L52
        L51:
            return r0
        L52:
            r0 = r7
        L53:
            j3.G r6 = r6.f60131g
            java.lang.String r7 = "Error in recomposition coroutine"
            Nj.H.c(r6, r7, r0)
        L5a:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p195j3.w.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
