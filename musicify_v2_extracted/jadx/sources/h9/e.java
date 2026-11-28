package h9;

import android.util.Pair;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.r;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.player.L0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e implements Dh.e<com.apple.android.mediaservices.utils.b<CollectionItemView>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d.a f59108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseActivity f59109b;

    public e(d.a aVar, BaseActivity baseActivity) {
        this.f59108a = aVar;
        this.f59109b = baseActivity;
    }

    @Override // Dh.e
    public final void accept(com.apple.android.mediaservices.utils.b<CollectionItemView> bVar) throws Throwable {
        com.apple.android.mediaservices.utils.b<CollectionItemView> bVar2 = bVar;
        boolean zB = bVar2.b();
        d.a aVar = this.f59108a;
        if (zB) {
            aVar.accept(Boolean.FALSE);
            return;
        }
        CollectionItemView collectionItemViewA = bVar2.a();
        r.h0(collectionItemViewA);
        L0.u(collectionItemViewA, this.f59109b, new Pair[0]);
        aVar.accept(Boolean.TRUE);
    }
}
