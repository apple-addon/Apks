package p138G8;

import android.os.RemoteException;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.airbnb.epoxy.InterfaceC10423g0;
import com.airbnb.epoxy.InterfaceC10427i0;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.C10588Q;
import com.apple.android.music.C15603v1;
import com.apple.android.music.C15655x0;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.common.EnumC11551N;
import com.apple.android.music.library.LibraryDetailsViewModel;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.ServerException;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.player.fragment.NewPlayerQueueViewFragment;
import com.apple.android.music.radio2.RadioEpoxyController;
import com.apple.android.music.utils.C15597y;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0875g;
import p196J4.C2672a3;
import p196J4.C2694e1;
import p196J4.C2767q2;
import p196J4.InterfaceC2770r;

/* JADX INFO: renamed from: G8.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1602w implements InterfaceC0873e, C2694e1.c, C2672a3.g, InterfaceC0875g, InterfaceC10423g0, InterfaceC10427i0, InterfaceC10411b0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5164a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f5165b;

    public /* synthetic */ C1602w(Object obj, int i10) {
        this.f5164a = i10;
        this.f5165b = obj;
    }

    /* JADX WARN: Type inference failed for: r5v17, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    /* JADX WARN: Type inference failed for: r5v6, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        Object obj2 = this.f5165b;
        switch (this.f5164a) {
            case 0:
                Throwable it = (Throwable) obj;
                C19981l.m26525g(it, "it");
                ((C1603x) obj2).m2688k("removeDownloadableAlbum query operation resulted in ERROR ");
                break;
            case 4:
                LibraryDetailsViewModel.reinitializeLibrary$lambda$9((LibraryDetailsViewModel) obj2, (SVMediaError) obj);
                break;
            case 6:
                CollectionItemView collectionItemView = (CollectionItemView) obj;
                String str = NewPlayerQueueViewFragment.f47753J0;
                C19981l.m26525g(collectionItemView, "collectionItemView");
                NewPlayerQueueViewFragment newPlayerQueueViewFragment = (NewPlayerQueueViewFragment) obj2;
                ?? r10 = newPlayerQueueViewFragment.f48090c;
                if (r10 != 0) {
                    if ((r10.getPersistentId() != 0 && newPlayerQueueViewFragment.f48090c.getPersistentId() == collectionItemView.getPersistentId()) || (newPlayerQueueViewFragment.f48090c.getId() != null && C19981l.m26521c(newPlayerQueueViewFragment.f48090c.getId(), collectionItemView.getId()))) {
                        BaseContentItem baseContentItem = newPlayerQueueViewFragment.f48090c;
                        if (baseContentItem == null) {
                            baseContentItem = null;
                        }
                        if (baseContentItem != null) {
                            baseContentItem.overwriteLibraryDataFrom((BaseContentItem) collectionItemView);
                        }
                        newPlayerQueueViewFragment.f48090c.setProgress(-1.0f);
                        break;
                    }
                }
                break;
            default:
                Throwable error = (Throwable) obj;
                C19981l.m26525g(error, "error");
                int errorCode = error instanceof ServerException ? ((ServerException) error).getErrorCode() : C13449BR.sidePadding;
                error.getMessage();
                C15597y c15597y = (C15597y) obj2;
                c15597y.getClass();
                c15597y.f52861p = errorCode;
                c15597y.m19489c();
                break;
        }
    }

    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public Object mo32311apply(Object obj) {
        return EnumC11551N.m15822p((EnumC11551N) this.f5165b, (List) obj);
    }

    @Override // com.airbnb.epoxy.InterfaceC10423g0
    /* JADX INFO: renamed from: d */
    public void mo220d(AbstractC10469w abstractC10469w, Object obj) {
        ListenNowEpoxyController.m16786x62a5b000((ListenNowEpoxyController) this.f5165b, (C15603v1) abstractC10469w, (AbstractC10432l.a) obj);
    }

    @Override // p196J4.C2694e1.c
    /* JADX INFO: renamed from: e */
    public void mo829e(InterfaceC2770r interfaceC2770r, int i10) throws RemoteException {
        interfaceC2770r.mo4436j0(((C2694e1) this.f5165b).f8594c, i10);
    }

    @Override // p196J4.C2672a3.g
    /* JADX INFO: renamed from: f */
    public void mo219f(C2767q2.e eVar) {
        ((C2672a3) this.f5165b).f8482f.f8187t.mo4122n();
    }

    @Override // com.airbnb.epoxy.InterfaceC10427i0
    /* JADX INFO: renamed from: g */
    public void mo218g(AbstractC10469w abstractC10469w, Object obj, int i10) {
        RadioEpoxyController.buildModels$lambda$11$lambda$10((RadioEpoxyController) this.f5165b, (C15655x0) abstractC10469w, (AbstractC10432l.a) obj, i10);
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
        PlaylistPageController.addNoSearchResultsModel$lambda$102$lambda$99((PlaylistPageController) this.f5165b, (C10588Q) abstractC10469w, (AbstractC10432l.a) obj, i10);
    }
}
