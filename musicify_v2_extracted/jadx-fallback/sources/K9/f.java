package K9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final K9.f f10716a = null;

    static {
            K9.f r0 = new K9.f
            r0.<init>()
            K9.f.f10716a = r0
            return
    }

    public static p298o8.a.C0786a a(int r8, com.apple.android.music.mediaapi.models.MediaEntity r9, com.apple.android.music.model.CollectionItemView r10, java.util.List r11, java.util.List r12, java.util.LinkedHashMap r13, java.util.LinkedHashMap r14, java.util.ArrayList r15) {
            java.util.UUID r0 = java.util.UUID.randomUUID()
            java.lang.String r2 = r0.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            java.util.UUID r1 = java.util.UUID.randomUUID()
            java.lang.String r3 = r1.toString()
            kotlin.jvm.internal.l.f(r3, r0)
            java.lang.String r0 = r9.getId()
            r1 = 0
            if (r0 != 0) goto L5f
            java.lang.String r0 = r9.catalogId()
            if (r0 != 0) goto L5f
            java.lang.String r0 = r9.getUniversalCloudLibraryId()
            if (r0 != 0) goto L5f
            java.lang.Long r0 = r9.getPersistentId()
            if (r0 == 0) goto L36
            java.lang.String r0 = r0.toString()
            goto L37
        L36:
            r0 = r1
        L37:
            if (r0 != 0) goto L5f
            java.lang.Object r11 = p042bi.v.e0(r8, r11)
            java.lang.Long r11 = (java.lang.Long) r11
            java.lang.Object r0 = p042bi.v.e0(r8, r12)
            java.lang.Long r0 = (java.lang.Long) r0
            r4 = 0
            if (r11 != 0) goto L4a
            goto L52
        L4a:
            long r6 = r11.longValue()
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r6 == 0) goto L63
        L52:
            boolean r11 = kotlin.jvm.internal.l.c(r11, r0)
            if (r11 == 0) goto L59
            goto L63
        L59:
            if (r0 == 0) goto L61
            java.lang.String r0 = r0.toString()
        L5f:
            r4 = r0
            goto L8d
        L61:
            r4 = r1
            goto L8d
        L63:
            if (r10 == 0) goto L86
            java.lang.String r10 = r10.getId()
            if (r10 == 0) goto L86
            java.lang.Long r10 = Gj.v.r(r10)
            if (r10 == 0) goto L86
            long r6 = r10.longValue()
            int r11 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r11 <= 0) goto L7a
            goto L7b
        L7a:
            r10 = r1
        L7b:
            if (r10 == 0) goto L86
            java.lang.String r10 = r10.toString()
            if (r10 != 0) goto L84
            goto L86
        L84:
            r4 = r10
            goto L8d
        L86:
            if (r0 == 0) goto L61
            java.lang.String r0 = r0.toString()
            goto L5f
        L8d:
            if (r4 != 0) goto L90
            return r1
        L90:
            java.lang.Long r10 = r9.getPersistentId()
            java.lang.Long r10 = Gj.r.i(r10)
            if (r10 != 0) goto La4
            java.lang.Object r8 = p042bi.v.e0(r8, r12)
            java.lang.Long r8 = (java.lang.Long) r8
            java.lang.Long r10 = Gj.r.i(r8)
        La4:
            r5 = r10
            K9.g r11 = new K9.g
            r6 = r9
            r1 = r11
            r1.<init>(r2, r3, r4, r5, r6)
            r9 = r2
            r10 = r3
            r13.put(r4, r11)
            if (r5 != 0) goto Lb7
            r15.add(r6)
            goto Lba
        Lb7:
            r14.put(r4, r5)
        Lba:
            o8.a$a r8 = new o8.a$a
            o8.f$c r12 = o8.f.c.f67086a
            r13 = 0
            r8.<init>(r9, r10, r11, r12, r13)
            return r8
    }

    public static K9.h b(com.apple.android.music.mediaapi.repository.MediaApiResponse r21, Ee.f r22, boolean r23) {
            r1 = r21
            r0 = r22
            com.apple.android.music.storeapi.model.BagConfig r2 = H.C1151a.b()
            r3 = 0
            if (r2 == 0) goto L14
            int r2 = r2.getPlaylistEditRevisionStackMaxSize()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L15
        L14:
            r2 = r3
        L15:
            if (r2 == 0) goto L23
            int r4 = r2.intValue()
            if (r4 <= 0) goto L23
            int r2 = r2.intValue()
        L21:
            r9 = r2
            goto L26
        L23:
            r2 = 300(0x12c, float:4.2E-43)
            goto L21
        L26:
            o8.i r12 = new o8.i
            if (r9 <= 0) goto L23c
            o8.e r4 = new o8.e
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
            r5.<init>()
            java.util.LinkedHashMap r6 = new java.util.LinkedHashMap
            r6.<init>()
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r4.<init>(r5, r6, r7, r8, r9)
            r12.<init>(r4)
            if (r1 == 0) goto L234
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r1.getData()
            if (r2 == 0) goto L234
            r4 = 0
            java.lang.Object r2 = p042bi.n.W(r4, r2)
            com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
            if (r2 != 0) goto L59
            goto L234
        L59:
            java.lang.String r5 = r2.catalogId()
            if (r5 == 0) goto L6c
            int r5 = r5.length()
            if (r5 != 0) goto L66
            goto L6c
        L66:
            java.lang.String r5 = r2.catalogId()
        L6a:
            r11 = r5
            goto L71
        L6c:
            java.lang.String r5 = r2.getUniversalCloudLibraryId()
            goto L6a
        L71:
            java.util.LinkedHashMap r7 = new java.util.LinkedHashMap
            r7.<init>()
            if (r11 == 0) goto L7b
            r7.put(r11, r1)
        L7b:
            boolean r5 = r2 instanceof com.apple.android.music.mediaapi.models.Playlist
            r6 = 28
            r8 = 14
            java.lang.String r9 = "Cannot get any item from this container "
            if (r5 != 0) goto La1
            boolean r10 = r2 instanceof com.apple.android.music.mediaapi.models.Album
            if (r10 == 0) goto L8a
            goto La1
        L8a:
            if (r0 == 0) goto L9b
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r9)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            Ee.f.b(r0, r1, r3, r8)
        L9b:
            K9.h r0 = new K9.h
            r0.<init>(r11, r12, r7, r6)
            return r0
        La1:
            java.util.LinkedHashMap r13 = new java.util.LinkedHashMap
            r13.<init>()
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            java.util.LinkedHashMap r14 = new java.util.LinkedHashMap
            r14.<init>()
            ci.c r10 = new ci.c
            r10.<init>()
            java.lang.String r16 = r2.getUniversalCloudLibraryId()
            java.lang.String r17 = ""
            if (r16 != 0) goto Lc0
            r4 = r17
            goto Lc2
        Lc0:
            r4 = r16
        Lc2:
            java.lang.String r6 = "playlist_id_key"
            r10.put(r6, r4)
            java.lang.String r4 = r2.getTitle()
            if (r4 != 0) goto Lcf
            r4 = r17
        Lcf:
            java.lang.String r6 = "playlist_name_key"
            r10.put(r6, r4)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r4 = r2.getLibraryAttributes()
            boolean r6 = r4 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r6 == 0) goto Ldf
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r4 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r4
            goto Le0
        Ldf:
            r4 = r3
        Le0:
            if (r4 == 0) goto Le8
            java.lang.String r4 = r4.getCloudVersionHash()
            if (r4 != 0) goto Lea
        Le8:
            r4 = r17
        Lea:
            java.lang.String r6 = "playlist_version_hash_key"
            r10.put(r6, r4)
            ci.c r4 = r10.b()
            o8.a$f r10 = new o8.a$f
            r10.<init>(r4)
            boolean r4 = r2 instanceof com.apple.android.music.mediaapi.models.LibraryPlaylist
            bi.x r6 = p042bi.x.f36258a
            if (r4 == 0) goto L175
            com.apple.android.medialibrary.results.l r0 = r1.getSvQueryResults()
            if (r0 == 0) goto L10a
            boolean r1 = r0.h()
            if (r1 == 0) goto L110
        L10a:
            r19 = r14
            r20 = r15
            goto L1fd
        L110:
            long[] r1 = r0.b()
            if (r1 == 0) goto L11d
            java.util.List r1 = p042bi.n.l0(r1)
            r16 = r1
            goto L11f
        L11d:
            r16 = r6
        L11f:
            long[] r1 = r0.i()
            if (r1 == 0) goto L129
            java.util.List r6 = p042bi.n.l0(r1)
        L129:
            r17 = r6
            r1 = r16
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r1 = r1.iterator()
            r4 = 0
        L139:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L10a
            java.lang.Object r2 = r1.next()
            int r5 = r4 + 1
            if (r4 < 0) goto L171
            java.lang.Number r2 = (java.lang.Number) r2
            r2.longValue()
            r20 = r15
            com.apple.android.music.model.CollectionItemView r15 = r0.getItemAtIndex(r4)
            r19 = r14
            com.apple.android.music.mediaapi.models.MediaEntity r14 = C9.C1012e.i(r15)
            K9.f r2 = K9.f.f10716a
            r2.getClass()
            r18 = r13
            r13 = r4
            o8.a$a r2 = a(r13, r14, r15, r16, r17, r18, r19, r20)
            r13 = r18
            if (r2 == 0) goto L16b
            r6.add(r2)
        L16b:
            r4 = r5
            r14 = r19
            r15 = r20
            goto L139
        L171:
            p042bi.o.z()
            throw r3
        L175:
            r19 = r14
            r20 = r15
            if (r5 != 0) goto L193
            boolean r4 = r2 instanceof com.apple.android.music.mediaapi.models.Album
            if (r4 == 0) goto L180
            goto L193
        L180:
            if (r0 == 0) goto L1fd
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r9)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            Ee.f.b(r0, r1, r3, r8)
            goto L1fd
        L193:
            java.util.Map r0 = r2.getRelationships()
            if (r0 == 0) goto L22b
            java.lang.String r2 = "tracks"
            java.lang.Object r0 = r0.get(r2)
            com.apple.android.music.mediaapi.models.internals.Relationship r0 = (com.apple.android.music.mediaapi.models.internals.Relationship) r0
            if (r0 == 0) goto L22b
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r0.getEntities()
            if (r0 == 0) goto L22b
            int r2 = r0.length
            if (r2 != 0) goto L1b4
            K9.h r0 = new K9.h
            r1 = 28
            r0.<init>(r11, r12, r7, r1)
            return r0
        L1b4:
            com.apple.android.medialibrary.results.l r2 = r1.getSvQueryResults()
            if (r2 == 0) goto L1c5
            long[] r2 = r2.b()
            if (r2 == 0) goto L1c5
            java.util.List r2 = p042bi.n.l0(r2)
            goto L1c6
        L1c5:
            r2 = r6
        L1c6:
            com.apple.android.medialibrary.results.l r3 = r1.getSvQueryResults()
            if (r3 == 0) goto L1d6
            long[] r3 = r3.i()
            if (r3 == 0) goto L1d6
            java.util.List r6 = p042bi.n.l0(r3)
        L1d6:
            r3 = r6
            Fj.i r0 = p042bi.n.L(r0)
            Fj.h r4 = new Fj.h
            r4.<init>(r0)
            K9.d r0 = new K9.d
            r5 = r23
            r0.<init>(r5)
            Fj.e r8 = Fj.t.C(r4, r0)
            K9.e r0 = new K9.e
            r4 = r13
            r5 = r19
            r6 = r20
            r0.<init>(r1, r2, r3, r4, r5, r6)
            Fj.e r0 = Fj.t.I(r8, r0)
            java.util.List r6 = Fj.t.M(r0)
        L1fd:
            ci.b r0 = Bd.c.i()
            r0.add(r10)
            java.util.Collection r6 = (java.util.Collection) r6
            r0.addAll(r6)
            ci.b r0 = Bd.c.d(r0)
            o8.h r1 = new o8.h
            long r2 = java.lang.System.nanoTime()
            java.lang.String r4 = "Rev"
            java.lang.String r2 = C3.J.b(r2, r4)
            r1.<init>(r2, r0)
            r12.e(r1)
            K9.h r10 = new K9.h
            r16 = r7
            r14 = r19
            r15 = r20
            r10.<init>(r11, r12, r13, r14, r15, r16)
            return r10
        L22b:
            r0 = r7
            K9.h r1 = new K9.h
            r2 = 30
            r1.<init>(r11, r3, r0, r2)
            return r1
        L234:
            K9.h r0 = new K9.h
            r1 = 61
            r0.<init>(r3, r12, r3, r1)
            return r0
        L23c:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "maxUndoDepth must be positive"
            r0.<init>(r1)
            throw r0
    }
}
