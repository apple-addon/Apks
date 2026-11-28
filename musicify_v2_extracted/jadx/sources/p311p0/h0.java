package p311p0;

import U0.c;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$contextMenuAreaModifier$1", f = "TextFieldSelectionManager.kt", l = {BR.isGreyedOut, BR.isHidden}, m = "invokeSuspend", v = 1)
public final class h0 extends i implements p<c, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ long f67618b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p0 f67619c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(p0 p0Var, Continuation<? super h0> continuation) {
        super(2, continuation);
        this.f67619c = p0Var;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        h0 h0Var = new h0(this.f67619c, continuation);
        h0Var.f67618b = ((c) obj).f21743a;
        return h0Var;
    }

    @Override // p308oi.p
    public final Object invoke(c cVar, Continuation<? super Unit> continuation) {
        long j10 = cVar.f21743a;
        h0 h0Var = new h0(this.f67619c, continuation);
        h0Var.f67618b = j10;
        return h0Var.invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004c, code lost:
    
        if (r8.a(r1, r4, r7) == r0) goto L19;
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
            int r1 = r7.f67617a
            p0.p0 r2 = r7.f67619c
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1e
            if (r1 == r4) goto L1a
            if (r1 != r3) goto L12
            p020ai.r.b(r8)
            goto L4f
        L12:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1a:
            p020ai.r.b(r8)
            goto L2e
        L1e:
            p020ai.r.b(r8)
            long r5 = r7.f67618b
            r7.f67618b = r5
            r7.f67617a = r4
            java.lang.Object r8 = r2.s(r7)
            if (r8 != r0) goto L2e
            goto L4e
        L2e:
            kotlin.Pair r8 = p311p0.p0.a(r2)
            if (r8 == 0) goto L4f
            java.lang.Object r1 = r8.component1()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r8 = r8.component2()
            z1.W r8 = (p507z1.W) r8
            long r4 = r8.f86329a
            p0.s r8 = r2.f67667j
            if (r8 == 0) goto L4f
            r7.f67617a = r3
            java.lang.Object r7 = r8.a(r1, r4, r7)
            if (r7 != r0) goto L4f
        L4e:
            return r0
        L4f:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p311p0.h0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
