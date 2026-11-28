package p297o7;

import Ve.C2598a;
import Ve.InterfaceC2599b;
import Ve.k;
import Ve.l;
import Ve.n;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.b0;
import com.apple.android.music.C3843p;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.apple.android.music.mediaapi.models.Album;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: o7.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C5604n implements b0, InterfaceC2599b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f66996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Serializable f66997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f66998c;

    public /* synthetic */ C5604n(Serializable serializable, Object obj, Object obj2) {
        this.f66996a = obj;
        this.f66997b = serializable;
        this.f66998c = obj2;
    }

    @Override // Ve.InterfaceC2599b
    public Object c(k kVar) {
        boolean zO = kVar.o();
        l lVar = (l) this.f66996a;
        if (zO) {
            lVar.d(kVar.k());
        } else if (kVar.j() != null) {
            lVar.c(kVar.j());
        } else if (((AtomicBoolean) this.f66997b).getAndSet(true)) {
            ((C2598a) this.f66998c).a();
        }
        return n.e(null);
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
        AlbumPageController albumPageController = (AlbumPageController) this.f66996a;
        Album album = (Album) this.f66998c;
        AlbumPageController.buildHeaderModelInternal$lambda$8$lambda$5(albumPageController, (String) this.f66997b, album, (C3843p) abstractC3245w, (AbstractC3235l.a) obj, i10);
    }
}
