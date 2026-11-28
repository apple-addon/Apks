package K9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f10722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p298o8.b<K9.g> f10723b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.LinkedHashMap f10724c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.HashMap f10725d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.ArrayList<com.apple.android.music.mediaapi.models.MediaEntity> f10726e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.Map<java.lang.String, com.apple.android.music.mediaapi.repository.MediaApiResponse> f10727f;

    public h() {
            r2 = this;
            r0 = 63
            r1 = 0
            r2.<init>(r1, r1, r1, r0)
            return
    }

    public h(java.lang.String r2, p298o8.b r3, java.util.LinkedHashMap r4, java.util.HashMap r5, java.util.ArrayList r6, java.util.Map r7) {
            r1 = this;
            java.lang.String r0 = "playlistItems"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "containerIdToContainerData"
            kotlin.jvm.internal.l.g(r7, r0)
            r1.<init>()
            r1.f10722a = r2
            r1.f10723b = r3
            r1.f10724c = r4
            r1.f10725d = r5
            r1.f10726e = r6
            r1.f10727f = r7
            return
    }

    public h(java.lang.String r9, p298o8.i r10, java.util.LinkedHashMap r11, int r12) {
            r8 = this;
            r0 = r12 & 1
            if (r0 == 0) goto L5
            r9 = 0
        L5:
            r1 = r9
            r9 = r12 & 2
            if (r9 == 0) goto L2a
            o8.i r10 = new o8.i
            o8.e r2 = new o8.e
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r7 = 300(0x12c, float:4.2E-43)
            r2.<init>(r3, r4, r5, r6, r7)
            r10.<init>(r2)
        L2a:
            r2 = r10
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r9 = r12 & 32
            if (r9 == 0) goto L43
            java.util.HashMap r11 = new java.util.HashMap
            r11.<init>()
        L43:
            r0 = r8
            r6 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public final java.util.ArrayList a() {
            r2 = this;
            o8.b<K9.g> r2 = r2.f10723b
            java.util.List r2 = r2.b()
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = p042bi.p.A(r2, r1)
            r0.<init>(r1)
            java.util.Iterator r2 = r2.iterator()
        L17:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L29
            java.lang.Object r1 = r2.next()
            K9.g r1 = (K9.g) r1
            java.lang.String r1 = r1.f10719c
            r0.add(r1)
            goto L17
        L29:
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L4d
        L3:
            boolean r0 = r3 instanceof K9.h
            if (r0 != 0) goto L8
            goto L4b
        L8:
            K9.h r3 = (K9.h) r3
            java.lang.String r0 = r3.f10722a
            java.lang.String r1 = r2.f10722a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L15
            goto L4b
        L15:
            o8.b<K9.g> r0 = r2.f10723b
            o8.b<K9.g> r1 = r3.f10723b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L20
            goto L4b
        L20:
            java.util.LinkedHashMap r0 = r2.f10724c
            java.util.LinkedHashMap r1 = r3.f10724c
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L2b
            goto L4b
        L2b:
            java.util.HashMap r0 = r2.f10725d
            java.util.HashMap r1 = r3.f10725d
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L36
            goto L4b
        L36:
            java.util.ArrayList<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r2.f10726e
            java.util.ArrayList<com.apple.android.music.mediaapi.models.MediaEntity> r1 = r3.f10726e
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L41
            goto L4b
        L41:
            java.util.Map<java.lang.String, com.apple.android.music.mediaapi.repository.MediaApiResponse> r2 = r2.f10727f
            java.util.Map<java.lang.String, com.apple.android.music.mediaapi.repository.MediaApiResponse> r3 = r3.f10727f
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L4d
        L4b:
            r2 = 0
            return r2
        L4d:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r2 = this;
            java.lang.String r0 = r2.f10722a
            if (r0 != 0) goto L6
            r0 = 0
            goto La
        L6:
            int r0 = r0.hashCode()
        La:
            int r0 = r0 * 31
            o8.b<K9.g> r1 = r2.f10723b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            java.util.LinkedHashMap r0 = r2.f10724c
            int r0 = r0.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.util.HashMap r1 = r2.f10725d
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            java.util.ArrayList<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r2.f10726e
            int r0 = r0.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.util.Map<java.lang.String, com.apple.android.music.mediaapi.repository.MediaApiResponse> r2 = r2.f10727f
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PlaylistEditSessionData(containerId="
            r0.<init>(r1)
            java.lang.String r1 = r2.f10722a
            r0.append(r1)
            java.lang.String r1 = ", playlistItems="
            r0.append(r1)
            o8.b<K9.g> r1 = r2.f10723b
            r0.append(r1)
            java.lang.String r1 = ", mediaIdToPlaylistEditItem="
            r0.append(r1)
            java.util.LinkedHashMap r1 = r2.f10724c
            r0.append(r1)
            java.lang.String r1 = ", mediaIdToPersistentId="
            r0.append(r1)
            java.util.HashMap r1 = r2.f10725d
            r0.append(r1)
            java.lang.String r1 = ", mediaEntitiesToImport="
            r0.append(r1)
            java.util.ArrayList<com.apple.android.music.mediaapi.models.MediaEntity> r1 = r2.f10726e
            r0.append(r1)
            java.lang.String r1 = ", containerIdToContainerData="
            r0.append(r1)
            java.util.Map<java.lang.String, com.apple.android.music.mediaapi.repository.MediaApiResponse> r2 = r2.f10727f
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
