package p076Da;

import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.fragment.app.ActivityC9033t;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.download.events.DownloadServiceProgressAvailableEvent;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.library.fragments.LibraryBaseFragment;
import com.apple.android.music.search.SearchViewModel;
import com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment;
import com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment;
import com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment;
import com.apple.android.music.utils.C15557f1;
import java.util.HashMap;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;
import ni.C20883a;
import p140Ga.C1630e;
import p201J9.InterfaceC2854a;
import p282N8.C3932d;
import p694ic.C19138b;
import p881t8.InterfaceC23302c;
import p890u3.C23411d;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: Da.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0841a extends LibraryBaseFragment {

    /* JADX INFO: renamed from: T */
    public RecyclerView f2837T;

    /* JADX INFO: renamed from: U */
    public C1630e f2838U;

    /* JADX INFO: renamed from: V */
    public String f2839V;

    /* JADX INFO: renamed from: W */
    public Loader f2840W;

    /* JADX INFO: renamed from: X */
    public View f2841X;

    /* JADX INFO: renamed from: Y */
    public View f2842Y;

    /* JADX INFO: renamed from: Z */
    public View f2843Z;

    /* JADX INFO: renamed from: a0 */
    public int f2844a0 = -1;

    /* JADX INFO: renamed from: b0 */
    public int f2845b0;

    /* JADX INFO: renamed from: c0 */
    public SearchViewModel<Object> f2846c0;

    /* JADX INFO: renamed from: d0 */
    public PageRenderEvent f2847d0;

    /* JADX INFO: renamed from: e0 */
    public C3932d f2848e0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: Da.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ a[] $VALUES;
        public static final a HINTS;
        public static final a LIBRARY;
        public static final a RECENT_LIBRARY;
        public static final a STORE;
        public static final a TRENDING_AND_RECENT;

        static {
            a aVar = new a("TRENDING_AND_RECENT", 0);
            TRENDING_AND_RECENT = aVar;
            a aVar2 = new a("HINTS", 1);
            HINTS = aVar2;
            a aVar3 = new a("STORE", 2);
            STORE = aVar3;
            a aVar4 = new a("LIBRARY", 3);
            LIBRARY = aVar4;
            a aVar5 = new a("RECENT_LIBRARY", 4);
            RECENT_LIBRARY = aVar5;
            $VALUES = new a[]{aVar, aVar2, aVar3, aVar4, aVar5};
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: B1 */
    public InterfaceC23302c mo1492B1() {
        return null;
    }

    /* JADX INFO: renamed from: C1 */
    public final void m1493C1() {
        Loader loader = this.f2840W;
        if (loader != null) {
            loader.m16160b();
        }
    }

    /* JADX INFO: renamed from: D1 */
    public final void m1494D1() {
        this.f2842Y.setVisibility(8);
        Loader loader = this.f2840W;
        if (loader != null) {
            loader.m16160b();
        }
        this.f2843Z.setVisibility(8);
    }

    /* JADX INFO: renamed from: E1 */
    public final void m1495E1(a aVar) {
        Objects.toString(aVar);
        removeErrorPage();
        this.f2841X.setVisibility(0);
        this.f2840W.m16160b();
        this.f2842Y.setVisibility(8);
        this.f2843Z.setVisibility(8);
    }

    /* JADX INFO: renamed from: F1 */
    public void mo1496F1(a aVar) {
        Objects.toString(aVar);
        View view = this.f2841X;
        if (view != null) {
            view.setVisibility(8);
        }
        Loader loader = this.f2840W;
        if (loader != null) {
            loader.m16160b();
        }
        this.f2842Y.setVisibility(8);
        View view2 = this.f2843Z;
        if (view2 != null) {
            view2.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: G1 */
    public final void m1497G1(Throwable th2, a aVar) {
        Objects.toString(aVar);
        if (getActivity() == null) {
            return;
        }
        if (aVar == a.LIBRARY) {
            String string = getString(R.string.library_loading);
            if (getView() != null) {
                ((TextView) getView().findViewById(R.id.errorview_library)).setText(string);
            }
            this.f2842Y.setVisibility(0);
        } else {
            String string2 = getString(R.string.network_error_description);
            View view = this.f2842Y;
            if (view instanceof TextView) {
                ((TextView) view).setText(string2);
            }
            showResponseErrorPage();
        }
        th2.getMessage();
        this.f2840W.m16160b();
        this.f2843Z.setVisibility(8);
    }

    /* JADX INFO: renamed from: H1 */
    public void mo1498H1(a aVar) {
        Objects.toString(aVar);
        View view = this.f2841X;
        if (view != null) {
            view.setVisibility(8);
        }
        Loader loader = this.f2840W;
        if (loader != null) {
            loader.m16163e(true);
        }
        View view2 = this.f2842Y;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        View view3 = this.f2843Z;
        if (view3 != null) {
            view3.setVisibility(8);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void dismissKeyboard() {
        View currentFocus;
        ActivityC9033t activity = getActivity();
        if (activity == null || (currentFocus = activity.getCurrentFocus()) == null) {
            return;
        }
        ((InputMethodManager) activity.getSystemService("input_method")).hideSoftInputFromWindow(currentFocus.getWindowToken(), 2);
        currentFocus.clearFocus();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    /* JADX INFO: renamed from: getMetricImpressionLogger */
    public C3932d getF27290a() {
        return this.f2848e0;
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public String getMetricPage() {
        return null;
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public String getMetricPageContext() {
        return null;
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public HashMap<String, Object> getMetricPageDetails() {
        return null;
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public String getMetricPageId() {
        return null;
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public String getMetricPageType() {
        return null;
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public String getMetricPageUrl() {
        return null;
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final String getOpenUrl() {
        return null;
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getRefApp() {
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean isAddMusicMode() {
        return isAddMusicToPlaylistMode();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    /* JADX INFO: renamed from: isMetricEnabled */
    public boolean getF50353g0() {
        return !(this instanceof Search2ResultsPagerFragment);
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public boolean isMetricImpressionEnabled() {
        return true;
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    /* JADX INFO: renamed from: isPageReadyForMetric */
    public boolean getF27291b() {
        return this instanceof Search2ResultsPageFragment;
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityC9033t owner = getActivity();
        C19138b c19138b = new C19138b(this.f2847d0);
        C19981l.m26525g(owner, "owner");
        C23411d c23411d = new C23411d(owner.getViewModelStore(), c19138b, owner.getDefaultViewModelCreationExtras());
        InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(SearchViewModel.class);
        String strMo26514h = interfaceC23815dM27454k.mo26514h();
        if (strMo26514h == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f2846c0 = (SearchViewModel) c23411d.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k);
        this.f2848e0 = new C3932d();
        this.f2847d0 = new PageRenderEvent(this);
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public void onDestroyView() {
        this.f2840W = null;
        this.f2841X = null;
        this.f2842Y = null;
        this.f2843Z = null;
        this.f2837T = null;
        this.f2848e0 = null;
        this.f2847d0 = null;
        super.onDestroyView();
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void onDownloadServiceProgressAvailableEvent(DownloadServiceProgressAvailableEvent downloadServiceProgressAvailableEvent) {
        super.onDownloadServiceProgressAvailableEvent(downloadServiceProgressAvailableEvent);
        InterfaceC23302c interfaceC23302cMo1492B1 = mo1492B1();
        if (interfaceC23302cMo1492B1 != null) {
            try {
                downloadServiceProgressAvailableEvent.m16328a().mo1534a(Boolean.TRUE, interfaceC23302cMo1492B1);
            } catch (Throwable th2) {
                th2.getMessage();
            }
        }
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public void onStart() {
        super.onStart();
        InterfaceC23302c interfaceC23302cMo1492B1 = mo1492B1();
        if (interfaceC23302cMo1492B1 != null) {
            C12357a.m16321q(interfaceC23302cMo1492B1);
        }
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public void onStop() {
        super.onStop();
        InterfaceC23302c interfaceC23302cMo1492B1 = mo1492B1();
        if (interfaceC23302cMo1492B1 != null) {
            C12357a.m16325u(interfaceC23302cMo1492B1);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        setPlayActivityFeatureName("search");
        if (getArguments() != null) {
            this.f2844a0 = getArguments().getInt("intent_key_playlist_edit_ongoing", -1);
            this.f2845b0 = getArguments().getInt("intent_key_playlist_track_count", 0);
            this.numOfFragmentsToPop = getArguments().getInt("intent_key_fragments_to_pop", 0);
        }
        C1630e c1630e = new C1630e(this, this instanceof Search2LibraryFragment);
        this.f2838U = c1630e;
        if (this.f2844a0 != -1) {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            InterfaceC2854a interfaceC2854a = AppleMusicApplication.C10541a.m15195c().f38473H;
            if (interfaceC2854a != null) {
                c1630e.f42888b = interfaceC2854a;
            }
            C1630e c1630e2 = this.f2838U;
            c1630e2.f42889c = this.f2845b0;
            c1630e2.f42899y = this.numOfFragmentsToPop;
        }
        this.f2840W = (Loader) view.findViewById(R.id.fuse_progress_indicator);
        this.f2841X = view.findViewById(R.id.search_results_recyclerview);
        this.f2842Y = view.findViewById(R.id.errorView);
        this.f2843Z = view.findViewById(R.id.emptyView);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.search_results_recyclerview);
        this.f2837T = recyclerView;
        if (recyclerView != null) {
            getContext();
            this.f2837T.setLayoutManager(new LinearLayoutManager(1));
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.InterfaceC11560P0
    public final boolean useWidescreenLayout() {
        return C15557f1.m19406j(getContext());
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void setPageReadyForMetric(boolean z10) {
    }
}
