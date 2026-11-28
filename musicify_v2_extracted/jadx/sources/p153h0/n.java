package p153h0;

import Nj.G;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuToolbarHandlerNode$show$1", f = "TextContextMenuToolbarHandlerModifier.kt", l = {BR.isAddMusicMode, BR.isAvailable, BR.isButtonEnabled, BR.isButtonEnabled}, m = "invokeSuspend", v = 1)
public final class n extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Throwable f58994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f58995b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o f58996c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p172i0.i f58997d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(o oVar, p172i0.i iVar, Continuation<? super n> continuation) {
        super(2, continuation);
        this.f58996c = oVar;
        this.f58997d = iVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new n(this.f58996c, this.f58997d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((n) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x004f  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0055, code lost:
    
        if (r8.invoke(r7) == r0) goto L37;
     */
    /* JADX WARN: Type inference failed for: r1v1, types: [gi.i, oi.l] */
    /* JADX WARN: Type inference failed for: r8v3, types: [gi.i, oi.l] */
    /* JADX WARN: Type inference failed for: r8v7, types: [gi.i, oi.l] */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.Throwable {
        /*
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f58995b
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            h0.o r6 = r7.f58996c
            if (r1 == 0) goto L30
            if (r1 == r5) goto L2c
            if (r1 == r4) goto L26
            if (r1 == r3) goto L22
            if (r1 == r2) goto L1c
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1c:
            java.lang.Throwable r7 = r7.f58994a
            p020ai.r.b(r8)
            goto L6b
        L22:
            p020ai.r.b(r8)
            goto L58
        L26:
            p020ai.r.b(r8)     // Catch: java.lang.Throwable -> L2a
            goto L4b
        L2a:
            r8 = move-exception
            goto L5b
        L2c:
            p020ai.r.b(r8)     // Catch: java.lang.Throwable -> L2a
            goto L40
        L30:
            p020ai.r.b(r8)
            gi.i r8 = r6.f58999T     // Catch: java.lang.Throwable -> L2a
            if (r8 == 0) goto L40
            r7.f58995b = r5     // Catch: java.lang.Throwable -> L2a
            java.lang.Object r8 = r8.invoke(r7)     // Catch: java.lang.Throwable -> L2a
            if (r8 != r0) goto L40
            goto L69
        L40:
            i0.i r8 = r7.f58997d     // Catch: java.lang.Throwable -> L2a
            r7.f58995b = r4     // Catch: java.lang.Throwable -> L2a
            java.lang.Object r8 = r8.a(r6, r7)     // Catch: java.lang.Throwable -> L2a
            if (r8 != r0) goto L4b
            goto L69
        L4b:
            gi.i r8 = r6.f59000U
            if (r8 == 0) goto L58
            r7.f58995b = r3
            java.lang.Object r7 = r8.invoke(r7)
            if (r7 != r0) goto L58
            goto L69
        L58:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L5b:
            gi.i r1 = r6.f59000U
            if (r1 == 0) goto L6c
            r7.f58994a = r8
            r7.f58995b = r2
            java.lang.Object r7 = r1.invoke(r7)
            if (r7 != r0) goto L6a
        L69:
            return r0
        L6a:
            r7 = r8
        L6b:
            r8 = r7
        L6c:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p153h0.n.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
