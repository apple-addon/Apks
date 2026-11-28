package p006A6;

import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10423g0;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.C10571J;
import com.apple.android.music.C10605Z;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import p047C3.C0549w;
import p083Dh.InterfaceC0875g;
import p134G4.C1519a;
import p195J3.InterfaceC2489b;
import p521Z3.InterfaceC8200n;
import p521Z3.InterfaceC8204r;
import p984z0.InterfaceC25580f;

/* JADX INFO: renamed from: A6.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0080f implements InterfaceC0875g, InterfaceC8204r, C0549w.a, InterfaceC10423g0, InterfaceC25580f {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f296a;

    public /* synthetic */ C0080f(int i10) {
        this.f296a = i10;
    }

    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public Object mo32311apply(Object obj) {
        SVMediaError sVMediaError = (SVMediaError) obj;
        C10503a.f38360F.mo1744c(Boolean.FALSE);
        C10503a.f38359E = null;
        return sVMediaError;
    }

    @Override // p521Z3.InterfaceC8204r
    public InterfaceC8200n[] createExtractors() {
        return new InterfaceC8200n[]{new C1519a()};
    }

    @Override // com.airbnb.epoxy.InterfaceC10423g0
    /* JADX INFO: renamed from: d */
    public void mo220d(AbstractC10469w abstractC10469w, Object obj) {
        switch (this.f296a) {
            case 3:
                AlbumPageController.buildModelsInternal$lambda$87$lambda$69$lambda$68((C10571J) abstractC10469w, (AbstractC10432l.a) obj);
                break;
            default:
                PlaylistPageController.showEmptyFavoritePlaylistMessage$lambda$97$lambda$96((C10605Z) abstractC10469w, (AbstractC10432l.a) obj);
                break;
        }
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC2489b) obj).getClass();
    }

    public /* synthetic */ C0080f(InterfaceC2489b.a aVar, boolean z10) {
        this.f296a = 2;
    }

    @Override // p984z0.InterfaceC25580f
    public void cancel() {
    }
}
