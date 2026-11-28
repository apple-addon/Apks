package p174I3;

import bi.C10083v;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.C12565k1;
import com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController;
import com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider;
import com.apple.android.music.settings.fragment.C14798e;
import java.util.List;
import kotlin.Unit;
import p047C3.InterfaceC0540o;
import p083Dh.InterfaceC0873e;
import p253M0.C3581n;
import p253M0.InterfaceC3572e;
import p420U1.C6553G;
import p424U5.C6648i;
import p434Uf.AbstractC6765E;
import p924w4.C24297c;

/* JADX INFO: renamed from: I3.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2202W implements InterfaceC3572e, InterfaceC10411b0, InterfaceC0873e, InterfaceC0540o {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7072a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f7073b;

    public /* synthetic */ C2202W(Object obj, int i10) {
        this.f7072a = i10;
        this.f7073b = obj;
    }

    /* JADX INFO: renamed from: a */
    public float m3560a(float f10) {
        return ((C6553G) this.f7073b).f22046k.getDensity() * f10;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) throws Throwable {
        switch (this.f7072a) {
            case 4:
                ((LibraryItemPlaybackQueueItemProvider) this.f7073b).lambda$waitForQueryResults$0((AbstractC10525l) obj);
                break;
            case 5:
                C14798e c14798e = (C14798e) this.f7073b;
                c14798e.f50552g.m5112t((AbstractC10525l) obj, 27);
                c14798e.m18973u1();
                break;
            default:
                ((AbstractC6765E.a) this.f7073b).m9111c((C24297c) obj);
                break;
        }
    }

    @Override // p253M0.InterfaceC3572e
    public void dispose() {
        C6648i c6648i = (C6648i) this.f7073b;
        synchronized (C3581n.f12048c) {
            C3581n.f12054i = C10083v.m14461q0((List) ((Iterable) C3581n.f12054i), c6648i);
            Unit unit = Unit.f64582a;
        }
        C3581n.m5528a();
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
        ManageCollabEpoxyController.buildModels$lambda$35$lambda$32((ManageCollabEpoxyController) this.f7073b, (C12565k1) abstractC10469w, (AbstractC10432l.a) obj, i10);
    }
}
