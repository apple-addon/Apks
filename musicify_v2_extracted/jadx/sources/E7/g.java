package E7;

import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.MusicVideo;
import com.apple.android.music.mediaapi.models.Song;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f3220a = new g();

    public static boolean a(int i10, int i11, int i12) {
        return (i11 > 0 && i12 > 0 && i11 < i12 && i10 == 1) || (i11 > 0 && i12 > 0 && i11 >= i12);
    }

    public static D7.o b(MediaEntity mediaEntity) {
        if (!(mediaEntity instanceof Song) && !(mediaEntity instanceof MusicVideo)) {
            return D7.o.c.f2730b;
        }
        LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
        if (libraryAttributes == null || !libraryAttributes.getInMyLibrary()) {
            return D7.o.c.f2730b;
        }
        com.apple.android.music.download.controller.a.f43025a.getClass();
        int i10 = com.apple.android.music.download.controller.a.i(mediaEntity);
        if (i10 != 0 && i10 != 1) {
            if (i10 == 2) {
                D7.o.f2721a.getClass();
                return D7.o.b.f2726d;
            }
            if (i10 == 3) {
                D7.o.f2721a.getClass();
                return D7.o.b.f2728f;
            }
            if (i10 != 4) {
                switch (i10) {
                    case 8:
                        D7.o.f2721a.getClass();
                        return D7.o.b.f2725c;
                    case 9:
                        D7.o.f2721a.getClass();
                        return D7.o.b.f2727e;
                    case 10:
                        D7.o.f2721a.getClass();
                        return D7.o.b.f2729g;
                    default:
                        throw new IllegalStateException(("Unhandled @State value " + i10 + " in Int.toTrackLibraryState()").toString());
                }
            }
        }
        D7.o.f2721a.getClass();
        return D7.o.b.f2724b;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x004c  */
    public static B7.g c(MediaEntity mediaEntity, int i10) {
        B7.g gVar;
        if (mediaEntity == null) {
            return B7.g.e.f953a;
        }
        LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
        boolean z10 = false;
        if (libraryAttributes != null && libraryAttributes.getInMyLibrary()) {
            z10 = true;
        }
        LibraryAttributes libraryAttributes2 = mediaEntity.getLibraryAttributes();
        if (libraryAttributes2 == null || libraryAttributes2.getActionButtonState() != 2) {
            LibraryAttributes libraryAttributes3 = mediaEntity.getLibraryAttributes();
            if (libraryAttributes3 == null || libraryAttributes3.getActionButtonState() != 4) {
                LibraryAttributes libraryAttributes4 = mediaEntity.getLibraryAttributes();
                if (libraryAttributes4 == null || !libraryAttributes4.getIsDownloaded()) {
                    com.apple.android.music.download.controller.a.f43025a.getClass();
                    if (com.apple.android.music.download.controller.a.j(mediaEntity, i10)) {
                        gVar = B7.g.a.f949a;
                    } else {
                        gVar = z10 ? B7.g.d.f952a : B7.g.e.f953a;
                    }
                } else {
                    gVar = B7.g.a.f949a;
                }
            } else {
                gVar = B7.g.c.f951a;
            }
        } else {
            gVar = B7.g.b.f950a;
        }
        mediaEntity.getId();
        mediaEntity.getTitle();
        Objects.toString(gVar);
        return gVar;
    }
}
