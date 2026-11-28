package p513z7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {
    public static kotlin.Pair a(com.apple.android.music.mediaapi.models.MediaEntity r3) {
            r0 = 0
            if (r3 == 0) goto L8
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r3.getLibraryAttributes()
            goto L9
        L8:
            r1 = r0
        L9:
            boolean r2 = r1 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r2 == 0) goto L10
            r0 = r1
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r0 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r0
        L10:
            r1 = 0
            if (r0 == 0) goto L18
            int r0 = r0.getLibraryItemCount()
            goto L19
        L18:
            r0 = r1
        L19:
            if (r3 == 0) goto L2b
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r3.getAttributes()
            if (r3 == 0) goto L2b
            java.lang.Integer r3 = r3.getTrackCount()
            if (r3 == 0) goto L2b
            int r1 = r3.intValue()
        L2b:
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r3.<init>(r0, r1)
            return r3
    }

    public static int b(com.apple.android.music.mediaapi.models.Album r5, com.apple.android.music.mediaapi.models.MediaEntity[] r6, int r7, boolean r8) {
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r5.getAttributes()
            r1 = 0
            if (r0 == 0) goto L12
            java.lang.Integer r0 = r0.getTrackCount()
            if (r0 == 0) goto L12
            int r0 = r0.intValue()
            goto L13
        L12:
            r0 = r1
        L13:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r2 = r5.getLibraryAttributes()
            boolean r3 = r2 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            r4 = 0
            if (r3 == 0) goto L1f
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r2 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r2
            goto L20
        L1f:
            r2 = r4
        L20:
            if (r2 == 0) goto L2b
            int r2 = r2.getLibraryItemCount()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L2c
        L2b:
            r2 = r4
        L2c:
            r3 = 1
            if (r7 != r3) goto L55
            if (r8 != 0) goto L55
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r5.getLibraryAttributes()
            boolean r5 = r5 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r5 == 0) goto L55
            if (r2 != 0) goto L3c
            goto L42
        L3c:
            int r5 = r2.intValue()
            if (r5 == 0) goto L49
        L42:
            if (r2 == 0) goto L49
            int r5 = r2.intValue()
            return r5
        L49:
            if (r6 == 0) goto L50
            int r5 = r6.length
            java.lang.Integer r4 = java.lang.Integer.valueOf(r5)
        L50:
            if (r4 == 0) goto L54
            int r5 = r6.length
            return r5
        L54:
            return r1
        L55:
            return r0
    }
}
