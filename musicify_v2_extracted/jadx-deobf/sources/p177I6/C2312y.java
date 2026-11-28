package p177I6;

import com.apple.android.medialibrary.javanative.medialibrary.callbacks.PublishPlaylistCallback;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import p1000zh.InterfaceC25929o;
import p259M6.C3651d;
import p911v6.C23674e;

/* JADX INFO: renamed from: I6.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2312y extends AbstractC2287V<C23674e> {

    /* JADX INFO: renamed from: f */
    public SVMediaLibrary.SVMediaLibraryPtr f7442f;

    /* JADX INFO: renamed from: g */
    public C3651d f7443g;

    /* JADX INFO: renamed from: h */
    public PublishPlaylistCallback f7444h;

    @Override // p177I6.AbstractC2287V
    /* JADX INFO: renamed from: u */
    public final void mo3634u(InterfaceC25929o<? super C23674e> interfaceC25929o) {
        this.f7444h = new PublishPlaylistCallback(interfaceC25929o, this.f7347d, this.f7346c);
        this.f7442f.get().publishPlaylist(this.f7443g.f12459a, this.f7444h);
        this.f7444h.deallocate();
        this.f7444h = null;
    }
}
