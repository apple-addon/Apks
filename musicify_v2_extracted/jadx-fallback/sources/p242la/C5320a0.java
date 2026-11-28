package p242la;

/* JADX INFO: renamed from: la.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C5320a0 implements p308oi.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.profiles2.ArtistFragment f63846a;

    public /* synthetic */ C5320a0(com.apple.android.music.profiles2.ArtistFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f63846a = r1
            return
    }

    public final java.lang.Object a(java.lang.Object r10, java.lang.Object r11, java.lang.Object r12, java.lang.Object r13, java.lang.Object r14, java.lang.Object r15) {
            r9 = this;
            r0 = 1
            java.lang.String r10 = (java.lang.String) r10
            com.apple.android.music.mediaapi.models.internals.Relationship r11 = (com.apple.android.music.mediaapi.models.internals.Relationship) r11
            com.apple.android.music.mediaapi.models.internals.Relationship r12 = (com.apple.android.music.mediaapi.models.internals.Relationship) r12
            r4 = r13
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r14 = (java.lang.String) r14
            java.util.Map r15 = (java.util.Map) r15
            int r13 = com.apple.android.music.profiles2.ArtistFragment.f47871f
            java.lang.String r13 = "key"
            kotlin.jvm.internal.l.g(r10, r13)
            java.lang.String r13 = "variants"
            kotlin.jvm.internal.l.g(r15, r13)
            com.apple.android.music.profiles2.ArtistFragment r9 = r9.f63846a
            boolean r13 = r9.isFragmentFinishing()
            if (r13 == 0) goto L24
            goto L194
        L24:
            java.lang.String r13 = "nearby-upcoming-concerts"
            boolean r13 = r10.equals(r13)
            if (r13 != 0) goto L18f
            java.lang.String r13 = "ALL_UPCOMING_CONCERTS"
            boolean r13 = r10.equals(r13)
            if (r13 == 0) goto L36
            goto L18f
        L36:
            if (r11 != 0) goto L3a
            goto L194
        L3a:
            java.lang.String r13 = "albums"
            java.lang.Object r13 = r15.get(r13)
            java.util.List r13 = (java.util.List) r13
            r15 = 0
            if (r13 == 0) goto L4f
            java.lang.String r1 = "release-year"
            boolean r13 = r13.contains(r1)
            if (r13 != r0) goto L4f
            r13 = r0
            goto L50
        L4f:
            r13 = r15
        L50:
            java.lang.String r1 = "ESSENTIALS"
            boolean r1 = r10.equals(r1)
            r2 = 0
            if (r1 == 0) goto L7b
            boolean r1 = p242la.C5335f0.A(r11)
            if (r1 != 0) goto L7b
            r11.getHref()
            r11.getNext()
            java.lang.String r10 = r11.getHref()
            if (r10 == 0) goto L72
            boolean r12 = Gj.A.Q(r10)
            if (r12 != 0) goto L72
            r2 = r10
        L72:
            if (r2 != 0) goto L75
            goto L76
        L75:
            r14 = r2
        L76:
            r9.A1(r14, r11, r4, r13)
            goto L194
        L7b:
            java.lang.String r1 = "MORE_TO_HEAR"
            boolean r1 = r10.equals(r1)
            if (r1 == 0) goto La1
            boolean r1 = p242la.C5335f0.A(r11)
            if (r1 != 0) goto La1
            java.lang.String r1 = r11.getHref()
            if (r1 == 0) goto L96
            boolean r3 = Gj.A.Q(r1)
            if (r3 != 0) goto L96
            goto L97
        L96:
            r1 = r2
        L97:
            if (r1 != 0) goto L9a
            r1 = r14
        L9a:
            if (r1 == 0) goto La1
            r9.A1(r1, r11, r4, r13)
            goto L194
        La1:
            if (r12 == 0) goto Lb6
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r12.getEntities()
            if (r1 == 0) goto Lb6
            java.lang.Object r1 = p042bi.n.S(r1)
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            if (r1 == 0) goto Lb6
            java.lang.String r1 = r1.getHref()
            goto Lb7
        Lb6:
            r1 = r2
        Lb7:
            if (r1 == 0) goto Lc0
            boolean r3 = Gj.A.Q(r1)
            if (r3 != 0) goto Lc0
            goto Lc1
        Lc0:
            r1 = r2
        Lc1:
            if (r1 != 0) goto Lca
            if (r14 == 0) goto Lca
            r9.A1(r14, r11, r4, r13)
            goto L194
        Lca:
            android.os.Bundle r14 = new android.os.Bundle
            r14.<init>()
            java.lang.String r1 = "TOP_SONGS"
            boolean r1 = r10.equals(r1)
            java.lang.String r3 = "intent_key_is_from_top_songs"
            r14.putBoolean(r3, r1)
            java.lang.String r1 = "albumsShowReleaseYear"
            r14.putBoolean(r1, r13)
            com.apple.android.music.common.t0 r1 = r9.x1()
            android.view.View r7 = r9.v1()
            r1.getClass()
            if (r12 == 0) goto Lff
            com.apple.android.music.mediaapi.models.MediaEntity[] r9 = r12.getEntities()
            if (r9 == 0) goto Lff
            java.lang.Object r9 = p042bi.n.S(r9)
            com.apple.android.music.mediaapi.models.MediaEntity r9 = (com.apple.android.music.mediaapi.models.MediaEntity) r9
            if (r9 == 0) goto Lff
            java.lang.String r9 = r9.getHref()
            goto L100
        Lff:
            r9 = r2
        L100:
            if (r9 != 0) goto L104
            goto L194
        L104:
            com.apple.android.music.mediaapi.models.MediaEntity[] r12 = r11.getEntities()
            if (r12 == 0) goto L194
            java.lang.Object r12 = p042bi.n.S(r12)
            com.apple.android.music.mediaapi.models.MediaEntity r12 = (com.apple.android.music.mediaapi.models.MediaEntity) r12
            if (r12 == 0) goto L194
            r12.getContentType()
            android.os.Bundle r6 = new android.os.Bundle
            r6.<init>(r14)
            java.lang.String r12 = "profileViewRelationShipKey"
            r6.putString(r12, r10)
            int r10 = r1.f41705y
            int r10 = r10 + r0
            java.lang.String r12 = "intent_key_fragments_to_pop"
            r6.putInt(r12, r10)
            java.lang.String r10 = "KEY_PAGINATION_CANVAS_PAGE"
            r6.putBoolean(r10, r0)
            android.net.Uri r9 = android.net.Uri.parse(r9)
            android.net.Uri$Builder r9 = r9.buildUpon()
            java.lang.String r10 = "include"
            java.lang.String r12 = "contents"
            android.net.Uri$Builder r9 = r9.appendQueryParameter(r10, r12)
            java.lang.String r10 = "extend"
            java.lang.String r12 = "seeAllDisplay"
            android.net.Uri$Builder r9 = r9.appendQueryParameter(r10, r12)
            java.lang.String r10 = "omit[resource]"
            java.lang.String r12 = "autos"
            android.net.Uri$Builder r9 = r9.appendQueryParameter(r10, r12)
            java.lang.String r10 = "platform"
            java.lang.String r12 = "android"
            android.net.Uri$Builder r9 = r9.appendQueryParameter(r10, r12)
            android.net.Uri r9 = r9.build()
            java.lang.String r9 = r9.toString()
            java.lang.String r10 = "toString(...)"
            kotlin.jvm.internal.l.f(r9, r10)
            java.lang.String r10 = r11.getNext()
            if (r10 == 0) goto L16d
            boolean r10 = Gj.A.Q(r10)
            if (r10 == 0) goto L16e
        L16d:
            r15 = r0
        L16e:
            r3 = r15 ^ 1
            if (r15 != 0) goto L181
            java.lang.Integer r10 = com.apple.android.music.utils.C4170q0.a(r11)
            if (r10 == 0) goto L181
            int r10 = r10.intValue()
            java.lang.String r12 = "KEY_PAGINATION_OFFSET"
            r6.putInt(r12, r10)
        L181:
            com.apple.android.music.mediaapi.models.MediaEntity[] r10 = r11.getEntities()
            int r5 = com.apple.android.music.common.C3492t0.z0(r10, r2, r3)
            r8 = 1
            r2 = r9
            r1.C0(r2, r3, r4, r5, r6, r7, r8)
            goto L194
        L18f:
            java.lang.String r10 = "seeAll"
            r9.z1(r10)
        L194:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
