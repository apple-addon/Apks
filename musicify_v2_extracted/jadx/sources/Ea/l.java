package Ea;

import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.b0;
import com.apple.android.music.C1;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.v1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l implements Dh.e, b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3350c;

    public /* synthetic */ l(Object obj, int i10, Object obj2) {
        this.f3348a = i10;
        this.f3349b = obj;
        this.f3350c = obj2;
    }

    @Override // Dh.e
    public void accept(Object obj) {
        switch (this.f3348a) {
            case 0:
                Map map = (Map) obj;
                String str = (String) this.f3349b;
                CollectionItemView collectionItemView = (CollectionItemView) map.get(str);
                b.InterfaceC0038b interfaceC0038b = (b.InterfaceC0038b) this.f3350c;
                if (collectionItemView == null) {
                    b bVar = b.f3295a;
                    String str2 = b.f3297c;
                    bVar.getClass();
                    b.k(str2, interfaceC0038b);
                } else if (interfaceC0038b != null) {
                    interfaceC0038b.a((CollectionItemView) map.get(str));
                }
                break;
            default:
                Iterator it = ((ArrayList) this.f3349b).iterator();
                while (it.hasNext()) {
                    ((M6.d) it.next()).d();
                }
                ((CountDownLatch) this.f3350c).countDown();
                break;
        }
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
        switch (this.f3348a) {
            case 2:
                AlbumPageController.addExtraSection$lambda$124$lambda$123$lambda$122$lambda$113((AlbumPageController) this.f3349b, (MediaEntity) this.f3350c, (C1) abstractC3245w, (AbstractC3235l.a) obj, i10);
                break;
            default:
                PlaylistPageController.addExtraSection$lambda$137$lambda$136$lambda$135$lambda$134((PlaylistPageController) this.f3349b, (MediaEntity) this.f3350c, (v1) abstractC3245w, (AbstractC3235l.a) obj, i10);
                break;
        }
    }
}
