package com.apple.android.music.library2;

import android.view.View;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library.model.LibraryState;
import java.util.List;
import p082de.AbstractC4927f;

/* JADX INFO: renamed from: com.apple.android.music.library2.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3646d extends AbstractC4927f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3647e f44241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LibraryEditEpoxyController f44242c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3646d(C3647e c3647e, LibraryEditEpoxyController libraryEditEpoxyController) {
        super(10);
        this.f44241b = c3647e;
        this.f44242c = libraryEditEpoxyController;
    }

    @Override // p082de.AbstractC4927f
    public final boolean X0(AbstractC3245w abstractC3245w) {
        int i10 = C3647e.f44243e;
        return this.f44241b.r1().getCurrentLibraryState() == LibraryState.LIBRARY_EDIT_CATEGORIES;
    }

    @Override // p082de.AbstractC4927f
    public final void Z0(int i10, int i11, View view, AbstractC3245w abstractC3245w) {
        int i12 = C3647e.f44243e;
        List<LibrarySections> value = this.f44241b.r1().getHeadersLiveResult().getValue();
        if (value != null) {
            LibraryEditEpoxyController libraryEditEpoxyController = this.f44242c;
            value.add(i11 - libraryEditEpoxyController.getNumModelsBeforeLibrarySections(), value.remove(i10 - libraryEditEpoxyController.getNumModelsBeforeLibrarySections()));
        }
    }
}
