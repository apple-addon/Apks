package N6;

import com.apple.android.medialibrary.javanative.medialibrary.query.params.SVArtistQueryParams;
import com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends h {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f13141p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f13142q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f13143r;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends h.a {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f13144m = g.c.MediaTypeSong.a();

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f13145n = true;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public boolean f13146o;

        @Override // N6.h.a
        public final g a() {
            return new b(this);
        }
    }

    public b(a aVar) {
        super(aVar.f13176a, aVar.f13177b, aVar.f13178c, aVar.f13179d, aVar.f13180e, aVar.f13181f, aVar.f13182g, aVar.f13184i, aVar.f13183h, aVar.f13185j, false, aVar.f13186k);
        this.f13141p = aVar.f13144m;
        this.f13142q = aVar.f13145n;
        this.f13143r = aVar.f13146o;
    }

    @Override // N6.g
    public final SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr i() {
        l lVar = this.f13162a;
        g.a aVar = this.f13164c;
        d dVar = this.f13166e;
        boolean z10 = this.f13167f;
        boolean z11 = this.l;
        return SVArtistQueryParams.SVArtistQueryParamsPtr.create(this.f13141p, lVar, this.f13163b, aVar, dVar, z10, this.f13142q, z11, this.f13143r, this.f13174n);
    }

    @Override // N6.h
    public final void finalize() throws Throwable {
    }
}
