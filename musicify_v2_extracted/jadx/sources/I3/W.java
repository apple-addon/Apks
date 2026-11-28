package I3;

import C3.InterfaceC0997o;
import U5.C2435i;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.C3614k1;
import com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController;
import com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class W implements M0.e, com.airbnb.epoxy.b0, Dh.e, InterfaceC0997o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7005b;

    public /* synthetic */ W(Object obj, int i10) {
        this.f7004a = i10;
        this.f7005b = obj;
    }

    public float a(float f10) {
        return ((U1.G) this.f7005b).f21770k.getDensity() * f10;
    }

    @Override // Dh.e
    public void accept(Object obj) throws Throwable {
        switch (this.f7004a) {
            case 4:
                ((LibraryItemPlaybackQueueItemProvider) this.f7005b).lambda$waitForQueryResults$0((com.apple.android.medialibrary.results.l) obj);
                break;
            case 5:
                com.apple.android.music.settings.fragment.e eVar = (com.apple.android.music.settings.fragment.e) this.f7005b;
                eVar.f49185g.t((com.apple.android.medialibrary.results.l) obj, 27);
                eVar.u1();
                break;
            default:
                ((Uf.E.a) this.f7005b).c((p450w4.c) obj);
                break;
        }
    }

    @Override // M0.e
    public void dispose() {
        C2435i c2435i = (C2435i) this.f7005b;
        synchronized (M0.n.f11908c) {
            M0.n.f11914i = p042bi.v.q0((List) ((Iterable) M0.n.f11914i), c2435i);
            Unit unit = Unit.f62964a;
        }
        M0.n.a();
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
        ManageCollabEpoxyController.buildModels$lambda$35$lambda$32((ManageCollabEpoxyController) this.f7005b, (C3614k1) abstractC3245w, (AbstractC3235l.a) obj, i10);
    }
}
