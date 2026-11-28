package h9;

import C3.c0;
import Dh.g;
import N6.f;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.medialibrary.results.l;
import p522zh.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements g<SVMediaError, m<com.apple.android.mediaservices.utils.b<l>>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ M6.d f59085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f59086b;

    public b(c cVar, M6.d dVar) {
        this.f59086b = cVar;
        this.f59085a = dVar;
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public final m<com.apple.android.mediaservices.utils.b<l>> mo3apply(SVMediaError sVMediaError) throws Throwable {
        if (sVMediaError.code() != SVMediaError.a.NoError) {
            return m.g(new com.apple.android.mediaservices.utils.b(null));
        }
        f.a aVar = new f.a();
        aVar.f13181f = this.f59086b.f41701h;
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            return m.g(new com.apple.android.mediaservices.utils.b(null));
        }
        return ((com.apple.android.medialibrary.library.a) mediaLibraryD0).e(this.f59085a, new f(aVar)).h(new c0());
    }
}
