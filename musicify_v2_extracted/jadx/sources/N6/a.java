package N6;

import com.apple.android.medialibrary.javanative.medialibrary.query.params.SVAlbumQueryParams;
import com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends h {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f13131p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f13132q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public g.a f13133r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f13134s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f13135t;

    /* JADX INFO: renamed from: N6.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public enum EnumC0127a {
        NONE(0),
        ALBUM(1),
        COMPILATION(2);

        private int type;

        EnumC0127a(int i10) {
            this.type = i10;
        }

        public final int a() {
            return this.type;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends h.a {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f13136m = EnumC0127a.ALBUM.a();

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f13137n = g.c.MediaTypeSong.a() | g.c.MediaTypeMusicVideo.a();

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public g.a f13138o = g.a.None;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public boolean f13139p = true;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public boolean f13140q = false;

        @Override // N6.h.a
        public final g a() {
            a aVar = new a(this.f13176a, this.f13177b, this.f13178c, this.f13179d, this.f13180e, this.f13181f, this.f13182g, this.f13184i, this.f13183h, this.f13185j, false, this.f13186k);
            aVar.f13131p = this.f13136m;
            aVar.f13132q = this.f13137n;
            aVar.f13133r = this.f13138o;
            aVar.f13134s = this.f13139p;
            aVar.f13135t = this.f13140q;
            return aVar;
        }

        public final void b(EnumC0127a enumC0127a) {
            this.f13136m = enumC0127a.a() | this.f13136m;
        }

        public final void c(g.c cVar) {
            this.f13137n = cVar.a() | this.f13137n;
        }

        public final void d(EnumC0127a enumC0127a) {
            this.f13136m = enumC0127a.a();
        }

        public final void e(g.c cVar) {
            this.f13137n = cVar.a();
        }
    }

    @Override // N6.g
    public final SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr i() {
        SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtrCreate = SVAlbumQueryParams.SVAlbumQueryParamsPtr.create(this.f13131p, this.f13132q, this.f13162a, this.f13163b, this.f13164c, this.f13133r, this.f13166e, this.f13167f, this.f13134s, this.f13169h, this.f13170i, this.l, this.f13174n, this.f13135t);
        if (this.f13172k != null) {
            sVMediaLibraryQueryParamsPtrCreate.get().setItemInfo(this.f13172k.f12307a);
        }
        return sVMediaLibraryQueryParamsPtrCreate;
    }

    @Override // N6.h
    public final void finalize() throws Throwable {
    }
}
