package C8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends C8.c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.apple.android.music.playback.model.AudioQuality f1923c;

    public a(H8.b r3, java.util.ArrayList r4) {
            r2 = this;
            java.lang.String r0 = "downloadQueueItem"
            kotlin.jvm.internal.l.g(r3, r0)
            C8.c$a r0 = C8.c.a.DOWNLOAD_COMPLETE
            r2.<init>(r0, r3)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r4 = r4.iterator()
        L13:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L25
            java.lang.Object r0 = r4.next()
            boolean r1 = r0 instanceof p514z8.d
            if (r1 == 0) goto L13
            r3.add(r0)
            goto L13
        L25:
            java.util.Iterator r3 = r3.iterator()
        L29:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L42
            java.lang.Object r4 = r3.next()
            z8.d r4 = (p514z8.d) r4
            z8.a r4 = r4.f87267y
            com.apple.android.music.playback.model.AudioQuality r4 = r4.l
            if (r4 == 0) goto L29
            com.apple.android.music.playback.model.AudioQuality r0 = com.apple.android.music.playback.model.AudioQuality.NONE
            if (r4 == r0) goto L29
            r2.f1923c = r4
            return
        L42:
            java.util.NoSuchElementException r2 = new java.util.NoSuchElementException
            java.lang.String r3 = "Collection contains no element matching the predicate."
            r2.<init>(r3)
            throw r2
    }
}
