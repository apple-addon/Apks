package Zg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "com.google.firebase.sessions.SessionLifecycleClient$sendLifecycleEvents$1", f = "SessionLifecycleClient.kt", l = {151}, m = "invokeSuspend")
public final class G extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f28468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Zg.F f28469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f28470c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements java.util.Comparator {
        @Override // java.util.Comparator
        public final int compare(T r1, T r2) {
                r0 = this;
                android.os.Message r1 = (android.os.Message) r1
                long r0 = r1.getWhen()
                java.lang.Long r0 = java.lang.Long.valueOf(r0)
                android.os.Message r2 = (android.os.Message) r2
                long r1 = r2.getWhen()
                java.lang.Long r1 = java.lang.Long.valueOf(r1)
                int r0 = com.apple.android.music.library3.librarypin.o.g(r0, r1)
                return r0
        }
    }

    public G(Zg.F r1, java.util.ArrayList r2, kotlin.coroutines.Continuation r3) {
            r0 = this;
            r0.f28469b = r1
            r0.f28470c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            Zg.G r2 = new Zg.G
            java.util.ArrayList r0 = r1.f28470c
            Zg.F r1 = r1.f28469b
            r2.<init>(r1, r0, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Zg.G r0 = (Zg.G) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f28468a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r5)
            goto L23
        Ld:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L15:
            p020ai.r.b(r5)
            ah.a r5 = p019ah.a.f29075a
            r4.f28468a = r2
            java.lang.Object r5 = r5.b(r4)
            if (r5 != r0) goto L23
            return r0
        L23:
            java.util.Map r5 = (java.util.Map) r5
            boolean r0 = r5.isEmpty()
            if (r0 == 0) goto L2d
            goto Lb3
        L2d:
            java.util.Collection r5 = r5.values()
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            boolean r0 = r5 instanceof java.util.Collection
            if (r0 == 0) goto L42
            r0 = r5
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L42
            goto Lb3
        L42:
            java.util.Iterator r5 = r5.iterator()
        L46:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto Lb3
            java.lang.Object r0 = r5.next()
            ah.c r0 = (p019ah.c) r0
            boolean r0 = r0.a()
            if (r0 == 0) goto L46
            java.util.ArrayList r5 = r4.f28470c
            Zg.F r4 = r4.f28469b
            r0 = 2
            android.os.Message r0 = Zg.F.a(r4, r5, r0)
            android.os.Message r5 = Zg.F.a(r4, r5, r2)
            android.os.Message[] r5 = new android.os.Message[]{r0, r5}
            java.util.ArrayList r5 = p042bi.o.v(r5)
            java.util.ArrayList r5 = p042bi.v.Z(r5)
            Zg.G$a r0 = new Zg.G$a
            r0.<init>()
            java.util.List r5 = p042bi.v.E0(r5, r0)
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
        L80:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto Lb3
            java.lang.Object r0 = r5.next()
            android.os.Message r0 = (android.os.Message) r0
            android.os.Messenger r1 = r4.f28463b
            java.util.concurrent.LinkedBlockingDeque<android.os.Message> r2 = r4.f28464c
            if (r1 == 0) goto La4
            int r3 = r0.what     // Catch: android.os.RemoteException -> L98
            r1.send(r0)     // Catch: android.os.RemoteException -> L98
            goto L80
        L98:
            int r1 = r0.what
            boolean r0 = r2.offer(r0)
            if (r0 == 0) goto L80
            r2.size()
            goto L80
        La4:
            boolean r1 = r2.offer(r0)
            if (r1 == 0) goto Lb0
            int r0 = r0.what
            r2.size()
            goto L80
        Lb0:
            int r0 = r0.what
            goto L80
        Lb3:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
