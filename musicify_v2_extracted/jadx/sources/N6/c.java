package N6;

import com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams;
import com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParamsBase;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends h {

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends h.a {
        @Override // N6.h.a
        public final g a() {
            return new c(this.f13176a, this.f13177b, this.f13178c, this.f13179d, this.f13180e, this.f13181f, this.f13182g, this.f13184i, this.f13183h, false, false, false);
        }
    }

    @Override // N6.g
    public final SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr i() {
        return SVMediaLibraryQueryParamsBase.SVMediaLibraryQueryParamsBasePtr.create(g.d.SVComposerQueryParams, g.c.MediaTypeSong.a(), this.f13162a, this.f13163b, this.f13164c, this.f13165d, this.f13166e, this.f13167f);
    }

    @Override // N6.h
    public final void finalize() throws Throwable {
    }
}
