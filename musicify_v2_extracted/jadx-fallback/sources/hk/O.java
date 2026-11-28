package hk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "kotlinx.serialization.json.internal.JsonTreeReader$readDeepRecursive$1", f = "JsonTreeReader.kt", l = {115}, m = "invokeSuspend")
public final class O extends p150gi.h implements p308oi.q<p020ai.AbstractC2822b<kotlin.Unit, gk.l>, kotlin.Unit, kotlin.coroutines.Continuation<? super gk.l>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f59288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ p020ai.AbstractC2822b f59289b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ hk.Q f59290c;

    public O(hk.Q r1, kotlin.coroutines.Continuation<? super hk.O> r2) {
            r0 = this;
            r0.f59290c = r1
            r1 = 3
            r0.<init>(r1, r2)
            return
    }

    @Override // p308oi.q
    public final java.lang.Object invoke(p020ai.AbstractC2822b<kotlin.Unit, gk.l> r1, kotlin.Unit r2, kotlin.coroutines.Continuation<? super gk.l> r3) {
            r0 = this;
            ai.b r1 = (p020ai.AbstractC2822b) r1
            kotlin.Unit r2 = (kotlin.Unit) r2
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            hk.O r2 = new hk.O
            hk.Q r0 = r0.f59290c
            r2.<init>(r0, r3)
            r2.f59289b = r1
            kotlin.Unit r0 = kotlin.Unit.f62964a
            java.lang.Object r0 = r2.invokeSuspend(r0)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f59288a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r8)
            goto L3d
        Ld:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L15:
            p020ai.r.b(r8)
            ai.b r8 = r7.f59289b
            hk.Q r1 = r7.f59290c
            hk.a r3 = r1.f59298a
            byte r4 = r3.w()
            if (r4 != r2) goto L29
            gk.B r7 = r1.d(r2)
            return r7
        L29:
            r5 = 0
            if (r4 != 0) goto L31
            gk.B r7 = r1.d(r5)
            return r7
        L31:
            r6 = 6
            if (r4 != r6) goto L40
            r7.f59288a = r2
            java.lang.Object r8 = hk.Q.a(r1, r8, r7)
            if (r8 != r0) goto L3d
            return r0
        L3d:
            gk.l r8 = (gk.l) r8
            return r8
        L40:
            r7 = 8
            if (r4 != r7) goto L49
            gk.d r7 = r1.c()
            return r7
        L49:
            java.lang.String r7 = "Can't begin reading element, unexpected token"
            r8 = 0
            hk.AbstractC5019a.r(r3, r7, r5, r8, r6)
            throw r8
    }
}
