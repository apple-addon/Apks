package p024b0;

import U0.c;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.i;
import p251m0.q;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.text.CommonContextMenuAreaKt$CommonContextMenuArea$modifier$1$1", f = "CommonContextMenuArea.kt", l = {82, 83}, m = "invokeSuspend", v = 1)
public final class Y extends i implements p<c, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ long f34437b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f34438c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y(q qVar, Continuation<? super Y> continuation) {
        super(2, continuation);
        this.f34438c = qVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Y y10 = new Y(this.f34438c, continuation);
        y10.f34437b = ((c) obj).f21743a;
        return y10;
    }

    @Override // p308oi.p
    public final Object invoke(c cVar, Continuation<? super Unit> continuation) {
        long j10 = cVar.f21743a;
        Y y10 = new Y(this.f34438c, continuation);
        y10.f34437b = j10;
        return y10.invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0046, code lost:
    
        if (r8.a(r3, r4, r7) == r0) goto L17;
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
            int r1 = r7.f34436a
            r2 = 2
            r3 = 1
            m0.q r4 = r7.f34438c
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            p020ai.r.b(r8)
            goto L49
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
            long r5 = r7.f34437b
            r7.f34437b = r5
            r7.f34436a = r3
            kotlin.Unit r8 = r4.y()
            if (r8 != r0) goto L2e
            goto L48
        L2e:
            p0.s r8 = r4.f64747h
            if (r8 == 0) goto L49
            l0.m1 r1 = r4.f64740a
            k0.b r3 = r1.d()
            java.lang.CharSequence r3 = r3.f61738c
            k0.b r1 = r1.d()
            long r4 = r1.f61739d
            r7.f34436a = r2
            java.lang.Object r7 = r8.a(r3, r4, r7)
            if (r7 != r0) goto L49
        L48:
            return r0
        L49:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p024b0.Y.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
