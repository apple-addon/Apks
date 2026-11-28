package p297o7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection.mediaapi.controller.CollectionAdapterCallbacksImpl$playPreviewForEntity$1", f = "CollectionAdapterCallbacksImpl.kt", l = {261, 273}, m = "invokeSuspend")
public final class C extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f66885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f66886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p297o7.B f66887c;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.controller.CollectionAdapterCallbacksImpl$playPreviewForEntity$1$1", f = "CollectionAdapterCallbacksImpl.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p297o7.B f66888a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f66889b;

        public a(p297o7.B r1, java.lang.String r2, kotlin.coroutines.Continuation<? super o7.C.a> r3) {
                r0 = this;
                r0.f66888a = r1
                r0.f66889b = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                o7.C$a r2 = new o7.C$a
                o7.B r0 = r1.f66888a
                java.lang.String r1 = r1.f66889b
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                o7.C$a r0 = (o7.C.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                o7.B r2 = r1.f66888a
                b8.c r2 = r2.f66873e
                if (r2 == 0) goto L10
                java.lang.String r1 = r1.f66889b
                r2.a(r1)
            L10:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    public C(com.apple.android.music.mediaapi.models.MediaEntity r1, p297o7.B r2, kotlin.coroutines.Continuation<? super p297o7.C> r3) {
            r0 = this;
            r0.f66886b = r1
            r0.f66887c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            o7.C r2 = new o7.C
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r1.f66886b
            o7.B r1 = r1.f66887c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            o7.C r0 = (p297o7.C) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            r8 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r8.f66885a
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L1f
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            p020ai.r.b(r9)
            goto Lce
        L12:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L1a:
            p020ai.r.b(r9)
            goto L8e
        L1f:
            p020ai.r.b(r9)
            com.apple.android.music.mediaapi.models.MediaEntity r9 = r8.f66886b
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r9.getAttributes()
            if (r1 == 0) goto L3d
            java.util.List r1 = r1.getPreviews()
            if (r1 == 0) goto L3d
            java.lang.Object r1 = p042bi.v.d0(r1)
            com.apple.android.music.mediaapi.models.internals.Preview r1 = (com.apple.android.music.mediaapi.models.internals.Preview) r1
            if (r1 == 0) goto L3d
            java.lang.String r1 = r1.getUrl()
            goto L3e
        L3d:
            r1 = r4
        L3e:
            if (r1 == 0) goto L62
            int r1 = r1.length()
            if (r1 != 0) goto L47
            goto L62
        L47:
            com.apple.android.music.mediaapi.models.internals.Attributes r9 = r9.getAttributes()
            if (r9 == 0) goto L60
            java.util.List r9 = r9.getPreviews()
            if (r9 == 0) goto L60
            java.lang.Object r9 = p042bi.v.d0(r9)
            com.apple.android.music.mediaapi.models.internals.Preview r9 = (com.apple.android.music.mediaapi.models.internals.Preview) r9
            if (r9 == 0) goto L60
            java.lang.String r9 = r9.getUrl()
            goto Lb8
        L60:
            r9 = r4
            goto Lb8
        L62:
            r9.catalogId()
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r1 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            com.apple.android.music.mediaapi.repository.MediaApiRepository r1 = r1.getInstance()
            java.lang.String r5 = r9.getType()
            kotlin.jvm.internal.l.d(r5)
            java.lang.String r9 = r9.catalogId()
            kotlin.jvm.internal.l.d(r9)
            java.util.List r9 = Bd.c.l(r9)
            java.lang.String r6 = "extend[songs]"
            java.lang.String r7 = "preview"
            java.util.Map r6 = F9.d.a(r6, r7)
            r8.f66885a = r3
            java.lang.Object r9 = r1.getEntitiesWithIds(r5, r9, r6, r8)
            if (r9 != r0) goto L8e
            goto Lcd
        L8e:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r9 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r9
            if (r9 == 0) goto L60
            com.apple.android.music.mediaapi.models.MediaEntity[] r9 = r9.getData()
            if (r9 == 0) goto L60
            java.lang.Object r9 = p042bi.n.S(r9)
            com.apple.android.music.mediaapi.models.MediaEntity r9 = (com.apple.android.music.mediaapi.models.MediaEntity) r9
            if (r9 == 0) goto L60
            com.apple.android.music.mediaapi.models.internals.Attributes r9 = r9.getAttributes()
            if (r9 == 0) goto L60
            java.util.List r9 = r9.getPreviews()
            if (r9 == 0) goto L60
            java.lang.Object r9 = p042bi.v.d0(r9)
            com.apple.android.music.mediaapi.models.internals.Preview r9 = (com.apple.android.music.mediaapi.models.internals.Preview) r9
            if (r9 == 0) goto L60
            java.lang.String r9 = r9.getUrl()
        Lb8:
            if (r9 == 0) goto Lce
            Xj.c r1 = Nj.Y.f13596a
            Oj.e r1 = Uj.q.f22955a
            o7.C$a r3 = new o7.C$a
            o7.B r5 = r8.f66887c
            r3.<init>(r5, r9, r4)
            r8.f66885a = r2
            java.lang.Object r8 = Nj.C1699g.f(r1, r3, r8)
            if (r8 != r0) goto Lce
        Lcd:
            return r0
        Lce:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
