package p991z7;

import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import kotlin.Pair;

/* JADX INFO: renamed from: z7.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C25754a {
    /* JADX INFO: renamed from: a */
    public static Pair m32178a(MediaEntity mediaEntity) {
        Attributes attributes;
        Integer trackCount;
        LibraryAttributes libraryAttributes = mediaEntity != null ? mediaEntity.getLibraryAttributes() : null;
        AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes : null;
        int iIntValue = 0;
        int libraryItemCount = albumLibraryAttributes != null ? albumLibraryAttributes.getLibraryItemCount() : 0;
        if (mediaEntity != null && (attributes = mediaEntity.getAttributes()) != null && (trackCount = attributes.getTrackCount()) != null) {
            iIntValue = trackCount.intValue();
        }
        return new Pair(Integer.valueOf(libraryItemCount), Integer.valueOf(iIntValue));
    }

    /* JADX INFO: renamed from: b */
    public static int m32179b(Album album, MediaEntity[] mediaEntityArr, int i10, boolean z10) {
        Integer trackCount;
        Attributes attributes = album.getAttributes();
        int iIntValue = (attributes == null || (trackCount = attributes.getTrackCount()) == null) ? 0 : trackCount.intValue();
        LibraryAttributes libraryAttributes = album.getLibraryAttributes();
        AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes : null;
        Integer numValueOf = albumLibraryAttributes != null ? Integer.valueOf(albumLibraryAttributes.getLibraryItemCount()) : null;
        if (i10 != 1 || z10 || !(album.getLibraryAttributes() instanceof AlbumLibraryAttributes)) {
            return iIntValue;
        }
        if ((numValueOf == null || numValueOf.intValue() != 0) && numValueOf != null) {
            return numValueOf.intValue();
        }
        if ((mediaEntityArr != null ? Integer.valueOf(mediaEntityArr.length) : null) != null) {
            return mediaEntityArr.length;
        }
        return 0;
    }
}
