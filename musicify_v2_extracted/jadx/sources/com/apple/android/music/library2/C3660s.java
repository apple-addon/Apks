package com.apple.android.music.library2;

import android.view.View;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library.model.LibraryState;
import java.util.List;
import p082de.AbstractC4927f;

/* JADX INFO: renamed from: com.apple.android.music.library2.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3660s extends AbstractC4927f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LibraryRecyclerContentFragment f44293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LibraryMainContentEpoxyController f44294c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3660s(LibraryRecyclerContentFragment libraryRecyclerContentFragment, LibraryMainContentEpoxyController libraryMainContentEpoxyController) {
        super(10);
        this.f44293b = libraryRecyclerContentFragment;
        this.f44294c = libraryMainContentEpoxyController;
    }

    @Override // p082de.AbstractC4927f
    public final boolean X0(AbstractC3245w abstractC3245w) {
        return this.f44293b.getLibraryViewModel().getCurrentLibraryState() == LibraryState.LIBRARY_EDIT_CATEGORIES;
    }

    @Override // p082de.AbstractC4927f
    public final void Z0(int i10, int i11, View view, AbstractC3245w abstractC3245w) {
        List<LibrarySections> value = this.f44293b.getLibraryViewModel().getHeadersLiveResult().getValue();
        if (value != null) {
            LibraryMainContentEpoxyController libraryMainContentEpoxyController = this.f44294c;
            value.add(i11 - libraryMainContentEpoxyController.getNumModelsBeforeLibrarySections(), value.remove(i10 - libraryMainContentEpoxyController.getNumModelsBeforeLibrarySections()));
        }
    }
}
