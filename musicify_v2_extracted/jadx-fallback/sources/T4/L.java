package T4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.PageFetcherSnapshot$collectAsGenerationalViewportHints$$inlined$simpleFlatMapLatest$1", f = "PageFetcherSnapshot.kt", l = {232, 98}, m = "invokeSuspend")
public final class L extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super T4.C2374y>, java.lang.Integer, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f20863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Qj.InterfaceC1833h f20864b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f20865c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.H f20866d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ T4.D f20867e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Zj.c f20868f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f20869g;

    public L(kotlin.coroutines.Continuation r1, androidx.paging.H r2, T4.D r3) {
            r0 = this;
            r0.f20866d = r2
            r0.f20867e = r3
            r2 = 3
            r0.<init>(r2, r1)
            return
    }

    @Override // p308oi.q
    public final java.lang.Object invoke(Qj.InterfaceC1833h<? super T4.C2374y> r3, java.lang.Integer r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
            r2 = this;
            Qj.h r3 = (Qj.InterfaceC1833h) r3
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            T4.L r0 = new T4.L
            androidx.paging.H r1 = r2.f20866d
            T4.D r2 = r2.f20867e
            r0.<init>(r5, r1, r2)
            r0.f20864b = r3
            r0.f20865c = r4
            kotlin.Unit r2 = kotlin.Unit.f62964a
            java.lang.Object r2 = r0.invokeSuspend(r2)
            return r2
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            r11 = this;
            r0 = 1
            r1 = 2
            T4.D r2 = r11.f20867e
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            int r4 = r11.f20863a
            androidx.paging.H r5 = r11.f20866d
            if (r4 == 0) goto L2b
            if (r4 == r0) goto L1d
            if (r4 != r1) goto L15
            p020ai.r.b(r12)
            goto Lc3
        L15:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L1d:
            int r4 = r11.f20869g
            Zj.c r6 = r11.f20868f
            java.lang.Object r7 = r11.f20865c
            androidx.paging.N$a r7 = (androidx.paging.N.a) r7
            Qj.h r8 = r11.f20864b
            p020ai.r.b(r12)
            goto L4e
        L2b:
            p020ai.r.b(r12)
            Qj.h r8 = r11.f20864b
            java.lang.Object r12 = r11.f20865c
            java.lang.Number r12 = (java.lang.Number) r12
            int r4 = r12.intValue()
            androidx.paging.N$a<Key, Value> r7 = r5.f32522h
            Zj.c r6 = r7.f32592a
            r11.f20864b = r8
            r11.f20865c = r7
            r11.f20868f = r6
            r11.f20869g = r4
            r11.f20863a = r0
            java.lang.Object r12 = r6.a(r11)
            if (r12 != r3) goto L4e
            goto Lc2
        L4e:
            r12 = 0
            androidx.paging.N<Key, Value> r7 = r7.f32593b     // Catch: java.lang.Throwable -> L6b
            androidx.paging.B r7 = r7.l     // Catch: java.lang.Throwable -> L6b
            androidx.paging.x r9 = r7.a(r2)     // Catch: java.lang.Throwable -> L6b
            androidx.paging.x$c r10 = androidx.paging.AbstractC2950x.c.f32876b     // Catch: java.lang.Throwable -> L6b
            boolean r9 = kotlin.jvm.internal.l.c(r9, r10)     // Catch: java.lang.Throwable -> L6b
            r10 = 0
            if (r9 == 0) goto L6d
            T4.y[] r0 = new T4.C2374y[r10]     // Catch: java.lang.Throwable -> L6b
            Qj.i r2 = new Qj.i     // Catch: java.lang.Throwable -> L6b
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L6b
            r6.b(r12)
            goto Lb4
        L6b:
            r11 = move-exception
            goto Lc6
        L6d:
            androidx.paging.x r9 = r7.a(r2)     // Catch: java.lang.Throwable -> L6b
            boolean r9 = r9 instanceof androidx.paging.AbstractC2950x.a     // Catch: java.lang.Throwable -> L6b
            if (r9 != 0) goto L7a
            androidx.paging.x$c r9 = androidx.paging.AbstractC2950x.c.f32877c     // Catch: java.lang.Throwable -> L6b
            r7.b(r2, r9)     // Catch: java.lang.Throwable -> L6b
        L7a:
            kotlin.Unit r7 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L6b
            r6.b(r12)
            androidx.paging.m r5 = r5.f32519e
            r5.getClass()
            java.lang.String r6 = "loadType"
            kotlin.jvm.internal.l.g(r2, r6)
            int[] r6 = androidx.paging.C2940m.c.f32820a
            int r2 = r2.ordinal()
            r2 = r6[r2]
            androidx.paging.m$b r5 = r5.f32813a
            if (r2 == r0) goto La4
            if (r2 != r1) goto L9c
            androidx.paging.m$a r2 = r5.f32817b
            Qj.o0 r2 = r2.f32815b
            goto La8
        L9c:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.String r12 = "invalid load type for hints"
            r11.<init>(r12)
            throw r11
        La4:
            androidx.paging.m$a r2 = r5.f32816a
            Qj.o0 r2 = r2.f32815b
        La8:
            if (r4 != 0) goto Lab
            r0 = r10
        Lab:
            Qj.D r0 = com.apple.android.music.library3.Q0.p(r2, r0)
            T4.O r2 = new T4.O
            r2.<init>(r0, r4)
        Lb4:
            r11.f20864b = r12
            r11.f20865c = r12
            r11.f20868f = r12
            r11.f20863a = r1
            java.lang.Object r11 = com.apple.android.music.library3.Q0.q(r8, r2, r11)
            if (r11 != r3) goto Lc3
        Lc2:
            return r3
        Lc3:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        Lc6:
            r6.b(r12)
            throw r11
    }
}
