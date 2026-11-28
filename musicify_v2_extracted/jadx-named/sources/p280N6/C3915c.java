package p280N6;

import com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams;
import com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParamsBase;

/* JADX INFO: renamed from: N6.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3915c extends AbstractC3920h {

    /* JADX INFO: renamed from: N6.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AbstractC3920h.a {
        @Override // p280N6.AbstractC3920h.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC3919g mo5990a() {
            return new C3915c(this.f13342a, this.f13343b, this.f13344c, this.f13345d, this.f13346e, this.f13347f, this.f13348g, this.f13350i, this.f13349h, false, false, false);
        }
    }

    @Override // p280N6.InterfaceC3919g
    /* JADX INFO: renamed from: i */
    public final SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr mo5988i() {
        return SVMediaLibraryQueryParamsBase.SVMediaLibraryQueryParamsBasePtr.create(InterfaceC3919g.d.SVComposerQueryParams, InterfaceC3919g.c.MediaTypeSong.m6009a(), this.f13327a, this.f13328b, this.f13329c, this.f13330d, this.f13331e, this.f13332f);
    }

    @Override // p280N6.AbstractC3920h
    public final void finalize() throws Throwable {
    }
}
