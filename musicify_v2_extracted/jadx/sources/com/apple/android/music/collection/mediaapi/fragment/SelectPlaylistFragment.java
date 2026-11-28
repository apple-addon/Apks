package com.apple.android.music.collection.mediaapi.fragment;

import Nj.C1699g;
import Qj.InterfaceC1833h;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.appcompat.widget.SearchView;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.InterfaceC2919q;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent;
import com.apple.android.music.R;
import com.apple.android.music.collection.DialogHostViewModel;
import com.apple.android.music.collection.fragment.DialogHostFragment;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController;
import com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.views.CustomSearchView;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.EnumC4181w0;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p338q8.AbstractC6108s5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;", "Lcom/apple/android/music/common/BaseActivityFragment;", "Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController$b;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SelectPlaylistFragment extends BaseActivityFragment implements SelectPlaylistPageController.b {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final HashMap<String, String> f38999x = p042bi.H.r(new Pair(Event.PAGE_TYPE, "Picker"), new Pair(Event.PAGE_DISPLAY_TYPE, "cardView"), new Pair(Event.PAGE_ID, "PlaylistPicker"));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.d0 f39000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SelectPlaylistPageController f39001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AbstractC6108s5 f39002c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public CustomSearchView f39003d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Hh.i f39004e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f39005f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public b2 f39006g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c2 f39007h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public d2 f39008j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.apple.android.medialibrary.results.l f39009k;
    public final c l;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$addSelectedItemToPlaylist$2", f = "SelectPlaylistFragment.kt", l = {BR.isEnabled}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39010a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f39011b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f39013d;

        /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$addSelectedItemToPlaylist$2$success$1", f = "SelectPlaylistFragment.kt", l = {BR.isExpanded}, m = "invokeSuspend")
        public static final class C0464a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Boolean>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f39014a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ SelectPlaylistFragment f39015b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ MediaEntity f39016c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0464a(SelectPlaylistFragment selectPlaylistFragment, MediaEntity mediaEntity, Continuation<? super C0464a> continuation) {
                super(2, continuation);
                this.f39015b = selectPlaylistFragment;
                this.f39016c = mediaEntity;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0464a(this.f39015b, this.f39016c, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(Nj.G g10, Continuation<? super Boolean> continuation) {
                return ((C0464a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f39014a;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p020ai.r.b(obj);
                    return obj;
                }
                p020ai.r.b(obj);
                HashMap<String, String> map = SelectPlaylistFragment.f38999x;
                SelectPlaylistViewModel selectPlaylistViewModelS1 = this.f39015b.s1();
                this.f39014a = 1;
                Object objAddSelectedItemToPlaylist = selectPlaylistViewModelS1.addSelectedItemToPlaylist(this.f39016c, this);
                return objAddSelectedItemToPlaylist == aVar ? aVar : objAddSelectedItemToPlaylist;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(MediaEntity mediaEntity, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f39013d = mediaEntity;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = SelectPlaylistFragment.this.new a(this.f39013d, continuation);
            aVar.f39011b = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f39010a;
            SelectPlaylistFragment selectPlaylistFragment = SelectPlaylistFragment.this;
            if (i10 == 0) {
                p020ai.r.b(obj);
                Nj.G g10 = (Nj.G) this.f39011b;
                Xj.c cVar = Nj.Y.f13596a;
                Xj.b bVar = Xj.b.f26480b;
                C0464a c0464a = new C0464a(selectPlaylistFragment, this.f39013d, null);
                this.f39011b = g10;
                this.f39010a = 1;
                obj = C1699g.f(bVar, c0464a, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            if (!((Boolean) obj).booleanValue() || !selectPlaylistFragment.isAdded()) {
                return Unit.f62964a;
            }
            Bundle arguments = selectPlaylistFragment.getArguments();
            if (arguments != null) {
                selectPlaylistFragment.popFragmentsInAddToPlaylist(selectPlaylistFragment.getContext(), arguments.getInt("intent_key_fragments_to_pop", 0));
            } else {
                HashMap<String, String> map = SelectPlaylistFragment.f38999x;
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$onViewCreated$5", f = "SelectPlaylistFragment.kt", l = {BR.imageAspectRatio}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39017a;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$onViewCreated$5$1", f = "SelectPlaylistFragment.kt", l = {BR.imageHeight}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f39019a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ SelectPlaylistFragment f39020b;

            /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C0465a<T> implements InterfaceC1833h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ SelectPlaylistFragment f39021a;

                public C0465a(SelectPlaylistFragment selectPlaylistFragment) {
                    this.f39021a = selectPlaylistFragment;
                }

                @Override // Qj.InterfaceC1833h
                public final Object emit(Object obj, Continuation continuation) {
                    OnDuplicatesDialogEvent onDuplicatesDialogEvent = (OnDuplicatesDialogEvent) obj;
                    SelectPlaylistFragment selectPlaylistFragment = this.f39021a;
                    if (selectPlaylistFragment.isAdded()) {
                        selectPlaylistFragment.onSVPlaylistSessionEvent(onDuplicatesDialogEvent);
                    }
                    return Unit.f62964a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(SelectPlaylistFragment selectPlaylistFragment, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f39020b = selectPlaylistFragment;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f39020b, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
                return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f39019a;
                if (i10 == 0) {
                    p020ai.r.b(obj);
                    HashMap<String, String> map = SelectPlaylistFragment.f38999x;
                    SelectPlaylistFragment selectPlaylistFragment = this.f39020b;
                    Qj.n0<OnDuplicatesDialogEvent> duplicatesDialogEvents = selectPlaylistFragment.s1().getDuplicatesDialogEvents();
                    C0465a c0465a = new C0465a(selectPlaylistFragment);
                    this.f39019a = 1;
                    if (duplicatesDialogEvents.collect(c0465a, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p020ai.r.b(obj);
                }
                throw new p020ai.h();
            }
        }

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SelectPlaylistFragment.this.new b(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f39017a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                SelectPlaylistFragment selectPlaylistFragment = SelectPlaylistFragment.this;
                androidx.lifecycle.C viewLifecycleOwner = selectPlaylistFragment.getViewLifecycleOwner();
                kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                AbstractC2922u.b bVar = AbstractC2922u.b.STARTED;
                a aVar2 = new a(selectPlaylistFragment, null);
                this.f39017a = 1;
                if (androidx.lifecycle.P.b(viewLifecycleOwner, bVar, aVar2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public d() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return SelectPlaylistFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d f39024a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(d dVar) {
            super(0);
            this.f39024a = dVar;
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
            return (androidx.lifecycle.g0) this.f39024a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f39025a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(p020ai.k kVar) {
            super(0);
            this.f39025a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return ((androidx.lifecycle.g0) this.f39025a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f39026a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(p020ai.k kVar) {
            super(0);
            this.f39026a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            androidx.lifecycle.g0 g0Var = (androidx.lifecycle.g0) this.f39026a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    public SelectPlaylistFragment() {
        Ba.M m10 = new Ba.M(this, 3);
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new e(new d()));
        this.f39000a = androidx.fragment.app.a0.a(this, kotlin.jvm.internal.G.f62970a.b(SelectPlaylistViewModel.class), new f(kVarA), new g(kVarA), m10);
        this.l = new c();
    }

    public static p184ic.a r1(SelectPlaylistFragment selectPlaylistFragment) {
        return new p184ic.a(selectPlaylistFragment.getActivity(), selectPlaylistFragment.metricsPageRenderEvent);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void dismissKeyboard() {
        isAdded();
        ActivityC2871t activity = getActivity();
        Objects.toString(activity != null ? activity.getCurrentFocus() : null);
        super.dismissKeyboard();
        if (isAdded()) {
            ActivityC2871t activity2 = getActivity();
            View currentFocus = activity2 != null ? activity2.getCurrentFocus() : null;
            SearchView.SearchAutoComplete searchAutoComplete = currentFocus instanceof SearchView.SearchAutoComplete ? (SearchView.SearchAutoComplete) currentFocus : null;
            if (searchAutoComplete != null) {
                searchAutoComplete.clearFocus();
            }
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        Bundle arguments;
        super.onCreate(bundle);
        s1().setArgs(getArguments(), M9.p.k(getContext()));
        Bundle arguments2 = getArguments();
        if (kotlin.jvm.internal.l.c(arguments2 != null ? Boolean.valueOf(arguments2.getBoolean("intent_key_is_adding_multiple_items_to_playlist", false)) : null, Boolean.TRUE) && (arguments = getArguments()) != null) {
            arguments.remove("intent_key_add_item_to_playlist");
        }
        int i10 = 0;
        this.f39006g = new b2(this, i10);
        this.f39007h = new c2(this, i10);
        this.f39008j = new d2(this, i10);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.l.g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        this.f39002c = (AbstractC6108s5) androidx.databinding.g.d(inflater, R.layout.fragment_select_playlist, viewGroup, false, androidx.databinding.g.f30585b);
        ActivityC2871t activityC2871tRequireActivity = requireActivity();
        kotlin.jvm.internal.l.f(activityC2871tRequireActivity, "requireActivity(...)");
        SelectPlaylistViewModel selectPlaylistViewModelS1 = s1();
        androidx.lifecycle.C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        SelectPlaylistPageController selectPlaylistPageController = new SelectPlaylistPageController(activityC2871tRequireActivity, selectPlaylistViewModelS1, viewLifecycleOwner, this);
        AbstractC6108s5 abstractC6108s5 = this.f39002c;
        if (abstractC6108s5 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        abstractC6108s5.f73422X.setController(selectPlaylistPageController);
        this.f39001b = selectPlaylistPageController;
        AbstractC6108s5 abstractC6108s6 = this.f39002c;
        if (abstractC6108s6 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        this.f39003d = abstractC6108s6.f73423Y.f73629Y;
        abstractC6108s6.f73422X.i(this.l);
        com.apple.android.music.metrics.c.i(this, f38999x);
        AbstractC6108s5 abstractC6108s7 = this.f39002c;
        if (abstractC6108s7 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        View view = abstractC6108s7.f30564d;
        kotlin.jvm.internal.l.f(view, "getRoot(...)");
        return view;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
        super.onDestroyView();
        Hh.i iVar = this.f39004e;
        if (iVar != null && !iVar.e()) {
            Hh.i iVar2 = this.f39004e;
            if (iVar2 != null) {
                Eh.b.a(iVar2);
            }
            this.f39004e = null;
        }
        com.apple.android.medialibrary.results.l lVar = this.f39009k;
        if (lVar != null) {
            lVar.release();
        }
        this.f39009k = null;
        this.f39005f = null;
        this.f39003d = null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) throws Throwable {
        DialogHostViewModel dialogHostViewModelD1;
        Hh.i iVar;
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        b2 b2Var = this.f39006g;
        if (b2Var != null) {
            SelectPlaylistViewModel.getRecentAndUserPlaylistFromLibrary$default(s1(), null, 1, null);
            s1().getSuggestedPlaylistResultLiveData().observe(getViewLifecycleOwner(), b2Var);
        }
        c2 c2Var = this.f39007h;
        if (c2Var != null) {
            s1().getLibraryUserPlaylistResultLiveData().observe(getViewLifecycleOwner(), c2Var);
        }
        d2 d2Var = this.f39008j;
        if (d2Var != null) {
            s1().getLibraryUserPlaylistWithAddToPlaylistItem().observe(getViewLifecycleOwner(), d2Var);
        }
        s1().getSearchResultsLiveData().observe(getViewLifecycleOwner(), new SelectPlaylistFragment$sam$androidx_lifecycle_Observer$0(new Ba.W(this, 5)));
        androidx.lifecycle.C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1699g.c(E.a.g(viewLifecycleOwner), null, null, new b(null), 3);
        CustomSearchView customSearchView = this.f39003d;
        if (customSearchView != null) {
            customSearchView.setContentDescription(getString(R.string.add_to_playlist_search_view_query_hint));
        }
        CustomSearchView customSearchView2 = this.f39003d;
        if (customSearchView2 != null) {
            customSearchView2.setQueryHint(getString(R.string.add_to_playlist_search_view_query_hint));
        }
        CustomSearchView customSearchView3 = this.f39003d;
        EditText editText = customSearchView3 != null ? (EditText) customSearchView3.findViewById(R.id.search_src_text) : null;
        if (editText != null) {
            editText.setTextDirection(2);
        }
        if (editText != null) {
            editText.setTextAlignment(2);
        }
        CustomSearchView customSearchView4 = this.f39003d;
        if (customSearchView4 != null) {
            customSearchView4.setOnQueryTextFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.apple.android.music.collection.mediaapi.fragment.e2
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z10) {
                    SelectPlaylistFragment selectPlaylistFragment = this.f39132a;
                    CustomSearchView customSearchView5 = selectPlaylistFragment.f39003d;
                    Objects.toString(customSearchView5 != null ? customSearchView5.getQuery() : null);
                    CustomSearchView customSearchView6 = selectPlaylistFragment.f39003d;
                    CharSequence query = customSearchView6 != null ? customSearchView6.getQuery() : null;
                    if (query == null || query.length() == 0) {
                        if (selectPlaylistFragment.getView() != null) {
                            SelectPlaylistViewModel.getRecentAndUserPlaylistFromLibrary$default(selectPlaylistFragment.s1(), null, 1, null);
                            return;
                        }
                        CustomSearchView customSearchView7 = selectPlaylistFragment.f39003d;
                        if (customSearchView7 != null) {
                            customSearchView7.clearFocus();
                        }
                    }
                }
            });
        }
        Hh.i iVar2 = this.f39004e;
        if (iVar2 != null && !iVar2.e() && (iVar = this.f39004e) != null) {
            Eh.b.a(iVar);
        }
        p522zh.i<R> iVarM = com.apple.android.music.search.f.a(this.f39003d).n().i(p502yh.a.a()).e(250L, TimeUnit.MILLISECONDS).m(new f2(this));
        Dh.g gVar = g2.f39146a;
        iVarM.getClass();
        this.f39004e = new Kh.q(iVarM, gVar).j(Fh.a.f4431d, Fh.a.f4432e);
        ComponentCallbacksC2867o parentFragment = getParentFragment();
        DialogHostFragment dialogHostFragment = parentFragment instanceof DialogHostFragment ? (DialogHostFragment) parentFragment : null;
        if (dialogHostFragment == null || (dialogHostViewModelD1 = dialogHostFragment.d1()) == null) {
            return;
        }
        dialogHostViewModelD1.notifyPositiveOptionEnabled(false);
    }

    @Override // com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController.b
    public final void s(MediaEntity mediaEntity) {
        if (mediaEntity instanceof Playlist) {
            LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
            kotlin.jvm.internal.l.e(libraryAttributes, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
            if (((PlaylistLibraryAttributes) libraryAttributes).getIsFolder()) {
                CollectionItemView collectionItemView = ((Playlist) mediaEntity).toCollectionItemView(null);
                if (collectionItemView != null) {
                    CollectionItemView itemToAddToPlaylist = s1().getItemToAddToPlaylist();
                    boolean isAddingMultipleItems = s1().getIsAddingMultipleItems();
                    Bundle bundle = new Bundle();
                    bundle.putInt("intent_destination_id", R.id.action_select_playlist);
                    DialogHostFragmentKt.f(this, bundle);
                    bundle.putInt("intent_key_library_detail_pagetype_position", LibrarySections.PLAYLISTS.getPosition());
                    bundle.putSerializable("intent_key_add_item_to_playlist", itemToAddToPlaylist);
                    bundle.putBoolean("intent_key_is_adding_multiple_items_to_playlist", isAddingMultipleItems);
                    bundle.putInt("startEnterTransition", R.anim.activity_slide_up);
                    bundle.putInt("startExitTransition", R.anim.activity_hold);
                    bundle.putInt("finishEnterTransition", R.anim.activity_hold);
                    bundle.putInt("finishExitTransition", R.anim.activity_slide_down);
                    bundle.putBoolean("intent_key_add_item_to_playlist_in_mode", true);
                    bundle.putBoolean("intent_key_is_playlist_folder", true);
                    bundle.putLong("medialibrary_pid", collectionItemView.getPersistentId());
                    Bundle arguments = getArguments();
                    bundle.putInt("intent_key_fragments_to_pop", (arguments != null ? arguments.getInt("intent_key_fragments_to_pop", 0) : 0) + 1);
                    Context contextRequireContext = requireContext();
                    String id2 = collectionItemView.getId();
                    HashMap<String, Object> actionDetail = ClickEvent.ClickActionDetail.ADD_TO_PLAYLIST.getActionDetail();
                    com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
                    com.apple.android.music.metrics.b.t(contextRequireContext, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SELECT, id2, null, null, actionDetail);
                    M9.p.p(E1.M.g(this), R.id.action_select_playlist, bundle, null, null, 12);
                    return;
                }
                return;
            }
        }
        androidx.lifecycle.C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1699g.c(E.a.g(viewLifecycleOwner), null, null, new a(mediaEntity, null), 3);
    }

    public final SelectPlaylistViewModel s1() {
        return (SelectPlaylistViewModel) this.f39000a.getValue();
    }

    @Override // com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController.b
    public final void v() {
        long parentPidForNewPlaylists = s1().getParentPidForNewPlaylists();
        F9.a filterByEntity = s1().getFilterByEntity();
        Bundle bundle = new Bundle();
        ExtensionsKt.k(bundle, EnumC4181w0.NEW_PLAYLIST_WITH_TRACKS);
        bundle.putSerializable("intent_key_add_item_to_playlist", s1().getItemToAddToPlaylist());
        bundle.putBoolean("intent_key_is_adding_multiple_items_to_playlist", s1().getIsAddingMultipleItems());
        bundle.putLong("intent_key_new_playlist_parent_pid", parentPidForNewPlaylists);
        bundle.putBoolean("intent_key_library_downloaded_music", isDownloadedMusicMode());
        bundle.putBoolean("intent_key_add_item_to_playlist_in_mode", s1().getIsLibraryContext());
        bundle.putInt("launchMode", 2);
        if (filterByEntity != null) {
            bundle.putParcelable("intent_key_filter_by_entity", filterByEntity);
        }
        M9.p.p(E1.M.g(this), bundle.getInt("intent_destination_id", R.id.destination_none), bundle, null, null, 12);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements RecyclerView.r {
        public c() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.r
        public final void a(RecyclerView recyclerView, MotionEvent e10) {
            kotlin.jvm.internal.l.g(e10, "e");
        }

        @Override // androidx.recyclerview.widget.RecyclerView.r
        public final boolean c(RecyclerView rv, MotionEvent e10) {
            kotlin.jvm.internal.l.g(rv, "rv");
            kotlin.jvm.internal.l.g(e10, "e");
            SelectPlaylistFragment.this.dismissKeyboard();
            return false;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.r
        public final void e(boolean z10) {
        }
    }
}
