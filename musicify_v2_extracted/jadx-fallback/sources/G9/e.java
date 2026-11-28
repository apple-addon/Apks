package G9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p298o8.h<K9.g> f5152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.MediaEntity> f5153b;

    public e(p298o8.h<K9.g> r2, java.util.Map<java.lang.String, ? extends com.apple.android.music.mediaapi.models.MediaEntity> r3) {
            r1 = this;
            java.lang.String r0 = "newMediaEntities"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f5152a = r2
            r1.f5153b = r3
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof G9.e
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            G9.e r5 = (G9.e) r5
            o8.h<K9.g> r1 = r5.f5152a
            o8.h<K9.g> r3 = r4.f5152a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.MediaEntity> r4 = r4.f5153b
            java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.MediaEntity> r5 = r5.f5153b
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            o8.h<K9.g> r0 = r1.f5152a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.MediaEntity> r1 = r1.f5153b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AnthemRevisionData(latestServerRevision="
            r0.<init>(r1)
            o8.h<K9.g> r1 = r2.f5152a
            r0.append(r1)
            java.lang.String r1 = ", newMediaEntities="
            r0.append(r1)
            java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.MediaEntity> r2 = r2.f5153b
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
