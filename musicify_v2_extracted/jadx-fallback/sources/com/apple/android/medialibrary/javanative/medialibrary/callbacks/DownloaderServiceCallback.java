package com.apple.android.medialibrary.javanative.medialibrary.callbacks;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(link = {"androidappmusic"})
public class DownloaderServiceCallback extends org.bytedeco.javacpp.FunctionPointer {
    private static final java.lang.String TAG = "DownloaderServiceCallback";
    private final p434v6.f proxy;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f37764a = null;

        static {
                com.apple.android.medialibrary.library.MediaLibrary$e[] r0 = com.apple.android.medialibrary.library.MediaLibrary.e.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.medialibrary.javanative.medialibrary.callbacks.DownloaderServiceCallback.a.f37764a = r0
                com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = com.apple.android.medialibrary.javanative.medialibrary.callbacks.DownloaderServiceCallback.a.f37764a     // Catch: java.lang.NoSuchFieldError -> L1d
                com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeAlbum     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = com.apple.android.medialibrary.javanative.medialibrary.callbacks.DownloaderServiceCallback.a.f37764a     // Catch: java.lang.NoSuchFieldError -> L28
                com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeTrack     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                return
        }
    }

    public DownloaderServiceCallback(p434v6.f r1) {
            r0 = this;
            r0.<init>()
            r0.allocate()
            r0.proxy = r1
            return
    }

    private native void allocate();

    private java.util.List<java.lang.Long> convertNativeVectorToList(com.apple.android.mediaservices.javanative.common.Int64Vector.Int64VectorNative r7) {
            r6 = this;
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            if (r7 == 0) goto L29
            long r0 = r7.size()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L29
            long r0 = r7.size()
            r2 = 0
        L16:
            long r3 = (long) r2
            int r5 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r5 >= 0) goto L29
            long r3 = r7.get(r3)
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            r6.add(r3)
            int r2 = r2 + 1
            goto L16
        L29:
            return r6
    }

    private void redownloadContainerIfNeeded(long r3) {
            r2 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L11
            r0 = 0
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 == 0) goto L11
            v6.f r2 = r2.proxy
            r2.c(r3)
        L11:
            return
    }

    public void call(@org.bytedeco.javacpp.annotation.ByVal com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative.SVMediaLibraryQueryResultsPtr r8, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.medialibrary.javanative.medialibrary.svevents.SVEntityChangedEvent.EntityChangedEventPtr r9) {
            r7 = this;
            java.util.Objects.toString(r8)
            r0 = 1
            if (r8 == 0) goto L17
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResults r1 = r8.get()
            if (r1 == 0) goto L17
            v6.f r1 = r7.proxy
            java.lang.String r2 = "deorphan"
            com.apple.android.medialibrary.results.i r8 = com.apple.android.medialibrary.results.i.o(r8, r0, r2)
            r1.a(r8)
        L17:
            if (r9 == 0) goto Lf5
            com.apple.android.medialibrary.javanative.medialibrary.svevents.SVEntityChangedEvent$EntityChangedEventNative r8 = r9.get()
            if (r8 == 0) goto Lf5
            com.apple.android.medialibrary.javanative.medialibrary.svevents.SVEntityChangedEvent$EntityChangedEventNative r8 = r9.get()
            r8.playlistEventType()
            com.apple.android.medialibrary.javanative.medialibrary.svevents.SVEntityChangedEvent$EntityChangedEventNative r8 = r9.get()
            r8.entityPid()
            com.apple.android.medialibrary.javanative.medialibrary.svevents.SVEntityChangedEvent$EntityChangedEventNative r8 = r9.get()
            r8.contentType()
            com.apple.android.medialibrary.javanative.medialibrary.svevents.SVEntityChangedEvent$EntityChangedEventNative r8 = r9.get()
            int r8 = r8.playlistEventType()
            v6.d r1 = p434v6.d.PINS_UPDATED
            int r1 = r1.e()
            if (r8 != r1) goto L63
            com.apple.android.medialibrary.library.MediaLibrary r8 = com.apple.android.medialibrary.library.a.d0()
            if (r8 == 0) goto L63
            com.apple.android.medialibrary.library.a r8 = (com.apple.android.medialibrary.library.a) r8
            android.content.Context r8 = r8.f37774c
            L6.a r8 = L6.a.d(r8)
            android.content.SharedPreferences r8 = r8.f11624a
            java.lang.String r1 = "pins_download"
            r2 = 0
            boolean r8 = r8.getBoolean(r1, r2)
            if (r8 == 0) goto L63
            v6.f r7 = r7.proxy
            r7.b()
            return
        L63:
            com.apple.android.medialibrary.javanative.medialibrary.svevents.SVEntityChangedEvent$EntityChangedEventNative r8 = r9.get()
            long r5 = r8.entityPid()
            com.apple.android.medialibrary.javanative.medialibrary.svevents.SVEntityChangedEvent$EntityChangedEventNative r8 = r9.get()
            int r8 = r8.contentType()
            com.apple.android.medialibrary.library.MediaLibrary$e r3 = com.apple.android.medialibrary.library.MediaLibrary.e.a(r8)
            com.apple.android.medialibrary.javanative.medialibrary.svevents.SVEntityChangedEvent$EntityChangedEventNative r8 = r9.get()
            com.apple.android.mediaservices.javanative.common.Int64Vector$Int64VectorNative r8 = r8.removed()
            int[] r1 = com.apple.android.medialibrary.javanative.medialibrary.callbacks.DownloaderServiceCallback.a.f37764a
            int r2 = r3.ordinal()
            r1 = r1[r2]
            if (r1 == r0) goto Lc5
            r0 = 2
            if (r1 == r0) goto L90
            r0 = 3
            if (r1 == r0) goto Laa
            goto Lf5
        L90:
            java.util.List r2 = r7.convertNativeVectorToList(r8)
            r2.size()
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto Laa
            v6.f r1 = r7.proxy
            com.apple.android.medialibrary.javanative.medialibrary.svevents.SVEntityChangedEvent$EntityChangedEventNative r0 = r9.get()
            int r4 = r0.playlistEventType()
            r1.d(r2, r3, r4, r5)
        Laa:
            java.util.List r2 = r7.convertNativeVectorToList(r8)
            r2.size()
            boolean r8 = r2.isEmpty()
            if (r8 != 0) goto Lf5
            v6.f r1 = r7.proxy
            com.apple.android.medialibrary.javanative.medialibrary.svevents.SVEntityChangedEvent$EntityChangedEventNative r7 = r9.get()
            int r4 = r7.playlistEventType()
            r1.d(r2, r3, r4, r5)
            return
        Lc5:
            com.apple.android.medialibrary.javanative.medialibrary.svevents.SVEntityChangedEvent$EntityChangedEventNative r0 = r9.get()
            r0.playlistEventType()
            java.util.List r2 = r7.convertNativeVectorToList(r8)
            r2.size()
            r7.redownloadContainerIfNeeded(r5)
            boolean r8 = r2.isEmpty()
            if (r8 != 0) goto Lf5
            com.apple.android.medialibrary.javanative.medialibrary.svevents.SVEntityChangedEvent$EntityChangedEventNative r8 = r9.get()
            int r4 = r8.playlistEventType()
            v6.d r8 = p434v6.d.UPDATED_PLAYLIST
            int r8 = r8.e()
            if (r4 != r8) goto Led
            goto Lf5
        Led:
            r2.size()
            v6.f r1 = r7.proxy
            r1.d(r2, r3, r4, r5)
        Lf5:
            return
    }
}
