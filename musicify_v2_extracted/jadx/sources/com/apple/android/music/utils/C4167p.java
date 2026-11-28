package com.apple.android.music.utils;

import android.content.Context;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: com.apple.android.music.utils.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.utils.AppUtil$zipAndSendFile$2", f = "AppUtil.kt", l = {1149, 1150}, m = "invokeSuspend")
public final class C4167p extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f51370b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f51371c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4167p(Context context, String str, Continuation continuation) {
        super(2, continuation);
        this.f51370b = str;
        this.f51371c = context;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C4167p(this.f51371c, this.f51370b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C4167p) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0058, code lost:
    
        if (r6 == r0) goto L18;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Throwable {
        /*
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f51369a
            android.content.Context r2 = r6.f51371c
            r3 = 0
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L1f
            if (r1 == r5) goto L1b
            if (r1 != r4) goto L13
            p020ai.r.b(r7)
            goto L5b
        L13:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1b:
            p020ai.r.b(r7)
            goto L3d
        L1f:
            p020ai.r.b(r7)
            com.apple.android.music.utils.i r7 = com.apple.android.music.utils.C4153i.f51285a
            r6.f51369a = r5
            r7.getClass()
            java.io.File r7 = r2.getExternalFilesDir(r3)
            kotlin.jvm.internal.l.d(r7)
            java.lang.String r7 = r7.getAbsolutePath()
            java.lang.String r1 = r6.f51370b
            java.lang.Object r7 = com.apple.android.music.utils.C4153i.F(r1, r7, r6)
            if (r7 != r0) goto L3d
            goto L5a
        L3d:
            java.lang.String r7 = (java.lang.String) r7
            com.apple.android.music.utils.i r1 = com.apple.android.music.utils.C4153i.f51285a
            r6.f51369a = r4
            r1.getClass()
            Xj.c r1 = Nj.Y.f13596a
            Oj.e r1 = Uj.q.f22955a
            com.apple.android.music.utils.k r4 = new com.apple.android.music.utils.k
            r4.<init>(r2, r7, r3)
            java.lang.Object r6 = Nj.C1699g.f(r1, r4, r6)
            if (r6 != r0) goto L56
            goto L58
        L56:
            kotlin.Unit r6 = kotlin.Unit.f62964a
        L58:
            if (r6 != r0) goto L5b
        L5a:
            return r0
        L5b:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.utils.C4167p.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
