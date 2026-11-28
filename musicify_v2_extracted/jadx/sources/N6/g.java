package N6;

import com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface g {

    /* JADX INFO: compiled from: MusicApp */
    public enum a {
        None(0),
        Downloaded(1);

        private int state;

        a(int i10) {
            this.state = i10;
        }

        public final int a() {
            return this.state;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum b {
        Unknown(0),
        None(1),
        Liked(2),
        Unliked(3);

        private int state;

        b(int i10) {
            this.state = i10;
        }

        public final int a() {
            return this.state;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum c {
        MediaTypeSong(1),
        MediaTypeMusicVideo(2),
        MediaTypeTVShow(4),
        MediaTypeMovie(8);

        private int type;

        c(int i10) {
            this.type = i10;
        }

        public final int a() {
            return this.type;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum d {
        SVDefaultParams(0),
        SVItemQueryParams(1),
        SVAlbumQueryParams(2),
        SVArtistQueryParams(3),
        SVPlaylistQueryParams(4),
        SVGenreQueryParams(5),
        SVComposerQueryParams(6);

        private int paramsType;

        d(int i10) {
            this.paramsType = i10;
        }

        public final int a() {
            return this.paramsType;
        }
    }

    boolean a();

    void b(a aVar);

    void c(boolean z10);

    void d(l lVar);

    boolean e();

    void f(N6.d dVar);

    j g();

    a getDownloadState();

    void h(M6.d dVar);

    SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr i();

    boolean j();
}
