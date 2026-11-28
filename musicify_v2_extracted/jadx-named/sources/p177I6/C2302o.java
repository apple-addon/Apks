package p177I6;

import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaChangeRequestResult;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.results.C10516c;
import java.util.Objects;
import p1000zh.InterfaceC25929o;
import p259M6.C3651d;

/* JADX INFO: renamed from: I6.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2302o extends AbstractC2287V<C10516c> {

    /* JADX INFO: renamed from: f */
    public SVMediaLibrary.SVMediaLibraryPtr f7406f;

    /* JADX INFO: renamed from: g */
    public C3651d f7407g;

    /* JADX INFO: renamed from: h */
    public boolean f7408h;

    @Override // p177I6.AbstractC2287V
    /* JADX INFO: renamed from: u */
    public final void mo3634u(InterfaceC25929o<? super C10516c> interfaceC25929o) {
        MediaChangeRequestResult.ChangeRequestResult changeRequestResultDeleteFromLibrary = this.f7406f.get().deleteFromLibrary(this.f7407g.f12459a, this.f7408h);
        changeRequestResultDeleteFromLibrary.getCloudCommandID();
        Objects.toString(changeRequestResultDeleteFromLibrary.getMediaError());
        m1455r(interfaceC25929o, new C10516c(changeRequestResultDeleteFromLibrary), null);
    }
}
