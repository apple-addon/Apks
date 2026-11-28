package com.apple.android.music.data.storeplatform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ContentTypeToMediaLibraryEntityType {
    public ContentTypeToMediaLibraryEntityType() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final com.apple.android.medialibrary.library.MediaLibrary.e mapContentTypeToEntityType(int r1) {
            r0 = 26
            if (r1 == r0) goto L25
            r0 = 27
            if (r1 == r0) goto L22
            r0 = 30
            if (r1 == r0) goto L22
            r0 = 33
            if (r1 == r0) goto L1f
            switch(r1) {
                case 1: goto L22;
                case 2: goto L22;
                case 3: goto L25;
                case 4: goto L1c;
                case 5: goto L25;
                case 6: goto L1f;
                case 7: goto L19;
                case 8: goto L16;
                default: goto L13;
            }
        L13:
            com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeUnknown
            return r1
        L16:
            com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeGenre
            return r1
        L19:
            com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeComposer
            return r1
        L1c:
            com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
            return r1
        L1f:
            com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeAlbumArtist
            return r1
        L22:
            com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeTrack
            return r1
        L25:
            com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeAlbum
            return r1
    }
}
