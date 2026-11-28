package G8;

import J4.C1373a3;
import J4.C1391e1;
import J4.C1452q2;
import android.os.RemoteException;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.b0;
import com.airbnb.epoxy.g0;
import com.airbnb.epoxy.i0;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.C4193x0;
import com.apple.android.music.Q;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.common.N;
import com.apple.android.music.library.LibraryDetailsViewModel;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.ServerException;
import com.apple.android.music.playback.BR;
import com.apple.android.music.player.fragment.NewPlayerQueueViewFragment;
import com.apple.android.music.radio2.RadioEpoxyController;
import com.apple.android.music.utils.C4184y;
import com.apple.android.music.v1;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w implements Dh.e, C1391e1.c, C1373a3.g, Dh.g, g0, i0, b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5127b;

    public /* synthetic */ w(Object obj, int i10) {
        this.f5126a = i10;
        this.f5127b = obj;
    }

    /* JADX WARN: Type inference failed for: r5v17, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    /* JADX WARN: Type inference failed for: r5v6, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    @Override // Dh.e
    public void accept(Object obj) {
        Object obj2 = this.f5127b;
        switch (this.f5126a) {
            case 0:
                Throwable it = (Throwable) obj;
                kotlin.jvm.internal.l.g(it, "it");
                ((x) obj2).k("removeDownloadableAlbum query operation resulted in ERROR ");
                break;
            case 4:
                LibraryDetailsViewModel.reinitializeLibrary$lambda$9((LibraryDetailsViewModel) obj2, (SVMediaError) obj);
                break;
            case 6:
                CollectionItemView collectionItemView = (CollectionItemView) obj;
                String str = NewPlayerQueueViewFragment.f46482J0;
                kotlin.jvm.internal.l.g(collectionItemView, "collectionItemView");
                NewPlayerQueueViewFragment newPlayerQueueViewFragment = (NewPlayerQueueViewFragment) obj2;
                ?? r10 = newPlayerQueueViewFragment.f46818c;
                if (r10 != 0) {
                    if ((r10.getPersistentId() != 0 && newPlayerQueueViewFragment.f46818c.getPersistentId() == collectionItemView.getPersistentId()) || (newPlayerQueueViewFragment.f46818c.getId() != null && kotlin.jvm.internal.l.c(newPlayerQueueViewFragment.f46818c.getId(), collectionItemView.getId()))) {
                        BaseContentItem baseContentItem = newPlayerQueueViewFragment.f46818c;
                        if (baseContentItem == null) {
                            baseContentItem = null;
                        }
                        if (baseContentItem != null) {
                            baseContentItem.overwriteLibraryDataFrom((BaseContentItem) collectionItemView);
                        }
                        newPlayerQueueViewFragment.f46818c.setProgress(-1.0f);
                        break;
                    }
                }
                break;
            default:
                Throwable error = (Throwable) obj;
                kotlin.jvm.internal.l.g(error, "error");
                int errorCode = error instanceof ServerException ? ((ServerException) error).getErrorCode() : BR.sidePadding;
                error.getMessage();
                C4184y c4184y = (C4184y) obj2;
                c4184y.getClass();
                c4184y.f51477p = errorCode;
                c4184y.c();
                break;
        }
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public Object mo3apply(Object obj) {
        return N.p((N) this.f5127b, (List) obj);
    }

    @Override // com.airbnb.epoxy.g0
    public void d(AbstractC3245w abstractC3245w, Object obj) {
        ListenNowEpoxyController.buildCircleCoverShelf$lambda$87$lambda$84$lambda$83$lambda$82$lambda$79((ListenNowEpoxyController) this.f5127b, (v1) abstractC3245w, (AbstractC3235l.a) obj);
    }

    @Override // J4.C1391e1.c
    public void e(J4.r rVar, int i10) throws RemoteException {
        rVar.j0(((C1391e1) this.f5127b).f8499c, i10);
    }

    @Override // J4.C1373a3.g
    public void f(C1452q2.e eVar) {
        ((C1373a3) this.f5127b).f8389f.f8095t.n();
    }

    @Override // com.airbnb.epoxy.i0
    public void g(AbstractC3245w abstractC3245w, Object obj, int i10) {
        RadioEpoxyController.buildModels$lambda$11$lambda$10((RadioEpoxyController) this.f5127b, (C4193x0) abstractC3245w, (AbstractC3235l.a) obj, i10);
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
        PlaylistPageController.addNoSearchResultsModel$lambda$102$lambda$99((PlaylistPageController) this.f5127b, (Q) abstractC3245w, (AbstractC3235l.a) obj, i10);
    }
}
