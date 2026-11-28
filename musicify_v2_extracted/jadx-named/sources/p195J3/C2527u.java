package p195J3;

import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.mediaservices.utils.C10530b;
import com.apple.android.music.C10550C1;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.events.SnackBarEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.CollectionItemView;
import p047C3.C0549w;
import p083Dh.InterfaceC0873e;
import p360R3.C4997t;
import p465W7.C7422d;
import p753lh.C20390b;

/* JADX INFO: renamed from: J3.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2527u implements C0549w.a, InterfaceC0873e, InterfaceC10411b0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f8063a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8064b;

    public /* synthetic */ C2527u(Object obj, Object obj2) {
        this.f8063a = obj;
        this.f8064b = obj2;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        C10530b c10530b = (C10530b) obj;
        if (c10530b == null || c10530b.m15175b()) {
            return;
        }
        AbstractC10525l abstractC10525l = (AbstractC10525l) c10530b.m15174a();
        C20390b.m26863b().m26867f(new SnackBarEvent(C7422d.c.ADD_TO_PLAYLIST_SONGS, ((CollectionItemView) this.f8064b).getTitle(), abstractC10525l.getItemCount() - ((int[]) this.f8063a)[0]));
        abstractC10525l.release();
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC2489b) obj).mo3936b((InterfaceC2489b.a) this.f8063a, (C4997t) this.f8064b);
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
        PlaylistPageController.addExtraSection$lambda$137$lambda$136$lambda$135$lambda$130((PlaylistPageController) this.f8063a, (MediaEntity) this.f8064b, (C10550C1) abstractC10469w, (AbstractC10432l.a) obj, i10);
    }
}
