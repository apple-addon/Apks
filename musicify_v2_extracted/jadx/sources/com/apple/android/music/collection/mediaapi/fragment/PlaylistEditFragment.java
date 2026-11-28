package com.apple.android.music.collection.mediaapi.fragment;

import F7.C1131j;
import F7.C1132k;
import I.C1251m;
import K.C1523a0;
import K.C1565w;
import Nj.C1699g;
import O4.C1808s;
import O4.C1812w;
import Qj.InterfaceC1833h;
import S.C2062f1;
import S.C2064g0;
import S.C2076l;
import Sb.C2314x1;
import Sb.F5;
import T0.InterfaceC2347o;
import Ta.C2385j;
import Ta.C2387l;
import Ta.C2388m;
import Ta.C2389n;
import Ta.C2391p;
import Ta.C2392q;
import Ta.C2393s;
import V0.C2548n;
import V0.C2558y;
import X.C2680g;
import android.annotation.SuppressLint;
import android.content.res.Configuration;
import android.graphics.Shader;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.lifecycle.InterfaceC2919q;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import com.apple.android.music.common.EnumC3570z;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.FcKind;
import com.apple.android.music.navigation.deeplink.C3833b;
import com.apple.android.music.playback.BR;
import com.apple.android.music.ui.modal.C4091c0;
import com.apple.android.music.ui.modal.C4095e0;
import com.apple.android.music.ui.modal.C4101h0;
import com.apple.android.music.ui.modal.C4107k0;
import com.apple.android.music.ui.modal.C4109l0;
import com.apple.android.music.ui.modal.C4111m0;
import com.apple.android.music.ui.modal.C4113n0;
import com.apple.android.music.ui.modal.C4115o0;
import com.apple.android.music.ui.modal.C4117p0;
import com.apple.android.music.ui.modal.C4134y0;
import com.apple.android.music.ui.modal.C4135z;
import com.apple.android.music.ui.modal.EnumC4126u0;
import com.apple.android.music.utils.EnumC4181w0;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p033b9.C3089c;
import p033b9.C3095i;
import p033b9.C3096j;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5453k;
import p291o1.InterfaceC5563g;
import p312p1.C5675o0;
import p312p1.InterfaceC5645a1;
import p506z0.C6963d0;
import p506z0.C6994q;
import p506z0.C7001u;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC6996r0;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006%²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\f\u0010\u0007\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\b\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\u000e\u0010\t\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u000b\u001a\u0004\u0018\u00010\n8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\f\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u000e\u001a\u00020\r8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\u0010\u001a\u00020\u000f8\nX\u008a\u0084\u0002²\u0006\f\u0010\u0012\u001a\u00020\u00118\nX\u008a\u0084\u0002²\u0006\f\u0010\u0014\u001a\u00020\u00138\nX\u008a\u0084\u0002²\u0006\f\u0010\u0015\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\u0017\u001a\u00020\u00168\nX\u008a\u0084\u0002²\u0006\f\u0010\u0018\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\f\u0010\u0019\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u001a\u001a\u00020\u00168\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001b\u001a\u0004\u0018\u00010\u00068\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u001c\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u001a\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u001d8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001b\u001a\u0004\u0018\u00010\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\u0012\u001a\u00020\u00118\nX\u008a\u0084\u0002²\u0006\f\u0010\u001f\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\u000e\u0010!\u001a\u0004\u0018\u00010 8\nX\u008a\u0084\u0002²\u0006\f\u0010\"\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\f\u0010#\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\f\u0010$\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;", "LYb/f;", "<init>", "()V", "", "isKeyboardOpen", "", "title", "dataLoaded", "showSavingLoader", "Lcom/apple/android/medialibrary/playlist/events/b;", "errorEvent", "selectMode", "Lq7/l;", "tracksMultiSelectMode", "LTa/n0;", "shaderState", "Lcom/apple/android/music/collection/mediaapi/viewmodel/j;", "editPlaylistState", "LV0/y;", "firstTrackColor", "refreshPlaylist", "", "numOfItemsInSession", "hideUndoRedoButtons", "hideAllToolbarButtons", "showLongPressMenuForPosition", "rationale", "backPressed", "Lkotlin/Pair;", "trackMovementIndexes", "isMotionEnabled", "LK6/b;", "safetyMessage", "hasRationale", "hasSafetyMessage", "hasHeader", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlaylistEditFragment extends Yb.f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final HashMap<String, String> f38861e = p042bi.H.r(new Pair(Event.PAGE_TYPE, "Picker"), new Pair(Event.PAGE_DISPLAY_TYPE, "cardView"));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final HashMap<String, String> f38862f = p042bi.H.r(new Pair(Event.PAGE_TYPE, "ContentEditor"));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.d0 f38863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.d0 f38864b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Integer f38865c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f38866d;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$PlaylistEditView$1$1", f = "PlaylistEditFragment.kt", l = {BR.totalTimeFormatted}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f38867a;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ PlaylistEditFragment f38869a;

            public a(PlaylistEditFragment playlistEditFragment) {
                this.f38869a = playlistEditFragment;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                com.apple.android.music.collection.mediaapi.viewmodel.t tVar = (com.apple.android.music.collection.mediaapi.viewmodel.t) obj;
                if (tVar != null) {
                    HashMap<String, String> map = PlaylistEditFragment.f38861e;
                    PlaylistEditFragment playlistEditFragment = this.f38869a;
                    playlistEditFragment.getClass();
                    int i10 = j.f38904b[tVar.f39644b.ordinal()];
                    if (i10 != 1) {
                        HashMap<String, String> map2 = PlaylistEditFragment.f38861e;
                        if (i10 == 2) {
                            PlaylistEditFragment.C1(playlistEditFragment, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.ADD, null, "add10Songs", null, map2, BR.isLive);
                        } else if (i10 == 3) {
                            PlaylistEditFragment.C1(playlistEditFragment, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.REFRESH, null, "refreshAllSongs", null, map2, BR.isLive);
                        } else if (i10 == 4) {
                            PlaylistEditFragment.C1(playlistEditFragment, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SELECT, null, "smartReorder", null, map2, BR.isLive);
                        } else if (i10 == 5) {
                            PlaylistEditFragment.C1(playlistEditFragment, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SELECT, null, "generateTitle", null, map2, BR.isLive);
                        }
                    } else {
                        Integer num = tVar.f39645c;
                        if (num != null) {
                            PlaylistEditFragment.C1(playlistEditFragment, ClickEvent.ClickTargetType.suggestion, ClickEvent.ClickActionType.SELECT, "", num.toString(), null, null, FcKind.MULTIPLY_RADIO_LIST);
                        } else {
                            PlaylistEditFragment.C1(playlistEditFragment, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SUBMIT, "searchSheet", "go", null, null, FcKind.MULTIPLY_RADIO_LIST);
                        }
                    }
                }
                return Unit.f62964a;
            }
        }

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlaylistEditFragment.this.new b(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f38867a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                HashMap<String, String> map = PlaylistEditFragment.f38861e;
                PlaylistEditFragment playlistEditFragment = PlaylistEditFragment.this;
                Qj.x0<com.apple.android.music.collection.mediaapi.viewmodel.t> queryEventForMetrics = playlistEditFragment.A1().getQueryEventForMetrics();
                a aVar2 = new a(playlistEditFragment);
                this.f38867a = 1;
                if (queryEventForMetrics.collect(aVar2, this) == aVar) {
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

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$PlaylistEditView$2$1", f = "PlaylistEditFragment.kt", l = {BR.useKnockout}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f38870a;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ PlaylistEditFragment f38872a;

            public a(PlaylistEditFragment playlistEditFragment) {
                this.f38872a = playlistEditFragment;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                MediaEntity mediaEntity = (MediaEntity) obj;
                if (mediaEntity == null) {
                    ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.REFRESH;
                    PlaylistEditFragment.C1(this.f38872a, ClickEvent.ClickTargetType.button, clickActionType, null, "refreshSuggestedSongs", null, null, 492);
                } else {
                    ClickEvent.ClickActionType clickActionType2 = ClickEvent.ClickActionType.ADD;
                    String id2 = mediaEntity.getId();
                    ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.shelfItem;
                    HashMap<String, String> map = PlaylistEditFragment.f38861e;
                    this.f38872a.getClass();
                    PlaylistEditFragment.C1(this.f38872a, clickTargetType, clickActionType2, null, id2, PlaylistEditFragment.z1(mediaEntity, clickTargetType, "SuggestedSongs"), null, BR.rtlMirror);
                }
                return Unit.f62964a;
            }
        }

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlaylistEditFragment.this.new c(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f38870a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                HashMap<String, String> map = PlaylistEditFragment.f38861e;
                PlaylistEditFragment playlistEditFragment = PlaylistEditFragment.this;
                Qj.n0<MediaEntity> suggestedSongsMetrics = playlistEditFragment.A1().getSuggestedSongsMetrics();
                a aVar2 = new a(playlistEditFragment);
                this.f38870a = 1;
                if (suggestedSongsMetrics.collect(aVar2, this) == aVar) {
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

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p308oi.a<C2558y> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f38873a;

        public d(InterfaceC7000t0 interfaceC7000t0) {
            this.f38873a = interfaceC7000t0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p308oi.a
        public final C2558y invoke() {
            HashMap<String, String> map = PlaylistEditFragment.f38861e;
            return new C2558y(((C2558y) this.f38873a.getValue()).f23313a);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<p337q7.l> f38874H;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public final /* synthetic */ int f38875L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public final /* synthetic */ InterfaceC6996r0 f38876M;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        public final /* synthetic */ Nj.G f38877Q;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<Boolean> f38878T;

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<Boolean> f38879U;

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f38880V;

        /* JADX INFO: renamed from: W, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<Boolean> f38881W;

        /* JADX INFO: renamed from: X, reason: collision with root package name */
        public final /* synthetic */ int f38882X;

        /* JADX INFO: renamed from: Y, reason: collision with root package name */
        public final /* synthetic */ int f38883Y;

        /* JADX INFO: renamed from: Z, reason: collision with root package name */
        public final /* synthetic */ float f38884Z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f38885a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ PlaylistEditFragment f38886b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.ui.modal.Y0 f38887c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ InterfaceC6996r0 f38888d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ C2392q f38889e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ Ta.r f38890f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ C2389n f38891g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ C2388m f38892h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ float f38893j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ InterfaceC5645a1 f38894k;
        public final /* synthetic */ InterfaceC2347o l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final /* synthetic */ boolean f38895x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<Boolean> f38896y;

        public e(Object obj, PlaylistEditFragment playlistEditFragment, com.apple.android.music.ui.modal.Y0 y10, InterfaceC6996r0 interfaceC6996r0, C2392q c2392q, Ta.r rVar, C2389n c2389n, C2388m c2388m, float f10, InterfaceC5645a1 interfaceC5645a1, InterfaceC2347o interfaceC2347o, boolean z10, InterfaceC7000t0 interfaceC7000t0, InterfaceC7000t0 interfaceC7000t1, int i10, InterfaceC6996r0 interfaceC6996r1, Nj.G g10, InterfaceC7000t0 interfaceC7000t2, InterfaceC7000t0 interfaceC7000t3, InterfaceC7000t0 interfaceC7000t4, InterfaceC7000t0 interfaceC7000t5, int i11, int i12, float f11) {
            this.f38885a = obj;
            this.f38886b = playlistEditFragment;
            this.f38887c = y10;
            this.f38888d = interfaceC6996r0;
            this.f38889e = c2392q;
            this.f38890f = rVar;
            this.f38891g = c2389n;
            this.f38892h = c2388m;
            this.f38893j = f10;
            this.f38894k = interfaceC5645a1;
            this.l = interfaceC2347o;
            this.f38895x = z10;
            this.f38896y = interfaceC7000t0;
            this.f38874H = interfaceC7000t1;
            this.f38875L = i10;
            this.f38876M = interfaceC6996r1;
            this.f38877Q = g10;
            this.f38878T = interfaceC7000t2;
            this.f38879U = interfaceC7000t3;
            this.f38880V = interfaceC7000t4;
            this.f38881W = interfaceC7000t5;
            this.f38882X = i11;
            this.f38883Y = i12;
            this.f38884Z = f11;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                p506z0.P0 p0B = Ta.T.f21236a.b(new Ta.m0());
                p506z0.T t9 = p393t3.a.f75870a;
                p506z0.F.b(new p506z0.P0[]{p0B, p393t3.a.f75870a.b((androidx.lifecycle.g0) this.f38885a)}, H0.i.c(1583811006, true, new C3290i1(this.f38886b, this.f38887c, this.f38888d, this.f38889e, this.f38890f, this.f38891g, this.f38892h, this.f38893j, this.f38894k, this.l, this.f38895x, this.f38896y, this.f38874H, this.f38875L, this.f38876M, this.f38877Q, this.f38878T, this.f38879U, this.f38880V, this.f38881W, this.f38882X, this.f38883Y, this.f38884Z), interfaceC6988n2), interfaceC6988n2, 56);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p506z0.D1<Boolean> f38897a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f38898b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p506z0.D1<Boolean> f38899c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f38900d;

        public h(p506z0.D1 d10, InterfaceC7000t0 interfaceC7000t0, p506z0.D1 d11, InterfaceC7000t0 interfaceC7000t1) {
            this.f38897a = d10;
            this.f38898b = interfaceC7000t0;
            this.f38899c = d11;
            this.f38900d = interfaceC7000t1;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                HashMap<String, String> map = PlaylistEditFragment.f38861e;
                H.S.d(this.f38897a.getValue().booleanValue(), null, C2385j.f21309a, C2385j.f21310b, null, H0.i.c(267478802, true, new C3296k1(this.f38898b, this.f38900d, this.f38899c), interfaceC6988n2), interfaceC6988n2, 200064, 18);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f38901a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p506z0.D1<Boolean> f38902b;

        public i(InterfaceC7000t0 interfaceC7000t0, p506z0.D1 d10) {
            this.f38901a = interfaceC7000t0;
            this.f38902b = d10;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                HashMap<String, String> map = PlaylistEditFragment.f38861e;
                K6.b bVar = (K6.b) this.f38901a.getValue();
                if (bVar != null) {
                    O0.i.a aVar = O0.i.a.f14365a;
                    float f10 = com.apple.android.music.ui.modal.L.f50721j;
                    p378s7.J.a(S.O0.j(aVar, f10, this.f38902b.getValue().booleanValue() ? 0 : com.apple.android.music.ui.modal.L.f50716e, f10, 0.0f, 8), bVar, interfaceC6988n2, 0);
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f38903a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f38904b;

        static {
            int[] iArr = new int[K6.a.values().length];
            try {
                iArr[K6.a.SESSION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[K6.a.ANTHEM_INIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[K6.a.ANTHEM_QUICK_ACTION_ADD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[K6.a.ANTHEM_QUICK_ACTION_REFRESH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[K6.a.ANTHEM_QUICK_ACTION_REORDER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[K6.a.ANTHEM_QUICK_ACTION_TITLE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[K6.a.ANTHEM_QUERY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[K6.a.ANTHEM_NETWORK.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f38903a = iArr;
            int[] iArr2 = new int[K9.a.values().length];
            try {
                iArr2[K9.a.QUERY.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[K9.a.ADD.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[K9.a.REFRESH.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[K9.a.REORDER.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[K9.a.TITLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            f38904b = iArr2;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k implements b8.c.a {
        public k() {
        }

        @Override // b8.c.a
        public final void a(float f10) {
            HashMap<String, String> map = PlaylistEditFragment.f38861e;
            PlaylistEditFragment.this.y1().updatePreviewPlayProgress(f10);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l implements p308oi.a<C1808s> {
        public l() {
        }

        @Override // p308oi.a
        public final C1808s invoke() {
            return E1.M.g(PlaylistEditFragment.this).f14735b.e(R.id.action_new_playlist);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p020ai.t f38907a;

        public m(p020ai.t tVar) {
            this.f38907a = tVar;
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return ((C1808s) this.f38907a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p020ai.t f38908a;

        public n(p020ai.t tVar) {
            this.f38908a = tVar;
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return ((C1808s) this.f38908a.getValue()).getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class o implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p020ai.t f38909a;

        public o(p020ai.t tVar) {
            this.f38909a = tVar;
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
            return ((C1808s) this.f38909a.getValue()).f14727h.l;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class p extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public p() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return PlaylistEditFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class q extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p f38911a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(p pVar) {
            super(0);
            this.f38911a = pVar;
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
            return (androidx.lifecycle.g0) this.f38911a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class r extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f38912a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(p020ai.k kVar) {
            super(0);
            this.f38912a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return ((androidx.lifecycle.g0) this.f38912a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class s extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f38913a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(p020ai.k kVar) {
            super(0);
            this.f38913a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            androidx.lifecycle.g0 g0Var = (androidx.lifecycle.g0) this.f38913a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class t extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f38915b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(p020ai.k kVar) {
            super(0);
            this.f38915b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
            androidx.lifecycle.e0.c defaultViewModelProviderFactory;
            androidx.lifecycle.g0 g0Var = (androidx.lifecycle.g0) this.f38915b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            androidx.lifecycle.e0.c defaultViewModelProviderFactory2 = PlaylistEditFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public PlaylistEditFragment() {
        p020ai.t tVarB = p020ai.l.b(new l());
        m mVar = new m(tVarB);
        kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
        this.f38863a = androidx.fragment.app.a0.a(this, h3.b(PlaylistEditViewModel.class), mVar, new n(tVarB), new o(tVarB));
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new q(new p()));
        this.f38864b = androidx.fragment.app.a0.a(this, h3.b(AudioPreviewViewModel.class), new r(kVarA), new s(kVarA), new t(kVarA));
        this.f38866d = new k();
    }

    public static InterfaceC7000t0 B1(InterfaceC6988n interfaceC6988n) {
        interfaceC6988n.P(1975474882);
        WeakHashMap<View, S.w1> weakHashMap = S.w1.f18866x;
        S.w1 w1VarC = S.w1.a.c(interfaceC6988n);
        InterfaceC7000t0 interfaceC7000t0J = C4.f.j(Boolean.valueOf(w1VarC.f18869c.e().f65673d > 0), interfaceC6988n);
        interfaceC6988n.J();
        return interfaceC7000t0J;
    }

    public static void C1(PlaylistEditFragment playlistEditFragment, ClickEvent.ClickTargetType clickTargetType, ClickEvent.ClickActionType clickActionType, String str, String str2, ArrayList arrayList, HashMap map, int i10) {
        String str3 = (i10 & 4) != 0 ? null : str;
        ArrayList arrayList2 = (i10 & 128) != 0 ? null : arrayList;
        HashMap map2 = (i10 & 256) != 0 ? null : map;
        playlistEditFragment.getClass();
        Objects.toString(clickActionType);
        Objects.toString(clickTargetType);
        com.apple.android.music.metrics.c.g(playlistEditFragment, clickTargetType, clickActionType, str2, null, arrayList2, null, null, str3, map2);
    }

    public static final p337q7.j x1(PlaylistEditFragment playlistEditFragment, AudioPreviewViewModel audioPreviewViewModel, InterfaceC6988n interfaceC6988n) {
        playlistEditFragment.getClass();
        interfaceC6988n.P(956297704);
        InterfaceC2347o interfaceC2347o = (InterfaceC2347o) interfaceC6988n.y(C5675o0.f67967i);
        interfaceC6988n.P(118915813);
        Object objA = interfaceC6988n.A();
        InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
        if (objA == c0912a) {
            objA = new O0(interfaceC2347o, audioPreviewViewModel, playlistEditFragment, 0);
            interfaceC6988n.t(objA);
        }
        p308oi.l lVar = (p308oi.l) objA;
        interfaceC6988n.J();
        MediaEntity value = audioPreviewViewModel.getItemPreviewed().getValue();
        interfaceC6988n.P(118944373);
        boolean zO = interfaceC6988n.O(value);
        Object objA2 = interfaceC6988n.A();
        if (zO || objA2 == c0912a) {
            objA2 = new p337q7.j(lVar, audioPreviewViewModel.getPreviewProgressStateFlow(), audioPreviewViewModel.getItemPreviewed().getValue());
            interfaceC6988n.t(objA2);
        }
        p337q7.j jVar = (p337q7.j) objA2;
        interfaceC6988n.J();
        interfaceC6988n.J();
        return jVar;
    }

    public static ArrayList z1(MediaEntity mediaEntity, ClickEvent.ClickTargetType clickTargetType, String str) {
        String id2;
        ArrayList arrayList = new ArrayList();
        if (mediaEntity == null || (id2 = mediaEntity.getId()) == null) {
            id2 = "";
        }
        arrayList.add(p042bi.H.s(new Pair("locationType", clickTargetType.getTargetName()), new Pair("id", id2)));
        LinkedHashMap linkedHashMapT = p042bi.H.t(new Pair("locationType", "Shelf"));
        if (str != null) {
        }
        arrayList.add(linkedHashMapT);
        return arrayList;
    }

    public final PlaylistEditViewModel A1() {
        return (PlaylistEditViewModel) this.f38863a.getValue();
    }

    public final void D1() {
        Yb.f.dismissModalBottomSheet$default(this, null, 1, null);
        y1().resetPreviewState();
    }

    public final void E1(long j10) {
        if (A1().getLaunchMode() == EnumC4181w0.NEW_PLAYLIST || A1().getLaunchMode() == EnumC4181w0.NEW_PLAYLIST_WITH_TRACKS) {
            Bundle bundle = new Bundle();
            bundle.putInt("launchMode", 1);
            bundle.putLong("medialibrary_pid", j10);
            M9.p.f12363f.e(new C3833b(R.id.action_playlist, bundle, EnumC3570z.LIBRARY, null, false, 24));
            E1.M.g(this).e(R.id.action_pop_to_music_content, null, null, null);
        }
    }

    @Override // Yb.f
    public final void PageContent(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(789042951);
        Unit unit = Unit.f62964a;
        interfaceC6988n.P(-1915452592);
        boolean zC = interfaceC6988n.C(this);
        Object objA = interfaceC6988n.A();
        if (zC || objA == InterfaceC6988n.a.f86081a) {
            objA = new F5(this, 6);
            interfaceC6988n.t(objA);
        }
        interfaceC6988n.J();
        p506z0.V.c(unit, (p308oi.l) objA, interfaceC6988n);
        O0.i iVarB = C1565w.b(C2062f1.d(O0.i.a.f14365a, 1.0f), C2558y.f23304b, V0.a0.f23213a);
        WeakHashMap<View, S.w1> weakHashMap = S.w1.f18866x;
        O0.i iVarC = S.y1.c(iVarB, new S.H(S.w1.a.c(interfaceC6988n).f18869c, S.w1.a.c(interfaceC6988n).f18871e));
        InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
        int iHashCode = Long.hashCode(interfaceC6988n.m());
        p506z0.J0 j0Q = interfaceC6988n.q();
        O0.i iVarC2 = O0.h.c(iVarC, interfaceC6988n);
        InterfaceC5563g.f66765I.getClass();
        o1.E.a aVar = InterfaceC5563g.a.f66767b;
        if (interfaceC6988n.k() == null) {
            Nj.K.g();
            throw null;
        }
        interfaceC6988n.G();
        if (interfaceC6988n.g()) {
            interfaceC6988n.H(aVar);
        } else {
            interfaceC6988n.r();
        }
        p506z0.H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n);
        p506z0.H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n);
        p506z0.H1.a(interfaceC6988n, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
        p506z0.H1.b(interfaceC6988n, InterfaceC5563g.a.f66773h);
        p506z0.H1.c(iVarC2, InterfaceC5563g.a.f66769d, interfaceC6988n);
        u1(interfaceC6988n, i10 & 14);
        interfaceC6988n.u();
        interfaceC6988n.J();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageId() {
        return A1().getMetricsPageId();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageType() {
        return "ContentEditor";
    }

    @Override // Yb.f
    public final boolean isDarkTheme(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(-486577316);
        interfaceC6988n.J();
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final boolean isMetricImpressionEnabled() {
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void observeChangesForNavigationFragment() {
        super.observeChangesForNavigationFragment();
        com.apple.android.music.viewmodel.d dVar = this.observeChangesFromActivity;
        if (dVar != null) {
            dVar.observeEvent(88, new BasePropertiesChangeViewModelObserver<J9.a>(getViewLifecycleOwner()) { // from class: com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.observeChangesForNavigationFragment.1
                @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                public void onUpdate(J9.a payload) {
                    PlaylistEditFragment playlistEditFragment = PlaylistEditFragment.this;
                    HashMap<String, String> map = PlaylistEditFragment.f38861e;
                    playlistEditFragment.A1().endSession();
                    PlaylistEditFragment.this.A1().setEndSessionTriggeredExternally(true);
                    PlaylistEditFragment.this.onBackPressed();
                }
            });
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a
    public final boolean onBackPressed() {
        if (!super.onBackPressed()) {
            if (getF48888h0()) {
                com.apple.android.music.metrics.b.B(getContext(), this.impressionLogger);
            }
            int integer = getResources().getInteger(R.integer.slide_animation_duration);
            C2393s.f21386a.getClass();
            C2393s.g(E.a.g(this), integer);
            A1().endSession();
            Bundle arguments = getArguments();
            if (arguments == null || !DialogHostFragmentKt.c(arguments)) {
                if (!A1().getEndTriggeredExternally() && A1().getEditState().getValue() == com.apple.android.music.collection.mediaapi.viewmodel.j.GENERATING) {
                    Ta.n0 value = A1().getShaderState().getValue();
                    value.getClass();
                    if (value instanceof Ta.n0.b) {
                        C1699g.c(E.a.g(this), null, null, new D1(this, null), 3);
                        return true;
                    }
                }
                finish();
            }
        }
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
        Window window;
        super.onDestroyView();
        ActivityC2871t activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            Integer num = this.f38865c;
            window.setSoftInputMode(num != null ? num.intValue() : 32);
        }
        y1().resetPreviewState();
        p032b8.c previewPlayer = y1().getPreviewPlayer();
        if (previewPlayer != null) {
            previewPlayer.b();
        }
        y1().setPreviewPlayer(null);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPause() {
        super.onPause();
        y1().resetPreviewState();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        Window window;
        Window window2;
        WindowManager.LayoutParams attributes;
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        getFloatingElementsViewModel().setContainerGradientsBaseColor(F3.m.L(C2558y.f23310h));
        getFloatingElementsViewModel().setContainerBottomGradientOverlayColor(F3.m.L(A1().getInitialBackgroundColor()));
        A1().getStartEditSessionLiveData().observe(getViewLifecycleOwner(), new PlaylistEditFragment$sam$androidx_lifecycle_Observer$0(new K.P(this, 5)));
        A1().getEndEditSessionLiveData().observe(getViewLifecycleOwner(), new PlaylistEditFragment$sam$androidx_lifecycle_Observer$0(new p035bb.a(this, 1)));
        com.apple.android.music.viewmodel.a activityLevelAttributesReaderInterface = getActivityLevelAttributesReaderInterface();
        Integer numValueOf = null;
        J9.a aVar = activityLevelAttributesReaderInterface != null ? (J9.a) activityLevelAttributesReaderInterface.getAttributeValue(32, J9.a.class) : null;
        if (aVar != null && aVar.y() != J9.a.c.IDLE) {
            J9.a playlistEditSession = A1().getPlaylistEditSession();
            long jPlaylistPersistentID = playlistEditSession != null ? playlistEditSession.playlistPersistentID() : 0L;
            A1().endSession();
            onBackPressed();
            E1(jPlaylistPersistentID);
            return;
        }
        ActivityC2871t activity = getActivity();
        if (activity != null && (window2 = activity.getWindow()) != null && (attributes = window2.getAttributes()) != null) {
            numValueOf = Integer.valueOf(attributes.softInputMode);
        }
        this.f38865c = numValueOf;
        ActivityC2871t activity2 = getActivity();
        if (activity2 != null && (window = activity2.getWindow()) != null) {
            window.setSoftInputMode(48);
        }
        AudioPreviewViewModel audioPreviewViewModelY1 = y1();
        ActivityC2871t activityC2871tRequireActivity = requireActivity();
        kotlin.jvm.internal.l.f(activityC2871tRequireActivity, "requireActivity(...)");
        audioPreviewViewModelY1.setPreviewPlayer(new p032b8.c(activityC2871tRequireActivity, this.f38866d));
    }

    public final void s1(final com.apple.android.medialibrary.playlist.events.b bVar, final p308oi.a<Unit> aVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        String string;
        String string2;
        String string3;
        String str;
        C6994q c6994qI = interfaceC6988n.i(-621056610);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(bVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(aVar) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(this) ? 256 : 128;
        }
        if ((i11 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
        } else {
            K6.a aVar2 = bVar.f37811c;
            Objects.toString(aVar2);
            String string4 = getString(R.string.anthemerror_generic_title);
            kotlin.jvm.internal.l.f(string4, "getString(...)");
            String string5 = getString(R.string.ok);
            kotlin.jvm.internal.l.f(string5, "getString(...)");
            int i12 = j.f38903a[aVar2.ordinal()];
            String str2 = bVar.f37810b;
            switch (i12) {
                case 1:
                case 2:
                    string = "";
                    String str3 = string4;
                    str = string;
                    string2 = str3;
                    break;
                case 3:
                    string = getString(R.string.anthemerror_quickaction_new_addsongs_body);
                    String str4 = string4;
                    str = string;
                    string2 = str4;
                    break;
                case 4:
                    if (kotlin.jvm.internal.l.c(str2, PlaylistEditViewModel.CLIENT_REFRESH_ALL_NO_MIN_COUNT)) {
                        string4 = getString(R.string.anthemerror_quickaction_refresh_min_count_title);
                        string = getString(R.string.anthemerror_quickaction_refresh_min_count_body, 1);
                    } else {
                        string = getString(R.string.anthemerror_quickaction_new_refresh_body);
                    }
                    String str5 = string4;
                    str = string;
                    string2 = str5;
                    break;
                case 5:
                    string = getString(R.string.anthemerror_quickaction_reorder_body);
                    String str6 = string4;
                    str = string;
                    string2 = str6;
                    break;
                case 6:
                    string = getString(R.string.anthemerror_quickaction_generatetitle_body);
                    String str7 = string4;
                    str = string;
                    string2 = str7;
                    break;
                case 7:
                    if (A1().isNewPlaylist()) {
                        string2 = getString(R.string.anthemerror_query_title_newpl);
                        string3 = getString(R.string.anthemerror_query_body_newpl);
                        string5 = getString(R.string.continue_button);
                    } else {
                        string2 = getString(R.string.anthemerror_query_title_existingpl);
                        string3 = getString(R.string.anthemerror_query_body_existingpl);
                        string5 = getString(R.string.continue_button);
                    }
                    str = string3;
                    break;
                case 8:
                    if (kotlin.jvm.internal.l.c(str2, PlaylistEditViewModel.CLIENT_NETWORKISSUE_IDENTIFIED)) {
                        string4 = getString(R.string.anthemerror_network_client_title);
                        string = getString(R.string.anthemerror_network_client_body);
                    } else {
                        string4 = getString(R.string.anthemerror_networkerror_title);
                        string = getString(R.string.anthemerror_networkerror_body);
                        string5 = getString(R.string.anthemerror_networkerror_button);
                    }
                    String str8 = string4;
                    str = string;
                    string2 = str8;
                    break;
                default:
                    throw new p020ai.n();
            }
            C4135z.a(string2, str, string5, false, false, aVar, aVar, null, c6994qI, ((i11 << 15) & 3670016) | 24576 | ((i11 << 18) & 29360128), BR.monthTextColor);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.android.music.collection.mediaapi.fragment.I0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    HashMap<String, String> map = PlaylistEditFragment.f38861e;
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    this.f38743a.s1(bVar, aVar, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public final void t1(p337q7.k kVar, int i10, final p308oi.a<Unit> aVar, InterfaceC6988n interfaceC6988n, int i11) {
        Object obj;
        final p308oi.a<Unit> aVar2;
        com.apple.android.music.ui.modal.b1 b1Var;
        final PlaylistEditFragment playlistEditFragment = this;
        final p337q7.k kVar2 = kVar;
        final int i12 = i10;
        C6994q c6994qI = interfaceC6988n.i(1464723208);
        int i13 = i11 | (c6994qI.C(kVar2) ? 4 : 2) | (c6994qI.e(i12) ? 32 : 16) | (c6994qI.C(playlistEditFragment) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if ((i13 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
            aVar2 = aVar;
        } else {
            J9.a playlistEditSession = playlistEditFragment.A1().getPlaylistEditSession();
            final MediaEntity mediaEntityK = playlistEditSession != null ? playlistEditSession.k(i12) : null;
            float f10 = com.apple.android.music.ui.modal.H.f50686g;
            p506z0.E1 e10 = Rb.n.f17009d;
            com.apple.android.music.ui.modal.X x10 = new com.apple.android.music.ui.modal.X(Integer.valueOf(R.drawable.actionsheet_checkmarkcircle), null, null, null, ((p036bc.a) c6994qI.y(e10)).f35667z, f10, 0.0f, null, null, false, null, null, null, 1048526);
            C4091c0 c4091c0A = com.apple.android.music.ui.modal.a1.a(R.string.select, c6994qI, 6);
            c6994qI.P(1608878194);
            int i14 = i13 & 112;
            boolean zC = (i14 == 32) | c6994qI.C(kVar2) | c6994qI.C(playlistEditFragment) | c6994qI.C(mediaEntityK);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zC || objA == c0912a) {
                obj = new p308oi.a() { // from class: com.apple.android.music.collection.mediaapi.fragment.L0
                    @Override // p308oi.a
                    public final Object invoke() {
                        HashMap<String, String> map = PlaylistEditFragment.f38861e;
                        kVar2.f69512c.invoke(Integer.valueOf(i12), Boolean.TRUE);
                        PlaylistEditFragment playlistEditFragment2 = playlistEditFragment;
                        playlistEditFragment2.D1();
                        aVar.invoke();
                        ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.button;
                        ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.SELECT;
                        MediaEntity mediaEntity = mediaEntityK;
                        PlaylistEditFragment.C1(playlistEditFragment2, clickTargetType, clickActionType, com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION, mediaEntity != null ? mediaEntity.getId() : null, null, null, FcKind.MULTIPLY_RADIO_LIST);
                        return Unit.f62964a;
                    }
                };
                kVar2 = kVar2;
                playlistEditFragment = playlistEditFragment;
                i12 = i12;
                c6994qI.t(obj);
            } else {
                obj = objA;
            }
            c6994qI.Y(false);
            com.apple.android.music.ui.modal.Z z10 = new com.apple.android.music.ui.modal.Z("select", x10, c4091c0A, (p308oi.a) obj, 0);
            com.apple.android.music.ui.modal.X x11 = new com.apple.android.music.ui.modal.X(Integer.valueOf(R.drawable.actionsheet_remove_playlist), null, null, null, ((p036bc.a) c6994qI.y(e10)).f35667z, f10, 0.0f, null, null, false, null, null, null, 1048526);
            C4091c0 c4091c0A2 = com.apple.android.music.ui.modal.a1.a(R.string.remove_from_playlist, c6994qI, 6);
            c6994qI.P(1608906642);
            boolean zC2 = c6994qI.C(kVar2) | (i14 == 32) | c6994qI.C(playlistEditFragment);
            Object objA2 = c6994qI.A();
            if (zC2 || objA2 == c0912a) {
                aVar2 = aVar;
                objA2 = new p308oi.a() { // from class: com.apple.android.music.collection.mediaapi.fragment.M0
                    @Override // p308oi.a
                    public final Object invoke() {
                        HashMap<String, String> map = PlaylistEditFragment.f38861e;
                        p337q7.k kVar3 = kVar2;
                        kVar3.f69513d.invoke(Integer.valueOf(i12));
                        PlaylistEditFragment playlistEditFragment2 = playlistEditFragment;
                        playlistEditFragment2.D1();
                        aVar2.invoke();
                        PlaylistEditFragment.C1(playlistEditFragment2, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.DELETE, com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION, playlistEditFragment2.getMetricPageId(), null, null, FcKind.MULTIPLY_RADIO_LIST);
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA2);
            } else {
                aVar2 = aVar;
            }
            c6994qI.Y(false);
            com.apple.android.music.ui.modal.Z z11 = new com.apple.android.music.ui.modal.Z("remove", x11, c4091c0A2, (p308oi.a) objA2, 0);
            ArrayList arrayList = new ArrayList();
            arrayList.add(z10);
            arrayList.add(z11);
            if (mediaEntityK == null) {
                b1Var = null;
            } else {
                c6994qI.P(1208552154);
                float f11 = 80;
                com.apple.android.music.ui.modal.X x12 = new com.apple.android.music.ui.modal.X(null, null, null, Kf.f.f(S.J0.a(C2062f1.f(O0.i.a.f14365a, f11), mediaEntityK.getImageAspectRatio(), false), p003a0.h.a(1)), 0L, 0.0f, f11, mediaEntityK.getContentType() == 2 ? p199j7.a.BOUNDED_BOX.a() : p199j7.a.SPECIFIC_RECTANGLE.a(), null, false, null, mediaEntityK.getContentType() == 2 ? InterfaceC5453k.a.f64979a : InterfaceC5453k.a.f64980b, mediaEntityK, 229175);
                String subtitle = mediaEntityK.getSubtitle();
                p506z0.E1 e11 = Rb.n.f17010e;
                com.apple.android.music.ui.modal.b1 b1Var2 = new com.apple.android.music.ui.modal.b1(x12, new C4091c0(null, mediaEntityK.getTitle(), ((p036bc.a) c6994qI.y(e10)).f35667z, ((p036bc.g) c6994qI.y(e11)).f35709m.d(c6994qI), 2, 81), null, new C4091c0(null, subtitle, p411u1.a.a(c6994qI, R.color.system_gray), ((p036bc.g) c6994qI.y(e11)).f35716t.d(c6994qI), 1, 81), null, 20);
                c6994qI.Y(false);
                b1Var = b1Var2;
            }
            playlistEditFragment.showModalBottomSheet(new com.apple.android.music.ui.modal.O0(arrayList, (C4134y0) null, (O0.i) null, b1Var, 22));
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new N0(playlistEditFragment, kVar2, i12, aVar2, i11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:186:0x05cd  */
    /* JADX WARN: Code duplicated, block: B:206:0x0640  */
    /* JADX WARN: Code duplicated, block: B:209:0x0653  */
    /* JADX WARN: Code duplicated, block: B:210:0x0657  */
    /* JADX WARN: Code duplicated, block: B:213:0x066b  */
    /* JADX WARN: Code duplicated, block: B:217:0x0698  */
    /* JADX WARN: Code duplicated, block: B:220:0x06b6  */
    /* JADX WARN: Code duplicated, block: B:224:0x06d4  */
    /* JADX WARN: Code duplicated, block: B:229:0x06fb  */
    /* JADX WARN: Code duplicated, block: B:232:0x0719  */
    /* JADX WARN: Code duplicated, block: B:235:0x072c  */
    /* JADX WARN: Code duplicated, block: B:238:0x077d  */
    /* JADX WARN: Code duplicated, block: B:239:0x0788  */
    /* JADX WARN: Code duplicated, block: B:242:0x0793  */
    /* JADX WARN: Code duplicated, block: B:244:0x07a4  */
    /* JADX WARN: Code duplicated, block: B:248:0x07c4  */
    /* JADX WARN: Code duplicated, block: B:252:0x07f5  */
    /* JADX WARN: Code duplicated, block: B:264:0x086e  */
    /* JADX WARN: Code duplicated, block: B:265:0x087a  */
    /* JADX WARN: Code duplicated, block: B:268:0x08a7  */
    /* JADX WARN: Code duplicated, block: B:270:0x08b1  */
    /* JADX WARN: Code duplicated, block: B:276:0x08ff  */
    /* JADX WARN: Code duplicated, block: B:279:0x091e  */
    /* JADX WARN: Code duplicated, block: B:282:0x0925  */
    /* JADX WARN: Code duplicated, block: B:286:0x0957  */
    /* JADX WARN: Code duplicated, block: B:287:0x0963  */
    /* JADX WARN: Code duplicated, block: B:291:0x098e  */
    /* JADX WARN: Code duplicated, block: B:295:0x09ad  */
    /* JADX WARN: Code duplicated, block: B:299:0x09cd  */
    /* JADX WARN: Code duplicated, block: B:303:0x09f1  */
    /* JADX WARN: Code duplicated, block: B:306:0x0a35  */
    /* JADX WARN: Code duplicated, block: B:309:0x0a5c  */
    /* JADX WARN: Code duplicated, block: B:310:0x0a63  */
    /* JADX WARN: Code duplicated, block: B:313:0x0a6a  */
    /* JADX WARN: Code duplicated, block: B:317:0x0a9c  */
    /* JADX WARN: Code duplicated, block: B:321:0x0ac1  */
    /* JADX WARN: Code duplicated, block: B:325:0x0b00  */
    /* JADX WARN: Code duplicated, block: B:329:0x0b3b  */
    /* JADX WARN: Code duplicated, block: B:332:0x0b5f  */
    /* JADX WARN: Code duplicated, block: B:338:0x0bb9  */
    /* JADX WARN: Code duplicated, block: B:344:0x0bf1  */
    /* JADX WARN: Code duplicated, block: B:348:0x0c1c  */
    /* JADX WARN: Code duplicated, block: B:352:0x0c3d  */
    /* JADX WARN: Code duplicated, block: B:355:0x0c8e  */
    /* JADX WARN: Code duplicated, block: B:358:0x0ca1  */
    /* JADX WARN: Code duplicated, block: B:363:0x083c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x0209  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [z0.n, z0.q] */
    /* JADX WARN: Type inference failed for: r1v37, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v24, types: [com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v35, types: [com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v46, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v48 */
    /* JADX WARN: Type inference failed for: r2v49 */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r2v51 */
    /* JADX WARN: Type inference failed for: r2v52 */
    /* JADX WARN: Type inference failed for: r4v19, types: [com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v20, types: [androidx.fragment.app.o, com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v66 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11, types: [z0.n, z0.q] */
    /* JADX WARN: Type inference failed for: r9v35, types: [z0.n] */
    /* JADX WARN: Type inference failed for: r9v77, types: [z0.q] */
    /* JADX WARN: Type inference failed for: r9v79 */
    /* JADX WARN: Type inference failed for: r9v80 */
    /* JADX WARN: Type inference failed for: r9v81 */
    /* JADX WARN: Type inference failed for: r9v82 */
    @SuppressLint({"ConfigurationScreenWidthHeight"})
    public final void u1(InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        boolean z10;
        Ta.r rVar;
        float f10;
        boolean z11;
        float f11;
        C2389n c2389n;
        Ta.n0 n0Var;
        Ta.n0.b bVar;
        String str;
        boolean z12;
        C2392q c2392q;
        boolean z13;
        C2388m c2388m;
        com.apple.android.medialibrary.playlist.events.b bVar2;
        ?? r10;
        boolean zC;
        Object objA;
        boolean z14;
        ?? r11;
        ?? r12;
        ?? r13;
        int i12;
        int i13;
        boolean zC2;
        Object objA2;
        boolean zC3;
        Object objA3;
        Object objA4;
        InterfaceC6996r0 toolbarHeightInPx;
        Object objD;
        InterfaceC6996r0 interfaceC6996r0;
        InterfaceC2347o focusManager;
        J9.a playlistEditSession;
        Boolean boolValueOf;
        J9.a playlistEditSession2;
        Boolean boolValueOf2;
        boolean zE;
        Object objA5;
        boolean zO;
        Object objA6;
        C1812w c1812wG;
        boolean zO2;
        ?? E10;
        ?? r14;
        androidx.lifecycle.g0 viewModelStoreOwner;
        boolean zBooleanValue;
        Object objA7;
        final p308oi.a aVar;
        final O1.c cVar;
        p374s3.a defaultViewModelCreationExtras;
        boolean zIsEmptyState;
        boolean zIsAnthemEnabled;
        InterfaceC7000t0 interfaceC7000t0C;
        InterfaceC7000t0 interfaceC7000t0C2;
        boolean zC4;
        Object objA8;
        Object objA9;
        final float f12;
        final int i14;
        Object objA10;
        InterfaceC7000t0 interfaceC7000t0;
        EnumC4126u0 enumC4126u0;
        boolean zO3;
        Object objA11;
        boolean zO4;
        Object objA12;
        boolean zC5;
        Object objA13;
        boolean zO5;
        Object objA14;
        final float f13;
        final float f14;
        InterfaceC7000t0 interfaceC7000t0J;
        InterfaceC7000t0 interfaceC7000t0J2;
        Object objA15;
        InterfaceC7000t0 interfaceC7000t1;
        O1.f fVar;
        O1.f fVar2;
        p506z0.k1 k1Var;
        int i15;
        Object objP;
        Object objD2;
        boolean zD;
        Object objA16;
        boolean zO6;
        Object objA17;
        int i16;
        p482xh.Q qK;
        boolean zO7;
        Object objA18;
        boolean zO8;
        Object objA19;
        InterfaceC7000t0 interfaceC7000t0J3;
        Object objA20;
        InterfaceC7000t0 interfaceC7000t2;
        boolean zC6;
        Object objA21;
        boolean z15;
        InterfaceC7000t0 interfaceC7000t3;
        boolean zC7;
        Object objA22;
        boolean zC8;
        Object objA23;
        boolean zO9;
        Object objA24;
        float f15;
        float fA1;
        int i17;
        int i18;
        int i19;
        float fA2;
        float f16;
        ?? r15;
        ?? r16;
        PlaylistEditFragment playlistEditFragment = this;
        ?? I10 = interfaceC6988n.i(980029108);
        int i20 = (i10 & 6) == 0 ? i10 | (I10.C(playlistEditFragment) ? 4 : 2) : i10;
        if ((i20 & 3) == 2 && I10.j()) {
            I10.I();
            i13 = 0;
            r15 = I10;
            r16 = playlistEditFragment;
        } else {
            Object objA25 = I10.A();
            Object obj = InterfaceC6988n.a.f86081a;
            if (objA25 == obj) {
                p506z0.S s10 = p506z0.V.f85954a;
                objA25 = I.B0.f(I10.p(), I10);
            }
            Nj.G g10 = (Nj.G) objA25;
            InterfaceC7000t0 interfaceC7000t0C3 = C4.f.c(playlistEditFragment.A1().getData(), I10);
            I10.P(619949496);
            Object objA26 = I10.A();
            if (objA26 == obj) {
                objA26 = C4.f.h(Boolean.FALSE);
                I10.t(objA26);
            }
            InterfaceC7000t0 interfaceC7000t4 = (InterfaceC7000t0) objA26;
            I10.Y(false);
            InterfaceC7000t0 interfaceC7000t0C4 = C4.f.c(playlistEditFragment.A1().getErrorEventFlow(), I10);
            I10.P(619953624);
            Object objA27 = I10.A();
            if (objA27 == obj) {
                objA27 = C4.f.h(Boolean.FALSE);
                I10.t(objA27);
            }
            InterfaceC7000t0 interfaceC7000t5 = (InterfaceC7000t0) objA27;
            Object objD3 = J3.C.d(619955949, I10, false);
            if (objD3 == obj) {
                objD3 = C4.f.h(p337q7.l.NONE);
                I10.t(objD3);
            }
            InterfaceC7000t0 interfaceC7000t6 = (InterfaceC7000t0) objD3;
            I10.Y(false);
            Unit unit = Unit.f62964a;
            I10.P(619958846);
            boolean zC9 = I10.C(playlistEditFragment);
            Object objA28 = I10.A();
            if (zC9 || objA28 == obj) {
                objA28 = playlistEditFragment.new b(null);
                I10.t(objA28);
            }
            I10.Y(false);
            p506z0.V.g(unit, (p308oi.p) objA28, I10);
            I10.P(619966808);
            boolean zC10 = I10.C(playlistEditFragment);
            Object objA29 = I10.A();
            if (zC10 || objA29 == obj) {
                objA29 = playlistEditFragment.new c(null);
                I10.t(objA29);
            }
            I10.Y(false);
            p506z0.V.g(unit, (p308oi.p) objA29, I10);
            InterfaceC7000t0 interfaceC7000t0C5 = C4.f.c(playlistEditFragment.A1().getShaderState(), I10);
            InterfaceC7000t0 interfaceC7000t0C6 = C4.f.c(playlistEditFragment.A1().getEditState(), I10);
            InterfaceC7000t0 interfaceC7000t0C7 = C4.f.c(playlistEditFragment.A1().getFirstTrackColor(), I10);
            O1.c density = (O1.c) I10.y(C5675o0.f67966h);
            int iA = (int) (((p312p1.r1) I10.y(C5675o0.f67977t)).a() & 4294967295L);
            p506z0.T t9 = AndroidCompositionLocals_androidKt.f29971a;
            int i21 = ((Configuration) I10.y(t9)).screenHeightDp;
            int i22 = ((Configuration) I10.y(t9)).screenWidthDp;
            Pair pair = new Pair(Float.valueOf(ExtensionsKt.B(i22, I10)), Float.valueOf(ExtensionsKt.B(i21, I10)));
            W8.e.f24820a.getClass();
            W8.a aVarA = W8.e.a(I10);
            p506z0.E1 e10 = Ta.T.f21236a;
            kotlin.jvm.internal.l.g(aVarA, "<this>");
            switch (Ta.T.a.f21237a[aVarA.ordinal()]) {
                case 1:
                case 2:
                    i11 = 1;
                    break;
                case 3:
                case 4:
                    i11 = 3;
                    break;
                case 5:
                case 6:
                    i11 = 5;
                    break;
                default:
                    throw new p020ai.n();
            }
            I10.P(620015810);
            Ta.n0 n0Var2 = (Ta.n0) interfaceC7000t0C5.getValue();
            Ta.n0.b bVar3 = Ta.n0.b.f21362a;
            String str2 = "density";
            if (!kotlin.jvm.internal.l.c(n0Var2, bVar3) || Build.VERSION.SDK_INT < 31) {
                i20 = i20;
                z10 = false;
                rVar = null;
            } else {
                I10.P(620019138);
                boolean zO10 = I10.O(pair) | I10.O(density) | I10.e(i11);
                Object objA30 = I10.A();
                if (zO10 || objA30 == obj) {
                    float f17 = Ta.r.f21375j;
                    kotlin.jvm.internal.l.g(density, "density");
                    float fFloatValue = ((Number) pair.getFirst()).floatValue();
                    float fFloatValue2 = ((Number) pair.getSecond()).floatValue();
                    float f18 = 0.8f;
                    if (i11 != 1 && i11 != 3 && i11 == 5) {
                        f18 = 0.7f;
                    }
                    float f19 = f18 * fFloatValue;
                    if (i11 == 1) {
                        f16 = fFloatValue2 * 0.4f;
                    } else if (i11 == 3) {
                        f16 = fFloatValue2 * 0.5f;
                    } else if (i11 != 5) {
                        f16 = fFloatValue2 * 0.4f;
                    } else {
                        f16 = fFloatValue2 * 0.9f;
                    }
                    float f20 = ((f16 / fFloatValue2) + 1.5f) * fFloatValue2;
                    float f21 = fFloatValue2 * (-1.5f);
                    float f22 = 0.6f;
                    if (i11 != 1 && (i11 == 3 || i11 == 5)) {
                        f22 = 0.3f;
                    }
                    objA30 = new Ta.r(fFloatValue, fFloatValue2, new Pair(Float.valueOf(f19), Float.valueOf(f16)), f20, f21, f22, (i11 == 1 || !(i11 == 3 || i11 == 5)) ? 0.45f : 0.25f, Ta.a0.c(density.A1(Ta.r.f21375j), Shader.TileMode.CLAMP), Ta.a0.c(density.A1(Ta.r.f21376k), Shader.TileMode.MIRROR));
                    I10.t(objA30);
                }
                rVar = (Ta.r) objA30;
                z10 = false;
                I10.Y(false);
            }
            I10.Y(z10);
            boolean zIsNaN = Float.isNaN(((p036bc.l) I10.y(Rb.n.f17008c)).f35832r);
            boolean zIsAnthemEnabled2 = playlistEditFragment.A1().isAnthemEnabled();
            Ta.r rVar2 = rVar;
            I10.P(620035597);
            boolean zC11 = I10.c(zIsNaN) | I10.c(zIsAnthemEnabled2) | I10.O(density);
            Object objA31 = I10.A();
            if (zC11 || objA31 == obj) {
                objA31 = Float.valueOf((playlistEditFragment.A1().isAnthemEnabled() && zIsNaN) ? density.A1(C4117p0.f50994b) : 0.0f);
                I10.t(objA31);
            }
            float fFloatValue3 = ((Number) objA31).floatValue();
            I10.Y(false);
            Ta.m0 colors = (Ta.m0) I10.y(Ta.T.f21236a);
            I10.P(620047719);
            if (kotlin.jvm.internal.l.c((Ta.n0) interfaceC7000t0C5.getValue(), bVar3)) {
                f10 = 1.0f;
                if (Build.VERSION.SDK_INT >= 31) {
                    I10.P(620051047);
                    boolean zO11 = I10.O(pair) | I10.O(density) | I10.e(i11) | I10.d(fFloatValue3);
                    Object objA32 = I10.A();
                    if (zO11 || objA32 == obj) {
                        float f23 = C2389n.f21350g;
                        kotlin.jvm.internal.l.g(density, "density");
                        kotlin.jvm.internal.l.g(colors, "colors");
                        float fFloatValue4 = ((Number) pair.getFirst()).floatValue();
                        float fFloatValue5 = ((Number) pair.getSecond()).floatValue();
                        float fMin = Math.min(fFloatValue4, fFloatValue5) * 0.95f;
                        float fMax = Math.max(fFloatValue4, fFloatValue5) * 0.5f;
                        float f24 = fMin > fMax ? fMax : fMin;
                        float f25 = -(fFloatValue3 / 2.0f);
                        C2548n c2548nC = (i11 == 1 || i11 == 3 || i11 != 5) ? Ta.a0.c(density.A1(C2389n.f21350g), Shader.TileMode.CLAMP) : Ta.a0.c(density.A1(C2389n.f21350g * 1.65f), Shader.TileMode.CLAMP);
                        C2548n c2548n = c2548nC;
                        Float fValueOf = Float.valueOf(0.0f);
                        long j10 = colors.f21336a;
                        Pair pair2 = new Pair(fValueOf, new C2558y(j10));
                        Float fValueOf2 = Float.valueOf(0.15f);
                        long j11 = colors.f21340e;
                        Pair pair3 = new Pair(fValueOf2, new C2558y(C2558y.b(j11, 0.35f)));
                        Pair pair4 = new Pair(Float.valueOf(0.35f), new C2558y(C2558y.b(colors.f21347m, 0.2f)));
                        Pair pair5 = new Pair(Float.valueOf(0.5f), new C2558y(C2558y.b(j11, 0.35f)));
                        Pair pair6 = new Pair(Float.valueOf(0.65f), new C2558y(j10));
                        Float fValueOf3 = Float.valueOf(0.85f);
                        long j12 = colors.l;
                        f11 = 0.25f;
                        Pair[] pairArr = {pair2, pair3, pair4, pair5, pair6, new Pair(fValueOf3, new C2558y(C2558y.b(j12, 0.25f))), new Pair(Float.valueOf(0.9f), new C2558y(C2558y.b(colors.f21348n, 0.375f))), new Pair(Float.valueOf(0.95f), new C2558y(C2558y.b(j12, 0.25f))), new Pair(Float.valueOf(1.0f), new C2558y(j10))};
                        ArrayList arrayList = new ArrayList(9);
                        for (int i23 = 0; i23 < 9; i23++) {
                            arrayList.add(new C2558y(((C2558y) pairArr[i23].getSecond()).f23313a));
                        }
                        ArrayList arrayList2 = new ArrayList(9);
                        for (int i24 = 0; i24 < 9; i24++) {
                            arrayList2.add(Float.valueOf(((Number) pairArr[i24].getFirst()).floatValue()));
                        }
                        objA32 = new C2389n(fFloatValue4, fFloatValue5, f24, f25, c2548n, new V0.j0(arrayList, arrayList2));
                        I10.t(objA32);
                    } else {
                        f11 = 0.25f;
                    }
                    z11 = false;
                    I10.Y(false);
                    c2389n = (C2389n) objA32;
                }
                I10.Y(z11);
                I10.P(620065622);
                n0Var = (Ta.n0) interfaceC7000t0C5.getValue();
                bVar = Ta.n0.b.f21362a;
                if (kotlin.jvm.internal.l.c(n0Var, bVar) || Build.VERSION.SDK_INT < 31) {
                    str = str2;
                    z12 = false;
                    c2392q = null;
                } else {
                    I10.P(620068950);
                    boolean zO12 = I10.O(density) | I10.e(i11);
                    Object objA33 = I10.A();
                    if (zO12 || objA33 == obj) {
                        str = str2;
                        kotlin.jvm.internal.l.g(density, str);
                        p425ui.a aVar2 = i11 != 1 ? (i11 == 3 || i11 == 5) ? new p425ui.a(0.0f, 130.0f) : new p425ui.a(0.0f, 180.0f) : new p425ui.a(0.0f, 180.0f);
                        if (i11 != 1) {
                            i18 = 3;
                            if (i11 != 3) {
                                i17 = 5;
                                if (i11 == 5) {
                                    i19 = 3;
                                }
                            } else {
                                i17 = 5;
                            }
                            i19 = 2;
                        } else {
                            i17 = 5;
                            i18 = 3;
                            i19 = 1;
                        }
                        float f26 = (i11 == 1 || i11 == i18 || i11 != i17) ? f11 : 0.5f;
                        float f27 = (i11 == 1 || !(i11 == i18 || i11 == i17)) ? 0.65f : 0.85f;
                        float f28 = i11 != 1 ? (i11 == i18 || i11 != i17) ? 2.0f : 2.25f : f10;
                        if (i11 == 1) {
                            fA2 = density.A1(C2391p.f21366a);
                        } else if (i11 != i18) {
                            fA2 = i11 != i17 ? density.A1(C2391p.f21366a) : density.A1(C2391p.f21368c);
                        } else {
                            fA2 = density.A1(C2391p.f21367b);
                        }
                        objA33 = new C2392q(aVar2, i19, f26, f27, f28, Ta.a0.c(fA2, Shader.TileMode.CLAMP));
                        I10.t(objA33);
                    } else {
                        str = str2;
                    }
                    c2392q = (C2392q) objA33;
                    z12 = false;
                    I10.Y(false);
                }
                I10.Y(z12);
                I10.P(620077244);
                if (kotlin.jvm.internal.l.c((Ta.n0) interfaceC7000t0C5.getValue(), bVar) || Build.VERSION.SDK_INT < 31) {
                    z13 = false;
                    c2388m = null;
                } else {
                    I10.P(620080572);
                    boolean zO13 = I10.O(density) | I10.e(i11);
                    Object objA34 = I10.A();
                    if (zO13 || objA34 == obj) {
                        kotlin.jvm.internal.l.g(density, str);
                        if (i11 == 1) {
                            fA1 = density.A1(C2387l.f21328a);
                        } else if (i11 != 3) {
                            fA1 = i11 != 5 ? density.A1(C2387l.f21328a) : density.A1(C2387l.f21330c);
                        } else {
                            fA1 = density.A1(C2387l.f21329b);
                        }
                        objA34 = new C2388m(Ta.a0.c(fA1, Shader.TileMode.CLAMP));
                        I10.t(objA34);
                    }
                    c2388m = (C2388m) objA34;
                    z13 = false;
                    I10.Y(false);
                }
                I10.Y(z13);
                bVar2 = (com.apple.android.medialibrary.playlist.events.b) interfaceC7000t0C4.getValue();
                I10.P(620088213);
                if (bVar2 == null) {
                    r11 = this;
                    z14 = false;
                } else {
                    I10.P(-84830601);
                    r10 = this;
                    zC = I10.C(r10);
                    objA = I10.A();
                    if (zC || objA == obj) {
                        objA = new C1131j(r10, 3);
                        I10.t(objA);
                    }
                    z14 = false;
                    I10.Y(false);
                    r10.s1(bVar2, (p308oi.a) objA, I10, (i20 << 6) & 896);
                    Unit unit2 = Unit.f62964a;
                    r11 = r10;
                }
                I10.Y(z14);
                I10.P(620117086);
                if (((Boolean) interfaceC7000t0C3.getValue()).booleanValue()) {
                    Long lValueOf = Long.valueOf(r11.A1().getPid());
                    I10.P(620099407);
                    zC2 = I10.C(r11);
                    objA2 = I10.A();
                    if (zC2 || objA2 == obj) {
                        objA2 = new D1.g(r11, 5);
                        I10.t(objA2);
                    }
                    I10.Y(false);
                    p506z0.V.c(lValueOf, (p308oi.l) objA2, I10);
                    if (r11.A1().getPlaylistEditSession() == null) {
                        r12 = r11;
                        r13 = I10;
                        i12 = 1;
                    } else {
                        String str3 = (String) p333q3.b.c(r11.A1().getAnthemUpdate(), I10).getValue();
                        I10.P(-84811896);
                        zC3 = I10.C(r11);
                        objA3 = I10.A();
                        if (zC3 || objA3 == obj) {
                            objA3 = new C2064g0(r11, 1);
                            I10.t(objA3);
                        }
                        I10.Y(false);
                        p506z0.V.c(str3, (p308oi.l) objA3, I10);
                        I10.P(-84806950);
                        objA4 = I10.A();
                        if (objA4 == obj) {
                            objA4 = new p506z0.A0(0);
                            I10.t(objA4);
                        }
                        toolbarHeightInPx = (InterfaceC6996r0) objA4;
                        objD = J3.C.d(-84796838, I10, false);
                        if (objD == obj) {
                            objD = new p506z0.A0(0);
                            I10.t(objD);
                        }
                        interfaceC6996r0 = (InterfaceC6996r0) objD;
                        I10.Y(false);
                        InterfaceC7000t0 interfaceC7000t0C8 = C4.f.c(r11.A1().getNumOfItemsInSession(), I10);
                        p506z0.E1 e11 = Rb.n.f17008c;
                        float f29 = ((p036bc.l) I10.y(e11)).f35833s;
                        float f30 = ((p036bc.l) I10.y(e11)).w;
                        InterfaceC5645a1 interfaceC5645a1 = (InterfaceC5645a1) I10.y(C5675o0.f67973p);
                        focusManager = (InterfaceC2347o) I10.y(C5675o0.f67967i);
                        int iIntValue = ((Number) interfaceC7000t0C8.getValue()).intValue();
                        playlistEditSession = r11.A1().getPlaylistEditSession();
                        if (playlistEditSession != null) {
                            boolValueOf = Boolean.valueOf(playlistEditSession.B());
                        } else {
                            boolValueOf = null;
                        }
                        playlistEditSession2 = r11.A1().getPlaylistEditSession();
                        if (playlistEditSession2 != null) {
                            boolValueOf2 = Boolean.valueOf(playlistEditSession2.p());
                        } else {
                            boolValueOf2 = null;
                        }
                        C2389n c2389n2 = c2389n;
                        I10.P(-84770960);
                        zE = I10.e(iIntValue) | I10.O(boolValueOf) | I10.O(boolValueOf2);
                        objA5 = I10.A();
                        if (zE || objA5 == obj) {
                            objA5 = C4.f.h(Boolean.valueOf(r11.A1().hideUndoRedoButtons()));
                            I10.t(objA5);
                        }
                        InterfaceC7000t0 interfaceC7000t7 = (InterfaceC7000t0) objA5;
                        I10.Y(false);
                        com.apple.android.music.collection.mediaapi.viewmodel.j jVar = (com.apple.android.music.collection.mediaapi.viewmodel.j) interfaceC7000t0C6.getValue();
                        I10.P(-84762583);
                        zO = I10.O(jVar);
                        objA6 = I10.A();
                        if (zO || objA6 == obj) {
                            objA6 = C4.f.h(Boolean.valueOf(Ta.a0.d((com.apple.android.music.collection.mediaapi.viewmodel.j) interfaceC7000t0C6.getValue())));
                            I10.t(objA6);
                        }
                        InterfaceC7000t0 interfaceC7000t8 = (InterfaceC7000t0) objA6;
                        I10.Y(false);
                        InterfaceC7000t0 interfaceC7000t0B1 = B1(I10);
                        c1812wG = E1.M.g(r11);
                        C1808s c1808sU = c1812wG.f14735b.f16894f.u();
                        I10.P(-84751809);
                        zO2 = I10.O(c1808sU);
                        Object objA35 = I10.A();
                        r14 = objA35;
                        if (zO2 || objA35 == obj) {
                            try {
                                E10 = c1812wG.f14735b.e(R.id.action_new_playlist);
                            } catch (Exception unused) {
                                E10 = r11;
                            }
                            I10.t(E10);
                            r14 = E10;
                        }
                        ?? r17 = r14;
                        I10.Y(false);
                        viewModelStoreOwner = (androidx.lifecycle.g0) r17;
                        Boolean bool = (Boolean) interfaceC7000t0B1.getValue();
                        zBooleanValue = bool.booleanValue();
                        I10.P(-84725093);
                        objA7 = I10.A();
                        if (objA7 == obj) {
                            objA7 = new F7.l(interfaceC6996r0, 5);
                            I10.t(objA7);
                        }
                        aVar = (p308oi.a) objA7;
                        I10.Y(false);
                        float f31 = C4117p0.f50993a;
                        kotlin.jvm.internal.l.g(viewModelStoreOwner, "viewModelStoreOwner");
                        kotlin.jvm.internal.l.g(toolbarHeightInPx, "toolbarHeightInPx");
                        kotlin.jvm.internal.l.g(focusManager, "focusManager");
                        I10.P(-1693707757);
                        cVar = (O1.c) I10.y(C5675o0.f67966h);
                        if (viewModelStoreOwner instanceof InterfaceC2919q) {
                            defaultViewModelCreationExtras = ((InterfaceC2919q) viewModelStoreOwner).getDefaultViewModelCreationExtras();
                        } else {
                            defaultViewModelCreationExtras = p374s3.a.C0822a.f75177b;
                        }
                        ?? r18 = (PlaylistEditViewModel) p393t3.b.a(kotlin.jvm.internal.G.f62970a.b(PlaylistEditViewModel.class), viewModelStoreOwner, defaultViewModelCreationExtras, I10);
                        zIsEmptyState = r18.isEmptyState(I10, 0);
                        zIsAnthemEnabled = r18.isAnthemEnabled();
                        interfaceC7000t0C = C4.f.c(r18.getEditState(), I10);
                        interfaceC7000t0C2 = p333q3.b.c(r18.getAnthemUpdate(), I10);
                        Unit unit3 = Unit.f62964a;
                        I10.P(-1864985151);
                        zC4 = I10.c(zBooleanValue) | I10.C(focusManager);
                        objA8 = I10.A();
                        if (zC4 || objA8 == obj) {
                            objA8 = new C4109l0(zBooleanValue, focusManager, null);
                            I10.t(objA8);
                        }
                        I10.J();
                        p506z0.V.g(unit3, (p308oi.p) objA8, I10);
                        I10.P(-1864976784);
                        objA9 = I10.A();
                        if (objA9 == obj) {
                            if (zIsAnthemEnabled || !zIsNaN) {
                                f15 = 0;
                            } else {
                                f15 = C4117p0.f50994b;
                            }
                            O1.f fVar3 = new O1.f(f15);
                            I10.t(fVar3);
                            objA9 = fVar3;
                        }
                        f12 = ((O1.f) objA9).f14397a;
                        I10.J();
                        WeakHashMap<View, S.w1> weakHashMap = S.w1.f18866x;
                        i14 = S.w1.a.c(I10).f18871e.e().f65673d;
                        Object[] objArr = new Object[0];
                        I10.P(-1864964207);
                        objA10 = I10.A();
                        if (objA10 == obj) {
                            objA10 = new Sa.F(3);
                            I10.t(objA10);
                        }
                        I10.J();
                        interfaceC7000t0 = (InterfaceC7000t0) L0.d.d(objArr, (p308oi.a) objA10, I10, 48);
                        enumC4126u0 = EnumC4126u0.COLLAPSED;
                        I10.P(-1864959383);
                        zO3 = I10.O(cVar) | I10.e(i14);
                        objA11 = I10.A();
                        if (zO3 || objA11 == obj) {
                            objA11 = new p308oi.a() { // from class: com.apple.android.music.ui.modal.d0
                                @Override // p308oi.a
                                public final Object invoke() {
                                    float fQ1 = 0;
                                    float f32 = f12;
                                    int iA2 = O1.f.a(f32, fQ1);
                                    O1.c cVar2 = cVar;
                                    if (iA2 > 0) {
                                        fQ1 = cVar2.q1(((Number) aVar.invoke()).intValue());
                                    }
                                    return new O1.f(cVar2.q1(i14) + f32 + fQ1);
                                }
                            };
                            I10.t(objA11);
                        }
                        p308oi.a aVar3 = (p308oi.a) objA11;
                        I10.J();
                        I10.P(-1864944484);
                        zO4 = I10.O(cVar);
                        objA12 = I10.A();
                        if (zO4 || objA12 == obj) {
                            objA12 = new C3095i(cVar, 3, toolbarHeightInPx);
                            I10.t(objA12);
                        }
                        p308oi.a expandedHeight = (p308oi.a) objA12;
                        I10.J();
                        I10.P(-1864940342);
                        zC5 = I10.c(zBooleanValue);
                        objA13 = I10.A();
                        if (zC5 || objA13 == obj) {
                            objA13 = new C4095e0(zBooleanValue);
                            I10.t(objA13);
                        }
                        p308oi.a aVar4 = (p308oi.a) objA13;
                        I10.J();
                        I10.P(-1864938732);
                        zO5 = I10.O(interfaceC7000t0) | I10.O(interfaceC7000t0C);
                        objA14 = I10.A();
                        if (zO5 || objA14 == obj) {
                            objA14 = new C3096j(interfaceC7000t0, interfaceC7000t0C);
                            I10.t(objA14);
                        }
                        I10.J();
                        kotlin.jvm.internal.l.g(expandedHeight, "expandedHeight");
                        I10.P(940054238);
                        f13 = ((O1.f) aVar3.invoke()).f14397a;
                        f14 = ((O1.f) expandedHeight.invoke()).f14397a;
                        interfaceC7000t0J = C4.f.j(((p308oi.a) objA14).invoke(), I10);
                        interfaceC7000t0J2 = C4.f.j(aVar4.invoke(), I10);
                        I10.P(-406972586);
                        objA15 = I10.A();
                        if (objA15 == obj) {
                            objA15 = C4.f.h(enumC4126u0);
                            I10.t(objA15);
                        }
                        interfaceC7000t1 = (InterfaceC7000t0) objA15;
                        I10.J();
                        fVar = new O1.f(f13);
                        fVar2 = new O1.f(f14);
                        k1Var = I10.f86127G;
                        i15 = k1Var.f86055g;
                        if (i15 < k1Var.f86056h) {
                            objP = k1Var.p(i15, k1Var.f86050b);
                        } else {
                            objP = null;
                        }
                        objD2 = C7001u.d(objP, fVar, fVar2);
                        if (objD2 == null) {
                            objD2 = new C6963d0(fVar, fVar2);
                        }
                        I10.F(-406969900, objD2);
                        EnumC4126u0 enumC4126u1 = (EnumC4126u0) interfaceC7000t1.getValue();
                        I.R0 r0F = C1251m.f(BR.isSeeAllInvisible, 0, I.D.f6597d, 2);
                        I10.P(-406965257);
                        zD = I10.d(f13) | I10.d(f14);
                        objA16 = I10.A();
                        if (zD || objA16 == obj) {
                            objA16 = new p308oi.l() { // from class: com.apple.android.music.ui.modal.g0
                                @Override // p308oi.l
                                public final Object invoke(Object obj2) {
                                    p482xh.W rememberBottomSheetState = (p482xh.W) obj2;
                                    kotlin.jvm.internal.l.g(rememberBottomSheetState, "$this$rememberBottomSheetState");
                                    EnumC4126u0 enumC4126u2 = EnumC4126u0.COLLAPSED;
                                    int i25 = rememberBottomSheetState.f83986a;
                                    O1.c cVar2 = rememberBottomSheetState.f83987b;
                                    rememberBottomSheetState.a(enumC4126u2, i25 - cVar2.A1(f13));
                                    rememberBottomSheetState.a(EnumC4126u0.HALF_EXPANDED, i25 - cVar2.A1(C4117p0.f50993a));
                                    rememberBottomSheetState.a(EnumC4126u0.EXPANDED, cVar2.A1(f14));
                                    return Unit.f62964a;
                                }
                            };
                            I10.t(objA16);
                        }
                        p308oi.l lVar = (p308oi.l) objA16;
                        I10.J();
                        I10.P(-406956587);
                        zO6 = I10.O(interfaceC7000t0J) | I10.O(interfaceC7000t0J2);
                        objA17 = I10.A();
                        if (zO6 || objA17 == obj) {
                            objA17 = new C4101h0(interfaceC7000t0J, 0, interfaceC7000t0J2);
                            I10.t(objA17);
                        }
                        I10.J();
                        i16 = 5;
                        qK = O2.j.k(enumC4126u1, lVar, r0F, (p308oi.p) objA17, I10, 12);
                        I10.P(-406943669);
                        zO7 = I10.O(qK);
                        objA18 = I10.A();
                        if (zO7 || objA18 == obj) {
                            objA18 = new C4107k0(qK, interfaceC7000t1, null);
                            I10.t(objA18);
                        }
                        I10.J();
                        p506z0.V.g(qK, (p308oi.p) objA18, I10);
                        I10.M();
                        I10.J();
                        com.apple.android.music.collection.mediaapi.viewmodel.j jVar2 = (com.apple.android.music.collection.mediaapi.viewmodel.j) interfaceC7000t0C.getValue();
                        I10.P(-1864927956);
                        zO8 = I10.O(interfaceC7000t0C) | I10.O(qK) | I10.O(interfaceC7000t0);
                        objA19 = I10.A();
                        if (zO8 || objA19 == obj) {
                            objA19 = new C4111m0(qK, interfaceC7000t0, interfaceC7000t0C, null);
                            I10.t(objA19);
                        }
                        I10.J();
                        p506z0.V.g(jVar2, (p308oi.p) objA19, I10);
                        interfaceC7000t0J3 = C4.f.j(qK, I10);
                        Object[] objArr2 = new Object[0];
                        I10.P(-1864905423);
                        objA20 = I10.A();
                        if (objA20 == obj) {
                            objA20 = new C1132k(i16);
                            I10.t(objA20);
                        }
                        I10.J();
                        interfaceC7000t2 = (InterfaceC7000t0) L0.d.d(objArr2, (p308oi.a) objA20, I10, 48);
                        Boolean boolValueOf3 = Boolean.valueOf(zIsEmptyState);
                        String str4 = (String) interfaceC7000t0C2.getValue();
                        Boolean boolValueOf4 = Boolean.valueOf(zIsNaN);
                        I10.P(-1864901621);
                        zC6 = I10.c(zIsEmptyState) | I10.O(interfaceC7000t0C2) | I10.c(zIsNaN) | I10.O(interfaceC7000t2) | I10.O(interfaceC7000t0J3);
                        objA21 = I10.A();
                        if (!zC6 || objA21 == obj) {
                            z15 = zIsNaN;
                            objA21 = new C4113n0(zIsEmptyState, z15, interfaceC7000t2, interfaceC7000t0C2, interfaceC7000t0J3, null);
                            interfaceC7000t3 = interfaceC7000t0J3;
                            I10.t(objA21);
                        } else {
                            z15 = zIsNaN;
                            interfaceC7000t3 = interfaceC7000t0J3;
                        }
                        I10.J();
                        p506z0.V.e(boolValueOf3, str4, boolValueOf4, (p308oi.p) objA21, I10);
                        I10.P(-1864885181);
                        zC7 = I10.c(zBooleanValue) | I10.O(interfaceC7000t3);
                        objA22 = I10.A();
                        if (zC7 || objA22 == obj) {
                            objA22 = new C4115o0(zBooleanValue, interfaceC7000t3, null);
                            I10.t(objA22);
                        }
                        I10.J();
                        p506z0.V.g(bool, (p308oi.p) objA22, I10);
                        com.apple.android.music.ui.modal.Y0 y10 = new com.apple.android.music.ui.modal.Y0(qK, interfaceC7000t0);
                        I10.J();
                        I10.P(-84720870);
                        zC8 = I10.C(r11);
                        objA23 = I10.A();
                        if (zC8 || objA23 == obj) {
                            objA23 = new F7.m(r11, 4);
                            I10.t(objA23);
                        }
                        p308oi.a aVar5 = (p308oi.a) objA23;
                        I10.Y(false);
                        I10.P(-84718584);
                        zO9 = I10.O(interfaceC7000t0C7);
                        objA24 = I10.A();
                        if (zO9 || objA24 == obj) {
                            objA24 = new d(interfaceC7000t0C7);
                            I10.t(objA24);
                        }
                        I10.Y(false);
                        ?? r19 = r11;
                        e eVar = new e(r17, r19, y10, toolbarHeightInPx, c2392q, rVar2, c2389n2, c2388m, f29, interfaceC5645a1, focusManager, z15, interfaceC7000t5, interfaceC7000t6, iA, interfaceC6996r0, g10, interfaceC7000t7, interfaceC7000t8, interfaceC7000t0C8, interfaceC7000t4, i22, i21, f30);
                        ?? r20 = I10;
                        i12 = 1;
                        Ua.X.b(aVar5, (p308oi.a) objA24, H0.i.c(104789630, true, eVar, r20), r20, BR.showDescription);
                        r12 = r19;
                        r13 = r20;
                    }
                } else {
                    r12 = r11;
                    r13 = I10;
                    i12 = 1;
                }
                i13 = 0;
                r13.Y(false);
                r16 = r12;
                r15 = r13;
                if (((Boolean) interfaceC7000t4.getValue()).booleanValue()) {
                    Sb.E1.a(null, r13, 0, i12);
                    r16 = r12;
                    r15 = r13;
                }
            } else {
                f10 = 1.0f;
            }
            str2 = "density";
            interfaceC7000t0C4 = interfaceC7000t0C4;
            interfaceC7000t0C6 = interfaceC7000t0C6;
            z11 = false;
            f11 = 0.25f;
            c2389n = null;
            I10.Y(z11);
            I10.P(620065622);
            n0Var = (Ta.n0) interfaceC7000t0C5.getValue();
            bVar = Ta.n0.b.f21362a;
            if (kotlin.jvm.internal.l.c(n0Var, bVar)) {
                str = str2;
                z12 = false;
                c2392q = null;
            } else {
                str = str2;
                z12 = false;
                c2392q = null;
            }
            I10.Y(z12);
            I10.P(620077244);
            if (kotlin.jvm.internal.l.c((Ta.n0) interfaceC7000t0C5.getValue(), bVar)) {
                z13 = false;
                c2388m = null;
            } else {
                z13 = false;
                c2388m = null;
            }
            I10.Y(z13);
            bVar2 = (com.apple.android.medialibrary.playlist.events.b) interfaceC7000t0C4.getValue();
            I10.P(620088213);
            if (bVar2 == null) {
                r11 = this;
                z14 = false;
            } else {
                I10.P(-84830601);
                r10 = this;
                zC = I10.C(r10);
                objA = I10.A();
                if (zC) {
                    objA = new C1131j(r10, 3);
                    I10.t(objA);
                } else {
                    objA = new C1131j(r10, 3);
                    I10.t(objA);
                }
                z14 = false;
                I10.Y(false);
                r10.s1(bVar2, (p308oi.a) objA, I10, (i20 << 6) & 896);
                Unit unit4 = Unit.f62964a;
                r11 = r10;
            }
            I10.Y(z14);
            I10.P(620117086);
            if (((Boolean) interfaceC7000t0C3.getValue()).booleanValue()) {
                Long lValueOf2 = Long.valueOf(r11.A1().getPid());
                I10.P(620099407);
                zC2 = I10.C(r11);
                objA2 = I10.A();
                if (zC2) {
                    objA2 = new D1.g(r11, 5);
                    I10.t(objA2);
                } else {
                    objA2 = new D1.g(r11, 5);
                    I10.t(objA2);
                }
                I10.Y(false);
                p506z0.V.c(lValueOf2, (p308oi.l) objA2, I10);
                if (r11.A1().getPlaylistEditSession() == null) {
                    r12 = r11;
                    r13 = I10;
                    i12 = 1;
                } else {
                    String str5 = (String) p333q3.b.c(r11.A1().getAnthemUpdate(), I10).getValue();
                    I10.P(-84811896);
                    zC3 = I10.C(r11);
                    objA3 = I10.A();
                    if (zC3) {
                        objA3 = new C2064g0(r11, 1);
                        I10.t(objA3);
                    } else {
                        objA3 = new C2064g0(r11, 1);
                        I10.t(objA3);
                    }
                    I10.Y(false);
                    p506z0.V.c(str5, (p308oi.l) objA3, I10);
                    I10.P(-84806950);
                    objA4 = I10.A();
                    if (objA4 == obj) {
                        objA4 = new p506z0.A0(0);
                        I10.t(objA4);
                    }
                    toolbarHeightInPx = (InterfaceC6996r0) objA4;
                    objD = J3.C.d(-84796838, I10, false);
                    if (objD == obj) {
                        objD = new p506z0.A0(0);
                        I10.t(objD);
                    }
                    interfaceC6996r0 = (InterfaceC6996r0) objD;
                    I10.Y(false);
                    InterfaceC7000t0 interfaceC7000t0C9 = C4.f.c(r11.A1().getNumOfItemsInSession(), I10);
                    p506z0.E1 e12 = Rb.n.f17008c;
                    float f210 = ((p036bc.l) I10.y(e12)).f35833s;
                    float f32 = ((p036bc.l) I10.y(e12)).w;
                    InterfaceC5645a1 interfaceC5645a2 = (InterfaceC5645a1) I10.y(C5675o0.f67973p);
                    focusManager = (InterfaceC2347o) I10.y(C5675o0.f67967i);
                    int iIntValue2 = ((Number) interfaceC7000t0C9.getValue()).intValue();
                    playlistEditSession = r11.A1().getPlaylistEditSession();
                    if (playlistEditSession != null) {
                        boolValueOf = Boolean.valueOf(playlistEditSession.B());
                    } else {
                        boolValueOf = null;
                    }
                    playlistEditSession2 = r11.A1().getPlaylistEditSession();
                    if (playlistEditSession2 != null) {
                        boolValueOf2 = Boolean.valueOf(playlistEditSession2.p());
                    } else {
                        boolValueOf2 = null;
                    }
                    C2389n c2389n3 = c2389n;
                    I10.P(-84770960);
                    zE = I10.e(iIntValue2) | I10.O(boolValueOf) | I10.O(boolValueOf2);
                    objA5 = I10.A();
                    if (zE) {
                        objA5 = C4.f.h(Boolean.valueOf(r11.A1().hideUndoRedoButtons()));
                        I10.t(objA5);
                    } else {
                        objA5 = C4.f.h(Boolean.valueOf(r11.A1().hideUndoRedoButtons()));
                        I10.t(objA5);
                    }
                    InterfaceC7000t0 interfaceC7000t9 = (InterfaceC7000t0) objA5;
                    I10.Y(false);
                    com.apple.android.music.collection.mediaapi.viewmodel.j jVar3 = (com.apple.android.music.collection.mediaapi.viewmodel.j) interfaceC7000t0C6.getValue();
                    I10.P(-84762583);
                    zO = I10.O(jVar3);
                    objA6 = I10.A();
                    if (zO) {
                        objA6 = C4.f.h(Boolean.valueOf(Ta.a0.d((com.apple.android.music.collection.mediaapi.viewmodel.j) interfaceC7000t0C6.getValue())));
                        I10.t(objA6);
                    } else {
                        objA6 = C4.f.h(Boolean.valueOf(Ta.a0.d((com.apple.android.music.collection.mediaapi.viewmodel.j) interfaceC7000t0C6.getValue())));
                        I10.t(objA6);
                    }
                    InterfaceC7000t0 interfaceC7000t10 = (InterfaceC7000t0) objA6;
                    I10.Y(false);
                    InterfaceC7000t0 interfaceC7000t0B2 = B1(I10);
                    c1812wG = E1.M.g(r11);
                    C1808s c1808sU2 = c1812wG.f14735b.f16894f.u();
                    I10.P(-84751809);
                    zO2 = I10.O(c1808sU2);
                    Object objA36 = I10.A();
                    r14 = objA36;
                    if (zO2) {
                        E10 = c1812wG.f14735b.e(R.id.action_new_playlist);
                        I10.t(E10);
                        r14 = E10;
                    } else {
                        E10 = c1812wG.f14735b.e(R.id.action_new_playlist);
                        I10.t(E10);
                        r14 = E10;
                    }
                    ?? r110 = r14;
                    I10.Y(false);
                    viewModelStoreOwner = (androidx.lifecycle.g0) r110;
                    Boolean bool2 = (Boolean) interfaceC7000t0B2.getValue();
                    zBooleanValue = bool2.booleanValue();
                    I10.P(-84725093);
                    objA7 = I10.A();
                    if (objA7 == obj) {
                        objA7 = new F7.l(interfaceC6996r0, 5);
                        I10.t(objA7);
                    }
                    aVar = (p308oi.a) objA7;
                    I10.Y(false);
                    float f33 = C4117p0.f50993a;
                    kotlin.jvm.internal.l.g(viewModelStoreOwner, "viewModelStoreOwner");
                    kotlin.jvm.internal.l.g(toolbarHeightInPx, "toolbarHeightInPx");
                    kotlin.jvm.internal.l.g(focusManager, "focusManager");
                    I10.P(-1693707757);
                    cVar = (O1.c) I10.y(C5675o0.f67966h);
                    if (viewModelStoreOwner instanceof InterfaceC2919q) {
                        defaultViewModelCreationExtras = ((InterfaceC2919q) viewModelStoreOwner).getDefaultViewModelCreationExtras();
                    } else {
                        defaultViewModelCreationExtras = p374s3.a.C0822a.f75177b;
                    }
                    ?? r111 = (PlaylistEditViewModel) p393t3.b.a(kotlin.jvm.internal.G.f62970a.b(PlaylistEditViewModel.class), viewModelStoreOwner, defaultViewModelCreationExtras, I10);
                    zIsEmptyState = r111.isEmptyState(I10, 0);
                    zIsAnthemEnabled = r111.isAnthemEnabled();
                    interfaceC7000t0C = C4.f.c(r111.getEditState(), I10);
                    interfaceC7000t0C2 = p333q3.b.c(r111.getAnthemUpdate(), I10);
                    Unit unit5 = Unit.f62964a;
                    I10.P(-1864985151);
                    zC4 = I10.c(zBooleanValue) | I10.C(focusManager);
                    objA8 = I10.A();
                    if (zC4) {
                        objA8 = new C4109l0(zBooleanValue, focusManager, null);
                        I10.t(objA8);
                    } else {
                        objA8 = new C4109l0(zBooleanValue, focusManager, null);
                        I10.t(objA8);
                    }
                    I10.J();
                    p506z0.V.g(unit5, (p308oi.p) objA8, I10);
                    I10.P(-1864976784);
                    objA9 = I10.A();
                    if (objA9 == obj) {
                        if (zIsAnthemEnabled) {
                            f15 = 0;
                        } else {
                            f15 = 0;
                        }
                        O1.f fVar4 = new O1.f(f15);
                        I10.t(fVar4);
                        objA9 = fVar4;
                    }
                    f12 = ((O1.f) objA9).f14397a;
                    I10.J();
                    WeakHashMap<View, S.w1> weakHashMap2 = S.w1.f18866x;
                    i14 = S.w1.a.c(I10).f18871e.e().f65673d;
                    Object[] objArr3 = new Object[0];
                    I10.P(-1864964207);
                    objA10 = I10.A();
                    if (objA10 == obj) {
                        objA10 = new Sa.F(3);
                        I10.t(objA10);
                    }
                    I10.J();
                    interfaceC7000t0 = (InterfaceC7000t0) L0.d.d(objArr3, (p308oi.a) objA10, I10, 48);
                    enumC4126u0 = EnumC4126u0.COLLAPSED;
                    I10.P(-1864959383);
                    zO3 = I10.O(cVar) | I10.e(i14);
                    objA11 = I10.A();
                    if (zO3) {
                        objA11 = new p308oi.a() { // from class: com.apple.android.music.ui.modal.d0
                            @Override // p308oi.a
                            public final Object invoke() {
                                float fQ1 = 0;
                                float f34 = f12;
                                int iA2 = O1.f.a(f34, fQ1);
                                O1.c cVar2 = cVar;
                                if (iA2 > 0) {
                                    fQ1 = cVar2.q1(((Number) aVar.invoke()).intValue());
                                }
                                return new O1.f(cVar2.q1(i14) + f34 + fQ1);
                            }
                        };
                        I10.t(objA11);
                    } else {
                        objA11 = new p308oi.a() { // from class: com.apple.android.music.ui.modal.d0
                            @Override // p308oi.a
                            public final Object invoke() {
                                float fQ1 = 0;
                                float f34 = f12;
                                int iA2 = O1.f.a(f34, fQ1);
                                O1.c cVar2 = cVar;
                                if (iA2 > 0) {
                                    fQ1 = cVar2.q1(((Number) aVar.invoke()).intValue());
                                }
                                return new O1.f(cVar2.q1(i14) + f34 + fQ1);
                            }
                        };
                        I10.t(objA11);
                    }
                    p308oi.a aVar6 = (p308oi.a) objA11;
                    I10.J();
                    I10.P(-1864944484);
                    zO4 = I10.O(cVar);
                    objA12 = I10.A();
                    if (zO4) {
                        objA12 = new C3095i(cVar, 3, toolbarHeightInPx);
                        I10.t(objA12);
                    } else {
                        objA12 = new C3095i(cVar, 3, toolbarHeightInPx);
                        I10.t(objA12);
                    }
                    p308oi.a expandedHeight2 = (p308oi.a) objA12;
                    I10.J();
                    I10.P(-1864940342);
                    zC5 = I10.c(zBooleanValue);
                    objA13 = I10.A();
                    if (zC5) {
                        objA13 = new C4095e0(zBooleanValue);
                        I10.t(objA13);
                    } else {
                        objA13 = new C4095e0(zBooleanValue);
                        I10.t(objA13);
                    }
                    p308oi.a aVar7 = (p308oi.a) objA13;
                    I10.J();
                    I10.P(-1864938732);
                    zO5 = I10.O(interfaceC7000t0) | I10.O(interfaceC7000t0C);
                    objA14 = I10.A();
                    if (zO5) {
                        objA14 = new C3096j(interfaceC7000t0, interfaceC7000t0C);
                        I10.t(objA14);
                    } else {
                        objA14 = new C3096j(interfaceC7000t0, interfaceC7000t0C);
                        I10.t(objA14);
                    }
                    I10.J();
                    kotlin.jvm.internal.l.g(expandedHeight2, "expandedHeight");
                    I10.P(940054238);
                    f13 = ((O1.f) aVar6.invoke()).f14397a;
                    f14 = ((O1.f) expandedHeight2.invoke()).f14397a;
                    interfaceC7000t0J = C4.f.j(((p308oi.a) objA14).invoke(), I10);
                    interfaceC7000t0J2 = C4.f.j(aVar7.invoke(), I10);
                    I10.P(-406972586);
                    objA15 = I10.A();
                    if (objA15 == obj) {
                        objA15 = C4.f.h(enumC4126u0);
                        I10.t(objA15);
                    }
                    interfaceC7000t1 = (InterfaceC7000t0) objA15;
                    I10.J();
                    fVar = new O1.f(f13);
                    fVar2 = new O1.f(f14);
                    k1Var = I10.f86127G;
                    i15 = k1Var.f86055g;
                    if (i15 < k1Var.f86056h) {
                        objP = k1Var.p(i15, k1Var.f86050b);
                    } else {
                        objP = null;
                    }
                    objD2 = C7001u.d(objP, fVar, fVar2);
                    if (objD2 == null) {
                        objD2 = new C6963d0(fVar, fVar2);
                    }
                    I10.F(-406969900, objD2);
                    EnumC4126u0 enumC4126u2 = (EnumC4126u0) interfaceC7000t1.getValue();
                    I.R0 r0F2 = C1251m.f(BR.isSeeAllInvisible, 0, I.D.f6597d, 2);
                    I10.P(-406965257);
                    zD = I10.d(f13) | I10.d(f14);
                    objA16 = I10.A();
                    if (zD) {
                        objA16 = new p308oi.l() { // from class: com.apple.android.music.ui.modal.g0
                            @Override // p308oi.l
                            public final Object invoke(Object obj2) {
                                p482xh.W rememberBottomSheetState = (p482xh.W) obj2;
                                kotlin.jvm.internal.l.g(rememberBottomSheetState, "$this$rememberBottomSheetState");
                                EnumC4126u0 enumC4126u3 = EnumC4126u0.COLLAPSED;
                                int i25 = rememberBottomSheetState.f83986a;
                                O1.c cVar2 = rememberBottomSheetState.f83987b;
                                rememberBottomSheetState.a(enumC4126u3, i25 - cVar2.A1(f13));
                                rememberBottomSheetState.a(EnumC4126u0.HALF_EXPANDED, i25 - cVar2.A1(C4117p0.f50993a));
                                rememberBottomSheetState.a(EnumC4126u0.EXPANDED, cVar2.A1(f14));
                                return Unit.f62964a;
                            }
                        };
                        I10.t(objA16);
                    } else {
                        objA16 = new p308oi.l() { // from class: com.apple.android.music.ui.modal.g0
                            @Override // p308oi.l
                            public final Object invoke(Object obj2) {
                                p482xh.W rememberBottomSheetState = (p482xh.W) obj2;
                                kotlin.jvm.internal.l.g(rememberBottomSheetState, "$this$rememberBottomSheetState");
                                EnumC4126u0 enumC4126u3 = EnumC4126u0.COLLAPSED;
                                int i25 = rememberBottomSheetState.f83986a;
                                O1.c cVar2 = rememberBottomSheetState.f83987b;
                                rememberBottomSheetState.a(enumC4126u3, i25 - cVar2.A1(f13));
                                rememberBottomSheetState.a(EnumC4126u0.HALF_EXPANDED, i25 - cVar2.A1(C4117p0.f50993a));
                                rememberBottomSheetState.a(EnumC4126u0.EXPANDED, cVar2.A1(f14));
                                return Unit.f62964a;
                            }
                        };
                        I10.t(objA16);
                    }
                    p308oi.l lVar2 = (p308oi.l) objA16;
                    I10.J();
                    I10.P(-406956587);
                    zO6 = I10.O(interfaceC7000t0J) | I10.O(interfaceC7000t0J2);
                    objA17 = I10.A();
                    if (zO6) {
                        objA17 = new C4101h0(interfaceC7000t0J, 0, interfaceC7000t0J2);
                        I10.t(objA17);
                    } else {
                        objA17 = new C4101h0(interfaceC7000t0J, 0, interfaceC7000t0J2);
                        I10.t(objA17);
                    }
                    I10.J();
                    i16 = 5;
                    qK = O2.j.k(enumC4126u2, lVar2, r0F2, (p308oi.p) objA17, I10, 12);
                    I10.P(-406943669);
                    zO7 = I10.O(qK);
                    objA18 = I10.A();
                    if (zO7) {
                        objA18 = new C4107k0(qK, interfaceC7000t1, null);
                        I10.t(objA18);
                    } else {
                        objA18 = new C4107k0(qK, interfaceC7000t1, null);
                        I10.t(objA18);
                    }
                    I10.J();
                    p506z0.V.g(qK, (p308oi.p) objA18, I10);
                    I10.M();
                    I10.J();
                    com.apple.android.music.collection.mediaapi.viewmodel.j jVar4 = (com.apple.android.music.collection.mediaapi.viewmodel.j) interfaceC7000t0C.getValue();
                    I10.P(-1864927956);
                    zO8 = I10.O(interfaceC7000t0C) | I10.O(qK) | I10.O(interfaceC7000t0);
                    objA19 = I10.A();
                    if (zO8) {
                        objA19 = new C4111m0(qK, interfaceC7000t0, interfaceC7000t0C, null);
                        I10.t(objA19);
                    } else {
                        objA19 = new C4111m0(qK, interfaceC7000t0, interfaceC7000t0C, null);
                        I10.t(objA19);
                    }
                    I10.J();
                    p506z0.V.g(jVar4, (p308oi.p) objA19, I10);
                    interfaceC7000t0J3 = C4.f.j(qK, I10);
                    Object[] objArr4 = new Object[0];
                    I10.P(-1864905423);
                    objA20 = I10.A();
                    if (objA20 == obj) {
                        objA20 = new C1132k(i16);
                        I10.t(objA20);
                    }
                    I10.J();
                    interfaceC7000t2 = (InterfaceC7000t0) L0.d.d(objArr4, (p308oi.a) objA20, I10, 48);
                    Boolean boolValueOf5 = Boolean.valueOf(zIsEmptyState);
                    String str6 = (String) interfaceC7000t0C2.getValue();
                    Boolean boolValueOf6 = Boolean.valueOf(zIsNaN);
                    I10.P(-1864901621);
                    zC6 = I10.c(zIsEmptyState) | I10.O(interfaceC7000t0C2) | I10.c(zIsNaN) | I10.O(interfaceC7000t2) | I10.O(interfaceC7000t0J3);
                    objA21 = I10.A();
                    if (zC6) {
                        z15 = zIsNaN;
                        objA21 = new C4113n0(zIsEmptyState, z15, interfaceC7000t2, interfaceC7000t0C2, interfaceC7000t0J3, null);
                        interfaceC7000t3 = interfaceC7000t0J3;
                        I10.t(objA21);
                    } else {
                        z15 = zIsNaN;
                        objA21 = new C4113n0(zIsEmptyState, z15, interfaceC7000t2, interfaceC7000t0C2, interfaceC7000t0J3, null);
                        interfaceC7000t3 = interfaceC7000t0J3;
                        I10.t(objA21);
                    }
                    I10.J();
                    p506z0.V.e(boolValueOf5, str6, boolValueOf6, (p308oi.p) objA21, I10);
                    I10.P(-1864885181);
                    zC7 = I10.c(zBooleanValue) | I10.O(interfaceC7000t3);
                    objA22 = I10.A();
                    if (zC7) {
                        objA22 = new C4115o0(zBooleanValue, interfaceC7000t3, null);
                        I10.t(objA22);
                    } else {
                        objA22 = new C4115o0(zBooleanValue, interfaceC7000t3, null);
                        I10.t(objA22);
                    }
                    I10.J();
                    p506z0.V.g(bool2, (p308oi.p) objA22, I10);
                    com.apple.android.music.ui.modal.Y0 y11 = new com.apple.android.music.ui.modal.Y0(qK, interfaceC7000t0);
                    I10.J();
                    I10.P(-84720870);
                    zC8 = I10.C(r11);
                    objA23 = I10.A();
                    if (zC8) {
                        objA23 = new F7.m(r11, 4);
                        I10.t(objA23);
                    } else {
                        objA23 = new F7.m(r11, 4);
                        I10.t(objA23);
                    }
                    p308oi.a aVar8 = (p308oi.a) objA23;
                    I10.Y(false);
                    I10.P(-84718584);
                    zO9 = I10.O(interfaceC7000t0C7);
                    objA24 = I10.A();
                    if (zO9) {
                        objA24 = new d(interfaceC7000t0C7);
                        I10.t(objA24);
                    } else {
                        objA24 = new d(interfaceC7000t0C7);
                        I10.t(objA24);
                    }
                    I10.Y(false);
                    ?? r112 = r11;
                    e eVar2 = new e(r110, r112, y11, toolbarHeightInPx, c2392q, rVar2, c2389n3, c2388m, f210, interfaceC5645a2, focusManager, z15, interfaceC7000t5, interfaceC7000t6, iA, interfaceC6996r0, g10, interfaceC7000t9, interfaceC7000t10, interfaceC7000t0C9, interfaceC7000t4, i22, i21, f32);
                    ?? r21 = I10;
                    i12 = 1;
                    Ua.X.b(aVar8, (p308oi.a) objA24, H0.i.c(104789630, true, eVar2, r21), r21, BR.showDescription);
                    r12 = r112;
                    r13 = r21;
                }
            } else {
                r12 = r11;
                r13 = I10;
                i12 = 1;
            }
            i13 = 0;
            r13.Y(false);
            r16 = r12;
            r15 = r13;
            if (((Boolean) interfaceC7000t4.getValue()).booleanValue()) {
                Sb.E1.a(null, r13, 0, i12);
                r16 = r12;
                r15 = r13;
            }
        }
        p506z0.S0 s0A0 = r15.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new V0(i10, i13, r16);
        }
    }

    public final void v1(p308oi.l<? super String, Unit> lVar, int i10, InterfaceC6988n interfaceC6988n, int i11) {
        p308oi.l<? super String, Unit> lVar2;
        int i12;
        C6994q c6994qI = interfaceC6988n.i(-1620170861);
        int i13 = (c6994qI.C(lVar) ? 4 : 2) | i11 | (c6994qI.e(i10) ? 32 : 16) | (c6994qI.C(this) ? 256 : 128);
        if ((i13 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
            lVar2 = lVar;
            i12 = i10;
        } else {
            final InterfaceC7000t0 interfaceC7000t0C = C4.f.c(A1().getRationaleState(), c6994qI);
            final InterfaceC7000t0 interfaceC7000t0C2 = C4.f.c(A1().getEditState(), c6994qI);
            InterfaceC7000t0 interfaceC7000t0C3 = C4.f.c(A1().getMotionEnabled(), c6994qI);
            InterfaceC7000t0 interfaceC7000t0C4 = C4.f.c(A1().getSafetyMessage(), c6994qI);
            c6994qI.P(-1773325364);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = C4.f.f(new p308oi.a() { // from class: com.apple.android.music.collection.mediaapi.fragment.S0
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p308oi.a
                    public final Object invoke() {
                        String str;
                        HashMap<String, String> map = PlaylistEditFragment.f38861e;
                        InterfaceC7000t0 interfaceC7000t0 = interfaceC7000t0C2;
                        return Boolean.valueOf(((((com.apple.android.music.collection.mediaapi.viewmodel.j) interfaceC7000t0.getValue()) != com.apple.android.music.collection.mediaapi.viewmodel.j.LOADED && ((com.apple.android.music.collection.mediaapi.viewmodel.j) interfaceC7000t0.getValue()) != com.apple.android.music.collection.mediaapi.viewmodel.j.REFINING && ((com.apple.android.music.collection.mediaapi.viewmodel.j) interfaceC7000t0.getValue()) != com.apple.android.music.collection.mediaapi.viewmodel.j.IDLE) || (str = (String) interfaceC7000t0C.getValue()) == null || str.length() == 0) ? false : true);
                    }
                });
                c6994qI.t(objA);
            }
            final p506z0.D1 d10 = (p506z0.D1) objA;
            c6994qI.Y(false);
            K6.b bVar = (K6.b) interfaceC7000t0C4.getValue();
            c6994qI.P(-1773314827);
            boolean zO = c6994qI.O(bVar);
            Object objA2 = c6994qI.A();
            if (zO || objA2 == c0912a) {
                objA2 = C4.f.f(new C2314x1(interfaceC7000t0C4, 1));
                c6994qI.t(objA2);
            }
            final p506z0.D1 d11 = (p506z0.D1) objA2;
            Object objD = J3.C.d(-1773311183, c6994qI, false);
            if (objD == c0912a) {
                objD = C4.f.f(new p308oi.a() { // from class: com.apple.android.music.collection.mediaapi.fragment.T0
                    @Override // p308oi.a
                    public final Object invoke() {
                        HashMap<String, String> map = PlaylistEditFragment.f38861e;
                        return Boolean.valueOf(((Boolean) d10.getValue()).booleanValue() || ((Boolean) d11.getValue()).booleanValue());
                    }
                });
                c6994qI.t(objD);
            }
            c6994qI.Y(false);
            lVar2 = lVar;
            i12 = i10;
            p453w7.C.c(H0.i.c(1561452090, true, new h(d10, interfaceC7000t0C, d11, interfaceC7000t0C3), c6994qI), i12, lVar2, H0.i.c(768349309, true, new i(interfaceC7000t0C4, d10), c6994qI), null, ((Boolean) ((p506z0.D1) objD).getValue()).booleanValue(), c6994qI, (i13 & 112) | 3078 | ((i13 << 6) & 896));
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p024b0.X(this, lVar2, i12, i11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:60:0x00fd  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void w1(final boolean z10, final p308oi.l lVar, final Nj.G g10, final boolean z11, final boolean z12, final int i10, final p308oi.l lVar2, final p308oi.l lVar3, final p308oi.l lVar4, final p308oi.a aVar, InterfaceC6988n interfaceC6988n, final int i11) {
        Object obj;
        final InterfaceC7000t0 interfaceC7000t0;
        boolean z13;
        Object obj2;
        InterfaceC6988n.a.C0912a c0912a;
        C6994q c6994q;
        ArrayList arrayList;
        final InterfaceC5645a1 interfaceC5645a1;
        boolean z14;
        J9.a playlistEditSession;
        boolean z15;
        C6994q c6994q2;
        C6994q c6994qI = interfaceC6988n.i(-440690157);
        int i12 = i11 | (c6994qI.c(z10) ? 4 : 2) | (c6994qI.C(g10) ? 256 : 128) | (c6994qI.c(z11) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.c(z12) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.e(i10) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6994qI.C(lVar3) ? 67108864 : 33554432);
        int i13 = (c6994qI.C(aVar) ? (char) 4 : (char) 2) | (c6994qI.C(this) ? ' ' : (char) 16);
        if ((i12 & 306783379) == 306783378 && ((i13 == true ? 1 : 0) & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
            c6994q2 = c6994qI;
        } else {
            InterfaceC6988n.a.C0912a c0912a2 = InterfaceC6988n.a.f86081a;
            InterfaceC7000t0 interfaceC7000t0B1 = B1(c6994qI);
            InterfaceC5645a1 interfaceC5645a2 = (InterfaceC5645a1) c6994qI.y(C5675o0.f67973p);
            InterfaceC7000t0 interfaceC7000t0C = C4.f.c(A1().getTitleToShow(), c6994qI);
            if (z10) {
                C6994q c6994q3 = c6994qI;
                c6994q3.P(1875109204);
                InterfaceC7000t0 interfaceC7000t0C2 = C4.f.c(A1().getNumTrackSelectedForDeletion(), c6994q3);
                ArrayList arrayList2 = new ArrayList();
                final boolean z16 = ((Number) interfaceC7000t0C2.getValue()).intValue() < i10;
                c6994q3.P(476143288);
                boolean zC = ((i12 & 234881024) == 67108864) | c6994q3.c(z16) | c6994q3.C(this);
                Object objA = c6994q3.A();
                Object obj3 = objA;
                if (zC || objA == c0912a2) {
                    p308oi.l lVar5 = new p308oi.l() { // from class: com.apple.android.music.collection.mediaapi.fragment.Q0
                        @Override // p308oi.l
                        public final Object invoke(Object obj4) {
                            ((Boolean) obj4).booleanValue();
                            HashMap<String, String> map = PlaylistEditFragment.f38861e;
                            lVar3.invoke(z16 ? p337q7.l.SELECT_ALL : p337q7.l.DESELECT_ALL);
                            this.D1();
                            return Unit.f62964a;
                        }
                    };
                    c6994q3.t(lVar5);
                    obj3 = lVar5;
                }
                p308oi.l lVar6 = (p308oi.l) obj3;
                c6994q3.Y(false);
                c6994q3.P(1722800718);
                com.apple.android.music.ui.modal.X x10 = new com.apple.android.music.ui.modal.X(Integer.valueOf(R.drawable.actionsheet_selectall), null, null, null, ((p036bc.a) c6994q3.y(Rb.n.f17009d)).f35667z, com.apple.android.music.ui.modal.H.f50686g, 0.0f, null, null, false, null, null, null, 1048526);
                C4091c0 c4091c0A = com.apple.android.music.ui.modal.a1.a(z16 ? R.string.playlist_edit_select_all : R.string.playlist_edit_deselect_all, c6994q3, 0);
                c6994q3.P(583972754);
                boolean zO = c6994q3.O(lVar6) | c6994q3.c(z16);
                Object objA2 = c6994q3.A();
                Object obj4 = objA2;
                if (zO || objA2 == c0912a2) {
                    C3089c c3089c = new C3089c(1, lVar6, z16);
                    c6994q3.t(c3089c);
                    obj4 = c3089c;
                }
                c6994q3.Y(false);
                com.apple.android.music.ui.modal.Z z17 = new com.apple.android.music.ui.modal.Z("multiselect", x10, c4091c0A, (p308oi.a) obj4, 0);
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(z17);
                com.apple.android.music.ui.modal.O0 o10 = new com.apple.android.music.ui.modal.O0(arrayList3, (C4134y0) null, (O0.i) null, (com.apple.android.music.ui.modal.b1) null, 30);
                c6994q3.Y(false);
                arrayList2.add(H0.i.c(-1274061927, true, new C3319s1(this, o10), c6994q3));
                arrayList2.add(H0.i.c(1551229122, true, new C3331w1(this, interfaceC7000t0C2, g10, lVar), c6994q3));
                c6994q3.P(476208285);
                Object objA3 = c6994q3.A();
                if (objA3 == c0912a2) {
                    c6994q3.t(arrayList2);
                    obj = arrayList2;
                } else {
                    obj = objA3;
                }
                List list = (List) obj;
                c6994q3.Y(false);
                H0.h hVarC = H0.i.c(77510792, true, new C3299l1(this, interfaceC7000t0C2), c6994q3);
                c6994q3.P(476211485);
                boolean zC2 = c6994q3.C(this);
                Object objA4 = c6994q3.A();
                Object obj5 = objA4;
                if (zC2 || objA4 == c0912a2) {
                    Ck.z0 z0Var = new Ck.z0(this, 2, lVar);
                    c6994q3.t(z0Var);
                    obj5 = z0Var;
                }
                p308oi.a aVar2 = (p308oi.a) obj5;
                Object objD = J3.C.d(476210184, c6994q3, false);
                Object obj6 = objD;
                if (objD == c0912a2) {
                    C1523a0 c1523a0 = new C1523a0(6);
                    c6994q3.t(c1523a0);
                    obj6 = c1523a0;
                }
                c6994q3.Y(false);
                Sb.E.a(hVarC, list, false, aVar2, (p308oi.l) obj6, c6994q3, 24582, 4);
                c6994q3.Y(false);
                c6994q2 = c6994q3;
            } else {
                c6994qI.P(1871939578);
                ArrayList arrayList4 = new ArrayList();
                c6994qI.P(476030319);
                if (z11 || z12) {
                    interfaceC7000t0 = interfaceC7000t0B1;
                    Unit unit = Unit.f62964a;
                } else {
                    J9.a playlistEditSession2 = A1().getPlaylistEditSession();
                    if (playlistEditSession2 != null) {
                        interfaceC7000t0 = interfaceC7000t0B1;
                        z14 = true;
                        boolean z18 = playlistEditSession2.p();
                        playlistEditSession = A1().getPlaylistEditSession();
                        if (playlistEditSession == null && playlistEditSession.B() == z14) {
                            z15 = z14;
                        } else {
                            z15 = false;
                        }
                        arrayList4.add(H0.i.c(21131550, true, new C3302m1(z15, this), c6994qI));
                        arrayList4.add(H0.i.c(-1951967481, true, new C3305n1(z18, this), c6994qI));
                    } else {
                        interfaceC7000t0 = interfaceC7000t0B1;
                        z14 = true;
                    }
                    playlistEditSession = A1().getPlaylistEditSession();
                    if (playlistEditSession == null) {
                        z15 = false;
                    } else {
                        z15 = false;
                    }
                    arrayList4.add(H0.i.c(21131550, true, new C3302m1(z15, this), c6994qI));
                    arrayList4.add(H0.i.c(-1951967481, true, new C3305n1(z18, this), c6994qI));
                }
                c6994qI.Y(false);
                final boolean zBooleanValue = A1().getPlaylistPublicSwitchState().getValue().booleanValue();
                c6994qI.P(476075388);
                Object objA5 = c6994qI.A();
                Object obj7 = objA5;
                if (objA5 == c0912a2) {
                    N5.P p8 = new N5.P(lVar, 4);
                    c6994qI.t(p8);
                    obj7 = p8;
                }
                p308oi.a aVar3 = (p308oi.a) obj7;
                c6994qI.Y(false);
                c6994qI.P(-1758820766);
                boolean z19 = i10 == 0;
                c6994qI.P(1214726613);
                boolean zC3 = c6994qI.C(this);
                Object objA6 = c6994qI.A();
                Object obj8 = objA6;
                if (zC3 || objA6 == c0912a2) {
                    I.A0 a10 = new I.A0(this, 7);
                    c6994qI.t(a10);
                    obj8 = a10;
                }
                p308oi.a aVar4 = (p308oi.a) obj8;
                c6994qI.Y(false);
                c6994qI.P(1214739313);
                boolean zO2 = c6994qI.O(aVar3) | c6994qI.C(this);
                Object objA7 = c6994qI.A();
                Object obj9 = objA7;
                if (zO2 || objA7 == c0912a2) {
                    androidx.work.impl.utils.n nVar = new androidx.work.impl.utils.n(aVar3, 1, this);
                    c6994qI.t(nVar);
                    obj9 = nVar;
                }
                p308oi.a aVar5 = (p308oi.a) obj9;
                c6994qI.Y(false);
                c6994qI.P(1214752416);
                boolean zC4 = c6994qI.C(this) | c6994qI.C(g10);
                Object objA8 = c6994qI.A();
                if (zC4 || objA8 == c0912a2) {
                    z13 = false;
                    U0 u9 = new U0(this, false ? 1 : 0, g10);
                    c6994qI.t(u9);
                    obj2 = u9;
                } else {
                    z13 = false;
                    obj2 = objA8;
                }
                c6994qI.Y(z13);
                c6994qI.P(1214776792);
                boolean zC5 = c6994qI.C(this) | c6994qI.C(g10);
                Object objA9 = c6994qI.A();
                Object obj10 = objA9;
                if (zC5 || objA9 == c0912a2) {
                    C2680g c2680g = new C2680g(this, 1, g10);
                    c6994qI.t(c2680g);
                    obj10 = c2680g;
                }
                c6994qI.Y(false);
                c6994qI.P(1214791901);
                boolean zC6 = c6994qI.C(g10) | c6994qI.C(this);
                Object objA10 = c6994qI.A();
                Object obj11 = objA10;
                if (zC6 || objA10 == c0912a2) {
                    I.F0 f10 = new I.F0(g10, 1, this);
                    c6994qI.t(f10);
                    obj11 = f10;
                }
                final p308oi.l lVar7 = (p308oi.l) obj11;
                c6994qI.Y(false);
                c6994qI.P(1214808086);
                boolean zC7 = c6994qI.C(this);
                Object objA11 = c6994qI.A();
                Object obj12 = objA11;
                if (zC7 || objA11 == c0912a2) {
                    K.K0 k10 = new K.K0(this, 4);
                    c6994qI.t(k10);
                    obj12 = k10;
                }
                p308oi.a aVar6 = (p308oi.a) obj12;
                c6994qI.Y(false);
                c6994qI.P(355117286);
                float f11 = com.apple.android.music.ui.modal.H.f50686g;
                p506z0.E1 e10 = Rb.n.f17009d;
                boolean z20 = z19;
                com.apple.android.music.ui.modal.Z z21 = new com.apple.android.music.ui.modal.Z("add_songs", new com.apple.android.music.ui.modal.X(Integer.valueOf(R.drawable.actionsheet_musicbadgeplus), null, null, null, ((p036bc.a) c6994qI.y(e10)).f35667z, f11, 0.0f, null, null, false, null, null, null, 1048526), com.apple.android.music.ui.modal.a1.a(R.string.playlist_add_song, c6994qI, 6), aVar4, 0);
                com.apple.android.music.ui.modal.Z z22 = new com.apple.android.music.ui.modal.Z("select", new com.apple.android.music.ui.modal.X(Integer.valueOf(R.drawable.actionsheet_checkmarkcircle), null, null, null, ((p036bc.a) c6994qI.y(e10)).f35667z, f11, 0.0f, null, null, false, null, null, null, 1048526), com.apple.android.music.ui.modal.a1.a(R.string.ploptions_select, c6994qI, 6), aVar5, 0);
                new com.apple.android.music.ui.modal.X(Integer.valueOf(R.drawable.actionsheet_photo), null, null, null, ((p036bc.a) c6994qI.y(e10)).f35667z, f11, 0.0f, null, null, false, null, null, null, 1048526);
                com.apple.android.music.ui.modal.a1.a(R.string.ploptions_cover, c6994qI, 6);
                new com.apple.android.music.ui.modal.X(Integer.valueOf(R.drawable.actionsheet_textquote), null, null, null, ((p036bc.a) c6994qI.y(e10)).f35667z, f11, 0.0f, null, null, false, null, null, null, 1048526);
                com.apple.android.music.ui.modal.a1.a(R.string.ploptions_description, c6994qI, 6);
                new com.apple.android.music.ui.modal.X(Integer.valueOf(R.drawable.actionsheet_eyeslash), null, null, null, ((p036bc.a) c6994qI.y(e10)).f35667z, f11, 0.0f, null, null, false, null, null, null, 1048526);
                com.apple.android.music.ui.modal.a1.a(zBooleanValue ? R.string.hide_content_from_social_profile : R.string.ploptions_show_on_profile, c6994qI, 0);
                c6994qI.P(1756235491);
                boolean zO3 = c6994qI.O(lVar7) | c6994qI.c(zBooleanValue);
                Object objA12 = c6994qI.A();
                Object obj13 = objA12;
                if (zO3 || objA12 == c0912a2) {
                    p308oi.a aVar7 = new p308oi.a() { // from class: com.apple.android.music.ui.modal.Z0
                        @Override // p308oi.a
                        public final Object invoke() {
                            lVar7.invoke(Boolean.valueOf(!zBooleanValue));
                            return Unit.f62964a;
                        }
                    };
                    c6994qI.t(aVar7);
                    obj13 = aVar7;
                }
                c6994qI.Y(false);
                com.apple.android.music.ui.modal.Z z23 = new com.apple.android.music.ui.modal.Z("report_concern", new com.apple.android.music.ui.modal.X(Integer.valueOf(R.drawable.ic_actionsheet_report), null, null, null, ((p036bc.a) c6994qI.y(e10)).f35667z, f11, 0.0f, null, null, false, null, null, null, 1048526), com.apple.android.music.ui.modal.a1.a(R.string.profile_report_concern, c6994qI, 6), aVar6, 0);
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(z21);
                if (!z20) {
                    arrayList5.add(z22);
                }
                arrayList5.add(z23);
                com.apple.android.music.ui.modal.O0 o11 = new com.apple.android.music.ui.modal.O0(arrayList5, (C4134y0) null, (O0.i) null, (com.apple.android.music.ui.modal.b1) null, 30);
                c6994qI.Y(false);
                c6994qI.Y(false);
                c6994qI.P(476077784);
                if (z12) {
                    c0912a = c0912a2;
                    c6994q = c6994qI;
                    arrayList = arrayList4;
                    interfaceC5645a1 = interfaceC5645a2;
                } else {
                    arrayList4.add(H0.i.c(554188336, true, new C3311p1(this, o11), c6994qI));
                    c0912a = c0912a2;
                    C6994q c6994q4 = c6994qI;
                    arrayList = arrayList4;
                    interfaceC5645a1 = interfaceC5645a2;
                    arrayList.add(H0.i.c(-2126116967, true, new C3316r1(this, interfaceC5645a1, g10, lVar4, 0), c6994q4));
                    c6994q = c6994q4;
                }
                c6994q.Y(false);
                H0.h hVar = I.f38741a;
                c6994q.P(476111532);
                boolean zO4 = c6994q.O(interfaceC7000t0) | c6994q.O(interfaceC5645a1) | (((i13 == true ? 1 : 0) & 14) == 4) | c6994q.C(this);
                Object objA13 = c6994q.A();
                Object obj14 = objA13;
                if (zO4 || objA13 == c0912a) {
                    p308oi.a aVar8 = new p308oi.a() { // from class: com.apple.android.music.collection.mediaapi.fragment.P0
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // p308oi.a
                        public final Object invoke() {
                            InterfaceC7000t0 interfaceC7000t1 = interfaceC7000t0;
                            HashMap<String, String> map = PlaylistEditFragment.f38861e;
                            ((Boolean) interfaceC7000t1.getValue()).getClass();
                            if (((Boolean) interfaceC7000t1.getValue()).booleanValue()) {
                                InterfaceC5645a1 interfaceC5645a3 = interfaceC5645a1;
                                if (interfaceC5645a3 != null) {
                                    interfaceC5645a3.b();
                                }
                            } else {
                                aVar.invoke();
                                ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.DISMISS;
                                PlaylistEditFragment.C1(this, ClickEvent.ClickTargetType.button, clickActionType, null, "Cancel", null, null, 492);
                            }
                            return Unit.f62964a;
                        }
                    };
                    c6994q.t(aVar8);
                    obj14 = aVar8;
                }
                c6994q.Y(false);
                Sb.E.a(hVar, arrayList, true, (p308oi.a) obj14, lVar2, c6994q, 24966, 0);
                c6994q.Y(false);
                c6994q2 = c6994q;
            }
        }
        p506z0.S0 s0A0 = c6994q2.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(z10, lVar, g10, z11, z12, i10, lVar2, lVar3, lVar4, aVar, i11) { // from class: com.apple.android.music.collection.mediaapi.fragment.R0

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ boolean f38981b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ p308oi.l f38982c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ Nj.G f38983d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ boolean f38984e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ boolean f38985f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ int f38986g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ p308oi.l f38987h;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ p308oi.l f38988j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ p308oi.l f38989k;
                public final /* synthetic */ p308oi.a l;

                @Override // p308oi.p
                public final Object invoke(Object obj15, Object obj16) {
                    InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj15;
                    ((Integer) obj16).getClass();
                    HashMap<String, String> map = PlaylistEditFragment.f38861e;
                    int iM = com.apple.android.music.library3.librarypin.o.m(819462193);
                    this.f38980a.w1(this.f38981b, this.f38982c, this.f38983d, this.f38984e, this.f38985f, this.f38986g, this.f38987h, this.f38988j, this.f38989k, this.l, interfaceC6988n2, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public final AudioPreviewViewModel y1() {
        return (AudioPreviewViewModel) this.f38864b.getValue();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p506z0.Q {
        @Override // p506z0.Q
        public final void dispose() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements p506z0.Q {
        @Override // p506z0.Q
        public final void dispose() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g implements p506z0.Q {
        @Override // p506z0.Q
        public final void dispose() {
        }
    }
}
