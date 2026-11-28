package p123fc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.utils.expressions.Expression9Kt$Expression9$1$1", f = "Expression9.kt", l = {67}, m = "invokeSuspend")
public final class j extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f58104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f58105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f58106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Y0.e f58107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<android.graphics.Bitmap, kotlin.Unit> f58108e;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.utils.expressions.Expression9Kt$Expression9$1$1$2", f = "Expression9.kt", l = {71}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f58109a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Y0.e f58110b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<android.graphics.Bitmap, kotlin.Unit> f58111c;

        public a(Y0.e r1, p308oi.l r2, kotlin.coroutines.Continuation r3) {
                r0 = this;
                r0.f58110b = r1
                r0.f58111c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                fc.j$a r2 = new fc.j$a
                oi.l<android.graphics.Bitmap, kotlin.Unit> r0 = r1.f58111c
                Y0.e r1 = r1.f58110b
                r2.<init>(r1, r0, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                fc.j$a r0 = (fc.j.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                r8 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r8.f58109a
                oi.l<android.graphics.Bitmap, kotlin.Unit> r2 = r8.f58111c
                r3 = 1
                if (r1 == 0) goto L17
                if (r1 != r3) goto Lf
                p020ai.r.b(r9)
                goto L37
            Lf:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L17:
                p020ai.r.b(r9)
                Y0.e r9 = r8.f58110b
                long r4 = r9.f26561u
                r1 = 32
                long r6 = r4 >> r1
                int r1 = (int) r6
                if (r1 <= 0) goto L41
                r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
                long r4 = r4 & r6
                int r1 = (int) r4
                if (r1 <= 0) goto L41
                r8.f58109a = r3
                java.lang.Object r9 = r9.l(r8)
                if (r9 != r0) goto L37
                return r0
            L37:
                V0.O r9 = (V0.O) r9
                android.graphics.Bitmap r8 = V0.C2542h.a(r9)
                r2.invoke(r8)
                goto L4e
            L41:
                r8 = 1156333568(0x44ec4000, float:1890.0)
                int r8 = (int) r8
                android.graphics.Bitmap$Config r9 = android.graphics.Bitmap.Config.ARGB_8888
                android.graphics.Bitmap r8 = android.graphics.Bitmap.createBitmap(r8, r8, r9)
                r2.invoke(r8)
            L4e:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    public j(boolean r1, Y0.e r2, p308oi.l r3, kotlin.coroutines.Continuation r4) {
            r0 = this;
            r0.f58106c = r1
            r0.f58107d = r2
            r0.f58108e = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            fc.j r0 = new fc.j
            boolean r1 = r3.f58106c
            Y0.e r2 = r3.f58107d
            oi.l<android.graphics.Bitmap, kotlin.Unit> r3 = r3.f58108e
            r0.<init>(r1, r2, r3, r5)
            r0.f58105b = r4
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            fc.j r0 = (p123fc.j) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f58104a
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            java.lang.Object r0 = r4.f58105b
            Nj.G r0 = (Nj.G) r0
            p020ai.r.b(r5)
            goto L3e
        L11:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L19:
            p020ai.r.b(r5)
            java.lang.Object r5 = r4.f58105b
            Nj.G r5 = (Nj.G) r5
            boolean r1 = r4.f58106c
            if (r1 == 0) goto L50
            Sa.y r1 = new Sa.y
            r3 = 3
            r1.<init>(r3)
            r4.f58105b = r5
            r4.f58104a = r2
            ei.e r2 = r4.getContext()
            z0.k0 r2 = p506z0.C6987m0.a(r2)
            java.lang.Object r1 = r2.o(r1, r4)
            if (r1 != r0) goto L3d
            return r0
        L3d:
            r0 = r5
        L3e:
            Xj.c r5 = Nj.Y.f13596a
            Xj.b r5 = Xj.b.f26480b
            fc.j$a r1 = new fc.j$a
            Y0.e r2 = r4.f58107d
            oi.l<android.graphics.Bitmap, kotlin.Unit> r4 = r4.f58108e
            r3 = 0
            r1.<init>(r2, r4, r3)
            r4 = 2
            Nj.C1699g.c(r0, r5, r3, r1, r4)
        L50:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
