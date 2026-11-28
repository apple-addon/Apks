package D8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.model.BaseContentItem f2754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f2755b;

    public b(com.apple.android.music.model.BaseContentItem r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f2754a = r2
            r1.f2755b = r3
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof D8.b
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            D8.b r5 = (D8.b) r5
            com.apple.android.music.model.BaseContentItem r1 = r5.f2754a
            com.apple.android.music.model.BaseContentItem r3 = r4.f2754a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r4 = r4.f2755b
            java.lang.String r5 = r5.f2755b
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            com.apple.android.music.model.BaseContentItem r0 = r1.f2754a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            java.lang.String r1 = r1.f2755b
            if (r1 != 0) goto Le
            r1 = 0
            goto L12
        Le:
            int r1 = r1.hashCode()
        L12:
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "LyricsDownloadRequest(item="
            r0.<init>(r1)
            com.apple.android.music.model.BaseContentItem r1 = r2.f2754a
            r0.append(r1)
            java.lang.String r1 = ", lyricsTtml="
            r0.append(r1)
            java.lang.String r2 = r2.f2755b
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
