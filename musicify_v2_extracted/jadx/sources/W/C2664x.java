package W;

import I.C1250l0;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: W.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animatePlacementDelta$1", f = "LazyLayoutItemAnimation.kt", l = {141, BR.foregroundDrawable}, m = "invokeSuspend", v = 1)
public final class C2664x extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public I.E f24636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f24637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C2659s f24638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1250l0 f24639d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f24640e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2664x(C2659s c2659s, C1250l0 c1250l0, long j10, Continuation continuation) {
        super(2, continuation);
        this.f24638c = c2659s;
        this.f24639d = c1250l0;
        this.f24640e = j10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C2664x(this.f24638c, this.f24639d, this.f24640e, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C2664x) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0084, code lost:
    
        if (I.C1231c.c(r8, r9, r1, r11, r14, 4) == r0) goto L28;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r14.f24637b
            W.s r2 = r14.f24638c
            long r3 = r14.f24640e
            r5 = 2
            r6 = 1
            I.c<O1.j, I.p> r7 = r2.f24593o
            if (r1 == 0) goto L25
            if (r1 == r6) goto L1f
            if (r1 != r5) goto L17
            p020ai.r.b(r15)     // Catch: java.util.concurrent.CancellationException -> L8f
            goto L87
        L17:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L1f:
            I.E r1 = r14.f24636a
            p020ai.r.b(r15)     // Catch: java.util.concurrent.CancellationException -> L8f
            goto L5b
        L25:
            p020ai.r.b(r15)
            z0.C0 r15 = r7.f6718d     // Catch: java.util.concurrent.CancellationException -> L8f
            java.lang.Object r15 = r15.getValue()     // Catch: java.util.concurrent.CancellationException -> L8f
            java.lang.Boolean r15 = (java.lang.Boolean) r15     // Catch: java.util.concurrent.CancellationException -> L8f
            boolean r15 = r15.booleanValue()     // Catch: java.util.concurrent.CancellationException -> L8f
            I.l0 r1 = r14.f24639d
            if (r15 == 0) goto L3d
            if (r1 == 0) goto L3b
            goto L3d
        L3b:
            I.l0<O1.j> r1 = W.C2666z.f24648a     // Catch: java.util.concurrent.CancellationException -> L8f
        L3d:
            z0.C0 r15 = r7.f6718d     // Catch: java.util.concurrent.CancellationException -> L8f
            java.lang.Object r15 = r15.getValue()     // Catch: java.util.concurrent.CancellationException -> L8f
            java.lang.Boolean r15 = (java.lang.Boolean) r15     // Catch: java.util.concurrent.CancellationException -> L8f
            boolean r15 = r15.booleanValue()     // Catch: java.util.concurrent.CancellationException -> L8f
            if (r15 != 0) goto L60
            O1.j r15 = new O1.j     // Catch: java.util.concurrent.CancellationException -> L8f
            r15.<init>(r3)     // Catch: java.util.concurrent.CancellationException -> L8f
            r14.f24636a = r1     // Catch: java.util.concurrent.CancellationException -> L8f
            r14.f24637b = r6     // Catch: java.util.concurrent.CancellationException -> L8f
            java.lang.Object r15 = r7.e(r15, r14)     // Catch: java.util.concurrent.CancellationException -> L8f
            if (r15 != r0) goto L5b
            goto L86
        L5b:
            N5.P r15 = r2.f24582c     // Catch: java.util.concurrent.CancellationException -> L8f
            r15.invoke()     // Catch: java.util.concurrent.CancellationException -> L8f
        L60:
            r10 = r1
            java.lang.Object r15 = r7.d()     // Catch: java.util.concurrent.CancellationException -> L8f
            O1.j r15 = (O1.j) r15     // Catch: java.util.concurrent.CancellationException -> L8f
            long r6 = r15.f14400a     // Catch: java.util.concurrent.CancellationException -> L8f
            long r3 = O1.j.c(r6, r3)     // Catch: java.util.concurrent.CancellationException -> L8f
            I.c<O1.j, I.p> r8 = r2.f24593o     // Catch: java.util.concurrent.CancellationException -> L8f
            O1.j r9 = new O1.j     // Catch: java.util.concurrent.CancellationException -> L8f
            r9.<init>(r3)     // Catch: java.util.concurrent.CancellationException -> L8f
            W.w r11 = new W.w     // Catch: java.util.concurrent.CancellationException -> L8f
            r11.<init>()     // Catch: java.util.concurrent.CancellationException -> L8f
            r15 = 0
            r14.f24636a = r15     // Catch: java.util.concurrent.CancellationException -> L8f
            r14.f24637b = r5     // Catch: java.util.concurrent.CancellationException -> L8f
            r13 = 4
            r12 = r14
            java.lang.Object r14 = I.C1231c.c(r8, r9, r10, r11, r12, r13)     // Catch: java.util.concurrent.CancellationException -> L8f
            if (r14 != r0) goto L87
        L86:
            return r0
        L87:
            int r14 = W.C2659s.f24579t     // Catch: java.util.concurrent.CancellationException -> L8f
            r14 = 0
            r2.f(r14)     // Catch: java.util.concurrent.CancellationException -> L8f
            r2.f24586g = r14     // Catch: java.util.concurrent.CancellationException -> L8f
        L8f:
            kotlin.Unit r14 = kotlin.Unit.f62964a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: W.C2664x.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
