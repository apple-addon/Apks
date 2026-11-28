package p280N6;

import com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams;
import com.apple.android.medialibrary.javanative.medialibrary.query.params.SVPlaylistQueryParams;

/* JADX INFO: renamed from: N6.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3921i extends AbstractC3920h {

    /* JADX INFO: renamed from: p */
    public int f13354p;

    /* JADX INFO: renamed from: q */
    public long f13355q;

    /* JADX INFO: renamed from: r */
    public boolean f13356r;

    /* JADX INFO: renamed from: s */
    public boolean f13357s;

    /* JADX INFO: renamed from: t */
    public boolean f13358t;

    /* JADX INFO: renamed from: u */
    public boolean f13359u;

    /* JADX INFO: renamed from: v */
    public c f13360v;

    /* JADX INFO: renamed from: N6.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AbstractC3920h.a {

        /* JADX INFO: renamed from: m */
        public long f13361m;

        /* JADX INFO: renamed from: n */
        public boolean f13362n;

        /* JADX INFO: renamed from: o */
        public int f13363o;

        /* JADX INFO: renamed from: p */
        public boolean f13364p;

        /* JADX INFO: renamed from: q */
        public final c f13365q;

        /* JADX INFO: renamed from: r */
        public boolean f13366r;

        /* JADX INFO: renamed from: s */
        public final boolean f13367s;

        public a() {
            this.f13342a = C3924l.m6016a(C3924l.a.NONE);
            this.f13361m = 0L;
            this.f13363o = b.USER_CREATED_PLAYLISTS.m6014a() | b.APPLE_MUSIC_PLAYLISTS.m6014a() | b.SMART_PLAYLISTS.m6014a() | b.PERSONALIZED_PLAYLISTS.m6014a() | b.COLLABORATIVE_PLAYLISTS.m6014a();
            this.f13365q = c.ANY;
            this.f13362n = false;
            this.f13366r = false;
            this.f13367s = true;
        }

        @Override // p280N6.AbstractC3920h.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC3919g mo5990a() {
            C3921i c3921i = new C3921i(this.f13342a, this.f13343b, this.f13344c, this.f13345d, this.f13346e, this.f13347f, this.f13348g, this.f13350i, this.f13349h, this.f13351j, this.f13353l, this.f13352k);
            c3921i.f13354p = this.f13363o;
            c3921i.f13355q = this.f13361m;
            c3921i.f13356r = this.f13364p;
            c3921i.f13360v = this.f13365q;
            c3921i.f13357s = this.f13362n;
            c3921i.f13358t = this.f13366r;
            c3921i.f13359u = this.f13367s;
            return c3921i;
        }

        /* JADX INFO: renamed from: b */
        public final void m6013b(b bVar) {
            this.f13363o = bVar.m6014a();
        }
    }

    /* JADX INFO: renamed from: N6.i$b */
    /* JADX INFO: compiled from: MusicApp */
    public enum b {
        USER_CREATED_PLAYLISTS(1),
        APPLE_MUSIC_PLAYLISTS(2),
        SMART_PLAYLISTS(4),
        PERSONALIZED_PLAYLISTS(8),
        COLLABORATIVE_PLAYLISTS(16),
        FAVORITES_PLAYLIST(32);

        private final int playlistsType;

        b(int i10) {
            this.playlistsType = i10;
        }

        /* JADX INFO: renamed from: a */
        public final int m6014a() {
            return this.playlistsType;
        }
    }

    /* JADX INFO: renamed from: N6.i$c */
    /* JADX INFO: compiled from: MusicApp */
    public enum c {
        ANY(0),
        PUBLIC(1),
        NOT_PUBLIC(2);

        private final int status;

        c(int i10) {
            this.status = i10;
        }

        /* JADX INFO: renamed from: a */
        public final int m6015a() {
            return this.status;
        }
    }

    @Override // p280N6.InterfaceC3919g
    /* JADX INFO: renamed from: i */
    public final SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr mo5988i() {
        SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtrCreate = SVPlaylistQueryParams.SVPlaylistQueryParamsPtr.create(this.f13354p, this.f13355q, this.f13356r, this.f13327a, this.f13328b, this.f13329c, this.f13331e, this.f13332f, this.f13360v, this.f13357s, this.f13338l, this.f13358t, this.f13359u, this.f13340n);
        if (this.f13337k != null) {
            sVMediaLibraryQueryParamsPtrCreate.get().setItemInfo(this.f13337k.f12459a);
        }
        return sVMediaLibraryQueryParamsPtrCreate;
    }

    @Override // p280N6.AbstractC3920h
    public final void finalize() throws Throwable {
    }
}
