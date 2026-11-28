package I9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class l implements Qj.InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f7491b;

    public /* synthetic */ l(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f7490a = r2
            r0.f7491b = r1
            r0.<init>()
            return
    }

    @Override // Qj.InterfaceC1833h
    public final java.lang.Object emit(java.lang.Object r3, kotlin.coroutines.Continuation r4) {
            r2 = this;
            int r4 = r2.f7490a
            switch(r4) {
                case 0: goto L15;
                default: goto L5;
            }
        L5:
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            java.lang.Object r2 = r2.f7491b
            l0.b1 r2 = (p233l0.b1) r2
            z0.C0 r2 = r2.f63173m0
            r2.setValue(r3)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L15:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r3 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r3
            r4 = 0
            if (r3 == 0) goto L22
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r3.getData()
            if (r0 == 0) goto L22
            int r0 = r0.length
            goto L23
        L22:
            r0 = r4
        L23:
            if (r0 <= 0) goto L4d
            r0 = 0
            if (r3 == 0) goto L31
            com.apple.android.music.mediaapi.models.MediaEntity[] r3 = r3.getData()
            if (r3 == 0) goto L31
            r3 = r3[r4]
            goto L32
        L31:
            r3 = r0
        L32:
            boolean r1 = r3 instanceof com.apple.android.music.mediaapi.models.LibraryPlaylist
            if (r1 == 0) goto L39
            r0 = r3
            com.apple.android.music.mediaapi.models.LibraryPlaylist r0 = (com.apple.android.music.mediaapi.models.LibraryPlaylist) r0
        L39:
            if (r0 == 0) goto L47
            com.apple.android.music.mediaapi.models.MediaEntity[] r3 = r0.getPlaylistItems()
            if (r3 == 0) goto L47
            int r3 = r3.length
            r0 = 1
            if (r3 != 0) goto L46
            r4 = r0
        L46:
            r4 = r4 ^ r0
        L47:
            java.lang.Object r2 = r2.f7491b
            kotlin.jvm.internal.B r2 = (kotlin.jvm.internal.B) r2
            r2.f62965a = r4
        L4d:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
