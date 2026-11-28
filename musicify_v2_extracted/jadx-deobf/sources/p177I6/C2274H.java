package p177I6;

import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.C10516c;
import p1000zh.InterfaceC25929o;

/* JADX INFO: renamed from: I6.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2274H extends AbstractC2287V<C10516c> {

    /* JADX INFO: renamed from: f */
    public SVMediaLibrary.SVMediaLibraryPtr f7307f;

    /* JADX INFO: renamed from: g */
    public MediaLibrary.EnumC10497b f7308g;

    @Override // p177I6.AbstractC2287V
    /* JADX INFO: renamed from: u */
    public final void mo3634u(InterfaceC25929o<? super C10516c> interfaceC25929o) {
        m1455r(interfaceC25929o, new C10516c(this.f7307f.get().setAddToPlaylistBehavior(this.f7308g.m15104e())), null);
    }
}
