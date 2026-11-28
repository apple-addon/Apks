package com.apple.android.music.library2;

import android.view.View;
import com.airbnb.epoxy.AbstractC10469w;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library.model.LibraryState;
import de.AbstractC18125f;
import java.util.List;

/* JADX INFO: renamed from: com.apple.android.music.library2.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12869s extends AbstractC18125f {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ LibraryRecyclerContentFragment f45522b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ LibraryMainContentEpoxyController f45523c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12869s(LibraryRecyclerContentFragment libraryRecyclerContentFragment, LibraryMainContentEpoxyController libraryMainContentEpoxyController) {
        super(10);
        this.f45522b = libraryRecyclerContentFragment;
        this.f45523c = libraryMainContentEpoxyController;
    }

    @Override // de.AbstractC18125f
    /* JADX INFO: renamed from: X0 */
    public final boolean mo15504X0(AbstractC10469w abstractC10469w) {
        return this.f45522b.getLibraryViewModel().getCurrentLibraryState() == LibraryState.LIBRARY_EDIT_CATEGORIES;
    }

    @Override // de.AbstractC18125f
    /* JADX INFO: renamed from: Z0 */
    public final void mo15505Z0(int i10, int i11, View view, AbstractC10469w abstractC10469w) {
        List<LibrarySections> value = this.f45522b.getLibraryViewModel().getHeadersLiveResult().getValue();
        if (value != null) {
            LibraryMainContentEpoxyController libraryMainContentEpoxyController = this.f45523c;
            value.add(i11 - libraryMainContentEpoxyController.getNumModelsBeforeLibrarySections(), value.remove(i10 - libraryMainContentEpoxyController.getNumModelsBeforeLibrarySections()));
        }
    }
}
