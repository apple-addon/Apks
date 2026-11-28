package com.apple.android.music.library2;

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CompoundButton;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.TypedEpoxyController;
import com.airbnb.epoxy.p0;
import com.airbnb.epoxy.q0;
import com.apple.android.music.C3613k0;
import com.apple.android.music.R;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import p202ja.Y;
import p338q8.AbstractC6229z7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\n\b\u0007\u0018\u0000 +2\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001:\u0001,B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u000e2\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0014¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001bR$\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010$\u001a\u00020#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0016\u0010*\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010%¨\u0006-"}, d2 = {"Lcom/apple/android/music/library2/LibraryEditEpoxyController;", "Lcom/airbnb/epoxy/TypedEpoxyController;", "", "Lcom/apple/android/music/library/model/LibrarySections;", "Landroid/content/Context;", "ctx", "Lcom/apple/android/music/library2/LibraryViewModel;", "viewModel", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/library2/LibraryViewModel;)V", "Lcom/apple/android/music/k0;", "model", "Landroid/view/View;", "clickedView", "", "onLinkClicked", "(Lcom/apple/android/music/k0;Landroid/view/View;)V", "Landroid/widget/CompoundButton;", "checkedView", "", "isChecked", "onLinkChecked", "(Lcom/apple/android/music/k0;Landroid/widget/CompoundButton;Z)V", "displayHeaders", "buildModels", "(Ljava/util/List;)V", "Landroid/content/Context;", "Lcom/apple/android/music/library2/LibraryViewModel;", "Landroidx/recyclerview/widget/p;", "itemTouchHelper", "Landroidx/recyclerview/widget/p;", "getItemTouchHelper", "()Landroidx/recyclerview/widget/p;", "setItemTouchHelper", "(Landroidx/recyclerview/widget/p;)V", "", "numModelsBeforeLibrarySections", "I", "getNumModelsBeforeLibrarySections", "()I", "setNumModelsBeforeLibrarySections", "(I)V", "numChecked", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LibraryEditEpoxyController extends TypedEpoxyController<List<? extends LibrarySections>> {
    public static final int $stable = 8;
    private static final String TAG = "LibraryEditEpoxyController";
    private final Context ctx;
    private androidx.recyclerview.widget.p itemTouchHelper;
    private int numChecked;
    private int numModelsBeforeLibrarySections;
    private final LibraryViewModel viewModel;

    public LibraryEditEpoxyController(Context ctx, LibraryViewModel viewModel) {
        kotlin.jvm.internal.l.g(ctx, "ctx");
        kotlin.jvm.internal.l.g(viewModel, "viewModel");
        this.ctx = ctx;
        this.viewModel = viewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$7$lambda$6$lambda$1(LibraryEditEpoxyController libraryEditEpoxyController, C3613k0 c3613k0, AbstractC3235l.a aVar, View view, int i10) {
        kotlin.jvm.internal.l.d(c3613k0);
        kotlin.jvm.internal.l.d(view);
        libraryEditEpoxyController.onLinkClicked(c3613k0, view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$7$lambda$6$lambda$2(LibraryEditEpoxyController libraryEditEpoxyController, C3613k0 c3613k0, AbstractC3235l.a aVar, CompoundButton compoundButton, boolean z10, int i10) {
        kotlin.jvm.internal.l.d(c3613k0);
        kotlin.jvm.internal.l.d(compoundButton);
        libraryEditEpoxyController.onLinkChecked(c3613k0, compoundButton, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$7$lambda$6$lambda$5(final LibraryEditEpoxyController libraryEditEpoxyController, final C3613k0 c3613k0, AbstractC3235l.a aVar, int i10) {
        ViewDataBinding viewDataBinding = aVar.f37500a;
        AbstractC6229z7 abstractC6229z7 = viewDataBinding instanceof AbstractC6229z7 ? (AbstractC6229z7) viewDataBinding : null;
        if (abstractC6229z7 != null) {
            abstractC6229z7.f74036Y.setOnTouchListener(new View.OnTouchListener() { // from class: com.apple.android.music.library2.c
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return LibraryEditEpoxyController.buildModels$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3(this.f44239a, c3613k0, view, motionEvent);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean buildModels$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3(LibraryEditEpoxyController libraryEditEpoxyController, C3613k0 c3613k0, View view, MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0) {
            return true;
        }
        com.airbnb.epoxy.J jB = libraryEditEpoxyController.getAdapter().f37487f.f37491a.b(c3613k0.f37592a);
        if (jB == null) {
            Objects.toString(c3613k0.l);
            return true;
        }
        androidx.recyclerview.widget.p pVar = libraryEditEpoxyController.itemTouchHelper;
        if (pVar == null) {
            return true;
        }
        pVar.t(jB);
        return true;
    }

    private final void onLinkChecked(C3613k0 model, CompoundButton checkedView, boolean isChecked) {
        Context context;
        if (this.numChecked > 1 || isChecked) {
            model.l.setEnabled(isChecked);
            this.viewModel.refreshHeaders();
            if (model.l == LibrarySections.DOWNLOADED) {
                Y.s();
                return;
            }
            return;
        }
        checkedView.setChecked(true);
        Context context2 = checkedView.getContext();
        ContextThemeWrapper contextThemeWrapper = context2 instanceof ContextThemeWrapper ? (ContextThemeWrapper) context2 : null;
        if (contextThemeWrapper == null || (context = contextThemeWrapper.getBaseContext()) == null) {
            context = checkedView.getContext();
        }
        androidx.appcompat.app.d.a aVar = new androidx.appcompat.app.d.a(context);
        aVar.a(R.string.library_sections_none_selected_error_msg);
        aVar.setPositiveButton(R.string.ok, null).d();
    }

    private final void onLinkClicked(C3613k0 model, View clickedView) {
        if (this.numChecked <= 1 && model.l.isEnabled()) {
            androidx.appcompat.app.d.a aVar = new androidx.appcompat.app.d.a(clickedView.getContext());
            aVar.a(R.string.library_sections_none_selected_error_msg);
            aVar.setPositiveButton(R.string.ok, null).d();
        } else {
            LibrarySections librarySections = model.l;
            librarySections.setEnabled(!librarySections.isEnabled());
            this.viewModel.refreshHeaders();
            if (model.l == LibrarySections.DOWNLOADED) {
                Y.s();
            }
        }
    }

    public final androidx.recyclerview.widget.p getItemTouchHelper() {
        return this.itemTouchHelper;
    }

    public final int getNumModelsBeforeLibrarySections() {
        return this.numModelsBeforeLibrarySections;
    }

    public final void setItemTouchHelper(androidx.recyclerview.widget.p pVar) {
        this.itemTouchHelper = pVar;
    }

    public final void setNumModelsBeforeLibrarySections(int i10) {
        this.numModelsBeforeLibrarySections = i10;
    }

    @Override // com.airbnb.epoxy.TypedEpoxyController
    public void buildModels(List<? extends LibrarySections> displayHeaders) {
        com.apple.android.music.V v9 = new com.apple.android.music.V();
        v9.p("header-divider");
        float dimension = this.ctx.getResources().getDimension(R.dimen.endMargin);
        v9.O(dimension);
        v9.N(dimension);
        add(v9);
        this.numChecked = 0;
        if (displayHeaders != null) {
            int i10 = 0;
            for (Object obj : displayHeaders) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    p042bi.o.z();
                    throw null;
                }
                LibrarySections librarySections = (LibrarySections) obj;
                if (i10 == 0) {
                    this.numModelsBeforeLibrarySections = getModelCountBuiltSoFar();
                }
                if (librarySections.isEnabled()) {
                    this.numChecked++;
                }
                C3613k0 c3613k0 = new C3613k0();
                c3613k0.p(librarySections.getPosition() + "-" + librarySections.name());
                c3613k0.t();
                c3613k0.l = librarySections;
                boolean z10 = i10 == p042bi.o.s(displayHeaders);
                c3613k0.t();
                c3613k0.f43600x = z10;
                c3613k0.t();
                c3613k0.f43601y = true;
                boolean zIsEnabled = librarySections.isEnabled();
                c3613k0.t();
                c3613k0.f43595H = zIsEnabled;
                C2.d dVar = new C2.d(this);
                c3613k0.t();
                c3613k0.f43597M = new q0(dVar);
                C2.e eVar = new C2.e(this, 6);
                c3613k0.t();
                c3613k0.f43598Q = new p0(eVar);
                C2.f fVar = new C2.f(this);
                c3613k0.t();
                c3613k0.f43599k = fVar;
                add(c3613k0);
                i10 = i11;
            }
        }
    }
}
