package p202ja;

import Nj.G;
import com.apple.android.music.download.g;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.preferences.DownloadPreferencesManager$setDownloadLocationVerifiedBlocking$1", f = "DownloadPreferencesManager.kt", l = {BR.showBottomMargin, BR.showButton, 382, 383}, m = "invokeSuspend")
public final class F extends i implements p<G, Continuation<? super Boolean>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f60463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f60464c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(String str, g gVar, Continuation<? super F> continuation) {
        super(2, continuation);
        this.f60463b = str;
        this.f60464c = gVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new F(this.f60463b, this.f60464c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Boolean> continuation) {
        return ((F) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0061 A[PHI: r9
      0x0061: PHI (r9v8 java.lang.Object) = (r9v7 java.lang.Object), (r9v0 java.lang.Object) binds: [B:21:0x005e, B:11:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:25:0x0067  */
    /* JADX WARN: Code duplicated, block: B:31:0x0086  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0078, code lost:
    
        if (r9 == r0) goto L27;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r8.f60462a
            java.lang.String r2 = r8.f60463b
            com.apple.android.music.download.g r3 = r8.f60464c
            r4 = 4
            r5 = 3
            r6 = 2
            r7 = 1
            if (r1 == 0) goto L2e
            if (r1 == r7) goto L2a
            if (r1 == r6) goto L26
            if (r1 == r5) goto L22
            if (r1 != r4) goto L1a
            p020ai.r.b(r9)
            goto L7b
        L1a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L22:
            p020ai.r.b(r9)
            goto L61
        L26:
            p020ai.r.b(r9)
            goto L4d
        L2a:
            p020ai.r.b(r9)
            goto L3f
        L2e:
            p020ai.r.b(r9)
            ja.J r9 = p202ja.J.f60481a
            r8.f60462a = r7
            r9.getClass()
            java.lang.Object r9 = p202ja.J.i(r2, r8)
            if (r9 != r0) goto L3f
            goto L7a
        L3f:
            ja.J r9 = p202ja.J.f60481a
            r8.f60462a = r6
            r9.getClass()
            java.lang.Object r9 = p202ja.J.j(r3, r8)
            if (r9 != r0) goto L4d
            goto L7a
        L4d:
            ja.J r9 = p202ja.J.f60481a
            r9.getClass()
            ja.E0 r9 = p202ja.J.g()
            O2.e$a<java.lang.String> r1 = p202ja.J.f60482b
            r8.f60462a = r5
            java.lang.Object r9 = r9.f(r1, r8)
            if (r9 != r0) goto L61
            goto L7a
        L61:
            boolean r9 = kotlin.jvm.internal.l.c(r9, r2)
            if (r9 == 0) goto L86
            ja.J r9 = p202ja.J.f60481a
            r9.getClass()
            ja.E0 r9 = p202ja.J.f()
            O2.e$a<java.lang.String> r1 = p202ja.J.f60491k
            r8.f60462a = r4
            java.lang.Object r9 = r9.f(r1, r8)
            if (r9 != r0) goto L7b
        L7a:
            return r0
        L7b:
            java.lang.String r8 = r3.name()
            boolean r8 = kotlin.jvm.internal.l.c(r9, r8)
            if (r8 == 0) goto L86
            goto L87
        L86:
            r7 = 0
        L87:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r7)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p202ja.F.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
