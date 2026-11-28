package p280N6;

import com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams;
import p259M6.C3651d;

/* JADX INFO: renamed from: N6.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC3919g {

    /* JADX INFO: renamed from: N6.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public enum a {
        None(0),
        Downloaded(1);

        private int state;

        a(int i10) {
            this.state = i10;
        }

        /* JADX INFO: renamed from: a */
        public final int m6007a() {
            return this.state;
        }
    }

    /* JADX INFO: renamed from: N6.g$b */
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

        /* JADX INFO: renamed from: a */
        public final int m6008a() {
            return this.state;
        }
    }

    /* JADX INFO: renamed from: N6.g$c */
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

        /* JADX INFO: renamed from: a */
        public final int m6009a() {
            return this.type;
        }
    }

    /* JADX INFO: renamed from: N6.g$d */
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

        /* JADX INFO: renamed from: a */
        public final int m6010a() {
            return this.paramsType;
        }
    }

    /* JADX INFO: renamed from: a */
    boolean mo5998a();

    /* JADX INFO: renamed from: b */
    void mo5999b(a aVar);

    /* JADX INFO: renamed from: c */
    void mo6000c(boolean z10);

    /* JADX INFO: renamed from: d */
    void mo6001d(C3924l c3924l);

    /* JADX INFO: renamed from: e */
    boolean mo6002e();

    /* JADX INFO: renamed from: f */
    void mo6003f(C3916d c3916d);

    /* JADX INFO: renamed from: g */
    C3922j mo6004g();

    a getDownloadState();

    /* JADX INFO: renamed from: h */
    void mo6005h(C3651d c3651d);

    /* JADX INFO: renamed from: i */
    SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr mo5988i();

    /* JADX INFO: renamed from: j */
    boolean mo6006j();
}
