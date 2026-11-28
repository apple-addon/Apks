package Ua;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.shaders.ui.background.PlaylistEditBackgroundKt$PlaylistArtworkProvider$1$1", f = "PlaylistEditBackground.kt", l = {752}, m = "invokeSuspend")
public final class Y extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f22397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f22398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<java.lang.String> f22399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f22400d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<V0.C2558y> f22401e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<android.graphics.Bitmap> f22402f;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.shaders.ui.background.PlaylistEditBackgroundKt$PlaylistArtworkProvider$1$1$1", f = "PlaylistEditBackground.kt", l = {754}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p506z0.InterfaceC7000t0 f22403a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f22404b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p178i6.g f22405c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f22406d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<V0.C2558y> f22407e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0<android.graphics.Bitmap> f22408f;

        public a(p178i6.g r1, int r2, p308oi.a<V0.C2558y> r3, p506z0.InterfaceC7000t0<android.graphics.Bitmap> r4, kotlin.coroutines.Continuation<? super Ua.Y.a> r5) {
                r0 = this;
                r0.f22405c = r1
                r0.f22406d = r2
                r0.f22407e = r3
                r0.f22408f = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                Ua.Y$a r0 = new Ua.Y$a
                oi.a<V0.y> r3 = r6.f22407e
                z0.t0<android.graphics.Bitmap> r4 = r6.f22408f
                i6.g r1 = r6.f22405c
                int r2 = r6.f22406d
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Ua.Y$a r0 = (Ua.Y.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                r10 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r10.f22404b
                r2 = 1
                if (r1 == 0) goto L18
                if (r1 != r2) goto L10
                z0.t0 r0 = r10.f22403a
                p020ai.r.b(r11)
                r9 = r10
                goto L3f
            L10:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L18:
                p020ai.r.b(r11)
                oi.a<V0.y> r11 = r10.f22407e
                java.lang.Object r11 = r11.invoke()
                V0.y r11 = (V0.C2558y) r11
                long r7 = r11.f23313a
                z0.t0<android.graphics.Bitmap> r11 = r10.f22408f
                r10.f22403a = r11
                r10.f22404b = r2
                z0.T r1 = Ua.X.f22387a
                android.graphics.Bitmap$Config r5 = android.graphics.Bitmap.Config.ARGB_8888
                i6.g r3 = r10.f22405c
                int r4 = r10.f22406d
                r6 = 24
                r9 = r10
                java.lang.Object r10 = Ua.X.d(r3, r4, r5, r6, r7, r9)
                if (r10 != r0) goto L3d
                return r0
            L3d:
                r0 = r11
                r11 = r10
            L3f:
                android.graphics.Bitmap r11 = (android.graphics.Bitmap) r11
                z0.T r10 = Ua.X.f22387a
                java.lang.String r10 = "bitmap"
                kotlin.jvm.internal.l.g(r11, r10)
                com.google.android.renderscript.Toolkit r10 = com.google.android.renderscript.Toolkit.f55374a
                r1 = 25
                android.graphics.Bitmap r10 = com.google.android.renderscript.Toolkit.a(r10, r11, r1)
                int r11 = r9.f22406d
                android.graphics.Bitmap r10 = com.google.android.renderscript.Toolkit.b(r10, r11, r11)
                r0.setValue(r10)
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
        }
    }

    public Y(android.content.Context r1, p308oi.a<java.lang.String> r2, int r3, p308oi.a<V0.C2558y> r4, p506z0.InterfaceC7000t0<android.graphics.Bitmap> r5, kotlin.coroutines.Continuation<? super Ua.Y> r6) {
            r0 = this;
            r0.f22398b = r1
            r0.f22399c = r2
            r0.f22400d = r3
            r0.f22401e = r4
            r0.f22402f = r5
            r1 = 2
            r0.<init>(r1, r6)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
            r7 = this;
            Ua.Y r0 = new Ua.Y
            oi.a<V0.y> r4 = r7.f22401e
            z0.t0<android.graphics.Bitmap> r5 = r7.f22402f
            android.content.Context r1 = r7.f22398b
            oi.a<java.lang.String> r2 = r7.f22399c
            int r3 = r7.f22400d
            r6 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Ua.Y r0 = (Ua.Y) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            r9 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r9.f22397a
            r2 = 1
            if (r1 == 0) goto L16
            if (r1 != r2) goto Le
            p020ai.r.b(r10)
            goto L90
        Le:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L16:
            p020ai.r.b(r10)
            i6.g$a r10 = new i6.g$a
            android.content.Context r1 = r9.f22398b
            r10.<init>(r1)
            oi.a<java.lang.String> r1 = r9.f22399c
            java.lang.Object r3 = r1.invoke()
            java.lang.String r3 = (java.lang.String) r3
            boolean r3 = p179i7.a.k(r3)
            if (r3 == 0) goto L3b
            java.lang.Object r3 = r1.invoke()
            java.lang.String r3 = (java.lang.String) r3
            int r4 = r9.f22400d
            java.io.File r3 = p179i7.h.a(r4, r4, r3)
            goto L3f
        L3b:
            java.lang.Object r3 = r1.invoke()
        L3f:
            r10.f59616c = r3
            r3 = 100
            r10.e(r3, r3)
            java.lang.Object r1 = r1.invoke()
            java.lang.String r1 = (java.lang.String) r1
            r10.f59618e = r1
            r10.b(r2)
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r10.l = r1
            oi.a<V0.y> r1 = r9.f22401e
            java.lang.Object r1 = r1.invoke()
            V0.y r1 = (V0.C2558y) r1
            long r3 = r1.f23313a
            z0.T r1 = Ua.X.f22387a
            int r1 = F3.m.L(r3)
            android.graphics.drawable.ColorDrawable r3 = new android.graphics.drawable.ColorDrawable
            r3.<init>(r1)
            r10.f59630r = r3
            r1 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r10.f59629q = r1
            i6.g r4 = r10.a()
            Xj.c r10 = Nj.Y.f13596a
            Xj.b r10 = Xj.b.f26480b
            Ua.Y$a r3 = new Ua.Y$a
            int r5 = r9.f22400d
            oi.a<V0.y> r6 = r9.f22401e
            z0.t0<android.graphics.Bitmap> r7 = r9.f22402f
            r8 = 0
            r3.<init>(r4, r5, r6, r7, r8)
            r9.f22397a = r2
            java.lang.Object r9 = Nj.C1699g.f(r10, r3, r9)
            if (r9 != r0) goto L90
            return r0
        L90:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
