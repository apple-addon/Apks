package p098Ea;

import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.C10550C1;
import com.apple.android.music.C15603v1;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.CollectionItemView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import p083Dh.InterfaceC0873e;
import p259M6.C3651d;

/* JADX INFO: renamed from: Ea.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C1053l implements InterfaceC0873e, InterfaceC10411b0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3354a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f3355b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f3356c;

    public /* synthetic */ C1053l(Object obj, int i10, Object obj2) {
        this.f3354a = i10;
        this.f3355b = obj;
        this.f3356c = obj2;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        switch (this.f3354a) {
            case 0:
                Map map = (Map) obj;
                String str = (String) this.f3355b;
                CollectionItemView collectionItemView = (CollectionItemView) map.get(str);
                C1043b.b bVar = (C1043b.b) this.f3356c;
                if (collectionItemView == null) {
                    C1043b c1043b = C1043b.f3301a;
                    String str2 = C1043b.f3303c;
                    c1043b.getClass();
                    C1043b.m1774k(str2, bVar);
                } else if (bVar != null) {
                    bVar.mo1761a((CollectionItemView) map.get(str));
                }
                break;
            default:
                Iterator it = ((ArrayList) this.f3355b).iterator();
                while (it.hasNext()) {
                    ((C3651d) it.next()).m5649d();
                }
                ((CountDownLatch) this.f3356c).countDown();
                break;
        }
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
        switch (this.f3354a) {
            case 2:
                AlbumPageController.addExtraSection$lambda$124$lambda$123$lambda$122$lambda$113((AlbumPageController) this.f3355b, (MediaEntity) this.f3356c, (C10550C1) abstractC10469w, (AbstractC10432l.a) obj, i10);
                break;
            default:
                PlaylistPageController.addExtraSection$lambda$137$lambda$136$lambda$135$lambda$134((PlaylistPageController) this.f3355b, (MediaEntity) this.f3356c, (C15603v1) abstractC10469w, (AbstractC10432l.a) obj, i10);
                break;
        }
    }
}
