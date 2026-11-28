package p180I9;

import com.apple.android.music.mediaapi.models.LibraryPlaylist;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19960B;
import p355Qj.InterfaceC4866h;
import p740l0.C20052b1;

/* JADX INFO: renamed from: I9.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C2330l implements InterfaceC4866h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7569a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f7570b;

    public /* synthetic */ C2330l(Object obj, int i10) {
        this.f7569a = i10;
        this.f7570b = obj;
    }

    @Override // p355Qj.InterfaceC4866h
    public final Object emit(Object obj, Continuation continuation) {
        MediaEntity[] playlistItems;
        MediaEntity[] data;
        MediaEntity[] data2;
        switch (this.f7569a) {
            case 0:
                MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
                boolean z10 = false;
                if (((mediaApiResponse == null || (data2 = mediaApiResponse.getData()) == null) ? 0 : data2.length) > 0) {
                    MediaEntity mediaEntity = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) ? null : data[0];
                    LibraryPlaylist libraryPlaylist = mediaEntity instanceof LibraryPlaylist ? (LibraryPlaylist) mediaEntity : null;
                    if (libraryPlaylist != null && (playlistItems = libraryPlaylist.getPlaylistItems()) != null) {
                        z10 = !(playlistItems.length == 0);
                    }
                    ((C19960B) this.f7570b).f64583a = z10;
                }
                break;
            default:
                ((C20052b1) this.f7570b).f64794m0.setValue(Boolean.FALSE);
                break;
        }
        return Unit.f64582a;
    }
}
