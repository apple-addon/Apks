package I9;

import Qj.InterfaceC1833h;
import com.apple.android.music.mediaapi.models.LibraryPlaylist;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.B;
import p233l0.b1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class l implements InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7491b;

    public /* synthetic */ l(Object obj, int i10) {
        this.f7490a = i10;
        this.f7491b = obj;
    }

    @Override // Qj.InterfaceC1833h
    public final Object emit(Object obj, Continuation continuation) {
        MediaEntity[] playlistItems;
        MediaEntity[] data;
        MediaEntity[] data2;
        switch (this.f7490a) {
            case 0:
                MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
                boolean z10 = false;
                if (((mediaApiResponse == null || (data2 = mediaApiResponse.getData()) == null) ? 0 : data2.length) > 0) {
                    MediaEntity mediaEntity = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) ? null : data[0];
                    LibraryPlaylist libraryPlaylist = mediaEntity instanceof LibraryPlaylist ? (LibraryPlaylist) mediaEntity : null;
                    if (libraryPlaylist != null && (playlistItems = libraryPlaylist.getPlaylistItems()) != null) {
                        z10 = !(playlistItems.length == 0);
                    }
                    ((B) this.f7491b).f62965a = z10;
                }
                break;
            default:
                ((b1) this.f7491b).f63173m0.setValue(Boolean.FALSE);
                break;
        }
        return Unit.f62964a;
    }
}
