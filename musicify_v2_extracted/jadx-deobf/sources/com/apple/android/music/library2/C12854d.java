package com.apple.android.music.library2;

import android.view.View;
import com.airbnb.epoxy.AbstractC10469w;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library.model.LibraryState;
import de.AbstractC18125f;
import java.util.List;

/* JADX INFO: renamed from: com.apple.android.music.library2.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12854d extends AbstractC18125f {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C12855e f45470b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ LibraryEditEpoxyController f45471c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12854d(C12855e c12855e, LibraryEditEpoxyController libraryEditEpoxyController) {
        super(10);
        this.f45470b = c12855e;
        this.f45471c = libraryEditEpoxyController;
    }

    @Override // de.AbstractC18125f
    /* JADX INFO: renamed from: X0 */
    public final boolean mo15504X0(AbstractC10469w abstractC10469w) {
        int i10 = C12855e.f45472e;
        return this.f45470b.m16641r1().getCurrentLibraryState() == LibraryState.LIBRARY_EDIT_CATEGORIES;
    }

    @Override // de.AbstractC18125f
    /* JADX INFO: renamed from: Z0 */
    public final void mo15505Z0(int i10, int i11, View view, AbstractC10469w abstractC10469w) {
        int i12 = C12855e.f45472e;
        List<LibrarySections> value = this.f45470b.m16641r1().getHeadersLiveResult().getValue();
        if (value != null) {
            LibraryEditEpoxyController libraryEditEpoxyController = this.f45471c;
            value.add(i11 - libraryEditEpoxyController.getNumModelsBeforeLibrarySections(), value.remove(i10 - libraryEditEpoxyController.getNumModelsBeforeLibrarySections()));
        }
    }
}
