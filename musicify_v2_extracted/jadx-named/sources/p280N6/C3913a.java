package p280N6;

import com.apple.android.medialibrary.javanative.medialibrary.query.params.SVAlbumQueryParams;
import com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams;

/* JADX INFO: renamed from: N6.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3913a extends AbstractC3920h {

    /* JADX INFO: renamed from: p */
    public int f13296p;

    /* JADX INFO: renamed from: q */
    public int f13297q;

    /* JADX INFO: renamed from: r */
    public InterfaceC3919g.a f13298r;

    /* JADX INFO: renamed from: s */
    public boolean f13299s;

    /* JADX INFO: renamed from: t */
    public boolean f13300t;

    /* JADX INFO: renamed from: N6.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public enum a {
        NONE(0),
        ALBUM(1),
        COMPILATION(2);

        private int type;

        a(int i10) {
            this.type = i10;
        }

        /* JADX INFO: renamed from: a */
        public final int m5989a() {
            return this.type;
        }
    }

    /* JADX INFO: renamed from: N6.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends AbstractC3920h.a {

        /* JADX INFO: renamed from: m */
        public int f13301m = a.ALBUM.m5989a();

        /* JADX INFO: renamed from: n */
        public int f13302n = InterfaceC3919g.c.MediaTypeSong.m6009a() | InterfaceC3919g.c.MediaTypeMusicVideo.m6009a();

        /* JADX INFO: renamed from: o */
        public InterfaceC3919g.a f13303o = InterfaceC3919g.a.None;

        /* JADX INFO: renamed from: p */
        public boolean f13304p = true;

        /* JADX INFO: renamed from: q */
        public boolean f13305q = false;

        @Override // p280N6.AbstractC3920h.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC3919g mo5990a() {
            C3913a c3913a = new C3913a(this.f13342a, this.f13343b, this.f13344c, this.f13345d, this.f13346e, this.f13347f, this.f13348g, this.f13350i, this.f13349h, this.f13351j, false, this.f13352k);
            c3913a.f13296p = this.f13301m;
            c3913a.f13297q = this.f13302n;
            c3913a.f13298r = this.f13303o;
            c3913a.f13299s = this.f13304p;
            c3913a.f13300t = this.f13305q;
            return c3913a;
        }

        /* JADX INFO: renamed from: b */
        public final void m5991b(a aVar) {
            this.f13301m = aVar.m5989a() | this.f13301m;
        }

        /* JADX INFO: renamed from: c */
        public final void m5992c(InterfaceC3919g.c cVar) {
            this.f13302n = cVar.m6009a() | this.f13302n;
        }

        /* JADX INFO: renamed from: d */
        public final void m5993d(a aVar) {
            this.f13301m = aVar.m5989a();
        }

        /* JADX INFO: renamed from: e */
        public final void m5994e(InterfaceC3919g.c cVar) {
            this.f13302n = cVar.m6009a();
        }
    }

    @Override // p280N6.InterfaceC3919g
    /* JADX INFO: renamed from: i */
    public final SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr mo5988i() {
        SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtrCreate = SVAlbumQueryParams.SVAlbumQueryParamsPtr.create(this.f13296p, this.f13297q, this.f13327a, this.f13328b, this.f13329c, this.f13298r, this.f13331e, this.f13332f, this.f13299s, this.f13334h, this.f13335i, this.f13338l, this.f13340n, this.f13300t);
        if (this.f13337k != null) {
            sVMediaLibraryQueryParamsPtrCreate.get().setItemInfo(this.f13337k.f12459a);
        }
        return sVMediaLibraryQueryParamsPtrCreate;
    }

    @Override // p280N6.AbstractC3920h
    public final void finalize() throws Throwable {
    }
}
