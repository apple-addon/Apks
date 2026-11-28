package p280N6;

import com.apple.android.medialibrary.javanative.medialibrary.query.params.SVArtistQueryParams;
import com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams;

/* JADX INFO: renamed from: N6.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3914b extends AbstractC3920h {

    /* JADX INFO: renamed from: p */
    public final int f13306p;

    /* JADX INFO: renamed from: q */
    public final boolean f13307q;

    /* JADX INFO: renamed from: r */
    public final boolean f13308r;

    /* JADX INFO: renamed from: N6.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AbstractC3920h.a {

        /* JADX INFO: renamed from: m */
        public int f13309m = InterfaceC3919g.c.MediaTypeSong.m6009a();

        /* JADX INFO: renamed from: n */
        public boolean f13310n = true;

        /* JADX INFO: renamed from: o */
        public boolean f13311o;

        @Override // p280N6.AbstractC3920h.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC3919g mo5990a() {
            return new C3914b(this);
        }
    }

    public C3914b(a aVar) {
        super(aVar.f13342a, aVar.f13343b, aVar.f13344c, aVar.f13345d, aVar.f13346e, aVar.f13347f, aVar.f13348g, aVar.f13350i, aVar.f13349h, aVar.f13351j, false, aVar.f13352k);
        this.f13306p = aVar.f13309m;
        this.f13307q = aVar.f13310n;
        this.f13308r = aVar.f13311o;
    }

    @Override // p280N6.InterfaceC3919g
    /* JADX INFO: renamed from: i */
    public final SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr mo5988i() {
        C3924l c3924l = this.f13327a;
        InterfaceC3919g.a aVar = this.f13329c;
        C3916d c3916d = this.f13331e;
        boolean z10 = this.f13332f;
        boolean z11 = this.f13338l;
        return SVArtistQueryParams.SVArtistQueryParamsPtr.create(this.f13306p, c3924l, this.f13328b, aVar, c3916d, z10, this.f13307q, z11, this.f13308r, this.f13340n);
    }

    @Override // p280N6.AbstractC3920h
    public final void finalize() throws Throwable {
    }
}
