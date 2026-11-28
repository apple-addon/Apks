package androidx.lifecycle;

import com.apple.android.music.library2.C3657o;
import com.apple.android.music.library2.LibraryRecyclerContentFragment;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.search.fragments.viewpager.C4063b;
import com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController;
import java.util.List;

/* JADX INFO: renamed from: androidx.lifecycle.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2915m implements K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f31577b;

    public /* synthetic */ C2915m(Object obj, int i10) {
        this.f31576a = i10;
        this.f31577b = obj;
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(Object obj) {
        SearchHintsEpoxyController searchHintsEpoxyController;
        Object obj2 = this.f31577b;
        switch (this.f31576a) {
            case 0:
                ((Pj.t) obj2).e(obj);
                break;
            case 1:
                List headerSectionsList = (List) obj;
                int i10 = LibraryRecyclerContentFragment.f44101d0;
                kotlin.jvm.internal.l.g(headerSectionsList, "headerSectionsList");
                LibraryRecyclerContentFragment libraryRecyclerContentFragment = (LibraryRecyclerContentFragment) obj2;
                libraryRecyclerContentFragment.t1(new C3657o(libraryRecyclerContentFragment, libraryRecyclerContentFragment.getLibraryViewModel().getTitlesLiveResult().getValue(), headerSectionsList, libraryRecyclerContentFragment.getLibraryViewModel().getRecentItemsLiveResult().getValue(), libraryRecyclerContentFragment.getLibraryViewModel().getBannerProgressLiveResult().getValue(), libraryRecyclerContentFragment.y1().getActionBannerLiveResult().getValue()));
                break;
            default:
                MediaEntity mediaEntity = (MediaEntity) obj;
                int i11 = C4063b.f48984n0;
                if (mediaEntity != null) {
                    mediaEntity.getPersistentId();
                }
                if (mediaEntity != null && (searchHintsEpoxyController = ((C4063b) obj2).f48987h0) != null) {
                    searchHintsEpoxyController.onPersistentIdUpdated(mediaEntity);
                    break;
                }
                break;
        }
    }
}
