package Da;

import Ga.e;
import N8.d;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.fragment.app.ActivityC2871t;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.download.events.DownloadServiceProgressAvailableEvent;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.library.fragments.LibraryBaseFragment;
import com.apple.android.music.search.SearchViewModel;
import com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment;
import com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment;
import com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment;
import com.apple.android.music.utils.f1;
import java.util.HashMap;
import java.util.Objects;
import kotlin.jvm.internal.l;
import p184ic.b;
import p398t8.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a extends LibraryBaseFragment {

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public RecyclerView f2835T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public e f2836U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public String f2837V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public Loader f2838W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public View f2839X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public View f2840Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public View f2841Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f2842a0 = -1;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f2843b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public SearchViewModel<Object> f2844c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public PageRenderEvent f2845d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public d f2846e0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: Da.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class EnumC0030a {
        private static final /* synthetic */ EnumC0030a[] $VALUES;
        public static final EnumC0030a HINTS;
        public static final EnumC0030a LIBRARY;
        public static final EnumC0030a RECENT_LIBRARY;
        public static final EnumC0030a STORE;
        public static final EnumC0030a TRENDING_AND_RECENT;

        static {
            EnumC0030a enumC0030a = new EnumC0030a("TRENDING_AND_RECENT", 0);
            TRENDING_AND_RECENT = enumC0030a;
            EnumC0030a enumC0030a2 = new EnumC0030a("HINTS", 1);
            HINTS = enumC0030a2;
            EnumC0030a enumC0030a3 = new EnumC0030a("STORE", 2);
            STORE = enumC0030a3;
            EnumC0030a enumC0030a4 = new EnumC0030a("LIBRARY", 3);
            LIBRARY = enumC0030a4;
            EnumC0030a enumC0030a5 = new EnumC0030a("RECENT_LIBRARY", 4);
            RECENT_LIBRARY = enumC0030a5;
            $VALUES = new EnumC0030a[]{enumC0030a, enumC0030a2, enumC0030a3, enumC0030a4, enumC0030a5};
        }

        public EnumC0030a() {
            throw null;
        }

        public static EnumC0030a valueOf(String str) {
            return (EnumC0030a) Enum.valueOf(EnumC0030a.class, str);
        }

        public static EnumC0030a[] values() {
            return (EnumC0030a[]) $VALUES.clone();
        }
    }

    public c B1() {
        return null;
    }

    public final void C1() {
        Loader loader = this.f2838W;
        if (loader != null) {
            loader.b();
        }
    }

    public final void D1() {
        this.f2840Y.setVisibility(8);
        Loader loader = this.f2838W;
        if (loader != null) {
            loader.b();
        }
        this.f2841Z.setVisibility(8);
    }

    public final void E1(EnumC0030a enumC0030a) {
        Objects.toString(enumC0030a);
        removeErrorPage();
        this.f2839X.setVisibility(0);
        this.f2838W.b();
        this.f2840Y.setVisibility(8);
        this.f2841Z.setVisibility(8);
    }

    public void F1(EnumC0030a enumC0030a) {
        Objects.toString(enumC0030a);
        View view = this.f2839X;
        if (view != null) {
            view.setVisibility(8);
        }
        Loader loader = this.f2838W;
        if (loader != null) {
            loader.b();
        }
        this.f2840Y.setVisibility(8);
        View view2 = this.f2841Z;
        if (view2 != null) {
            view2.setVisibility(0);
        }
    }

    public final void G1(Throwable th2, EnumC0030a enumC0030a) {
        Objects.toString(enumC0030a);
        if (getActivity() == null) {
            return;
        }
        if (enumC0030a == EnumC0030a.LIBRARY) {
            String string = getString(R.string.library_loading);
            if (getView() != null) {
                ((TextView) getView().findViewById(R.id.errorview_library)).setText(string);
            }
            this.f2840Y.setVisibility(0);
        } else {
            String string2 = getString(R.string.network_error_description);
            View view = this.f2840Y;
            if (view instanceof TextView) {
                ((TextView) view).setText(string2);
            }
            showResponseErrorPage();
        }
        th2.getMessage();
        this.f2838W.b();
        this.f2841Z.setVisibility(8);
    }

    public void H1(EnumC0030a enumC0030a) {
        Objects.toString(enumC0030a);
        View view = this.f2839X;
        if (view != null) {
            view.setVisibility(8);
        }
        Loader loader = this.f2838W;
        if (loader != null) {
            loader.e(true);
        }
        View view2 = this.f2840Y;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        View view3 = this.f2841Z;
        if (view3 != null) {
            view3.setVisibility(8);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void dismissKeyboard() {
        View currentFocus;
        ActivityC2871t activity = getActivity();
        if (activity == null || (currentFocus = activity.getCurrentFocus()) == null) {
            return;
        }
        ((InputMethodManager) activity.getSystemService("input_method")).hideSoftInputFromWindow(currentFocus.getWindowToken(), 2);
        currentFocus.clearFocus();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    /* JADX INFO: renamed from: getMetricImpressionLogger */
    public d getF26924a() {
        return this.f2846e0;
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public String getMetricPage() {
        return null;
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public String getMetricPageContext() {
        return null;
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public HashMap<String, Object> getMetricPageDetails() {
        return null;
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public String getMetricPageId() {
        return null;
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public String getMetricPageType() {
        return null;
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public String getMetricPageUrl() {
        return null;
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final String getOpenUrl() {
        return null;
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getRefApp() {
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean isAddMusicMode() {
        return isAddMusicToPlaylistMode();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    /* JADX INFO: renamed from: isMetricEnabled */
    public boolean getF48986g0() {
        return !(this instanceof Search2ResultsPagerFragment);
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public boolean isMetricImpressionEnabled() {
        return true;
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    /* JADX INFO: renamed from: isPageReadyForMetric */
    public boolean getF26925b() {
        return this instanceof Search2ResultsPageFragment;
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityC2871t owner = getActivity();
        b bVar = new b(this.f2845d0);
        l.g(owner, "owner");
        p413u3.d dVar = new p413u3.d(owner.getViewModelStore(), bVar, owner.getDefaultViewModelCreationExtras());
        p445vi.d dVarK = p287ni.a.k(SearchViewModel.class);
        String strH = dVarK.h();
        if (strH == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f2844c0 = (SearchViewModel) dVar.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK);
        this.f2846e0 = new d();
        this.f2845d0 = new PageRenderEvent(this);
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onDestroyView() {
        this.f2838W = null;
        this.f2839X = null;
        this.f2840Y = null;
        this.f2841Z = null;
        this.f2835T = null;
        this.f2846e0 = null;
        this.f2845d0 = null;
        super.onDestroyView();
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void onDownloadServiceProgressAvailableEvent(DownloadServiceProgressAvailableEvent downloadServiceProgressAvailableEvent) {
        super.onDownloadServiceProgressAvailableEvent(downloadServiceProgressAvailableEvent);
        c cVarB1 = B1();
        if (cVarB1 != null) {
            try {
                downloadServiceProgressAvailableEvent.a().a(Boolean.TRUE, cVarB1);
            } catch (Throwable th2) {
                th2.getMessage();
            }
        }
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onStart() {
        super.onStart();
        c cVarB1 = B1();
        if (cVarB1 != null) {
            com.apple.android.music.download.controller.a.q(cVarB1);
        }
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onStop() {
        super.onStop();
        c cVarB1 = B1();
        if (cVarB1 != null) {
            com.apple.android.music.download.controller.a.u(cVarB1);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        setPlayActivityFeatureName("search");
        if (getArguments() != null) {
            this.f2842a0 = getArguments().getInt("intent_key_playlist_edit_ongoing", -1);
            this.f2843b0 = getArguments().getInt("intent_key_playlist_track_count", 0);
            this.numOfFragmentsToPop = getArguments().getInt("intent_key_fragments_to_pop", 0);
        }
        e eVar = new e(this, this instanceof Search2LibraryFragment);
        this.f2836U = eVar;
        if (this.f2842a0 != -1) {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            J9.a aVar = AppleMusicApplication.a.c().f37876H;
            if (aVar != null) {
                eVar.f41695b = aVar;
            }
            e eVar2 = this.f2836U;
            eVar2.f41696c = this.f2843b0;
            eVar2.f41705y = this.numOfFragmentsToPop;
        }
        this.f2838W = (Loader) view.findViewById(R.id.fuse_progress_indicator);
        this.f2839X = view.findViewById(R.id.search_results_recyclerview);
        this.f2840Y = view.findViewById(R.id.errorView);
        this.f2841Z = view.findViewById(R.id.emptyView);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.search_results_recyclerview);
        this.f2835T = recyclerView;
        if (recyclerView != null) {
            getContext();
            this.f2835T.setLayoutManager(new LinearLayoutManager(1));
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.P0
    public final boolean useWidescreenLayout() {
        return f1.j(getContext());
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void setPageReadyForMetric(boolean z10) {
    }
}
