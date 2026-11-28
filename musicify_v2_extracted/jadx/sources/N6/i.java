package N6;

import com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams;
import com.apple.android.medialibrary.javanative.medialibrary.query.params.SVPlaylistQueryParams;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i extends h {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f13187p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f13188q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f13189r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f13190s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f13191t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f13192u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public c f13193v;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends h.a {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public long f13194m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f13195n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f13196o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public boolean f13197p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final c f13198q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public boolean f13199r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public final boolean f13200s;

        public a() {
            this.f13176a = l.a(l.a.NONE);
            this.f13194m = 0L;
            this.f13196o = b.USER_CREATED_PLAYLISTS.a() | b.APPLE_MUSIC_PLAYLISTS.a() | b.SMART_PLAYLISTS.a() | b.PERSONALIZED_PLAYLISTS.a() | b.COLLABORATIVE_PLAYLISTS.a();
            this.f13198q = c.ANY;
            this.f13195n = false;
            this.f13199r = false;
            this.f13200s = true;
        }

        @Override // N6.h.a
        public final g a() {
            i iVar = new i(this.f13176a, this.f13177b, this.f13178c, this.f13179d, this.f13180e, this.f13181f, this.f13182g, this.f13184i, this.f13183h, this.f13185j, this.l, this.f13186k);
            iVar.f13187p = this.f13196o;
            iVar.f13188q = this.f13194m;
            iVar.f13189r = this.f13197p;
            iVar.f13193v = this.f13198q;
            iVar.f13190s = this.f13195n;
            iVar.f13191t = this.f13199r;
            iVar.f13192u = this.f13200s;
            return iVar;
        }

        public final void b(b bVar) {
            this.f13196o = bVar.a();
        }
    }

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

        public final int a() {
            return this.playlistsType;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum c {
        ANY(0),
        PUBLIC(1),
        NOT_PUBLIC(2);

        private final int status;

        c(int i10) {
            this.status = i10;
        }

        public final int a() {
            return this.status;
        }
    }

    @Override // N6.g
    public final SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr i() {
        SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtrCreate = SVPlaylistQueryParams.SVPlaylistQueryParamsPtr.create(this.f13187p, this.f13188q, this.f13189r, this.f13162a, this.f13163b, this.f13164c, this.f13166e, this.f13167f, this.f13193v, this.f13190s, this.l, this.f13191t, this.f13192u, this.f13174n);
        if (this.f13172k != null) {
            sVMediaLibraryQueryParamsPtrCreate.get().setItemInfo(this.f13172k.f12307a);
        }
        return sVMediaLibraryQueryParamsPtrCreate;
    }

    @Override // N6.h
    public final void finalize() throws Throwable {
    }
}
