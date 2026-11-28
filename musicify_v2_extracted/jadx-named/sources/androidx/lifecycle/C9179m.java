package androidx.lifecycle;

import com.apple.android.music.library2.C12865o;
import com.apple.android.music.library2.LibraryRecyclerContentFragment;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.search.fragments.viewpager.C14719b;
import com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p334Pj.InterfaceC4694t;

/* JADX INFO: renamed from: androidx.lifecycle.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9179m implements InterfaceC9141K {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f32041a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f32042b;

    public /* synthetic */ C9179m(Object obj, int i10) {
        this.f32041a = i10;
        this.f32042b = obj;
    }

    @Override // androidx.lifecycle.InterfaceC9141K
    public final void onChanged(Object obj) {
        SearchHintsEpoxyController searchHintsEpoxyController;
        Object obj2 = this.f32042b;
        switch (this.f32041a) {
            case 0:
                ((InterfaceC4694t) obj2).mo6950e(obj);
                break;
            case 1:
                List headerSectionsList = (List) obj;
                int i10 = LibraryRecyclerContentFragment.f45328d0;
                C19981l.m26525g(headerSectionsList, "headerSectionsList");
                LibraryRecyclerContentFragment libraryRecyclerContentFragment = (LibraryRecyclerContentFragment) obj2;
                libraryRecyclerContentFragment.m16043t1(new C12865o(libraryRecyclerContentFragment, libraryRecyclerContentFragment.getLibraryViewModel().getTitlesLiveResult().getValue(), headerSectionsList, libraryRecyclerContentFragment.getLibraryViewModel().getRecentItemsLiveResult().getValue(), libraryRecyclerContentFragment.getLibraryViewModel().getBannerProgressLiveResult().getValue(), libraryRecyclerContentFragment.m16630y1().getActionBannerLiveResult().getValue()));
                break;
            default:
                MediaEntity mediaEntity = (MediaEntity) obj;
                int i11 = C14719b.f50351n0;
                if (mediaEntity != null) {
                    mediaEntity.getPersistentId();
                }
                if (mediaEntity != null && (searchHintsEpoxyController = ((C14719b) obj2).f50354h0) != null) {
                    searchHintsEpoxyController.onPersistentIdUpdated(mediaEntity);
                    break;
                }
                break;
        }
    }
}
