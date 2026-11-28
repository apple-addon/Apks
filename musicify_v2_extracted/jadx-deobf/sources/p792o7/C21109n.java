package p792o7;

import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.C13446p;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.apple.android.music.mediaapi.models.Album;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicBoolean;
import p452Ve.AbstractC7201k;
import p452Ve.C7191a;
import p452Ve.C7202l;
import p452Ve.C7204n;
import p452Ve.InterfaceC7192b;

/* JADX INFO: renamed from: o7.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C21109n implements InterfaceC10411b0, InterfaceC7192b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f68670a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Serializable f68671b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f68672c;

    public /* synthetic */ C21109n(Serializable serializable, Object obj, Object obj2) {
        this.f68670a = obj;
        this.f68671b = serializable;
        this.f68672c = obj2;
    }

    @Override // p452Ve.InterfaceC7192b
    /* JADX INFO: renamed from: c */
    public Object mo45c(AbstractC7201k abstractC7201k) {
        boolean zMo9675o = abstractC7201k.mo9675o();
        C7202l c7202l = (C7202l) this.f68670a;
        if (zMo9675o) {
            c7202l.m9688d(abstractC7201k.mo9671k());
        } else if (abstractC7201k.mo9670j() != null) {
            c7202l.m9687c(abstractC7201k.mo9670j());
        } else if (((AtomicBoolean) this.f68671b).getAndSet(true)) {
            ((C7191a) this.f68672c).m9684a();
        }
        return C7204n.m9693e(null);
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
        AlbumPageController albumPageController = (AlbumPageController) this.f68670a;
        Album album = (Album) this.f68672c;
        AlbumPageController.buildHeaderModelInternal$lambda$8$lambda$5(albumPageController, (String) this.f68671b, album, (C13446p) abstractC10469w, (AbstractC10432l.a) obj, i10);
    }
}
