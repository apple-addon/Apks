package p311p0;

import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.i;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$contextMenuAreaModifier$2", f = "TextFieldSelectionManager.kt", l = {BR.isPageHeader, BR.isPlayerVisible}, m = "invokeSuspend", v = 1)
public final class i0 extends i implements l<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p0 f67625b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(p0 p0Var, Continuation<? super i0> continuation) {
        super(1, continuation);
        this.f67625b = p0Var;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new i0(this.f67625b, continuation);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((i0) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0048, code lost:
    
        if (r8.c(r1, r5, r7) == r0) goto L19;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f67624a
            p0.p0 r2 = r7.f67625b
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1e
            if (r1 == r4) goto L1a
            if (r1 != r3) goto L12
            p020ai.r.b(r8)
            goto L4b
        L12:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1a:
            p020ai.r.b(r8)
            goto L2a
        L1e:
            p020ai.r.b(r8)
            r7.f67624a = r4
            java.lang.Object r8 = r2.s(r7)
            if (r8 != r0) goto L2a
            goto L4a
        L2a:
            kotlin.Pair r8 = p311p0.p0.a(r2)
            if (r8 == 0) goto L4b
            java.lang.Object r1 = r8.component1()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r8 = r8.component2()
            z1.W r8 = (p507z1.W) r8
            long r5 = r8.f86329a
            p0.s r8 = r2.f67667j
            if (r8 == 0) goto L4b
            r7.f67624a = r3
            java.lang.Object r7 = r8.c(r1, r5, r7)
            if (r7 != r0) goto L4b
        L4a:
            return r0
        L4b:
            r2.f67657C = r4
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p311p0.i0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
