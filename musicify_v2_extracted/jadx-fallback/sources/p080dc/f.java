package p080dc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p080dc.f f56736a = null;

    static {
            dc.f r0 = new dc.f
            r0.<init>()
            p080dc.f.f56736a = r0
            return
    }

    public final java.lang.Object a(p150gi.c r8, java.lang.String r9, java.util.List r10) {
            r7 = this;
            boolean r0 = r8 instanceof p080dc.e
            if (r0 == 0) goto L13
            r0 = r8
            dc.e r0 = (p080dc.e) r0
            int r1 = r0.f56735d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f56735d = r1
            goto L18
        L13:
            dc.e r0 = new dc.e
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r7 = r0.f56733b
            fi.a r8 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f56735d
            r2 = 1
            if (r1 == 0) goto L34
            if (r1 != r2) goto L2c
            java.util.List r8 = r0.f56732a
            r10 = r8
            java.util.List r10 = (java.util.List) r10
            p020ai.r.b(r7)
            goto L94
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            p020ai.r.b(r7)
            boolean r7 = r10.isEmpty()
            if (r7 == 0) goto L40
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L40:
            r7 = r10
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.ArrayList r1 = new java.util.ArrayList
            r3 = 10
            int r3 = p042bi.p.A(r7, r3)
            r1.<init>(r3)
            java.util.Iterator r7 = r7.iterator()
        L52:
            boolean r3 = r7.hasNext()
            if (r3 == 0) goto L66
            java.lang.Object r3 = r7.next()
            com.apple.android.music.playback.model.StoreMediaItem r3 = (com.apple.android.music.playback.model.StoreMediaItem) r3
            java.lang.String r3 = r3.getPlaybackStoreId()
            r1.add(r3)
            goto L52
        L66:
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.String r3 = "fields[albums]"
            java.lang.String r4 = "editorialVideo"
            r7.<init>(r3, r4)
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.String r4 = "include[songs]"
            java.lang.String r5 = "albums"
            r3.<init>(r4, r5)
            kotlin.Pair[] r7 = new kotlin.Pair[]{r7, r3}
            java.util.Map r7 = p042bi.H.s(r7)
            w9.a r3 = E.a.h()
            r4 = r10
            java.util.List r4 = (java.util.List) r4
            r0.f56732a = r4
            r0.f56735d = r2
            w9.Q r3 = (p455w9.Q) r3
            java.lang.Object r7 = r3.H(r9, r1, r7, r0)
            if (r7 != r8) goto L94
            return r8
        L94:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r7 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r7
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.util.Iterator r8 = r10.iterator()
        L9c:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto Le6
            java.lang.Object r9 = r8.next()
            com.apple.android.music.playback.model.StoreMediaItem r9 = (com.apple.android.music.playback.model.StoreMediaItem) r9
            r10 = 0
            if (r7 == 0) goto Lcb
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r7.getData()
            if (r0 == 0) goto Lcb
            int r1 = r0.length
            r2 = 0
            r3 = r2
        Lb4:
            if (r3 >= r1) goto Lcb
            r4 = r0[r3]
            java.lang.String r5 = r4.getId()
            java.lang.String r6 = r9.getPlaybackStoreId()
            boolean r5 = Gj.w.y(r5, r6, r2)
            if (r5 == 0) goto Lc8
            r10 = r4
            goto Lcb
        Lc8:
            int r3 = r3 + 1
            goto Lb4
        Lcb:
            if (r10 == 0) goto Ld8
            java.util.Map r0 = r10.getEditorialVideos()
            if (r0 == 0) goto Ld8
            com.apple.android.music.playback.model.Util r1 = com.apple.android.music.playback.model.Util.INSTANCE
            r1.applyEditorialVideo(r9, r0)
        Ld8:
            if (r10 == 0) goto L9c
            java.lang.String[] r10 = r10.getArtworkJoeColors()
            if (r10 == 0) goto L9c
            com.apple.android.music.playback.model.Util r0 = com.apple.android.music.playback.model.Util.INSTANCE
            r0.applyArtworkJoeColors(r9, r10)
            goto L9c
        Le6:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
