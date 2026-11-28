package I9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$selectEntitiesSync$2", f = "MediaApiPlaylistSessionImpl.kt", l = {}, m = "invokeSuspend")
public final class s extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I9.d f7526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.HashMap<java.lang.String, com.apple.android.music.mediaapi.models.MediaEntity> f7527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f7528c;

    public s(I9.d r1, java.util.HashMap r2, java.util.ArrayList r3, kotlin.coroutines.Continuation r4) {
            r0 = this;
            r0.f7526a = r1
            r0.f7527b = r2
            r0.f7528c = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            I9.s r3 = new I9.s
            java.util.HashMap<java.lang.String, com.apple.android.music.mediaapi.models.MediaEntity> r0 = r2.f7527b
            java.util.ArrayList r1 = r2.f7528c
            I9.d r2 = r2.f7526a
            r3.<init>(r2, r0, r1, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            I9.s r0 = (I9.s) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            r12 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r13)
            I9.d r4 = r12.f7526a
            java.lang.String r13 = r4.f7402g
            java.util.HashMap<java.lang.String, com.apple.android.music.mediaapi.models.MediaEntity> r13 = r12.f7527b
            r13.size()
            long r0 = java.lang.System.currentTimeMillis()
            long r2 = r4.f7394A
            r5 = 0
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 != 0) goto L1c
            r4.f7394A = r0
        L1c:
            boolean r0 = r13.isEmpty()
            if (r0 != 0) goto L11d
            java.util.Set r0 = r13.keySet()
            java.lang.String r7 = "<get-keys>(...)"
            kotlin.jvm.internal.l.f(r0, r7)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.List r5 = p042bi.v.M0(r0)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r5.size()
            N6.f$a r3 = new N6.f$a
            r3.<init>()
            r0 = 0
            r3.f13181f = r0
            N6.g$c r1 = N6.g.c.MediaTypeSong
            r3.b(r1)
            N6.g$c r1 = N6.g.c.MediaTypeMusicVideo
            r3.b(r1)
            r1 = r5
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L52:
            boolean r6 = r1.hasNext()
            if (r6 == 0) goto L6f
            java.lang.Object r6 = r1.next()
            java.lang.String r6 = (java.lang.String) r6
            com.apple.android.medialibrary.library.MediaLibrary$e r8 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeTrack
            M6.d$b r9 = M6.d.b.ID_TYPE_STORE_ID
            long r10 = java.lang.Long.parseLong(r6)
            M6.d r6 = new M6.d
            r6.<init>(r8, r9, r10)
            r2.add(r6)
            goto L52
        L6f:
            I9.p r1 = new I9.p
            r6 = 0
            r1.<init>(r2, r3, r4, r5, r6)
            ei.f r2 = p108ei.f.f57341a
            java.lang.Object r1 = Nj.C1699g.d(r2, r1)
            com.apple.android.medialibrary.results.l r1 = (com.apple.android.medialibrary.results.l) r1
            int r2 = r1.getItemCount()
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
        L86:
            if (r0 >= r2) goto Lb2
            com.apple.android.music.model.CollectionItemView r5 = r1.getItemAtIndex(r0)
            boolean r6 = r5 instanceof com.apple.android.music.model.BaseContentItem
            r8 = 0
            if (r6 == 0) goto L94
            com.apple.android.music.model.BaseContentItem r5 = (com.apple.android.music.model.BaseContentItem) r5
            goto L95
        L94:
            r5 = r8
        L95:
            if (r5 == 0) goto La1
            long r9 = r5.getPersistentId()
            java.lang.Long r6 = new java.lang.Long
            r6.<init>(r9)
            goto La2
        La1:
            r6 = r8
        La2:
            if (r5 == 0) goto La8
            java.lang.String r8 = r5.getId()
        La8:
            if (r6 == 0) goto Laf
            if (r8 == 0) goto Laf
            r3.put(r8, r6)
        Laf:
            int r0 = r0 + 1
            goto L86
        Lb2:
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto Lcb
            I9.y r0 = r4.f7403h
            K9.h r2 = r0.f7547a
            java.util.HashMap r2 = r2.f10725d
            r2.putAll(r3)
            r3.size()
            K9.h r0 = r0.f7547a
            java.util.HashMap r0 = r0.f10725d
            r0.size()
        Lcb:
            java.util.ArrayList r12 = r12.f7528c
            r12.size()
            r1.getItemCount()
            java.util.Set r0 = r13.keySet()
            kotlin.jvm.internal.l.f(r0, r7)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.List r0 = p042bi.v.M0(r0)
            r0.toString()
            r3.toString()
            int r0 = r1.getItemCount()
            java.util.Set r2 = r13.keySet()
            int r2 = r2.size()
            if (r0 == r2) goto L114
            long[] r0 = r1.j()
            java.util.LinkedHashMap r13 = p042bi.H.B(r13)
            r13.remove(r0)
            java.util.Map r13 = p042bi.H.u(r13)
            r13.size()
            java.util.List r12 = p042bi.v.M0(r12)
            I9.d.M(r4, r12)
            int r12 = r4.f7418y
            int r12 = r12 + 1
            r4.f7418y = r12
            goto L11a
        L114:
            int r12 = r4.f7419z
            int r12 = r12 + 1
            r4.f7419z = r12
        L11a:
            r1.release()
        L11d:
            java.lang.System.currentTimeMillis()
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
    }
}
