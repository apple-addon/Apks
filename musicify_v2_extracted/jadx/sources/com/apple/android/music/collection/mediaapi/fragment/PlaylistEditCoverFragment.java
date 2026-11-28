package com.apple.android.music.collection.mediaapi.fragment;

import F7.C1126e;
import J3.C1334e;
import K.C1565w;
import K.C1570y0;
import Nj.C1699g;
import Nj.InterfaceC1721r0;
import Qj.InterfaceC1833h;
import S.C2047a1;
import S.C2057e;
import S.C2058e0;
import S.C2062f1;
import S.C2076l;
import S.C2099x;
import S.C2103z;
import Sb.C2266q1;
import Sb.C2279s1;
import Sb.F5;
import Sb.Q4;
import Ta.C2393s;
import Ua.C2452c;
import V0.C2558y;
import X.C2677d;
import X.InterfaceC2687n;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.ActivityC2871t;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.extensions.DelegatingCollectionItemView;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.mediaservices.amskit.AMSException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p252m1.C5460n0;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p312p1.C5675o0;
import p312p1.InterfaceC5645a1;
import p446w0.C6510u5;
import p446w0.P3;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u000f²\u0006\u000e\u0010\u0006\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\u0007\u001a\u00020\u00058\nX\u008a\u0084\u0002²\u0006\f\u0010\t\u001a\u00020\b8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u000b\u001a\u00020\n8\n@\nX\u008a\u008e\u0002²\u0006\u0014\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\nX\u008a\u0084\u0002²\u0006\f\u0010\u0007\u001a\u00020\u00058\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;", "LYb/f;", "<init>", "()V", "d", "", AMSException.ErrorDescription, "title", "LV0/y;", "firstTrackColor", "", "saveClicked", "", "Ln7/a$a;", "coversData", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlaylistEditCoverFragment extends Yb.f {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final HashMap<String, String> f38841g = p042bi.H.r(new Pair(Event.PAGE_TYPE, "MetadataEditor"));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C2279s1 f38845d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p506z0.C0 f38842a = C4.f.h(Boolean.FALSE);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p020ai.t f38843b = p020ai.l.b(new Aa.f(this, 4));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f38844c = BR.horizontalMargin;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f38846e = "save_in_progress";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f38847f = "is_edit_fragment_present";

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.a<C2558y> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f38848a;

        public a(InterfaceC7000t0 interfaceC7000t0) {
            this.f38848a = interfaceC7000t0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p308oi.a
        public final C2558y invoke() {
            HashMap<String, String> map = PlaylistEditCoverFragment.f38841g;
            return new C2558y(((C2558y) this.f38848a.getValue()).f23313a);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<Boolean> f38849a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ PlaylistEditCoverFragment f38850b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f38851c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<String> f38852d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<Boolean> f38853e;

        public b(InterfaceC7000t0 interfaceC7000t0, PlaylistEditCoverFragment playlistEditCoverFragment, InterfaceC7000t0 interfaceC7000t1, InterfaceC7000t0 interfaceC7000t2, InterfaceC7000t0 interfaceC7000t3) {
            this.f38849a = interfaceC7000t0;
            this.f38850b = playlistEditCoverFragment;
            this.f38851c = interfaceC7000t1;
            this.f38852d = interfaceC7000t2;
            this.f38853e = interfaceC7000t3;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                InterfaceC5645a1 interfaceC5645a1 = (InterfaceC5645a1) interfaceC6988n2.y(C5675o0.f67973p);
                O0.i.a aVar = O0.i.a.f14365a;
                InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
                int iHashCode = Long.hashCode(interfaceC6988n2.m());
                p506z0.J0 j0Q = interfaceC6988n2.q();
                O0.i iVarC = O0.h.c(aVar, interfaceC6988n2);
                InterfaceC5563g.f66765I.getClass();
                o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
                if (interfaceC6988n2.k() == null) {
                    Nj.K.g();
                    throw null;
                }
                interfaceC6988n2.G();
                if (interfaceC6988n2.g()) {
                    interfaceC6988n2.H(aVar2);
                } else {
                    interfaceC6988n2.r();
                }
                p506z0.H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n2);
                p506z0.H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
                p506z0.H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                p506z0.H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
                p506z0.H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
                p506z0.T t9 = Ua.X.f22387a;
                Ua.X.c(((C2452c) interfaceC6988n2.y(t9)).f22420b, ((C2452c) interfaceC6988n2.y(t9)).f22421c, false, interfaceC6988n2, 0, 4);
                ArrayList arrayList = new ArrayList();
                PlaylistEditCoverFragment playlistEditCoverFragment = this.f38850b;
                InterfaceC7000t0 interfaceC7000t0 = this.f38851c;
                InterfaceC7000t0<Boolean> interfaceC7000t1 = this.f38849a;
                InterfaceC7000t0<String> interfaceC7000t2 = this.f38852d;
                arrayList.add(H0.i.c(1000108845, true, new C3324u0(interfaceC5645a1, playlistEditCoverFragment, interfaceC7000t0, interfaceC7000t1, interfaceC7000t2), interfaceC6988n2));
                O0.i iVarD = C2062f1.d(aVar, 1.0f);
                long j10 = C2558y.f23310h;
                P3.a(iVarD, H0.i.c(-54175909, true, new C3330w0(playlistEditCoverFragment, arrayList, interfaceC7000t2), interfaceC6988n2), null, null, null, 0, j10, j10, null, H0.i.c(1490253798, true, new C3333x0(playlistEditCoverFragment, interfaceC7000t2, this.f38853e, interfaceC7000t1), interfaceC6988n2), interfaceC6988n2, 819462198, 316);
                interfaceC6988n2.P(893975764);
                if (interfaceC7000t1.getValue().booleanValue()) {
                    Sb.E1.a(null, interfaceC6988n2, 0, 1);
                }
                interfaceC6988n2.J();
                interfaceC6988n2.u();
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final float f38854a = 14;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final float f38855b = 25;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final float f38856c = 40;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final float f38857d = 9;
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment$onCreateView$1", f = "PlaylistEditCoverFragment.kt", l = {BR.genre}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f38858a;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ PlaylistEditCoverFragment f38860a;

            public a(PlaylistEditCoverFragment playlistEditCoverFragment) {
                this.f38860a = playlistEditCoverFragment;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                MediaEntity mediaEntityK;
                CollectionItemView collectionItemView;
                if (((Boolean) obj).booleanValue()) {
                    HashMap<String, String> map = PlaylistEditCoverFragment.f38841g;
                    PlaylistEditCoverFragment playlistEditCoverFragment = this.f38860a;
                    PlaylistEditViewModel.populateCoversData$default(playlistEditCoverFragment.x1(), false, 1, null);
                    J9.a playlistEditSession = playlistEditCoverFragment.x1().getPlaylistEditSession();
                    if (playlistEditSession != null && (mediaEntityK = playlistEditSession.k(0)) != null && (collectionItemView = mediaEntityK.toCollectionItemView(null)) != null) {
                        DelegatingCollectionItemView delegatingCollectionItemView = new DelegatingCollectionItemView(collectionItemView);
                        com.apple.android.music.common.N.INSTANCE.w(delegatingCollectionItemView);
                        delegatingCollectionItemView.getLiveImageUrls().observe(playlistEditCoverFragment.getViewLifecycleOwner(), new PlaylistEditCoverFragment$sam$androidx_lifecycle_Observer$0(new Y9.h(collectionItemView, 1, playlistEditCoverFragment)));
                        delegatingCollectionItemView.notifyInitialImageUrl();
                    }
                }
                return Unit.f62964a;
            }
        }

        public e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlaylistEditCoverFragment.this.new e(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f38858a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                HashMap<String, String> map = PlaylistEditCoverFragment.f38841g;
                PlaylistEditCoverFragment playlistEditCoverFragment = PlaylistEditCoverFragment.this;
                Qj.x0<Boolean> data = playlistEditCoverFragment.x1().getData();
                a aVar2 = new a(playlistEditCoverFragment);
                this.f38858a = 1;
                if (data.collect(aVar2, this) == aVar) {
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

    public static final void w1(PlaylistEditCoverFragment playlistEditCoverFragment, String str, String str2, InterfaceC7000t0 interfaceC7000t0) {
        J9.a playlistEditSession;
        if (str != null && (playlistEditSession = playlistEditCoverFragment.x1().getPlaylistEditSession()) != null) {
            playlistEditSession.setPlaylistProperty(J6.f.a.PLAYLIST_ARTWORK_URL, str);
        }
        InterfaceC1721r0 interfaceC1721r0OnSavePlaylist = playlistEditCoverFragment.x1().onSavePlaylist(str2);
        interfaceC7000t0.setValue(Boolean.valueOf(interfaceC1721r0OnSavePlaylist.isActive()));
        interfaceC1721r0OnSavePlaylist.G(new R4.i(playlistEditCoverFragment, 4));
    }

    @Override // Yb.f
    public final void PageContent(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(749690295);
        interfaceC6988n.P(-1005124580);
        Object objA = interfaceC6988n.A();
        Object obj = InterfaceC6988n.a.f86081a;
        if (objA == obj) {
            objA = C4.f.h(Boolean.FALSE);
            interfaceC6988n.t(objA);
        }
        InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA;
        Object objC = A.b.c(interfaceC6988n, -1005122569);
        if (objC == obj) {
            String newDescription = x1().getNewDescription();
            if (newDescription == null) {
                newDescription = "";
            }
            objC = C4.f.h(newDescription);
            interfaceC6988n.t(objC);
        }
        InterfaceC7000t0 interfaceC7000t1 = (InterfaceC7000t0) objC;
        interfaceC6988n.J();
        InterfaceC7000t0 interfaceC7000t0C = C4.f.c(x1().getTitleToShow(), interfaceC6988n);
        InterfaceC7000t0 interfaceC7000t0C2 = C4.f.c(x1().getFirstTrackColor(), interfaceC6988n);
        Unit unit = Unit.f62964a;
        interfaceC6988n.P(-1005115174);
        Object objA2 = interfaceC6988n.A();
        if (objA2 == obj) {
            objA2 = new Sa.D(2);
            interfaceC6988n.t(objA2);
        }
        interfaceC6988n.J();
        p506z0.V.c(unit, (p308oi.l) objA2, interfaceC6988n);
        interfaceC6988n.P(-1005105896);
        Object objA3 = interfaceC6988n.A();
        if (objA3 == obj) {
            objA3 = this.f38842a;
            interfaceC6988n.t(objA3);
        }
        InterfaceC7000t0 interfaceC7000t2 = (InterfaceC7000t0) objA3;
        interfaceC6988n.J();
        interfaceC6988n.P(-1005103041);
        boolean zC = interfaceC6988n.C(this);
        Object objA4 = interfaceC6988n.A();
        if (zC || objA4 == obj) {
            objA4 = new F7.l(this, 4);
            interfaceC6988n.t(objA4);
        }
        p308oi.a aVar = (p308oi.a) objA4;
        interfaceC6988n.J();
        interfaceC6988n.P(-1005101011);
        boolean zO = interfaceC6988n.O(interfaceC7000t0C2);
        Object objA5 = interfaceC6988n.A();
        if (zO || objA5 == obj) {
            objA5 = new a(interfaceC7000t0C2);
            interfaceC6988n.t(objA5);
        }
        interfaceC6988n.J();
        Ua.X.b(aVar, (p308oi.a) objA5, H0.i.c(-633211759, true, new b(interfaceC7000t0, this, interfaceC7000t0C, interfaceC7000t1, interfaceC7000t2), interfaceC6988n), interfaceC6988n, BR.showDescription);
        interfaceC6988n.J();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageId() {
        return x1().getMetricsPageId();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageType() {
        return "MetadataEditor";
    }

    @Override // Yb.f
    public final boolean isDarkTheme(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(1059933132);
        interfaceC6988n.J();
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a
    public final boolean onBackPressed() {
        y1(null);
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f38845d = C2266q1.a(this, "temp_playlist_image_upload.png", getString(R.string.edit_user_playlist_actionbartitle), new K.n1(this, 3), null, null, 24);
    }

    @Override // Yb.f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.l.g(inflater, "inflater");
        C1699g.c(E.a.g(this), null, null, new e(null), 3);
        return super.onCreateView(inflater, viewGroup, bundle);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
        Window window;
        super.onDestroyView();
        ActivityC2871t activity = getActivity();
        if (activity == null || (window = activity.getWindow()) == null) {
            return;
        }
        window.setNavigationBarContrastEnforced(false);
        p468x2.T.a(window, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(Bundle outState) {
        boolean z10;
        kotlin.jvm.internal.l.g(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putBoolean(this.f38846e, ((Boolean) this.f38842a.getValue()).booleanValue());
        try {
            E1.M.g(this).f14735b.e(R.id.action_new_playlist);
            z10 = true;
        } catch (IllegalArgumentException unused) {
            z10 = false;
        }
        outState.putBoolean(this.f38847f, z10);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        Window window;
        int i10 = 3;
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        ActivityC2871t activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            p468x2.T.a(window, false);
            window.setNavigationBarContrastEnforced(true);
            J3.F f10 = new J3.F(3);
            WeakHashMap<View, p468x2.Q> weakHashMap = p468x2.E.f82782a;
            x2.E.d.m(view, f10);
        }
        x1().getStartEditSessionLiveData().observe(getViewLifecycleOwner(), new PlaylistEditCoverFragment$sam$androidx_lifecycle_Observer$0(new O4.D(this, i10)));
        x1().getEndEditSessionLiveData().observe(getViewLifecycleOwner(), new PlaylistEditCoverFragment$sam$androidx_lifecycle_Observer$0(new U5.N(this, 2)));
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewStateRestored(Bundle bundle) {
        super.onViewStateRestored(bundle);
        boolean z10 = false;
        if (bundle != null ? bundle.getBoolean(this.f38846e, false) : false) {
            Boolean boolValueOf = bundle != null ? Boolean.valueOf(bundle.getBoolean(this.f38847f, false)) : null;
            InterfaceC1721r0 playlistSaveJob = x1().getPlaylistSaveJob();
            if (playlistSaveJob != null && playlistSaveJob.isActive()) {
                z10 = true;
            }
            if (!z10) {
                y1(boolValueOf);
                return;
            }
            InterfaceC1721r0 playlistSaveJob2 = x1().getPlaylistSaveJob();
            if (playlistSaveJob2 != null) {
                playlistSaveJob2.G(new C3295k0(this, 0, boolValueOf));
            }
        }
    }

    public final void s1(final p277n7.a.C0776a c0776a, final int i10, final C2677d c2677d, final boolean z10, final p308oi.l lVar, InterfaceC6988n interfaceC6988n, final int i11) {
        int i12;
        PlaylistEditCoverFragment playlistEditCoverFragment;
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(458473933);
        if ((i11 & 6) == 0) {
            i12 = (c6994qI.C(c0776a) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c6994qI.e(i10) ? 32 : 16;
        }
        if ((i11 & BR.showDescription) == 0) {
            i12 |= c6994qI.O(c2677d) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= c6994qI.c(z10) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 24576) == 0) {
            i12 |= c6994qI.C(lVar) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i11) == 0) {
            playlistEditCoverFragment = this;
            i12 |= c6994qI.C(playlistEditCoverFragment) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        } else {
            playlistEditCoverFragment = this;
        }
        if ((i12 & 74899) == 74898 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                p506z0.S s10 = p506z0.V.f85954a;
                objA = I.B0.f(c6994qI.p(), c6994qI);
            }
            Nj.G g10 = (Nj.G) objA;
            String string = null;
            if (i10 == 0) {
                Context context = playlistEditCoverFragment.getContext();
                if (context != null) {
                    string = context.getString(R.string.accessibility_choose_custom_cover);
                }
            } else {
                Context context2 = playlistEditCoverFragment.getContext();
                if (context2 != null) {
                    string = context2.getString(R.string.accessibility_cover_page, Integer.valueOf(i10 + 1), Integer.valueOf(c2677d.o()));
                }
            }
            O0.i.a aVar = O0.i.a.f14365a;
            c6994qI.P(1775181662);
            boolean zO = c6994qI.O(string);
            Object objA2 = c6994qI.A();
            if (zO || objA2 == c0912a) {
                objA2 = new Sa.L(string, 3);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            c6994q = c6994qI;
            p446w0.T.a(p447w1.v.a(aVar, (p308oi.l) objA2), null, null, null, null, H0.i.c(-693396069, true, new C3307o0(playlistEditCoverFragment, i10, g10, c2677d, c0776a, z10, lVar), c6994qI), c6994q, 196608, 30);
        }
        p506z0.S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.android.music.collection.mediaapi.fragment.j0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj;
                    ((Integer) obj2).getClass();
                    HashMap<String, String> map = PlaylistEditCoverFragment.f38841g;
                    int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                    this.f39192a.s1(c0776a, i10, c2677d, z10, lVar, interfaceC6988n2, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:78:0x038d  */
    /* JADX WARN: Code duplicated, block: B:80:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void t1(final String description, final p308oi.l onCoverSelected, final p308oi.l onCoverSaved, final p308oi.l onSetDescription, final boolean z10, InterfaceC6988n interfaceC6988n, final int i10) {
        p506z0.S0 s0A0;
        kotlin.jvm.internal.l.g(description, "description");
        kotlin.jvm.internal.l.g(onCoverSelected, "onCoverSelected");
        kotlin.jvm.internal.l.g(onCoverSaved, "onCoverSaved");
        kotlin.jvm.internal.l.g(onSetDescription, "onSetDescription");
        C6994q c6994qI = interfaceC6988n.i(-712542073);
        int i11 = i10 | (c6994qI.O(description) ? 32 : 16) | (c6994qI.C(onCoverSelected) ? 256 : 128) | (c6994qI.C(onCoverSaved) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.c(z10) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6994qI.C(this) ? 1048576 : 524288);
        if ((599187 & i11) != 599186 || !c6994qI.j()) {
            if (((Boolean) C4.f.c(x1().getData(), c6994qI).getValue()).booleanValue()) {
                float fV = ExtensionsKt.v(c6994qI, (int) (((p312p1.r1) c6994qI.y(C5675o0.f67977t)).a() >> 32));
                O1.c cVar = (O1.c) c6994qI.y(C5675o0.f67966h);
                p506z0.E1 e10 = Rb.n.f17008c;
                float f10 = ((p036bc.l) c6994qI.y(e10)).f35822g;
                kotlin.jvm.internal.C c10 = new kotlin.jvm.internal.C();
                float f11 = this.f38844c;
                c10.f62966a = (fV - f11) / 2;
                InterfaceC7000t0 interfaceC7000t0C = C4.f.c(x1().getArtworkCovers(), c6994qI);
                int currentCoverIndex = x1().getCurrentCoverIndex();
                c6994qI.P(1708965611);
                boolean zO = c6994qI.O(interfaceC7000t0C);
                Object objA = c6994qI.A();
                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                if (zO || objA == c0912a) {
                    objA = new I.A0(interfaceC7000t0C, 6);
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                C2677d c2677dB = X.X.b((p308oi.a) objA, currentCoverIndex, c6994qI, 0);
                Long lValueOf = Long.valueOf(x1().getPid());
                c6994qI.P(1708968401);
                boolean zC = c6994qI.C(this);
                Object objA2 = c6994qI.A();
                if (zC || objA2 == c0912a) {
                    objA2 = new C1126e(this, 3);
                    c6994qI.t(objA2);
                }
                c6994qI.Y(false);
                p506z0.V.c(lValueOf, (p308oi.l) objA2, c6994qI);
                c6994qI.P(1708973991);
                boolean zO2 = c6994qI.O(c2677dB) | ((i11 & 896) == 256);
                Object objA3 = c6994qI.A();
                if (zO2 || objA3 == c0912a) {
                    objA3 = new C3310p0(c2677dB, onCoverSelected, null);
                    c6994qI.t(objA3);
                }
                c6994qI.Y(false);
                p506z0.V.g(c2677dB, (p308oi.p) objA3, c6994qI);
                O0.i.a aVar = O0.i.a.f14365a;
                O0.e.a aVar2 = O0.c.a.f14351n;
                O0.i iVarE = C2062f1.e(new C2058e0(aVar2), 1.0f);
                c6994qI.P(1708985642);
                Object objA4 = c6994qI.A();
                if (objA4 == c0912a) {
                    objA4 = new C1570y0(3);
                    c6994qI.t(objA4);
                }
                c6994qI.Y(false);
                X.A.a(c2677dB, C5460n0.a(p447w1.v.b(iVarE, false, (p308oi.l) objA4), new C3274d0(0, c10, cVar, this)), S.O0.a(c10.f62966a, 2), new InterfaceC2687n.a(f11), 1, f10, null, null, false, null, null, null, null, H0.i.c(-706050909, true, new C3313q0(this, c2677dB, z10, currentCoverIndex, onCoverSaved, interfaceC7000t0C), c6994qI), c6994qI, 24576, 16320);
                c6994qI = c6994qI;
                O0.i iVarJ = S.O0.j(aVar, ((p036bc.l) c6994qI.y(e10)).f35822g, 0.0f, ((p036bc.l) c6994qI.y(e10)).f35822g, 0.0f, 10);
                c6994qI.P(1709036214);
                O0.i iVarE2 = !((p036bc.l) c6994qI.y(e10)).f35837x ? C2062f1.e(aVar, 1.0f) : C2062f1.s(aVar, ((p036bc.l) c6994qI.y(e10)).f35832r).d1(new C2058e0(aVar2));
                c6994qI.Y(false);
                O0.i iVarD1 = iVarJ.d1(iVarE2);
                u1(c2677dB, c6994qI, (i11 >> 15) & 112);
                InterfaceC7000t0 interfaceC7000t0C2 = C4.f.c(x1().getTitleToShow(), c6994qI);
                c6994qI.P(1709062170);
                if (x1().getIsEditMetaDataOnly()) {
                    O0.i iVarJ2 = S.O0.j(C2062f1.v(C2062f1.x(aVar, 2), O0.c.a.f14349k, 2).d1(new C2058e0(aVar2)), f10, 0.0f, f10, 6, 2);
                    c6994qI.P(1709075273);
                    boolean zC2 = c6994qI.C(this);
                    Object objA5 = c6994qI.A();
                    if (zC2 || objA5 == c0912a) {
                        objA5 = new C9.k(this, 7);
                        c6994qI.t(objA5);
                    }
                    c6994qI.Y(false);
                    O0.i iVarB = p447w1.v.b(iVarJ2, false, (p308oi.l) objA5);
                    String str = (String) interfaceC7000t0C2.getValue();
                    p507z1.X xD = ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35698a.d(c6994qI);
                    C6510u5 c6510u5B = Xb.m.b(c6994qI);
                    C6510u5 c6510u5A = c6510u5B.a(((-1025) & 1) != 0 ? c6510u5B.f79836a : C2558y.b(((p036bc.a) c6994qI.y(Rb.n.f17009d)).l, 0.7f), c6510u5B.f79837b, c6510u5B.f79838c, c6510u5B.f79839d, c6510u5B.f79840e, c6510u5B.f79841f, c6510u5B.f79842g, c6510u5B.f79843h, c6510u5B.f79844i, c6510u5B.f79845j, ((-1025) & 1024) != 0 ? c6510u5B.f79846k : null, c6510u5B.l, c6510u5B.f79847m, c6510u5B.f79848n, c6510u5B.f79849o, c6510u5B.f79850p, c6510u5B.f79851q, c6510u5B.f79852r, c6510u5B.f79853s, c6510u5B.f79854t, c6510u5B.f79855u, c6510u5B.f79856v, c6510u5B.w, c6510u5B.f79857x, c6510u5B.f79858y, c6510u5B.f79859z, c6510u5B.f79819A, c6510u5B.f79820B, c6510u5B.f79821C, c6510u5B.f79822D, c6510u5B.f79823E, c6510u5B.f79824F, c6510u5B.f79825G, c6510u5B.f79826H, c6510u5B.f79827I, c6510u5B.f79828J, c6510u5B.f79829K, c6510u5B.f79830L, c6510u5B.f79831M, c6510u5B.f79832N, c6510u5B.f79833O, c6510u5B.f79834P, c6510u5B.f79835Q);
                    c6994qI.P(1709081352);
                    boolean zC3 = c6994qI.C(this);
                    Object objA6 = c6994qI.A();
                    if (zC3 || objA6 == c0912a) {
                        objA6 = new Sb.K1(this, 3);
                        c6994qI.t(objA6);
                    }
                    c6994qI.Y(false);
                    Xb.m.a(iVarB, str, (p308oi.l) objA6, xD, 0, null, H.f38733a, false, false, false, 0, 0, null, null, c6510u5A, c6994qI, 1572864, 0, 16304);
                    c6994qI = c6994qI;
                }
                c6994qI.Y(false);
                v1(iVarD1, description, onSetDescription, c6994qI, (i11 & 112) | BR.showDescription | ((i11 >> 9) & 7168));
                if (!x1().getHidePublicSwitch()) {
                    Context context = getContext();
                    String string = context != null ? context.getString(R.string.playlist_public_label) : null;
                    boolean zBooleanValue = x1().getPlaylistPublicSwitchState().getValue().booleanValue();
                    c6994qI.P(1709110158);
                    boolean zC4 = c6994qI.C(this);
                    Object objA7 = c6994qI.A();
                    if (zC4 || objA7 == c0912a) {
                        objA7 = new F5(this, 5);
                        c6994qI.t(objA7);
                    }
                    c6994qI.Y(false);
                    Q4.a(iVarD1, string, zBooleanValue, (p308oi.l) objA7, c6994qI, 0);
                }
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p(description, onCoverSelected, onCoverSaved, onSetDescription, z10, i10) { // from class: com.apple.android.music.collection.mediaapi.fragment.e0

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ String f39125b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ p308oi.l f39126c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ p308oi.l f39127d;

                    /* JADX INFO: renamed from: e, reason: collision with root package name */
                    public final /* synthetic */ p308oi.l f39128e;

                    /* JADX INFO: renamed from: f, reason: collision with root package name */
                    public final /* synthetic */ boolean f39129f;

                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj;
                        ((Integer) obj2).getClass();
                        HashMap<String, String> map = PlaylistEditCoverFragment.f38841g;
                        int iM = com.apple.android.music.library3.librarypin.o.m(24583);
                        this.f39124a.t1(this.f39125b, this.f39126c, this.f39127d, this.f39128e, this.f39129f, interfaceC6988n2, iM);
                        return Unit.f62964a;
                    }
                };
            }
        }
        c6994qI.I();
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(description, onCoverSelected, onCoverSaved, onSetDescription, z10, i10) { // from class: com.apple.android.music.collection.mediaapi.fragment.e0

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f39125b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ p308oi.l f39126c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ p308oi.l f39127d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ p308oi.l f39128e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ boolean f39129f;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj;
                    ((Integer) obj2).getClass();
                    HashMap<String, String> map = PlaylistEditCoverFragment.f38841g;
                    int iM = com.apple.android.music.library3.librarypin.o.m(24583);
                    this.f39124a.t1(this.f39125b, this.f39126c, this.f39127d, this.f39128e, this.f39129f, interfaceC6988n2, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00dc  */
    public final void u1(final C2677d c2677d, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        String string;
        long jB;
        Nj.G g10;
        C6994q c6994qI = interfaceC6988n.i(1287955151);
        int i12 = 4;
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(c2677d) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(this) ? 32 : 16;
        }
        int i13 = i11;
        if ((i13 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                p506z0.S s10 = p506z0.V.f85954a;
                objA = I.B0.f(c6994qI.p(), c6994qI);
            }
            Nj.G g11 = (Nj.G) objA;
            O0.i.a aVar = O0.i.a.f14365a;
            O0.i iVarJ = S.O0.j(C2062f1.e(C2062f1.v(aVar, null, 3), 1.0f), 0.0f, d.f38855b, 0.0f, d.f38856c, 5);
            C2047a1 c2047a1A = S.Y0.a(C2057e.f18735e, O0.c.a.f14348j, c6994qI, 6);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarJ, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            p506z0.H1.c(c2047a1A, InterfaceC5563g.a.f66771f, c6994qI);
            p506z0.H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            p506z0.H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            c6994qI.P(567273776);
            int iO = c2677d.o();
            int i14 = 0;
            while (i14 < iO) {
                if (i14 == 0) {
                    Context context = getContext();
                    if (context != null) {
                        string = context.getString(R.string.accessibility_choose_custom_cover);
                    } else {
                        string = null;
                    }
                } else {
                    Context context2 = getContext();
                    if (context2 != null) {
                        string = context2.getString(R.string.accessibility_cover_page, Integer.valueOf(i14 + 1), Integer.valueOf(c2677d.o()));
                    } else {
                        string = null;
                    }
                }
                S.r1 r1Var = new S.r1();
                c6994qI.P(-57130293);
                boolean zO = c6994qI.O(string);
                Object objA2 = c6994qI.A();
                if (zO || objA2 == c0912a) {
                    objA2 = new C3280f0(string, 0);
                    c6994qI.t(objA2);
                }
                c6994qI.Y(false);
                O0.i iVarA = p447w1.v.a(r1Var, (p308oi.l) objA2);
                c6994qI.P(-57124228);
                boolean zC = c6994qI.C(g11) | ((i13 & 14) == i12) | c6994qI.e(i14);
                Object objA3 = c6994qI.A();
                if (zC || objA3 == c0912a) {
                    objA3 = new Zb.k(i14, g11, c2677d);
                    c6994qI.t(objA3);
                }
                c6994qI.Y(false);
                O0.i iVarC2 = K.U.c(iVarA, false, null, null, (p308oi.a) objA3, 15);
                if (((Number) c2677d.f25251u.getValue()).intValue() == i14) {
                    c6994qI.P(-57114951);
                    jB = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).l;
                } else {
                    c6994qI.P(-57113074);
                    jB = C2558y.b(((p036bc.a) c6994qI.y(Rb.n.f17009d)).l, 0.2f);
                }
                c6994qI.Y(false);
                if (i14 == 0) {
                    c6994qI.P(-1770396141);
                    g10 = g11;
                    p446w0.R1.b(p411u1.c.a(R.drawable.playlistcollaboration_camera_pagecontrol, c6994qI, 6), null, C2062f1.n(iVarC2, d.f38854a), jB, c6994qI, 56, 0);
                    c6994qI.Y(false);
                } else {
                    g10 = g11;
                    c6994qI.P(-1770042617);
                    C2076l.a(C1565w.b(Kf.f.f(C2062f1.n(iVarC2, d.f38857d), p003a0.h.f28635a), jB, V0.a0.f23213a), c6994qI, 0);
                    c6994qI.Y(false);
                }
                E1.M.c(C2062f1.n(aVar, 10), c6994qI);
                i14++;
                aVar = aVar;
                c0912a = c0912a;
                g11 = g10;
                i12 = 4;
            }
            c6994qI.Y(false);
            c6994qI.Y(true);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.android.music.collection.mediaapi.fragment.g0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    HashMap<String, String> map = PlaylistEditCoverFragment.f38841g;
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    this.f39142a.u1(c2677d, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public final void v1(final O0.i iVar, final String str, final p308oi.l<? super String, Unit> lVar, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(-1438448046);
        int i11 = (c6994qI.O(iVar) ? 4 : 2) | i10 | (c6994qI.O(str) ? 32 : 16);
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(lVar) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.C(this) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        int i12 = i11;
        if ((i12 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
        } else {
            Context context = (Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b);
            String strA = C1334e.a(context.getString(R.string.ploptions_description), " ", str);
            O0.i.a aVar = O0.i.a.f14365a;
            c6994qI.P(-304865801);
            boolean zO = c6994qI.O(strA);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zO || objA == c0912a) {
                objA = new U5.I(strA, 1);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            O0.i iVarB = p447w1.v.b(aVar, true, (p308oi.l) objA);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarB, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            p506z0.H1.c(c2103zA, InterfaceC5563g.a.f66771f, c6994qI);
            p506z0.H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            p506z0.H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            String string = context.getString(R.string.ploptions_description);
            kotlin.jvm.internal.l.f(string, "getString(...)");
            p506z0.E1 e10 = Rb.n.f17008c;
            O0.i iVarF = C2062f1.f(S.O0.j(iVar, 0.0f, ((p036bc.l) c6994qI.y(e10)).f35822g, 0.0f, 0.0f, 13), ((p036bc.l) c6994qI.y(e10)).f35828n);
            c6994qI.P(50641627);
            Object objA2 = c6994qI.A();
            if (objA2 == c0912a) {
                objA2 = new K.Z0(1);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            O0.i iVarV = C2062f1.v(p447w1.v.a(iVarF, (p308oi.l) objA2), O0.c.a.f14349k, 2);
            p506z0.E1 e11 = Rb.n.f17009d;
            long j10 = ((p036bc.a) c6994qI.y(e11)).f35615B;
            p506z0.E1 e12 = Rb.n.f17010e;
            S5.b(string, iVarV, j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994qI.y(e12)).f35717u.d(c6994qI), c6994qI, 0, 0, 131064);
            c6994qI = c6994qI;
            c6994qI.P(50652763);
            Object objA3 = c6994qI.A();
            if (objA3 == c0912a) {
                objA3 = new C3286h0(0);
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            O0.i iVarF2 = C2062f1.f(p447w1.v.a(iVar, (p308oi.l) objA3), ((p036bc.l) c6994qI.y(e10)).f35828n);
            boolean z10 = !x1().getIsCollaboratedPlaylist() || x1().isPlaylistHost();
            p507z1.X xD = ((p036bc.g) c6994qI.y(e12)).f35716t.d(c6994qI);
            C6510u5 c6510u5B = Xb.m.b(c6994qI);
            C6510u5 c6510u5A = c6510u5B.a(((-1025) & 1) != 0 ? c6510u5B.f79836a : ((p036bc.a) c6994qI.y(e11)).l, c6510u5B.f79837b, c6510u5B.f79838c, c6510u5B.f79839d, c6510u5B.f79840e, c6510u5B.f79841f, c6510u5B.f79842g, c6510u5B.f79843h, c6510u5B.f79844i, c6510u5B.f79845j, ((-1025) & 1024) != 0 ? c6510u5B.f79846k : null, c6510u5B.l, c6510u5B.f79847m, c6510u5B.f79848n, c6510u5B.f79849o, c6510u5B.f79850p, c6510u5B.f79851q, c6510u5B.f79852r, c6510u5B.f79853s, c6510u5B.f79854t, c6510u5B.f79855u, c6510u5B.f79856v, c6510u5B.w, c6510u5B.f79857x, c6510u5B.f79858y, c6510u5B.f79859z, c6510u5B.f79819A, c6510u5B.f79820B, c6510u5B.f79821C, c6510u5B.f79822D, c6510u5B.f79823E, c6510u5B.f79824F, c6510u5B.f79825G, c6510u5B.f79826H, c6510u5B.f79827I, c6510u5B.f79828J, c6510u5B.f79829K, c6510u5B.f79830L, c6510u5B.f79831M, c6510u5B.f79832N, c6510u5B.f79833O, c6510u5B.f79834P, c6510u5B.f79835Q);
            c6994qI.P(50661129);
            boolean z11 = (i12 & 896) == 256;
            Object objA4 = c6994qI.A();
            if (z11 || objA4 == c0912a) {
                objA4 = new F7.r(lVar, 5);
                c6994qI.t(objA4);
            }
            c6994qI.Y(false);
            Xb.m.a(iVarF2, str, (p308oi.l) objA4, xD, 0, null, H.f38734b, z10, false, false, 0, 0, null, null, c6510u5A, c6994qI, (i12 & 112) | 1572864, 0, 16176);
            c6994qI.Y(true);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.android.music.collection.mediaapi.fragment.i0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj;
                    ((Integer) obj2).getClass();
                    HashMap<String, String> map = PlaylistEditCoverFragment.f38841g;
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    this.f39160a.v1(iVar, str, lVar, interfaceC6988n2, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public final PlaylistEditViewModel x1() {
        return (PlaylistEditViewModel) this.f38843b.getValue();
    }

    public final void y1(Boolean bool) {
        boolean zBooleanValue;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            try {
                E1.M.g(this).f14735b.e(R.id.action_new_playlist);
                zBooleanValue = true;
            } catch (IllegalArgumentException unused) {
                zBooleanValue = false;
            }
        }
        if (!zBooleanValue) {
            x1().endSession();
        }
        int integer = getResources().getInteger(R.integer.slide_animation_duration);
        C2393s.f21386a.getClass();
        C2393s.g(E.a.g(this), integer);
        finish();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p506z0.Q {
        @Override // p506z0.Q
        public final void dispose() {
        }
    }
}
