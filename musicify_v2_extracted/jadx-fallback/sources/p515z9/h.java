package p515z9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.mediaapi.others.SuspendableUtilsKt$asFlow$1", f = "SuspendableUtils.kt", l = {146}, m = "invokeSuspend")
public final class h extends p150gi.i implements p308oi.p<Pj.t<java.lang.Object>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f87308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f87309b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p522zh.i f87310c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends Sh.a<java.lang.Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Pj.t<java.lang.Object> f87311b;

        public a(Pj.t<java.lang.Object> r1) {
                r0 = this;
                r0.f87311b = r1
                r0.<init>()
                return
        }

        @Override // p522zh.k
        public final void b() {
                r1 = this;
                r0 = 0
                Pj.t<java.lang.Object> r1 = r1.f87311b
                r1.H(r0)
                return
        }

        @Override // p522zh.k
        public final void c(java.lang.Object r2) {
                r1 = this;
                java.lang.String r0 = "t"
                kotlin.jvm.internal.l.g(r2, r0)
                Pj.t<java.lang.Object> r1 = r1.f87311b     // Catch: java.lang.InterruptedException -> La
                Ij.b.i(r1, r2)     // Catch: java.lang.InterruptedException -> La
            La:
                return
        }

        @Override // p522zh.k
        public final void onError(java.lang.Throwable r2) {
                r1 = this;
                java.lang.String r0 = "e"
                kotlin.jvm.internal.l.g(r2, r0)
                Pj.t<java.lang.Object> r1 = r1.f87311b
                r1.H(r2)
                return
        }
    }

    public h(p522zh.i r1, kotlin.coroutines.Continuation r2) {
            r0 = this;
            r0.f87310c = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            z9.h r0 = new z9.h
            zh.i r1 = r1.f87310c
            r0.<init>(r1, r3)
            r0.f87309b = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Pj.t<java.lang.Object> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Pj.t r1 = (Pj.t) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            z9.h r0 = (p515z9.h) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f87308a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r6)
            goto L35
        Ld:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L15:
            p020ai.r.b(r6)
            java.lang.Object r6 = r5.f87309b
            Pj.t r6 = (Pj.t) r6
            z9.h$a r1 = new z9.h$a
            r1.<init>(r6)
            zh.i r3 = r5.f87310c
            r3.d(r1)
            X8.t r3 = new X8.t
            r4 = 7
            r3.<init>(r1, r4)
            r5.f87308a = r2
            java.lang.Object r5 = Pj.r.a(r6, r3, r5)
            if (r5 != r0) goto L35
            return r0
        L35:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
