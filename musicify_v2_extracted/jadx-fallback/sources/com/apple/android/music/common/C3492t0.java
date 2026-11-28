package com.apple.android.music.common;

/* JADX INFO: renamed from: com.apple.android.music.common.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C3492t0 extends com.apple.android.music.common.r implements com.apple.android.music.common.S0 {

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final /* synthetic */ int f41767Y = 0;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final p020ai.t f41768T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public java.util.LinkedHashMap f41769U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public java.lang.String f41770V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public com.apple.android.music.mediaapi.models.MediaEntity f41771W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public boolean f41772X;

    /* JADX INFO: renamed from: com.apple.android.music.common.t0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Dh.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ android.os.Bundle f41773a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<android.os.Bundle, java.lang.Object> f41774b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.C3492t0 f41775c;

        public a(android.os.Bundle r1, p308oi.l<? super android.os.Bundle, ? extends java.lang.Object> r2, com.apple.android.music.common.C3492t0 r3) {
                r0 = this;
                r0.<init>()
                r0.f41773a = r1
                r0.f41774b = r2
                r0.f41775c = r3
                return
        }

        @Override // Dh.e
        public final void accept(java.lang.Object r5) {
                r4 = this;
                com.apple.android.medialibrary.results.l r5 = (com.apple.android.medialibrary.results.l) r5
                java.lang.String r0 = "results"
                kotlin.jvm.internal.l.g(r5, r0)
                int r0 = r5.getItemCount()
                android.os.Bundle r1 = r4.f41773a
                if (r0 <= 0) goto L26
                r0 = 0
                com.apple.android.music.model.CollectionItemView r5 = r5.getItemAtIndex(r0)
                long r2 = r5.getPersistentId()
                java.lang.String r0 = "KEY_PERSISTENT_ID"
                r1.putLong(r0, r2)
                java.lang.String r0 = "adamId"
                java.lang.String r5 = r5.getId()
                r1.putString(r0, r5)
            L26:
                oi.l<android.os.Bundle, java.lang.Object> r5 = r4.f41774b     // Catch: java.lang.Exception -> L2c
                r5.invoke(r1)     // Catch: java.lang.Exception -> L2c
                goto L30
            L2c:
                r5 = move-exception
                r5.getMessage()
            L30:
                com.apple.android.music.common.t0 r4 = r4.f41775c
                ai.t r4 = r4.f41768T
                java.lang.Object r4 = r4.getValue()
                Ah.a r4 = (Ah.a) r4
                r4.d()
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.t0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements Dh.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.C3492t0 f41776a;

        public b(com.apple.android.music.common.C3492t0 r1) {
                r0 = this;
                r0.<init>()
                r0.f41776a = r1
                return
        }

        @Override // Dh.e
        public final void accept(java.lang.Object r2) {
                r1 = this;
                java.lang.Throwable r2 = (java.lang.Throwable) r2
                java.lang.String r0 = "throwable"
                kotlin.jvm.internal.l.g(r2, r0)
                r2.getMessage()
                com.apple.android.music.common.t0 r1 = r1.f41776a
                ai.t r1 = r1.f41768T
                java.lang.Object r1 = r1.getValue()
                Ah.a r1 = (Ah.a) r1
                r1.d()
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.t0$c */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.MediaEntityViewController$onItemClicked$4", f = "MediaEntityViewController.kt", l = {264}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41777a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.C3492t0 f41778b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.model.CollectionItemView f41779c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ android.view.View f41780d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f41781e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.actionsheet.J f41782f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ android.os.Bundle f41783g;

        public c(com.apple.android.music.common.C3492t0 r1, com.apple.android.music.model.CollectionItemView r2, android.view.View r3, int r4, com.apple.android.music.common.actionsheet.J r5, android.os.Bundle r6, kotlin.coroutines.Continuation<? super com.apple.android.music.common.C3492t0.c> r7) {
                r0 = this;
                r0.f41778b = r1
                r0.f41779c = r2
                r0.f41780d = r3
                r0.f41781e = r4
                r0.f41782f = r5
                r0.f41783g = r6
                r1 = 2
                r0.<init>(r1, r7)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r9, kotlin.coroutines.Continuation<?> r10) {
                r8 = this;
                com.apple.android.music.common.t0$c r0 = new com.apple.android.music.common.t0$c
                com.apple.android.music.common.actionsheet.J r5 = r8.f41782f
                android.os.Bundle r6 = r8.f41783g
                com.apple.android.music.common.t0 r1 = r8.f41778b
                com.apple.android.music.model.CollectionItemView r2 = r8.f41779c
                android.view.View r3 = r8.f41780d
                int r4 = r8.f41781e
                r7 = r10
                r0.<init>(r1, r2, r3, r4, r5, r6, r7)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.t0$c r0 = (com.apple.android.music.common.C3492t0.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f41777a
                com.apple.android.music.model.CollectionItemView r2 = r5.f41779c
                r3 = 1
                com.apple.android.music.common.t0 r4 = r5.f41778b
                if (r1 == 0) goto L19
                if (r1 != r3) goto L11
                p020ai.r.b(r6)
                goto L25
            L11:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L19:
                p020ai.r.b(r6)
                r5.f41777a = r3
                java.io.Serializable r6 = com.apple.android.music.common.C3492t0.w0(r4, r2, r5)
                if (r6 != r0) goto L25
                return r0
            L25:
                com.apple.android.music.mediaapi.models.MediaEntity r6 = (com.apple.android.music.mediaapi.models.MediaEntity) r6
                int r0 = r5.f41781e
                android.view.View r1 = r5.f41780d
                if (r6 == 0) goto L38
                boolean r3 = r6 instanceof com.apple.android.music.mediaapi.models.Multiroom
                if (r3 == 0) goto L32
                goto L38
            L32:
                android.os.Bundle r5 = r5.f41783g
                r4.j(r6, r1, r0, r5)
                goto L3d
            L38:
                com.apple.android.music.common.actionsheet.J r5 = r5.f41782f
                r4.a0(r2, r1, r0, r5)
            L3d:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    public C3492t0(android.content.Context r2, p318p7.a r3) {
            r1 = this;
            java.lang.String r0 = "ctx"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2, r3)
            Sa.g r2 = new Sa.g
            r3 = 1
            r2.<init>(r3)
            ai.t r2 = p020ai.l.b(r2)
            r1.f41768T = r2
            return
    }

    public static final java.io.Serializable w0(com.apple.android.music.common.C3492t0 r8, com.apple.android.music.model.CollectionItemView r9, p150gi.c r10) {
            r8.getClass()
            boolean r0 = r10 instanceof com.apple.android.music.common.C3481n0
            if (r0 == 0) goto L16
            r0 = r10
            com.apple.android.music.common.n0 r0 = (com.apple.android.music.common.C3481n0) r0
            int r1 = r0.f41675c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f41675c = r1
            goto L1b
        L16:
            com.apple.android.music.common.n0 r0 = new com.apple.android.music.common.n0
            r0.<init>(r8, r10)
        L1b:
            java.lang.Object r10 = r0.f41673a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f41675c
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            p020ai.r.b(r10)
            goto Lda
        L2c:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L34:
            p020ai.r.b(r10)
            if (r9 == 0) goto Lee
            int r10 = r9.getContentType()
            r2 = 15
            if (r10 != r2) goto Lee
            java.lang.String r10 = r9.getUrl()
            if (r10 == 0) goto Lee
            int r10 = r10.length()
            if (r10 != 0) goto L4f
            goto Lee
        L4f:
            com.apple.android.music.common.activity.BaseActivity r10 = r8.K()
            java.lang.String r9 = r9.getUrl()
            java.lang.String r2 = "getUrl(...)"
            kotlin.jvm.internal.l.f(r9, r2)
            android.net.Uri r9 = android.net.Uri.parse(r9)
            M9.s$a r9 = com.apple.android.music.utils.c1.a(r10, r9, r3)
            android.os.Bundle r9 = r9.f12367a
            java.lang.String r10 = "is_store_page_intent"
            r2 = 0
            boolean r10 = r9.getBoolean(r10, r2)
            if (r10 != 0) goto Lee
            com.apple.android.music.common.activity.BaseActivity r8 = r8.K()
            boolean r10 = r8 instanceof com.apple.android.music.common.activity.TopNavigationActivity
            if (r10 == 0) goto L7a
            com.apple.android.music.common.activity.TopNavigationActivity r8 = (com.apple.android.music.common.activity.TopNavigationActivity) r8
            goto L7b
        L7a:
            r8 = r4
        L7b:
            if (r8 == 0) goto Lee
            com.apple.android.music.common.BaseActivityFragment r8 = r8.Y0()
            if (r8 == 0) goto Lee
            com.apple.android.music.common.o0 r10 = new com.apple.android.music.common.o0
            r2 = 0
            r10.<init>(r8, r2)
            ai.m r2 = p020ai.m.NONE
            com.apple.android.music.common.p0 r5 = new com.apple.android.music.common.p0
            r5.<init>(r10)
            ai.k r10 = p020ai.l.a(r2, r5)
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.room.MultiRoomVM> r5 = com.apple.android.music.room.MultiRoomVM.class
            vi.d r2 = r2.b(r5)
            com.apple.android.music.common.q0 r5 = new com.apple.android.music.common.q0
            r6 = 0
            r5.<init>(r10, r6)
            com.apple.android.music.common.r0 r6 = new com.apple.android.music.common.r0
            r6.<init>(r10)
            com.apple.android.music.common.s0 r7 = new com.apple.android.music.common.s0
            r7.<init>(r8, r10)
            androidx.lifecycle.d0 r8 = androidx.fragment.app.a0.a(r8, r2, r5, r6, r7)
            java.lang.Object r10 = r8.getValue()
            com.apple.android.music.room.MultiRoomVM r10 = (com.apple.android.music.room.MultiRoomVM) r10
            java.lang.String r2 = "url"
            java.lang.String r9 = r9.getString(r2)
            r10.setRoomUrl(r9)
            androidx.lifecycle.MutableLiveData r9 = new androidx.lifecycle.MutableLiveData
            r9.<init>()
            java.lang.Object r8 = r8.getValue()
            com.apple.android.music.room.MultiRoomVM r8 = (com.apple.android.music.room.MultiRoomVM) r8
            r8.loadData(r9)
            Qj.g r8 = androidx.lifecycle.C2916n.a(r9)
            r0.f41675c = r3
            java.lang.Object r10 = com.apple.android.music.library3.Q0.x(r8, r0)
            if (r10 != r1) goto Lda
            return r1
        Lda:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r10 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r10
            if (r10 == 0) goto Leb
            com.apple.android.music.mediaapi.models.MediaEntity[] r8 = r10.getData()
            if (r8 == 0) goto Leb
            java.lang.Object r8 = p042bi.n.S(r8)
            r4 = r8
            com.apple.android.music.mediaapi.models.MediaEntity r4 = (com.apple.android.music.mediaapi.models.MediaEntity) r4
        Leb:
            java.util.Objects.toString(r4)
        Lee:
            return r4
    }

    public static java.util.LinkedHashMap x0(com.apple.android.music.mediaapi.models.MediaEntity r4, java.lang.String r5, java.lang.String r6, java.lang.String r7) {
            java.lang.String r0 = r4.getKind()
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r2 = "kind"
            r1.<init>(r2, r0)
            kotlin.Pair r0 = new kotlin.Pair
            java.lang.String r2 = "locationType"
            r0.<init>(r2, r5)
            com.apple.android.music.mediaapi.models.internals.EditorialCard r5 = r4.getEditorialCard()
            if (r5 == 0) goto L1e
            java.lang.String r5 = r5.getExplanation()
            if (r5 != 0) goto L22
        L1e:
            java.lang.String r5 = r4.getExplanation()
        L22:
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r3 = "heading"
            r2.<init>(r3, r5)
            java.lang.String r5 = r4.getDescription()
            if (r5 != 0) goto L33
            java.lang.String r5 = r4.getSubtitle()
        L33:
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.String r3 = "description"
            r4.<init>(r3, r5)
            kotlin.Pair[] r4 = new kotlin.Pair[]{r1, r0, r2, r4}
            java.util.LinkedHashMap r4 = p042bi.H.t(r4)
            if (r6 == 0) goto L49
            java.lang.String r5 = "name"
            r4.put(r5, r6)
        L49:
            if (r7 == 0) goto L50
            java.lang.String r5 = "id"
            r4.put(r5, r7)
        L50:
            return r4
    }

    public static int z0(com.apple.android.music.mediaapi.models.MediaEntity[] r3, java.lang.String[] r4, boolean r5) {
            r0 = 0
            if (r4 == 0) goto L8
            int r4 = r4.length
            r1 = 1
            if (r4 != r1) goto L8
            goto La
        L8:
            if (r5 == 0) goto L19
        La:
            if (r3 == 0) goto L34
            java.lang.Object r3 = p042bi.n.S(r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            if (r3 == 0) goto L34
            int r3 = r3.getContentType()
            return r3
        L19:
            if (r3 == 0) goto L34
            int r4 = r3.length
            r5 = r0
            r1 = r5
        L1e:
            if (r5 >= r4) goto L33
            r2 = r3[r5]
            if (r1 != 0) goto L29
            int r1 = r2.getContentType()
            goto L30
        L29:
            int r2 = r2.getContentType()
            if (r1 == r2) goto L30
            goto L34
        L30:
            int r5 = r5 + 1
            goto L1e
        L33:
            return r1
        L34:
            return r0
    }

    @Override // com.apple.android.music.common.S0
    public final void A(com.apple.android.music.mediaapi.models.MediaEntity r14, android.view.View r15) {
            r13 = this;
            r0 = 1
            java.lang.String r1 = "item"
            kotlin.jvm.internal.l.g(r14, r1)
            int r1 = r14.getContentType()
            r7 = 0
            r2 = 3
            r3 = 0
            if (r1 == r2) goto L2ba
            r2 = 4
            java.lang.String r4 = "titleOfPage"
            java.lang.String r5 = "key_profile_id"
            if (r1 == r2) goto L1c1
            r2 = 13
            if (r1 == r2) goto L134
            r2 = 37
            r8 = 54
            if (r1 == r2) goto Leb
            r2 = 48
            if (r1 == r2) goto L3c
            if (r1 == r8) goto Leb
            java.lang.Class r0 = r14.getClass()
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            vi.d r0 = r1.b(r0)
            r0.i()
            java.lang.Throwable r0 = new java.lang.Throwable
            r0.<init>()
            r0.fillInStackTrace()
            return
        L3c:
            java.util.Map r1 = r14.getRelationships()
            if (r1 == 0) goto L59
            java.lang.String r2 = "room"
            java.lang.Object r1 = r1.get(r2)
            com.apple.android.music.mediaapi.models.internals.Relationship r1 = (com.apple.android.music.mediaapi.models.internals.Relationship) r1
            if (r1 == 0) goto L59
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r1.getEntities()
            if (r1 == 0) goto L59
            java.lang.Object r1 = p042bi.n.S(r1)
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            goto L5a
        L59:
            r1 = r7
        L5a:
            java.util.Map r2 = r14.getRelationships()
            java.lang.String r4 = "contents"
            if (r2 == 0) goto L7b
            java.lang.Object r2 = r2.get(r4)
            com.apple.android.music.mediaapi.models.internals.Relationship r2 = (com.apple.android.music.mediaapi.models.internals.Relationship) r2
            if (r2 == 0) goto L7b
            com.apple.android.music.mediaapi.models.internals.Meta r2 = r2.getMeta()
            if (r2 == 0) goto L7b
            com.apple.android.music.mediaapi.models.internals.Metrics r2 = r2.getMetrics()
            if (r2 == 0) goto L7b
            java.lang.String r2 = r2.getRecoId()
            goto L7c
        L7b:
            r2 = r7
        L7c:
            if (r1 == 0) goto Le7
            java.util.Map r5 = r14.getRelationships()
            if (r5 == 0) goto L91
            java.lang.Object r4 = r5.get(r4)
            com.apple.android.music.mediaapi.models.internals.Relationship r4 = (com.apple.android.music.mediaapi.models.internals.Relationship) r4
            if (r4 == 0) goto L91
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r4.getEntities()
            goto L92
        L91:
            r4 = r7
        L92:
            com.apple.android.music.mediaapi.models.internals.Attributes r5 = r14.getAttributes()
            if (r5 == 0) goto L9c
            java.lang.String[] r7 = r5.getResourceTypes()
        L9c:
            java.lang.String r5 = r1.getNext()
            if (r5 == 0) goto La4
            r5 = r0
            goto La5
        La4:
            r5 = r3
        La5:
            int r4 = z0(r4, r7, r5)
            java.lang.String r5 = r1.getNext()
            java.lang.Integer r5 = com.apple.android.music.utils.C4170q0.b(r5)
            r7 = r1
            java.lang.String r1 = r7.getUrl()
            java.lang.String r7 = r7.getNext()
            if (r7 == 0) goto Lbd
            r3 = r0
        Lbd:
            java.lang.String r6 = r14.getTitle()
            r7 = r5
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>()
            java.lang.String r8 = "KEY_INCLUDE_RELATIONSHIPS"
            r5.putBoolean(r8, r0)
            java.lang.String r0 = "KEY_RECOMMENDATION_ID"
            r5.putString(r0, r2)
            if (r7 == 0) goto Ldc
            java.lang.String r0 = "KEY_PAGINATION_OFFSET"
            int r2 = r7.intValue()
            r5.putInt(r0, r2)
        Ldc:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            r7 = 0
            r0 = r13
            r2 = r3
            r3 = r6
            r6 = r15
            r0.C0(r1, r2, r3, r4, r5, r6, r7)
            return
        Le7:
            r14.getTitle()
            return
        Leb:
            r13.K()
            boolean r9 = Xa.c.e()
            if (r9 == 0) goto L2b9
            java.lang.String r9 = r13.f41770V
            java.util.LinkedHashMap r9 = x0(r14, r9, r7, r7)
            r13.f41769U = r9
            int r9 = r14.getContentType()
            if (r9 != r8) goto L103
            r3 = r0
        L103:
            java.lang.String r8 = "intent_destination_id"
            r9 = 2131361942(0x7f0a0096, float:1.834365E38)
            android.os.Bundle r8 = F9.f.b(r9, r8)
            if (r3 != 0) goto L115
            java.lang.String r3 = r14.getId()
            r8.putString(r5, r3)
        L115:
            java.lang.String r3 = "intent_key_is_top_level_activity"
            r8.putBoolean(r3, r0)
            java.lang.String r0 = r14.getTitle()
            r8.putString(r4, r0)
            M9.s$a r0 = new M9.s$a
            r0.<init>(r8)
            com.apple.android.music.model.CollectionItemView r3 = r14.toCollectionItemView(r7)
            if (r3 == 0) goto L130
            r13.Z(r0, r3, r15)
            return
        L130:
            com.apple.android.music.common.r.V(r15, r0)
            return
        L134:
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            java.lang.String r0 = r0.getTargetName()
            java.lang.String r4 = "seeAll"
            java.util.LinkedHashMap r0 = x0(r14, r0, r4, r4)
            r13.f41769U = r0
            com.apple.android.music.model.CollectionItemView r0 = r14.toCollectionItemView(r7)
            com.apple.android.music.common.activity.BaseActivity r5 = r13.K()
            java.util.ArrayList r3 = r13.L(r3, r0)
            com.apple.android.music.metrics.b.K(r5, r0, r4, r3)
            com.apple.android.music.common.activity.BaseActivity r1 = r13.K()
            r2 = 2131361907(0x7f0a0073, float:1.834358E38)
            r4 = 0
            r5 = r15
            r3 = r0
            r0 = r13
            M9.s$a r1 = r0.G(r1, r2, r3, r4, r5)
            com.apple.android.music.common.activity.BaseActivity r0 = r13.K()
            if (r0 == 0) goto L175
            android.os.Bundle r0 = r1.f12367a
            com.apple.android.music.common.activity.BaseActivity r2 = r13.K()
            java.lang.String r2 = r2.getMetricPageType()
            java.lang.String r3 = "pageType"
            r0.putString(r3, r2)
        L175:
            android.os.Bundle r0 = r1.f12367a
            java.lang.String r2 = "sectionName"
            java.lang.String r3 = r14.getTitle()
            r0.putString(r2, r3)
            java.lang.String r0 = r14.getRecommendationId()
            android.os.Bundle r2 = r1.f12367a
            java.lang.String r3 = "recoID"
            r2.putString(r3, r0)
            boolean r0 = r14 instanceof com.apple.android.music.mediaapi.models.Recommendation
            if (r0 == 0) goto L192
            r7 = r14
            com.apple.android.music.mediaapi.models.Recommendation r7 = (com.apple.android.music.mediaapi.models.Recommendation) r7
        L192:
            if (r7 == 0) goto L1b0
            java.lang.String r0 = r7.getRecommendationKind()
            java.lang.String r3 = "recently-played"
            boolean r0 = r3.equals(r0)
            java.lang.String r4 = "intent_key_media_api_force_refresh"
            r2.putBoolean(r4, r0)
            java.lang.String r0 = r7.getRecommendationKind()
            boolean r0 = r3.equals(r0)
            java.lang.String r3 = "intent_key_enable_animation"
            r2.putBoolean(r3, r0)
        L1b0:
            O4.w r4 = O4.Q.a(r15)
            android.os.Bundle r6 = r1.f12367a
            r7 = 0
            r8 = 0
            r5 = 2131361907(0x7f0a0073, float:1.834358E38)
            r9 = 12
            M9.p.p(r4, r5, r6, r7, r8, r9)
            return
        L1c1:
            java.util.Map r1 = r14.getViews()
            if (r1 == 0) goto L1d6
            java.lang.String r9 = "collaborators"
            java.lang.Object r1 = r1.get(r9)
            com.apple.android.music.mediaapi.models.internals.Relationship r1 = (com.apple.android.music.mediaapi.models.internals.Relationship) r1
            if (r1 == 0) goto L1d6
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r1.getEntities()
            goto L1d7
        L1d6:
            r1 = r7
        L1d7:
            if (r1 == 0) goto L24d
            int r9 = r1.length
            if (r9 != 0) goto L1de
            r9 = r0
            goto L1df
        L1de:
            r9 = r3
        L1df:
            r9 = r9 ^ r0
            if (r9 != r0) goto L24d
            int r2 = r1.length
            if (r2 != r0) goto L221
            java.lang.Object r2 = p042bi.n.W(r3, r1)
            com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
            if (r2 == 0) goto L1fb
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r2.getAttributes()
            if (r2 == 0) goto L1fb
            boolean r2 = r2.isLightSocialProfile()
            if (r2 != r0) goto L1fb
            goto L2b9
        L1fb:
            android.os.Bundle r8 = new android.os.Bundle
            r8.<init>()
            r0 = r1[r3]
            java.lang.String r0 = r0.getId()
            r8.putString(r5, r0)
            r0 = r1[r3]
            java.lang.String r0 = r0.getTitle()
            r8.putString(r4, r0)
            O4.w r6 = O4.Q.a(r15)
            r9 = 0
            r10 = 0
            r7 = 2131361942(0x7f0a0096, float:1.834365E38)
            r11 = 12
            M9.p.p(r6, r7, r8, r9, r10, r11)
            return
        L221:
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            java.lang.String r0 = "collection_item_view"
            com.apple.android.music.model.CollectionItemView r1 = r14.toCollectionItemView(r7, r3)
            r2.putSerializable(r0, r1)
            java.lang.Long r0 = r14.getPersistentId()
            if (r0 == 0) goto L23e
            long r0 = r0.longValue()
            java.lang.String r3 = "medialibrary_pid"
            r2.putLong(r3, r0)
        L23e:
            O4.w r0 = O4.Q.a(r15)
            r3 = 0
            r4 = 0
            r1 = 2131362410(0x7f0a026a, float:1.83446E38)
            r5 = 12
            M9.p.p(r0, r1, r2, r3, r4, r5)
            return
        L24d:
            com.apple.android.music.model.CollectionItemView r0 = r14.toCollectionItemView(r7)
            java.lang.String r1 = "null cannot be cast to non-null type com.apple.android.music.model.Playlist"
            kotlin.jvm.internal.l.e(r0, r1)
            com.apple.android.music.model.Playlist r0 = (com.apple.android.music.model.Playlist) r0
            java.lang.String r1 = r0.getPlaylistCuratorType()
            java.lang.String r4 = com.apple.android.music.model.PlaylistCollectionItem.EXTERNAL
            boolean r1 = kotlin.jvm.internal.l.c(r1, r4)
            if (r1 == 0) goto L289
            com.apple.android.music.model.Curator r1 = new com.apple.android.music.model.Curator
            r1.<init>()
            java.lang.String r4 = r0.getCuratorId()
            r1.setId(r4)
            java.lang.String r4 = r0.getCuratorUrl()
            r1.setUrl(r4)
            java.lang.String r4 = r0.getSubTitle()
            r1.setTitle(r4)
            long r4 = r0.getArtistPersistentId()
            r1.setPersistentId(r4)
            r13.a0(r1, r15, r3, r7)
            return
        L289:
            java.lang.String r1 = r0.getPlaylistCuratorType()
            java.lang.String r4 = com.apple.android.music.model.PlaylistCollectionItem.EDITORIAL
            boolean r1 = kotlin.jvm.internal.l.c(r1, r4)
            if (r1 == 0) goto L2b9
            com.apple.android.music.model.Editor r1 = new com.apple.android.music.model.Editor
            r1.<init>()
            java.lang.String r4 = r0.getCuratorId()
            r1.setId(r4)
            java.lang.String r4 = r0.getCuratorUrl()
            r1.setUrl(r4)
            java.lang.String r4 = r0.getSubTitle()
            r1.setTitle(r4)
            long r4 = r0.getArtistPersistentId()
            r1.setPersistentId(r4)
            r13.a0(r1, r15, r3, r7)
        L2b9:
            return
        L2ba:
            com.apple.android.music.model.CollectionItemView r1 = r14.toCollectionItemView(r7)
            java.lang.String r4 = "null cannot be cast to non-null type com.apple.android.music.model.Album"
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.model.Album r1 = (com.apple.android.music.model.Album) r1
            com.apple.android.music.model.ArtistCollectionItem r4 = new com.apple.android.music.model.ArtistCollectionItem
            r4.<init>()
            java.lang.String r5 = r1.getArtistId()
            r4.setId(r5)
            long r10 = r1.getArtistPersistentId()
            r4.setPersistentId(r10)
            java.lang.String r5 = r1.getArtistUrl()
            r4.setUrl(r5)
            java.lang.String r1 = r1.getArtistName()
            r4.setTitle(r1)
            java.lang.String r1 = r4.getId()
            if (r1 != 0) goto L343
            java.lang.String r1 = r4.getTitle()
            java.lang.String r5 = "getTitle(...)"
            kotlin.jvm.internal.l.f(r1, r5)
            java.util.Map r5 = r14.getRelationships()
            if (r5 == 0) goto L304
            java.lang.String r8 = "artists"
            boolean r5 = r5.containsKey(r8)
            if (r5 != r0) goto L304
            goto L33f
        L304:
            r5 = r14
            com.apple.android.music.mediaapi.models.Album r5 = (com.apple.android.music.mediaapi.models.Album) r5
            com.apple.android.music.mediaapi.models.MediaEntity[] r6 = r5.getTrackEntities()
            if (r6 == 0) goto L33f
            int r8 = r6.length
            r10 = r3
        L30f:
            if (r10 >= r8) goto L33f
            r11 = r6[r10]
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r12 = r11.getLibraryAttributes()
            boolean r12 = r12 instanceof com.apple.android.music.mediaapi.models.internals.SongLibraryAttributes
            if (r12 == 0) goto L33d
            com.apple.android.music.mediaapi.models.internals.Attributes r12 = r5.getAttributes()
            if (r12 == 0) goto L326
            java.lang.String r12 = r12.getArtistName()
            goto L327
        L326:
            r12 = r7
        L327:
            boolean r12 = r1.equals(r12)
            if (r12 == 0) goto L33d
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r11.getLibraryAttributes()
            java.lang.String r1 = "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.SongLibraryAttributes"
            kotlin.jvm.internal.l.e(r0, r1)
            com.apple.android.music.mediaapi.models.internals.SongLibraryAttributes r0 = (com.apple.android.music.mediaapi.models.internals.SongLibraryAttributes) r0
            java.lang.String r0 = r0.getArtistId()
            goto L340
        L33d:
            int r10 = r10 + r0
            goto L30f
        L33f:
            r0 = r7
        L340:
            r4.setId(r0)
        L343:
            r13.a0(r4, r15, r3, r7)
            return
    }

    public final void A0(java.lang.String r4, boolean r5, int r6, android.os.Bundle r7, p308oi.l<? super android.os.Bundle, ? extends java.lang.Object> r8) {
            r3 = this;
            ai.t r0 = r3.f41768T
            java.lang.Object r1 = r0.getValue()
            Ah.a r1 = (Ah.a) r1
            r1.d()
            com.apple.android.medialibrary.library.MediaLibrary r1 = com.apple.android.medialibrary.library.a.d0()
            if (r1 != 0) goto L12
            return
        L12:
            if (r5 == 0) goto L1d
            com.apple.android.medialibrary.library.MediaLibrary$e r5 = com.apple.android.music.data.storeplatform.ContentTypeToMediaLibraryEntityType.mapContentTypeToEntityType(r6)
            M6.d r4 = M6.d.b(r5, r4)
            goto L29
        L1d:
            com.apple.android.medialibrary.library.MediaLibrary$e r5 = com.apple.android.music.data.storeplatform.ContentTypeToMediaLibraryEntityType.mapContentTypeToEntityType(r6)
            M6.d$b r6 = M6.d.b.ID_TYPE_STORE_CLOUD_ID
            M6.d r2 = new M6.d
            r2.<init>(r5, r6, r4)
            r4 = r2
        L29:
            com.apple.android.medialibrary.library.a r1 = (com.apple.android.medialibrary.library.a) r1
            r5 = 0
            zh.m r4 = r1.C(r4, r5)
            zh.l r5 = p502yh.a.a()
            Mh.m r4 = r4.i(r5)
            com.apple.android.music.common.t0$a r5 = new com.apple.android.music.common.t0$a
            r5.<init>(r7, r8, r3)
            com.apple.android.music.common.t0$b r6 = new com.apple.android.music.common.t0$b
            r6.<init>(r3)
            Hh.f r3 = r4.j(r5, r6)
            java.lang.Object r4 = r0.getValue()
            Ah.a r4 = (Ah.a) r4
            r4.c(r3)
            return
    }

    public final void B0(com.apple.android.music.mediaapi.models.internals.Relationship r10, android.view.View r11, java.lang.String r12, android.os.Bundle r13) {
            r9 = this;
            java.lang.String r0 = "extraSection"
            kotlin.jvm.internal.l.g(r10, r0)
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r10.getEntities()
            if (r0 == 0) goto L6b
            java.lang.Object r0 = p042bi.n.S(r0)
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            if (r0 == 0) goto L6b
            r0.getContentType()
            if (r13 != 0) goto L1f
            android.os.Bundle r13 = new android.os.Bundle
            r13.<init>()
            r6 = r13
            goto L25
        L1f:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>(r13)
            r6 = r0
        L25:
            java.lang.String r13 = "profileViewRelationShipKey"
            r6.putString(r13, r12)
            int r12 = r9.f41705y
            r13 = 1
            int r12 = r12 + r13
            java.lang.String r0 = "intent_key_fragments_to_pop"
            r6.putInt(r0, r12)
            java.lang.Integer r12 = com.apple.android.music.utils.C4170q0.a(r10)
            if (r12 == 0) goto L42
            int r12 = r12.intValue()
            java.lang.String r0 = "KEY_PAGINATION_OFFSET"
            r6.putInt(r0, r12)
        L42:
            java.lang.String r2 = r10.getHref()
            java.lang.String r12 = r10.getNext()
            r0 = 0
            if (r12 == 0) goto L4f
            r3 = r13
            goto L50
        L4f:
            r3 = r0
        L50:
            java.lang.String r4 = r10.getTitle()
            com.apple.android.music.mediaapi.models.MediaEntity[] r12 = r10.getEntities()
            java.lang.String r10 = r10.getNext()
            if (r10 == 0) goto L5f
            goto L60
        L5f:
            r13 = r0
        L60:
            r10 = 0
            int r5 = z0(r12, r10, r13)
            r8 = 0
            r1 = r9
            r7 = r11
            r1.C0(r2, r3, r4, r5, r6, r7, r8)
        L6b:
            return
    }

    public final void C0(java.lang.String r7, boolean r8, java.lang.String r9, int r10, android.os.Bundle r11, android.view.View r12, boolean r13) {
            r6 = this;
            com.apple.android.music.model.BaseContentItem r3 = new com.apple.android.music.model.BaseContentItem
            r3.<init>(r10)
            r3.setTitle(r9)
            r3.setUrl(r7)
            com.apple.android.music.common.activity.BaseActivity r7 = r6.K()
            r9 = 0
            java.util.ArrayList r9 = r6.L(r9, r3)
            java.lang.String r10 = "seeAll"
            com.apple.android.music.metrics.b.K(r7, r3, r10, r9)
            java.lang.String r7 = "collabroom_playlist_pid"
            long r9 = r11.getLong(r7)
            r0 = 0
            int r7 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r7 <= 0) goto L34
            com.apple.android.music.common.activity.BaseActivity r1 = r6.K()
            r2 = 2131361901(0x7f0a006d, float:1.8343567E38)
            r4 = 0
            r0 = r6
            r5 = r12
            M9.s$a r6 = r0.G(r1, r2, r3, r4, r5)
            goto L50
        L34:
            r0 = r6
            r5 = r12
            com.apple.android.music.common.activity.BaseActivity r1 = r0.K()
            if (r8 == 0) goto L41
            r6 = 2131361923(0x7f0a0083, float:1.8343612E38)
        L3f:
            r2 = r6
            goto L4b
        L41:
            if (r13 == 0) goto L47
            r6 = 2131361892(0x7f0a0064, float:1.834355E38)
            goto L3f
        L47:
            r6 = 2131361924(0x7f0a0084, float:1.8343614E38)
            goto L3f
        L4b:
            r4 = 0
            M9.s$a r6 = r0.G(r1, r2, r3, r4, r5)
        L50:
            android.os.Bundle r7 = r6.f12367a
            r7.putAll(r11)
            com.apple.android.music.common.activity.BaseActivity r7 = r0.K()
            if (r7 == 0) goto L6a
            android.os.Bundle r7 = r6.f12367a
            com.apple.android.music.common.activity.BaseActivity r8 = r0.K()
            java.lang.String r8 = r8.getMetricPageType()
            java.lang.String r9 = "pageType"
            r7.putString(r9, r8)
        L6a:
            android.os.Bundle r2 = r6.f12367a
            java.lang.String r6 = "intent_destination_id"
            r7 = 2131362547(0x7f0a02f3, float:1.8344878E38)
            int r1 = r2.getInt(r6, r7)
            androidx.fragment.app.o r6 = com.apple.android.music.library3.librarypin.p.g(r5)
            O4.w r0 = E1.M.g(r6)
            r3 = 0
            r4 = 0
            r5 = 12
            M9.p.p(r0, r1, r2, r3, r4, r5)
            return
    }

    public final void D0(com.apple.android.music.mediaapi.models.MediaEntity r4, java.util.HashMap r5, int r6, android.os.Bundle r7) {
            r3 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r4, r0)
            android.view.View r0 = new android.view.View
            com.apple.android.music.common.activity.BaseActivity r1 = r3.K()
            r0.<init>(r1)
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
        L16:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L34
            java.lang.Object r1 = r5.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.Object r1 = r1.getValue()
            r0.setTag(r2, r1)
            goto L16
        L34:
            r3.j(r4, r0, r6, r7)
            return
    }

    public final void E0(com.apple.android.music.mediaapi.models.MediaEntity r4, java.util.Map r5, int r6, android.os.Bundle r7) {
            r3 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r4, r0)
            android.view.View r0 = new android.view.View
            com.apple.android.music.common.activity.BaseActivity r1 = r3.K()
            r0.<init>(r1)
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
        L16:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L34
            java.lang.Object r1 = r5.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.Object r1 = r1.getValue()
            r0.setTag(r2, r1)
            goto L16
        L34:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            r3.q(r4, r0, r6, r7)
            return
    }

    @Override // com.apple.android.music.common.r
    public final M9.s.a G(com.apple.android.music.common.activity.BaseActivity r1, int r2, com.apple.android.music.model.CollectionItemView r3, java.lang.String r4, android.view.View r5) {
            r0 = this;
            M9.s$a r1 = super.G(r1, r2, r3, r4, r5)
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.f41771W
            boolean r2 = r0 instanceof com.apple.android.music.mediaapi.models.Recommendation
            r3 = 0
            if (r2 == 0) goto Le
            com.apple.android.music.mediaapi.models.Recommendation r0 = (com.apple.android.music.mediaapi.models.Recommendation) r0
            goto Lf
        Le:
            r0 = r3
        Lf:
            if (r0 == 0) goto L26
            java.lang.String r0 = r0.getRecommendationKind()
            java.lang.String r2 = "recently-played"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            if (r0 == 0) goto L1f
            java.lang.String r3 = "recently_played"
        L1f:
            java.lang.String r0 = "playActivityFeatureNameSuffix"
            android.os.Bundle r2 = r1.f12367a
            r2.putString(r0, r3)
        L26:
            return r1
    }

    @Override // com.apple.android.music.common.r
    public final java.util.ArrayList L(int r5, com.apple.android.music.model.CollectionItemView r6) {
            r4 = this;
            java.util.ArrayList r5 = super.L(r5, r6)
            java.util.LinkedHashMap r6 = r4.f41769U
            if (r6 == 0) goto L26
            java.util.Iterator r0 = r5.iterator()
        Lc:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1e
            java.lang.Object r1 = r0.next()
            r2 = r1
            java.util.Map r2 = (java.util.Map) r2
            java.util.Map<java.lang.String, java.lang.Object> r3 = r4.f41698e
            if (r2 == r3) goto Lc
            goto L1f
        L1e:
            r1 = 0
        L1f:
            java.util.Map r1 = (java.util.Map) r1
            if (r1 == 0) goto L26
            r1.putAll(r6)
        L26:
            return r5
    }

    @Override // com.apple.android.music.common.r
    public final java.util.ArrayList M(com.apple.android.music.model.CollectionItemView r8, int r9, java.lang.String r10, java.lang.String r11) {
            r7 = this;
            r4 = 0
            r5 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r6 = r11
            java.util.ArrayList r7 = r0.N(r1, r2, r3, r4, r5, r6)
            java.util.LinkedHashMap r8 = r0.f41769U
            if (r8 == 0) goto L54
            java.util.Iterator r9 = r7.iterator()
        L13:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto L25
            java.lang.Object r10 = r9.next()
            r11 = r10
            java.util.Map r11 = (java.util.Map) r11
            java.util.Map<java.lang.String, java.lang.Object> r1 = r0.f41698e
            if (r11 == r1) goto L13
            goto L26
        L25:
            r10 = 0
        L26:
            java.util.Map r10 = (java.util.Map) r10
            java.util.Set r8 = r8.entrySet()
            java.util.Iterator r8 = r8.iterator()
        L30:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L54
            java.lang.Object r9 = r8.next()
            java.util.Map$Entry r9 = (java.util.Map.Entry) r9
            if (r10 == 0) goto L30
            java.lang.Object r11 = r9.getKey()
            boolean r11 = r10.containsKey(r11)
            if (r11 != 0) goto L30
            java.lang.Object r11 = r9.getKey()
            java.lang.Object r9 = r9.getValue()
            r10.put(r11, r9)
            goto L30
        L54:
            return r7
    }

    @Override // com.apple.android.music.common.S0
    public final void a(java.lang.String r1) {
            r0 = this;
            r0.f41770V = r1
            return
    }

    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
    public final void b(android.view.View r2, com.apple.android.music.model.CollectionItemView r3) {
            r1 = this;
            r0 = 0
            r1.c0(r3, r2, r0)
            return
    }

    @Override // com.apple.android.music.common.S0
    public final void g(com.apple.android.music.mediaapi.models.MediaEntity r2, android.view.View r3, int r4) {
            r1 = this;
            boolean r0 = r2 instanceof com.apple.android.music.mediaapi.models.SocialUpsell
            if (r0 == 0) goto Ld
            r0 = r2
            com.apple.android.music.mediaapi.models.SocialUpsell r0 = (com.apple.android.music.mediaapi.models.SocialUpsell) r0
            boolean r0 = r0.isFriendsUpsell()
            if (r0 != 0) goto L11
        Ld:
            boolean r0 = r2 instanceof com.apple.android.music.mediaapi.models.SocialProfile
            if (r0 == 0) goto L19
        L11:
            r0 = 0
            com.apple.android.music.model.CollectionItemView r2 = r2.toCollectionItemView(r0)
            r1.n(r4, r3, r2)
        L19:
            return
    }

    @Override // com.apple.android.music.common.S0
    public void j(com.apple.android.music.mediaapi.models.MediaEntity r18, android.view.View r19, int r20, android.os.Bundle r21) {
            r17 = this;
            r0 = r17
            r1 = r18
            r3 = r19
            r4 = r20
            r6 = r21
            java.lang.String r2 = "item"
            kotlin.jvm.internal.l.g(r1, r2)
            java.lang.String r2 = "view"
            kotlin.jvm.internal.l.g(r3, r2)
            int r2 = r1.getContentType()
            r8 = 0
            r5 = 52
            r7 = 37
            r9 = 27
            java.lang.String r10 = "KEY_RECOMMENDATION_ID"
            if (r2 == r9) goto L1ef
            r11 = 30
            if (r2 == r11) goto L1ef
            r11 = 33
            if (r2 == r11) goto L1ef
            if (r2 == r7) goto L1ef
            r11 = 42
            if (r2 == r11) goto L1ef
            r11 = 48
            if (r2 == r11) goto Le9
            if (r2 == r5) goto L1ef
            r11 = 57
            if (r2 == r11) goto L1ef
            switch(r2) {
                case 0: goto L5a;
                case 1: goto L1ef;
                case 2: goto L1ef;
                case 3: goto L1ef;
                case 4: goto L1ef;
                case 5: goto L1ef;
                case 6: goto L1ef;
                default: goto L3e;
            }
        L3e:
            switch(r2) {
                case 9: goto L1ef;
                case 10: goto L1ef;
                case 11: goto L1ef;
                case 12: goto L1ef;
                default: goto L41;
            }
        L41:
            switch(r2) {
                case 14: goto L1ef;
                case 15: goto L1ef;
                case 16: goto L1ef;
                default: goto L44;
            }
        L44:
            java.lang.Class r0 = r1.getClass()
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            vi.d r0 = r1.b(r0)
            r0.i()
            java.lang.Throwable r0 = new java.lang.Throwable
            r0.<init>()
            r0.fillInStackTrace()
            return
        L5a:
            boolean r2 = r1 instanceof com.apple.android.music.mediaapi.models.SocialUpsell
            if (r2 == 0) goto Ld3
            r2 = r1
            com.apple.android.music.mediaapi.models.SocialUpsell r2 = (com.apple.android.music.mediaapi.models.SocialUpsell) r2
            boolean r2 = r2.isFriendsUpsell()
            if (r2 == 0) goto Ld3
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            com.apple.android.music.common.activity.BaseActivity r2 = r0.K()
            r3 = 2132018574(0x7f14058e, float:1.9675458E38)
            java.lang.String r2 = r2.getString(r3)
            java.lang.String r3 = "title"
            r1.put(r3, r2)
            com.apple.android.music.figarometrics.events.ClickEvent r9 = new com.apple.android.music.figarometrics.events.ClickEvent
            com.apple.android.music.common.activity.BaseActivity r2 = r0.K()
            if (r2 == 0) goto L86
            r10 = r2
            goto L87
        L86:
            r10 = r8
        L87:
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r11 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r12 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            r15 = 0
            r13 = 0
            r14 = 0
            r16 = r1
            r9.<init>(r10, r11, r12, r13, r14, r15, r16)
            java.util.HashMap r1 = r9.getEventData()
            java.lang.String r2 = "getEventData(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            java.lang.String r2 = "actiongetContext()"
            java.lang.String r3 = "FriendsForYouCTA"
            r1.put(r2, r3)
            com.apple.android.music.metrics.b r1 = com.apple.android.music.metrics.b.INSTANCE
            N8.j r1 = N8.j.c()
            r1.d(r9)
            com.apple.android.music.common.activity.BaseActivity r1 = r0.K()
            java.lang.String r2 = "getContext(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            com.apple.android.music.common.activity.BaseActivity r0 = r0.K()
            if (r0 == 0) goto Lbc
            goto Lbd
        Lbc:
            r0 = r8
        Lbd:
            if (r0 == 0) goto Lcb
            java.lang.String r0 = r0.getMetricPageContext()
            if (r0 == 0) goto Lcb
            java.lang.String r2 = "pageContext"
            android.os.Bundle r8 = F9.g.d(r2, r0)
        Lcb:
            r0 = 4
            r2 = 2131364366(0x7f0a0a0e, float:1.8348567E38)
            M9.p.d(r1, r2, r8, r0)
            return
        Ld3:
            java.lang.Class r0 = r1.getClass()
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            vi.d r0 = r1.b(r0)
            r0.i()
            java.lang.Throwable r0 = new java.lang.Throwable
            r0.<init>()
            r0.fillInStackTrace()
            return
        Le9:
            java.lang.String r2 = r1.getKind()
            if (r2 == 0) goto Lf8
            int r2 = java.lang.Integer.parseInt(r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto Lf9
        Lf8:
            r2 = r8
        Lf9:
            if (r2 != 0) goto Lfc
            goto L16b
        Lfc:
            int r5 = r2.intValue()
            r7 = 489(0x1e9, float:6.85E-43)
            if (r5 != r7) goto L16b
            int r1 = r3.getId()
            r2 = 2131363859(0x7f0a0813, float:1.8347539E38)
            if (r1 != r2) goto L214
            if (r6 == 0) goto L116
            java.lang.String r1 = "KEY_CONTENT_ITEM"
            java.io.Serializable r1 = r6.getSerializable(r1)
            goto L117
        L116:
            r1 = r8
        L117:
            boolean r2 = r1 instanceof com.apple.android.music.model.CollectionItemView
            if (r2 == 0) goto L11e
            r8 = r1
            com.apple.android.music.model.CollectionItemView r8 = (com.apple.android.music.model.CollectionItemView) r8
        L11e:
            if (r8 == 0) goto L214
            java.lang.String r1 = "intent_destination_id"
            r2 = 2131363614(0x7f0a071e, float:1.8347042E38)
            android.os.Bundle r2 = F9.f.b(r2, r1)
            java.lang.String r5 = "key_multiply_radio_upcoming_shows"
            java.io.Serializable r6 = r6.getSerializable(r5)
            r2.putSerializable(r5, r6)
            java.lang.String r5 = "key_multiply_radio_station_id"
            java.lang.String r6 = r8.getId()
            r2.putString(r5, r6)
            java.lang.String r5 = "titleOfPage"
            java.lang.String r6 = r8.getTitle()
            r2.putString(r5, r6)
            r5 = 2131362547(0x7f0a02f3, float:1.8344878E38)
            int r1 = r2.getInt(r1, r5)
            M9.p.o(r3, r1, r2)
            java.lang.String r1 = r8.getId()
            java.lang.String r2 = "station"
            java.util.Map r15 = F9.d.a(r2, r1)
            com.apple.android.music.common.activity.BaseActivity r9 = r0.K()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r10 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r11 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            java.util.ArrayList r14 = r0.L(r4, r8)
            java.lang.String r12 = "fullSchedule"
            r13 = 0
            com.apple.android.music.metrics.b.t(r9, r10, r11, r12, r13, r14, r15)
            return
        L16b:
            r5 = 394(0x18a, float:5.52E-43)
            if (r2 != 0) goto L170
            goto L178
        L170:
            int r7 = r2.intValue()
            r9 = 320(0x140, float:4.48E-43)
            if (r7 == r9) goto L1b1
        L178:
            if (r2 != 0) goto L17b
            goto L183
        L17b:
            int r7 = r2.intValue()
            r9 = 317(0x13d, float:4.44E-43)
            if (r7 == r9) goto L1b1
        L183:
            if (r2 != 0) goto L186
            goto L18c
        L186:
            int r7 = r2.intValue()
            if (r7 == r5) goto L1b1
        L18c:
            if (r2 != 0) goto L18f
            goto L198
        L18f:
            int r7 = r2.intValue()
            r9 = 386(0x182, float:5.41E-43)
            if (r7 != r9) goto L198
            goto L1b1
        L198:
            java.lang.Class r0 = r1.getClass()
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            vi.d r0 = r2.b(r0)
            r0.i()
            r1.getKind()
            java.lang.Throwable r0 = new java.lang.Throwable
            r0.<init>()
            r0.fillInStackTrace()
            return
        L1b1:
            if (r6 == 0) goto L1b8
            java.lang.String r7 = r6.getString(r10)
            goto L1b9
        L1b8:
            r7 = r8
        L1b9:
            com.apple.android.music.common.actionsheet.J$a r9 = new com.apple.android.music.common.actionsheet.J$a
            r9.<init>()
            r9.f40811g = r7
            com.apple.android.music.common.actionsheet.J r7 = r9.a()
            r9 = r2
            com.apple.android.music.model.CollectionItemView r2 = r1.toCollectionItemView(r6)
            com.apple.android.music.common.activity.BaseActivity r1 = r0.K()
            if (r9 != 0) goto L1d1
        L1cf:
            r5 = r7
            goto L1eb
        L1d1:
            int r9 = r9.intValue()
            if (r9 != r5) goto L1cf
            if (r1 == 0) goto L1cf
            androidx.lifecycle.x r9 = E.a.g(r1)
            com.apple.android.music.common.t0$c r0 = new com.apple.android.music.common.t0$c
            r5 = r7
            r7 = 0
            r1 = r17
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r1 = 3
            Nj.C1699g.c(r9, r8, r8, r0, r1)
            return
        L1eb:
            r0.a0(r2, r3, r4, r5)
            return
        L1ef:
            int r2 = r1.getContentType()
            r11 = 1
            if (r2 == r7) goto L1fc
            int r2 = r1.getContentType()
            if (r2 != r5) goto L215
        L1fc:
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r1.getAttributes()
            if (r2 == 0) goto L215
            boolean r2 = r2.isLightSocialProfile()
            if (r2 != r11) goto L215
            r1.getTitle()
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r1.getAttributes()
            if (r0 == 0) goto L214
            r0.isLightSocialProfile()
        L214:
            return
        L215:
            if (r6 != 0) goto L21d
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            goto L21e
        L21d:
            r2 = r6
        L21e:
            java.lang.String r5 = r2.getString(r10)
            if (r5 == 0) goto L22a
            int r5 = r5.length()
            if (r5 != 0) goto L237
        L22a:
            com.apple.android.music.mediaapi.models.MediaEntity r5 = r0.f41771W
            if (r5 == 0) goto L233
            java.lang.String r5 = r5.getRecommendationId()
            goto L234
        L233:
            r5 = r8
        L234:
            r2.putString(r10, r5)
        L237:
            java.lang.String r5 = r0.f41770V
            java.util.LinkedHashMap r5 = x0(r1, r5, r8, r8)
            r0.f41769U = r5
            boolean r5 = C9.G.j(r1)
            if (r5 == 0) goto L256
            java.lang.String r5 = r1.getUniversalCloudLibraryId()
            if (r5 != 0) goto L257
            java.lang.String r5 = r1.getCloudId()
            if (r5 != 0) goto L257
            java.lang.String r5 = r1.catalogId()
            goto L257
        L256:
            r5 = r8
        L257:
            boolean r7 = r1 instanceof com.apple.android.music.mediaapi.models.LibraryPlaylist
            if (r7 == 0) goto L269
            r7 = r1
            com.apple.android.music.mediaapi.models.LibraryPlaylist r7 = (com.apple.android.music.mediaapi.models.LibraryPlaylist) r7
            boolean r7 = r7.isFavoritePlaylist()
            if (r7 == 0) goto L269
            java.lang.String r7 = "launchMode"
            r2.putInt(r7, r11)
        L269:
            if (r5 == 0) goto L28b
            int r7 = r5.length()
            if (r7 != 0) goto L272
            goto L28b
        L272:
            r7 = r5
            com.apple.android.music.common.m0 r5 = new com.apple.android.music.common.m0
            r5.<init>(r1, r0, r3, r4)
            java.lang.String r3 = r1.getUniversalCloudLibraryId()
            if (r3 == 0) goto L27f
            goto L280
        L27f:
            r11 = 0
        L280:
            int r3 = r1.getContentType()
            r4 = r2
            r1 = r7
            r2 = r11
            r0.A0(r1, r2, r3, r4, r5)
            return
        L28b:
            Z6.f r5 = r0.f41694a
            if (r5 == 0) goto L2b4
            int r5 = r5.getItemCount()
            if (r5 <= r4) goto L2b4
            Z6.f r5 = r0.f41694a
            com.apple.android.music.model.CollectionItemView r5 = r5.getItemAtIndex(r4)
            if (r5 == 0) goto L2a2
            java.lang.String r5 = r5.getId()
            goto L2a3
        L2a2:
            r5 = r8
        L2a3:
            java.lang.String r7 = r1.getId()
            boolean r5 = kotlin.jvm.internal.l.c(r5, r7)
            if (r5 == 0) goto L2b4
            Z6.f r2 = r0.f41694a
            com.apple.android.music.model.CollectionItemView r2 = r2.getItemAtIndex(r4)
            goto L2b8
        L2b4:
            com.apple.android.music.model.CollectionItemView r2 = r1.toCollectionItemView(r2)
        L2b8:
            int r1 = r1.getContentType()
            if (r1 != r9) goto L2c6
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
            r0.c0(r2, r3, r1)
            return
        L2c6:
            if (r6 == 0) goto L2cc
            java.lang.String r8 = r6.getString(r10)
        L2cc:
            com.apple.android.music.common.actionsheet.J$a r1 = new com.apple.android.music.common.actionsheet.J$a
            r1.<init>()
            r1.f40811g = r8
            com.apple.android.music.common.actionsheet.J r1 = r1.a()
            r0.a0(r2, r3, r4, r1)
            return
    }

    @Override // com.apple.android.music.common.r
    public boolean p0() {
            r1 = this;
            boolean r0 = r1.f41772X
            if (r0 == 0) goto L9
            r0 = 0
            r1.f41772X = r0
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.common.S0
    public boolean q(com.apple.android.music.mediaapi.models.MediaEntity r11, android.view.View r12, int r13, android.os.Bundle r14) {
            r10 = this;
            java.lang.String r1 = "item"
            kotlin.jvm.internal.l.g(r11, r1)
            java.lang.String r1 = "view"
            kotlin.jvm.internal.l.g(r12, r1)
            if (r14 != 0) goto L12
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            goto L13
        L12:
            r1 = r14
        L13:
            java.lang.String r2 = "KEY_RECOMMENDATION_ID"
            java.lang.String r3 = r1.getString(r2)
            r6 = 0
            if (r3 == 0) goto L22
            int r3 = r3.length()
            if (r3 != 0) goto L2f
        L22:
            com.apple.android.music.mediaapi.models.MediaEntity r7 = r10.f41771W
            if (r7 == 0) goto L2b
            java.lang.String r7 = r7.getRecommendationId()
            goto L2c
        L2b:
            r7 = r6
        L2c:
            r1.putString(r2, r7)
        L2f:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r2 = r11.getLibraryAttributes()
            boolean r2 = r2 instanceof com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
            if (r2 == 0) goto L4b
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r2 = r11.getLibraryAttributes()
            java.lang.String r7 = "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes"
            kotlin.jvm.internal.l.e(r2, r7)
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r2 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r2
            java.lang.String r2 = r2.getArtistId()
            java.lang.String r7 = "KEY_ARTIST_ID"
            r1.putString(r7, r2)
        L4b:
            boolean r2 = C9.G.j(r11)
            if (r2 == 0) goto L63
            java.lang.String r2 = r11.getUniversalCloudLibraryId()
            if (r2 != 0) goto L61
            java.lang.String r2 = r11.getCloudId()
            if (r2 != 0) goto L61
            java.lang.String r2 = r11.catalogId()
        L61:
            r8 = r2
            goto L64
        L63:
            r8 = r6
        L64:
            if (r14 == 0) goto L6c
            java.lang.String r2 = "ARGS_METRICS_TARGET_ID"
            java.lang.String r6 = r14.getString(r2)
        L6c:
            com.apple.android.music.common.actionsheet.J$a r0 = new com.apple.android.music.common.actionsheet.J$a
            r0.<init>()
            r0.f40810f = r6
            java.lang.String r2 = "key_multiply_radio_upcoming_shows"
            java.io.Serializable r2 = r1.getSerializable(r2)
            r0.f40812h = r2
            java.lang.String r2 = "is_song_credits"
            boolean r2 = r1.getBoolean(r2)
            r0.f40813i = r2
            com.apple.android.music.common.actionsheet.J r7 = r0.a()
            com.apple.android.music.common.l0 r2 = new com.apple.android.music.common.l0
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            r2.<init>(r3, r4, r5, r6, r7)
            if (r8 == 0) goto L98
            int r0 = r8.length()
            if (r0 != 0) goto L9a
        L98:
            r6 = r1
            goto Lb1
        L9a:
            java.lang.String r0 = r11.getUniversalCloudLibraryId()
            r9 = 1
            if (r0 == 0) goto La3
            r4 = r9
            goto La5
        La3:
            r0 = 0
            r4 = r0
        La5:
            int r5 = r11.getContentType()
            r6 = r1
            r7 = r2
            r3 = r8
            r2 = r10
            r2.A0(r3, r4, r5, r6, r7)
            return r9
        Lb1:
            java.lang.Object r0 = r2.invoke(r6)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    @Override // com.apple.android.music.common.S0
    public final void u(com.apple.android.music.mediaapi.models.MediaEntity r4, android.view.View r5, int r6) {
            r3 = this;
            int r0 = r4.getContentType()
            r1 = 13
            if (r0 == r1) goto L22
            r1 = 37
            if (r0 == r1) goto L22
            java.lang.Class r3 = r4.getClass()
            kotlin.jvm.internal.H r4 = kotlin.jvm.internal.G.f62970a
            vi.d r3 = r4.b(r3)
            r3.i()
            java.lang.Throwable r3 = new java.lang.Throwable
            r3.<init>()
            r3.fillInStackTrace()
            return
        L22:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r3.f41771W
            if (r1 == 0) goto L30
            java.lang.String r1 = r1.getRecommendationId()
            goto L31
        L30:
            r1 = 0
        L31:
            java.lang.String r2 = "KEY_RECOMMENDATION_ID"
            r0.putString(r2, r1)
            com.apple.android.music.model.CollectionItemView r4 = r4.toCollectionItemView(r0)
            r3.y(r6, r5, r4)
            return
    }

    public final java.util.List y0(java.lang.String r2, int r3, java.lang.String r4, java.lang.String r5, java.lang.String r6) {
            r1 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.HashMap r2 = com.apple.android.music.metrics.b.g(r2, r3, r4, r5, r6)
            r0.add(r2)
            java.util.Map<java.lang.String, java.lang.Object> r2 = r1.f41698e
            if (r2 == 0) goto L13
            r0.add(r2)
        L13:
            java.util.LinkedHashMap r2 = r1.f41769U
            if (r2 == 0) goto L35
            java.util.Iterator r3 = r0.iterator()
        L1b:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L2d
            java.lang.Object r4 = r3.next()
            r5 = r4
            java.util.Map r5 = (java.util.Map) r5
            java.util.Map<java.lang.String, java.lang.Object> r6 = r1.f41698e
            if (r5 == r6) goto L1b
            goto L2e
        L2d:
            r4 = 0
        L2e:
            java.util.Map r4 = (java.util.Map) r4
            if (r4 == 0) goto L35
            r4.putAll(r2)
        L35:
            return r0
    }
}
