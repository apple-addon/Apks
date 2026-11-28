package com.apple.android.music.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.utils.TimingUtils$Companion$createDebouncedUntilLast$1$1", f = "TimingUtils.kt", l = {36}, m = "invokeSuspend")
public final class Y0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f51208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<java.lang.Object, kotlin.Unit> f51209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f51210d;

    public Y0(long r1, p308oi.l<java.lang.Object, kotlin.Unit> r3, java.lang.Object r4, kotlin.coroutines.Continuation<? super com.apple.android.music.utils.Y0> r5) {
            r0 = this;
            r0.f51208b = r1
            r0.f51209c = r3
            r0.f51210d = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            com.apple.android.music.utils.Y0 r0 = new com.apple.android.music.utils.Y0
            oi.l<java.lang.Object, kotlin.Unit> r3 = r6.f51209c
            java.lang.Object r4 = r6.f51210d
            long r1 = r6.f51208b
            r5 = r8
            r0.<init>(r1, r3, r4, r5)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.utils.Y0 r0 = (com.apple.android.music.utils.Y0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f51207a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            goto L23
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            r3.f51207a = r2
            long r1 = r3.f51208b
            java.lang.Object r4 = Nj.S.b(r1, r3)
            if (r4 != r0) goto L23
            return r0
        L23:
            oi.l<java.lang.Object, kotlin.Unit> r4 = r3.f51209c
            java.lang.Object r3 = r3.f51210d
            r4.invoke(r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
