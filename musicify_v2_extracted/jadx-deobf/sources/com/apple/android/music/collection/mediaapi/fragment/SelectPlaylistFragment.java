package com.apple.android.music.collection.mediaapi.fragment;

import ai.C8531h;
import ai.C8535l;
import ai.C8541r;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.appcompat.widget.SearchView;
import androidx.databinding.C8878g;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9146P;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import androidx.recyclerview.widget.RecyclerView;
import bi.C10056H;
import com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent;
import com.apple.android.medialibrary.results.AbstractC10525l;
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
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.search.C14662f;
import com.apple.android.music.utils.EnumC15594w0;
import com.apple.android.music.utils.ExtensionsKt;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0290M;
import p032Ba.C0299W;
import p083Dh.InterfaceC0875g;
import p087E.C0911a;
import p089E1.C0953M;
import p1000zh.AbstractC25923i;
import p105Eh.EnumC1101b;
import p118F9.C1355a;
import p126Fh.C1434a;
import p167Hh.C1976i;
import p230Kh.C3336q;
import p262M9.C3671p;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4879n0;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p694ic.C19137a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p829q8.AbstractC22633s5;
import p865s3.AbstractC23015a;
import p979yh.C25431a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;", "Lcom/apple/android/music/common/BaseActivityFragment;", "Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController$b;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SelectPlaylistFragment extends BaseActivityFragment implements SelectPlaylistPageController.InterfaceC10743b {

    /* JADX INFO: renamed from: x */
    public static final HashMap<String, String> f40174x = C10056H.m14323r(new Pair(Event.PAGE_TYPE, "Picker"), new Pair(Event.PAGE_DISPLAY_TYPE, "cardView"), new Pair(Event.PAGE_ID, "PlaylistPicker"));

    /* JADX INFO: renamed from: a */
    public final C9163d0 f40175a;

    /* JADX INFO: renamed from: b */
    public SelectPlaylistPageController f40176b;

    /* JADX INFO: renamed from: c */
    public AbstractC22633s5 f40177c;

    /* JADX INFO: renamed from: d */
    public CustomSearchView f40178d;

    /* JADX INFO: renamed from: e */
    public C1976i f40179e;

    /* JADX INFO: renamed from: f */
    public String f40180f;

    /* JADX INFO: renamed from: g */
    public C10962b2 f40181g;

    /* JADX INFO: renamed from: h */
    public C10966c2 f40182h;

    /* JADX INFO: renamed from: j */
    public C10970d2 f40183j;

    /* JADX INFO: renamed from: k */
    public AbstractC10525l f40184k;

    /* JADX INFO: renamed from: l */
    public final C10928c f40185l;

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$addSelectedItemToPlaylist$2", m24904f = "SelectPlaylistFragment.kt", m24905l = {C13449BR.isEnabled}, m24906m = "invokeSuspend")
    public static final class C10926a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f40186a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f40187b;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ MediaEntity f40189d;

        /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$a$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$addSelectedItemToPlaylist$2$success$1", m24904f = "SelectPlaylistFragment.kt", m24905l = {C13449BR.isExpanded}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Boolean>, Object> {

            /* JADX INFO: renamed from: a */
            public int f40190a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ SelectPlaylistFragment f40191b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ MediaEntity f40192c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(SelectPlaylistFragment selectPlaylistFragment, MediaEntity mediaEntity, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f40191b = selectPlaylistFragment;
                this.f40192c = mediaEntity;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f40191b, this.f40192c, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Boolean> continuation) {
                return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f40190a;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                    return obj;
                }
                C8541r.m11034b(obj);
                HashMap<String, String> map = SelectPlaylistFragment.f40174x;
                SelectPlaylistViewModel selectPlaylistViewModelM15552s1 = this.f40191b.m15552s1();
                this.f40190a = 1;
                Object objAddSelectedItemToPlaylist = selectPlaylistViewModelM15552s1.addSelectedItemToPlaylist(this.f40192c, this);
                return objAddSelectedItemToPlaylist == enumC18475a ? enumC18475a : objAddSelectedItemToPlaylist;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10926a(MediaEntity mediaEntity, Continuation<? super C10926a> continuation) {
            super(2, continuation);
            this.f40189d = mediaEntity;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C10926a c10926a = SelectPlaylistFragment.this.new C10926a(this.f40189d, continuation);
            c10926a.f40187b = obj;
            return c10926a;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C10926a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Throwable {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f40186a;
            SelectPlaylistFragment selectPlaylistFragment = SelectPlaylistFragment.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f40187b;
                C7858c c7858c = C4087Y.f13770a;
                ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
                a aVar = new a(selectPlaylistFragment, this.f40189d, null);
                this.f40187b = interfaceC4052G;
                this.f40186a = 1;
                obj = C4101g.m6224f(executorC7857b, aVar, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            if (!((Boolean) obj).booleanValue() || !selectPlaylistFragment.isAdded()) {
                return Unit.f64582a;
            }
            Bundle arguments = selectPlaylistFragment.getArguments();
            if (arguments != null) {
                selectPlaylistFragment.popFragmentsInAddToPlaylist(selectPlaylistFragment.getContext(), arguments.getInt("intent_key_fragments_to_pop", 0));
            } else {
                HashMap<String, String> map = SelectPlaylistFragment.f40174x;
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$onViewCreated$5", m24904f = "SelectPlaylistFragment.kt", m24905l = {C13449BR.imageAspectRatio}, m24906m = "invokeSuspend")
    public static final class C10927b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f40193a;

        /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$b$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$onViewCreated$5$1", m24904f = "SelectPlaylistFragment.kt", m24905l = {C13449BR.imageHeight}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f40195a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ SelectPlaylistFragment f40196b;

            /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C26139a<T> implements InterfaceC4866h {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ SelectPlaylistFragment f40197a;

                public C26139a(SelectPlaylistFragment selectPlaylistFragment) {
                    this.f40197a = selectPlaylistFragment;
                }

                @Override // p355Qj.InterfaceC4866h
                public final Object emit(Object obj, Continuation continuation) {
                    OnDuplicatesDialogEvent onDuplicatesDialogEvent = (OnDuplicatesDialogEvent) obj;
                    SelectPlaylistFragment selectPlaylistFragment = this.f40197a;
                    if (selectPlaylistFragment.isAdded()) {
                        selectPlaylistFragment.onSVPlaylistSessionEvent(onDuplicatesDialogEvent);
                    }
                    return Unit.f64582a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(SelectPlaylistFragment selectPlaylistFragment, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f40196b = selectPlaylistFragment;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f40196b, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f40195a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    HashMap<String, String> map = SelectPlaylistFragment.f40174x;
                    SelectPlaylistFragment selectPlaylistFragment = this.f40196b;
                    InterfaceC4879n0<OnDuplicatesDialogEvent> duplicatesDialogEvents = selectPlaylistFragment.m15552s1().getDuplicatesDialogEvents();
                    C26139a c26139a = new C26139a(selectPlaylistFragment);
                    this.f40195a = 1;
                    if (duplicatesDialogEvents.collect(c26139a, this) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                throw new C8531h();
            }
        }

        public C10927b(Continuation<? super C10927b> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SelectPlaylistFragment.this.new C10927b(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C10927b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f40193a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                SelectPlaylistFragment selectPlaylistFragment = SelectPlaylistFragment.this;
                InterfaceC9131C viewLifecycleOwner = selectPlaylistFragment.getViewLifecycleOwner();
                C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                AbstractC9187u.b bVar = AbstractC9187u.b.STARTED;
                a aVar = new a(selectPlaylistFragment, null);
                this.f40193a = 1;
                if (C9146P.m12787b(viewLifecycleOwner, bVar, aVar, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10929d extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C10929d() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return SelectPlaylistFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10930e extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C10929d f40200a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10930e(C10929d c10929d) {
            super(0);
            this.f40200a = c10929d;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f40200a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10931f extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f40201a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10931f(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f40201a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f40201a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10932g extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f40202a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10932g(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f40202a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f40202a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    public SelectPlaylistFragment() {
        C0290M c0290m = new C0290M(this, 3);
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C10930e(new C10929d()));
        this.f40175a = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(SelectPlaylistViewModel.class), new C10931f(interfaceC8534kM11030a), new C10932g(interfaceC8534kM11030a), c0290m);
        this.f40185l = new C10928c();
    }

    /* JADX INFO: renamed from: r1 */
    public static C19137a m15551r1(SelectPlaylistFragment selectPlaylistFragment) {
        return new C19137a(selectPlaylistFragment.getActivity(), selectPlaylistFragment.metricsPageRenderEvent);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void dismissKeyboard() {
        isAdded();
        ActivityC9033t activity = getActivity();
        Objects.toString(activity != null ? activity.getCurrentFocus() : null);
        super.dismissKeyboard();
        if (isAdded()) {
            ActivityC9033t activity2 = getActivity();
            View currentFocus = activity2 != null ? activity2.getCurrentFocus() : null;
            SearchView.SearchAutoComplete searchAutoComplete = currentFocus instanceof SearchView.SearchAutoComplete ? (SearchView.SearchAutoComplete) currentFocus : null;
            if (searchAutoComplete != null) {
                searchAutoComplete.clearFocus();
            }
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        Bundle arguments;
        super.onCreate(bundle);
        m15552s1().setArgs(getArguments(), C3671p.m5694k(getContext()));
        Bundle arguments2 = getArguments();
        if (C19981l.m26521c(arguments2 != null ? Boolean.valueOf(arguments2.getBoolean("intent_key_is_adding_multiple_items_to_playlist", false)) : null, Boolean.TRUE) && (arguments = getArguments()) != null) {
            arguments.remove("intent_key_add_item_to_playlist");
        }
        int i10 = 0;
        this.f40181g = new C10962b2(this, i10);
        this.f40182h = new C10966c2(this, i10);
        this.f40183j = new C10970d2(this, i10);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C19981l.m26525g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        this.f40177c = (AbstractC22633s5) C8878g.m11715d(inflater, R.layout.fragment_select_playlist, viewGroup, false, C8878g.f31039b);
        ActivityC9033t activityC9033tRequireActivity = requireActivity();
        C19981l.m26524f(activityC9033tRequireActivity, "requireActivity(...)");
        SelectPlaylistViewModel selectPlaylistViewModelM15552s1 = m15552s1();
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        SelectPlaylistPageController selectPlaylistPageController = new SelectPlaylistPageController(activityC9033tRequireActivity, selectPlaylistViewModelM15552s1, viewLifecycleOwner, this);
        AbstractC22633s5 abstractC22633s5 = this.f40177c;
        if (abstractC22633s5 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        abstractC22633s5.f75130X.setController(selectPlaylistPageController);
        this.f40176b = selectPlaylistPageController;
        AbstractC22633s5 abstractC22633s6 = this.f40177c;
        if (abstractC22633s6 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        this.f40178d = abstractC22633s6.f75131Y.f75337Y;
        abstractC22633s6.f75130X.m13476i(this.f40185l);
        C13332c.m16938i(this, f40174x);
        AbstractC22633s5 abstractC22633s7 = this.f40177c;
        if (abstractC22633s7 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        View view = abstractC22633s7.f31017d;
        C19981l.m26524f(view, "getRoot(...)");
        return view;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroyView() {
        super.onDestroyView();
        C1976i c1976i = this.f40179e;
        if (c1976i != null && !c1976i.mo318e()) {
            C1976i c1976i2 = this.f40179e;
            if (c1976i2 != null) {
                EnumC1101b.m1809a(c1976i2);
            }
            this.f40179e = null;
        }
        AbstractC10525l abstractC10525l = this.f40184k;
        if (abstractC10525l != null) {
            abstractC10525l.release();
        }
        this.f40184k = null;
        this.f40180f = null;
        this.f40178d = null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) throws Throwable {
        DialogHostViewModel dialogHostViewModelM15256d1;
        C1976i c1976i;
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        C10962b2 c10962b2 = this.f40181g;
        if (c10962b2 != null) {
            SelectPlaylistViewModel.getRecentAndUserPlaylistFromLibrary$default(m15552s1(), null, 1, null);
            m15552s1().getSuggestedPlaylistResultLiveData().observe(getViewLifecycleOwner(), c10962b2);
        }
        C10966c2 c10966c2 = this.f40182h;
        if (c10966c2 != null) {
            m15552s1().getLibraryUserPlaylistResultLiveData().observe(getViewLifecycleOwner(), c10966c2);
        }
        C10970d2 c10970d2 = this.f40183j;
        if (c10970d2 != null) {
            m15552s1().getLibraryUserPlaylistWithAddToPlaylistItem().observe(getViewLifecycleOwner(), c10970d2);
        }
        m15552s1().getSearchResultsLiveData().observe(getViewLifecycleOwner(), new SelectPlaylistFragment$sam$androidx_lifecycle_Observer$0(new C0299W(this, 5)));
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, new C10927b(null), 3);
        CustomSearchView customSearchView = this.f40178d;
        if (customSearchView != null) {
            customSearchView.setContentDescription(getString(R.string.add_to_playlist_search_view_query_hint));
        }
        CustomSearchView customSearchView2 = this.f40178d;
        if (customSearchView2 != null) {
            customSearchView2.setQueryHint(getString(R.string.add_to_playlist_search_view_query_hint));
        }
        CustomSearchView customSearchView3 = this.f40178d;
        EditText editText = customSearchView3 != null ? (EditText) customSearchView3.findViewById(R.id.search_src_text) : null;
        if (editText != null) {
            editText.setTextDirection(2);
        }
        if (editText != null) {
            editText.setTextAlignment(2);
        }
        CustomSearchView customSearchView4 = this.f40178d;
        if (customSearchView4 != null) {
            customSearchView4.setOnQueryTextFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.apple.android.music.collection.mediaapi.fragment.e2
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z10) {
                    SelectPlaylistFragment selectPlaylistFragment = this.f40309a;
                    CustomSearchView customSearchView5 = selectPlaylistFragment.f40178d;
                    Objects.toString(customSearchView5 != null ? customSearchView5.getQuery() : null);
                    CustomSearchView customSearchView6 = selectPlaylistFragment.f40178d;
                    CharSequence query = customSearchView6 != null ? customSearchView6.getQuery() : null;
                    if (query == null || query.length() == 0) {
                        if (selectPlaylistFragment.getView() != null) {
                            SelectPlaylistViewModel.getRecentAndUserPlaylistFromLibrary$default(selectPlaylistFragment.m15552s1(), null, 1, null);
                            return;
                        }
                        CustomSearchView customSearchView7 = selectPlaylistFragment.f40178d;
                        if (customSearchView7 != null) {
                            customSearchView7.clearFocus();
                        }
                    }
                }
            });
        }
        C1976i c1976i2 = this.f40179e;
        if (c1976i2 != null && !c1976i2.mo318e() && (c1976i = this.f40179e) != null) {
            EnumC1101b.m1809a(c1976i);
        }
        AbstractC25923i<R> abstractC25923iM32281m = C14662f.m18874a(this.f40178d).m32282n().m32278i(C25431a.m31570a()).m32275e(250L, TimeUnit.MILLISECONDS).m32281m(new C10978f2(this));
        InterfaceC0875g interfaceC0875g = C10982g2.f40323a;
        abstractC25923iM32281m.getClass();
        this.f40179e = new C3336q(abstractC25923iM32281m, interfaceC0875g).m32279j(C1434a.f4451d, C1434a.f4452e);
        ComponentCallbacksC9028o parentFragment = getParentFragment();
        DialogHostFragment dialogHostFragment = parentFragment instanceof DialogHostFragment ? (DialogHostFragment) parentFragment : null;
        if (dialogHostFragment == null || (dialogHostViewModelM15256d1 = dialogHostFragment.m15256d1()) == null) {
            return;
        }
        dialogHostViewModelM15256d1.notifyPositiveOptionEnabled(false);
    }

    @Override // com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController.InterfaceC10743b
    /* JADX INFO: renamed from: s */
    public final void mo15408s(MediaEntity mediaEntity) {
        if (mediaEntity instanceof Playlist) {
            LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
            C19981l.m26523e(libraryAttributes, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
            if (((PlaylistLibraryAttributes) libraryAttributes).getIsFolder()) {
                CollectionItemView collectionItemView = ((Playlist) mediaEntity).toCollectionItemView(null);
                if (collectionItemView != null) {
                    CollectionItemView itemToAddToPlaylist = m15552s1().getItemToAddToPlaylist();
                    boolean isAddingMultipleItems = m15552s1().getIsAddingMultipleItems();
                    Bundle bundle = new Bundle();
                    bundle.putInt("intent_destination_id", R.id.action_select_playlist);
                    DialogHostFragmentKt.m15263f(this, bundle);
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
                    EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
                    EnumC13331b.m16921t(contextRequireContext, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SELECT, id2, null, null, actionDetail);
                    C3671p.m5699p(C0953M.m1666g(this), R.id.action_select_playlist, bundle, null, null, 12);
                    return;
                }
                return;
            }
        }
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, new C10926a(mediaEntity, null), 3);
    }

    /* JADX INFO: renamed from: s1 */
    public final SelectPlaylistViewModel m15552s1() {
        return (SelectPlaylistViewModel) this.f40175a.getValue();
    }

    @Override // com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController.InterfaceC10743b
    /* JADX INFO: renamed from: v */
    public final void mo15409v() {
        long parentPidForNewPlaylists = m15552s1().getParentPidForNewPlaylists();
        C1355a filterByEntity = m15552s1().getFilterByEntity();
        Bundle bundle = new Bundle();
        ExtensionsKt.m19305k(bundle, EnumC15594w0.NEW_PLAYLIST_WITH_TRACKS);
        bundle.putSerializable("intent_key_add_item_to_playlist", m15552s1().getItemToAddToPlaylist());
        bundle.putBoolean("intent_key_is_adding_multiple_items_to_playlist", m15552s1().getIsAddingMultipleItems());
        bundle.putLong("intent_key_new_playlist_parent_pid", parentPidForNewPlaylists);
        bundle.putBoolean("intent_key_library_downloaded_music", isDownloadedMusicMode());
        bundle.putBoolean("intent_key_add_item_to_playlist_in_mode", m15552s1().getIsLibraryContext());
        bundle.putInt("launchMode", 2);
        if (filterByEntity != null) {
            bundle.putParcelable("intent_key_filter_by_entity", filterByEntity);
        }
        C3671p.m5699p(C0953M.m1666g(this), bundle.getInt("intent_destination_id", R.id.destination_none), bundle, null, null, 12);
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10928c implements RecyclerView.InterfaceC9417r {
        public C10928c() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC9417r
        /* JADX INFO: renamed from: a */
        public final void mo13605a(RecyclerView recyclerView, MotionEvent e10) {
            C19981l.m26525g(e10, "e");
        }

        @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC9417r
        /* JADX INFO: renamed from: c */
        public final boolean mo13606c(RecyclerView rv, MotionEvent e10) {
            C19981l.m26525g(rv, "rv");
            C19981l.m26525g(e10, "e");
            SelectPlaylistFragment.this.dismissKeyboard();
            return false;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC9417r
        /* JADX INFO: renamed from: e */
        public final void mo13607e(boolean z10) {
        }
    }
}
