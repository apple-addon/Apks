package com.apple.android.music.player;

/* JADX INFO: renamed from: com.apple.android.music.player.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.MediaSessionManager$joinMediaRemoteSession$1", f = "MediaSessionManager.kt", l = {}, m = "invokeSuspend")
public final class C3958o0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f47039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f47040b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f47041c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f47042d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f47043e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.C3946m0 f47044f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f47045g;

    public C3958o0(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, com.apple.android.music.player.C3946m0 r6, java.lang.String r7, kotlin.coroutines.Continuation<? super com.apple.android.music.player.C3958o0> r8) {
            r0 = this;
            r0.f47039a = r1
            r0.f47040b = r2
            r0.f47041c = r3
            r0.f47042d = r4
            r0.f47043e = r5
            r0.f47044f = r6
            r0.f47045g = r7
            r1 = 2
            r0.<init>(r1, r8)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r10, kotlin.coroutines.Continuation<?> r11) {
            r9 = this;
            com.apple.android.music.player.o0 r0 = new com.apple.android.music.player.o0
            com.apple.android.music.player.m0 r6 = r9.f47044f
            java.lang.String r7 = r9.f47045g
            java.lang.String r1 = r9.f47039a
            java.lang.String r2 = r9.f47040b
            java.lang.String r3 = r9.f47041c
            java.lang.String r4 = r9.f47042d
            java.lang.String r5 = r9.f47043e
            r8 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.player.o0 r0 = (com.apple.android.music.player.C3958o0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            r12 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r13)
            com.apple.android.music.player.m0 r13 = r12.f47044f
            Y9.f r0 = r13.f46993i
            if (r0 == 0) goto Le
            r0.release()
        Le:
            r0 = 0
            r13.f46993i = r0
            Y9.f r0 = new Y9.f
            android.os.Handler r1 = r13.f46985a
            r0.<init>(r1)
            java.util.concurrent.CopyOnWriteArrayList<com.apple.android.music.player.m0$c> r1 = r13.f46996m
            java.util.Iterator r1 = r1.iterator()
        L1e:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L2e
            java.lang.Object r2 = r1.next()
            com.apple.android.music.player.m0$c r2 = (com.apple.android.music.player.C3946m0.c) r2
            r2.g(r0)
            goto L1e
        L2e:
            r13.f46993i = r0
            lb.a r0 = Oc.c.h()
            java.lang.String r0 = r0.d()
            lb.a r1 = Oc.c.h()
            java.lang.String r9 = r1.c()
            pa.a r2 = new pa.a
            java.lang.String r1 = ""
            java.lang.String r3 = r12.f47042d
            if (r3 != 0) goto L4a
            r5 = r1
            goto L4b
        L4a:
            r5 = r3
        L4b:
            java.lang.String r3 = r12.f47041c
            if (r3 != 0) goto L51
            r6 = r1
            goto L52
        L51:
            r6 = r3
        L52:
            java.util.UUID r7 = java.util.UUID.randomUUID()
            java.lang.String r3 = "randomUUID(...)"
            kotlin.jvm.internal.l.f(r7, r3)
            if (r0 != 0) goto L5f
            r8 = r1
            goto L60
        L5f:
            r8 = r0
        L60:
            java.lang.String r0 = r12.f47043e
            if (r0 != 0) goto L66
            r10 = r1
            goto L67
        L66:
            r10 = r0
        L67:
            java.lang.String r0 = r12.f47045g
            if (r0 != 0) goto L6d
            r11 = r1
            goto L6e
        L6d:
            r11 = r0
        L6e:
            java.lang.String r3 = r12.f47039a
            java.lang.String r4 = r12.f47040b
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            Y9.f r12 = r13.f46993i
            if (r12 == 0) goto L8b
            r2.toString()
            r13 = 0
            r12.f26828j = r13
            pa.e r12 = r12.f26825f
            if (r12 == 0) goto L8b
            r2.toString()
            sa.f r12 = r12.f68229e
            r12.b(r2)
        L8b:
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
    }
}
