package I9;

import Nj.G;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$queryAnthemChannel$1$1", f = "MediaApiPlaylistSessionImpl.kt", l = {1745, BR.imageAspectRatio}, m = "invokeSuspend")
public final class o extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Pj.v f7502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Pj.j f7503b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7504c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Pj.c f7505d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(Pj.c cVar, Continuation continuation) {
        super(2, continuation);
        this.f7505d = cVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new o(this.f7505d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((o) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    /* JADX WARN: Code duplicated, block: B:21:0x003e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0049 A[Catch: all -> 0x0015, TryCatch #0 {all -> 0x0015, blocks: (B:7:0x0010, B:18:0x0031, B:22:0x0041, B:24:0x0049, B:27:0x005c, B:14:0x0023, B:17:0x002c), top: B:34:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x005c A[Catch: all -> 0x0015, TRY_LEAVE, TryCatch #0 {all -> 0x0015, blocks: (B:7:0x0010, B:18:0x0031, B:22:0x0041, B:24:0x0049, B:27:0x005c, B:14:0x0023, B:17:0x002c), top: B:34:0x0006 }] */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0059, code lost:
    
        if (r7.L(r6) == r0) goto L26;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0059 -> B:8:0x0013). Please report as a decompilation issue!!! */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f7504c
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L27
            if (r1 == r3) goto L1f
            if (r1 != r2) goto L17
            Pj.j r1 = r6.f7503b
            Pj.v r4 = r6.f7502a
            p020ai.r.b(r7)     // Catch: java.lang.Throwable -> L15
        L13:
            r7 = r1
            goto L31
        L15:
            r6 = move-exception
            goto L65
        L17:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1f:
            Pj.j r1 = r6.f7503b
            Pj.v r4 = r6.f7502a
            p020ai.r.b(r7)     // Catch: java.lang.Throwable -> L15
            goto L41
        L27:
            p020ai.r.b(r7)
            Pj.c r4 = r6.f7505d
            Pj.c$a r7 = new Pj.c$a     // Catch: java.lang.Throwable -> L15
            r7.<init>()     // Catch: java.lang.Throwable -> L15
        L31:
            r6.f7502a = r4     // Catch: java.lang.Throwable -> L15
            r6.f7503b = r7     // Catch: java.lang.Throwable -> L15
            r6.f7504c = r3     // Catch: java.lang.Throwable -> L15
            java.lang.Object r1 = r7.a(r6)     // Catch: java.lang.Throwable -> L15
            if (r1 != r0) goto L3e
            goto L5b
        L3e:
            r5 = r1
            r1 = r7
            r7 = r5
        L41:
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Throwable -> L15
            boolean r7 = r7.booleanValue()     // Catch: java.lang.Throwable -> L15
            if (r7 == 0) goto L5c
            java.lang.Object r7 = r1.next()     // Catch: java.lang.Throwable -> L15
            Nj.r0 r7 = (Nj.InterfaceC1721r0) r7     // Catch: java.lang.Throwable -> L15
            r6.f7502a = r4     // Catch: java.lang.Throwable -> L15
            r6.f7503b = r1     // Catch: java.lang.Throwable -> L15
            r6.f7504c = r2     // Catch: java.lang.Throwable -> L15
            java.lang.Object r7 = r7.L(r6)     // Catch: java.lang.Throwable -> L15
            if (r7 != r0) goto L13
        L5b:
            return r0
        L5c:
            kotlin.Unit r6 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L15
            r6 = 0
            r4.a(r6)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L65:
            throw r6     // Catch: java.lang.Throwable -> L66
        L66:
            r7 = move-exception
            Ij.b.c(r4, r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: I9.o.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
