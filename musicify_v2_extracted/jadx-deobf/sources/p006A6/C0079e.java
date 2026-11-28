package p006A6;

import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.C10605Z;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.common.AbstractC11598a;
import com.apple.android.music.library.LibraryPrimaryViewModel;
import p083Dh.InterfaceC0873e;
import p136G6.InterfaceC1565d;
import p196J4.C2672a3;
import p196J4.C2767q2;

/* JADX INFO: renamed from: A6.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0079e implements InterfaceC1565d, C2672a3.g, InterfaceC0873e, InterfaceC10411b0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f294a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f295b;

    public /* synthetic */ C0079e(Object obj, int i10) {
        this.f294a = i10;
        this.f295b = obj;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) throws Throwable {
        switch (this.f294a) {
            case 2:
                AbstractC11598a abstractC11598a = (AbstractC11598a) this.f295b;
                abstractC11598a.f41913a.setDownloaded(((Boolean) obj).booleanValue());
                abstractC11598a.setState(1);
                break;
            default:
                ((LibraryPrimaryViewModel) this.f295b).lambda$refresh$1((Throwable) obj);
                break;
        }
    }

    @Override // p196J4.C2672a3.g
    /* JADX INFO: renamed from: f */
    public void mo219f(C2767q2.e eVar) {
        ((C2672a3) this.f295b).f8482f.f8187t.mo4078I();
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
        PlaylistPageController.showEmptyFavoritePlaylistMessage$lambda$97$lambda$94((PlaylistPageController) this.f295b, (C10605Z) abstractC10469w, (AbstractC10432l.a) obj, i10);
    }
}
