package A6;

import C3.C1004w;
import G4.C1133a;
import J3.InterfaceC1328b;
import Z3.InterfaceC2806n;
import Z3.r;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.g0;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.J;
import com.apple.android.music.Z;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import p506z0.InterfaceC6968f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Dh.g, r, C1004w.a, g0, InterfaceC6968f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f333a;

    public /* synthetic */ f(int i10) {
        this.f333a = i10;
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public Object mo3apply(Object obj) {
        SVMediaError sVMediaError = (SVMediaError) obj;
        com.apple.android.medialibrary.library.a.f37767F.c(Boolean.FALSE);
        com.apple.android.medialibrary.library.a.f37766E = null;
        return sVMediaError;
    }

    @Override // Z3.r
    public InterfaceC2806n[] createExtractors() {
        return new InterfaceC2806n[]{new C1133a()};
    }

    @Override // com.airbnb.epoxy.g0
    public void d(AbstractC3245w abstractC3245w, Object obj) {
        switch (this.f333a) {
            case 3:
                AlbumPageController.buildModelsInternal$lambda$87$lambda$69$lambda$68((J) abstractC3245w, (AbstractC3235l.a) obj);
                break;
            default:
                PlaylistPageController.showEmptyFavoritePlaylistMessage$lambda$97$lambda$96((Z) abstractC3245w, (AbstractC3235l.a) obj);
                break;
        }
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((InterfaceC1328b) obj).getClass();
    }

    public /* synthetic */ f(InterfaceC1328b.a aVar, boolean z10) {
        this.f333a = 2;
    }

    @Override // p506z0.InterfaceC6968f
    public void cancel() {
    }
}
