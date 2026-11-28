package com.apple.android.music.library2;

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CompoundButton;
import androidx.appcompat.app.DialogInterfaceC8598d;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.C9447p;
import bi.C10076o;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.C10392J;
import com.airbnb.epoxy.C10441p0;
import com.airbnb.epoxy.TypedEpoxyController;
import com.airbnb.epoxy.ViewOnClickListenerC10448q0;
import com.apple.android.music.C10597V;
import com.apple.android.music.C12564k0;
import com.apple.android.music.R;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p046C2.C0478d;
import p046C2.C0479e;
import p046C2.C0480f;
import p712ja.C19412Y;
import p829q8.AbstractC22754z7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\n\b\u0007\u0018\u0000 +2\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001:\u0001,B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u000e2\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0014¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001bR$\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010$\u001a\u00020#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0016\u0010*\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010%¨\u0006-"}, m26487d2 = {"Lcom/apple/android/music/library2/LibraryEditEpoxyController;", "Lcom/airbnb/epoxy/TypedEpoxyController;", "", "Lcom/apple/android/music/library/model/LibrarySections;", "Landroid/content/Context;", "ctx", "Lcom/apple/android/music/library2/LibraryViewModel;", "viewModel", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/library2/LibraryViewModel;)V", "Lcom/apple/android/music/k0;", "model", "Landroid/view/View;", "clickedView", "", "onLinkClicked", "(Lcom/apple/android/music/k0;Landroid/view/View;)V", "Landroid/widget/CompoundButton;", "checkedView", "", "isChecked", "onLinkChecked", "(Lcom/apple/android/music/k0;Landroid/widget/CompoundButton;Z)V", "displayHeaders", "buildModels", "(Ljava/util/List;)V", "Landroid/content/Context;", "Lcom/apple/android/music/library2/LibraryViewModel;", "Landroidx/recyclerview/widget/p;", "itemTouchHelper", "Landroidx/recyclerview/widget/p;", "getItemTouchHelper", "()Landroidx/recyclerview/widget/p;", "setItemTouchHelper", "(Landroidx/recyclerview/widget/p;)V", "", "numModelsBeforeLibrarySections", "I", "getNumModelsBeforeLibrarySections", "()I", "setNumModelsBeforeLibrarySections", "(I)V", "numChecked", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class LibraryEditEpoxyController extends TypedEpoxyController<List<? extends LibrarySections>> {
    public static final int $stable = 8;
    private static final String TAG = "LibraryEditEpoxyController";
    private final Context ctx;
    private C9447p itemTouchHelper;
    private int numChecked;
    private int numModelsBeforeLibrarySections;
    private final LibraryViewModel viewModel;

    public LibraryEditEpoxyController(Context ctx, LibraryViewModel viewModel) {
        C19981l.m26525g(ctx, "ctx");
        C19981l.m26525g(viewModel, "viewModel");
        this.ctx = ctx;
        this.viewModel = viewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$7$lambda$6$lambda$1(LibraryEditEpoxyController libraryEditEpoxyController, C12564k0 c12564k0, AbstractC10432l.a aVar, View view, int i10) {
        C19981l.m26522d(c12564k0);
        C19981l.m26522d(view);
        libraryEditEpoxyController.onLinkClicked(c12564k0, view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$7$lambda$6$lambda$2(LibraryEditEpoxyController libraryEditEpoxyController, C12564k0 c12564k0, AbstractC10432l.a aVar, CompoundButton compoundButton, boolean z10, int i10) {
        C19981l.m26522d(c12564k0);
        C19981l.m26522d(compoundButton);
        libraryEditEpoxyController.onLinkChecked(c12564k0, compoundButton, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$7$lambda$6$lambda$5(final LibraryEditEpoxyController libraryEditEpoxyController, final C12564k0 c12564k0, AbstractC10432l.a aVar, int i10) {
        ViewDataBinding viewDataBinding = aVar.f38088a;
        AbstractC22754z7 abstractC22754z7 = viewDataBinding instanceof AbstractC22754z7 ? (AbstractC22754z7) viewDataBinding : null;
        if (abstractC22754z7 != null) {
            abstractC22754z7.f75744Y.setOnTouchListener(new View.OnTouchListener() { // from class: com.apple.android.music.library2.c
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return LibraryEditEpoxyController.buildModels$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3(this.f45468a, c12564k0, view, motionEvent);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean buildModels$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3(LibraryEditEpoxyController libraryEditEpoxyController, C12564k0 c12564k0, View view, MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0) {
            return true;
        }
        C10392J c10392jM2125b = libraryEditEpoxyController.getAdapter().f38075f.f38079a.m2125b(c12564k0.f38181a);
        if (c10392jM2125b == null) {
            Objects.toString(c12564k0.f44820l);
            return true;
        }
        C9447p c9447p = libraryEditEpoxyController.itemTouchHelper;
        if (c9447p == null) {
            return true;
        }
        c9447p.m13762t(c10392jM2125b);
        return true;
    }

    private final void onLinkChecked(C12564k0 model, CompoundButton checkedView, boolean isChecked) {
        Context context;
        if (this.numChecked > 1 || isChecked) {
            model.f44820l.setEnabled(isChecked);
            this.viewModel.refreshHeaders();
            if (model.f44820l == LibrarySections.DOWNLOADED) {
                C19412Y.m25749s();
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
        DialogInterfaceC8598d.a aVar = new DialogInterfaceC8598d.a(context);
        aVar.m11192a(R.string.library_sections_none_selected_error_msg);
        aVar.setPositiveButton(R.string.ok, null).m11195d();
    }

    private final void onLinkClicked(C12564k0 model, View clickedView) {
        if (this.numChecked <= 1 && model.f44820l.isEnabled()) {
            DialogInterfaceC8598d.a aVar = new DialogInterfaceC8598d.a(clickedView.getContext());
            aVar.m11192a(R.string.library_sections_none_selected_error_msg);
            aVar.setPositiveButton(R.string.ok, null).m11195d();
        } else {
            LibrarySections librarySections = model.f44820l;
            librarySections.setEnabled(!librarySections.isEnabled());
            this.viewModel.refreshHeaders();
            if (model.f44820l == LibrarySections.DOWNLOADED) {
                C19412Y.m25749s();
            }
        }
    }

    public final C9447p getItemTouchHelper() {
        return this.itemTouchHelper;
    }

    public final int getNumModelsBeforeLibrarySections() {
        return this.numModelsBeforeLibrarySections;
    }

    public final void setItemTouchHelper(C9447p c9447p) {
        this.itemTouchHelper = c9447p;
    }

    public final void setNumModelsBeforeLibrarySections(int i10) {
        this.numModelsBeforeLibrarySections = i10;
    }

    @Override // com.airbnb.epoxy.TypedEpoxyController
    public void buildModels(List<? extends LibrarySections> displayHeaders) {
        C10597V c10597v = new C10597V();
        c10597v.m14988p("header-divider");
        float dimension = this.ctx.getResources().getDimension(R.dimen.endMargin);
        c10597v.m15216O(dimension);
        c10597v.m15215N(dimension);
        add(c10597v);
        this.numChecked = 0;
        if (displayHeaders != null) {
            int i10 = 0;
            for (Object obj : displayHeaders) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    C10076o.m14396z();
                    throw null;
                }
                LibrarySections librarySections = (LibrarySections) obj;
                if (i10 == 0) {
                    this.numModelsBeforeLibrarySections = getModelCountBuiltSoFar();
                }
                if (librarySections.isEnabled()) {
                    this.numChecked++;
                }
                C12564k0 c12564k0 = new C12564k0();
                c12564k0.m14988p(librarySections.getPosition() + "-" + librarySections.name());
                c12564k0.m14991t();
                c12564k0.f44820l = librarySections;
                boolean z10 = i10 == C10076o.m14389s(displayHeaders);
                c12564k0.m14991t();
                c12564k0.f44821x = z10;
                c12564k0.m14991t();
                c12564k0.f44822y = true;
                boolean zIsEnabled = librarySections.isEnabled();
                c12564k0.m14991t();
                c12564k0.f44815H = zIsEnabled;
                C0478d c0478d = new C0478d(this);
                c12564k0.m14991t();
                c12564k0.f44817M = new ViewOnClickListenerC10448q0(c0478d);
                C0479e c0479e = new C0479e(this, 6);
                c12564k0.m14991t();
                c12564k0.f44818Q = new C10441p0(c0479e);
                C0480f c0480f = new C0480f(this);
                c12564k0.m14991t();
                c12564k0.f44819k = c0480f;
                add(c12564k0);
                i10 = i11;
            }
        }
    }
}
